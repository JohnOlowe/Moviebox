/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import com.google.gson.Gson;
import com.transsion.sdk.oneid.b;

public abstract class OneBaseInfo {
    public String toString() {
        Gson gson;
        try {
            gson = new Gson();
        }
        catch (Exception exception) {
            b.m(exception);
            return "";
        }
        return gson.toJson(this);
    }
}

