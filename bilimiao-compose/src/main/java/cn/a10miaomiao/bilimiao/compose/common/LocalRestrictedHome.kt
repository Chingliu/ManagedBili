package cn.a10miaomiao.bilimiao.compose.common

import androidx.compose.runtime.compositionLocalOf

/**
 * True when [cn.a10miaomiao.bilimiao.compose.pages.home.RestrictedHomePage] embeds favourites / bangumi tabs.
 * Child screens must not register their own [cn.a10miaomiao.bilimiao.compose.common.mypage.PageConfig],
 * otherwise the toolbar title (e.g. "搜索") overrides the home context and hides "追更".
 */
val LocalRestrictedHomeEmbed = compositionLocalOf { false }

/**
 * Wired by embedded [cn.a10miaomiao.bilimiao.compose.pages.user.UserFavouritePage] so the home toolbar
 * can open the same "新建收藏夹" dialog.
 */
class RestrictedHomeFavouriteAddFolderBridge {
    var openAddFolderDialog: () -> Unit = {}
}

val LocalRestrictedHomeFavouriteAddBridge = compositionLocalOf { RestrictedHomeFavouriteAddFolderBridge() }
