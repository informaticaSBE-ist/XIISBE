
<template>
  <header class="custom-header">
    <div class="header-container">

      <!-- LOGÓTIPO -->
      <div class="brand-area">
        <img
          :src="logo"
          alt="XII SBE - Semana da Bioengenharia"
          class="brand-logo"
        />
      </div>

      <!-- NAVEGAÇÃO DESKTOP -->
      <nav class="nav-links">
        <v-btn
          v-for="item in navbarItems"
          :key="item.name"
          :to="item.path || undefined"
          variant="text"
          class="nav-button"
        >
          {{ item.name }}
        </v-btn>
      </nav>

      <!-- BOTÕES DESKTOP -->
      <div class="header-actions">
        <v-btn variant="outlined" class="login-button">
          Log In
        </v-btn>

        <v-btn variant="flat" class="signup-button">
          Sign Up
        </v-btn>

        <div class="language-selector">
          <button
            :class="{ active: language === 'PT' }"
            @click="language = 'PT'"
          >
            PT
          </button>

          <span>/</span>

          <button
            :class="{ active: language === 'EN' }"
            @click="language = 'EN'"
          >
            EN
          </button>
        </div>
      </div>

      <!-- BOTÃO MENU MOBILE -->
      <button
        class="menu-toggle"
        @click="menuOpen = !menuOpen"
        aria-label="Abrir menu"
      >
        <span></span>
        <span></span>
        <span></span>
      </button>

    </div>

    <!-- MENU MOBILE -->
    <div v-if="menuOpen" class="mobile-menu">
      <nav class="mobile-nav-links">
        <v-btn
          v-for="item in navbarItems"
          :key="item.name"
          :to="item.path || undefined"
          variant="text"
          class="mobile-nav-button"
          @click="menuOpen = false"
        >
          {{ item.name }}
        </v-btn>
      </nav>

      <div class="mobile-actions">
        <v-btn variant="outlined" class="login-button">
          Log In
        </v-btn>

        <v-btn variant="flat" class="signup-button">
          Sign Up
        </v-btn>

        <div class="language-selector">
          <button
            :class="{ active: language === 'PT' }"
            @click="language = 'PT'"
          >
            PT
          </button>

          <span>/</span>

          <button
            :class="{ active: language === 'EN' }"
            @click="language = 'EN'"
          >
            EN
          </button>
        </div>
      </div>
    </div>
  </header>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import logo from '@/assets/logo-xiisbe.png'

defineProps<{
  navbarItems: {
    name: string
    path?: string
  }[]
}>()

const menuOpen = ref(false)
const language = ref<'PT' | 'EN'>('PT')
</script>

<style scoped>
.custom-header {
  width: 100%;
  position: relative;
  box-sizing: border-box;
  background: linear-gradient(
    100deg,
    #e99c78 0%,
    #edb77e 38%,
    #f0d17f 70%,
    #c8d6a9 100%
  );
  font-family: Arial, sans-serif;
  z-index: 100;
}

/* ESTRUTURA PRINCIPAL */
.header-container {
  display: grid;
  grid-template-columns: 190px minmax(0, 1fr) 360px;
  align-items: center;
  width: 100%;
  min-height: 110px;
  padding: 0 35px;
  box-sizing: border-box;
  gap: 20px;
}

/* LOGÓTIPO */
.brand-area {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 190px;
  min-width: 190px;
  height: 90px;
}

.brand-logo {
  width: 150px;
  height: 85px;
  object-fit: contain;
  object-position: center;
}

/* LINKS DE NAVEGAÇÃO */
.nav-links {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: clamp(8px, 1.8vw, 30px);
  min-width: 0;
}

.nav-button {
  color: white !important;
  font-size: 19px;
  font-weight: bold;
  text-transform: none;
  letter-spacing: 0;
  white-space: nowrap;
  border-radius: 8px;
  padding: 8px 14px;
}

.nav-button:hover {
  background-color: rgba(255, 255, 255, 0.18);
}

/* BOTÕES E IDIOMA */
.header-actions {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: 20px;
  white-space: nowrap;
}

.login-button {
  color: white !important;
  border: 2px solid white !important;
  font-size: 17px;
  font-weight: bold;
  text-transform: none;
  border-radius: 12px;
  padding: 0 20px;
}

.signup-button {
  background-color: white !important;
  color: #947e67 !important;
  font-size: 17px;
  font-weight: bold;
  text-transform: none;
  border-radius: 12px;
  padding: 0 20px;
}

.language-selector {
  display: flex;
  align-items: center;
  gap: 8px;
  color: white;
  font-size: 18px;
}

.language-selector button {
  background: transparent;
  border: none;
  color: white;
  font-size: 18px;
  cursor: pointer;
  padding: 3px 0;
}

.language-selector button.active {
  border-bottom: 2px solid white;
  font-weight: bold;
}

/* MENU MOBILE */
.menu-toggle {
  display: none;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  gap: 6px;
  width: 45px;
  height: 45px;
  background: transparent;
  border: none;
  cursor: pointer;
}

.menu-toggle span {
  width: 30px;
  height: 3px;
  background-color: white;
  border-radius: 3px;
}

.mobile-menu {
  display: none;
}

/* RESPONSIVIDADE */
@media (max-width: 1200px) {
  .header-container {
    display: flex;
    justify-content: space-between;
    min-height: 90px;
    padding: 0 20px;
    gap: 10px;
  }

  .brand-area {
    width: 140px;
    min-width: 140px;
    height: 75px;
    justify-content: flex-start;
  }

  .brand-logo {
    width: 120px;
    height: 70px;
  }

  .nav-links,
  .header-actions {
    display: none;
  }

  .menu-toggle {
    display: flex;
  }

  .mobile-menu {
    display: flex;
    position: absolute;
    top: 100%;
    right: 15px;
    flex-direction: column;
    align-items: center;
    gap: 15px;
    width: 220px;
    padding: 20px;
    background: linear-gradient(
      120deg,
      #e99c78,
      #edc27e,
      #c8d6a9
    );
    border: 1px solid rgba(255, 255, 255, 0.6);
    border-radius: 12px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  }

  .mobile-nav-links {
    display: flex;
    flex-direction: column;
    align-items: center;
    width: 100%;
  }

  .mobile-nav-button {
    width: 100%;
    color: white !important;
    font-weight: bold;
    text-transform: none;
  }

  .mobile-actions {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 12px;
    width: 100%;
  }
}
</style>

