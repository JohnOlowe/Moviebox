/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;

public final class z2
implements DialogInterface.OnKeyListener {
    public final /* synthetic */ DownloadReDetectorMainDialog a;

    public /* synthetic */ z2(DownloadReDetectorMainDialog downloadReDetectorMainDialog) {
        this.a = downloadReDetectorMainDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return DownloadReDetectorMainDialog.p0(this.a, dialogInterface, n8, keyEvent);
    }
}

