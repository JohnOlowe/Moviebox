package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.x0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/t0;", "VM", "Landroidx/lifecycle/x0;", "<anonymous>", "()Landroidx/lifecycle/x0;", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {2, 1, 0})
/* compiled from: source */
public final class UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$3 extends Lambda implements Function0<x0> {
    final /* synthetic */ Fragment $this_activityViewModels;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$3(Fragment fragment) {
        super(0);
        this.$this_activityViewModels = fragment;
    }

    public final x0 invoke() {
        x0 viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
        Intrinsics.g(viewModelStore, "requireActivity().viewModelStore");
        return viewModelStore;
    }
}
