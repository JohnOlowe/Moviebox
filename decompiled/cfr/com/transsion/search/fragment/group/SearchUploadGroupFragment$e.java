/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import kotlin.jvm.internal.Intrinsics;
import rq.d;

public final class SearchUploadGroupFragment$e
extends RecyclerView$r {
    final /* synthetic */ SearchUploadGroupFragment a;

    SearchUploadGroupFragment$e(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrollStateChanged((RecyclerView)object, n8);
        int n9 = 1;
        if (n8 == n9 && (object = this.a.getActivity()) != null) {
            SearchUploadGroupFragment searchUploadGroupFragment = this.a;
            n9 = KeyboardUtils.g((Activity)object) ? 1 : 0;
            if (n9 != 0 && (object = (d)searchUploadGroupFragment.getMViewBinding()) != null && (object = ((d)object).b) != null) {
                KeyboardUtils.e((View)object);
            }
        }
    }
}

