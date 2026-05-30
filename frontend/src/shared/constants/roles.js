export const ROLES = {
  SYSTEM_ADMIN: 'SYSTEM_ADMIN',
  LAB_ADMIN: 'LAB_ADMIN',
  GROUP_ADMIN: 'GROUP_ADMIN',
  LAB_MANAGER: 'LAB_MANAGER',
  LAB_MEMBER: 'LAB_MEMBER',
  USER: 'USER',
};

export const ROLE_LABELS = {
  SYSTEM_ADMIN: '시스템 관리자',
  LAB_ADMIN: '연구실 관리자',
  GROUP_ADMIN: '학과 관리자',
  LAB_MANAGER: '연구실 책임자',
  LAB_MEMBER: '연구실 구성원',
  USER: '일반 사용자',
};

// 승인 시 부여 가능한 권한 옵션
export const ROLE_OPTIONS = Object.keys(ROLE_LABELS).map((key) => ({
  value: key,
  label: ROLE_LABELS[key],
}));

export const ADMIN_ROLES = ['SYSTEM_ADMIN', 'LAB_ADMIN'];
