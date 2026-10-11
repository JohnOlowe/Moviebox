/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.activate.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import ej.f$a;
import ej.f$b;
import hj.i;
import ie.h;
import ii.b;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ti.e;
import yx.a;
import yx.f;
import zx.k;
import zx.l;
import zx.m;
import zx.n;

public final class SwipeUpCloseView
extends FrameLayout {
    private View a;
    private PsActivateBean b;
    private float c;
    private final int d;
    private Activity e;

    public SwipeUpCloseView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public SwipeUpCloseView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public SwipeUpCloseView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.d = 100;
    }

    public /* synthetic */ SwipeUpCloseView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(SwipeUpCloseView swipeUpCloseView, Activity activity, View view) {
        SwipeUpCloseView.i(swipeUpCloseView, activity, view);
    }

    public static /* synthetic */ void b(SwipeUpCloseView swipeUpCloseView, Activity activity, View view) {
        SwipeUpCloseView.k(swipeUpCloseView, activity, view);
    }

    public static /* synthetic */ Unit c(SwipeUpCloseView swipeUpCloseView) {
        return SwipeUpCloseView.g(swipeUpCloseView);
    }

    public static /* synthetic */ Unit d(SwipeUpCloseView swipeUpCloseView, boolean bl) {
        return SwipeUpCloseView.j(swipeUpCloseView, bl);
    }

    private final void e(String string2, String string3, String string4, Boolean bl) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "ad_active_vip";
        hashMap.put("dialog_name", string5);
        String string6 = "module_name";
        hashMap.put(string6, string2);
        string2 = "activity_name";
        hashMap.put(string2, string3);
        if (string4 == null) {
            string4 = "";
        }
        hashMap.put("package_name", string4);
        string2 = String.valueOf(bl);
        hashMap.put("is_open_success", string2);
        i.a.s("SwipeUpCloseView", "click", hashMap);
    }

    private final void f(boolean bl) {
        this.setVisibility(8);
        this.b = null;
        ii.b.a.e("MemberActivateTip", true);
        yx.a.a.d(bl);
    }

    private static final Unit g(SwipeUpCloseView swipeUpCloseView) {
        swipeUpCloseView.setVisibility(8);
        ii.b.a.e("MemberActivateTip", true);
        return Unit.a;
    }

    private final String getClassTag() {
        String string2 = SwipeUpCloseView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void h(Activity object) {
        block11: {
            block12: {
                Throwable throwable2;
                Object object2;
                block10: {
                    Object object3;
                    Object object4;
                    block9: {
                        int n8;
                        object2 = this.a;
                        int n9 = 0;
                        object4 = null;
                        if (object2 == null) {
                            object2 = LayoutInflater.from(this.getContext());
                            n8 = R$layout.base_ui_activate_ad_view_layout;
                            this.a = object2 = ((LayoutInflater)object2).inflate(n8, null);
                            this.addView((View)object2);
                            object2 = this.a;
                            if (object2 != null && (object2 = (TextView)((View)object2).findViewById(n8 = R$id.tvBtn)) != null) {
                                object3 = this.b;
                                if (object3 != null) {
                                    object3 = ((PsActivateBean)object3).getButtonText();
                                } else {
                                    n8 = 0;
                                    object3 = null;
                                }
                                ((TextView)object2).setText((CharSequence)object3);
                                object3 = new l(this, (Activity)object);
                                ((View)object2).setOnClickListener((View.OnClickListener)object3);
                            }
                            if ((object2 = this.a) != null && (object2 = (ImageView)((View)object2).findViewById(n8 = R$id.ivClose)) != null) {
                                object3 = new m(this, (Activity)object);
                                ((View)object2).setOnClickListener((View.OnClickListener)object3);
                            }
                        }
                        object = this.a;
                        object2 = "getContext(...)";
                        if (object != null && (object = (ShapeableImageView)((View)object).findViewById(n8 = R$id.ivIcon)) != null) {
                            object3 = ej.f.a;
                            Object object5 = this.getContext();
                            Intrinsics.g(object5, (String)object2);
                            object3 = ((f$a)object3).m((Context)object5);
                            object5 = this.b;
                            if (object5 != null) {
                                object4 = ((PsActivateBean)object5).getIconUrl();
                            }
                            object4 = ((f$b)object3).g((String)object4);
                            ((f$b)object4).d((ImageView)object);
                        }
                        if ((object = this.a) == null || (object = (TextView)((View)object).findViewById(n9 = R$id.tvTitle)) == null) break block11;
                        try {
                            object4 = Result.Companion;
                            object4 = yx.a.a;
                            object3 = this.getContext();
                            Intrinsics.g(object3, (String)object2);
                            object2 = this.b;
                            if (object2 != null && (object2 = ((PsActivateBean)object2).getAppName()) != null) break block9;
                        }
                        catch (Throwable throwable2) {
                            break block10;
                        }
                        object2 = "";
                    }
                    object2 = ((a)object4).a((Context)object3, (String)object2);
                    ((TextView)object).setText((CharSequence)object2);
                    object = Unit.a;
                    object = Result.constructor-impl(object);
                    break block12;
                }
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object);
        }
    }

    private static final void i(SwipeUpCloseView swipeUpCloseView, Activity object, View object2) {
        object2 = ti.e.a;
        Context context = swipeUpCloseView.getContext();
        Object object3 = swipeUpCloseView.b;
        String string2 = null;
        object3 = object3 != null ? ((PsActivateBean)object3).getPackageName() : null;
        boolean bl = ((e)object2).b(context, (String)object3);
        context = null;
        if (bl) {
            object3 = f.a;
            n n8 = new n(swipeUpCloseView);
            ((f)object3).n(n8);
        } else {
            object3 = lg.a.a;
            String string3 = swipeUpCloseView.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> showView() --> \u6253\u5f00\u5e94\u7528\u5931\u8d25 --> \u5173\u95ed\u5b9e\u6548\u5e7f\u544a");
            string3 = stringBuilder.toString();
            int n9 = 2;
            a$a.g((a$a)object3, string3, false, n9, null);
        }
        object = object.getClass().getSimpleName();
        Intrinsics.g(object, "getSimpleName(...)");
        object3 = swipeUpCloseView.b;
        if (object3 != null) {
            string2 = ((PsActivateBean)object3).getPackageName();
        }
        object2 = bl;
        swipeUpCloseView.e("open", (String)object, string2, (Boolean)object2);
        swipeUpCloseView.f(false);
    }

    private static final Unit j(SwipeUpCloseView object, boolean bl) {
        int n8 = 2;
        if (bl) {
            a$a a$a = lg.a.a;
            object = ((SwipeUpCloseView)object).getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> showView() --> \u6fc0\u6d3b\u6210\u529f");
            object = stringBuilder.toString();
            a$a.g(a$a, (String)object, false, n8, null);
        } else {
            a$a a$a = lg.a.a;
            object = ((SwipeUpCloseView)object).getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> showView() --> \u6fc0\u6d3b\u5931\u8d25");
            object = stringBuilder.toString();
            a$a.g(a$a, (String)object, false, n8, null);
        }
        return Unit.a;
    }

    private static final void k(SwipeUpCloseView swipeUpCloseView, Activity object, View object2) {
        object = object.getClass().getSimpleName();
        Intrinsics.g(object, "getSimpleName(...)");
        object2 = swipeUpCloseView.b;
        object2 = object2 != null ? ((PsActivateBean)object2).getPackageName() : null;
        Boolean bl = Boolean.FALSE;
        swipeUpCloseView.e("close", (String)object, (String)object2, bl);
        swipeUpCloseView.f(true);
    }

    private final void l(int n8) {
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = n8;
        this.setLayoutParams(layoutParams);
    }

    /*
     * WARNING - void declaration
     */
    public final void onActivityPause(Activity object) {
        boolean bl;
        String string2 = "activity";
        Intrinsics.h(object, string2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9 && (bl = h.a((Activity)object))) {
            void var5_9;
            int n10 = this.getVisibility();
            n8 = 0;
            string2 = null;
            if (n10 == 0) {
                boolean bl2 = true;
            } else {
                boolean bl3 = false;
                object = null;
            }
            n9 = 8;
            this.setVisibility(n9);
            ii.b.a.e("MemberActivateTip", (boolean)var5_9);
            object = lg.a.a;
            String string3 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> onActivityPause() --> \u753b\u4e2d\u753b\u6a21\u5f0f --> \u5173\u95ed\u5b9e\u6548\u5e7f\u544a");
            string3 = stringBuilder.toString();
            int n11 = 2;
            a$a.g((a$a)object, string3, false, n11, null);
        }
    }

    public final void onActivityResume(Activity activity) {
        HashMap<String, String> hashMap;
        Object object = "activity";
        Intrinsics.h(activity, (String)object);
        int n8 = 8;
        this.setVisibility(n8);
        b b9 = ii.b.a;
        String string2 = "MemberActivateTip";
        boolean bl = b9.a(string2);
        if (!bl) {
            return;
        }
        PsActivateBean psActivateBean = yx.a.a.e(activity);
        boolean bl2 = Intrinsics.c(psActivateBean, hashMap = this.b);
        if (!bl2 && psActivateBean != null) {
            hashMap = new HashMap<String, String>();
            hashMap.put("dialog_name", "ad_active_vip");
            Object object2 = activity.getClass().getSimpleName();
            String string3 = "activity_name";
            hashMap.put(string3, (String)object2);
            object2 = psActivateBean.getPackageName();
            if (object2 == null) {
                object2 = "";
            }
            hashMap.put("package_name", (String)object2);
            object2 = i.a;
            string3 = "LongVodActivateDialog";
            String string4 = "dialog_show";
            ((i)object2).s(string3, string4, hashMap);
        }
        this.e = activity;
        this.b = psActivateBean;
        bl2 = false;
        hashMap = null;
        if (psActivateBean != null) {
            bl = b9.a(string2);
            if (!bl) {
                this.setVisibility(n8);
                return;
            }
            this.setVisibility(0);
            object = new k(this);
            b9.f(string2, (Function0)object);
            this.h(activity);
        } else {
            int n9 = 2;
            bl = false;
            psActivateBean = null;
            ii.b.d(b9, string2, false, n9, null);
            this.setVisibility(n8);
        }
    }

    protected void onConfigurationChanged(Configuration object) {
        String string2 = "newConfig";
        Intrinsics.h(object, string2);
        super.onConfigurationChanged((Configuration)object);
        int n8 = ((Configuration)object).orientation;
        int n9 = 1;
        float f9 = Float.MIN_VALUE;
        int n10 = 2;
        if (n8 != n9) {
            if (n8 == n10) {
                object = lg.a.a;
                string2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> onConfigurationChanged() --> \u6a2a\u5c4f \u6a21\u5f0f");
                string2 = stringBuilder.toString();
                a$a.g((a$a)object, string2, false, n10, null);
                float f10 = 336.0f;
                n8 = a0.a(f10);
                this.l(n8);
            }
        } else {
            object = lg.a.a;
            string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> onConfigurationChanged() --> \u7ad6\u5c4f \u6a21\u5f0f");
            string2 = stringBuilder.toString();
            a$a.g((a$a)object, string2, false, n10, null);
            n8 = y.e();
            f9 = 12.0f;
            n9 = a0.a(f9) * n10;
            this.l(n8 -= n9);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f9;
        Object object = "event";
        Intrinsics.h(motionEvent, (String)object);
        int n8 = motionEvent.getAction();
        int n9 = 1;
        if (n8) {
            if (n8 == n9) {
                float f10 = this.c;
                float f11 = motionEvent.getY();
                int n10 = this.d;
                float f12 = (f10 -= f11) - (f11 = (float)n10);
                n8 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                if (n8 > 0) {
                    object = this.e;
                    if (object != null) {
                        object = object.getClass().getSimpleName();
                        Intrinsics.g(object, "getSimpleName(...)");
                        Object object2 = this.b;
                        if (object2 != null) {
                            object2 = ((PsActivateBean)object2).getPackageName();
                        } else {
                            n10 = 0;
                            f11 = 0.0f;
                            object2 = null;
                        }
                        Boolean bl = Boolean.FALSE;
                        String string2 = "close_swipe";
                        this.e(string2, (String)object, (String)object2, bl);
                    }
                    this.f(n9 != 0);
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        this.c = f9 = motionEvent.getY();
        return n9 != 0;
    }
}

