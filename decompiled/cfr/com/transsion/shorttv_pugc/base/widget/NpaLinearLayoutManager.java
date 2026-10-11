/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$t;
import androidx.recyclerview.widget.RecyclerView$y;

public class NpaLinearLayoutManager
extends LinearLayoutManager {
    public NpaLinearLayoutManager(Context context) {
        super(context);
    }

    public NpaLinearLayoutManager(Context context, int n8, boolean bl) {
        super(context, n8, bl);
    }

    public NpaLinearLayoutManager(Context context, AttributeSet attributeSet, int n8, int n9) {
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

