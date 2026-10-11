/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import kotlin.jvm.functions.Function1;

public final class t
implements Function1 {
    public final /* synthetic */ UGCFilterFragment a;

    public /* synthetic */ t(UGCFilterFragment uGCFilterFragment) {
        this.a = uGCFilterFragment;
    }

    public final Object invoke(Object object) {
        UGCFilterFragment uGCFilterFragment = this.a;
        object = (RefreshBaseDto)object;
        return UGCFilterFragment.A0(uGCFilterFragment, (RefreshBaseDto)object);
    }
}

