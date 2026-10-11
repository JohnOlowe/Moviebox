package com.transsion.wrapperad.activate.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.therouter.TheRouter;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import ey.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ti.n;
import zm.b;
import zx.h;
import zx.i;
import zx.j;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010!R\u0014\u00105\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u00107\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u0010-¨\u00069"}, d2 = {"Lcom/transsion/wrapperad/activate/ui/MemberPromotionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "wasShown", "", "h", "(Z)V", "Lcom/transsion/memberapi/SkuPromotionItem;", "skuPromotionItem", "l", "(Lcom/transsion/memberapi/SkuPromotionItem;)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "performClick", "()Z", "onDetachedFromWindow", "()V", "Landroid/app/Activity;", "activity", "onActivityResume", "(Landroid/app/Activity;)V", "onActivityPause", "Ley/g;", "a", "Ley/g;", "binding", "b", "Z", "isShowingNotified", "Ljava/lang/Runnable;", "c", "Ljava/lang/Runnable;", "autoDismissRunnable", "", "d", "Ljava/lang/String;", "traceId", "", "e", "F", "touchDownX", "f", "touchDownY", "g", "hasExceededTouchSlop", "", "I", "touchSlop", "i", "swipeUpCloseThreshold", "Companion", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberPromotionView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final g f70257a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f70258b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f70259c = new h(this);

    /* renamed from: d  reason: collision with root package name */
    private String f70260d = "";

    /* renamed from: e  reason: collision with root package name */
    private float f70261e;

    /* renamed from: f  reason: collision with root package name */
    private float f70262f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f70263g;

    /* renamed from: h  reason: collision with root package name */
    private final int f70264h;

    /* renamed from: i  reason: collision with root package name */
    private final float f70265i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MemberPromotionView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        g c11 = g.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f70257a = c11;
        this.f70264h = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f70265i = getResources().getDisplayMetrics().density * 48.0f;
        TextView textView = c11.f73070f;
        textView.setPaintFlags(textView.getPaintFlags() | 16);
        setClickable(true);
        setFocusable(true);
        setOnClickListener(new i(context, this));
    }

    /* access modifiers changed from: private */
    public static final void f(Context context, MemberPromotionView memberPromotionView, View view) {
        Activity activity;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Activity activity2 = activity;
        if (activity2 != null) {
            memberPromotionView.h(true);
            f fVar = f.f52521a;
            String simpleName = activity2.getClass().getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            fVar.f(simpleName, "membership_push", memberPromotionView.f70260d, "", 2);
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                IPremiumApi.a.d(iPremiumApi, activity2, MemberSource.SOURCE_MEMBER_PROMOTION, (b) null, false, (String) null, 24, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void g(MemberPromotionView memberPromotionView) {
        memberPromotionView.h(true);
        a.C0299a.f(lg.a.f27369a, "premium_discount", "会员PUSH，自动关闭", false, 4, (Object) null);
    }

    private final void h(boolean z10) {
        removeCallbacks(this.f70259c);
        setVisibility(8);
        if (this.f70258b) {
            this.f70258b = false;
            ii.b.f61994a.e("MemberPUSH", z10);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i(Activity activity, MemberPromotionView memberPromotionView, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(skuPromotionItem, "skuPromotionItem");
        ii.b bVar = ii.b.f61994a;
        if (bVar.a("MemberPUSH")) {
            if (!(activity instanceof BaseMusicFloatActivity) || !((BaseMusicFloatActivity) activity).isShowMemberPushViewTip()) {
                ii.b.d(bVar, "MemberPUSH", false, 2, (Object) null);
            } else {
                memberPromotionView.l(skuPromotionItem);
                memberPromotionView.setVisibility(0);
                memberPromotionView.f70258b = true;
                bVar.f("MemberPUSH", new j(memberPromotionView));
                memberPromotionView.postDelayed(memberPromotionView.f70259c, 5000);
                a.C0299a.f(lg.a.f27369a, "premium_discount", "会员PUSH，展示", false, 4, (Object) null);
                IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
                if (iPremiumApi != null) {
                    iPremiumApi.n();
                }
                memberPromotionView.f70260d = n.f63665a.b();
                f fVar = f.f52521a;
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                fVar.h(simpleName, "membership_push", memberPromotionView.f70260d, "", 2);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j(MemberPromotionView memberPromotionView) {
        memberPromotionView.h(true);
        a.C0299a.f(lg.a.f27369a, "premium_discount", "会员PUSH，被高优场景关闭", false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k(MemberPromotionView memberPromotionView, Throwable th2) {
        Intrinsics.h(th2, "it");
        a.C0299a aVar = lg.a.f27369a;
        String message = th2.getMessage();
        a.C0299a.f(aVar, "premium_discount", "会员PUSH，不满足展示条件 --> " + message, false, 4, (Object) null);
        memberPromotionView.setVisibility(8);
        return Unit.f74408a;
    }

    private final void l(SkuPromotionItem skuPromotionItem) {
        String str;
        String str2;
        String str3;
        Double d11;
        String str4;
        TextView textView = this.f70257a.f73073i;
        SkuPromotionContent promotionContent = skuPromotionItem.getPromotionContent();
        Double d12 = null;
        if (promotionContent != null) {
            str = promotionContent.getTitle();
        } else {
            str = null;
        }
        textView.setText(str);
        TextView textView2 = this.f70257a.f73072h;
        SkuPromotionContent promotionContent2 = skuPromotionItem.getPromotionContent();
        if (promotionContent2 != null) {
            str2 = promotionContent2.getSubTitle();
        } else {
            str2 = null;
        }
        textView2.setText(str2);
        GradientTextView gradientTextView = this.f70257a.f73071g;
        SkuPromotionSku sku = skuPromotionItem.getSku();
        if (sku != null) {
            str3 = sku.getCurrencySymbol();
        } else {
            str3 = null;
        }
        SkuPromotionSku sku2 = skuPromotionItem.getSku();
        if (sku2 != null) {
            d11 = sku2.getDiscountPrice();
        } else {
            d11 = null;
        }
        gradientTextView.setText(str3 + d11);
        TextView textView3 = this.f70257a.f73070f;
        SkuPromotionSku sku3 = skuPromotionItem.getSku();
        if (sku3 != null) {
            str4 = sku3.getCurrencySymbol();
        } else {
            str4 = null;
        }
        SkuPromotionSku sku4 = skuPromotionItem.getSku();
        if (sku4 != null) {
            d12 = sku4.getPrice();
        }
        textView3.setText(str4 + d12);
        this.f70257a.f73071g.setGradientColors(Color.parseColor("#FE7D2F"), Color.parseColor("#FE7D2F"), Color.parseColor("#FB4C3D"));
    }

    public final void onActivityPause(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public final void onActivityResume(Activity activity) {
        Intrinsics.h(activity, "activity");
        setVisibility(8);
        if (!ii.b.f61994a.a("MemberPUSH")) {
            a.C0299a.f(lg.a.f27369a, "premium_discount", "会员PUSH，不满足展示条件 --> AdSceneCoordinator.canShow = false", false, 4, (Object) null);
            return;
        }
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            iPremiumApi.e(context, new zx.f(activity, this), new zx.g(this));
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        boolean z10;
        if (getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        h(z10);
        super.onDetachedFromWindow();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f70261e = motionEvent.getX();
            this.f70262f = motionEvent.getY();
            this.f70263g = false;
            setPressed(true);
        } else if (actionMasked == 1) {
            setPressed(false);
            float y10 = this.f70262f - motionEvent.getY();
            float abs = Math.abs(motionEvent.getX() - this.f70261e);
            if (y10 >= this.f70265i && y10 > abs) {
                h(true);
                a.C0299a.f(lg.a.f27369a, "premium_discount", "会员PUSH，上滑关闭", false, 4, (Object) null);
            } else if (!this.f70263g) {
                performClick();
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                setPressed(false);
                this.f70261e = 0.0f;
                this.f70262f = 0.0f;
                this.f70263g = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f70261e) > ((float) this.f70264h) || Math.abs(motionEvent.getY() - this.f70262f) > ((float) this.f70264h)) {
            this.f70263g = true;
        }
        return true;
    }

    public boolean performClick() {
        return super.performClick();
    }
}
