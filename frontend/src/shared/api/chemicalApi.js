import axiosInstance from './axiosInstance';

export const getChemicals = () => axiosInstance.get('/chemicals');
export const getChemical = (id) => axiosInstance.get(`/chemicals/${id}`);
export const createChemical = (data) => axiosInstance.post('/chemicals', data);
