/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.transsion.baseui.activity.BaseActivity;

public final class c
implements OnApplyWindowInsetsListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ BaseActivity b;

    public /* synthetic */ c(View view, BaseActivity baseActivity) {
        this.a = view;
        this.b = baseActivity;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        View view2 = this.a;
        BaseActivity baseActivity = this.b;
        return BaseActivity.a0(view2, baseActivity, view, windowInsetsCompat);
    }
}

