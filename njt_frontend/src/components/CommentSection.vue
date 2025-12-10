<template>
  <div class="">
    <h3>Komentari i Ocene</h3>

    <div v-if="authStore.isLoggedIn" class="rating-comment-container">
      <div class="comment-container">
        <textarea
          v-model="text"
          placeholder="Dodajte Vaš komentar..."
          class="input"
          style="width: 100%; height: 100px"
        ></textarea>
        <button class="btn" @click="postComment">Postavi komentar</button>
      </div>

      <div class="rating-container">
        <select v-model="rating" class="input">
          <option v-for="n in 5" :key="n" :value="n">{{ n }}</option>
        </select>
        <button class="btn" @click="postRating">Oceni</button>
      </div>
    </div>

    <p v-else>Prijavite se da biste mogli da komentarišete i ocenjujete.</p>

    <div class="rating-comment-container2">
      <div class="comments">
        <h4>Komentari:</h4>
        <ul>
          <li v-for="c in comments" :key="c.id">
            <strong>{{ c.username }}</strong
            >: {{ c.text }}
          </li>
        </ul>
      </div>

      <div class="ratings">
        <h4>Ocene:</h4>
        <ul>
          <li v-for="r in ratings" :key="r.id">
            {{ r.username }}: {{ r.value }}
          </li>
        </ul>

        <p v-if="averageRating !== null" class="avg-rating">
          Prosečna ocena: {{ averageRating.toFixed(2) }}
        </p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from "vue";
import { useAuthStore } from "@/stores/user";

const props = defineProps({ movieId: Number });
const authStore = useAuthStore();

const comments = ref([]);
const ratings = ref([]);
const text = ref("");
const rating = ref(5);

const averageRating = computed(() => {
  if (!ratings.value.length) return null;
  const sum = ratings.value.reduce((acc, r) => acc + r.value, 0);
  return sum / ratings.value.length;
});

const loadComments = async () => {
  try {
    const res = await fetch(
      `http://localhost:8080/api/movies/${props.movieId}/comments`
    );
    comments.value = await res.json();
  } catch (err) {
    console.error(err);
  }
};

const loadRatings = async () => {
  try {
    const res = await fetch(
      `http://localhost:8080/api/movies/${props.movieId}/ratings`
    );
    ratings.value = await res.json();
  } catch (err) {
    console.error(err);
  }
};

const postComment = async () => {
  if (!authStore.isLoggedIn) return;
  const username = authStore.currentUser.username;

  try {
    await fetch(
      `http://localhost:8080/api/movies/${
        props.movieId
      }/comment?username=${username}&text=${encodeURIComponent(text.value)}`,
      { method: "POST" }
    );
    text.value = "";
    loadComments();
    alert("Komentar je uspešno dodat.");
  } catch (err) {
    console.error(err);
    alert("Sistem ne može da zapamti komentar.");
  }
};

const postRating = async () => {
  if (!authStore.isLoggedIn) return;
  const username = authStore.currentUser.username;

  try {
    await fetch(
      `http://localhost:8080/api/movies/${props.movieId}/rate?username=${username}&value=${rating.value}`,
      { method: "POST" }
    );
    rating.value = 5;
    await loadRatings();
    alert("Vaša ocena je uspešno zabeležena.");
  } catch (err) {
    console.error(err);
    alert("Sistem ne može da zapamti ocenu filma.");
  }
};

onMounted(() => {
  loadComments();
  loadRatings();
});
</script>

<style scoped>
.rating-comment-container {
  display: flex;
  flex-direction: row;
  justify-content: space-evenly;
  gap: 30px;
}
.rating-comment-container2 {
  display: flex;
  flex-direction: row;
  justify-content: space-evenly;
  color: #72a1e5;
}
.rating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.comment-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.input {
  border: 1px solid #f2e9e4;
  padding: 6px 10px;
  border-radius: 4px;
  width: 60px;
}
.btn {
  padding: 6px 12px;
  background-color: #2d8cf0;
  color: white;
  border-radius: 4px;
  border: none;
  cursor: pointer;
  margin-bottom: 15px;
  margin-top: 10px;
}
.btn:hover {
  background-color: #1a6ed8;
}
h3,
h4 {
  color: #2c666e;
}

li {
  width: 400px;
}

.avg-rating {
  margin-top: 10px;
  font-weight: bold;
  color: #72a1e5;
  font-size: 1.1rem;
}
</style>
