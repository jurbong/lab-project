import { Routes, Route, Navigate } from 'react-router-dom';
import ProtectedRoute from '../shared/components/ProtectedRoute';
import MainLayout from '../shared/components/layout/MainLayout';

import LoginPage from '../pages/auth/LoginPage';
import SignupPage from '../pages/auth/SignupPage';
import UserListPage from '../pages/users/UserListPage';
import UserApprovalPage from '../pages/users/UserApprovalPage';
import LaboratoryListPage from '../pages/laboratories/LaboratoryListPage';
import LaboratoryRegisterPage from '../pages/laboratories/LaboratoryRegisterPage';
import LaboratoryDetailPage from '../pages/laboratories/LaboratoryDetailPage';
import ChemicalListPage from '../pages/chemicals/ChemicalListPage';
import ChemicalRegisterPage from '../pages/chemicals/ChemicalRegisterPage';
import WasteListPage from '../pages/wastes/WasteListPage';
import WasteRegisterPage from '../pages/wastes/WasteRegisterPage';
import InspectionListPage from '../pages/inspections/InspectionListPage';
import InspectionRegisterPage from '../pages/inspections/InspectionRegisterPage';
import EducationListPage from '../pages/educations/EducationListPage';
import EducationRegisterPage from '../pages/educations/EducationRegisterPage';
import EducationPlayerPage from '../pages/educations/EducationPlayerPage';

export default function AppRoutes() {
  return (
    <Routes>
      {/* 공개 라우트 */}
      <Route path="/login" element={<LoginPage />} />
      <Route path="/signup" element={<SignupPage />} />

      {/* 로그인 필요 라우트 */}
      <Route element={<ProtectedRoute />}>
        <Route element={<MainLayout />}>
          <Route path="/" element={<Navigate to="/laboratories" replace />} />

          <Route path="/users" element={<UserListPage />} />
          <Route path="/users/approval" element={<UserApprovalPage />} />

          <Route path="/laboratories" element={<LaboratoryListPage />} />
          <Route path="/laboratories/register" element={<LaboratoryRegisterPage />} />
          <Route path="/laboratories/:id" element={<LaboratoryDetailPage />} />

          <Route path="/chemicals" element={<ChemicalListPage />} />
          <Route path="/chemicals/register" element={<ChemicalRegisterPage />} />

          <Route path="/wastes" element={<WasteListPage />} />
          <Route path="/wastes/register" element={<WasteRegisterPage />} />

          <Route path="/inspections" element={<InspectionListPage />} />
          <Route path="/inspections/register" element={<InspectionRegisterPage />} />

          <Route path="/educations" element={<EducationListPage />} />
          <Route path="/educations/register" element={<EducationRegisterPage />} />
          <Route path="/educations/:id/play" element={<EducationPlayerPage />} />
        </Route>
      </Route>

      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}
