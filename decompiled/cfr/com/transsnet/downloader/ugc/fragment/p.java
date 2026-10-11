/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ UGCDownloadedAppFragment a;

    public /* synthetic */ p(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        this.a = uGCDownloadedAppFragment;
    }

    public final Object invoke(Object object) {
        UGCDownloadedAppFragment uGCDownloadedAppFragment = this.a;
        object = (UGCContentList)object;
        return UGCDownloadedAppFragment.b0(uGCDownloadedAppFragment, (UGCContentList)object);
    }
}

