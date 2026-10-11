/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.ToastUtils;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryUserActivityHighlightTextTitleBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoEntity;
import com.transsion.bean.lottery.LotteryUserActivityTitleBean;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.task.treasure.b;
import com.transsion.commercialization.task.wheel.LuckyWheelView;
import com.transsion.commercialization.task.wheel.TreasureWheelDialog$a;
import com.transsion.commercialization.task.wheel.TreasureWheelDialog$lotteryDraw$1;
import com.transsion.commercialization.task.wheel.e;
import com.transsion.commercialization.task.wheel.f;
import com.transsion.commercialization.task.wheel.g;
import com.transsion.commercialization.task.wheel.h;
import com.transsion.wrapperad.R$drawable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import nh.m;
import ok.c;

public final class TreasureWheelDialog
extends BaseDialog {
    private LotteryUserActivityInfoEntity c;
    private kk.f d;
    private final Lazy e;
    private boolean f;

    public TreasureWheelDialog() {
        int n8 = R$layout.dialog_treasure_wheel_layout;
        super(n8);
        Object object = new h();
        this.e = object = LazyKt.b((Function0)object);
    }

    private final void A0() {
        float f9;
        int n8;
        Object object = ok.c.a;
        Object object2 = this.getClassTag();
        List list2 = this.c;
        int n9 = 0;
        Object object3 = null;
        list2 = list2 != null ? ((LotteryUserActivityInfoEntity)((Object)list2)).getPriceItems() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object2);
        charSequence.append(" --> render() --> priceItems = ");
        charSequence.append(list2);
        object2 = charSequence.toString();
        ((c)object).a((String)object2);
        object = this.d;
        if (object != null && (object = ((kk.f)object).c) != null) {
            object2 = this.c;
            if (object2 != null) {
                object3 = ((LotteryUserActivityInfoEntity)object2).getPriceItems();
            }
            ((LuckyWheelView)object).setWheelItems((List)object3);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).c) != null) {
            n8 = R$drawable.treasure_wheel_center_indicator;
            ((LuckyWheelView)object).setCenterIndicator(n8);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).c) != null) {
            n8 = 1101004800;
            f9 = 20.0f;
            ((LuckyWheelView)object).setStartAngularSpeed(f9);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).c) != null) {
            n8 = 0x3EE66666;
            f9 = 0.45f;
            ((LuckyWheelView)object).setImageSizeRatio(f9);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).c) != null) {
            n8 = 1059481190;
            f9 = 0.65f;
            ((LuckyWheelView)object).setImageRadiusRatio(f9);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).c) != null) {
            object2 = new TreasureWheelDialog$a(this);
            ((LuckyWheelView)object).setOnWheelStateListener((e)object2);
        }
        object = ui.c.a;
        object2 = this.c;
        list2 = "";
        if (object2 == null || (object2 = ((LotteryUserActivityInfoEntity)object2).getTitle()) == null || (object2 = ((LotteryUserActivityTitleBean)object2).getFirstTitle()) == null || (object2 = ((LotteryUserActivityHighlightTextTitleBean)object2).getText()) == null) {
            object2 = list2;
        }
        if ((object3 = this.c) == null || (object3 = ((LotteryUserActivityInfoEntity)object3).getTitle()) == null || (object3 = ((LotteryUserActivityTitleBean)object3).getFirstTitle()) == null || (object3 = ((LotteryUserActivityHighlightTextTitleBean)object3).getHighlightText()) == null) {
            object3 = list2;
        }
        charSequence = "#59D440";
        int n10 = Color.parseColor((String)charSequence);
        object2 = ((ui.c)object).a((String)object2, (String)object3, n10);
        object3 = this.d;
        if (object3 != null && (object3 = ((kk.f)object3).f) != null) {
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object2 = this.c) == null || (object2 = ((LotteryUserActivityInfoEntity)object2).getTitle()) == null || (object2 = ((LotteryUserActivityTitleBean)object2).getSecondTitle()) == null || (object2 = ((LotteryUserActivityHighlightTextTitleBean)object2).getText()) == null) {
            object2 = list2;
        }
        if ((object3 = this.c) != null && (object3 = ((LotteryUserActivityInfoEntity)object3).getTitle()) != null && (object3 = ((LotteryUserActivityTitleBean)object3).getSecondTitle()) != null && (object3 = ((LotteryUserActivityHighlightTextTitleBean)object3).getHighlightText()) != null) {
            list2 = object3;
        }
        object3 = "#94DA02";
        n9 = Color.parseColor((String)object3);
        charSequence = "#FFFFFF";
        n10 = Color.parseColor((String)charSequence);
        object = ((ui.c)object).b((String)object2, (String)((Object)list2), n9, n10);
        object2 = this.d;
        if (object2 != null && (object2 = ((kk.f)object2).g) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).e) != null) {
            object2 = new f(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((kk.f)object).b) != null) {
            object2 = new g(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void B0(TreasureWheelDialog object, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            ToastUtils.r(R$string.no_network);
            object2 = ok.c.a;
            object = ((BaseDialog)object).getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> lotteryDraw() --> \u65e0\u7f51\u7edc\u76f4\u63a5\u62d2\u7edd\u64cd\u4f5c");
            object = stringBuilder.toString();
            ((c)object2).a((String)object);
            return;
        }
        object = ((TreasureWheelDialog)object).d;
        if (object != null && (object = ((kk.f)object).c) != null) {
            ((LuckyWheelView)object).startIndicator();
        }
    }

    private static final void C0(TreasureWheelDialog treasureWheelDialog, View view) {
        treasureWheelDialog.v0("close");
        treasureWheelDialog.dismissAllowingStateLoss();
    }

    public static /* synthetic */ void n0(TreasureWheelDialog treasureWheelDialog, View view) {
        TreasureWheelDialog.B0(treasureWheelDialog, view);
    }

    public static /* synthetic */ b o0() {
        return TreasureWheelDialog.y0();
    }

    public static /* synthetic */ void p0(TreasureWheelDialog treasureWheelDialog, View view) {
        TreasureWheelDialog.C0(treasureWheelDialog, view);
    }

    public static final /* synthetic */ void q0(TreasureWheelDialog treasureWheelDialog, String string2) {
        treasureWheelDialog.v0(string2);
    }

    public static final /* synthetic */ kk.f r0(TreasureWheelDialog treasureWheelDialog) {
        return treasureWheelDialog.d;
    }

    public static final /* synthetic */ b s0(TreasureWheelDialog treasureWheelDialog) {
        return treasureWheelDialog.x0();
    }

    public static final /* synthetic */ LotteryUserActivityInfoEntity t0(TreasureWheelDialog treasureWheelDialog) {
        return treasureWheelDialog.c;
    }

    public static final /* synthetic */ void u0(TreasureWheelDialog treasureWheelDialog) {
        treasureWheelDialog.z0();
    }

    private final void v0(String object) {
        Object object2 = this.getActivity();
        if (object2 != null) {
            HashMap<String, String> hashMap = new HashMap<String, String>();
            String string2 = "lucky_wheel";
            hashMap.put("dialog_name", string2);
            hashMap.put("module_name", (String)object);
            object = hj.i.a;
            object2 = object2.getClass().getSimpleName();
            String string3 = "getSimpleName(...)";
            Intrinsics.g(object2, string3);
            ((hj.i)object).p((String)object2, hashMap);
        }
    }

    private final void w0() {
        boolean bl = this.f;
        if (bl) {
            return;
        }
        this.f = bl = true;
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object = this.getActivity();
        if (object != null) {
            hashMap.put("dialog_name", "lucky_wheel");
            hj.i i8 = hj.i.a;
            object = object.getClass().getSimpleName();
            String string2 = "getSimpleName(...)";
            Intrinsics.g(object, string2);
            i8.r((String)object, hashMap);
        }
    }

    private final b x0() {
        return (b)this.e.getValue();
    }

    private static final b y0() {
        return (b)zg.c.e.a().h(b.class);
    }

    private final void z0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        TreasureWheelDialog$lotteryDraw$1 treasureWheelDialog$lotteryDraw$1 = new TreasureWheelDialog$lotteryDraw$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, treasureWheelDialog$lotteryDraw$1, 3, null);
    }

    public final TreasureWheelDialog D0(LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity) {
        this.c = lotteryUserActivityInfoEntity;
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onResume() {
        super.onResume();
        this.w0();
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = -1;
            int n9 = -2;
            ((Window)object2).setLayout(n8, n9);
        }
        if ((object2 = this.getDialog()) != null) {
            n8 = 0;
            string2 = null;
            ((Dialog)object2).setCancelable(false);
        }
        this.d = object = kk.f.a((View)object);
        this.A0();
    }
}

