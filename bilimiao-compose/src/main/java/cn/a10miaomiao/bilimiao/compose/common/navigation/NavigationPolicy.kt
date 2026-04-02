package cn.a10miaomiao.bilimiao.compose.common.navigation

import android.net.Uri
import cn.a10miaomiao.bilimiao.compose.base.ComposePage

interface NavigationPolicy {
    fun allowNavigate(route: ComposePage): Boolean
    fun allowNavigateToVideo(aid: String): Boolean
    fun allowLaunchBrowser(uri: Uri): Boolean
    fun allowDeepLink(uri: Uri): Boolean
}

object PermissiveNavigationPolicy : NavigationPolicy {
    override fun allowNavigate(route: ComposePage) = true
    override fun allowNavigateToVideo(aid: String) = true
    override fun allowLaunchBrowser(uri: Uri) = true
    override fun allowDeepLink(uri: Uri) = true
}

object RestrictedNavigationPolicy : NavigationPolicy {
    override fun allowNavigate(route: ComposePage) = RestrictedRoutes.isAllowed(route)
    override fun allowNavigateToVideo(aid: String) = true
    override fun allowLaunchBrowser(uri: Uri) = false
    override fun allowDeepLink(uri: Uri) = false
}
