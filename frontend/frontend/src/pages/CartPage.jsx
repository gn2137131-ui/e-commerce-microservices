import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useCart } from '../context/CartContext';

export default function CartPage() {
  const navigate = useNavigate();
  const { items, cartCount, cartTotal, updateQuantity, removeItem, clearCart } = useCart();

  return (
    <div style={{ minHeight: 'calc(100vh - 160px)', fontFamily: "'Segoe UI', Roboto, sans-serif", padding: '40px 20px', backgroundColor: '#f8f9fa' }}>
      <div style={{ maxWidth: '1100px', margin: '0 auto' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-end', flexWrap: 'wrap', gap: '16px', marginBottom: '30px' }}>
          <div>
            <h1 style={{ margin: 0, fontSize: '32px', color: '#2c3e50' }}>Giỏ hàng của bạn</h1>
            <p style={{ margin: '10px 0 0', color: '#6b7280' }}>
              {cartCount > 0 ? `Bạn có ${cartCount} sản phẩm trong giỏ.` : 'Giỏ hàng đang trống, tiếp tục mua sắm ngay nhé!'}
            </p>
          </div>
          <div style={{ display: 'flex', gap: '12px' }}>
            <button
              onClick={() => navigate('/')}
              style={{
                backgroundColor: 'transparent',
                border: '1px solid #94a3b8',
                color: '#475569',
                padding: '12px 18px',
                borderRadius: '16px',
                fontWeight: '700',
                cursor: 'pointer'
              }}
            >
              Xem tiếp sản phẩm
            </button>
            <button
              onClick={clearCart}
              disabled={items.length === 0}
              style={{
                backgroundColor: items.length === 0 ? '#cbd5e1' : '#ff4757',
                color: 'white',
                border: 'none',
                padding: '12px 18px',
                borderRadius: '16px',
                fontWeight: '700',
                cursor: items.length === 0 ? 'not-allowed' : 'pointer'
              }}
            >
              Xóa giỏ hàng
            </button>
          </div>
        </div>

        {items.length === 0 ? (
          <div style={{ backgroundColor: 'white', borderRadius: '20px', padding: '50px', textAlign: 'center', boxShadow: '0 10px 30px rgba(15, 23, 42, 0.08)' }}>
            <p style={{ fontSize: '18px', color: '#475569', marginBottom: '20px' }}>Giỏ hàng hiện chưa có sản phẩm nào.</p>
            <button
              onClick={() => navigate('/')}
              style={{ backgroundColor: '#3498db', color: 'white', border: 'none', padding: '14px 22px', borderRadius: '18px', fontWeight: '700', cursor: 'pointer' }}
            >
              Đi mua hàng ngay
            </button>
          </div>
        ) : (
          <div style={{ display: 'grid', gridTemplateColumns: '1.5fr 0.8fr', gap: '24px' }}>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '18px' }}>
              {items.map((item) => (
                <div key={item.id} style={{ backgroundColor: 'white', borderRadius: '20px', padding: '22px', boxShadow: '0 10px 24px rgba(15, 23, 42, 0.05)', display: 'grid', gridTemplateColumns: '120px 1fr', gap: '20px', alignItems: 'center' }}>
                  <img
                    src={item.imageUrl || item.image || 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500&auto=format&fit=crop&q=60'}
                    alt={item.name || item.productName}
                    style={{ width: '120px', height: '120px', objectFit: 'cover', borderRadius: '18px' }}
                  />
                  <div style={{ display: 'flex', flexDirection: 'column', gap: '12px' }}>
                    <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start' }}>
                      <div>
                        <h2 style={{ margin: 0, fontSize: '18px', color: '#1f2937' }}>{item.name || item.productName}</h2>
                        <p style={{ margin: '8px 0 0', color: '#64748b', fontSize: '14px' }}>{item.category || 'Balo đi học'}</p>
                      </div>
                      <button
                        onClick={() => removeItem(item.id)}
                        style={{ background: 'transparent', border: 'none', color: '#ef4444', cursor: 'pointer', fontWeight: '700' }}
                      >
                        Xóa
                      </button>
                    </div>
                    <div style={{ display: 'flex', alignItems: 'center', gap: '12px', flexWrap: 'wrap' }}>
                      <div style={{ display: 'flex', alignItems: 'center', gap: '10px' }}>
                        <button
                          onClick={() => updateQuantity(item.id, item.quantity - 1)}
                          style={{ width: '36px', height: '36px', borderRadius: '12px', border: '1px solid #cbd5e1', backgroundColor: 'white', cursor: 'pointer', fontWeight: '700' }}
                        >
                          -
                        </button>
                        <span style={{ minWidth: '36px', textAlign: 'center', fontWeight: '700' }}>{item.quantity}</span>
                        <button
                          onClick={() => updateQuantity(item.id, item.quantity + 1)}
                          style={{ width: '36px', height: '36px', borderRadius: '12px', border: '1px solid #cbd5e1', backgroundColor: 'white', cursor: 'pointer', fontWeight: '700' }}
                        >
                          +
                        </button>
                      </div>
                      <span style={{ color: '#111827', fontWeight: '700' }}>{(item.price || 0).toLocaleString('vi-VN')} đ</span>
                    </div>
                  </div>
                </div>
              ))}
            </div>

            <div style={{ backgroundColor: 'white', borderRadius: '24px', padding: '28px', boxShadow: '0 10px 30px rgba(15, 23, 42, 0.08)' }}>
              <h3 style={{ margin: 0, fontSize: '20px', color: '#111827' }}>Tóm tắt đơn hàng</h3>
              <div style={{ marginTop: '24px', display: 'grid', gap: '16px' }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', color: '#475569' }}>
                  <span>Số lượng</span>
                  <span>{cartCount}</span>
                </div>
                <div style={{ display: 'flex', justifyContent: 'space-between', color: '#475569' }}>
                  <span>Giá tạm tính</span>
                  <span>{cartTotal.toLocaleString('vi-VN')} đ</span>
                </div>
                <div style={{ borderTop: '1px solid #e2e8f0', paddingTop: '16px', display: 'flex', justifyContent: 'space-between', fontWeight: '800', fontSize: '18px' }}>
                  <span>Tổng cộng</span>
                  <span>{cartTotal.toLocaleString('vi-VN')} đ</span>
                </div>
                <button
                  onClick={() => alert('Trang thanh toán chưa được xây dựng. Hiện tại bạn đang ở trang giỏ hàng.')}
                  style={{ width: '100%', backgroundColor: '#ff4757', color: 'white', border: 'none', padding: '16px', borderRadius: '20px', fontWeight: '800', cursor: 'pointer' }}
                >
                  Tiếp tục đến thanh toán
                </button>
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
