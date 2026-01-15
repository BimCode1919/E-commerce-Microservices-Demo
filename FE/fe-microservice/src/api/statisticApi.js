import customsAxios from "../config/CustomAxios"

const BASE_URL = 'stats-service/stats'; 

export const getStats = () => customsAxios.get(BASE_URL);

export const restartStats = () => customsAxios.post(BASE_URL);