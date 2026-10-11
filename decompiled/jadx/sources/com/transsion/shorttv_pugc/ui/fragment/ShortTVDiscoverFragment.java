package com.transsion.shorttv_pugc.ui.fragment;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.SafeRecyclerView;
import com.transsion.shorttv.ui.widget.ShortTVBannerView;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.base.widget.NpaGridLayoutManager;
import com.transsion.shorttv_pugc.base.widget.StateView;
import com.transsion.shorttv_pugc.base.widget.j;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVFavInfo;
import com.transsion.shorttv_pugc.bean.ShortTVItem;
import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.bean.SubjectDl;
import com.transsion.shorttv_pugc.bean.Trailer;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter;
import com.transsion.shorttv_pugc.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv_pugc.ui.widget.ShortTVFavoriteView;
import com.transsion.shorttv_pugc.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ms.q0;
import ms.x;
import nh.m;

@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u001f\u0010'\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004J/\u0010:\u001a\u00020\u00052\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020$\u0018\u0001072\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0005H\u0016¢\u0006\u0004\b<\u0010\u0004J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001eH\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020>H\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u001eH\u0016¢\u0006\u0004\bF\u0010BJ\u0017\u0010H\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u000bH\u0016¢\u0006\u0004\bH\u0010\u000eJ\u000f\u0010I\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0004J\u000f\u0010K\u001a\u00020.H\u0016¢\u0006\u0004\bK\u00100J\u000f\u0010L\u001a\u00020.H\u0016¢\u0006\u0004\bL\u00100J\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0005H\u0016¢\u0006\u0004\bP\u0010\u0004R\"\u0010U\u001a\n Q*\u0004\u0018\u00010.0.8\u0004X\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u00100R$\u0010]\u001a\u0004\u0018\u00010V8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010b\u001a\u00020.8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b^\u0010S\u001a\u0004\b_\u00100\"\u0004\b`\u0010aR$\u0010j\u001a\u0004\u0018\u00010c8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001b\u0010p\u001a\u00020k8BX\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010w\u001a\u00020\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010\u0010\"\u0004\bx\u0010\u000eR\"\u0010z\u001a\u00020\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\by\u0010v\u001a\u0004\bz\u0010\u0010\"\u0004\b{\u0010\u000eR\u0016\u0010~\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R&\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020.\u0012\u0005\u0012\u00030\u000108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R \u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010m\u001a\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010}R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u0016\u0010\u0001\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010}RI\u0010¤\u0001\u001a\"\u0012\u0015\u0012\u00130\u000b¢\u0006\u000e\b\u0001\u0012\t\b\u0001\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R&\u0010¬\u0001\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010v\u001a\u0005\bª\u0001\u0010\u0010\"\u0005\b«\u0001\u0010\u000eR\u0018\u0010®\u0001\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b­\u0001\u0010}R\u0018\u0010²\u0001\u001a\u00030¯\u00018\u0002X\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001¨\u0006·\u0001"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/ShortTVDiscoverFragment;", "Lcom/transsion/shorttv_pugc/base/fragment/PageStatusFragment;", "Lms/x;", "<init>", "()V", "", "L0", "Lcom/transsion/shorttv_pugc/bean/ShortTVRespData;", "data", "f1", "(Lcom/transsion/shorttv_pugc/bean/ShortTVRespData;)V", "", "isBanner", "B0", "(Z)V", "J0", "()Z", "c1", "y0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "A0", "(Landroidx/recyclerview/widget/RecyclerView;)V", "loadMore", "isRefresh", "W0", "V0", "x0", "d1", "X0", "", "dy", "Y0", "(I)V", "showLoading", "hideLoading", "Lcom/transsion/shorttv_pugc/bean/Subject;", "subject", "isDownloadView", "Z0", "(Lcom/transsion/shorttv_pugc/bean/Subject;Z)V", "initAd", "Landroid/view/LayoutInflater;", "inflater", "I0", "(Landroid/view/LayoutInflater;)Lms/x;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "onStart", "initListener", "retryLoadData", "b1", "", "list", "hasMore", "h1", "(Ljava/util/List;ZZ)V", "g1", "isShowTitleLayout", "Landroid/view/View;", "getEmptyView", "(Z)Landroid/view/View;", "getScreenType", "()I", "getNoNetworkView", "()Landroid/view/View;", "getLoadingView", "G0", "hidden", "onHiddenChanged", "onResume", "onPause", "getPageName", "E0", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "kotlin.jvm.PlatformType", "i", "Ljava/lang/String;", "getTAG", "TAG", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "j", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "F0", "()Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "setListAdapter", "(Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;)V", "listAdapter", "k", "getNextPage", "setNextPage", "(Ljava/lang/String;)V", "nextPage", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "l", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "getViewModel", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "setViewModel", "(Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;)V", "viewModel", "Lut/b;", "m", "Lkotlin/Lazy;", "H0", "()Lut/b;", "recReport", "Lcom/transsion/shorttv_pugc/ui/widget/ShortTVFavoriteView;", "n", "Lcom/transsion/shorttv_pugc/ui/widget/ShortTVFavoriteView;", "favoriteHeaderView", "o", "Z", "isFirstStart", "setFirstStart", "p", "isFirstPageChange", "setFirstPageChange", "q", "I", "tabId", "", "Landroid/view/ViewGroup;", "r", "Ljava/util/Map;", "headerViewList", "Lms/q0;", "s", "Lms/q0;", "bannerBinding", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVBannerAdapter;", "t", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVBannerAdapter;", "bannerAdapter", "Lcom/transsion/shorttv_pugc/utils/a;", "u", "C0", "()Lcom/transsion/shorttv_pugc/utils/a;", "bannerDotHelper", "v", "bannerCurPosition", "", "w", "J", "bannerBrowseTime", "x", "hasAddedBanner", "y", "statusBarHeight", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "z", "Lkotlin/jvm/functions/Function1;", "getListener", "()Lkotlin/jvm/functions/Function1;", "setListener", "(Lkotlin/jvm/functions/Function1;)V", "listener", "Landroidx/recyclerview/widget/RecyclerView$r;", "A", "Landroidx/recyclerview/widget/RecyclerView$r;", "subTabScrollListener", "B", "getHasSlideOutBanner", "e1", "hasSlideOutBanner", "C", "mDy", "Lbt/b;", "D", "Lbt/b;", "exposureHelper", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "E", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public class ShortTVDiscoverFragment extends PageStatusFragment<x> {
    private RecyclerView.r A;
    private boolean B;
    private int C;
    private final bt.b D = new bt.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
    private BiddingListManager E;

    /* renamed from: i  reason: collision with root package name */
    private final String f66332i = getClass().getSimpleName();

    /* renamed from: j  reason: collision with root package name */
    private ShortTVTrendingAdapter f66333j;

    /* renamed from: k  reason: collision with root package name */
    private String f66334k = "1";

    /* renamed from: l  reason: collision with root package name */
    private ShortTvViewModel f66335l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f66336m = LazyKt.b(new k());

    /* renamed from: n  reason: collision with root package name */
    private ShortTVFavoriteView f66337n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f66338o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f66339p = true;

    /* renamed from: q  reason: collision with root package name */
    private int f66340q = 13;

    /* renamed from: r  reason: collision with root package name */
    private Map f66341r = new LinkedHashMap();

    /* renamed from: s  reason: collision with root package name */
    private q0 f66342s;

    /* renamed from: t  reason: collision with root package name */
    private ShortTVBannerAdapter f66343t;

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f66344u = LazyKt.b(new l(this));

    /* renamed from: v  reason: collision with root package name */
    private int f66345v = -1;

    /* renamed from: w  reason: collision with root package name */
    private long f66346w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f66347x;

    /* renamed from: y  reason: collision with root package name */
    private final int f66348y = com.blankj.utilcode.util.d.c();

    /* renamed from: z  reason: collision with root package name */
    private Function1 f66349z;

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f66350a;

        a(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f66350a = shortTVDiscoverFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (i12 > 0) {
                this.f66350a.A0(recyclerView);
            }
        }
    }

    /* compiled from: source */
    public static final class b implements bt.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f66351a;

        b(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f66351a = shortTVDiscoverFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVTrendingAdapter F0 = this.f66351a.F0();
            if (F0 == null || (data2 = F0.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVTrendingAdapter F02 = this.f66351a.F0();
                if (F02 == null || (data = F02.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f66351a.H0().a(this.f66351a.getPageName(), subject2, i11, j11, this.f66351a.E0());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends DiffUtil.e {
        c() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(Subject subject, Subject subject2) {
            Intrinsics.h(subject, "oldItem");
            Intrinsics.h(subject2, "newItem");
            return Intrinsics.c(subject.getSubjectId(), subject2.getSubjectId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(Subject subject, Subject subject2) {
            Intrinsics.h(subject, "oldItem");
            Intrinsics.h(subject2, "newItem");
            if (subject.hashCode() == subject2.hashCode()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    public static final class d extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f66352e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SafeRecyclerView f66353f;

        d(ShortTVDiscoverFragment shortTVDiscoverFragment, SafeRecyclerView safeRecyclerView) {
            this.f66352e = shortTVDiscoverFragment;
            this.f66353f = safeRecyclerView;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0041  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int f(int r5) {
            /*
                r4 = this;
                r0 = 1
                r1 = 0
                if (r5 < 0) goto L_0x0042
                com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment r2 = r4.f66352e
                com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter r2 = r2.F0()
                if (r2 == 0) goto L_0x0017
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L_0x0017
                int r2 = r2.size()
                goto L_0x0018
            L_0x0017:
                r2 = r1
            L_0x0018:
                if (r5 >= r2) goto L_0x0042
                com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment r2 = r4.f66352e
                com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter r2 = r2.F0()
                if (r2 == 0) goto L_0x003e
                com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment r3 = r4.f66352e
                com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter r3 = r3.F0()
                if (r3 == 0) goto L_0x002f
                int r3 = r3.a0()
                goto L_0x0030
            L_0x002f:
                r3 = r1
            L_0x0030:
                int r5 = r5 - r3
                java.lang.Object r5 = r2.getItem(r5)
                com.transsion.shorttv_pugc.bean.Subject r5 = (com.transsion.shorttv_pugc.bean.Subject) r5
                if (r5 == 0) goto L_0x003e
                com.transsion.ad.bidding.nativead.BiddingNativeManager r5 = r5.getNonAdDelegate()
                goto L_0x003f
            L_0x003e:
                r5 = 0
            L_0x003f:
                if (r5 == 0) goto L_0x0042
                r1 = r0
            L_0x0042:
                com.transsion.shorttv.base.widget.SafeRecyclerView r5 = r4.f66353f
                android.content.Context r5 = r5.getContext()
                java.lang.String r2 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.g(r5, r2)
                boolean r5 = ht.a.a(r5)
                if (r5 == 0) goto L_0x0056
                if (r1 != 0) goto L_0x0056
                goto L_0x0057
            L_0x0056:
                r0 = 2
            L_0x0057:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment.d.f(int):int");
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.l {
        e() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() == null) {
                return;
            }
            if (childAdapterPosition == 0) {
                rect.top = a0.a(0.0f);
            } else {
                rect.top = a0.a(16.0f);
            }
        }
    }

    /* compiled from: source */
    public static final class f extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f66354a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f66355b;

        f(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f66355b = shortTVDiscoverFragment;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            x xVar;
            SafeRecyclerView safeRecyclerView;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0 && (xVar = (x) this.f66355b.getMViewBinding()) != null && (safeRecyclerView = xVar.f75950b) != null && !safeRecyclerView.canScrollVertically(-1)) {
                ShortTVDiscoverFragment shortTVDiscoverFragment = this.f66355b;
                shortTVDiscoverFragment.B0(shortTVDiscoverFragment.J0());
                this.f66355b.e1(false);
                this.f66354a = 0;
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            this.f66355b.Y0(i12);
        }
    }

    /* compiled from: source */
    static final class g implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66356a;

        g(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66356a = function1;
        }

        public final Function a() {
            return this.f66356a;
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
            this.f66356a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void A0(RecyclerView recyclerView) {
        RecyclerView.m mVar;
        ShortTVTrendingAdapter shortTVTrendingAdapter;
        LinearLayout Z;
        if (recyclerView != null) {
            mVar = recyclerView.getLayoutManager();
        } else {
            mVar = null;
        }
        if ((mVar instanceof LinearLayoutManager) && ((LinearLayoutManager) mVar).findFirstVisibleItemPosition() == 0 && (shortTVTrendingAdapter = this.f66333j) != null && (Z = shortTVTrendingAdapter.Z()) != null) {
            int childCount = Z.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = Z.getChildAt(i11);
                if ((childAt instanceof ShortTVDiscoverHeaderView) && childAt.getVisibility() == 0) {
                    ((ShortTVDiscoverHeaderView) childAt).clearExposureCache();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void B0(boolean z10) {
        int i11;
        View view;
        if (!z10 || !J0()) {
            i11 = androidx.core.content.b.getColor(requireContext(), R$color.short_tv_bg_02);
            ImmersionBar with = ImmersionBar.with((Fragment) this);
            with.statusBarDarkFont(!ht.f.f73791a.a());
            with.init();
        } else {
            ImmersionBar with2 = ImmersionBar.with((Fragment) this);
            i11 = 0;
            with2.statusBarDarkFont(false);
            with2.init();
        }
        x xVar = (x) getMViewBinding();
        if (xVar != null && (view = xVar.f75955g) != null) {
            view.setBackgroundColor(i11);
        }
    }

    private final com.transsion.shorttv_pugc.utils.a C0() {
        return (com.transsion.shorttv_pugc.utils.a) this.f66344u.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit D0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        String f11;
        shortTVDiscoverFragment.retryLoadData();
        hj.b logViewConfig = shortTVDiscoverFragment.getLogViewConfig();
        if (!(logViewConfig == null || (f11 = logViewConfig.f()) == null)) {
            j.b(f11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final ut.b H0() {
        return (ut.b) this.f66336m.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean J0() {
        ShortTVBannerAdapter shortTVBannerAdapter = this.f66343t;
        if (shortTVBannerAdapter == null) {
            return false;
        }
        Intrinsics.e(shortTVBannerAdapter);
        if (shortTVBannerAdapter.getData().size() > 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit K0(ShortTVDiscoverFragment shortTVDiscoverFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        int i13;
        List<Object> data;
        ShortTVDiscoverFragment shortTVDiscoverFragment2 = shortTVDiscoverFragment;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "wrapperNativeManager");
        if (biddingNativeManager2 != null) {
            Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, -1, 4194303, (DefaultConstructorMarker) null);
            subject.setNonAdDelegate(biddingNativeManager2);
            ShortTVTrendingAdapter shortTVTrendingAdapter = shortTVDiscoverFragment2.f66333j;
            if (shortTVTrendingAdapter == null || (data = shortTVTrendingAdapter.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            Context context = shortTVDiscoverFragment.getContext();
            if (context == null || !ht.a.a(context) || i11 % 2 == 0) {
                i13 = i11;
            } else {
                i13 = i11 - 1;
            }
            if (i13 <= i12) {
                ShortTVTrendingAdapter shortTVTrendingAdapter2 = shortTVDiscoverFragment2.f66333j;
                if (shortTVTrendingAdapter2 != null) {
                    shortTVTrendingAdapter2.n(i13, subject);
                }
            } else {
                ShortTVTrendingAdapter shortTVTrendingAdapter3 = shortTVDiscoverFragment2.f66333j;
                if (shortTVTrendingAdapter3 != null) {
                    shortTVTrendingAdapter3.n(i12, subject);
                }
            }
        }
        return Unit.f74408a;
    }

    private final void L0() {
        SwipeRefreshLayout swipeRefreshLayout;
        SafeRecyclerView safeRecyclerView;
        ShortTVTrendingAdapter shortTVTrendingAdapter = new ShortTVTrendingAdapter(getPageName(), true);
        shortTVTrendingAdapter.h0().C(new ShortTvLoadMoreView());
        shortTVTrendingAdapter.h0().z(true);
        shortTVTrendingAdapter.h0().y(true);
        shortTVTrendingAdapter.h0().E(3);
        shortTVTrendingAdapter.h0().D(new a(this));
        shortTVTrendingAdapter.R0(new c());
        shortTVTrendingAdapter.w1(new e(this));
        shortTVTrendingAdapter.l(R$id.btn_download);
        shortTVTrendingAdapter.s1(new f(this, true));
        this.f66333j = shortTVTrendingAdapter;
        x xVar = (x) getMViewBinding();
        if (!(xVar == null || (safeRecyclerView = xVar.f75950b) == null)) {
            NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(safeRecyclerView.getContext(), 2);
            npaGridLayoutManager.d0(new d(this, safeRecyclerView));
            safeRecyclerView.setLayoutManager(npaGridLayoutManager);
            safeRecyclerView.setAdapter(this.f66333j);
            safeRecyclerView.addOnScrollListener(this.D);
            y0();
            safeRecyclerView.addItemDecoration(new e());
        }
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (swipeRefreshLayout = xVar2.f75951c) != null) {
            int a11 = a0.a(30.0f);
            int i11 = this.f66348y + a11;
            swipeRefreshLayout.setProgressViewOffset(false, i11, (a11 * 2) + i11);
            swipeRefreshLayout.setOnRefreshListener(new g(swipeRefreshLayout, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment shortTVDiscoverFragment) {
        if (!m.f34545a.e()) {
            kt.b.f75609a.d(R$string.short_tv_no_network_toast);
            swipeRefreshLayout.setRefreshing(false);
            return;
        }
        shortTVDiscoverFragment.b1();
    }

    /* access modifiers changed from: private */
    public static final void N0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void O0(ShortTVDiscoverFragment shortTVDiscoverFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVDiscoverFragment.H0().b(shortTVDiscoverFragment.getPageName(), subject, i11, shortTVDiscoverFragment.E0());
            shortTVDiscoverFragment.Z0(subject, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean z10, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVDiscoverFragment.H0().b(shortTVDiscoverFragment.getPageName(), subject, i11, shortTVDiscoverFragment.E0());
            shortTVDiscoverFragment.Z0(subject, z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        int i11;
        SafeRecyclerView safeRecyclerView;
        if (shortTVDiscoverFragment.isAdded()) {
            x xVar = (x) shortTVDiscoverFragment.getMViewBinding();
            if (xVar == null || (safeRecyclerView = xVar.f75950b) == null) {
                i11 = 0;
            } else {
                i11 = safeRecyclerView.computeVerticalScrollOffset();
            }
            shortTVDiscoverFragment.C = 0;
            shortTVDiscoverFragment.Y0(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        shortTVDiscoverFragment.hideLoading();
        shortTVDiscoverFragment.f1(shortTVRespData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        List<Subject> list;
        if (shortTVRespData != null) {
            list = shortTVRespData.getItems();
        } else {
            list = null;
        }
        if (list != null) {
            List<Subject> items = shortTVRespData.getItems();
            Intrinsics.e(items);
            if (!items.isEmpty()) {
                a.C0299a aVar = lg.a.f27369a;
                String str = shortTVDiscoverFragment.f66332i;
                Intrinsics.g(str, "TAG");
                a.C0299a.f(aVar, str, "addHeaderView, has Favorite", false, 4, (Object) null);
                shortTVDiscoverFragment.x0();
                return Unit.f74408a;
            }
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String str2 = shortTVDiscoverFragment.f66332i;
        Intrinsics.g(str2, "TAG");
        a.C0299a.z(aVar2, str2, "addHeaderView, has no Favorite", false, 4, (Object) null);
        shortTVDiscoverFragment.d1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void T0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        LoadMoreStatus loadMoreStatus;
        r6.f h02;
        ShortTVTrendingAdapter shortTVTrendingAdapter = shortTVDiscoverFragment.f66333j;
        if (shortTVTrendingAdapter == null || (h02 = shortTVTrendingAdapter.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus != LoadMoreStatus.End) {
            a.C0299a aVar = lg.a.f27369a;
            String str = shortTVDiscoverFragment.f66332i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "load more， loadData", false, 4, (Object) null);
            shortTVDiscoverFragment.W0(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        r6.f h02;
        ShortTVTrendingAdapter shortTVTrendingAdapter = shortTVDiscoverFragment.f66333j;
        if (shortTVTrendingAdapter != null && (h02 = shortTVTrendingAdapter.h0()) != null) {
            h02.v();
        }
    }

    private final void V0() {
        ShortTvViewModel shortTvViewModel = this.f66335l;
        if (shortTvViewModel != null) {
            shortTvViewModel.H(this.f66340q);
        }
    }

    private final void W0(boolean z10) {
        ShortTvViewModel shortTvViewModel = this.f66335l;
        if (shortTvViewModel != null) {
            shortTvViewModel.K(this.f66334k, 8, z10);
        }
    }

    private final void X0() {
        int i11;
        List data;
        BannerData bannerData;
        String str;
        List data2;
        int i12 = this.f66345v;
        if (i12 >= 0) {
            ShortTVBannerAdapter shortTVBannerAdapter = this.f66343t;
            if (shortTVBannerAdapter == null || (data2 = shortTVBannerAdapter.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data2.size();
            }
            if (i12 < i11) {
                long j11 = 0;
                if (this.f66346w > 0) {
                    j11 = System.currentTimeMillis() - this.f66346w;
                }
                long j12 = j11;
                ShortTVBannerAdapter shortTVBannerAdapter2 = this.f66343t;
                if (shortTVBannerAdapter2 != null && (data = shortTVBannerAdapter2.getData()) != null && (bannerData = (BannerData) data.get(this.f66345v)) != null) {
                    com.transsion.shorttv_pugc.utils.a C0 = C0();
                    String pageName = getPageName();
                    String value = ShortTvItemType.BANNER.getValue();
                    String subjectId = bannerData.getSubjectId();
                    Boolean hasResource = bannerData.getHasResource();
                    String deepLink = bannerData.getDeepLink();
                    Integer valueOf = Integer.valueOf(this.f66345v);
                    Image image = bannerData.getImage();
                    if (image != null) {
                        str = image.getUrl();
                    } else {
                        str = null;
                    }
                    com.transsion.shorttv_pugc.utils.a.b(C0, pageName, "opt", value, subjectId, (String) null, (String) null, hasResource, deepLink, valueOf, str, j12, Boolean.valueOf(bannerData.getBuiltIn()), (String) null, 4144, (Object) null);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void Y0(int i11) {
        if (i11 == 0) {
            this.C = 0;
        } else {
            this.C += i11;
        }
        if (Math.abs(this.C) > ((y.e() * 9) / 16) / 2) {
            if (!this.B) {
                B0(false);
                this.B = true;
            }
        } else if (this.B) {
            B0(true);
            this.B = false;
        }
    }

    private final void Z0(Subject subject, boolean z10) {
        Context context = getContext();
        if (context != null) {
            qt.a.b(qt.a.f76776a, (FragmentActivity) context, getPageName(), subject.getOps(), "download_subject", z10, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final ut.b a1() {
        return new ut.b();
    }

    private final void c1(boolean z10) {
        Space space;
        View view;
        Space space2;
        View view2;
        if (z10) {
            x xVar = (x) getMViewBinding();
            if (!(xVar == null || (view2 = xVar.f75954f) == null)) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    bVar.height = 0;
                    view2.setLayoutParams(bVar);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            x xVar2 = (x) getMViewBinding();
            if (xVar2 != null && (space2 = xVar2.f75953e) != null) {
                ViewGroup.LayoutParams layoutParams2 = space2.getLayoutParams();
                if (layoutParams2 != null) {
                    ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                    bVar2.height = ct.a.a(90);
                    space2.setLayoutParams(bVar2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            return;
        }
        x xVar3 = (x) getMViewBinding();
        if (!(xVar3 == null || (view = xVar3.f75954f) == null)) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                bVar3.height = this.f66348y + ct.a.a(44);
                view.setLayoutParams(bVar3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        x xVar4 = (x) getMViewBinding();
        if (xVar4 != null && (space = xVar4.f75953e) != null) {
            ViewGroup.LayoutParams layoutParams4 = space.getLayoutParams();
            if (layoutParams4 != null) {
                ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
                bVar4.height = ct.a.a(10);
                space.setLayoutParams(bVar4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    private final void d1() {
        ShortTVFavoriteView shortTVFavoriteView = this.f66337n;
        if (shortTVFavoriteView != null) {
            ShortTVTrendingAdapter shortTVTrendingAdapter = this.f66333j;
            if (shortTVTrendingAdapter != null) {
                Intrinsics.e(shortTVFavoriteView);
                shortTVTrendingAdapter.J0(shortTVFavoriteView);
            }
            this.f66337n = null;
        }
    }

    private final void f1(ShortTVRespData shortTVRespData) {
        String str;
        Integer num;
        boolean z10;
        Boolean hasMore;
        r6.f h02;
        ShortTVTrendingAdapter shortTVTrendingAdapter;
        r6.f h03;
        ShortTVTrendingAdapter shortTVTrendingAdapter2;
        List<Object> data;
        if (shortTVRespData != null) {
            Pager pager = shortTVRespData.getPager();
            if (pager == null || (str = pager.getNextPage()) == null) {
                str = "1";
            }
            this.f66334k = str;
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f66332i;
            Intrinsics.g(str2, "TAG");
            String str3 = this.f66334k;
            List<Subject> items = shortTVRespData.getItems();
            Boolean bool = null;
            if (items != null) {
                num = Integer.valueOf(items.size());
            } else {
                num = null;
            }
            Pager pager2 = shortTVRespData.getPager();
            if (pager2 != null) {
                bool = pager2.getHasMore();
            }
            a.C0299a.f(aVar, str2, "updateTreadingList,nextPage :" + str3 + ", size:" + num + ", hasMore:" + bool, false, 4, (Object) null);
            List<Subject> items2 = shortTVRespData.getItems();
            boolean isRefresh = shortTVRespData.isRefresh();
            Pager pager3 = shortTVRespData.getPager();
            if (pager3 == null || (hasMore = pager3.getHasMore()) == null) {
                z10 = false;
            } else {
                z10 = hasMore.booleanValue();
            }
            h1(items2, isRefresh, z10);
        } else if (this.f66342s != null || !this.f66341r.isEmpty() || (shortTVTrendingAdapter2 = this.f66333j) == null || (data = shortTVTrendingAdapter2.getData()) == null || !data.isEmpty()) {
            ShortTVTrendingAdapter shortTVTrendingAdapter3 = this.f66333j;
            if (shortTVTrendingAdapter3 != null && (h02 = shortTVTrendingAdapter3.h0()) != null && h02.r() && (shortTVTrendingAdapter = this.f66333j) != null && (h03 = shortTVTrendingAdapter.h0()) != null) {
                h03.v();
            }
        } else {
            g1();
        }
    }

    private final void hideLoading() {
        showContentView();
    }

    private final void initAd() {
        SafeRecyclerView safeRecyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        x xVar = (x) getMViewBinding();
        if (xVar != null) {
            safeRecyclerView = xVar.f75950b;
        } else {
            safeRecyclerView = null;
        }
        biddingListManager.F(safeRecyclerView);
        biddingListManager.A(v.a(this));
        biddingListManager.G("ShortTvDiscoverMostTrendingScene");
        biddingListManager.z(new m(this));
        this.E = biddingListManager;
    }

    private final void loadMore() {
        SafeRecyclerView safeRecyclerView;
        SafeRecyclerView safeRecyclerView2;
        r6.f h02;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66332i;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "loadMore", false, 4, (Object) null);
        if (m.f34545a.e()) {
            ShortTVTrendingAdapter shortTVTrendingAdapter = this.f66333j;
            if (!(shortTVTrendingAdapter == null || (h02 = shortTVTrendingAdapter.h0()) == null)) {
                h02.w();
            }
            x xVar = (x) getMViewBinding();
            if (xVar != null && (safeRecyclerView2 = xVar.f75950b) != null) {
                safeRecyclerView2.postDelayed(new b(this), 300);
                return;
            }
            return;
        }
        kt.b.f75609a.d(R$string.short_tv_no_network_toast);
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (safeRecyclerView = xVar2.f75950b) != null) {
            safeRecyclerView.postDelayed(new c(this), 500);
        }
    }

    private final void showLoading() {
        showLoadingView();
    }

    private final void x0() {
        Context context;
        if (this.f66337n == null && (context = getContext()) != null) {
            ShortTVFavoriteView shortTVFavoriteView = new ShortTVFavoriteView(this, "collection", H0(), context);
            this.f66337n = shortTVFavoriteView;
            if (this.f66347x) {
                ShortTVTrendingAdapter shortTVTrendingAdapter = this.f66333j;
                if (shortTVTrendingAdapter != null) {
                    Intrinsics.e(shortTVFavoriteView);
                    BaseQuickAdapter.y(shortTVTrendingAdapter, shortTVFavoriteView, 2, 0, 4, (Object) null);
                    return;
                }
                return;
            }
            ShortTVTrendingAdapter shortTVTrendingAdapter2 = this.f66333j;
            if (shortTVTrendingAdapter2 != null) {
                Intrinsics.e(shortTVFavoriteView);
                BaseQuickAdapter.y(shortTVTrendingAdapter2, shortTVFavoriteView, 1, 0, 4, (Object) null);
            }
        }
    }

    private final void y0() {
        SafeRecyclerView safeRecyclerView;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (safeRecyclerView = xVar.f75950b) != null) {
            safeRecyclerView.addOnScrollListener(new a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final com.transsion.shorttv_pugc.utils.a z0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return new com.transsion.shorttv_pugc.utils.a(shortTVDiscoverFragment.getPageName());
    }

    public String E0() {
        return "most_trending";
    }

    /* access modifiers changed from: protected */
    public final ShortTVTrendingAdapter F0() {
        return this.f66333j;
    }

    public int G0() {
        return R$layout.pugc_short_tv_layout_skeleton_drawing_discover;
    }

    /* renamed from: I0 */
    public x getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        x c11 = x.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void b1() {
        V0();
        this.f66334k = "1";
    }

    public final void e1(boolean z10) {
        this.B = z10;
    }

    public void g1() {
        if (!m.f34545a.e()) {
            showNoNetworkView(false);
        } else {
            PageStatusFragment.c0(this, false, 1, (Object) null);
        }
    }

    public View getEmptyView(boolean z10) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.retry(new d(this));
        stateView.showData(4, getScreenType(), false, getPageStateLayoutTitle(), getEmptyDescText());
        return stateView;
    }

    public View getLoadingView() {
        View inflate = LayoutInflater.from(requireContext()).inflate(G0(), getFlStateView(), false);
        View findViewById = inflate.findViewById(R$id.v_bar_space);
        if (this.A != null) {
            View findViewById2 = inflate.findViewById(R$id.v_title);
            Intrinsics.g(findViewById2, "findViewById(...)");
            ViewGroup.LayoutParams layoutParams = findViewById2.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.topMargin = a0.a(10.0f);
                findViewById2.setLayoutParams(bVar);
                int a11 = this.f66348y + a0.a(32.0f);
                Intrinsics.e(findViewById);
                ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                    bVar2.height = a11;
                    findViewById.setLayoutParams(bVar2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else {
            Intrinsics.e(findViewById);
            ViewGroup.LayoutParams layoutParams3 = findViewById.getLayoutParams();
            if (layoutParams3 != null) {
                ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                bVar3.height = this.f66348y;
                findViewById.setLayoutParams(bVar3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        return inflate;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r0 == null) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View getNoNetworkView() {
        /*
            r5 = this;
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r0 = r5.f66335l
            if (r0 == 0) goto L_0x0019
            st.i r0 = r0.R()
            if (r0 == 0) goto L_0x0019
            android.content.Context r1 = r5.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            android.view.View r0 = r0.a(r1)
            if (r0 != 0) goto L_0x001d
        L_0x0019:
            android.view.View r0 = super.getNoNetworkView()
        L_0x001d:
            int r1 = r0.getPaddingStart()
            int r2 = r0.getPaddingTop()
            int r3 = r5.f66348y
            int r2 = r2 + r3
            r3 = 1108082688(0x420c0000, float:35.0)
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            int r2 = r2 + r3
            int r3 = r0.getPaddingEnd()
            int r4 = r0.getPaddingBottom()
            r0.setPadding(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment.getNoNetworkView():android.view.View");
    }

    public String getPageName() {
        return "minitv_explore";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public int getScreenType() {
        return 4;
    }

    public void h1(List list, boolean z10, boolean z11) {
        SwipeRefreshLayout swipeRefreshLayout;
        x xVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        r6.f h02;
        r6.f h03;
        ShortTVTrendingAdapter shortTVTrendingAdapter;
        r6.f h04;
        List<Object> data;
        SwipeRefreshLayout swipeRefreshLayout3;
        r6.f h05;
        r6.f h06;
        ShortTVTrendingAdapter shortTVTrendingAdapter2;
        r6.f h07;
        SwipeRefreshLayout swipeRefreshLayout4;
        x xVar2;
        SwipeRefreshLayout swipeRefreshLayout5;
        List<Object> list2;
        List<Object> data2;
        Subject subject;
        SwipeRefreshLayout swipeRefreshLayout6;
        x xVar3 = (x) getMViewBinding();
        if (!(xVar3 == null || (swipeRefreshLayout6 = xVar3.f75951c) == null)) {
            swipeRefreshLayout6.setEnabled(true);
        }
        if (z10) {
            BiddingListManager biddingListManager = this.E;
            if (biddingListManager != null) {
                biddingListManager.y();
            }
            if (!(list == null || (subject = (Subject) CollectionsKt.k0(list)) == null)) {
                subject.setShowTitle(true);
            }
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            if (z10) {
                hj.b logViewConfig = getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
                ShortTVTrendingAdapter shortTVTrendingAdapter3 = this.f66333j;
                if (shortTVTrendingAdapter3 != null) {
                    shortTVTrendingAdapter3.n1(collection);
                }
            }
            ShortTVTrendingAdapter shortTVTrendingAdapter4 = this.f66333j;
            if (shortTVTrendingAdapter4 == null || (data = shortTVTrendingAdapter4.getData()) == null || !data.isEmpty()) {
                if (z11) {
                    ShortTVTrendingAdapter shortTVTrendingAdapter5 = this.f66333j;
                    if (!(shortTVTrendingAdapter5 == null || (h03 = shortTVTrendingAdapter5.h0()) == null || !h03.r() || (shortTVTrendingAdapter = this.f66333j) == null || (h04 = shortTVTrendingAdapter.h0()) == null)) {
                        h04.s();
                    }
                } else {
                    ShortTVTrendingAdapter shortTVTrendingAdapter6 = this.f66333j;
                    if (!(shortTVTrendingAdapter6 == null || (h02 = shortTVTrendingAdapter6.h0()) == null)) {
                        r6.f.u(h02, false, 1, (Object) null);
                    }
                }
            } else if (z10) {
                Intrinsics.c(getPageName(), "minitv_explore");
            }
            x xVar4 = (x) getMViewBinding();
            if (xVar4 != null && (swipeRefreshLayout = xVar4.f75951c) != null && swipeRefreshLayout.isRefreshing() && (xVar = (x) getMViewBinding()) != null && (swipeRefreshLayout2 = xVar.f75951c) != null) {
                swipeRefreshLayout2.setRefreshing(false);
                return;
            }
            return;
        }
        ShortTVTrendingAdapter shortTVTrendingAdapter7 = this.f66333j;
        if ((shortTVTrendingAdapter7 == null || (data2 = shortTVTrendingAdapter7.getData()) == null || !data2.isEmpty()) && !z10) {
            ShortTVTrendingAdapter shortTVTrendingAdapter8 = this.f66333j;
            if (shortTVTrendingAdapter8 == null || (list2 = shortTVTrendingAdapter8.getData()) == null) {
                list2 = CollectionsKt.l();
            }
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                if (!list2.contains((Subject) next)) {
                    arrayList.add(next);
                }
            }
            if (arrayList.isEmpty()) {
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f66332i;
                Intrinsics.g(str, "TAG");
                a.C0299a.f(aVar, str, "updateList 全部去重了", false, 4, (Object) null);
                return;
            }
            ShortTVTrendingAdapter shortTVTrendingAdapter9 = this.f66333j;
            if (shortTVTrendingAdapter9 != null) {
                shortTVTrendingAdapter9.q(arrayList);
            }
        } else {
            x xVar5 = (x) getMViewBinding();
            if (!(xVar5 == null || (swipeRefreshLayout4 = xVar5.f75951c) == null || !swipeRefreshLayout4.isRefreshing() || (xVar2 = (x) getMViewBinding()) == null || (swipeRefreshLayout5 = xVar2.f75951c) == null)) {
                swipeRefreshLayout5.setRefreshing(false);
            }
            hj.b logViewConfig2 = getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
            ShortTVTrendingAdapter shortTVTrendingAdapter10 = this.f66333j;
            if (shortTVTrendingAdapter10 != null) {
                shortTVTrendingAdapter10.n1(collection);
            }
        }
        if (z11) {
            ShortTVTrendingAdapter shortTVTrendingAdapter11 = this.f66333j;
            if (!(shortTVTrendingAdapter11 == null || (h06 = shortTVTrendingAdapter11.h0()) == null || !h06.r() || (shortTVTrendingAdapter2 = this.f66333j) == null || (h07 = shortTVTrendingAdapter2.h0()) == null)) {
                h07.s();
            }
        } else {
            ShortTVTrendingAdapter shortTVTrendingAdapter12 = this.f66333j;
            if (!(shortTVTrendingAdapter12 == null || (h05 = shortTVTrendingAdapter12.h0()) == null)) {
                r6.f.u(h05, false, 1, (Object) null);
            }
        }
        if (!J0() && this.A == null) {
            B0(false);
            Function1 function1 = this.f66349z;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            c1(false);
            x xVar6 = (x) getMViewBinding();
            if (xVar6 != null && (swipeRefreshLayout3 = xVar6.f75951c) != null) {
                ViewGroup.LayoutParams layoutParams = swipeRefreshLayout3.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    bVar.setMargins(0, a0.a(80.0f), 0, 0);
                    swipeRefreshLayout3.setLayoutParams(bVar);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
    }

    public void initListener() {
        SafeRecyclerView safeRecyclerView;
        SafeRecyclerView safeRecyclerView2;
        SafeRecyclerView safeRecyclerView3;
        if (this.A != null) {
            x xVar = (x) getMViewBinding();
            if (!(xVar == null || (safeRecyclerView3 = xVar.f75950b) == null)) {
                RecyclerView.r rVar = this.A;
                Intrinsics.e(rVar);
                safeRecyclerView3.addOnScrollListener(rVar);
            }
        } else {
            x xVar2 = (x) getMViewBinding();
            if (!(xVar2 == null || (safeRecyclerView2 = xVar2.f75950b) == null)) {
                safeRecyclerView2.addOnScrollListener(new f(this));
            }
        }
        x xVar3 = (x) getMViewBinding();
        if (xVar3 != null && (safeRecyclerView = xVar3.f75950b) != null) {
            safeRecyclerView.post(new j(this));
        }
    }

    public void initViewData() {
        int i11;
        View view;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("tab_id");
        } else {
            i11 = 13;
        }
        this.f66340q = i11;
        x xVar = (x) getMViewBinding();
        if (!(xVar == null || (view = xVar.f75954f) == null)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = this.f66348y;
                view.setLayoutParams(bVar);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        L0();
        initAd();
    }

    public void initViewModel() {
        ShortTvViewModel shortTvViewModel;
        b0 x10;
        b0 T;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66332i;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "initViewModel " + this, false, 4, (Object) null);
        ShortTvViewModel shortTvViewModel2 = (ShortTvViewModel) new v0((y0) this).a(ShortTvViewModel.class);
        this.f66335l = shortTvViewModel2;
        if (!(shortTvViewModel2 == null || (T = shortTvViewModel2.T()) == null)) {
            T.j(this, new g(new h(this)));
        }
        ShortTvViewModel shortTvViewModel3 = this.f66335l;
        if (!(shortTvViewModel3 == null || (x10 = shortTvViewModel3.x()) == null)) {
            x10.j(this, new g(new i(this)));
        }
        showLoading();
        Context context = getContext();
        if (!(context == null || (shortTvViewModel = this.f66335l) == null)) {
            shortTvViewModel.W(context);
        }
        b1();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.E;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onHiddenChanged(boolean z10) {
        SafeRecyclerView safeRecyclerView;
        super.onHiddenChanged(z10);
        if (isResumed() && z10) {
            this.D.e();
            x xVar = (x) getMViewBinding();
            if (xVar != null) {
                safeRecyclerView = xVar.f75950b;
            } else {
                safeRecyclerView = null;
            }
            A0(safeRecyclerView);
        }
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    public void onPause() {
        SafeRecyclerView safeRecyclerView;
        ShortTVBannerView shortTVBannerView;
        ShortTVBannerView shortTVBannerView2;
        super.onPause();
        X0();
        this.D.e();
        x xVar = (x) getMViewBinding();
        if (xVar != null) {
            safeRecyclerView = xVar.f75950b;
        } else {
            safeRecyclerView = null;
        }
        A0(safeRecyclerView);
        q0 q0Var = this.f66342s;
        if (q0Var != null && (shortTVBannerView = q0Var.f75901b) != null && shortTVBannerView.isAttachedToWindow()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f66332i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "onPause banner stopTurning", false, 4, (Object) null);
            q0 q0Var2 = this.f66342s;
            if (q0Var2 != null && (shortTVBannerView2 = q0Var2.f75901b) != null) {
                shortTVBannerView2.stopTurning();
            }
        }
    }

    public void onResume() {
        ShortTVBannerView shortTVBannerView;
        ShortTVBannerView shortTVBannerView2;
        super.onResume();
        this.f66346w = System.currentTimeMillis();
        q0 q0Var = this.f66342s;
        if (q0Var != null && (shortTVBannerView = q0Var.f75901b) != null && shortTVBannerView.isAttachedToWindow()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f66332i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "onResume banner startTurning", false, 4, (Object) null);
            q0 q0Var2 = this.f66342s;
            if (q0Var2 != null && (shortTVBannerView2 = q0Var2.f75901b) != null) {
                shortTVBannerView2.startTurning();
            }
        }
    }

    public void onStart() {
        super.onStart();
        if (isVisible() && this.f66338o) {
            this.f66338o = false;
        }
    }

    public void retryLoadData() {
        List<Object> data;
        ShortTVTrendingAdapter shortTVTrendingAdapter = this.f66333j;
        if (shortTVTrendingAdapter == null || (data = shortTVTrendingAdapter.getData()) == null || data.size() != 0) {
            ShortTVTrendingAdapter shortTVTrendingAdapter2 = this.f66333j;
            if (shortTVTrendingAdapter2 != null && shortTVTrendingAdapter2.h0().i() == LoadMoreStatus.Fail) {
                shortTVTrendingAdapter2.h0().w();
                return;
            }
            return;
        }
        showLoading();
        b1();
    }
}
