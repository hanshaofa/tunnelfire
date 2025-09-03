<template>
  <a-drawer :title="title" :width="width" :closable="false" :visible="visible" @close="_handleClose">
    <div :style="{ marginBottom: '24px' }">
      <h3 class="setting-drawer-title">整体风格设置</h3>
      <div class="flex-layout setting-drawer">
        <a-tooltip>
          <template slot="title">
            暗色菜单风格
          </template>
          <div class="setting-drawer-item" @click="changeMenuTheme('dark')">
            <lk-config-mode mode="dark" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.theme === 'dark'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>

        <a-tooltip>
          <template slot="title">
            亮色菜单风格
          </template>
          <div class="setting-drawer-item" @click="changeMenuTheme('light')">
            <lk-config-mode mode="light" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.theme !== 'dark'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>
      </div>
    </div>
    <a-divider />
    <div :style="{ marginBottom: '24px' }">
      <h3 class="setting-drawer-title">主题色</h3>

      <div style="height: 20px">
        <lk-color :value="$config.primaryColor" :showAlpha="false" :presetColors="colorList.map(item => item.color)"
          @change="changeColor"></lk-color>
      </div>
    </div>
    <a-divider />


    <div :style="{ marginBottom: '24px' }">
      <h3 class="setting-drawer-title">错误提示风格</h3>
      <div class="flex-layout setting-drawer">
        <a-tooltip>
          <template slot="title">
            通知提醒框
          </template>
          <div class="setting-drawer-item" @click="changeErrorType('notice')">
            <lk-config-mode mode="notice" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.errorType === 'notice'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>

        <a-tooltip>
          <template slot="title">
            轻提示
          </template>
          <div class="setting-drawer-item" @click="changeErrorType('message')">
            <lk-config-mode mode="message" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.errorType === 'message'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>
      </div>
    </div>
    <a-divider />

    <!-- <div :style="{ marginBottom: '24px' }">
      <h3 class="setting-drawer-index-title">导航模式</h3>

      <div class="setting-drawer-blockChecbox">
        <a-tooltip>
          <template slot="title">
            侧边栏布局
          </template>
          <div class="setting-drawer-item" @click="changeLayout('SideLayout')">
            <lk-config-mode mode="SideLayout" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.layoutMode === 'SideLayout'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>

        <a-tooltip>
          <template slot="title">
            顶部栏布局
          </template>
          <div class="setting-drawer-item" @click="changeLayout('BasicLayout')">
            <lk-config-mode mode="BasicLayout" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.layoutMode == 'BasicLayout'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>

        <a-tooltip>
          <template slot="title">
            混合布局
          </template>
          <div class="setting-drawer-item" @click="changeLayout('MixLayout')">
            <lk-config-mode mode="MixLayout" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.layoutMode == 'MixLayout'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>

        <a-tooltip>
          <template slot="title">
            左侧混合布局
          </template>
          <div class="setting-drawer-item" @click="changeLayout('DualMenuLayout')">
            <lk-config-mode mode="DualMenuLayout" :width="42" :height="38" class="mode-canvas"></lk-config-mode>
            <div class="setting-drawer-selectIcon" v-if="$config.layoutMode == 'DualMenuLayout'">
              <a-icon type="check" />
            </div>
          </div>
        </a-tooltip>
      </div>

      <a-list :split="false">
        <a-list-item>
          <a-switch slot="actions" size="small" :disabled="headerDisabled" :checked="$config.fixedHeader"
            @change="changeFixedHeader" />
          <a-list-item-meta>
            <div slot="title">固定Header</div>
          </a-list-item-meta>
        </a-list-item>
        <a-list-item>
          <a-switch slot="actions" size="small" :checked="$config.fixedSide" @change="changeFixedSide" />
          <a-list-item-meta>
            <div slot="title">固定侧边菜单</div>
          </a-list-item-meta>
        </a-list-item>
      </a-list>

    </div>
    <a-divider /> -->

    <div :style="{ marginBottom: '24px' }">
      <h3 class="setting-drawer-index-title">其他设置</h3>
      <div>
        <a-list :split="false">
          <a-list-item>
            <lk-choose slot="actions" :value="$config.animation" :list="animationList" type="select"
              @change="changeAnimation" placeholder="请选择路由动画" style="width:112px;">
            </lk-choose>
            <a-list-item-meta>
              <div slot="title">路由动画</div>
            </a-list-item-meta>
          </a-list-item>
          <a-list-item>
            <a-switch slot="actions" size="small" :defaultChecked="$config.colorWeak" @change="changeColorWeak" />
            <a-list-item-meta>
              <div slot="title">色弱模式</div>
            </a-list-item-meta>
          </a-list-item>
          <a-list-item>
            <a-switch slot="actions" size="small" :defaultChecked="$config.multipage" @change="changeMultipage" />
            <a-list-item-meta>
              <div slot="title">多页签模式</div>
            </a-list-item-meta>
          </a-list-item>
          <!-- <a-list-item>
            <a-switch slot="actions" size="small" :checked="$config.fixedTabs" @change="changeFixedTabs" />
            <a-list-item-meta>
              <div slot="title">固定多标签</div>
            </a-list-item-meta>
          </a-list-item> -->
        </a-list>
      </div>
    </div>

    <a-divider />
    <div :style="{ marginBottom: '24px' }" v-if="show">
      <a-alert type="warning">
        <span slot="message">
          配置栏只在开发环境用于预览，生产环境不会展现，请手动修改配置文件
          <a>src/Config.js</a>
        </span>
      </a-alert>
    </div>

  </a-drawer>
</template>
<script>
import mixins from "@/utils/mixins/drawer";
import settingMixins from "@/utils/mixins/setting";
export default {
  mixins: [mixins, settingMixins],
  data() {
    return {
      show: process.env.NODE_ENV !== 'production'
    }
  }
}
</script>
<style lang="less" scoped>
.setting-drawer-title {}

.setting-drawer {
  .setting-drawer-item {
    padding-right: 18px;
    position: relative;
    border-radius: 4px;
    cursor: pointer;

    img {
      width: 48px;
    }

    .setting-drawer-selectIcon {
      position: absolute;
      top: 0;
      right: 0;
      width: 100%;
      padding-top: 15px;
      padding-left: 24px;
      height: 100%;
      color: #1890ff;
      font-size: 14px;
      font-weight: 700;
    }
  }
}

.setting-drawer-blockChecbox {
  display: flex;

  .setting-drawer-item {
    margin-right: 16px;
    position: relative;
    border-radius: 4px;
    cursor: pointer;

    img {
      width: 48px;
    }

    .setting-drawer-selectIcon {
      position: absolute;
      top: 0;
      right: 0;
      width: 100%;
      padding-top: 15px;
      padding-left: 24px;
      height: 100%;
      color: #1890ff;
      font-size: 14px;
      font-weight: 700;
    }
  }
}

.mode-canvas {
  box-shadow: 0 1px 4px 0 rgba(0, 21, 41, .12);
}
</style>