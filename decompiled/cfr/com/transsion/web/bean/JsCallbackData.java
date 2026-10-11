/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class JsCallbackData
implements Serializable {
    private String code;
    private String msg;

    public JsCallbackData() {
        this(null, null, 3, null);
    }

    public JsCallbackData(String string2, String string3) {
        Intrinsics.h(string2, "msg");
        Intrinsics.h(string3, "code");
        this.msg = string2;
        this.code = string3;
    }

    public /* synthetic */ JsCallbackData(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n8 &= 2) != 0) {
            string3 = string4;
        }
        this(string2, string3);
    }

    public static /* synthetic */ JsCallbackData copy$default(JsCallbackData jsCallbackData, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = jsCallbackData.msg;
        }
        if ((n8 &= 2) != 0) {
            string3 = jsCallbackData.code;
        }
        return jsCallbackData.copy(string2, string3);
    }

    public final String component1() {
        return this.msg;
    }

    public final String component2() {
        return this.code;
    }

    public final JsCallbackData copy(String string2, String string3) {
        Intrinsics.h(string2, "msg");
        Intrinsics.h(string3, "code");
        JsCallbackData jsCallbackData = new JsCallbackData(string2, string3);
        return jsCallbackData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof JsCallbackData;
        if (!bl2) {
            return false;
        }
        object = (JsCallbackData)object;
        String string2 = this.msg;
        String string3 = ((JsCallbackData)object).msg;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.code;
        object = ((JsCallbackData)object).code;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int n8 = this.msg.hashCode() * 31;
        int n9 = this.code.hashCode();
        return n8 + n9;
    }

    public final void setCode(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.code = string2;
    }

    public final void setMsg(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.msg = string2;
    }

    public String toString() {
        String string2 = this.msg;
        String string3 = this.code;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JsCallbackData(msg=");
        stringBuilder.append(string2);
        stringBuilder.append(", code=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

