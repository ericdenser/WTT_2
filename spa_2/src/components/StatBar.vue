<script setup lang="ts">
const props = defineProps<{
  label: string
  value: string | number
  color: string
}>()

// Movemos a função de transparência para cá, pois só a barra usa isso agora
const getAlphaColor = (hex: string, alpha: string) => `${hex}${alpha}`
</script>

<template>
  <div class="stat-item">
    <div class="stat-header">
      <span class="stat-name">
        <span class="bracket" :style="{ color: color }">⟨</span>
        {{ label.toUpperCase() }}
        <span class="bracket" :style="{ color: color }">⟩</span>
      </span>
      <span
        class="stat-value-box stat-value-box-dark"
        :style="{ color: color, borderBottomColor: color }"
      >
        {{ value }}
      </span>
    </div>

    <div class="stat-bar-container stat-bar-container-dark">
      <div class="stat-bar-track"></div>
      <div
        class="stat-bar-fill"
        :style="{
          width: `${value}%`,
          backgroundColor: color,
          boxShadow: `0 0 12px ${getAlphaColor(color, '80')}`,
        }"
      ></div>
      <div class="stat-bar-segments-dark"></div>
    </div>
  </div>
</template>

<style scoped>
/* COLOQUE AQUI APENAS O CSS DAS BARRAS QUE ESTAVA NA HERO DETAIL VIEW */
.stat-item {
  width: 100%;
}
.stat-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  margin-bottom: 8px;
}
.stat-name {
  font-size: 0.9rem;
  font-weight: 700;
  color: #f1f5f9;
  letter-spacing: 1px;
}
.bracket {
  opacity: 0.8;
  font-weight: 900;
  margin: 0 2px;
}
.stat-value-box-dark {
  font-size: 1.1rem;
  font-weight: 800;
  font-family: monospace;
  background: rgba(26, 26, 26, 0.8);
  padding: 2px 8px;
  border-radius: 4px;
  border-bottom: 3px solid;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
}
.stat-bar-container-dark {
  position: relative;
  height: 14px;
  width: 100%;
  border-radius: 2px;
  overflow: hidden;
  background: #1a1a1a;
  box-shadow: inset 0 1px 3px rgba(0, 0, 0, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.05);
}
.stat-bar-fill {
  position: absolute;
  top: 0;
  left: 0;
  bottom: 0;
  border-radius: 2px;
  transition: width 1.5s cubic-bezier(0.2, 0.8, 0.2, 1);
}
.stat-bar-segments-dark {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: repeating-linear-gradient(
    90deg,
    transparent,
    transparent calc(10% - 2px),
    rgba(17, 17, 17, 0.8) calc(10% - 2px),
    rgba(17, 17, 17, 0.8) 10%
  );
  z-index: 2;
}
</style>
