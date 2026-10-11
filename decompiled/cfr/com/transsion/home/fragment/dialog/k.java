/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.bean.HomePreferencesContentItem;
import com.transsion.home.fragment.dialog.HomePreferencesDialog;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ HomePreferencesDialog b;
    public final /* synthetic */ HomePreferencesContentItem c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ LinearLayout e;
    public final /* synthetic */ ImageView f;
    public final /* synthetic */ GradientTextView g;

    public /* synthetic */ k(boolean bl, HomePreferencesDialog homePreferencesDialog, HomePreferencesContentItem homePreferencesContentItem, Context context, LinearLayout linearLayout, ImageView imageView, GradientTextView gradientTextView) {
        this.a = bl;
        this.b = homePreferencesDialog;
        this.c = homePreferencesContentItem;
        this.d = context;
        this.e = linearLayout;
        this.f = imageView;
        this.g = gradientTextView;
    }

    public final void onClick(View view) {
        boolean bl = this.a;
        HomePreferencesDialog homePreferencesDialog = this.b;
        HomePreferencesContentItem homePreferencesContentItem = this.c;
        Context context = this.d;
        LinearLayout linearLayout = this.e;
        ImageView imageView = this.f;
        GradientTextView gradientTextView = this.g;
        HomePreferencesDialog.o0(bl, homePreferencesDialog, homePreferencesContentItem, context, linearLayout, imageView, gradientTextView, view);
    }
}

