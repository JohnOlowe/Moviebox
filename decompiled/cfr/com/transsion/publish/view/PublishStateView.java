/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.u;
import com.therouter.TheRouter;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.c;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.BaseFloatView;
import com.transsion.publish.view.CircleProgressBar;
import com.transsion.publish.view.UploadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import np.k;
import np.l;
import np.m;
import np.n;

public final class PublishStateView
extends BaseFloatView {
    private PublishResult e;
    private final String f;
    private CircleProgressBar g;
    private ImageView h;
    private TextView i;
    private RelativeLayout j;
    private int k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private boolean s;
    private Integer t;
    private final Lazy u;

    public PublishStateView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
        this.f = "TNPublish";
        this.k = 2;
        Object object = "";
        this.l = object;
        this.m = object;
        this.n = object;
        this.o = object;
        this.p = object;
        this.q = object;
        this.r = object;
        this.s = true;
        object = new k();
        this.u = object = LazyKt.b((Function0)object);
        this.o(context);
    }

    public PublishStateView(Context context, AttributeSet object) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object);
        this.f = "TNPublish";
        this.k = 2;
        this.l = object = "";
        this.m = object;
        this.n = object;
        this.o = object;
        this.p = object;
        this.q = object;
        this.r = object;
        this.s = true;
        object = new k();
        this.u = object = LazyKt.b((Function0)object);
        this.o(context);
    }

    public PublishStateView(Context context, AttributeSet object, int n8) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        this.f = "TNPublish";
        this.k = 2;
        this.l = object = "";
        this.m = object;
        this.n = object;
        this.o = object;
        this.p = object;
        this.q = object;
        this.r = object;
        this.s = true;
        object = new k();
        this.u = object = LazyKt.b((Function0)object);
        this.o(context);
    }

    private final IPublishApi getPublishedApi() {
        return (IPublishApi)this.u.getValue();
    }

    public static /* synthetic */ void k(PublishStateView publishStateView, Context context, View view) {
        PublishStateView.p(publishStateView, context, view);
    }

    public static /* synthetic */ void l(PublishStateView publishStateView) {
        PublishStateView.t(publishStateView);
    }

    public static /* synthetic */ Unit m(PublishStateView publishStateView, PublishResult publishResult) {
        return PublishStateView.r(publishStateView, publishResult);
    }

    public static /* synthetic */ IPublishApi n() {
        return PublishStateView.s();
    }

    private final void o(Context object) {
        m m8;
        Object object2 = LayoutInflater.from((Context)object);
        int n8 = R$layout.view_publish_state;
        ((LayoutInflater)object2).inflate(n8, (ViewGroup)this);
        int n9 = R$id.circles_bar;
        this.g = object2 = (CircleProgressBar)this.findViewById(n9);
        n9 = R$id.iv_btn;
        this.h = object2 = (ImageView)this.findViewById(n9);
        n9 = R$id.tvContent;
        this.i = object2 = (TextView)this.findViewById(n9);
        n8 = 0;
        if (object2 != null) {
            int n10 = this.s;
            if (n10 != 0) {
                n10 = 0;
                m8 = null;
            } else {
                n10 = 8;
            }
            ((View)object2).setVisibility(n10);
        }
        n9 = R$id.rl_layout;
        this.j = object2 = (RelativeLayout)this.findViewById(n9);
        if (object2 != null) {
            m8 = new m(this, (Context)object);
            ((View)object2).setOnClickListener(m8);
        }
        this.q();
        object = this.g;
        if (object != null) {
            ((CircleProgressBar)object).setProgress(0);
        }
    }

    private static final void p(PublishStateView publishStateView, Context context, View view) {
        int n8;
        int n9;
        boolean bl;
        boolean bl2;
        int n10;
        Object object = publishStateView;
        Object object2 = context;
        Object object3 = c.a;
        int n92 = R$id.rl_layout;
        long l8 = 2000L;
        boolean n102 = ((c)object3).a(n92, l8);
        if (n102) {
            return;
        }
        object3 = publishStateView.getPublishedApi();
        n92 = 1;
        if (object3 != null && (n10 = object3.d()) == n92 && (bl2 = ((nh.m)(object3 = nh.m.a)).e()) && (object3 = publishStateView.getPublishedApi()) != null && !(bl = object3.f())) {
            publishStateView.u(context);
            return;
        }
        object3 = publishStateView.getPublishedApi();
        if (object3 != null) {
            object3.c();
        }
        if ((n9 = ((PublishStateView)object).k) == (n8 = 2)) {
            object3 = publishStateView.getPublishedApi();
            if (object3 != null) {
                object3.b((Context)object2);
            }
            object2 = lg.a.a;
            String string2 = ((PublishStateView)object).f;
            int n11 = 4;
            boolean bl3 = false;
            Object var14_24 = null;
            String string3 = "click type_post_publish";
            Object var16_30 = null;
            a$a.f((a$a)object2, string2, string3, false, n11, null);
        } else if (n9 == n92) {
            object3 = publishStateView.getPublishedApi();
            if (object3 != null) {
                String string4 = ((PublishStateView)object).l;
                String string5 = ((PublishStateView)object).m;
                String string6 = ((PublishStateView)object).n;
                String string7 = ((PublishStateView)object).o;
                int n12 = ((PublishStateView)object).k;
                object2 = context;
                object3.g(context, string4, string5, string6, string7, n12);
            }
            a$a a$a = lg.a.a;
            String string8 = ((PublishStateView)object).f;
            int n13 = 4;
            boolean bl4 = false;
            String string9 = "click type_star_publish";
            a$a.f(a$a, string8, string9, false, n13, null);
        } else {
            n92 = 3;
            if (n9 == n92) {
                String string10;
                String string11;
                String string12;
                object3 = publishStateView.getPublishedApi();
                if (object3 != null) {
                    string12 = ((PublishStateView)object).l;
                    String string13 = ((PublishStateView)object).m;
                    string11 = ((PublishStateView)object).n;
                    string10 = ((PublishStateView)object).o;
                    int n14 = ((PublishStateView)object).k;
                    object2 = context;
                    object3.e(context, string12, string13, string11, string10, n14);
                }
                a a9 = a.a;
                int n15 = 60;
                String string14 = "subjectdetail";
                String string15 = "post";
                boolean bl5 = false;
                boolean bl6 = false;
                a.j(a9, string14, string15, null, null, null, null, n15, null);
                object3 = lg.a.a;
                object2 = ((PublishStateView)object).f;
                n8 = 4;
                string11 = null;
                boolean bl7 = false;
                string10 = null;
                object = object3;
                object3 = object2;
                object2 = "click type_post_detail";
                n92 = 0;
                string12 = null;
                a$a.f((a$a)object, (String)object3, (String)object2, false, n8, null);
            } else {
                n92 = 4;
                if (n9 == n92) {
                    String string16;
                    String string17;
                    object3 = publishStateView.getPublishedApi();
                    if (object3 != null) {
                        string17 = ((PublishStateView)object).q;
                        String string18 = ((PublishStateView)object).p;
                        string16 = ((PublishStateView)object).r;
                        object3.a((Context)object2, string17, string18, string16);
                    }
                    a a10 = a.a;
                    int n16 = 60;
                    String string19 = "roomdetail";
                    String string20 = "post";
                    Object var19_42 = null;
                    Object var22_51 = null;
                    boolean bl8 = false;
                    a.j(a10, string19, string20, null, null, null, null, n16, null);
                    object3 = lg.a.a;
                    object2 = ((PublishStateView)object).f;
                    n8 = 4;
                    string16 = null;
                    boolean bl9 = false;
                    a10 = null;
                    object = object3;
                    object3 = object2;
                    object2 = "click type_room_detail";
                    n92 = 0;
                    string17 = null;
                    a$a.f((a$a)object, (String)object3, (String)object2, false, n8, null);
                }
            }
        }
    }

    public static /* synthetic */ void publishSource$default(PublishStateView publishStateView, int n8, String object, String string2, String string3, String string4, String string5, String string6, String string7, boolean bl, int n9, Object object2) {
        int n10 = n9;
        int n11 = n9 & 2;
        String string8 = "";
        Object object3 = n11 != 0 ? string8 : object;
        int n12 = n10 & 4;
        String string9 = n12 != 0 ? string8 : string2;
        int n13 = n10 & 8;
        String string10 = n13 != 0 ? string8 : string3;
        int n14 = n10 & 0x10;
        String string11 = n14 != 0 ? string8 : string4;
        int n15 = n10 & 0x20;
        String string12 = n15 != 0 ? string8 : string5;
        int n16 = n10 & 0x40;
        String string13 = n16 != 0 ? string8 : string6;
        int n17 = n10 & 0x80;
        if (n17 == 0) {
            string8 = string7;
        }
        n10 = (n10 &= 0x100) != 0 ? 0 : (int)(bl ? 1 : 0);
        object = publishStateView;
        string3 = object3;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        string7 = string12;
        publishStateView.publishSource(n8, (String)object3, string9, string10, string11, string12, string13, string8, n10 != 0);
    }

    private final void q() {
        Object object = this.getContext();
        boolean bl = object instanceof ComponentActivity;
        if (bl) {
            Object object2 = object;
            object2 = (u)object;
            n n8 = new n(this);
            object = AppScopeVMlProvider.INSTANCE;
            Class<FlowEventBus> clazz = FlowEventBus.class;
            Object object3 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
            object3 = (FlowEventBus)object;
            String string2 = PublishResult.class.getName();
            Intrinsics.g(string2, "getName(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            object = y0.c();
            a2 a22 = ((a2)object).d();
            ((FlowEventBus)object3).observeEvent((u)object2, string2, lifecycle$State, a22, false, n8);
        }
    }

    private static final Unit r(PublishStateView publishStateView, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        publishStateView.showFloatView(publishResult);
        return Unit.a;
    }

    private static final IPublishApi s() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    private static final void t(PublishStateView publishStateView) {
        Context context = publishStateView.getContext();
        Intrinsics.g(context, "getContext(...)");
        publishStateView.u(context);
    }

    private final void u(Context object) {
        UploadView uploadView = new UploadView((Context)object);
        int n8 = uploadView.isShow();
        if (n8 == 0) {
            boolean bl;
            uploadView.setVisibility(0);
            n8 = 1065353216;
            float f9 = 1.0f;
            uploadView.setAlpha(f9);
            object = com.blankj.utilcode.util.a.b();
            if (object == null || (bl = ((Activity)object).isFinishing()) || (bl = ((Activity)object).isDestroyed())) {
                object = com.blankj.utilcode.util.a.b();
            }
            if (object != null && !(bl = ((Activity)object).isFinishing()) && !(bl = ((Activity)object).isDestroyed())) {
                uploadView.show((Activity)object);
            } else {
                return;
            }
        }
        object = this.e;
        uploadView.showFloatView((PublishResult)object);
    }

    public final void publishSource(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "cover");
        Intrinsics.h(string4, "title");
        Intrinsics.h(string5, "description");
        Intrinsics.h(string6, "groupId");
        Intrinsics.h(string7, "groupName");
        String string9 = "groupImage";
        Intrinsics.h(string8, string9);
        this.k = n8;
        this.l = string2;
        this.m = string3;
        this.n = string4;
        this.o = string5;
        this.q = string6;
        this.p = string7;
        this.r = string8;
        this.s = bl;
        TextView textView = this.i;
        if (textView != null) {
            int n9;
            if (bl) {
                n9 = 0;
                string2 = null;
            } else {
                n9 = 8;
            }
            textView.setVisibility(n9);
        }
    }

    public final void setImageResource(int n8) {
        Object object = n8;
        this.t = object;
        object = this.h;
        if (object != null) {
            ((ImageView)object).setImageResource(n8);
        }
    }

    public final void setProgressColor(int n8) {
        CircleProgressBar circleProgressBar = this.g;
        if (circleProgressBar != null) {
            circleProgressBar.setRingColor(n8);
        }
    }

    public final void showFloatView(PublishResult object) {
        int n8;
        int n9;
        Object object2;
        int n10;
        this.e = object;
        if (object != null) {
            n10 = ((PublishResult)object).getState();
            object2 = n10;
        } else {
            n10 = 0;
            object2 = null;
        }
        int n11 = 8;
        if (object2 != null && (n9 = ((Integer)object2).intValue()) == (n8 = 2)) {
            object = this.g;
            if (object != null) {
                ((View)object).setVisibility(n11);
            }
            if ((object = this.h) != null) {
                object2 = this.t;
                n10 = object2 != null ? (Integer)object2 : R$drawable.ic_floating_state_comm;
                ((ImageView)object).setImageResource(n10);
            }
        } else {
            int n12;
            int n13;
            n9 = 0;
            if (object2 != null && (n8 = ((Integer)object2).intValue()) == (n13 = 1)) {
                object = this.g;
                if (object != null) {
                    ((View)object).setVisibility(n11);
                }
                if ((object = this.g) != null) {
                    ((CircleProgressBar)object).setProgress(0);
                }
                if ((object = this.h) != null) {
                    object2 = this.t;
                    n10 = object2 != null ? (Integer)object2 : R$drawable.ic_floating_state_comm;
                    ((ImageView)object).setImageResource(n10);
                }
            } else if (object2 != null && (n8 = ((Integer)object2).intValue()) == 0) {
                int n14;
                object = this.g;
                if (object == null || (n14 = ((View)object).getVisibility()) != 0) {
                    object = this.g;
                    if (object != null) {
                        ((View)object).setVisibility(0);
                    }
                    if ((object = this.g) != null) {
                        ((CircleProgressBar)object).setProgress(0);
                    }
                }
                if ((object = this.h) != null) {
                    object2 = this.t;
                    n10 = object2 != null ? (Integer)object2 : R$drawable.ic_floating_state_ing;
                    ((ImageView)object).setImageResource(n10);
                }
                if ((object = this.h) != null) {
                    object2 = new l(this);
                    long l8 = 1500L;
                    ((View)object).postDelayed((Runnable)object2, l8);
                }
            } else if (object2 != null && (n8 = ((Integer)object2).intValue()) == (n13 = 3)) {
                object2 = this.g;
                if ((object2 == null || (n10 = ((View)object2).getVisibility()) != 0) && (object2 = this.g) != null) {
                    ((View)object2).setVisibility(0);
                }
                if ((object2 = this.g) != null) {
                    int n15 = ((PublishResult)object).getProgress();
                    ((CircleProgressBar)object2).setProgress(n15);
                }
                if ((object = this.h) != null) {
                    object2 = this.t;
                    n10 = object2 != null ? (Integer)object2 : R$drawable.ic_floating_state_ing;
                    ((ImageView)object).setImageResource(n10);
                }
            } else if (object2 != null && (n12 = ((Integer)object2).intValue()) == (n10 = 4)) {
                object = this.g;
                if (object != null) {
                    ((View)object).setVisibility(n11);
                }
                if ((object = this.h) != null) {
                    object2 = this.t;
                    n10 = object2 != null ? (Integer)object2 : R$drawable.ic_floating_state_comm;
                    ((ImageView)object).setImageResource(n10);
                }
            }
        }
    }
}

