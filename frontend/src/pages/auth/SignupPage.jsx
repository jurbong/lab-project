import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { signup } from '../../shared/api/authApi';

const initial = { userId: '', password: '', name: '', gender: '', department: '', email: '', phone: '' };

export default function SignupPage() {
  const navigate = useNavigate();
  const [form, setForm] = useState(initial);
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.userId || !form.password || !form.name || !form.email) {
      alert('아이디, 비밀번호, 이름, 이메일은 필수입니다.');
      return;
    }
    setLoading(true);
    try {
      const { data } = await signup(form);
      alert(data?.message || '회원가입 신청이 완료되었습니다.');
      navigate('/login');
    } catch (err) {
      alert(err.response?.data?.message || '회원가입 신청에 실패했습니다.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-wrap">
      <form className="auth-card" onSubmit={handleSubmit}>
        <div className="auth-title">회원가입 신청</div>

        <div className="form-group"><label className="form-label">아이디 *</label>
          <input className="form-control" name="userId" value={form.userId} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">비밀번호 *</label>
          <input className="form-control" type="password" name="password" value={form.password} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">이름 *</label>
          <input className="form-control" name="name" value={form.name} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">성별</label>
          <select className="form-control" name="gender" value={form.gender} onChange={handleChange}>
            <option value="">선택</option>
            <option value="남">남</option>
            <option value="여">여</option>
          </select></div>
        <div className="form-group"><label className="form-label">학과/부서</label>
          <input className="form-control" name="department" value={form.department} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">이메일 *</label>
          <input className="form-control" type="email" name="email" value={form.email} onChange={handleChange} /></div>
        <div className="form-group"><label className="form-label">전화번호</label>
          <input className="form-control" name="phone" value={form.phone} onChange={handleChange} placeholder="010-0000-0000" /></div>

        <button className="btn btn-primary full-width" type="submit" disabled={loading}>
          {loading ? '신청 중...' : '회원가입 신청'}
        </button>
        <div className="auth-footer">
          이미 계정이 있으신가요? <Link to="/login">로그인</Link>
        </div>
      </form>
    </div>
  );
}
