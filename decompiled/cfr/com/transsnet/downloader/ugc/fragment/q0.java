/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import kotlin.jvm.functions.Function1;

public final class q0
implements Function1 {
    public final /* synthetic */ UGCStaggeredListBaseFragment a;

    public /* synthetic */ q0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        this.a = uGCStaggeredListBaseFragment;
    }

    public final Object invoke(Object object) {
        UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment = this.a;
        object = (UGCContentList)object;
        return UGCStaggeredListBaseFragment.m0(uGCStaggeredListBaseFragment, (UGCContentList)object);
    }
}

