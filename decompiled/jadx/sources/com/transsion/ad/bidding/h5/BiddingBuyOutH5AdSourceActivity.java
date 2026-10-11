package com.transsion.ad.bidding.h5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$string;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.view.AdCountdownView;
import com.transsion.ad.view.MemberTagView;
import com.transsion.ad.web.AdWebFragment;
import com.transsion.ad.web.d;
import com.transsion.web.api.WebConstants;
import fi.a;
import fi.c;
import ji.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ti.i;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\rJ\u0017\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0010H\u0014¢\u0006\u0004\b&\u0010\u0004R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsion/ad/bidding/h5/BiddingBuyOutH5AdSourceActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "Lcom/transsion/ad/web/d;", "<init>", "()V", "", "h0", "()I", "", "getLogTag", "()Ljava/lang/String;", "Landroid/view/View;", "u0", "()Landroid/view/View;", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "O0", "w0", "i", "H0", "(I)V", "z0", "e0", "p0", "q0", "", "isVisible", "onVisibilityChanged", "(Z)V", "f", "n", "h", "onDestroy", "Lji/b;", "r", "Lji/b;", "binding", "Lcom/transsion/ad/web/AdWebFragment;", "s", "Lcom/transsion/ad/web/AdWebFragment;", "adWebFragment", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class BiddingBuyOutH5AdSourceActivity extends AbsBiddingActivity implements d {

    /* renamed from: r  reason: collision with root package name */
    private b f51284r;

    /* renamed from: s  reason: collision with root package name */
    private AdWebFragment f51285s;

    /* access modifiers changed from: private */
    public static final void a1(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity, View view) {
        biddingBuyOutH5AdSourceActivity.d0();
    }

    /* access modifiers changed from: private */
    public static final void b1(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity) {
        biddingBuyOutH5AdSourceActivity.J0();
    }

    /* access modifiers changed from: private */
    public static final void c1(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity, View view) {
        biddingBuyOutH5AdSourceActivity.V0();
    }

    public void H0(int i11) {
        AdCountdownView adCountdownView;
        AdCountdownView adCountdownView2;
        b bVar = this.f51284r;
        if (!(bVar == null || (adCountdownView2 = bVar.f62052f) == null)) {
            adCountdownView2.setVisibility(0);
        }
        b bVar2 = this.f51284r;
        if (!(bVar2 == null || (adCountdownView = bVar2.f62052f) == null)) {
            adCountdownView.onRefresh(i11);
        }
        J0();
    }

    public void O0() {
        AdPlans adPlans;
        String str;
        MemberTagView memberTagView;
        LinearLayout linearLayout;
        b bVar = this.f51284r;
        if (!(bVar == null || (linearLayout = bVar.f62051e) == null)) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin += ImmersionBar.getStatusBarHeight((Activity) this);
                linearLayout.setLayoutParams(layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        }
        this.f51285s = new AdWebFragment();
        Bundle bundle = new Bundle();
        AdPlanUtil adPlanUtil = AdPlanUtil.f51525a;
        BiddingIntermediateMaterialBean n02 = n0();
        String str2 = null;
        if (n02 != null) {
            adPlans = n02.getPlans();
        } else {
            adPlans = null;
        }
        AdMaterialList a11 = adPlanUtil.a(adPlans);
        if (a11 != null) {
            str = a11.getH5Link();
        } else {
            str = null;
        }
        bundle.putString("url", str);
        bundle.putBoolean(WebConstants.FIELD_TOOL_BAR_HIDDEN, true);
        bundle.putBoolean(WebConstants.FIELD_STATUS_BAR_HIDDEN, true);
        bundle.putBoolean("isAd", true);
        Intent intent = getIntent();
        if (intent != null) {
            str2 = intent.getStringExtra("web_activity_extra_log_tag_key");
        }
        bundle.putString("web_activity_extra_log_tag_key", str2);
        AdWebFragment adWebFragment = this.f51285s;
        if (adWebFragment != null) {
            adWebFragment.setArguments(bundle);
        }
        AdWebFragment adWebFragment2 = this.f51285s;
        if (adWebFragment2 != null) {
            i iVar = i.f63661a;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            i.b(iVar, supportFragmentManager, R$id.flAdContainer, adWebFragment2, false, (String) null, 24, (Object) null);
        }
        b bVar2 = this.f51284r;
        if (!(bVar2 == null || (memberTagView = bVar2.f62053g) == null)) {
            memberTagView.setOnClickListener(new a(this));
        }
        I0();
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
        super.W0(immersionBar);
        immersionBar.transparentStatusBar();
        immersionBar.transparentNavigationBar();
        immersionBar.navigationBarDarkIcon(true);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
    }

    public View e0() {
        b bVar = this.f51284r;
        if (bVar != null) {
            return bVar.f62048b;
        }
        return null;
    }

    public void f() {
        oi.a.c(oi.a.f62864a, "H5 onPageAdShown", 0, false, 6, (Object) null);
        runOnUiThread(new fi.b(this));
    }

    public String getLogTag() {
        return "ad_int";
    }

    public void h() {
        oi.a.c(oi.a.f62864a, "H5 onPageAdClick", 0, false, 6, (Object) null);
        W();
    }

    public int h0() {
        return 4;
    }

    public void n() {
        oi.a.c(oi.a.f62864a, "H5 onPageAdError", 0, false, 6, (Object) null);
        try {
            C0(getResources().getString(R$string.ad_load_err_skip));
        } catch (Exception unused) {
            oi.a.c(oi.a.f62864a, "onPageAdError callback failed", 0, false, 6, (Object) null);
        }
    }

    public FrameLayout o0() {
        b bVar = this.f51284r;
        if (bVar != null) {
            return bVar.f62050d;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        try {
            AdWebFragment adWebFragment = this.f51285s;
            if (adWebFragment != null) {
                adWebFragment.onDestroy();
            }
        } catch (Exception unused) {
        }
    }

    public View p0() {
        b bVar = this.f51284r;
        if (bVar != null) {
            return bVar.f62053g;
        }
        return null;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        b c11 = b.c(getLayoutInflater());
        this.f51284r = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public FrameLayout w0() {
        return null;
    }

    public void z0() {
        AdCountdownView adCountdownView;
        AdCountdownView adCountdownView2;
        b bVar = this.f51284r;
        if (!(bVar == null || (adCountdownView2 = bVar.f62052f) == null)) {
            adCountdownView2.onCountdown();
        }
        b bVar2 = this.f51284r;
        if (bVar2 != null && (adCountdownView = bVar2.f62052f) != null) {
            adCountdownView.setSkipListener(new c(this));
        }
    }

    public void onVisibilityChanged(boolean z10) {
    }
}
