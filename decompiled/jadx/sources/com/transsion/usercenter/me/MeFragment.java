package com.transsion.usercenter.me;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.bubbleview.BubbleFrameLayout;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeHistoryInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import fw.k0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import my.d;
import my.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t*\u0002\u0001\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001]B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\u0010*\u00020\"H\u0002¢\u0006\u0004\b+\u0010*J\u0013\u0010,\u001a\u00020\u0010*\u00020\"H\u0002¢\u0006\u0004\b,\u0010*J\u000f\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010\u001fJ\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010\u001fJ\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u001fJ\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u001fJ\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u0010\u001fJ\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0005J\u0011\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010\u0005J\u001f\u0010>\u001a\u00020\u00062\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0005J\u0017\u0010C\u001a\u00020\u00022\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0005J\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0005J\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0005J\u0017\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u0014H\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\bT\u0010\u0005J\u000f\u0010U\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010\u0005J\u000f\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0005J\u000f\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020\\8BX\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001d\u0010f\u001a\u0004\u0018\u00010b8BX\u0002¢\u0006\f\n\u0004\bc\u0010^\u001a\u0004\bd\u0010eR\u001d\u0010k\u001a\u0004\u0018\u00010g8BX\u0002¢\u0006\f\n\u0004\bh\u0010^\u001a\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010w\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010y\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010vR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010qR\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u001a\u0010\u0001\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010|R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/usercenter/me/MeFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/k0;", "Ldz/a;", "<init>", "()V", "", "U0", "Lcom/transsion/usercenter/profile/bean/MeItemInfo;", "item", "d1", "(Lcom/transsion/usercenter/profile/bean/MeItemInfo;)V", "j1", "f1", "p1", "r1", "", "updateToken", "z1", "(I)V", "", "y1", "()Z", "h1", "e1", "l1", "n1", "w1", "v1", "t1", "z0", "()I", "w0", "L0", "Landroid/view/View;", "view", "rootView", "K0", "(Landroid/view/View;Landroid/view/View;)I", "J0", "tipView", "G0", "(Landroid/view/View;)I", "c1", "b1", "F0", "E0", "B0", "C0", "", "H0", "()Ljava/lang/String;", "y0", "x0", "Landroidx/fragment/app/FragmentActivity;", "g1", "()Landroidx/fragment/app/FragmentActivity;", "P0", "S0", "", "", "historyList", "u1", "(Ljava/util/List;)V", "a1", "Landroid/view/LayoutInflater;", "inflater", "I0", "(Landroid/view/LayoutInflater;)Lfw/k0;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "onResume", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "onLogout", "hidden", "onHiddenChanged", "(Z)V", "logResume", "logPause", "onPause", "onDestroy", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/usercenter/me/MeViewmodel;", "a", "Lkotlin/Lazy;", "D0", "()Lcom/transsion/usercenter/me/MeViewmodel;", "mViewModel", "Lcom/transsnet/loginapi/ILoginApi;", "b", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/memberapi/IPremiumApi;", "c", "A0", "()Lcom/transsion/memberapi/IPremiumApi;", "iPremiumApi", "Lcom/transsion/usercenter/me/adapter/o;", "d", "Lcom/transsion/usercenter/me/adapter/o;", "mAdapter", "e", "Z", "needResumeRefreshData", "f", "myActivityTipUpdateScheduled", "g", "I", "myActivityTipRetryCount", "h", "myActivityTipUpdateToken", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "initialMyActivityTipCheckRunnable", "j", "loginPremiumTipUpdateScheduled", "k", "loginPremiumTipRetryCount", "l", "loginPremiumTipUpdateToken", "m", "initialLoginPremiumTipCheckRunnable", "com/transsion/usercenter/me/MeFragment$b", "n", "Lcom/transsion/usercenter/me/MeFragment$b;", "myActivityTipScrollListener", "", "o", "J", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "resumeTimeStamp", "p", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MeFragment extends BaseFragment<k0> implements dz.a {

    /* renamed from: p  reason: collision with root package name */
    public static final a f69010p = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69011a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69012b = LazyKt.b(new r());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69013c = LazyKt.b(new s());

    /* renamed from: d  reason: collision with root package name */
    private o f69014d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f69015e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f69016f;

    /* renamed from: g  reason: collision with root package name */
    private int f69017g;

    /* renamed from: h  reason: collision with root package name */
    private int f69018h;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f69019i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f69020j;

    /* renamed from: k  reason: collision with root package name */
    private int f69021k;

    /* renamed from: l  reason: collision with root package name */
    private int f69022l;

    /* renamed from: m  reason: collision with root package name */
    private Runnable f69023m;

    /* renamed from: n  reason: collision with root package name */
    private final b f69024n = new b(this);

    /* renamed from: o  reason: collision with root package name */
    private long f69025o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MeFragment a() {
            return new MeFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MeFragment f69026a;

        b(MeFragment meFragment) {
            this.f69026a = meFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            if (i12 != 0) {
                this.f69026a.r1();
                this.f69026a.n1();
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69027a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69027a = function1;
        }

        public final Function a() {
            return this.f69027a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69027a.invoke(obj);
        }
    }

    public MeFragment() {
        MeFragment$special$$inlined$viewModels$default$1 meFragment$special$$inlined$viewModels$default$1 = new MeFragment$special$$inlined$viewModels$default$1(this);
        this.f69011a = FragmentViewModelLazyKt.a(this, Reflection.b(MeViewmodel.class), new MeFragment$special$$inlined$viewModels$default$2(meFragment$special$$inlined$viewModels$default$1), new MeFragment$special$$inlined$viewModels$default$3(meFragment$special$$inlined$viewModels$default$1, this));
    }

    private final IPremiumApi A0() {
        return (IPremiumApi) this.f69013c.getValue();
    }

    /* access modifiers changed from: private */
    public static final void A1(MeFragment meFragment, int i11) {
        meFragment.z1(i11);
    }

    private final int B0() {
        return (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
    }

    private final int C0() {
        return (int) TypedValue.applyDimension(1, 9.0f, getResources().getDisplayMetrics());
    }

    private final MeViewmodel D0() {
        return (MeViewmodel) this.f69011a.getValue();
    }

    private final int E0() {
        return (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
    }

    private final int F0() {
        return (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
    }

    private final int G0(View view) {
        int width;
        if (view.getHeight() > 0) {
            return view.getHeight();
        }
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var == null || (width = (k0Var.getRoot().getWidth() - c1(view)) - b1(view)) <= 0) {
            return 0;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    private final String H0() {
        String format = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final int J0(View view, View view2) {
        return K0(view, view2) + view.getHeight();
    }

    private final int K0(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr);
        view2.getLocationInWindow(iArr2);
        return iArr[1] - iArr2[1];
    }

    private final void L0() {
        ConstraintLayout constraintLayout;
        e1();
        this.f69020j = false;
        this.f69021k = 0;
        this.f69022l++;
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null && (constraintLayout = k0Var.f73358h) != null) {
            constraintLayout.setVisibility(4);
        }
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi M0() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit N0(MeFragment meFragment, List list) {
        boolean z10;
        ConstraintLayout constraintLayout;
        BubbleFrameLayout bubbleFrameLayout;
        hj.b logViewConfig = meFragment.getLogViewConfig();
        boolean z11 = true;
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        k0 k0Var = (k0) meFragment.getMViewBinding();
        if (k0Var == null || (bubbleFrameLayout = k0Var.f73362l) == null || bubbleFrameLayout.getVisibility() == 4) {
            z10 = false;
        } else {
            z10 = true;
        }
        k0 k0Var2 = (k0) meFragment.getMViewBinding();
        if (k0Var2 == null || (constraintLayout = k0Var2.f73358h) == null || constraintLayout.getVisibility() == 4) {
            z11 = false;
        }
        o oVar = meFragment.f69014d;
        if (oVar != null) {
            oVar.n1(list);
        }
        if (z10) {
            meFragment.p1();
        } else {
            meFragment.j1();
        }
        if (z11) {
            meFragment.l1();
        } else {
            meFragment.h1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O0(MeFragment meFragment, List list) {
        meFragment.u1(list);
        return Unit.f74408a;
    }

    private final void P0() {
        h hVar = new h(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = e.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, hVar);
        i iVar = new i(this);
        String name2 = d.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, iVar);
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(MeFragment meFragment, e eVar) {
        Intrinsics.h(eVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        meFragment.D0().y();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit R0(MeFragment meFragment, d dVar) {
        Intrinsics.h(dVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        meFragment.D0().y();
        return Unit.f74408a;
    }

    private final void S0() {
        g gVar = new g(this);
        String name = KidsAccountManager.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, gVar);
    }

    /* access modifiers changed from: private */
    public static final Unit T0(MeFragment meFragment, KidsAccountManager.a aVar) {
        Intrinsics.h(aVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        meFragment.lazyLoadData();
        return Unit.f74408a;
    }

    private final void U0() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            ConstraintLayout b11 = k0Var.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            jg.c.e(b11);
            AppCompatImageView appCompatImageView = k0Var.f73353c;
            Intrinsics.g(appCompatImageView, "ivQrCode");
            jg.c.c(appCompatImageView, 0, new m(this), 1, (Object) null);
            o oVar = new o((List) null, new n(this), new o(this), 1, (DefaultConstructorMarker) null);
            this.f69014d = oVar;
            k0Var.f73352b.setAdapter(oVar);
            k0Var.f73352b.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
            k0Var.f73352b.addOnScrollListener(this.f69024n);
            AppCompatImageView appCompatImageView2 = k0Var.f73361k;
            Intrinsics.g(appCompatImageView2, "myActivityTipClose");
            jg.c.c(appCompatImageView2, 0, new p(this), 1, (Object) null);
            AppCompatImageView appCompatImageView3 = k0Var.f73357g;
            Intrinsics.g(appCompatImageView3, "loginPremiumTipClose");
            jg.c.c(appCompatImageView3, 0, new q(this), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit V0(MeFragment meFragment, View view) {
        Intrinsics.h(view, "it");
        Navigator.x(TheRouter.c("/profile/qr_code"), meFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(MeFragment meFragment, MeItemInfo meItemInfo) {
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        meFragment.d1(meItemInfo);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(MeFragment meFragment, MeItemInfo meItemInfo) {
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        meFragment.f69015e = true;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(MeFragment meFragment, View view) {
        Intrinsics.h(view, "it");
        meFragment.x0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(MeFragment meFragment, View view) {
        Intrinsics.h(view, "it");
        meFragment.w0();
        return Unit.f74408a;
    }

    private final void a1() {
        IRewardsCenterApi iRewardsCenterApi = (IRewardsCenterApi) TheRouter.d(IRewardsCenterApi.class, new Object[0]);
        if (iRewardsCenterApi != null) {
            Context applicationContext = requireContext().getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            u viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            iRewardsCenterApi.c(applicationContext, v.a(viewLifecycleOwner));
        }
    }

    private final int b1(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            return marginLayoutParams.getMarginEnd();
        }
        return 0;
    }

    private final int c1(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            return marginLayoutParams.getMarginStart();
        }
        return 0;
    }

    private final void d1(MeItemInfo meItemInfo) {
        IconItemInfo iconItemInfo;
        Object data = meItemInfo.getData();
        String str = null;
        if (data instanceof IconItemInfo) {
            iconItemInfo = (IconItemInfo) data;
        } else {
            iconItemInfo = null;
        }
        if (iconItemInfo != null) {
            str = iconItemInfo.getDeepLink();
        }
        if (Intrinsics.c(str, "my_activity_type")) {
            x0();
        }
        if (meItemInfo.getType() == 5 || meItemInfo.getType() == 1 || meItemInfo.getType() == 2 || meItemInfo.getType() == 11) {
            this.f69015e = true;
        }
    }

    private final void e1() {
        RecyclerView recyclerView;
        Runnable runnable = this.f69023m;
        if (runnable != null) {
            k0 k0Var = (k0) getMViewBinding();
            if (!(k0Var == null || (recyclerView = k0Var.f73352b) == null)) {
                recyclerView.removeCallbacks(runnable);
            }
            this.f69023m = null;
        }
    }

    private final void f1() {
        RecyclerView recyclerView;
        Runnable runnable = this.f69019i;
        if (runnable != null) {
            k0 k0Var = (k0) getMViewBinding();
            if (!(k0Var == null || (recyclerView = k0Var.f73352b) == null)) {
                recyclerView.removeCallbacks(runnable);
            }
            this.f69019i = null;
        }
    }

    private final FragmentActivity g1() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f69012b.getValue();
    }

    private final void h1() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            e1();
            this.f69020j = false;
            this.f69021k = 0;
            this.f69022l++;
            ConstraintLayout constraintLayout = k0Var.f73358h;
            Intrinsics.g(constraintLayout, "loginPremiumTipContainer");
            constraintLayout.setVisibility(4);
            if (t1()) {
                f fVar = new f(this, k0Var, this.f69022l);
                this.f69023m = fVar;
                k0Var.f73352b.postDelayed(fVar, 50);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void i1(MeFragment meFragment, k0 k0Var, int i11) {
        if (meFragment.g1() != null && Intrinsics.c(meFragment.getMViewBinding(), k0Var) && meFragment.f69022l == i11) {
            meFragment.f69023m = null;
            meFragment.f69020j = true;
            meFragment.f69021k = 0;
            meFragment.w1(i11);
        }
    }

    private final void j1() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            f1();
            this.f69016f = false;
            this.f69017g = 0;
            this.f69018h++;
            BubbleFrameLayout bubbleFrameLayout = k0Var.f73362l;
            Intrinsics.g(bubbleFrameLayout, "myActivityTipContainer");
            bubbleFrameLayout.setVisibility(4);
            if (!com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("key_my_activity_tip_dismissed", false)) {
                c cVar = new c(this, k0Var, this.f69018h);
                this.f69019i = cVar;
                k0Var.f73352b.postDelayed(cVar, 50);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(MeFragment meFragment, k0 k0Var, int i11) {
        if (meFragment.g1() != null && Intrinsics.c(meFragment.getMViewBinding(), k0Var) && meFragment.f69018h == i11) {
            meFragment.f69019i = null;
            meFragment.f69016f = true;
            meFragment.f69017g = 0;
            meFragment.z1(i11);
        }
    }

    private final void l1() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            e1();
            this.f69020j = true;
            this.f69021k = 0;
            this.f69022l++;
            if (!t1()) {
                this.f69020j = false;
                ConstraintLayout constraintLayout = k0Var.f73358h;
                Intrinsics.g(constraintLayout, "loginPremiumTipContainer");
                constraintLayout.setVisibility(4);
                return;
            }
            k0Var.f73352b.post(new e(this, k0Var, this.f69022l));
        }
    }

    /* access modifiers changed from: private */
    public static final void m1(MeFragment meFragment, k0 k0Var, int i11) {
        if (!Intrinsics.c(meFragment.getMViewBinding(), k0Var) || meFragment.f69022l != i11) {
            meFragment.f69020j = false;
            meFragment.f69021k = 0;
            return;
        }
        meFragment.w1(i11);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void n1() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            if (!t1()) {
                ConstraintLayout constraintLayout = k0Var.f73358h;
                Intrinsics.g(constraintLayout, "loginPremiumTipContainer");
                constraintLayout.setVisibility(4);
            } else if (!this.f69020j) {
                this.f69020j = true;
                this.f69021k = 0;
                k0Var.f73352b.post(new t(this, this.f69022l));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void o1(MeFragment meFragment, int i11) {
        if (meFragment.f69022l == i11) {
            meFragment.w1(i11);
        }
    }

    private final void p1() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            f1();
            this.f69016f = true;
            this.f69017g = 0;
            this.f69018h++;
            if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("key_my_activity_tip_dismissed", false)) {
                this.f69016f = false;
                BubbleFrameLayout bubbleFrameLayout = k0Var.f73362l;
                Intrinsics.g(bubbleFrameLayout, "myActivityTipContainer");
                bubbleFrameLayout.setVisibility(4);
                return;
            }
            k0Var.f73352b.post(new b(this, k0Var, this.f69018h));
        }
    }

    /* access modifiers changed from: private */
    public static final void q1(MeFragment meFragment, k0 k0Var, int i11) {
        if (!Intrinsics.c(meFragment.getMViewBinding(), k0Var) || meFragment.f69018h != i11) {
            meFragment.f69016f = false;
            meFragment.f69017g = 0;
            return;
        }
        meFragment.z1(i11);
    }

    /* access modifiers changed from: private */
    public final void r1() {
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null) {
            if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("key_my_activity_tip_dismissed", false)) {
                BubbleFrameLayout bubbleFrameLayout = k0Var.f73362l;
                Intrinsics.g(bubbleFrameLayout, "myActivityTipContainer");
                bubbleFrameLayout.setVisibility(4);
            } else if (!this.f69016f) {
                this.f69016f = true;
                this.f69017g = 0;
                k0Var.f73352b.post(new d(this, this.f69018h));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s1(MeFragment meFragment, int i11) {
        if (meFragment.f69018h == i11) {
            meFragment.z1(i11);
        }
    }

    private final boolean t1() {
        boolean z10;
        boolean z11;
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi == null || mLoginApi.a() || Intrinsics.c(com.transsion.baselib.report.launch.b.f1681a.b().getString("key_login_premium_tip_close_date", ""), H0())) {
            return false;
        }
        IPremiumApi A0 = A0();
        if (A0 != null) {
            z10 = A0.u();
        } else {
            z10 = false;
        }
        IPremiumApi A02 = A0();
        if (A02 != null) {
            z11 = A02.k();
        } else {
            z11 = false;
        }
        if (mLoginApi.a() || (!z10 && !z11)) {
            return false;
        }
        return true;
    }

    private final void u1(List list) {
        MeHistoryInfo meHistoryInfo;
        o oVar = this.f69014d;
        if (oVar != null) {
            int i11 = 0;
            for (Object next : oVar.getData()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                MeItemInfo meItemInfo = (MeItemInfo) next;
                if (meItemInfo.getType() == 4) {
                    Object data = meItemInfo.getData();
                    if (data instanceof MeHistoryInfo) {
                        meHistoryInfo = (MeHistoryInfo) data;
                    } else {
                        meHistoryInfo = null;
                    }
                    if (meHistoryInfo != null) {
                        meHistoryInfo.setList(list);
                    } else {
                        meItemInfo.setData(new MeHistoryInfo(list));
                    }
                    oVar.notifyItemChanged(i11);
                    return;
                }
                i11 = i12;
            }
        }
    }

    private final boolean v1() {
        LinearLayoutManager linearLayoutManager;
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var == null || g1() == null) {
            return false;
        }
        if (!t1()) {
            ConstraintLayout constraintLayout = k0Var.f73358h;
            Intrinsics.g(constraintLayout, "loginPremiumTipContainer");
            constraintLayout.setVisibility(4);
            return false;
        }
        int z02 = z0();
        if (z02 == -1) {
            ConstraintLayout constraintLayout2 = k0Var.f73358h;
            Intrinsics.g(constraintLayout2, "loginPremiumTipContainer");
            constraintLayout2.setVisibility(4);
            return false;
        }
        RecyclerView.m layoutManager = k0Var.f73352b.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager == null) {
            return false;
        }
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition == -1) {
            return true;
        }
        if (z02 < findFirstVisibleItemPosition || z02 > findLastVisibleItemPosition) {
            ConstraintLayout constraintLayout3 = k0Var.f73358h;
            Intrinsics.g(constraintLayout3, "loginPremiumTipContainer");
            constraintLayout3.setVisibility(4);
            return false;
        }
        View findViewByPosition = linearLayoutManager.findViewByPosition(z02);
        if (findViewByPosition == null) {
            return true;
        }
        ConstraintLayout constraintLayout4 = k0Var.f73358h;
        Intrinsics.g(constraintLayout4, "loginPremiumTipContainer");
        if (G0(constraintLayout4) <= 0) {
            return true;
        }
        ConstraintLayout b11 = k0Var.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        constraintLayout4.setY((float) ((J0(findViewByPosition, b11) + B0()) - C0()));
        constraintLayout4.setVisibility(0);
        return false;
    }

    private final void w0() {
        com.transsion.baselib.report.launch.b.f1681a.b().putString("key_login_premium_tip_close_date", H0());
        L0();
    }

    private final void w1(int i11) {
        int i12;
        RecyclerView recyclerView;
        if (this.f69022l != i11) {
            this.f69020j = false;
            this.f69021k = 0;
        } else if (!v1() || (i12 = this.f69021k) >= 3) {
            this.f69020j = false;
            this.f69021k = 0;
        } else {
            this.f69021k = i12 + 1;
            k0 k0Var = (k0) getMViewBinding();
            if (k0Var != null && (recyclerView = k0Var.f73352b) != null) {
                recyclerView.post(new j(this, i11));
            }
        }
    }

    private final void x0() {
        BubbleFrameLayout bubbleFrameLayout;
        com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("key_my_activity_tip_dismissed", true);
        f1();
        this.f69016f = false;
        this.f69017g = 0;
        this.f69018h++;
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var != null && (bubbleFrameLayout = k0Var.f73362l) != null) {
            bubbleFrameLayout.setVisibility(4);
        }
    }

    /* access modifiers changed from: private */
    public static final void x1(MeFragment meFragment, int i11) {
        meFragment.w1(i11);
    }

    private final int y0() {
        IconItemInfo iconItemInfo;
        o oVar = this.f69014d;
        if (oVar == null) {
            return -1;
        }
        Iterator<Object> it = oVar.getData().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            Object data = ((MeItemInfo) it.next()).getData();
            String str = null;
            if (data instanceof IconItemInfo) {
                iconItemInfo = (IconItemInfo) data;
            } else {
                iconItemInfo = null;
            }
            if (iconItemInfo != null) {
                str = iconItemInfo.getDeepLink();
            }
            if (Intrinsics.c(str, "my_activity_type")) {
                break;
            }
            i11++;
        }
        if (i11 >= 0) {
            return i11;
        }
        return -1;
    }

    private final boolean y1() {
        LinearLayoutManager linearLayoutManager;
        k0 k0Var = (k0) getMViewBinding();
        if (k0Var == null || g1() == null) {
            return false;
        }
        if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("key_my_activity_tip_dismissed", false)) {
            BubbleFrameLayout bubbleFrameLayout = k0Var.f73362l;
            Intrinsics.g(bubbleFrameLayout, "myActivityTipContainer");
            bubbleFrameLayout.setVisibility(4);
            return false;
        }
        int y02 = y0();
        if (y02 == -1) {
            BubbleFrameLayout bubbleFrameLayout2 = k0Var.f73362l;
            Intrinsics.g(bubbleFrameLayout2, "myActivityTipContainer");
            bubbleFrameLayout2.setVisibility(4);
            return false;
        }
        RecyclerView.m layoutManager = k0Var.f73352b.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager == null) {
            return false;
        }
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition == -1) {
            return true;
        }
        if (y02 < findFirstVisibleItemPosition || y02 > findLastVisibleItemPosition) {
            BubbleFrameLayout bubbleFrameLayout3 = k0Var.f73362l;
            Intrinsics.g(bubbleFrameLayout3, "myActivityTipContainer");
            bubbleFrameLayout3.setVisibility(4);
            return false;
        }
        View findViewByPosition = linearLayoutManager.findViewByPosition(y02);
        if (findViewByPosition == null) {
            return true;
        }
        BubbleFrameLayout bubbleFrameLayout4 = k0Var.f73362l;
        Intrinsics.g(bubbleFrameLayout4, "myActivityTipContainer");
        int G0 = G0(bubbleFrameLayout4);
        if (G0 <= 0) {
            return true;
        }
        ConstraintLayout b11 = k0Var.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        bubbleFrameLayout4.setY((float) (((K0(findViewByPosition, b11) - G0) - E0()) + F0()));
        bubbleFrameLayout4.setVisibility(0);
        return false;
    }

    private final int z0() {
        o oVar = this.f69014d;
        if (oVar == null) {
            return -1;
        }
        Iterator<Object> it = oVar.getData().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (((MeItemInfo) it.next()).getType() == 1) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        return -1;
    }

    private final void z1(int i11) {
        int i12;
        RecyclerView recyclerView;
        if (this.f69018h != i11) {
            this.f69016f = false;
            this.f69017g = 0;
        } else if (!y1() || (i12 = this.f69017g) >= 3) {
            this.f69016f = false;
            this.f69017g = 0;
        } else {
            this.f69017g = i12 + 1;
            k0 k0Var = (k0) getMViewBinding();
            if (k0Var != null && (recyclerView = k0Var.f73352b) != null) {
                recyclerView.post(new k(this, i11));
            }
        }
    }

    /* renamed from: I0 */
    public k0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        k0 c11 = k0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        D0().I().j(this, new c(new a(this)));
        D0().C().j(this, new c(new l(this)));
        P0();
        S0();
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.g(this);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        U0();
    }

    public void lazyLoadData() {
        D0().z();
        D0().A();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.p();
        }
    }

    public void logPause() {
        super.logPause();
        if (this.f69025o != 0) {
            com.transsion.baselib.report.e.f1667a.n("profiledetail", Long.valueOf(SystemClock.elapsedRealtime() - this.f69025o), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f69025o = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        UserInfo i11;
        String str = null;
        hj.b bVar = new hj.b("profiledetail", false, 2, (DefaultConstructorMarker) null);
        bVar.g().put("user_status", "me");
        HashMap g11 = bVar.g();
        ILoginApi mLoginApi = getMLoginApi();
        if (!(mLoginApi == null || (i11 = mLoginApi.i()) == null)) {
            str = i11.getUserId();
        }
        g11.put("user_id", String.valueOf(str));
        return bVar;
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.p(this);
        }
    }

    public void onDestroyView() {
        RecyclerView recyclerView;
        f1();
        L0();
        this.f69018h++;
        this.f69016f = false;
        this.f69017g = 0;
        k0 k0Var = (k0) getMViewBinding();
        if (!(k0Var == null || (recyclerView = k0Var.f73352b) == null)) {
            recyclerView.removeOnScrollListener(this.f69024n);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                lazyLoadData();
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        L0();
        lazyLoadData();
    }

    public void onLogout() {
        a.C0800a.b(this);
        lazyLoadData();
    }

    public void onPause() {
        super.onPause();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        super.onResume();
        if (this.f69015e) {
            this.f69015e = false;
            lazyLoadData();
        }
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
        a1();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }
}
