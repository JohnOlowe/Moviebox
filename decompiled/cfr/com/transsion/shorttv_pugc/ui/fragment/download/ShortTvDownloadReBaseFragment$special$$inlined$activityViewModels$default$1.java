/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

public final class ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1
extends Lambda
implements Function0 {
    final /* synthetic */ Fragment $this_activityViewModels;

    public ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1(Fragment fragment) {
        this.$this_activityViewModels = fragment;
        super(0);
    }

    public final x0 invoke() {
        x0 x02 = this.$this_activityViewModels.requireActivity().getViewModelStore();
        Intrinsics.g(x02, "requireActivity().viewModelStore");
        return x02;
    }
}

