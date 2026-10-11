/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import android.widget.Button;
import com.transsnet.downloader.adapter.DownloadedHolder;

public final class y
implements View.OnClickListener {
    public final /* synthetic */ Button a;

    public /* synthetic */ y(Button button) {
        this.a = button;
    }

    public final void onClick(View view) {
        DownloadedHolder.l(this.a, view);
    }
}

