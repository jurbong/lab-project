import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getLaboratories } from '../../shared/api/laboratoryApi';

export default function LaboratoryListPage() {
  const navigate = useNavigate();
  const [labs, setLabs] = useState([]);

  useEffect(() => {
    getLaboratories()
      .then((res) => setLabs(res.data))
      .catch((err) => alert(err.response?.data?.message || '연구실 목록을 불러오지 못했습니다.'));
  }, []);

  return (
    <div>
      <div className="page-header">
        <div className="page-title">연구실관리</div>
        <button className="btn btn-primary" onClick={() => navigate('/laboratories/register')}>연구실 등록</button>
      </div>
      <table className="table">
        <thead>
          <tr><th>연구실명</th><th>학과/부서</th><th>책임자</th><th>위치</th><th>유형</th></tr>
        </thead>
        <tbody>
          {labs.length === 0 ? (
            <tr><td colSpan={5} className="muted">등록된 연구실이 없습니다.</td></tr>
          ) : (
            labs.map((lab) => (
              <tr key={lab.id} className="clickable" onClick={() => navigate(`/laboratories/${lab.id}`)}>
                <td>{lab.labName}</td>
                <td>{lab.department}</td>
                <td>{lab.managerName || '-'}</td>
                <td>{lab.location}</td>
                <td>{lab.labType}</td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
