import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import axiosClient from '../api/axiosClient';
import { useCart } from '../context/CartContext';

export default function ProductDetailPage() {
    const { id } = useParams(); // Lấy id sản phẩm từ URL (ví dụ: /product/1 -> id = 1)
    const navigate = useNavigate();
    const { addItem } = useCart();
    const [product, setProduct] = useState(null);
    const [loading, setLoading] = useState(true);
    const [quantity, setQuantity] = useState(1);

    useEffect(() => {
        const fetchProductDetail = async () => {
            try {
                const token = sessionStorage.getItem('token');
                const config = {
                    headers: {
                        Authorization: token ? `Bearer ${token}` : ''
                    }
                };
                // Gọi API lấy chi tiết 1 sản phẩm qua Gateway
                const response = await axiosClient.get(`/api/catalog/products/${id}`, config);
                setProduct(response.data);
            } catch (err) {
                console.error('Lỗi lấy chi tiết sản phẩm:', err);
            } finally {
                setLoading(false);
            }
        };

        fetchProductDetail();
    }, [id]);

    if (loading) {
        return <div style={{ textAlign: 'center', marginTop: '50px', color: '#7f8c8d' }}>🔄 Đang tải thông tin chi tiết balo...</div>;
    }

    if (!product) {
        return (
            <div style={{ textAlign: 'center', marginTop: '50px', fontFamily: 'sans-serif' }}>
                <h3>❌ Không tìm thấy sản phẩm này hoặc hệ thống gặp lỗi!</h3>
                <button onClick={() => navigate('/')} style={{ padding: '10px 20px', backgroundColor: '#3498db', color: 'white', border: 'none', borderRadius: '20px', cursor: 'pointer' }}>Quay lại trang chủ</button>
            </div>
        );
    }

    return (
        <div style={{ maxWidth: '1100px', margin: '40px auto', padding: '0 20px', fontFamily: "'Segoe UI', Roboto, sans-serif" }}>
            {/* Nút quay lại */}
            <button onClick={() => navigate(-1)} style={{ border: 'none', backgroundColor: 'transparent', color: '#57606f', fontWeight: '600', cursor: 'pointer', marginBottom: '20px', display: 'flex', alignItems: 'center', gap: '6px' }}>
                ⬅️ Quay lại danh sách
            </button>

            <div style={{ display: 'flex', gap: '50px', flexWrap: 'wrap' }}>
                {/* 1. KHU VỰC HÌNH ẢNH BÊN TRÁI */}
                <div style={{ flex: '1', minWidth: '300px', backgroundColor: '#f1f2f6', borderRadius: '16px', overflow: 'hidden', height: '450px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                    <img 
                        src={product.imageUrl || "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500&auto=format&fit=crop&q=60"} 
                        alt={product.name} 
                        style={{ width: '100%', height: '100%', objectFit: 'cover' }}
                    />
                </div>

                {/* 2. KHU VỰC THÔNG TIN CHI TIẾT BÊN PHẢI */}
                <div style={{ flex: '1.2', minWidth: '300px', display: 'flex', flexDirection: 'column', gap: '20px' }}>
                    <span style={{ backgroundColor: '#ffeeee', color: '#ff4757', padding: '4px 12px', borderRadius: '12px', fontSize: '12px', fontWeight: '700', width: 'fit-content' }}>
                        🔥 BALO HOT TREND HSSV
                    </span>
                    
                    <h1 style={{ color: '#2c3e50', margin: 0, fontSize: '32px', fontWeight: '800' }}>
                        {product.name || product.productName}
                    </h1>

                    <p style={{ color: '#95a5a6', fontSize: '14px', margin: 0 }}>
                        Mã sản phẩm: <span style={{ color: '#2c3e50', fontWeight: '600' }}>#RF-{product.id}</span> | Danh mục: <span style={{ color: '#2c3e50', fontWeight: '600' }}>{product.category || 'Balo đi học'}</span>
                    </p>

                    {/* Khối hiển thị Giá tiền hoành tráng */}
                    <div style={{ backgroundColor: '#f8f9fa', padding: '20px', borderRadius: '12px' }}>
                        <span style={{ fontSize: '28px', color: '#ff4757', fontWeight: '800' }}>
                            {product.price ? `${product.price.toLocaleString('vi-VN')} đ` : "350.000 đ"}
                        </span>
                        <span style={{ textDecoration: 'line-through', color: '#a4b0be', marginLeft: '15px', fontSize: '16px' }}>
                            {product.price ? `${(product.price * 1.1).toLocaleString('vi-VN')} đ` : "390.000 đ"}
                        </span>
                    </div>

                    {/* Mô tả tính năng balo */}
                    <div>
                        <h4 style={{ color: '#2c3e50', marginBottom: '8px', marginTop: 0 }}>🎒 Mô tả sản phẩm:</h4>
                        <p style={{ color: '#57606f', lineHeight: '1.6', margin: 0, fontSize: '15px' }}>
                            {product.description || "Dòng balo cao cấp mang phong cách Rainbow Forest độc quyền. Được trang bị đệm lưng thoáng khí chống gù lưng, chất vải Oxford chống thấm nước tuyệt đối, bảo vệ sách vở và laptop lên tới 15.6 inch an toàn khi đi mưa. Thích hợp cho học sinh, sinh viên mang đi học, đi chơi hoặc dã ngoại ngoại khóa."}
                        </p>
                    </div>

                    <div style={{ display: 'flex', alignItems: 'center', gap: '14px', flexWrap: 'wrap' }}>
                      <div style={{ display: 'flex', alignItems: 'center', gap: '10px', backgroundColor: '#f1f2f6', padding: '10px 14px', borderRadius: '16px' }}>
                        <button
                          onClick={() => setQuantity((current) => Math.max(1, current - 1))}
                          style={{ width: '36px', height: '36px', borderRadius: '12px', border: '1px solid #d1d5db', backgroundColor: 'white', cursor: 'pointer', fontWeight: '700' }}
                        >
                          -
                        </button>
                        <span style={{ minWidth: '30px', textAlign: 'center', fontWeight: '700' }}>{quantity}</span>
                        <button
                          onClick={() => setQuantity((current) => current + 1)}
                          style={{ width: '36px', height: '36px', borderRadius: '12px', border: '1px solid #d1d5db', backgroundColor: 'white', cursor: 'pointer', fontWeight: '700' }}
                        >
                          +
                        </button>
                      </div>
                      <button 
                        onClick={() => {
                          addItem({
                            id: product.id,
                            name: product.name || product.productName,
                            price: product.price || 350000,
                            imageUrl: product.imageUrl || product.image,
                            category: product.category
                          }, quantity);
                          alert(`🎉 Đã thêm ${quantity} sản phẩm vào giỏ hàng!`);
                        }}
                        style={{
                            backgroundColor: '#ff4757',
                            color: 'white',
                            border: 'none',
                            padding: '16px 22px',
                            borderRadius: '30px',
                            fontSize: '16px',
                            fontWeight: '700',
                            cursor: 'pointer',
                            marginTop: '20px',
                            boxShadow: '0 6px 20px rgba(255, 71, 87, 0.3)',
                            transition: 'all 0.2s',
                            display: 'flex',
                            justifyContent: 'center',
                            alignItems: 'center',
                            gap: '10px'
                        }}
                        onMouseEnter={(e) => e.target.style.backgroundColor = '#ff6b6b'}
                        onMouseLeave={(e) => e.target.style.backgroundColor = '#ff4757'}
                      >
                        THÊM VÀO GIỎ HÀNG 🛒
                      </button>
                    </div>
                </div>
            </div>
        </div>
    );
}