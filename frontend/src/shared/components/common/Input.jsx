export default function Input({ label, name, value, onChange, type = 'text', placeholder = '', required = false }) {
  return (
    <div className="form-group">
      {label && (
        <label className="form-label" htmlFor={name}>
          {label}{required && ' *'}
        </label>
      )}
      <input
        id={name}
        name={name}
        type={type}
        className="form-control"
        value={value}
        onChange={onChange}
        placeholder={placeholder}
      />
    </div>
  );
}
