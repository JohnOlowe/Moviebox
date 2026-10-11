/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

public final class WebJavascriptNavigator {
    public final String hostInfo() {
        Object object = new JsonObject();
        ((JsonObject)object).addProperty("platform", "Android");
        ((JsonObject)object).addProperty("version", "2.0.40");
        object = ((JsonElement)object).toString();
        Intrinsics.g(object, "toString(...)");
        return object;
    }
}

