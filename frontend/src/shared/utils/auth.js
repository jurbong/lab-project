const TOKEN_KEY = 'accessToken';
const USER_ID_KEY = 'userId';
const USER_NAME_KEY = 'userName';
const USER_ROLE_KEY = 'userRole';

// 로그인 응답 { accessToken, userId, name, role } 저장
export function setAuth({ accessToken, userId, name, role }) {
  localStorage.setItem(TOKEN_KEY, accessToken);
  localStorage.setItem(USER_ID_KEY, userId);
  localStorage.setItem(USER_NAME_KEY, name);
  localStorage.setItem(USER_ROLE_KEY, role);
}

export function clearAuth() {
  localStorage.clear();
}

export function getToken() {
  return localStorage.getItem(TOKEN_KEY);
}

export function getUserId() {
  return localStorage.getItem(USER_ID_KEY);
}

export function getUserName() {
  return localStorage.getItem(USER_NAME_KEY);
}

export function getUserRole() {
  return localStorage.getItem(USER_ROLE_KEY);
}

export function isAuthenticated() {
  return !!getToken();
}

export function isAdmin() {
  const role = getUserRole();
  return role === 'SYSTEM_ADMIN' || role === 'LAB_ADMIN';
}
