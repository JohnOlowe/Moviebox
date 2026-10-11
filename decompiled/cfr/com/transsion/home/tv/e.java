/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.home.tv.TvCountrySelectDialog;

public final class e
implements OnApplyWindowInsetsListener {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ int b;

    public /* synthetic */ e(RecyclerView recyclerView, int n8) {
        this.a = recyclerView;
        this.b = n8;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        RecyclerView recyclerView = this.a;
        int n8 = this.b;
        return TvCountrySelectDialog.s0(recyclerView, n8, view, windowInsetsCompat);
    }
}

