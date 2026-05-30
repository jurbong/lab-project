import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getEducationVideos } from '../../shared/api/educationApi';
import authStore from '../../store/authStore';

export default function EducationListPage() {
  const navigate = useNavigate();
  const [items, setItems] = useState([]);
  const admin = authStore.isAdmin();

  useEffect(() => {
    getEducationVideos()
      .then((res) => setItems(res.data))
      .catch((err) => alert(err.response?.data?.message || '교육 영상 목록을 불러오지 못했습니다.'));
  }, []);

  return (
    <div>
      <div className="page-header">
        <div className="page-title">안전교육관리</div>
        {admin && <button className="btn btn-primary" onClick={() => navigate('/educations/register')}>교육 영상 등록</button>}
      </div>
      <table className="table">
        <thead>
          <tr><th>제목</th><th>교육 분류</th><th>설명</th><th>시청</th></tr>
        </thead>
        <tbody>
          {items.length === 0 ? (
            <tr><td colSpan={4} className="muted">등록된 교육 영상이 없습니다.</td></tr>
          ) : (
            items.map((v) => (
              <tr key={v.id}>
                <td>{v.title}</td>
                <td>{v.educationType}</td>
                <td>{v.description}</td>
                <td><button className="btn btn-secondary btn-sm" onClick={() => navigate(`/educations/${v.id}/play`)}>시청</button></td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
