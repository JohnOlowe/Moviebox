/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.DownloadedShortsDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadedShortsDialog$a {
    private DownloadedShortsDialog$a() {
    }

    public /* synthetic */ DownloadedShortsDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadedShortsDialog a(String object) {
        DownloadedShortsDialog downloadedShortsDialog = new DownloadedShortsDialog();
        object = TuplesKt.a("extra_target_resource_id", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadedShortsDialog.setArguments((Bundle)object);
        return downloadedShortsDialog;
    }
}

