package com.transsion.home.tv;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: source */
public final /* synthetic */ class e implements OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f54690a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54691b;

    public /* synthetic */ e(RecyclerView recyclerView, int i11) {
        this.f54690a = recyclerView;
        this.f54691b = i11;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return TvCountrySelectDialog.B0(this.f54690a, this.f54691b, view, windowInsetsCompat);
    }
}
