/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment;
import kotlin.jvm.functions.Function1;

public final class h1
implements Function1 {
    public final /* synthetic */ UGCVideoDialogPlayListFragment a;

    public /* synthetic */ h1(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        this.a = uGCVideoDialogPlayListFragment;
    }

    public final Object invoke(Object object) {
        UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment = this.a;
        object = (UGCVideoList)object;
        return UGCVideoDialogPlayListFragment.o0(uGCVideoDialogPlayListFragment, (UGCVideoList)object);
    }
}

