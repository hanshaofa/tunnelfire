import Vue from "vue";
import Router from "vue-router";
import routes from './routes';
import api from '../api';
import NProgress from 'nprogress' // progress bar
import 'nprogress/nprogress.css' // progress bar style
import { message } from 'ant-design-vue'

NProgress.configure({ showSpinner: false }) // NProgress Configuration

const originalPush = Router.prototype.push;
Router.prototype.push = function push(location) {
  return originalPush.call(this, location).catch(err => err)
}

Vue.use(Router);
const router = new Router({
  mode: 'hash',
  //mode: (process.env.NODE_ENV == 'development') ? 'hash' : 'history',
  // base: 'template', // history模式匹配二级目录
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition && to.meta.keepAlive) {
      return savedPosition;
    }
    return new Promise((resolve, reject) => {
      setTimeout(function () {
        resolve({ x: 0, y: 0 });
      }, 200)
    })
  },
  routes
});

const routerList = function (menu) {
  menu = menu || [];
  return menu.map(item => {
    let { path, name, keepAlive, component, children, route, redirect } = item;
    let obj = { path, meta: { keepAlive, title: name, route, redirect }, children: [], route, redirect };
    if (component) {
      obj['component'] = resolve => require([`@/pages${component}.vue`], resolve);
    }
    if (children) {
      obj.children = routerList(children)
    }
    return obj;
  })
}

const addRouter = function (menu) {
  routerList(menu).forEach(item => {
    if (item.route) {
      router.addRoute('layout', item)
    } else {
      router.addRoute(item)
    }
  });
}

router.beforeEach((to, form, next) => {
  NProgress.start() // start progress bar
  let menu = Vue.ls.get('MENU');
  if (to.path == '/login') {
    sessionStorage.clear();
    Vue.ls.clear();
    next();
    NProgress.done();
    return;
  }
  // if (!sessionStorage.getItem('token')) {
  //   next({ path: '/login', replace: true });
  //   return;
  // }
  if (to.path != '/login' && to.path != '/404') {
    if (!menu || (menu && menu.length == 0)) {
      api.common.queryUserData().then(json => {
        let { menus, permissions, lastFlag, managerFlag } = json.data;
        Vue.ls.set('LASTFLAG', lastFlag)
        Vue.ls.set('MANAGERFLAG', managerFlag)
        Vue.ls.set('MENU', menus)
        Vue.ls.set('POWERS', permissions)
        if (menus) {
          addRouter(menus);
          next({ ...to, replace: true });
        } else {
          message.warning('该账号未设置菜单角色权限，请先设置菜单权限');
        }
      })
    } else {
      next();
      NProgress.done();
    }
  } else {
    next()
    NProgress.done()
  }
})


export {
  router,
  addRouter
};
