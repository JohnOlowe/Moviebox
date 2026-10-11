package com.transsion.http.d;

import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;

/* compiled from: source */
public enum h {
    GET("GET"),
    POST("POST"),
    PUT("PUT"),
    PATCH("PATCH"),
    HEAD("HEAD"),
    MOVE(CustomSwipeRefreshLayout.MOVE),
    COPY("COPY"),
    DELETE("DELETE"),
    OPTIONS("OPTIONS"),
    TRACE("TRACE"),
    CONNECT("CONNECT");
    

    /* renamed from: l  reason: collision with root package name */
    private final String f54989l;

    static {
        GET = new h("GET", 0, "GET");
        POST = new h("POST", 1, "POST");
        PUT = new h("PUT", 2, "PUT");
        PATCH = new h("PATCH", 3, "PATCH");
        HEAD = new h("HEAD", 4, "HEAD");
        MOVE = new h(CustomSwipeRefreshLayout.MOVE, 5, CustomSwipeRefreshLayout.MOVE);
        COPY = new h("COPY", 6, "COPY");
        DELETE = new h("DELETE", 7, "DELETE");
        OPTIONS = new h("OPTIONS", 8, "OPTIONS");
        TRACE = new h("TRACE", 9, "TRACE");
        CONNECT = new h("CONNECT", 10, "CONNECT");
    }

    private h(String str) {
        this.f54989l = str;
    }

    public String toString() {
        return this.f54989l;
    }
}
