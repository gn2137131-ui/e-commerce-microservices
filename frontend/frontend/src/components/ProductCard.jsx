import React from 'react';
import axiosClient from '../api/axiosClient';

export default function ProductCard({ product }) {
  const handleOrder = () => {
    // Gọi API đặt hàng qua Gateway -> Kích hoạt Kafka ngầm ở Backend
    axiosClient.post(`/api/orders/order/1`, {}, {
      headers: { 'Cookie': 'cartId=demo123' }
    })
    .then(() => {
      alert(`🎉 ĐẶT HÀNG THÀNH CÔNG! Kiểm tra ngay tab terminal của Recommendation Service để xem Kafka nhảy log nhé!`);
    })
    .catch((err) => {
      alert("Đặt hàng thất bại! Bạn cần Đăng nhập nhận JWT trước để đi qua cửa Gateway.");
    });
  };

  return (
    <div style={{ backgroundColor: 'white', borderRadius: '12px', padding: '15px', boxShadow: '0 4px 12px rgba(0,0,0,0.08)', textAlign: 'center' }}>
      <img 
        src={product.imageUrl || "https://images.unsplash.com/photo-1531403009284-440f080d1e12?w=500"} 
        alt={product.productName} 
        style={{ width: '100%', height: '180px', objectFit: 'cover', borderRadius: '8px' }}
      />
      <h3 style={{ margin: '10px 0', color: '#333' }}>{product.productName}</h3>
      <p style={{ color: '#777', fontSize: '13px', height: '40px', overflow: 'hidden' }}>{product.discription}</p>
      <h4 style={{ color: '#e74c3c', fontSize: '18px', margin: '10px 0' }}>{product.price.toLocaleString()} VND</h4>
      <button onClick={handleOrder} style={{ width: '100%', backgroundColor: '#2ecc71', color: 'white', border: 'none', padding: '10px', borderRadius: '6px', fontWeight: 'bold', cursor: 'pointer' }}>
        🛒 Đặt Mua Ngay
      </button>
    </div>
  );
}