package com.transsion.player.longvideo.member;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.v;
import com.mbridge.msdk.MBridgeConstans;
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
import ej.f;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ok.b;
import ok.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0004R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/transsion/player/longvideo/member/ResolutionUnlockFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lho/b;", "<init>", "()V", "", "getClassTag", "()Ljava/lang/String;", "", "dismiss", "h0", "j0", "Lcom/transsion/memberapi/MemberCheckResult;", "memberCheckResult", "k0", "(Lcom/transsion/memberapi/MemberCheckResult;)V", "n0", "o0", "r0", "p0", "l0", "Landroid/view/LayoutInflater;", "inflater", "g0", "(Landroid/view/LayoutInflater;)Lho/b;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "lazyLoadData", "onDestroy", "a", "Ljava/lang/String;", "genre", "b", "Lcom/transsion/memberapi/MemberCheckResult;", "Lgo/b;", "c", "Lgo/b;", "config", "d", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class ResolutionUnlockFragment extends BaseFragment<ho.b> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f57098d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f57099a;

    /* renamed from: b  reason: collision with root package name */
    private MemberCheckResult f57100b;

    /* renamed from: c  reason: collision with root package name */
    private go.b f57101c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void dismiss() {
        getParentFragmentManager().F1("resolution_unlock_dismiss", new Bundle());
        j0();
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = ResolutionUnlockFragment.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final void h0() {
        String str;
        Bundle bundle = new Bundle();
        go.b bVar = this.f57101c;
        if (bVar != null) {
            str = bVar.d();
        } else {
            str = null;
        }
        bundle.putString("config_content", str);
        getParentFragmentManager().F1("resolution_unlock_success", bundle);
        dismiss();
    }

    /* access modifiers changed from: private */
    public static final void i0(ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        resolutionUnlockFragment.dismiss();
    }

    private final void j0() {
        try {
            Result.Companion companion = Result.Companion;
            if (isAdded()) {
                getParentFragmentManager().p().r(this).j();
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void k0(MemberCheckResult memberCheckResult) {
        ThreeInOnePopup threeInOnePopup;
        List<String> moduleOrder;
        String str;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (moduleOrder = threeInOnePopup.getModuleOrder()) != null) {
            for (String str2 : moduleOrder) {
                switch (str2.hashCode()) {
                    case -2108817340:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_PAY)) {
                            r0(memberCheckResult);
                            break;
                        } else {
                            continue;
                        }
                    case -1373222562:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_MEMBER)) {
                            p0(memberCheckResult);
                            break;
                        } else {
                            continue;
                        }
                    case -1334275730:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_LOTTERY_DISABLE)) {
                            o0(memberCheckResult);
                            break;
                        } else {
                            continue;
                        }
                    case -1141281069:
                        str = ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_UNSPECIFIED;
                        break;
                    case -214437659:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_LOTTERY)) {
                            n0(memberCheckResult);
                            break;
                        } else {
                            continue;
                        }
                    case 1733088487:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_AD)) {
                            l0(memberCheckResult);
                            break;
                        } else {
                            continue;
                        }
                    case 1733088935:
                        str = ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_OR;
                        break;
                }
                str2.equals(str);
            }
        }
    }

    private final void l0(MemberCheckResult memberCheckResult) {
        ThreeInOnePopup threeInOnePopup;
        AdModule adModule;
        ResolutionAdView resolutionAdView;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (adModule = threeInOnePopup.getAdModule()) != null && !Intrinsics.c(adModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            String str = this.f57099a;
            cVar.a(classTag + " --> typeAd() --> genre = " + str);
            ho.b bVar = (ho.b) getMViewBinding();
            if (bVar != null && (resolutionAdView = bVar.f61710b) != null) {
                resolutionAdView.setListener(new b(this));
                resolutionAdView.setGenre(this.f57099a);
                resolutionAdView.setAdCallback(new m(resolutionAdView, memberCheckResult, this));
                resolutionAdView.setAdModule(adModule);
                resolutionAdView.loadAd();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m0(ResolutionAdView resolutionAdView, MemberCheckResult memberCheckResult, ResolutionUnlockFragment resolutionUnlockFragment, boolean z10) {
        OrModule orModule;
        ho.b bVar;
        LinearLayout linearLayout;
        if (z10) {
            resolutionAdView.setVisibility(0);
            ThreeInOnePopup threeInOnePopup = memberCheckResult.getThreeInOnePopup();
            if (!(threeInOnePopup == null || (orModule = threeInOnePopup.getOrModule()) == null || Intrinsics.c(orModule.getEnable(), Boolean.FALSE) || (bVar = (ho.b) resolutionUnlockFragment.getMViewBinding()) == null || (linearLayout = bVar.f61716h) == null)) {
                linearLayout.setVisibility(0);
            }
        } else {
            c cVar = c.f62876a;
            String classTag = resolutionUnlockFragment.getClassTag();
            cVar.a(classTag + " --> typeAd() --> 广告加载失败");
        }
        return Unit.f74408a;
    }

    private final void n0(MemberCheckResult memberCheckResult) {
        ThreeInOnePopup threeInOnePopup;
        LotteryModule lotteryModule;
        LinearLayout linearLayout;
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        String highlightText;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (lotteryModule = threeInOnePopup.getLotteryModule()) != null && !Intrinsics.c(lotteryModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typeLottery() --> 开始渲染");
            ho.b bVar = (ho.b) getMViewBinding();
            if (bVar != null && (linearLayout = bVar.f61717i) != null) {
                linearLayout.setVisibility(0);
                ho.b bVar2 = (ho.b) getMViewBinding();
                if (!(bVar2 == null || (textView2 = bVar2.f61723o) == null)) {
                    textView2.setVisibility(0);
                    ui.c cVar2 = ui.c.f63752a;
                    ThreeInOnePopupTitle firstTitle = lotteryModule.getFirstTitle();
                    String str3 = "";
                    if (firstTitle == null || (str2 = firstTitle.getText()) == null) {
                        str2 = str3;
                    }
                    ThreeInOnePopupTitle firstTitle2 = lotteryModule.getFirstTitle();
                    if (!(firstTitle2 == null || (highlightText = firstTitle2.getHighlightText()) == null)) {
                        str3 = highlightText;
                    }
                    textView2.setText(cVar2.a(str2, str3, Color.parseColor("#59D440")));
                }
                ho.b bVar3 = (ho.b) getMViewBinding();
                if (bVar3 != null && (textView = bVar3.f61724p) != null) {
                    textView.setVisibility(0);
                    ThreeInOnePopupTitle secondTitle = lotteryModule.getSecondTitle();
                    if (secondTitle != null) {
                        str = secondTitle.getText();
                    } else {
                        str = null;
                    }
                    textView.setText(str);
                }
            }
        }
    }

    private final void o0(MemberCheckResult memberCheckResult) {
        ThreeInOnePopup threeInOnePopup;
        LotteryDisableModule lotteryDisableModule;
        LinearLayout linearLayout;
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        String highlightText;
        AppCompatImageView appCompatImageView;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (lotteryDisableModule = threeInOnePopup.getLotteryDisableModule()) != null && !Intrinsics.c(lotteryDisableModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typeLotteryDisable() --> 开始渲染");
            ho.b bVar = (ho.b) getMViewBinding();
            if (bVar != null && (linearLayout = bVar.f61718j) != null) {
                linearLayout.setVisibility(0);
                ho.b bVar2 = (ho.b) getMViewBinding();
                if (!(bVar2 == null || (appCompatImageView = bVar2.f61715g) == null)) {
                    appCompatImageView.setVisibility(0);
                    f.a aVar = f.f61182a;
                    Context context = appCompatImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    aVar.m(context).g(lotteryDisableModule.getBannerUrl()).d(appCompatImageView);
                }
                ho.b bVar3 = (ho.b) getMViewBinding();
                if (!(bVar3 == null || (textView2 = bVar3.f61725q) == null)) {
                    textView2.setVisibility(0);
                    ui.c cVar2 = ui.c.f63752a;
                    ThreeInOnePopupTitle firstTitle = lotteryDisableModule.getFirstTitle();
                    String str3 = "";
                    if (firstTitle == null || (str2 = firstTitle.getText()) == null) {
                        str2 = str3;
                    }
                    ThreeInOnePopupTitle firstTitle2 = lotteryDisableModule.getFirstTitle();
                    if (!(firstTitle2 == null || (highlightText = firstTitle2.getHighlightText()) == null)) {
                        str3 = highlightText;
                    }
                    textView2.setText(cVar2.a(str2, str3, Color.parseColor("#59D440")));
                }
                ho.b bVar4 = (ho.b) getMViewBinding();
                if (bVar4 != null && (textView = bVar4.f61726r) != null) {
                    textView.setVisibility(0);
                    ThreeInOnePopupTitle secondTitle = lotteryDisableModule.getSecondTitle();
                    if (secondTitle != null) {
                        str = secondTitle.getText();
                    } else {
                        str = null;
                    }
                    textView.setText(str);
                }
            }
        }
    }

    private final void p0(MemberCheckResult memberCheckResult) {
        ThreeInOnePopup threeInOnePopup;
        MemberModule memberModule;
        ConstraintLayout constraintLayout;
        TextView textView;
        String str;
        AppCompatImageView appCompatImageView;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (memberModule = threeInOnePopup.getMemberModule()) != null && !Intrinsics.c(memberModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typeMember() --> 开始渲染");
            ho.b bVar = (ho.b) getMViewBinding();
            if (bVar != null && (constraintLayout = bVar.f61711c) != null) {
                constraintLayout.setVisibility(0);
                ho.b bVar2 = (ho.b) getMViewBinding();
                if (!(bVar2 == null || (appCompatImageView = bVar2.f61714f) == null)) {
                    f.a aVar = f.f61182a;
                    Context context = appCompatImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    aVar.m(context).g(memberModule.getIconUrl()).d(appCompatImageView);
                }
                ho.b bVar3 = (ho.b) getMViewBinding();
                if (!(bVar3 == null || (textView = bVar3.f61722n) == null)) {
                    ThreeInOnePopupTitle text = memberModule.getText();
                    if (text != null) {
                        str = text.getText();
                    } else {
                        str = null;
                    }
                    textView.setText(str);
                }
                constraintLayout.setOnClickListener(new o(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        t1 unused = k.d(v.a(resolutionUnlockFragment), (CoroutineContext) null, (CoroutineStart) null, new ResolutionUnlockFragment$typeMember$1$1$2$1(resolutionUnlockFragment, (Continuation<? super ResolutionUnlockFragment$typeMember$1$1$2$1>) null), 3, (Object) null);
    }

    private final void r0(MemberCheckResult memberCheckResult) {
        ThreeInOnePopup threeInOnePopup;
        PayModule payModule;
        ConstraintLayout constraintLayout;
        TextView textView;
        String str;
        TextView textView2;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (payModule = threeInOnePopup.getPayModule()) != null && !Intrinsics.c(payModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typePay() --> 开始渲染");
            ho.b bVar = (ho.b) getMViewBinding();
            if (bVar != null && (constraintLayout = bVar.f61712d) != null) {
                constraintLayout.setVisibility(0);
                ho.b bVar2 = (ho.b) getMViewBinding();
                if (!(bVar2 == null || (textView2 = bVar2.f61720l) == null)) {
                    textView2.setText(payModule.getMoney());
                }
                ho.b bVar3 = (ho.b) getMViewBinding();
                if (!(bVar3 == null || (textView = bVar3.f61719k) == null)) {
                    ThreeInOnePopupTitle text = payModule.getText();
                    if (text != null) {
                        str = text.getText();
                    } else {
                        str = null;
                    }
                    textView.setText(str);
                }
                constraintLayout.setOnClickListener(new n(payModule, this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(PayModule payModule, ResolutionUnlockFragment resolutionUnlockFragment, View view) {
        String str;
        Bundle bundle = new Bundle();
        bundle.putString("sku_id", payModule.getSkuId());
        go.b bVar = resolutionUnlockFragment.f57101c;
        if (bVar != null) {
            str = bVar.d();
        } else {
            str = null;
        }
        bundle.putString("config_content", str);
        resolutionUnlockFragment.getParentFragmentManager().F1("resolution_pay", bundle);
        resolutionUnlockFragment.dismiss();
    }

    /* renamed from: g0 */
    public ho.b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        ho.b c11 = ho.b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void lazyLoadData() {
        k0(this.f57100b);
    }

    public void onDestroy() {
        ResolutionAdView resolutionAdView;
        super.onDestroy();
        ho.b bVar = (ho.b) getMViewBinding();
        if (bVar != null && (resolutionAdView = bVar.f61710b) != null) {
            resolutionAdView.onDestroy();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        View findViewById = view.findViewById(R$id.ivClose);
        if (findViewById != null) {
            findViewById.setOnClickListener(new p(this));
        }
    }

    /* compiled from: source */
    public static final class b implements ok.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ResolutionUnlockFragment f57102a;

        b(ResolutionUnlockFragment resolutionUnlockFragment) {
            this.f57102a = resolutionUnlockFragment;
        }

        public void a(boolean z10) {
            b.a.a(this, z10);
        }

        public void onSuccess() {
            this.f57102a.h0();
        }

        public void onFail() {
        }
    }
}
