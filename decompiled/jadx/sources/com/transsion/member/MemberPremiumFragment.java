package com.transsion.member;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.u;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.member.premium.PremiumContentController;
import com.transsion.member.view.PremiumContentView;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.PointInfo;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import f.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import wm.o;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001HB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0007J\u001f\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0007J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010\u001bJ\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0007J\u0019\u00102\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\u0007J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\rJ\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010\u0007J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010\u0011J\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\u0007J\u0017\u0010<\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b<\u0010\u0011J\u0015\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u001d¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0007J\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\u0007J\u0019\u0010D\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\u0007J\u000f\u0010G\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\u0007R$\u0010M\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010)\"\u0004\bK\u0010LR$\u0010Q\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bN\u0010I\u001a\u0004\bO\u0010)\"\u0004\bP\u0010LR$\u0010U\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bR\u0010I\u001a\u0004\bS\u0010)\"\u0004\bT\u0010LR$\u0010Y\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bV\u0010I\u001a\u0004\bW\u0010)\"\u0004\bX\u0010LR\u0016\u0010[\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010IR\u0018\u0010^\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020a8BX\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001e\u0010k\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001d\u0010p\u001a\u0004\u0018\u00010l8BX\u0002¢\u0006\f\n\u0004\bm\u0010c\u001a\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010w\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010IR\u0016\u0010{\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010vR\u0016\u0010}\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010vR\u0016\u0010\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010v¨\u0006\u0001"}, d2 = {"Lcom/transsion/member/MemberPremiumFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lwm/o;", "Landroid/view/View$OnClickListener;", "Ldz/a;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "G0", "", "expanded", "O0", "(Z)V", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "Q0", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "Lcom/transsion/memberapi/MemberDetail;", "memberDetail", "I0", "(Lcom/transsion/memberapi/MemberDetail;)V", "S0", "H0", "y0", "v0", "E0", "()Z", "t0", "", "color", "", "fraction", "s0", "(IF)I", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Lwm/o;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isShowPageStateLayoutTitle", "initViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onResume", "hidden", "onHiddenChanged", "u0", "user", "onLogin", "onLogout", "onUpdateUserInfo", "points", "N0", "(I)V", "initListener", "retryLoadData", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "logResume", "onDestroy", "a", "Ljava/lang/String;", "getSource", "K0", "(Ljava/lang/String;)V", "source", "b", "getSceneId", "J0", "sceneId", "c", "getTraceId", "M0", "traceId", "d", "getSubjectId", "L0", "subjectId", "e", "orderId", "f", "Lcom/transsnet/loginapi/bean/UserInfo;", "mUserInfo", "g", "Lcom/transsion/memberapi/MemberDetail;", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "h", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "mLoadingDialog", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "i", "Landroidx/activity/result/b;", "loginLaunch", "Lcom/transsnet/loginapi/ILoginApi;", "j", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/member/premium/PremiumContentController;", "k", "Lcom/transsion/member/premium/PremiumContentController;", "premiumContentController", "l", "Z", "isFirstResume", "m", "oldUid", "n", "shouldRefreshPurchasedInfo", "o", "isPremium", "p", "isSelf", "q", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberPremiumFragment extends PageStatusFragment<o> implements View.OnClickListener, dz.a, g {

    /* renamed from: q  reason: collision with root package name */
    public static final a f55251q = new a((DefaultConstructorMarker) null);

    /* renamed from: r  reason: collision with root package name */
    public static final int f55252r = 8;

    /* renamed from: a  reason: collision with root package name */
    private String f55253a;

    /* renamed from: b  reason: collision with root package name */
    private String f55254b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f55255c = "";

    /* renamed from: d  reason: collision with root package name */
    private String f55256d;

    /* renamed from: e  reason: collision with root package name */
    private String f55257e = "";

    /* renamed from: f  reason: collision with root package name */
    private UserInfo f55258f;

    /* renamed from: g  reason: collision with root package name */
    private MemberDetail f55259g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f55260h = LazyKt.b(new g0());

    /* renamed from: i  reason: collision with root package name */
    private androidx.activity.result.b f55261i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f55262j = LazyKt.b(new h0());

    /* renamed from: k  reason: collision with root package name */
    private PremiumContentController f55263k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f55264l = true;

    /* renamed from: m  reason: collision with root package name */
    private String f55265m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f55266n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f55267o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f55268p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MemberPremiumFragment b(a aVar, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                str4 = null;
            }
            return aVar.a(str, str2, str3, str4);
        }

        public final MemberPremiumFragment a(String str, String str2, String str3, String str4) {
            MemberPremiumFragment memberPremiumFragment = new MemberPremiumFragment();
            memberPremiumFragment.K0(str);
            memberPremiumFragment.J0(str2);
            memberPremiumFragment.M0(str3);
            if (!(str4 == null || str4.length() == 0)) {
                memberPremiumFragment.L0(str4);
            }
            return memberPremiumFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f55269a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.memberapi.MembershipDetailType[] r0 = com.transsion.memberapi.MembershipDetailType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.TRIAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.FINANCIAL_MEMBER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.SUBSCRIPTION_MEMBER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.EXPIRED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.memberapi.MembershipDetailType r1 = com.transsion.memberapi.MembershipDetailType.GUEST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f55269a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberPremiumFragment.b.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            a.C0299a.f(lg.a.f27369a, "loginStatus", "登录成功", false, 4, (Object) null);
        } else {
            a.C0299a.f(lg.a.f27369a, "loginStatus", "登录失败或者取消", false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(o oVar, MemberPremiumFragment memberPremiumFragment, View view, int i11, int i12, int i13, int i14) {
        PremiumContentView premiumContentView;
        oVar.f64157j.setBackgroundColor(memberPremiumFragment.s0(Color.rgb(18, 20, 28), RangesKt.l(((float) i12) / 100.0f, 0.0f, 1.0f)));
        o oVar2 = (o) memberPremiumFragment.getMViewBinding();
        if (oVar2 != null && (premiumContentView = oVar2.f64156i) != null) {
            premiumContentView.checkVisible();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(MemberPremiumFragment memberPremiumFragment, MemberDetail memberDetail) {
        Intrinsics.h(memberDetail, "it");
        memberPremiumFragment.f55259g = memberDetail;
        hj.b logViewConfig = memberPremiumFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        memberPremiumFragment.I0(memberDetail);
        memberPremiumFragment.Q0(memberDetail.getUserInfo());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D0(MemberPremiumFragment memberPremiumFragment) {
        memberPremiumFragment.u0();
        return Unit.f74408a;
    }

    private final boolean E0() {
        return this.f55268p;
    }

    /* access modifiers changed from: private */
    public static final BaseMemberLoadingDialog F0() {
        return new BaseMemberLoadingDialog();
    }

    private final void G0() {
        PremiumContentController premiumContentController = this.f55263k;
        if (premiumContentController != null) {
            premiumContentController.I();
        }
    }

    private final void H0() {
        if (this.f55266n) {
            y0();
            this.f55266n = false;
        }
    }

    private final void I0(MemberDetail memberDetail) {
        int i11;
        MembershipDetailType membershipDetailType;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        AppCompatTextView appCompatTextView6;
        AppCompatImageView appCompatImageView5;
        AppCompatTextView appCompatTextView7;
        AppCompatTextView appCompatTextView8;
        AppCompatImageView appCompatImageView6;
        AppCompatTextView appCompatTextView9;
        PointInfo pointInfo;
        MemberInfo memberInfo = null;
        a.C0299a.g(lg.a.f27369a, "member detail is " + memberDetail, false, 2, (Object) null);
        if (memberDetail == null || (pointInfo = memberDetail.getPointInfo()) == null) {
            i11 = 0;
        } else {
            i11 = pointInfo.getPoint();
        }
        if (memberDetail != null) {
            membershipDetailType = MembershipDetailType.Companion.a(memberDetail.getMemberInfo());
        } else {
            membershipDetailType = MembershipDetailType.GUEST;
        }
        int i12 = b.f55269a[membershipDetailType.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            if (getContext() != null) {
                if (memberDetail != null) {
                    memberInfo = memberDetail.getMemberInfo();
                }
                o oVar = (o) getMViewBinding();
                if (!(oVar == null || (appCompatTextView7 = oVar.f64153f) == null)) {
                    appCompatTextView7.setVisibility(8);
                }
                o oVar2 = (o) getMViewBinding();
                if (!(oVar2 == null || (appCompatImageView5 = oVar2.f64150c) == null)) {
                    appCompatImageView5.setVisibility(8);
                }
                o oVar3 = (o) getMViewBinding();
                if (!(oVar3 == null || (appCompatTextView6 = oVar3.f64159l) == null)) {
                    appCompatTextView6.setVisibility(8);
                }
                if (memberInfo != null) {
                    int vipLevel = memberInfo.getVipLevel();
                    if (vipLevel == 0) {
                        o oVar4 = (o) getMViewBinding();
                        if (!(oVar4 == null || (appCompatTextView = oVar4.f64153f) == null)) {
                            appCompatTextView.setVisibility(0);
                        }
                    } else if (vipLevel == 1) {
                        o oVar5 = (o) getMViewBinding();
                        if (!(oVar5 == null || (appCompatImageView2 = oVar5.f64150c) == null)) {
                            appCompatImageView2.setImageResource(R$mipmap.icon_premium_vip);
                        }
                        o oVar6 = (o) getMViewBinding();
                        if (!(oVar6 == null || (appCompatImageView = oVar6.f64150c) == null)) {
                            appCompatImageView.setVisibility(0);
                        }
                        o oVar7 = (o) getMViewBinding();
                        if (!(oVar7 == null || (appCompatTextView3 = oVar7.f64159l) == null)) {
                            appCompatTextView3.setText(getString(R$string.member_date_left, memberInfo.getExpiryDate()));
                        }
                        o oVar8 = (o) getMViewBinding();
                        if (!(oVar8 == null || (appCompatTextView2 = oVar8.f64159l) == null)) {
                            appCompatTextView2.setVisibility(0);
                        }
                    } else if (vipLevel == 2) {
                        o oVar9 = (o) getMViewBinding();
                        if (!(oVar9 == null || (appCompatImageView4 = oVar9.f64150c) == null)) {
                            appCompatImageView4.setImageResource(R$mipmap.icon_premium_svip);
                        }
                        o oVar10 = (o) getMViewBinding();
                        if (!(oVar10 == null || (appCompatImageView3 = oVar10.f64150c) == null)) {
                            appCompatImageView3.setVisibility(0);
                        }
                        o oVar11 = (o) getMViewBinding();
                        if (!(oVar11 == null || (appCompatTextView5 = oVar11.f64159l) == null)) {
                            appCompatTextView5.setText(getString(R$string.member_date_left, memberInfo.getExpiryDate()));
                        }
                        o oVar12 = (o) getMViewBinding();
                        if (!(oVar12 == null || (appCompatTextView4 = oVar12.f64159l) == null)) {
                            appCompatTextView4.setVisibility(0);
                        }
                    }
                }
            }
        } else if (i12 != 4 && i12 != 5) {
            throw new NoWhenBranchMatchedException();
        } else if (getContext() != null) {
            o oVar13 = (o) getMViewBinding();
            if (!(oVar13 == null || (appCompatTextView9 = oVar13.f64153f) == null)) {
                appCompatTextView9.setVisibility(0);
            }
            o oVar14 = (o) getMViewBinding();
            if (!(oVar14 == null || (appCompatImageView6 = oVar14.f64150c) == null)) {
                appCompatImageView6.setVisibility(8);
            }
            o oVar15 = (o) getMViewBinding();
            if (!(oVar15 == null || (appCompatTextView8 = oVar15.f64159l) == null)) {
                appCompatTextView8.setVisibility(8);
            }
        }
        S0();
        N0(i11);
        H0();
    }

    private final void O0(boolean z10) {
        AppCompatTextView appCompatTextView;
        View view;
        o oVar = (o) getMViewBinding();
        if (oVar != null && (appCompatTextView = oVar.f64155h) != null) {
            ViewParent parent = appCompatTextView.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
            if (view != null) {
                if (!z10) {
                    view.setTouchDelegate((TouchDelegate) null);
                } else {
                    appCompatTextView.post(new l0(appCompatTextView, view));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(AppCompatTextView appCompatTextView, View view) {
        if (!appCompatTextView.hasOnClickListeners()) {
            view.setTouchDelegate((TouchDelegate) null);
            return;
        }
        Rect rect = new Rect();
        appCompatTextView.getHitRect(rect);
        int max = Math.max(rect.height(), gk.b.a(48));
        int height = view.getHeight();
        int m11 = RangesKt.m(rect.centerY() - (max / 2), 0, RangesKt.f(height - max, 0));
        rect.top = m11;
        rect.bottom = RangesKt.i(m11 + max, height);
        view.setTouchDelegate(new TouchDelegate(rect, appCompatTextView));
    }

    /* JADX WARNING: type inference failed for: r2v12, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r2v31, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Q0(com.transsnet.loginapi.bean.UserInfo r17) {
        /*
            r16 = this;
            r0 = r16
            if (r17 != 0) goto L_0x0005
            return
        L_0x0005:
            g4.a r1 = r16.getMViewBinding()
            wm.o r1 = (wm.o) r1
            if (r1 == 0) goto L_0x0135
            int r2 = r17.getUserType()
            r3 = 4
            java.lang.String r4 = "avatarBg"
            r5 = 1
            java.lang.String r6 = "ivAvatarPremium"
            r7 = 8
            r8 = 0
            r9 = 0
            if (r2 != r5) goto L_0x00ad
            android.view.View r2 = r1.f64149b
            kotlin.jvm.internal.Intrinsics.g(r2, r4)
            r2.setVisibility(r8)
            com.google.android.material.imageview.ShapeableImageView r2 = r1.f64151d
            kotlin.jvm.internal.Intrinsics.g(r2, r6)
            r2.setVisibility(r8)
            ej.f$a r2 = ej.f.f61182a
            com.google.android.material.imageview.ShapeableImageView r4 = r1.f64151d
            android.content.Context r4 = r4.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)
            ej.f$b r2 = r2.m(r4)
            java.lang.String r4 = r17.getAvatar()
            ej.f$b r2 = r2.g(r4)
            int r4 = com.tn.lib.widget.R$mipmap.profile_default_avatar
            ej.f$b r2 = r2.i(r4)
            com.google.android.material.imageview.ShapeableImageView r4 = r1.f64151d
            kotlin.jvm.internal.Intrinsics.g(r4, r6)
            r2.d(r4)
            androidx.core.text.a r2 = androidx.core.text.a.c()
            java.lang.String r4 = r17.getNickname()
            androidx.core.text.t r5 = androidx.core.text.u.f9769a
            java.lang.String r2 = r2.m(r4, r5)
            androidx.appcompat.widget.AppCompatTextView r4 = r1.f64155h
            r4.setText(r2)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            r2.setOnClickListener(r9)
            r0.O0(r8)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            r2.setCompoundDrawablesRelative(r9, r9, r9, r9)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r4 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r4 == 0) goto L_0x0081
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            goto L_0x0082
        L_0x0081:
            r2 = r9
        L_0x0082:
            if (r2 == 0) goto L_0x008b
            int r4 = gk.b.a(r7)
            r2.setMarginStart(r4)
        L_0x008b:
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            r2.requestLayout()
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64159l
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r4 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r4 == 0) goto L_0x009d
            r9 = r2
            androidx.constraintlayout.widget.ConstraintLayout$b r9 = (androidx.constraintlayout.widget.ConstraintLayout.b) r9
        L_0x009d:
            if (r9 == 0) goto L_0x00a6
            int r2 = gk.b.a(r3)
            r9.setMarginStart(r2)
        L_0x00a6:
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f64159l
            r1.requestLayout()
            goto L_0x0135
        L_0x00ad:
            android.view.View r2 = r1.f64149b
            kotlin.jvm.internal.Intrinsics.g(r2, r4)
            r2.setVisibility(r7)
            com.google.android.material.imageview.ShapeableImageView r2 = r1.f64151d
            kotlin.jvm.internal.Intrinsics.g(r2, r6)
            r2.setVisibility(r7)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            android.content.Context r4 = r16.getContext()
            if (r4 == 0) goto L_0x00cc
            int r6 = com.transsion.member.R$string.member_login
            java.lang.String r4 = r4.getString(r6)
            goto L_0x00cd
        L_0x00cc:
            r4 = r9
        L_0x00cd:
            r2.setText(r4)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            android.content.Context r4 = r16.getContext()
            if (r4 == 0) goto L_0x00df
            int r6 = com.tn.lib.widget.R$mipmap.ic_arrow_right_for_member
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r6)
            goto L_0x00e0
        L_0x00df:
            r4 = r9
        L_0x00e0:
            r2.setCompoundDrawablesRelativeWithIntrinsicBounds((android.graphics.drawable.Drawable) r9, (android.graphics.drawable.Drawable) r9, (android.graphics.drawable.Drawable) r4, (android.graphics.drawable.Drawable) r9)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            r2.setCompoundDrawablePadding(r8)
            androidx.appcompat.widget.AppCompatTextView r10 = r1.f64155h
            java.lang.String r2 = "ivName"
            kotlin.jvm.internal.Intrinsics.g(r10, r2)
            com.transsion.member.k0 r13 = new com.transsion.member.k0
            r13.<init>(r0)
            r14 = 1
            r15 = 0
            r11 = 0
            jg.c.c(r10, r11, r13, r14, r15)
            r0.O0(r5)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r4 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r4 == 0) goto L_0x010b
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            goto L_0x010c
        L_0x010b:
            r2 = r9
        L_0x010c:
            if (r2 == 0) goto L_0x0115
            int r4 = gk.b.a(r7)
            r2.setMarginStart(r4)
        L_0x0115:
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64155h
            r2.requestLayout()
            androidx.appcompat.widget.AppCompatTextView r2 = r1.f64159l
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r4 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r4 == 0) goto L_0x0127
            r9 = r2
            androidx.constraintlayout.widget.ConstraintLayout$b r9 = (androidx.constraintlayout.widget.ConstraintLayout.b) r9
        L_0x0127:
            if (r9 == 0) goto L_0x0130
            int r2 = gk.b.a(r3)
            r9.setMarginStart(r2)
        L_0x0130:
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f64159l
            r1.requestLayout()
        L_0x0135:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberPremiumFragment.Q0(com.transsnet.loginapi.bean.UserInfo):void");
    }

    /* access modifiers changed from: private */
    public static final Unit R0(MemberPremiumFragment memberPremiumFragment, View view) {
        Intrinsics.h(view, "it");
        ILoginApi mLoginApi = memberPremiumFragment.getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.g(memberPremiumFragment);
        }
        ILoginApi mLoginApi2 = memberPremiumFragment.getMLoginApi();
        if (mLoginApi2 != null) {
            Context requireContext = memberPremiumFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            mLoginApi2.j(requireContext);
        }
        return Unit.f74408a;
    }

    private final void S0() {
        RewardsCenterData rewardsCenterData;
        Lottery lottery;
        IRewardsCenterApi iRewardsCenterApi = (IRewardsCenterApi) TheRouter.d(IRewardsCenterApi.class, new Object[0]);
        if (iRewardsCenterApi != null) {
            rewardsCenterData = iRewardsCenterApi.a();
        } else {
            rewardsCenterData = null;
        }
        if (rewardsCenterData != null && (lottery = rewardsCenterData.getLottery()) != null) {
            lottery.getActivityId();
        }
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f55262j.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final int s0(int i11, float f11) {
        return Color.argb((int) (((float) Color.alpha(i11)) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    private final void t0() {
        ImmersionBar.with((Fragment) this).statusBarDarkFont(false).init();
    }

    private final void v0() {
        MemberActivity memberActivity;
        FragmentActivity activity = getActivity();
        if (activity instanceof MemberActivity) {
            memberActivity = (MemberActivity) activity;
        } else {
            memberActivity = null;
        }
        if (memberActivity != null) {
            memberActivity.w0();
        }
    }

    private final BaseMemberLoadingDialog w0() {
        return (BaseMemberLoadingDialog) this.f55260h.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y0() {
        /*
            r13 = this;
            boolean r0 = r13.f55267o
            r1 = 0
            if (r0 == 0) goto L_0x0014
            android.content.Context r0 = r13.getContext()
            if (r0 == 0) goto L_0x0012
            int r2 = com.transsion.member.R$string.member_successfully_renewed
            java.lang.String r0 = r0.getString(r2)
            goto L_0x0020
        L_0x0012:
            r0 = r1
            goto L_0x0020
        L_0x0014:
            android.content.Context r0 = r13.getContext()
            if (r0 == 0) goto L_0x0012
            int r2 = com.transsion.member.R$string.member_successfully_upgraded_to_premium
            java.lang.String r0 = r0.getString(r2)
        L_0x0020:
            java.lang.String r2 = r13.f55253a
            com.transsion.memberapi.MemberSource r3 = com.transsion.memberapi.MemberSource.SOURCE_LANDSCAPE_PLAY
            java.lang.String r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r3 == 0) goto L_0x003f
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x003c
            int r3 = com.transsion.member.R$string.member_back_to_watch
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00b7
        L_0x003c:
            r2 = r1
            goto L_0x00b7
        L_0x003f:
            com.transsion.memberapi.MemberSource r3 = com.transsion.memberapi.MemberSource.SOURCE_HDDL
            java.lang.String r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r3 == 0) goto L_0x0058
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x003c
            int r3 = com.transsion.member.R$string.member_back
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00b7
        L_0x0058:
            com.transsion.memberapi.MemberSource r3 = com.transsion.memberapi.MemberSource.SOURCE_AD_DIALOG
            java.lang.String r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r3 != 0) goto L_0x00ab
            com.transsion.memberapi.MemberSource r3 = com.transsion.memberapi.MemberSource.SOURCE_DOWNLOAD_DIALOG
            java.lang.String r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r3 != 0) goto L_0x00ab
            com.transsion.memberapi.MemberSource r3 = com.transsion.memberapi.MemberSource.SOURCE_OTHER_DOWNLOAD_DIALOG
            java.lang.String r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r3 != 0) goto L_0x00ab
            com.transsion.memberapi.MemberSource r3 = com.transsion.memberapi.MemberSource.SOURCE_MULTI_DL
            java.lang.String r3 = r3.getValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r2 == 0) goto L_0x0089
            goto L_0x00ab
        L_0x0089:
            androidx.fragment.app.FragmentActivity r2 = r13.getActivity()
            boolean r2 = r2 instanceof com.transsion.member.MemberActivity
            if (r2 != 0) goto L_0x009e
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x003c
            int r3 = com.transsion.member.R$string.member_explore_now
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00b7
        L_0x009e:
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x003c
            int r3 = com.transsion.member.R$string.member_back
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00b7
        L_0x00ab:
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x003c
            int r3 = com.transsion.member.R$string.member_back_to_download
            java.lang.String r2 = r2.getString(r3)
        L_0x00b7:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r13.f55253a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "The source is "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = ", title: "
            r5.append(r4)
            r5.append(r0)
            java.lang.String r4 = ", buttonTitle: "
            r5.append(r4)
            r5.append(r2)
            java.lang.String r4 = r5.toString()
            r5 = 2
            r6 = 0
            lg.a.C0299a.g(r3, r4, r6, r5, r1)
            androidx.lifecycle.LifecycleCoroutineScope r7 = androidx.lifecycle.v.a(r13)
            com.transsion.member.MemberPremiumFragment$handlePurchaseSucceed$1 r10 = new com.transsion.member.MemberPremiumFragment$handlePurchaseSucceed$1
            r10.<init>(r13, r0, r2, r1)
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r7, r8, r9, r10, r11, r12)
            java.lang.Class<com.transsion.memberapi.IMemberApi> r0 = com.transsion.memberapi.IMemberApi.class
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.Object r0 = com.therouter.TheRouter.d(r0, r2)
            com.transsion.memberapi.IMemberApi r0 = (com.transsion.memberapi.IMemberApi) r0
            if (r0 == 0) goto L_0x0101
            r2 = 1
            com.transsion.memberapi.IMemberApi.a.a(r0, r1, r2, r1)
        L_0x0101:
            com.transsion.member.ObserveLoginAction$a r0 = com.transsion.member.ObserveLoginAction.f1963c
            com.transsion.member.ObserveLoginAction r0 = r0.a()
            r0.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberPremiumFragment.y0():void");
    }

    /* access modifiers changed from: private */
    public static final void z0(MemberPremiumFragment memberPremiumFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = memberPremiumFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
    }

    public final void J0(String str) {
        this.f55254b = str;
    }

    public final void K0(String str) {
        this.f55253a = str;
    }

    public final void L0(String str) {
        this.f55256d = str;
    }

    public final void M0(String str) {
        this.f55255c = str;
    }

    public final void N0(int i11) {
        PointInfo pointInfo;
        MemberDetail memberDetail = this.f55259g;
        if (memberDetail != null && (pointInfo = memberDetail.getPointInfo()) != null) {
            pointInfo.setPoint(i11);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        o oVar = (o) getMViewBinding();
        if (oVar != null && (appCompatImageView = oVar.f64152e) != null) {
            appCompatImageView.setOnClickListener(new d0(this));
        }
    }

    public void initViewData() {
        NestedScrollView nestedScrollView;
        ILoginApi mLoginApi;
        v0();
        if (E0() && (mLoginApi = getMLoginApi()) != null) {
            mLoginApi.g(this);
        }
        this.f55261i = registerForActivityResult(new j(), new i0());
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            if (getActivity() instanceof MemberActivity) {
                oVar.f64152e.setVisibility(0);
            } else {
                oVar.f64152e.setVisibility(8);
            }
            t0();
            o oVar2 = (o) getMViewBinding();
            if (oVar2 != null && (nestedScrollView = oVar2.f64158k) != null) {
                nestedScrollView.setOnScrollChangeListener(new j0(oVar, this));
            }
        }
    }

    public void initViewModel() {
        PremiumContentView premiumContentView;
        o oVar = (o) getMViewBinding();
        if (oVar != null && (premiumContentView = oVar.f64156i) != null) {
            premiumContentView.setActivity(true);
            String str = this.f55254b;
            String str2 = "";
            if (str == null) {
                str = str2;
            }
            String str3 = this.f55255c;
            if (str3 != null) {
                str2 = str3;
            }
            premiumContentView.setTrackerInfo(str, "memberdetail", str2, this.f55256d);
            u viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            PremiumContentController premiumContentController = new PremiumContentController(this, viewLifecycleOwner, premiumContentView, new PremiumContentController.a(new e0(this), (Function0) null, new f0(this), 2, (DefaultConstructorMarker) null));
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            premiumContentController.t(requireActivity);
            this.f55263k = premiumContentController;
            Q0(this.f55258f);
        }
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void logResume() {
        super.logResume();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("memberdetail", false, 2, (DefaultConstructorMarker) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            super.onCreate(r3)
            com.transsnet.loginapi.ILoginApi r3 = r2.getMLoginApi()
            r0 = 0
            if (r3 == 0) goto L_0x000f
            com.transsnet.loginapi.bean.UserInfo r3 = r3.i()
            goto L_0x0010
        L_0x000f:
            r3 = r0
        L_0x0010:
            r2.f55258f = r3
            if (r3 == 0) goto L_0x0019
            java.lang.String r3 = r3.getUserId()
            goto L_0x001a
        L_0x0019:
            r3 = r0
        L_0x001a:
            r2.f55265m = r3
            com.transsnet.loginapi.bean.UserInfo r3 = r2.f55258f
            if (r3 == 0) goto L_0x0025
            java.lang.String r3 = r3.getUserId()
            goto L_0x0026
        L_0x0025:
            r3 = r0
        L_0x0026:
            if (r3 == 0) goto L_0x0052
            int r3 = r3.length()
            if (r3 != 0) goto L_0x002f
            goto L_0x0052
        L_0x002f:
            com.transsnet.loginapi.bean.UserInfo r3 = r2.f55258f
            if (r3 == 0) goto L_0x0038
            java.lang.String r3 = r3.getUserId()
            goto L_0x0039
        L_0x0038:
            r3 = r0
        L_0x0039:
            com.transsnet.loginapi.ILoginApi r1 = r2.getMLoginApi()
            if (r1 == 0) goto L_0x0049
            com.transsnet.loginapi.bean.UserInfo r1 = r1.i()
            if (r1 == 0) goto L_0x0049
            java.lang.String r0 = r1.getUserId()
        L_0x0049:
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r0)
            if (r3 == 0) goto L_0x0050
            goto L_0x0052
        L_0x0050:
            r3 = 0
            goto L_0x0053
        L_0x0052:
            r3 = 1
        L_0x0053:
            r2.f55268p = r3
            hj.b r3 = r2.getLogViewConfig()
            if (r3 == 0) goto L_0x006b
            java.util.HashMap r3 = r3.g()
            if (r3 == 0) goto L_0x006b
            java.lang.String r0 = "scene_id"
            java.lang.String r1 = r2.f55254b
            java.lang.Object r3 = r3.put(r0, r1)
            java.lang.String r3 = (java.lang.String) r3
        L_0x006b:
            java.lang.String r3 = r2.f55253a
            java.lang.String r0 = "source"
            if (r3 == 0) goto L_0x0086
            hj.b r3 = r2.getLogViewConfig()
            if (r3 == 0) goto L_0x00b7
            java.util.HashMap r3 = r3.g()
            if (r3 == 0) goto L_0x00b7
            java.lang.String r1 = r2.f55253a
            java.lang.Object r3 = r3.put(r0, r1)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x00b7
        L_0x0086:
            androidx.fragment.app.FragmentActivity r3 = r2.getActivity()
            boolean r3 = r3 instanceof com.transsion.member.MemberActivity
            if (r3 == 0) goto L_0x00a3
            hj.b r3 = r2.getLogViewConfig()
            if (r3 == 0) goto L_0x00b7
            java.util.HashMap r3 = r3.g()
            if (r3 == 0) goto L_0x00b7
            java.lang.String r1 = "OTHER"
            java.lang.Object r3 = r3.put(r0, r1)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x00b7
        L_0x00a3:
            hj.b r3 = r2.getLogViewConfig()
            if (r3 == 0) goto L_0x00b7
            java.util.HashMap r3 = r3.g()
            if (r3 == 0) goto L_0x00b7
            java.lang.String r1 = "TAB"
            java.lang.Object r3 = r3.put(r0, r1)
            java.lang.String r3 = (java.lang.String) r3
        L_0x00b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberPremiumFragment.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.p(this);
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                G0();
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        G0();
    }

    public void onLogout() {
        a.C0800a.b(this);
        G0();
    }

    public void onPause() {
        super.onPause();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        super.onResume();
        G0();
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
        if (this.f55264l) {
            this.f55264l = false;
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        if (E0()) {
            Q0(userInfo);
        }
    }

    public void retryLoadData() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.a(iMemberApi, (Function0) null, 1, (Object) null);
        }
    }

    public final void u0() {
        if (w0().isAdded()) {
            w0().dismissAllowingStateLoss();
        } else {
            a.C0299a.g(lg.a.f27369a, "Dialog not is added", false, 2, (Object) null);
        }
    }

    /* renamed from: x0 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onClick(View view) {
    }
}
