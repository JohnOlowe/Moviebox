/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomProvider$a {
    private RoomProvider$a() {
    }

    public /* synthetic */ RoomProvider$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a() {
        Object object = this.b();
        object = object != null ? ((ConfigBean)object).getValue() : null;
        return Intrinsics.c(object, "true");
    }

    public final ConfigBean b() {
        return RoomProvider.H();
    }
}

