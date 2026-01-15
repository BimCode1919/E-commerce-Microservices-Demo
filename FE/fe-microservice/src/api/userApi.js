// 📂 src/api/userApi.js
import axios from '../config/CustomAxios';

export const getUserProfile = async () => {
  const response = await axios.get('/user-service/users/user');
  return response.data.data;
  
};

export const updateUserProfile = async (dto) => {
  const response = await axios.put('/user-service/users/', dto);
  return response.data.data;
};