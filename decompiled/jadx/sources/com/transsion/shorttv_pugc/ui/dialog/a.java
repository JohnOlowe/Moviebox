package com.transsion.shorttv_pugc.ui.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: source */
public final /* synthetic */ class a implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvDownloadResDialog f66322a;

    public /* synthetic */ a(ShortTvDownloadResDialog shortTvDownloadResDialog) {
        this.f66322a = shortTvDownloadResDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        return ShortTvDownloadResDialog.n0(this.f66322a, dialogInterface, i11, keyEvent);
    }
}
