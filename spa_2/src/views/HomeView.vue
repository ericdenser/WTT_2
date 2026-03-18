<script setup lang="ts">
import { ref, onMounted } from 'vue'
import api from '@/services/api'
import HeroCard from '@/components/HeroCard.vue'
import UserMenu from '@/components/UserMenu.vue'

interface CharacterDTO {
  name: string
  image: string
  powerstats: Record<string, string>
}

const heroes = ref<CharacterDTO[]>([])
const loading = ref(true)
const error = ref<string | null>(null)

onMounted(async () => {
  try {
    error.value = null
    const response = await api.get('api/allCharacters')
    heroes.value = response.data
  } catch (err) {
    console.error('Erro na requisição:', err)
    error.value = 'Não foi possível carregar o QG dos Heróis.'
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <div class="page-wrapper">
    <header class="main-header">
      <div class="container header-content">
        <div class="logo">Mack<span class="red-text">Leaps</span> HQ</div>

        <div class="header-right">
          <div class="status-badge">Workshop 1: Aprendendo SPA com Vue</div>

          <UserMenu />
        </div>
      </div>
    </header>

    <section class="hero-section">
      <div class="container text-center">
        <h1 class="main-title">Star-Wars Characters</h1>
        <p class="sub-title">
          Explore os perfis dos personagens extraídos diretamente da nossa API.
        </p>
      </div>
    </section>

    <main class="container cards-section">
      <div v-if="loading" class="text-center loading-state">
        <div class="spinner"></div>
        <p>Acessando base de dados sigilosa...</p>
      </div>

      <div v-else-if="error" class="error-card text-center">
        <h3>Alerta de Segurança</h3>
        <p>{{ error }}</p>
      </div>

      <div v-else class="cards-grid">
        <HeroCard
          v-for="hero in heroes"
          :key="hero.name"
          :hero-name="hero.name"
          :hero-image="hero.image"
        />
      </div>
    </main>

    <footer class="main-footer">
      <div class="container text-center">
        <p>&copy; 2026 MackLeaps Educação. Acesso simulado para fins didáticos.</p>
      </div>
    </footer>
  </div>
</template>

<style scoped>
.page-wrapper {
  font-family:
    'Inter',
    -apple-system,
    BlinkMacSystemFont,
    'Segoe UI',
    Roboto,
    Oxygen,
    Ubuntu,
    Cantarell,
    sans-serif;
  background-color: #0d0d16;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  width: 100%;
}

.text-center {
  text-align: center;
}
.red-text {
  color: #dc2626;
}

.main-header {
  background: #000000;
  padding: 15px 0;
  border-bottom: 1px solid #1c1717;
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo {
  color: #ffffff;
  font-size: 1.5rem;
  font-weight: 800;
  letter-spacing: -1px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 20px;
}

.status-badge {
  background-color: #7a2020;
  color: #f19292;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 0.8rem;
  font-weight: 600;
}

.main-title {
  font-size: 3.5rem;
  color: #dee1e5;
  font-weight: 800;
  letter-spacing: -2px;
  margin-bottom: 20px;
}

.sub-title {
  font-size: 1.25rem;
  color: #dee1e5;
  max-width: 600px;
  margin: 0 auto;
}

.cards-section {
  padding: 60px 0 80px 0;
}

.cards-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 30px;
}

.loading-state {
  padding: 60px;
  color: #6b7280;
}

.spinner {
  border: 4px solid #f3f3f3;
  border-top: 4px solid #dc2626;
  border-radius: 50%;
  width: 40px;
  height: 40px;
  animation: spin 1s linear infinite;
  margin: 0 auto 20px auto;
}

@keyframes spin {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

.error-card {
  background-color: #fff1f1;
  border: 1px solid #fecaca;
  color: #991b1b;
  padding: 40px;
  border-radius: 16px;
  max-width: 600px;
  margin: 0 auto;
}

.main-footer {
  background-color: #0d0d16;
  padding: 30px 0;
  font-size: 0.85rem;
  color: #6b7280;
}
</style>
