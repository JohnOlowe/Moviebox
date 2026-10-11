/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import kotlin.jvm.functions.Function1;

public final class c1
implements Function1 {
    public final /* synthetic */ ResourceDetectorFragment a;

    public /* synthetic */ c1(ResourceDetectorFragment resourceDetectorFragment) {
        this.a = resourceDetectorFragment;
    }

    public final Object invoke(Object object) {
        ResourceDetectorFragment resourceDetectorFragment = this.a;
        object = (ResourcesSeasonList)object;
        return ResourceDetectorFragment.u0(resourceDetectorFragment, (ResourcesSeasonList)object);
    }
}

