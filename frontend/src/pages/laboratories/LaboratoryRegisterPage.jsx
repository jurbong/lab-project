import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createLaboratory } from '../../shared/api/laboratoryApi';
import { getUserOptions } from '../../shared/api/userApi';

export default function LaboratoryRegisterPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    labName: '', department: '', location: '', labType: '', imageUrl: '', managerId: '',
  });
  const [memberIds, setMemberIds] = useState([]);
  const [userOptions, setUserOptions] = useState([]);

  useEffect(() => {
    getUserOptions()
      .then((res) => setUserOptions(res.data))
      .catch(() => {});
  }, []);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const toggleMember = (id) => {
    setMemberIds((prev) => (prev.includes(id) ? prev.filter((x) => x !== id) : [...prev, id]));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.labName || !form.department || !form.location || !form.labType || !form.managerId) {
      alert('연구실명, 학과/부서, 위치, 유형, 책임자는 필수입니다.');
      return;
    }
    try {
      await createLaboratory({
        ...form,
        managerId: Number(form.managerId),
        memberIds: memberIds.map(Number),
      });
      alert('연구실이 등록되었습니다.');
      navigate('/laboratories');
    } catch (err) {
      alert(err.response?.data?.message || '연구실 등록에 실패했습니다.');
    }
  };

  return (
    <div>
      <div className="page-header"><div className="page-title">연구실 등록</div></div>
      <form className="card" onSubmit={handleSubmit} style={{ maxWidth: 640 }}>
        <div className="form-group"><label className="form-label">연구실명 *</label>
          <input className="form-control" name="labName" value={form.labName} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">학과/부서 *</label>
          <input className="form-control" name="department" value={form.department} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">연구실 위치 *</label>
          <input className="form-control" name="location" value={form.location} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">연구실 유형 *</label>
          <input className="form-control" name="labType" value={form.labType} onChange={handleChange} placeholder="예: 화학 실험실" /></div>
        <div className="form-group"><label className="form-label">이미지 경로</label>
          <input className="form-control" name="imageUrl" value={form.imageUrl} onChange={handleChange} placeholder="/images/lab.png" /></div>

        <div className="form-group"><label className="form-label">연구실 책임자 *</label>
          <select className="form-control" name="managerId" value={form.managerId} onChange={handleChange}>
            <option value="">선택하세요</option>
            {userOptions.map((u) => (
              <option key={u.id} value={u.id}>{u.name} ({u.department || '-'})</option>
            ))}
          </select></div>

        <div className="form-group"><label className="form-label">연구실 소속 사용자</label>
          <div className="checkbox-list">
            {userOptions.length === 0 ? (
              <span className="muted">선택 가능한 사용자가 없습니다.</span>
            ) : (
              userOptions.map((u) => (
                <label key={u.id} className="checkbox-item">
                  <input
                    type="checkbox"
                    checked={memberIds.includes(u.id)}
                    onChange={() => toggleMember(u.id)}
                  />
                  {u.name} ({u.department || '-'})
                </label>
              ))
            )}
          </div>
        </div>

        <div className="btn-row">
          <button className="btn btn-primary" type="submit">등록</button>
          <button className="btn btn-secondary" type="button" onClick={() => navigate('/laboratories')}>취소</button>
        </div>
      </form>
    </div>
  );
}
