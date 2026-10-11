/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView$t;
import androidx.recyclerview.widget.RecyclerView$y;

public class NpaGridLayoutManager
extends GridLayoutManager {
    public NpaGridLayoutManager(Context context, int n8) {
        super(context, n8);
    }

    public NpaGridLayoutManager(Context context, AttributeSet attributeSet, int n8, int n9) {
        super(context, attributeSet, n8, n9);
    }

    public void onLayoutChildren(RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        try {
            super.onLayoutChildren(recyclerView$t, recyclerView$y);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public boolean supportsPredictiveItemAnimations() {
        return false;
    }
}

