import {
  setAuth,
  clearAuth,
  getToken,
  getUserId,
  getUserName,
  getUserRole,
  isAuthenticated,
  isAdmin,
} from '../shared/utils/auth';

// localStorage 기반 로그인 정보 관리 스토어
export const authStore = {
  setAuth,
  clearAuth,
  getToken,
  getUserId,
  getUserName,
  getUserRole,
  isAuthenticated,
  isAdmin,
};

export default authStore;
