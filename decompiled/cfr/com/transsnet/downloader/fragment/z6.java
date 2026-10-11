/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.LocalFileListFragment;
import kotlin.jvm.functions.Function1;

public final class z6
implements Function1 {
    public final /* synthetic */ LocalFileListFragment a;

    public /* synthetic */ z6(LocalFileListFragment localFileListFragment) {
        this.a = localFileListFragment;
    }

    public final Object invoke(Object object) {
        LocalFileListFragment localFileListFragment = this.a;
        object = (DownloadBean)object;
        return LocalFileListFragment.m1(localFileListFragment, (DownloadBean)object);
    }
}

