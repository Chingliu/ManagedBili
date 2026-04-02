package cn.a10miaomiao.bilimiao.compose.common.navigation

import cn.a10miaomiao.bilimiao.compose.base.ComposePage
import cn.a10miaomiao.bilimiao.compose.pages.auth.H5LoginPage
import cn.a10miaomiao.bilimiao.compose.pages.auth.LoginPage
import cn.a10miaomiao.bilimiao.compose.pages.auth.QrCodeLoginPage
import cn.a10miaomiao.bilimiao.compose.pages.auth.SMSLoginPage
import cn.a10miaomiao.bilimiao.compose.pages.auth.TelVerifyPage
import cn.a10miaomiao.bilimiao.compose.pages.bangumi.BangumiDetailPage
import cn.a10miaomiao.bilimiao.compose.pages.bangumi.BangumiEpisodesPage
import cn.a10miaomiao.bilimiao.compose.pages.home.RestrictedHomePage
import cn.a10miaomiao.bilimiao.compose.pages.mine.MyBangumiPage
import cn.a10miaomiao.bilimiao.compose.pages.player.SendDanmakuPage
import cn.a10miaomiao.bilimiao.compose.pages.user.UserFavouriteDetailPage
import cn.a10miaomiao.bilimiao.compose.pages.user.UserFavouritePage
import cn.a10miaomiao.bilimiao.compose.pages.user.UserSeasonDetailPage
import cn.a10miaomiao.bilimiao.compose.pages.video.VideoDetailPage
import cn.a10miaomiao.bilimiao.compose.pages.video.VideoPagesPage

/**
 * Default-deny whitelist for restricted builds. Anything not matched is blocked by [RestrictedNavigationPolicy].
 */
object RestrictedRoutes {

    fun isAllowed(route: ComposePage): Boolean = when (route) {
        is LoginPage, is H5LoginPage, is QrCodeLoginPage, is SMSLoginPage, is TelVerifyPage -> true
        is RestrictedHomePage -> true
        is UserFavouritePage, is UserFavouriteDetailPage -> true
        is UserSeasonDetailPage -> true
        is MyBangumiPage -> true
        is BangumiDetailPage, is BangumiEpisodesPage -> true
        is VideoDetailPage, is VideoPagesPage -> true
        is SendDanmakuPage -> true
        else -> false
    }
}
