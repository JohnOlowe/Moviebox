/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ UGCFilterFragment a;

    public /* synthetic */ o(UGCFilterFragment uGCFilterFragment) {
        this.a = uGCFilterFragment;
    }

    public final Object invoke(Object object) {
        UGCFilterFragment uGCFilterFragment = this.a;
        object = (BaseDto)object;
        return UGCFilterFragment.w0(uGCFilterFragment, (BaseDto)object);
    }
}

