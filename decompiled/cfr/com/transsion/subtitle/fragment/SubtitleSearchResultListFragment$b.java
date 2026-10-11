/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleSearchResultListFragment$b
extends RecyclerView$r {
    final /* synthetic */ SubtitleSearchResultListFragment a;

    SubtitleSearchResultListFragment$b(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        this.a = subtitleSearchResultListFragment;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        boolean bl;
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrollStateChanged((RecyclerView)object, n8);
        if (n8 == 0 && !(bl = ((View)object).canScrollVertically(n8 = 1))) {
            object = this.a;
            SubtitleSearchResultListFragment.u0((SubtitleSearchResultListFragment)object);
        }
    }
}

