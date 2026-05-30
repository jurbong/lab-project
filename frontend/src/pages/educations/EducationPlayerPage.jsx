import { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getEducationVideo } from '../../shared/api/educationApi';

export default function EducationPlayerPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [video, setVideo] = useState(null);
  const [error, setError] = useState('');

  useEffect(() => {
    getEducationVideo(id)
      .then((res) => setVideo(res.data))
      .catch((err) => setError(err.response?.data?.message || '동영상 정보를 불러올 수 없습니다.'));
  }, [id]);

  if (error) {
    return (
      <div>
        <div className="page-header"><div className="page-title">교육 동영상</div></div>
        <div className="card error-box">{error}</div>
        <div className="btn-row">
          <button className="btn btn-secondary" onClick={() => navigate('/educations')}>목록으로</button>
        </div>
      </div>
    );
  }

  if (!video) return <div className="muted">불러오는 중...</div>;

  return (
    <div>
      <div className="page-header">
        <div className="page-title">{video.title}</div>
        <button className="btn btn-secondary" onClick={() => navigate('/educations')}>목록으로</button>
      </div>
      <div className="card">
        <video controls width="100%" src={video.filePath} style={{ borderRadius: 8, background: '#000' }}>
          브라우저가 video 태그를 지원하지 않습니다.
        </video>
        <div className="detail-row mt-16"><div className="detail-label">교육 분류</div><div>{video.educationType}</div></div>
        <div className="detail-row"><div className="detail-label">설명</div><div>{video.description || '-'}</div></div>
        <div className="detail-row"><div className="detail-label">파일 경로</div><div className="muted">{video.filePath}</div></div>
      </div>
    </div>
  );
}
