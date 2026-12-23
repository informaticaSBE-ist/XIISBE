<template>
  <section class="activities-view text-start">
    <header class="mb-6">
      <p class="section-eyebrow">
        <v-icon icon="mdi-calendar-multiple" size="small" />
        XII Semana da Bioengenharia
      </p>
      <h1 class="text-h3 font-weight-bold">Atividades</h1>
      <p class="text-body-1 text-medium-emphasis mt-2">
        Explora o programa e abre cada atividade para veres os detalhes e os oradores.
      </p>
    </header>

    <div v-if="loading" class="d-flex justify-center py-12" aria-live="polite">
      <v-progress-circular indeterminate color="primary" aria-label="A carregar atividades" />
    </div>

    <v-alert v-else-if="loadError" type="error" variant="tonal" class="mb-4">
      <div class="d-flex align-center justify-space-between flex-wrap ga-3">
        <span>Não foi possível carregar as atividades.</span>
        <v-btn variant="text" color="error" @click="loadActivities">Tentar novamente</v-btn>
      </div>
    </v-alert>

    <div v-else-if="activities.length > 0" class="activity-list">
      <article v-for="activity in activities" :key="activity.id" class="activity-item">
        <button
          class="activity-toggle"
          type="button"
          :aria-expanded="openActivityId === activity.id"
          :aria-controls="`activity-details-${activity.id}`"
          @click="toggleActivity(activity.id)"
        >
          <span class="activity-heading">
            <span class="activity-heading__main">
              <span class="text-h6 font-weight-semibold">{{ activity.title }}</span>
              <span v-if="activity.startDateTime" class="activity-date text-body-2 text-medium-emphasis">
                <v-icon icon="mdi-clock-outline" size="small" />
                <span>
                  {{ formatDateTime(activity.startDateTime) }}
                  <template v-if="activity.endDateTime">
                    - {{ formatTime(activity.endDateTime) }}
                  </template>
                </span>
              </span>
            </span>
            <span v-if="activity.location" class="activity-location">
              <v-icon icon="mdi-map-marker" size="small" /> {{ activity.location }}
            </span>
            <v-icon
              class="activity-chevron"
              :class="{ 'activity-chevron--open': openActivityId === activity.id }"
              icon="mdi-chevron-down"
              size="24"
            />
          </span>
        </button>

        <div
          v-if="openActivityId === activity.id"
          :id="`activity-details-${activity.id}`"
          class="activity-details"
        >
          <div class="activity-details__meta">
            <v-chip v-if="activity.startDateTime" prepend-icon="mdi-calendar-clock" variant="tonal" color="primary">
              {{ formatDateTime(activity.startDateTime) }}
              <template v-if="activity.endDateTime">
                - {{ formatTime(activity.endDateTime) }}
              </template>
            </v-chip>
            <v-chip v-if="activity.location" prepend-icon="mdi-map-marker" variant="tonal">
              {{ activity.location }}
            </v-chip>
          </div>

          <section class="activity-description-section">
            <h3 class="detail-heading">Sobre esta atividade</h3>
            <p class="activity-description">{{ activity.description }}</p>
          </section>

          <section class="speakers-section" :aria-labelledby="`speakers-${activity.id}`">
            <div class="speakers-heading">
              <h3 :id="`speakers-${activity.id}`" class="detail-heading">Oradores</h3>
              <v-chip size="x-small" variant="tonal" color="primary">{{ activity.speakers.length }}</v-chip>
            </div>
            <p v-if="activity.speakers.length === 0" class="text-body-2 text-medium-emphasis">
              Oradores a anunciar.
            </p>
            <div v-else class="speaker-list">
              <article v-for="speaker in activity.speakers" :key="speaker.id" class="speaker-card">
                <v-avatar size="72" color="primary" class="speaker-card__avatar">
                  <v-img
                    v-if="speaker.photoUrl"
                    :src="speaker.photoUrl"
                    :alt="`Fotografia de ${speaker.name}`"
                    cover
                  />
                  <span v-else class="text-h6">{{ initials(speaker.name) }}</span>
                </v-avatar>
                <div>
                  <h4 class="text-subtitle-1 font-weight-bold">{{ speaker.name }}</h4>
                  <p class="text-body-2 text-medium-emphasis">{{ speaker.description }}</p>
                </div>
              </article>
            </div>
          </section>
        </div>
      </article>
    </div>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import type ActivityDto from '@/models/ActivityDto'
import RemoteService from '@/services/RemoteService'

const activities = ref<ActivityDto[]>([])
const loading = ref(true)
const loadError = ref(false)
const openActivityId = ref<number | null>(null)

onMounted(loadActivities)

async function loadActivities() {
  loading.value = true
  loadError.value = false
  try {
    // Local preview data lets the page be built before the activities API exists.
    // Set VITE_USE_ACTIVITY_PREVIEW=false to use the backend while developing.
    if (import.meta.env.DEV && import.meta.env.VITE_USE_ACTIVITY_PREVIEW !== 'false') {
      const preview = await import('@/mocks/activitiesPreview')
      activities.value = preview.default
      return
    }

    const response = await RemoteService.getActivities()
    activities.value = Array.isArray(response)
      ? response.filter(
          (activity) =>
            activity &&
            typeof activity.id === 'number' &&
            typeof activity.title === 'string' &&
            activity.title.trim().length > 0 &&
            Array.isArray(activity.speakers)
        )
      : []
    if (!Array.isArray(response) || (response.length > 0 && activities.value.length === 0)) {
      console.warn('GET /activities returned data outside the agreed ActivityDto format.')
    }
    openActivityId.value = null
  } catch {
    // RemoteService also sends the error to the shared error message component.
    loadError.value = true
  } finally {
    loading.value = false
  }
}

