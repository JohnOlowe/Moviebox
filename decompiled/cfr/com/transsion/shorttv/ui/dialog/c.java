/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.transsion.shorttv.ui.dialog.ShortTvDownloadResDialog;

public final class c
implements DialogInterface.OnKeyListener {
    public final /* synthetic */ ShortTvDownloadResDialog a;

    public /* synthetic */ c(ShortTvDownloadResDialog shortTvDownloadResDialog) {
        this.a = shortTvDownloadResDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return ShortTvDownloadResDialog.l0(this.a, dialogInterface, n8, keyEvent);
    }
}

