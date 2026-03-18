<script setup lang="ts">
const goHome = () => {
  // Redireciona o navegador INTEIRO para o Spring Boot (BFF)
  // O Spring vai interceptar isso e mandar para o Keycloak
  window.location.href = '/home'
}
</script>

<template>
  <div class="welcome-container">
    <div class="welcome-card">
      <h1>Bem-vindo</h1>
      <p>Prototipo de sistema seguro desenvolvido pelo laboratorio Mackleaps</p>

      <button @click="goHome" class="btn-welcome">Entrar</button>
    </div>
  </div>
</template>

<style scoped>
.welcome-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f4f7f6;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

.welcome-card {
  background: white;
  padding: 40px;
  border-radius: 12px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  text-align: center;
  max-width: 400px;
  width: 100%;
}

h1 {
  color: #a70d0d;
  margin-bottom: 10px;
}

p {
  color: #4b2323;
  margin-bottom: 30px;
}

.btn-welcome {
  background-color: #df2814;
  color: white;
  border: none;
  padding: 12px 24px;
  font-size: 16px;
  font-weight: bold;
  border-radius: 6px;
  cursor: pointer;
  width: 100%;
  transition: background-color 0.3s ease;
}

.btn-welcome:hover {
  background-color: #d21b1b;
}
</style>
