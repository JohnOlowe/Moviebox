package com.transsion.home.fragment.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.bean.HomePreferencesContentItem;

/* compiled from: source */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f54053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesDialog f54054b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesContentItem f54055c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f54056d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ LinearLayout f54057e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ImageView f54058f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ GradientTextView f54059g;

    public /* synthetic */ k(boolean z10, HomePreferencesDialog homePreferencesDialog, HomePreferencesContentItem homePreferencesContentItem, Context context, LinearLayout linearLayout, ImageView imageView, GradientTextView gradientTextView) {
        this.f54053a = z10;
        this.f54054b = homePreferencesDialog;
        this.f54055c = homePreferencesContentItem;
        this.f54056d = context;
        this.f54057e = linearLayout;
        this.f54058f = imageView;
        this.f54059g = gradientTextView;
    }

    public final void onClick(View view) {
        HomePreferencesDialog.t0(this.f54053a, this.f54054b, this.f54055c, this.f54056d, this.f54057e, this.f54058f, this.f54059g, view);
    }
}
