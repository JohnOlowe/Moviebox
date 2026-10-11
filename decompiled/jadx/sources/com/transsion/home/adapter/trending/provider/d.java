package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.bean.HomePreferencesContentItem;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f53846a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f53847b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesContentItem f53848c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ LinearLayout f53849d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f53850e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f53851f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ LinearLayout f53852g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ ImageView f53853h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ GradientTextView f53854i;

    public /* synthetic */ d(boolean z10, e eVar, HomePreferencesContentItem homePreferencesContentItem, LinearLayout linearLayout, int i11, Context context, LinearLayout linearLayout2, ImageView imageView, GradientTextView gradientTextView) {
        this.f53846a = z10;
        this.f53847b = eVar;
        this.f53848c = homePreferencesContentItem;
        this.f53849d = linearLayout;
        this.f53850e = i11;
        this.f53851f = context;
        this.f53852g = linearLayout2;
        this.f53853h = imageView;
        this.f53854i = gradientTextView;
    }

    public final void onClick(View view) {
        e.F(this.f53846a, this.f53847b, this.f53848c, this.f53849d, this.f53850e, this.f53851f, this.f53852g, this.f53853h, this.f53854i, view);
    }
}
