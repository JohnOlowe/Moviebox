/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.LocalFileListFragment;
import kotlin.jvm.functions.Function1;

public final class c7
implements Function1 {
    public final /* synthetic */ LocalFileListFragment a;
    public final /* synthetic */ DownloadBean b;

    public /* synthetic */ c7(LocalFileListFragment localFileListFragment, DownloadBean downloadBean) {
        this.a = localFileListFragment;
        this.b = downloadBean;
    }

    public final Object invoke(Object object) {
        LocalFileListFragment localFileListFragment = this.a;
        DownloadBean downloadBean = this.b;
        boolean bl = (Boolean)object;
        return LocalFileListFragment.l1(localFileListFragment, downloadBean, bl);
    }
}

