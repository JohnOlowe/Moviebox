/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.member.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.promotion.MemberPromotionDialog$a;
import com.transsion.member.promotion.MemberPromotionDialog$b;
import com.transsion.member.promotion.a;
import com.transsion.member.promotion.b;
import com.transsion.member.promotion.c;
import com.transsion.member.promotion.d;
import com.transsion.member.promotion.e;
import com.transsion.member.promotion.f;
import com.transsion.member.promotion.g;
import com.transsion.member.promotion.i;
import com.transsion.member.promotion.m;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionHighlight;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import ti.n;
import wm.k;

public final class MemberPromotionDialog
extends BaseDialog {
    public static final MemberPromotionDialog$a l;
    public static final int m;
    private k c;
    private SkuPromotionItem d;
    private int e;
    private Function0 f;
    private Function0 g;
    private Function0 h;
    private boolean i;
    private CountDownTimer j;
    private String k;

    static {
        MemberPromotionDialog$a memberPromotionDialog$a;
        l = memberPromotionDialog$a = new MemberPromotionDialog$a(null);
        m = 8;
    }

    public MemberPromotionDialog() {
        int n8 = R$layout.dialog_member_promotion;
        super(n8);
        this.e = n8 = Color.parseColor("#2D3273");
        this.k = "";
    }

    private final void A0(View view) {
        e e9 = new e(this, view);
        view.post(e9);
    }

    private static final void B0(MemberPromotionDialog object, View view) {
        boolean bl = ((Fragment)object).isAdded();
        if (bl && !(bl = ((Fragment)object).isDetached()) && !(bl = ((Fragment)object).isRemoving())) {
            Object object2 = view.getParent();
            boolean bl2 = object2 instanceof View;
            if (bl2) {
                object2 = (View)object2;
            } else {
                bl = false;
                object2 = null;
            }
            if (object2 == null) {
                return;
            }
            Rect rect = new Rect();
            view.getHitRect(rect);
            float f9 = ((Fragment)object).getResources().getDisplayMetrics().density;
            float f10 = 12.0f;
            int n8 = -((int)(f9 *= f10));
            rect.inset(n8, n8);
            object = new TouchDelegate(rect, view);
            ((View)object2).setTouchDelegate((TouchDelegate)object);
        }
    }

    private static final void C0(MemberPromotionDialog memberPromotionDialog, View view) {
        i i8 = com.transsion.member.promotion.i.a;
        Context context = memberPromotionDialog.getContext();
        SkuPromotionItem skuPromotionItem = memberPromotionDialog.d;
        String string2 = memberPromotionDialog.k;
        String string3 = memberPromotionDialog.y0();
        c c9 = new c(memberPromotionDialog);
        d d9 = new d();
        i8.f(context, skuPromotionItem, "membership_offer_popup", string3, "membership_offer_popup", string2, c9, d9);
    }

    private static final Unit D0(MemberPromotionDialog memberPromotionDialog) {
        memberPromotionDialog.z0();
        return Unit.a;
    }

    private static final Unit E0() {
        return Unit.a;
    }

    private static final void F0(MemberPromotionDialog memberPromotionDialog, View view) {
        memberPromotionDialog.z0();
    }

    /*
     * Unable to fully structure code
     */
    private final void G0() {
        var1_1 = this;
        var2_2 = this.c;
        if (var2_2 == null) {
            return;
        }
        var3_3 = var2_2.m;
        var4_4 = this.d;
        if (var4_4 != null && (var4_4 = var4_4.getPromotionContent()) != null) {
            var4_4 = var4_4.getTitle();
        } else {
            var5_5 = '\u0000';
            var4_4 = null;
        }
        var3_3.setText((CharSequence)var4_4);
        var3_3 = var2_2.r;
        var4_4 = var1_1.d;
        if (var4_4 != null && (var4_4 = var4_4.getPromotionContent()) != null) {
            var4_4 = var4_4.getSubTitle();
        } else {
            var5_5 = '\u0000';
            var4_4 = null;
        }
        var3_3.setText((CharSequence)var4_4);
        var3_3 = var1_1.d;
        var4_4 = "basic";
        var6_6 = "pro";
        var7_7 = '\u0002';
        var3_3 = var3_3 != null && (var3_3 = var3_3.getSku()) != null && (var3_3 = var3_3.getVipLevel()) != null && (var8_8 = var3_3.intValue()) == var7_7 ? var6_6 : var4_4;
        var9_9 = var1_1.d;
        var9_9 = var9_9 != null && (var9_9 = var9_9.getPromotionContent()) != null ? var9_9.getSkuHighlights() : null;
        if (var9_9 == null) {
            var9_9 = CollectionsKt.l();
        }
        var9_9 = CollectionsKt.Z(var9_9);
        var10_10 = new f();
        var9_9 = SequencesKt.p((Sequence)var9_9, (Function1)var10_10);
        var11_11 = 3;
        var9_9 = SequencesKt.D(SequencesKt.A((Sequence)var9_9, var11_11));
        var10_10 = var2_2.c;
        var10_10.removeAllViews();
        var9_9 = ((Iterable)var9_9).iterator();
        while (true) {
            var12_12 = var9_9.hasNext();
            var13_13 = '\b';
            if (var12_12 == 0) break;
            var14_14 = (SkuPromotionHighlight)var9_9.next();
            var15_15 = LayoutInflater.from(var10_10.getContext());
            var16_16 = R$layout.item_member_promotion_benefit;
            var15_15 = var15_15.inflate(var16_16, (ViewGroup)var10_10, false);
            var18_18 = 1065353216;
            var19_19 = 1.0f;
            var17_17 = new LinearLayout.LayoutParams(0, -2, var19_19);
            var15_15.setLayoutParams((ViewGroup.LayoutParams)var17_17);
            var16_16 = R$id.flMemberEquities;
            var17_17 = (FrameLayout)var15_15.findViewById(var16_16);
            var20_20 = Intrinsics.c(var3_3, var4_4);
            if (var20_20 != 0) {
                var20_20 = R$drawable.member_discount_icon_basic_line;
                var17_17.setBackgroundResource(var20_20);
            } else {
                var20_20 = (int)Intrinsics.c(var3_3, var6_6);
                if (var20_20 != 0) {
                    var20_20 = R$drawable.member_discount_icon_pro_line;
                    var17_17.setBackgroundResource(var20_20);
                }
            }
            var16_16 = R$id.ivBenefitIcon;
            var17_17 = (AppCompatImageView)var15_15.findViewById(var16_16);
            var20_20 = R$id.tvBenefitTitle;
            var21_21 = (AppCompatTextView)var15_15.findViewById(var20_20);
            var18_18 = R$id.tvSkuHighlights;
            var22_22 = (AppCompatTextView)var15_15.findViewById(var18_18);
            var23_23 = var14_14.getDescription();
            var21_21.setText((CharSequence)var23_23);
            var24_24 = var1_1.e;
            var21_21.setTextColor(var24_24);
            Intrinsics.e(var17_17);
            var23_23 = var14_14.getIcon();
            var1_1.w0((AppCompatImageView)var17_17, (String)var23_23);
            var23_23 = var14_14.getValue();
            var24_24 = (int)TextUtils.isEmpty((CharSequence)var23_23);
            if (var24_24 == 0) {
                var23_23 = var14_14.getValue();
                var22_22.setText((CharSequence)var23_23);
                var22_22.setVisibility(0);
            } else {
                var22_22.setVisibility(var13_13);
            }
            var10_10.addView((View)var15_15);
        }
        Intrinsics.e(var10_10);
        var8_8 = var10_10.getChildCount();
        var5_5 = '\u0001';
        if (var8_8 != '\u0000') {
            var8_8 = var5_5;
        } else {
            var8_8 = '\u0000';
            var3_3 = null;
        }
        if (var8_8 != '\u0000') {
            var8_8 = '\u0000';
            var3_3 = null;
        } else {
            var8_8 = var13_13;
        }
        var10_10.setVisibility(var8_8);
        var3_3 = var2_2.j;
        var23_23 = var1_1.d;
        if (var23_23 != null && (var23_23 = var23_23.getSku()) != null) {
            var23_23 = var23_23.getCurrencySymbol();
        } else {
            var24_24 = 0;
            var23_23 = null;
        }
        var6_6 = var1_1.d;
        if (var6_6 != null && (var6_6 = var6_6.getSku()) != null) {
            var6_6 = var6_6.getDiscountPrice();
        } else {
            var25_25 = 0;
            var6_6 = null;
        }
        var9_9 = new StringBuilder();
        var9_9.append((String)var23_23);
        var9_9.append(var6_6);
        var23_23 = var9_9.toString();
        var3_3.setText((CharSequence)var23_23);
        var26_26 = ym.a.a;
        var3_3 = var2_2.j;
        var23_23 = "tvDiscountPrice";
        Intrinsics.g(var3_3, (String)var23_23);
        var27_27 = 14;
        ym.a.b(var26_26, (TextView)var3_3, 0, 0, 0, var27_27, null);
        var3_3 = var1_1.d;
        if (var3_3 != null && (var3_3 = var3_3.getSku()) != null) {
            var3_3 = var3_3.getDescription();
        } else {
            var8_8 = '\u0000';
            var3_3 = null;
        }
        var23_23 = "";
        if (var3_3 == null) {
            var3_3 = var23_23;
        }
        var6_6 = "/";
        var9_9 = null;
        var10_10 = StringsKt.h1((String)var3_3, (String)var6_6, null, var7_7, null);
        var3_3 = StringsKt.Z0((String)var3_3, (String)var6_6, (String)var23_23);
        var14_14 = var2_2.s;
        var14_14.setText((CharSequence)var10_10);
        var10_10 = var2_2.s;
        var12_12 = var10_10.getPaintFlags() | 16;
        var10_10.setPaintFlags(var12_12);
        var10_10 = var2_2.i;
        var12_12 = var3_3.length();
        if (var12_12 > 0) {
            var14_14 = new StringBuilder();
            var14_14.append((String)var6_6);
            var14_14.append((String)var3_3);
            var6_6 = var14_14.toString();
        } else {
            var6_6 = var23_23;
        }
        var10_10.setText((CharSequence)var6_6);
        Intrinsics.e(var10_10);
        var8_8 = var3_3.length();
        if (var8_8 > '\u0000') {
            var8_8 = var5_5;
        } else {
            var8_8 = '\u0000';
            var3_3 = null;
        }
        if (var8_8 != '\u0000') {
            var13_13 = '\u0000';
        }
        var10_10.setVisibility(var13_13);
        var3_3 = var2_2.k;
        var6_6 = var1_1.d;
        if (var6_6 != null && (var6_6 = var6_6.getSku()) != null && (var6_6 = var6_6.getDiscountRate()) != null) {
            var25_25 = var6_6.intValue();
        } else {
            var25_25 = 0;
            var6_6 = null;
        }
        var10_10 = new StringBuilder();
        var14_14 = "-";
        var10_10.append((String)var14_14);
        var10_10.append(var25_25);
        var10_10.append("%");
        var6_6 = var10_10.toString();
        var3_3.setText((CharSequence)var6_6);
        var3_3 = var1_1.d;
        if (var3_3 != null && (var3_3 = var3_3.getSku()) != null) {
            var3_3 = var3_3.getVipLevel();
        } else {
            var8_8 = '\u0000';
            var3_3 = null;
        }
        if (var3_3 != null && (var25_25 = var3_3.intValue()) == var5_5) {
            var8_8 = R$string.member_promotion_vip_basic;
            var23_23 = var1_1.getString(var8_8);
        } else if (var3_3 != null && (var8_8 = var3_3.intValue()) == var7_7) {
            var8_8 = R$string.member_promotion_vip_tv_pro;
            var23_23 = var1_1.getString(var8_8);
        }
        Intrinsics.e(var23_23);
        var3_3 = var1_1.d;
        if (var3_3 == null || (var3_3 = var3_3.getSku()) == null || (var3_3 = var3_3.getDurationCount()) == null || (var25_25 = (int)StringsKt.q0((CharSequence)var3_3)) != 0) {
            var8_8 = '\u0000';
            var3_3 = null;
        }
        var6_6 = var1_1.d;
        if (var6_6 == null || (var6_6 = var6_6.getSku()) == null || (var6_6 = var6_6.getDurationUnitDesc()) == null) ** GOTO lbl-1000
        var7_7 = (char)StringsKt.q0((CharSequence)var6_6);
        if (var7_7 != '\u0000') {
            var25_25 = 0;
            var6_6 = null;
        }
        if (var6_6 != null) {
            var7_7 = var6_6.length();
            if (var7_7 > '\u0000') {
                var7_7 = Character.toUpperCase(var6_6.charAt(0));
                var4_4 = var6_6.substring(var5_5);
                Intrinsics.g(var4_4, "substring(...)");
                var6_6 = new StringBuilder();
                var6_6.append(var7_7);
                var6_6.append((String)var4_4);
                var6_6 = var6_6.toString();
            }
        } else lbl-1000:
        // 2 sources

        {
            var25_25 = 0;
            var6_6 = null;
        }
        var2_2 = var2_2.u;
        var5_5 = (char)StringsKt.q0((CharSequence)var23_23);
        if (var5_5 != '\u0000') {
            var24_24 = 0;
            var23_23 = null;
        }
        var4_4 = var3_3 = CollectionsKt.p(new String[]{var3_3, var6_6, "Premium", var23_23});
        var3_3 = CollectionsKt.s0((Iterable)var3_3, " ", null, null, 0, null, null, 62, null);
        var2_2.setText((CharSequence)var3_3);
        this.I0();
    }

    private static final boolean H0(SkuPromotionHighlight object) {
        boolean bl;
        String string2 = "it";
        Intrinsics.h(object, string2);
        object = ((SkuPromotionHighlight)object).getDescription();
        boolean bl2 = true;
        if (object != null && !(bl = StringsKt.q0((CharSequence)object))) {
            bl = false;
            object = null;
        } else {
            bl = bl2;
        }
        return bl ^ bl2;
    }

    private final void I0() {
        m m8;
        int n8;
        this.x0();
        Object object = this.d;
        if (object != null && (object = ((SkuPromotionItem)object).getPromotionContent()) != null && (object = ((SkuPromotionContent)object).getCountdownHours()) != null) {
            n8 = (Integer)object;
            m8 = null;
            n8 = RangesKt.f(n8, 0);
        } else {
            n8 = 12;
        }
        m8 = com.transsion.member.promotion.m.a;
        long l8 = m8.a();
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 <= 0) {
            this.P0(l9);
            return;
        }
        long l11 = n8;
        long l12 = 3600000L;
        l8 += (l11 *= l12);
        l11 = System.currentTimeMillis();
        long l13 = RangesKt.g(l8 -= l11, l9);
        this.P0(l13);
        long l14 = l13 == l9 ? 0 : (l13 < l9 ? -1 : 1);
        if (l14 <= 0) {
            this.z0();
            return;
        }
        MemberPromotionDialog$b memberPromotionDialog$b = new MemberPromotionDialog$b(l13, this);
        this.j = object = memberPromotionDialog$b.start();
    }

    private final void N0() {
        int n8;
        int n9;
        Object object = this.d;
        Object object2 = "basic";
        Object object3 = "pro";
        object = object != null && (object = ((SkuPromotionItem)object).getSku()) != null && (object = ((SkuPromotionSku)object).getVipLevel()) != null && (n9 = ((Integer)object).intValue()) == (n8 = 2) ? object3 : object2;
        k k8 = this.c;
        if (k8 != null) {
            int n10 = Intrinsics.c(object, object2);
            if (n10 != 0) {
                object = k8.h;
                n10 = R$drawable.member_discount_16_16_0_0_1;
                ((View)object).setBackgroundResource(n10);
                object = k8.m;
                object2 = "#BCCAFF";
                int n11 = Color.parseColor((String)object2);
                ((TextView)object).setTextColor(n11);
                object = k8.r;
                n11 = Color.parseColor((String)object2);
                ((TextView)object).setTextColor(n11);
                object = k8.e;
                n11 = R$drawable.member_discount_icon_1;
                ((AppCompatImageView)object).setImageResource(n11);
                object = "#2D3273";
                this.e = n11 = Color.parseColor((String)object);
                object3 = k8.b;
                int n12 = R$drawable.member_discount_16_16_16_16_bg1;
                ((View)object3).setBackgroundResource(n12);
                object3 = k8.k;
                n12 = R$drawable.member_discount_vector_1;
                ((View)object3).setBackgroundResource(n12);
                object3 = k8.f;
                n12 = R$drawable.member_discount_equities_bg_1;
                ((View)object3).setBackgroundResource(n12);
                object3 = k8.j;
                String string2 = "#F1F4FF";
                int n13 = Color.parseColor(string2);
                n12 = Color.parseColor(string2);
                String string3 = "#C1CDFF";
                int n14 = Color.parseColor(string3);
                ((GradientTextView)object3).setGradientColors(n13, n12, n14);
                object3 = k8.s;
                n12 = Color.parseColor((String)object2);
                ((TextView)object3).setTextColor(n12);
                object3 = k8.i;
                n12 = Color.parseColor((String)object2);
                ((TextView)object3).setTextColor(n12);
                object3 = k8.u;
                n10 = Color.parseColor((String)object2);
                ((TextView)object3).setTextColor(n10);
                object2 = k8.l;
                n11 = Color.parseColor((String)object);
                ((TextView)object2).setTextColor(n11);
                object2 = k8.o;
                n11 = Color.parseColor((String)object);
                ((TextView)object2).setTextColor(n11);
                object2 = k8.n;
                n11 = Color.parseColor((String)object);
                ((TextView)object2).setTextColor(n11);
                object2 = k8.q;
                n11 = Color.parseColor((String)object);
                ((TextView)object2).setTextColor(n11);
                object2 = k8.p;
                n11 = Color.parseColor((String)object);
                ((TextView)object2).setTextColor(n11);
                object2 = k8.v;
                n9 = Color.parseColor((String)object);
                ((TextView)object2).setTextColor(n9);
                object = k8.o;
                n10 = R$drawable.bg_member_retention_countdown_basic;
                ((View)object).setBackgroundResource(n10);
                object = k8.q;
                n10 = R$drawable.bg_member_retention_countdown_basic;
                ((View)object).setBackgroundResource(n10);
                object = k8.v;
                n10 = R$drawable.bg_member_retention_countdown_basic;
                ((View)object).setBackgroundResource(n10);
                object = k8.t;
                n10 = R$drawable.member_discount_bg_pay_now_1;
                ((View)object).setBackgroundResource(n10);
            } else {
                n9 = Intrinsics.c(object, object3) ? 1 : 0;
                if (n9 != 0) {
                    object = k8.h;
                    n10 = R$drawable.member_discount_16_16_0_0_2;
                    ((View)object).setBackgroundResource(n10);
                    object = k8.m;
                    object2 = "#FFEBB1";
                    int n15 = Color.parseColor((String)object2);
                    ((TextView)object).setTextColor(n15);
                    object = k8.r;
                    n10 = Color.parseColor((String)object2);
                    ((TextView)object).setTextColor(n10);
                    object = k8.e;
                    n10 = R$drawable.member_discount_icon_2;
                    ((AppCompatImageView)object).setImageResource(n10);
                    object = "#53301B";
                    this.e = n10 = Color.parseColor((String)object);
                    object2 = k8.b;
                    n15 = R$drawable.member_discount_16_16_16_16_bg2;
                    ((View)object2).setBackgroundResource(n15);
                    object2 = k8.k;
                    n15 = R$drawable.bg_member_retention_discount;
                    ((View)object2).setBackgroundResource(n15);
                    object2 = k8.f;
                    n15 = R$drawable.member_discount_equities_bg_2;
                    ((View)object2).setBackgroundResource(n15);
                    object2 = k8.j;
                    object3 = "#FFF7E0";
                    int n16 = Color.parseColor((String)object3);
                    n15 = Color.parseColor((String)object3);
                    String string4 = "#FFEAAD";
                    int n17 = Color.parseColor(string4);
                    ((GradientTextView)object2).setGradientColors(n16, n15, n17);
                    object2 = k8.s;
                    object3 = "#FFF2CB";
                    n16 = Color.parseColor((String)object3);
                    ((TextView)object2).setTextColor(n16);
                    object2 = k8.i;
                    n16 = Color.parseColor((String)object3);
                    ((TextView)object2).setTextColor(n16);
                    object2 = k8.u;
                    n15 = Color.parseColor((String)object3);
                    ((TextView)object2).setTextColor(n15);
                    object2 = k8.l;
                    n15 = Color.parseColor((String)object);
                    ((TextView)object2).setTextColor(n15);
                    object2 = k8.o;
                    n15 = Color.parseColor((String)object);
                    ((TextView)object2).setTextColor(n15);
                    object2 = k8.n;
                    n15 = Color.parseColor((String)object);
                    ((TextView)object2).setTextColor(n15);
                    object2 = k8.q;
                    n15 = Color.parseColor((String)object);
                    ((TextView)object2).setTextColor(n15);
                    object2 = k8.p;
                    n15 = Color.parseColor((String)object);
                    ((TextView)object2).setTextColor(n15);
                    object2 = k8.v;
                    n9 = Color.parseColor((String)object);
                    ((TextView)object2).setTextColor(n9);
                    object = k8.o;
                    n10 = R$drawable.bg_member_retention_countdown_pro;
                    ((View)object).setBackgroundResource(n10);
                    object = k8.q;
                    n10 = R$drawable.bg_member_retention_countdown_pro;
                    ((View)object).setBackgroundResource(n10);
                    object = k8.v;
                    n10 = R$drawable.bg_member_retention_countdown_pro;
                    ((View)object).setBackgroundResource(n10);
                    object = k8.t;
                    n10 = R$drawable.member_discount_bg_pay_now_2;
                    ((View)object).setBackgroundResource(n10);
                }
            }
        }
        this.O0();
    }

    private final void O0() {
        Object object = this.c;
        if (object != null && (object = ((k)object).c) != null) {
            int n8 = ((ViewGroup)object).getChildCount();
            for (int i8 = 0; i8 < n8; ++i8) {
                View view = ((ViewGroup)object).getChildAt(i8);
                int n9 = R$id.tvBenefitTitle;
                if ((view = (AppCompatTextView)view.findViewById(n9)) == null) continue;
                n9 = this.e;
                ((TextView)view).setTextColor(n9);
            }
        }
    }

    private final void P0(long l8) {
        int n8 = 1;
        l8 = (l8 + 999L) / 1000L;
        long l9 = 3600L;
        long l10 = RangesKt.j(l8 / l9, 99);
        l9 = l8 % l9;
        long l11 = 60;
        l9 /= l11;
        l8 %= l11;
        k k8 = this.c;
        if (k8 != null) {
            TextView textView = k8.o;
            Object object = Long.valueOf(l10);
            Object object2 = new Object[n8];
            object2[0] = object;
            object = Arrays.copyOf(object2, n8);
            object2 = "%02d";
            object = String.format((String)object2, (Object[])object);
            String string2 = "format(...)";
            Intrinsics.g(object, string2);
            textView.setText((CharSequence)object);
            object = k8.q;
            Object object3 = Long.valueOf(l9);
            Object[] objectArray = new Object[n8];
            objectArray[0] = object3;
            object3 = Arrays.copyOf(objectArray, n8);
            object3 = String.format((String)object2, (Object[])object3);
            Intrinsics.g(object3, string2);
            ((TextView)object).setText((CharSequence)object3);
            object3 = k8.v;
            Object object4 = Long.valueOf(l8);
            Object[] objectArray2 = new Object[n8];
            objectArray2[0] = object4;
            object4 = Arrays.copyOf(objectArray2, n8);
            object4 = String.format((String)object2, object4);
            Intrinsics.g(object4, string2);
            ((TextView)object3).setText((CharSequence)object4);
        }
    }

    public static /* synthetic */ Unit n0() {
        return MemberPromotionDialog.E0();
    }

    public static /* synthetic */ void o0(MemberPromotionDialog memberPromotionDialog, View view) {
        MemberPromotionDialog.C0(memberPromotionDialog, view);
    }

    public static /* synthetic */ Unit p0(MemberPromotionDialog memberPromotionDialog) {
        return MemberPromotionDialog.D0(memberPromotionDialog);
    }

    public static /* synthetic */ void q0(MemberPromotionDialog memberPromotionDialog, View view) {
        MemberPromotionDialog.B0(memberPromotionDialog, view);
    }

    public static /* synthetic */ boolean r0(SkuPromotionHighlight skuPromotionHighlight) {
        return MemberPromotionDialog.H0(skuPromotionHighlight);
    }

    public static /* synthetic */ void s0(MemberPromotionDialog memberPromotionDialog, View view) {
        MemberPromotionDialog.F0(memberPromotionDialog, view);
    }

    public static final /* synthetic */ void t0(MemberPromotionDialog memberPromotionDialog) {
        memberPromotionDialog.z0();
    }

    public static final /* synthetic */ void u0(MemberPromotionDialog memberPromotionDialog, CountDownTimer countDownTimer) {
        memberPromotionDialog.j = countDownTimer;
    }

    public static final /* synthetic */ void v0(MemberPromotionDialog memberPromotionDialog, long l8) {
        memberPromotionDialog.P0(l8);
    }

    private final void w0(AppCompatImageView appCompatImageView, String string2) {
        int n8;
        if (string2 != null && (n8 = StringsKt.q0(string2)) == 0) {
            int n9;
            n8 = 0;
            ((View)appCompatImageView).setVisibility(0);
            Object object = this.d;
            object = object != null && (object = ((SkuPromotionItem)object).getSku()) != null && (object = ((SkuPromotionSku)object).getVipLevel()) != null && (n8 = ((Integer)object).intValue()) == (n9 = 1) ? "#464B7E" : "#76492B";
            object = ColorStateList.valueOf(Color.parseColor((String)object));
            androidx.core.widget.i.c(appCompatImageView, (ColorStateList)object);
            Glide.with(appCompatImageView).load(string2).into(appCompatImageView);
            return;
        }
        ((View)appCompatImageView).setVisibility(8);
    }

    private final void x0() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.j = null;
    }

    private final String y0() {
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

    private final void z0() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isRemoving())) {
            this.dismissAllowingStateLoss();
        }
    }

    public final MemberPromotionDialog J0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.h = function0;
        return this;
    }

    public final MemberPromotionDialog K0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.f = function0;
        return this;
    }

    public final MemberPromotionDialog L0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.g = function0;
        return this;
    }

    public final MemberPromotionDialog M0(SkuPromotionItem object) {
        this.d = object;
        object = this.c;
        if (object != null) {
            this.N0();
            this.G0();
        }
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        if (bundle != null) {
            this.z0();
        }
    }

    public void onDestroyView() {
        this.x0();
        this.c = null;
        super.onDestroyView();
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        this.x0();
        super.onDismiss((DialogInterface)object);
        object = this.h;
        if (object != null) {
            object.invoke();
        }
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.i;
        if (!bl) {
            Object object = com.transsion.member.promotion.m.a;
            Object object2 = this.d;
            int n8 = 2;
            int n9 = 0;
            long l8 = 0L;
            com.transsion.member.promotion.m.d((m)object, (SkuPromotionItem)object2, l8, n8, null);
            Object object3 = com.transsion.member.promotion.g.a;
            long l9 = 0L;
            String string2 = null;
            int n10 = 1;
            com.transsion.member.promotion.g.e((g)object3, l9, n10, null);
            this.i = n10;
            this.I0();
            object3 = this.g;
            if (object3 != null) {
                object3.invoke();
            }
            this.k = object3 = n.a.b();
            object3 = com.transsion.baselib.helper.f.a;
            object = this.getActivity();
            String string3 = "";
            object2 = object != null ? (object = object.getClass().getSimpleName()) : string3;
            String string4 = this.k;
            String string5 = "";
            n9 = 2;
            string2 = "membership_offer_popup";
            object = object3;
            ((com.transsion.baselib.helper.f)object3).h((String)object2, string2, string4, string5, n9);
            object = this.getActivity();
            object2 = object != null ? (object = object.getClass().getSimpleName()) : string3;
            string4 = this.k;
            string5 = this.y0();
            int n11 = 16;
            string2 = "membership_offer_popup";
            n9 = 0;
            object = object3;
            com.transsion.baselib.helper.f.e((com.transsion.baselib.helper.f)object3, (String)object2, string2, string4, string5, null, n11, null);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            float f9;
            ((Window)object2).setLayout(-1, -2);
            ((Window)object2).setGravity(17);
            object3 = ((Window)object2).getAttributes();
            ((WindowManager.LayoutParams)object3).dimAmount = f9 = 0.5f;
            ((Window)object2).setAttributes((WindowManager.LayoutParams)object3);
            n8 = 2;
            ((Window)object2).addFlags(n8);
        }
        object2 = this.getDialog();
        n8 = 0;
        object3 = null;
        if (object2 != null) {
            ((Dialog)object2).setCancelable(false);
        }
        if ((object2 = this.getDialog()) != null) {
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        object = wm.k.a((View)object);
        object2 = ((k)object).t;
        object3 = new a(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((k)object).d;
        object3 = new b(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((k)object).d;
        Intrinsics.g(object2, "ivClose");
        this.A0((View)object2);
        this.c = object;
        this.N0();
        this.G0();
    }
}

