/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.tn.lib.view.NoNetworkBigView;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import kotlin.jvm.functions.Function0;

public final class p
implements Function0 {
    public final /* synthetic */ NoNetworkBigView a;
    public final /* synthetic */ UGCFilterFragment b;

    public /* synthetic */ p(NoNetworkBigView noNetworkBigView, UGCFilterFragment uGCFilterFragment) {
        this.a = noNetworkBigView;
        this.b = uGCFilterFragment;
    }

    public final Object invoke() {
        NoNetworkBigView noNetworkBigView = this.a;
        UGCFilterFragment uGCFilterFragment = this.b;
        return UGCFilterFragment.r0(noNetworkBigView, uGCFilterFragment);
    }
}

