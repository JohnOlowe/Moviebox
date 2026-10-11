/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class TvDownloadWebLinkFragment$a {
    private TvDownloadWebLinkFragment$a() {
    }

    public /* synthetic */ TvDownloadWebLinkFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TvDownloadWebLinkFragment a(int n8) {
        TvDownloadWebLinkFragment tvDownloadWebLinkFragment = new TvDownloadWebLinkFragment();
        Object object = n8;
        object = TuplesKt.a("arg_initial_tab_index", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        tvDownloadWebLinkFragment.setArguments((Bundle)object);
        return tvDownloadWebLinkFragment;
    }
}

