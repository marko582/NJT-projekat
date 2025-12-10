<template>
  <div class="container">
    <h1>Registracija</h1>
    <form @submit.prevent="register">
      <input type="text" v-model="firstName" placeholder="Ime" required />
      <input type="text" v-model="lastName" placeholder="Prezime" required />
      <input type="text" v-model="username" placeholder="Username" required />
      <input type="email" v-model="email" placeholder="Email" required />
      <input
        type="password"
        v-model="password"
        placeholder="Password"
        required
      />
      <button class="primary" type="submit">Registruj se</button>
    </form>
  </div>
</template>
<script>
export default {
  data() {
    return {
      firstName: "",
      lastName: "",
      username: "",
      email: "",
      password: "",
    };
  },
  methods: {
    async register() {
      try {
        const response = await fetch(
          "http://localhost:8080/api/auth/register",
          {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
              firstName: this.firstName,
              lastName: this.lastName,
              username: this.username,
              email: this.email,
              password: this.password,
            }),
          }
        );
        if (!response.ok) {
          const errorData = await response.json();
          if (errorData.message && errorData.message.includes("exists")) {
            alert("Sistem ne može da kreira nalog - korisnik već postoji.");
          }
          return;
        }

        alert("Registracija je uspešno obavljena.");
        this.$router.push("/login");
      } catch (error) {
        console.error(error);
        alert("Sistem ne može da kreira nalog - korisnik već postoji.");
      }
    },
  },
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
  width: 350px;
}
</style>
