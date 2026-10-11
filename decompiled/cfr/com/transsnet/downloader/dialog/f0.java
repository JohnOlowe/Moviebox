/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.LocalFileErrorDialog;

public final class f0
implements View.OnClickListener {
    public final /* synthetic */ LocalFileErrorDialog a;

    public /* synthetic */ f0(LocalFileErrorDialog localFileErrorDialog) {
        this.a = localFileErrorDialog;
    }

    public final void onClick(View view) {
        LocalFileErrorDialog.n0(this.a, view);
    }
}

