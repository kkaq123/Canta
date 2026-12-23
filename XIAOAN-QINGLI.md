# 小安清理（开源自用定制）

基于开源项目 [Canta](https://github.com/samolego/Canta)（原作者 samolego，LGPL-3.0，v4.1.0）
的个人自用定制版，**不是官方原版**。卸载名单与说明感谢
[Universal Debloater Alliance (UAD)](https://github.com/Universal-Debloater-Alliance/universal-android-debloater-next-generation)，
免 Root 卸载能力来自 [Shizuku](https://shizuku.rikka.app/)。

## 定制内容
- 包名 `com.xiaoan.qingli`（可与原版 Canta 共存），应用名「小安清理」，防自卸包名同步修改。
- 翠绿静态主题（不跟随系统动态取色）+ 翠绿垃圾桶图标。
- 内置国产厂商预装名单 139 条（小米/OPPO/vivo/华为/荣耀/魅族/一加/realme/中兴努比亚/联想/传音），
  叠加在 UAD 名单之上；UAD 已标 EXPERT/UNSAFE 的绝不降级，说明带【国产预装·厂商】前缀。
- EXPERT/UNSAFE 危险包整卡红描边、浅红底、红字；UNSAFE 默认不可勾选（原有保护保留）。
- 权限与原版相同，仅 3 个：QUERY_ALL_PACKAGES、INTERNET、ACCESS_NETWORK_STATE。

## 签名说明（重要）
debug 包用仓库内 `debug.keystore.b64` 解码出的固定 debug 钥匙签名（与小安系其他自用包同一把），
保证每次云编译可覆盖升级。**这是公开的 debug 私钥，只能自用**：不要把它当正式签名，
也不要安装来历不明、声称同签名的包。

## 云编译状态
GitHub App 没有 Workflows 写权限，`.github/workflows/` 的改动（build 改 debug+contents:read、
停用 release/docs/crowdin）无法通过连接器推送，本地已备好待推。
当前出包路径：先在 fork 的 Actions 页启用 workflows，再用 PR 触发上游
`pull_request_build.yml` 的 debug 构建（产物 app-debug），签名已由 gradle 固定。
