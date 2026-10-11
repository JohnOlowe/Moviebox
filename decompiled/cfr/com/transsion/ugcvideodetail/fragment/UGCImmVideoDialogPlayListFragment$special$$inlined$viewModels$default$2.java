/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

public final class UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$2
extends Lambda
implements Function0 {
    final /* synthetic */ Function0 $ownerProducer;

    public UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$2(Function0 function0) {
        this.$ownerProducer = function0;
        super(0);
    }

    public final x0 invoke() {
        x0 x02 = ((y0)this.$ownerProducer.invoke()).getViewModelStore();
        Intrinsics.g(x02, "ownerProducer().viewModelStore");
        return x02;
    }
}

