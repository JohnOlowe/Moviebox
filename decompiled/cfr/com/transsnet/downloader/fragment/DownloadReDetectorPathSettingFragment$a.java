/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorPathSettingFragment$a {
    private DownloadReDetectorPathSettingFragment$a() {
    }

    public /* synthetic */ DownloadReDetectorPathSettingFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorPathSettingFragment a(int n8) {
        DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment = new DownloadReDetectorPathSettingFragment();
        Object object = n8;
        object = TuplesKt.a("extra_download_page_type", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadReDetectorPathSettingFragment.setArguments((Bundle)object);
        return downloadReDetectorPathSettingFragment;
    }
}

