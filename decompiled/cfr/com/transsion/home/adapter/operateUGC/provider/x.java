/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import com.transsion.home.bean.OperateItem;
import kotlin.jvm.functions.Function0;

public final class x
implements Function0 {
    public final /* synthetic */ RoomUGCProvider a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ x(RoomUGCProvider roomUGCProvider, OperateItem operateItem) {
        this.a = roomUGCProvider;
        this.b = operateItem;
    }

    public final Object invoke() {
        RoomUGCProvider roomUGCProvider = this.a;
        OperateItem operateItem = this.b;
        return RoomUGCProvider.B(roomUGCProvider, operateItem);
    }
}

