import Vue from 'vue';
class Config {
    constructor() {
        this.theme = 'dark'//主题 light/dark
        this.primaryColor = '#1890ff';//主题色
        this.errorType = 'notice'//错误提示类型[notice/message]
        this.multipage = true//是否启用多页签模式
        this.layoutMode = 'sidemenu';//sidemenu/topmenu
        this.colorWeak = false;//色弱模式
        this.layoutMode = 'SideLayout';//SideLayout/BasicLayout/DualMenuLayout/MixLayout
        this.fixedHeader = false;//固定 Header
        this.fixedSide = false;//固定侧边菜单
        this.fixedTabs = false;//固定多标签
        this.animation = '';//slide-fadein-up/slide-fadein-left/slide-fadein-right/fadein/zoom-fadein

        // vue-ls options
        this.storageOptions = {
            namespace: 'pro__', // key prefix
            name: 'ls', // name variable Vue.[ls] or this.[$ls],
            storage: 'local', // storage name session, local, memory
        }
    }

    setTheme(theme) {
        this.theme = theme;
        Vue.prototype.$ls.set('theme', theme)
    }

    setPrimaryColor(primaryColor) {
        this.primaryColor = primaryColor;
        Vue.prototype.$ls.set('primaryColor', primaryColor)
    }

    setErrorType(errorType) {
        this.errorType = errorType;
        Vue.prototype.$ls.set('errorType', errorType)
    }

    setMultipage(multipage) {
        this.multipage = multipage;
        Vue.prototype.$ls.set('multipage', multipage)
    }

    setLayoutMode(layoutMode) {
        this.layoutMode = layoutMode;
        Vue.prototype.$ls.set('layoutMode', layoutMode)
    }

    setColorWeak(colorWeak) {
        this.colorWeak = colorWeak;
        Vue.prototype.$ls.set('colorWeak', colorWeak)
    }

    setFixedHeader(fixedHeader) {
        this.fixedHeader = fixedHeader;
        Vue.prototype.$ls.set('fixedHeader', fixedHeader)
    }

    setFixedSide(fixedSide) {
        this.fixedSide = fixedSide;
        Vue.prototype.$ls.set('fixedSide', fixedSide)
    }

    setFixedTabs(fixedTabs) {
        this.fixedTabs = fixedTabs;
        Vue.prototype.$ls.set('fixedTabs', fixedTabs)
    }

    setAnimation(animation) {
        this.animation = animation;
        Vue.prototype.$ls.set('animation', animation)
    }
}

export default new Config();