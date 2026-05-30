import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { login } from '../../shared/api/authApi';
import authStore from '../../store/authStore';

export default function LoginPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ userId: '', password: '' });
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.userId || !form.password) {
      alert('아이디와 비밀번호를 입력하세요.');
      return;
    }
    setLoading(true);
    try {
      const { data } = await login(form);
      // data: { accessToken, userId, name, role }
      authStore.setAuth(data);
      navigate('/laboratories');
    } catch (err) {
      alert(err.response?.data?.message || '로그인에 실패했습니다.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-wrap">
      <form className="auth-card" onSubmit={handleSubmit}>
        <div className="auth-title">로그인</div>
        <div className="form-group">
          <label className="form-label">아이디</label>
          <input className="form-control" name="userId" value={form.userId} onChange={handleChange} />
        </div>
        <div className="form-group">
          <label className="form-label">비밀번호</label>
          <input className="form-control" type="password" name="password" value={form.password} onChange={handleChange} />
        </div>
        <button className="btn btn-primary full-width" type="submit" disabled={loading}>
          {loading ? '로그인 중...' : '로그인'}
        </button>
        <div className="auth-footer">
          계정이 없으신가요? <Link to="/signup">회원가입 신청</Link>
        </div>
      </form>
    </div>
  );
}
