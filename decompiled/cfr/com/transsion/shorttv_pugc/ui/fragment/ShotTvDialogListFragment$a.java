/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.os.Bundle;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

public final class ShotTvDialogListFragment$a {
    private ShotTvDialogListFragment$a() {
    }

    public /* synthetic */ ShotTvDialogListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ShotTvDialogListFragment a(IntRange intRange) {
        Intrinsics.h(intRange, "range");
        ShotTvDialogListFragment shotTvDialogListFragment = new ShotTvDialogListFragment();
        Bundle bundle = new Bundle();
        int n8 = intRange.f();
        bundle.putInt("start", n8);
        int n9 = intRange.h();
        bundle.putInt("end", n9);
        shotTvDialogListFragment.setArguments(bundle);
        return shotTvDialogListFragment;
    }
}

