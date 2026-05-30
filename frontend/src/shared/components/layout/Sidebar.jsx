import { NavLink } from 'react-router-dom';
import authStore from '../../../store/authStore';

const menus = [
  { to: '/users', label: '사용자관리', adminOnly: true, end: true },
  { to: '/users/approval', label: '가입승인', adminOnly: true },
  { to: '/laboratories', label: '연구실관리', adminOnly: false },
  { to: '/chemicals', label: '화학물질관리', adminOnly: false },
  { to: '/wastes', label: '폐기물관리', adminOnly: false },
  { to: '/inspections', label: '점검관리', adminOnly: false },
  { to: '/educations', label: '안전교육관리', adminOnly: false },
];

export default function Sidebar() {
  const admin = authStore.isAdmin();

  return (
    <aside className="sidebar">
      <div className="sidebar-title">LAB SAFETY</div>
      <nav className="menu">
        {menus
          .filter((m) => !m.adminOnly || admin)
          .map((m) => (
            <NavLink
              key={m.to}
              to={m.to}
              end={m.end || false}
              className={({ isActive }) => `menu-item ${isActive ? 'active' : ''}`}
            >
              {m.label}
            </NavLink>
          ))}
      </nav>
    </aside>
  );
}
