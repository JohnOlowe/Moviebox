package com.transsnet.downloader.fragment;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: source */
public final /* synthetic */ class z2 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorMainDialog f71442a;

    public /* synthetic */ z2(DownloadReDetectorMainDialog downloadReDetectorMainDialog) {
        this.f71442a = downloadReDetectorMainDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        return DownloadReDetectorMainDialog.y0(this.f71442a, dialogInterface, i11, keyEvent);
    }
}
