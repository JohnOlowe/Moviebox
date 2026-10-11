/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.R$mipmap;
import com.transsion.wrapperad.view.DownloadMovieAdView$a;
import com.transsion.wrapperad.view.DownloadMovieAdView$loadAd$1;
import com.transsion.wrapperad.view.i;
import di.a;
import fy.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadMovieAdView
extends FrameLayout {
    private BiddingWrapperIconBean a;
    private final b b;
    private BiddingWrapperIconView c;
    private BiddingIconAdManager d;
    private boolean e;
    private final a f;

    public DownloadMovieAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public DownloadMovieAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public DownloadMovieAdView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        this.b = object2 = new b((Context)object);
        this.d = object2 = new BiddingIconAdManager();
        this.e = true;
        this.f = object2 = new DownloadMovieAdView$a(this);
        object = LayoutInflater.from((Context)object);
        int n9 = R$layout.view_download_movie_ad_layout;
        n8 = 0;
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)this, false);
        this.addView((View)object);
        this.setVisibility(8);
        n9 = R$id.iconView;
        this.c = object2 = (BiddingWrapperIconView)((View)object).findViewById(n9);
        n9 = R$id.ivCheck;
        object = (ImageView)((View)object).findViewById(n9);
        if (object != null) {
            object2 = new i(this, (ImageView)object);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public /* synthetic */ DownloadMovieAdView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(DownloadMovieAdView downloadMovieAdView, ImageView imageView, View view) {
        DownloadMovieAdView.b(downloadMovieAdView, imageView, view);
    }

    public static final /* synthetic */ BiddingIconAdManager access$getAdManager$p(DownloadMovieAdView downloadMovieAdView) {
        return downloadMovieAdView.d;
    }

    public static final /* synthetic */ a access$getListener$p(DownloadMovieAdView downloadMovieAdView) {
        return downloadMovieAdView.f;
    }

    public static final /* synthetic */ void access$showData(DownloadMovieAdView downloadMovieAdView, List list2) {
        downloadMovieAdView.c(list2);
    }

    private static final void b(DownloadMovieAdView downloadMovieAdView, ImageView imageView, View view) {
        boolean bl;
        boolean bl2 = downloadMovieAdView.e;
        downloadMovieAdView.e = bl = bl2 ^ true;
        int n8 = !bl2 ? R$mipmap.ad_check_oval_2 : R$mipmap.ad_check_oval_1;
        imageView.setImageResource(n8);
    }

    private final void c(List object) {
        boolean bl;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            bl = false;
            object2 = null;
            this.a = object = (BiddingWrapperIconBean)object.get(0);
            if (object != null && (object2 = this.c) != null) {
                BiddingIconAdManager biddingIconAdManager = this.d;
                b b9 = this.b;
                ((BiddingWrapperIconView)object2).showData(biddingIconAdManager, (BiddingWrapperIconBean)object, b9);
            }
        }
    }

    public static /* synthetic */ void loadAd$default(DownloadMovieAdView downloadMovieAdView, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        downloadMovieAdView.loadAd(string2);
    }

    public final void download() {
        BiddingWrapperIconView biddingWrapperIconView;
        boolean bl = this.e;
        if (bl && (biddingWrapperIconView = this.c) != null) {
            BiddingWrapperIconBean biddingWrapperIconBean = this.a;
            b b9 = this.b;
            biddingWrapperIconView.onClick(biddingWrapperIconBean, b9);
        }
    }

    public final void loadAd(String string2) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null && (lifecycleCoroutineScope = v.a((u)((Object)context))) != null) {
            DownloadMovieAdView$loadAd$1 downloadMovieAdView$loadAd$1 = new DownloadMovieAdView$loadAd$1(this, string2, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadMovieAdView$loadAd$1, n8, null);
        }
    }

    public final void onDestroy() {
        this.d.I();
    }
}

