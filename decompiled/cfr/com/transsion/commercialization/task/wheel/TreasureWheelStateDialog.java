/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.fragment.app.FragmentManager;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$font;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.task.wheel.i;
import com.transsion.commercialization.task.wheel.j;
import com.transsion.commercializationapi.R$string;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import kk.g;
import kotlin.jvm.internal.Intrinsics;
import ok.c;

public final class TreasureWheelStateDialog
extends BaseDialog {
    private g c;
    private LotteryDrawResultEntity$LotteryResultBean d;
    private boolean e;

    public TreasureWheelStateDialog() {
        int n8 = R$layout.dialog_treasure_wheel_state_layout;
        super(n8);
    }

    public static /* synthetic */ void n0(TreasureWheelStateDialog treasureWheelStateDialog, View view) {
        TreasureWheelStateDialog.s0(treasureWheelStateDialog, view);
    }

    public static /* synthetic */ void o0(TreasureWheelStateDialog treasureWheelStateDialog, View view) {
        TreasureWheelStateDialog.t0(treasureWheelStateDialog, view);
    }

    private final void p0(String object) {
        Object object2 = this.getActivity();
        if (object2 != null) {
            HashMap<String, String> hashMap = new HashMap<String, String>();
            String string2 = "lucky_wheel_result";
            hashMap.put("dialog_name", string2);
            hashMap.put("module_name", (String)object);
            object = hj.i.a;
            object2 = object2.getClass().getSimpleName();
            String string3 = "getSimpleName(...)";
            Intrinsics.g(object2, string3);
            ((hj.i)object).p((String)object2, hashMap);
        }
    }

    private final void q0() {
        boolean bl = this.e;
        if (bl) {
            return;
        }
        this.e = bl = true;
        Object object = this.getActivity();
        if (object != null) {
            HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("dialog_name", "lucky_wheel_result");
            hj.i i8 = hj.i.a;
            object = object.getClass().getSimpleName();
            String string2 = "getSimpleName(...)";
            Intrinsics.g(object, string2);
            i8.r((String)object, hashMap);
        }
    }

    private final void r0() {
        Object object;
        int n8;
        Object object2 = ok.c.a;
        Object object3 = this.getClassTag();
        Object object4 = this.d;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(" --> render() --> target = ");
        ((StringBuilder)object5).append(object4);
        object3 = ((StringBuilder)object5).toString();
        ((c)object2).c((String)object3);
        object2 = this.c;
        if (object2 != null && (object2 = ((g)object2).c) != null) {
            object3 = new i(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object2 = this.c) != null && (object2 = ((g)object2).n) != null) {
            object3 = new j(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        object2 = this.d;
        object3 = null;
        if (object2 != null && (object2 = ((LotteryDrawResultEntity$LotteryResultBean)object2).getPrice()) != null) {
            object2 = ((LotteryUserActivityInfoPriceBean)object2).getPriceType();
        } else {
            n8 = 0;
            object2 = null;
        }
        object4 = "THANK_YOU";
        n8 = Intrinsics.c(object2, object4);
        if (n8 != 0) {
            int n9;
            object2 = this.getContext();
            if (object2 != null) {
                int n10;
                object4 = this.c;
                if (object4 != null && (object4 = ((g)object4).k) != null) {
                    n10 = R$string.treasure_don_not_give_up_more_amazing_prizes_are_waiting_for_you;
                    object5 = b.getString((Context)object2, n10);
                    ((TextView)object4).setText((CharSequence)object5);
                }
                if ((object4 = this.c) != null && (object4 = ((g)object4).i) != null) {
                    n10 = R$string.treasure_view_more_prizes;
                    object5 = b.getString((Context)object2, n10);
                    ((TextView)object4).setText((CharSequence)object5);
                }
                if ((object4 = this.c) != null && (object4 = ((g)object4).j) != null) {
                    n10 = R$string.treasure_so_close;
                    object2 = b.getString((Context)object2, n10);
                    ((TextView)object4).setText((CharSequence)object2);
                }
            }
            if ((object2 = this.c) != null && (object2 = ((g)object2).b) != null) {
                n9 = 8;
                ((View)object2).setVisibility(n9);
            }
            object2 = this.c;
            n9 = 4;
            if (object2 != null && (object2 = ((g)object2).d) != null) {
                ((View)object2).setVisibility(n9);
            }
            if ((object2 = this.c) != null && (object2 = ((g)object2).e) != null) {
                ((View)object2).setVisibility(n9);
            }
        } else {
            object = this.getContext();
            if (object != null) {
                object5 = ui.c.a;
                n8 = R$string.treasure_you_have_just_won_a;
                String string2 = b.getString((Context)object, n8);
                object2 = "getString(...)";
                Intrinsics.g(string2, (String)object2);
                int n11 = R$font.mulish_bold;
                n8 = R$color.white_80;
                n8 = b.getColor((Context)object, n8);
                int n12 = R$color.white;
                n12 = b.getColor((Context)object, n12);
                Object object6 = this.d;
                object6 = object6 != null && (object6 = ((LotteryDrawResultEntity$LotteryResultBean)object6).getPrice()) != null ? ((LotteryUserActivityInfoPriceBean)object6).getName() : null;
                CharSequence charSequence = new StringBuilder();
                String string3 = "  ";
                charSequence.append(string3);
                charSequence.append((String)object6);
                charSequence = charSequence.toString();
                int n13 = R$font.mulish_regular;
                object6 = n8;
                Integer n14 = n12;
                object2 = ((ui.c)object5).c((Context)object, string2, n11, (Integer)object6, (String)charSequence, n13, n14);
                object4 = this.c;
                if (object4 != null && (object4 = ((g)object4).k) != null) {
                    ((TextView)object4).setText((CharSequence)object2);
                }
            }
        }
        if ((object2 = this.c) != null && (object2 = ((g)object2).f) != null) {
            object4 = f.a;
            object5 = ((View)object2).getContext();
            object = "getContext(...)";
            Intrinsics.g(object5, (String)object);
            object4 = ((f$a)object4).m((Context)object5);
            object5 = this.d;
            if (object5 != null && (object5 = ((LotteryDrawResultEntity$LotteryResultBean)object5).getPrice()) != null) {
                object3 = ((LotteryUserActivityInfoPriceBean)object5).getImgUrl();
            }
            object3 = ((f$b)object4).g((String)object3);
            ((f$b)object3).d((ImageView)object2);
        }
    }

    private static final void s0(TreasureWheelStateDialog treasureWheelStateDialog, View object) {
        treasureWheelStateDialog.p0("close");
        object = treasureWheelStateDialog.getParentFragmentManager();
        Bundle bundle = new Bundle();
        ((FragmentManager)object).F1("treasure_wheel_result_dismissed", bundle);
        treasureWheelStateDialog.dismissAllowingStateLoss();
    }

    private static final void t0(TreasureWheelStateDialog treasureWheelStateDialog, View object) {
        boolean bl;
        object = TheRouter.c("/rewards/center");
        String string2 = "source";
        object = ((Navigator)object).K(string2, "TreasureWheelStateDialog");
        int n8 = 3;
        String string3 = null;
        Navigator.x((Navigator)object, null, null, n8, null);
        object = treasureWheelStateDialog.d;
        if (object != null && (object = ((LotteryDrawResultEntity$LotteryResultBean)object).getPrice()) != null) {
            string3 = ((LotteryUserActivityInfoPriceBean)object).getPriceType();
        }
        if (bl = Intrinsics.c(string3, object = "THANK_YOU")) {
            object = "view_more_prizes";
            treasureWheelStateDialog.p0((String)object);
        } else {
            object = "claim_now";
            treasureWheelStateDialog.p0((String)object);
        }
        treasureWheelStateDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onResume() {
        super.onResume();
        this.q0();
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
        com.transsion.commercialization.pslink.f.a.f();
        object2 = this.getDialog();
        if (object2 != null) {
            n8 = 0;
            string2 = null;
            ((Dialog)object2).setCancelable(false);
        }
        this.c = object = g.a((View)object);
        this.r0();
    }

    public final TreasureWheelStateDialog u0(LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean) {
        this.d = lotteryDrawResultEntity$LotteryResultBean;
        return this;
    }
}

