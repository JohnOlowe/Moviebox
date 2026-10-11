/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.content.Context;
import android.graphics.Color;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.AdModule;
import com.transsion.memberapi.LotteryDisableModule;
import com.transsion.memberapi.LotteryModule;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberModule;
import com.transsion.memberapi.OrModule;
import com.transsion.memberapi.PayModule;
import com.transsion.memberapi.ThreeInOnePopup;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.member.ResolutionAdView;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment$a;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment$b;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment$typeMember$1$1$2$1;
import com.transsion.player.longvideo.member.m;
import com.transsion.player.longvideo.member.n;
import com.transsion.player.longvideo.member.o;
import com.transsion.player.longvideo.member.p;
import ej.f;
import ej.f$a;
import ej.f$b;
import go.b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import ui.c;

public final class ResolutionUnlockFragment
extends BaseFragment {
    public static final ResolutionUnlockFragment$a d;
    private String a;
    private MemberCheckResult b;
    private b c;

    static {
        ResolutionUnlockFragment$a resolutionUnlockFragment$a;
        d = resolutionUnlockFragment$a = new ResolutionUnlockFragment$a(null);
    }

    public static /* synthetic */ void a0(ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        ResolutionUnlockFragment.i0(resolutionUnlockFragment, view);
    }

    public static /* synthetic */ void b0(ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        ResolutionUnlockFragment.q0(resolutionUnlockFragment, view);
    }

    public static /* synthetic */ void c0(PayModule payModule, ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        ResolutionUnlockFragment.s0(payModule, resolutionUnlockFragment, view);
    }

    public static /* synthetic */ Unit d0(ResolutionAdView resolutionAdView, MemberCheckResult memberCheckResult, ResolutionUnlockFragment resolutionUnlockFragment, boolean bl) {
        return ResolutionUnlockFragment.m0(resolutionAdView, memberCheckResult, resolutionUnlockFragment, bl);
    }

    private final void dismiss() {
        FragmentManager fragmentManager = this.getParentFragmentManager();
        Bundle bundle = new Bundle();
        fragmentManager.F1("resolution_unlock_dismiss", bundle);
        this.j0();
    }

    public static final /* synthetic */ String e0(ResolutionUnlockFragment resolutionUnlockFragment) {
        return resolutionUnlockFragment.getClassTag();
    }

    public static final /* synthetic */ void f0(ResolutionUnlockFragment resolutionUnlockFragment) {
        resolutionUnlockFragment.h0();
    }

    private final String getClassTag() {
        String string2 = ResolutionUnlockFragment.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void h0() {
        Bundle bundle = new Bundle();
        Object object = this.c;
        object = object != null ? ((b)object).d() : null;
        bundle.putString("config_content", (String)object);
        this.getParentFragmentManager().F1("resolution_unlock_success", bundle);
        this.dismiss();
    }

    private static final void i0(ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        resolutionUnlockFragment.dismiss();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void j0() {
        Throwable throwable2;
        block3: {
            Object object;
            block2: {
                try {
                    object = Result.Companion;
                    boolean bl = this.isAdded();
                    if (!bl) break block2;
                    object = this.getParentFragmentManager();
                    object = ((FragmentManager)object).p();
                    object = ((w)object).r(this);
                    ((w)object).j();
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    /*
     * Unable to fully structure code
     */
    private final void k0(MemberCheckResult var1_1) {
        if (var1_1 != null && (var2_2 = var1_1.getThreeInOnePopup()) != null && (var2_2 = var2_2.getModuleOrder()) != null) {
            var2_2 = ((Iterable)var2_2).iterator();
            block9: while (var3_3 = var2_2.hasNext()) {
                var4_4 = (String)var2_2.next();
                var5_5 = var4_4.hashCode();
                switch (var5_5) {
                    default: {
                        continue block9;
                    }
                    case 1733088935: {
                        var6_6 = "THREE_IN_ONE_MODULE_TYPE_OR";
lbl11:
                        // 2 sources

                        while (true) {
                            var4_4.equals(var6_6);
                            continue block9;
                            break;
                        }
                    }
                    case 1733088487: {
                        var6_6 = "THREE_IN_ONE_MODULE_TYPE_AD";
                        var3_3 = var4_4.equals(var6_6);
                        if (!var3_3) continue block9;
                        this.l0(var1_1);
                        continue block9;
                    }
                    case -214437659: {
                        var6_6 = "THREE_IN_ONE_MODULE_TYPE_LOTTERY";
                        var3_3 = var4_4.equals(var6_6);
                        if (!var3_3) continue block9;
                        this.n0(var1_1);
                        continue block9;
                    }
                    case -1141281069: {
                        var6_6 = "THREE_IN_ONE_MODULE_TYPE_UNSPECIFIED";
                        ** continue;
                    }
                    case -1334275730: {
                        var6_6 = "THREE_IN_ONE_MODULE_TYPE_LOTTERY_DISABLE";
                        var3_3 = var4_4.equals(var6_6);
                        if (!var3_3) continue block9;
                        this.o0(var1_1);
                        continue block9;
                    }
                    case -1373222562: {
                        var6_6 = "THREE_IN_ONE_MODULE_TYPE_MEMBER";
                        var3_3 = var4_4.equals(var6_6);
                        if (!var3_3) continue block9;
                        this.p0(var1_1);
                        continue block9;
                    }
                    case -2108817340: 
                }
                var6_6 = "THREE_IN_ONE_MODULE_TYPE_PAY";
                var3_3 = var4_4.equals(var6_6);
                if (!var3_3) continue;
                this.r0(var1_1);
            }
        }
    }

    private final void l0(MemberCheckResult memberCheckResult) {
        Object object;
        Object object2;
        boolean bl;
        Parcelable parcelable;
        if (memberCheckResult != null && (parcelable = memberCheckResult.getThreeInOnePopup()) != null && (parcelable = ((ThreeInOnePopup)parcelable).getAdModule()) != null && !(bl = Intrinsics.c(object2 = ((AdModule)parcelable).getEnable(), object = Boolean.FALSE))) {
            object2 = ok.c.a;
            object = this.getClassTag();
            String string2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> typeAd() --> genre = ");
            stringBuilder.append(string2);
            object = stringBuilder.toString();
            ((ok.c)object2).a((String)object);
            object2 = (ho.b)this.getMViewBinding();
            if (object2 != null && (object2 = ((ho.b)object2).b) != null) {
                object = new ResolutionUnlockFragment$b(this);
                ((ResolutionAdView)object2).setListener((ok.b)object);
                object = this.a;
                ((ResolutionAdView)object2).setGenre((String)object);
                object = new m((ResolutionAdView)object2, memberCheckResult, this);
                ((ResolutionAdView)object2).setAdCallback((Function1)object);
                ((ResolutionAdView)object2).setAdModule((AdModule)parcelable);
                ((ResolutionAdView)object2).loadAd();
            }
        }
    }

    private static final Unit m0(ResolutionAdView object, MemberCheckResult object2, ResolutionUnlockFragment object3, boolean bl) {
        if (bl) {
            boolean bl2;
            bl = false;
            ((View)object).setVisibility(0);
            object = ((MemberCheckResult)object2).getThreeInOnePopup();
            if (object != null && (object = ((ThreeInOnePopup)object).getOrModule()) != null && !(bl2 = Intrinsics.c(object = ((OrModule)object).getEnable(), object2 = Boolean.FALSE)) && (object = (ho.b)((BaseFragment)object3).getMViewBinding()) != null && (object = ((ho.b)object).h) != null) {
                ((View)object).setVisibility(0);
            }
        } else {
            object = ok.c.a;
            object2 = ((ResolutionUnlockFragment)object3).getClassTag();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> typeAd() --> \u5e7f\u544a\u52a0\u8f7d\u5931\u8d25");
            object2 = ((StringBuilder)object3).toString();
            ((ok.c)object).a((String)object2);
        }
        return Unit.a;
    }

    private final void n0(MemberCheckResult object) {
        Object object2;
        Object object3;
        boolean bl;
        if (object != null && (object = ((MemberCheckResult)object).getThreeInOnePopup()) != null && (object = ((ThreeInOnePopup)object).getLotteryModule()) != null && !(bl = Intrinsics.c(object3 = ((LotteryModule)object).getEnable(), object2 = Boolean.FALSE))) {
            object3 = ok.c.a;
            object2 = this.getClassTag();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" --> typeLottery() --> \u5f00\u59cb\u6e32\u67d3");
            object2 = ((StringBuilder)object4).toString();
            ((ok.c)object3).a((String)object2);
            object3 = (ho.b)this.getMViewBinding();
            if (object3 != null && (object3 = ((ho.b)object3).i) != null) {
                object2 = null;
                ((View)object3).setVisibility(0);
                object3 = (ho.b)this.getMViewBinding();
                if (object3 != null && (object3 = ((ho.b)object3).o) != null) {
                    Object object5;
                    ((View)object3).setVisibility(0);
                    object4 = ui.c.a;
                    Object object6 = ((LotteryModule)object).getFirstTitle();
                    Object object7 = "";
                    if (object6 == null || (object6 = ((ThreeInOnePopupTitle)object6).getText()) == null) {
                        object6 = object7;
                    }
                    if ((object5 = ((LotteryModule)object).getFirstTitle()) != null && (object5 = ((ThreeInOnePopupTitle)object5).getHighlightText()) != null) {
                        object7 = object5;
                    }
                    object5 = "#59D440";
                    int n8 = Color.parseColor((String)object5);
                    object4 = ((c)object4).a((String)object6, (String)object7, n8);
                    ((TextView)object3).setText((CharSequence)object4);
                }
                if ((object3 = (ho.b)this.getMViewBinding()) != null && (object3 = ((ho.b)object3).p) != null) {
                    ((View)object3).setVisibility(0);
                    object = ((LotteryModule)object).getSecondTitle();
                    object = object != null ? ((ThreeInOnePopupTitle)object).getText() : null;
                    ((TextView)object3).setText((CharSequence)object);
                }
            }
        }
    }

    private final void o0(MemberCheckResult object) {
        Object object2;
        Object object3;
        boolean bl;
        if (object != null && (object = ((MemberCheckResult)object).getThreeInOnePopup()) != null && (object = ((ThreeInOnePopup)object).getLotteryDisableModule()) != null && !(bl = Intrinsics.c(object3 = ((LotteryDisableModule)object).getEnable(), object2 = Boolean.FALSE))) {
            object3 = ok.c.a;
            object2 = this.getClassTag();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" --> typeLotteryDisable() --> \u5f00\u59cb\u6e32\u67d3");
            object2 = ((StringBuilder)object4).toString();
            ((ok.c)object3).a((String)object2);
            object3 = (ho.b)this.getMViewBinding();
            if (object3 != null && (object3 = ((ho.b)object3).j) != null) {
                Object object5;
                Object object6;
                object2 = null;
                ((View)object3).setVisibility(0);
                object3 = (ho.b)this.getMViewBinding();
                if (object3 != null && (object3 = ((ho.b)object3).g) != null) {
                    ((View)object3).setVisibility(0);
                    object4 = f.a;
                    object6 = ((View)object3).getContext();
                    object5 = "getContext(...)";
                    Intrinsics.g(object6, (String)object5);
                    object4 = ((f$a)object4).m((Context)object6);
                    object6 = ((LotteryDisableModule)object).getBannerUrl();
                    object4 = ((f$b)object4).g((String)object6);
                    ((f$b)object4).d((ImageView)object3);
                }
                if ((object3 = (ho.b)this.getMViewBinding()) != null && (object3 = ((ho.b)object3).q) != null) {
                    Object object7;
                    ((View)object3).setVisibility(0);
                    object4 = ui.c.a;
                    object6 = ((LotteryDisableModule)object).getFirstTitle();
                    object5 = "";
                    if (object6 == null || (object6 = ((ThreeInOnePopupTitle)object6).getText()) == null) {
                        object6 = object5;
                    }
                    if ((object7 = ((LotteryDisableModule)object).getFirstTitle()) != null && (object7 = ((ThreeInOnePopupTitle)object7).getHighlightText()) != null) {
                        object5 = object7;
                    }
                    object7 = "#59D440";
                    int n8 = Color.parseColor((String)object7);
                    object4 = ((c)object4).a((String)object6, (String)object5, n8);
                    ((TextView)object3).setText((CharSequence)object4);
                }
                if ((object3 = (ho.b)this.getMViewBinding()) != null && (object3 = ((ho.b)object3).r) != null) {
                    ((View)object3).setVisibility(0);
                    object = ((LotteryDisableModule)object).getSecondTitle();
                    object = object != null ? ((ThreeInOnePopupTitle)object).getText() : null;
                    ((TextView)object3).setText((CharSequence)object);
                }
            }
        }
    }

    private final void p0(MemberCheckResult object) {
        Object object2;
        Object object3;
        boolean bl;
        if (object != null && (object = ((MemberCheckResult)object).getThreeInOnePopup()) != null && (object = ((ThreeInOnePopup)object).getMemberModule()) != null && !(bl = Intrinsics.c(object3 = ((MemberModule)object).getEnable(), object2 = Boolean.FALSE))) {
            object3 = ok.c.a;
            object2 = this.getClassTag();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" --> typeMember() --> \u5f00\u59cb\u6e32\u67d3");
            object2 = ((StringBuilder)object4).toString();
            ((ok.c)object3).a((String)object2);
            object3 = (ho.b)this.getMViewBinding();
            if (object3 != null && (object3 = ((ho.b)object3).c) != null) {
                ((View)object3).setVisibility(0);
                object2 = (ho.b)this.getMViewBinding();
                if (object2 != null && (object2 = ((ho.b)object2).f) != null) {
                    object4 = f.a;
                    Object object5 = ((View)object2).getContext();
                    String string2 = "getContext(...)";
                    Intrinsics.g(object5, string2);
                    object4 = ((f$a)object4).m((Context)object5);
                    object5 = ((MemberModule)object).getIconUrl();
                    object4 = ((f$b)object4).g((String)object5);
                    ((f$b)object4).d((ImageView)object2);
                }
                if ((object2 = (ho.b)this.getMViewBinding()) != null && (object2 = ((ho.b)object2).n) != null) {
                    object = (object = ((MemberModule)object).getText()) != null ? ((ThreeInOnePopupTitle)object).getText() : null;
                    ((TextView)object2).setText((CharSequence)object);
                }
                object = new o(this);
                ((View)object3).setOnClickListener((View.OnClickListener)object);
            }
        }
    }

    private static final void q0(ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(resolutionUnlockFragment);
        ResolutionUnlockFragment$typeMember$1$1$2$1 resolutionUnlockFragment$typeMember$1$1$2$1 = new ResolutionUnlockFragment$typeMember$1$1$2$1(resolutionUnlockFragment, null);
        i.d(lifecycleCoroutineScope, null, null, resolutionUnlockFragment$typeMember$1$1$2$1, 3, null);
    }

    private final void r0(MemberCheckResult parcelable) {
        Object object;
        Object object2;
        boolean bl;
        if (parcelable != null && (parcelable = ((MemberCheckResult)parcelable).getThreeInOnePopup()) != null && (parcelable = ((ThreeInOnePopup)parcelable).getPayModule()) != null && !(bl = Intrinsics.c(object2 = ((PayModule)parcelable).getEnable(), object = Boolean.FALSE))) {
            object2 = ok.c.a;
            object = this.getClassTag();
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append(" --> typePay() --> \u5f00\u59cb\u6e32\u67d3");
            object = ((StringBuilder)object3).toString();
            ((ok.c)object2).a((String)object);
            object2 = (ho.b)this.getMViewBinding();
            if (object2 != null && (object2 = ((ho.b)object2).d) != null) {
                ((View)object2).setVisibility(0);
                object = (ho.b)this.getMViewBinding();
                if (object != null && (object = ((ho.b)object).l) != null) {
                    object3 = ((PayModule)parcelable).getMoney();
                    ((TextView)object).setText((CharSequence)object3);
                }
                if ((object = (ho.b)this.getMViewBinding()) != null && (object = ((ho.b)object).k) != null) {
                    object3 = ((PayModule)parcelable).getText();
                    object3 = object3 != null ? ((ThreeInOnePopupTitle)object3).getText() : null;
                    ((TextView)object).setText((CharSequence)object3);
                }
                object = new n((PayModule)parcelable, this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
        }
    }

    private static final void s0(PayModule object, ResolutionUnlockFragment resolutionUnlockFragment, View object2) {
        object2 = new Bundle();
        String string2 = "sku_id";
        object = ((PayModule)object).getSkuId();
        ((BaseBundle)object2).putString(string2, (String)object);
        object = resolutionUnlockFragment.c;
        object = object != null ? ((b)object).d() : null;
        ((BaseBundle)object2).putString("config_content", (String)object);
        resolutionUnlockFragment.getParentFragmentManager().F1("resolution_pay", (Bundle)object2);
        resolutionUnlockFragment.dismiss();
    }

    public ho.b g0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ho.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
        MemberCheckResult memberCheckResult = this.b;
        this.k0(memberCheckResult);
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = (ho.b)this.getMViewBinding();
        if (object != null && (object = ((ho.b)object).b) != null) {
            ((ResolutionAdView)object).onDestroy();
        }
    }

    public void onViewCreated(View view, Bundle object) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.ivClose;
        view = view.findViewById(n8);
        if (view != null) {
            object = new p(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }
}

