/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.TransferSelectSeriesListView;

public final class q0
implements View.OnClickListener {
    public final /* synthetic */ TransferSelectSeriesListView a;

    public /* synthetic */ q0(TransferSelectSeriesListView transferSelectSeriesListView) {
        this.a = transferSelectSeriesListView;
    }

    public final void onClick(View view) {
        TransferSelectSeriesListView.b(this.a, view);
    }
}

