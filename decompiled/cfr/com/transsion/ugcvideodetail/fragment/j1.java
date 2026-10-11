/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment;
import kotlin.jvm.functions.Function1;

public final class j1
implements Function1 {
    public final /* synthetic */ UGCVideoDialogPlayListFragment a;

    public /* synthetic */ j1(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        this.a = uGCVideoDialogPlayListFragment;
    }

    public final Object invoke(Object object) {
        UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment = this.a;
        object = (DownloadBean)object;
        return UGCVideoDialogPlayListFragment.k0(uGCVideoDialogPlayListFragment, (DownloadBean)object);
    }
}

