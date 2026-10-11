package com.transsion.ad.bidding.interstitial;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.view.MemberTagView;
import com.transsion.ad.view.RoundedCornerLayout;
import ji.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0004H\u0017¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0003J\u0011\u0010*\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b*\u0010!J\u0011\u0010+\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b+\u0010!J\u0011\u0010,\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b,\u0010!R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/transsion/ad/bidding/interstitial/BiddingBuyOutInterstitialAutoFullScreenActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "<init>", "()V", "", "orientation", "", "c1", "(I)V", "M0", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "isLandscape", "b1", "(Z)V", "h0", "()I", "", "getLogTag", "()Ljava/lang/String;", "Landroid/view/View;", "u0", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "O0", "i", "H0", "z0", "e0", "p0", "q0", "Lji/f;", "r", "Lji/f;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingBuyOutInterstitialAutoFullScreenActivity extends AbsBiddingActivity {

    /* renamed from: r  reason: collision with root package name */
    private f f51321r;

    /* access modifiers changed from: private */
    public static final void Z0(BiddingBuyOutInterstitialAutoFullScreenActivity biddingBuyOutInterstitialAutoFullScreenActivity, View view) {
        biddingBuyOutInterstitialAutoFullScreenActivity.d0();
    }

    /* access modifiers changed from: private */
    public static final void a1(BiddingBuyOutInterstitialAutoFullScreenActivity biddingBuyOutInterstitialAutoFullScreenActivity, View view) {
        biddingBuyOutInterstitialAutoFullScreenActivity.V0();
    }

    private final void c1(int i11) {
        boolean z10;
        if (i11 == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        b1(z10);
    }

    public void H0(int i11) {
        AppCompatTextView appCompatTextView;
        f fVar = this.f51321r;
        if (fVar != null && (appCompatTextView = fVar.f62102i) != null) {
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(String.valueOf(i11));
        }
    }

    public void M0() {
        setRequestedOrientation(-1);
    }

    public void O0() {
        MemberTagView memberTagView;
        FrameLayout frameLayout;
        f fVar = this.f51321r;
        if (!(fVar == null || (frameLayout = fVar.f62097d) == null)) {
            frameLayout.setOnClickListener(new i(this));
        }
        f fVar2 = this.f51321r;
        if (fVar2 != null && (memberTagView = fVar2.f62104k) != null) {
            memberTagView.setOnClickListener(new j(this));
        }
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
        if (getResources().getConfiguration().orientation == 2) {
            immersionBar.hideBar(BarHide.FLAG_HIDE_STATUS_BAR);
        } else {
            immersionBar.hideBar(BarHide.FLAG_SHOW_BAR);
        }
    }

    public final void b1(boolean z10) {
        RoundedCornerLayout roundedCornerLayout;
        ConstraintLayout.b bVar;
        int i11;
        float f11;
        f fVar = this.f51321r;
        if (fVar != null && (roundedCornerLayout = fVar.f62096c) != null) {
            ViewGroup.LayoutParams layoutParams = roundedCornerLayout.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                int i12 = -1;
                if (z10) {
                    i11 = a0.a(426.0f);
                } else {
                    i11 = -1;
                }
                bVar.width = i11;
                if (z10) {
                    i12 = a0.a(240.0f);
                }
                bVar.height = i12;
                if (z10) {
                    f11 = 0.0f;
                } else {
                    f11 = 44.0f;
                }
                bVar.topMargin = a0.a(f11);
            }
        }
    }

    public View e0() {
        return findViewById(R$id.adIcon);
    }

    public String getLogTag() {
        return "ad_int";
    }

    public int h0() {
        return 4;
    }

    public FrameLayout o0() {
        f fVar = this.f51321r;
        if (fVar != null) {
            return fVar.f62096c;
        }
        return null;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        c1(configuration.orientation);
        ImmersionBar with = ImmersionBar.with((Activity) this);
        if (configuration.orientation == 2) {
            with.hideBar(BarHide.FLAG_HIDE_STATUS_BAR);
        } else {
            with.hideBar(BarHide.FLAG_SHOW_BAR);
        }
        with.init();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.dimAmount = 0.8f;
        window.setAttributes(attributes);
        c1(getResources().getConfiguration().orientation);
    }

    public View p0() {
        f fVar = this.f51321r;
        if (fVar != null) {
            return fVar.f62104k;
        }
        return null;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        f c11 = f.c(getLayoutInflater());
        this.f51321r = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public FrameLayout w0() {
        f fVar = this.f51321r;
        if (fVar != null) {
            return fVar.f62098e;
        }
        return null;
    }

    public void z0() {
        AppCompatTextView appCompatTextView;
        FrameLayout frameLayout;
        f fVar = this.f51321r;
        if (!(fVar == null || (frameLayout = fVar.f62097d) == null)) {
            frameLayout.setVisibility(0);
        }
        f fVar2 = this.f51321r;
        if (fVar2 != null && (appCompatTextView = fVar2.f62102i) != null) {
            appCompatTextView.setVisibility(8);
        }
    }
}
