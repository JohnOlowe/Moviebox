/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import kotlin.jvm.functions.Function1;

public final class v0
implements Function1 {
    public final /* synthetic */ UGCVideoDetailFragment a;
    public final /* synthetic */ FragmentActivity b;

    public /* synthetic */ v0(UGCVideoDetailFragment uGCVideoDetailFragment, FragmentActivity fragmentActivity) {
        this.a = uGCVideoDetailFragment;
        this.b = fragmentActivity;
    }

    public final Object invoke(Object object) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.a;
        FragmentActivity fragmentActivity = this.b;
        boolean bl = (Boolean)object;
        return UGCVideoDetailFragment.a1(uGCVideoDetailFragment, fragmentActivity, bl);
    }
}

