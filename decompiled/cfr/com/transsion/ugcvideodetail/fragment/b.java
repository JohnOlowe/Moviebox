/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ UGCImmVideoDetailFragment a;

    public /* synthetic */ b(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        this.a = uGCImmVideoDetailFragment;
    }

    public final Object invoke(Object object) {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.a;
        object = (DownloadBean)object;
        return UGCImmVideoDetailFragment.s0(uGCImmVideoDetailFragment, (DownloadBean)object);
    }
}

