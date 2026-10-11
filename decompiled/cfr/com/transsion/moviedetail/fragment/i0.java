/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment;
import com.transsion.publish.model.PostEntity;
import kotlin.jvm.functions.Function1;

public final class i0
implements Function1 {
    public final /* synthetic */ ResourceDetectorEmptyFragment a;

    public /* synthetic */ i0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment) {
        this.a = resourceDetectorEmptyFragment;
    }

    public final Object invoke(Object object) {
        ResourceDetectorEmptyFragment resourceDetectorEmptyFragment = this.a;
        object = (PostEntity)object;
        return ResourceDetectorEmptyFragment.n0(resourceDetectorEmptyFragment, (PostEntity)object);
    }
}

