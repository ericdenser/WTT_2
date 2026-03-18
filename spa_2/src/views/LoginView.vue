<script setup lang="ts">
import { ref } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'

const router = useRouter()

const username = ref<string>('')
const password = ref<string>('')
const isLoading = ref(false)
const errorMessage = ref('')

async function goHome() {
  // Limpa erros anteriores e ativa o loading
  errorMessage.value = ''
  isLoading.value = true

  try {
    const formData = new URLSearchParams()
    formData.append('username', username.value)
    formData.append('password', password.value)

    await axios.post('/api/login', formData)

    router.push('/home')
  } catch (error: any) {
    if (error.response?.status === 401) {
      errorMessage.value = 'Credenciais inválidas. Acesso negado.'
    } else {
      errorMessage.value = 'Erro de conexão com o servidor.'
      console.error('Erro no servidor:', error)
    }
  } finally {
    isLoading.value = false
  }
}
</script>

<template>
  <div class="welcome-container">
    <div class="welcome-card fade-in">
      <div class="brand-header">
        <h1>MACK<span class="text-red">LEAPS</span></h1>
      </div>

      <form @submit.prevent="goHome" class="login-form">
        <div class="input-group">
          <label for="username">Identificação</label>
          <input
            id="username"
            v-model="username"
            type="text"
            placeholder="Insira seu usuário"
            required
          />
        </div>

        <div class="input-group">
          <label for="password">Código de Acesso</label>
          <input
            id="password"
            v-model="password"
            type="password"
            placeholder="Insira sua senha"
            required
          />
        </div>

        <div v-if="errorMessage" class="error-message">
          {{ errorMessage }}
        </div>

        <button type="submit" class="btn-welcome" :disabled="isLoading">
          <span v-if="isLoading">Verificando...</span>
          <span v-else>INICIAR SESSÃO</span>
        </button>
      </form>
    </div>
  </div>
</template>

<style scoped>
@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.fade-in {
  animation: fadeInUp 0.6s cubic-bezier(0.2, 0.8, 0.2, 1) forwards;
}

.welcome-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-color: #0a0a0a;
  background-image: radial-gradient(circle at 50% 0%, #1a1a1a 0%, #050505 80%);
  font-family: 'Inter', system-ui, sans-serif;
  padding: 20px;
}

.welcome-card {
  background: #111111;
  padding: 50px 40px;
  border-radius: 16px;
  border: 1px solid rgba(255, 255, 255, 0.05);
  box-shadow:
    0 20px 40px rgba(0, 0, 0, 0.4),
    inset 0 1px 0 rgba(255, 255, 255, 0.05);
  text-align: center;
  max-width: 420px;
  width: 100%;
}

/* Cabeçalho e Tipografia */
.brand-header {
  margin-bottom: 40px;
}

h1 {
  color: #ffffff;
  font-size: 2rem;
  font-weight: 900;
  letter-spacing: 2px;
  margin: 0 0 8px 0;
}

.text-red {
  color: #dc2626; /* Vermelho vivo */
}

.subtitle {
  color: #9ca3af; /* Cinza claro para contraste */
  font-size: 0.9rem;
  margin: 0;
}

/* Formulário e Inputs */
.login-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
  text-align: left;
}

.input-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.input-group label {
  color: #d1d5db;
  font-size: 0.85rem;
  font-weight: 600;
  letter-spacing: 0.5px;
  text-transform: uppercase;
}

.input-group input {
  background-color: #1a1a1a;
  color: #ffffff;
  border: 1px solid #333333;
  padding: 14px 16px;
  font-size: 1rem;
  border-radius: 8px;
  transition: all 0.3s ease;
  outline: none;
}

.input-group input:focus {
  border-color: #dc2626;
  box-shadow: 0 0 0 3px rgba(220, 38, 38, 0.15);
  background-color: #222222;
}

.input-group input::placeholder {
  color: #555555;
}

/* Mensagem de Erro */
.error-message {
  color: #ef4444;
  background-color: rgba(239, 68, 68, 0.1);
  border-left: 3px solid #ef4444;
  padding: 10px 14px;
  font-size: 0.85rem;
  font-weight: 500;
  border-radius: 4px;
}

/* Botão de Ação */
.btn-welcome {
  background-color: #dc2626;
  color: #ffffff;
  border: none;
  padding: 16px;
  font-size: 1rem;
  font-weight: 700;
  letter-spacing: 1px;
  border-radius: 8px;
  cursor: pointer;
  width: 100%;
  transition: all 0.3s ease;
  margin-top: 10px;
}

.btn-welcome:hover:not(:disabled) {
  background-color: #b91c1c;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(220, 38, 38, 0.3);
}

.btn-welcome:active:not(:disabled) {
  transform: translateY(0);
}

.btn-welcome:disabled {
  background-color: #525252;
  color: #a3a3a3;
  cursor: not-allowed;
}
</style>
