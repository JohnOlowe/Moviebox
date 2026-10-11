package com.transsion.member.promotion;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.i;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionHighlight;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ti.n;
import wm.k;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0003J\u001b\u0010*\u001a\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070(¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070(¢\u0006\u0004\b,\u0010+J\u001b\u0010-\u001a\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070(¢\u0006\u0004\b-\u0010+J\u0017\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Lcom/transsion/member/promotion/MemberPromotionDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "y0", "()Ljava/lang/String;", "", "N0", "G0", "I0", "Landroid/view/View;", "closeButton", "A0", "(Landroid/view/View;)V", "x0", "z0", "", "remainingMillis", "P0", "(J)V", "Landroidx/appcompat/widget/AppCompatImageView;", "iconView", "iconUrl", "w0", "(Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/String;)V", "O0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lkotlin/Function0;", "listener", "K0", "(Lkotlin/jvm/functions/Function0;)Lcom/transsion/member/promotion/MemberPromotionDialog;", "L0", "J0", "Lcom/transsion/memberapi/SkuPromotionItem;", "promotionItem", "M0", "(Lcom/transsion/memberapi/SkuPromotionItem;)Lcom/transsion/member/promotion/MemberPromotionDialog;", "Lwm/k;", "c", "Lwm/k;", "binding", "d", "Lcom/transsion/memberapi/SkuPromotionItem;", "", "e", "I", "benefitTextColor", "f", "Lkotlin/jvm/functions/Function0;", "onRenew", "g", "onShow", "h", "", "i", "Z", "hasRecordedShown", "Landroid/os/CountDownTimer;", "j", "Landroid/os/CountDownTimer;", "countdownTimer", "k", "Ljava/lang/String;", "traceId", "l", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberPromotionDialog extends BaseDialog {

    /* renamed from: l  reason: collision with root package name */
    public static final a f55556l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f55557m = 8;

    /* renamed from: c  reason: collision with root package name */
    private k f55558c;

    /* renamed from: d  reason: collision with root package name */
    private SkuPromotionItem f55559d;

    /* renamed from: e  reason: collision with root package name */
    private int f55560e = Color.parseColor("#2D3273");

    /* renamed from: f  reason: collision with root package name */
    private Function0 f55561f;

    /* renamed from: g  reason: collision with root package name */
    private Function0 f55562g;

    /* renamed from: h  reason: collision with root package name */
    private Function0 f55563h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f55564i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public CountDownTimer f55565j;

    /* renamed from: k  reason: collision with root package name */
    private String f55566k = "";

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
        final /* synthetic */ MemberPromotionDialog f55567a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(long j11, MemberPromotionDialog memberPromotionDialog) {
            super(j11, 1000);
            this.f55567a = memberPromotionDialog;
        }

        public void onFinish() {
            this.f55567a.f55565j = null;
            this.f55567a.P0(0);
            this.f55567a.z0();
        }

        public void onTick(long j11) {
            this.f55567a.P0(j11);
        }
    }

    public MemberPromotionDialog() {
        super(R$layout.dialog_member_promotion);
    }

    private final void A0(View view) {
        view.post(new e(this, view));
    }

    /* access modifiers changed from: private */
    public static final void B0(MemberPromotionDialog memberPromotionDialog, View view) {
        View view2;
        if (memberPromotionDialog.isAdded() && !memberPromotionDialog.isDetached() && !memberPromotionDialog.isRemoving()) {
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            if (view2 != null) {
                Rect rect = new Rect();
                view.getHitRect(rect);
                int i11 = -((int) (memberPromotionDialog.getResources().getDisplayMetrics().density * 12.0f));
                rect.inset(i11, i11);
                view2.setTouchDelegate(new TouchDelegate(rect, view));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(MemberPromotionDialog memberPromotionDialog, View view) {
        i.f55601a.f(memberPromotionDialog.getContext(), memberPromotionDialog.f55559d, "membership_offer_popup", memberPromotionDialog.y0(), "membership_offer_popup", memberPromotionDialog.f55566k, new c(memberPromotionDialog), new d());
    }

    /* access modifiers changed from: private */
    public static final Unit D0(MemberPromotionDialog memberPromotionDialog) {
        memberPromotionDialog.z0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void F0(MemberPromotionDialog memberPromotionDialog, View view) {
        memberPromotionDialog.z0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:132:0x02a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void G0() {
        /*
            r23 = this;
            r0 = r23
            wm.k r1 = r0.f55558c
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64096m
            com.transsion.memberapi.SkuPromotionItem r3 = r0.f55559d
            if (r3 == 0) goto L_0x0018
            com.transsion.memberapi.SkuPromotionContent r3 = r3.getPromotionContent()
            if (r3 == 0) goto L_0x0018
            java.lang.String r3 = r3.getTitle()
            goto L_0x0019
        L_0x0018:
            r3 = 0
        L_0x0019:
            r2.setText(r3)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64101r
            com.transsion.memberapi.SkuPromotionItem r3 = r0.f55559d
            if (r3 == 0) goto L_0x002d
            com.transsion.memberapi.SkuPromotionContent r3 = r3.getPromotionContent()
            if (r3 == 0) goto L_0x002d
            java.lang.String r3 = r3.getSubTitle()
            goto L_0x002e
        L_0x002d:
            r3 = 0
        L_0x002e:
            r2.setText(r3)
            com.transsion.memberapi.SkuPromotionItem r2 = r0.f55559d
            java.lang.String r3 = "basic"
            java.lang.String r5 = "pro"
            r6 = 2
            if (r2 == 0) goto L_0x004f
            com.transsion.memberapi.SkuPromotionSku r2 = r2.getSku()
            if (r2 == 0) goto L_0x004f
            java.lang.Integer r2 = r2.getVipLevel()
            if (r2 != 0) goto L_0x0047
            goto L_0x004f
        L_0x0047:
            int r2 = r2.intValue()
            if (r2 != r6) goto L_0x004f
            r2 = r5
            goto L_0x0050
        L_0x004f:
            r2 = r3
        L_0x0050:
            com.transsion.memberapi.SkuPromotionItem r7 = r0.f55559d
            if (r7 == 0) goto L_0x005f
            com.transsion.memberapi.SkuPromotionContent r7 = r7.getPromotionContent()
            if (r7 == 0) goto L_0x005f
            java.util.List r7 = r7.getSkuHighlights()
            goto L_0x0060
        L_0x005f:
            r7 = 0
        L_0x0060:
            if (r7 != 0) goto L_0x0066
            java.util.List r7 = kotlin.collections.CollectionsKt.l()
        L_0x0066:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            kotlin.sequences.Sequence r7 = kotlin.collections.CollectionsKt.Z(r7)
            com.transsion.member.promotion.f r8 = new com.transsion.member.promotion.f
            r8.<init>()
            kotlin.sequences.Sequence r7 = kotlin.sequences.SequencesKt.p(r7, r8)
            r8 = 3
            kotlin.sequences.Sequence r7 = kotlin.sequences.SequencesKt.A(r7, r8)
            java.util.List r7 = kotlin.sequences.SequencesKt.D(r7)
            android.widget.LinearLayout r8 = r1.f64086c
            r8.removeAllViews()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x0089:
            boolean r9 = r7.hasNext()
            r10 = 8
            r11 = 0
            if (r9 == 0) goto L_0x011b
            java.lang.Object r9 = r7.next()
            com.transsion.memberapi.SkuPromotionHighlight r9 = (com.transsion.memberapi.SkuPromotionHighlight) r9
            android.content.Context r12 = r8.getContext()
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r12)
            int r13 = com.transsion.member.R$layout.item_member_promotion_benefit
            android.view.View r12 = r12.inflate(r13, r8, r11)
            android.widget.LinearLayout$LayoutParams r13 = new android.widget.LinearLayout$LayoutParams
            r14 = -2
            r15 = 1065353216(0x3f800000, float:1.0)
            r13.<init>(r11, r14, r15)
            r12.setLayoutParams(r13)
            int r13 = com.transsion.member.R$id.flMemberEquities
            android.view.View r13 = r12.findViewById(r13)
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            boolean r14 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r14 == 0) goto L_0x00c5
            int r14 = com.transsion.member.R$drawable.member_discount_icon_basic_line
            r13.setBackgroundResource(r14)
            goto L_0x00d0
        L_0x00c5:
            boolean r14 = kotlin.jvm.internal.Intrinsics.c(r2, r5)
            if (r14 == 0) goto L_0x00d0
            int r14 = com.transsion.member.R$drawable.member_discount_icon_pro_line
            r13.setBackgroundResource(r14)
        L_0x00d0:
            int r13 = com.transsion.member.R$id.ivBenefitIcon
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.AppCompatImageView r13 = (androidx.appcompat.widget.AppCompatImageView) r13
            int r14 = com.transsion.member.R$id.tvBenefitTitle
            android.view.View r14 = r12.findViewById(r14)
            androidx.appcompat.widget.AppCompatTextView r14 = (androidx.appcompat.widget.AppCompatTextView) r14
            int r15 = com.transsion.member.R$id.tvSkuHighlights
            android.view.View r15 = r12.findViewById(r15)
            androidx.appcompat.widget.AppCompatTextView r15 = (androidx.appcompat.widget.AppCompatTextView) r15
            java.lang.String r4 = r9.getDescription()
            r14.setText(r4)
            int r4 = r0.f55560e
            r14.setTextColor(r4)
            kotlin.jvm.internal.Intrinsics.e(r13)
            java.lang.String r4 = r9.getIcon()
            r0.w0(r13, r4)
            java.lang.String r4 = r9.getValue()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0113
            java.lang.String r4 = r9.getValue()
            r15.setText(r4)
            r15.setVisibility(r11)
            goto L_0x0116
        L_0x0113:
            r15.setVisibility(r10)
        L_0x0116:
            r8.addView(r12)
            goto L_0x0089
        L_0x011b:
            kotlin.jvm.internal.Intrinsics.e(r8)
            int r2 = r8.getChildCount()
            r3 = 1
            if (r2 == 0) goto L_0x0127
            r2 = r3
            goto L_0x0128
        L_0x0127:
            r2 = r11
        L_0x0128:
            if (r2 == 0) goto L_0x012c
            r2 = r11
            goto L_0x012d
        L_0x012c:
            r2 = r10
        L_0x012d:
            r8.setVisibility(r2)
            com.transsion.baseui.widget.GradientTextView r2 = r1.f64093j
            com.transsion.memberapi.SkuPromotionItem r4 = r0.f55559d
            if (r4 == 0) goto L_0x0141
            com.transsion.memberapi.SkuPromotionSku r4 = r4.getSku()
            if (r4 == 0) goto L_0x0141
            java.lang.String r4 = r4.getCurrencySymbol()
            goto L_0x0142
        L_0x0141:
            r4 = 0
        L_0x0142:
            com.transsion.memberapi.SkuPromotionItem r5 = r0.f55559d
            if (r5 == 0) goto L_0x0151
            com.transsion.memberapi.SkuPromotionSku r5 = r5.getSku()
            if (r5 == 0) goto L_0x0151
            java.lang.Double r5 = r5.getDiscountPrice()
            goto L_0x0152
        L_0x0151:
            r5 = 0
        L_0x0152:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = r7.toString()
            r2.setText(r4)
            ym.a r16 = ym.a.f64377a
            com.transsion.baseui.widget.GradientTextView r2 = r1.f64093j
            java.lang.String r4 = "tvDiscountPrice"
            kotlin.jvm.internal.Intrinsics.g(r2, r4)
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r17 = r2
            ym.a.b(r16, r17, r18, r19, r20, r21, r22)
            com.transsion.memberapi.SkuPromotionItem r2 = r0.f55559d
            if (r2 == 0) goto L_0x018b
            com.transsion.memberapi.SkuPromotionSku r2 = r2.getSku()
            if (r2 == 0) goto L_0x018b
            java.lang.String r2 = r2.getDescription()
            goto L_0x018c
        L_0x018b:
            r2 = 0
        L_0x018c:
            java.lang.String r4 = ""
            if (r2 != 0) goto L_0x0191
            r2 = r4
        L_0x0191:
            java.lang.String r5 = "/"
            r7 = 0
            java.lang.String r8 = kotlin.text.StringsKt.h1(r2, r5, r7, r6, r7)
            java.lang.String r2 = kotlin.text.StringsKt.Z0(r2, r5, r4)
            android.widget.TextView r9 = r1.f64102s
            r9.setText(r8)
            android.widget.TextView r8 = r1.f64102s
            int r9 = r8.getPaintFlags()
            r9 = r9 | 16
            r8.setPaintFlags(r9)
            android.widget.TextView r8 = r1.f64092i
            int r9 = r2.length()
            if (r9 <= 0) goto L_0x01c4
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r5)
            r9.append(r2)
            java.lang.String r5 = r9.toString()
            goto L_0x01c5
        L_0x01c4:
            r5 = r4
        L_0x01c5:
            r8.setText(r5)
            kotlin.jvm.internal.Intrinsics.e(r8)
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x01d3
            r2 = r3
            goto L_0x01d4
        L_0x01d3:
            r2 = r11
        L_0x01d4:
            if (r2 == 0) goto L_0x01d7
            r10 = r11
        L_0x01d7:
            r8.setVisibility(r10)
            android.widget.TextView r2 = r1.f64094k
            com.transsion.memberapi.SkuPromotionItem r5 = r0.f55559d
            if (r5 == 0) goto L_0x01f1
            com.transsion.memberapi.SkuPromotionSku r5 = r5.getSku()
            if (r5 == 0) goto L_0x01f1
            java.lang.Integer r5 = r5.getDiscountRate()
            if (r5 == 0) goto L_0x01f1
            int r5 = r5.intValue()
            goto L_0x01f2
        L_0x01f1:
            r5 = r11
        L_0x01f2:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "-"
            r8.append(r9)
            r8.append(r5)
            java.lang.String r5 = "%"
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r2.setText(r5)
            com.transsion.memberapi.SkuPromotionItem r2 = r0.f55559d
            if (r2 == 0) goto L_0x021a
            com.transsion.memberapi.SkuPromotionSku r2 = r2.getSku()
            if (r2 == 0) goto L_0x021a
            java.lang.Integer r2 = r2.getVipLevel()
            goto L_0x021b
        L_0x021a:
            r2 = r7
        L_0x021b:
            if (r2 != 0) goto L_0x021e
            goto L_0x022b
        L_0x021e:
            int r5 = r2.intValue()
            if (r5 != r3) goto L_0x022b
            int r2 = com.transsion.member.R$string.member_promotion_vip_basic
            java.lang.String r4 = r0.getString(r2)
            goto L_0x023a
        L_0x022b:
            if (r2 != 0) goto L_0x022e
            goto L_0x023a
        L_0x022e:
            int r2 = r2.intValue()
            if (r2 != r6) goto L_0x023a
            int r2 = com.transsion.member.R$string.member_promotion_vip_tv_pro
            java.lang.String r4 = r0.getString(r2)
        L_0x023a:
            kotlin.jvm.internal.Intrinsics.e(r4)
            com.transsion.memberapi.SkuPromotionItem r2 = r0.f55559d
            if (r2 == 0) goto L_0x0254
            com.transsion.memberapi.SkuPromotionSku r2 = r2.getSku()
            if (r2 == 0) goto L_0x0254
            java.lang.String r2 = r2.getDurationCount()
            if (r2 == 0) goto L_0x0254
            boolean r5 = kotlin.text.StringsKt.q0(r2)
            if (r5 != 0) goto L_0x0254
            goto L_0x0255
        L_0x0254:
            r2 = r7
        L_0x0255:
            com.transsion.memberapi.SkuPromotionItem r5 = r0.f55559d
            if (r5 == 0) goto L_0x0296
            com.transsion.memberapi.SkuPromotionSku r5 = r5.getSku()
            if (r5 == 0) goto L_0x0296
            java.lang.String r5 = r5.getDurationUnitDesc()
            if (r5 == 0) goto L_0x0296
            boolean r6 = kotlin.text.StringsKt.q0(r5)
            if (r6 != 0) goto L_0x026c
            goto L_0x026d
        L_0x026c:
            r5 = r7
        L_0x026d:
            if (r5 == 0) goto L_0x0296
            int r6 = r5.length()
            if (r6 <= 0) goto L_0x0297
            char r6 = r5.charAt(r11)
            char r6 = java.lang.Character.toUpperCase(r6)
            java.lang.String r3 = r5.substring(r3)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            goto L_0x0297
        L_0x0296:
            r5 = r7
        L_0x0297:
            android.widget.TextView r1 = r1.f64104u
            boolean r3 = kotlin.text.StringsKt.q0(r4)
            if (r3 != 0) goto L_0x02a0
            goto L_0x02a1
        L_0x02a0:
            r4 = r7
        L_0x02a1:
            java.lang.String r3 = "Premium"
            java.lang.String[] r2 = new java.lang.String[]{r2, r5, r3, r4}
            java.util.List r2 = kotlin.collections.CollectionsKt.p(r2)
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r10 = 62
            r11 = 0
            java.lang.String r4 = " "
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r2 = kotlin.collections.CollectionsKt.s0(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1.setText(r2)
            r23.I0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.promotion.MemberPromotionDialog.G0():void");
    }

    /* access modifiers changed from: private */
    public static final boolean H0(SkuPromotionHighlight skuPromotionHighlight) {
        boolean z10;
        Intrinsics.h(skuPromotionHighlight, "it");
        String description = skuPromotionHighlight.getDescription();
        if (description == null || StringsKt.q0(description)) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }

    private final void I0() {
        int i11;
        SkuPromotionContent promotionContent;
        Integer countdownHours;
        x0();
        SkuPromotionItem skuPromotionItem = this.f55559d;
        if (skuPromotionItem == null || (promotionContent = skuPromotionItem.getPromotionContent()) == null || (countdownHours = promotionContent.getCountdownHours()) == null) {
            i11 = 12;
        } else {
            i11 = RangesKt.f(countdownHours.intValue(), 0);
        }
        long a11 = m.f55611a.a();
        if (a11 <= 0) {
            P0(0);
            return;
        }
        long g11 = RangesKt.g((a11 + (((long) i11) * 3600000)) - System.currentTimeMillis(), 0);
        P0(g11);
        if (g11 <= 0) {
            z0();
        } else {
            this.f55565j = new b(g11, this).start();
        }
    }

    private final void N0() {
        Object obj;
        SkuPromotionSku sku;
        Integer vipLevel;
        SkuPromotionItem skuPromotionItem = this.f55559d;
        if (skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null || (vipLevel = sku.getVipLevel()) == null || vipLevel.intValue() != 2) {
            obj = "basic";
        } else {
            obj = "pro";
        }
        k kVar = this.f55558c;
        if (kVar != null) {
            if (Intrinsics.c(obj, "basic")) {
                kVar.f64091h.setBackgroundResource(R$drawable.member_discount_16_16_0_0_1);
                kVar.f64096m.setTextColor(Color.parseColor("#BCCAFF"));
                kVar.f64101r.setTextColor(Color.parseColor("#BCCAFF"));
                kVar.f64088e.setImageResource(R$drawable.member_discount_icon_1);
                this.f55560e = Color.parseColor("#2D3273");
                kVar.f64085b.setBackgroundResource(R$drawable.member_discount_16_16_16_16_bg1);
                kVar.f64094k.setBackgroundResource(R$drawable.member_discount_vector_1);
                kVar.f64089f.setBackgroundResource(R$drawable.member_discount_equities_bg_1);
                kVar.f64093j.setGradientColors(Color.parseColor("#F1F4FF"), Color.parseColor("#F1F4FF"), Color.parseColor("#C1CDFF"));
                kVar.f64102s.setTextColor(Color.parseColor("#BCCAFF"));
                kVar.f64092i.setTextColor(Color.parseColor("#BCCAFF"));
                kVar.f64104u.setTextColor(Color.parseColor("#BCCAFF"));
                kVar.f64095l.setTextColor(Color.parseColor("#2D3273"));
                kVar.f64098o.setTextColor(Color.parseColor("#2D3273"));
                kVar.f64097n.setTextColor(Color.parseColor("#2D3273"));
                kVar.f64100q.setTextColor(Color.parseColor("#2D3273"));
                kVar.f64099p.setTextColor(Color.parseColor("#2D3273"));
                kVar.f64105v.setTextColor(Color.parseColor("#2D3273"));
                kVar.f64098o.setBackgroundResource(R$drawable.bg_member_retention_countdown_basic);
                kVar.f64100q.setBackgroundResource(R$drawable.bg_member_retention_countdown_basic);
                kVar.f64105v.setBackgroundResource(R$drawable.bg_member_retention_countdown_basic);
                kVar.f64103t.setBackgroundResource(R$drawable.member_discount_bg_pay_now_1);
            } else if (Intrinsics.c(obj, "pro")) {
                kVar.f64091h.setBackgroundResource(R$drawable.member_discount_16_16_0_0_2);
                kVar.f64096m.setTextColor(Color.parseColor("#FFEBB1"));
                kVar.f64101r.setTextColor(Color.parseColor("#FFEBB1"));
                kVar.f64088e.setImageResource(R$drawable.member_discount_icon_2);
                this.f55560e = Color.parseColor("#53301B");
                kVar.f64085b.setBackgroundResource(R$drawable.member_discount_16_16_16_16_bg2);
                kVar.f64094k.setBackgroundResource(R$drawable.bg_member_retention_discount);
                kVar.f64089f.setBackgroundResource(R$drawable.member_discount_equities_bg_2);
                kVar.f64093j.setGradientColors(Color.parseColor("#FFF7E0"), Color.parseColor("#FFF7E0"), Color.parseColor("#FFEAAD"));
                kVar.f64102s.setTextColor(Color.parseColor("#FFF2CB"));
                kVar.f64092i.setTextColor(Color.parseColor("#FFF2CB"));
                kVar.f64104u.setTextColor(Color.parseColor("#FFF2CB"));
                kVar.f64095l.setTextColor(Color.parseColor("#53301B"));
                kVar.f64098o.setTextColor(Color.parseColor("#53301B"));
                kVar.f64097n.setTextColor(Color.parseColor("#53301B"));
                kVar.f64100q.setTextColor(Color.parseColor("#53301B"));
                kVar.f64099p.setTextColor(Color.parseColor("#53301B"));
                kVar.f64105v.setTextColor(Color.parseColor("#53301B"));
                kVar.f64098o.setBackgroundResource(R$drawable.bg_member_retention_countdown_pro);
                kVar.f64100q.setBackgroundResource(R$drawable.bg_member_retention_countdown_pro);
                kVar.f64105v.setBackgroundResource(R$drawable.bg_member_retention_countdown_pro);
                kVar.f64103t.setBackgroundResource(R$drawable.member_discount_bg_pay_now_2);
            }
        }
        O0();
    }

    private final void O0() {
        LinearLayout linearLayout;
        k kVar = this.f55558c;
        if (kVar != null && (linearLayout = kVar.f64086c) != null) {
            int childCount = linearLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) linearLayout.getChildAt(i11).findViewById(R$id.tvBenefitTitle);
                if (appCompatTextView != null) {
                    appCompatTextView.setTextColor(this.f55560e);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void P0(long j11) {
        long j12 = (j11 + 999) / 1000;
        long j13 = RangesKt.j(j12 / 3600, 99);
        long j14 = (j12 % 3600) / 60;
        long j15 = j12 % 60;
        k kVar = this.f55558c;
        if (kVar != null) {
            TextView textView = kVar.f64098o;
            String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j13)}, 1));
            Intrinsics.g(format, "format(...)");
            textView.setText(format);
            TextView textView2 = kVar.f64100q;
            String format2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j14)}, 1));
            Intrinsics.g(format2, "format(...)");
            textView2.setText(format2);
            TextView textView3 = kVar.f64105v;
            String format3 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j15)}, 1));
            Intrinsics.g(format3, "format(...)");
            textView3.setText(format3);
        }
    }

    private final void w0(AppCompatImageView appCompatImageView, String str) {
        String str2;
        SkuPromotionSku sku;
        Integer vipLevel;
        if (str == null || StringsKt.q0(str)) {
            appCompatImageView.setVisibility(8);
            return;
        }
        appCompatImageView.setVisibility(0);
        SkuPromotionItem skuPromotionItem = this.f55559d;
        if (skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null || (vipLevel = sku.getVipLevel()) == null || vipLevel.intValue() != 1) {
            str2 = "#76492B";
        } else {
            str2 = "#464B7E";
        }
        i.c(appCompatImageView, ColorStateList.valueOf(Color.parseColor(str2)));
        Glide.with((View) appCompatImageView).load(str).into((ImageView) appCompatImageView);
    }

    private final void x0() {
        CountDownTimer countDownTimer = this.f55565j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f55565j = null;
    }

    private final String y0() {
        int i11;
        SkuPromotionSku sku;
        Integer vipLevel;
        SkuPromotionItem skuPromotionItem = this.f55559d;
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

    /* access modifiers changed from: private */
    public final void z0() {
        if (isAdded() && !isRemoving()) {
            dismissAllowingStateLoss();
        }
    }

    public final MemberPromotionDialog J0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55563h = function0;
        return this;
    }

    public final MemberPromotionDialog K0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55561f = function0;
        return this;
    }

    public final MemberPromotionDialog L0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55562g = function0;
        return this;
    }

    public final MemberPromotionDialog M0(SkuPromotionItem skuPromotionItem) {
        this.f55559d = skuPromotionItem;
        if (this.f55558c != null) {
            N0();
            G0();
        }
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        if (bundle != null) {
            z0();
        }
    }

    public void onDestroyView() {
        x0();
        this.f55558c = null;
        super.onDestroyView();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        x0();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f55563h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onStart() {
        String str;
        String str2;
        super.onStart();
        if (!this.f55564i) {
            m.d(m.f55611a, this.f55559d, 0, 2, (Object) null);
            g.e(g.f55595a, 0, 1, (Object) null);
            this.f55564i = true;
            I0();
            Function0 function0 = this.f55562g;
            if (function0 != null) {
                function0.invoke();
            }
            this.f55566k = n.f63665a.b();
            f fVar = f.f52521a;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                str = activity.getClass().getSimpleName();
            } else {
                str = "";
            }
            fVar.h(str, "membership_offer_popup", this.f55566k, "", 2);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                str2 = activity2.getClass().getSimpleName();
            } else {
                str2 = "";
            }
            f.e(fVar, str2, "membership_offer_popup", this.f55566k, y0(), (String) null, 16, (Object) null);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(-1, -2);
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
            window.addFlags(2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(false);
        }
        k a11 = k.a(view);
        a11.f64103t.setOnClickListener(new a(this));
        a11.f64087d.setOnClickListener(new b(this));
        AppCompatImageView appCompatImageView = a11.f64087d;
        Intrinsics.g(appCompatImageView, "ivClose");
        A0(appCompatImageView);
        this.f55558c = a11;
        N0();
        G0();
    }
}
