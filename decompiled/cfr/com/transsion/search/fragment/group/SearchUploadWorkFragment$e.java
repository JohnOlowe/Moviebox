/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.jvm.internal.Intrinsics;
import rq.e;

public final class SearchUploadWorkFragment$e
extends RecyclerView$r {
    final /* synthetic */ SearchUploadWorkFragment a;
    final /* synthetic */ e b;

    SearchUploadWorkFragment$e(SearchUploadWorkFragment searchUploadWorkFragment, e e9) {
        this.a = searchUploadWorkFragment;
        this.b = e9;
    }

    public void onScrollStateChanged(RecyclerView callback, int n8) {
        String string2 = "recyclerView";
        Intrinsics.h(callback, string2);
        super.onScrollStateChanged((RecyclerView)callback, n8);
        int n9 = 1;
        if (n8 == n9 && (callback = this.a.getActivity()) != null) {
            e e9 = this.b;
            n9 = KeyboardUtils.g((Activity)callback) ? 1 : 0;
            if (n9 != 0) {
                callback = e9.c;
                KeyboardUtils.e(callback);
            }
        }
    }
}

