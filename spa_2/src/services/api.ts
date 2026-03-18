import { useAuthStore } from '@/stores/auth'
import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  withCredentials: true,
})

api.interceptors.response.use(
  (response) => {
    return response // Se deu 200 OK, deixa passar normal
  },
  (error) => {
    // Garante que o servidor respondeu algo antes de checar o status
    if (error.response) {
      if (error.response.status === 401) {
        // 401: Sessão expirou ou não existe
        // Retorna pra welcome page
        const authStore = useAuthStore()
        authStore.clearAuth()
        window.location.href = '/login'
      }

      // 403: Está logado, mas não tem permissão
      else if (error.response.status === 403) {
        alert('Acesso Negado: Você não tem permissão para realizar esta ação.')
      }
    }

    //SEMPRE rejeita a promessa no final para quebrar o fluxo lá no componente Vue
    return Promise.reject(error)
  },
)

export default api
