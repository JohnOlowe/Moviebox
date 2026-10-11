/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class SearchSubjectFragment$d
implements n {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$d(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "networkCapabilities");
        object = SearchSubjectFragment.m0(this.a);
        boolean bl = object instanceof SearchHotFragment;
        if (bl) {
            object = SearchSubjectFragment.m0(this.a);
            object2 = "null cannot be cast to non-null type com.transsion.search_pugc.fragment.hot.SearchHotFragment";
            Intrinsics.f(object, (String)object2);
            object = (SearchHotFragment)object;
            ((SearchHotFragment)object).onConnected();
        }
    }

    public void onDisconnected() {
    }
}

