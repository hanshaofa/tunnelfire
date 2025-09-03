import { updateTheme, updateColorWeak, colorList, animationList } from '@/pages/common/setting/settingConfig'
export default {
    data() {
        return {
            colorList,
            animationList,
            headerDisabled: false,
        }
    },
    methods: {
        changeColorWeak(colorWeak) {
            if (this.$config.colorWeak !== colorWeak) {
                this.$config.setColorWeak(colorWeak);
                updateColorWeak(colorWeak);
            }
        },
        changeMultipage(multipage) {
            if (this.$config.multipage !== multipage) {
                this.$config.setMultipage(multipage);
            }
        },
        changeLayout(layout) {
            this.$config.setLayoutMode(layout);
            if (layout == 'MixLayout') {
                this.$config.setFixedHeader(true);
                this.headerDisabled = true;
            } else {
                this.headerDisabled = false;
            }
        },
        changeMenuTheme(theme) {
            if (this.$config.theme !== theme) {
                this.$config.setTheme(theme);
            }
        },
        changeFixedHeader(fixedHeader) {
            this.$config.setFixedHeader(fixedHeader);
            if (!fixedHeader) this.changeFixedTabs(fixedHeader);
        },
        changeFixedSide(fixedSide) {
            this.$config.setFixedSide(fixedSide);
        },
        changeFixedTabs(fixedTabs) {
            this.$config.setFixedTabs(fixedTabs);
            if (fixedTabs) this.changeFixedHeader(fixedTabs);
        },
        changeColor(color) {
            if (this.$config.primaryColor !== color) {
                this.$config.setPrimaryColor(color);
                updateTheme(color)
            }
        },
        changeErrorType(errorType) {
            if (this.$config.errorType !== errorType) {
                this.$config.setErrorType(errorType);
            }
        },
        changeAnimation(animation) {
            if (this.$config.animation !== animation) {
                this.$config.setAnimation(animation);
            }
        }
    },
    mounted() {
        if (this.$ls.get('theme')) this.changeMenuTheme(this.$ls.get('theme'));
        if (this.$ls.get('primaryColor')) this.changeColor(this.$ls.get('primaryColor'));
        if (this.$ls.get('errorType')) this.changeErrorType(this.$ls.get('errorType'));
        if (this.$ls.get('multipage') != null) this.changeMultipage(this.$ls.get('multipage'));
        if (this.$ls.get('layoutMode')) this.changeLayout(this.$ls.get('layoutMode'));
        if (this.$ls.get('colorWeak')) this.changeColorWeak(this.$ls.get('colorWeak'));
        if (this.$ls.get('animation')) this.changeAnimation(this.$ls.get('animation'));
        if (this.$ls.get('fixedHeader')) this.changeFixedHeader(this.$ls.get('fixedHeader'));
        if (this.$ls.get('fixedSide')) this.changeFixedSide(this.$ls.get('fixedSide'));
        if (this.$ls.get('fixedTabs')) this.changeFixedTabs(this.$ls.get('fixedTabs'));
    },
}
