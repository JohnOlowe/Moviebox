/*
 * Decompiled with CFR 0.152.
 */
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
import com.therouter.TheRouter;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.IPremiumApi$a;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import com.transsion.wrapperad.activate.ui.MemberPromotionView$a;
import ey.g;
import ii.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ti.n;
import zx.h;
import zx.i;
import zx.j;

public final class MemberPromotionView
extends FrameLayout {
    public static final MemberPromotionView$a Companion;
    private final g a;
    private boolean b;
    private final Runnable c;
    private String d;
    private float e;
    private float f;
    private boolean g;
    private final int h;
    private final float i;

    static {
        MemberPromotionView$a memberPromotionView$a;
        Companion = memberPromotionView$a = new MemberPromotionView$a(null);
    }

    public MemberPromotionView(Context context) {
        float f9;
        int n8;
        Intrinsics.h(context, "context");
        super(context);
        Object object = LayoutInflater.from(context);
        boolean bl = true;
        object = ey.g.c((LayoutInflater)object, this, bl);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        h h9 = new h(this);
        this.c = h9;
        this.d = "";
        this.h = n8 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.i = f9 = this.getResources().getDisplayMetrics().density * 48.0f;
        object = ((g)object).f;
        n8 = ((TextView)object).getPaintFlags() | 0x10;
        ((TextView)object).setPaintFlags(n8);
        this.setClickable(bl);
        this.setFocusable(bl);
        object = new i(context, this);
        this.setOnClickListener((View.OnClickListener)object);
    }

    public static /* synthetic */ Unit a(Activity activity, MemberPromotionView memberPromotionView, SkuPromotionItem skuPromotionItem) {
        return MemberPromotionView.i(activity, memberPromotionView, skuPromotionItem);
    }

    public static /* synthetic */ Unit b(MemberPromotionView memberPromotionView, Throwable throwable) {
        return MemberPromotionView.k(memberPromotionView, throwable);
    }

    public static /* synthetic */ Unit c(MemberPromotionView memberPromotionView) {
        return MemberPromotionView.j(memberPromotionView);
    }

    public static /* synthetic */ void d(MemberPromotionView memberPromotionView) {
        MemberPromotionView.g(memberPromotionView);
    }

    public static /* synthetic */ void e(Context context, MemberPromotionView memberPromotionView, View view) {
        MemberPromotionView.f(context, memberPromotionView, view);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static final void f(Context object, MemberPromotionView object2, View view) {
        Object object3;
        Class<IPremiumApi> clazz;
        void var0_2;
        boolean bl = object instanceof Activity;
        if (bl) {
            Activity activity = (Activity)object;
        } else {
            Object var0_3 = null;
        }
        void var4_9 = var0_2;
        if (var0_2 == null) {
            return;
        }
        super.h(true);
        Object object4 = com.transsion.baselib.helper.f.a;
        String string2 = var0_2.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        String string3 = ((MemberPromotionView)((Object)clazz)).d;
        String string4 = "";
        int n8 = 2;
        String string5 = "membership_push";
        ((f)object4).f(string2, string5, string3, string4, n8);
        Object[] objectArray = new Object[]{};
        clazz = IPremiumApi.class;
        Object object5 = object3 = TheRouter.d(clazz, objectArray);
        IPremiumApi iPremiumApi = (IPremiumApi)object3;
        if (iPremiumApi != null) {
            object4 = MemberSource.SOURCE_MEMBER_PROMOTION;
            int n9 = 24;
            n8 = 0;
            string2 = null;
            string5 = null;
            string3 = null;
            IPremiumApi$a.d(iPremiumApi, (Activity)var4_9, (MemberSource)object4, null, false, null, n9, null);
        }
    }

    private static final void g(MemberPromotionView memberPromotionView) {
        memberPromotionView.h(true);
        a$a.f(lg.a.a, "premium_discount", "\u4f1a\u5458PUSH\uff0c\u81ea\u52a8\u5173\u95ed", false, 4, null);
    }

    private final void h(boolean bl) {
        Object object = this.c;
        this.removeCallbacks((Runnable)object);
        this.setVisibility(8);
        boolean bl2 = this.b;
        if (bl2) {
            bl2 = false;
            this.b = false;
            object = ii.b.a;
            String string2 = "MemberPUSH";
            ((b)object).e(string2, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit i(Activity object, MemberPromotionView memberPromotionView, SkuPromotionItem object2) {
        Intrinsics.h(object2, "skuPromotionItem");
        Object object3 = ii.b.a;
        String string2 = "MemberPUSH";
        boolean bl = ((b)object3).a(string2);
        if (!bl) return Unit.a;
        bl = object instanceof BaseMusicFloatActivity;
        String string3 = null;
        if (bl) {
            Object object4 = object;
            object4 = (BaseMusicFloatActivity)object;
            bl = ((BaseMusicFloatActivity)object4).isShowMemberPushViewTip();
            if (bl) {
                boolean bl2;
                memberPromotionView.l((SkuPromotionItem)object2);
                memberPromotionView.setVisibility(0);
                memberPromotionView.b = bl2 = true;
                object2 = new j(memberPromotionView);
                ((b)object3).f(string2, (Function0)object2);
                object2 = memberPromotionView.c;
                long l8 = 5000L;
                memberPromotionView.postDelayed((Runnable)object2, l8);
                Object object5 = lg.a.a;
                int n8 = 4;
                String string4 = "premium_discount";
                String string5 = "\u4f1a\u5458PUSH\uff0c\u5c55\u793a";
                a$a.f((a$a)object5, string4, string5, false, n8, null);
                object3 = new Object[]{};
                object2 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])object3);
                if (object2 != null) {
                    object2.n();
                }
                memberPromotionView.d = object2 = n.a.b();
                object3 = com.transsion.baselib.helper.f.a;
                string2 = object.getClass().getSimpleName();
                object = "getSimpleName(...)";
                Intrinsics.g(string2, (String)object);
                string3 = memberPromotionView.d;
                object5 = "";
                int n9 = 2;
                object4 = "membership_push";
                ((f)object3).h(string2, (String)object4, string3, (String)object5, n9);
                return Unit.a;
            }
        }
        int n10 = 2;
        memberPromotionView = null;
        ii.b.d((b)object3, string2, false, n10, null);
        return Unit.a;
    }

    private static final Unit j(MemberPromotionView memberPromotionView) {
        memberPromotionView.h(true);
        a$a.f(lg.a.a, "premium_discount", "\u4f1a\u5458PUSH\uff0c\u88ab\u9ad8\u4f18\u573a\u666f\u5173\u95ed", false, 4, null);
        return Unit.a;
    }

    private static final Unit k(MemberPromotionView memberPromotionView, Throwable object) {
        Intrinsics.h(object, "it");
        a$a a$a = lg.a.a;
        object = ((Throwable)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u4f1a\u5458PUSH\uff0c\u4e0d\u6ee1\u8db3\u5c55\u793a\u6761\u4ef6 --> ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "premium_discount", string2, false, 4, null);
        memberPromotionView.setVisibility(8);
        return Unit.a;
    }

    private final void l(SkuPromotionItem object) {
        int n8;
        Object object2 = this.a.i;
        Object object3 = ((SkuPromotionItem)object).getPromotionContent();
        int n9 = 0;
        Double d9 = null;
        if (object3 != null) {
            object3 = ((SkuPromotionContent)object3).getTitle();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.a.h;
        object3 = ((SkuPromotionItem)object).getPromotionContent();
        if (object3 != null) {
            object3 = ((SkuPromotionContent)object3).getSubTitle();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.a.g;
        object3 = ((SkuPromotionItem)object).getSku();
        if (object3 != null) {
            object3 = ((SkuPromotionSku)object3).getCurrencySymbol();
        } else {
            n8 = 0;
            object3 = null;
        }
        Object object4 = ((SkuPromotionItem)object).getSku();
        object4 = object4 != null ? ((SkuPromotionSku)object4).getDiscountPrice() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(object4);
        object3 = stringBuilder.toString();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.a.f;
        object3 = ((SkuPromotionItem)object).getSku();
        if (object3 != null) {
            object3 = ((SkuPromotionSku)object3).getCurrencySymbol();
        } else {
            n8 = 0;
            object3 = null;
        }
        object = ((SkuPromotionItem)object).getSku();
        if (object != null) {
            d9 = ((SkuPromotionSku)object).getPrice();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(d9);
        object = ((StringBuilder)object).toString();
        ((TextView)object2).setText((CharSequence)object);
        object = this.a.g;
        object2 = "#FE7D2F";
        n8 = Color.parseColor((String)object2);
        int n10 = Color.parseColor((String)object2);
        n9 = Color.parseColor("#FB4C3D");
        ((GradientTextView)object).setGradientColors(n8, n10, n9);
    }

    public final void onActivityPause(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public final void onActivityResume(Activity object) {
        Intrinsics.h(object, "activity");
        this.setVisibility(8);
        Object object2 = ii.b.a;
        Class<IPremiumApi> clazz = "MemberPUSH";
        boolean bl = ((b)object2).a((String)((Object)clazz));
        if (!bl) {
            a$a.f(lg.a.a, "premium_discount", "\u4f1a\u5458PUSH\uff0c\u4e0d\u6ee1\u8db3\u5c55\u793a\u6761\u4ef6 --> AdSceneCoordinator.canShow = false", false, 4, null);
            return;
        }
        bl = false;
        object2 = new Object[]{};
        clazz = IPremiumApi.class;
        if ((object2 = (IPremiumApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            clazz = this.getContext();
            Intrinsics.g(clazz, "getContext(...)");
            zx.f f9 = new zx.f((Activity)object, this);
            object = new zx.g(this);
            object2.e((Context)((Object)clazz), f9, (Function1)object);
        }
    }

    protected void onDetachedFromWindow() {
        int n8 = this.getVisibility();
        n8 = n8 == 0 ? 1 : 0;
        this.h(n8 != 0);
        super.onDetachedFromWindow();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int n8;
        block9: {
            float f9;
            float f10;
            block6: {
                int n9;
                float f11;
                int n10;
                block7: {
                    block10: {
                        int n11;
                        block8: {
                            String string2 = "event";
                            Intrinsics.h(motionEvent, string2);
                            n11 = motionEvent.getActionMasked();
                            n10 = 0;
                            f11 = 0.0f;
                            n8 = 1;
                            if (!n11) break block6;
                            if (n11 == n8) break block7;
                            int n12 = 2;
                            if (n11 == n12) break block8;
                            int n13 = 3;
                            float f12 = 4.2E-45f;
                            if (n11 == n13) {
                                this.setPressed(false);
                                n13 = 0;
                                f12 = 0.0f;
                                motionEvent = null;
                                this.e = 0.0f;
                                this.f = 0.0f;
                                this.g = false;
                            }
                            break block9;
                        }
                        float f13 = motionEvent.getX();
                        f11 = this.e;
                        float f14 = (f13 = Math.abs(f13 - f11)) - (f11 = (float)(n10 = this.h));
                        n11 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                        if (n11 > 0) break block10;
                        float f15 = motionEvent.getY();
                        f13 = this.f;
                        float f16 = (f15 = Math.abs(f15 - f13)) - (f13 = (float)(n11 = this.h));
                        float f17 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
                        if (f17 <= 0) break block9;
                    }
                    this.g = n8;
                    break block9;
                }
                this.setPressed(false);
                float f18 = this.f;
                f11 = motionEvent.getY();
                f18 -= f11;
                float f19 = motionEvent.getX();
                f11 = this.e;
                f19 = Math.abs(f19 - f11);
                f11 = this.i;
                n10 = f18 == f11 ? 0 : (f18 > f11 ? 1 : -1);
                if (n10 >= 0 && (n9 = f18 == f19 ? 0 : (f18 > f19 ? 1 : -1)) > 0) {
                    this.h(n8 != 0);
                    a$a a$a = lg.a.a;
                    int n14 = 4;
                    String string3 = "premium_discount";
                    String string4 = "\u4f1a\u5458PUSH\uff0c\u4e0a\u6ed1\u5173\u95ed";
                    a$a.f(a$a, string3, string4, false, n14, null);
                } else {
                    n9 = this.g;
                    if (n9 == 0) {
                        this.performClick();
                    }
                }
                break block9;
            }
            this.e = f10 = motionEvent.getX();
            this.f = f9 = motionEvent.getY();
            this.g = false;
            this.setPressed(n8 != 0);
        }
        return n8 != 0;
    }

    public boolean performClick() {
        return super.performClick();
    }
}

