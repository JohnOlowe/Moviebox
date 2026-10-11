/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.TransferSelectListFragment;
import kotlin.jvm.functions.Function1;

public final class e8
implements Function1 {
    public final /* synthetic */ TransferSelectListFragment a;

    public /* synthetic */ e8(TransferSelectListFragment transferSelectListFragment) {
        this.a = transferSelectListFragment;
    }

    public final Object invoke(Object object) {
        TransferSelectListFragment transferSelectListFragment = this.a;
        object = (DownloadBean)object;
        return TransferSelectListFragment.o0(transferSelectListFragment, (DownloadBean)object);
    }
}

