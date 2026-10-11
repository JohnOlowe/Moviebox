package com.transsion.home.tv.fragment;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: source */
public final /* synthetic */ class t implements OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f54761a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54762b;

    public /* synthetic */ t(RecyclerView recyclerView, int i11) {
        this.f54761a = recyclerView;
        this.f54762b = i11;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return TvLiveDetailFragment.z1(this.f54761a, this.f54762b, view, windowInsetsCompat);
    }
}
