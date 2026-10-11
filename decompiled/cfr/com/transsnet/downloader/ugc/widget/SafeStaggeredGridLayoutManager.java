/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView$t;
import androidx.recyclerview.widget.RecyclerView$y;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

public final class SafeStaggeredGridLayoutManager
extends StaggeredGridLayoutManager {
    public SafeStaggeredGridLayoutManager(int n8, int n9) {
        super(n8, n9);
    }

    public SafeStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int n8, int n9) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet, n8, n9);
    }

    public void onLayoutChildren(RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        try {
            super.onLayoutChildren(recyclerView$t, recyclerView$y);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            indexOutOfBoundsException.printStackTrace();
        }
    }

    public void onScrollStateChanged(int n8) {
        try {
            super.onScrollStateChanged(n8);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            indexOutOfBoundsException.printStackTrace();
        }
    }

    public int scrollHorizontallyBy(int n8, RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        try {
            n8 = super.scrollHorizontallyBy(n8, recyclerView$t, recyclerView$y);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            indexOutOfBoundsException.printStackTrace();
            n8 = 0;
        }
        return n8;
    }

    public int scrollVerticallyBy(int n8, RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        try {
            n8 = super.scrollVerticallyBy(n8, recyclerView$t, recyclerView$y);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            indexOutOfBoundsException.printStackTrace();
            n8 = 0;
        }
        return n8;
    }
}

