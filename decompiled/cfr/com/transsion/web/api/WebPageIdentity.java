/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

public final class WebPageIdentity {
    public static final WebPageIdentity INSTANCE;
    public static final String REPLACE_SERVICE = "/web/replace_service";
    private static final String WEB = "/web";
    public static final String WEB_VIEW = "/web/web";

    static {
        WebPageIdentity webPageIdentity;
        INSTANCE = webPageIdentity = new WebPageIdentity();
    }

    private WebPageIdentity() {
    }
}

