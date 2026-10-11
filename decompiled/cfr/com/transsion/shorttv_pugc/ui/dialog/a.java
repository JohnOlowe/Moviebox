/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvDownloadResDialog;

public final class a
implements DialogInterface.OnKeyListener {
    public final /* synthetic */ ShortTvDownloadResDialog a;

    public /* synthetic */ a(ShortTvDownloadResDialog shortTvDownloadResDialog) {
        this.a = shortTvDownloadResDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return ShortTvDownloadResDialog.j0(this.a, dialogInterface, n8, keyEvent);
    }
}

