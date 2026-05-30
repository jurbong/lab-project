import { Navigate, Outlet } from 'react-router-dom';
import { isAuthenticated } from '../utils/auth';

// localStorage 에 accessToken 이 있으면 통과, 없으면 /login 으로 이동
export default function ProtectedRoute() {
  return isAuthenticated() ? <Outlet /> : <Navigate to="/login" replace />;
}
