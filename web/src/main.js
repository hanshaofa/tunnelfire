// The Vue build version to load with the `import` command
// (runtime-only or standalone) has been set in webpack.base.conf with an alias.
import 'babel-polyfill'
import Vue from 'vue';
import App from './App.vue';
import Antd from 'ant-design-vue'
import Storage from 'vue-ls'
import 'ant-design-vue/dist/antd.less';
import './assets/less/common.less';
import './assets/less/component.less'
import './utils/global'
import Config from '@/Config';
/*import './mack';*/
import vueBus from '@/utils/vueBus';
import { router, addRouter } from './router';
// 挂载全局使用的方法

// 表格
import VueDraggableResizable from 'vue-draggable-resizable'
import 'vue-draggable-resizable/dist/VueDraggableResizable.css'

Vue.component('vue-draggable-resizable', VueDraggableResizable)


Vue.config.productionTip = false;
Vue.use(Antd)
Vue.use(vueBus)
Vue.use(Storage, Config.storageOptions)
addRouter(Vue.ls.get('MENU'));
/* eslint-disable no-new */
new Vue({
  render: h => h(App),
  router
}).$mount('#app');
