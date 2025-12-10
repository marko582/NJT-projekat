import { createRouter, createWebHistory } from "vue-router";
import Login from "@/components/Login.vue";
import Register from "@/components/Register.vue";
import Movies from "@/components/Movies.vue";
import Profile from "@/components/Profile.vue";
import MovieDetails from "@/components/MovieDetails.vue";

const routes = [
  { path: "/", redirect: "/movies" },
  { path: "/login", component: Login },
  { path: "/register", component: Register },
  { path: "/movies", component: Movies },
  { path: "/profile", component: Profile },
  {
    path: "/movies/:id",
    name: "MovieDetails",
    component: MovieDetails,
    props: true,
  },
];

export default createRouter({
  history: createWebHistory(),
  routes,
});
