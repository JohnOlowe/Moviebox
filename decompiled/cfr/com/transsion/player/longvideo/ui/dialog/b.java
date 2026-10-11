/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import android.view.View;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ LongVdPlayerConfigDialog a;
    public final /* synthetic */ go.b b;

    public /* synthetic */ b(LongVdPlayerConfigDialog longVdPlayerConfigDialog, go.b b9) {
        this.a = longVdPlayerConfigDialog;
        this.b = b9;
    }

    public final void onClick(View view) {
        LongVdPlayerConfigDialog longVdPlayerConfigDialog = this.a;
        go.b b9 = this.b;
        LongVdPlayerConfigDialog.n0(longVdPlayerConfigDialog, b9, view);
    }
}

