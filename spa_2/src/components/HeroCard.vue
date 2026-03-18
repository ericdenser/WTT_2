<script setup lang="ts">
import { RouterLink } from 'vue-router'

// Define as propriedades (props) que este componente espera receber da View pai
defineProps<{
  heroName: string
  heroImage: string
}>()
</script>

<template>
  <div class="hero-card" :style="{ backgroundImage: `url(${heroImage})` }">
    <div class="card-overlay">
      <RouterLink :to="`/hero/${heroName}`" class="btn-primary">
        {{ heroName }}
      </RouterLink>
    </div>
  </div>
</template>

<style scoped>
.hero-card {
  position: relative;
  height: 400px;
  border-radius: 16px;
  box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
  transition:
    transform 0.3s ease,
    box-shadow 0.3s ease;
  overflow: hidden;
  background-size: cover;
  background-position: center top;
  background-repeat: no-repeat;
}

.hero-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.2);
}

.card-overlay {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  height: 100%;
  background: linear-gradient(
    to top,
    rgba(0, 0, 0, 0.9) 0%,
    rgba(0, 0, 0, 0.3) 40%,
    transparent 100%
  );
  display: flex;
  flex-direction: column;
  justify-content: flex-end;
  align-items: center;
  padding: 30px 20px;
}

.btn-primary {
  display: inline-block;
  background-color: #dc2626;
  color: #ffffff;
  padding: 14px 24px;
  text-decoration: none;
  border-radius: 8px;
  font-weight: 800;
  font-size: 1.2rem;
  transition:
    background-color 0.2s ease,
    transform 0.2s ease;
  width: 100%;
  text-align: center;
  box-sizing: border-box;
  text-transform: uppercase;
  letter-spacing: 1px;
}

.btn-primary:hover {
  background-color: #b91c1c;
  transform: scale(1.02);
}
</style>
