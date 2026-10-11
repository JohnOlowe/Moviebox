/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.h;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.util.c;
import com.transsion.publish.PublishManager;
import com.transsion.publish.R$color;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.BaseFloatView;
import com.transsion.publish.view.UploadView$a;
import com.transsion.publish.view.UploadView$b;
import com.transsion.publish.view.UploadView$c;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import nh.m;
import nh.n;
import np.p;
import np.q;
import np.r;
import np.s;
import np.t;
import np.v;

public final class UploadView
extends BaseFloatView
implements u {
    public static final UploadView$a Companion;
    public static final int failed = 3;
    public static final int posting = 1;
    public static final int success = 2;
    private static final String w;
    private PublishResult e;
    private final long f;
    private String g;
    private TextView h;
    private TextView i;
    private ImageView j;
    private TextView k;
    private RelativeLayout l;
    private w m;
    private String n;
    private int o;
    private long p;
    private boolean q;
    private boolean r;
    private final Runnable s;
    private final Runnable t;
    private final Runnable u;
    private final UploadView$c v;

    static {
        UploadView$a uploadView$a;
        Companion = uploadView$a = new UploadView$a(null);
        w = "UploadView";
    }

    public UploadView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
        this.f = 5000L;
        this.n = "";
        Object object = new w(this);
        this.m = object;
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        ((w)object).n(lifecycle$State);
        this.s = object = new p(this);
        this.t = object = new q(this);
        this.u = object = new r(this);
        this.v = object = new UploadView$c();
        this.x(context);
    }

    public UploadView(Context context, AttributeSet object) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object);
        this.f = 5000L;
        this.n = "";
        this.m = object = new w(this);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        ((w)object).n(lifecycle$State);
        this.s = object = new p(this);
        this.t = object = new q(this);
        this.u = object = new r(this);
        this.v = object = new UploadView$c();
        this.x(context);
    }

    public UploadView(Context context, AttributeSet object, int n8) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        this.f = 5000L;
        this.n = "";
        this.m = object = new w(this);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        ((w)object).n(lifecycle$State);
        this.s = object = new p(this);
        this.t = object = new q(this);
        this.u = object = new r(this);
        this.v = object = new UploadView$c();
        this.x(context);
    }

    private final boolean A() {
        int n8;
        Locale locale = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale(locale);
        if (n9 != (n8 = 1)) {
            n8 = 0;
        }
        return n8 != 0;
    }

    private static final void B(UploadView object) {
        m m8 = nh.m.a;
        object = ((UploadView)object).v;
        m8.m((n)object);
    }

    private final void C() {
        v v8 = new v(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PublishResult.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, v8);
    }

    private static final Unit D(UploadView uploadView, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        uploadView.showFloatView(publishResult);
        return Unit.a;
    }

    private final void E() {
        PublishManager.Companion.a().retry();
    }

    private static final void F(UploadView uploadView) {
        uploadView.v(true);
    }

    private final void G() {
        int n8;
        this.u();
        Object object = null;
        this.q = false;
        this.r = false;
        Object object2 = this.h;
        if (object2 != null) {
            int n9 = 8;
            ((View)object2).setVisibility(n9);
        }
        if ((object2 = this.i) != null) {
            ((View)object2).setVisibility(0);
        }
        this.v(false);
        object = this.i;
        if (object != null) {
            n8 = R$string.postint_state_fail;
            ((TextView)object).setText(n8);
        }
        if ((object = this.k) != null) {
            n8 = R$string.postint_state_retry;
            ((TextView)object).setText(n8);
        }
        if ((object = this.k) != null) {
            n8 = com.blankj.utilcode.util.h.a(com.tn.lib.widget.R$color.cl01);
            ((TextView)object).setTextColor(n8);
        }
        object = this.getH();
        object2 = this.s;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.getH();
        object2 = this.u;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.getH();
        object2 = this.u;
        long l8 = this.f;
        long l9 = 2;
        ((Handler)object).postDelayed((Runnable)object2, l8 *= l9);
    }

    private final void H() {
        this.s();
        TextView textView = this.h;
        int n8 = 0;
        String string2 = null;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if ((textView = this.i) != null) {
            textView.setVisibility(0);
        }
        if ((textView = this.i) != null) {
            n8 = R$string.postint_state_posted;
            textView.setText(n8);
        }
        if ((textView = this.k) != null) {
            n8 = R$string.postint_state_cancel;
            textView.setText(n8);
        }
        if ((textView = this.h) != null) {
            string2 = "0%";
            textView.setText(string2);
        }
    }

    private final void I() {
        int n8;
        int n9;
        long l8 = this.p;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            l8 = System.currentTimeMillis();
            l9 = this.p;
            long l12 = (l8 -= l9) - (l9 = 3000L);
            l11 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l11 <= 0) {
                this.clearAnimation();
                this.dismiss();
                return;
            }
        }
        this.t();
        l11 = 0;
        Handler handler = null;
        this.q = false;
        this.r = false;
        Object object = this.h;
        if (object != null) {
            n9 = 8;
            ((View)object).setVisibility(n9);
        }
        if ((object = this.i) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = this.i) != null) {
            n9 = R$string.postint_state_posted;
            ((TextView)object).setText(n9);
        }
        if ((n8 = this.o) == (n9 = 1)) {
            object = this.k;
            if (object != null) {
                String string2 = "";
                ((TextView)object).setText(string2);
            }
        } else {
            object = this.k;
            if (object != null) {
                n9 = com.tn.lib.widget.R$string.View;
                ((TextView)object).setText(n9);
                object = Unit.a;
            }
        }
        if ((object = this.k) != null) {
            n9 = com.blankj.utilcode.util.h.a(R$color.color_191F2B);
            ((TextView)object).setTextColor(n9);
        }
        if ((object = this.k) != null) {
            n9 = R$drawable.bg_btn_01_radius_4;
            ((View)object).setBackgroundResource(n9);
        }
        this.v(false);
        handler = this.getH();
        object = this.s;
        handler.removeCallbacks((Runnable)object);
        handler = this.getH();
        object = this.u;
        handler.removeCallbacks((Runnable)object);
        handler = this.getH();
        object = this.u;
        l9 = this.f;
        handler.postDelayed((Runnable)object, l9);
        handler = this.getH();
        object = new s(this);
        l9 = this.f;
        long l13 = 1000;
        handler.postDelayed((Runnable)object, l9 += l13);
        this.p = l8 = System.currentTimeMillis();
    }

    private static final void J(UploadView uploadView) {
        boolean bl = uploadView.isShow();
        if (bl) {
            long l8;
            uploadView.p = l8 = 0L;
            uploadView.clearAnimation();
            uploadView.dismiss();
        }
    }

    private final void K(Integer object) {
        this.s();
        Object object2 = a.a;
        String string2 = w;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("uploading:");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object2, string2, (String)charSequence, false, n8, null);
        object2 = this.h;
        int n9 = 0;
        string2 = null;
        if (object2 != null) {
            ((View)object2).setVisibility(0);
        }
        if ((object2 = this.i) != null) {
            ((View)object2).setVisibility(0);
        }
        if ((object2 = this.i) != null) {
            n9 = R$string.postint_state_posted;
            ((TextView)object2).setText(n9);
        }
        if ((object2 = this.k) != null) {
            n9 = R$string.postint_state_cancel;
            ((TextView)object2).setText(n9);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append("%");
        object = ((StringBuilder)object2).toString();
        object2 = this.h;
        if (object2 != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return w;
    }

    public static final /* synthetic */ void access$setLastSucceedTime$p(UploadView uploadView, long l8) {
        uploadView.p = l8;
    }

    public static /* synthetic */ void k(UploadView uploadView) {
        UploadView.B(uploadView);
    }

    public static /* synthetic */ void l(UploadView uploadView) {
        UploadView.F(uploadView);
    }

    public static /* synthetic */ void m(UploadView uploadView, Context context, View view) {
        UploadView.z(uploadView, context, view);
    }

    public static /* synthetic */ Unit n(UploadView uploadView, PublishResult publishResult) {
        return UploadView.D(uploadView, publishResult);
    }

    public static /* synthetic */ void o(UploadView uploadView) {
        UploadView.J(uploadView);
    }

    public static /* synthetic */ void p(UploadView uploadView) {
        UploadView.r(uploadView);
    }

    public static /* synthetic */ void q(View view) {
        UploadView.y(view);
    }

    private static final void r(UploadView uploadView) {
        uploadView.w();
    }

    private final void s() {
        boolean bl = this.r;
        if (!bl) {
            Handler handler = this.getH();
            Runnable runnable2 = this.s;
            handler.removeCallbacks(runnable2);
            handler = this.getH();
            runnable2 = this.s;
            long l8 = 3000L;
            handler.postDelayed(runnable2, l8);
            this.r = bl = true;
        }
    }

    private final void t() {
    }

    private final void u() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            Object object2 = this.v;
            ((m)object).l((n)object2);
            object = this.getH();
            object2 = this.t;
            ((Handler)object).removeCallbacks((Runnable)object2);
            object = this.getH();
            object2 = this.t;
            long l8 = 3600000L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    private final void v(boolean n8) {
        long l8 = 500L;
        int n9 = -1082130432;
        float f9 = -1.0f;
        int n10 = 1065353216;
        float f10 = 1.0f;
        if (n8 != 0) {
            float f11;
            Object object = this.l;
            int n11 = 8;
            if (object != null && (n8 = ((View)object).getVisibility()) == n11) {
                return;
            }
            this.A();
            boolean bl = this.A();
            if (bl) {
                int n12 = n10;
                f11 = f10;
            } else {
                int n13 = n9;
                f11 = f9;
            }
            int n14 = 1;
            int n15 = 1;
            float f12 = Float.MIN_VALUE;
            boolean bl2 = false;
            int n16 = 1;
            int n17 = 1;
            boolean bl3 = false;
            object = new TranslateAnimation(n15, 0.0f, n16, f11, n17, 0.0f, n14, 0.0f);
            ((Animation)object).setDuration(l8);
            RelativeLayout relativeLayout = this.l;
            if (relativeLayout != null) {
                relativeLayout.startAnimation((Animation)object);
            }
            if ((object = this.l) != null) {
                ((View)object).setVisibility(n11);
            }
        } else {
            float f13;
            Object object = this.l;
            if (object != null && (n8 = ((View)object).getVisibility()) == 0) {
                return;
            }
            boolean bl = this.A();
            if (bl) {
                int n18 = n10;
                f13 = f10;
            } else {
                int n19 = n9;
                f13 = f9;
            }
            this.A();
            int n20 = 1;
            boolean bl4 = false;
            int n21 = 1;
            int n22 = 1;
            boolean bl5 = false;
            int n23 = 1;
            float f14 = Float.MIN_VALUE;
            boolean bl6 = false;
            object = new TranslateAnimation(n21, f13, n22, 0.0f, n23, 0.0f, n20, 0.0f);
            ((Animation)object).setDuration(l8);
            RelativeLayout relativeLayout = this.l;
            if (relativeLayout != null) {
                relativeLayout.startAnimation((Animation)object);
            }
            if ((object = this.l) != null) {
                relativeLayout = null;
                ((View)object).setVisibility(0);
            }
        }
    }

    private final void w() {
        Object object = new int[2];
        this.getLocationOnScreen((int[])object);
        float f9 = object[1];
        float f10 = this.getHeight();
        f9 = -(f9 + f10);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, f9);
        translateAnimation.setDuration(700L);
        object = new UploadView$b;
        object(this);
        translateAnimation.setAnimationListener((Animation.AnimationListener)object);
        this.startAnimation(translateAnimation);
    }

    private final void x(Context object) {
        Object object2;
        Object object3 = LayoutInflater.from((Context)object);
        int n8 = R$layout.upload_float_view;
        ((LayoutInflater)object3).inflate(n8, (ViewGroup)this);
        int n9 = R$id.ufv_tv_status;
        this.i = object3 = (TextView)this.findViewById(n9);
        n9 = R$id.ufv_tv_progress;
        this.h = object3 = (TextView)this.findViewById(n9);
        n9 = R$id.ufv_iv_retry;
        this.j = object3 = (ImageView)this.findViewById(n9);
        n9 = R$id.right_state;
        this.k = object3 = (TextView)this.findViewById(n9);
        n9 = R$id.ufv_view2;
        this.l = object3 = (RelativeLayout)this.findViewById(n9);
        n8 = -1;
        float f9 = 0.0f / 0.0f;
        int n10 = -2;
        float f10 = 0.0f / 0.0f;
        object3 = new ConstraintLayout$b(n8, n10);
        this.setLayoutParams((ConstraintLayout$b)object3);
        n9 = d.c();
        if (n9 == 0) {
            object3 = this.getLayoutParams();
            if (object3 != null) {
                f9 = 68.0f;
                ((ViewGroup.MarginLayoutParams)object3).topMargin = n8 = a0.a(f9);
            }
        } else {
            object2 = this.getLayoutParams();
            if (object2 != null) {
                f10 = 48.0f;
                n10 = a0.a(f10);
                ((ViewGroup.MarginLayoutParams)object2).topMargin = n9 += n10;
            }
        }
        object3 = this.getLayoutParams();
        n8 = 1098907648;
        f9 = 16.0f;
        if (object3 != null) {
            n10 = a0.a(f9);
            ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n10);
        }
        if ((object3 = this.getLayoutParams()) != null) {
            n8 = a0.a(f9);
            ((ViewGroup.MarginLayoutParams)object3).setMarginEnd(n8);
        }
        if ((object3 = this.j) != null) {
            object2 = new t();
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = this.k) != null) {
            object2 = new np.u(this, (Context)object);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.h) != null) {
            object3 = "";
            ((TextView)object).setText((CharSequence)object3);
        }
        this.C();
    }

    private static final void y(View view) {
    }

    private static final void z(UploadView object, Context object2, View object3) {
        int n8;
        object3 = c.a;
        Object object4 = ((UploadView)object).k;
        if (object4 != null) {
            n8 = ((View)object4).getId();
        } else {
            n8 = 0;
            object4 = null;
        }
        long l8 = 2000L;
        boolean n9 = ((c)object3).a(n8, l8);
        if (n9) {
            return;
        }
        object3 = ((UploadView)object).k;
        n8 = 0;
        object4 = null;
        if (object3 != null) {
            object3 = ((TextView)object3).getText();
        } else {
            boolean bl = false;
            object3 = null;
        }
        int n10 = R$string.postint_state_cancel;
        Object object5 = ((Context)object2).getString(n10);
        n10 = TextUtils.equals((CharSequence)object3, (CharSequence)object5) ? 1 : 0;
        if (n10 != 0) {
            object2 = PublishManager.Companion.a();
            ((PublishManager)object2).cancel();
            super.w();
            object4 = a.a;
            object5 = w;
            int n11 = 4;
            boolean bl = false;
            String string2 = "click cancel";
            Object var13_21 = null;
            a$a.f((a$a)object4, (String)object5, string2, false, n11, null);
        } else {
            n10 = R$string.postint_state_retry;
            object5 = ((Context)object2).getString(n10);
            if ((n10 = (int)(TextUtils.equals((CharSequence)object3, (CharSequence)object5) ? 1 : 0)) != 0) {
                super.E();
                super.w();
                a$a a$a = a.a;
                String string3 = w;
                int n12 = 4;
                String string4 = "click retry";
                boolean bl = false;
                a$a.f(a$a, string3, string4, false, n12, null);
            } else {
                n10 = com.tn.lib.widget.R$string.View;
                object5 = ((Context)object2).getString(n10);
                boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)object5);
                if (bl) {
                    object5 = a.a;
                    String string5 = w;
                    int n13 = 4;
                    boolean bl2 = false;
                    String string6 = "click view now";
                    boolean bl3 = false;
                    Object var15_27 = null;
                    a$a.f((a$a)object5, string5, string6, false, n13, null);
                    ((UploadView)object).p = l8 = 0L;
                    ((View)object).clearAnimation();
                    ((BaseFloatView)object).dismiss();
                    object3 = ((UploadView)object).n;
                    boolean bl4 = TextUtils.isEmpty((CharSequence)object3);
                    if (!bl4) {
                        object3 = TheRouter.c("/post/detail");
                        string5 = ((UploadView)object).g;
                        object3 = ((Navigator)object3).K("page_from", string5);
                        object5 = "id";
                        object = ((UploadView)object).n;
                        object = ((Navigator)object3).K((String)object5, (String)object);
                        int n14 = 2;
                        Navigator.x((Navigator)object, (Context)object2, null, n14, null);
                    }
                }
            }
        }
    }

    public Lifecycle getLifecycle() {
        w w8 = this.m;
        Intrinsics.e(w8);
        return w8;
    }

    public final void setPageName(String string2) {
        this.g = string2;
    }

    public final void showFloatView(PublishResult serializable) {
        int n8;
        int n9;
        Object object;
        int n10;
        this.e = serializable;
        if (serializable != null) {
            n10 = serializable.getState();
            object = n10;
        } else {
            n10 = 0;
            object = null;
        }
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 2)) {
            this.G();
        } else if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 1)) {
            int n11;
            this.n = object = serializable.getPostId();
            this.o = n11 = serializable.getSource();
            this.I();
        } else {
            int n12;
            int n13;
            String string2 = "";
            if (object != null && (n8 = ((Integer)object).intValue()) == 0) {
                this.n = string2;
                this.H();
            } else if (object != null && (n8 = ((Integer)object).intValue()) == (n13 = 3)) {
                int n14 = serializable.getProgress();
                serializable = Integer.valueOf(n14);
                this.K((Integer)serializable);
            } else if (object != null && (n12 = ((Integer)object).intValue()) == (n10 = 4)) {
                this.n = string2;
                this.dismiss();
            }
        }
    }
}

