import React, { createContext, useState, useContext, useEffect } from 'react';

const AuthContext = createContext(null);

export const AuthProvider = ({ children }) => {
  const [token, setToken] = useState(sessionStorage.getItem('token'));
  const [username, setUsername] = useState(sessionStorage.getItem('username'));

  // Hàm xử lý khi đăng nhập thành công
  const login = (jwtToken, user) => {
    sessionStorage.setItem('token', jwtToken);
    sessionStorage.setItem('username', user);
    setToken(jwtToken);
    setUsername(user);
  };

  // Hàm xử lý khi bấm đăng xuất
  const logout = () => {
    sessionStorage.clear(); // Xóa sạch token và username trong session
    setToken(null);
    setUsername(null);
  };

  return (
    <AuthContext.Provider value={{ token, username, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => useContext(AuthContext);