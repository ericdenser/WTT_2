<template>
  <header class="main-header" :class="'glass-header-dark'">
    <div class="container header-content">
      <div class="logo" :class="''">Mack<span class="red-text">Leaps</span> HQ</div>
      <div>
        <slot></slot>
      </div>
    </div>
  </header>
</template>

<style scoped>
.main-header {
  padding: 15px 0;
  position: sticky;
  top: 0;
  z-index: 100;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.glass-header-dark {
  background: rgba(0, 0, 0, 0.5);
  backdrop-filter: blur(16px);
  -webkit-backdrop-filter: blur(16px);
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
.red-text {
  color: #dc2626;
}
.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  width: 100%;
}
</style>
