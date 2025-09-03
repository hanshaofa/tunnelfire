'use strict'
const merge = require('webpack-merge')
const prodEnv = require('./prod.env')

module.exports = merge(prodEnv, {
  NODE_ENV: '"development"',
  BASE_API: '`/api`',
  REMOTE_API: '`http://192.168.110.251:8211/api`',
  DOWNLOAD_URL: `"http://192.168.110.251:8211"` // 工具库下载地址
})
