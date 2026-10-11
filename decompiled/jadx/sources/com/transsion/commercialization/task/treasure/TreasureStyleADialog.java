package com.transsion.commercialization.task.treasure;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercialization.R$layout;
import com.transsion.memberapi.AdModule;
import com.transsion.memberapi.LotteryDisableModule;
import com.transsion.memberapi.LotteryModule;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberModule;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.OrModule;
import com.transsion.memberapi.PayModule;
import com.transsion.memberapi.ThreeInOnePopup;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import ej.f;
import hj.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kk.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ok.b;
import ok.c;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\"\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/transsion/commercialization/task/treasure/TreasureStyleADialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "v0", "D0", "E0", "H0", "F0", "B0", "u0", "", "moduleName", "t0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroy", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/transsion/memberapi/MemberCheckResult;", "memberCheckResult", "z0", "(Lcom/transsion/memberapi/MemberCheckResult;)Lcom/transsion/commercialization/task/treasure/TreasureStyleADialog;", "genre", "x0", "(Ljava/lang/String;)Lcom/transsion/commercialization/task/treasure/TreasureStyleADialog;", "Lok/b;", "listener", "y0", "(Lok/b;)Lcom/transsion/commercialization/task/treasure/TreasureStyleADialog;", "Lcom/transsion/memberapi/MemberSceneType;", "sceneType", "A0", "(Lcom/transsion/memberapi/MemberSceneType;)Lcom/transsion/commercialization/task/treasure/TreasureStyleADialog;", "Lkk/e;", "c", "Lkk/e;", "bind", "d", "Lcom/transsion/memberapi/MemberCheckResult;", "e", "Ljava/lang/String;", "f", "Lok/b;", "g", "Lcom/transsion/memberapi/MemberSceneType;", "", "h", "Z", "isDisplayed", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TreasureStyleADialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private e f53110c;

    /* renamed from: d  reason: collision with root package name */
    private MemberCheckResult f53111d;

    /* renamed from: e  reason: collision with root package name */
    private String f53112e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public b f53113f;

    /* renamed from: g  reason: collision with root package name */
    private MemberSceneType f53114g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f53115h;

    /* compiled from: source */
    public static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TreasureStyleADialog f53116a;

        a(TreasureStyleADialog treasureStyleADialog) {
            this.f53116a = treasureStyleADialog;
        }

        public void a() {
            b s02 = this.f53116a.f53113f;
            if (s02 != null) {
                s02.onSuccess();
            }
            this.f53116a.dismissAllowingStateLoss();
            this.f53116a.t0("typeAdInstall");
        }

        public void b() {
            this.f53116a.t0("typeAdChange");
        }
    }

    public TreasureStyleADialog() {
        super(R$layout.dialog_treasure_intercept_layout);
    }

    private final void B0() {
        ThreeInOnePopup threeInOnePopup;
        AdModule adModule;
        TreasureAdView treasureAdView;
        MemberCheckResult memberCheckResult = this.f53111d;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (adModule = threeInOnePopup.getAdModule()) != null && !Intrinsics.c(adModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            String str = this.f53112e;
            cVar.a(classTag + " --> typeAd() --> 开始渲染 --> genre = " + str);
            e eVar = this.f53110c;
            if (eVar != null && (treasureAdView = eVar.f62327b) != null) {
                treasureAdView.setListener(new a(this));
                treasureAdView.setGenre(this.f53112e);
                treasureAdView.setAdCallback(new i(treasureAdView, this));
                treasureAdView.loadAd();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(TreasureAdView treasureAdView, TreasureStyleADialog treasureStyleADialog, boolean z10) {
        ThreeInOnePopup threeInOnePopup;
        OrModule orModule;
        e eVar;
        LinearLayout linearLayout;
        if (z10) {
            treasureAdView.setVisibility(0);
            MemberCheckResult memberCheckResult = treasureStyleADialog.f53111d;
            if (!(memberCheckResult == null || (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) == null || (orModule = threeInOnePopup.getOrModule()) == null || Intrinsics.c(orModule.getEnable(), Boolean.FALSE) || (eVar = treasureStyleADialog.f53110c) == null || (linearLayout = eVar.f62335j) == null)) {
                linearLayout.setVisibility(0);
            }
        } else {
            c cVar = c.f62876a;
            String classTag = treasureStyleADialog.getClassTag();
            cVar.a(classTag + " --> typeAd() --> 广告加载失败");
        }
        return Unit.f74408a;
    }

    private final void D0() {
        ThreeInOnePopup threeInOnePopup;
        LotteryModule lotteryModule;
        TextView textView;
        TextView textView2;
        String str;
        TextView textView3;
        String str2;
        String highlightText;
        ShapeableImageView shapeableImageView;
        MemberCheckResult memberCheckResult = this.f53111d;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (lotteryModule = threeInOnePopup.getLotteryModule()) != null && !Intrinsics.c(lotteryModule.getEnable(), Boolean.FALSE)) {
            c.f62876a.a(getClassTag() + " --> typeLottery() --> 开始渲染");
            e eVar = this.f53110c;
            if (!(eVar == null || (shapeableImageView = eVar.f62333h) == null)) {
                shapeableImageView.setVisibility(0);
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(lotteryModule.getBannerUrl()).d(shapeableImageView);
            }
            e eVar2 = this.f53110c;
            if (!(eVar2 == null || (textView3 = eVar2.f62340o) == null)) {
                textView3.setVisibility(0);
                ui.c cVar = ui.c.f63752a;
                ThreeInOnePopupTitle firstTitle = lotteryModule.getFirstTitle();
                String str3 = "";
                if (firstTitle == null || (str2 = firstTitle.getText()) == null) {
                    str2 = str3;
                }
                ThreeInOnePopupTitle firstTitle2 = lotteryModule.getFirstTitle();
                if (!(firstTitle2 == null || (highlightText = firstTitle2.getHighlightText()) == null)) {
                    str3 = highlightText;
                }
                textView3.setText(cVar.a(str2, str3, Color.parseColor("#59D440")));
            }
            e eVar3 = this.f53110c;
            String str4 = null;
            if (!(eVar3 == null || (textView2 = eVar3.f62341p) == null)) {
                textView2.setVisibility(0);
                ThreeInOnePopupTitle secondTitle = lotteryModule.getSecondTitle();
                if (secondTitle != null) {
                    str = secondTitle.getText();
                } else {
                    str = null;
                }
                textView2.setText(str);
            }
            e eVar4 = this.f53110c;
            if (eVar4 != null && (textView = eVar4.f62342q) != null) {
                textView.setVisibility(0);
                ThreeInOnePopupTitle thirdTitle = lotteryModule.getThirdTitle();
                if (thirdTitle != null) {
                    str4 = thirdTitle.getText();
                }
                textView.setText(str4);
            }
        }
    }

    private final void E0() {
        ThreeInOnePopup threeInOnePopup;
        LotteryDisableModule lotteryDisableModule;
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        String highlightText;
        AppCompatImageView appCompatImageView;
        MemberCheckResult memberCheckResult = this.f53111d;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (lotteryDisableModule = threeInOnePopup.getLotteryDisableModule()) != null && !Intrinsics.c(lotteryDisableModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typeLotteryDisable() --> 开始渲染");
            e eVar = this.f53110c;
            if (!(eVar == null || (appCompatImageView = eVar.f62331f) == null)) {
                appCompatImageView.setVisibility(0);
                f.a aVar = f.f61182a;
                Context context = appCompatImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(lotteryDisableModule.getBannerUrl()).d(appCompatImageView);
            }
            e eVar2 = this.f53110c;
            if (!(eVar2 == null || (textView2 = eVar2.f62340o) == null)) {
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
            e eVar3 = this.f53110c;
            if (eVar3 != null && (textView = eVar3.f62341p) != null) {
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

    private final void F0() {
        ThreeInOnePopup threeInOnePopup;
        MemberModule memberModule;
        TextView textView;
        String str;
        AppCompatImageView appCompatImageView;
        ConstraintLayout constraintLayout;
        MemberCheckResult memberCheckResult = this.f53111d;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (memberModule = threeInOnePopup.getMemberModule()) != null && !Intrinsics.c(memberModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typeMember() --> 开始渲染");
            e eVar = this.f53110c;
            if (!(eVar == null || (constraintLayout = eVar.f62328c) == null)) {
                constraintLayout.setVisibility(0);
                constraintLayout.setOnClickListener(new k(this));
            }
            e eVar2 = this.f53110c;
            if (!(eVar2 == null || (appCompatImageView = eVar2.f62332g) == null)) {
                f.a aVar = f.f61182a;
                Context context = appCompatImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(memberModule.getIconUrl()).d(appCompatImageView);
            }
            e eVar3 = this.f53110c;
            if (eVar3 != null && (textView = eVar3.f62339n) != null) {
                ThreeInOnePopupTitle text = memberModule.getText();
                if (text != null) {
                    str = text.getText();
                } else {
                    str = null;
                }
                textView.setText(str);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(TreasureStyleADialog treasureStyleADialog, View view) {
        treasureStyleADialog.t0("typeMember");
        t1 unused = k.d(v.a(treasureStyleADialog), (CoroutineContext) null, (CoroutineStart) null, new TreasureStyleADialog$typeMember$1$1$1$1(treasureStyleADialog, (Continuation<? super TreasureStyleADialog$typeMember$1$1$1$1>) null), 3, (Object) null);
    }

    private final void H0() {
        ThreeInOnePopup threeInOnePopup;
        PayModule payModule;
        ConstraintLayout constraintLayout;
        TextView textView;
        String str;
        TextView textView2;
        MemberCheckResult memberCheckResult = this.f53111d;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (payModule = threeInOnePopup.getPayModule()) != null && !Intrinsics.c(payModule.getEnable(), Boolean.FALSE)) {
            c cVar = c.f62876a;
            String classTag = getClassTag();
            cVar.a(classTag + " --> typePay() --> 开始渲染");
            e eVar = this.f53110c;
            if (eVar != null && (constraintLayout = eVar.f62329d) != null) {
                if (!(eVar == null || constraintLayout == null)) {
                    constraintLayout.setVisibility(0);
                }
                e eVar2 = this.f53110c;
                if (!(eVar2 == null || (textView2 = eVar2.f62337l) == null)) {
                    textView2.setText(payModule.getMoney());
                }
                e eVar3 = this.f53110c;
                if (!(eVar3 == null || (textView = eVar3.f62336k) == null)) {
                    ThreeInOnePopupTitle text = payModule.getText();
                    if (text != null) {
                        str = text.getText();
                    } else {
                        str = null;
                    }
                    textView.setText(str);
                }
                constraintLayout.setOnClickListener(new j(this, payModule));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(TreasureStyleADialog treasureStyleADialog, PayModule payModule, View view) {
        AppCompatActivity appCompatActivity;
        treasureStyleADialog.t0("typePay");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("activity", "lottery");
        FragmentActivity activity = treasureStyleADialog.getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        if (appCompatActivity2 != null) {
            com.transsion.payment.lib.f a11 = com.transsion.payment.lib.f.f56683b.a();
            String skuId = payModule.getSkuId();
            if (skuId == null) {
                skuId = "";
            }
            com.transsion.payment.lib.f.f(a11, appCompatActivity2, skuId, (Double) null, (String) null, false, linkedHashMap, new TreasureStyleADialog$typePay$1$1$2$1$1(treasureStyleADialog), (Function1) null, 148, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void t0(String str) {
        String str2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("dialog_name", "3_in_1");
            hashMap.put("module_name", str);
            MemberSceneType memberSceneType = this.f53114g;
            if (memberSceneType == null || (str2 = memberSceneType.getValue()) == null) {
                str2 = "sceneType == null";
            }
            hashMap.put(EventConstants.KEY_SOURCE, str2);
            i iVar = i.f61672a;
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            iVar.p(simpleName, hashMap);
        }
    }

    private final void u0() {
        String str;
        if (!this.f53115h) {
            this.f53115h = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_name", "3_in_1");
                MemberSceneType memberSceneType = this.f53114g;
                if (memberSceneType == null || (str = memberSceneType.getValue()) == null) {
                    str = "sceneType == null";
                }
                hashMap.put(EventConstants.KEY_SOURCE, str);
                i iVar = i.f61672a;
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                iVar.r(simpleName, hashMap);
            }
        }
    }

    private final void v0() {
        ThreeInOnePopup threeInOnePopup;
        List<String> moduleOrder;
        String str;
        AppCompatImageView appCompatImageView;
        e eVar = this.f53110c;
        if (!(eVar == null || (appCompatImageView = eVar.f62330e) == null)) {
            appCompatImageView.setOnClickListener(new h(this));
        }
        MemberCheckResult memberCheckResult = this.f53111d;
        if (memberCheckResult != null && (threeInOnePopup = memberCheckResult.getThreeInOnePopup()) != null && (moduleOrder = threeInOnePopup.getModuleOrder()) != null) {
            for (String str2 : moduleOrder) {
                switch (str2.hashCode()) {
                    case -2108817340:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_PAY)) {
                            H0();
                            break;
                        } else {
                            continue;
                        }
                    case -1373222562:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_MEMBER)) {
                            F0();
                            break;
                        } else {
                            continue;
                        }
                    case -1334275730:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_LOTTERY_DISABLE)) {
                            E0();
                            break;
                        } else {
                            continue;
                        }
                    case -1141281069:
                        str = ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_UNSPECIFIED;
                        break;
                    case -214437659:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_LOTTERY)) {
                            D0();
                            break;
                        } else {
                            continue;
                        }
                    case 1733088487:
                        if (str2.equals(ThreeInOnePopup.THREE_IN_ONE_MODULE_TYPE_AD)) {
                            B0();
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

    /* access modifiers changed from: private */
    public static final void w0(TreasureStyleADialog treasureStyleADialog, View view) {
        treasureStyleADialog.t0("ivClose");
        treasureStyleADialog.dismissAllowingStateLoss();
    }

    public final TreasureStyleADialog A0(MemberSceneType memberSceneType) {
        this.f53114g = memberSceneType;
        return this;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onDestroy() {
        TreasureAdView treasureAdView;
        super.onDestroy();
        e eVar = this.f53110c;
        if (eVar != null && (treasureAdView = eVar.f62327b) != null) {
            treasureAdView.onDestroy();
        }
    }

    public void onResume() {
        super.onResume();
        u0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        this.f53110c = e.a(view);
        v0();
    }

    public final TreasureStyleADialog x0(String str) {
        this.f53112e = str;
        return this;
    }

    public final TreasureStyleADialog y0(b bVar) {
        this.f53113f = bVar;
        return this;
    }

    public final TreasureStyleADialog z0(MemberCheckResult memberCheckResult) {
        this.f53111d = memberCheckResult;
        return this;
    }
}
