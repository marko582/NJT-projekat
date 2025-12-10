<template>
  <div class="container">
    <h1>Watchlist</h1>
    <hr />
    <ul v-if="watchlist.length > 0">
      <li v-for="movie in watchlist" :key="movie.id" class="watchlist-item">
        <span>{{ movie.title }}</span>
        <button @click="removeFromWatchlist(movie.id)" class="remove-btn">
          Obriši
        </button>
      </li>
    </ul>

    <p v-else>Nema filmova u watchlisti.</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useAuthStore } from "@/stores/user";

const watchlist = ref([]);
const authStore = useAuthStore();

onMounted(() => loadWatchlist());

async function loadWatchlist() {
  if (!authStore.currentUser?.id) return;
  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/watchlist`
    );
    if (!res.ok) throw new Error("Greška prilikom ucitavanja.");
    watchlist.value = await res.json();
  } catch (error) {
    console.error(error);
  }
}

async function removeFromWatchlist(movieId) {
  if (!authStore.currentUser?.id) return;

  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/watchlist/${movieId}`,
      { method: "DELETE" }
    );

    if (res.ok) {
      watchlist.value = watchlist.value.filter((m) => m.id !== movieId);
      alert("Film je uklonjen iz watchliste.");
      window.dispatchEvent(
        new CustomEvent("watchlistRemoved", { detail: movieId })
      );
    } else {
      alert("Sistem ne može da obriše film iz watchliste.");
    }
  } catch (error) {
    alert("Sistem ne može da obriše film iz watchliste.");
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
.watchlist-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  padding: 6px 10px;
  background: #2c666e;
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
