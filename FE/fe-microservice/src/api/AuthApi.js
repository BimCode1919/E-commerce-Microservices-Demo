const BASE_URL = 'identity-service';
import axios from "../config/CustomAxios"; 



export const login = (form) => axios.post(BASE_URL + "/auth/login", form);

export const register = (data) => axios.post(BASE_URL + "/auth/register", data);
