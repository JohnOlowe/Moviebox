package com.transsnet.downloader.view;

import ak.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.compose.foundation.e;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.transsnet.downloader.R$layout;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import py.f1;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0014¢\u0006\u0004\b!\u0010\u000eJ\u000f\u0010\"\u001a\u00020\fH\u0014¢\u0006\u0004\b\"\u0010\u000eR\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010.R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00100¨\u00062"}, d2 = {"Lcom/transsnet/downloader/view/DownloadStatusIconView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "e", "size", "f", "(I)V", "g", "", "showAnima", "setAnima", "(Z)V", "c", "h", "status", "onDownloadStatusChange", "(II)V", "resId", "isBanner", "setDownloadIcon", "(IZ)V", "onDetachedFromWindow", "onAttachedToWindow", "Lpy/f1;", "a", "Lpy/f1;", "viewBinding", "b", "Z", "isShowAnima", "", "Ljava/lang/String;", "animaJsonName", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "lavView", "I", "lastTag", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadStatusIconView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final f1 f71947a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f71948b;

    /* renamed from: c  reason: collision with root package name */
    private String f71949c;

    /* renamed from: d  reason: collision with root package name */
    private LottieAnimationView f71950d;

    /* renamed from: e  reason: collision with root package name */
    private int f71951e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadStatusIconView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_download_status_icon, this);
        f1 a11 = f1.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f71947a = a11;
        d();
        new AsyncLayoutInflater(context).a(R$layout.view_download_status_icon_lav, (ViewGroup) null, new a(this));
    }

    /* access modifiers changed from: private */
    public static final void b(DownloadStatusIconView downloadStatusIconView, View view, int i11, ViewGroup viewGroup) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (view instanceof LottieAnimationView) {
            downloadStatusIconView.f71950d = (LottieAnimationView) view;
            int a11 = a0.a(24.0f);
            downloadStatusIconView.addView(downloadStatusIconView.f71950d, 0, new FrameLayout.LayoutParams(a11, a11));
            String str = downloadStatusIconView.f71949c;
            if (!(str == null || (lottieAnimationView = downloadStatusIconView.f71950d) == null)) {
                lottieAnimationView.setAnimation(str);
            }
            if (downloadStatusIconView.f71948b) {
                downloadStatusIconView.c();
            } else {
                downloadStatusIconView.h();
            }
        }
    }

    private final void c() {
        LottieAnimationView lottieAnimationView = this.f71950d;
        if (lottieAnimationView != null) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(-1);
            }
            if (isAttachedToWindow()) {
                LottieAnimationView lottieAnimationView2 = this.f71950d;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.playAnimation();
                }
            } else {
                LottieAnimationView lottieAnimationView3 = this.f71950d;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.pauseAnimation();
                }
            }
            LottieAnimationView lottieAnimationView4 = this.f71950d;
            if (lottieAnimationView4 != null) {
                c.k(lottieAnimationView4);
            }
            ImageView imageView = this.f71947a.f76430c;
            Intrinsics.g(imageView, "ivDownloadIcon");
            c.g(imageView);
        }
    }

    private final void d() {
        View view = this.f71947a.f76432e;
        Intrinsics.g(view, "vDownloadTips");
        c.g(view);
        AppCompatImageView appCompatImageView = this.f71947a.f76429b;
        Intrinsics.g(appCompatImageView, "ivDownloadFail");
        c.g(appCompatImageView);
        AppCompatTextView appCompatTextView = this.f71947a.f76431d;
        Intrinsics.g(appCompatTextView, "tvDownloadStatus");
        c.g(appCompatTextView);
    }

    private final void e() {
        View view = this.f71947a.f76432e;
        Intrinsics.g(view, "vDownloadTips");
        c.g(view);
        AppCompatImageView appCompatImageView = this.f71947a.f76429b;
        Intrinsics.g(appCompatImageView, "ivDownloadFail");
        c.k(appCompatImageView);
        AppCompatTextView appCompatTextView = this.f71947a.f76431d;
        Intrinsics.g(appCompatTextView, "tvDownloadStatus");
        c.g(appCompatTextView);
    }

    private final void f(int i11) {
        String str;
        View view = this.f71947a.f76432e;
        Intrinsics.g(view, "vDownloadTips");
        c.g(view);
        AppCompatImageView appCompatImageView = this.f71947a.f76429b;
        Intrinsics.g(appCompatImageView, "ivDownloadFail");
        c.g(appCompatImageView);
        if (i11 <= 0) {
            AppCompatTextView appCompatTextView = this.f71947a.f76431d;
            Intrinsics.g(appCompatTextView, "tvDownloadStatus");
            c.g(appCompatTextView);
            return;
        }
        if (i11 > 99) {
            str = "99+";
        } else {
            str = String.valueOf(i11);
        }
        AppCompatTextView appCompatTextView2 = this.f71947a.f76431d;
        Intrinsics.g(appCompatTextView2, "tvDownloadStatus");
        c.k(appCompatTextView2);
        this.f71947a.f76431d.setText(str);
    }

    private final void g() {
        View view = this.f71947a.f76432e;
        Intrinsics.g(view, "vDownloadTips");
        c.k(view);
        AppCompatImageView appCompatImageView = this.f71947a.f76429b;
        Intrinsics.g(appCompatImageView, "ivDownloadFail");
        c.g(appCompatImageView);
        AppCompatTextView appCompatTextView = this.f71947a.f76431d;
        Intrinsics.g(appCompatTextView, "tvDownloadStatus");
        c.g(appCompatTextView);
    }

    private final void h() {
        LottieAnimationView lottieAnimationView = this.f71950d;
        if (lottieAnimationView != null) {
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.f71950d;
            if (lottieAnimationView2 != null) {
                c.g(lottieAnimationView2);
            }
            ImageView imageView = this.f71947a.f76430c;
            Intrinsics.g(imageView, "ivDownloadIcon");
            c.k(imageView);
        }
    }

    private final void setAnima(boolean z10) {
        this.f71948b = z10;
        if (z10) {
            c();
        } else {
            h();
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        LottieAnimationView lottieAnimationView;
        super.onAttachedToWindow();
        if (this.f71948b && (lottieAnimationView = this.f71950d) != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        LottieAnimationView lottieAnimationView;
        super.onDetachedFromWindow();
        if (this.f71948b && (lottieAnimationView = this.f71950d) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    public final void onDownloadStatusChange(int i11, int i12) {
        int i13 = i11;
        int i14 = i12;
        if (i13 == 0) {
            a.C0299a.f(a.f27369a, "DownloadStatus", "View onDownloadStatusChange, showDefault", false, 4, (Object) null);
            setAnima(false);
            d();
        } else if (i13 == 1) {
            a.C0299a.f(a.f27369a, "DownloadStatus", "View onDownloadStatusChange, showTips", false, 4, (Object) null);
            setAnima(false);
            g();
        } else if (i13 == 2) {
            a.C0299a.f(a.f27369a, "DownloadStatus", "View onDownloadStatusChange, showFail", false, 4, (Object) null);
            setAnima(false);
            e();
        } else if (i13 == 3) {
            a.C0299a.f(a.f27369a, "DownloadStatus", "View onDownloadStatusChange, showFail anima", false, 4, (Object) null);
            setAnima(true);
            e();
        } else if (i13 == 4) {
            a.C0299a.f(a.f27369a, "DownloadStatus", "View onDownloadStatusChange, showStatus", false, 4, (Object) null);
            setAnima(false);
            f(i14);
        } else if (i13 == 5) {
            a.C0299a.f(a.f27369a, "DownloadStatus", "View onDownloadStatusChange, showStatus anima", false, 4, (Object) null);
            setAnima(true);
            f(i14);
        }
    }

    public final void setDownloadIcon(int i11, boolean z10) {
        String str;
        int a11 = e.a(z10) + i11;
        if (a11 != this.f71951e) {
            this.f71951e = a11;
            this.f71947a.f76430c.setImageResource(i11);
            if (z10) {
                str = "download_icon_status_anima_home.json";
            } else if (x.f50116a.a()) {
                str = "download_icon_status_anima_home_fit_night.json";
            } else {
                str = "download_icon_status_anima_home_fit.json";
            }
            this.f71949c = str;
            LottieAnimationView lottieAnimationView = this.f71950d;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation(str);
            }
            if (this.f71948b) {
                c();
            } else {
                h();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadStatusIconView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadStatusIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
