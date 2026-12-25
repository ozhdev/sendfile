package com.ozh.sendfile.webServer.routeUtil;

import com.ozh.sendfile.webServer.routeUtil.RouteMethod;

public class RouteMethodStr {
    
    public static String getRouteMethodStr(RouteMethod.InnerMethod routeMethodEnum) {
        switch (routeMethodEnum) {
            case GET:
                return "GET";
                case POST:
                    return "POST";
            default:
                return "GET"; 
        }
    }
}
