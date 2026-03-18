<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, RouterLink } from 'vue-router'
import api from '@/services/api'
import AppHeader from '@/components/AppHeader.vue'
import HeroProfile from '@/components/HeroProfile.vue'

interface CharacterDTO {
  name: string
  image: string
  mainColor: string
  powerstats: Record<string, string>
}

const route = useRoute()
const hero = ref<CharacterDTO | null>(null)
const loading = ref(true)
const errorMsg = ref<string | null>(null)
const heroRank = ref(0)

onMounted(async () => {
  const heroName = route.params.name

  try {
    const response = await api.get(`/api/character/${heroName}`)
    hero.value = response.data

    if (hero.value && !hero.value.mainColor) {
      hero.value.mainColor = '#475569'
    }

    heroRank.value = Math.floor(Math.random() * 11)
  } catch (err) {
    console.error('Erro ao buscar detalhes:', err)
    errorMsg.value = 'Perfil corrompido ou não encontrado nos registros.'
  } finally {
    loading.value = false
  }
})

const getAlphaColor = (hex: string, alpha: string) => {
  return `${hex}${alpha}`
}
</script>

<template>
  <div
    class="page-wrapper"
    :style="{
      backgroundColor: '#111111',
      backgroundImage: hero
        ? `radial-gradient(circle at 30% 20%, ${getAlphaColor(hero.mainColor, '20')} 0%, #111111 80%)`
        : 'none',
    }"
  >
    <div class="tactical-lasers" :style="{ opacity: 0.1 }"></div>

    <AppHeader>
      <RouterLink to="/home" class="nav-link-light">
        <span class="return-home"></span> Home
      </RouterLink>
    </AppHeader>

    <HeroProfile :loading="loading" :error-msg="errorMsg" :hero="hero" :hero-rank="heroRank" />
  </div>
</template>

<style scoped>
.page-wrapper {
  font-family: 'Inter', system-ui, sans-serif;
  min-height: 100vh;
  transition: 0.8s ease;
  background-attachment: fixed;
  position: relative;
}

.tactical-lasers {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image: repeating-linear-gradient(
    45deg,
    transparent,
    transparent 20px,
    rgba(255, 255, 255, 0.03) 20px,
    rgba(255, 255, 255, 0.03) 22px
  );
  z-index: 1;
}

.nav-link-light {
  color: #fafafa;
}
</style>
