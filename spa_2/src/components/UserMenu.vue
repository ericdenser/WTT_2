<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import api from '@/services/api'
import { useAuthStore } from '../stores/auth'

const authStore = useAuthStore()
const router = useRouter()

const isUserMenuOpen = ref(false)
const isLoggingOut = ref(false)

onMounted(() => {
  authStore.checkAuth()
})

function toggleUserMenu() {
  isUserMenuOpen.value = !isUserMenuOpen.value
}

function closeUserMenu() {
  isUserMenuOpen.value = false
}

async function handleLogout() {
  isLoggingOut.value = true
  try {
    //////
    await api.post('/logout') // Chama o backend
    authStore.clearAuth() // Limpa o Pinia (Memória do Vue)
    router.push('/') // Volta pro Login
  } catch (err) {
    console.error('Erro ao fazer logout:', err)
    alert('Erro ao desconectar. Tente novamente.')
  } finally {
    isLoggingOut.value = false
  }
}
</script>

<template>
  <div class="user-menu-container">
    <button @click="toggleUserMenu" class="user-toggle-btn">
      <svg
        xmlns="http://www.w3.org/2000/svg"
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        stroke-width="2"
        stroke-linecap="round"
        stroke-linejoin="round"
      >
        <line x1="3" y1="12" x2="21" y2="12"></line>
        <line x1="3" y1="6" x2="21" y2="6"></line>
        <line x1="3" y1="18" x2="21" y2="18"></line>
      </svg>
    </button>

    <div v-if="isUserMenuOpen" class="user-dropdown fade-in">
      <div class="user-info">
        <div class="avatar">{{ authStore.name?.charAt(0)?.toUpperCase() || '?' }}</div>
        <div class="details">
          <span class="name">{{ authStore.name || 'Carregando...' }}</span>
        </div>
      </div>

      <div class="dropdown-divider"></div>

      <button @click="handleLogout" class="logout-btn" :disabled="isLoggingOut">
        <span v-if="isLoggingOut">Desconectando...</span>
        <span v-else>Encerrar Sessão</span>
      </button>
    </div>

    <div v-if="isUserMenuOpen" @click="closeUserMenu" class="menu-overlay"></div>
  </div>
</template>

<style scoped>
.user-menu-container {
  position: relative;
}

.user-toggle-btn {
  background: none;
  border: none;
  color: #dee1e5;
  cursor: pointer;
  padding: 8px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background-color 0.2s;
}

.user-toggle-btn:hover {
  background-color: rgba(255, 255, 255, 0.1);
  color: #ffffff;
}

.user-dropdown {
  position: absolute;
  top: 120%;
  right: 0;
  width: 280px;
  background-color: #111111;
  border: 1px solid #333;
  border-radius: 12px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.5);
  z-index: 1000;
  overflow: hidden;
}

.user-info {
  display: flex;
  align-items: center;
  padding: 20px;
  gap: 15px;
  background-color: #1a1a1a;
}

.avatar {
  width: 48px;
  height: 48px;
  background-color: #dc2626;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.5rem;
  font-weight: bold;
}

.details {
  display: flex;
  flex-direction: column;
}

.details .name {
  color: white;
  font-weight: 600;
  font-size: 1rem;
}

.details .email {
  color: #9ca3af;
  font-size: 0.8rem;
  margin-top: 2px;
}

.details .role {
  color: #dc2626;
  font-size: 0.75rem;
  font-weight: 700;
  margin-top: 6px;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.dropdown-divider {
  height: 1px;
  background-color: #333;
  margin: 0;
}

.logout-btn {
  width: 100%;
  background: none;
  border: none;
  color: #ef4444;
  padding: 16px 20px;
  text-align: left;
  font-size: 0.95rem;
  font-weight: 600;
  cursor: pointer;
  transition: background-color 0.2s;
}

.logout-btn:hover {
  background-color: rgba(239, 68, 68, 0.1);
}

.logout-btn:disabled {
  color: #6b7280;
  cursor: not-allowed;
}

.menu-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  z-index: 999;
}

@keyframes fadeInScale {
  0% {
    opacity: 0;
    transform: scale(0.95) translateY(-10px);
  }
  100% {
    opacity: 1;
    transform: scale(1) translateY(0);
  }
}

.fade-in {
  animation: fadeInScale 0.2s cubic-bezier(0.2, 0.8, 0.2, 1) forwards;
}
</style>
