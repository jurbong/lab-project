import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getWastes } from '../../shared/api/wasteApi';
import { formatDate } from '../../shared/utils/formatDate';

export default function WasteListPage() {
  const navigate = useNavigate();
  const [items, setItems] = useState([]);

  useEffect(() => {
    getWastes()
      .then((res) => setItems(res.data))
      .catch((err) => alert(err.response?.data?.message || '폐기물 목록을 불러오지 못했습니다.'));
  }, []);

  return (
    <div>
      <div className="page-header">
        <div className="page-title">폐기물관리</div>
        <button className="btn btn-primary" onClick={() => navigate('/wastes/register')}>폐기물 등록</button>
      </div>
      <table className="table">
        <thead>
          <tr><th>종류</th><th>수량</th><th>단위</th><th>발생일</th><th>보관위치</th><th>유해성</th><th>연구실</th><th>담당자</th></tr>
        </thead>
        <tbody>
          {items.length === 0 ? (
            <tr><td colSpan={8} className="muted">등록된 폐기물이 없습니다.</td></tr>
          ) : (
            items.map((w) => (
              <tr key={w.id}>
                <td>{w.wasteType}</td>
                <td>{w.quantity}</td>
                <td>{w.unit}</td>
                <td>{formatDate(w.generatedDate)}</td>
                <td>{w.storageLocation}</td>
                <td>{w.hazardLevel}</td>
                <td>{w.labName || w.labId}</td>
                <td>{w.handlerName || w.handlerId}</td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
