/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class CommentFragment$d
implements n {
    final /* synthetic */ CommentFragment a;

    CommentFragment$d(CommentFragment commentFragment) {
        this.a = commentFragment;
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
        object = CommentFragment.r0(this.a);
        if (object != null && (bl2 = ((BaseQuickAdapter)object).q0()) == (bl = true)) {
            object = this.a;
            CommentFragment.z0((CommentFragment)object);
        }
    }

    public void onDisconnected() {
    }
}

