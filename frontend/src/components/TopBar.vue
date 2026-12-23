
<template>
  <NavBar :navbarItems="navbarItems" />
</template>

<script setup lang="ts">
import NavBar from '@/components/NavBar.vue'

const navbarItems = [
  { name: 'Home', path: '/' },
  { name: 'Activities' },
  { name: 'Schedule' },
  { name: 'Meet the Team' }
]
</script>
