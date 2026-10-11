/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.task.treasure.TreasureAdView;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog$a;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog$typeMember$1$1$1$1;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog$typePay$1$1$2$1$1;
import com.transsion.commercialization.task.treasure.c;
import com.transsion.commercialization.task.treasure.h;
import com.transsion.commercialization.task.treasure.i;
import com.transsion.commercialization.task.treasure.j;
import com.transsion.commercialization.task.treasure.k;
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
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kk.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ok.b;

public final class TreasureStyleADialog
extends BaseDialog {
    private e c;
    private MemberCheckResult d;
    private String e;
    private b f;
    private MemberSceneType g;
    private boolean h;

    public TreasureStyleADialog() {
        int n8 = R$layout.dialog_treasure_intercept_layout;
        super(n8);
    }

    private final void B0() {
        Object object;
        boolean bl;
        Object object2 = this.d;
        if (object2 != null && (object2 = ((MemberCheckResult)object2).getThreeInOnePopup()) != null && (object2 = ((ThreeInOnePopup)object2).getAdModule()) != null && !(bl = Intrinsics.c(object2 = ((AdModule)object2).getEnable(), object = Boolean.FALSE))) {
            object2 = ok.c.a;
            object = this.getClassTag();
            String string2 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> typeAd() --> \u5f00\u59cb\u6e32\u67d3 --> genre = ");
            stringBuilder.append(string2);
            object = stringBuilder.toString();
            ((ok.c)object2).a((String)object);
            object2 = this.c;
            if (object2 != null && (object2 = ((e)object2).b) != null) {
                object = new TreasureStyleADialog$a(this);
                ((TreasureAdView)object2).setListener((c)object);
                object = this.e;
                ((TreasureAdView)object2).setGenre((String)object);
                object = new i((TreasureAdView)object2, this);
                ((TreasureAdView)object2).setAdCallback((Function1)object);
                ((TreasureAdView)object2).loadAd();
            }
        }
    }

    private static final Unit C0(TreasureAdView object, TreasureStyleADialog object2, boolean bl) {
        if (bl) {
            Boolean bl2;
            boolean bl3;
            bl = false;
            Object var3_3 = null;
            ((View)object).setVisibility(0);
            object = ((TreasureStyleADialog)object2).d;
            if (object != null && (object = ((MemberCheckResult)object).getThreeInOnePopup()) != null && (object = ((ThreeInOnePopup)object).getOrModule()) != null && !(bl3 = Intrinsics.c(object = ((OrModule)object).getEnable(), bl2 = Boolean.FALSE)) && (object = ((TreasureStyleADialog)object2).c) != null && (object = ((e)object).j) != null) {
                ((View)object).setVisibility(0);
            }
        } else {
            object = ok.c.a;
            object2 = ((BaseDialog)object2).getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> typeAd() --> \u5e7f\u544a\u52a0\u8f7d\u5931\u8d25");
            object2 = stringBuilder.toString();
            ((ok.c)object).a((String)object2);
        }
        return Unit.a;
    }

    private final void D0() {
        Object object;
        Object object2;
        boolean bl;
        Parcelable parcelable = this.d;
        if (parcelable != null && (parcelable = ((MemberCheckResult)parcelable).getThreeInOnePopup()) != null && (parcelable = ((ThreeInOnePopup)parcelable).getLotteryModule()) != null && !(bl = Intrinsics.c(object2 = ((LotteryModule)parcelable).getEnable(), object = Boolean.FALSE))) {
            Object object3;
            Object object4;
            object2 = ok.c.a;
            object = this.getClassTag();
            Object object5 = new StringBuilder();
            ((StringBuilder)object5).append((String)object);
            ((StringBuilder)object5).append(" --> typeLottery() --> \u5f00\u59cb\u6e32\u67d3");
            object = ((StringBuilder)object5).toString();
            ((ok.c)object2).a((String)object);
            object2 = this.c;
            object = null;
            if (object2 != null && (object2 = ((e)object2).h) != null) {
                ((View)object2).setVisibility(0);
                object5 = ej.f.a;
                object4 = ((View)object2).getContext();
                object3 = "getContext(...)";
                Intrinsics.g(object4, (String)object3);
                object5 = ((f$a)object5).m((Context)object4);
                object4 = ((LotteryModule)parcelable).getBannerUrl();
                object5 = ((f$b)object5).g((String)object4);
                ((f$b)object5).d((ImageView)object2);
            }
            if ((object2 = this.c) != null && (object2 = ((e)object2).o) != null) {
                Object object6;
                ((View)object2).setVisibility(0);
                object5 = ui.c.a;
                object4 = ((LotteryModule)parcelable).getFirstTitle();
                object3 = "";
                if (object4 == null || (object4 = ((ThreeInOnePopupTitle)object4).getText()) == null) {
                    object4 = object3;
                }
                if ((object6 = ((LotteryModule)parcelable).getFirstTitle()) != null && (object6 = ((ThreeInOnePopupTitle)object6).getHighlightText()) != null) {
                    object3 = object6;
                }
                object6 = "#59D440";
                int n8 = Color.parseColor((String)object6);
                object5 = ((ui.c)object5).a((String)object4, (String)object3, n8);
                ((TextView)object2).setText((CharSequence)object5);
            }
            object2 = this.c;
            object5 = null;
            if (object2 != null && (object2 = ((e)object2).p) != null) {
                ((View)object2).setVisibility(0);
                object4 = ((LotteryModule)parcelable).getSecondTitle();
                object4 = object4 != null ? ((ThreeInOnePopupTitle)object4).getText() : null;
                ((TextView)object2).setText((CharSequence)object4);
            }
            if ((object2 = this.c) != null && (object2 = ((e)object2).q) != null) {
                ((View)object2).setVisibility(0);
                parcelable = ((LotteryModule)parcelable).getThirdTitle();
                if (parcelable != null) {
                    object5 = ((ThreeInOnePopupTitle)parcelable).getText();
                }
                ((TextView)object2).setText((CharSequence)object5);
            }
        }
    }

    private final void E0() {
        Object object;
        Object object2;
        boolean bl;
        Object object3 = this.d;
        if (object3 != null && (object3 = ((MemberCheckResult)object3).getThreeInOnePopup()) != null && (object3 = ((ThreeInOnePopup)object3).getLotteryDisableModule()) != null && !(bl = Intrinsics.c(object2 = ((LotteryDisableModule)object3).getEnable(), object = Boolean.FALSE))) {
            Object object4;
            Object object5;
            object2 = ok.c.a;
            object = this.getClassTag();
            Object object6 = new StringBuilder();
            ((StringBuilder)object6).append((String)object);
            ((StringBuilder)object6).append(" --> typeLotteryDisable() --> \u5f00\u59cb\u6e32\u67d3");
            object = ((StringBuilder)object6).toString();
            ((ok.c)object2).a((String)object);
            object2 = this.c;
            object = null;
            if (object2 != null && (object2 = ((e)object2).f) != null) {
                ((View)object2).setVisibility(0);
                object6 = ej.f.a;
                object5 = ((View)object2).getContext();
                object4 = "getContext(...)";
                Intrinsics.g(object5, (String)object4);
                object6 = ((f$a)object6).m((Context)object5);
                object5 = ((LotteryDisableModule)object3).getBannerUrl();
                object6 = ((f$b)object6).g((String)object5);
                ((f$b)object6).d((ImageView)object2);
            }
            if ((object2 = this.c) != null && (object2 = ((e)object2).o) != null) {
                Object object7;
                ((View)object2).setVisibility(0);
                object6 = ui.c.a;
                object5 = ((LotteryDisableModule)object3).getFirstTitle();
                object4 = "";
                if (object5 == null || (object5 = ((ThreeInOnePopupTitle)object5).getText()) == null) {
                    object5 = object4;
                }
                if ((object7 = ((LotteryDisableModule)object3).getFirstTitle()) != null && (object7 = ((ThreeInOnePopupTitle)object7).getHighlightText()) != null) {
                    object4 = object7;
                }
                object7 = "#59D440";
                int n8 = Color.parseColor((String)object7);
                object6 = ((ui.c)object6).a((String)object5, (String)object4, n8);
                ((TextView)object2).setText((CharSequence)object6);
            }
            if ((object2 = this.c) != null && (object2 = ((e)object2).p) != null) {
                ((View)object2).setVisibility(0);
                object3 = ((LotteryDisableModule)object3).getSecondTitle();
                object3 = object3 != null ? ((ThreeInOnePopupTitle)object3).getText() : null;
                ((TextView)object2).setText((CharSequence)object3);
            }
        }
    }

    private final void F0() {
        Object object;
        Object object2;
        boolean bl;
        Object object3 = this.d;
        if (object3 != null && (object3 = ((MemberCheckResult)object3).getThreeInOnePopup()) != null && (object3 = ((ThreeInOnePopup)object3).getMemberModule()) != null && !(bl = Intrinsics.c(object2 = ((MemberModule)object3).getEnable(), object = Boolean.FALSE))) {
            object2 = ok.c.a;
            object = this.getClassTag();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object);
            ((StringBuilder)object4).append(" --> typeMember() --> \u5f00\u59cb\u6e32\u67d3");
            object = ((StringBuilder)object4).toString();
            ((ok.c)object2).a((String)object);
            object2 = this.c;
            if (object2 != null && (object2 = ((e)object2).c) != null) {
                ((View)object2).setVisibility(0);
                object = new k(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            if ((object2 = this.c) != null && (object2 = ((e)object2).g) != null) {
                object = ej.f.a;
                object4 = ((View)object2).getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object4, string2);
                object = ((f$a)object).m((Context)object4);
                object4 = ((MemberModule)object3).getIconUrl();
                object = ((f$b)object).g((String)object4);
                ((f$b)object).d((ImageView)object2);
            }
            if ((object2 = this.c) != null && (object2 = ((e)object2).n) != null) {
                object3 = (object3 = ((MemberModule)object3).getText()) != null ? ((ThreeInOnePopupTitle)object3).getText() : null;
                ((TextView)object2).setText((CharSequence)object3);
            }
        }
    }

    private static final void G0(TreasureStyleADialog treasureStyleADialog, View view) {
        treasureStyleADialog.t0("typeMember");
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(treasureStyleADialog);
        TreasureStyleADialog$typeMember$1$1$1$1 treasureStyleADialog$typeMember$1$1$1$1 = new TreasureStyleADialog$typeMember$1$1$1$1(treasureStyleADialog, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, treasureStyleADialog$typeMember$1$1$1$1, 3, null);
    }

    private final void H0() {
        Object object;
        Object object2;
        boolean bl;
        Parcelable parcelable = this.d;
        if (parcelable != null && (parcelable = ((MemberCheckResult)parcelable).getThreeInOnePopup()) != null && (parcelable = ((ThreeInOnePopup)parcelable).getPayModule()) != null && !(bl = Intrinsics.c(object2 = ((PayModule)parcelable).getEnable(), object = Boolean.FALSE))) {
            object2 = ok.c.a;
            object = this.getClassTag();
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append(" --> typePay() --> \u5f00\u59cb\u6e32\u67d3");
            object = ((StringBuilder)object3).toString();
            ((ok.c)object2).a((String)object);
            object2 = this.c;
            if (object2 != null && (object = ((e)object2).d) != null) {
                if (object2 != null && object != null) {
                    bl = false;
                    object2 = null;
                    ((View)object).setVisibility(0);
                }
                if ((object2 = this.c) != null && (object2 = ((e)object2).l) != null) {
                    object3 = ((PayModule)parcelable).getMoney();
                    ((TextView)object2).setText((CharSequence)object3);
                }
                if ((object2 = this.c) != null && (object2 = ((e)object2).k) != null) {
                    object3 = ((PayModule)parcelable).getText();
                    object3 = object3 != null ? ((ThreeInOnePopupTitle)object3).getText() : null;
                    ((TextView)object2).setText((CharSequence)object3);
                }
                object2 = new j(this, (PayModule)parcelable);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final void I0(TreasureStyleADialog treasureStyleADialog, PayModule object, View object2) {
        treasureStyleADialog.t0("typePay");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        Object object3 = "lottery";
        linkedHashMap.put("activity", (String)object3);
        object2 = treasureStyleADialog.getActivity();
        boolean bl = object2 instanceof AppCompatActivity;
        if (!bl) return;
        object2 = (AppCompatActivity)object2;
        Object object4 = object2;
        if (object2 == null) return;
        object2 = com.transsion.payment.lib.f.b;
        object3 = ((com.transsion.payment.lib.f$a)object2).a();
        if ((object = ((PayModule)object).getSkuId()) == null) {
            object = "";
        }
        TreasureStyleADialog$typePay$1$1$2$1$1 treasureStyleADialog$typePay$1$1$2$1$1 = new TreasureStyleADialog$typePay$1$1$2$1$1(treasureStyleADialog);
        int n8 = 148;
        com.transsion.payment.lib.f.f((com.transsion.payment.lib.f)object3, (AppCompatActivity)object4, (String)object, null, null, false, linkedHashMap, treasureStyleADialog$typePay$1$1$2$1$1, null, n8, null);
    }

    public static /* synthetic */ void n0(TreasureStyleADialog treasureStyleADialog, View view) {
        TreasureStyleADialog.G0(treasureStyleADialog, view);
    }

    public static /* synthetic */ Unit o0(TreasureAdView treasureAdView, TreasureStyleADialog treasureStyleADialog, boolean bl) {
        return TreasureStyleADialog.C0(treasureAdView, treasureStyleADialog, bl);
    }

    public static /* synthetic */ void p0(TreasureStyleADialog treasureStyleADialog, PayModule payModule, View view) {
        TreasureStyleADialog.I0(treasureStyleADialog, payModule, view);
    }

    public static /* synthetic */ void q0(TreasureStyleADialog treasureStyleADialog, View view) {
        TreasureStyleADialog.w0(treasureStyleADialog, view);
    }

    public static final /* synthetic */ void r0(TreasureStyleADialog treasureStyleADialog, String string2) {
        treasureStyleADialog.t0(string2);
    }

    public static final /* synthetic */ b s0(TreasureStyleADialog treasureStyleADialog) {
        return treasureStyleADialog.f;
    }

    private final void t0(String object) {
        Object object2 = this.getActivity();
        if (object2 != null) {
            HashMap<String, Object> hashMap = new HashMap<String, Object>();
            String string2 = "3_in_1";
            hashMap.put("dialog_name", string2);
            String string3 = "module_name";
            hashMap.put(string3, object);
            object = this.g;
            if (object == null || (object = ((MemberSceneType)((Object)object)).getValue()) == null) {
                object = "sceneType == null";
            }
            hashMap.put("source", object);
            object = hj.i.a;
            object2 = object2.getClass().getSimpleName();
            string3 = "getSimpleName(...)";
            Intrinsics.g(object2, string3);
            ((hj.i)object).p((String)object2, hashMap);
        }
    }

    private final void u0() {
        boolean bl = this.h;
        if (bl) {
            return;
        }
        this.h = bl = true;
        Object object = this.getActivity();
        if (object != null) {
            HashMap<String, Object> hashMap = new HashMap<String, Object>();
            String string2 = "3_in_1";
            hashMap.put("dialog_name", string2);
            Object object2 = this.g;
            if (object2 == null || (object2 = ((MemberSceneType)((Object)object2)).getValue()) == null) {
                object2 = "sceneType == null";
            }
            hashMap.put("source", object2);
            object2 = hj.i.a;
            object = object.getClass().getSimpleName();
            string2 = "getSimpleName(...)";
            Intrinsics.g(object, string2);
            ((hj.i)object2).r((String)object, hashMap);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void v0() {
        var1_1 = this.c;
        if (var1_1 != null && (var1_1 = var1_1.e) != null) {
            var2_2 = new h(this);
            var1_1.setOnClickListener((View.OnClickListener)var2_2);
        }
        if ((var1_1 = this.d) != null && (var1_1 = var1_1.getThreeInOnePopup()) != null && (var1_1 = var1_1.getModuleOrder()) != null) {
            var1_1 = ((Iterable)var1_1).iterator();
            block9: while (var3_3 = var1_1.hasNext()) {
                var2_2 = (String)var1_1.next();
                var4_4 = var2_2.hashCode();
                switch (var4_4) {
                    default: {
                        continue block9;
                    }
                    case 1733088935: {
                        var5_5 = "THREE_IN_ONE_MODULE_TYPE_OR";
lbl15:
                        // 2 sources

                        while (true) {
                            var2_2.equals(var5_5);
                            continue block9;
                            break;
                        }
                    }
                    case 1733088487: {
                        var5_5 = "THREE_IN_ONE_MODULE_TYPE_AD";
                        var3_3 = var2_2.equals(var5_5);
                        if (!var3_3) continue block9;
                        this.B0();
                        continue block9;
                    }
                    case -214437659: {
                        var5_5 = "THREE_IN_ONE_MODULE_TYPE_LOTTERY";
                        var3_3 = var2_2.equals(var5_5);
                        if (!var3_3) continue block9;
                        this.D0();
                        continue block9;
                    }
                    case -1141281069: {
                        var5_5 = "THREE_IN_ONE_MODULE_TYPE_UNSPECIFIED";
                        ** continue;
                    }
                    case -1334275730: {
                        var5_5 = "THREE_IN_ONE_MODULE_TYPE_LOTTERY_DISABLE";
                        var3_3 = var2_2.equals(var5_5);
                        if (!var3_3) continue block9;
                        this.E0();
                        continue block9;
                    }
                    case -1373222562: {
                        var5_5 = "THREE_IN_ONE_MODULE_TYPE_MEMBER";
                        var3_3 = var2_2.equals(var5_5);
                        if (!var3_3) continue block9;
                        this.F0();
                        continue block9;
                    }
                    case -2108817340: 
                }
                var5_5 = "THREE_IN_ONE_MODULE_TYPE_PAY";
                var3_3 = var2_2.equals(var5_5);
                if (!var3_3) continue;
                this.H0();
            }
        }
    }

    private static final void w0(TreasureStyleADialog treasureStyleADialog, View view) {
        treasureStyleADialog.t0("ivClose");
        treasureStyleADialog.dismissAllowingStateLoss();
    }

    public final TreasureStyleADialog A0(MemberSceneType memberSceneType) {
        this.g = memberSceneType;
        return this;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.c;
        if (object != null && (object = ((e)object).b) != null) {
            ((TreasureAdView)object).onDestroy();
        }
    }

    public void onResume() {
        super.onResume();
        this.u0();
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null) {
            string2 = null;
            ((Dialog)object2).setCancelable(false);
        }
        this.c = object = kk.e.a((View)object);
        this.v0();
    }

    public final TreasureStyleADialog x0(String string2) {
        this.e = string2;
        return this;
    }

    public final TreasureStyleADialog y0(b b9) {
        this.f = b9;
        return this;
    }

    public final TreasureStyleADialog z0(MemberCheckResult memberCheckResult) {
        this.d = memberCheckResult;
        return this;
    }
}

