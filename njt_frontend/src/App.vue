<template>
  <div id="app">
    <Navbar/>
    <router-view />
  </div>
</template>

<script>
import Navbar from './components/Navbar.vue'
import { useAuthStore } from '@/stores/user'
import { onMounted } from 'vue';
export default {
  components: { Navbar },
  name: 'App'
}

onMounted(() => {
const auth = useAuthStore()
auth.init()
})

</script>

<style>
#app {
  font-family: Arial, sans-serif;
  margin: 0;
  display: block;
  justify-items: center;
  height: 100vh;
  width: 100%;
  box-sizing: border-box;

}
</style>
