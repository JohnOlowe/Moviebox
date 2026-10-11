package com.transsion.usercenter.profile;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.text.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ck.h;
import com.blankj.utilcode.util.a0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.NoTouchToolBar;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.bean.BlockInfo;
import com.transsion.usercenter.profile.bean.CoverUrl;
import com.transsion.usercenter.profile.bean.EntranceInfo;
import com.transsion.usercenter.profile.bean.Group;
import com.transsion.usercenter.profile.bean.ProfileEntranceInfo;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.profile.dialog.BlockDialog;
import com.transsion.usercenter.profile.report.ReportDialog;
import com.transsion.usercenter.profile.see.ProfileSeeActivity;
import com.transsion.usercenter.widget.MyRoomView;
import com.transsion.usercenterapi.ReportType;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.version.update.UpdateManager;
import com.transsion.web.api.WebPageIdentity;
import com.transsion.wrapperad.view.NativeSlideshowView;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import f.j;
import fw.c1;
import fw.m0;
import hj.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import lg.a;
import oh.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 §\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001[B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001fJ\u001b\u0010#\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006J\u001b\u0010,\u001a\u00020\u0007*\u00020+2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b.\u0010\u001fJ\u0019\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u0010\u0006J\u0017\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u000204H\u0002¢\u0006\u0004\b9\u00107J\u000f\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u0006J\u0017\u0010=\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020+2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bD\u0010EJ!\u0010F\u001a\u00020\u00072\u0006\u0010C\u001a\u00020+2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bF\u0010EJ\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\u0006J\u0017\u0010I\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u001dH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0007H\u0016¢\u0006\u0004\bK\u0010\u0006J\u000f\u0010L\u001a\u00020\u0007H\u0016¢\u0006\u0004\bL\u0010\u0006J\u000f\u0010M\u001a\u00020\u0007H\u0016¢\u0006\u0004\bM\u0010\u0006J\u000f\u0010N\u001a\u00020\u0007H\u0016¢\u0006\u0004\bN\u0010\u0006J\u0017\u0010O\u001a\u00020\u00072\u0006\u0010C\u001a\u00020+H\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010\u0006J\u0017\u0010S\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u000fJ\u0017\u0010T\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u000fJ\u000f\u0010U\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010\u0006J\u000f\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u001d¢\u0006\u0004\bZ\u0010JR\u0018\u0010]\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001b\u0010f\u001a\u00020a8BX\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001d\u0010o\u001a\u0004\u0018\u00010k8BX\u0002¢\u0006\f\n\u0004\bl\u0010c\u001a\u0004\bm\u0010nR\u001e\u0010t\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001e\u0010v\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010sR\u0016\u0010y\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010}\u001a\u00020z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010xR \u0010\u0001\u001a\u0004\u0018\u00010k8BX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010c\u001a\u0005\b\u0001\u0010nR\u0019\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R \u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010c\u001a\u0006\b\u0001\u0010\u0001R\u001f\u0010\u0001\u001a\u00020\u00148\u0006XD¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001f\u0010\u0001\u001a\u00020\u00148\u0006XD¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R)\u0010\u0001\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010 \u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R(\u0010¦\u0001\u001a\u00020z8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b¡\u0001\u0010|\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006¨\u0001"}, d2 = {"Lcom/transsion/usercenter/profile/ProfileFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/m0;", "Landroid/view/View$OnClickListener;", "Ldz/a;", "<init>", "()V", "", "g1", "G0", "D0", "O0", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "m1", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "Lcom/transsion/usercenter/profile/bean/ProfileInfo;", "profileInfo", "k1", "(Lcom/transsion/usercenter/profile/bean/ProfileInfo;)V", "", "amount", "Lcom/transsion/usercenter/profile/bean/CoverUrl;", "url1", "url2", "url3", "url4", "h1", "(ILcom/transsion/usercenter/profile/bean/CoverUrl;Lcom/transsion/usercenter/profile/bean/CoverUrl;Lcom/transsion/usercenter/profile/bean/CoverUrl;Lcom/transsion/usercenter/profile/bean/CoverUrl;)V", "", "X0", "()Z", "W0", "", "alpha", "j1", "(Lfw/m0;F)V", "color", "fraction", "z0", "(IF)I", "d1", "refresh", "Landroid/view/View;", "A0", "(Landroid/view/View;F)V", "checkLogin", "Lcom/transsion/usercenter/profile/bean/EntranceInfo;", "entranceInfo", "F0", "(Lcom/transsion/usercenter/profile/bean/EntranceInfo;)V", "C0", "", "moduleName", "e1", "(Ljava/lang/String;)V", "tabName", "f1", "c1", "Landroid/view/LayoutInflater;", "inflater", "I0", "(Landroid/view/LayoutInflater;)Lfw/m0;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "onResume", "hidden", "onHiddenChanged", "(Z)V", "logPause", "onPause", "logResume", "lazyLoadData", "onClick", "(Landroid/view/View;)V", "onDestroy", "user", "onUpdateUserInfo", "onLogin", "onLogout", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isExpand", "B0", "a", "Lcom/transsnet/loginapi/bean/UserInfo;", "mUserInfo", "b", "Lcom/transsion/usercenter/profile/bean/ProfileInfo;", "mProfileInfo", "Lcom/transsion/usercenter/profile/ProfileViewModel;", "c", "Lkotlin/Lazy;", "H0", "()Lcom/transsion/usercenter/profile/ProfileViewModel;", "mProfileViewModel", "Lcom/transsion/usercenter/profile/f;", "d", "Lcom/transsion/usercenter/profile/f;", "mNoticeMessageViewModel", "Lcom/transsnet/loginapi/ILoginApi;", "e", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "f", "Landroidx/activity/result/b;", "loginLaunch", "g", "seeListLaunch", "h", "Z", "isNeedShowLoginActivity", "", "i", "J", "recordRefreshingTime", "j", "isSelf", "k", "getMLoginApi", "mLoginApi", "l", "I", "mTabSelectIndex", "m", "refreshTime", "Landroid/os/Handler;", "n", "getMHandler", "()Landroid/os/Handler;", "mHandler", "o", "getMaxStep", "()I", "maxStep", "p", "getStep", "step", "q", "getDefault", "setDefault", "(I)V", "default", "Lck/h;", "r", "Lck/h;", "mLoadingDialog", "Landroid/view/animation/DecelerateInterpolator;", "s", "Landroid/view/animation/DecelerateInterpolator;", "appbarChildAlphaDecelerateInterpolator", "t", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "resumeTimeStamp", "u", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileFragment extends BaseFragment<m0> implements View.OnClickListener, dz.a {

    /* renamed from: u  reason: collision with root package name */
    public static final a f2123u = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private UserInfo f2124a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public ProfileInfo f2125b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f2126c;

    /* renamed from: d  reason: collision with root package name */
    private f f2127d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f2128e = LazyKt.b(new g());

    /* renamed from: f  reason: collision with root package name */
    private androidx.activity.result.b f2129f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.activity.result.b f2130g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2131h;

    /* renamed from: i  reason: collision with root package name */
    private long f2132i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f2133j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f2134k = LazyKt.b(new r());
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f2135l;

    /* renamed from: m  reason: collision with root package name */
    private int f2136m = 15;

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f2137n = LazyKt.b(new u());

    /* renamed from: o  reason: collision with root package name */
    private final int f2138o = 128;

    /* renamed from: p  reason: collision with root package name */
    private final int f2139p = 2;

    /* renamed from: q  reason: collision with root package name */
    private int f2140q = 1;

    /* renamed from: r  reason: collision with root package name */
    private h f2141r;

    /* renamed from: s  reason: collision with root package name */
    private final DecelerateInterpolator f2142s = new DecelerateInterpolator();

    /* renamed from: t  reason: collision with root package name */
    private long f2143t;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ProfileFragment a(String str, UserInfo userInfo) {
            ProfileFragment profileFragment = new ProfileFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("userInfo", userInfo);
            bundle.putString("userId", str);
            profileFragment.setArguments(bundle);
            return profileFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileFragment f69194a;

        c(ProfileFragment profileFragment) {
            this.f69194a = profileFragment;
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            this.f69194a.f2135l = i11;
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69196a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69196a = function1;
        }

        public final Function a() {
            return this.f69196a;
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
            this.f69196a.invoke(obj);
        }
    }

    public ProfileFragment() {
        ProfileFragment$special$$inlined$viewModels$default$1 profileFragment$special$$inlined$viewModels$default$1 = new ProfileFragment$special$$inlined$viewModels$default$1(this);
        this.f2126c = FragmentViewModelLazyKt.a(this, Reflection.b(ProfileViewModel.class), new ProfileFragment$special$$inlined$viewModels$default$2(profileFragment$special$$inlined$viewModels$default$1), new ProfileFragment$special$$inlined$viewModels$default$3(profileFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void A0(View view, float f11) {
        view.setAlpha(f11);
    }

    private final void C0() {
        if (isAdded()) {
            g gVar = g.f34728a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            if (gVar.a(requireContext)) {
                refresh();
                return;
            }
            h hVar = this.f2141r;
            if (hVar == null) {
                Intrinsics.z("mLoadingDialog");
                hVar = null;
            }
            hVar.dismiss();
            com.tn.lib.widget.toast.core.h.f33286a.k(R$string.no_network);
        }
    }

    private final void D0() {
        boolean z10;
        boolean z11;
        LinearLayoutCompat linearLayoutCompat;
        View view;
        View view2;
        TabLayout tabLayout;
        View view3;
        LinearLayoutCompat linearLayoutCompat2;
        LinearLayoutCompat linearLayoutCompat3;
        LinearLayoutCompat linearLayoutCompat4;
        View view4;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        View view5;
        TabLayout tabLayout2;
        View view6;
        LinearLayoutCompat linearLayoutCompat5;
        LinearLayoutCompat linearLayoutCompat6;
        BlockInfo blockInfo;
        BlockInfo blockInfo2;
        ProfileInfo profileInfo = this.f2125b;
        if (profileInfo == null || (blockInfo2 = profileInfo.getBlockInfo()) == null) {
            z10 = false;
        } else {
            z10 = blockInfo2.getBlock();
        }
        ProfileInfo profileInfo2 = this.f2125b;
        if (profileInfo2 == null || (blockInfo = profileInfo2.getBlockInfo()) == null) {
            z11 = false;
        } else {
            z11 = blockInfo.getBlocked();
        }
        if (W0() || (!z10 && !z11)) {
            m0 m0Var = (m0) getMViewBinding();
            if (!(m0Var == null || (linearLayoutCompat3 = m0Var.B) == null)) {
                linearLayoutCompat3.setVisibility(0);
            }
            m0 m0Var2 = (m0) getMViewBinding();
            if (!(m0Var2 == null || (linearLayoutCompat2 = m0Var2.f73421w) == null)) {
                linearLayoutCompat2.setVisibility(0);
            }
            m0 m0Var3 = (m0) getMViewBinding();
            if (!(m0Var3 == null || (view3 = m0Var3.R) == null)) {
                view3.setVisibility(0);
            }
            m0 m0Var4 = (m0) getMViewBinding();
            if (!(m0Var4 == null || (tabLayout = m0Var4.E) == null)) {
                tabLayout.setVisibility(0);
            }
            m0 m0Var5 = (m0) getMViewBinding();
            if (!(m0Var5 == null || (view2 = m0Var5.f73403e) == null)) {
                view2.setVisibility(0);
            }
            m0 m0Var6 = (m0) getMViewBinding();
            if (!(m0Var6 == null || (view = m0Var6.Y) == null)) {
                view.setVisibility(8);
            }
            m0 m0Var7 = (m0) getMViewBinding();
            if (m0Var7 != null && (linearLayoutCompat = m0Var7.f73419u) != null) {
                linearLayoutCompat.setVisibility(8);
                return;
            }
            return;
        }
        m0 m0Var8 = (m0) getMViewBinding();
        if (!(m0Var8 == null || (linearLayoutCompat6 = m0Var8.B) == null)) {
            linearLayoutCompat6.setVisibility(4);
        }
        m0 m0Var9 = (m0) getMViewBinding();
        if (!(m0Var9 == null || (linearLayoutCompat5 = m0Var9.f73421w) == null)) {
            linearLayoutCompat5.setVisibility(4);
        }
        m0 m0Var10 = (m0) getMViewBinding();
        if (!(m0Var10 == null || (view6 = m0Var10.R) == null)) {
            view6.setVisibility(4);
        }
        m0 m0Var11 = (m0) getMViewBinding();
        if (!(m0Var11 == null || (tabLayout2 = m0Var11.E) == null)) {
            tabLayout2.setVisibility(4);
        }
        m0 m0Var12 = (m0) getMViewBinding();
        if (!(m0Var12 == null || (view5 = m0Var12.f73403e) == null)) {
            view5.setVisibility(4);
        }
        if (z11) {
            m0 m0Var13 = (m0) getMViewBinding();
            if (!(m0Var13 == null || (tnTextView2 = m0Var13.H) == null)) {
                tnTextView2.setTextById(R$string.str_block_been);
            }
        } else {
            m0 m0Var14 = (m0) getMViewBinding();
            if (!(m0Var14 == null || (tnTextView = m0Var14.H) == null)) {
                tnTextView.setTextAction(new t(this));
            }
        }
        m0 m0Var15 = (m0) getMViewBinding();
        if (!(m0Var15 == null || (view4 = m0Var15.Y) == null)) {
            view4.setVisibility(0);
        }
        m0 m0Var16 = (m0) getMViewBinding();
        if (m0Var16 != null && (linearLayoutCompat4 = m0Var16.f73419u) != null) {
            linearLayoutCompat4.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public static final CharSequence E0(ProfileFragment profileFragment) {
        String str;
        UserInfo userInfo;
        String string = profileFragment.getString(R$string.str_block_blocked);
        ProfileInfo profileInfo = profileFragment.f2125b;
        if (profileInfo == null || (userInfo = profileInfo.getUserInfo()) == null) {
            str = null;
        } else {
            str = userInfo.getNickname();
        }
        return string + " " + str;
    }

    private final void F0(EntranceInfo entranceInfo) {
        c1 c1Var;
        String jumpUrl;
        String title;
        m0 m0Var = (m0) getMViewBinding();
        if (m0Var != null && (c1Var = m0Var.f73404f) != null) {
            boolean z10 = false;
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.B();
            }
            if (!W0() || entranceInfo == null || (jumpUrl = entranceInfo.getJumpUrl()) == null || jumpUrl.length() == 0 || (title = entranceInfo.getTitle()) == null || title.length() == 0 || !z10) {
                ConstraintLayout b11 = c1Var.getRoot();
                Intrinsics.g(b11, "getRoot(...)");
                jg.c.g(b11);
                return;
            }
            ConstraintLayout b12 = c1Var.getRoot();
            Intrinsics.g(b12, "getRoot(...)");
            jg.c.k(b12);
            c1Var.f73221d.setText(entranceInfo.getTitle());
            c1Var.f73219b.setText(entranceInfo.getDescription());
        }
    }

    private final void G0() {
        ProfileActivity profileActivity;
        ConstraintLayout constraintLayout;
        NoTouchToolBar noTouchToolBar;
        m0 m0Var = (m0) getMViewBinding();
        if (!(m0Var == null || (noTouchToolBar = m0Var.F) == null)) {
            jg.c.e(noTouchToolBar);
        }
        m0 m0Var2 = (m0) getMViewBinding();
        if (!(m0Var2 == null || (constraintLayout = m0Var2.G) == null)) {
            jg.c.e(constraintLayout);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof ProfileActivity) {
            profileActivity = (ProfileActivity) activity;
        } else {
            profileActivity = null;
        }
        if (profileActivity != null) {
            profileActivity.w0();
        }
    }

    private final ProfileViewModel H0() {
        return (ProfileViewModel) this.f2126c.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit J0(ProfileFragment profileFragment, ProfileInfo profileInfo) {
        if (profileInfo != null) {
            profileFragment.k1(profileInfo);
        }
        h hVar = profileFragment.f2141r;
        if (hVar == null) {
            Intrinsics.z("mLoadingDialog");
            hVar = null;
        }
        hVar.dismiss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K0(ProfileFragment profileFragment, Pair pair) {
        MyRoomView myRoomView;
        int i11;
        List list;
        Unit unit = null;
        ArrayList h11 = CollectionsKt.h(null, null, null);
        profileFragment.getClass();
        if (!(pair == null || (list = (List) pair.getSecond()) == null)) {
            int i12 = 0;
            for (Object next : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                DownloadBean downloadBean = (DownloadBean) next;
                h11.set(i12, new MyRoomView.b(downloadBean.getCover(), downloadBean.getType()));
                i12 = i13;
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            m0 m0Var = (m0) profileFragment.getMViewBinding();
            if (!(m0Var == null || (myRoomView = m0Var.f73423y) == null)) {
                if (pair != null) {
                    i11 = ((Number) pair.getFirst()).intValue();
                } else {
                    i11 = 0;
                }
                myRoomView.showDownloadsData(2, Integer.valueOf(i11), (MyRoomView.b) h11.get(0), (MyRoomView.b) h11.get(1), (MyRoomView.b) h11.get(2), new n(profileFragment));
                unit = Unit.f74408a;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L0(ProfileFragment profileFragment) {
        profileFragment.e1("downloads");
        Navigator.x(TheRouter.c("/download/panel_activity"), profileFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M0(ProfileFragment profileFragment, ProfileEntranceInfo profileEntranceInfo) {
        EntranceInfo entranceInfo;
        if (profileEntranceInfo != null) {
            entranceInfo = profileEntranceInfo.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        profileFragment.F0(entranceInfo);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N0(ProfileFragment profileFragment, Integer num) {
        View view;
        View view2;
        int i11;
        m0 m0Var = (m0) profileFragment.getMViewBinding();
        int i12 = 8;
        if (!(m0Var == null || (view2 = m0Var.W) == null)) {
            if (num.intValue() > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view2.setVisibility(i11);
        }
        m0 m0Var2 = (m0) profileFragment.getMViewBinding();
        if (!(m0Var2 == null || (view = m0Var2.f73398X) == null)) {
            if (num.intValue() > 0) {
                i12 = 0;
            }
            view.setVisibility(i12);
        }
        return Unit.f74408a;
    }

    private final void O0() {
        m0 m0Var = (m0) getMViewBinding();
        if (m0Var != null) {
            TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(m0Var.E, m0Var.S, new m(this));
            m0Var.E.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b());
            tabLayoutMediator.attach();
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(ProfileFragment profileFragment, TabLayout.Tab tab, int i11) {
        Intrinsics.h(tab, "tab");
        Context requireContext = profileFragment.requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        TnTextView tnTextView = new TnTextView(requireContext);
        Integer[] numArr = {Integer.valueOf(R$string.profile_post), Integer.valueOf(R$string.profile_like)};
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{16842913}, new int[0]}, new int[]{androidx.core.content.b.getColor(profileFragment.requireContext(), R$color.text_01), androidx.core.content.b.getColor(profileFragment.requireContext(), R$color.text_02)});
        tnTextView.setTextById(numArr[i11].intValue());
        tnTextView.setGravity(17);
        tnTextView.setTextSize(16.0f);
        tnTextView.setTextColor(colorStateList);
        tab.setCustomView((View) tnTextView);
        tab.view.setOnClickListener(new s(tab, profileFragment));
    }

    /* access modifiers changed from: private */
    public static final void Q0(TabLayout.Tab tab, ProfileFragment profileFragment, View view) {
        ViewPager2 viewPager2;
        tab.select();
        m0 m0Var = (m0) profileFragment.getMViewBinding();
        if (m0Var == null || (viewPager2 = m0Var.S) == null || viewPager2.getCurrentItem() != 0) {
            profileFragment.f1("like");
        } else {
            profileFragment.f1("post");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(m0 m0Var, ProfileFragment profileFragment, UpdateResultEvent updateResultEvent) {
        int i11;
        int i12;
        int i13;
        int i14;
        Intrinsics.h(updateResultEvent, "it");
        if (updateResultEvent.getHasUpdate()) {
            View view = m0Var.D;
            int i15 = 8;
            if (profileFragment.f2133j) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            View view2 = m0Var.C;
            if (profileFragment.f2133j) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            view2.setVisibility(i12);
            AppCompatImageView appCompatImageView = m0Var.f73417s;
            if (profileFragment.f2133j) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            appCompatImageView.setVisibility(i13);
            AppCompatImageView appCompatImageView2 = m0Var.f73418t;
            if (profileFragment.f2133j) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            appCompatImageView2.setVisibility(i14);
            View view3 = m0Var.O;
            if (profileFragment.f2133j) {
                i15 = 0;
            }
            view3.setVisibility(i15);
        } else {
            View view4 = m0Var.D;
            Intrinsics.g(view4, "settingRedTips");
            jg.c.g(view4);
            View view5 = m0Var.C;
            Intrinsics.g(view5, "settingBlankRedTips");
            jg.c.g(view5);
            AppCompatImageView appCompatImageView3 = m0Var.f73417s;
            Intrinsics.g(appCompatImageView3, "ivUpdate");
            jg.c.g(appCompatImageView3);
            AppCompatImageView appCompatImageView4 = m0Var.P;
            Intrinsics.g(appCompatImageView4, "updateRedTips");
            jg.c.g(appCompatImageView4);
            AppCompatImageView appCompatImageView5 = m0Var.f73418t;
            Intrinsics.g(appCompatImageView5, "ivUpdateBlank");
            jg.c.g(appCompatImageView5);
            View view6 = m0Var.O;
            Intrinsics.g(view6, "updateBlankRedTips");
            jg.c.g(view6);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void S0(ProfileFragment profileFragment, m0 m0Var, AppBarLayout appBarLayout, int i11) {
        int i12;
        if (appBarLayout != null) {
            i12 = appBarLayout.getTotalScrollRange();
        } else {
            i12 = i11;
        }
        profileFragment.j1(m0Var, Math.abs(((float) i11) * 1.0f) / ((float) i12));
    }

    /* access modifiers changed from: private */
    public static final void T0(ProfileFragment profileFragment, float f11, boolean z10) {
        if (z10 && f11 > 0.0f && f11 < 0.1f) {
            h hVar = profileFragment.f2141r;
            if (hVar == null) {
                Intrinsics.z("mLoadingDialog");
                hVar = null;
            }
            if (!hVar.isShowing() && System.currentTimeMillis() - profileFragment.f2132i > 500) {
                profileFragment.f2132i = System.currentTimeMillis();
                profileFragment.C0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            a.C0299a.f(lg.a.f27369a, "loginStatus", "登录成功", false, 4, (Object) null);
        } else {
            a.C0299a.f(lg.a.f27369a, "loginStatus", "登录失败或者取消", false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void V0(ProfileFragment profileFragment, ActivityResult activityResult) {
        Intent data;
        ProfileInfo profileInfo;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1 && (data = activityResult.getData()) != null && (profileInfo = profileFragment.f2125b) != null) {
            profileInfo.getMySubject().setWantToSeeCount(data.getIntExtra("want2SeeCount", profileInfo.getMySubject().getWantToSeeCount()));
        }
    }

    private final boolean W0() {
        return this.f2133j;
    }

    private final boolean X0() {
        UserInfo i11;
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null && (i11 = mLoginApi.i()) != null && i11.getUserType() == 0 && W0()) {
            return true;
        }
        ProfileInfo profileInfo = this.f2125b;
        if (profileInfo == null || !profileInfo.isVisitor()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void Y0(m0 m0Var) {
        m0Var.S.setCurrentItem(1);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi Z0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Handler a1() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final Unit b1(ProfileFragment profileFragment) {
        EntranceInfo entranceInfo;
        ProfileEntranceInfo profileEntranceInfo = (ProfileEntranceInfo) profileFragment.H0().l().f();
        if (!(profileEntranceInfo == null || (entranceInfo = profileEntranceInfo.getEntranceInfo()) == null)) {
            String jumpUrl = entranceInfo.getJumpUrl();
            int jumpType = entranceInfo.getJumpType();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("jumpUrl :");
            sb2.append(jumpUrl);
            sb2.append(", jumpType:");
            sb2.append(jumpType);
            if (jumpUrl == null || jumpUrl.length() == 0) {
                return Unit.f74408a;
            }
            if (entranceInfo.getJumpType() == 2) {
                Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", jumpUrl), profileFragment.requireContext(), (bg.c) null, 2, (Object) null);
            } else {
                zj.b bVar = zj.b.f64392a;
                Context requireContext = profileFragment.requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                zj.b.d(bVar, requireContext, jumpUrl, (zj.c) null, 4, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    private final void c1() {
        Navigator.x(TheRouter.c("/profile/qr_code"), requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final boolean checkLogin() {
        ILoginApi loginApi = getLoginApi();
        if (loginApi == null || loginApi.a()) {
            return true;
        }
        androidx.activity.result.b bVar = this.f2129f;
        if (bVar == null) {
            this.f2131h = true;
        }
        if (bVar == null) {
            return false;
        }
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        bVar.a(loginApi.o(requireContext));
        return false;
    }

    /* access modifiers changed from: private */
    public final void d1() {
        String str;
        if (!isHidden()) {
            ProfileViewModel H0 = H0();
            UserInfo userInfo = this.f2124a;
            if (userInfo != null) {
                str = userInfo.getUserId();
            } else {
                str = null;
            }
            H0.k(str);
            if (this.f2133j) {
                H0().j();
                H0().i();
            }
        }
    }

    private final void e1(String str) {
        String str2;
        String str3;
        String f11;
        HashMap hashMap = new HashMap();
        UserInfo userInfo = this.f2124a;
        String str4 = "";
        if (userInfo == null || (str2 = userInfo.getUserId()) == null) {
            str2 = str4;
        }
        hashMap.put("user_id", str2);
        if (this.f2133j) {
            str3 = "me";
        } else {
            str3 = "others";
        }
        hashMap.put("user_status", str3);
        hashMap.put("module_name", str);
        i iVar = i.f61672a;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (f11 = logViewConfig.f()) == null)) {
            str4 = f11;
        }
        iVar.p(str4, hashMap);
    }

    private final void f1(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put("page_tab_name", str);
        i iVar = i.f61672a;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig == null || (str2 = logViewConfig.f()) == null) {
            str2 = "";
        }
        iVar.p(str2, hashMap);
    }

    private final void g1() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        MyRoomView myRoomView;
        MyRoomView myRoomView2;
        View view;
        View view2;
        LinearLayoutCompat linearLayoutCompat;
        LinearLayoutCompat linearLayoutCompat2;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ShapeableImageView shapeableImageView;
        TnTextView tnTextView3;
        TnTextView tnTextView4;
        AppCompatTextView appCompatTextView3;
        ShapeableImageView shapeableImageView2;
        m0 m0Var = (m0) getMViewBinding();
        ViewGroup.LayoutParams layoutParams6 = null;
        if (m0Var == null || (shapeableImageView2 = m0Var.f73405g) == null) {
            layoutParams = null;
        } else {
            layoutParams = shapeableImageView2.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        m0 m0Var2 = (m0) getMViewBinding();
        if (m0Var2 == null || (appCompatTextView3 = m0Var2.N) == null) {
            layoutParams2 = null;
        } else {
            layoutParams2 = appCompatTextView3.getLayoutParams();
        }
        Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        m0 m0Var3 = (m0) getMViewBinding();
        if (m0Var3 == null || (tnTextView4 = m0Var3.J) == null) {
            layoutParams3 = null;
        } else {
            layoutParams3 = tnTextView4.getLayoutParams();
        }
        Intrinsics.f(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
        m0 m0Var4 = (m0) getMViewBinding();
        if (m0Var4 == null || (tnTextView3 = m0Var4.M) == null) {
            layoutParams4 = null;
        } else {
            layoutParams4 = tnTextView3.getLayoutParams();
        }
        Intrinsics.f(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
        bVar.f9232v = 0;
        bVar.setMarginStart(0);
        bVar.topMargin = dk.a.b(32);
        m0 m0Var5 = (m0) getMViewBinding();
        if (!(m0Var5 == null || (shapeableImageView = m0Var5.f73405g) == null)) {
            shapeableImageView.setLayoutParams(bVar);
        }
        bVar2.topMargin = dk.a.b(8);
        bVar2.setMarginStart(0);
        bVar2.setMarginEnd(0);
        bVar2.width = -2;
        bVar2.f9206i = -1;
        bVar2.f9210k = -1;
        bVar2.f9226s = -1;
        bVar2.f9232v = -1;
        bVar2.O = -1;
        bVar2.N = 2;
        int i11 = R$id.iv_avatar;
        bVar2.f9208j = i11;
        bVar2.f9228t = i11;
        bVar2.f9230u = R$id.tv_gender;
        m0 m0Var6 = (m0) getMViewBinding();
        if (!(m0Var6 == null || (appCompatTextView2 = m0Var6.N) == null)) {
            appCompatTextView2.setLayoutParams(bVar2);
        }
        m0 m0Var7 = (m0) getMViewBinding();
        if (!(m0Var7 == null || (appCompatTextView = m0Var7.N) == null)) {
            appCompatTextView.setMaxWidth(dk.a.b(200));
        }
        bVar3.topMargin = 0;
        bVar3.setMarginStart(dk.a.b(4));
        bVar3.f9228t = -1;
        bVar3.f9208j = -1;
        int i12 = R$id.tv_user_name;
        bVar3.f9226s = i12;
        bVar3.f9206i = i12;
        bVar3.f9232v = R$id.iv_avatar;
        bVar3.f9212l = i12;
        m0 m0Var8 = (m0) getMViewBinding();
        if (!(m0Var8 == null || (tnTextView2 = m0Var8.J) == null)) {
            tnTextView2.setLayoutParams(bVar3);
        }
        bVar4.setMarginStart(0);
        bVar4.f9226s = -1;
        bVar4.f9212l = -1;
        int i13 = R$id.iv_avatar;
        bVar4.f9228t = i13;
        bVar4.f9232v = i13;
        bVar4.f9208j = R$id.tv_user_name;
        m0 m0Var9 = (m0) getMViewBinding();
        if (!(m0Var9 == null || (tnTextView = m0Var9.M) == null)) {
            tnTextView.setLayoutParams(bVar4);
        }
        m0 m0Var10 = (m0) getMViewBinding();
        if (m0Var10 == null || (linearLayoutCompat2 = m0Var10.f73421w) == null) {
            layoutParams5 = null;
        } else {
            layoutParams5 = linearLayoutCompat2.getLayoutParams();
        }
        Intrinsics.f(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar5 = (ConstraintLayout.b) layoutParams5;
        bVar5.f9236x = dk.a.b(71);
        m0 m0Var11 = (m0) getMViewBinding();
        if (!(m0Var11 == null || (linearLayoutCompat = m0Var11.f73421w) == null)) {
            linearLayoutCompat.setLayoutParams(bVar5);
        }
        m0 m0Var12 = (m0) getMViewBinding();
        if (!(m0Var12 == null || (view2 = m0Var12.Q) == null)) {
            layoutParams6 = view2.getLayoutParams();
        }
        Intrinsics.f(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar6 = (ConstraintLayout.b) layoutParams6;
        bVar6.f9236x = dk.a.b(71);
        m0 m0Var13 = (m0) getMViewBinding();
        if (!(m0Var13 == null || (view = m0Var13.Q) == null)) {
            view.setLayoutParams(bVar6);
        }
        m0 m0Var14 = (m0) getMViewBinding();
        if (!(m0Var14 == null || (myRoomView2 = m0Var14.f73422x) == null)) {
            myRoomView2.resetUserUi();
        }
        m0 m0Var15 = (m0) getMViewBinding();
        if (m0Var15 != null && (myRoomView = m0Var15.f73424z) != null) {
            myRoomView.resetUserUi();
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f2128e.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.f2137n.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f2134k.getValue();
    }

    private final void h1(int i11, CoverUrl coverUrl, CoverUrl coverUrl2, CoverUrl coverUrl3, CoverUrl coverUrl4) {
        MyRoomView myRoomView;
        m0 m0Var = (m0) getMViewBinding();
        if (m0Var != null && (myRoomView = m0Var.f73424z) != null) {
            myRoomView.showCollectionData(3, W0(), Integer.valueOf(i11), coverUrl, coverUrl2, coverUrl3, coverUrl4, new q(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(ProfileFragment profileFragment) {
        ProfileInfo profileInfo = profileFragment.f2125b;
        if (profileInfo != null) {
            profileFragment.e1("want_to_see");
            Intent intent = new Intent(profileFragment.requireContext(), ProfileSeeActivity.class);
            intent.putExtra("userId", profileInfo.getUserInfo().getUserId());
            androidx.activity.result.b bVar = profileFragment.f2130g;
            if (bVar != null) {
                bVar.a(intent);
            }
        }
        return Unit.f74408a;
    }

    private final void j1(m0 m0Var, float f11) {
        float f12;
        boolean z10;
        View view;
        View view2;
        View view3;
        if (isAdded()) {
            if (f11 < 0.2f) {
                f12 = 0.0f;
            } else if (f11 < 0.4f) {
                f12 = this.f2142s.getInterpolation((f11 - 0.2f) * 5.0f);
            } else {
                f12 = 1.0f;
            }
            boolean z11 = false;
            if (f12 == 1.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            B0(z10);
            if (W0()) {
                AppCompatImageView appCompatImageView = m0Var.f73414p;
                Intrinsics.g(appCompatImageView, "ivSetting");
                float f13 = ((float) 1) - f12;
                A0(appCompatImageView, f13);
                AppCompatImageView appCompatImageView2 = m0Var.f73415q;
                Intrinsics.g(appCompatImageView2, "ivSettingBlank");
                A0(appCompatImageView2, f12);
                if (UpdateManager.f69625f.a().g()) {
                    View view4 = m0Var.D;
                    Intrinsics.g(view4, "settingRedTips");
                    A0(view4, f13);
                    View view5 = m0Var.C;
                    Intrinsics.g(view5, "settingBlankRedTips");
                    A0(view5, f12);
                    AppCompatImageView appCompatImageView3 = m0Var.f73417s;
                    Intrinsics.g(appCompatImageView3, "ivUpdate");
                    A0(appCompatImageView3, f13);
                    AppCompatImageView appCompatImageView4 = m0Var.P;
                    Intrinsics.g(appCompatImageView4, "updateRedTips");
                    A0(appCompatImageView4, f13);
                    AppCompatImageView appCompatImageView5 = m0Var.f73418t;
                    Intrinsics.g(appCompatImageView5, "ivUpdateBlank");
                    A0(appCompatImageView5, f12);
                    View view6 = m0Var.O;
                    Intrinsics.g(view6, "updateBlankRedTips");
                    A0(view6, f12);
                }
                AppCompatImageView appCompatImageView6 = m0Var.f73410l;
                Intrinsics.g(appCompatImageView6, "ivNotice");
                A0(appCompatImageView6, f13);
                View view7 = m0Var.W;
                Intrinsics.g(view7, "viewRed");
                A0(view7, f13);
                AppCompatImageView appCompatImageView7 = m0Var.f73412n;
                Intrinsics.g(appCompatImageView7, "ivQrCode");
                A0(appCompatImageView7, f13);
                AppCompatImageView appCompatImageView8 = m0Var.f73411m;
                Intrinsics.g(appCompatImageView8, "ivNoticeBlank");
                A0(appCompatImageView8, f12);
                View view8 = m0Var.f73398X;
                Intrinsics.g(view8, "viewRedBlank");
                A0(view8, f12);
                AppCompatImageView appCompatImageView9 = m0Var.f73413o;
                Intrinsics.g(appCompatImageView9, "ivQrCodeBlank");
                A0(appCompatImageView9, f12);
                m0 m0Var2 = (m0) getMViewBinding();
                if (!(m0Var2 == null || (view = m0Var2.W) == null || view.getVisibility() != 0)) {
                    m0 m0Var3 = (m0) getMViewBinding();
                    if (!(m0Var3 == null || (view3 = m0Var3.W) == null)) {
                        A0(view3, f13);
                    }
                    m0 m0Var4 = (m0) getMViewBinding();
                    if (!(m0Var4 == null || (view2 = m0Var4.f73398X) == null)) {
                        A0(view2, f12);
                    }
                }
                AppCompatImageView appCompatImageView10 = m0Var.f73408j;
                Intrinsics.g(appCompatImageView10, "ivMore");
                jg.c.g(appCompatImageView10);
                AppCompatImageView appCompatImageView11 = m0Var.f73409k;
                Intrinsics.g(appCompatImageView11, "ivMoreBlank");
                jg.c.g(appCompatImageView11);
            } else {
                AppCompatImageView appCompatImageView12 = m0Var.f73408j;
                Intrinsics.g(appCompatImageView12, "ivMore");
                A0(appCompatImageView12, ((float) 1) - f12);
                AppCompatImageView appCompatImageView13 = m0Var.f73409k;
                Intrinsics.g(appCompatImageView13, "ivMoreBlank");
                A0(appCompatImageView13, f12);
                ConstraintLayout b11 = m0Var.f73404f.getRoot();
                Intrinsics.g(b11, "getRoot(...)");
                jg.c.g(b11);
            }
            if (getActivity() instanceof ProfileActivity) {
                AppCompatImageView appCompatImageView14 = m0Var.f73406h;
                Intrinsics.g(appCompatImageView14, "ivBack");
                jg.c.k(appCompatImageView14);
                TnTextView tnTextView = m0Var.f73407i;
                Intrinsics.g(tnTextView, "ivBackBlack");
                jg.c.k(tnTextView);
                AppCompatImageView appCompatImageView15 = m0Var.f73406h;
                Intrinsics.g(appCompatImageView15, "ivBack");
                A0(appCompatImageView15, ((float) 1) - f12);
                TnTextView tnTextView2 = m0Var.f73407i;
                Intrinsics.g(tnTextView2, "ivBackBlack");
                A0(tnTextView2, f12);
            } else {
                m0Var.f73406h.setVisibility(8);
                m0Var.f73407i.setVisibility(8);
            }
            NoTouchToolBar noTouchToolBar = m0Var.F;
            if (f12 == 0.0f) {
                z11 = true;
            }
            noTouchToolBar.setIntercept(!z11);
            ShapeableImageView shapeableImageView = m0Var.f73416r;
            Intrinsics.g(shapeableImageView, "ivTitleAvatar");
            A0(shapeableImageView, f12);
            TnTextView tnTextView3 = m0Var.L;
            Intrinsics.g(tnTextView3, "tvTitleUserName");
            A0(tnTextView3, f12);
            m0Var.F.setBackgroundColor(z0(androidx.core.content.b.getColor(requireContext(), R$color.bg_01), f12));
        }
    }

    private final void k1(ProfileInfo profileInfo) {
        f fVar;
        MyRoomView myRoomView;
        Integer num;
        ProfileInfo profileInfo2 = profileInfo;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        this.f2125b = profileInfo2;
        m1(profileInfo.getUserInfo());
        m0 m0Var = (m0) getMViewBinding();
        if (!(m0Var == null || (myRoomView = m0Var.f73422x) == null)) {
            boolean W0 = W0();
            Group myGroup = profileInfo.getMyGroup();
            if (myGroup != null) {
                num = myGroup.getCount();
            } else {
                num = null;
            }
            myRoomView.showMyRoomData(1, W0, num, profileInfo2.getMyGroupIconByIndex(0), profileInfo2.getMyGroupIconByIndex(1), profileInfo2.getMyGroupIconByIndex(2), profileInfo2.getMyGroupIconByIndex(3), new l(this));
        }
        ArrayList h11 = CollectionsKt.h(null, null, null, null);
        List<CoverUrl> wantSubjects = profileInfo.getMySubject().getWantSubjects();
        if (wantSubjects != null) {
            int i11 = 0;
            for (Object next : wantSubjects) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                CoverUrl coverUrl = (CoverUrl) next;
                try {
                    Result.Companion companion = Result.Companion;
                    h11.set(i11, coverUrl);
                    Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m1constructorimpl(ResultKt.a(th2));
                }
                i11 = i12;
            }
        }
        h1(profileInfo.getMySubject().getWantToSeeCount(), (CoverUrl) h11.get(0), (CoverUrl) h11.get(1), (CoverUrl) h11.get(2), (CoverUrl) h11.get(3));
        if (W0() && (fVar = this.f2127d) != null) {
            fVar.d();
        }
        D0();
    }

    /* access modifiers changed from: private */
    public static final Unit l1(ProfileFragment profileFragment, int i11) {
        String str;
        if (i11 == 4) {
            profileFragment.e1("myrooms");
            if (profileFragment.W0()) {
                Navigator.x(TheRouter.c("/room/list"), profileFragment.requireContext(), (bg.c) null, 2, (Object) null);
            } else {
                Navigator c11 = TheRouter.c("/room/others_list");
                UserInfo userInfo = profileFragment.f2124a;
                if (userInfo != null) {
                    str = userInfo.getUserId();
                } else {
                    str = null;
                }
                Navigator.x(c11.K("user_id", str), profileFragment.requireContext(), (bg.c) null, 2, (Object) null);
            }
        } else if (i11 == 5 && profileFragment.W0()) {
            profileFragment.e1("addroom");
            Navigator.x(TheRouter.c("/room/home"), profileFragment.requireContext(), (bg.c) null, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void m1(UserInfo userInfo) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f11;
        TnTextView tnTextView;
        float f12;
        HashMap g11;
        String str;
        if (userInfo != null) {
            hj.b logViewConfig = getLogViewConfig();
            String str2 = "";
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String userId = userInfo.getUserId();
                if (userId == null) {
                    userId = str2;
                }
                g11.put("user_id", userId);
                if (this.f2133j) {
                    str = "me";
                } else {
                    str = "others";
                }
                g11.put("user_status", str);
            }
            m0 m0Var = (m0) getMViewBinding();
            if (m0Var != null) {
                m0Var.f73401c.setForeground(androidx.core.content.b.getDrawable(requireContext(), R$color.cl31_30_p));
                ViewGroup.LayoutParams layoutParams = m0Var.f73401c.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                ViewGroup.LayoutParams layoutParams3 = m0Var.Q.getLayoutParams();
                Intrinsics.f(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams3;
                int i19 = 8;
                if (X0()) {
                    m0Var.K.setVisibility(0);
                    m0Var.J.setVisibility(8);
                    m0Var.I.setVisibility(8);
                    f.a aVar = f.f61182a;
                    Context context = m0Var.f73405g.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    String avatar = userInfo.getAvatar();
                    if (avatar == null) {
                        avatar = str2;
                    }
                    f.b i20 = m11.g(avatar).i(R$mipmap.profile_visitor_avatar);
                    ShapeableImageView shapeableImageView = m0Var.f73405g;
                    Intrinsics.g(shapeableImageView, "ivAvatar");
                    i20.d(shapeableImageView);
                    Context context2 = m0Var.f73416r.getContext();
                    Intrinsics.g(context2, "getContext(...)");
                    f.b m12 = aVar.m(context2);
                    String avatar2 = userInfo.getAvatar();
                    if (avatar2 != null) {
                        str2 = avatar2;
                    }
                    f.b i21 = m12.g(str2).i(R$mipmap.profile_visitor_avatar);
                    ShapeableImageView shapeableImageView2 = m0Var.f73416r;
                    Intrinsics.g(shapeableImageView2, "ivTitleAvatar");
                    i21.d(shapeableImageView2);
                    if (W0()) {
                        f12 = 176.0f;
                    } else {
                        f12 = 185.0f;
                    }
                    layoutParams2.height = a0.a(f12) + com.blankj.utilcode.util.d.c();
                    bVar.height = a0.a(106.0f) + com.blankj.utilcode.util.d.c();
                    bVar.f9208j = m0Var.K.getId();
                } else {
                    m0Var.K.setVisibility(8);
                    TnTextView tnTextView2 = m0Var.I;
                    if (W0()) {
                        i17 = 0;
                    } else {
                        i17 = 8;
                    }
                    tnTextView2.setVisibility(i17);
                    f.a aVar2 = f.f61182a;
                    Context context3 = m0Var.f73405g.getContext();
                    Intrinsics.g(context3, "getContext(...)");
                    f.b i22 = aVar2.m(context3).g(userInfo.getAvatar()).i(com.tn.lib.widget.R$mipmap.profile_default_avatar);
                    ShapeableImageView shapeableImageView3 = m0Var.f73405g;
                    Intrinsics.g(shapeableImageView3, "ivAvatar");
                    i22.d(shapeableImageView3);
                    Context context4 = m0Var.f73416r.getContext();
                    Intrinsics.g(context4, "getContext(...)");
                    f.b i23 = aVar2.m(context4).g(userInfo.getAvatar()).i(com.tn.lib.widget.R$mipmap.profile_default_avatar);
                    ShapeableImageView shapeableImageView4 = m0Var.f73416r;
                    Intrinsics.g(shapeableImageView4, "ivTitleAvatar");
                    i23.d(shapeableImageView4);
                    if (userInfo.getGender() == 0) {
                        i18 = 0;
                    } else if (userInfo.getGender() == 1) {
                        i18 = R$mipmap.profile_man;
                    } else {
                        i18 = R$mipmap.profile_female;
                    }
                    m0Var.J.setCompoundDrawablesWithIntrinsicBounds(i18, 0, 0, 0);
                    if (userInfo.getAge() <= 0) {
                        m0Var.J.setTextWithString(str2);
                    } else if (userInfo.getGender() == 0) {
                        m0Var.J.setTextAction(new o(this, userInfo));
                    } else {
                        m0Var.J.setTextWithString(String.valueOf(userInfo.getAge()));
                    }
                    if (userInfo.getGender() != 0 || userInfo.getAge() > 0) {
                        if (m0Var.J.getVisibility() != 0) {
                            m0Var.J.setVisibility(0);
                            ViewGroup.LayoutParams layoutParams4 = m0Var.I.getLayoutParams();
                            Intrinsics.f(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams4;
                            bVar2.setMarginStart(a0.a(8.0f));
                            m0Var.I.setLayoutParams(bVar2);
                        }
                    } else if (m0Var.J.getVisibility() != 8) {
                        m0Var.J.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams5 = m0Var.I.getLayoutParams();
                        Intrinsics.f(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams5;
                        bVar3.setMarginStart(a0.a(16.0f));
                        m0Var.I.setLayoutParams(bVar3);
                    }
                    if (W0()) {
                        f11 = 156.0f;
                    } else {
                        f11 = 175.0f;
                    }
                    layoutParams2.height = a0.a(f11) + com.blankj.utilcode.util.d.c();
                    if (m0Var.J.getVisibility() == 0) {
                        tnTextView = m0Var.J;
                    } else {
                        tnTextView = m0Var.I;
                    }
                    bVar.f9208j = tnTextView.getId();
                }
                m0Var.f73401c.setLayoutParams(layoutParams2);
                m0Var.Q.setLayoutParams(bVar);
                m0Var.L.setText(userInfo.getNickname());
                m0Var.N.setText(androidx.core.text.a.c().m(userInfo.getNickname(), u.f9769a));
                m0Var.M.setTextAction(new p(this, userInfo));
                AppCompatImageView appCompatImageView = m0Var.f73414p;
                if (W0()) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                appCompatImageView.setVisibility(i11);
                if (UpdateManager.f69625f.a().g()) {
                    View view = m0Var.D;
                    if (W0()) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    view.setVisibility(i12);
                    View view2 = m0Var.C;
                    if (W0()) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    view2.setVisibility(i13);
                    AppCompatImageView appCompatImageView2 = m0Var.f73417s;
                    if (W0()) {
                        i14 = 0;
                    } else {
                        i14 = 8;
                    }
                    appCompatImageView2.setVisibility(i14);
                    AppCompatImageView appCompatImageView3 = m0Var.P;
                    if (W0()) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    appCompatImageView3.setVisibility(i15);
                    AppCompatImageView appCompatImageView4 = m0Var.f73418t;
                    if (W0()) {
                        i16 = 0;
                    } else {
                        i16 = 8;
                    }
                    appCompatImageView4.setVisibility(i16);
                    View view3 = m0Var.O;
                    if (W0()) {
                        i19 = 0;
                    }
                    view3.setVisibility(i19);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final CharSequence n1(ProfileFragment profileFragment, UserInfo userInfo) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String string = profileFragment.getString(R$string.years_old);
        Intrinsics.g(string, "getString(...)");
        String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(userInfo.getAge())}, 1));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    /* access modifiers changed from: private */
    public static final CharSequence o1(ProfileFragment profileFragment, UserInfo userInfo) {
        return profileFragment.getString(R$string.profile_one_room_id, userInfo.getUsername());
    }

    private final void refresh() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        RecyclerView.Adapter adapter;
        d1();
        m0 m0Var = (m0) getMViewBinding();
        if (!(m0Var == null || (viewPager22 = m0Var.S) == null || (adapter = viewPager22.getAdapter()) == null || !(adapter instanceof com.transsion.usercenter.profile.adapter.b))) {
            ((com.transsion.usercenter.profile.adapter.b) adapter).h(this.f2135l);
        }
        m0 m0Var2 = (m0) getMViewBinding();
        if (m0Var2 != null && (viewPager2 = m0Var2.S) != null) {
            viewPager2.setCurrentItem(this.f2135l);
        }
    }

    private final int z0(int i11, float f11) {
        return Color.argb((int) (((float) Color.alpha(i11)) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    public final void B0(boolean z10) {
        ImmersionBar with = ImmersionBar.with((Fragment) this);
        boolean z11 = false;
        if (z10 && !x.f50116a.a()) {
            z11 = true;
        }
        with.statusBarDarkFont(z11).init();
    }

    /* renamed from: I0 */
    public m0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        m0 c11 = m0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initData(View view, Bundle bundle) {
        b0 h11;
        ILoginApi mLoginApi;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        if (W0() && (mLoginApi = getMLoginApi()) != null) {
            mLoginApi.g(this);
        }
        ProfileViewModel H0 = H0();
        H0.p().j(getViewLifecycleOwner(), new e(new v(this)));
        H0.m().j(getViewLifecycleOwner(), new e(new w(this)));
        H0.l().j(getViewLifecycleOwner(), new e(new x(this)));
        m1(this.f2124a);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            f fVar = (f) new v0((y0) activity).a(f.class);
            this.f2127d = fVar;
            if (!(fVar == null || (h11 = fVar.h()) == null)) {
                h11.j(getViewLifecycleOwner(), new e(new y(this)));
            }
        }
        if (W0()) {
            H0().j();
        }
    }

    public void initView(View view, Bundle bundle) {
        MyRoomView myRoomView;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        AppCompatImageView appCompatImageView5;
        AppCompatImageView appCompatImageView6;
        MyRoomView myRoomView2;
        View view2;
        View view3;
        MyRoomView myRoomView3;
        View view4;
        MyRoomView myRoomView4;
        MyRoomView myRoomView5;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        G0();
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        this.f2141r = new h(requireContext);
        this.f2129f = registerForActivityResult(new j(), new b0());
        this.f2130g = registerForActivityResult(new j(), new h(this));
        m0 m0Var = (m0) getMViewBinding();
        if (m0Var != null) {
            m0Var.f73400b.addOnOffsetChangedListener((AppBarLayout.g) new i(this, m0Var));
            j1(m0Var, 0.0f);
            AppCompatImageView appCompatImageView7 = m0Var.f73414p;
            if (this.f2133j) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            appCompatImageView7.setVisibility(i11);
            if (UpdateManager.f69625f.a().g()) {
                View view5 = m0Var.D;
                if (this.f2133j) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                view5.setVisibility(i12);
                AppCompatImageView appCompatImageView8 = m0Var.f73417s;
                if (this.f2133j) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                appCompatImageView8.setVisibility(i13);
                AppCompatImageView appCompatImageView9 = m0Var.P;
                if (this.f2133j) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
                appCompatImageView9.setVisibility(i14);
                AppCompatImageView appCompatImageView10 = m0Var.f73418t;
                if (this.f2133j) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                appCompatImageView10.setVisibility(i15);
                View view6 = m0Var.O;
                if (this.f2133j) {
                    i16 = 0;
                } else {
                    i16 = 8;
                }
                view6.setVisibility(i16);
            }
            ViewGroup.LayoutParams layoutParams = m0Var.f73400b.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.c f11 = ((CoordinatorLayout.f) layoutParams).f();
            if (f11 instanceof FixAppBarLayoutBehavior) {
                ((FixAppBarLayoutBehavior) f11).S0(new j(this));
            }
            k kVar = new k(m0Var, this);
            String name = UpdateResultEvent.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, kotlinx.coroutines.y0.c().d(), false, kVar);
            m0Var.f73414p.setOnClickListener(this);
            m0Var.f73415q.setOnClickListener(this);
            m0Var.f73417s.setOnClickListener(this);
            m0Var.f73418t.setOnClickListener(this);
            m0Var.f73408j.setOnClickListener(this);
            m0Var.f73409k.setOnClickListener(this);
            m0Var.f73410l.setOnClickListener(this);
            m0Var.f73411m.setOnClickListener(this);
            m0Var.K.setOnClickListener(this);
            m0Var.I.setOnClickListener(this);
            m0Var.f73405g.setOnClickListener(this);
            m0Var.f73406h.setOnClickListener(this);
            m0Var.f73407i.setOnClickListener(this);
            m0Var.f73412n.setOnClickListener(this);
            m0Var.f73404f.f73220c.setOnClickListener(this);
        }
        m0 m0Var2 = (m0) getMViewBinding();
        if (!(m0Var2 == null || (myRoomView5 = m0Var2.f73422x) == null)) {
            myRoomView5.setTitle(R$string.profile_my_room);
        }
        m0 m0Var3 = (m0) getMViewBinding();
        if (!(m0Var3 == null || (myRoomView4 = m0Var3.f73423y) == null)) {
            myRoomView4.setTitle(R$string.profile_my_downloads);
        }
        if (!W0()) {
            m0 m0Var4 = (m0) getMViewBinding();
            if (!(m0Var4 == null || (view4 = m0Var4.T) == null)) {
                view4.setVisibility(8);
            }
            m0 m0Var5 = (m0) getMViewBinding();
            if (!(m0Var5 == null || (myRoomView3 = m0Var5.f73423y) == null)) {
                myRoomView3.setVisibility(8);
            }
            m0 m0Var6 = (m0) getMViewBinding();
            if (!(m0Var6 == null || (view3 = m0Var6.U) == null)) {
                view3.setVisibility(8);
            }
            m0 m0Var7 = (m0) getMViewBinding();
            if (!(m0Var7 == null || (view2 = m0Var7.V) == null)) {
                view2.setVisibility(0);
            }
            m0 m0Var8 = (m0) getMViewBinding();
            if (!(m0Var8 == null || (myRoomView2 = m0Var8.f73424z) == null)) {
                myRoomView2.setTitle(R$string.profile_list);
            }
            m0 m0Var9 = (m0) getMViewBinding();
            if (!(m0Var9 == null || (appCompatImageView6 = m0Var9.f73412n) == null)) {
                jg.c.g(appCompatImageView6);
            }
            m0 m0Var10 = (m0) getMViewBinding();
            if (!(m0Var10 == null || (appCompatImageView5 = m0Var10.f73413o) == null)) {
                jg.c.g(appCompatImageView5);
            }
            m0 m0Var11 = (m0) getMViewBinding();
            if (!(m0Var11 == null || (appCompatImageView4 = m0Var11.f73408j) == null)) {
                jg.c.g(appCompatImageView4);
            }
            m0 m0Var12 = (m0) getMViewBinding();
            if (!(m0Var12 == null || (appCompatImageView3 = m0Var12.f73409k) == null)) {
                jg.c.g(appCompatImageView3);
            }
            m0 m0Var13 = (m0) getMViewBinding();
            if (!(m0Var13 == null || (appCompatImageView2 = m0Var13.f73410l) == null)) {
                jg.c.g(appCompatImageView2);
            }
            m0 m0Var14 = (m0) getMViewBinding();
            if (!(m0Var14 == null || (appCompatImageView = m0Var14.f73411m) == null)) {
                jg.c.g(appCompatImageView);
            }
            g1();
            return;
        }
        m0 m0Var15 = (m0) getMViewBinding();
        if (m0Var15 != null && (myRoomView = m0Var15.f73424z) != null) {
            myRoomView.setTitle(R$string.profile_your_list);
        }
    }

    public void lazyLoadData() {
        String str;
        m0 m0Var = (m0) getMViewBinding();
        if (m0Var != null) {
            m0Var.S.setOffscreenPageLimit(1);
            ViewPager2 viewPager2 = m0Var.S;
            UserInfo userInfo = this.f2124a;
            if (userInfo != null) {
                str = userInfo.getUserId();
            } else {
                str = null;
            }
            viewPager2.setAdapter(new com.transsion.usercenter.profile.adapter.b(str, this));
            m0Var.S.registerOnPageChangeCallback(new c(this));
            O0();
            if (X0()) {
                m0Var.S.post(new a0(m0Var));
            }
        }
        H0().i();
    }

    public void logPause() {
        super.logPause();
        if (this.f2143t != 0) {
            com.transsion.baselib.report.e.f1667a.n("profiledetail", Long.valueOf(SystemClock.elapsedRealtime() - this.f2143t), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f2143t = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("profiledetail", false, 2, (DefaultConstructorMarker) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.transsion.usercenter.profile.bean.FissionState} */
    /* JADX WARNING: type inference failed for: r2v1 */
    /* JADX WARNING: type inference failed for: r2v9, types: [com.transsnet.loginapi.bean.UserInfo] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r2v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r10) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            com.transsion.baseui.util.c r0 = com.transsion.baseui.util.c.f52699a
            int r1 = r10.getId()
            r2 = 1000(0x3e8, double:4.94E-321)
            boolean r0 = r0.a(r1, r2)
            if (r0 == 0) goto L_0x0014
            return
        L_0x0014:
            int r10 = r10.getId()
            int r0 = com.transsion.usercenter.R$id.tv_login
            if (r10 != r0) goto L_0x0035
            java.lang.String r10 = "login"
            r9.e1(r10)
            com.transsnet.loginapi.ILoginApi r10 = r9.getMLoginApi()
            if (r10 == 0) goto L_0x01d3
            android.content.Context r0 = r9.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            r10.j(r0)
            goto L_0x01d3
        L_0x0035:
            int r0 = com.transsion.usercenter.R$id.tv_find_movie
            r1 = 0
            r2 = 0
            if (r10 != r0) goto L_0x005e
            java.lang.String r10 = "findmovies"
            r9.e1(r10)
            java.lang.String r10 = "/main/tab"
            com.therouter.router.Navigator r10 = com.therouter.TheRouter.c(r10)
            java.lang.String r0 = "tabIndex"
            com.therouter.router.Navigator r10 = r10.F(r0, r1)
            java.lang.String r0 = "topTab"
            java.lang.String r1 = "Trending"
            com.therouter.router.Navigator r10 = r10.K(r0, r1)
            android.content.Context r0 = r9.requireContext()
            r1 = 2
            com.therouter.router.Navigator.x(r10, r0, r2, r1, r2)
            goto L_0x01d3
        L_0x005e:
            int r0 = com.transsion.usercenter.R$id.iv_setting
            if (r10 == r0) goto L_0x01bb
            int r0 = com.transsion.usercenter.R$id.iv_setting_blank
            if (r10 != r0) goto L_0x0068
            goto L_0x01bb
        L_0x0068:
            int r0 = com.transsion.usercenter.R$id.iv_update
            if (r10 == r0) goto L_0x0156
            int r0 = com.transsion.usercenter.R$id.iv_update_blank
            if (r10 != r0) goto L_0x0072
            goto L_0x0156
        L_0x0072:
            int r0 = com.transsion.usercenter.R$id.iv_notice_blank
            if (r10 == r0) goto L_0x013a
            int r0 = com.transsion.usercenter.R$id.iv_notice
            if (r10 != r0) goto L_0x007c
            goto L_0x013a
        L_0x007c:
            int r0 = com.transsion.usercenter.R$id.tv_edit
            if (r10 != r0) goto L_0x00bb
            java.lang.String r10 = "editinfo"
            r9.e1(r10)
            boolean r10 = r9.checkLogin()
            if (r10 == 0) goto L_0x01d3
            com.transsion.usercenter.edit.u$a r10 = com.transsion.usercenter.edit.u.f68862b
            com.transsion.usercenter.edit.u r10 = r10.a()
            g4.a r0 = r9.getMViewBinding()
            fw.m0 r0 = (fw.m0) r0
            if (r0 == 0) goto L_0x00a2
            com.google.android.material.imageview.ShapeableImageView r0 = r0.f73405g
            if (r0 == 0) goto L_0x00a2
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            goto L_0x00a3
        L_0x00a2:
            r0 = r2
        L_0x00a3:
            r10.f(r0)
            androidx.fragment.app.FragmentActivity r10 = r9.getActivity()
            if (r10 == 0) goto L_0x01d3
            com.transsion.usercenter.edit.ProfileEditCenterActivity$a r0 = com.transsion.usercenter.edit.ProfileEditCenterActivity.f68823b
            com.transsion.usercenter.profile.bean.ProfileInfo r1 = r9.f2125b
            if (r1 == 0) goto L_0x00b6
            com.transsnet.loginapi.bean.UserInfo r2 = r1.getUserInfo()
        L_0x00b6:
            r0.a(r10, r2)
            goto L_0x01d3
        L_0x00bb:
            int r0 = com.transsion.usercenter.R$id.iv_back
            if (r10 == r0) goto L_0x012f
            int r0 = com.transsion.usercenter.R$id.iv_back_black
            if (r10 != r0) goto L_0x00c5
            goto L_0x012f
        L_0x00c5:
            int r0 = com.transsion.usercenter.R$id.iv_more
            r3 = 1
            if (r10 == r0) goto L_0x00ec
            int r0 = com.transsion.usercenter.R$id.iv_more_blank
            if (r10 != r0) goto L_0x00cf
            goto L_0x00ec
        L_0x00cf:
            int r0 = com.transsion.usercenter.R$id.tvJump
            if (r10 != r0) goto L_0x00df
            com.transsion.usercenter.profile.z r10 = new com.transsion.usercenter.profile.z
            r10.<init>(r9)
            r0 = 0
            com.transsion.baseui.util.d.b(r0, r10, r3, r2)
            goto L_0x01d3
        L_0x00df:
            int r0 = com.transsion.usercenter.R$id.iv_qr_code
            if (r10 == r0) goto L_0x00e7
            int r0 = com.transsion.usercenter.R$id.iv_qr_code_blank
            if (r10 != r0) goto L_0x01d3
        L_0x00e7:
            r9.c1()
            goto L_0x01d3
        L_0x00ec:
            com.transsion.usercenter.profile.bean.ProfileInfo r10 = r9.f2125b
            if (r10 != 0) goto L_0x00f1
            return
        L_0x00f1:
            uw.c r10 = new uw.c
            r10.<init>()
            g4.a r0 = r9.getMViewBinding()
            fw.m0 r0 = (fw.m0) r0
            if (r0 == 0) goto L_0x01d3
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f73408j
            if (r0 == 0) goto L_0x01d3
            com.transsion.usercenter.profile.bean.ProfileInfo r2 = r9.f2125b
            if (r2 == 0) goto L_0x0110
            com.transsion.usercenter.profile.bean.BlockInfo r2 = r2.getBlockInfo()
            if (r2 == 0) goto L_0x0110
            boolean r1 = r2.getBlock()
        L_0x0110:
            com.transsion.usercenter.profile.bean.ProfileInfo r2 = r9.f2125b
            if (r2 == 0) goto L_0x0121
            com.transsion.usercenter.profile.bean.BlockInfo r2 = r2.getBlockInfo()
            if (r2 == 0) goto L_0x0121
            boolean r2 = r2.getBlocked()
            if (r2 != r3) goto L_0x0121
            goto L_0x0122
        L_0x0121:
            r3 = r1
        L_0x0122:
            r10.g(r0, r3)
            com.transsion.usercenter.profile.ProfileFragment$d r0 = new com.transsion.usercenter.profile.ProfileFragment$d
            r0.<init>(r9)
            r10.f(r0)
            goto L_0x01d3
        L_0x012f:
            androidx.fragment.app.FragmentActivity r10 = r9.getActivity()
            if (r10 == 0) goto L_0x01d3
            r10.onBackPressed()
            goto L_0x01d3
        L_0x013a:
            java.lang.String r10 = "notice"
            r9.e1(r10)
            android.content.Intent r10 = new android.content.Intent
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            java.lang.Class<com.transsion.usercenter.message.UserMessageActivity> r1 = com.transsion.usercenter.message.UserMessageActivity.class
            r10.<init>(r0, r1)
            r9.startActivity(r10)
            com.transsion.usercenter.profile.f r10 = r9.f2127d
            if (r10 == 0) goto L_0x01d3
            r10.e()
            goto L_0x01d3
        L_0x0156:
            java.lang.String r10 = "update"
            r9.e1(r10)
            com.transsion.version.update.UpdateManager$a r10 = com.transsion.version.update.UpdateManager.f69625f
            com.transsion.version.update.UpdateManager r10 = r10.a()
            boolean r10 = r10.g()
            if (r10 == 0) goto L_0x017e
            androidx.fragment.app.FragmentActivity r10 = r9.getActivity()
            if (r10 == 0) goto L_0x01d3
            androidx.lifecycle.LifecycleCoroutineScope r3 = androidx.lifecycle.v.a(r9)
            com.transsion.usercenter.profile.ProfileFragment$onClick$2$1 r6 = new com.transsion.usercenter.profile.ProfileFragment$onClick$2$1
            r6.<init>(r10, r9, r2)
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r3, r4, r5, r6, r7, r8)
            goto L_0x01d3
        L_0x017e:
            g4.a r10 = r9.getMViewBinding()
            fw.m0 r10 = (fw.m0) r10
            if (r10 == 0) goto L_0x018d
            androidx.appcompat.widget.AppCompatImageView r10 = r10.f73417s
            if (r10 == 0) goto L_0x018d
            jg.c.g(r10)
        L_0x018d:
            g4.a r10 = r9.getMViewBinding()
            fw.m0 r10 = (fw.m0) r10
            if (r10 == 0) goto L_0x019c
            androidx.appcompat.widget.AppCompatImageView r10 = r10.P
            if (r10 == 0) goto L_0x019c
            jg.c.g(r10)
        L_0x019c:
            g4.a r10 = r9.getMViewBinding()
            fw.m0 r10 = (fw.m0) r10
            if (r10 == 0) goto L_0x01ab
            androidx.appcompat.widget.AppCompatImageView r10 = r10.f73418t
            if (r10 == 0) goto L_0x01ab
            jg.c.g(r10)
        L_0x01ab:
            g4.a r10 = r9.getMViewBinding()
            fw.m0 r10 = (fw.m0) r10
            if (r10 == 0) goto L_0x01d3
            android.view.View r10 = r10.O
            if (r10 == 0) goto L_0x01d3
            jg.c.g(r10)
            goto L_0x01d3
        L_0x01bb:
            java.lang.String r10 = "setting"
            r9.e1(r10)
            androidx.fragment.app.FragmentActivity r10 = r9.getActivity()
            if (r10 == 0) goto L_0x01d3
            com.transsion.usercenter.setting.SettingActivity$a r0 = com.transsion.usercenter.setting.SettingActivity.f69445t
            com.transsion.usercenter.profile.bean.ProfileInfo r1 = r9.f2125b
            if (r1 == 0) goto L_0x01d0
            com.transsion.usercenter.profile.bean.FissionState r2 = r1.getFissionState()
        L_0x01d0:
            r0.a(r10, r2)
        L_0x01d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.ProfileFragment.onClick(android.view.View):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            r0 = 0
            if (r3 == 0) goto L_0x0011
            java.lang.String r1 = "userInfo"
            java.io.Serializable r3 = r3.getSerializable(r1)
            goto L_0x0012
        L_0x0011:
            r3 = r0
        L_0x0012:
            com.transsnet.loginapi.bean.UserInfo r3 = (com.transsnet.loginapi.bean.UserInfo) r3
            r2.f2124a = r3
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L_0x0023
            java.lang.String r1 = "userId"
            java.lang.String r3 = r3.getString(r1)
            goto L_0x0024
        L_0x0023:
            r3 = r0
        L_0x0024:
            com.transsnet.loginapi.bean.UserInfo r1 = r2.f2124a
            if (r1 != 0) goto L_0x004a
            if (r3 == 0) goto L_0x003c
            int r1 = r3.length()
            if (r1 != 0) goto L_0x0031
            goto L_0x003c
        L_0x0031:
            com.transsnet.loginapi.bean.UserInfo r1 = new com.transsnet.loginapi.bean.UserInfo
            r1.<init>()
            r1.setUserId(r3)
            r2.f2124a = r1
            goto L_0x004a
        L_0x003c:
            com.transsnet.loginapi.ILoginApi r3 = r2.getLoginApi()
            if (r3 == 0) goto L_0x0047
            com.transsnet.loginapi.bean.UserInfo r3 = r3.i()
            goto L_0x0048
        L_0x0047:
            r3 = r0
        L_0x0048:
            r2.f2124a = r3
        L_0x004a:
            com.transsnet.loginapi.bean.UserInfo r3 = r2.f2124a
            if (r3 == 0) goto L_0x0053
            java.lang.String r3 = r3.getUserId()
            goto L_0x0054
        L_0x0053:
            r3 = r0
        L_0x0054:
            if (r3 == 0) goto L_0x0080
            int r3 = r3.length()
            if (r3 != 0) goto L_0x005d
            goto L_0x0080
        L_0x005d:
            com.transsnet.loginapi.bean.UserInfo r3 = r2.f2124a
            if (r3 == 0) goto L_0x0066
            java.lang.String r3 = r3.getUserId()
            goto L_0x0067
        L_0x0066:
            r3 = r0
        L_0x0067:
            com.transsnet.loginapi.ILoginApi r1 = r2.getMLoginApi()
            if (r1 == 0) goto L_0x0077
            com.transsnet.loginapi.bean.UserInfo r1 = r1.i()
            if (r1 == 0) goto L_0x0077
            java.lang.String r0 = r1.getUserId()
        L_0x0077:
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r0)
            if (r3 == 0) goto L_0x007e
            goto L_0x0080
        L_0x007e:
            r3 = 0
            goto L_0x0081
        L_0x0080:
            r3 = 1
        L_0x0081:
            r2.f2133j = r3
            com.transsion.ad.scene.d r3 = com.transsion.ad.scene.d.f51562a
            java.lang.String r0 = "ProfileDetailBottomScene"
            com.google.gson.JsonObject r3 = r3.b(r0)
            if (r3 == 0) goto L_0x009a
            java.lang.String r1 = "refreshTime"
            com.google.gson.JsonElement r3 = r3.get(r1)
            if (r3 == 0) goto L_0x009a
            int r3 = r3.getAsInt()
            goto L_0x009c
        L_0x009a:
            r3 = 15
        L_0x009c:
            r2.f2136m = r3
            g4.a r3 = r2.getMViewBinding()
            fw.m0 r3 = (fw.m0) r3
            if (r3 == 0) goto L_0x00ad
            com.transsion.wrapperad.view.NativeSlideshowView r3 = r3.A
            if (r3 == 0) goto L_0x00ad
            r3.setSceneId(r0)
        L_0x00ad:
            g4.a r3 = r2.getMViewBinding()
            fw.m0 r3 = (fw.m0) r3
            if (r3 == 0) goto L_0x00bc
            com.transsion.wrapperad.view.NativeSlideshowView r3 = r3.A
            if (r3 == 0) goto L_0x00bc
            r3.initAd()
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.ProfileFragment.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        NativeSlideshowView nativeSlideshowView;
        ILoginApi mLoginApi;
        super.onDestroy();
        if (W0() && (mLoginApi = getMLoginApi()) != null) {
            mLoginApi.p(this);
        }
        getMHandler().removeCallbacksAndMessages((Object) null);
        m0 m0Var = (m0) getMViewBinding();
        if (m0Var != null && (nativeSlideshowView = m0Var.A) != null) {
            nativeSlideshowView.destroy();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                d1();
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onLogin(UserInfo userInfo) {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        RecyclerView.Adapter adapter;
        ViewPager2 viewPager23;
        Intrinsics.h(userInfo, "user");
        if (W0()) {
            this.f2124a = userInfo;
            String str = null;
            this.f2125b = null;
            m0 m0Var = (m0) getMViewBinding();
            if (!(m0Var == null || (viewPager23 = m0Var.S) == null)) {
                UserInfo userInfo2 = this.f2124a;
                if (userInfo2 != null) {
                    str = userInfo2.getUserId();
                }
                viewPager23.setAdapter(new com.transsion.usercenter.profile.adapter.b(str, this));
            }
            m0 m0Var2 = (m0) getMViewBinding();
            if (!(m0Var2 == null || (viewPager22 = m0Var2.S) == null || (adapter = viewPager22.getAdapter()) == null)) {
                adapter.notifyDataSetChanged();
            }
            m0 m0Var3 = (m0) getMViewBinding();
            if (m0Var3 != null && (viewPager2 = m0Var3.S) != null) {
                viewPager2.setCurrentItem(this.f2135l);
            }
        }
    }

    public void onLogout() {
        UserInfo userInfo;
        String str;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        RecyclerView.Adapter adapter;
        ViewPager2 viewPager23;
        if (W0()) {
            ILoginApi loginApi = getLoginApi();
            String str2 = null;
            if (loginApi != null) {
                userInfo = loginApi.i();
            } else {
                userInfo = null;
            }
            this.f2124a = userInfo;
            this.f2125b = null;
            ProfileViewModel H0 = H0();
            UserInfo userInfo2 = this.f2124a;
            if (userInfo2 != null) {
                str = userInfo2.getUserId();
            } else {
                str = null;
            }
            H0.k(str);
            this.f2135l = 1;
            m0 m0Var = (m0) getMViewBinding();
            if (!(m0Var == null || (viewPager23 = m0Var.S) == null)) {
                UserInfo userInfo3 = this.f2124a;
                if (userInfo3 != null) {
                    str2 = userInfo3.getUserId();
                }
                viewPager23.setAdapter(new com.transsion.usercenter.profile.adapter.b(str2, this));
            }
            m0 m0Var2 = (m0) getMViewBinding();
            if (!(m0Var2 == null || (viewPager22 = m0Var2.S) == null || (adapter = viewPager22.getAdapter()) == null)) {
                adapter.notifyDataSetChanged();
            }
            m0 m0Var3 = (m0) getMViewBinding();
            if (m0Var3 != null && (viewPager2 = m0Var3.S) != null) {
                viewPager2.setCurrentItem(this.f2135l);
            }
        }
    }

    public void onPause() {
        super.onPause();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        super.onResume();
        d1();
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        if (W0()) {
            m1(userInfo);
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {
        b() {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            View view;
            if (tab != null) {
                view = tab.getCustomView();
            } else {
                view = null;
            }
            Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) view;
            Context context = textView.getContext();
            Intrinsics.g(context, "getContext(...)");
            textView.setTypeface(jg.a.a(context));
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            View view;
            if (tab != null) {
                view = tab.getCustomView();
            } else {
                view = null;
            }
            TextView textView = (TextView) view;
            if (textView != null) {
                Context context = textView.getContext();
                Intrinsics.g(context, "getContext(...)");
                textView.setTypeface(jg.a.d(context));
            }
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }
    }

    /* compiled from: source */
    public static final class d implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileFragment f69195a;

        d(ProfileFragment profileFragment) {
            this.f69195a = profileFragment;
        }

        /* access modifiers changed from: private */
        public static final Unit d(ProfileFragment profileFragment) {
            profileFragment.d1();
            return Unit.f74408a;
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            String str;
            UserInfo userInfo;
            UserInfo userInfo2;
            if (i13 == 1) {
                BlockDialog.a aVar = BlockDialog.f69226h;
                String value = ReportType.USER.getValue();
                ProfileInfo w02 = this.f69195a.f2125b;
                if (w02 != null) {
                    userInfo2 = w02.getUserInfo();
                } else {
                    userInfo2 = null;
                }
                aVar.a(value, z10, userInfo2).A0(this.f69195a.requireContext(), "block", new c0(this.f69195a));
                return;
            }
            ReportDialog.a aVar2 = ReportDialog.f69347h;
            String value2 = ReportType.USER.getValue();
            ProfileInfo w03 = this.f69195a.f2125b;
            if (w03 == null || (userInfo = w03.getUserInfo()) == null || (str = userInfo.getUserId()) == null) {
                str = "";
            }
            aVar2.a(value2, str).k0(this.f69195a.requireContext(), "report");
        }

        public void a(int i11, int i12) {
        }
    }
}
