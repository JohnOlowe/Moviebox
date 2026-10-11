package com.transsion.room.sub.fragment.subscription;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bq.t;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.g;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.room.sub.bean.subscription.PagerTrending;
import com.transsion.room.sub.bean.subscription.SubscriptionFeedBean;
import com.transsion.room.sub.bean.subscription.SubscriptionStatsBean;
import com.transsion.room.sub.bean.subscription.TopicItemTrending;
import com.transsion.room.sub.bean.subscription.UgcTrendingHomeBean;
import com.transsion.room.sub.view.SubscriptionLoadMoreView;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionFeedListViewModel;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionViewModel;
import com.transsion.room.sub.viewmodel.subscription.UgcTrendingHomeViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import iq.h;
import iq.i;
import iq.j;
import iq.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import r6.f;

@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0003=\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u001d\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0007J\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u00182\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\u0007J\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u0007J\u0017\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020!H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u0007J\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0007J\u000f\u00104\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\u0007J\u000f\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u0007J\u001f\u00109\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020!H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u0010<J#\u0010?\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010!2\b\u0010>\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bA\u0010$J\u0019\u0010B\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bB\u0010<J\u0017\u0010E\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u000bH\u0016¢\u0006\u0004\bG\u0010\u0007J\u0017\u0010H\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bH\u0010FJ\u000f\u0010I\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010\u0007J\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u000bH\u0016¢\u0006\u0004\bM\u0010\u0007J\u000f\u0010N\u001a\u00020\u000bH\u0016¢\u0006\u0004\bN\u0010\u0007J\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010\u0007J\u000f\u0010S\u001a\u00020\u000bH\u0016¢\u0006\u0004\bS\u0010\u0007R\u0018\u0010U\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010XR\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010o\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010cR\u0016\u0010v\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010cR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0001\u001a\u0004\u0018\u000108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b;\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b9\u0010\u0001R#\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010cR\u0018\u0010\u0001\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010TR\u0018\u0010\u0001\u001a\u00020^8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`¨\u0006\u0001"}, d2 = {"Lcom/transsion/room/sub/fragment/subscription/SubscriptionFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lbq/t;", "Lcom/transsion/room/sub/adapter/subscription/a;", "Ldz/a;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "S0", "()Z", "", "K0", "E0", "Q0", "V0", "L0", "T0", "", "Lcom/transsion/room/sub/bean/subscription/ItemTrending;", "feedItems", "a1", "(Ljava/util/List;)V", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Z0", "Lcom/transsion/room/sub/adapter/subscription/k;", "N0", "()Lcom/transsion/room/sub/adapter/subscription/k;", "Lcom/transsion/room/sub/adapter/subscription/c;", "F0", "()Lcom/transsion/room/sub/adapter/subscription/c;", "I0", "", "userId", "z0", "(Ljava/lang/String;)V", "item", "", "bottomFragmentIndex", "C0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "Y0", "y0", "Landroid/view/LayoutInflater;", "inflater", "B0", "(Landroid/view/LayoutInflater;)Lbq/t;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "loadDefaultData", "initViewData", "initViewModel", "initListener", "retryLoadData", "isLike", "ugcVideoId", "u", "(ZLjava/lang/String;)V", "r", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "a", "title", "H", "(Ljava/lang/String;Ljava/lang/String;)V", "b", "D", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "onLogout", "onUpdateUserInfo", "onPause", "hidden", "onHiddenChanged", "(Z)V", "onResume", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "logResume", "logPause", "Ljava/lang/String;", "cursorFeed", "pageNext", "c", "Ljava/lang/Boolean;", "isFirstFeedDataRequest", "d", "hasMoreFeedData", "e", "hasMoreUgcHomeData", "", "f", "J", "firstLoadStartTimeMillis", "g", "Z", "hasFollowings", "h", "isLoginRefresh", "Lsj/b;", "i", "Lsj/b;", "mExposureHelper", "j", "mExposureRecommendHelper", "k", "Lcom/transsion/room/sub/adapter/subscription/c;", "sFeedAdapter", "l", "Lcom/transsion/room/sub/adapter/subscription/k;", "sFeedTrendingAdapter", "m", "isLoading", "n", "isUgcTrendingHomeLoading", "Lcom/transsion/room/sub/fragment/subscription/SubscriptionFragment$TabType;", "o", "Lcom/transsion/room/sub/fragment/subscription/SubscriptionFragment$TabType;", "mCurrentTab", "Lcom/transsion/room/sub/viewmodel/subscription/SubscriptionViewModel;", "p", "Lcom/transsion/room/sub/viewmodel/subscription/SubscriptionViewModel;", "viewModel", "Lcom/transsion/room/sub/viewmodel/subscription/SubscriptionFeedListViewModel;", "q", "Lcom/transsion/room/sub/viewmodel/subscription/SubscriptionFeedListViewModel;", "feedListViewModel", "Lcom/transsion/room/sub/viewmodel/likes/UgcLikesViewModel;", "Lcom/transsion/room/sub/viewmodel/likes/UgcLikesViewModel;", "ugcLikesViewModel", "Lcom/transsion/room/sub/viewmodel/subscription/UgcTrendingHomeViewModel;", "s", "Lcom/transsion/room/sub/viewmodel/subscription/UgcTrendingHomeViewModel;", "ugcHomeViewModel", "Lcom/transsion/room/sub/viewmodel/subscription/a;", "t", "Lcom/transsion/room/sub/viewmodel/subscription/a;", "subUnsubViewModel", "Lcom/transsion/share/share/ShareDialogFragment;", "Lcom/transsion/share/share/ShareDialogFragment;", "shareDialog", "Lcom/transsnet/loginapi/ILoginApi;", "v", "Lkotlin/Lazy;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "w", "isSelf", "x", "pageFrom", "y", "resumeTimeStamp", "z", "TabType", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubscriptionFragment extends PageStatusFragment<t> implements com.transsion.room.sub.adapter.subscription.a, dz.a, g {

    /* renamed from: z  reason: collision with root package name */
    public static final a f60580z = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f60581a;

    /* renamed from: b  reason: collision with root package name */
    private String f60582b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f60583c;

    /* renamed from: d  reason: collision with root package name */
    private Boolean f60584d;

    /* renamed from: e  reason: collision with root package name */
    private Boolean f60585e;

    /* renamed from: f  reason: collision with root package name */
    private long f60586f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f60587g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f60588h;

    /* renamed from: i  reason: collision with root package name */
    private sj.b f60589i;

    /* renamed from: j  reason: collision with root package name */
    private sj.b f60590j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public com.transsion.room.sub.adapter.subscription.c f60591k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public k f60592l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f60593m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f60594n;

    /* renamed from: o  reason: collision with root package name */
    private TabType f60595o = TabType.HOTTEST;

    /* renamed from: p  reason: collision with root package name */
    private SubscriptionViewModel f60596p;

    /* renamed from: q  reason: collision with root package name */
    private SubscriptionFeedListViewModel f60597q;

    /* renamed from: r  reason: collision with root package name */
    private UgcLikesViewModel f60598r;

    /* renamed from: s  reason: collision with root package name */
    private UgcTrendingHomeViewModel f60599s;

    /* renamed from: t  reason: collision with root package name */
    private com.transsion.room.sub.viewmodel.subscription.a f60600t;

    /* renamed from: u  reason: collision with root package name */
    private ShareDialogFragment f60601u;

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f60602v = LazyKt.b(new iq.a());

    /* renamed from: w  reason: collision with root package name */
    private boolean f60603w;

    /* renamed from: x  reason: collision with root package name */
    private String f60604x = "";

    /* renamed from: y  reason: collision with root package name */
    private long f60605y;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/room/sub/fragment/subscription/SubscriptionFragment$TabType;", "", "apiValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getApiValue", "()Ljava/lang/String;", "FOR_U", "LATEST", "HOTTEST", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum TabType {
        FOR_U("ForYou"),
        LATEST("Latest"),
        HOTTEST("New");
        
        private final String apiValue;

        static {
            TabType[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private TabType(String str) {
            this.apiValue = str;
        }

        public static EnumEntries<TabType> getEntries() {
            return $ENTRIES;
        }

        public final String getApiValue() {
            return this.apiValue;
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubscriptionFragment a() {
            Bundle bundle = new Bundle();
            SubscriptionFragment subscriptionFragment = new SubscriptionFragment();
            subscriptionFragment.setArguments(bundle);
            return subscriptionFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubscriptionFragment f60606a;

        b(SubscriptionFragment subscriptionFragment) {
            this.f60606a = subscriptionFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            UGCVideo uGCVideo;
            String str;
            String str2;
            UGCVideoBelongToCollection belongToCollection;
            String collectionId;
            com.transsion.room.sub.adapter.subscription.c w02 = this.f60606a.f60591k;
            if (w02 != null && (data = w02.getData()) != null) {
                int size = data.size();
                SubscriptionFragment subscriptionFragment = this.f60606a;
                if (subscriptionFragment.f60587g) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Subscription曝光的位置position: ");
                    sb2.append(i11);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Subscription曝光的位置duration: ");
                    sb3.append(j11);
                    if (i11 < size) {
                        com.transsion.room.sub.adapter.subscription.c w03 = subscriptionFragment.f60591k;
                        String str3 = null;
                        if (w03 != null) {
                            uGCVideo = (UGCVideo) w03.getItem(i11);
                        } else {
                            uGCVideo = null;
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("item_type", "subscription");
                        hashMap.put("module_name", WebConstants.FIELD_ITEM);
                        if (uGCVideo != null) {
                            str = uGCVideo.getOps();
                        } else {
                            str = null;
                        }
                        hashMap.put("ops", String.valueOf(str));
                        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                        if (uGCVideo != null) {
                            str3 = uGCVideo.getSubjectId();
                        }
                        hashMap.put("refer_subject_id", String.valueOf(str3));
                        hashMap.put("content_type", "ugc_video");
                        String str4 = "";
                        if (uGCVideo == null || (str2 = uGCVideo.getUgcVideoId()) == null) {
                            str2 = str4;
                        }
                        hashMap.put("content_id", str2);
                        hashMap.put("browse_duration", String.valueOf(j11));
                        if (!(uGCVideo == null || (belongToCollection = uGCVideo.getBelongToCollection()) == null || (collectionId = belongToCollection.getCollectionId()) == null)) {
                            str4 = collectionId;
                        }
                        hashMap.put("belong_to_collection_id", str4);
                        com.transsion.baselib.helper.a.f52514a.e("/subscription/subscription", hashMap);
                    }
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubscriptionFragment f60607a;

        c(SubscriptionFragment subscriptionFragment) {
            this.f60607a = subscriptionFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            ItemTrending itemTrending;
            String str;
            String str2;
            TopicItemTrending content;
            UGCVideo video;
            UGCVideoBelongToCollection belongToCollection;
            String collectionId;
            TopicItemTrending content2;
            UGCVideo video2;
            TopicItemTrending content3;
            UGCVideo video3;
            TopicItemTrending content4;
            UGCVideo video4;
            k x02 = this.f60607a.f60592l;
            if (x02 != null && (data = x02.getData()) != null) {
                int size = data.size();
                SubscriptionFragment subscriptionFragment = this.f60607a;
                if (!subscriptionFragment.f60587g) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Recommend曝光的位置position: ");
                    sb2.append(i11);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Recommend曝光的位置duration: ");
                    sb3.append(j11);
                    if (i11 < size) {
                        k x03 = subscriptionFragment.f60592l;
                        String str3 = null;
                        if (x03 != null) {
                            itemTrending = (ItemTrending) x03.getItem(i11);
                        } else {
                            itemTrending = null;
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("item_type", "recommend");
                        hashMap.put("module_name", WebConstants.FIELD_ITEM);
                        if (itemTrending == null || (content4 = itemTrending.getContent()) == null || (video4 = content4.getVideo()) == null) {
                            str = null;
                        } else {
                            str = video4.getOps();
                        }
                        hashMap.put("ops", String.valueOf(str));
                        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                        if (!(itemTrending == null || (content3 = itemTrending.getContent()) == null || (video3 = content3.getVideo()) == null)) {
                            str3 = video3.getSubjectId();
                        }
                        hashMap.put("refer_subject_id", String.valueOf(str3));
                        hashMap.put("content_type", "ugc_video");
                        hashMap.put("browse_duration", String.valueOf(j11));
                        String str4 = "";
                        if (itemTrending == null || (content2 = itemTrending.getContent()) == null || (video2 = content2.getVideo()) == null || (str2 = video2.getUgcVideoId()) == null) {
                            str2 = str4;
                        }
                        hashMap.put("content_id", str2);
                        if (!(itemTrending == null || (content = itemTrending.getContent()) == null || (video = content.getVideo()) == null || (belongToCollection = video.getBelongToCollection()) == null || (collectionId = belongToCollection.getCollectionId()) == null)) {
                            str4 = collectionId;
                        }
                        hashMap.put("belong_to_collection_id", str4);
                        com.transsion.baselib.helper.a.f52514a.e("/subscription/subscription", hashMap);
                    }
                }
            }
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60608a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60608a = function1;
        }

        public final Function a() {
            return this.f60608a;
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
            this.f60608a.invoke(obj);
        }
    }

    public SubscriptionFragment() {
        Boolean bool = Boolean.FALSE;
        this.f60583c = bool;
        this.f60584d = bool;
        this.f60585e = bool;
    }

    /* access modifiers changed from: private */
    public static final Unit A0(SubscriptionFragment subscriptionFragment, SubscriptionStatsBean subscriptionStatsBean) {
        Integer num;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (subscriptionStatsBean == null && !m.f34545a.e()) {
            subscriptionFragment.showNoNetworkView(false);
        }
        if (subscriptionStatsBean != null) {
            num = subscriptionStatsBean.getFollowingCount();
        } else {
            num = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "followingCount ：" + num, false, 4, (Object) null);
        if (num != null) {
            if (num.intValue() > 0) {
                a.C0299a.f(aVar, "SubscriptionFragment", "有订阅，走订阅接口", false, 4, (Object) null);
                subscriptionFragment.f60587g = true;
                if (subscriptionFragment.f60588h) {
                    SubscriptionFeedListViewModel subscriptionFeedListViewModel = subscriptionFragment.f60597q;
                    if (subscriptionFeedListViewModel != null) {
                        subscriptionFeedListViewModel.i();
                    }
                } else {
                    subscriptionFragment.f60583c = Boolean.TRUE;
                    subscriptionFragment.T0();
                    t tVar = (t) subscriptionFragment.getMViewBinding();
                    if (!(tVar == null || (recyclerView2 = tVar.f50603c) == null)) {
                        recyclerView2.setAdapter(subscriptionFragment.f60591k);
                    }
                }
            } else {
                a.C0299a.f(aVar, "SubscriptionFragment", "无订阅，走推荐接口", false, 4, (Object) null);
                subscriptionFragment.f60587g = false;
                if (subscriptionFragment.f60588h) {
                    UgcTrendingHomeViewModel ugcTrendingHomeViewModel = subscriptionFragment.f60599s;
                    if (ugcTrendingHomeViewModel != null) {
                        ugcTrendingHomeViewModel.i();
                    }
                } else {
                    subscriptionFragment.V0();
                }
                t tVar2 = (t) subscriptionFragment.getMViewBinding();
                if (!(tVar2 == null || (recyclerView = tVar2.f50603c) == null)) {
                    recyclerView.setAdapter(subscriptionFragment.f60592l);
                }
            }
            subscriptionFragment.f60588h = false;
        }
        return Unit.f74408a;
    }

    private final void C0(UGCVideo uGCVideo, int i11) {
        if (uGCVideo != null) {
            pv.b.a(uGCVideo, new j(i11));
        }
    }

    /* access modifiers changed from: private */
    public static final Navigator D0(int i11, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        return navigator.F("ugc_bottom_fragment_selected", i11);
    }

    private final void E0() {
        RecyclerView recyclerView;
        if (this.f60589i == null) {
            sj.b bVar = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            t tVar = (t) getMViewBinding();
            if (!(tVar == null || (recyclerView = tVar.f50603c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f60589i = bVar;
        }
    }

    private final com.transsion.room.sub.adapter.subscription.c F0() {
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "initFeedAdapter", false, 4, (Object) null);
        com.transsion.room.sub.adapter.subscription.c cVar = new com.transsion.room.sub.adapter.subscription.c(new ArrayList(), this.f60589i, false);
        cVar.h0().z(true);
        cVar.h0().y(true);
        cVar.h0().E(2);
        cVar.h0().C(new SubscriptionLoadMoreView());
        cVar.h0().D(new i(this));
        this.f60591k = cVar;
        cVar.Q1(this);
        return this.f60591k;
    }

    /* access modifiers changed from: private */
    public static final void G0(SubscriptionFragment subscriptionFragment) {
        RecyclerView recyclerView;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "initSubscriptionListAdapter: trigger", false, 4, (Object) null);
        if (m.f34545a.e()) {
            a.C0299a.f(aVar, "SubscriptionFragment", "initSubscriptionListAdapter: trigger load more", false, 4, (Object) null);
            String str = subscriptionFragment.f60581a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("sub observe cursorFeed : ");
            sb2.append(str);
            SubscriptionFeedListViewModel subscriptionFeedListViewModel = subscriptionFragment.f60597q;
            if (subscriptionFeedListViewModel != null) {
                subscriptionFeedListViewModel.h(subscriptionFragment.f60581a);
                return;
            }
            return;
        }
        a.C0299a.z(aVar, "SubscriptionFragment", "initSubscriptionListAdapter: no network, load more failed", false, 4, (Object) null);
        t tVar = (t) subscriptionFragment.getMViewBinding();
        if (tVar != null && (recyclerView = tVar.f50603c) != null) {
            recyclerView.postDelayed(new iq.b(subscriptionFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(SubscriptionFragment subscriptionFragment) {
        f h02;
        com.transsion.room.sub.adapter.subscription.c cVar = subscriptionFragment.f60591k;
        if (cVar != null && (h02 = cVar.h0()) != null) {
            h02.v();
        }
    }

    private final void I0() {
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        a.C0299a.f(lg.a.f27369a, "Subscription", "initFeedListRecyclerView", false, 4, (Object) null);
        t tVar = (t) getMViewBinding();
        if (!(tVar == null || (swipeRefreshLayout = tVar.f50604d) == null)) {
            swipeRefreshLayout.setEnabled(true);
            swipeRefreshLayout.setOnRefreshListener(new iq.e(this));
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        linearLayoutManager.setInitialPrefetchItemCount(2);
        E0();
        K0();
        sj.b bVar = this.f60589i;
        if (bVar != null) {
            bVar.f();
        }
        sj.b bVar2 = this.f60590j;
        if (bVar2 != null) {
            bVar2.f();
        }
        t tVar2 = (t) getMViewBinding();
        if (!(tVar2 == null || (recyclerView = tVar2.f50603c) == null)) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        this.f60591k = F0();
        this.f60592l = N0();
    }

    /* access modifiers changed from: private */
    public static final void J0(SubscriptionFragment subscriptionFragment) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "initRecyclerView: user pull to refresh", false, 4, (Object) null);
        if (subscriptionFragment.f60587g) {
            a.C0299a.f(aVar, "SubscriptionFragment", "initRecyclerView: user pull to refresh 关注", false, 4, (Object) null);
            SubscriptionFeedListViewModel subscriptionFeedListViewModel = subscriptionFragment.f60597q;
            if (subscriptionFeedListViewModel != null) {
                subscriptionFeedListViewModel.i();
                return;
            }
            return;
        }
        a.C0299a.f(aVar, "SubscriptionFragment", "initRecyclerView: user pull to refresh 没有关注", false, 4, (Object) null);
        subscriptionFragment.Y0();
    }

    private final void K0() {
        RecyclerView recyclerView;
        if (this.f60590j == null) {
            sj.b bVar = new sj.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
            t tVar = (t) getMViewBinding();
            if (!(tVar == null || (recyclerView = tVar.f50603c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f60590j = bVar;
        }
    }

    private final void L0() {
        b0 e11;
        SubscriptionFeedListViewModel subscriptionFeedListViewModel = this.f60597q;
        if (subscriptionFeedListViewModel != null && (e11 = subscriptionFeedListViewModel.e()) != null) {
            e11.j(this, new e(new iq.f(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit M0(SubscriptionFragment subscriptionFragment, SubscriptionFeedBean subscriptionFeedBean) {
        Boolean bool;
        String str;
        Boolean bool2;
        List<UGCVideo> list;
        SwipeRefreshLayout swipeRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<UGCVideo> feedItems;
        List<UGCVideo> list2;
        List<UGCVideo> feedItems2;
        f h02;
        List<Object> data;
        Integer num;
        Integer num2;
        t tVar;
        RecyclerView recyclerView3;
        List<Object> data2;
        f h03;
        List<Object> data3;
        f h04;
        f h05;
        subscriptionFragment.y0();
        subscriptionFragment.showContentView();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "sub observe start", false, 4, (Object) null);
        List<UGCVideo> list3 = null;
        if (subscriptionFeedBean != null) {
            bool = Boolean.valueOf(subscriptionFeedBean.getHasMore());
        } else {
            bool = null;
        }
        subscriptionFragment.f60584d = bool;
        if (subscriptionFeedBean != null) {
            str = subscriptionFeedBean.getNextCursor();
        } else {
            str = null;
        }
        subscriptionFragment.f60581a = str;
        SubscriptionFeedListViewModel subscriptionFeedListViewModel = subscriptionFragment.f60597q;
        if (subscriptionFeedListViewModel != null) {
            bool2 = Boolean.valueOf(subscriptionFeedListViewModel.g());
        } else {
            bool2 = null;
        }
        a.C0299a.f(aVar, "SubscriptionFragment", "hasMoreFeedData " + subscriptionFragment.f60584d, false, 4, (Object) null);
        com.transsion.room.sub.adapter.subscription.c cVar = subscriptionFragment.f60591k;
        if (!(cVar == null || (h04 = cVar.h0()) == null || !h04.r())) {
            a.C0299a.f(aVar, "SubscriptionFragment", "sub observe loadMoreComplete", false, 4, (Object) null);
            com.transsion.room.sub.adapter.subscription.c cVar2 = subscriptionFragment.f60591k;
            if (!(cVar2 == null || (h05 = cVar2.h0()) == null)) {
                h05.s();
            }
        }
        if (subscriptionFeedBean != null) {
            list = subscriptionFeedBean.getFeedItems();
        } else {
            list = null;
        }
        if (list != null) {
            List<UGCVideo> feedItems3 = subscriptionFeedBean.getFeedItems();
            if (feedItems3 != null) {
                num = Integer.valueOf(feedItems3.size());
            } else {
                num = null;
            }
            com.transsion.room.sub.adapter.subscription.c cVar3 = subscriptionFragment.f60591k;
            if (cVar3 == null || (data3 = cVar3.getData()) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(data3.size());
            }
            a.C0299a.f(aVar, "SubscriptionFragment", "subscriptionFeedBean: received " + num + " items, currentListSize=" + num2 + ", hasMore=" + subscriptionFeedBean.getHasMore(), false, 4, (Object) null);
            Boolean bool3 = Boolean.TRUE;
            if (!Intrinsics.c(bool2, bool3) && !Intrinsics.c(subscriptionFragment.f60584d, bool3)) {
                a.C0299a aVar2 = aVar;
                a.C0299a.f(aVar2, "SubscriptionFragment", "subscriptionFeedBean: no more data, load more end", false, 4, (Object) null);
                a.C0299a.f(aVar2, "SubscriptionFragment", "sub observe loadMoreEnd", false, 4, (Object) null);
                com.transsion.room.sub.adapter.subscription.c cVar4 = subscriptionFragment.f60591k;
                if (!(cVar4 == null || (h03 = cVar4.h0()) == null)) {
                    f.u(h03, false, 1, (Object) null);
                }
            }
            com.transsion.room.sub.adapter.subscription.c cVar5 = subscriptionFragment.f60591k;
            if (cVar5 != null && (data2 = cVar5.getData()) != null && data2.isEmpty() && num != null && num.intValue() == 0) {
                a.C0299a.f(aVar, "SubscriptionFragment", "subscriptionFeedBean: empty data", false, 4, (Object) null);
            } else if (num != null && num.intValue() > 0) {
                if (!(!Intrinsics.c(bool2, bool3) || (tVar = (t) subscriptionFragment.getMViewBinding()) == null || (recyclerView3 = tVar.f50603c) == null)) {
                    recyclerView3.setAdapter(subscriptionFragment.f60591k);
                }
                a.C0299a.f(aVar, "SubscriptionFragment", "sub observe updateData", false, 4, (Object) null);
                subscriptionFragment.Z0(subscriptionFeedBean.getFeedItems());
                hj.b logViewConfig = subscriptionFragment.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
            }
        }
        com.transsion.room.sub.adapter.subscription.c cVar6 = subscriptionFragment.f60591k;
        if ((cVar6 == null || (data = cVar6.getData()) == null || data.size() != 0) && !Intrinsics.c(bool2, Boolean.TRUE)) {
            a.C0299a.f(aVar, "loadMoreModule", "hasMoreFeedData " + subscriptionFragment.f60584d, false, 4, (Object) null);
            if (subscriptionFeedBean != null) {
                list2 = subscriptionFeedBean.getFeedItems();
            } else {
                list2 = null;
            }
            if (list2 != null && (((feedItems2 = subscriptionFeedBean.getFeedItems()) == null || feedItems2.size() != 0) && Intrinsics.c(subscriptionFragment.f60584d, Boolean.FALSE))) {
                a.C0299a.f(aVar, "loadMoreModule", "subscriptionFeedBean: no more data, load more end", false, 4, (Object) null);
                com.transsion.room.sub.adapter.subscription.c cVar7 = subscriptionFragment.f60591k;
                if (!(cVar7 == null || (h02 = cVar7.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
            }
        } else {
            if (subscriptionFeedBean != null) {
                list3 = subscriptionFeedBean.getFeedItems();
            }
            if (list3 == null || ((feedItems = subscriptionFeedBean.getFeedItems()) != null && feedItems.size() == 0)) {
                Boolean bool4 = subscriptionFragment.f60584d;
                Boolean bool5 = Boolean.FALSE;
                if (Intrinsics.c(bool4, bool5)) {
                    Boolean bool6 = subscriptionFragment.f60583c;
                    Boolean bool7 = Boolean.TRUE;
                    if (Intrinsics.c(bool6, bool7) && !Intrinsics.c(bool2, bool7)) {
                        a.C0299a aVar3 = aVar;
                        a.C0299a.f(aVar3, "SubscriptionFragment", "sub observe loadUgcTrendingHomeData", false, 4, (Object) null);
                        a.C0299a.f(aVar3, "SubscriptionFragment", "发送推荐接口的请求", false, 4, (Object) null);
                        subscriptionFragment.f60587g = false;
                        subscriptionFragment.V0();
                        subscriptionFragment.f60583c = bool5;
                        t tVar2 = (t) subscriptionFragment.getMViewBinding();
                        if (!(tVar2 == null || (recyclerView2 = tVar2.f50603c) == null)) {
                            recyclerView2.setAdapter(subscriptionFragment.f60592l);
                        }
                    } else if (Intrinsics.c(subscriptionFragment.f60583c, bool5) && Intrinsics.c(bool2, bool7)) {
                        a.C0299a.f(aVar, "SubscriptionFragment", "sub observe UgcTrending refresh", false, 4, (Object) null);
                        subscriptionFragment.f60587g = false;
                        UgcTrendingHomeViewModel ugcTrendingHomeViewModel = subscriptionFragment.f60599s;
                        if (ugcTrendingHomeViewModel != null) {
                            ugcTrendingHomeViewModel.i();
                        }
                        t tVar3 = (t) subscriptionFragment.getMViewBinding();
                        if (!(tVar3 == null || (recyclerView = tVar3.f50603c) == null)) {
                            recyclerView.setAdapter(subscriptionFragment.f60592l);
                        }
                    }
                }
            }
            a.C0299a.f(aVar, "SubscriptionFragment", "订阅请求有数据，不发送推荐接口的请求", false, 4, (Object) null);
        }
        subscriptionFragment.f60593m = false;
        t tVar4 = (t) subscriptionFragment.getMViewBinding();
        if (!(tVar4 == null || (swipeRefreshLayout = tVar4.f50604d) == null)) {
            swipeRefreshLayout.setRefreshing(false);
        }
        return Unit.f74408a;
    }

    private final k N0() {
        k kVar = new k(new ArrayList(), this.f60590j, false);
        kVar.h0().z(true);
        kVar.h0().y(true);
        kVar.h0().E(2);
        kVar.h0().C(new SubscriptionLoadMoreView());
        kVar.h0().D(new h(this));
        this.f60592l = kVar;
        kVar.Q1(this);
        return this.f60592l;
    }

    /* access modifiers changed from: private */
    public static final void O0(SubscriptionFragment subscriptionFragment) {
        RecyclerView recyclerView;
        Integer num;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "initSubscriptionListAdapter: trigger ", false, 4, (Object) null);
        if (m.f34545a.e()) {
            a.C0299a.f(aVar, "SubscriptionFragment", "initSubscriptionListAdapter: trigger load more", false, 4, (Object) null);
            String str = subscriptionFragment.f60582b;
            if (str != null) {
                num = Integer.valueOf(Integer.parseInt(str));
            } else {
                num = null;
            }
            UgcTrendingHomeViewModel ugcTrendingHomeViewModel = subscriptionFragment.f60599s;
            if (ugcTrendingHomeViewModel != null) {
                ugcTrendingHomeViewModel.h(num);
                return;
            }
            return;
        }
        a.C0299a.z(aVar, "SubscriptionFragment", "initSubscriptionListAdapter: no network, load more failed", false, 4, (Object) null);
        t tVar = (t) subscriptionFragment.getMViewBinding();
        if (tVar != null && (recyclerView = tVar.f50603c) != null) {
            recyclerView.postDelayed(new iq.c(subscriptionFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(SubscriptionFragment subscriptionFragment) {
        f h02;
        k kVar = subscriptionFragment.f60592l;
        if (kVar != null && (h02 = kVar.h0()) != null) {
            h02.v();
        }
    }

    private final void Q0() {
        b0 f11;
        UgcTrendingHomeViewModel ugcTrendingHomeViewModel = this.f60599s;
        if (ugcTrendingHomeViewModel != null && (f11 = ugcTrendingHomeViewModel.f()) != null) {
            f11.j(this, new e(new iq.g(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(SubscriptionFragment subscriptionFragment, UgcTrendingHomeBean ugcTrendingHomeBean) {
        Boolean bool;
        String str;
        List<ItemTrending> list;
        Integer num;
        Integer num2;
        SwipeRefreshLayout swipeRefreshLayout;
        f h02;
        List<Object> data;
        f h03;
        List<Object> data2;
        f h04;
        f h05;
        List<ItemTrending> items;
        PagerTrending pager;
        PagerTrending pager2;
        subscriptionFragment.y0();
        UgcTrendingHomeViewModel ugcTrendingHomeViewModel = subscriptionFragment.f60599s;
        if (ugcTrendingHomeViewModel != null) {
            ugcTrendingHomeViewModel.g();
        }
        subscriptionFragment.showContentView();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "recommend observe loadUgcTrendingHomeData", false, 4, (Object) null);
        if (ugcTrendingHomeBean == null || (pager2 = ugcTrendingHomeBean.getPager()) == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(pager2.getHasMore());
        }
        subscriptionFragment.f60585e = bool;
        if (ugcTrendingHomeBean == null || (pager = ugcTrendingHomeBean.getPager()) == null) {
            str = null;
        } else {
            str = pager.getNextPage();
        }
        subscriptionFragment.f60582b = str;
        if (!(ugcTrendingHomeBean == null || (items = ugcTrendingHomeBean.getItems()) == null)) {
            items.size();
        }
        a.C0299a.f(aVar, "SubscriptionFragment", "pageNext : " + subscriptionFragment.f60582b, false, 4, (Object) null);
        a.C0299a.f(aVar, "SubscriptionFragment", "hasMoreUgcHomeData " + subscriptionFragment.f60585e, false, 4, (Object) null);
        k kVar = subscriptionFragment.f60592l;
        if (!(kVar == null || (h04 = kVar.h0()) == null || !h04.r())) {
            k kVar2 = subscriptionFragment.f60592l;
            if (!(kVar2 == null || (h05 = kVar2.h0()) == null)) {
                h05.s();
            }
            a.C0299a.f(aVar, "SubscriptionFragment", "recommend observe loadMoreComplete", false, 4, (Object) null);
        }
        if (ugcTrendingHomeBean != null) {
            list = ugcTrendingHomeBean.getItems();
        } else {
            list = null;
        }
        if (list != null) {
            List<ItemTrending> items2 = ugcTrendingHomeBean.getItems();
            if (items2 != null) {
                num = Integer.valueOf(items2.size());
            } else {
                num = null;
            }
            com.transsion.room.sub.adapter.subscription.c cVar = subscriptionFragment.f60591k;
            if (cVar == null || (data2 = cVar.getData()) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(data2.size());
            }
            a.C0299a.f(aVar, "SubscriptionFragment", "ugcTrendingHomeData: received " + num + " items, currentListSize=" + num2 + ", hasMore=" + ugcTrendingHomeBean.getPager().getHasMore(), false, 4, (Object) null);
            if (!Intrinsics.c(subscriptionFragment.f60585e, Boolean.TRUE)) {
                a.C0299a.f(aVar, "SubscriptionFragment", "ugcTrendingHomeData: no more data, load more end", false, 4, (Object) null);
                k kVar3 = subscriptionFragment.f60592l;
                if (!(kVar3 == null || (h03 = kVar3.h0()) == null)) {
                    f.u(h03, false, 1, (Object) null);
                }
                a.C0299a.f(aVar, "SubscriptionFragment", "recommend observe loadMoreEnd", false, 4, (Object) null);
            }
            k kVar4 = subscriptionFragment.f60592l;
            if (kVar4 == null || (data = kVar4.getData()) == null || !data.isEmpty() || num == null || num.intValue() != 0) {
                k kVar5 = subscriptionFragment.f60592l;
                if (!(kVar5 == null || (h02 = kVar5.h0()) == null)) {
                    h02.s();
                }
                a.C0299a.f(aVar, "SubscriptionFragment", "recommend observe loadMoreComplete", false, 4, (Object) null);
                List<ItemTrending> items3 = ugcTrendingHomeBean.getItems();
                Intrinsics.e(items3);
                subscriptionFragment.a1(items3);
                hj.b logViewConfig = subscriptionFragment.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
            } else {
                a.C0299a aVar2 = aVar;
                a.C0299a.f(aVar2, "SubscriptionFragment", "subscriptionFeedBean: empty data", false, 4, (Object) null);
                a.C0299a.f(aVar2, "SubscriptionFragment", "recommend observe setEmptyView", false, 4, (Object) null);
                k kVar6 = subscriptionFragment.f60592l;
                if (kVar6 != null) {
                    kVar6.Y0(subscriptionFragment.getEmptyView(false));
                }
            }
            t tVar = (t) subscriptionFragment.getMViewBinding();
            if (!(tVar == null || (swipeRefreshLayout = tVar.f50604d) == null)) {
                swipeRefreshLayout.setRefreshing(false);
            }
        }
        return Unit.f74408a;
    }

    private final boolean S0() {
        return this.f60603w;
    }

    private final void T0() {
        ConstraintLayout b11;
        a.C0299a.f(lg.a.f27369a, "Subscription", "loadFeedData", false, 4, (Object) null);
        if (!this.f60593m) {
            this.f60593m = true;
            SubscriptionFeedListViewModel subscriptionFeedListViewModel = this.f60597q;
            if (subscriptionFeedListViewModel != null) {
                subscriptionFeedListViewModel.f("");
            }
            t tVar = (t) getMViewBinding();
            if (tVar != null && (b11 = tVar.getRoot()) != null) {
                b11.postDelayed(new l(this), 2000);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(SubscriptionFragment subscriptionFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        t tVar = (t) subscriptionFragment.getMViewBinding();
        if (tVar != null && (swipeRefreshLayout = tVar.f50604d) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final void V0() {
        ConstraintLayout b11;
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "loadUgcTrendingHomeData", false, 4, (Object) null);
        if (!this.f60594n) {
            this.f60594n = true;
            UgcTrendingHomeViewModel ugcTrendingHomeViewModel = this.f60599s;
            if (ugcTrendingHomeViewModel != null) {
                ugcTrendingHomeViewModel.e(1, this.f60595o.getApiValue());
            }
            t tVar = (t) getMViewBinding();
            if (tVar != null && (b11 = tVar.getRoot()) != null) {
                b11.postDelayed(new iq.k(this), 2000);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(SubscriptionFragment subscriptionFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        t tVar = (t) subscriptionFragment.getMViewBinding();
        if (tVar != null && (swipeRefreshLayout = tVar.f50604d) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    /* access modifiers changed from: private */
    public static final ILoginApi X0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void Y0() {
        UserInfo userInfo;
        this.f60588h = true;
        ILoginApi loginApi = getLoginApi();
        String str = null;
        if (loginApi != null) {
            userInfo = loginApi.i();
        } else {
            userInfo = null;
        }
        if (userInfo != null) {
            str = userInfo.getUserId();
        }
        SubscriptionViewModel subscriptionViewModel = this.f60596p;
        if (subscriptionViewModel != null) {
            subscriptionViewModel.e(String.valueOf(str));
        }
    }

    private final void Z0(List list) {
        int i11;
        Boolean bool;
        List<Object> data;
        List<Object> data2;
        com.transsion.room.sub.adapter.subscription.c cVar = this.f60591k;
        int i12 = 0;
        if (cVar == null || (data2 = cVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        SubscriptionFeedListViewModel subscriptionFeedListViewModel = this.f60597q;
        Integer num = null;
        if (subscriptionFeedListViewModel != null) {
            bool = Boolean.valueOf(subscriptionFeedListViewModel.g());
        } else {
            bool = null;
        }
        if (Intrinsics.c(bool, Boolean.TRUE) || i11 == 0) {
            com.transsion.room.sub.adapter.subscription.c cVar2 = this.f60591k;
            if (cVar2 != null) {
                cVar2.n1(list);
            }
            a.C0299a aVar = lg.a.f27369a;
            if (list != null) {
                num = Integer.valueOf(list.size());
            }
            a.C0299a.f(aVar, "SubscriptionFragment", "updateData: refresh or first load, replace data. size: " + i11 + " -> " + num, false, 4, (Object) null);
            return;
        }
        com.transsion.room.sub.adapter.subscription.c cVar3 = this.f60591k;
        if (cVar3 != null) {
            Intrinsics.e(list);
            cVar3.q(list);
        }
        com.transsion.room.sub.adapter.subscription.c cVar4 = this.f60591k;
        if (!(cVar4 == null || (data = cVar4.getData()) == null)) {
            i12 = data.size();
        }
        a.C0299a aVar2 = lg.a.f27369a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        }
        a.C0299a.f(aVar2, "SubscriptionFragment", "updateData: load more, add " + num + " items, list size: " + i11 + " -> " + i12, false, 4, (Object) null);
    }

    private final void a1(List list) {
        int i11;
        Boolean bool;
        List<Object> data;
        List<Object> data2;
        k kVar = this.f60592l;
        int i12 = 0;
        if (kVar == null || (data2 = kVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        UgcTrendingHomeViewModel ugcTrendingHomeViewModel = this.f60599s;
        Integer num = null;
        if (ugcTrendingHomeViewModel != null) {
            bool = Boolean.valueOf(ugcTrendingHomeViewModel.g());
        } else {
            bool = null;
        }
        if (Intrinsics.c(bool, Boolean.TRUE) || i11 == 0) {
            k kVar2 = this.f60592l;
            if (kVar2 == null) {
                a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "FeedTrendingAdapter ==null", false, 4, (Object) null);
            } else {
                a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "FeedTrendingAdapter ==" + kVar2, false, 4, (Object) null);
            }
            k kVar3 = this.f60592l;
            if (kVar3 != null) {
                kVar3.n1(list);
            }
            a.C0299a aVar = lg.a.f27369a;
            if (list != null) {
                num = Integer.valueOf(list.size());
            }
            a.C0299a.f(aVar, "SubscriptionFragment", "updateData: refresh or first load, replace data. size: " + i11 + " -> " + num, false, 4, (Object) null);
            return;
        }
        k kVar4 = this.f60592l;
        if (kVar4 != null) {
            kVar4.q(list);
        }
        k kVar5 = this.f60592l;
        if (!(kVar5 == null || (data = kVar5.getData()) == null)) {
            i12 = data.size();
        }
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "updateData: load more, add " + list.size() + " items, list size: " + i11 + " -> " + i12, false, 4, (Object) null);
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f60602v.getValue();
    }

    private final void y0() {
        HashMap g11;
        if (this.f60586f > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f60586f;
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
        }
    }

    private final void z0(String str) {
        b0 d11;
        showLoadingView();
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "checkHasFollowings阶段", false, 4, (Object) null);
        SubscriptionViewModel subscriptionViewModel = this.f60596p;
        if (!(subscriptionViewModel == null || (d11 = subscriptionViewModel.d()) == null)) {
            d11.j(this, new e(new iq.d(this)));
        }
        SubscriptionViewModel subscriptionViewModel2 = this.f60596p;
        if (subscriptionViewModel2 != null) {
            subscriptionViewModel2.e(String.valueOf(str));
        }
    }

    /* renamed from: B0 */
    public t getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f60596p = (SubscriptionViewModel) new v0((y0) activity).a(SubscriptionViewModel.class);
            this.f60597q = (SubscriptionFeedListViewModel) new v0((y0) activity).a(SubscriptionFeedListViewModel.class);
            this.f60598r = (UgcLikesViewModel) new v0((y0) activity).a(UgcLikesViewModel.class);
            this.f60600t = (com.transsion.room.sub.viewmodel.subscription.a) new v0((y0) activity).a(com.transsion.room.sub.viewmodel.subscription.a.class);
            this.f60599s = (UgcTrendingHomeViewModel) new v0((y0) activity).a(UgcTrendingHomeViewModel.class);
        }
        t c11 = t.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void D(UGCVideo uGCVideo) {
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onClickVideoTrendingDetailItem", false, 4, (Object) null);
        if (uGCVideo != null) {
            pv.b.b(uGCVideo, (Function1) null, 1, (Object) null);
        }
    }

    public void H(String str, String str2) {
        UserInfo userInfo;
        String str3;
        Fragment parentFragment;
        FragmentManager childFragmentManager;
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onClickShareItem", false, 4, (Object) null);
        if (this.f60601u == null) {
            ILoginApi loginApi = getLoginApi();
            if (loginApi != null) {
                userInfo = loginApi.i();
            } else {
                userInfo = null;
            }
            ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
            PostType postType = PostType.UGC_VIDEO;
            if (userInfo != null) {
                str3 = userInfo.getUserId();
            } else {
                str3 = null;
            }
            ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar, postType, str, str3, ReportType.UFC_VIDEO.getValue(), str2, (String) null, false, false, false, "UGCVideoDetail", str2, (String) null, 2048, (Object) null);
            this.f60601u = b11;
            if (b11 != null) {
                b11.G0(new d());
            }
            try {
                Fragment parentFragment2 = getParentFragment();
                if (!(parentFragment2 == null || !parentFragment2.isAdded() || (parentFragment = getParentFragment()) == null || (childFragmentManager = parentFragment.getChildFragmentManager()) == null)) {
                    childFragmentManager.g0();
                    ShareDialogFragment shareDialogFragment = this.f60601u;
                    if (shareDialogFragment != null && shareDialogFragment.isAdded()) {
                        return;
                    }
                    if (childFragmentManager.k0("share") == null) {
                        ShareDialogFragment shareDialogFragment2 = this.f60601u;
                        if (shareDialogFragment2 != null) {
                            shareDialogFragment2.show(childFragmentManager, "share");
                        }
                    } else {
                        return;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f60601u = null;
    }

    public void a(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        pv.b.b(uGCVideo, (Function1) null, 1, (Object) null);
    }

    public void b(String str) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionFragment", "userId111 ：" + str, false, 4, (Object) null);
        Navigator.x(TheRouter.c("/profile/user_profile").K("userId", str), requireContext(), (bg.c) null, 2, (Object) null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initViewData() {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r7.f60586f = r0
            com.transsnet.loginapi.ILoginApi r0 = r7.getLoginApi()
            r1 = 0
            if (r0 == 0) goto L_0x0012
            com.transsnet.loginapi.bean.UserInfo r0 = r0.i()
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            if (r0 == 0) goto L_0x001a
            java.lang.String r2 = r0.getUserId()
            goto L_0x001b
        L_0x001a:
            r2 = r1
        L_0x001b:
            if (r2 == 0) goto L_0x0045
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0024
            goto L_0x0045
        L_0x0024:
            if (r0 == 0) goto L_0x002b
            java.lang.String r0 = r0.getUserId()
            goto L_0x002c
        L_0x002b:
            r0 = r1
        L_0x002c:
            com.transsnet.loginapi.ILoginApi r2 = r7.getLoginApi()
            if (r2 == 0) goto L_0x003c
            com.transsnet.loginapi.bean.UserInfo r2 = r2.i()
            if (r2 == 0) goto L_0x003c
            java.lang.String r1 = r2.getUserId()
        L_0x003c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r0 = 0
            goto L_0x0046
        L_0x0045:
            r0 = 1
        L_0x0046:
            r7.f60603w = r0
            boolean r0 = r7.S0()
            if (r0 == 0) goto L_0x0064
            lg.a$a r1 = lg.a.f27369a
            r5 = 4
            r6 = 0
            java.lang.String r2 = "SubscriptionFragment"
            java.lang.String r3 = "isSelf : true"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            com.transsnet.loginapi.ILoginApi r0 = r7.getLoginApi()
            if (r0 == 0) goto L_0x0070
            r0.g(r7)
            goto L_0x0070
        L_0x0064:
            lg.a$a r1 = lg.a.f27369a
            r5 = 4
            r6 = 0
            java.lang.String r2 = "SubscriptionFragment"
            java.lang.String r3 = "isSelf : false"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
        L_0x0070:
            r7.I0()
            java.lang.String r0 = r7.f60604x
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0083
            hj.i r0 = hj.i.f61672a
            java.lang.String r0 = r0.i()
            r7.f60604x = r0
        L_0x0083:
            hj.b r0 = r7.getLogViewConfig()
            if (r0 == 0) goto L_0x0099
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x0099
            java.lang.String r1 = "page_from"
            java.lang.String r2 = r7.f60604x
            java.lang.Object r0 = r0.put(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.fragment.subscription.SubscriptionFragment.initViewData():void");
    }

    public void initViewModel() {
        L0();
        Q0();
    }

    public void loadDefaultData() {
        UserInfo userInfo;
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "loadDefaultData阶段", false, 4, (Object) null);
        ILoginApi loginApi = getLoginApi();
        String str = null;
        if (loginApi != null) {
            userInfo = loginApi.i();
        } else {
            userInfo = null;
        }
        if (userInfo != null) {
            str = userInfo.getUserId();
        }
        z0(str);
    }

    public void logPause() {
        super.logPause();
        if (this.f60605y != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f60605y;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "Report", new String[]{"Subscription fb log duration:" + elapsedRealtime}, false, 4, (Object) null);
            com.transsion.baselib.report.e.f1667a.n("Subscription", Long.valueOf(elapsedRealtime), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f60605y = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/subscription/subscription", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi loginApi = getLoginApi();
        if (loginApi != null) {
            loginApi.p(this);
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onLogin阶段", false, 4, (Object) null);
        Y0();
    }

    public void onLogout() {
        a.C0800a.b(this);
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onLogout阶段", false, 4, (Object) null);
        Y0();
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        super.onResume();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onUpdateUserInfo阶段", false, 4, (Object) null);
    }

    public void r(UGCVideo uGCVideo) {
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onClickCommentReply", false, 4, (Object) null);
        C0(uGCVideo, 1);
    }

    public void retryLoadData() {
        UserInfo userInfo;
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "retryLoadData阶段", false, 4, (Object) null);
        ILoginApi loginApi = getLoginApi();
        String str = null;
        if (loginApi != null) {
            userInfo = loginApi.i();
        } else {
            userInfo = null;
        }
        if (userInfo != null) {
            str = userInfo.getUserId();
        }
        z0(str);
    }

    public void u(boolean z10, String str) {
        Intrinsics.h(str, "ugcVideoId");
        a.C0299a.f(lg.a.f27369a, "SubscriptionFragment", "onClickCommentLike", false, 4, (Object) null);
        UgcLikesViewModel ugcLikesViewModel = this.f60598r;
        if (ugcLikesViewModel != null) {
            ugcLikesViewModel.j(str, z10);
        }
    }

    public void initListener() {
    }

    /* compiled from: source */
    public static final class d implements com.transsion.share.share.a {
        d() {
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }

        public void b(String str) {
        }
    }
}
