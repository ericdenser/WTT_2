import { defineStore } from 'pinia'
import api from '@/services/api'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    name: '',
    isAuthenticated: false,
    isInitialized: false,
  }),
  actions: {
    async checkAuth() {
      if (this.isInitialized) return

      try {
        const resposta = await api.get('/me')
        this.name = resposta.data.name
        this.isAuthenticated = true
      } catch (error) {
        this.isAuthenticated = false
      } finally {
        this.isInitialized = true
      }
    },

    clearAuth() {
      this.name = ''
      this.isAuthenticated = false
      // Aqui não mexemos no isInitialized, pois já sabemos que o usuário tentou sair
    },
  },
})
