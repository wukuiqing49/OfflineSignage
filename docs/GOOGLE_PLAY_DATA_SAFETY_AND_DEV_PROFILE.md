# Google Play Console 合规与开发者主页优化清单（Local Signage）

> 核查日期：2026-12-18｜核查源码：`v1.5.4`（`com.wkq.localsignage`）
> 本文档用于指导在 Google Play Console 中修正 **Data safety（数据安全）** 声明、升级 **开发者主页（`AndroidManTou`）** 品牌资产以及完善商店转化配置。

---

## 1. Data Safety（数据安全）逐项对照填写清单

> **核心风险提示**：线上商店当前显示 `No data collected`，但源码核查确认 Release 包默认启用了 **Firebase Analytics** 与 **DevHub 基础活跃/设备统计**（用户可在隐私设置中关闭）。建议立即按以下实测代码事实更新 Play Console Data safety 表单，避免合规审查风险。

### 1.1 代码实测采集边界

| SDK / 模块 | Release 状态 | 实际采集/处理内容 | 源码依据 |
| --- | --- | --- | --- |
| **本地业务媒体与配置** | 纯本地 | 图片、视频、HTML5、排期、局域网配对 Token 均仅存本机，**不上传云端** | `SignageStore.kt`、`KtorSignageServer.kt` |
| **广告 ID (`AD_ID`)** | 已移除 | Manifest 已通过 `tools:node="remove"` 移除 `AD_ID` 及 AdServices 权限；`enableAds = false` | `app/src/main/AndroidManifest.xml`、`FeatureAppEntry.kt` |
| **Firebase Analytics** | Release 开启 | 基础应用互动/诊断事件（无广告 ID） | `gradle/app-conventions.gradle`、`FeatureAppEntry.kt` |
| **DevHub SDK** | Release 默认开启（可关闭） | `AnalyticsMode.CORE_ONLY`：基础安装/活跃计数、设备基础信息（`collectDeviceInfo = true`）、系统语言地区（`collectLocale = true`）；不含自定义业务属性（`allowedEventProperties = emptySet()`） | `gradle/devhub-config.properties`、`LocalSignageApplication.kt`、`GoogleCommercialManager.kt` |
| **Google Play Billing** | 按需触发 | 订阅与一次性买断由 Google Play 托管，应用本地仅验证并缓存最小授权状态 | `BillingPlans.kt`、`EntitlementStore.kt` |

### 1.2 Play Console 表单建议勾选对照

1. **Does your app collect or share any of the required user data types?**
   - 选择：**Yes**（收集数据；不向第三方广告商出售或共享用于广告）
2. **Is all of the user data collected by your app encrypted in transit?**
   - 选择：**Yes**（Firebase 与 DevHub API `https://devhub.wukuiqing0409.workers.dev` 均使用 HTTPS 传输）
3. **Do you provide a way for users to request that their data is deleted?**
   - 选择：**Yes**，并填写统一域名下的删除说明页 URL（见第 3 节）
4. **Data types（建议按实际 SDK 勾选）**：
   - **App activity → App interactions**：Collected（Optional：用户可在隐私中心关闭统计）；Purpose：`Analytics`
   - **App info and performance → Diagnostics / Crash logs**（如 Firebase 默认上报）：Collected；Purpose：`Analytics`、`App functionality`
   - **Device or other IDs**：Collected（非广告 ID，仅应用/安装实例级分析标识与基础设备元数据）；Purpose：`Analytics`、`App functionality`
   - **Financial info → Purchase history**：由 Google Play Billing 处理；若申报则勾选 `App functionality`（用于恢复购买与权益校验）
   - **Photos and videos / Files and docs**：**不勾选**（全部媒体严格保存在设备本地私有目录与局域网，不离开用户设备上传云端）

*(最终提交前请结合 Play Console 审核提示与 Google Play 最新 Data safety 政策复核。)*

---

## 2. 开发者主页（`AndroidManTou`）优化配置

### 2.1 开发者简介（Tagline / Bio，Play Console 上限 140 字符）

- **English (Default — 87 / 140 chars)**：
  ```text
  Building reliable, local-first business tools and offline productivity apps for Android.
  ```
- **简体中文 (zh-CN — 34 / 140 chars)**：
  ```text
  专注本地优先与离线可靠的 Android 商业工具和效率应用，简洁高效、值得信赖。
  ```

### 2.2 开发者主页顶部头图（Header Image）

- **已生成文件**：`docs/promo_assets/01_google_play/04_developer_profile/developer_header_4096x2304.jpg`
- **规格校验**：`4096 × 2304` px（16:9，24-bit RGB JPEG，842.4 KB，符合 Google Play 开发者主页头图 ≤ 2 MB 官方要求，文字与视觉主体位于中央安全区，兼容手机与桌面端裁切）。

---

## 3. 商店详情、链接与转化综合优化项

| 优化项 | 线上现状 | 建议调整为 |
| --- | --- | --- |
| **商店文案（8 语种）** | 英文为 v2 旧稿（未披露 7 天试用与订阅/买断），其他语种滞后 | 上传已校验的 v3：`docs/GOOGLE_PLAY_STORE_LISTING_EN.md` 与 `docs/GOOGLE_PLAY_STORE_LISTING_I18N.md` |
| **应用分类** | `Tools` | 建议调整为 **`Business`**（更贴合数字标牌与电子餐牌 B 端采购搜索） |
| **隐私政策 URL** | `https://wukuiqing49.github.io/agreement/local_signage_privacy_policy.html` | 建议统一托管到产品官网域名：`https://offlinesignage.pages.dev/local_signage_privacy_policy.html` |
| **数据删除 URL** | 未在公开页显式统一 | 建议统一使用：`https://offlinesignage.pages.dev/local_signage_data_deletion.html` |
| **Feature Graphic / 视频封面** | 通用数据分析平板图（与产品脱节） | 替换为 `docs/promo_assets/01_google_play/01_feature_graphic/feature_graphic_1024x500.png` |
| **截图更新** | 含 `GLOBAL INNOVATE FORUM 2024` 过时年份 | 移除过时年份，并补充 **双区模板（Main + Sidebar）** 与 **8 语言 Web 控制台** 真实截图 |
| **评分冷启动（100+ 下载 0 评分）** | `core_google` 已内置 `RateAppController` / `GooglePlayReviewLauncher`，但 `app` 模块尚未调用 | 建议在下个版本于“首次成功发布内容并稳定播放”后温和触发 Google Play In-App Review（避免打断全屏广告播放，仅在用户主动打开配对/设置面板时触发） |
