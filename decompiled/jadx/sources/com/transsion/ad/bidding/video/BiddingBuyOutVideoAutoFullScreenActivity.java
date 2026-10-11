package com.transsion.ad.bidding.video;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import ji.h;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;
import ti.g;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0004H\u0017¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0003J\u0011\u0010,\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b,\u0010\"J\u0011\u0010-\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b-\u0010\"J\u0011\u0010.\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b.\u0010\"R\u0016\u00101\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/transsion/ad/bidding/video/BiddingBuyOutVideoAutoFullScreenActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "<init>", "()V", "", "orientation", "", "m1", "(I)V", "d1", "M0", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "isLandscape", "l1", "(Z)V", "h0", "()I", "", "getLogTag", "()Ljava/lang/String;", "Landroid/view/View;", "u0", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "O0", "i", "H0", "z0", "i1", "e0", "p0", "q0", "r", "Z", "isCanClickClose", "Lji/h;", "s", "Lji/h;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingBuyOutVideoAutoFullScreenActivity extends AbsBiddingActivity {

    /* renamed from: r  reason: collision with root package name */
    private boolean f51401r;

    /* renamed from: s  reason: collision with root package name */
    private h f51402s;

    private final void d1() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        String str;
        AppCompatTextView appCompatTextView3;
        String str2;
        ShapeableImageView shapeableImageView;
        String str3;
        String str4;
        String str5;
        AppCompatTextView appCompatTextView4;
        String str6;
        AppCompatTextView appCompatTextView5;
        String str7;
        AppCompatTextView appCompatTextView6;
        String str8;
        ShapeableImageView shapeableImageView2;
        String str9;
        String str10;
        String str11;
        String str12 = null;
        try {
            Result.Companion companion = Result.Companion;
            h hVar = this.f51402s;
            if (!(hVar == null || (shapeableImageView2 = hVar.f62133o) == null)) {
                AdPlans g02 = g0();
                if (g02 != null) {
                    str9 = g02.getAdvertiserAvatarPath();
                } else {
                    str9 = null;
                }
                if (TextUtils.isEmpty(str9)) {
                    RequestManager with = Glide.with((FragmentActivity) this);
                    AdPlans g03 = g0();
                    if (g03 != null) {
                        str11 = g03.getAdvertiserAvatar();
                    } else {
                        str11 = null;
                    }
                    with.load(str11).into((ImageView) shapeableImageView2);
                } else {
                    RequestManager with2 = Glide.with((FragmentActivity) this);
                    AdPlans g04 = g0();
                    if (g04 != null) {
                        str10 = g04.getAdvertiserAvatarPath();
                    } else {
                        str10 = null;
                    }
                    with2.load(str10).into((ImageView) shapeableImageView2);
                }
            }
            h hVar2 = this.f51402s;
            if (!(hVar2 == null || (appCompatTextView6 = hVar2.f62137s) == null)) {
                AdMaterialList f02 = f0();
                if (f02 != null) {
                    str8 = f02.getTitle();
                } else {
                    str8 = null;
                }
                appCompatTextView6.setText(str8);
            }
            h hVar3 = this.f51402s;
            if (!(hVar3 == null || (appCompatTextView5 = hVar3.f62136r) == null)) {
                AdMaterialList f03 = f0();
                if (f03 != null) {
                    str7 = f03.getDesc();
                } else {
                    str7 = null;
                }
                appCompatTextView5.setText(str7);
            }
            h hVar4 = this.f51402s;
            if (!(hVar4 == null || (appCompatTextView4 = hVar4.f62134p) == null)) {
                AdMaterialList f04 = f0();
                if (f04 != null) {
                    str6 = f04.getButtonText();
                } else {
                    str6 = null;
                }
                appCompatTextView4.setText(str6);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        try {
            h hVar5 = this.f51402s;
            if (!(hVar5 == null || (shapeableImageView = hVar5.f62129k) == null)) {
                AdPlans g05 = g0();
                if (g05 != null) {
                    str3 = g05.getAdvertiserAvatarPath();
                } else {
                    str3 = null;
                }
                if (TextUtils.isEmpty(str3)) {
                    RequestManager with3 = Glide.with((FragmentActivity) this);
                    AdPlans g06 = g0();
                    if (g06 != null) {
                        str5 = g06.getAdvertiserAvatar();
                    } else {
                        str5 = null;
                    }
                    with3.load(str5).into((ImageView) shapeableImageView);
                } else {
                    RequestManager with4 = Glide.with((FragmentActivity) this);
                    AdPlans g07 = g0();
                    if (g07 != null) {
                        str4 = g07.getAdvertiserAvatarPath();
                    } else {
                        str4 = null;
                    }
                    with4.load(str4).into((ImageView) shapeableImageView);
                }
            }
            h hVar6 = this.f51402s;
            if (!(hVar6 == null || (appCompatTextView3 = hVar6.f62132n) == null)) {
                AdMaterialList f05 = f0();
                if (f05 != null) {
                    str2 = f05.getTitle();
                } else {
                    str2 = null;
                }
                appCompatTextView3.setText(str2);
            }
            h hVar7 = this.f51402s;
            if (!(hVar7 == null || (appCompatTextView2 = hVar7.f62131m) == null)) {
                AdMaterialList f06 = f0();
                if (f06 != null) {
                    str = f06.getDesc();
                } else {
                    str = null;
                }
                appCompatTextView2.setText(str);
            }
            h hVar8 = this.f51402s;
            if (!(hVar8 == null || (appCompatTextView = hVar8.f62130l) == null)) {
                AdMaterialList f07 = f0();
                if (f07 != null) {
                    str12 = f07.getButtonText();
                }
                appCompatTextView.setText(str12);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th3));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutVideoAutoFullScreenActivity.W();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        biddingBuyOutVideoAutoFullScreenActivity.V0();
    }

    /* access modifiers changed from: private */
    public static final void g1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        if (!biddingBuyOutVideoAutoFullScreenActivity.f51401r) {
            b.a.c(biddingBuyOutVideoAutoFullScreenActivity, 3, "showAdInformation() --> setOnClickListener() --> 只有在最后10秒的时候才能点击", (String) null, false, 4, (Object) null);
        } else {
            biddingBuyOutVideoAutoFullScreenActivity.i1();
        }
    }

    /* access modifiers changed from: private */
    public static final void h1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        biddingBuyOutVideoAutoFullScreenActivity.d0();
    }

    /* access modifiers changed from: private */
    public static final Unit j1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity) {
        biddingBuyOutVideoAutoFullScreenActivity.N0(false);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity) {
        biddingBuyOutVideoAutoFullScreenActivity.d0();
        return Unit.f74408a;
    }

    private final void m1(int i11) {
        boolean z10;
        if (i11 == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        l1(z10);
    }

    public void H0(int i11) {
        LinearLayout linearLayout;
        AppCompatTextView appCompatTextView;
        h hVar;
        LinearLayout linearLayout2;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        if (i11 <= 10) {
            this.f51401r = true;
            h hVar2 = this.f51402s;
            if (!(hVar2 == null || (appCompatImageView2 = hVar2.f62127i) == null)) {
                appCompatImageView2.setImageResource(R$mipmap.ad_video_01);
            }
        } else {
            h hVar3 = this.f51402s;
            if (!(hVar3 == null || (appCompatImageView = hVar3.f62127i) == null)) {
                appCompatImageView.setImageResource(R$mipmap.ad_video_03);
            }
        }
        if (!(i11 != j0() || (hVar = this.f51402s) == null || (linearLayout2 = hVar.f62128j) == null)) {
            linearLayout2.setVisibility(0);
        }
        String str = i11 + "s ";
        h hVar4 = this.f51402s;
        if (!(hVar4 == null || (appCompatTextView = hVar4.f62135q) == null)) {
            appCompatTextView.setText(str);
        }
        if (i11 == 0) {
            h hVar5 = this.f51402s;
            if (!(hVar5 == null || (linearLayout = hVar5.f62128j) == null)) {
                linearLayout.setVisibility(8);
            }
            Z();
        }
    }

    public void M0() {
        setRequestedOrientation(-1);
    }

    public void O0() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        LinearLayout linearLayout;
        d1();
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R$id.clAdEndLayout);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new g(0, new h(this), 1, (DefaultConstructorMarker) null));
        }
        h hVar = this.f51402s;
        if (!(hVar == null || (linearLayout = hVar.f62128j) == null)) {
            linearLayout.setOnClickListener(new i(this));
        }
        h hVar2 = this.f51402s;
        if (!(hVar2 == null || (appCompatImageView2 = hVar2.f62127i) == null)) {
            appCompatImageView2.setOnClickListener(new j(this));
        }
        h hVar3 = this.f51402s;
        if (hVar3 != null && (appCompatImageView = hVar3.f62126h) != null) {
            appCompatImageView.setOnClickListener(new k(this));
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

    public View e0() {
        return findViewById(R$id.adIcon);
    }

    public String getLogTag() {
        return "ad_v";
    }

    public int h0() {
        return 3;
    }

    public void i1() {
        if (!this.f51401r) {
            b.a.c(this, 3, "showCloseAdDialog() --> 只有在最后10秒的时候才能展示", (String) null, false, 4, (Object) null);
            return;
        }
        N0(true);
        new BiddingCloseAdDialog().b0(new l(this), new m(this)).c0(this, "CloseAdDialog");
    }

    public final void l1(boolean z10) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        int i11;
        ConstraintLayout constraintLayout;
        float f11;
        LinearLayoutCompat linearLayoutCompat;
        float f12;
        h hVar = this.f51402s;
        if (!(hVar == null || (linearLayoutCompat = hVar.f62138t) == null)) {
            ViewGroup.LayoutParams layoutParams = linearLayoutCompat.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            if (z10) {
                f12 = 12.0f;
            } else {
                f12 = 44.0f;
            }
            bVar.topMargin = a0.a(f12);
        }
        h hVar2 = this.f51402s;
        if (!(hVar2 == null || (constraintLayout = hVar2.f62122d) == null)) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (z10) {
                f11 = 360.0f;
            } else {
                f11 = 336.0f;
            }
            layoutParams2.width = a0.a(f11);
        }
        h hVar3 = this.f51402s;
        int i12 = 2;
        if (!(hVar3 == null || (appCompatTextView2 = hVar3.f62132n) == null)) {
            if (z10) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            appCompatTextView2.setMaxLines(i11);
        }
        h hVar4 = this.f51402s;
        if (hVar4 != null && (appCompatTextView = hVar4.f62131m) != null) {
            if (!z10) {
                i12 = 3;
            }
            appCompatTextView.setMaxLines(i12);
        }
    }

    public FrameLayout o0() {
        h hVar = this.f51402s;
        if (hVar != null) {
            return hVar.f62124f;
        }
        return null;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        m1(configuration.orientation);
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
        m1(getResources().getConfiguration().orientation);
    }

    public View p0() {
        h hVar = this.f51402s;
        if (hVar != null) {
            return hVar.f62139u;
        }
        return null;
    }

    public View q0() {
        h hVar = this.f51402s;
        if (hVar != null) {
            return hVar.f62140v;
        }
        return null;
    }

    public View u0() {
        h c11 = h.c(getLayoutInflater());
        this.f51402s = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public FrameLayout w0() {
        h hVar = this.f51402s;
        if (hVar != null) {
            return hVar.f62125g;
        }
        return null;
    }

    public void z0() {
        ConstraintLayout constraintLayout;
        h hVar = this.f51402s;
        if (hVar != null && (constraintLayout = hVar.f62121c) != null) {
            constraintLayout.setVisibility(0);
        }
    }
}
