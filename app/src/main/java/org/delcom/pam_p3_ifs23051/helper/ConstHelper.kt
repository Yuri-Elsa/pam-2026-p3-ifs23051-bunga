package org.delcom.pam_p3_ifs23051.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Flowers(path = "flowers"),
        FlowersDetail(path = "flowers/{name}"),
    }
}