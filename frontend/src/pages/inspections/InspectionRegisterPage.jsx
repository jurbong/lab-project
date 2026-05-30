import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createInspectionForm } from '../../shared/api/inspectionApi';

export default function InspectionRegisterPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ formName: '', inspectionType: '', filePath: '', description: '' });

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.formName || !form.inspectionType || !form.filePath) {
      alert('양식명, 점검 유형, 파일 경로는 필수입니다.');
      return;
    }
    try {
      await createInspectionForm(form);
      alert('점검 양식이 등록되었습니다.');
      navigate('/inspections');
    } catch (err) {
      alert(err.response?.data?.message || '점검 양식 등록에 실패했습니다.');
    }
  };

  return (
    <div>
      <div className="page-header"><div className="page-title">점검 양식 등록</div></div>
      <form className="card" onSubmit={handleSubmit} style={{ maxWidth: 560 }}>
        <div className="form-group"><label className="form-label">점검 양식명 *</label>
          <input className="form-control" name="formName" value={form.formName} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">점검 유형 *</label>
          <input className="form-control" name="inspectionType" value={form.inspectionType} onChange={handleChange} placeholder="예: 정기점검" /></div>
        <div className="form-group"><label className="form-label">파일 경로 *</label>
          <input className="form-control" name="filePath" value={form.filePath} onChange={handleChange} placeholder="/files/form.pdf" /></div>
        <div className="form-group"><label className="form-label">설명</label>
          <textarea className="form-control" name="description" value={form.description} onChange={handleChange} rows={3} /></div>
        <div className="btn-row">
          <button className="btn btn-primary" type="submit">등록</button>
          <button className="btn btn-secondary" type="button" onClick={() => navigate('/inspections')}>취소</button>
        </div>
      </form>
    </div>
  );
}
