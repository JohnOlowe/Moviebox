/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import kotlin.jvm.internal.Intrinsics;
import py.f0;

public final class DownloadReDetectorShortTVFragment$c
extends RecyclerView$r {
    final /* synthetic */ DownloadReDetectorShortTVFragment a;

    DownloadReDetectorShortTVFragment$c(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        this.a = downloadReDetectorShortTVFragment;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        int n10;
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrolled((RecyclerView)object, n8, n9);
        object = ((RecyclerView)object).getLayoutManager();
        n8 = object instanceof GridLayoutManager;
        if (n8 != 0) {
            object = (GridLayoutManager)object;
        } else {
            n10 = 0;
            object = null;
        }
        if (object != null) {
            n10 = ((LinearLayoutManager)object).findFirstVisibleItemPosition();
        } else {
            n10 = 0;
            object = null;
        }
        n10 = (n10 + 24) / 25;
        Object object2 = this.a;
        n8 = DownloadReDetectorShortTVFragment.d1((DownloadReDetectorShortTVFragment)object2);
        if (n10 == n8) {
            return;
        }
        object2 = (f0)this.a.getMViewBinding();
        if (object2 != null && (object2 = ((f0)object2).t) != null && (object = ((TabLayout)object2).getTabAt(n10)) != null) {
            ((TabLayout$Tab)object).select();
        }
    }
}

