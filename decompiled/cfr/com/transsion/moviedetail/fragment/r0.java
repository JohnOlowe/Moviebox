/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import com.transsion.moviedetailapi.bean.DubsInfo;
import kotlin.jvm.functions.Function1;

public final class r0
implements Function1 {
    public final /* synthetic */ ResourceDetectorFragment a;

    public /* synthetic */ r0(ResourceDetectorFragment resourceDetectorFragment) {
        this.a = resourceDetectorFragment;
    }

    public final Object invoke(Object object) {
        ResourceDetectorFragment resourceDetectorFragment = this.a;
        object = (DubsInfo)object;
        return ResourceDetectorFragment.o0(resourceDetectorFragment, (DubsInfo)object);
    }
}

