import { useEffect, useState } from 'react';
import { getUsers } from '../../shared/api/userApi';
import Table from '../../shared/components/common/Table';
import { ROLE_LABELS } from '../../shared/constants/roles';

const statusBadge = (status) => {
  const map = { PENDING: 'badge-pending', APPROVED: 'badge-approved', REJECTED: 'badge-rejected' };
  return <span className={`badge ${map[status] || ''}`}>{status}</span>;
};

export default function UserListPage() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    getUsers()
      .then((res) => setUsers(res.data))
      .catch((err) => alert(err.response?.data?.message || '사용자 목록을 불러오지 못했습니다.'));
  }, []);

  const columns = [
    { key: 'userId', label: '아이디' },
    { key: 'name', label: '이름' },
    { key: 'department', label: '학과/부서' },
    { key: 'email', label: '이메일' },
    { key: 'phone', label: '전화번호' },
    { key: 'role', label: '권한', render: (r) => ROLE_LABELS[r.role] || r.role },
    { key: 'status', label: '상태', render: (r) => statusBadge(r.status) },
  ];

  return (
    <div>
      <div className="page-header"><div className="page-title">사용자관리</div></div>
      <Table columns={columns} data={users} emptyText="등록된 사용자가 없습니다." />
    </div>
  );
}