function toggleActivity(activityId: number) {
  openActivityId.value = openActivityId.value === activityId ? null : activityId
}

function formatDateTime(value: string): string {
  const date = new Date(value)
  if (Number.isNaN(date.getTime())) return value
  return new Intl.DateTimeFormat('pt-PT', {
    weekday: 'short',
    day: 'numeric',
    month: 'long',
    hour: '2-digit',
    minute: '2-digit'
  }).format(date)
}

function formatTime(value: string): string {
  const date = new Date(value)
  if (Number.isNaN(date.getTime())) return value
  return new Intl.DateTimeFormat('pt-PT', { hour: '2-digit', minute: '2-digit' }).format(date)
}

function initials(name: string): string {
  return name
    .trim()
    .split(/\s+/)
    .slice(0, 2)
    .map((part) => part[0])
    .join('')
    .toUpperCase()
}
</script>

<style scoped>
.activities-view {
  max-width: 1000px;
  margin: 0 auto;
}

.section-eyebrow {
  align-items: center;
  color: rgb(var(--v-theme-primary));
  display: flex;
  font-size: 0.8rem;
  font-weight: 700;
  gap: 0.45rem;
  letter-spacing: 0.08em;
  margin-bottom: 0.4rem;
  text-transform: uppercase;
}

.activity-item {
  background: rgb(var(--v-theme-surface));
  border: 1px solid rgba(var(--v-theme-on-surface), 0.1);
  border-left: 4px solid rgba(var(--v-theme-primary), 0.6);
  border-radius: 14px;
  box-shadow: 0 3px 14px rgba(20, 45, 70, 0.045);
  overflow: hidden;
  margin-bottom: 0.85rem;
  transition: box-shadow 160ms ease, border-color 160ms ease, transform 160ms ease;
}

.activity-item:hover {
  border-left-color: rgb(var(--v-theme-primary));
  box-shadow: 0 7px 20px rgba(20, 45, 70, 0.09);
  transform: translateY(-1px);
}

.activity-toggle {
  background: rgb(var(--v-theme-surface));
  border: 0;
  color: inherit;
  cursor: pointer;
  display: block;
  min-height: 104px;
  padding: 1.25rem 1.5rem;
  text-align: left;
  width: 100%;
  transition: background-color 160ms ease;
}

.activity-toggle:hover,
.activity-toggle:focus-visible {
  background: rgba(var(--v-theme-primary), 0.06);
}

.activity-toggle:focus-visible {
  outline: 2px solid rgb(var(--v-theme-primary));
  outline-offset: -2px;
}

.activity-location {
  align-items: center;
  background: rgba(var(--v-theme-primary), 0.08);
  border-radius: 999px;
  display: inline-flex;
  flex: 0 0 auto;
  gap: 0.35rem;
  font-size: 0.875rem;
  padding: 0.45rem 0.75rem;
  white-space: nowrap;
}

.activity-date {
  align-items: center;
  display: inline-flex;
  gap: 0.4rem;
}

.activity-chevron {
  flex: 0 0 auto;
  transition: transform 160ms ease;
}

.activity-chevron--open {
  transform: rotate(180deg);
}

.activity-details {
  background: rgba(var(--v-theme-primary), 0.018);
  border-top: 1px solid rgba(var(--v-theme-on-surface), 0.1);
  padding: 1.5rem;
}

.activity-heading,
.activity-heading__main {
  display: flex;
  gap: 0.25rem;
}

.activity-heading {
  align-items: center;
  display: grid;
  gap: 1rem;
  grid-template-columns: minmax(0, 1fr) auto auto;
  width: 100%;
}

.activity-heading__main {
  align-items: flex-start;
  flex-direction: column;
  min-width: 0;
}

.activity-details__meta,
.speaker-list {
  display: flex;
  flex-wrap: wrap;
  gap: 0.75rem;
}

.activity-description-section {
  margin: 1.5rem 0;
}

.detail-heading {
  font-size: 1rem;
  font-weight: 700;
  margin-bottom: 0.5rem;
}

.activity-description {
  margin: 0;
  white-space: pre-line;
}

.speakers-heading {
  align-items: center;
  display: flex;
  gap: 0.55rem;
  margin-bottom: 0.85rem;
}

.speakers-heading .detail-heading {
  margin: 0;
}

.speaker-card {
  align-items: flex-start;
  background: rgb(var(--v-theme-surface));
  border: 1px solid rgba(var(--v-theme-on-surface), 0.08);
  border-radius: 14px;
  display: flex;
  flex: 1 1 300px;
  gap: 1rem;
  min-width: 0;
  padding: 1.1rem;
  transition: box-shadow 160ms ease, border-color 160ms ease;
}

.speaker-card:hover {
  border-color: rgba(var(--v-theme-primary), 0.25);
  box-shadow: 0 4px 14px rgba(20, 45, 70, 0.06);
}

.speaker-card__avatar {
  flex: 0 0 auto;
}

@media (max-width: 600px) {
  .activity-toggle {
    padding: 1rem 1.1rem;
  }

  .activity-heading {
    align-items: start;
    grid-template-columns: minmax(0, 1fr) auto;
  }

  .activity-chevron {
    grid-column: 2;
    grid-row: 1;
  }

  .activity-heading__main {
    grid-column: 1;
    grid-row: 1;
  }

  .activity-location {
    grid-column: 1;
    grid-row: 2;
  }

  .speaker-card {
    flex-basis: 100%;
  }

  .activity-details {
    padding: 1.1rem;
  }
}
</style>
