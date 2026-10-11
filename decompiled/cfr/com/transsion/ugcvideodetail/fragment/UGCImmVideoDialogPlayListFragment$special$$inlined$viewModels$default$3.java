/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.m;
import androidx.lifecycle.v0$c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

public final class UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$3
extends Lambda
implements Function0 {
    final /* synthetic */ Function0 $ownerProducer;
    final /* synthetic */ Fragment $this_viewModels;

    public UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$3(Function0 function0, Fragment fragment) {
        this.$ownerProducer = function0;
        this.$this_viewModels = fragment;
        super(0);
    }

    public final v0$c invoke() {
        Object object = this.$ownerProducer.invoke();
        boolean bl = object instanceof m;
        v0$c v0$c = null;
        object = bl ? (m)object : null;
        if (object != null) {
            v0$c = object.getDefaultViewModelProviderFactory();
        }
        if (v0$c == null) {
            object = this.$this_viewModels;
            v0$c = ((Fragment)object).getDefaultViewModelProviderFactory();
        }
        Intrinsics.g(v0$c, "(ownerProducer() as? Has\u2026tViewModelProviderFactory");
        return v0$c;
    }
}

