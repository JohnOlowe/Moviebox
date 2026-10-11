package com.transsion.wrapperad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.R$mipmap;
import fy.b;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/transsion/wrapperad/view/DownloadMovieAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "data", "", "c", "(Ljava/util/List;)V", "", "genre", "loadAd", "(Ljava/lang/String;)V", "download", "()V", "onDestroy", "a", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "wrapperIconBean", "Lfy/b;", "b", "Lfy/b;", "viewBinderProvider", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconView;", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconView;", "iconView", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "d", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "", "e", "Z", "isChecked", "Ldi/a;", "f", "Ldi/a;", "listener", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadMovieAdView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private BiddingWrapperIconBean f70359a;

    /* renamed from: b  reason: collision with root package name */
    private final b f70360b;

    /* renamed from: c  reason: collision with root package name */
    private BiddingWrapperIconView f70361c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingIconAdManager f70362d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f70363e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final di.a f70364f;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadMovieAdView f70365d;

        a(DownloadMovieAdView downloadMovieAdView) {
            this.f70365d = downloadMovieAdView;
        }

        public void w(List list) {
            super.w(list);
            this.f70365d.c(list);
            if (list != null && (!list.isEmpty())) {
                this.f70365d.setVisibility(0);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadMovieAdView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void b(DownloadMovieAdView downloadMovieAdView, ImageView imageView, View view) {
        int i11;
        boolean z10 = downloadMovieAdView.f70363e;
        downloadMovieAdView.f70363e = !z10;
        if (!z10) {
            i11 = R$mipmap.ad_check_oval_2;
        } else {
            i11 = R$mipmap.ad_check_oval_1;
        }
        imageView.setImageResource(i11);
    }

    /* access modifiers changed from: private */
    public final void c(List list) {
        BiddingWrapperIconView biddingWrapperIconView;
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            BiddingWrapperIconBean biddingWrapperIconBean = (BiddingWrapperIconBean) list.get(0);
            this.f70359a = biddingWrapperIconBean;
            if (biddingWrapperIconBean != null && (biddingWrapperIconView = this.f70361c) != null) {
                biddingWrapperIconView.showData(this.f70362d, biddingWrapperIconBean, this.f70360b);
            }
        }
    }

    public static /* synthetic */ void loadAd$default(DownloadMovieAdView downloadMovieAdView, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        downloadMovieAdView.loadAd(str);
    }

    public final void download() {
        BiddingWrapperIconView biddingWrapperIconView;
        if (this.f70363e && (biddingWrapperIconView = this.f70361c) != null) {
            biddingWrapperIconView.onClick(this.f70359a, this.f70360b);
        }
    }

    public final void loadAd(String str) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new DownloadMovieAdView$loadAd$1(this, str, (Continuation<? super DownloadMovieAdView$loadAd$1>) null), 3, (Object) null);
        }
    }

    public final void onDestroy() {
        this.f70362d.I();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadMovieAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DownloadMovieAdView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadMovieAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f70360b = new b(context);
        this.f70362d = new BiddingIconAdManager();
        this.f70363e = true;
        this.f70364f = new a(this);
        View inflate = LayoutInflater.from(context).inflate(R$layout.view_download_movie_ad_layout, this, false);
        addView(inflate);
        setVisibility(8);
        this.f70361c = (BiddingWrapperIconView) inflate.findViewById(R$id.iconView);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.ivCheck);
        if (imageView != null) {
            imageView.setOnClickListener(new i(this, imageView));
        }
    }
}
