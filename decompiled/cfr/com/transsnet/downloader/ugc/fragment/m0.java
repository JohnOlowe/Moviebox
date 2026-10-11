/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment;
import kotlin.jvm.functions.Function1;

public final class m0
implements Function1 {
    public final /* synthetic */ UGCLocalFileListFragment a;
    public final /* synthetic */ DownloadBean b;

    public /* synthetic */ m0(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean) {
        this.a = uGCLocalFileListFragment;
        this.b = downloadBean;
    }

    public final Object invoke(Object object) {
        UGCLocalFileListFragment uGCLocalFileListFragment = this.a;
        DownloadBean downloadBean = this.b;
        boolean bl = (Boolean)object;
        return UGCLocalFileListFragment.l1(uGCLocalFileListFragment, downloadBean, bl);
    }
}

