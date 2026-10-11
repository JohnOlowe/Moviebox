/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.v0$c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

public final class UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$4
extends Lambda
implements Function0 {
    final /* synthetic */ Fragment $this_activityViewModels;

    public UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$4(Fragment fragment) {
        this.$this_activityViewModels = fragment;
        super(0);
    }

    public final v0$c invoke() {
        v0$c v0$c = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        Intrinsics.g(v0$c, "requireActivity().defaultViewModelProviderFactory");
        return v0$c;
    }
}

