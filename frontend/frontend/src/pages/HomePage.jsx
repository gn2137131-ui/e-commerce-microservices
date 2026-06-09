import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import axiosClient from '../api/axiosClient';

export default function HomePage() {
    const [products, setProducts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [hoveredCard, setHoveredCard] = useState(null); // Tạo hiệu ứng nổi bật khi di chuột vào từng chiếc balo
    const navigate = useNavigate();

    useEffect(() => {
        const fetchProducts = async () => {
            try {
                const token = sessionStorage.getItem('token');
                const config = {
                    headers: {
                        Authorization: token ? `Bearer ${token}` : ''
                    }
                };
                // Gọi API qua API Gateway (Cổng 8060) lấy toàn bộ danh sách sản phẩm
                const response = await axiosClient.get('/api/catalog/products', config);
                setProducts(response.data);
            } catch (err) {
                console.error('Lỗi lấy kho hàng từ Gateway:', err);
            } finally {
                setLoading(false);
            }
        };

        fetchProducts();
    }, []);

    return (
        <div style={{ 
            backgroundColor: '#f8f9fa', 
            minHeight: '100vh',
            fontFamily: "'Segoe UI', Roboto, sans-serif",
            paddingBottom: '60px'
        }}>
            
            {/* 🎯 1. BANNER CHÀO MỪNG (HERO SECTION) - ĐẬM CHẤT GEN Z */}
            <div style={{
                background: 'linear-gradient(135deg, #3498db 0%, #ff4757 100%)',
                color: 'white',
                padding: '60px 20px',
                textAlign: 'center',
                marginBottom: '40px',
                boxShadow: '0 4px 20px rgba(0,0,0,0.08)'
            }}>
                <h1 style={{ fontSize: '36px', fontWeight: '800', margin: '0 0 12px 0', letterSpacing: '1px' }}>
                    🎒 BACK TO SCHOOL – SĂN BALO CHẤT LỪ!
                </h1>
                <p style={{ fontSize: '16px', margin: '0 auto', maxWidth: '600px', opacity: 0.9, lineHeight: '1.5' }}>
                    Ưu đãi giảm giá 10% toàn bộ bộ sưu tập balo đi học, balo laptop chống nước cao cấp dành riêng cho Học sinh - Sinh viên. Mua ngay chờ chi!
                </p>
            </div>

            {/* 🎒 2. TIÊU ĐỀ KHU VỰC SẢN PHẨM */}
            <div style={{ textAlign: 'center', marginBottom: '40px', padding: '0 20px' }}>
                <h2 style={{ color: '#2c3e50', fontWeight: '800', fontSize: '28px', margin: '0 0 8px 0' }}>
                    ✨ DANH SÁCH BALO HOT TREND
                </h2>
                <div style={{ width: '60px', height: '4px', backgroundColor: '#ff4757', margin: '0 auto', borderRadius: '2px' }}></div>
            </div>

            {/* ⏳ 3. KHU VỰC HIỂN THỊ LOGIC TẢI DỮ LIỆU */}
            {loading ? (
                <div style={{ textAlign: 'center', color: '#7f8c8d', marginTop: '60px', fontSize: '16px', fontWeight: '600' }}>
                    🔄 Đang kết nối API Gateway lấy kho hàng balo...
                </div>
            ) : products.length === 0 ? (
                <div style={{ textAlign: 'center', color: '#7f8c8d', marginTop: '60px', fontSize: '16px' }}>
                    🛍️ Hiện tại kho hàng đang được cập nhật, bạn học vui lòng quay lại sau nhé!
                </div>
            ) : (
                /* 📦 4. DANH SÁCH SẢN PHẨM DẠNG GRID LƯỚI ĐỘNG */
                <div style={{
                    display: 'grid',
                    gridTemplateColumns: 'repeat(auto-fill, minmax(280px, 1fr))', // Tự động co giãn cột thông minh theo màn hình
                    gap: '30px',
                    maxWidth: '1200px',
                    margin: '0 auto',
                    padding: '0 20px'
                }}>
                    {products.map((product) => (
                        <div
                            key={product.id}
                            // Bấm vào bất kỳ vị trí nào trên card sản phẩm sẽ điều hướng sang trang Chi Tiết
                            onClick={() => navigate(`/product/${product.id}`)}
                            onMouseEnter={() => setHoveredCard(product.id)}
                            onMouseLeave={() => setHoveredCard(null)}
                            style={{
                                backgroundColor: '#ffffff',
                                borderRadius: '16px',
                                overflow: 'hidden',
                                boxShadow: hoveredCard === product.id 
                                    ? '0 16px 32px rgba(0,0,0,0.12)' 
                                    : '0 4px 16px rgba(0,0,0,0.04)',
                                transform: hoveredCard === product.id ? 'translateY(-8px)' : 'translateY(0)',
                                transition: 'all 0.3s cubic-bezier(0.25, 0.8, 0.25, 1)',
                                cursor: 'pointer',
                                display: 'flex',
                                flexDirection: 'column'
                            }}
                        >
                            {/* KHU VỰC HÌNH ẢNH BALO */}
                            <div style={{ 
                                backgroundColor: '#f1f2f6', 
                                height: '280px', 
                                position: 'relative', 
                                display: 'flex', 
                                alignItems: 'center', 
                                justifyContent: 'center',
                                overflow: 'hidden'
                            }}>
                                <img 
                                    // Map đúng thuộc tính ảnh từ Backend của bạn, nếu không có sẽ lấy ảnh balo mặc định dưới đây
                                    src={product.imageUrl || "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500&auto=format&fit=crop&q=60"} 
                                    alt={product.name}
                                    style={{ 
                                        width: '100%', 
                                        height: '100%', 
                                        objectFit: 'cover', 
                                        transition: 'transform 0.5s ease', 
                                        transform: hoveredCard === product.id ? 'scale(1.06)' : 'scale(1)' 
                                    }}
                                />
                                {/* Tag khuyến mãi nhỏ xinh dán trên ảnh */}
                                <span style={{ 
                                    position: 'absolute', 
                                    top: '14px', 
                                    left: '14px', 
                                    backgroundColor: '#ff4757', 
                                    color: 'white', 
                                    padding: '5px 12px', 
                                    borderRadius: '20px', 
                                    fontSize: '11px', 
                                    fontWeight: 'bold',
                                    boxShadow: '0 2px 8px rgba(255,71,87,0.3)'
                                }}>
                                    HSSV -10%
                                </span>
                            </div>

                            {/* KHU VỰC THÔNG TIN SẢN PHẨM */}
                            <div style={{ padding: '20px', display: 'flex', flexDirection: 'column', flexGrow: 1 }}>
                                {/* Tên sản phẩm */}
                                <h3 style={{ 
                                    fontSize: '16px', 
                                    color: '#2c3e50', 
                                    margin: '0 0 8px 0', 
                                    fontWeight: '700', 
                                    lineHeight: '1.4', 
                                    height: '44px', 
                                    overflow: 'hidden',
                                    display: '-webkit-box',
                                    WebkitLineClamp: 2,
                                    WebkitBoxOrient: 'vertical'
                                }}>
                                    {product.name || product.productName}
                                </h3>
                                
                                {/* Mô tả ngắn gọn */}
                                <p style={{ 
                                    fontSize: '13px', 
                                    color: '#7f8c8d', 
                                    margin: '0 0 18px 0', 
                                    overflow: 'hidden', 
                                    textOverflow: 'ellipsis', 
                                    whiteSpace: 'nowrap' 
                                }}>
                                    {product.description || "Chất vải canvas Oxford chống nước, đệm lưng chống gù..."}
                                </p>

                                {/* Giá tiền và nút mua hàng */}
                                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginTop: 'auto' }}>
                                    <div>
                                        <span style={{ fontSize: '18px', color: '#ff4757', fontWeight: '800' }}>
                                            {product.price ? `${product.price.toLocaleString('vi-VN')} đ` : "350.000 đ"}
                                        </span>
                                    </div>
                                    
                                    <button style={{ 
                                        backgroundColor: '#3498db', 
                                        color: 'white', 
                                        border: 'none', 
                                        padding: '8px 16px', 
                                        borderRadius: '20px', 
                                        fontWeight: '600', 
                                        fontSize: '12px',
                                        cursor: 'pointer',
                                        boxShadow: '0 4px 10px rgba(52,152,219,0.2)',
                                        transition: 'background 0.2s'
                                    }}>
                                        Xem ngay ✨
                                    </button>
                                </div>
                            </div>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
}