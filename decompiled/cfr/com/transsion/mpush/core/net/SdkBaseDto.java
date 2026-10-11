/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.net;

import kotlin.jvm.internal.Intrinsics;

public final class SdkBaseDto {
    private final String code;
    private final Object data;
    private final String msg;

    public SdkBaseDto(String string2, String string3, Object object) {
        Intrinsics.h(string2, "code");
        Intrinsics.h(string3, "msg");
        this.code = string2;
        this.msg = string3;
        this.data = object;
    }

    public static /* synthetic */ SdkBaseDto copy$default(SdkBaseDto sdkBaseDto, String string2, String string3, Object object, int n8, Object object2) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = sdkBaseDto.code;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = sdkBaseDto.msg;
        }
        if ((n8 &= 4) != 0) {
            object = sdkBaseDto.data;
        }
        return sdkBaseDto.copy(string2, string3, object);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final Object component3() {
        return this.data;
    }

    public final SdkBaseDto copy(String string2, String string3, Object object) {
        Intrinsics.h(string2, "code");
        Intrinsics.h(string3, "msg");
        SdkBaseDto sdkBaseDto = new SdkBaseDto(string2, string3, object);
        return sdkBaseDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SdkBaseDto;
        if (!bl2) {
            return false;
        }
        object = (SdkBaseDto)object;
        Object object2 = this.code;
        String string2 = ((SdkBaseDto)object).code;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.msg;
        string2 = ((SdkBaseDto)object).msg;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.data;
        object = ((SdkBaseDto)object).data;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCode() {
        return this.code;
    }

    public final Object getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        String string2 = this.code;
        int n8 = string2.hashCode() * 31;
        int n9 = this.msg.hashCode();
        n8 = (n8 + n9) * 31;
        Object object = this.data;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.code;
        String string3 = this.msg;
        Object object = this.data;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SdkBaseDto(code=");
        stringBuilder.append(string2);
        stringBuilder.append(", msg=");
        stringBuilder.append(string3);
        stringBuilder.append(", data=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

