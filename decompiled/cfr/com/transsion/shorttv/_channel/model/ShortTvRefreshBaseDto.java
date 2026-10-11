/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import com.tn.lib.net.bean.BaseDto;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvRefreshBaseDto
extends BaseDto {
    private boolean isRefresh;

    public ShortTvRefreshBaseDto(String string2, String string3, Object object, String string4, boolean bl) {
        Intrinsics.h(string2, "msg");
        Intrinsics.h(string3, "code");
        Intrinsics.h(string4, "reason");
        super(string2, string3, object, string4);
        this.isRefresh = bl;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }
}

