/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.widget;

import android.view.View;
import com.transsion.search.widget.HistoryFlowLayout;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ HistoryFlowLayout a;

    public /* synthetic */ b(HistoryFlowLayout historyFlowLayout) {
        this.a = historyFlowLayout;
    }

    public final void onClick(View view) {
        HistoryFlowLayout.b(this.a, view);
    }
}

