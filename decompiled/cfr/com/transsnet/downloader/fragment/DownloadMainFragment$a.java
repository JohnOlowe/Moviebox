/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadMainFragment$a {
    private DownloadMainFragment$a() {
    }

    public /* synthetic */ DownloadMainFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadMainFragment a(int n8) {
        DownloadMainFragment downloadMainFragment = new DownloadMainFragment();
        Object object = n8;
        object = TuplesKt.a("extra_page_index", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadMainFragment.setArguments((Bundle)object);
        return downloadMainFragment;
    }
}

