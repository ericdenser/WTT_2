<script setup lang="ts">
import { RouterView } from 'vue-router'
</script>

<template>
  <main>
    <RouterView /> 
  </main>
</template>

<style>
html, body {
  margin: 0;
  padding: 0;
  width: 100%;
  min-height: 100vh;
  background-color: #111111; /* Garante que qualquer "fundo do fundo" seja escuro */
  overflow-x: hidden; /* Evita que a página crie rolagem horizontal se algo vazar */
}

#app {
  margin: 0;
  padding: 0;
  width: 100%;
  min-height: 100vh;
}
</style>