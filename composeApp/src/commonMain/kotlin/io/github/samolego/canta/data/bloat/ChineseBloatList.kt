package io.github.samolego.canta.data.bloat

import io.github.samolego.canta.data.app.AppBadgeInfo

/**
 * 小安清理 built-in list of common Chinese OEM pre-installed packages
 * (Xiaomi / OPPO / vivo / Huawei / Honor / Meizu / OnePlus / realme /
 * ZTE / Nubia / Lenovo and similar), layered on top of the UAD list.
 *
 * Safety rules:
 * - A package UAD already marks EXPERT or UNSAFE is never downgraded;
 *   the merged level is always the more severe of the two.
 * - Entries here default to ADVANCED unless they are clearly pure
 *   ads / games / shopping preloads (RECOMMENDED) or core account /
 *   security / cloud components (EXPERT). Nothing here is UNSAFE:
 *   only UAD may declare a package unsafe.
 * - Descriptions are prefixed with 【国产预装·厂商】 so the source is clear.
 * Removing any of these is still at the user's own risk; when in doubt,
 * keep it. Most can be restored from the "Uninstalled apps" tab.
 */
data class ChineseBloatEntry(
    val vendor: String,
    val description: String,
    val badgeInfo: AppBadgeInfo = AppBadgeInfo.ADVANCED,
)

private fun e(vendor: String, description: String, badge: AppBadgeInfo = AppBadgeInfo.ADVANCED) =
    ChineseBloatEntry(vendor, description, badge)

private val R = AppBadgeInfo.RECOMMENDED
private val X = AppBadgeInfo.EXPERT

