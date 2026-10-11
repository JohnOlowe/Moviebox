/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCDownloadedListFragment$a {
    private UGCDownloadedListFragment$a() {
    }

    public /* synthetic */ UGCDownloadedListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCDownloadedListFragment a(String object) {
        Intrinsics.h(object, "tabTitle");
        UGCDownloadedListFragment uGCDownloadedListFragment = new UGCDownloadedListFragment();
        object = TuplesKt.a("arg_tab_title", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        uGCDownloadedListFragment.setArguments((Bundle)object);
        return uGCDownloadedListFragment;
    }
}

