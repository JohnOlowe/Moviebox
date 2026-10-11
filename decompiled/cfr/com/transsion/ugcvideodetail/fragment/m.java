/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment;

public final class m
implements c0 {
    public final /* synthetic */ UGCImmVideoDialogPlayListFragment a;

    public /* synthetic */ m(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        this.a = uGCImmVideoDialogPlayListFragment;
    }

    public final void onChanged(Object object) {
        UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment = this.a;
        object = (UGCImmVideoContent)object;
        UGCImmVideoDialogPlayListFragment.p0(uGCImmVideoDialogPlayListFragment, (UGCImmVideoContent)object);
    }
}

