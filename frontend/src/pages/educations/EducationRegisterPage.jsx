import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createEducationVideo } from '../../shared/api/educationApi';

export default function EducationRegisterPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ title: '', educationType: '', filePath: '', description: '' });

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.title || !form.educationType || !form.filePath) {
      alert('제목, 교육 분류, 파일 경로는 필수입니다.');
      return;
    }
    try {
      await createEducationVideo(form);
      alert('교육 영상이 등록되었습니다.');
      navigate('/educations');
    } catch (err) {
      alert(err.response?.data?.message || '교육 영상 등록에 실패했습니다.');
    }
  };

  return (
    <div>
      <div className="page-header"><div className="page-title">안전교육 동영상 등록</div></div>
      <form className="card" onSubmit={handleSubmit} style={{ maxWidth: 560 }}>
        <div className="form-group"><label className="form-label">동영상 제목 *</label>
          <input className="form-control" name="title" value={form.title} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">교육 분류 *</label>
          <input className="form-control" name="educationType" value={form.educationType} onChange={handleChange} placeholder="예: 화학물질" /></div>
        <div className="form-group"><label className="form-label">동영상 파일 경로 *</label>
          <input className="form-control" name="filePath" value={form.filePath} onChange={handleChange} placeholder="/videos/safety.mp4" /></div>
        <div className="form-group"><label className="form-label">설명</label>
          <textarea className="form-control" name="description" value={form.description} onChange={handleChange} rows={3} /></div>
        <div className="btn-row">
          <button className="btn btn-primary" type="submit">등록</button>
          <button className="btn btn-secondary" type="button" onClick={() => navigate('/educations')}>취소</button>
        </div>
      </form>
    </div>
  );
}
