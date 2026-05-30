import axiosInstance from './axiosInstance';

export const getUsers = () => axiosInstance.get('/users');
export const getPendingUsers = () => axiosInstance.get('/users/pending');
export const getUserOptions = () => axiosInstance.get('/users/options');
export const getUser = (id) => axiosInstance.get(`/users/${id}`);
export const approveUser = (id, data) => axiosInstance.post(`/users/${id}/approve`, data);
