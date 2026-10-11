package com.transsion.member;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.event.EventConstants;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.helper.f;
import com.transsion.baselib.report.g;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.member.adapter.i;
import com.transsion.member.adapter.k;
import com.transsion.member.adapter.l;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberAgreement;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberTaskItem;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.PointInfo;
import com.transsion.memberapi.SkuCategory;
import com.transsion.memberapi.SkuData;
import com.transsion.memberapi.SkuItem;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import f.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import nh.m;
import wm.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001gB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0007J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0007J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0007J#\u0010/\u001a\u00020\b2\u0006\u0010-\u001a\u00020!2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\b2\u0006\u0010.\u001a\u00020!H\u0002¢\u0006\u0004\b1\u00102J+\u00106\u001a\u00020\b2\u0006\u0010.\u001a\u00020!2\b\u00104\u001a\u0004\u0018\u0001032\b\u00105\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u0002032\u0006\u0010<\u001a\u0002032\u0006\u0010=\u001a\u000208H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020!H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\u0007J\u000f\u0010G\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\u0007J\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020#H\u0016¢\u0006\u0004\bK\u0010+J\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010\u0007J\u0019\u0010O\u001a\u00020\b2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\bH\u0016¢\u0006\u0004\bQ\u0010\u0007J\u000f\u0010R\u001a\u00020\bH\u0016¢\u0006\u0004\bR\u0010\u0007J\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020#H\u0016¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\b¢\u0006\u0004\bV\u0010\u0007J\r\u0010W\u001a\u00020\b¢\u0006\u0004\bW\u0010\u0007J\u0017\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u00020\nH\u0016¢\u0006\u0004\bY\u0010\rJ\u000f\u0010Z\u001a\u00020\bH\u0016¢\u0006\u0004\bZ\u0010\u0007J\u0017\u0010[\u001a\u00020\b2\u0006\u0010X\u001a\u00020\nH\u0016¢\u0006\u0004\b[\u0010\rJ\u0015\u0010]\u001a\u00020\b2\u0006\u0010\\\u001a\u000203¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\bH\u0016¢\u0006\u0004\b_\u0010\u0007J\u000f\u0010`\u001a\u00020\bH\u0016¢\u0006\u0004\b`\u0010\u0007J\u0019\u0010c\u001a\u00020\b2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0007J\u000f\u0010f\u001a\u00020\bH\u0016¢\u0006\u0004\bf\u0010\u0007R$\u0010k\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010E\"\u0004\bj\u00102R$\u0010o\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bl\u0010h\u001a\u0004\bm\u0010E\"\u0004\bn\u00102R$\u0010s\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bp\u0010h\u001a\u0004\bq\u0010E\"\u0004\br\u00102R$\u0010w\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bt\u0010h\u001a\u0004\bu\u0010E\"\u0004\bv\u00102R\u0016\u0010y\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010hR\u0018\u0010|\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R \u0010\u0001\u001a\u000208BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\f\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u0019\u0010¢\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010¨\u0001\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010ª\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010hR\u0019\u0010¬\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¡\u0001R\u0019\u0010®\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010¡\u0001R\u0019\u0010°\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010¡\u0001¨\u0006±\u0001"}, d2 = {"Lcom/transsion/member/MemberFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lwm/n;", "Landroid/view/View$OnClickListener;", "Ldz/a;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "f1", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "t1", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "Lcom/transsion/memberapi/SkuItem;", "skuItem", "e1", "(Lcom/transsion/memberapi/SkuItem;)V", "K0", "Lcom/transsion/memberapi/MemberDetail;", "memberDetail", "l1", "(Lcom/transsion/memberapi/MemberDetail;)V", "v1", "g1", "Lcom/transsion/memberapi/SkuData;", "data", "m1", "(Lcom/transsion/memberapi/SkuData;)V", "", "redeemList", "h1", "(Ljava/util/List;)V", "", "productId", "", "isSubscription", "q1", "(Ljava/lang/String;Z)V", "c1", "Q0", "M0", "b1", "()Z", "J0", "optType", "skuId", "i1", "(Ljava/lang/String;Ljava/lang/String;)V", "k1", "(Ljava/lang/String;)V", "", "code", "message", "j1", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "", "alpha", "s1", "(F)V", "color", "fraction", "I0", "(IF)I", "Landroid/view/LayoutInflater;", "inflater", "P0", "(Landroid/view/LayoutInflater;)Lwm/n;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isShowPageStateLayoutTitle", "initViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onResume", "hidden", "onHiddenChanged", "(Z)V", "showLoading", "L0", "user", "onLogin", "onLogout", "onUpdateUserInfo", "points", "p1", "(I)V", "initListener", "retryLoadData", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "logResume", "onDestroy", "a", "Ljava/lang/String;", "getSourceValue", "setSourceValue", "sourceValue", "b", "getSceneId", "setSceneId", "sceneId", "c", "getTraceId", "setTraceId", "traceId", "d", "getSubjectId", "setSubjectId", "subjectId", "e", "orderId", "f", "Lcom/transsnet/loginapi/bean/UserInfo;", "mUserInfo", "g", "Lcom/transsion/memberapi/MemberDetail;", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "h", "Lkotlin/Lazy;", "N0", "()Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "mLoadingDialog", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "i", "Landroidx/activity/result/b;", "loginLaunch", "Lcom/transsion/member/adapter/l;", "j", "Lcom/transsion/member/adapter/l;", "taskAdapter", "Lcom/transsion/member/adapter/k;", "k", "Lcom/transsion/member/adapter/k;", "skuListAdapter", "Lcom/transsion/member/adapter/i;", "l", "Lcom/transsion/member/adapter/i;", "redeemListAdapter", "Lcom/transsnet/loginapi/ILoginApi;", "m", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/member/MemberViewModel;", "n", "O0", "()Lcom/transsion/member/MemberViewModel;", "memberViewModel", "o", "Z", "isFirstResume", "p", "Lcom/transsion/memberapi/SkuItem;", "selectedSkuItem", "q", "I", "defaultSelectedPosition", "r", "oldUid", "s", "shouldRefreshPurchasedInfo", "t", "isPremium", "u", "isSelf", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberFragment extends PageStatusFragment<n> implements View.OnClickListener, dz.a, g {

    /* renamed from: v  reason: collision with root package name */
    public static final a f1940v = new a((DefaultConstructorMarker) null);

    /* renamed from: w  reason: collision with root package name */
    public static final int f1941w = 8;

    /* renamed from: a  reason: collision with root package name */
    private String f1942a;

    /* renamed from: b  reason: collision with root package name */
    private String f1943b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f1944c = "";

    /* renamed from: d  reason: collision with root package name */
    private String f1945d;

    /* renamed from: e  reason: collision with root package name */
    private String f1946e = "";

    /* renamed from: f  reason: collision with root package name */
    private UserInfo f1947f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public MemberDetail f1948g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f1949h = LazyKt.b(new k());

    /* renamed from: i  reason: collision with root package name */
    private androidx.activity.result.b f1950i;

    /* renamed from: j  reason: collision with root package name */
    private l f1951j;

    /* renamed from: k  reason: collision with root package name */
    private k f1952k;

    /* renamed from: l  reason: collision with root package name */
    private i f1953l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f1954m = LazyKt.b(new l());

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f1955n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1956o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public SkuItem f1957p;

    /* renamed from: q  reason: collision with root package name */
    private int f1958q;

    /* renamed from: r  reason: collision with root package name */
    private String f1959r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f1960s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f1961t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f1962u;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f55244a;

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
                f55244a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c implements Function0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberFragment f55245a;

        c(MemberFragment memberFragment) {
            this.f55245a = memberFragment;
        }

        public void a() {
            this.f55245a.f1();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55246a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55246a = function1;
        }

        public final Function a() {
            return this.f55246a;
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
            this.f55246a.invoke(obj);
        }
    }

    public MemberFragment() {
        MemberFragment$special$$inlined$viewModels$default$1 memberFragment$special$$inlined$viewModels$default$1 = new MemberFragment$special$$inlined$viewModels$default$1(this);
        this.f1955n = FragmentViewModelLazyKt.a(this, Reflection.b(MemberViewModel.class), new MemberFragment$special$$inlined$viewModels$default$2(memberFragment$special$$inlined$viewModels$default$1), new MemberFragment$special$$inlined$viewModels$default$3(memberFragment$special$$inlined$viewModels$default$1, this));
        this.f1956o = true;
        this.f1958q = -1;
    }

    private final int I0(int i11, float f11) {
        return Color.argb((int) (((float) Color.alpha(i11)) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    private final void J0() {
        ImmersionBar.with((Fragment) this).statusBarDarkFont(false).init();
    }

    private final void K0() {
        Intent intent;
        FragmentActivity activity;
        Intent intent2;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null && intent.getBooleanExtra("extra_member_scroll_bottom", false) && (activity = getActivity()) != null && (intent2 = activity.getIntent()) != null) {
            intent2.removeExtra("extra_member_scroll_bottom");
        }
    }

    private final void M0() {
        MemberActivity memberActivity;
        ConstraintLayout constraintLayout;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (constraintLayout = nVar.f64141n) == null)) {
            jg.c.e(constraintLayout);
        }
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

    private final BaseMemberLoadingDialog N0() {
        return (BaseMemberLoadingDialog) this.f1949h.getValue();
    }

    private final MemberViewModel O0() {
        return (MemberViewModel) this.f1955n.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0033, code lost:
        if (r2.equals("Multi_DL_DIALOG") == false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
        if (r2.equals("AD_DIALOG") == false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0045, code lost:
        if (r2.equals("OTHER_DOWNLOAD_DIALOG") == false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007c, code lost:
        if (r2.equals("DOWNLOAD_DIALOG") == false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007f, code lost:
        r2 = getContext();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0083, code lost:
        if (r2 == null) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0085, code lost:
        r2 = r2.getString(com.transsion.member.R$string.member_back_to_download);
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Q0() {
        /*
            r13 = this;
            boolean r0 = r13.f1961t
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
            java.lang.String r2 = r13.f1942a
            if (r2 == 0) goto L_0x008c
            int r3 = r2.hashCode()
            switch(r3) {
                case -440595233: goto L_0x0076;
                case -420306344: goto L_0x0060;
                case 2212484: goto L_0x0048;
                case 684919184: goto L_0x003f;
                case 1456277732: goto L_0x0036;
                case 1758712121: goto L_0x002d;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x008c
        L_0x002d:
            java.lang.String r3 = "Multi_DL_DIALOG"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x007f
            goto L_0x008c
        L_0x0036:
            java.lang.String r3 = "AD_DIALOG"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x007f
            goto L_0x008c
        L_0x003f:
            java.lang.String r3 = "OTHER_DOWNLOAD_DIALOG"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x007f
            goto L_0x008c
        L_0x0048:
            java.lang.String r3 = "HDDL"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0051
            goto L_0x008c
        L_0x0051:
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x005e
            int r3 = com.transsion.member.R$string.member_back
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00ad
        L_0x005e:
            r2 = r1
            goto L_0x00ad
        L_0x0060:
            java.lang.String r3 = "LANDSCAPE_PLAY"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0069
            goto L_0x008c
        L_0x0069:
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x005e
            int r3 = com.transsion.member.R$string.member_back_to_watch
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00ad
        L_0x0076:
            java.lang.String r3 = "DOWNLOAD_DIALOG"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x007f
            goto L_0x008c
        L_0x007f:
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x005e
            int r3 = com.transsion.member.R$string.member_back_to_download
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00ad
        L_0x008c:
            androidx.fragment.app.FragmentActivity r2 = r13.getActivity()
            boolean r2 = r2 instanceof com.transsion.member.MemberActivity
            if (r2 != 0) goto L_0x00a1
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x005e
            int r3 = com.transsion.member.R$string.member_explore_now
            java.lang.String r2 = r2.getString(r3)
            goto L_0x00ad
        L_0x00a1:
            android.content.Context r2 = r13.getContext()
            if (r2 == 0) goto L_0x005e
            int r3 = com.transsion.member.R$string.member_back
            java.lang.String r2 = r2.getString(r3)
        L_0x00ad:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r13.f1942a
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
            com.transsion.member.MemberFragment$handlePurchaseSucceed$1 r10 = new com.transsion.member.MemberFragment$handlePurchaseSucceed$1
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
            if (r0 == 0) goto L_0x00f7
            r2 = 1
            com.transsion.memberapi.IMemberApi.a.a(r0, r1, r2, r1)
        L_0x00f7:
            com.transsion.member.ObserveLoginAction$a r0 = com.transsion.member.ObserveLoginAction.f1963c
            com.transsion.member.ObserveLoginAction r0 = r0.a()
            r0.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.Q0():void");
    }

    /* access modifiers changed from: private */
    public static final void R0(MemberFragment memberFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = memberFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit S0(MemberFragment memberFragment, View view) {
        Intrinsics.h(view, "it");
        boolean z10 = false;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        }
        if (z10) {
            SkuItem skuItem = memberFragment.f1957p;
            if (skuItem != null) {
                memberFragment.q1(skuItem.getSkuId(), Intrinsics.c(skuItem.getCategory(), SkuCategory.AUTO_RENEW.getValue()));
            }
        } else {
            Navigator.x(TheRouter.c("/rewards/center").K(EventConstants.KEY_SOURCE, "memberdetail"), (Context) null, (bg.c) null, 3, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit T0(MemberFragment memberFragment, View view) {
        Intrinsics.h(view, "it");
        memberFragment.c1();
        return Unit.f74408a;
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
    public static final void V0(MemberFragment memberFragment, View view) {
        MemberPromoCodeDialog a11 = MemberPromoCodeDialog.f55397f.a(new c(memberFragment));
        FragmentManager childFragmentManager = memberFragment.getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        a11.show(childFragmentManager, "MemberPromoCodeDialog");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit W0(com.transsion.member.MemberFragment r11, com.transsion.member.bean.RedeemResult r12) {
        /*
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L_0x0058
            int r12 = r12.getVipDurationDays()
            r2 = 0
            if (r12 != r1) goto L_0x001b
            android.content.Context r12 = r11.getContext()
            if (r12 == 0) goto L_0x0019
            int r3 = com.transsion.member.R$string.member_claimed_succeed_1_day
            java.lang.String r12 = r12.getString(r3)
        L_0x0017:
            r5 = r12
            goto L_0x0030
        L_0x0019:
            r5 = r2
            goto L_0x0030
        L_0x001b:
            android.content.Context r3 = r11.getContext()
            if (r3 == 0) goto L_0x0019
            int r4 = com.transsion.member.R$string.member_claimed_succeed_days
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r5[r0] = r12
            java.lang.String r12 = r3.getString(r4, r5)
            goto L_0x0017
        L_0x0030:
            if (r5 == 0) goto L_0x0045
            uh.b$a r3 = uh.b.f35468a
            int r4 = com.transsion.member.R$layout.claim_succeed_layout
            r12 = 1115947008(0x42840000, float:66.0)
            int r8 = com.blankj.utilcode.util.a0.a(r12)
            r9 = 8
            r10 = 0
            r6 = 80
            r7 = 0
            uh.b.a.h(r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x0045:
            r11.f1()
            java.lang.Object[] r12 = new java.lang.Object[r0]
            java.lang.Class<com.transsion.memberapi.IMemberApi> r0 = com.transsion.memberapi.IMemberApi.class
            java.lang.Object r12 = com.therouter.TheRouter.d(r0, r12)
            com.transsion.memberapi.IMemberApi r12 = (com.transsion.memberapi.IMemberApi) r12
            if (r12 == 0) goto L_0x005f
            com.transsion.memberapi.IMemberApi.a.a(r12, r2, r1, r2)
            goto L_0x005f
        L_0x0058:
            com.tn.lib.widget.toast.core.h r12 = com.tn.lib.widget.toast.core.h.f33286a
            int r0 = com.tn.lib.widget.R$string.failed_toast
            r12.k(r0)
        L_0x005f:
            r11.L0()
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.W0(com.transsion.member.MemberFragment, com.transsion.member.bean.RedeemResult):kotlin.Unit");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit X0(com.transsion.member.MemberFragment r7, zm.d r8) {
        /*
            r7.f1()
            com.transsion.member.adapter.l r0 = r7.f1951j
            if (r0 == 0) goto L_0x00a6
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x00a6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0013:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 2
            if (r1 == 0) goto L_0x0030
            java.lang.Object r1 = r0.next()
            r4 = r1
            com.transsion.memberapi.MemberTaskItem r4 = (com.transsion.memberapi.MemberTaskItem) r4
            java.lang.Integer r4 = r4.getTaskSubType()
            if (r4 != 0) goto L_0x0029
            goto L_0x0013
        L_0x0029:
            int r4 = r4.intValue()
            if (r4 != r3) goto L_0x0013
            goto L_0x0031
        L_0x0030:
            r1 = r2
        L_0x0031:
            com.transsion.memberapi.MemberTaskItem r1 = (com.transsion.memberapi.MemberTaskItem) r1
            if (r1 == 0) goto L_0x00a6
            int r0 = r8.a()
            java.lang.String r4 = r8.d()
            com.transsion.memberapi.MemberTaskRewardInfo r8 = r8.b()
            if (r8 == 0) goto L_0x009f
            java.lang.String r5 = "0"
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r5 != 0) goto L_0x0079
            if (r0 < 0) goto L_0x009c
            java.util.List r0 = r1.getInviteList()
            if (r0 == 0) goto L_0x009c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0059:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0071
            java.lang.Object r5 = r0.next()
            r6 = r5
            com.transsion.memberapi.MemberTaskItemInvite r6 = (com.transsion.memberapi.MemberTaskItemInvite) r6
            java.lang.String r6 = r6.getRewardId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r4, r6)
            if (r6 == 0) goto L_0x0059
            r2 = r5
        L_0x0071:
            com.transsion.memberapi.MemberTaskItemInvite r2 = (com.transsion.memberapi.MemberTaskItemInvite) r2
            if (r2 == 0) goto L_0x009c
            r2.setStatus(r3)
            goto L_0x009c
        L_0x0079:
            java.util.List r0 = r1.getInviteList()
            if (r0 == 0) goto L_0x009c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0085:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x009c
            java.lang.Object r2 = r0.next()
            com.transsion.memberapi.MemberTaskItemInvite r2 = (com.transsion.memberapi.MemberTaskItemInvite) r2
            int r4 = r2.getStatus()
            r5 = 1
            if (r4 != r5) goto L_0x0085
            r2.setStatus(r3)
            goto L_0x0085
        L_0x009c:
            r1.setRewardInfo(r8)
        L_0x009f:
            com.transsion.member.adapter.l r7 = r7.f1951j
            if (r7 == 0) goto L_0x00a6
            r7.notifyDataSetChanged()
        L_0x00a6:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.X0(com.transsion.member.MemberFragment, zm.d):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(MemberFragment memberFragment, Pair pair) {
        List<Object> data;
        Object obj;
        List<MemberTaskItemCheckInInfo> checkInList;
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
        memberFragment.f1();
        l lVar = memberFragment.f1951j;
        if (!(lVar == null || (data = lVar.getData()) == null)) {
            Iterator it = data.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer taskSubType = ((MemberTaskItem) obj).getTaskSubType();
                if (taskSubType != null && taskSubType.intValue() == 8) {
                    break;
                }
            }
            MemberTaskItem memberTaskItem = (MemberTaskItem) obj;
            if (memberTaskItem != null) {
                int intValue = ((Number) pair.getFirst()).intValue();
                if (!(((MemberTaskSubmitCheckInRes) pair.getSecond()) == null || (checkInList = memberTaskItem.getCheckInList()) == null || (memberTaskItemCheckInInfo = checkInList.get(intValue)) == null)) {
                    memberTaskItemCheckInInfo.setHasCheckIn(true);
                }
                l lVar2 = memberFragment.f1951j;
                if (lVar2 != null) {
                    lVar2.notifyDataSetChanged();
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(MemberFragment memberFragment, MemberDetail memberDetail) {
        if (memberDetail != null) {
            memberFragment.f1948g = memberDetail;
            hj.b logViewConfig = memberFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            memberFragment.l1(memberDetail);
            memberFragment.t1(memberDetail.getUserInfo());
        }
        if (memberDetail == null) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
            } else {
                h.f33286a.k(R$string.failed_toast);
            }
        }
        memberFragment.L0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit a1(MemberFragment memberFragment, SkuData skuData) {
        if (skuData != null) {
            memberFragment.m1(skuData);
        }
        memberFragment.L0();
        return Unit.f74408a;
    }

    private final boolean b1() {
        return this.f1962u;
    }

    /* access modifiers changed from: private */
    public final void c1() {
        ak.k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", (String) null, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final BaseMemberLoadingDialog d1() {
        return new BaseMemberLoadingDialog();
    }

    private final void e1(SkuItem skuItem) {
        showLoading();
        O0().T(skuItem);
    }

    /* access modifiers changed from: private */
    public final void f1() {
        O0().w();
        O0().z();
        l lVar = this.f1951j;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
        K0();
    }

    private final void g1() {
        if (this.f1960s) {
            Q0();
            this.f1960s = false;
        }
    }

    /* access modifiers changed from: private */
    public final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f1954m.getValue();
    }

    private final void h1(List list) {
    }

    private final void i1(String str, String str2) {
        String str3;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", str);
        if (str2 != null) {
            hashMap.put("skuId", str2);
        }
        hj.i iVar = hj.i.f61672a;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig == null || (str3 = logViewConfig.f()) == null) {
            str3 = "";
        }
        iVar.p(str3, hashMap);
    }

    /* access modifiers changed from: private */
    public final void j1(String str, Integer num, String str2) {
        String f11;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", "pay_result");
        hashMap.put("sku_id", str);
        hashMap.put("fail_code", String.valueOf(num));
        String str3 = "";
        if (str2 == null) {
            str2 = str3;
        }
        hashMap.put("fail_message", str2);
        hashMap.put("order_id", this.f1946e);
        String str4 = this.f1944c;
        if (str4 == null) {
            str4 = str3;
        }
        hashMap.put("trace_id", str4);
        hashMap.put("result_type", "result_fail");
        hj.i iVar = hj.i.f61672a;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (f11 = logViewConfig.f()) == null)) {
            str3 = f11;
        }
        iVar.s(str3, "purchase", hashMap);
    }

    /* access modifiers changed from: private */
    public final void k1(String str) {
        String f11;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", "pay_result");
        hashMap.put("sku_id", str);
        hashMap.put("order_id", this.f1946e);
        String str2 = this.f1944c;
        String str3 = "";
        if (str2 == null) {
            str2 = str3;
        }
        hashMap.put("trace_id", str2);
        hashMap.put("result_type", "result_success");
        hj.i iVar = hj.i.f61672a;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (f11 = logViewConfig.f()) == null)) {
            str3 = f11;
        }
        iVar.s(str3, "purchase", hashMap);
    }

    private final void l1(MemberDetail memberDetail) {
        int i11;
        MembershipDetailType membershipDetailType;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        MemberInfo memberInfo;
        boolean z10;
        ViewGroup.LayoutParams layoutParams;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        String str;
        ImageView imageView;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        ImageView imageView2;
        AppCompatTextView appCompatTextView7;
        AppCompatTextView appCompatTextView8;
        ViewGroup.LayoutParams layoutParams2;
        AppCompatTextView appCompatTextView9;
        AppCompatTextView appCompatTextView10;
        AppCompatTextView appCompatTextView11;
        ImageView imageView3;
        AppCompatTextView appCompatTextView12;
        AppCompatTextView appCompatTextView13;
        PointInfo pointInfo;
        boolean z11 = true;
        LinearLayout.LayoutParams layoutParams3 = null;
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
        int i12 = b.f55244a[membershipDetailType.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            Context context = getContext();
            if (context != null) {
                if (memberDetail != null) {
                    memberInfo = memberDetail.getMemberInfo();
                } else {
                    memberInfo = null;
                }
                IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
                if (iMemberApi != null) {
                    z10 = iMemberApi.f();
                } else {
                    z10 = false;
                }
                if (z10) {
                    n nVar = (n) getMViewBinding();
                    if (!(nVar == null || (appCompatTextView8 = nVar.f64146s) == null)) {
                        appCompatTextView8.setTextColor(context.getColor(R$color.yellow_dark_90));
                    }
                    n nVar2 = (n) getMViewBinding();
                    if (!(nVar2 == null || (appCompatTextView7 = nVar2.f64146s) == null)) {
                        appCompatTextView7.setText(getString(R$string.member_premium));
                    }
                    n nVar3 = (n) getMViewBinding();
                    if (!(nVar3 == null || (imageView2 = nVar3.f64137j) == null)) {
                        imageView2.setVisibility(0);
                    }
                } else {
                    n nVar4 = (n) getMViewBinding();
                    if (!(nVar4 == null || (appCompatTextView6 = nVar4.f64146s) == null)) {
                        appCompatTextView6.setTextColor(context.getColor(R$color.white_80));
                    }
                    n nVar5 = (n) getMViewBinding();
                    if (!(nVar5 == null || (appCompatTextView5 = nVar5.f64146s) == null)) {
                        appCompatTextView5.setText(getString(R$string.member_free_plan));
                    }
                    n nVar6 = (n) getMViewBinding();
                    if (!(nVar6 == null || (imageView = nVar6.f64137j) == null)) {
                        imageView.setVisibility(8);
                    }
                }
                n nVar7 = (n) getMViewBinding();
                if (!(nVar7 == null || (appCompatTextView4 = nVar7.f64144q) == null)) {
                    int i13 = R$string.member_date_left;
                    if (memberInfo != null) {
                        str = memberInfo.getExpiryDate();
                    } else {
                        str = null;
                    }
                    appCompatTextView4.setText(getString(i13, str));
                }
                n nVar8 = (n) getMViewBinding();
                if (!(nVar8 == null || (appCompatTextView3 = nVar8.f64144q) == null)) {
                    appCompatTextView3.setVisibility(0);
                }
                n nVar9 = (n) getMViewBinding();
                if (nVar9 == null || (appCompatTextView2 = nVar9.f64146s) == null) {
                    layoutParams = null;
                } else {
                    layoutParams = appCompatTextView2.getLayoutParams();
                }
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
                }
                if (layoutParams3 != null) {
                    layoutParams3.setMarginStart(a0.a(4.0f));
                }
                n nVar10 = (n) getMViewBinding();
                if (!(nVar10 == null || (appCompatTextView = nVar10.f64146s) == null)) {
                    appCompatTextView.requestLayout();
                }
            }
        } else if (i12 == 4 || i12 == 5) {
            n nVar11 = (n) getMViewBinding();
            if (!(nVar11 == null || (appCompatTextView13 = nVar11.f64146s) == null)) {
                appCompatTextView13.setText(getString(R$string.member_free_plan));
            }
            Context context2 = getContext();
            if (context2 != null) {
                n nVar12 = (n) getMViewBinding();
                if (!(nVar12 == null || (appCompatTextView12 = nVar12.f64146s) == null)) {
                    appCompatTextView12.setTextColor(context2.getColor(R$color.white_80));
                }
                n nVar13 = (n) getMViewBinding();
                if (!(nVar13 == null || (imageView3 = nVar13.f64137j) == null)) {
                    imageView3.setVisibility(8);
                }
                n nVar14 = (n) getMViewBinding();
                if (!(nVar14 == null || (appCompatTextView11 = nVar14.f64144q) == null)) {
                    appCompatTextView11.setVisibility(8);
                }
                n nVar15 = (n) getMViewBinding();
                if (nVar15 == null || (appCompatTextView10 = nVar15.f64146s) == null) {
                    layoutParams2 = null;
                } else {
                    layoutParams2 = appCompatTextView10.getLayoutParams();
                }
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                }
                if (layoutParams3 != null) {
                    layoutParams3.setMarginStart(a0.a(12.0f));
                }
                n nVar16 = (n) getMViewBinding();
                if (!(nVar16 == null || (appCompatTextView9 = nVar16.f64146s) == null)) {
                    appCompatTextView9.requestLayout();
                }
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (memberDetail != null) {
            Collection memberAgreements = memberDetail.getMemberAgreements();
            if (memberAgreements != null && !memberAgreements.isEmpty()) {
                z11 = false;
            }
            if (!z11) {
                n nVar17 = (n) getMViewBinding();
                if (!(nVar17 == null || (textView6 = nVar17.f64143p) == null)) {
                    textView6.setVisibility(0);
                }
                n nVar18 = (n) getMViewBinding();
                if (!(nVar18 == null || (textView5 = nVar18.f64142o) == null)) {
                    textView5.setVisibility(0);
                }
                n nVar19 = (n) getMViewBinding();
                if (!(nVar19 == null || (textView4 = nVar19.f64143p) == null)) {
                    List<MemberAgreement> memberAgreements2 = memberDetail.getMemberAgreements();
                    Intrinsics.e(memberAgreements2);
                    textView4.setText(memberAgreements2.get(0).getTitle());
                }
                n nVar20 = (n) getMViewBinding();
                if (!(nVar20 == null || (textView3 = nVar20.f64142o) == null)) {
                    List<MemberAgreement> memberAgreements3 = memberDetail.getMemberAgreements();
                    Intrinsics.e(memberAgreements3);
                    textView3.setText(memberAgreements3.get(0).getContent());
                }
            } else {
                n nVar21 = (n) getMViewBinding();
                if (!(nVar21 == null || (textView2 = nVar21.f64143p) == null)) {
                    textView2.setVisibility(8);
                }
                n nVar22 = (n) getMViewBinding();
                if (!(nVar22 == null || (textView = nVar22.f64142o) == null)) {
                    textView.setVisibility(8);
                }
            }
        }
        v1();
        p1(i11);
        g1();
    }

    private final void m1(SkuData skuData) {
        List list;
        List list2;
        int i11;
        List<Object> list3;
        RecyclerView recyclerView;
        PointInfo pointInfo;
        List<SkuItem> skuList = skuData.getSkuList();
        List<Object> list4 = null;
        if (skuList != null) {
            list = CollectionsKt.K0(skuList, 3);
        } else {
            list = null;
        }
        if (list == null) {
            list = CollectionsKt.l();
        }
        List<SkuItem> skuPointList = skuData.getSkuPointList();
        if (skuPointList != null) {
            list2 = CollectionsKt.K0(skuPointList, 3);
        } else {
            list2 = null;
        }
        if (list2 == null) {
            list2 = CollectionsKt.l();
        }
        Iterable<SkuItem> iterable = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (SkuItem skuItem : iterable) {
            skuItem.setMemberDetail(this.f1948g);
            arrayList.add(skuItem);
        }
        MemberDetail memberDetail = this.f1948g;
        int i12 = 0;
        if (memberDetail == null || (pointInfo = memberDetail.getPointInfo()) == null) {
            i11 = 0;
        } else {
            i11 = pointInfo.getPoint();
        }
        Iterable<SkuItem> iterable2 = list2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable2, 10));
        for (SkuItem skuItem2 : iterable2) {
            skuItem2.setUserPoints(Integer.valueOf(i11));
            arrayList2.add(skuItem2);
        }
        k kVar = this.f1952k;
        if (kVar != null) {
            list3 = kVar.getData();
        } else {
            list3 = null;
        }
        if (Intrinsics.c(list3, CollectionsKt.U0(arrayList))) {
            i iVar = this.f1953l;
            if (iVar != null) {
                list4 = iVar.getData();
            }
            if (Intrinsics.c(list4, CollectionsKt.U0(arrayList2))) {
                return;
            }
        }
        for (Object next : arrayList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            SkuItem skuItem3 = (SkuItem) next;
            String hotIcon = skuItem3.getHotIcon();
            if (!(hotIcon == null || hotIcon.length() == 0)) {
                this.f1957p = skuItem3;
                this.f1958q = i12;
            }
            i12 = i13;
        }
        k kVar2 = new k(CollectionsKt.U0(arrayList));
        kVar2.l(R$id.item_root);
        kVar2.G1(this.f1958q);
        kVar2.F1(new m(this));
        this.f1952k = kVar2;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (recyclerView = nVar.f64138k) == null)) {
            recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
            if (recyclerView.getItemDecorationCount() <= 0) {
                recyclerView.addItemDecoration(new com.transsion.member.adapter.a(3, a0.a(12.0f)));
            }
            recyclerView.setAdapter(this.f1952k);
        }
        i iVar2 = new i(CollectionsKt.U0(arrayList2));
        iVar2.l(R$id.item_root);
        iVar2.F1(new n(this));
        this.f1953l = iVar2;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit n1(MemberFragment memberFragment, SkuItem skuItem, View view) {
        Intrinsics.h(skuItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        memberFragment.f1957p = skuItem;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o1(MemberFragment memberFragment, SkuItem skuItem, View view) {
        Intrinsics.h(skuItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            return Unit.f74408a;
        }
        a.C0299a aVar = lg.a.f27369a;
        String skuId = skuItem.getSkuId();
        String coin = skuItem.getCoin();
        a.C0299a.g(aVar, "The productId and coins: " + skuId + ", " + coin, false, 2, (Object) null);
        String duration = skuItem.getDuration();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(duration);
        sb2.append("_reward");
        memberFragment.i1(sb2.toString(), skuItem.getSkuId());
        memberFragment.e1(skuItem);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        if (r0 != false) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q1(java.lang.String r10, boolean r11) {
        /*
            r9 = this;
            com.transsion.memberapi.MemberDetail r0 = r9.f1948g
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.transsion.memberapi.MemberInfo r0 = r0.getMemberInfo()
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isActive()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            r3 = 2
            if (r0 == 0) goto L_0x002b
            com.transsion.memberapi.MemberDetail r0 = r9.f1948g
            r4 = 1
            if (r0 == 0) goto L_0x0027
            com.transsion.memberapi.MemberInfo r0 = r0.getMemberInfo()
            if (r0 == 0) goto L_0x0027
            int r0 = r0.getMemberType()
            if (r0 != r3) goto L_0x0027
            r0 = r4
            goto L_0x0028
        L_0x0027:
            r0 = r1
        L_0x0028:
            if (r0 == 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r4 = r1
        L_0x002c:
            r9.f1961t = r4
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "before pay isPremium: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r5 = 0
            lg.a.C0299a.g(r0, r4, r1, r3, r5)
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            androidx.fragment.app.FragmentActivity r1 = r9.getActivity()
            boolean r3 = r1 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto L_0x0055
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            goto L_0x0056
        L_0x0055:
            r1 = r5
        L_0x0056:
            if (r1 == 0) goto L_0x0078
            com.transsion.payment.lib.f$a r3 = com.transsion.payment.lib.f.f56683b
            com.transsion.payment.lib.f r3 = r3.a()
            r4 = 0
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            com.transsion.member.MemberFragment$startPay$1$1 r7 = new com.transsion.member.MemberFragment$startPay$1$1
            r7.<init>(r9, r10, r0)
            com.transsion.member.o r8 = new com.transsion.member.o
            r8.<init>(r9, r10)
            r5 = 0
            r6 = 0
            r0 = r3
            r2 = r10
            r3 = r4
            r4 = r5
            r5 = r11
            r0.e(r1, r2, r3, r4, r5, r6, r7, r8)
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.q1(java.lang.String, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final Unit r1(MemberFragment memberFragment, String str, String str2) {
        Intrinsics.h(str2, "orderId");
        memberFragment.f1946e = str2;
        f fVar = f.f52521a;
        String str3 = memberFragment.f1943b;
        String str4 = memberFragment.f1944c;
        if (str4 == null) {
            str4 = "";
        }
        f.b(fVar, "memberdetail", str3, str2, str4, str, (String) null, 32, (Object) null);
        return Unit.f74408a;
    }

    private final void s1(float f11) {
        n nVar;
        ConstraintLayout constraintLayout;
        if (isAdded() && (nVar = (n) getMViewBinding()) != null && (constraintLayout = nVar.f64141n) != null) {
            constraintLayout.setBackgroundColor(I0(androidx.core.content.b.getColor(requireContext(), R$color.gray_dark_00), RangesKt.h(f11, 1.0f)));
        }
    }

    /* JADX WARNING: type inference failed for: r15v12, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r15v26, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void t1(com.transsnet.loginapi.bean.UserInfo r15) {
        /*
            r14 = this;
            if (r15 != 0) goto L_0x0003
            return
        L_0x0003:
            g4.a r0 = r14.getMViewBinding()
            wm.n r0 = (wm.n) r0
            if (r0 == 0) goto L_0x012e
            int r1 = r15.getUserType()
            r2 = 1
            java.lang.String r3 = "avatarBg"
            java.lang.String r4 = "ivAvatarPremium"
            r5 = 0
            r6 = 8
            r7 = 0
            if (r1 != r2) goto L_0x00a7
            android.view.View r1 = r0.f64129b
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            r1.setVisibility(r5)
            com.google.android.material.imageview.ShapeableImageView r1 = r0.f64132e
            kotlin.jvm.internal.Intrinsics.g(r1, r4)
            r1.setVisibility(r5)
            ej.f$a r1 = ej.f.f61182a
            com.google.android.material.imageview.ShapeableImageView r2 = r0.f64132e
            android.content.Context r2 = r2.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            ej.f$b r1 = r1.m(r2)
            java.lang.String r2 = r15.getAvatar()
            ej.f$b r1 = r1.g(r2)
            int r2 = com.tn.lib.widget.R$mipmap.profile_default_avatar
            ej.f$b r1 = r1.i(r2)
            com.google.android.material.imageview.ShapeableImageView r2 = r0.f64132e
            kotlin.jvm.internal.Intrinsics.g(r2, r4)
            r1.d(r2)
            androidx.core.text.a r1 = androidx.core.text.a.c()
            java.lang.String r15 = r15.getNickname()
            androidx.core.text.t r2 = androidx.core.text.u.f9769a
            java.lang.String r15 = r1.m(r15, r2)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f64135h
            r1.setText(r15)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            r15.setOnClickListener(r7)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            r15.setCompoundDrawablesRelative(r7, r7, r7, r7)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            boolean r1 = r15 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L_0x007b
            androidx.constraintlayout.widget.ConstraintLayout$b r15 = (androidx.constraintlayout.widget.ConstraintLayout.b) r15
            goto L_0x007c
        L_0x007b:
            r15 = r7
        L_0x007c:
            if (r15 == 0) goto L_0x0085
            int r1 = gk.b.a(r6)
            r15.setMarginStart(r1)
        L_0x0085:
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            r15.requestLayout()
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64144q
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            boolean r1 = r15 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L_0x0097
            r7 = r15
            androidx.constraintlayout.widget.ConstraintLayout$b r7 = (androidx.constraintlayout.widget.ConstraintLayout.b) r7
        L_0x0097:
            if (r7 == 0) goto L_0x00a0
            int r15 = gk.b.a(r6)
            r7.setMarginStart(r15)
        L_0x00a0:
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64144q
            r15.requestLayout()
            goto L_0x012e
        L_0x00a7:
            android.view.View r15 = r0.f64129b
            kotlin.jvm.internal.Intrinsics.g(r15, r3)
            r15.setVisibility(r6)
            com.google.android.material.imageview.ShapeableImageView r15 = r0.f64132e
            kotlin.jvm.internal.Intrinsics.g(r15, r4)
            r15.setVisibility(r6)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            android.content.Context r1 = r14.getContext()
            if (r1 == 0) goto L_0x00c6
            int r2 = com.transsion.member.R$string.member_login
            java.lang.String r1 = r1.getString(r2)
            goto L_0x00c7
        L_0x00c6:
            r1 = r7
        L_0x00c7:
            r15.setText(r1)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            android.content.Context r1 = r14.getContext()
            if (r1 == 0) goto L_0x00d9
            int r2 = com.tn.lib.widget.R$mipmap.ic_arrow_right_for_member
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            goto L_0x00da
        L_0x00d9:
            r1 = r7
        L_0x00da:
            r15.setCompoundDrawablesRelativeWithIntrinsicBounds((android.graphics.drawable.Drawable) r7, (android.graphics.drawable.Drawable) r7, (android.graphics.drawable.Drawable) r1, (android.graphics.drawable.Drawable) r7)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            r15.setCompoundDrawablePadding(r5)
            androidx.appcompat.widget.AppCompatTextView r8 = r0.f64135h
            java.lang.String r15 = "ivName"
            kotlin.jvm.internal.Intrinsics.g(r8, r15)
            com.transsion.member.p r11 = new com.transsion.member.p
            r11.<init>(r14)
            r12 = 1
            r13 = 0
            r9 = 0
            jg.c.c(r8, r9, r11, r12, r13)
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            boolean r1 = r15 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L_0x0102
            androidx.constraintlayout.widget.ConstraintLayout$b r15 = (androidx.constraintlayout.widget.ConstraintLayout.b) r15
            goto L_0x0103
        L_0x0102:
            r15 = r7
        L_0x0103:
            r1 = 12
            if (r15 == 0) goto L_0x010e
            int r2 = gk.b.a(r1)
            r15.setMarginStart(r2)
        L_0x010e:
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64135h
            r15.requestLayout()
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64144q
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            boolean r2 = r15 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r2 == 0) goto L_0x0120
            r7 = r15
            androidx.constraintlayout.widget.ConstraintLayout$b r7 = (androidx.constraintlayout.widget.ConstraintLayout.b) r7
        L_0x0120:
            if (r7 == 0) goto L_0x0129
            int r15 = gk.b.a(r1)
            r7.setMarginStart(r15)
        L_0x0129:
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f64144q
            r15.requestLayout()
        L_0x012e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.t1(com.transsnet.loginapi.bean.UserInfo):void");
    }

    /* access modifiers changed from: private */
    public static final Unit u1(MemberFragment memberFragment, View view) {
        Intrinsics.h(view, "it");
        ILoginApi mLoginApi = memberFragment.getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.g(memberFragment);
        }
        ILoginApi mLoginApi2 = memberFragment.getMLoginApi();
        if (mLoginApi2 != null) {
            Context requireContext = memberFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            mLoginApi2.j(requireContext);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: type inference failed for: r2v1 */
    /* JADX WARNING: type inference failed for: r2v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r2v5, types: [android.widget.ImageView] */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void v1() {
        /*
            r4 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<com.transsion.rewardscenterapi.IRewardsCenterApi> r2 = com.transsion.rewardscenterapi.IRewardsCenterApi.class
            java.lang.Object r1 = com.therouter.TheRouter.d(r2, r1)
            com.transsion.rewardscenterapi.IRewardsCenterApi r1 = (com.transsion.rewardscenterapi.IRewardsCenterApi) r1
            r2 = 0
            if (r1 == 0) goto L_0x0013
            com.transsion.rewardscenterapi.RewardsCenterData r1 = r1.a()
            goto L_0x0014
        L_0x0013:
            r1 = r2
        L_0x0014:
            if (r1 == 0) goto L_0x0022
            com.transsion.rewardscenterapi.Lottery r3 = r1.getLottery()
            if (r3 == 0) goto L_0x0022
            java.lang.String r3 = r3.getActivityId()
            if (r3 != 0) goto L_0x0024
        L_0x0022:
            java.lang.String r3 = "0"
        L_0x0024:
            int r3 = java.lang.Integer.parseInt(r3)
            if (r3 <= 0) goto L_0x002c
            r3 = 1
            goto L_0x002d
        L_0x002c:
            r3 = r0
        L_0x002d:
            if (r1 == 0) goto L_0x003a
            com.transsion.rewardscenterapi.Lottery r1 = r1.getLottery()
            if (r1 == 0) goto L_0x003a
            java.lang.String r1 = r1.getBgImage()
            goto L_0x003b
        L_0x003a:
            r1 = r2
        L_0x003b:
            if (r3 == 0) goto L_0x0092
            g4.a r3 = r4.getMViewBinding()
            wm.n r3 = (wm.n) r3
            if (r3 == 0) goto L_0x004c
            android.widget.ImageView r3 = r3.f64139l
            if (r3 == 0) goto L_0x004c
            r3.setVisibility(r0)
        L_0x004c:
            g4.a r0 = r4.getMViewBinding()
            wm.n r0 = (wm.n) r0
            if (r0 == 0) goto L_0x005d
            android.widget.TextView r0 = r0.f64145r
            if (r0 == 0) goto L_0x005d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            goto L_0x005e
        L_0x005d:
            r0 = r2
        L_0x005e:
            boolean r3 = r0 instanceof android.widget.LinearLayout.LayoutParams
            if (r3 == 0) goto L_0x0065
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            goto L_0x0066
        L_0x0065:
            r0 = r2
        L_0x0066:
            if (r0 == 0) goto L_0x0070
            r3 = -20
            int r3 = gk.b.a(r3)
            r0.topMargin = r3
        L_0x0070:
            g4.a r0 = r4.getMViewBinding()
            wm.n r0 = (wm.n) r0
            if (r0 == 0) goto L_0x007a
            android.widget.ImageView r2 = r0.f64139l
        L_0x007a:
            android.content.Context r0 = r4.getContext()
            if (r0 == 0) goto L_0x00c6
            if (r2 == 0) goto L_0x00c6
            android.content.Context r0 = r4.requireContext()
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with((android.content.Context) r0)
            com.bumptech.glide.RequestBuilder r0 = r0.load((java.lang.String) r1)
            r0.into((android.widget.ImageView) r2)
            goto L_0x00c6
        L_0x0092:
            g4.a r0 = r4.getMViewBinding()
            wm.n r0 = (wm.n) r0
            if (r0 == 0) goto L_0x00a3
            android.widget.ImageView r0 = r0.f64139l
            if (r0 == 0) goto L_0x00a3
            r1 = 8
            r0.setVisibility(r1)
        L_0x00a3:
            g4.a r0 = r4.getMViewBinding()
            wm.n r0 = (wm.n) r0
            if (r0 == 0) goto L_0x00b4
            android.widget.TextView r0 = r0.f64145r
            if (r0 == 0) goto L_0x00b4
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            goto L_0x00b5
        L_0x00b4:
            r0 = r2
        L_0x00b5:
            boolean r1 = r0 instanceof android.widget.LinearLayout.LayoutParams
            if (r1 == 0) goto L_0x00bc
            r2 = r0
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
        L_0x00bc:
            if (r2 == 0) goto L_0x00c6
            r0 = 16
            int r0 = gk.b.a(r0)
            r2.topMargin = r0
        L_0x00c6:
            g4.a r0 = r4.getMViewBinding()
            wm.n r0 = (wm.n) r0
            if (r0 == 0) goto L_0x00d5
            android.widget.TextView r0 = r0.f64145r
            if (r0 == 0) goto L_0x00d5
            r0.requestLayout()
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.v1():void");
    }

    public final void L0() {
        if (N0().isAdded()) {
            N0().dismissAllowingStateLoss();
        } else {
            a.C0299a.g(lg.a.f27369a, "Dialog not is added", false, 2, (Object) null);
        }
    }

    /* renamed from: P0 */
    public n getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n c11 = n.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        RelativeLayout relativeLayout;
        TextView textView;
        AppCompatImageView appCompatImageView;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (appCompatImageView = nVar.f64133f) == null)) {
            appCompatImageView.setOnClickListener(new j(this));
        }
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (textView = nVar2.f64145r) == null)) {
            jg.c.c(textView, 0, new q(this), 1, (Object) null);
        }
        n nVar3 = (n) getMViewBinding();
        if (nVar3 != null && (relativeLayout = nVar3.f64131d) != null) {
            jg.c.c(relativeLayout, 0, new r(this), 1, (Object) null);
        }
    }

    public void initViewData() {
        ILoginApi mLoginApi;
        M0();
        if (b1() && (mLoginApi = getMLoginApi()) != null) {
            mLoginApi.g(this);
        }
        this.f1950i = registerForActivityResult(new j(), new s());
        n nVar = (n) getMViewBinding();
        if (nVar != null) {
            if (getActivity() instanceof MemberActivity) {
                nVar.f64133f.setVisibility(0);
            } else {
                nVar.f64133f.setVisibility(8);
            }
            nVar.f64147t.setOnClickListener(new t(this));
            J0();
            s1(0.0f);
        }
    }

    public void initViewModel() {
        MemberViewModel O0 = O0();
        O0.D().j(getViewLifecycleOwner(), new d(new u(this)));
        O0.K().j(getViewLifecycleOwner(), new d(new v(this)));
        O0.H().j(getViewLifecycleOwner(), new d(new w(this)));
        O0.M().j(getViewLifecycleOwner(), new d(new x(this)));
        O0.L().j(getViewLifecycleOwner(), new d(new y(this)));
        O0().O();
        t1(this.f1947f);
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void loadDefaultData() {
        boolean z10;
        boolean z11;
        TextView textView;
        RecyclerView recyclerView;
        TextView textView2;
        int i11;
        RecyclerView recyclerView2;
        Class<IMemberApi> cls = IMemberApi.class;
        super.loadDefaultData();
        try {
            Result.Companion companion = Result.Companion;
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(cls, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.f();
            } else {
                z10 = false;
            }
            IMemberApi iMemberApi2 = (IMemberApi) TheRouter.d(cls, new Object[0]);
            if (iMemberApi2 != null) {
                z11 = iMemberApi2.c();
            } else {
                z11 = false;
            }
            if (z10) {
                n nVar = (n) getMViewBinding();
                if (!(nVar == null || (recyclerView2 = nVar.f64138k) == null)) {
                    recyclerView2.setVisibility(0);
                }
                n nVar2 = (n) getMViewBinding();
                if (!(nVar2 == null || (textView2 = nVar2.f64145r) == null)) {
                    if (z11) {
                        i11 = R$string.member_renew_now;
                    } else {
                        i11 = R$string.member_pay_now;
                    }
                    textView2.setText(getString(i11));
                }
            } else {
                n nVar3 = (n) getMViewBinding();
                if (!(nVar3 == null || (recyclerView = nVar3.f64138k) == null)) {
                    recyclerView.setVisibility(8);
                }
                n nVar4 = (n) getMViewBinding();
                if (!(nVar4 == null || (textView = nVar4.f64145r) == null)) {
                    textView.setText(getString(R$string.member_redeem));
                }
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public void logResume() {
        super.logResume();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("memberdetail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onClick(View view) {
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
            r2.f1947f = r3
            if (r3 == 0) goto L_0x0019
            java.lang.String r3 = r3.getUserId()
            goto L_0x001a
        L_0x0019:
            r3 = r0
        L_0x001a:
            r2.f1959r = r3
            com.transsnet.loginapi.bean.UserInfo r3 = r2.f1947f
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
            com.transsnet.loginapi.bean.UserInfo r3 = r2.f1947f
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
            r2.f1962u = r3
            hj.b r3 = r2.getLogViewConfig()
            if (r3 == 0) goto L_0x006b
            java.util.HashMap r3 = r3.g()
            if (r3 == 0) goto L_0x006b
            java.lang.String r0 = "scene_id"
            java.lang.String r1 = r2.f1943b
            java.lang.Object r3 = r3.put(r0, r1)
            java.lang.String r3 = (java.lang.String) r3
        L_0x006b:
            java.lang.String r3 = r2.f1942a
            java.lang.String r0 = "source"
            if (r3 == 0) goto L_0x0086
            hj.b r3 = r2.getLogViewConfig()
            if (r3 == 0) goto L_0x00b7
            java.util.HashMap r3 = r3.g()
            if (r3 == 0) goto L_0x00b7
            java.lang.String r1 = r2.f1942a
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment.onCreate(android.os.Bundle):void");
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
                f1();
                logResume();
            }
        }
        com.transsion.baseui.activity.k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        f1();
        O0().y();
    }

    public void onLogout() {
        a.C0800a.b(this);
        f1();
        O0().y();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        RecyclerView recyclerView;
        String str;
        String str2;
        super.onResume();
        f1();
        boolean isVisible = isVisible();
        com.transsion.baseui.activity.k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (recyclerView = nVar.f64138k) == null || recyclerView.getVisibility() != 0)) {
            f fVar = f.f52521a;
            String str3 = this.f1943b;
            if (str3 == null) {
                str = "";
            } else {
                str = str3;
            }
            String str4 = this.f1944c;
            if (str4 == null) {
                str2 = "";
            } else {
                str2 = str4;
            }
            fVar.d("memberdetail", str, str2, "", this.f1945d);
        }
        if (this.f1956o) {
            this.f1956o = false;
        } else {
            O0().y();
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        if (b1()) {
            t1(userInfo);
        }
    }

    public final void p1(int i11) {
        List<SkuItem> skuPointList;
        PointInfo pointInfo;
        MemberDetail memberDetail = this.f1948g;
        if (!(memberDetail == null || (pointInfo = memberDetail.getPointInfo()) == null)) {
            pointInfo.setPoint(i11);
        }
        SkuData J = O0().J();
        if (J != null && (skuPointList = J.getSkuPointList()) != null) {
            h1(skuPointList);
        }
    }

    public void retryLoadData() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.a(iMemberApi, (Function0) null, 1, (Object) null);
        }
    }

    public final void showLoading() {
        N0().l0(this, "LoadingDialog");
    }
}
