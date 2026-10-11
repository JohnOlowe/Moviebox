/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadMoreDialog$a {
    private DownloadMoreDialog$a() {
    }

    public /* synthetic */ DownloadMoreDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadMoreDialog a(List object) {
        Pair[] pairArray = "contents";
        Intrinsics.h(object, (String)pairArray);
        DownloadMoreDialog downloadMoreDialog = new DownloadMoreDialog();
        object = TuplesKt.a(pairArray, object);
        pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadMoreDialog.setArguments((Bundle)object);
        return downloadMoreDialog;
    }
}

