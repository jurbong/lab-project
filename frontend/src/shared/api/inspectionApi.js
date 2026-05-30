import axiosInstance from './axiosInstance';

// 백엔드 경로는 /inspection-forms 입니다 (프론트 메뉴 경로 /inspections 와 다름)
export const getInspectionForms = () => axiosInstance.get('/inspection-forms');
export const getInspectionForm = (id) => axiosInstance.get(`/inspection-forms/${id}`);
export const createInspectionForm = (data) => axiosInstance.post('/inspection-forms', data);
