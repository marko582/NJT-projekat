import { defineStore } from 'pinia'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    isLoggedIn: false,
    currentUser: null
  }),
  actions: {
    login(user) {
      this.isLoggedIn = true
      this.currentUser = user
      localStorage.setItem('currentUser', JSON.stringify(user))
    },
    logout() {
      this.isLoggedIn = false
      this.currentUser = null
      localStorage.removeItem('currentUser')
    },
    init() {
      const savedUser = localStorage.getItem('currentUser')
      if (savedUser) {
        this.isLoggedIn = true
        this.currentUser = JSON.parse(savedUser)
      }
    }
  }
})