import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import axiosClient from '../api/axiosClient';

export default function RegisterPage() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [confirm, setConfirm] = useState('');
  
  // 🔥 STATE MỚI: Quản lý ẩn/hiện cho 2 ô mật khẩu riêng biệt
  const [showPassword, setShowPassword] = useState(false);
  const [showConfirm, setShowConfirm] = useState(false);

  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (password !== confirm) return alert('Mật khẩu xác nhận không khớp!');

    try {
      const payload = { userName: username, userPassword: password };
      await axiosClient.post('/api/users/registration', payload);
      alert('🎉 Đăng ký thành công! Đăng nhập để mua balo nhé.');
      navigate('/login');
    } catch (err) {
      console.error(err);
      alert(`Đăng ký thất bại: ${err?.response?.data || err.message}`);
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
    userSelect: 'none' // Chống bôi đen icon
  };

  return (
    <div style={{ maxWidth: '400px', margin: '60px auto', padding: '40px 32px', backgroundColor: '#ffffff', borderRadius: '16px', boxShadow: '0 10px 30px rgba(0,0,0,0.05)', fontFamily: "'Segoe UI', sans-serif" }}>
      <h2 style={{ textAlign: 'center', marginBottom: '28px', color: '#2c3e50', fontWeight: '800', letterSpacing: '1px' }}>🎒 TẠO TÀI KHOẢN</h2>
      <form onSubmit={handleSubmit} style={{ display: 'flex', flexDirection: 'column', gap: '18px' }}>
        
        {/* Tên đăng nhập */}
        <label style={{ fontSize: '14px', fontWeight: '600', color: '#57606f' }}>
          Tên đăng nhập
          <input value={username} onChange={e => setUsername(e.target.value)} placeholder="Tên đăng nhập viết liền" required style={{ width: '100%', marginTop: '6px', padding: '12px 16px', borderRadius: '24px', border: '1px solid #ccd1d9', outline: 'none', boxSizing: 'border-box' }} />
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
              placeholder="Tối thiểu 6 ký tự" 
              required 
              style={{ width: '100%', padding: '12px 48px 12px 16px', borderRadius: '24px', border: '1px solid #ccd1d9', outline: 'none', boxSizing: 'border-box' }} 
            />
            {/* Icon con mắt (Dùng emoji đơn giản) */}
            <span onClick={() => setShowPassword(!showPassword)} style={eyeIconStyle}>
              {showPassword ? '🐵' : '🙈'} {/* Khỉ che mắt / Khỉ mở mắt vui nhộn */}
            </span>
          </div>
        </label>
        
        {/* 🔥 XÁC NHẬN MẬT KHẨU (Có con mắt) */}
        <label style={{ fontSize: '14px', fontWeight: '600', color: '#57606f' }}>
          Xác nhận mật khẩu
          <div style={{ position: 'relative', marginTop: '6px' }}>
            <input 
              // Đổi type động dựa trên state
              type={showConfirm ? "text" : "password"} 
              value={confirm} 
              onChange={e => setConfirm(e.target.value)} 
              placeholder="Nhập lại mật khẩu" 
              required 
              style={{ width: '100%', padding: '12px 48px 12px 16px', borderRadius: '24px', border: '1px solid #ccd1d9', outline: 'none', boxSizing: 'border-box' }} 
            />
            {/* Icon con mắt */}
            <span onClick={() => setShowConfirm(!showConfirm)} style={eyeIconStyle}>
              {showConfirm ? '🐵' : '🙈'}
            </span>
          </div>
        </label>

        <button type="submit" style={{ marginTop: '10px', padding: '14px', backgroundColor: '#ff4757', color: 'white', border: 'none', borderRadius: '24px', fontWeight: '700', fontSize: '16px', cursor: 'pointer', boxShadow: '0 4px 12px rgba(255, 71, 87, 0.2)' }}>Hoàn tất đăng ký</button>
      </form>
      <div style={{ marginTop: '24px', textAlign: 'center', fontSize: '14px', color: '#57606f' }}>
        Đã có tài khoản? <Link to="/login" style={{ color: '#ff4757', textDecoration: 'none', fontWeight: '700' }}>Đăng nhập ngay</Link>
      </div>
    </div>
  );
}