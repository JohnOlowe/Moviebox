/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.widget.TransferSelectSeriesListView;
import kotlin.jvm.functions.Function1;

public final class t0
implements Function1 {
    public final /* synthetic */ TransferSelectSeriesListView a;

    public /* synthetic */ t0(TransferSelectSeriesListView transferSelectSeriesListView) {
        this.a = transferSelectSeriesListView;
    }

    public final Object invoke(Object object) {
        TransferSelectSeriesListView transferSelectSeriesListView = this.a;
        object = (DownloadBean)object;
        return TransferSelectSeriesListView.c(transferSelectSeriesListView, (DownloadBean)object);
    }
}

