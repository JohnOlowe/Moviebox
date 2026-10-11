package com.transsion.member.promotion;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import ti.n;
import wm.l;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0003J\u001b\u0010'\u001a\u00020\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0%¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0%¢\u0006\u0004\b)\u0010(J\u0017\u0010,\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/transsion/member/promotion/MemberRetentionDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "t0", "()Ljava/lang/String;", "Landroid/view/Window;", "window", "", "u0", "(Landroid/view/Window;)V", "z0", "y0", "s0", "v0", "", "remainingMillis", "D0", "(J)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lkotlin/Function0;", "listener", "B0", "(Lkotlin/jvm/functions/Function0;)Lcom/transsion/member/promotion/MemberRetentionDialog;", "A0", "Lcom/transsion/memberapi/SkuPromotionItem;", "promotionItem", "C0", "(Lcom/transsion/memberapi/SkuPromotionItem;)Lcom/transsion/member/promotion/MemberRetentionDialog;", "Lwm/l;", "c", "Lwm/l;", "binding", "d", "Lcom/transsion/memberapi/SkuPromotionItem;", "e", "Lkotlin/jvm/functions/Function0;", "onShow", "f", "", "g", "Z", "hasDispatchedShow", "Landroid/os/CountDownTimer;", "h", "Landroid/os/CountDownTimer;", "countdownTimer", "i", "Ljava/lang/String;", "traceId", "j", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberRetentionDialog extends BaseDialog {

    /* renamed from: j  reason: collision with root package name */
    public static final a f55568j = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    public static final int f55569k = 8;

    /* renamed from: c  reason: collision with root package name */
    private l f55570c;

    /* renamed from: d  reason: collision with root package name */
    private SkuPromotionItem f55571d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f55572e;

    /* renamed from: f  reason: collision with root package name */
    private Function0 f55573f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f55574g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public CountDownTimer f55575h;

    /* renamed from: i  reason: collision with root package name */
    private String f55576i = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberRetentionDialog f55577a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(long j11, MemberRetentionDialog memberRetentionDialog) {
            super(j11, 1000);
            this.f55577a = memberRetentionDialog;
        }

        public void onFinish() {
            this.f55577a.f55575h = null;
            this.f55577a.D0(0);
            this.f55577a.v0();
        }

        public void onTick(long j11) {
            this.f55577a.D0(j11);
        }
    }

    public MemberRetentionDialog() {
        super(R$layout.dialog_member_retention);
    }

    /* access modifiers changed from: private */
    public final void D0(long j11) {
        long j12 = (j11 + 999) / 1000;
        long j13 = RangesKt.j(j12 / 3600, 99);
        long j14 = (j12 % 3600) / 60;
        long j15 = j12 % 60;
        l lVar = this.f55570c;
        if (lVar != null) {
            TextView textView = lVar.f64113h;
            String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j13)}, 1));
            Intrinsics.g(format, "format(...)");
            textView.setText(format);
            TextView textView2 = lVar.f64115j;
            String format2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j14)}, 1));
            Intrinsics.g(format2, "format(...)");
            textView2.setText(format2);
            TextView textView3 = lVar.f64119n;
            String format3 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j15)}, 1));
            Intrinsics.g(format3, "format(...)");
            textView3.setText(format3);
        }
    }

    private final void s0() {
        CountDownTimer countDownTimer = this.f55575h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f55575h = null;
    }

    private final String t0() {
        int i11;
        SkuPromotionSku sku;
        Integer vipLevel;
        SkuPromotionItem skuPromotionItem = this.f55571d;
        if (skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null || (vipLevel = sku.getVipLevel()) == null) {
            i11 = 0;
        } else {
            i11 = vipLevel.intValue();
        }
        if (i11 == 1) {
            return "basic_semi";
        }
        if (i11 != 2) {
            return "";
        }
        return "pro_semi";
    }

    private final void u0(Window window) {
        ViewGroup viewGroup;
        View view;
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(201326592);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        window.setLayout(-1, -1);
        window.setGravity(MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START);
        window.setBackgroundDrawable(new ColorDrawable(0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.7f;
        window.setAttributes(attributes);
        window.addFlags(2);
        View decorView = window.getDecorView();
        decorView.setBackground(new ColorDrawable(0));
        decorView.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = null;
        if (decorView instanceof ViewGroup) {
            viewGroup = (ViewGroup) decorView;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
        }
        View findViewById = decorView.findViewById(16908290);
        if (findViewById != null) {
            findViewById.setBackground(new ColorDrawable(0));
            ViewParent parent = findViewById.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
            if (view != null) {
                view.setBackground(new ColorDrawable(0));
            }
            findViewById.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -1;
            } else {
                layoutParams2 = null;
            }
            findViewById.setLayoutParams(layoutParams2);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setBackground(new ColorDrawable(0));
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = -1;
                layoutParams = layoutParams3;
            }
            view2.setLayoutParams(layoutParams);
            view2.setPadding(0, 0, 0, 0);
        }
    }

    /* access modifiers changed from: private */
    public final void v0() {
        if (isAdded() && !isRemoving()) {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(MemberRetentionDialog memberRetentionDialog, View view) {
        i.f55601a.f(memberRetentionDialog.getContext(), memberRetentionDialog.f55571d, "membership_retention_popup", memberRetentionDialog.t0(), "membership_retention_popup", memberRetentionDialog.f55576i, (Function0) null, (Function0) null);
    }

    /* access modifiers changed from: private */
    public static final void x0(MemberRetentionDialog memberRetentionDialog, View view) {
        memberRetentionDialog.v0();
    }

    private final void y0() {
        int i11;
        SkuPromotionContent promotionContent;
        Integer countdownHours;
        s0();
        SkuPromotionItem skuPromotionItem = this.f55571d;
        if (skuPromotionItem == null || (promotionContent = skuPromotionItem.getPromotionContent()) == null || (countdownHours = promotionContent.getCountdownHours()) == null) {
            i11 = 12;
        } else {
            i11 = RangesKt.f(countdownHours.intValue(), 0);
        }
        long a11 = m.f55611a.a();
        if (a11 <= 0) {
            D0(0);
            return;
        }
        long g11 = RangesKt.g((a11 + (((long) i11) * 3600000)) - System.currentTimeMillis(), 0);
        D0(g11);
        if (g11 == 0) {
            a.C0299a.f(lg.a.f27369a, "premium_discount", "MemberRetentionDialog --> renderCountdown() --> 弹窗重新打开时若活动已到期，无需展示 00:00:00，直接关闭。", false, 4, (Object) null);
            v0();
            return;
        }
        this.f55575h = new b(g11, this).start();
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x01cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z0() {
        /*
            r14 = this;
            wm.l r0 = r14.f55570c
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            com.transsion.memberapi.SkuPromotionItem r1 = r14.f55571d
            if (r1 != 0) goto L_0x000a
            return
        L_0x000a:
            com.transsion.memberapi.SkuPromotionSku r2 = r1.getSku()
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0049
            java.lang.Double r4 = r2.getDiscountPrice()
            if (r4 == 0) goto L_0x0049
            double r4 = r4.doubleValue()
            androidx.appcompat.widget.AppCompatTextView r6 = r0.f64111f
            java.lang.String r7 = r2.getCurrencySymbol()
            if (r7 != 0) goto L_0x0025
            r7 = r3
        L_0x0025:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r4)
            java.lang.String r4 = r8.toString()
            r6.setText(r4)
            ym.a r7 = ym.a.f64377a
            androidx.appcompat.widget.AppCompatTextView r8 = r0.f64111f
            java.lang.String r4 = "tvDiscountPrice"
            kotlin.jvm.internal.Intrinsics.g(r8, r4)
            r12 = 14
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            ym.a.b(r7, r8, r9, r10, r11, r12, r13)
        L_0x0049:
            android.widget.TextView r4 = r0.f64120o
            com.transsion.memberapi.SkuPromotionContent r1 = r1.getPromotionContent()
            r5 = 0
            if (r1 == 0) goto L_0x0057
            java.lang.String r1 = r1.getTitle()
            goto L_0x0058
        L_0x0057:
            r1 = r5
        L_0x0058:
            r4.setText(r1)
            if (r2 == 0) goto L_0x0062
            java.lang.String r1 = r2.getDescription()
            goto L_0x0063
        L_0x0062:
            r1 = r5
        L_0x0063:
            if (r1 != 0) goto L_0x0066
            r1 = r3
        L_0x0066:
            java.lang.String r4 = "/"
            r6 = 2
            java.lang.String r7 = kotlin.text.StringsKt.h1(r1, r4, r5, r6, r5)
            boolean r8 = kotlin.text.StringsKt.q0(r7)
            if (r8 != 0) goto L_0x0074
            goto L_0x0075
        L_0x0074:
            r7 = r5
        L_0x0075:
            if (r7 != 0) goto L_0x00ad
            if (r2 == 0) goto L_0x0086
            java.lang.String r7 = r2.getFormattedPrice()
            if (r7 == 0) goto L_0x0086
            boolean r8 = kotlin.text.StringsKt.q0(r7)
            if (r8 != 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r7 = r5
        L_0x0087:
            if (r7 != 0) goto L_0x00ad
            if (r2 == 0) goto L_0x00ac
            java.lang.Double r7 = r2.getPrice()
            if (r7 == 0) goto L_0x00ac
            double r7 = r7.doubleValue()
            java.lang.String r9 = r2.getCurrencySymbol()
            if (r9 != 0) goto L_0x009c
            r9 = r3
        L_0x009c:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            goto L_0x00ad
        L_0x00ac:
            r7 = r5
        L_0x00ad:
            android.widget.TextView r8 = r0.f64116k
            if (r7 != 0) goto L_0x00b3
            r9 = r3
            goto L_0x00b4
        L_0x00b3:
            r9 = r7
        L_0x00b4:
            r8.setText(r9)
            kotlin.jvm.internal.Intrinsics.e(r8)
            r9 = 1
            r10 = 0
            if (r7 == 0) goto L_0x00c7
            boolean r7 = kotlin.text.StringsKt.q0(r7)
            if (r7 == 0) goto L_0x00c5
            goto L_0x00c7
        L_0x00c5:
            r7 = r10
            goto L_0x00c8
        L_0x00c7:
            r7 = r9
        L_0x00c8:
            r11 = 8
            if (r7 != 0) goto L_0x00ce
            r7 = r10
            goto L_0x00cf
        L_0x00ce:
            r7 = r11
        L_0x00cf:
            r8.setVisibility(r7)
            int r7 = r8.getPaintFlags()
            r7 = r7 | 16
            r8.setPaintFlags(r7)
            java.lang.String r1 = kotlin.text.StringsKt.Z0(r1, r4, r3)
            android.widget.TextView r7 = r0.f64109d
            boolean r8 = kotlin.text.StringsKt.q0(r1)
            if (r8 != 0) goto L_0x00e9
            r8 = r1
            goto L_0x00ea
        L_0x00e9:
            r8 = r5
        L_0x00ea:
            if (r8 == 0) goto L_0x00fc
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r4)
            r12.append(r8)
            java.lang.String r4 = r12.toString()
            goto L_0x00fd
        L_0x00fc:
            r4 = r5
        L_0x00fd:
            if (r4 != 0) goto L_0x0100
            r4 = r3
        L_0x0100:
            r7.setText(r4)
            kotlin.jvm.internal.Intrinsics.e(r7)
            boolean r1 = kotlin.text.StringsKt.q0(r1)
            if (r1 != 0) goto L_0x010d
            r11 = r10
        L_0x010d:
            r7.setVisibility(r11)
            if (r2 == 0) goto L_0x0137
            java.lang.Integer r1 = r2.getDiscountRate()
            if (r1 == 0) goto L_0x0137
            int r1 = r1.intValue()
            android.widget.TextView r2 = r0.f64110e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "-"
            r4.append(r7)
            r4.append(r1)
            java.lang.String r1 = "%"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.setText(r1)
        L_0x0137:
            com.transsion.memberapi.SkuPromotionItem r1 = r14.f55571d
            if (r1 == 0) goto L_0x0146
            com.transsion.memberapi.SkuPromotionSku r1 = r1.getSku()
            if (r1 == 0) goto L_0x0146
            java.lang.Integer r1 = r1.getVipLevel()
            goto L_0x0147
        L_0x0146:
            r1 = r5
        L_0x0147:
            if (r1 != 0) goto L_0x014a
            goto L_0x0157
        L_0x014a:
            int r2 = r1.intValue()
            if (r2 != r9) goto L_0x0157
            int r1 = com.transsion.member.R$string.member_promotion_vip_basic
            java.lang.String r3 = r14.getString(r1)
            goto L_0x0166
        L_0x0157:
            if (r1 != 0) goto L_0x015a
            goto L_0x0166
        L_0x015a:
            int r1 = r1.intValue()
            if (r1 != r6) goto L_0x0166
            int r1 = com.transsion.member.R$string.member_promotion_vip_tv_pro
            java.lang.String r3 = r14.getString(r1)
        L_0x0166:
            kotlin.jvm.internal.Intrinsics.e(r3)
            com.transsion.memberapi.SkuPromotionItem r1 = r14.f55571d
            if (r1 == 0) goto L_0x0180
            com.transsion.memberapi.SkuPromotionSku r1 = r1.getSku()
            if (r1 == 0) goto L_0x0180
            java.lang.String r1 = r1.getDurationCount()
            if (r1 == 0) goto L_0x0180
            boolean r2 = kotlin.text.StringsKt.q0(r1)
            if (r2 != 0) goto L_0x0180
            goto L_0x0181
        L_0x0180:
            r1 = r5
        L_0x0181:
            com.transsion.memberapi.SkuPromotionItem r2 = r14.f55571d
            if (r2 == 0) goto L_0x01c2
            com.transsion.memberapi.SkuPromotionSku r2 = r2.getSku()
            if (r2 == 0) goto L_0x01c2
            java.lang.String r2 = r2.getDurationUnitDesc()
            if (r2 == 0) goto L_0x01c2
            boolean r4 = kotlin.text.StringsKt.q0(r2)
            if (r4 != 0) goto L_0x0198
            goto L_0x0199
        L_0x0198:
            r2 = r5
        L_0x0199:
            if (r2 == 0) goto L_0x01c2
            int r4 = r2.length()
            if (r4 <= 0) goto L_0x01c3
            char r4 = r2.charAt(r10)
            char r4 = java.lang.Character.toUpperCase(r4)
            java.lang.String r2 = r2.substring(r9)
            java.lang.String r6 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            goto L_0x01c3
        L_0x01c2:
            r2 = r5
        L_0x01c3:
            android.widget.TextView r0 = r0.f64117l
            boolean r4 = kotlin.text.StringsKt.q0(r3)
            if (r4 != 0) goto L_0x01cc
            r5 = r3
        L_0x01cc:
            java.lang.String r3 = "Premium"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r5}
            java.util.List r1 = kotlin.collections.CollectionsKt.p(r1)
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r9 = 62
            r10 = 0
            java.lang.String r3 = " "
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.s0(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.setText(r1)
            r14.y0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.promotion.MemberRetentionDialog.z0():void");
    }

    public final MemberRetentionDialog A0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55573f = function0;
        return this;
    }

    public final MemberRetentionDialog B0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55572e = function0;
        return this;
    }

    public final MemberRetentionDialog C0(SkuPromotionItem skuPromotionItem) {
        this.f55571d = skuPromotionItem;
        z0();
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        if (bundle != null) {
            v0();
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            u0(window);
        }
        return onCreateDialog;
    }

    public void onDestroyView() {
        s0();
        this.f55570c = null;
        super.onDestroyView();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        s0();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f55573f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onStart() {
        String str;
        String str2;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            u0(window);
        }
        if (!this.f55574g) {
            m.d(m.f55611a, this.f55571d, 0, 2, (Object) null);
            this.f55574g = true;
            Function0 function0 = this.f55572e;
            if (function0 != null) {
                function0.invoke();
            }
            this.f55576i = n.f63665a.b();
            f fVar = f.f52521a;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                str = activity.getClass().getSimpleName();
            } else {
                str = "";
            }
            fVar.h(str, "membership_retention_popup", this.f55576i, "", 2);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                str2 = activity2.getClass().getSimpleName();
            } else {
                str2 = "";
            }
            f.e(fVar, str2, "membership_retention_popup", this.f55576i, t0(), (String) null, 16, (Object) null);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        l a11 = l.a(view);
        a11.f64118m.setOnClickListener(new k(this));
        a11.f64114i.setOnClickListener(new l(this));
        this.f55570c = a11;
        z0();
    }
}
