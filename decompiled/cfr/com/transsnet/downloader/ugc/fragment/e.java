/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ UGCDownloadManagerFragment a;

    public /* synthetic */ e(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        this.a = uGCDownloadManagerFragment;
    }

    public final Object invoke(Object object) {
        UGCDownloadManagerFragment uGCDownloadManagerFragment = this.a;
        object = (List)object;
        return UGCDownloadManagerFragment.e0(uGCDownloadManagerFragment, (List)object);
    }
}