val CHINESE_BLOAT_LIST: Map<String, ChineseBloatEntry> = mapOf(
    // ---- 小米 / Redmi / HyperOS ----
    "com.miui.analytics" to e("小米", "小米数据分析/统计服务，常驻收集使用数据，一般可删。"),
    "com.miui.msa.global" to e("小米", "MIUI 广告服务（MSA），系统广告投放组件，一般可删。", R),
    "com.xiaomi.ab" to e("小米", "小米 A/B 测试与灰度配置组件，一般可删。"),
    "com.miui.daemon" to e("小米", "MIUI 守护/数据上报组件，一般可删。"),
    "com.xiaomi.joyose" to e("小米", "Joyose 云控/游戏性能调度，可能影响帧率调度，慎删。"),
    "com.miui.hybrid" to e("小米", "快应用服务框架，承载快应用，一般可删。"),
    "com.miui.hybrid.accessory" to e("小米", "快应用配件组件，一般可删。", R),
    "com.xiaomi.gamecenter" to e("小米", "小米游戏中心预装，一般可删。", R),
    "com.xiaomi.gamecenter.sdk.service" to e("小米", "游戏中心 SDK 服务，一般可删。", R),
    "com.miui.player" to e("小米", "小米音乐播放器，可用第三方替代。"),
    "com.miui.video" to e("小米", "小米视频预装，一般可删。", R),
    "com.miui.compass" to e("小米", "指南针预装，一般可删。", R),
    "com.miui.notes" to e("小米", "小米笔记，删除前确认无重要笔记/同步。"),
    "com.miui.weather2" to e("小米", "小米天气，可用第三方替代。"),
    "com.miui.cleanmaster" to e("小米", "手机管家清理组件，删后管家清理功能受影响。"),
    "com.miui.securitycenter" to e("小米", "手机管家/安全中心核心，关联权限与电量管理，慎删。", X),
    "com.miui.securityadd" to e("小米", "安全中心附加组件，慎删。", X),
    "com.xiaomi.account" to e("小米", "小米账号核心，删后小米云/查找设备等失效，慎删。", X),
    "com.miui.cloudservice" to e("小米", "小米云服务，删后云同步/备份失效，慎删。", X),
    "com.miui.cloudbackup" to e("小米", "小米云备份，删后云备份失效。"),
    "com.xiaomi.mipicks" to e("小米", "小米精选/应用推荐预装，一般可删。", R),
    "com.xiaomi.discover" to e("小米", "小米发现/内容推荐，一般可删。", R),
    "com.miui.personalassistant" to e("小米", "负一屏/智能助理，删后负一屏失效。"),
    "com.miui.voiceassist" to e("小米", "小爱同学语音助手，删后语音唤醒失效。"),
    "com.xiaomi.aiasst.service" to e("小米", "小爱 AI 服务组件，删后 AI 功能受影响。"),
    "com.miui.screenrecorder" to e("小米", "屏幕录制，删后系统录屏失效。"),
    "com.miui.screenshot" to e("小米", "系统截屏组件，慎删，可能影响截屏。", X),
    "com.xiaomi.scanner" to e("小米", "小米扫一扫，一般可删。", R),
    "com.miui.translationservice" to e("小米", "小米翻译服务，一般可删。"),
    "com.xiaomi.payment" to e("小米", "小米支付/米币服务，不用可删。"),
    "com.mipay.wallet" to e("小米", "小米钱包，删后 NFC 刷卡/公交卡可能失效，慎删。", X),
    "com.miui.nextpay" to e("小米", "小米支付组件，不用可删。"),
    "com.xiaomi.market" to e("小米", "小米应用商店，删后系统应用更新受影响。"),
    "com.xiaomi.smarthome" to e("小米", "米家预装，不用智能家居可删。", R),
    "com.duokan.reader" to e("小米", "多看阅读预装，一般可删。", R),
    "com.miui.fm" to e("小米", "收音机预装，一般可删。", R),
    "com.miui.bugreport" to e("小米", "用户反馈/抓日志组件，一般可删。"),
    "com.xiaomi.bsp.gps.nps" to e("小米", "定位辅助服务，慎删，可能影响定位。", X),
    "com.miui.powerkeeper" to e("小米", "电量与性能/省电策略核心，慎删。", X),
    "com.miui.guardprovider" to e("小米", "安全防护数据组件，慎删。", X),
    "com.xiaomi.xmsf" to e("小米", "小米推送服务，删后小米系应用推送受影响。"),
    "com.xiaomi.xmsfkeeper" to e("小米", "小米推送保活组件，一般可删。"),
    // ---- OPPO / 一加 / realme (ColorOS) ----
    "com.oppo.market" to e("OPPO", "OPPO 应用商店，删后系统应用更新受影响。"),
    "com.heytap.market" to e("OPPO", "欢太应用商店（ColorOS），删后应用更新受影响。"),
    "com.heytap.browser" to e("OPPO", "欢太浏览器，可用第三方替代。"),
    "com.coloros.browser" to e("OPPO", "ColorOS 浏览器，可用第三方替代。"),
    "com.heytap.music" to e("OPPO", "欢太音乐预装，一般可删。", R),
    "com.heytap.cloud" to e("OPPO", "欢太云服务，删后云同步/备份失效，慎删。", X),
    "com.coloros.cloud" to e("OPPO", "ColorOS 云服务，删后云备份失效，慎删。", X),
    "com.heytap.usercenter" to e("OPPO", "欢太账号中心，慎删。", X),
    "com.coloros.gamespace" to e("OPPO", "游戏空间，删后游戏加速/勿扰失效。"),
    "com.coloros.oppoguardelf" to e("OPPO", "安全守护组件，慎删。", X),
    "com.oppo.quicksearchbox" to e("OPPO", "全局搜索预装，一般可删。"),
    "com.coloros.assistantscreen" to e("OPPO", "负一屏/速览，删后负一屏失效。"),
    "com.heytap.pictorial" to e("OPPO", "锁屏杂志/画报广告，一般可删。", R),
    "com.coloros.lockassistant" to e("OPPO", "锁屏助手/锁屏内容，一般可删。", R),
    "com.oppo.music" to e("OPPO", "OPPO 音乐预装，一般可删。", R),
    "com.coloros.video" to e("OPPO", "ColorOS 视频预装，一般可删。", R),
    "com.heytap.themestore" to e("OPPO", "主题商店预装，一般可删。", R),
    "com.coloros.weather.service" to e("OPPO", "天气服务，删后桌面天气受影响。"),
    "com.oppo.aod" to e("OPPO", "息屏显示，删后 AOD 失效。"),
    "com.heytap.habit.analysis" to e("OPPO", "使用习惯分析/数据统计，一般可删。"),
    "com.coloros.bootreg" to e("OPPO", "开机注册/数据上报组件，一般可删。"),
    "com.nearme.statistics.rom" to e("OPPO", "ColorOS 数据统计组件，一般可删。"),
    "com.nearme.atlas" to e("OPPO", "系统组件更新/云控，慎删。", X),
    "com.oplus.statistics.rom" to e("OPPO", "Oplus 数据统计组件，一般可删。"),
    "com.oplus.ota" to e("OPPO", "系统 OTA 更新核心，删后无法系统更新，慎删。", X),
    "com.realmecomm.app" to e("realme", "realme 社区预装，一般可删。", R),
    "com.oneplus.brickmode" to e("一加", "一加禅定模式，不用可删。"),
    // ---- vivo / iQOO (OriginOS) ----
    "com.vivo.appstore" to e("vivo", "vivo 应用商店，删后系统应用更新受影响。"),
    "com.bbk.appstore" to e("vivo", "vivo 应用商店（旧包名），删后应用更新受影响。"),
    "com.vivo.browser" to e("vivo", "vivo 浏览器，可用第三方替代。"),
    "com.vivo.music" to e("vivo", "vivo 音乐预装，一般可删。", R),
    "com.vivo.video" to e("vivo", "vivo 视频预装，一般可删。", R),
    "com.vivo.game" to e("vivo", "vivo 游戏中心预装，一般可删。", R),
    "com.vivo.account" to e("vivo", "vivo 账号核心，慎删。", X),
    "com.bbk.account" to e("vivo", "vivo 账号（旧包名），慎删。", X),
    "com.vivo.cloud" to e("vivo", "vivo 云服务，删后云备份失效，慎删。", X),
    "com.bbk.cloud" to e("vivo", "vivo 云服务（旧包名），慎删。", X),
    "com.vivo.assistant" to e("vivo", "Jovi 语音助手，删后语音功能失效。"),
    "com.vivo.globalsearch" to e("vivo", "全局搜索预装，一般可删。"),
    "com.vivo.widget.campaign" to e("vivo", "桌面运营/活动小部件，一般可删。", R),
    "com.bbk.theme" to e("vivo", "i 主题预装，一般可删。", R),
    "com.vivo.theme" to e("vivo", "主题商店预装，一般可删。", R),
    "com.vivo.wallet" to e("vivo", "vivo 钱包，删后 NFC 刷卡可能失效，慎删。", X),
    "com.vivo.easyshare" to e("vivo", "互传预装，不用可删。"),
    "com.vivo.abe" to e("vivo", "应用行为/数据统计组件，一般可删。"),
    "com.vivo.pem" to e("vivo", "耗电管理/后台策略核心，慎删。", X),
    "com.iqoo.secure" to e("vivo", "i 管家安全组件，慎删。", X),
    "com.vivo.privacy" to e("vivo", "隐私保护组件，慎删。", X),
    // ---- 华为 / 荣耀 ----
    "com.huawei.appmarket" to e("华为", "华为应用市场，删后系统应用更新受影响。"),
    "com.huawei.browser" to e("华为", "华为浏览器，可用第三方替代。"),
    "com.huawei.music" to e("华为", "华为音乐预装，一般可删。", R),
    "com.huawei.video" to e("华为", "华为视频预装，一般可删。", R),
    "com.huawei.gamebox" to e("华为", "华为游戏中心预装，一般可删。", R),
    "com.huawei.hwid" to e("华为", "华为账号核心，慎删。", X),
    "com.huawei.cloud" to e("华为", "华为云空间，删后云备份失效，慎删。", X),
    "com.huawei.wallet" to e("华为", "华为钱包，删后 NFC 刷卡/车钥匙可能失效，慎删。", X),
    "com.huawei.intelligent" to e("华为", "智慧助手/负一屏，删后负一屏失效。"),
    "com.huawei.vassistant" to e("华为", "小艺语音助手，删后语音功能失效。"),
    "com.huawei.search" to e("华为", "华为搜索预装，一般可删。"),
    "com.huawei.tips" to e("华为", "玩机技巧预装，一般可删。", R),
    "com.huawei.phoneservice" to e("华为", "服务/会员中心预装，一般可删。", R),
    "com.huawei.hwireless" to e("华为", "华为分享/无线投屏组件，慎删。"),
    "com.huawei.systemmanager" to e("华为", "手机管家核心，关联权限/电量管理，慎删。", X),
    "com.huawei.powergenie" to e("华为", "省电策略核心，慎删。", X),
    "com.huawei.android.pushagent" to e("华为", "华为推送服务，删后华为系应用推送受影响。"),
    "com.hihonor.appmarket" to e("荣耀", "荣耀应用市场，删后应用更新受影响。"),
    "com.hihonor.browser" to e("荣耀", "荣耀浏览器，可用第三方替代。"),
    "com.hihonor.music" to e("荣耀", "荣耀音乐预装，一般可删。", R),
    "com.hihonor.video" to e("荣耀", "荣耀视频预装，一般可删。", R),
    "com.hihonor.gamebox" to e("荣耀", "荣耀游戏中心预装，一般可删。", R),
    "com.hihonor.id" to e("荣耀", "荣耀账号核心，慎删。", X),
    "com.hihonor.cloud" to e("荣耀", "荣耀云空间，删后云备份失效，慎删。", X),
    "com.hihonor.wallet" to e("荣耀", "荣耀钱包，删后 NFC 刷卡可能失效，慎删。", X),
    "com.hihonor.intelligent" to e("荣耀", "智慧助手/负一屏，删后负一屏失效。"),
    "com.hihonor.vassistant" to e("荣耀", "YOYO 语音助手，删后语音功能失效。"),
    "com.hihonor.phoneservice" to e("荣耀", "我的荣耀/服务中心预装，一般可删。", R),
    "com.hihonor.systemmanager" to e("荣耀", "手机管家核心，慎删。", X),
    // ---- 魅族 / 中兴努比亚 / 联想 / 其他 ----
    "com.meizu.mstore" to e("魅族", "魅族应用商店，删后应用更新受影响。"),
    "com.meizu.flyme.update" to e("魅族", "Flyme 系统更新核心，慎删。", X),
    "com.meizu.account" to e("魅族", "魅族账号核心，慎删。", X),
    "com.meizu.cloud" to e("魅族", "魅族云服务，删后云备份失效，慎删。", X),
    "com.meizu.media.music" to e("魅族", "魅族音乐预装，一般可删。", R),
    "com.meizu.media.video" to e("魅族", "魅族视频预装，一般可删。", R),
    "com.meizu.media.reader" to e("魅族", "魅族阅读预装，一般可删。", R),
    "com.meizu.gamecenter.service" to e("魅族", "游戏中心服务预装，一般可删。", R),
    "com.meizu.voiceassistant" to e("魅族", "Aicy 语音助手，删后语音功能失效。"),
    "com.meizu.safe" to e("魅族", "手机管家安全核心，慎删。", X),
    "com.zte.heartyservice" to e("中兴", "中兴服务/会员中心预装，一般可删。", R),
    "com.zte.appstore" to e("中兴", "中兴应用商店，删后应用更新受影响。"),
    "cn.nubia.neostore" to e("努比亚", "努比亚应用商店，删后应用更新受影响。"),
    "cn.nubia.account" to e("努比亚", "努比亚账号核心，慎删。", X),
    "com.lenovo.leos.appstore" to e("联想", "联想应用商店，删后应用更新受影响。"),
    "com.lenovo.ue.device" to e("联想", "联想数据统计组件，一般可删。"),
    "com.lenovo.safecenter" to e("联想", "乐安全管家核心，慎删。", X),
    "com.transsion.hilauncher" to e("传音", "HiOS 桌面启动器，删前必须先装好替代桌面，慎删。", X),
    "com.transsion.phoenix" to e("传音", "Phoenix 浏览器预装，一般可删。", R),
    "com.transsion.store" to e("传音", "传音应用商店预装，一般可删。", R),
)

/** Severity order for merging; SYSTEM is a local badge, not a removal level. */
private fun severity(badge: AppBadgeInfo?): Int = when (badge) {
    AppBadgeInfo.RECOMMENDED -> 1
    AppBadgeInfo.ADVANCED -> 2
    AppBadgeInfo.EXPERT -> 3
    AppBadgeInfo.UNSAFE -> 4
    AppBadgeInfo.SYSTEM, null -> 0
}

/**
 * Merges a UAD entry with a Chinese OEM entry. The result is never less
 * severe than either source, so UAD EXPERT/UNSAFE can never be downgraded.
 */
fun mergeChineseBloat(uad: BloatData?, chinese: ChineseBloatEntry): BloatData {
    val badge = if (severity(uad?.badgeInfo) >= severity(chinese.badgeInfo)) {
        uad?.badgeInfo ?: chinese.badgeInfo
    } else {
        chinese.badgeInfo
    }
    val prefix = "【国产预装·${chinese.vendor}】${chinese.description}"
    val uadDescription = uad?.description?.takeIf { it.isNotBlank() }
    return BloatData(
        description = if (uadDescription != null) "$prefix\n\nUAD: $uadDescription" else prefix,
        badgeInfo = badge,
    )
}
