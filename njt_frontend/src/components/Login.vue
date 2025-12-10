<template>
  <div class="container">
    <h1>Prijava</h1>
    <form @submit.prevent="handleLogin">
      <input type="text" v-model="username" placeholder="Username" required />
      <input
        type="password"
        v-model="password"
        placeholder="Password"
        required
      />
      <button class="primary" type="submit">Prijavite se</button>
    </form>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { useRouter } from "vue-router";
import { useAuthStore } from "@/stores/user";

const username = ref("");
const password = ref("");
const router = useRouter();
const authStore = useAuthStore();

const handleLogin = async () => {
  try {
    const response = await fetch("http://localhost:8080/api/auth/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        username: username.value,
        password: password.value,
      }),
    });

    if (!response.ok) {
      alert("Korisničko ime ili lozinka nisu ispravni.");
      username.value = "";
      password.value = "";
      return;
    }

    const data = await response.json();

    authStore.login(data);

    username.value = "";
    password.value = "";
    router.push("/movies");
  } catch (error) {
    alert("Korisničko ime ili lozinka nisu ispravni.");
  }
};
</script>

<style scoped>
.container {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 400px;
  margin: 5rem auto;
  padding: 2rem;
  background: #240b36;
  color: #f2e9e4;
  border-radius: 10px;
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
  text-align: center;
  font-family: "Segoe UI", sans-serif;
}

h1 {
  margin-bottom: 1.5rem;
  color: #f2e9e4;
}

input {
  display: block;
  width: 100%;
  padding: 0.8rem;
  margin-bottom: 1rem;
  border: none;
  border-radius: 5px;
}

button.primary {
  width: 100%;
  padding: 0.8rem;
  background: linear-gradient(90deg, #928dab, #2c666e);
  border: none;
  border-radius: 5px;
  color: #fff;
  font-weight: bold;
  cursor: pointer;
  transition: 0.3s;
}

button.primary:hover {
  background: linear-gradient(90deg, #2c666e, #928dab);
}

form {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  width: 350px;
}
</style>
