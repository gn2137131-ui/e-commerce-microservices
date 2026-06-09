import axios from 'axios';

const axiosClient = axios.create({
    baseURL: 'http://localhost:8060', // 🔥 ĐỂ GỐC LÀ 8060 (Cổng API Gateway)
    headers: {
        'Content-Type': 'application/json',
    }
});

// 🔥 TỰ ĐỘNG ĐÍNH KÈM JWT TOKEN TỪ SESSION STORAGE TRƯỚC KHI GỬI REQUEST
axiosClient.interceptors.request.use(
    (config) => {
        // Lấy mã token "vé thông hành" từ sessionStorage
        const token = sessionStorage.getItem('token');
        
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    }, 
    (error) => {
        return Promise.reject(error);
    }
);

export default axiosClient;