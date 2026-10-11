/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment;
import kotlin.jvm.functions.Function3;

public final class l0
implements Function3 {
    public final /* synthetic */ DownloadMoreDialog a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ UGCLocalFileListFragment c;

    public /* synthetic */ l0(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCLocalFileListFragment uGCLocalFileListFragment) {
        this.a = downloadMoreDialog;
        this.b = downloadBean;
        this.c = uGCLocalFileListFragment;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        DownloadMoreDialog downloadMoreDialog = this.a;
        DownloadBean downloadBean = this.b;
        UGCLocalFileListFragment uGCLocalFileListFragment = this.c;
        int n8 = (Integer)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return UGCLocalFileListFragment.q1(downloadMoreDialog, downloadBean, uGCLocalFileListFragment, n8, (String)object4, (String)object5);
    }
}

