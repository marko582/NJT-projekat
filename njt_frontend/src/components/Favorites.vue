<template>
  <div class="container">
    <h1>Omiljeni filmovi</h1>
    <hr />
    <ul v-if="favorites.length > 0">
      <li v-for="movie in favorites" :key="movie.id" class="favorite-item">
        <span>{{ movie.title }}</span>
        <button @click="removeFromFavorites(movie.id)" class="remove-btn">
          Obriši
        </button>
      </li>
    </ul>

    <p v-else>Ne postoje omiljeni filmovi.</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useAuthStore } from "@/stores/user";

const favorites = ref([]);
const authStore = useAuthStore();

onMounted(() => loadFavorites());

async function loadFavorites() {
  if (!authStore.currentUser?.id) return;
  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/favorites`
    );
    if (!res.ok) throw new Error("Greška prilikom ucitavanja.");
    favorites.value = await res.json();
  } catch (error) {
    console.error(error);
  }
}

async function removeFromFavorites(movieId) {
  if (!authStore.currentUser?.id) return;

  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/favorites/${movieId}`,
      { method: "DELETE" }
    );

    if (res.ok) {
      favorites.value = favorites.value.filter((m) => m.id !== movieId);
      alert("Film je uklonjen iz omiljenih.");
      window.dispatchEvent(
        new CustomEvent("favoriteRemoved", { detail: movieId })
      );
    } else {
      alert("Sistem ne može da obriše film iz omiljenih.");
    }
  } catch (error) {
    alert("Sistem ne može da obriše film iz omiljenih.");
    console.log(error);
  }
}
</script>

<style scoped>
.container {
  max-width: 500px;
  margin: 20px auto;
  background-color: #240b36;
  color: #f2e9e4;
}
span {
  color: #f2e9e4;
}
li {
  width: 400px;
}

.favorite-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  padding: 6px 10px;
  background: #72a1e5;
  border-radius: 8px;
}

.remove-btn {
  background: #e63946;
  color: #f2e9e4;
  border: none;
  padding: 6px 10px;
  border-radius: 6px;
  cursor: pointer;
}

.remove-btn:hover {
  background: #d62828;
}
</style>
