import React from 'react';
import { Link } from 'react-router-dom';

export default function Footer() {
  return (
    <footer style={{
      backgroundColor: '#1f2937',
      color: '#d1d5db',
      padding: '40px 24px',
      fontFamily: "'Segoe UI', Roboto, sans-serif",
      marginTop: '40px'
    }}>
      <div style={{
        maxWidth: '1180px',
        margin: '0 auto',
        display: 'grid',
        gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))',
        gap: '24px'
      }}>
        <div>
          <h3 style={{ color: 'white', marginBottom: '16px', fontSize: '18px' }}>Rainbow Forest</h3>
          <p style={{ color: '#9ca3af', lineHeight: '1.8', margin: 0 }}>
            Cửa hàng balo phong cách Gen Z, đồng hành cùng học sinh - sinh viên.
            Chất liệu chống nước, thiết kế thời trang và bảo hành an tâm.
          </p>
        </div>

        <div>
          <h4 style={{ color: 'white', marginBottom: '16px', fontSize: '16px' }}>Hỗ trợ</h4>
          <nav style={{ display: 'flex', flexDirection: 'column', gap: '10px' }}>
            <Link to="/" style={{ color: '#d1d5db', textDecoration: 'none' }}>Trang chủ</Link>
            <Link to="/login" style={{ color: '#d1d5db', textDecoration: 'none' }}>Đăng nhập</Link>
            <Link to="/register" style={{ color: '#d1d5db', textDecoration: 'none' }}>Đăng ký</Link>
            <a href="mailto:support@rainbowforest.vn" style={{ color: '#d1d5db', textDecoration: 'none' }}>support@rainbowforest.vn</a>
          </nav>
        </div>

        <div>
          <h4 style={{ color: 'white', marginBottom: '16px', fontSize: '16px' }}>Chính sách</h4>
          <nav style={{ display: 'flex', flexDirection: 'column', gap: '10px' }}>
            <a href="#" style={{ color: '#d1d5db', textDecoration: 'none' }}>Chính sách đổi trả</a>
            <a href="#" style={{ color: '#d1d5db', textDecoration: 'none' }}>Giao hàng</a>
            <a href="#" style={{ color: '#d1d5db', textDecoration: 'none' }}>Bảo mật</a>
          </nav>
        </div>

        <div>
          <h4 style={{ color: 'white', marginBottom: '16px', fontSize: '16px' }}>Kết nối</h4>
          <div style={{ display: 'flex', gap: '14px' }}>
            <a href="#" style={{ color: '#d1d5db', textDecoration: 'none', fontSize: '20px' }}>💬</a>
            <a href="#" style={{ color: '#d1d5db', textDecoration: 'none', fontSize: '20px' }}>📘</a>
            <a href="#" style={{ color: '#d1d5db', textDecoration: 'none', fontSize: '20px' }}>📷</a>
          </div>
        </div>
      </div>
      <div style={{ borderTop: '1px solid #374151', marginTop: '32px', paddingTop: '24px', textAlign: 'center', color: '#9ca3af', fontSize: '14px' }}>
        © 2026 Rainbow Forest. All rights reserved.
      </div>
    </footer>
  );
}
