/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCDownloadedAppFragment$a {
    private UGCDownloadedAppFragment$a() {
    }

    public /* synthetic */ UGCDownloadedAppFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCDownloadedAppFragment a(String object) {
        UGCDownloadedAppFragment uGCDownloadedAppFragment = new UGCDownloadedAppFragment();
        object = TuplesKt.a("arg_sub_tab_title", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        uGCDownloadedAppFragment.setArguments((Bundle)object);
        return uGCDownloadedAppFragment;
    }
}

