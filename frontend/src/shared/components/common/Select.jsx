export default function Select({ label, name, value, onChange, options = [], placeholder = '선택하세요', required = false }) {
  return (
    <div className="form-group">
      {label && (
        <label className="form-label" htmlFor={name}>
          {label}{required && ' *'}
        </label>
      )}
      <select id={name} name={name} className="form-control" value={value} onChange={onChange}>
        <option value="">{placeholder}</option>
        {options.map((opt) => (
          <option key={opt.value} value={opt.value}>{opt.label}</option>
        ))}
      </select>
    </div>
  );
}
