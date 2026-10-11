/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdSceneActivity$b {
    private final String a;
    private final JsonObject b;

    public TestAdSceneActivity$b(String string2, JsonObject jsonObject) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(jsonObject, "jsonObject");
        this.a = string2;
        this.b = jsonObject;
    }

    public final String a() {
        return this.a;
    }

    public final JsonObject b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TestAdSceneActivity$b;
        if (!bl2) {
            return false;
        }
        object = (TestAdSceneActivity$b)object;
        Object object2 = this.a;
        String string2 = ((TestAdSceneActivity$b)object).a;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((TestAdSceneActivity$b)object).b;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        JsonObject jsonObject = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdSceneBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", jsonObject=");
        stringBuilder.append(jsonObject);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

