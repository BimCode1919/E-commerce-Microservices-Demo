import React, { createContext, useState, useEffect } from "react";
import { getProfileUser } from "../api/userApi";

// Tạo Context
export const UserContext = createContext();

export const UserProvider = ({ children }) => {
  const [user, setUser] = useState(null);

  // loadUser khi component mount
  useEffect(() => {
    loadUser();
  }, []);

  const login = (jwtToken) => {
    localStorage.setItem("token", jwtToken);
  };

  const logout = () => {
    localStorage.removeItem("token");
    setUser(null);
  };

  const loadUser = () => {
    const storedUser = getProfileUser();
    if (storedUser) {
      setUser(JSON.parse(storedUser));
    }
  };

  return (
    <UserContext.Provider value={{ user, login, logout, loadUser }}>
      {children}
    </UserContext.Provider>
  );
};
