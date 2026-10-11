package com.transsion.shorttv.ui.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: source */
public final /* synthetic */ class c implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvDownloadResDialog f65454a;

    public /* synthetic */ c(ShortTvDownloadResDialog shortTvDownloadResDialog) {
        this.f65454a = shortTvDownloadResDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        return ShortTvDownloadResDialog.o0(this.f65454a, dialogInterface, i11, keyEvent);
    }
}
