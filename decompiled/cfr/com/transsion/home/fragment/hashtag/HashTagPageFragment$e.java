/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagPageFragment$e
extends RecyclerView$r {
    final /* synthetic */ HashTagPageFragment a;

    HashTagPageFragment$e(HashTagPageFragment hashTagPageFragment) {
        this.a = hashTagPageFragment;
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, n8, n9);
        HashTagPageFragment.l0(this.a);
    }
}

