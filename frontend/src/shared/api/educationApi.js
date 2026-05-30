import axiosInstance from './axiosInstance';

// 백엔드 경로는 /education-videos 입니다 (프론트 메뉴 경로 /educations 와 다름)
export const getEducationVideos = () => axiosInstance.get('/education-videos');
export const getEducationVideo = (id) => axiosInstance.get(`/education-videos/${id}`);
export const createEducationVideo = (data) => axiosInstance.post('/education-videos', data);
