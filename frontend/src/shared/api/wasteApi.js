import axiosInstance from './axiosInstance';

export const getWastes = () => axiosInstance.get('/wastes');
export const getWaste = (id) => axiosInstance.get(`/wastes/${id}`);
export const createWaste = (data) => axiosInstance.post('/wastes', data);
