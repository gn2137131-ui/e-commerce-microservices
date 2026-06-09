import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import axiosClient from '../api/axiosClient';

export default function LoginPage() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  
  // 🔥 STATE MỚI: Quản lý ẩn/hiện cho mật khẩu
  const [showPassword, setShowPassword] = useState(false);

  const { login } = useAuth();
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    try {
      const payload = { userName: username, userPassword: password };
      const response = await axiosClient.post('/api/users/login', payload);
      
      const token = response.data.token;
      const loggedInUser = response.data.username;

      if (token) {
        login(token, loggedInUser);
        alert(`👋 Chào mừng ${loggedInUser} quay trở lại!`);
        navigate('/');
      }
    } catch (err) {
      console.error(err);
      alert('Đăng nhập thất bại: Sai tài khoản hoặc mật khẩu!');
    }
  };

  // CSS dùng chung cho con mắt
  const eyeIconStyle = {
    position: 'absolute',
    right: '16px',
    top: '50%',
    transform: 'translateY(-50%)',
    cursor: 'pointer',
    color: '#a0a0a0',
    fontSize: '18px',
    userSelect: 'none'
  };

  return (
    <div style={{ maxWidth: '400px', margin: '80px auto', padding: '40px 32px', backgroundColor: '#ffffff', borderRadius: '16px', boxShadow: '0 10px 30px rgba(0,0,0,0.05)', fontFamily: "'Segoe UI', sans-serif" }}>
      <h2 style={{ textAlign: 'center', marginBottom: '28px', color: '#2c3e50', fontWeight: '800', letterSpacing: '1px' }}>🔒 ĐĂNG NHẬP SHOP</h2>
      <form onSubmit={handleLogin} style={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
        
        {/* Tên đăng nhập */}
        <label style={{ fontSize: '14px', fontWeight: '600', color: '#57606f' }}>
          Tên đăng nhập
          <input value={username} onChange={e => setUsername(e.target.value)} placeholder="Nhập tài khoản của bạn" required style={{ width: '100%', marginTop: '6px', padding: '12px 16px', borderRadius: '24px', border: '1px solid #ccd1d9', outline: 'none', boxSizing: 'border-box' }} />
        </label>
        
        {/* 🔥 MẬT KHẨU (Có con mắt) */}
        <label style={{ fontSize: '14px', fontWeight: '600', color: '#57606f' }}>
          Mật khẩu
          <div style={{ position: 'relative', marginTop: '6px' }}>
            <input 
              // Đổi type động dựa trên state
              type={showPassword ? "text" : "password"} 
              value={password} 
              onChange={e => setPassword(e.target.value)} 
              placeholder="Nhập mật khẩu" 
              required 
              // 🔥 Tăng padding-right để text không bị con mắt che mất
              style={{ width: '100%', padding: '12px 48px 12px 16px', borderRadius: '24px', border: '1px solid #ccd1d9', outline: 'none', boxSizing: 'border-box' }} 
            />
            {/* Icon con mắt (Dùng emoji 🐵/🙈 cho nó Gen Z) */}
            <span onClick={() => setShowPassword(!showPassword)} style={eyeIconStyle}>
              {showPassword ? '🐵' : '🙈'}
            </span>
          </div>
        </label>

        <button type="submit" style={{ marginTop: '10px', padding: '14px', backgroundColor: '#3498db', color: 'white', border: 'none', borderRadius: '24px', fontWeight: '700', fontSize: '16px', cursor: 'pointer', boxShadow: '0 4px 12px rgba(52, 152, 219, 0.2)' }}>Đăng nhập ngay</button>
      </form>
      <div style={{ marginTop: '24px', textAlign: 'center', fontSize: '14px', color: '#57606f' }}>
        Là thành viên mới? <Link to="/register" style={{ color: '#3498db', textDecoration: 'none', fontWeight: '700' }}>Đăng ký tài khoản</Link>
      </div>
    </div>
  );
}