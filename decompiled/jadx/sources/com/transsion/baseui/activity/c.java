package com.transsion.baseui.activity;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: source */
public final /* synthetic */ class c implements OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f52596a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseActivity f52597b;

    public /* synthetic */ c(View view, BaseActivity baseActivity) {
        this.f52596a = view;
        this.f52597b = baseActivity;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return BaseActivity.b0(this.f52596a, this.f52597b, view, windowInsetsCompat);
    }
}
