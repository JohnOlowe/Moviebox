/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class SearchUploadWorkFragment$b
implements n {
    final /* synthetic */ SearchUploadWorkFragment a;

    SearchUploadWorkFragment$b(SearchUploadWorkFragment searchUploadWorkFragment) {
        this.a = searchUploadWorkFragment;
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
        object = SearchUploadWorkFragment.n0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            object = this.a;
            SearchUploadWorkFragment.p0((SearchUploadWorkFragment)object);
        } else {
            object = SearchUploadWorkFragment.n0(this.a);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
    }

    public void onDisconnected() {
    }
}

