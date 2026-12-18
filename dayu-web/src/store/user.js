import { reactive } from 'vue'

export const userState = reactive({
  user: JSON.parse(localStorage.getItem('dayu_user') || 'null')
})

export function setUser(user) {
  userState.user = user
  localStorage.setItem('dayu_user', JSON.stringify(user))
}

export function logoutUser() {
  userState.user = null
  localStorage.removeItem('dayu_user')
}
