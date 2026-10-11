/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.room.fragment.RoomFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class RoomFragment$e
implements n {
    final /* synthetic */ RoomFragment a;

    RoomFragment$e(RoomFragment roomFragment) {
        this.a = roomFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        boolean bl;
        boolean bl2;
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = RoomFragment.f0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            object = this.a;
            RoomFragment.g0((RoomFragment)object);
        } else {
            object = RoomFragment.f0(this.a);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
    }

    public void onDisconnected() {
    }
}

