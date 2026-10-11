package com.transsion.publish.view;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.h;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.publish.PublishManager;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.bean.PublishResult;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import nh.n;
import np.p;
import np.q;
import np.r;
import np.s;
import np.t;
import np.v;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001V\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0001^B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002XD¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00104R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u00101R\u0016\u0010I\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010\u001aR\u0016\u0010K\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010.R\u0016\u0010N\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0014\u0010S\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010RR\u0014\u0010T\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0014\u0010U\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010X\u001a\u00020V8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010WR\u0014\u0010\\\u001a\u00020Y8VX\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006_"}, d2 = {"Lcom/transsion/publish/view/UploadView;", "Lcom/transsion/publish/view/BaseFloatView;", "Landroidx/lifecycle/u;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "x", "E", "()V", "C", "t", "u", "s", "H", "progress", "K", "(Ljava/lang/Integer;)V", "G", "I", "w", "", "collapse", "v", "(Z)V", "A", "()Z", "Lcom/transsion/publish/bean/PublishResult;", "eventBean", "showFloatView", "(Lcom/transsion/publish/bean/PublishResult;)V", "", "pageName", "setPageName", "(Ljava/lang/String;)V", "e", "Lcom/transsion/publish/bean/PublishResult;", "", "f", "J", "dismissTime", "g", "Ljava/lang/String;", "Landroid/widget/TextView;", "h", "Landroid/widget/TextView;", "ufv_tv_progress", "i", "ufv_tv_status", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "ufv_iv_retry", "k", "right_state", "Landroid/widget/RelativeLayout;", "l", "Landroid/widget/RelativeLayout;", "ufv_view2", "Landroidx/lifecycle/w;", "m", "Landroidx/lifecycle/w;", "mLifecycleRegistry", "n", "postId", "o", "sourceType", "p", "lastSucceedTime", "q", "Z", "isLoadCover", "r", "isShowAnima", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "runnable", "netRunnable", "allAnimaRunnable", "com/transsion/publish/view/UploadView$c", "Lcom/transsion/publish/view/UploadView$c;", "netListener", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "Companion", "a", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UploadView extends BaseFloatView implements u {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int failed = 3;
    public static final int posting = 1;
    public static final int success = 2;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final String f59556w = "UploadView";

    /* renamed from: e  reason: collision with root package name */
    private PublishResult f59557e;

    /* renamed from: f  reason: collision with root package name */
    private final long f59558f = 5000;

    /* renamed from: g  reason: collision with root package name */
    private String f59559g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f59560h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f59561i;

    /* renamed from: j  reason: collision with root package name */
    private ImageView f59562j;

    /* renamed from: k  reason: collision with root package name */
    private TextView f59563k;

    /* renamed from: l  reason: collision with root package name */
    private RelativeLayout f59564l;

    /* renamed from: m  reason: collision with root package name */
    private w f59565m;

    /* renamed from: n  reason: collision with root package name */
    private String f59566n = "";

    /* renamed from: o  reason: collision with root package name */
    private int f59567o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public long f59568p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f59569q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f59570r;

    /* renamed from: s  reason: collision with root package name */
    private final Runnable f59571s;

    /* renamed from: t  reason: collision with root package name */
    private final Runnable f59572t;

    /* renamed from: u  reason: collision with root package name */
    private final Runnable f59573u;

    /* renamed from: v  reason: collision with root package name */
    private final c f59574v;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return UploadView.f59556w;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements n {
        c() {
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            a.C0299a.f(lg.a.f27369a, PublishManager.TAG, "uploadview retry", false, 4, (Object) null);
        }

        public void onDisconnected() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UploadView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        w wVar = new w(this);
        this.f59565m = wVar;
        wVar.n(Lifecycle.State.CREATED);
        this.f59571s = new p(this);
        this.f59572t = new q(this);
        this.f59573u = new r(this);
        this.f59574v = new c();
        x(context);
    }

    private final boolean A() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void B(UploadView uploadView) {
        m.f34545a.m(uploadView.f59574v);
    }

    private final void C() {
        v vVar = new v(this);
        String name = PublishResult.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, vVar);
    }

    /* access modifiers changed from: private */
    public static final Unit D(UploadView uploadView, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        uploadView.showFloatView(publishResult);
        return Unit.f74408a;
    }

    private final void E() {
        PublishManager.Companion.a().retry();
    }

    /* access modifiers changed from: private */
    public static final void F(UploadView uploadView) {
        uploadView.v(true);
    }

    private final void G() {
        u();
        this.f59569q = false;
        this.f59570r = false;
        TextView textView = this.f59560h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f59561i;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        v(false);
        TextView textView3 = this.f59561i;
        if (textView3 != null) {
            textView3.setText(R$string.postint_state_fail);
        }
        TextView textView4 = this.f59563k;
        if (textView4 != null) {
            textView4.setText(R$string.postint_state_retry);
        }
        TextView textView5 = this.f59563k;
        if (textView5 != null) {
            textView5.setTextColor(h.a(R$color.cl01));
        }
        getH().removeCallbacks(this.f59571s);
        getH().removeCallbacks(this.f59573u);
        getH().postDelayed(this.f59573u, this.f59558f * ((long) 2));
    }

    private final void H() {
        s();
        TextView textView = this.f59560h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f59561i;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.f59561i;
        if (textView3 != null) {
            textView3.setText(R$string.postint_state_posted);
        }
        TextView textView4 = this.f59563k;
        if (textView4 != null) {
            textView4.setText(R$string.postint_state_cancel);
        }
        TextView textView5 = this.f59560h;
        if (textView5 != null) {
            textView5.setText("0%");
        }
    }

    private final void I() {
        if (this.f59568p == 0 || System.currentTimeMillis() - this.f59568p > 3000) {
            t();
            this.f59569q = false;
            this.f59570r = false;
            TextView textView = this.f59560h;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f59561i;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.f59561i;
            if (textView3 != null) {
                textView3.setText(R$string.postint_state_posted);
            }
            if (this.f59567o == 1) {
                TextView textView4 = this.f59563k;
                if (textView4 != null) {
                    textView4.setText("");
                }
            } else {
                TextView textView5 = this.f59563k;
                if (textView5 != null) {
                    textView5.setText(com.tn.lib.widget.R$string.View);
                    Unit unit = Unit.f74408a;
                }
            }
            TextView textView6 = this.f59563k;
            if (textView6 != null) {
                textView6.setTextColor(h.a(com.transsion.publish.R$color.color_191F2B));
            }
            TextView textView7 = this.f59563k;
            if (textView7 != null) {
                textView7.setBackgroundResource(R$drawable.bg_btn_01_radius_4);
            }
            v(false);
            getH().removeCallbacks(this.f59571s);
            getH().removeCallbacks(this.f59573u);
            getH().postDelayed(this.f59573u, this.f59558f);
            getH().postDelayed(new s(this), this.f59558f + ((long) 1000));
            this.f59568p = System.currentTimeMillis();
            return;
        }
        clearAnimation();
        dismiss();
    }

    /* access modifiers changed from: private */
    public static final void J(UploadView uploadView) {
        if (uploadView.isShow()) {
            uploadView.f59568p = 0;
            uploadView.clearAnimation();
            uploadView.dismiss();
        }
    }

    private final void K(Integer num) {
        s();
        a.C0299a.f(lg.a.f27369a, f59556w, "uploading:" + num, false, 4, (Object) null);
        TextView textView = this.f59560h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f59561i;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.f59561i;
        if (textView3 != null) {
            textView3.setText(R$string.postint_state_posted);
        }
        TextView textView4 = this.f59563k;
        if (textView4 != null) {
            textView4.setText(R$string.postint_state_cancel);
        }
        String str = num + "%";
        TextView textView5 = this.f59560h;
        if (textView5 != null) {
            textView5.setText(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void r(UploadView uploadView) {
        uploadView.w();
    }

    private final void s() {
        if (!this.f59570r) {
            getH().removeCallbacks(this.f59571s);
            getH().postDelayed(this.f59571s, 3000);
            this.f59570r = true;
        }
    }

    private final void u() {
        m mVar = m.f34545a;
        if (!mVar.e()) {
            mVar.l(this.f59574v);
            getH().removeCallbacks(this.f59572t);
            getH().postDelayed(this.f59572t, 3600000);
        }
    }

    private final void v(boolean z10) {
        float f11;
        float f12;
        if (z10) {
            RelativeLayout relativeLayout = this.f59564l;
            if (relativeLayout == null || relativeLayout.getVisibility() != 8) {
                A();
                if (A()) {
                    f12 = 1.0f;
                } else {
                    f12 = -1.0f;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, f12, 1, 0.0f, 1, 0.0f);
                translateAnimation.setDuration(500);
                RelativeLayout relativeLayout2 = this.f59564l;
                if (relativeLayout2 != null) {
                    relativeLayout2.startAnimation(translateAnimation);
                }
                RelativeLayout relativeLayout3 = this.f59564l;
                if (relativeLayout3 != null) {
                    relativeLayout3.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        RelativeLayout relativeLayout4 = this.f59564l;
        if (relativeLayout4 == null || relativeLayout4.getVisibility() != 0) {
            if (A()) {
                f11 = 1.0f;
            } else {
                f11 = -1.0f;
            }
            A();
            TranslateAnimation translateAnimation2 = new TranslateAnimation(1, f11, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation2.setDuration(500);
            RelativeLayout relativeLayout5 = this.f59564l;
            if (relativeLayout5 != null) {
                relativeLayout5.startAnimation(translateAnimation2);
            }
            RelativeLayout relativeLayout6 = this.f59564l;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(0);
            }
        }
    }

    private final void w() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -(((float) iArr[1]) + ((float) getHeight())));
        translateAnimation.setDuration(700);
        translateAnimation.setAnimationListener(new b(this));
        startAnimation(translateAnimation);
    }

    private final void x(Context context) {
        LayoutInflater.from(context).inflate(R$layout.upload_float_view, this);
        this.f59561i = (TextView) findViewById(R$id.ufv_tv_status);
        this.f59560h = (TextView) findViewById(R$id.ufv_tv_progress);
        this.f59562j = (ImageView) findViewById(R$id.ufv_iv_retry);
        this.f59563k = (TextView) findViewById(R$id.right_state);
        this.f59564l = (RelativeLayout) findViewById(R$id.ufv_view2);
        setLayoutParams(new ConstraintLayout.b(-1, -2));
        int c11 = d.c();
        if (c11 == 0) {
            ConstraintLayout.b layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.topMargin = a0.a(68.0f);
            }
        } else {
            ConstraintLayout.b layoutParams2 = getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.topMargin = c11 + a0.a(48.0f);
            }
        }
        ConstraintLayout.b layoutParams3 = getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.setMarginStart(a0.a(16.0f));
        }
        ConstraintLayout.b layoutParams4 = getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.setMarginEnd(a0.a(16.0f));
        }
        ImageView imageView = this.f59562j;
        if (imageView != null) {
            imageView.setOnClickListener(new t());
        }
        TextView textView = this.f59563k;
        if (textView != null) {
            textView.setOnClickListener(new np.u(this, context));
        }
        TextView textView2 = this.f59560h;
        if (textView2 != null) {
            textView2.setText("");
        }
        C();
    }

    /* access modifiers changed from: private */
    public static final void z(UploadView uploadView, Context context, View view) {
        int i11;
        CharSequence charSequence;
        com.transsion.baseui.util.c cVar = com.transsion.baseui.util.c.f52699a;
        TextView textView = uploadView.f59563k;
        if (textView != null) {
            i11 = textView.getId();
        } else {
            i11 = 0;
        }
        if (!cVar.a(i11, 2000)) {
            TextView textView2 = uploadView.f59563k;
            if (textView2 != null) {
                charSequence = textView2.getText();
            } else {
                charSequence = null;
            }
            if (TextUtils.equals(charSequence, context.getString(R$string.postint_state_cancel))) {
                PublishManager.Companion.a().cancel();
                uploadView.w();
                a.C0299a.f(lg.a.f27369a, f59556w, "click cancel", false, 4, (Object) null);
            } else if (TextUtils.equals(charSequence, context.getString(R$string.postint_state_retry))) {
                uploadView.E();
                uploadView.w();
                a.C0299a.f(lg.a.f27369a, f59556w, "click retry", false, 4, (Object) null);
            } else if (TextUtils.equals(charSequence, context.getString(com.tn.lib.widget.R$string.View))) {
                a.C0299a.f(lg.a.f27369a, f59556w, "click view now", false, 4, (Object) null);
                uploadView.f59568p = 0;
                uploadView.clearAnimation();
                uploadView.dismiss();
                if (!TextUtils.isEmpty(uploadView.f59566n)) {
                    Navigator.x(TheRouter.c("/post/detail").K(WebConstants.PAGE_FROM, uploadView.f59559g).K("id", uploadView.f59566n), context, (bg.c) null, 2, (Object) null);
                }
            }
        }
    }

    public Lifecycle getLifecycle() {
        w wVar = this.f59565m;
        Intrinsics.e(wVar);
        return wVar;
    }

    public final void setPageName(String str) {
        this.f59559g = str;
    }

    public final void showFloatView(PublishResult publishResult) {
        Integer num;
        this.f59557e = publishResult;
        if (publishResult != null) {
            num = Integer.valueOf(publishResult.getState());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 2) {
            G();
        } else if (num != null && num.intValue() == 1) {
            this.f59566n = publishResult.getPostId();
            this.f59567o = publishResult.getSource();
            I();
        } else if (num != null && num.intValue() == 0) {
            this.f59566n = "";
            H();
        } else if (num != null && num.intValue() == 3) {
            K(Integer.valueOf(publishResult.getProgress()));
        } else if (num != null && num.intValue() == 4) {
            this.f59566n = "";
            dismiss();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UploadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        w wVar = new w(this);
        this.f59565m = wVar;
        wVar.n(Lifecycle.State.CREATED);
        this.f59571s = new p(this);
        this.f59572t = new q(this);
        this.f59573u = new r(this);
        this.f59574v = new c();
        x(context);
    }

    private final void t() {
    }

    /* compiled from: source */
    public static final class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UploadView f59575a;

        b(UploadView uploadView) {
            this.f59575a = uploadView;
        }

        public void onAnimationEnd(Animation animation) {
            this.f59575a.f59568p = 0;
            this.f59575a.clearAnimation();
            this.f59575a.dismiss();
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    /* access modifiers changed from: private */
    public static final void y(View view) {
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UploadView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        w wVar = new w(this);
        this.f59565m = wVar;
        wVar.n(Lifecycle.State.CREATED);
        this.f59571s = new p(this);
        this.f59572t = new q(this);
        this.f59573u = new r(this);
        this.f59574v = new c();
        x(context);
    }
}
