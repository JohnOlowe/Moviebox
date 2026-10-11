/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.HomePreferencesContentItem;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ e b;
    public final /* synthetic */ HomePreferencesContentItem c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ LinearLayout g;
    public final /* synthetic */ ImageView h;
    public final /* synthetic */ GradientTextView i;

    public /* synthetic */ d(boolean bl, e e9, HomePreferencesContentItem homePreferencesContentItem, LinearLayout linearLayout, int n8, Context context, LinearLayout linearLayout2, ImageView imageView, GradientTextView gradientTextView) {
        this.a = bl;
        this.b = e9;
        this.c = homePreferencesContentItem;
        this.d = linearLayout;
        this.e = n8;
        this.f = context;
        this.g = linearLayout2;
        this.h = imageView;
        this.i = gradientTextView;
    }

    public final void onClick(View view) {
        boolean bl = this.a;
        e e9 = this.b;
        HomePreferencesContentItem homePreferencesContentItem = this.c;
        LinearLayout linearLayout = this.d;
        int n8 = this.e;
        Context context = this.f;
        LinearLayout linearLayout2 = this.g;
        ImageView imageView = this.h;
        GradientTextView gradientTextView = this.i;
        com.transsion.home.adapter.trending.provider.e.y(bl, e9, homePreferencesContentItem, linearLayout, n8, context, linearLayout2, imageView, gradientTextView, view);
    }
}

