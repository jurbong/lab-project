import { useEffect, useState } from 'react';
import { getPendingUsers, approveUser } from '../../shared/api/userApi';
import { ROLE_OPTIONS } from '../../shared/constants/roles';

export default function UserApprovalPage() {
  const [users, setUsers] = useState([]);
  const [selectedRoles, setSelectedRoles] = useState({});

  const load = () => {
    getPendingUsers()
      .then((res) => setUsers(res.data))
      .catch((err) => alert(err.response?.data?.message || '승인 대기 목록을 불러오지 못했습니다.'));
  };

  useEffect(() => { load(); }, []);

  const handleRoleChange = (id, role) => setSelectedRoles({ ...selectedRoles, [id]: role });

  const handleApprove = async (id) => {
    const role = selectedRoles[id];
    if (!role) {
      alert('부여할 권한을 선택하세요.');
      return;
    }
    try {
      await approveUser(id, { role });
      alert('승인이 완료되었습니다.');
      load();
    } catch (err) {
      alert(err.response?.data?.message || '승인에 실패했습니다.');
    }
  };

  return (
    <div>
      <div className="page-header"><div className="page-title">가입승인</div></div>
      <table className="table">
        <thead>
          <tr>
            <th>아이디</th><th>이름</th><th>학과/부서</th><th>이메일</th><th>전화번호</th><th>권한 부여</th><th>승인</th>
          </tr>
        </thead>
        <tbody>
          {users.length === 0 ? (
            <tr><td colSpan={7} className="muted">승인 대기 중인 사용자가 없습니다.</td></tr>
          ) : (
            users.map((u) => (
              <tr key={u.id}>
                <td>{u.userId}</td>
                <td>{u.name}</td>
                <td>{u.department}</td>
                <td>{u.email}</td>
                <td>{u.phone}</td>
                <td>
                  <select
                    className="form-control"
                    value={selectedRoles[u.id] || ''}
                    onChange={(e) => handleRoleChange(u.id, e.target.value)}
                  >
                    <option value="">선택</option>
                    {ROLE_OPTIONS.map((o) => <option key={o.value} value={o.value}>{o.label}</option>)}
                  </select>
                </td>
                <td>
                  <button className="btn btn-primary btn-sm" onClick={() => handleApprove(u.id)}>승인</button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
