/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.entity;

import kotlin.jvm.internal.Intrinsics;

public final class TransferResponse {
    private final int code;
    private final Object data;
    private final String errorMsg;

    public TransferResponse(int n8, String string2, Object object) {
        Intrinsics.h(string2, "errorMsg");
        this.code = n8;
        this.errorMsg = string2;
        this.data = object;
    }

    public static /* synthetic */ TransferResponse copy$default(TransferResponse transferResponse, int n8, String string2, Object object, int n9, Object object2) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = transferResponse.code;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = transferResponse.errorMsg;
        }
        if ((n9 &= 4) != 0) {
            object = transferResponse.data;
        }
        return transferResponse.copy(n8, string2, object);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.errorMsg;
    }

    public final Object component3() {
        return this.data;
    }

    public final TransferResponse copy(int n8, String string2, Object object) {
        Intrinsics.h(string2, "errorMsg");
        TransferResponse transferResponse = new TransferResponse(n8, string2, object);
        return transferResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof TransferResponse;
        if (n8 == 0) {
            return false;
        }
        object = (TransferResponse)object;
        n8 = this.code;
        int n9 = ((TransferResponse)object).code;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.errorMsg;
        String string2 = ((TransferResponse)object).errorMsg;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.data;
        object = ((TransferResponse)object).data;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCode() {
        return this.code;
    }

    public final Object getData() {
        return this.data;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public int hashCode() {
        int n8 = this.code * 31;
        int n9 = this.errorMsg.hashCode();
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
        int n8 = this.code;
        String string2 = this.errorMsg;
        Object object = this.data;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TransferResponse(code=");
        stringBuilder.append(n8);
        stringBuilder.append(", errorMsg=");
        stringBuilder.append(string2);
        stringBuilder.append(", data=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

