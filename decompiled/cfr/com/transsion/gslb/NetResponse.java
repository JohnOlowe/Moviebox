/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

public class NetResponse {
    public static final String EMPTY_RESPONSE = "{}";
    public int code;
    public Object data;

    public NetResponse(int n8, Object object) {
        this.code = n8;
        this.data = object;
    }
}

