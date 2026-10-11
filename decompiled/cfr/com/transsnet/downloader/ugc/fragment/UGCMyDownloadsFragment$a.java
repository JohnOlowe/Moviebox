/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCMyDownloadsFragment$a {
    private UGCMyDownloadsFragment$a() {
    }

    public /* synthetic */ UGCMyDownloadsFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCMyDownloadsFragment a(int n8, String object) {
        UGCMyDownloadsFragment uGCMyDownloadsFragment = new UGCMyDownloadsFragment();
        Object object2 = n8;
        object2 = TuplesKt.a("arg_main_tab_index", object2);
        object = TuplesKt.a("arg_sub_tab_title", object);
        Pair[] pairArray = new Pair[]{object2, object};
        object2 = d.b(pairArray);
        uGCMyDownloadsFragment.setArguments((Bundle)object2);
        return uGCMyDownloadsFragment;
    }
}

