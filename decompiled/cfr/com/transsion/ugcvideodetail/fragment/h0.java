/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment;
import kotlin.jvm.functions.Function1;

public final class h0
implements Function1 {
    public final /* synthetic */ UGCLocalVideoDetailFragment a;
    public final /* synthetic */ FragmentActivity b;

    public /* synthetic */ h0(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment, FragmentActivity fragmentActivity) {
        this.a = uGCLocalVideoDetailFragment;
        this.b = fragmentActivity;
    }

    public final Object invoke(Object object) {
        UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment = this.a;
        FragmentActivity fragmentActivity = this.b;
        boolean bl = (Boolean)object;
        return UGCLocalVideoDetailFragment.Y0(uGCLocalVideoDetailFragment, fragmentActivity, bl);
    }
}

