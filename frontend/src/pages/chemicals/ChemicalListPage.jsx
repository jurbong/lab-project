import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getChemicals } from '../../shared/api/chemicalApi';

export default function ChemicalListPage() {
  const navigate = useNavigate();
  const [items, setItems] = useState([]);

  useEffect(() => {
    getChemicals()
      .then((res) => setItems(res.data))
      .catch((err) => alert(err.response?.data?.message || '화학물질 목록을 불러오지 못했습니다.'));
  }, []);

  return (
    <div>
      <div className="page-header">
        <div className="page-title">화학물질관리</div>
        <button className="btn btn-primary" onClick={() => navigate('/chemicals/register')}>화학물질 등록</button>
      </div>
      <table className="table">
        <thead>
          <tr><th>화학물질명</th><th>보유량</th><th>위험등급</th><th>보관위치</th><th>소속 연구실</th></tr>
        </thead>
        <tbody>
          {items.length === 0 ? (
            <tr><td colSpan={5} className="muted">등록된 화학물질이 없습니다.</td></tr>
          ) : (
            items.map((c) => (
              <tr key={c.id}>
                <td>{c.chemicalName}</td>
                <td>{c.quantity}</td>
                <td>{c.riskLevel}</td>
                <td>{c.storageLocation}</td>
                <td>{c.labName || c.labId}</td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
