<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { Swiper, SwiperSlide } from 'swiper/vue'
import { Navigation } from 'swiper/modules'
import 'swiper/css'
import 'swiper/css/navigation'
import RemoteServices from '@/services/RemoteService'
import type MemberDto from '@/models/MemberDto'

const departments = [
  { id: 'COORDENACAO_GERAL', title: 'Coordenação Geral' },
  { id: 'COMUNICACAO', title: 'Departamento de Comunicação' },
  { id: 'RELACOES_EXTERNAS', title: 'Departamento de Relações Externas' },
  { id: 'LOGISTICA', title: 'Departamento de Logística' },
  { id: 'INFORMATICA', title: 'Departamento de Informática' },
  { id: 'DESIGN', title: 'Departamento de Design' },
  { id: 'CIENTIFICO', title: 'Departamento Científico' }
]

const breakpoints = {
  480: { slidesPerView: 2, spaceBetween: 15 },
  1024: { slidesPerView: 4, spaceBetween: 10 }
}

const members = ref<MemberDto[]>([])
const photoFolder = `${import.meta.env.BASE_URL}team/`

function membersOf(department: string) {
  return members.value
    .filter((m) => m.department === department)
    .sort((a, b) => Number(b.coordinator) - Number(a.coordinator))
}

onMounted(async () => {
  members.value = await RemoteServices.getMembers()
})
</script>

<template>
  <div class="team-page">
    <template v-for="department in departments" :key="department.id">
      <section v-if="membersOf(department.id).length" class="department">
        <h1>{{ department.title }}</h1>
        <Swiper
          :modules="[Navigation]"
          :slides-per-view="1"
          :space-between="20"
          :breakpoints="breakpoints"
          navigation
        >
          <SwiperSlide v-for="member in membersOf(department.id)" :key="member.id">
            <img :src="photoFolder + member.photo" :alt="member.name" />
            <h3>{{ member.name }}</h3>
            <p v-if="member.coordinator" class="coordinator-label">Coordenador</p>
          </SwiperSlide>
        </Swiper>
      </section>
    </template>
  </div>
</template>

<style scoped>
.team-page {
  width: 100%;
  background: #fff;
  color: #333;
  text-align: center;
}
.department {
  padding: 20px 0;
}
h1 {
  color: #2f5a60;
}
img {
  width: 90%;
  max-width: 280px;
  border-radius: 10px;
}
.coordinator-label {
  font-size: 0.75rem;
  font-weight: 600;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  color: #000;
}
</style>