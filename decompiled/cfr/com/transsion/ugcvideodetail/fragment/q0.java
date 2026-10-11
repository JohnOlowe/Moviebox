/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.therouter.router.Navigator;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment;
import kotlin.jvm.functions.Function1;

public final class q0
implements Function1 {
    public final /* synthetic */ UGCVideoDetailForYouFragment a;
    public final /* synthetic */ String b;

    public /* synthetic */ q0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, String string2) {
        this.a = uGCVideoDetailForYouFragment;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment = this.a;
        String string2 = this.b;
        object = (Navigator)object;
        return UGCVideoDetailForYouFragment.m0(uGCVideoDetailForYouFragment, string2, (Navigator)object);
    }
}

