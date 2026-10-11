/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$x;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.search_pugc.adapter.CenterLayoutManager$a;

public class CenterLayoutManager
extends LinearLayoutManager {
    public CenterLayoutManager(Context context, AttributeSet attributeSet, int n8, int n9) {
        super(context, attributeSet, n8, n9);
    }

    public void smoothScrollToPosition(RecyclerView object, RecyclerView$y object2, int n8) {
        object = ((View)object).getContext();
        object2 = new CenterLayoutManager$a((Context)object);
        ((RecyclerView$x)object2).p(n8);
        this.startSmoothScroll((RecyclerView$x)object2);
    }
}

