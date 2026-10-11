/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment;
import kotlin.jvm.functions.Function1;

public final class z0
implements Function1 {
    public final /* synthetic */ UGCVideoDialogInfoDialogFragment a;

    public /* synthetic */ z0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment) {
        this.a = uGCVideoDialogInfoDialogFragment;
    }

    public final Object invoke(Object object) {
        UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment = this.a;
        object = (UGCVideo)object;
        return UGCVideoDialogInfoDialogFragment.o0(uGCVideoDialogInfoDialogFragment, (UGCVideo)object);
    }
}

