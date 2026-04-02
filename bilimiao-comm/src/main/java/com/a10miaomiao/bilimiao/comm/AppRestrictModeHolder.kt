package com.a10miaomiao.bilimiao.comm

/**
 * Set from the app [Application] on startup from the app module's BuildConfig flag.
 * Read from :bilimiao-compose for navigation / UI gating without a module dependency cycle.
 */
object AppRestrictModeHolder {
    @JvmField
    var isRestricted: Boolean = false
}
