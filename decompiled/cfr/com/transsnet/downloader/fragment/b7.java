/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.fragment.LocalFileListFragment;
import kotlin.jvm.functions.Function3;

public final class b7
implements Function3 {
    public final /* synthetic */ DownloadMoreDialog a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ LocalFileListFragment c;

    public /* synthetic */ b7(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, LocalFileListFragment localFileListFragment) {
        this.a = downloadMoreDialog;
        this.b = downloadBean;
        this.c = localFileListFragment;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        DownloadMoreDialog downloadMoreDialog = this.a;
        DownloadBean downloadBean = this.b;
        LocalFileListFragment localFileListFragment = this.c;
        int n8 = (Integer)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return LocalFileListFragment.j1(downloadMoreDialog, downloadBean, localFileListFragment, n8, (String)object4, (String)object5);
    }
}

