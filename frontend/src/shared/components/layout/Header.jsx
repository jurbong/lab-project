import { useNavigate } from 'react-router-dom';
import authStore from '../../../store/authStore';

export default function Header() {
  const navigate = useNavigate();
  const userName = authStore.getUserName();

  const handleLogout = () => {
    authStore.clearAuth();   // localStorage 전체 삭제
    navigate('/login');
  };

  return (
    <header className="header">
      <div className="header-title">연구실 안전관리 시스템</div>
      <div className="header-right">
        <span className="muted">{userName ? `${userName} 님` : ''}</span>
        <button className="btn btn-secondary btn-sm" onClick={handleLogout}>로그아웃</button>
      </div>
    </header>
  );
}
