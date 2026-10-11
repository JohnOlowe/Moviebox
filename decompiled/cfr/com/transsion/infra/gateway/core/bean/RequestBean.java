/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.bean;

import com.transsion.infra.gateway.core.bean.GatewaySignKey;
import com.transsion.infra.gateway.core.bean.RequestBean$Builder;

public class RequestBean {
    private String accept;
    private String body;
    private String contentType;
    private GatewaySignKey key;
    private String method;
    private String url;

    public RequestBean(RequestBean$Builder object) {
        String string2;
        this.method = string2 = RequestBean$Builder.access$000((RequestBean$Builder)object);
        this.accept = string2 = RequestBean$Builder.access$100((RequestBean$Builder)object);
        this.contentType = string2 = RequestBean$Builder.access$200((RequestBean$Builder)object);
        this.url = string2 = RequestBean$Builder.access$300((RequestBean$Builder)object);
        this.body = string2 = RequestBean$Builder.access$400((RequestBean$Builder)object);
        this.key = object = RequestBean$Builder.access$500((RequestBean$Builder)object);
    }

    public static RequestBean$Builder builder() {
        RequestBean$Builder requestBean$Builder = new RequestBean$Builder();
        return requestBean$Builder;
    }

    public String getAccept() {
        return this.accept;
    }

    public String getBody() {
        return this.body;
    }

    public String getContentType() {
        return this.contentType;
    }

    public GatewaySignKey getKey() {
        return this.key;
    }

    public String getMethod() {
        return this.method;
    }

    public String getUrl() {
        return this.url;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequestBean{method='");
        Object object = this.method;
        stringBuilder.append((String)object);
        char c9 = '\'';
        stringBuilder.append(c9);
        stringBuilder.append(", accept='");
        String string2 = this.accept;
        stringBuilder.append(string2);
        stringBuilder.append(c9);
        stringBuilder.append(", contentType='");
        string2 = this.contentType;
        stringBuilder.append(string2);
        stringBuilder.append(c9);
        stringBuilder.append(", url='");
        string2 = this.url;
        stringBuilder.append(string2);
        stringBuilder.append(c9);
        stringBuilder.append(", body='");
        string2 = this.body;
        stringBuilder.append(string2);
        stringBuilder.append(c9);
        stringBuilder.append(", key=");
        object = this.key;
        stringBuilder.append(object);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

