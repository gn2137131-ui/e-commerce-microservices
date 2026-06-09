import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useCart } from '../context/CartContext';

export default function Navbar() {
  const { token, username, logout } = useAuth();
  const { cartCount } = useCart();
  const navigate = useNavigate();

  // Tách biệt các state hover độc lập để tránh xung đột render dữ liệu tài khoản
  const [isLoginHovered, setIsLoginHovered] = useState(false);
  const [isRegisterHovered, setIsRegisterHovered] = useState(false);
  const [isLogoutHovered, setIsLogoutHovered] = useState(false);
  const [hoveredMenu, setHoveredMenu] = useState(null);

  return (
    <nav style={{
      display: 'flex',
      justifyContent: 'space-between',
      alignItems: 'center',
      padding: '16px 40px',
      backgroundColor: '#ffffff',
      color: '#2c3e50',
      boxShadow: '0 4px 20px rgba(0, 0, 0, 0.05)',
      position: 'sticky',
      top: 0,
      zIndex: 1000,
      fontFamily: "'Segoe UI', Roboto, sans-serif"
    }}>
      
      {/* 🎒 LOGO THƯƠNG HIỆU */}
      <Link to="/" style={{ 
        color: '#ff4757', 
        textDecoration: 'none', 
        fontSize: '22px', 
        fontWeight: '800',
        letterSpacing: '0.5px',
        display: 'flex',
        alignItems: 'center',
        gap: '8px'
      }}>
        🎒 RAINBOW FOREST
      </Link>

      {/* 🧭 MENU DANH MỤC BALO ĐI HỌC (Thêm hiệu ứng hover đổi tone màu đỏ năng động) */}
      <div style={{ display: 'flex', gap: '28px', fontWeight: '600', fontSize: '15px' }}>
        <a
          href="#"
          onMouseEnter={() => setHoveredMenu('dihoc')}
          onMouseLeave={() => setHoveredMenu(null)}
          style={{ color: hoveredMenu === 'dihoc' ? '#ff4757' : '#57606f', textDecoration: 'none', transition: '0.2s' }}
        >
          Balo Đi Học
        </a>
        <a
          href="#"
          onMouseEnter={() => setHoveredMenu('laptop')}
          onMouseLeave={() => setHoveredMenu(null)}
          style={{ color: hoveredMenu === 'laptop' ? '#ff4757' : '#57606f', textDecoration: 'none', transition: '0.2s' }}
        >
          Balo Laptop
        </a>
        <a
          href="#"
          onMouseEnter={() => setHoveredMenu('sale')}
          onMouseLeave={() => setHoveredMenu(null)}
          style={{ color: '#ff4757', textDecoration: hoveredMenu === 'sale' ? 'underline' : 'none', transition: '0.2s' }}
        >
          Ưu Đãi HSSV 🔥
        </a>
      </div>

      {/* 👤 GÓC TÀI KHOẢN & GIỎ HÀNG */}
      <div style={{ display: 'flex', alignItems: 'center', gap: '18px' }}>
        <button
          onClick={() => navigate('/cart')}
          style={{
            backgroundColor: '#fff5f5',
            border: '1px solid #ffcad4',
            color: '#ff4757',
            borderRadius: '24px',
            padding: '10px 14px',
            display: 'flex',
            alignItems: 'center',
            gap: '8px',
            fontWeight: '700',
            cursor: 'pointer'
          }}
        >
          🛒 Giỏ hàng
          <span style={{
            minWidth: '22px',
            height: '22px',
            borderRadius: '999px',
            backgroundColor: '#ff4757',
            color: 'white',
            display: 'inline-flex',
            alignItems: 'center',
            justifyContent: 'center',
            fontSize: '12px'
          }}>
            {cartCount}
          </span>
        </button>

        {token ? (
          /* TRẠNG THÁI: ĐÃ ĐĂNG NHẬP THÀNH CÔNG */
          <div style={{ display: 'flex', alignItems: 'center', gap: '16px' }}>
            <span style={{ fontSize: '15px', color: '#2f3542', fontWeight: '500' }}>
              Xin chào, <b style={{ color: '#ff4757', backgroundColor: '#fff5f5', padding: '4px 10px', borderRadius: '12px' }}>{username || 'Bạn học'}</b> 👋
            </span>
            <button 
              onClick={() => { logout(); navigate('/login'); }} 
              onMouseEnter={() => setIsLogoutHovered(true)}
              onMouseLeave={() => setIsLogoutHovered(false)}
              style={{ 
                backgroundColor: isLogoutHovered ? '#ff4757' : '#ffeeee', 
                color: isLogoutHovered ? '#ffffff' : '#ff4757', 
                border: 'none', 
                padding: '8px 18px', 
                borderRadius: '20px', 
                fontWeight: '600',
                cursor: 'pointer',
                boxShadow: isLogoutHovered ? '0 4px 12px rgba(255, 71, 87, 0.2)' : 'none',
                transition: 'all 0.2s ease'
              }}
            >
              Đăng xuất
            </button>
          </div>
        ) : (
          /* TRẠNG THÁI: CHƯA ĐĂNG NHẬP */
          <div style={{ display: 'flex', alignItems: 'center', gap: '12px' }}>
            {/* NÚT ĐĂNG KÝ */}
            <Link 
              to="/register" 
              onMouseEnter={() => setIsRegisterHovered(true)}
              onMouseLeave={() => setIsRegisterHovered(false)}
              style={{ 
                color: '#57606f', 
                textDecoration: 'none', 
                padding: '8px 20px', 
                borderRadius: '20px',
                fontWeight: '600',
                fontSize: '14px',
                backgroundColor: isRegisterHovered ? '#f1f2f6' : 'transparent',
                transition: 'all 0.2s ease'
              }}
            >
              Đăng ký
            </Link>
            
            {/* NÚT ĐĂNG NHẬP CHỦ ĐẠO */}
            <Link 
              to="/login" 
              onMouseEnter={() => setIsLoginHovered(true)}
              onMouseLeave={() => setIsLoginHovered(false)}
              style={{ 
                color: 'white', 
                textDecoration: 'none', 
                backgroundColor: isLoginHovered ? '#2980b9' : '#3498db', 
                padding: '9px 24px', 
                borderRadius: '20px',
                fontWeight: '700',
                fontSize: '14px',
                boxShadow: isLoginHovered ? '0 4px 12px rgba(52, 152, 219, 0.3)' : 'none',
                transition: 'all 0.2s ease'
              }}
            >
              Đăng nhập
            </Link>
          </div>
        )}
      </div>
    </nav>
  );
}