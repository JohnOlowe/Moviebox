/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PsActivateDto
implements Serializable {
    private int code;
    private List data;
    private String msg = "";

    public final int getCode() {
        return this.code;
    }

    public final List getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setCode(int n8) {
        this.code = n8;
    }

    public final void setData(List list2) {
        this.data = list2;
    }

    public final void setMsg(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.msg = string2;
    }
}

