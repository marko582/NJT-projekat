<template>
  <div class="movie-card">
    <h2>{{ movie.title }}</h2>
    <div class="movie-data">
      <p>
        <strong>Godina:</strong> {{ movie.releaseYear }} |
        <strong>Žanr:</strong> {{ movie.genre }}
      </p>
      <p><strong>Režiser:</strong> {{ movie.director }}</p>
      <p><strong>Trajanje:</strong> {{ movie.duration }} min</p>
    </div>

    <img :src="getImage(movie.title)" :alt="movie.title" />
    <button class="details" @click="goToDetails">Pogledaj detalje</button>

    <div v-if="authStore.isLoggedIn" class="buttons">
      <button
        class="primary"
        @click="handleFavoriteClick"
        :disabled="isAdding"
        :class="{ active: isFavorite }"
      >
        {{ isFavorite ? "Dodato" : "Dodaj u omiljene" }}
      </button>

      <button
        class="secondary"
        @click="handleWatchlistClick"
        :disabled="isAddingWatchlist"
        :class="{ active: isInWatchlist }"
      >
        {{ isInWatchlist ? "Dodato" : "Dodaj u Watchlist" }}
      </button>
    </div>

    <p v-else>Prijavite se da dodate u omiljene ili u watchlist</p>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from "vue";
import { useAuthStore } from "@/stores/user";
import { useRouter } from "vue-router";

const props = defineProps({
  movie: Object,
});

const authStore = useAuthStore();
const router = useRouter();

const isFavorite = ref(false);
const isInWatchlist = ref(false);
const isAdding = ref(false);
const isAddingWatchlist = ref(false);

const goToDetails = () => {
  router.push(`/movies/${props.movie.id}`);
};

onMounted(async () => {
  await checkIfFavorite();
  await checkIfInWatchlist();

  window.addEventListener("favoriteRemoved", (e) => {
    if (e.detail === props.movie.id) {
      isFavorite.value = false;
    }
  });
  window.addEventListener("watchlistRemoved", (e) => {
    if (e.detail === props.movie.id) {
      isInWatchlist.value = false;
    }
  });
});

watch(
  () => authStore.currentUser,
  async (newUser) => {
    if (newUser) {
      await checkIfFavorite();
      await checkIfInWatchlist();
    }
  }
);

async function checkIfFavorite() {
  if (!authStore.currentUser) return;
  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/favorites`
    );
    if (!res.ok) throw new Error("Sistem ne može da sačuva film u omiljene.");
    const favorites = await res.json();
    isFavorite.value = favorites.some((f) => f.id === props.movie.id);
  } catch (err) {
    console.error(err);
  }
}

async function checkIfInWatchlist() {
  if (!authStore.currentUser) return;
  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/watchlist`
    );
    if (!res.ok) throw new Error("Sistem ne može da sačuva film u watchlist.");
    const watchlist = await res.json();
    isInWatchlist.value = watchlist.some((f) => f.id === props.movie.id);
  } catch (err) {
    console.error(err);
  }
}

async function addMovie(type) {
  if (!authStore.currentUser) return;
  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${authStore.currentUser.id}/${type}/${props.movie.id}`,
      { method: "POST" }
    );
    if (!res.ok) throw new Error(`Sistem ne može da sačuva film u omiljene.`);
  } catch (err) {
    console.error(err);
    alert(`Sistem ne može da sačuva film u omiljene.`);
  }
}

async function handleFavoriteClick() {
  if (isFavorite.value) {
    alert("Sistem ne može da sačuva film u omiljene.");
    return;
  }
  alert(`Film je dodat u omiljene.`);
  isAdding.value = true;
  await addMovie("favorites");
  isFavorite.value = true;
  isAdding.value = false;
}

async function handleWatchlistClick() {
  if (isInWatchlist.value) {
    alert("Sistem ne može da sačuva film u watchlist.");
    return;
  }
  alert(`Film je dodat u watchlist.`);
  isAddingWatchlist.value = true;
  await addMovie("watchlist");
  isInWatchlist.value = true;
  isAddingWatchlist.value = false;
}

const getImage = (title) => {
  const fileName = title.toLowerCase().replace(/\s+/g, "-");
  return new URL(`../assets/${fileName}.jpg`, import.meta.url).href;
};
</script>

<style scoped>
.movie-card {
  border: 1px solid #ddd;
  padding: 16px;
  margin-bottom: 16px;
  border-radius: 8px;
  width: 300px;
  display: flex;
  flex-direction: column;
  align-items: center;
}
img {
  width: 200px;
  height: 300px;
}
.buttons {
  display: flex;
  margin-top: 10px;
}
button {
  margin-right: 8px;
  padding: 6px 12px;
  border: none;
  cursor: pointer;
  border-radius: 5px;
}
.primary {
  background-color: #9883e5;
  color: #f2e9e4;
  width: 150px;
  height: 50px;
}
.secondary {
  background-color: #2c666e;
  color: #f2e9e4;
  width: 150px;
  height: 50px;
}
.details {
  background-color: #72a1e5;
  color: #f2e9e4;
  margin: 10px 0 0 0;
  width: 150px;
  height: 35px;
}
.primary.active,
.secondary.active {
  background-color: grey;
  color: #f2e9e4;
}

p {
  margin: 5px;
  color: #f2e9e4;
}
h2 {
  margin-top: 0;
  margin-bottom: 10px;
  color: #9883e5;
}
</style>
