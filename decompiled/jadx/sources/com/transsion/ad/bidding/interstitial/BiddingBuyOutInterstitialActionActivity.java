package com.transsion.ad.bidding.interstitial;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.view.RoundedCornerLayout;
import ji.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u0011\u0010 \u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b \u0010\u0011J\u0011\u0010!\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b!\u0010\u0011J\u0011\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0011J\u001f\u0010#\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\tJ-\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/transsion/ad/bidding/interstitial/BiddingBuyOutInterstitialActionActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "<init>", "()V", "", "width", "height", "", "a1", "(II)V", "h0", "()I", "", "getLogTag", "()Ljava/lang/String;", "Landroid/view/View;", "u0", "()Landroid/view/View;", "O0", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "j0", "i", "H0", "(I)V", "z0", "e0", "p0", "q0", "onVideoSizeChanged", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "B0", "(Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lji/c;", "r", "Lji/c;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class BiddingBuyOutInterstitialActionActivity extends AbsBiddingActivity {

    /* renamed from: r  reason: collision with root package name */
    private c f51320r;

    private final void a1(int i11, int i12) {
        RoundedCornerLayout roundedCornerLayout;
        c cVar = this.f51320r;
        if (cVar != null && (roundedCornerLayout = cVar.f62058c) != null) {
            roundedCornerLayout.post(new h(this, roundedCornerLayout, i12, i11));
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, RoundedCornerLayout roundedCornerLayout, int i11, int i12) {
        try {
            Result.Companion companion = Result.Companion;
            ViewGroup.LayoutParams layoutParams = roundedCornerLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (roundedCornerLayout.getWidth() * i11) / i12;
                roundedCornerLayout.setLayoutParams(layoutParams);
                Result.m1constructorimpl(Unit.f74408a);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, View view) {
        biddingBuyOutInterstitialActionActivity.d0();
    }

    /* access modifiers changed from: private */
    public static final void d1(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity) {
        AppCompatImageView appCompatImageView;
        c cVar = biddingBuyOutInterstitialActionActivity.f51320r;
        if (cVar != null && (appCompatImageView = cVar.f62057b) != null) {
            appCompatImageView.setVisibility(0);
        }
    }

    public void B0(AppCompatImageView appCompatImageView, Integer num, Integer num2) {
        super.B0(appCompatImageView, num, num2);
        if (num != null && num2 != null) {
            a1(num.intValue(), num2.intValue());
        }
    }

    public void O0() {
        LinearLayout b11;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        c cVar = this.f51320r;
        if (!(cVar == null || (appCompatImageView2 = cVar.f62057b) == null)) {
            appCompatImageView2.setOnClickListener(new f(this));
        }
        c cVar2 = this.f51320r;
        if (!(cVar2 == null || (appCompatImageView = cVar2.f62057b) == null)) {
            appCompatImageView.setVisibility(8);
        }
        c cVar3 = this.f51320r;
        if (cVar3 != null && (b11 = cVar3.getRoot()) != null) {
            b11.postDelayed(new g(this), ((long) k0()) * 1000);
        }
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
        super.W0(immersionBar);
        immersionBar.transparentStatusBar();
        immersionBar.transparentNavigationBar();
        immersionBar.navigationBarDarkIcon(true);
    }

    public View e0() {
        return null;
    }

    public String getLogTag() {
        return "ad_int";
    }

    public int h0() {
        return 4;
    }

    public int j0() {
        return 0;
    }

    public FrameLayout o0() {
        c cVar = this.f51320r;
        if (cVar != null) {
            return cVar.f62058c;
        }
        return null;
    }

    public void onVideoSizeChanged(int i11, int i12) {
        super.onVideoSizeChanged(i11, i12);
        a1(i11, i12);
    }

    public View p0() {
        return null;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        c c11 = c.c(getLayoutInflater());
        this.f51320r = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public FrameLayout w0() {
        return null;
    }

    public void z0() {
    }

    public void H0(int i11) {
    }
}
