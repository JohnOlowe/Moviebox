/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import kotlin.jvm.functions.Function5;

public final class s0
implements Function5 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ s0(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4, Object object5) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        int n8 = (Integer)object;
        Object object6 = object2;
        object6 = (View)object2;
        Object object7 = object3;
        object7 = (DownloadBean)object3;
        int n9 = (Integer)object4;
        Object object8 = object5;
        object8 = (u0$b)object5;
        return DownloadPanelFragment.l0(downloadPanelFragment, n8, (View)object6, (DownloadBean)object7, n9, (u0$b)object8);
    }
}

