/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class SearchUploadGroupFragment$b
implements n {
    final /* synthetic */ SearchUploadGroupFragment a;

    SearchUploadGroupFragment$b(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        boolean bl;
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = SearchUploadGroupFragment.access$getMSearchWorkAdapter$p(this.a);
        boolean bl2 = true;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl2) {
            object = this.a;
            SearchUploadGroupFragment.access$searchJob((SearchUploadGroupFragment)object);
        } else {
            object = SearchUploadGroupFragment.access$getMSearchWorkAdapter$p(this.a);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
        object = SearchUploadGroupFragment.access$getMSearchGroupAdapter$p(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl2) {
            object = this.a;
            SearchUploadGroupFragment.access$searchJob((SearchUploadGroupFragment)object);
        } else {
            object = SearchUploadGroupFragment.access$getMSearchGroupAdapter$p(this.a);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
    }

    public void onDisconnected() {
    }
}

