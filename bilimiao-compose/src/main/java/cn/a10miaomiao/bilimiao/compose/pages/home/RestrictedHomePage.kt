package cn.a10miaomiao.bilimiao.compose.pages.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cn.a10miaomiao.bilimiao.compose.base.ComposePage
import cn.a10miaomiao.bilimiao.compose.common.LocalRestrictedHomeEmbed
import cn.a10miaomiao.bilimiao.compose.common.LocalRestrictedHomeFavouriteAddBridge
import cn.a10miaomiao.bilimiao.compose.common.RestrictedHomeFavouriteAddFolderBridge
import cn.a10miaomiao.bilimiao.compose.common.localContainerView
import cn.a10miaomiao.bilimiao.compose.common.mypage.PageConfig
import cn.a10miaomiao.bilimiao.compose.common.mypage.PageListener
import cn.a10miaomiao.bilimiao.compose.common.mypage.rememberMyMenu
import cn.a10miaomiao.bilimiao.compose.pages.mine.MyBangumiPage
import cn.a10miaomiao.bilimiao.compose.pages.user.UserFavouritePage
import com.a10miaomiao.bilimiao.comm.mypage.MenuKeys
import com.a10miaomiao.bilimiao.comm.mypage.myMenu
import com.a10miaomiao.bilimiao.comm.store.UserStore
import com.a10miaomiao.bilimiao.store.WindowStore
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import org.kodein.di.compose.rememberInstance

@Serializable
class RestrictedHomePage : ComposePage() {

    @Composable
    override fun Content() {
        val userStore: UserStore by rememberInstance()
        val windowStore: WindowStore by rememberInstance()
        val userState by userStore.stateFlow.collectAsState()
        val mid = userState.info?.mid?.toString() ?: return

        val pagerState = rememberPagerState(pageCount = { 2 })
        val scope = rememberCoroutineScope()
        val addFolderBridge = remember { RestrictedHomeFavouriteAddFolderBridge() }

        val toolbarTitle = if (pagerState.currentPage == 0) "收藏" else "追更"
        val pageConfigId = PageConfig(
            title = toolbarTitle,
            menu = rememberMyMenu(pagerState.currentPage) {
                myItem {
                    key = MenuKeys.restrictedLogout
                    title = "退出登录"
                    iconFileName = "ic_more_vert_grey_24dp"
                }
                if (pagerState.currentPage == 0) {
                    myItem {
                        key = MenuKeys.more
                        iconFileName = "ic_more_vert_grey_24dp"
                        title = "更多"
                        childMenu = myMenu {
                            myItem {
                                key = MenuKeys.add
                                title = "新建收藏夹"
                                iconFileName = "ic_add_white_24dp"
                            }
                        }
                    }
                }
            },
        )
        PageListener(
            configId = pageConfigId,
            onMenuItemClick = { _, item ->
                when (item.key) {
                    MenuKeys.restrictedLogout -> userStore.logout()
                    MenuKeys.add -> addFolderBridge.openAddFolderDialog()
                    else -> Unit
                }
            },
        )

        val windowState = windowStore.stateFlow.collectAsState().value
        val windowInsets = windowState.getContentInsets(localContainerView())

        CompositionLocalProvider(
            LocalRestrictedHomeEmbed provides true,
            LocalRestrictedHomeFavouriteAddBridge provides addFolderBridge,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        top = windowInsets.topDp.dp,
                        start = windowInsets.leftDp.dp,
                        end = windowInsets.rightDp.dp,
                    ),
            ) {
                TabRow(selectedTabIndex = pagerState.currentPage) {
                    Tab(
                        selected = pagerState.currentPage == 0,
                        onClick = { scope.launch { pagerState.animateScrollToPage(0) } },
                        text = { Text("收藏") },
                    )
                    Tab(
                        selected = pagerState.currentPage == 1,
                        onClick = { scope.launch { pagerState.animateScrollToPage(1) } },
                        text = { Text("追更") },
                    )
                }
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    beyondViewportPageCount = 1,
                ) { page ->
                    when (page) {
                        0 -> UserFavouritePage(mid).Content()
                        1 -> MyBangumiPage().Content()
                        else -> Unit
                    }
                }
            }
        }
    }
}
