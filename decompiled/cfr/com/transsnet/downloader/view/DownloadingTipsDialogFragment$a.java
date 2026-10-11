/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadingTipsDialogFragment$a {
    private DownloadingTipsDialogFragment$a() {
    }

    public /* synthetic */ DownloadingTipsDialogFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadingTipsDialogFragment a(int n8) {
        DownloadingTipsDialogFragment downloadingTipsDialogFragment = new DownloadingTipsDialogFragment();
        Object object = n8;
        object = TuplesKt.a("arguments_file_size", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadingTipsDialogFragment.setArguments((Bundle)object);
        return downloadingTipsDialogFragment;
    }
}

