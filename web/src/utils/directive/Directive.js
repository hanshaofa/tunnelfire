/**
 * 导入用到的指令
 */
import Vue from 'vue';
import WidgetDragStart from "./WidgetDragStart";
import WidgetDrop from "./WidgetDrop";
import auth from './Auth'
import preview from './Preview'
import autoFocus from './Focus'

const directives = {
  'widget-drag': WidgetDragStart,
  'widget-drop': WidgetDrop,
  auth,
  preview,
  autoFocus
}

Object.keys(directives).forEach(key => Vue.directive(key, directives[key]));
