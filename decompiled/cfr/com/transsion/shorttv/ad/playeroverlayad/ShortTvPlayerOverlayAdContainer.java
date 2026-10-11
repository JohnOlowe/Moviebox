/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.q;

public final class ShortTvPlayerOverlayAdContainer
extends FrameLayout {
    private final FrameLayout a;
    private NativeWrapperAdView b;
    private TextView c;
    private ImageView d;

    public ShortTvPlayerOverlayAdContainer(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ShortTvPlayerOverlayAdContainer(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ShortTvPlayerOverlayAdContainer(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from((Context)object);
        int n9 = R$layout.shortv_player_ad_overlay_container_layout;
        ((LayoutInflater)object).inflate(n9, (ViewGroup)this, true);
        int n10 = R$id.root_view;
        object = this.findViewById(n10);
        Intrinsics.g(object, "findViewById(...)");
        this.a = object = (FrameLayout)object;
        n10 = R$id.native_ad_view;
        this.b = object = (NativeWrapperAdView)this.findViewById(n10);
        n10 = R$id.count_down_view;
        this.c = object = (TextView)this.findViewById(n10);
        n10 = R$id.close_view;
        this.d = object = (ImageView)this.findViewById(n10);
    }

    public /* synthetic */ ShortTvPlayerOverlayAdContainer(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public final void addAdView() {
        NativeWrapperAdView nativeWrapperAdView;
        this.removeAdView();
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        this.b = nativeWrapperAdView = new NativeWrapperAdView((Context)object, null, 2, null);
        object = this.a;
        int n8 = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n8, n8);
        ((ViewGroup)object).addView((View)nativeWrapperAdView, 0, layoutParams);
    }

    public final ImageView getCloseView() {
        return this.d;
    }

    public final TextView getCountdownView() {
        return this.c;
    }

    public final NativeWrapperAdView getNativeAdView() {
        return this.b;
    }

    public final void removeAdView() {
        q q8 = q.a;
        NativeWrapperAdView nativeWrapperAdView = this.b;
        q8.a(nativeWrapperAdView);
        this.b = null;
    }

    public final void setCloseView(ImageView imageView) {
        this.d = imageView;
    }

    public final void setCountdownView(TextView textView) {
        this.c = textView;
    }

    public final void setNativeAdView(NativeWrapperAdView nativeWrapperAdView) {
        this.b = nativeWrapperAdView;
    }
}

