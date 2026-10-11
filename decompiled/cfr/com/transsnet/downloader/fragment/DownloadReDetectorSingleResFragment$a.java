/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorSingleResFragment$a {
    private DownloadReDetectorSingleResFragment$a() {
    }

    public /* synthetic */ DownloadReDetectorSingleResFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorSingleResFragment a(String object) {
        DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment = new DownloadReDetectorSingleResFragment();
        object = TuplesKt.a("extra_module_name", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadReDetectorSingleResFragment.setArguments((Bundle)object);
        return downloadReDetectorSingleResFragment;
    }
}

