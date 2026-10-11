package com.transsion.commercialization.task.wheel;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.b;
import androidx.fragment.app.FragmentActivity;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$font;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryDrawResultEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean;
import com.transsion.commercialization.R$layout;
import com.transsion.commercializationapi.R$string;
import ej.f;
import hj.i;
import java.util.HashMap;
import kk.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ok.c;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/transsion/commercialization/task/wheel/TreasureWheelStateDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "r0", "q0", "", "moduleName", "p0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;", "target", "u0", "(Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;)Lcom/transsion/commercialization/task/wheel/TreasureWheelStateDialog;", "Lkk/g;", "c", "Lkk/g;", "bind", "d", "Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;", "", "e", "Z", "isDisplayed", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TreasureWheelStateDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private g f53164c;

    /* renamed from: d  reason: collision with root package name */
    private LotteryDrawResultEntity.LotteryResultBean f53165d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f53166e;

    public TreasureWheelStateDialog() {
        super(R$layout.dialog_treasure_wheel_state_layout);
    }

    private final void p0(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("dialog_name", "lucky_wheel_result");
            hashMap.put("module_name", str);
            i iVar = i.f61672a;
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            iVar.p(simpleName, hashMap);
        }
    }

    private final void q0() {
        if (!this.f53166e) {
            this.f53166e = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_name", "lucky_wheel_result");
                i iVar = i.f61672a;
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                iVar.r(simpleName, hashMap);
            }
        }
    }

    private final void r0() {
        String str;
        AppCompatImageView appCompatImageView;
        LotteryUserActivityInfoPriceBean price;
        String str2;
        TextView textView;
        LotteryUserActivityInfoPriceBean price2;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        LotteryUserActivityInfoPriceBean price3;
        FrameLayout frameLayout;
        AppCompatImageView appCompatImageView5;
        c.f62876a.c(getClassTag() + " --> render() --> target = " + this.f53165d);
        g gVar = this.f53164c;
        if (!(gVar == null || (appCompatImageView5 = gVar.f62354c) == null)) {
            appCompatImageView5.setOnClickListener(new i(this));
        }
        g gVar2 = this.f53164c;
        if (!(gVar2 == null || (frameLayout = gVar2.f62365n) == null)) {
            frameLayout.setOnClickListener(new j(this));
        }
        LotteryDrawResultEntity.LotteryResultBean lotteryResultBean = this.f53165d;
        String str3 = null;
        if (lotteryResultBean == null || (price3 = lotteryResultBean.getPrice()) == null) {
            str = null;
        } else {
            str = price3.getPriceType();
        }
        if (Intrinsics.c(str, "THANK_YOU")) {
            Context context = getContext();
            if (context != null) {
                g gVar3 = this.f53164c;
                if (!(gVar3 == null || (textView4 = gVar3.f62362k) == null)) {
                    textView4.setText(b.getString(context, R$string.treasure_don_not_give_up_more_amazing_prizes_are_waiting_for_you));
                }
                g gVar4 = this.f53164c;
                if (!(gVar4 == null || (textView3 = gVar4.f62360i) == null)) {
                    textView3.setText(b.getString(context, R$string.treasure_view_more_prizes));
                }
                g gVar5 = this.f53164c;
                if (!(gVar5 == null || (textView2 = gVar5.f62361j) == null)) {
                    textView2.setText(b.getString(context, R$string.treasure_so_close));
                }
            }
            g gVar6 = this.f53164c;
            if (!(gVar6 == null || (appCompatImageView4 = gVar6.f62353b) == null)) {
                appCompatImageView4.setVisibility(8);
            }
            g gVar7 = this.f53164c;
            if (!(gVar7 == null || (appCompatImageView3 = gVar7.f62355d) == null)) {
                appCompatImageView3.setVisibility(4);
            }
            g gVar8 = this.f53164c;
            if (!(gVar8 == null || (appCompatImageView2 = gVar8.f62356e) == null)) {
                appCompatImageView2.setVisibility(4);
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                ui.c cVar = ui.c.f63752a;
                String string = b.getString(context2, R$string.treasure_you_have_just_won_a);
                Intrinsics.g(string, "getString(...)");
                int i11 = R$font.mulish_bold;
                int color = b.getColor(context2, R$color.white_80);
                int color2 = b.getColor(context2, R$color.white);
                LotteryDrawResultEntity.LotteryResultBean lotteryResultBean2 = this.f53165d;
                if (lotteryResultBean2 == null || (price2 = lotteryResultBean2.getPrice()) == null) {
                    str2 = null;
                } else {
                    str2 = price2.getName();
                }
                SpannableString c11 = cVar.c(context2, string, i11, Integer.valueOf(color), "  " + str2, R$font.mulish_regular, Integer.valueOf(color2));
                g gVar9 = this.f53164c;
                if (!(gVar9 == null || (textView = gVar9.f62362k) == null)) {
                    textView.setText(c11);
                }
            }
        }
        g gVar10 = this.f53164c;
        if (gVar10 != null && (appCompatImageView = gVar10.f62357f) != null) {
            f.a aVar = f.f61182a;
            Context context3 = appCompatImageView.getContext();
            Intrinsics.g(context3, "getContext(...)");
            f.b m11 = aVar.m(context3);
            LotteryDrawResultEntity.LotteryResultBean lotteryResultBean3 = this.f53165d;
            if (!(lotteryResultBean3 == null || (price = lotteryResultBean3.getPrice()) == null)) {
                str3 = price.getImgUrl();
            }
            m11.g(str3).d(appCompatImageView);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(TreasureWheelStateDialog treasureWheelStateDialog, View view) {
        treasureWheelStateDialog.p0("close");
        treasureWheelStateDialog.getParentFragmentManager().F1("treasure_wheel_result_dismissed", new Bundle());
        treasureWheelStateDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void t0(TreasureWheelStateDialog treasureWheelStateDialog, View view) {
        LotteryUserActivityInfoPriceBean price;
        String str = null;
        Navigator.x(TheRouter.c("/rewards/center").K(EventConstants.KEY_SOURCE, "TreasureWheelStateDialog"), (Context) null, (bg.c) null, 3, (Object) null);
        LotteryDrawResultEntity.LotteryResultBean lotteryResultBean = treasureWheelStateDialog.f53165d;
        if (!(lotteryResultBean == null || (price = lotteryResultBean.getPrice()) == null)) {
            str = price.getPriceType();
        }
        if (Intrinsics.c(str, "THANK_YOU")) {
            treasureWheelStateDialog.p0("view_more_prizes");
        } else {
            treasureWheelStateDialog.p0("claim_now");
        }
        treasureWheelStateDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onResume() {
        super.onResume();
        q0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(-1, -2);
        }
        com.transsion.commercialization.pslink.f.f53022a.f();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        this.f53164c = g.a(view);
        r0();
    }

    public final TreasureWheelStateDialog u0(LotteryDrawResultEntity.LotteryResultBean lotteryResultBean) {
        this.f53165d = lotteryResultBean;
        return this;
    }
}
