import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getInspectionForms } from '../../shared/api/inspectionApi';
import authStore from '../../store/authStore';

export default function InspectionListPage() {
  const navigate = useNavigate();
  const [items, setItems] = useState([]);
  const admin = authStore.isAdmin();

  useEffect(() => {
    getInspectionForms()
      .then((res) => setItems(res.data))
      .catch((err) => alert(err.response?.data?.message || '점검 양식 목록을 불러오지 못했습니다.'));
  }, []);

  return (
    <div>
      <div className="page-header">
        <div className="page-title">점검관리</div>
        {admin && <button className="btn btn-primary" onClick={() => navigate('/inspections/register')}>점검 양식 등록</button>}
      </div>
      <table className="table">
        <thead>
          <tr><th>양식명</th><th>점검 유형</th><th>설명</th><th>파일</th></tr>
        </thead>
        <tbody>
          {items.length === 0 ? (
            <tr><td colSpan={4} className="muted">등록된 점검 양식이 없습니다.</td></tr>
          ) : (
            items.map((f) => (
              <tr key={f.id}>
                <td>{f.formName}</td>
                <td>{f.inspectionType}</td>
                <td>{f.description}</td>
                <td>{f.filePath ? <a href={f.filePath} target="_blank" rel="noreferrer">파일 보기</a> : '-'}</td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
