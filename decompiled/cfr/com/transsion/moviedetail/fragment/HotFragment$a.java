/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsion.moviedetailapi.PostRankType;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotFragment$a {
    private HotFragment$a() {
    }

    public /* synthetic */ HotFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Fragment a(String string2, String string3, String string4, PostRankType postRankType) {
        Intrinsics.h((Object)postRankType, "rankType");
        Bundle bundle = new Bundle();
        bundle.putString("subject_id", string2);
        bundle.putString("ops", string3);
        bundle.putString("page_name", string4);
        bundle.putSerializable("rank_type", (Serializable)((Object)postRankType));
        return SubjectListFragment.Companion.a(bundle, HotViewModel.class);
    }
}

