/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.LocalFileFragment;
import kotlin.jvm.internal.Intrinsics;
import lj.a;

public final class LocalFileFragment$b
extends a {
    final /* synthetic */ LocalFileFragment a;

    LocalFileFragment$b(LocalFileFragment localFileFragment) {
        this.a = localFileFragment;
    }

    public void e(DownloadBean downloadBean, String string2) {
        Intrinsics.h(downloadBean, "bean");
        super.e(downloadBean, string2);
        this.a.loadDefaultData();
    }
}

