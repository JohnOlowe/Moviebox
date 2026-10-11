/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCDownloadedTabFragment$a {
    private UGCDownloadedTabFragment$a() {
    }

    public /* synthetic */ UGCDownloadedTabFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCDownloadedTabFragment a(String object) {
        UGCDownloadedTabFragment uGCDownloadedTabFragment = new UGCDownloadedTabFragment();
        object = TuplesKt.a("arg_sub_tab_title", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        uGCDownloadedTabFragment.setArguments((Bundle)object);
        return uGCDownloadedTabFragment;
    }
}

