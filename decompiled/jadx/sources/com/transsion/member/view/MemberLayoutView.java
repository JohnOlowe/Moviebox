package com.transsion.member.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.member.MemberViewModel;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import com.transsion.member.premium.PremiumContentController;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberSource;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import wm.t;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 }2\u00020\u00012\u00020\u0002:\u0001OB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0015\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0013¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010%J\u0015\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0013¢\u0006\u0004\b)\u0010%J\u0015\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b+\u0010%J\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010\u0018J\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u0018J\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u0018J\u0017\u00103\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00101J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u0010\u0018J\u000f\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010\u0018J\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010\u0018J\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010\u0018J\u0019\u0010=\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b=\u00101J\u0019\u0010@\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010\u0018J\u000f\u0010C\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010\u0018J\u000f\u0010D\u001a\u000204H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\f2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020FH\u0002¢\u0006\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001d\u0010W\u001a\u0004\u0018\u00010R8BX\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010[R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR*\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010kR\u0016\u0010&\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010lR\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u0016\u0010(\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010lR\u0016\u0010q\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010lR\u0018\u0010t\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001b\u0010x\u001a\u00020u8BX\u0002¢\u0006\f\n\u0004\b;\u0010T\u001a\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8BX\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006~"}, d2 = {"Lcom/transsion/member/view/MemberLayoutView;", "Landroid/widget/LinearLayout;", "Ldz/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", "onClose", "onPurchaseSucceed", "Lcom/transsion/memberapi/MemberSource;", "source", "Lkotlin/Function2;", "Landroidx/fragment/app/DialogFragment;", "", "showDialog", "init", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/MemberSource;Lkotlin/jvm/functions/Function2;)V", "resetControllerFirstShowDlg", "()V", "onResume", "getScreenState", "()I", "onDestroy", "screenState", "setScreenState", "(I)V", "setOnClose", "(Lkotlin/jvm/functions/Function0;)V", "setOnPurchaseSucceed", "traceId", "setTraceId", "(Ljava/lang/String;)V", "sceneId", "setSceneId", "subjectId", "setSubjectId", "pageName", "setPageName", "updateViewWithScreenState", "updateZeroTreasureState", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "onLogout", "onUpdateUserInfo", "", "isVisible", "onVisibilityAggregated", "(Z)V", "s", "u", "y", "q", "userInfo", "B", "Lcom/transsion/memberapi/MemberDetail;", "detail", "setMemberDetail", "(Lcom/transsion/memberapi/MemberDetail;)V", "z", "k", "t", "()Z", "", "alpha", "A", "(F)V", "color", "fraction", "j", "(IF)I", "Lwm/t;", "a", "Lwm/t;", "binding", "Lcom/transsnet/loginapi/ILoginApi;", "b", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/member/MemberViewModel;", "c", "getMemberViewModel", "()Lcom/transsion/member/MemberViewModel;", "memberViewModel", "d", "Lkotlin/jvm/functions/Function0;", "e", "f", "Lcom/transsion/memberapi/MemberSource;", "g", "Lkotlin/jvm/functions/Function2;", "Lcom/transsion/member/premium/PremiumContentController;", "h", "Lcom/transsion/member/premium/PremiumContentController;", "premiumContentController", "i", "Lcom/transsion/memberapi/MemberDetail;", "memberDetail", "I", "Ljava/lang/String;", "l", "m", "n", "o", "orderId", "p", "Ljava/lang/Boolean;", "lastVisible", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "getMLoadingDialog", "()Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "mLoadingDialog", "Landroidx/fragment/app/FragmentActivity;", "getHostActivity", "()Landroidx/fragment/app/FragmentActivity;", "hostActivity", "Companion", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberLayoutView extends LinearLayout implements dz.a {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int SCREEN_ALL = 0;
    public static final int SCREEN_HALF = 1;

    /* renamed from: a  reason: collision with root package name */
    private final t f55708a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55709b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f55710c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f55711d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f55712e;

    /* renamed from: f  reason: collision with root package name */
    private MemberSource f55713f;

    /* renamed from: g  reason: collision with root package name */
    private Function2 f55714g;

    /* renamed from: h  reason: collision with root package name */
    private PremiumContentController f55715h;

    /* renamed from: i  reason: collision with root package name */
    private MemberDetail f55716i;

    /* renamed from: j  reason: collision with root package name */
    private int f55717j;

    /* renamed from: k  reason: collision with root package name */
    private String f55718k;

    /* renamed from: l  reason: collision with root package name */
    private String f55719l;

    /* renamed from: m  reason: collision with root package name */
    private String f55720m;

    /* renamed from: n  reason: collision with root package name */
    private String f55721n;

    /* renamed from: o  reason: collision with root package name */
    private String f55722o;

    /* renamed from: p  reason: collision with root package name */
    private Boolean f55723p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f55724q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberLayoutView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void A(float f11) {
        this.f55708a.f64191g.setBackgroundColor(j(getContext().getColor(R$color.gray_dark_00), RangesKt.h(f11, 1.0f)));
    }

    private final FragmentActivity getHostActivity() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) context;
    }

    private final BaseMemberLoadingDialog getMLoadingDialog() {
        return (BaseMemberLoadingDialog) this.f55724q.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f55709b.getValue();
    }

    private final MemberViewModel getMemberViewModel() {
        return (MemberViewModel) this.f55710c.getValue();
    }

    public static /* synthetic */ void init$default(MemberLayoutView memberLayoutView, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        if ((i11 & 2) != 0) {
            function02 = null;
        }
        if ((i11 & 4) != 0) {
            memberSource = null;
        }
        if ((i11 & 8) != 0) {
            function2 = null;
        }
        memberLayoutView.init(function0, function02, memberSource, function2);
    }

    private final int j(int i11, float f11) {
        return Color.argb((int) (((float) Color.alpha(i11)) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    private final void k() {
        if (getMLoadingDialog().isAdded()) {
            getMLoadingDialog().dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit l(MemberLayoutView memberLayoutView, MemberDetail memberDetail) {
        Intrinsics.h(memberDetail, "detail");
        memberLayoutView.f55716i = memberDetail;
        memberLayoutView.setMemberDetail(memberDetail);
        memberLayoutView.B(memberDetail.getUserInfo());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m(MemberLayoutView memberLayoutView) {
        memberLayoutView.k();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n(MemberLayoutView memberLayoutView) {
        MemberPromoCodeDialog a11 = MemberPromoCodeDialog.f55397f.a(new x(memberLayoutView));
        FragmentManager supportFragmentManager = memberLayoutView.getHostActivity().getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        a11.show(supportFragmentManager, "MemberPromoCodeDialog");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o(MemberLayoutView memberLayoutView) {
        memberLayoutView.z();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void p(MemberLayoutView memberLayoutView, View view, int i11, int i12, int i13, int i14) {
        memberLayoutView.f55708a.f64186b.setBackgroundColor(memberLayoutView.j(Color.rgb(18, 20, 28), RangesKt.l(((float) i12) / 80.0f, 0.0f, 1.0f)));
    }

    private final void q() {
        ImageView imageView = this.f55708a.f64187c;
        Intrinsics.g(imageView, "ivMemberClose");
        c.c(imageView, 0, new w(this), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit r(MemberLayoutView memberLayoutView, View view) {
        Intrinsics.h(view, "it");
        Function0 function0 = memberLayoutView.f55711d;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    private final void s() {
        A(0.0f);
        updateViewWithScreenState();
    }

    public static /* synthetic */ void setOnClose$default(MemberLayoutView memberLayoutView, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        memberLayoutView.setOnClose(function0);
    }

    public static /* synthetic */ void setOnPurchaseSucceed$default(MemberLayoutView memberLayoutView, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        memberLayoutView.setOnPurchaseSucceed(function0);
    }

    private final boolean t() {
        String str;
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi == null) {
            return false;
        }
        UserInfo i11 = mLoginApi.i();
        String str2 = null;
        if (i11 != null) {
            str = i11.getUserId();
        } else {
            str = null;
        }
        if (!(str == null || str.length() == 0)) {
            UserInfo i12 = mLoginApi.i();
            if (i12 != null) {
                str2 = i12.getUserId();
            }
            if (Intrinsics.c(str, str2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final BaseMemberLoadingDialog v() {
        return new BaseMemberLoadingDialog();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi w() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final MemberViewModel x(Context context) {
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (MemberViewModel) new v0((y0) (FragmentActivity) context).a(MemberViewModel.class);
    }

    private final void z() {
        PremiumContentController premiumContentController = this.f55715h;
        if (premiumContentController != null) {
            premiumContentController.I();
        }
        getMemberViewModel().z();
    }

    public final int getScreenState() {
        return this.f55717j;
    }

    public final void init(Function0<Unit> function0, Function0<Unit> function02, MemberSource memberSource, Function2<? super DialogFragment, ? super String, Unit> function2) {
        UserInfo userInfo;
        ILoginApi mLoginApi;
        this.f55711d = function0;
        this.f55712e = function02;
        this.f55713f = memberSource;
        this.f55714g = function2;
        if (t() && (mLoginApi = getMLoginApi()) != null) {
            mLoginApi.g(this);
        }
        s();
        PremiumContentView premiumContentView = this.f55708a.f64189e;
        Intrinsics.g(premiumContentView, "layoutContent");
        premiumContentView.setTrackerInfo(this.f55718k, this.f55721n, this.f55719l, this.f55720m);
        PremiumContentController premiumContentController = new PremiumContentController(getHostActivity(), getHostActivity(), premiumContentView, new PremiumContentController.a(new s(this), (Function0) null, new t(this), 2, (DefaultConstructorMarker) null));
        premiumContentController.L(false);
        premiumContentController.t(getHostActivity());
        this.f55715h = premiumContentController;
        premiumContentView.setOnPromoCodeClickListener(new u(this));
        y();
        q();
        ILoginApi mLoginApi2 = getMLoginApi();
        if (mLoginApi2 != null) {
            userInfo = mLoginApi2.i();
        } else {
            userInfo = null;
        }
        B(userInfo);
        u();
        this.f55708a.f64190f.setOnScrollChangeListener(new v(this));
    }

    public final void onDestroy() {
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.p(this);
        }
        this.f55711d = null;
        this.f55712e = null;
        this.f55714g = null;
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        z();
        getMemberViewModel().y();
    }

    public void onLogout() {
        z();
        getMemberViewModel().y();
    }

    public final void onResume() {
        z();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        if (t()) {
            B(userInfo);
        }
    }

    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        if (!Intrinsics.c(this.f55723p, Boolean.valueOf(z10))) {
            this.f55723p = Boolean.valueOf(z10);
        }
    }

    public final void resetControllerFirstShowDlg() {
        PremiumContentController premiumContentController = this.f55715h;
        if (premiumContentController != null) {
            premiumContentController.K();
        }
    }

    public final void setOnClose(Function0<Unit> function0) {
        this.f55711d = function0;
    }

    public final void setOnPurchaseSucceed(Function0<Unit> function0) {
        this.f55712e = function0;
    }

    public final void setPageName(String str) {
        Intrinsics.h(str, "pageName");
        this.f55721n = str;
    }

    public final void setSceneId(String str) {
        Intrinsics.h(str, "sceneId");
        this.f55718k = str;
    }

    public final void setScreenState(int i11) {
        this.f55717j = i11;
    }

    public final void setSubjectId(String str) {
        Intrinsics.h(str, "subjectId");
        this.f55720m = str;
    }

    public final void setTraceId(String str) {
        Intrinsics.h(str, "traceId");
        this.f55719l = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberLayoutView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberLayoutView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        t c11 = t.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f55708a = c11;
        this.f55709b = LazyKt.b(new p());
        this.f55710c = LazyKt.b(new q(context));
        this.f55718k = "";
        this.f55719l = "";
        this.f55720m = "";
        this.f55721n = "";
        this.f55722o = "";
        this.f55724q = LazyKt.b(new r());
        setOrientation(1);
    }

    private final void u() {
    }

    private final void y() {
    }

    public final void updateViewWithScreenState() {
    }

    public final void updateZeroTreasureState() {
    }

    private final void B(UserInfo userInfo) {
    }

    private final void setMemberDetail(MemberDetail memberDetail) {
    }
}
