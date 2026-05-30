// columns: [{ key, label, render?(row) }], data: 배열
export default function Table({ columns, data, emptyText = '데이터가 없습니다.', onRowClick }) {
  return (
    <table className="table">
      <thead>
        <tr>
          {columns.map((c) => <th key={c.key}>{c.label}</th>)}
        </tr>
      </thead>
      <tbody>
        {(!data || data.length === 0) ? (
          <tr>
            <td colSpan={columns.length} className="muted">{emptyText}</td>
          </tr>
        ) : (
          data.map((row, i) => (
            <tr
              key={row.id ?? i}
              className={onRowClick ? 'clickable' : ''}
              onClick={onRowClick ? () => onRowClick(row) : undefined}
            >
              {columns.map((c) => (
                <td key={c.key}>{c.render ? c.render(row) : row[c.key]}</td>
              ))}
            </tr>
          ))
        )}
      </tbody>
    </table>
  );
}
