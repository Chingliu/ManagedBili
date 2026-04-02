package cn.a10miaomiao.bilimiao.compose.common.navigation

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.navOptions
import cn.a10miaomiao.bilimiao.compose.pages.home.RestrictedHomePage
import com.a10miaomiao.bilimiao.comm.AppRestrictModeHolder

/** After successful login (or session restore on LoginPage), go to home or pop stack. */
fun PageNavigation.onLoginFlowComplete() {
    if (AppRestrictModeHolder.isRestricted) {
        val nav = hostController
        navigate(
            RestrictedHomePage(),
            navOptions {
                popUpTo(nav.graph.findStartDestination().id) {
                    inclusive = true
                }
                launchSingleTop = true
            },
        )
    } else {
        popBackStack()
    }
}
