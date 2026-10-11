/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.view.WindowCompat;
import com.gyf.immersionbar.h;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.promotion.MemberRetentionDialog$a;
import com.transsion.member.promotion.MemberRetentionDialog$b;
import com.transsion.member.promotion.i;
import com.transsion.member.promotion.k;
import com.transsion.member.promotion.l;
import com.transsion.member.promotion.m;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import java.util.Arrays;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import ti.n;
import ym.a;

public final class MemberRetentionDialog
extends BaseDialog {
    public static final MemberRetentionDialog$a j;
    public static final int k;
    private wm.l c;
    private SkuPromotionItem d;
    private Function0 e;
    private Function0 f;
    private boolean g;
    private CountDownTimer h;
    private String i;

    static {
        MemberRetentionDialog$a memberRetentionDialog$a;
        j = memberRetentionDialog$a = new MemberRetentionDialog$a(null);
        k = 8;
    }

    public MemberRetentionDialog() {
        int n8 = R$layout.dialog_member_retention;
        super(n8);
        this.i = "";
    }

    private final void D0(long l8) {
        int n8 = 1;
        l8 = (l8 + 999L) / 1000L;
        long l9 = 3600L;
        long l10 = RangesKt.j(l8 / l9, 99);
        l9 = l8 % l9;
        long l11 = 60;
        l9 /= l11;
        l8 %= l11;
        wm.l l12 = this.c;
        if (l12 != null) {
            TextView textView = l12.h;
            Object object = Long.valueOf(l10);
            Object object2 = new Object[n8];
            object2[0] = object;
            object = Arrays.copyOf(object2, n8);
            object2 = "%02d";
            object = String.format((String)object2, (Object[])object);
            String string2 = "format(...)";
            Intrinsics.g(object, string2);
            textView.setText((CharSequence)object);
            object = l12.j;
            Object object3 = Long.valueOf(l9);
            Object[] objectArray = new Object[n8];
            objectArray[0] = object3;
            object3 = Arrays.copyOf(objectArray, n8);
            object3 = String.format((String)object2, (Object[])object3);
            Intrinsics.g(object3, string2);
            ((TextView)object).setText((CharSequence)object3);
            object3 = l12.n;
            Object object4 = Long.valueOf(l8);
            Object[] objectArray2 = new Object[n8];
            objectArray2[0] = object4;
            object4 = Arrays.copyOf(objectArray2, n8);
            object4 = String.format((String)object2, object4);
            Intrinsics.g(object4, string2);
            ((TextView)object3).setText((CharSequence)object4);
        }
    }

    public static /* synthetic */ void n0(MemberRetentionDialog memberRetentionDialog, View view) {
        MemberRetentionDialog.x0(memberRetentionDialog, view);
    }

    public static /* synthetic */ void o0(MemberRetentionDialog memberRetentionDialog, View view) {
        MemberRetentionDialog.w0(memberRetentionDialog, view);
    }

    public static final /* synthetic */ void p0(MemberRetentionDialog memberRetentionDialog) {
        memberRetentionDialog.v0();
    }

    public static final /* synthetic */ void q0(MemberRetentionDialog memberRetentionDialog, CountDownTimer countDownTimer) {
        memberRetentionDialog.h = countDownTimer;
    }

    public static final /* synthetic */ void r0(MemberRetentionDialog memberRetentionDialog, long l8) {
        memberRetentionDialog.D0(l8);
    }

    private final void s0() {
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.h = null;
    }

    private final String t0() {
        int n8;
        Object object = this.d;
        if (object != null && (object = ((SkuPromotionItem)object).getSku()) != null && (object = ((SkuPromotionSku)object).getVipLevel()) != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        object = n8 != n9 ? (n8 != (n9 = 2) ? "" : "pro_semi") : "basic_semi";
        return object;
    }

    private final void u0(Window object) {
        WindowCompat.setDecorFitsSystemWindows((Window)object, false);
        ((Window)object).addFlags(-1 << -1);
        ((Window)object).clearFlags(0xC000000);
        ((Window)object).setStatusBarColor(0);
        ((Window)object).setNavigationBarColor(0);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            com.gyf.immersionbar.h.a((Window)object, false);
            com.cloud.tmc.miniapp.dialog.l.a((Window)object, false);
        }
        n8 = -1;
        ((Window)object).setLayout(n8, n8);
        ((Window)object).setGravity(0x800033);
        Object object2 = new ColorDrawable(0);
        ((Window)object).setBackgroundDrawable((Drawable)object2);
        object2 = ((Window)object).getAttributes();
        ((WindowManager.LayoutParams)object2).dimAmount = 0.7f;
        ((Window)object).setAttributes((WindowManager.LayoutParams)object2);
        ((Window)object).addFlags(2);
        object = ((Window)object).getDecorView();
        object2 = new ColorDrawable(0);
        ((View)object).setBackground((Drawable)object2);
        ((View)object).setPadding(0, 0, 0, 0);
        n9 = object instanceof ViewGroup;
        Object object3 = null;
        if (n9 != 0) {
            object2 = object;
            object2 = (ViewGroup)object;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            ((ViewGroup)object2).setClipToPadding(false);
        }
        if ((object = ((View)object).findViewById(n9 = 0x1020002)) != null) {
            object2 = new ColorDrawable(0);
            ((View)object).setBackground((Drawable)object2);
            object2 = ((View)object).getParent();
            boolean bl = object2 instanceof View;
            if (bl) {
                object2 = (View)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 != null) {
                ColorDrawable colorDrawable = new ColorDrawable(0);
                ((View)object2).setBackground(colorDrawable);
            }
            ((View)object).setPadding(0, 0, 0, 0);
            object2 = ((View)object).getLayoutParams();
            if (object2 != null) {
                ((ViewGroup.LayoutParams)object2).height = n8;
            } else {
                n9 = 0;
                object2 = null;
            }
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        if ((object = this.getView()) != null) {
            object2 = new ColorDrawable(0);
            ((View)object).setBackground((Drawable)object2);
            object2 = ((View)object).getLayoutParams();
            if (object2 != null) {
                ((ViewGroup.LayoutParams)object2).height = n8;
                object3 = object2;
            }
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
            ((View)object).setPadding(0, 0, 0, 0);
        }
    }

    private final void v0() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isRemoving())) {
            this.dismissAllowingStateLoss();
        }
    }

    private static final void w0(MemberRetentionDialog memberRetentionDialog, View view) {
        i i8 = com.transsion.member.promotion.i.a;
        Context context = memberRetentionDialog.getContext();
        SkuPromotionItem skuPromotionItem = memberRetentionDialog.d;
        String string2 = memberRetentionDialog.t0();
        String string3 = memberRetentionDialog.i;
        i8.f(context, skuPromotionItem, "membership_retention_popup", string2, "membership_retention_popup", string3, null, null);
    }

    private static final void x0(MemberRetentionDialog memberRetentionDialog, View view) {
        memberRetentionDialog.v0();
    }

    private final void y0() {
        m m8;
        int n8;
        this.s0();
        Object object = this.d;
        if (object != null && (object = ((SkuPromotionItem)object).getPromotionContent()) != null && (object = ((SkuPromotionContent)object).getCountdownHours()) != null) {
            n8 = (Integer)object;
            m8 = null;
            n8 = RangesKt.f(n8, 0);
        } else {
            n8 = 12;
        }
        m8 = m.a;
        long l8 = m8.a();
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 <= 0) {
            this.D0(l9);
            return;
        }
        long l11 = n8;
        long l12 = 3600000L;
        l8 += (l11 *= l12);
        l11 = System.currentTimeMillis();
        long l13 = RangesKt.g(l8 -= l11, l9);
        this.D0(l13);
        long l14 = l13 == l9 ? 0 : (l13 < l9 ? -1 : 1);
        if (l14 == false) {
            a$a.f(lg.a.a, "premium_discount", "MemberRetentionDialog --> renderCountdown() --> \u5f39\u7a97\u91cd\u65b0\u6253\u5f00\u65f6\u82e5\u6d3b\u52a8\u5df2\u5230\u671f\uff0c\u65e0\u9700\u5c55\u793a 00:00:00\uff0c\u76f4\u63a5\u5173\u95ed\u3002", false, 4, null);
            this.v0();
            return;
        }
        MemberRetentionDialog$b memberRetentionDialog$b = new MemberRetentionDialog$b(l13, this);
        this.h = object = memberRetentionDialog$b.start();
    }

    /*
     * Unable to fully structure code
     */
    private final void z0() {
        var1_1 = this.c;
        if (var1_1 == null) {
            return;
        }
        var2_2 = this.d;
        if (var2_2 == null) {
            return;
        }
        var3_3 = var2_2.getSku();
        var4_4 = "";
        if (var3_3 != null && (var5_5 = var3_3.getDiscountPrice()) != null) {
            var6_6 = var5_5.doubleValue();
            var8_7 = var1_1.f;
            var9_8 = var3_3.getCurrencySymbol();
            if (var9_8 == null) {
                var9_8 = var4_4;
            }
            var10_9 = new StringBuilder();
            var10_9.append((String)var9_8);
            var10_9.append(var6_6);
            var5_5 = var10_9.toString();
            var8_7.setText((CharSequence)var5_5);
            var9_8 = a.a;
            var10_9 = var1_1.f;
            var5_5 = "tvDiscountPrice";
            Intrinsics.g(var10_9, (String)var5_5);
            var11_10 = 14;
            var12_11 = 0;
            var13_12 = null;
            var14_13 = null;
            var15_14 = 0;
            a.b((a)var9_8, (TextView)var10_9, 0, 0, 0, var11_10, null);
        }
        var5_5 = var1_1.o;
        var2_2 = var2_2.getPromotionContent();
        var16_15 = null;
        if (var2_2 != null) {
            var2_2 = var2_2.getTitle();
        } else {
            var17_16 = 0;
            var2_2 = null;
        }
        var5_5.setText((CharSequence)var2_2);
        if (var3_3 != null) {
            var2_2 = var3_3.getDescription();
        } else {
            var17_16 = 0;
            var2_2 = null;
        }
        if (var2_2 == null) {
            var2_2 = var4_4;
        }
        if (var19_18 = StringsKt.q0((CharSequence)(var9_8 = StringsKt.h1((String)var2_2, (String)(var5_5 = "/"), null, var18_17 = 2, null)))) {
            var20_19 = 0;
            var9_8 = null;
        }
        if (var9_8 == null) {
            if (var3_3 == null || (var9_8 = var3_3.getFormattedPrice()) == null || (var19_18 = StringsKt.q0((CharSequence)var9_8))) {
                var20_19 = 0;
                var9_8 = null;
            }
            if (var9_8 == null) {
                if (var3_3 != null && (var9_8 = var3_3.getPrice()) != null) {
                    var21_20 = var9_8.doubleValue();
                    var13_12 = var3_3.getCurrencySymbol();
                    if (var13_12 == null) {
                        var13_12 = var4_4;
                    }
                    var14_13 = new StringBuilder();
                    var14_13.append((String)var13_12);
                    var14_13.append(var21_20);
                    var9_8 = var14_13.toString();
                } else {
                    var20_19 = 0;
                    var9_8 = null;
                }
            }
        }
        var10_9 = var1_1.k;
        var13_12 = var9_8 == null ? var4_4 : var9_8;
        var10_9.setText((CharSequence)var13_12);
        Intrinsics.e(var10_9);
        var12_11 = 1;
        var14_13 = null;
        if (var9_8 != null && (var20_19 = StringsKt.q0((CharSequence)var9_8)) == 0) {
            var20_19 = 0;
            var9_8 = null;
        } else {
            var20_19 = var12_11;
        }
        var15_14 = 8;
        if (var20_19 == 0) {
            var20_19 = 0;
            var9_8 = null;
        } else {
            var20_19 = var15_14;
        }
        var10_9.setVisibility(var20_19);
        var20_19 = var10_9.getPaintFlags() | 16;
        var10_9.setPaintFlags(var20_19);
        var2_2 = StringsKt.Z0((String)var2_2, (String)var5_5, var4_4);
        var9_8 = var1_1.d;
        var19_18 = StringsKt.q0((CharSequence)var2_2);
        if (!var19_18) {
            var10_9 = var2_2;
        } else {
            var19_18 = false;
            var10_9 = null;
        }
        if (var10_9 != null) {
            var23_21 = new StringBuilder();
            var23_21.append((String)var5_5);
            var23_21.append((String)var10_9);
            var5_5 = var23_21.toString();
        } else {
            var24_22 = 0;
            var5_5 = null;
        }
        if (var5_5 == null) {
            var5_5 = var4_4;
        }
        var9_8.setText((CharSequence)var5_5);
        Intrinsics.e(var9_8);
        var17_16 = StringsKt.q0((CharSequence)var2_2);
        if (var17_16 == 0) {
            var15_14 = 0;
        }
        var9_8.setVisibility(var15_14);
        if (var3_3 != null && (var2_2 = var3_3.getDiscountRate()) != null) {
            var17_16 = var2_2.intValue();
            var3_3 = var1_1.e;
            var5_5 = new StringBuilder();
            var9_8 = "-";
            var5_5.append((String)var9_8);
            var5_5.append(var17_16);
            var5_5.append("%");
            var2_2 = var5_5.toString();
            var3_3.setText((CharSequence)var2_2);
        }
        if ((var2_2 = this.d) != null && (var2_2 = var2_2.getSku()) != null) {
            var2_2 = var2_2.getVipLevel();
        } else {
            var17_16 = 0;
            var2_2 = null;
        }
        if (var2_2 != null && (var25_23 = var2_2.intValue()) == var12_11) {
            var17_16 = R$string.member_promotion_vip_basic;
            var4_4 = this.getString(var17_16);
        } else if (var2_2 != null && (var17_16 = var2_2.intValue()) == var18_17) {
            var17_16 = R$string.member_promotion_vip_tv_pro;
            var4_4 = this.getString(var17_16);
        }
        Intrinsics.e(var4_4);
        var2_2 = this.d;
        if (var2_2 == null || (var2_2 = var2_2.getSku()) == null || (var2_2 = var2_2.getDurationCount()) == null || (var25_23 = (int)StringsKt.q0((CharSequence)var2_2)) != 0) {
            var17_16 = 0;
            var2_2 = null;
        }
        var3_3 = this.d;
        if (var3_3 == null || (var3_3 = var3_3.getSku()) == null || (var3_3 = var3_3.getDurationUnitDesc()) == null) ** GOTO lbl-1000
        var24_22 = StringsKt.q0((CharSequence)var3_3);
        if (var24_22 != 0) {
            var25_23 = 0;
            var3_3 = null;
        }
        if (var3_3 != null) {
            var24_22 = var3_3.length();
            if (var24_22 > 0) {
                var24_22 = Character.toUpperCase(var3_3.charAt(0));
                var3_3 = var3_3.substring(var12_11);
                Intrinsics.g(var3_3, "substring(...)");
                var8_7 = new StringBuilder();
                var8_7.append((char)var24_22);
                var8_7.append((String)var3_3);
                var3_3 = var8_7.toString();
            }
        } else lbl-1000:
        // 2 sources

        {
            var25_23 = 0;
            var3_3 = null;
        }
        var1_1 = var1_1.l;
        var24_22 = StringsKt.q0(var4_4);
        if (var24_22 == 0) {
            var16_15 = var4_4;
        }
        var3_3 = var2_2 = CollectionsKt.p(new String[]{var2_2, var3_3, "Premium", var16_15});
        var2_2 = CollectionsKt.s0((Iterable)var2_2, " ", null, null, 0, null, null, 62, null);
        var1_1.setText((CharSequence)var2_2);
        this.y0();
    }

    public final MemberRetentionDialog A0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.f = function0;
        return this;
    }

    public final MemberRetentionDialog B0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.e = function0;
        return this;
    }

    public final MemberRetentionDialog C0(SkuPromotionItem skuPromotionItem) {
        this.d = skuPromotionItem;
        this.z0();
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        if (bundle != null) {
            this.v0();
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            this.u0(window);
        }
        return object;
    }

    public void onDestroyView() {
        this.s0();
        this.c = null;
        super.onDestroyView();
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        this.s0();
        super.onDismiss((DialogInterface)object);
        object = this.f;
        if (object != null) {
            object.invoke();
        }
    }

    public void onStart() {
        boolean bl;
        super.onStart();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            this.u0((Window)object);
        }
        if (!(bl = this.g)) {
            Object object2 = m.a;
            Object object3 = this.d;
            int n8 = 2;
            int n9 = 0;
            long l8 = 0L;
            m.d((m)object2, (SkuPromotionItem)object3, l8, n8, null);
            this.g = bl = true;
            object = this.e;
            if (object != null) {
                object.invoke();
            }
            this.i = object = n.a.b();
            object = com.transsion.baselib.helper.f.a;
            object2 = this.getActivity();
            String string2 = "";
            object3 = object2 != null ? (object2 = object2.getClass().getSimpleName()) : string2;
            String string3 = this.i;
            String string4 = "";
            n9 = 2;
            String string5 = "membership_retention_popup";
            object2 = object;
            ((f)object).h((String)object3, string5, string3, string4, n9);
            object2 = this.getActivity();
            object3 = object2 != null ? (object2 = object2.getClass().getSimpleName()) : string2;
            string3 = this.i;
            string4 = this.t0();
            int n10 = 16;
            string5 = "membership_retention_popup";
            n9 = 0;
            object2 = object;
            com.transsion.baselib.helper.f.e((f)object, (String)object3, string5, string3, string4, null, n10, null);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        View.OnClickListener onClickListener = null;
        if (object2 != null) {
            ((Dialog)object2).setCancelable(false);
        }
        if ((object2 = this.getDialog()) != null) {
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        object = wm.l.a((View)object);
        object2 = ((wm.l)object).m;
        onClickListener = new k(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((wm.l)object).i;
        onClickListener = new l(this);
        ((View)object2).setOnClickListener(onClickListener);
        this.c = object;
        this.z0();
    }
}

