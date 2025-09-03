//静态
const staticRoutes = [
  {
    path: `/`, name: 'layout', redirect: `/login`, component: () => import('@/pages/Index.vue'),
    children: [
      {
        path: `home`,
        meta: { title: '首页' },
        component: () => import('@/pages/monitor/index.vue')
      },
    ]
  },
  {
    path: `/LargeScreen`,
    meta: { title: '登录页' },
    component: () => import('@/pages/LargeScreen.vue')
  },
  {
    path: `/login`,
    meta: { title: '登录页' },
    component: () => import('@/pages/Login.vue')
  },
  {
    path: '*',
    meta: { title: '' },
    component: () => import('@/pages/404.vue')
  },
  {
    path: '/404',
    meta: { title: '' },
    component: () => import('@/pages/404.vue')
  },
];

export default staticRoutes;
