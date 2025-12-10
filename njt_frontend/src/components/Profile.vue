<template>
  <div class="container" v-if="user">
    <h1>Profil</h1>
    <hr />

    <div v-if="!isEditing" class="profile-info">
      <p><strong>Ime:</strong> {{ user.firstName }}</p>
      <p><strong>Prezime:</strong> {{ user.lastName }}</p>
      <p><strong>Username:</strong> {{ user.username }}</p>
      <p><strong>Email:</strong> {{ user.email }}</p>

      <button class="edit-btn" @click="startEditing">Izmeni profil</button>
    </div>

    <div v-else class="edit-form">
      <label>Ime:</label>
      <input v-model="editableUser.firstName" type="text" />

      <label>Prezime:</label>
      <input v-model="editableUser.lastName" type="text" />

      <label>Username:</label>
      <input v-model="editableUser.username" type="text" />

      <label>Email:</label>
      <input v-model="editableUser.email" type="email" />

      <hr />

      <label>Stara lozinka:</label>
      <input v-model="passwordData.oldPassword" type="password" />

      <label>Nova lozinka:</label>
      <input v-model="passwordData.newPassword" type="password" />

      <label>Potvrdi novu lozinku:</label>
      <input v-model="passwordData.confirmPassword" type="password" />

      <div class="buttons">
        <button class="save-btn" @click="saveChanges">Sačuvaj izmene</button>
        <button class="cancel-btn" @click="cancelEditing">Otkaži</button>
      </div>
    </div>

    <div v-if="!isEditing" class="movies">
      <Favorites />
      <Watchlist />
    </div>
  </div>

  <div v-else class="container">
    <h2>Niste ulogovani!</h2>
  </div>
</template>

<script setup>
import { computed, ref, onMounted } from "vue";
import { useAuthStore } from "@/stores/user";
import Watchlist from "./Watchlist.vue";
import Favorites from "./Favorites.vue";

const authStore = useAuthStore();
const user = computed(() => authStore.currentUser);

const isEditing = ref(false);
const editableUser = ref({});
const passwordData = ref({
  oldPassword: "",
  newPassword: "",
  confirmPassword: "",
});

const startEditing = () => {
  editableUser.value = { ...user.value };
  passwordData.value = {
    oldPassword: "",
    newPassword: "",
    confirmPassword: "",
  };
  isEditing.value = true;
};

const cancelEditing = () => {
  isEditing.value = false;
};

const saveChanges = async () => {
  if (passwordData.value.newPassword || passwordData.value.confirmPassword) {
    if (passwordData.value.newPassword !== passwordData.value.confirmPassword) {
      alert("Nova lozinka i potvrda lozinke se ne poklapaju!");
      return;
    }
  }

  try {
    const res = await fetch(
      `http://localhost:8080/api/users/${user.value.id}`,
      {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          ...editableUser.value,
          oldPassword: passwordData.value.oldPassword || null,
          newPassword: passwordData.value.newPassword || null,
        }),
      }
    );

    if (!res.ok) throw new Error("Sistem ne može da izvrši izmenu podataka.");

    const updatedUser = await res.json();
    authStore.currentUser = updatedUser;
    localStorage.setItem("currentUser", JSON.stringify(updatedUser));

    isEditing.value = false;
    alert("Podaci su uspešno izmenjeni.");
  } catch (err) {
    console.error(err);
    alert("Sistem ne može da izvrši izmenu podataka.");
  }
};

onMounted(async () => {
  if (user.value && user.value.id) {
    try {
      const res = await fetch(
        `http://localhost:8080/api/users/${user.value.id}`
      );
      if (res.ok) {
        const updatedUser = await res.json();
        authStore.currentUser = updatedUser;
      }
    } catch (err) {
      console.error("Greška pri učitavanju korisnika:", err);
    }
  }
});
</script>

<style scoped>
.container {
  width: 1150px;
  height: 100%;
}

.profile-info,
.edit-form {
  width: 350px;
  margin: 20px auto;
  display: flex;
  flex-direction: column;
  background-color: #240b36;
  color: #f2e9e4;
  padding: 20px;
  border-radius: 12px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.3);
}

label {
  margin-top: 10px;
  color: #72a1e5;
}

input {
  padding: 8px;
  border-radius: 6px;
  border: none;
  margin-top: 4px;
}

.edit-btn,
.save-btn,
.cancel-btn {
  margin-top: 15px;
  padding: 10px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  color: #f2e9e4;
}

.edit-btn {
  background-color: #72a1e5;
}

.save-btn {
  background-color: #2c666e;
}

.cancel-btn {
  background-color: #a83232;
}

.buttons {
  display: flex;
  justify-content: space-between;
  margin-top: 15px;
}

.movies {
  display: flex;
  flex-direction: row;
}

h1 {
  color: #f2e9e4;
  padding: 0 30px;
}
strong {
  color: #72a1e5;
}
p {
  padding: 0 30px;
}
</style>
