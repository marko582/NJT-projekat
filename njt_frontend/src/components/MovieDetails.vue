<template>
  <div class="container" v-if="movie">
    <h1>{{ movie.title }}</h1>
    <img :src="getImage(movie.title)" :alt="movie.title" />

    <div class="info">
      <p><strong>Opis:</strong> {{ movie.description }}</p>
      <p><strong>Žanr:</strong> {{ movie.genre }}</p>
      <p><strong>Godina:</strong> {{ movie.releaseYear }}</p>
      <p><strong>Reažiser:</strong> {{ movie.director }}</p>
      <p><strong>Trajanje:</strong> {{ movie.duration }} min</p>
    </div>

    <CommentSection :movieId="movie.id" />
  </div>

  <div v-else>
    <p>Sistem ne može da učita detalje o filmu...</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import CommentSection from "@/components/CommentSection.vue";

const route = useRoute();
const movie = ref(null);

const loadMovie = async () => {
  try {
    const res = await fetch(
      `http://localhost:8080/api/movies/${route.params.id}`
    );
    if (!res.ok) throw new Error("Greska pri ucitavanju filma");
    movie.value = await res.json();
  } catch (err) {
    console.error(err);
  }
};

const getImage = (title) => {
  const fileName = title.toLowerCase().replace(/\s+/g, "-");
  return new URL(`../assets/${fileName}.jpg`, import.meta.url).href;
};

onMounted(() => loadMovie());
</script>

<style scoped>
.container {
  width: 900px;
  margin: 0 auto;
  text-align: center;
  background-color: #240b36;
}
img {
  width: 300px;
  height: 450px;
  margin-bottom: 20px;
}
.info {
  text-align: left;
  margin-bottom: 30px;
}
p {
  color: #f2e9e4;
}
h1 {
  color: #f2e9e4;
  margin-bottom: 15px;
}
</style>
