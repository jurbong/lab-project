import { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getLaboratory } from '../../shared/api/laboratoryApi';
import { ROLE_LABELS } from '../../shared/constants/roles';

export default function LaboratoryDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [lab, setLab] = useState(null);
  const [error, setError] = useState('');

  useEffect(() => {
    getLaboratory(id)
      .then((res) => setLab(res.data))
      .catch((err) => setError(err.response?.data?.message || '연구실 정보를 불러올 수 없습니다.'));
  }, [id]);

  if (error) {
    return (
      <div>
        <div className="page-header"><div className="page-title">연구실 상세</div></div>
        <div className="card error-box">{error}</div>
        <div className="btn-row">
          <button className="btn btn-secondary" onClick={() => navigate('/laboratories')}>목록으로</button>
        </div>
      </div>
    );
  }

  if (!lab) return <div className="muted">불러오는 중...</div>;

  return (
    <div>
      <div className="page-header">
        <div className="page-title">{lab.labName}</div>
        <button className="btn btn-secondary" onClick={() => navigate('/laboratories')}>목록으로</button>
      </div>

      <div className="card">
        <div className="detail-row"><div className="detail-label">연구실명</div><div>{lab.labName}</div></div>
        <div className="detail-row"><div className="detail-label">학과/부서</div><div>{lab.department}</div></div>
        <div className="detail-row"><div className="detail-label">위치</div><div>{lab.location}</div></div>
        <div className="detail-row"><div className="detail-label">유형</div><div>{lab.labType}</div></div>
        <div className="detail-row"><div className="detail-label">책임자</div><div>{lab.managerName || '-'}</div></div>
      </div>

      <div className="section-title">소속 구성원</div>
      <table className="table">
        <thead><tr><th>이름</th><th>학과/부서</th><th>역할</th></tr></thead>
        <tbody>
          {(!lab.members || lab.members.length === 0) ? (
            <tr><td colSpan={3} className="muted">소속 구성원이 없습니다.</td></tr>
          ) : (
            lab.members.map((m) => (
              <tr key={m.userId}>
                <td>{m.name}</td>
                <td>{m.department || '-'}</td>
                <td>{ROLE_LABELS[m.memberRole] || m.memberRole}</td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
