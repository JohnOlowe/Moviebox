/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment;
import kotlin.jvm.functions.Function1;

public final class h0
implements Function1 {
    public final /* synthetic */ UGCLocalFileListFragment a;

    public /* synthetic */ h0(UGCLocalFileListFragment uGCLocalFileListFragment) {
        this.a = uGCLocalFileListFragment;
    }

    public final Object invoke(Object object) {
        UGCLocalFileListFragment uGCLocalFileListFragment = this.a;
        object = (DownloadBean)object;
        return UGCLocalFileListFragment.k1(uGCLocalFileListFragment, (DownloadBean)object);
    }
}

