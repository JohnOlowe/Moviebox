package com.transsion.ad.bidding.video;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.view.MemberTagView;
import ji.h;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;
import ti.g;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0012J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0012J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/transsion/ad/bidding/video/BiddingBuyOutBuyOutVideoActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "<init>", "()V", "", "f1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "h0", "()I", "", "getLogTag", "()Ljava/lang/String;", "Landroid/view/View;", "u0", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "O0", "i", "H0", "(I)V", "z0", "k1", "e0", "p0", "q0", "", "r", "Z", "isCanClickClose", "Lji/h;", "s", "Lji/h;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingBuyOutBuyOutVideoActivity extends AbsBiddingActivity {

    /* renamed from: r  reason: collision with root package name */
    private boolean f51399r;

    /* renamed from: s  reason: collision with root package name */
    private h f51400s;

    /* access modifiers changed from: private */
    public static final void e1(ConstraintLayout constraintLayout, BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), ImmersionBar.getStatusBarHeight((Activity) biddingBuyOutBuyOutVideoActivity), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
    }

    private final void f1() {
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
            h hVar = this.f51400s;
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
            h hVar2 = this.f51400s;
            if (!(hVar2 == null || (appCompatTextView6 = hVar2.f62137s) == null)) {
                AdMaterialList f02 = f0();
                if (f02 != null) {
                    str8 = f02.getTitle();
                } else {
                    str8 = null;
                }
                appCompatTextView6.setText(str8);
            }
            h hVar3 = this.f51400s;
            if (!(hVar3 == null || (appCompatTextView5 = hVar3.f62136r) == null)) {
                AdMaterialList f03 = f0();
                if (f03 != null) {
                    str7 = f03.getDesc();
                } else {
                    str7 = null;
                }
                appCompatTextView5.setText(str7);
            }
            h hVar4 = this.f51400s;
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
            h hVar5 = this.f51400s;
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
            h hVar6 = this.f51400s;
            if (!(hVar6 == null || (appCompatTextView3 = hVar6.f62132n) == null)) {
                AdMaterialList f05 = f0();
                if (f05 != null) {
                    str2 = f05.getTitle();
                } else {
                    str2 = null;
                }
                appCompatTextView3.setText(str2);
            }
            h hVar7 = this.f51400s;
            if (!(hVar7 == null || (appCompatTextView2 = hVar7.f62131m) == null)) {
                AdMaterialList f06 = f0();
                if (f06 != null) {
                    str = f06.getDesc();
                } else {
                    str = null;
                }
                appCompatTextView2.setText(str);
            }
            h hVar8 = this.f51400s;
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
    public static final Unit g1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutBuyOutVideoActivity.W();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void h1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        if (!biddingBuyOutBuyOutVideoActivity.f51399r) {
            b.a.c(biddingBuyOutBuyOutVideoActivity, 3, "showAdInformation() --> setOnClickListener() --> 只有在最后10秒的时候才能点击", (String) null, false, 4, (Object) null);
        } else {
            biddingBuyOutBuyOutVideoActivity.k1();
        }
    }

    /* access modifiers changed from: private */
    public static final void i1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        biddingBuyOutBuyOutVideoActivity.d0();
    }

    /* access modifiers changed from: private */
    public static final void j1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        biddingBuyOutBuyOutVideoActivity.V0();
    }

    /* access modifiers changed from: private */
    public static final Unit l1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        biddingBuyOutBuyOutVideoActivity.d0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        biddingBuyOutBuyOutVideoActivity.N0(false);
        return Unit.f74408a;
    }

    public void H0(int i11) {
        LinearLayout linearLayout;
        AppCompatTextView appCompatTextView;
        h hVar;
        LinearLayout linearLayout2;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        if (i11 <= 10) {
            this.f51399r = true;
            h hVar2 = this.f51400s;
            if (!(hVar2 == null || (appCompatImageView2 = hVar2.f62127i) == null)) {
                appCompatImageView2.setImageResource(R$mipmap.ad_video_01);
            }
        } else {
            h hVar3 = this.f51400s;
            if (!(hVar3 == null || (appCompatImageView = hVar3.f62127i) == null)) {
                appCompatImageView.setImageResource(R$mipmap.ad_video_03);
            }
        }
        if (!(i11 != j0() || (hVar = this.f51400s) == null || (linearLayout2 = hVar.f62128j) == null)) {
            linearLayout2.setVisibility(0);
        }
        String str = i11 + "s";
        h hVar4 = this.f51400s;
        if (!(hVar4 == null || (appCompatTextView = hVar4.f62135q) == null)) {
            appCompatTextView.setText(str);
        }
        if (i11 == 0) {
            h hVar5 = this.f51400s;
            if (!(hVar5 == null || (linearLayout = hVar5.f62128j) == null)) {
                linearLayout.setVisibility(8);
            }
            Z();
        }
    }

    public void O0() {
        MemberTagView memberTagView;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        f1();
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R$id.clAdEndLayout);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new g(0, new a(this), 1, (DefaultConstructorMarker) null));
        }
        h hVar = this.f51400s;
        if (!(hVar == null || (appCompatImageView2 = hVar.f62127i) == null)) {
            appCompatImageView2.setOnClickListener(new b(this));
        }
        h hVar2 = this.f51400s;
        if (!(hVar2 == null || (appCompatImageView = hVar2.f62126h) == null)) {
            appCompatImageView.setOnClickListener(new c(this));
        }
        h hVar3 = this.f51400s;
        if (hVar3 != null && (memberTagView = hVar3.f62139u) != null) {
            memberTagView.setOnClickListener(new d(this));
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

    public void k1() {
        if (!this.f51399r) {
            b.a.c(this, 3, "showCloseAdDialog() --> 只有在最后10秒的时候才能展示", (String) null, false, 4, (Object) null);
            return;
        }
        N0(true);
        new BiddingCloseAdDialog().b0(new f(this), new g(this)).c0(this, "CloseAdDialog");
    }

    public FrameLayout o0() {
        h hVar = this.f51400s;
        if (hVar != null) {
            return hVar.f62124f;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        ConstraintLayout constraintLayout;
        super.onCreate(bundle);
        h hVar = this.f51400s;
        if (hVar != null && (constraintLayout = hVar.f62123e) != null) {
            constraintLayout.post(new e(constraintLayout, this));
        }
    }

    public View p0() {
        h hVar = this.f51400s;
        if (hVar != null) {
            return hVar.f62139u;
        }
        return null;
    }

    public View q0() {
        h hVar = this.f51400s;
        if (hVar != null) {
            return hVar.f62140v;
        }
        return null;
    }

    public View u0() {
        h c11 = h.c(getLayoutInflater());
        this.f51400s = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public FrameLayout w0() {
        h hVar = this.f51400s;
        if (hVar != null) {
            return hVar.f62125g;
        }
        return null;
    }

    public void z0() {
        ConstraintLayout constraintLayout;
        h hVar = this.f51400s;
        if (hVar != null && (constraintLayout = hVar.f62121c) != null) {
            constraintLayout.setVisibility(0);
        }
    }
}
