import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createChemical } from '../../shared/api/chemicalApi';
import { getLaboratories } from '../../shared/api/laboratoryApi';

export default function ChemicalRegisterPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    chemicalName: '', quantity: '', riskLevel: '', storageLocation: '', labId: '',
  });
  const [labs, setLabs] = useState([]);

  useEffect(() => {
    getLaboratories().then((res) => setLabs(res.data)).catch(() => {});
  }, []);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.chemicalName || !form.quantity || !form.riskLevel || !form.storageLocation || !form.labId) {
      alert('모든 항목을 입력하세요.');
      return;
    }
    try {
      await createChemical({ ...form, labId: Number(form.labId) });
      alert('화학물질이 등록되었습니다.');
      navigate('/chemicals');
    } catch (err) {
      alert(err.response?.data?.message || '화학물질 등록에 실패했습니다.');
    }
  };

  return (
    <div>
      <div className="page-header"><div className="page-title">화학물질 등록</div></div>
      <form className="card" onSubmit={handleSubmit} style={{ maxWidth: 560 }}>
        <div className="form-group"><label className="form-label">화학물질명 *</label>
          <input className="form-control" name="chemicalName" value={form.chemicalName} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">보유량 *</label>
          <input className="form-control" name="quantity" value={form.quantity} onChange={handleChange} placeholder="예: 2L" /></div>
        <div className="form-group"><label className="form-label">위험등급 *</label>
          <input className="form-control" name="riskLevel" value={form.riskLevel} onChange={handleChange} placeholder="예: 높음" /></div>
        <div className="form-group"><label className="form-label">보관위치 *</label>
          <input className="form-control" name="storageLocation" value={form.storageLocation} onChange={handleChange} placeholder="예: 시약장 A" /></div>
        <div className="form-group"><label className="form-label">소속 연구실 *</label>
          <select className="form-control" name="labId" value={form.labId} onChange={handleChange}>
            <option value="">선택하세요</option>
            {labs.map((l) => <option key={l.id} value={l.id}>{l.labName}</option>)}
          </select></div>
        <div className="btn-row">
          <button className="btn btn-primary" type="submit">등록</button>
          <button className="btn btn-secondary" type="button" onClick={() => navigate('/chemicals')}>취소</button>
        </div>
      </form>
    </div>
  );
}
