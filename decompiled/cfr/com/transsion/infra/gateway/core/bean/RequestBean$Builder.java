/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.bean;

import com.transsion.infra.gateway.core.bean.GatewaySignKey;
import com.transsion.infra.gateway.core.bean.RequestBean;

public class RequestBean$Builder {
    private String accept;
    private String body;
    private String contentType;
    private GatewaySignKey key;
    private String method;
    private String url;

    static /* synthetic */ String access$000(RequestBean$Builder requestBean$Builder) {
        return requestBean$Builder.method;
    }

    static /* synthetic */ String access$100(RequestBean$Builder requestBean$Builder) {
        return requestBean$Builder.accept;
    }

    static /* synthetic */ String access$200(RequestBean$Builder requestBean$Builder) {
        return requestBean$Builder.contentType;
    }

    static /* synthetic */ String access$300(RequestBean$Builder requestBean$Builder) {
        return requestBean$Builder.url;
    }

    static /* synthetic */ String access$400(RequestBean$Builder requestBean$Builder) {
        return requestBean$Builder.body;
    }

    static /* synthetic */ GatewaySignKey access$500(RequestBean$Builder requestBean$Builder) {
        return requestBean$Builder.key;
    }

    public RequestBean$Builder accept(String string2) {
        this.accept = string2;
        return this;
    }

    public RequestBean$Builder body(String string2) {
        this.body = string2;
        return this;
    }

    public RequestBean build() {
        RequestBean requestBean = new RequestBean(this);
        return requestBean;
    }

    public RequestBean$Builder contentType(String string2) {
        this.contentType = string2;
        return this;
    }

    public RequestBean$Builder key(GatewaySignKey gatewaySignKey) {
        this.key = gatewaySignKey;
        return this;
    }

    public RequestBean$Builder method(String string2) {
        this.method = string2;
        return this;
    }

    public RequestBean$Builder url(String string2) {
        this.url = string2;
        return this;
    }
}

