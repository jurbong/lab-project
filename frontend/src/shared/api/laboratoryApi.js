import axiosInstance from './axiosInstance';

export const getLaboratories = () => axiosInstance.get('/laboratories');
export const getLaboratory = (id) => axiosInstance.get(`/laboratories/${id}`);
export const createLaboratory = (data) => axiosInstance.post('/laboratories', data);
