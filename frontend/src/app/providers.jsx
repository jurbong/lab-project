import { BrowserRouter } from 'react-router-dom';

// 전역 Provider 모음 (라우터 등). 추후 상태관리 Provider 추가 가능
export default function Providers({ children }) {
  return <BrowserRouter>{children}</BrowserRouter>;
}
