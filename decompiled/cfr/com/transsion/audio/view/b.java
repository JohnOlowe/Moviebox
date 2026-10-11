/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import androidx.lifecycle.c0;
import com.transsion.audio.view.EnFloatingView;
import com.transsnet.downloader.bean.DownloadListBean;

public final class b
implements c0 {
    public final /* synthetic */ EnFloatingView a;

    public /* synthetic */ b(EnFloatingView enFloatingView) {
        this.a = enFloatingView;
    }

    public final void onChanged(Object object) {
        EnFloatingView enFloatingView = this.a;
        object = (DownloadListBean)object;
        EnFloatingView.j(enFloatingView, (DownloadListBean)object);
    }
}

