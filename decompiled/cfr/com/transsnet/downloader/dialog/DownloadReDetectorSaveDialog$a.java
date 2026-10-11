/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorSaveDialog$a {
    private DownloadReDetectorSaveDialog$a() {
    }

    public /* synthetic */ DownloadReDetectorSaveDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorSaveDialog a(String object, boolean bl) {
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = new DownloadReDetectorSaveDialog();
        object = TuplesKt.a("extra_download_save_path", object);
        Serializable serializable = bl;
        serializable = TuplesKt.a("extra_check_transfer_failed", serializable);
        Pair[] pairArray = new Pair[]{object, serializable};
        object = d.b(pairArray);
        downloadReDetectorSaveDialog.setArguments((Bundle)object);
        return downloadReDetectorSaveDialog;
    }
}

