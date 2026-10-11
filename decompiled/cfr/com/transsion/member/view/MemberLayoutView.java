/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.member.MemberViewModel;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import com.transsion.member.dialog.MemberPromoCodeDialog$a;
import com.transsion.member.premium.PremiumContentController;
import com.transsion.member.premium.PremiumContentController$a;
import com.transsion.member.view.MemberLayoutView$a;
import com.transsion.member.view.PremiumContentView;
import com.transsion.member.view.p;
import com.transsion.member.view.q;
import com.transsion.member.view.r;
import com.transsion.member.view.s;
import com.transsion.member.view.t;
import com.transsion.member.view.u;
import com.transsion.member.view.v;
import com.transsion.member.view.w;
import com.transsion.member.view.x;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberSource;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class MemberLayoutView
extends LinearLayout
implements a {
    public static final int $stable = 0;
    public static final MemberLayoutView$a Companion;
    public static final int SCREEN_ALL = 0;
    public static final int SCREEN_HALF = 1;
    private final wm.t a;
    private final Lazy b;
    private final Lazy c;
    private Function0 d;
    private Function0 e;
    private MemberSource f;
    private Function2 g;
    private PremiumContentController h;
    private MemberDetail i;
    private int j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private Boolean p;
    private final Lazy q;

    static {
        MemberLayoutView$a memberLayoutView$a;
        Companion = memberLayoutView$a = new MemberLayoutView$a(null);
        $stable = 8;
    }

    public MemberLayoutView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public MemberLayoutView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public MemberLayoutView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = LayoutInflater.from((Context)object);
        n8 = 1;
        object2 = wm.t.c((LayoutInflater)object2, this, n8 != 0);
        Intrinsics.g(object2, "inflate(...)");
        this.a = object2;
        object2 = new p();
        this.b = object2 = LazyKt.b((Function0)object2);
        object2 = new q((Context)object);
        this.c = object = LazyKt.b((Function0)object2);
        this.k = object = "";
        this.l = object;
        this.m = object;
        this.n = object;
        this.o = object;
        object = new r();
        this.q = object = LazyKt.b((Function0)object);
        this.setOrientation(n8);
    }

    public /* synthetic */ MemberLayoutView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void A(float f9) {
        Context context = this.getContext();
        int n8 = R$color.gray_dark_00;
        int n9 = context.getColor(n8);
        ConstraintLayout constraintLayout = this.a.g;
        f9 = RangesKt.h(f9, 1.0f);
        int n10 = this.j(n9, f9);
        constraintLayout.setBackgroundColor(n10);
    }

    private final void B(UserInfo userInfo) {
    }

    public static /* synthetic */ Unit a(MemberLayoutView memberLayoutView, View view) {
        return MemberLayoutView.r(memberLayoutView, view);
    }

    public static /* synthetic */ ILoginApi b() {
        return MemberLayoutView.w();
    }

    public static /* synthetic */ Unit c(MemberLayoutView memberLayoutView, MemberDetail memberDetail) {
        return MemberLayoutView.l(memberLayoutView, memberDetail);
    }

    public static /* synthetic */ void d(MemberLayoutView memberLayoutView, View view, int n8, int n9, int n10, int n11) {
        MemberLayoutView.p(memberLayoutView, view, n8, n9, n10, n11);
    }

    public static /* synthetic */ Unit e(MemberLayoutView memberLayoutView) {
        return MemberLayoutView.m(memberLayoutView);
    }

    public static /* synthetic */ Unit f(MemberLayoutView memberLayoutView) {
        return MemberLayoutView.n(memberLayoutView);
    }

    public static /* synthetic */ BaseMemberLoadingDialog g() {
        return MemberLayoutView.v();
    }

    private final FragmentActivity getHostActivity() {
        Context context = this.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity)context;
    }

    private final BaseMemberLoadingDialog getMLoadingDialog() {
        return (BaseMemberLoadingDialog)this.q.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.b.getValue();
    }

    private final MemberViewModel getMemberViewModel() {
        return (MemberViewModel)this.c.getValue();
    }

    public static /* synthetic */ MemberViewModel h(Context context) {
        return MemberLayoutView.x(context);
    }

    public static /* synthetic */ Unit i(MemberLayoutView memberLayoutView) {
        return MemberLayoutView.o(memberLayoutView);
    }

    public static /* synthetic */ void init$default(MemberLayoutView memberLayoutView, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            function0 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            function02 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            memberSource = null;
        }
        if ((n8 &= 8) != 0) {
            function2 = null;
        }
        memberLayoutView.init(function0, function02, memberSource, function2);
    }

    private final int j(int n8, float f9) {
        int n9 = (int)((float)Color.alpha(n8) * f9);
        int n10 = Color.red(n8);
        int n11 = Color.green(n8);
        n8 = Color.blue(n8);
        return Color.argb(n9, n10, n11, n8);
    }

    private final void k() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = this.getMLoadingDialog();
        boolean bl = baseMemberLoadingDialog.isAdded();
        if (bl) {
            baseMemberLoadingDialog = this.getMLoadingDialog();
            baseMemberLoadingDialog.dismissAllowingStateLoss();
        }
    }

    private static final Unit l(MemberLayoutView memberLayoutView, MemberDetail serializable) {
        Intrinsics.h(serializable, "detail");
        memberLayoutView.i = serializable;
        memberLayoutView.setMemberDetail((MemberDetail)serializable);
        serializable = serializable.getUserInfo();
        memberLayoutView.B((UserInfo)serializable);
        return Unit.a;
    }

    private static final Unit m(MemberLayoutView memberLayoutView) {
        memberLayoutView.k();
        return Unit.a;
    }

    private static final Unit n(MemberLayoutView object) {
        Object object2 = MemberPromoCodeDialog.f;
        x x8 = new x((MemberLayoutView)object);
        object2 = ((MemberPromoCodeDialog$a)object2).a(x8);
        object = ((MemberLayoutView)object).getHostActivity().getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        ((BaseDialog)object2).show((FragmentManager)object, "MemberPromoCodeDialog");
        return Unit.a;
    }

    private static final Unit o(MemberLayoutView memberLayoutView) {
        memberLayoutView.z();
        return Unit.a;
    }

    private static final void p(MemberLayoutView memberLayoutView, View view, int n8, int n9, int n10, int n11) {
        int n12 = Color.rgb(18, 20, 28);
        float f9 = RangesKt.l((float)n9 / 80.0f, 0.0f, 1.0f);
        View view2 = memberLayoutView.a.b;
        int n13 = memberLayoutView.j(n12, f9);
        view2.setBackgroundColor(n13);
    }

    private final void q() {
        ImageView imageView = this.a.c;
        Intrinsics.g(imageView, "ivMemberClose");
        w w8 = new w(this);
        jg.c.c(imageView, 0L, w8, 1, null);
    }

    private static final Unit r(MemberLayoutView object, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        object = ((MemberLayoutView)object).d;
        if (object != null) {
            object.invoke();
        }
        return Unit.a;
    }

    private final void s() {
        this.A(0.0f);
        this.updateViewWithScreenState();
    }

    private final void setMemberDetail(MemberDetail memberDetail) {
    }

    public static /* synthetic */ void setOnClose$default(MemberLayoutView memberLayoutView, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        memberLayoutView.setOnClose(function0);
    }

    public static /* synthetic */ void setOnPurchaseSucceed$default(MemberLayoutView memberLayoutView, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        memberLayoutView.setOnPurchaseSucceed(function0);
    }

    private final boolean t() {
        boolean bl;
        block6: {
            block5: {
                boolean bl2;
                int n8;
                Object object = this.getMLoginApi();
                bl = false;
                if (object == null) {
                    return false;
                }
                Object object2 = object.i();
                String string2 = null;
                if ((object2 = object2 != null ? ((UserInfo)object2).getUserId() : null) == null || (n8 = object2.length()) == 0) break block5;
                if ((object = object.i()) != null) {
                    string2 = ((UserInfo)object).getUserId();
                }
                if (!(bl2 = Intrinsics.c(object2, string2))) break block6;
            }
            bl = true;
        }
        return bl;
    }

    private final void u() {
    }

    private static final BaseMemberLoadingDialog v() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    private static final ILoginApi w() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final MemberViewModel x(Context context) {
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        context = (FragmentActivity)context;
        v0 v02 = new v0((y0)((Object)context));
        return (MemberViewModel)v02.a(MemberViewModel.class);
    }

    private final void y() {
    }

    private final void z() {
        PremiumContentController premiumContentController = this.h;
        if (premiumContentController != null) {
            premiumContentController.I();
        }
        this.getMemberViewModel().z();
    }

    public final int getScreenState() {
        return this.j;
    }

    public final void init(Function0 object, Function0 object2, MemberSource object3, Function2 object4) {
        PremiumContentController$a premiumContentController$a;
        this.d = object;
        this.e = object2;
        this.f = object3;
        this.g = object4;
        boolean bl = this.t();
        if (bl && (object = this.getMLoginApi()) != null) {
            object.g(this);
        }
        this.s();
        object = this.a.e;
        Intrinsics.g(object, "layoutContent");
        object2 = this.k;
        object3 = this.n;
        object4 = this.l;
        Object object5 = this.m;
        ((PremiumContentView)object).setTrackerInfo((String)object2, (String)object3, (String)object4, (String)object5);
        object3 = this.getHostActivity();
        object4 = this.getHostActivity();
        s s8 = new s(this);
        t t8 = new t(this);
        int n8 = 2;
        object5 = premiumContentController$a;
        premiumContentController$a = new PremiumContentController$a(s8, null, t8, n8, null);
        object2 = new PremiumContentController((y0)object3, (androidx.lifecycle.u)object4, (PremiumContentView)object, premiumContentController$a);
        ((PremiumContentController)object2).L(false);
        object3 = this.getHostActivity();
        ((PremiumContentController)object2).t((Activity)object3);
        this.h = object2;
        object2 = new u(this);
        ((PremiumContentView)object).setOnPromoCodeClickListener((Function0)object2);
        this.y();
        this.q();
        object = this.getMLoginApi();
        if (object != null) {
            object = object.i();
        } else {
            bl = false;
            object = null;
        }
        this.B((UserInfo)object);
        this.u();
        object = this.a.f;
        object2 = new v(this);
        ((View)object).setOnScrollChangeListener((View.OnScrollChangeListener)object2);
    }

    public final void onDestroy() {
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
        this.d = null;
        this.e = null;
        this.g = null;
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        this.z();
        this.getMemberViewModel().y();
    }

    public void onLogout() {
        this.z();
        this.getMemberViewModel().y();
    }

    public final void onResume() {
        this.z();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        String string2 = "user";
        Intrinsics.h(userInfo, string2);
        boolean bl = this.t();
        if (bl) {
            this.B(userInfo);
        }
    }

    public void onVisibilityAggregated(boolean bl) {
        Boolean bl2;
        super.onVisibilityAggregated(bl);
        Boolean bl3 = this.p;
        Boolean bl4 = bl;
        boolean bl5 = Intrinsics.c(bl3, bl4);
        if (bl5) {
            return;
        }
        this.p = bl2 = Boolean.valueOf(bl);
    }

    public final void resetControllerFirstShowDlg() {
        PremiumContentController premiumContentController = this.h;
        if (premiumContentController != null) {
            premiumContentController.K();
        }
    }

    public final void setOnClose(Function0 function0) {
        this.d = function0;
    }

    public final void setOnPurchaseSucceed(Function0 function0) {
        this.e = function0;
    }

    public final void setPageName(String string2) {
        Intrinsics.h(string2, "pageName");
        this.n = string2;
    }

    public final void setSceneId(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.k = string2;
    }

    public final void setScreenState(int n8) {
        this.j = n8;
    }

    public final void setSubjectId(String string2) {
        Intrinsics.h(string2, "subjectId");
        this.m = string2;
    }

    public final void setTraceId(String string2) {
        Intrinsics.h(string2, "traceId");
        this.l = string2;
    }

    public final void updateViewWithScreenState() {
    }

    public final void updateZeroTreasureState() {
    }
}

