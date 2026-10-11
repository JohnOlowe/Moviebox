/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import com.transsion.moviedetail.fragment.StillsFragment;
import com.transsion.moviedetailapi.bean.Cover;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class StillsFragment$a {
    private StillsFragment$a() {
    }

    public /* synthetic */ StillsFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final StillsFragment a(Cover cover) {
        String string2 = "cover";
        Intrinsics.h(cover, string2);
        StillsFragment stillsFragment = new StillsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(string2, cover);
        stillsFragment.setArguments(bundle);
        return stillsFragment;
    }
}

