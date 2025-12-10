<template>
  <nav class="navbar">
    <div class="nav-links">
      <RouterLink to="/movies">Filmovi</RouterLink>

      <template v-if="!auth.isLoggedIn">
        <RouterLink to="/login">Prijava</RouterLink>
        <RouterLink to="/register">Registracija</RouterLink>
      </template>

      <template v-else>
        <RouterLink to="/profile">Profil</RouterLink>
        <RouterLink @click="handleLogout" to="/#">Odjava</RouterLink>
      </template>
    </div>
  </nav>
</template>

<script setup>
import { useAuthStore } from "../stores/user";
import { storeToRefs } from "pinia";
import { useRouter } from "vue-router";

const auth = useAuthStore();
const router = useRouter();

const { isLoggedIn, currentUser } = storeToRefs(auth);

const handleLogout = () => {
  auth.logout();
  router.push("/login");
  alert("Uspešno ste se odjavili.");
};
</script>

<style scoped>
.navbar {
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 1rem 2rem;
  background: linear-gradient(90deg, #240b36, #2c666e);
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.3);

  border-radius: 0 0 15px 15px;
  color: #f2e9e4;
  font-family: "Segoe UI";
  font-size: 2rem;
}

.logo {
  font-size: 1.8rem;
  font-weight: bold;
  letter-spacing: 1px;
}

.nav-links {
  display: flex;
  gap: 2rem;
}

.nav-links a {
  color: #f2e9e4;
  text-decoration: none;
  font-weight: 500;
  position: relative;
  transition: 0.3s;
}

.nav-links a::after {
  content: "";
  position: absolute;
  width: 0;
  height: 2px;
  background: #f2e9e4;
  left: 0;
  bottom: -4px;
  transition: 0.3s;
}

.nav-links a:hover::after {
  width: 100%;
}

.nav-links a:hover {
  color: #9883e5;
}
</style>
