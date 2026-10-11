package com.transsion.home.fragment.tab;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.activity.k;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.Channel;
import com.transsion.home.bean.FilterItems;
import com.transsion.home.bean.Item;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.MovieBean;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.view.filter.popup.PopupFilterView;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.home.viewmodel.MovieViewModel;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.web.api.WebConstants;
import gl.g0;
import gl.s;
import hj.i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
import nh.m;
import nh.n;
import org.json.JSONObject;
import rl.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 ­\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002®\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J!\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J7\u0010\u001e\u001a\u00020\u00052&\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u0019\u0010#\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u00052\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0%H\u0002¢\u0006\u0004\b'\u0010(J7\u0010+\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010%2\u0006\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u0010\u0004J\u0019\u00104\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b4\u0010$J\u0019\u00105\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b5\u0010$J\u000f\u00106\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010:\u001a\u0004\u0018\u0001092\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0012H\u0002¢\u0006\u0004\b<\u00108J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0016H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\tH\u0002¢\u0006\u0004\bA\u0010\u000bJ\u0017\u0010D\u001a\u00020\u00022\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ!\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020J2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0005H\u0016¢\u0006\u0004\bN\u0010\u0004J\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0019\u0010U\u001a\u00020\u0005*\u00020S2\u0006\u0010T\u001a\u00020\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0005H\u0016¢\u0006\u0004\bW\u0010\u0004J\u000f\u0010X\u001a\u00020\u0005H\u0016¢\u0006\u0004\bX\u0010\u0004J\u000f\u0010Y\u001a\u00020\u0005H\u0016¢\u0006\u0004\bY\u0010\u0004J\u000f\u0010Z\u001a\u00020\u0005H\u0016¢\u0006\u0004\bZ\u0010\u0004J\u0017\u0010\\\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\\\u0010?J\u000f\u0010]\u001a\u00020\u0005H\u0016¢\u0006\u0004\b]\u0010\u0004J\u000f\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0005H\u0016¢\u0006\u0004\ba\u0010\u0004J\u0017\u0010d\u001a\u00020\t2\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\tH\u0016¢\u0006\u0004\bf\u0010\u000bJ\u000f\u0010g\u001a\u00020\u0005H\u0016¢\u0006\u0004\bg\u0010\u0004J\u0011\u0010i\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0004\bi\u0010jJ\u001f\u0010n\u001a\u00020\u00052\u0006\u0010k\u001a\u00020\u00122\u0006\u0010m\u001a\u00020lH\u0016¢\u0006\u0004\bn\u0010oR\u001d\u0010u\u001a\u0004\u0018\u00010p8BX\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0019\u0010\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u0019\u0010\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001Rq\u0010\u0001\u001aZ\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u001c0\u001bj,\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u001c`\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010£\u0001\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¦\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010¨\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010R\u001a\u0010ª\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010R\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010¨\u0006¯\u0001"}, d2 = {"Lcom/transsion/home/fragment/tab/MovieFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/s;", "<init>", "()V", "", "initScrollListener", "m1", "n1", "", "Z0", "()Ljava/lang/String;", "k1", "channelId", "", "Lcom/transsion/home/bean/Item;", "Y0", "(Ljava/lang/String;)Ljava/util/List;", "", "position", "V0", "(I)V", "", "h1", "()Z", "initViewModel", "A1", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "selectItems", "J1", "(Ljava/util/HashMap;)V", "loadData", "C1", "loadMore", "x1", "(Ljava/lang/String;)V", "", "selectedMap", "w1", "(Ljava/util/Map;)V", "selectedItems", "isRefresh", "X0", "(Ljava/lang/String;Ljava/util/Map;Z)V", "Lcom/transsion/home/bean/MovieBean;", "movieBean", "H1", "(Lcom/transsion/home/bean/MovieBean;Z)V", "showLoadingView", "i1", "string", "F1", "W0", "j1", "e1", "()I", "Lcom/transsion/home/bean/LayoutStyle;", "a1", "(Ljava/lang/String;)Lcom/transsion/home/bean/LayoutStyle;", "b1", "show", "z1", "(Z)V", "l1", "d1", "Landroid/view/LayoutInflater;", "inflater", "g1", "(Landroid/view/LayoutInflater;)Lgl/s;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "p0", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/google/android/material/tabs/TabLayout$Tab;", "selected", "B1", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "lazyLoadData", "startLoading", "hideLoading", "onResume", "hidden", "onHiddenChanged", "onPause", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroyView", "Lcom/transsion/home/bean/FilterItems;", "filterItems", "f1", "(Lcom/transsion/home/bean/FilterItems;)Ljava/lang/String;", "g0", "c0", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Lcom/transsion/memberapi/IMemberApi;", "g", "Lkotlin/Lazy;", "c1", "()Lcom/transsion/memberapi/IMemberApi;", "memberProvider", "Lcom/transsion/home/adapter/a;", "h", "Lcom/transsion/home/adapter/a;", "mAdapter", "Lcom/transsion/home/viewmodel/MovieViewModel;", "i", "Lcom/transsion/home/viewmodel/MovieViewModel;", "mMovieModel", "j", "Landroid/view/View;", "header", "k", "I", "mPage", "l", "Lcom/transsion/home/bean/FilterItems;", "mFilterItems", "m", "Ljava/lang/String;", "mChannelId", "n", "mDeeplinkChannelId", "o", "mFilterJson", "p", "mPerPage", "q", "Ljava/util/HashMap;", "mSubjectTypeMap", "Lcom/transsion/home/view/filter/popup/PopupFilterView;", "r", "Lcom/transsion/home/view/filter/popup/PopupFilterView;", "mFilterView", "", "s", "J", "startShowTime", "t", "mPageFrom", "Lhl/b;", "u", "Lhl/b;", "mExposureHelper", "v", "Ljava/util/Map;", "mLatestSelectItems", "w", "Z", "isViewInitialized", "x", "mNoNetworkView", "y", "mLoadingView", "z", "mNoResultView", "A", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieFragment extends BaseHomeSubFragment<s> {
    public static final a A = new a((DefaultConstructorMarker) null);
    public static final int B = 8;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f54400g = LazyKt.b(new p());
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public com.transsion.home.adapter.a f54401h;

    /* renamed from: i  reason: collision with root package name */
    private MovieViewModel f54402i;

    /* renamed from: j  reason: collision with root package name */
    private View f54403j;

    /* renamed from: k  reason: collision with root package name */
    private int f54404k = 1;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public FilterItems f54405l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public String f54406m;

    /* renamed from: n  reason: collision with root package name */
    private String f54407n;

    /* renamed from: o  reason: collision with root package name */
    private String f54408o;

    /* renamed from: p  reason: collision with root package name */
    private int f54409p = 12;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public HashMap f54410q = new HashMap();

    /* renamed from: r  reason: collision with root package name */
    private PopupFilterView f54411r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public long f54412s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public String f54413t = i.f61672a.i();
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public hl.b f54414u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public Map f54415v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f54416w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public View f54417x;

    /* renamed from: y  reason: collision with root package name */
    private View f54418y;

    /* renamed from: z  reason: collision with root package name */
    private View f54419z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MovieFragment b(a aVar, int i11, boolean z10, String str, String str2, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            if ((i12 & 4) != 0) {
                str = null;
            }
            if ((i12 & 8) != 0) {
                str2 = "";
            }
            return aVar.a(i11, z10, str, str2);
        }

        public final MovieFragment a(int i11, boolean z10, String str, String str2) {
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str2);
            bundle.putBoolean("hide_header_bg", z10);
            bundle.putString("filter_json", str);
            MovieFragment movieFragment = new MovieFragment();
            movieFragment.setArguments(bundle);
            return movieFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieFragment f54420a;

        b(MovieFragment movieFragment) {
            this.f54420a = movieFragment;
        }

        public void onTabReselected(TabLayout.Tab tab) {
            Integer num;
            a.C0299a aVar = lg.a.f27369a;
            if (tab != null) {
                num = Integer.valueOf(tab.getPosition());
            } else {
                num = null;
            }
            a.C0299a.f(aVar, "MovieFragment", "release tab " + num, false, 4, (Object) null);
        }

        public void onTabSelected(TabLayout.Tab tab) {
            Integer num;
            RecyclerView recyclerView;
            a.C0299a aVar = lg.a.f27369a;
            if (tab != null) {
                num = Integer.valueOf(tab.getPosition());
            } else {
                num = null;
            }
            a.C0299a.f(aVar, "MovieFragment", "selected tab " + num, false, 4, (Object) null);
            if (tab != null) {
                this.f54420a.B1(tab, true);
            }
            this.f54420a.f54412s = SystemClock.elapsedRealtime();
            MovieFragment movieFragment = this.f54420a;
            movieFragment.f54413t = movieFragment.f1(movieFragment.f54405l);
            if (tab != null) {
                this.f54420a.V0(tab.getPosition());
                com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, this.f54420a.f54413t, this.f54420a.f54413t, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                hl.b J0 = this.f54420a.f54414u;
                if (J0 != null) {
                    J0.e();
                }
                MovieFragment movieFragment2 = this.f54420a;
                movieFragment2.x1(movieFragment2.f54406m);
                MovieFragment movieFragment3 = this.f54420a;
                movieFragment3.J1((HashMap) movieFragment3.f54410q.get(this.f54420a.f54406m));
                s sVar = (s) this.f54420a.getMViewBinding();
                if (sVar != null && (recyclerView = sVar.f61535c) != null) {
                    recyclerView.scrollToPosition(0);
                }
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            Integer num;
            if (tab != null) {
                this.f54420a.B1(tab, false);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            com.transsion.baselib.helper.a aVar = com.transsion.baselib.helper.a.f52514a;
            MovieFragment movieFragment = this.f54420a;
            aVar.k(movieFragment.f1(movieFragment.f54405l), this.f54420a.f54413t, String.valueOf(elapsedRealtime - this.f54420a.f54412s));
            a.C0299a aVar2 = lg.a.f27369a;
            if (tab != null) {
                num = Integer.valueOf(tab.getPosition());
            } else {
                num = null;
            }
            a.C0299a.f(aVar2, "MovieFragment", "unselected tab " + num, false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieFragment f54421a;

        c(MovieFragment movieFragment) {
            this.f54421a = movieFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            MovieItem movieItem;
            String str;
            String ops;
            com.transsion.home.adapter.a H0 = this.f54421a.f54401h;
            if (H0 != null && (data = H0.getData()) != null) {
                int size = data.size();
                MovieFragment movieFragment = this.f54421a;
                if (i11 < size) {
                    com.transsion.home.adapter.a H02 = movieFragment.f54401h;
                    Boolean bool = null;
                    if (H02 != null) {
                        movieItem = (MovieItem) H02.getItem(i11);
                    } else {
                        movieItem = null;
                    }
                    HashMap hashMap = new HashMap();
                    String str2 = "";
                    if (movieItem == null || (str = movieItem.getSubjectId()) == null) {
                        str = str2;
                    }
                    hashMap.put("subject_id", str);
                    if (movieItem != null) {
                        bool = movieItem.getHasResource();
                    }
                    hashMap.put("has_resource", String.valueOf(bool));
                    hashMap.put("sequence", String.valueOf(i11));
                    if (!(movieItem == null || (ops = movieItem.getOps()) == null)) {
                        str2 = ops;
                    }
                    hashMap.put("ops", str2);
                    hashMap.put("filter_name", movieFragment.Z0());
                    hashMap.put("browse_duration", String.valueOf(j11));
                    com.transsion.baselib.helper.a.f52514a.e(movieFragment.f1(movieFragment.f54405l), hashMap);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(MovieItem movieItem, MovieItem movieItem2) {
            Intrinsics.h(movieItem, "oldItem");
            Intrinsics.h(movieItem2, "newItem");
            return Intrinsics.c(movieItem.getSubjectId(), movieItem2.getSubjectId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(MovieItem movieItem, MovieItem movieItem2) {
            Intrinsics.h(movieItem, "oldItem");
            Intrinsics.h(movieItem2, "newItem");
            return Intrinsics.c(movieItem.getSubjectType(), movieItem2.getSubjectType());
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int[] f54422a;

        /* renamed from: b  reason: collision with root package name */
        private int f54423b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MovieFragment f54424c;

        e(MovieFragment movieFragment) {
            this.f54424c = movieFragment;
        }

        private final void d(RecyclerView recyclerView) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                if (this.f54422a == null) {
                    this.f54422a = new int[((StaggeredGridLayoutManager) layoutManager).Q()];
                }
                ((StaggeredGridLayoutManager) layoutManager).E(this.f54422a);
                this.f54423b = e(this.f54422a);
            } else if (layoutManager instanceof GridLayoutManager) {
                this.f54423b = ((GridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            } else if (layoutManager instanceof LinearLayoutManager) {
                this.f54423b = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            } else {
                throw new RuntimeException("Unsupported layoutManager.");
            }
        }

        private final int e(int[] iArr) {
            if (iArr == null) {
                return 0;
            }
            int i11 = 0;
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
            }
            return i11;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            int i12;
            LoadMoreStatus loadMoreStatus;
            com.transsion.home.adapter.a H0;
            r6.f h02;
            r6.f h03;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            int i13 = 0;
            if (layoutManager != null) {
                i12 = layoutManager.getChildCount();
            } else {
                i12 = 0;
            }
            if (layoutManager != null) {
                i13 = layoutManager.getItemCount();
            }
            if (i11 == 0 && i12 > 0 && this.f54423b >= i13 - 1) {
                com.transsion.home.adapter.a H02 = this.f54424c.f54401h;
                if (H02 == null || (h03 = H02.h0()) == null) {
                    loadMoreStatus = null;
                } else {
                    loadMoreStatus = h03.i();
                }
                if (loadMoreStatus == LoadMoreStatus.Fail && (H0 = this.f54424c.f54401h) != null && (h02 = H0.h0()) != null) {
                    h02.w();
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            d(recyclerView);
        }
    }

    /* compiled from: source */
    public static final class f implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieFragment f54425a;

        f(MovieFragment movieFragment) {
            this.f54425a = movieFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0042, code lost:
            r4 = r4.getData();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onConnected(android.net.Network r4, android.net.NetworkCapabilities r5) {
            /*
                r3 = this;
                java.lang.String r0 = "network"
                kotlin.jvm.internal.Intrinsics.h(r4, r0)
                java.lang.String r4 = "networkCapabilities"
                kotlin.jvm.internal.Intrinsics.h(r5, r4)
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                boolean r4 = r4.isResumed()
                if (r4 != 0) goto L_0x0013
                return
            L_0x0013:
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                com.transsion.home.adapter.a r4 = r4.f54401h
                r5 = 1
                if (r4 == 0) goto L_0x003a
                java.util.List r4 = r4.getData()
                if (r4 == 0) goto L_0x003a
                boolean r4 = r4.isEmpty()
                if (r4 != r5) goto L_0x003a
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                android.view.View r4 = r4.f54417x
                if (r4 == 0) goto L_0x0033
                jg.c.g(r4)
            L_0x0033:
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                r4.loadData()
                goto L_0x00bf
            L_0x003a:
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                com.transsion.home.adapter.a r4 = r4.f54401h
                if (r4 == 0) goto L_0x004d
                java.util.List r4 = r4.getData()
                if (r4 == 0) goto L_0x004d
                int r4 = r4.size()
                goto L_0x004e
            L_0x004d:
                r4 = 0
            L_0x004e:
                if (r4 <= 0) goto L_0x00b0
                com.transsion.home.fragment.tab.MovieFragment r0 = r3.f54425a
                com.transsion.home.adapter.a r0 = r0.f54401h
                r1 = 0
                if (r0 == 0) goto L_0x0067
                java.util.List r0 = r0.getData()
                if (r0 == 0) goto L_0x0067
                int r4 = r4 - r5
                java.lang.Object r4 = r0.get(r4)
                com.transsion.home.bean.MovieItem r4 = (com.transsion.home.bean.MovieItem) r4
                goto L_0x0068
            L_0x0067:
                r4 = r1
            L_0x0068:
                com.transsion.home.fragment.tab.MovieFragment r0 = r3.f54425a
                java.lang.String r0 = r0.f54406m
                if (r4 == 0) goto L_0x0075
                java.lang.String r2 = r4.getChannelId()
                goto L_0x0076
            L_0x0075:
                r2 = r1
            L_0x0076:
                boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
                if (r0 == 0) goto L_0x00a0
                com.transsion.home.fragment.tab.MovieFragment r0 = r3.f54425a
                java.util.Map r0 = r0.f54415v
                if (r4 == 0) goto L_0x0088
                java.util.Map r1 = r4.getSelectItems()
            L_0x0088:
                boolean r4 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
                if (r4 == 0) goto L_0x00a0
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                com.transsion.home.adapter.a r4 = r4.f54401h
                if (r4 == 0) goto L_0x00bf
                r6.f r4 = r4.h0()
                if (r4 == 0) goto L_0x00bf
                r4.w()
                goto L_0x00bf
            L_0x00a0:
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                java.lang.String r0 = r4.f54406m
                com.transsion.home.fragment.tab.MovieFragment r1 = r3.f54425a
                java.util.Map r1 = r1.f54415v
                r4.X0(r0, r1, r5)
                goto L_0x00bf
            L_0x00b0:
                com.transsion.home.fragment.tab.MovieFragment r4 = r3.f54425a
                java.lang.String r0 = r4.f54406m
                com.transsion.home.fragment.tab.MovieFragment r1 = r3.f54425a
                java.util.Map r1 = r1.f54415v
                r4.X0(r0, r1, r5)
            L_0x00bf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.MovieFragment.f.onConnected(android.net.Network, android.net.NetworkCapabilities):void");
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class g implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54426a;

        g(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54426a = function1;
        }

        public final Function a() {
            return this.f54426a;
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
            this.f54426a.invoke(obj);
        }
    }

    private final void A1() {
        PopupFilterView popupFilterView = this.f54411r;
        if (popupFilterView != null) {
            PopupFilterView.initSelectData$default(popupFilterView, Y0(this.f54406m), (HashMap) null, 2, (Object) null);
        }
    }

    private final void C1() {
        View view = this.f54403j;
        if (view != null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.no_network_stub);
            if (this.f54417x == null) {
                this.f54417x = viewStub.inflate();
            }
            View view2 = this.f54417x;
            if (view2 != null) {
                jg.c.k(view2);
                NoNetworkBigView noNetworkBigView = (NoNetworkBigView) view2.findViewById(R$id.state_view);
                if (noNetworkBigView != null) {
                    NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
                    noNetworkBigView.retry(new k(noNetworkBigView, this));
                    noNetworkBigView.goToSetting(new l(this));
                }
                r.a(d1());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D1(NoNetworkBigView noNetworkBigView, MovieFragment movieFragment) {
        jg.c.g(noNetworkBigView);
        movieFragment.loadData();
        r.b(movieFragment.d1());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E1(MovieFragment movieFragment) {
        r.c(movieFragment.d1());
        return Unit.f74408a;
    }

    private final void F1(String str) {
        View view = this.f54403j;
        if (view != null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.no_result_stub);
            if (this.f54419z == null) {
                this.f54419z = viewStub.inflate();
            }
            View view2 = this.f54419z;
            if (view2 != null) {
                jg.c.k(view2);
                TextView textView = (TextView) view2.findViewById(R$id.tv_no_result);
                if (textView != null) {
                    textView.setText(str);
                }
                View findViewById = view2.findViewById(R$id.tv_reset);
                if (findViewById != null) {
                    findViewById.setOnClickListener(new s(this, view2));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(MovieFragment movieFragment, View view, View view2) {
        movieFragment.W0(movieFragment.f54406m);
        movieFragment.x1(movieFragment.f54406m);
        jg.c.g(view);
        movieFragment.startLoading();
        movieFragment.A1();
    }

    private final void H1(MovieBean movieBean, boolean z10) {
        int i11;
        boolean z11;
        com.transsion.home.adapter.a aVar;
        r6.f h02;
        List<Object> list;
        r6.f h03;
        s sVar;
        LinearLayout b11;
        r6.f h04;
        SwipeRefreshLayout swipeRefreshLayout;
        s sVar2;
        SwipeRefreshLayout swipeRefreshLayout2;
        Integer perPage;
        if (movieBean != null) {
            Pager pager = movieBean.getPager();
            if (pager == null || (perPage = pager.getPerPage()) == null) {
                i11 = 10;
            } else {
                i11 = perPage.intValue();
            }
            this.f54409p = i11;
            if (z10) {
                s sVar3 = (s) getMViewBinding();
                if (!(sVar3 == null || (swipeRefreshLayout = sVar3.f61539g) == null || !swipeRefreshLayout.isRefreshing() || (sVar2 = (s) getMViewBinding()) == null || (swipeRefreshLayout2 = sVar2.f61539g) == null)) {
                    swipeRefreshLayout2.setRefreshing(false);
                }
                com.transsion.home.adapter.a aVar2 = this.f54401h;
                if (aVar2 != null) {
                    aVar2.n1(movieBean.getItems());
                }
                List<MovieItem> items = movieBean.getItems();
                if (items == null || !items.isEmpty()) {
                    j1();
                } else {
                    F1(getString(R$string.no_filter_result));
                }
            } else {
                com.transsion.home.adapter.a aVar3 = this.f54401h;
                if (aVar3 != null) {
                    list = aVar3.getData();
                } else {
                    list = null;
                }
                ArrayList arrayList = new ArrayList();
                List<MovieItem> items2 = movieBean.getItems();
                if (items2 == null) {
                    items2 = CollectionsKt.l();
                }
                if (list == null || !(!list.isEmpty())) {
                    arrayList.addAll(items2);
                } else {
                    for (MovieItem next : items2) {
                        if (!list.contains(next)) {
                            arrayList.add(next);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    com.transsion.home.adapter.a aVar4 = this.f54401h;
                    if (aVar4 != null && (h04 = aVar4.h0()) != null) {
                        r6.f.u(h04, false, 1, (Object) null);
                        return;
                    }
                    return;
                }
                com.transsion.home.adapter.a aVar5 = this.f54401h;
                if (aVar5 != null) {
                    aVar5.q(arrayList);
                }
                com.transsion.home.adapter.a aVar6 = this.f54401h;
                if (!(aVar6 == null || (h03 = aVar6.h0()) == null || !h03.r() || (sVar = (s) getMViewBinding()) == null || (b11 = sVar.getRoot()) == null)) {
                    b11.postDelayed(new t(this), 300);
                }
            }
            Pager pager2 = movieBean.getPager();
            if (pager2 != null) {
                z11 = Intrinsics.c(pager2.getHasMore(), Boolean.FALSE);
            } else {
                z11 = false;
            }
            if (z11 && (aVar = this.f54401h) != null && (h02 = aVar.h0()) != null) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(MovieFragment movieFragment) {
        r6.f h02;
        com.transsion.home.adapter.a aVar = movieFragment.f54401h;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.s();
        }
    }

    /* access modifiers changed from: private */
    public final void J1(HashMap hashMap) {
        PopupFilterView popupFilterView = this.f54411r;
        if (popupFilterView != null) {
            popupFilterView.initSelectData(Y0(this.f54406m), hashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void V0(int i11) {
        int i12;
        String str;
        RecyclerView recyclerView;
        List<Channel> typeList;
        Channel channel;
        List<Channel> typeList2;
        FilterItems filterItems = this.f54405l;
        if (filterItems == null || (typeList2 = filterItems.getTypeList()) == null) {
            i12 = -1;
        } else {
            i12 = typeList2.size();
        }
        if (i11 >= 0 && i11 < i12) {
            RecyclerView.m mVar = null;
            if (h1()) {
                str = this.f54407n;
            } else {
                FilterItems filterItems2 = this.f54405l;
                if (filterItems2 == null || (typeList = filterItems2.getTypeList()) == null || (channel = typeList.get(i11)) == null) {
                    str = null;
                } else {
                    str = channel.getChannelId();
                }
            }
            this.f54406m = str;
            this.f54407n = null;
            View view = this.f54403j;
            if (view != null) {
                s sVar = (s) getMViewBinding();
                if (!(sVar == null || (recyclerView = sVar.f61535c) == null)) {
                    mVar = recyclerView.getLayoutManager();
                }
                if (mVar instanceof OffsetGridLayoutManager) {
                    OffsetGridLayoutManager offsetGridLayoutManager = (OffsetGridLayoutManager) mVar;
                    if (offsetGridLayoutManager.U() == e1()) {
                        a.C0299a.f(lg.a.f27369a, "MovieFragment", "span count is same " + offsetGridLayoutManager.U(), false, 4, (Object) null);
                        return;
                    }
                }
                n1();
                ViewParent parent = view.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(view);
                }
                com.transsion.home.adapter.a aVar = this.f54401h;
                if (aVar != null) {
                    BaseQuickAdapter.y(aVar, view, 0, 0, 6, (Object) null);
                }
                showLoadingView();
            }
        }
    }

    private final void W0(String str) {
        HashMap hashMap = (HashMap) this.f54410q.get(str);
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* access modifiers changed from: private */
    public final void X0(String str, Map map, boolean z10) {
        MovieViewModel movieViewModel = this.f54402i;
        if (movieViewModel != null) {
            int i11 = this.f54404k;
            this.f54404k = i11 + 1;
            movieViewModel.k(i11, this.f54409p, str, map, z10);
        }
        this.f54415v = map;
        q0(map);
    }

    private final List Y0(String str) {
        List<Channel> typeList;
        FilterItems filterItems = this.f54405l;
        if (filterItems == null || (typeList = filterItems.getTypeList()) == null) {
            return null;
        }
        for (Channel channel : typeList) {
            if (Intrinsics.c(channel.getChannelId(), str)) {
                return channel.getItems();
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final String Z0() {
        String str;
        HashMap hashMap = (HashMap) this.f54410q.get(this.f54406m);
        if (hashMap == null || (str = (String) hashMap.get("sort")) == null) {
            str = "";
        }
        return "filter_" + str;
    }

    private final LayoutStyle a1(String str) {
        List<Channel> typeList;
        FilterItems filterItems = this.f54405l;
        if (filterItems == null || (typeList = filterItems.getTypeList()) == null) {
            return null;
        }
        for (Channel channel : typeList) {
            if (Intrinsics.c(channel.getChannelId(), str)) {
                return channel.getStyle();
            }
        }
        return null;
    }

    private final int b1() {
        return R$layout.home_empty_view_loading;
    }

    private final IMemberApi c1() {
        return (IMemberApi) this.f54400g.getValue();
    }

    private final String d1() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HomeFragment) {
            return ((HomeFragment) parentFragment).J0();
        }
        return "";
    }

    private final int e1() {
        LayoutStyle a12 = a1(this.f54406m);
        int i11 = 1;
        if (a12 != null) {
            int colNum = a12.getColNum();
            FragmentActivity activity = getActivity();
            if (activity == null || !com.transsion.baseui.util.b.a(activity)) {
                i11 = 0;
            }
            return colNum + i11;
        } else if (Intrinsics.c(this.f54406m, "5") || Intrinsics.c(this.f54406m, PrepareException.ERROR_NO_URL) || Intrinsics.c(this.f54406m, "1003") || Intrinsics.c(this.f54406m, "1004")) {
            return 2;
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || !com.transsion.baseui.util.b.a(activity2)) {
                return 3;
            }
            return 4;
        }
    }

    private final boolean h1() {
        FilterItems filterItems;
        List<Channel> typeList;
        String str = this.f54407n;
        if (!(str == null || str.length() == 0 || (filterItems = this.f54405l) == null || (typeList = filterItems.getTypeList()) == null)) {
            for (Channel channelId : typeList) {
                if (Intrinsics.c(channelId.getChannelId(), this.f54407n)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void i1() {
        View view = this.f54418y;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void initScrollListener() {
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (swipeRefreshLayout2 = sVar.f61539g) == null)) {
            swipeRefreshLayout2.setEnabled(false);
        }
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f61539g) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new o(this));
        }
        s sVar3 = (s) getMViewBinding();
        if (sVar3 != null && (recyclerView = sVar3.f61535c) != null) {
            recyclerView.addOnScrollListener(new e(this));
        }
    }

    private final void initViewModel() {
        MovieViewModel movieViewModel = this.f54402i;
        if (movieViewModel != null) {
            movieViewModel.i().j(this, new g(new i(this)));
            movieViewModel.l().j(this, new g(new m(this)));
            PopupFilterView popupFilterView = this.f54411r;
            if (popupFilterView != null) {
                popupFilterView.setOnFilterListener(new n(this));
            }
        }
    }

    private final void j1() {
        View view = this.f54419z;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void k1() {
        int i11;
        TabLayout tabLayout;
        s sVar;
        View view;
        List<Channel> typeList;
        List<Channel> typeList2;
        g0 g0Var;
        g0 g0Var2;
        List<Channel> typeList3;
        FilterItems filterItems = this.f54405l;
        int i12 = 0;
        if (filterItems == null || (typeList3 = filterItems.getTypeList()) == null) {
            i11 = 0;
        } else {
            i11 = typeList3.size();
        }
        if (i11 > 0) {
            s sVar2 = (s) getMViewBinding();
            ConstraintLayout constraintLayout = null;
            if (sVar2 == null || (g0Var2 = sVar2.f61534b) == null) {
                tabLayout = null;
            } else {
                tabLayout = g0Var2.f61405d;
            }
            s sVar3 = (s) getMViewBinding();
            if (!(sVar3 == null || (g0Var = sVar3.f61534b) == null)) {
                constraintLayout = g0Var.f61404c;
            }
            if (i11 == 1) {
                if (constraintLayout != null) {
                    jg.c.g(constraintLayout);
                }
                x1(this.f54406m);
                J1((HashMap) this.f54410q.get(this.f54406m));
            } else {
                if (constraintLayout != null) {
                    jg.c.k(constraintLayout);
                }
                if (tabLayout != null) {
                    tabLayout.removeAllTabs();
                }
                if (tabLayout != null) {
                    tabLayout.clearOnTabSelectedListeners();
                }
                if (tabLayout != null) {
                    tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b(this));
                }
                FilterItems filterItems2 = this.f54405l;
                if (!(filterItems2 == null || (typeList2 = filterItems2.getTypeList()) == null)) {
                    int i13 = 0;
                    for (Object next : typeList2) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            CollectionsKt.u();
                        }
                        Channel channel = (Channel) next;
                        if (tabLayout != null) {
                            tabLayout.addTab(tabLayout.newTab().setText((CharSequence) channel.getChannelName()), Intrinsics.c(channel.getChannelId(), this.f54406m));
                        }
                        i13 = i14;
                    }
                }
            }
            if (getParentFragment() instanceof HomeFragment) {
                FilterItems filterItems3 = this.f54405l;
                if (!(filterItems3 == null || (typeList = filterItems3.getTypeList()) == null)) {
                    i12 = typeList.size();
                }
                if (i12 <= 1 && (sVar = (s) getMViewBinding()) != null && (view = sVar.f61537e) != null) {
                    jg.c.k(view);
                }
            }
        }
    }

    private final void l1() {
        RecyclerView recyclerView;
        if (this.f54414u == null) {
            hl.b bVar = new hl.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
            s sVar = (s) getMViewBinding();
            if (!(sVar == null || (recyclerView = sVar.f61535c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f54414u = bVar;
        }
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        startLoading();
        MovieViewModel movieViewModel = this.f54402i;
        if (movieViewModel != null) {
            movieViewModel.h(Integer.valueOf(e0()), "v3");
        }
    }

    private final void loadMore() {
        String str = this.f54406m;
        X0(str, (Map) this.f54410q.get(str), false);
    }

    private final void m1() {
        List<Channel> typeList;
        this.f54410q.clear();
        FilterItems filterItems = this.f54405l;
        if (filterItems != null && (typeList = filterItems.getTypeList()) != null) {
            for (Channel channelId : typeList) {
                this.f54410q.put(channelId.getChannelId(), new HashMap());
            }
        }
    }

    private final void n1() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        s sVar;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        int e12 = e1();
        OffsetGridLayoutManager offsetGridLayoutManager = new OffsetGridLayoutManager(getContext(), e12, 1, false);
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (recyclerView4 = sVar2.f61535c) == null)) {
            recyclerView4.setLayoutManager(offsetGridLayoutManager);
        }
        com.transsion.home.adapter.a aVar = new com.transsion.home.adapter.a(new ArrayList(), this.f54414u, a1(this.f54406m), e12);
        aVar.h0().z(true);
        aVar.h0().y(true);
        aVar.h0().D(new q(this));
        aVar.R0(new d());
        aVar.w1(new r(this));
        this.f54401h = aVar;
        s sVar3 = (s) getMViewBinding();
        if (!(sVar3 == null || (recyclerView2 = sVar3.f61535c) == null || recyclerView2.getItemDecorationCount() >= 2 || (sVar = (s) getMViewBinding()) == null || (recyclerView3 = sVar.f61535c) == null)) {
            recyclerView3.addItemDecoration(new ig.b(a0.a(4.0f), a0.a(4.0f), a0.a(16.0f), a0.a(16.0f)));
        }
        s sVar4 = (s) getMViewBinding();
        if (sVar4 != null && (recyclerView = sVar4.f61535c) != null) {
            recyclerView.setAdapter(this.f54401h);
        }
    }

    /* access modifiers changed from: private */
    public static final void o1(MovieFragment movieFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            movieFragment.loadMore();
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
        s sVar = (s) movieFragment.getMViewBinding();
        if (sVar != null && (recyclerView = sVar.f61535c) != null) {
            recyclerView.postDelayed(new u(movieFragment), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void p1(MovieFragment movieFragment) {
        r6.f h02;
        com.transsion.home.adapter.a aVar = movieFragment.f54401h;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void q1(MovieFragment movieFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        MovieFragment movieFragment2 = movieFragment;
        BaseQuickAdapter baseQuickAdapter2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter2, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter2.getItem(i11);
        if (item instanceof MovieItem) {
            MovieItem movieItem = (MovieItem) item;
            String subjectId = movieItem.getSubjectId();
            if (subjectId != null) {
                Subject subject = r3;
                Subject subject2 = new Subject(subjectId, movieItem.getSubjectType(), movieItem.getTitle(), (String) null, (Cover) null, (String) null, movieItem.getDescription(), (String) null, (Integer) null, movieItem.getGenre(), (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, movieItem.getOps(), (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (com.transsion.moviedetailapi.bean.LayoutStyle) null, movieItem.getPlayUrl(), (Boolean) null, (VipInfo) null, -524872, 117440511, (DefaultConstructorMarker) null);
                h.f(subject, movieFragment.Z0());
            }
            HashMap hashMap = new HashMap();
            String subjectId2 = movieItem.getSubjectId();
            String str = "";
            if (subjectId2 == null) {
                subjectId2 = str;
            }
            hashMap.put("subject_id", subjectId2);
            hashMap.put("sequence", String.valueOf(i11));
            String ops = movieItem.getOps();
            if (ops != null) {
                str = ops;
            }
            hashMap.put("ops", str);
            hashMap.put("filter_name", movieFragment.Z0());
            com.transsion.baselib.helper.a.f52514a.f(movieFragment2.f1(movieFragment2.f54405l), hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final void r1(MovieFragment movieFragment) {
        movieFragment.c0();
    }

    /* access modifiers changed from: private */
    public static final Unit s1(MovieFragment movieFragment, BaseDto baseDto) {
        SwipeRefreshLayout swipeRefreshLayout;
        if (baseDto == null) {
            return Unit.f74408a;
        }
        if (!Intrinsics.c(baseDto.getCode(), "0")) {
            s sVar = (s) movieFragment.getMViewBinding();
            if (!(sVar == null || (swipeRefreshLayout = sVar.f61539g) == null)) {
                swipeRefreshLayout.postDelayed(new j(movieFragment), 200);
            }
            return Unit.f74408a;
        }
        movieFragment.f54405l = (FilterItems) baseDto.getData();
        movieFragment.V0(0);
        movieFragment.m1();
        movieFragment.k1();
        com.transsion.home.adapter.a aVar = movieFragment.f54401h;
        if (aVar != null) {
            aVar.F1(movieFragment.a1(movieFragment.f54406m));
        }
        return Unit.f74408a;
    }

    private final void showLoadingView() {
        View view = this.f54403j;
        if (view != null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.loading_stub);
            if (viewStub != null) {
                viewStub.setLayoutResource(b1());
            }
            if (this.f54418y == null) {
                this.f54418y = viewStub.inflate();
            }
            View view2 = this.f54418y;
            if (view2 != null) {
                jg.c.k(view2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t1(MovieFragment movieFragment) {
        movieFragment.hideLoading();
        movieFragment.C1();
    }

    /* access modifiers changed from: private */
    public static final Unit u1(MovieFragment movieFragment, RefreshBaseDto refreshBaseDto) {
        List<Object> data;
        r6.f h02;
        com.transsion.home.adapter.a aVar;
        r6.f h03;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        SwipeRefreshLayout swipeRefreshLayout3;
        if (refreshBaseDto == null) {
            return Unit.f74408a;
        }
        s sVar = (s) movieFragment.getMViewBinding();
        if (!(sVar == null || (swipeRefreshLayout3 = sVar.f61539g) == null)) {
            swipeRefreshLayout3.setEnabled(true);
        }
        if (!Intrinsics.c(refreshBaseDto.getCode(), "0")) {
            if (refreshBaseDto.isRefresh()) {
                s sVar2 = (s) movieFragment.getMViewBinding();
                if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f61539g) == null || !swipeRefreshLayout.isRefreshing())) {
                    s sVar3 = (s) movieFragment.getMViewBinding();
                    if (!(sVar3 == null || (swipeRefreshLayout2 = sVar3.f61539g) == null)) {
                        swipeRefreshLayout2.setRefreshing(false);
                    }
                    movieFragment.n0();
                }
            } else {
                com.transsion.home.adapter.a aVar2 = movieFragment.f54401h;
                if (!(aVar2 == null || (h02 = aVar2.h0()) == null || !h02.r() || (aVar = movieFragment.f54401h) == null || (h03 = aVar.h0()) == null)) {
                    h03.v();
                }
            }
            com.transsion.home.adapter.a aVar3 = movieFragment.f54401h;
            if (aVar3 == null || (data = aVar3.getData()) == null || data.size() != 0) {
                if (!m.f34545a.e()) {
                    uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
                } else {
                    uh.b.f35468a.d(com.transsnet.downloader.R$string.str_ad_video_error_tips);
                }
                movieFragment.i1();
                return Unit.f74408a;
            }
            if (!m.f34545a.e()) {
                movieFragment.C1();
            } else {
                movieFragment.F1(movieFragment.getString(R$string.home_no_network_content));
            }
            movieFragment.i1();
            return Unit.f74408a;
        }
        hj.b logViewConfig = movieFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        MovieBean movieBean = (MovieBean) refreshBaseDto.getData();
        if (movieBean != null) {
            movieFragment.H1(movieBean, refreshBaseDto.isRefresh());
            View view = movieFragment.f54417x;
            if (view != null) {
                jg.c.g(view);
            }
        }
        movieFragment.hideLoading();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v1(MovieFragment movieFragment, Map map) {
        Intrinsics.h(map, "it");
        movieFragment.w1(map);
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, movieFragment.f1(movieFragment.f54405l), map.toString(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        hl.b bVar = movieFragment.f54414u;
        if (bVar != null) {
            bVar.e();
        }
        return Unit.f74408a;
    }

    private final void w1(Map map) {
        this.f54404k = 1;
        HashMap hashMap = (HashMap) this.f54410q.get(this.f54406m);
        if (hashMap != null) {
            hashMap.clear();
        }
        if (hashMap != null) {
            hashMap.putAll(map);
        }
        X0(this.f54406m, hashMap, true);
    }

    /* access modifiers changed from: private */
    public final void x1(String str) {
        List<Channel> typeList;
        String str2;
        String str3;
        this.f54404k = 1;
        FilterItems filterItems = this.f54405l;
        if (filterItems != null && (typeList = filterItems.getTypeList()) != null) {
            for (Channel channel : typeList) {
                if (Intrinsics.c(channel.getChannelId(), str)) {
                    HashMap hashMap = (HashMap) this.f54410q.get(str);
                    String str4 = this.f54408o;
                    if (str4 == null || str4.length() <= 0) {
                        List<Item> items = channel.getItems();
                        if (items != null) {
                            for (Item item : items) {
                                if (hashMap != null) {
                                    str2 = (String) hashMap.get(item.getFilterType());
                                } else {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    if (item.getRangeVals() != null) {
                                        String a11 = PopupFilterView.Companion.a(item.getRangeVals().getMinVal(), item.getRangeVals().getMaxVal());
                                        if (hashMap != null) {
                                            hashMap.put(item.getFilterType(), a11);
                                        }
                                    } else if (!item.getFilterValsV2().isEmpty() && hashMap != null) {
                                        hashMap.put(item.getFilterType(), item.getFilterValsV2().get(0).getId());
                                    }
                                }
                            }
                        }
                    } else {
                        try {
                            String str5 = this.f54408o;
                            if (str5 == null) {
                                str5 = "";
                            }
                            JSONObject jSONObject = new JSONObject(str5);
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                String string = jSONObject.getString(next);
                                if (hashMap != null) {
                                    hashMap.put(next, string);
                                }
                            }
                            Unit unit = Unit.f74408a;
                        } catch (Exception unused) {
                            List<Item> items2 = channel.getItems();
                            if (items2 != null) {
                                for (Item item2 : items2) {
                                    if (hashMap != null) {
                                        str3 = (String) hashMap.get(item2.getFilterType());
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 == null && hashMap != null) {
                                        hashMap.put(item2.getFilterType(), item2.getFilterValsV2().get(0).getId());
                                    }
                                }
                                Unit unit2 = Unit.f74408a;
                            }
                        }
                    }
                    this.f54408o = null;
                    X0(str, hashMap, true);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final IMemberApi y1() {
        return (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
    }

    private final void z1(boolean z10) {
        if (e0() != HomeTabId.Game.getValue()) {
            return;
        }
        if (z10) {
            IMemberApi c12 = c1();
            if (c12 != null) {
                c12.i();
                return;
            }
            return;
        }
        IMemberApi c13 = c1();
        if (c13 != null) {
            c13.q();
        }
    }

    public final void B1(TabLayout.Tab tab, boolean z10) {
        Intrinsics.h(tab, "<this>");
        try {
            Field declaredField = tab.getClass().getDeclaredField(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(tab);
            Field declaredField2 = obj.getClass().getDeclaredField("textView");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Intrinsics.f(obj2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) obj2;
            textView.setTextSize(14.0f);
            if (z10) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void c0() {
        super.c0();
        this.f54404k = 1;
        String str = this.f54406m;
        X0(str, (Map) this.f54410q.get(str), true);
        hl.b bVar = this.f54414u;
        if (bVar != null) {
            bVar.e();
        }
    }

    public RecyclerView f0() {
        s sVar = (s) getMViewBinding();
        if (sVar != null) {
            return sVar.f61535c;
        }
        return null;
    }

    public final String f1(FilterItems filterItems) {
        List<Channel> typeList;
        String d02 = d0();
        if (d02 == null || d02.length() == 0) {
            if (!(filterItems == null || (typeList = filterItems.getTypeList()) == null)) {
                for (Channel channel : typeList) {
                    if (Intrinsics.c(this.f54406m, channel.getChannelId())) {
                        String channelName = channel.getChannelName();
                        if (channelName == null) {
                            return d1();
                        }
                        return channelName;
                    }
                }
            }
            return d1();
        }
        String d03 = d0();
        if (d03 == null) {
            return "";
        }
        return d03;
    }

    public String g0() {
        int e12 = e1();
        if (e12 == 2) {
            return "HomeFragmentListGrid2TemplateAd";
        }
        if (e12 != 3) {
            return "HomeFragmentListLinearTemplateAd";
        }
        return "HomeFragmentListGrid3TemplateAd";
    }

    /* renamed from: g1 */
    public s getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        s c11 = s.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void hideLoading() {
        i1();
    }

    public void initView(View view, Bundle bundle) {
        PopupFilterView popupFilterView;
        s sVar;
        View view2;
        View view3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (view3 = sVar2.f61538f) == null)) {
            view3.getLayoutParams().height = h0();
        }
        Bundle arguments = getArguments();
        if (!(arguments == null || !arguments.getBoolean("hide_header_bg", false) || (sVar = (s) getMViewBinding()) == null || (view2 = sVar.f61538f) == null)) {
            jg.c.g(view2);
        }
        this.f54402i = (MovieViewModel) new v0((y0) this).a(MovieViewModel.class);
        s sVar3 = (s) getMViewBinding();
        if (sVar3 != null) {
            popupFilterView = sVar3.f61536d;
        } else {
            popupFilterView = null;
        }
        this.f54411r = popupFilterView;
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "wrapperNativeManager");
        Context context = getContext();
        if ((context == null || !com.transsion.baseui.util.b.a(context)) && biddingNativeManager2 != null) {
            MovieItem movieItem = new MovieItem((String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Cover) null, (String) null, (Integer) null, (List) null, (String) null, (Boolean) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Map) null, (BiddingNativeManager) null, (PlayUrl) null, (VipInfo) null, 134217727, (DefaultConstructorMarker) null);
            movieItem.setNonAdDelegate(biddingNativeManager2);
            com.transsion.home.adapter.a aVar = this.f54401h;
            if (aVar == null || (data = aVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 < 0 || i13 > i12) {
                com.transsion.home.adapter.a aVar2 = this.f54401h;
                if (aVar2 != null) {
                    aVar2.p(movieItem);
                    return;
                }
                return;
            }
            com.transsion.home.adapter.a aVar3 = this.f54401h;
            if (aVar3 != null) {
                aVar3.n(i13, movieItem);
            }
        }
    }

    public void lazyLoadData() {
        if (!this.f54416w) {
            this.f54416w = true;
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.header_movie, (ViewGroup) null);
            this.f54403j = inflate;
            if (inflate != null) {
                l1();
                n1();
                initScrollListener();
                com.transsion.home.adapter.a aVar = this.f54401h;
                if (aVar != null) {
                    BaseQuickAdapter.y(aVar, inflate, 0, 0, 6, (Object) null);
                }
                initViewModel();
                setNetListener(new f(this));
            }
            a.C0299a.f(lg.a.f27369a, "MovieFragment", "lazyLoadData() --> View延迟初始化完成", false, 4, (Object) null);
        }
        loadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(d1(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        com.transsion.home.adapter.a aVar = this.f54401h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("filter_json");
        } else {
            str = null;
        }
        this.f54408o = str;
    }

    public void onDestroyView() {
        b0 m11;
        b0 j11;
        this.f54404k = 1;
        MovieViewModel movieViewModel = this.f54402i;
        if (!(movieViewModel == null || (j11 = movieViewModel.j()) == null)) {
            j11.q((Object) null);
        }
        MovieViewModel movieViewModel2 = this.f54402i;
        if (!(movieViewModel2 == null || (m11 = movieViewModel2.m()) == null)) {
            m11.q((Object) null);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        int e02 = e0();
        k.h((String) null, this, z10, "tabId=" + e02, 1, (Object) null);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            z1(false);
            logPause();
            this.f54412s = SystemClock.elapsedRealtime();
            return;
        }
        logResume();
        z1(true);
    }

    public void onPause() {
        super.onPause();
        if (e0() == 2) {
            com.transsion.baselib.helper.a.f52514a.k(f1(this.f54405l), i.f61672a.i(), String.valueOf(SystemClock.elapsedRealtime() - this.f54412s));
        }
        hl.b bVar = this.f54414u;
        if (bVar != null) {
            bVar.e();
        }
        int e02 = e0();
        k.l((String) null, this, "tabId=" + e02, 1, (Object) null);
        z1(false);
    }

    public void onResume() {
        com.transsion.home.adapter.a aVar;
        List<Object> data;
        super.onResume();
        this.f54412s = SystemClock.elapsedRealtime();
        View view = this.f54417x;
        if (view != null && jg.c.i(view) && m.f34545a.e() && (aVar = this.f54401h) != null && (data = aVar.getData()) != null && data.isEmpty()) {
            View view2 = this.f54417x;
            if (view2 != null) {
                jg.c.g(view2);
            }
            loadData();
        }
        int e02 = e0();
        boolean isVisible = isVisible();
        k.p((String) null, this, "tabId=" + e02 + " visible=" + isVisible, 1, (Object) null);
        z1(true);
    }

    public void p0() {
        RecyclerView recyclerView;
        s sVar = (s) getMViewBinding();
        if (sVar != null && (recyclerView = sVar.f61535c) != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    public void startLoading() {
        showLoadingView();
    }
}
