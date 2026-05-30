import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createWaste } from '../../shared/api/wasteApi';
import { getLaboratories } from '../../shared/api/laboratoryApi';
import { getUserOptions } from '../../shared/api/userApi';

export default function WasteRegisterPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    wasteType: '', quantity: '', unit: '', generatedDate: '',
    storageLocation: '', hazardLevel: '', labId: '', handlerId: '',
  });
  const [labs, setLabs] = useState([]);
  const [users, setUsers] = useState([]);

  useEffect(() => {
    getLaboratories().then((res) => setLabs(res.data)).catch(() => {});
    getUserOptions().then((res) => setUsers(res.data)).catch(() => {});
  }, []);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const required = ['wasteType', 'quantity', 'unit', 'generatedDate', 'storageLocation', 'hazardLevel', 'labId', 'handlerId'];
    if (required.some((k) => !form[k])) {
      alert('모든 항목을 입력하세요.');
      return;
    }
    try {
      await createWaste({
        ...form,
        quantity: Number(form.quantity),
        labId: Number(form.labId),
        handlerId: Number(form.handlerId),
      });
      alert('폐기물이 등록되었습니다.');
      navigate('/wastes');
    } catch (err) {
      alert(err.response?.data?.message || '폐기물 등록에 실패했습니다.');
    }
  };

  return (
    <div>
      <div className="page-header"><div className="page-title">폐기물 등록</div></div>
      <form className="card" onSubmit={handleSubmit} style={{ maxWidth: 560 }}>
        <div className="form-group"><label className="form-label">폐기물 종류 *</label>
          <input className="form-control" name="wasteType" value={form.wasteType} onChange={handleChange} placeholder="예: 폐액" /></div>
        <div className="form-group"><label className="form-label">수량 *</label>
          <input className="form-control" type="number" name="quantity" value={form.quantity} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">단위 *</label>
          <input className="form-control" name="unit" value={form.unit} onChange={handleChange} placeholder="예: L, kg" /></div>
        <div className="form-group"><label className="form-label">발생일 *</label>
          <input className="form-control" type="date" name="generatedDate" value={form.generatedDate} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">보관위치 *</label>
          <input className="form-control" name="storageLocation" value={form.storageLocation} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">유해성 등급 *</label>
          <input className="form-control" name="hazardLevel" value={form.hazardLevel} onChange={handleChange} placeholder="예: 높음" /></div>
        <div className="form-group"><label className="form-label">발생 연구실 *</label>
          <select className="form-control" name="labId" value={form.labId} onChange={handleChange}>
            <option value="">선택하세요</option>
            {labs.map((l) => <option key={l.id} value={l.id}>{l.labName}</option>)}
          </select></div>
        <div className="form-group"><label className="form-label">담당자 *</label>
          <select className="form-control" name="handlerId" value={form.handlerId} onChange={handleChange}>
            <option value="">선택하세요</option>
            {users.map((u) => <option key={u.id} value={u.id}>{u.name} ({u.department || '-'})</option>)}
          </select></div>
        <div className="btn-row">
          <button className="btn btn-primary" type="submit">등록</button>
          <button className="btn btn-secondary" type="button" onClick={() => navigate('/wastes')}>취소</button>
        </div>
      </form>
    </div>
  );
}
