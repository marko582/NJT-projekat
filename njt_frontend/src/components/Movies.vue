<template>
  <div class="container">
    <h1>Filmovi</h1>
    <input
      class="search"
      type="text"
      v-model="searchQuery"
      placeholder="Pretrazite filmove..."
      @input="fetchMovies"
    />
    <div class="movies">
      <template v-if="filteredMovies.length > 0">
        <MovieCard
          v-for="movie in filteredMovies"
          :key="movie.id"
          :movie="movie"
          @favorite="addFavorite"
          @watchlist="addWatchlist"
        />
      </template>
      <p v-else class="no-movies">
        Sistem nije pronašao filmove po zadatom kriterijumu.
      </p>
    </div>
  </div>
</template>

<style>
.container {
  width: 1150px;
  padding: 20px;
  background-color: #240b36;
  color: #f2e9e4;
  border-radius: 8px;
  box-shadow: 0 3px 8px rgba(0, 0, 0, 0.1);
}
.movies {
  display: flex;
  flex-direction: row;
  flex-wrap: wrap;
  gap: 25px;
  align-content: center;
  justify-content: center;
}
</style>

<script>
import MovieCard from "./MovieCard.vue";

export default {
  components: { MovieCard },
  data() {
    return {
      movies: [],
      searchQuery: "",
    };
  },
  computed: {
    filteredMovies() {
      if (!this.searchQuery) return this.movies;
      return this.movies.filter((m) =>
        m.title.toLowerCase().includes(this.searchQuery.toLowerCase())
      );
    },
  },
  mounted() {
    this.fetchMovies();
  },
  methods: {
    async fetchMovies() {
      const res = await fetch("http://localhost:8080/api/movies");
      this.movies = await res.json();
    },
  },
};
</script>
