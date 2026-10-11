/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.activity;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.transsion.shorttv.base.activity.BaseActivity;

public final class b
implements OnApplyWindowInsetsListener {
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return BaseActivity.W(view, windowInsetsCompat);
    }
}

