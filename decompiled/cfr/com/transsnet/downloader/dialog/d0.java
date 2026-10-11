/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.LocalFileErrorDialog;

public final class d0
implements View.OnClickListener {
    public final /* synthetic */ LocalFileErrorDialog a;

    public /* synthetic */ d0(LocalFileErrorDialog localFileErrorDialog) {
        this.a = localFileErrorDialog;
    }

    public final void onClick(View view) {
        LocalFileErrorDialog.p0(this.a, view);
    }
}

