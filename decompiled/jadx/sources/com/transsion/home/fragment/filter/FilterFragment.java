package com.transsion.home.fragment.filter;

import android.content.Context;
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
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.nativead.BiddingListManager;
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
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.view.filter.expand.FilterExpandView;
import com.transsion.home.view.filter.expand.TabExpandView;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.home.viewmodel.MovieViewModel;
import com.transsion.moviedetailapi.SubjectType;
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
import com.transsnet.downloader.DownloadManagerApi;
import gl.e0;
import gl.f0;
import gl.o;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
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

@SourceDebugExtension
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ²\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002³\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J;\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u00172\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0004J7\u0010*\u001a\u00020\u00072&\u0010)\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0004J\u001f\u00101\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u00102JI\u00106\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00162&\u00103\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010\u0004J\u0019\u0010@\u001a\u00020\u00072\b\u0010?\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b@\u0010AJC\u0010C\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00162(\b\u0002\u0010B\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017H\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bE\u0010AJ\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020#H\u0002¢\u0006\u0004\bG\u0010HJ\u001b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020#H\u0002¢\u0006\u0004\bL\u0010HJ\u000f\u0010M\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010\u0004J\u000f\u0010N\u001a\u00020\u0016H\u0002¢\u0006\u0004\bN\u0010OJ+\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160Q2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u0016H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00022\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u0019\u0010Z\u001a\u00020\u00072\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\u00052\b\u0010Y\u001a\u0004\u0018\u00010XH\u0017¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0007H\u0016¢\u0006\u0004\b_\u0010\u0004J\u000f\u0010`\u001a\u00020\u0007H\u0016¢\u0006\u0004\b`\u0010\u0004J\u000f\u0010a\u001a\u00020\u0007H\u0016¢\u0006\u0004\ba\u0010\u0004J\u000f\u0010b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bb\u0010\u0004J\u0017\u0010d\u001a\u00020\u00072\u0006\u0010c\u001a\u000204H\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0007H\u0016¢\u0006\u0004\bf\u0010\u0004J\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u0007H\u0016¢\u0006\u0004\bj\u0010\u0004J!\u0010m\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u00162\b\u0010l\u001a\u0004\u0018\u00010k¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u0016H\u0016¢\u0006\u0004\bo\u0010OJ\u000f\u0010p\u001a\u00020\u0007H\u0016¢\u0006\u0004\bp\u0010\u0004J\u0011\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\br\u0010sJ\u001f\u0010w\u001a\u00020\u00072\u0006\u0010t\u001a\u00020#2\u0006\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0019\u0010\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u0018\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001Rq\u0010¡\u0001\u001aZ\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u00170\u0015j,\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u0017`\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010 \u0001R\u001a\u0010¥\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R9\u0010«\u0001\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010 \u0001R\u001b\u0010­\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010\u0001¨\u0006´\u0001"}, d2 = {"Lcom/transsion/home/fragment/filter/FilterFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/o;", "<init>", "()V", "Landroid/view/View;", "header", "", "m1", "(Landroid/view/View;)V", "h1", "g1", "Ltl/a;", "item", "y1", "(Ltl/a;)V", "i1", "d1", "", "Lcom/transsion/home/bean/Channel;", "list", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "e1", "(Ljava/util/List;)Ljava/util/HashMap;", "", "x1", "(Ljava/util/List;)V", "T0", "()Ljava/util/List;", "channelId", "Lcom/transsion/home/bean/Item;", "S0", "(Ljava/lang/String;)Ljava/util/List;", "", "position", "P0", "(I)V", "initViewModel", "E1", "selectItems", "I1", "(Ljava/util/HashMap;)V", "loadData", "z1", "loadMore", "filterType", "filterValue", "u1", "(Ljava/lang/String;Ljava/lang/String;)V", "selectedItems", "", "isRefresh", "R0", "(Ljava/lang/String;Ljava/util/HashMap;Z)V", "Lcom/transsion/home/bean/MovieBean;", "movieBean", "F1", "(Lcom/transsion/home/bean/MovieBean;Z)V", "H1", "showLoadingView", "b1", "string", "C1", "(Ljava/lang/String;)V", "selectMap", "v1", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Q0", "c1", "Y0", "()I", "Lcom/transsion/home/bean/LayoutStyle;", "V0", "(Ljava/lang/String;)Lcom/transsion/home/bean/LayoutStyle;", "W0", "f1", "X0", "()Ljava/lang/String;", "key", "", "U0", "(Ltl/a;Ljava/lang/String;)Ljava/util/Map;", "Landroid/view/LayoutInflater;", "inflater", "a1", "(Landroid/view/LayoutInflater;)Lgl/o;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "startLoading", "hideLoading", "onResume", "hidden", "onHiddenChanged", "(Z)V", "onPause", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroyView", "Lcom/transsion/home/bean/FilterItems;", "filterItems", "Z0", "(Ljava/lang/String;Lcom/transsion/home/bean/FilterItems;)Ljava/lang/String;", "g0", "c0", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Lcom/transsion/home/adapter/a;", "g", "Lcom/transsion/home/adapter/a;", "mAdapter", "Lcom/transsion/home/viewmodel/MovieViewModel;", "h", "Lcom/transsion/home/viewmodel/MovieViewModel;", "mMovieModel", "i", "Landroid/view/View;", "Lgl/e0;", "j", "Lgl/e0;", "headerBinding", "Lcom/transsion/home/view/filter/expand/TabExpandView;", "k", "Lcom/transsion/home/view/filter/expand/TabExpandView;", "channelView", "Lcom/transsion/home/view/filter/expand/FilterExpandView;", "l", "Lcom/transsion/home/view/filter/expand/FilterExpandView;", "filterView", "m", "I", "mPage", "n", "Ljava/lang/String;", "mFilterJson", "o", "Lcom/transsion/home/bean/FilterItems;", "mFilterItems", "p", "mChannelId", "q", "mPerPage", "r", "Z", "mUpdateFilterItems", "s", "Ljava/util/HashMap;", "mSubjectTypeMap", "", "t", "J", "startShowTime", "Lhl/b;", "u", "Lhl/b;", "mExposureHelper", "v", "mLatestSelectItems", "w", "mNoNetworkView", "x", "mLoadingView", "y", "mNoResultView", "z", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FilterFragment extends BaseHomeSubFragment<o> {
    public static final int A = 8;

    /* renamed from: z  reason: collision with root package name */
    public static final a f54083z = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public com.transsion.home.adapter.a f54084g;

    /* renamed from: h  reason: collision with root package name */
    private MovieViewModel f54085h;

    /* renamed from: i  reason: collision with root package name */
    private View f54086i;

    /* renamed from: j  reason: collision with root package name */
    private e0 f54087j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public TabExpandView f54088k;

    /* renamed from: l  reason: collision with root package name */
    private FilterExpandView f54089l;

    /* renamed from: m  reason: collision with root package name */
    private int f54090m = 1;

    /* renamed from: n  reason: collision with root package name */
    private volatile String f54091n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public FilterItems f54092o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f54093p;

    /* renamed from: q  reason: collision with root package name */
    private int f54094q = 12;

    /* renamed from: r  reason: collision with root package name */
    private boolean f54095r = true;

    /* renamed from: s  reason: collision with root package name */
    private HashMap f54096s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    private long f54097t = SystemClock.elapsedRealtime();

    /* renamed from: u  reason: collision with root package name */
    private hl.b f54098u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public HashMap f54099v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public View f54100w;

    /* renamed from: x  reason: collision with root package name */
    private View f54101x;

    /* renamed from: y  reason: collision with root package name */
    private View f54102y;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FilterFragment a(int i11, String str, String str2) {
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            bundle.putString("filter_json", str2);
            FilterFragment filterFragment = new FilterFragment();
            filterFragment.setArguments(bundle);
            return filterFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FilterFragment f54103a;

        b(FilterFragment filterFragment) {
            this.f54103a = filterFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            MovieItem movieItem;
            String str;
            String ops;
            com.transsion.home.adapter.a H0 = this.f54103a.f54084g;
            if (H0 != null) {
                H0.s0();
            }
            com.transsion.home.adapter.a H02 = this.f54103a.f54084g;
            if (H02 != null && (data = H02.getData()) != null) {
                int size = data.size();
                FilterFragment filterFragment = this.f54103a;
                if (i11 < size) {
                    com.transsion.home.adapter.a H03 = filterFragment.f54084g;
                    Boolean bool = null;
                    if (H03 != null) {
                        movieItem = (MovieItem) H03.getItem(i11);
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
                    com.transsion.baselib.helper.a.f52514a.e(filterFragment.Z0(filterFragment.f54093p, filterFragment.f54092o), hashMap);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends DiffUtil.e {
        c() {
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
    public static final class d extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f54104a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FilterFragment f54105b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f54106c;

        d(FilterFragment filterFragment, View view) {
            this.f54105b = filterFragment;
            this.f54106c = view;
        }

        private final void d(RecyclerView recyclerView) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type com.transsion.home.view.layoutmanager.OffsetGridLayoutManager");
            this.f54104a = ((OffsetGridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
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
            if (i11 == 0 && i12 > 0 && this.f54104a >= i13 - 1) {
                com.transsion.home.adapter.a H02 = this.f54105b.f54084g;
                if (H02 == null || (h03 = H02.h0()) == null) {
                    loadMoreStatus = null;
                } else {
                    loadMoreStatus = h03.i();
                }
                if (loadMoreStatus == LoadMoreStatus.Fail && (H0 = this.f54105b.f54084g) != null && (h02 = H0.h0()) != null) {
                    h02.w();
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            f0 f0Var;
            ConstraintLayout constraintLayout;
            f0 f0Var2;
            f0 f0Var3;
            ConstraintLayout constraintLayout2;
            Intrinsics.h(recyclerView, "recyclerView");
            int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int measuredHeight = this.f54106c.getMeasuredHeight();
            TabExpandView G0 = this.f54105b.f54088k;
            if (G0 == null) {
                Intrinsics.z("channelView");
                G0 = null;
            }
            if (computeVerticalScrollOffset > measuredHeight - G0.getMeasuredHeight()) {
                o oVar = (o) this.f54105b.getMViewBinding();
                if (!(oVar == null || (f0Var3 = oVar.f61500b) == null || (constraintLayout2 = f0Var3.f61395c) == null)) {
                    jg.c.k(constraintLayout2);
                }
                o oVar2 = (o) this.f54105b.getMViewBinding();
                if (!(oVar2 == null || (f0Var2 = oVar2.f61500b) == null)) {
                    FilterFragment filterFragment = this.f54105b;
                    ConstraintLayout constraintLayout3 = f0Var2.f61395c;
                    Intrinsics.g(constraintLayout3, "llTabFilter");
                    jg.c.k(constraintLayout3);
                    filterFragment.H1();
                }
            } else {
                o oVar3 = (o) this.f54105b.getMViewBinding();
                if (!(oVar3 == null || (f0Var = oVar3.f61500b) == null || (constraintLayout = f0Var.f61395c) == null)) {
                    jg.c.g(constraintLayout);
                }
            }
            d(recyclerView);
        }
    }

    /* compiled from: source */
    public static final class e implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FilterFragment f54107a;

        e(FilterFragment filterFragment) {
            this.f54107a = filterFragment;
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
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                boolean r4 = r4.isResumed()
                if (r4 != 0) goto L_0x0013
                return
            L_0x0013:
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                com.transsion.home.adapter.a r4 = r4.f54084g
                r5 = 1
                if (r4 == 0) goto L_0x003a
                java.util.List r4 = r4.getData()
                if (r4 == 0) goto L_0x003a
                boolean r4 = r4.isEmpty()
                if (r4 != r5) goto L_0x003a
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                android.view.View r4 = r4.f54100w
                if (r4 == 0) goto L_0x0033
                jg.c.g(r4)
            L_0x0033:
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                r4.loadData()
                goto L_0x00bf
            L_0x003a:
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                com.transsion.home.adapter.a r4 = r4.f54084g
                if (r4 == 0) goto L_0x004d
                java.util.List r4 = r4.getData()
                if (r4 == 0) goto L_0x004d
                int r4 = r4.size()
                goto L_0x004e
            L_0x004d:
                r4 = 0
            L_0x004e:
                if (r4 <= 0) goto L_0x00b0
                com.transsion.home.fragment.filter.FilterFragment r0 = r3.f54107a
                com.transsion.home.adapter.a r0 = r0.f54084g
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
                com.transsion.home.fragment.filter.FilterFragment r0 = r3.f54107a
                java.lang.String r0 = r0.f54093p
                if (r4 == 0) goto L_0x0075
                java.lang.String r2 = r4.getChannelId()
                goto L_0x0076
            L_0x0075:
                r2 = r1
            L_0x0076:
                boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
                if (r0 == 0) goto L_0x00a0
                com.transsion.home.fragment.filter.FilterFragment r0 = r3.f54107a
                java.util.HashMap r0 = r0.f54099v
                if (r4 == 0) goto L_0x0088
                java.util.Map r1 = r4.getSelectItems()
            L_0x0088:
                boolean r4 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
                if (r4 == 0) goto L_0x00a0
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                com.transsion.home.adapter.a r4 = r4.f54084g
                if (r4 == 0) goto L_0x00bf
                r6.f r4 = r4.h0()
                if (r4 == 0) goto L_0x00bf
                r4.w()
                goto L_0x00bf
            L_0x00a0:
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                java.lang.String r0 = r4.f54093p
                com.transsion.home.fragment.filter.FilterFragment r1 = r3.f54107a
                java.util.HashMap r1 = r1.f54099v
                r4.R0(r0, r1, r5)
                goto L_0x00bf
            L_0x00b0:
                com.transsion.home.fragment.filter.FilterFragment r4 = r3.f54107a
                java.lang.String r0 = r4.f54093p
                com.transsion.home.fragment.filter.FilterFragment r1 = r3.f54107a
                java.util.HashMap r1 = r1.f54099v
                r4.R0(r0, r1, r5)
            L_0x00bf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.FilterFragment.e.onConnected(android.net.Network, android.net.NetworkCapabilities):void");
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54108a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54108a = function1;
        }

        public final Function a() {
            return this.f54108a;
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
            this.f54108a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A1(NoNetworkBigView noNetworkBigView, FilterFragment filterFragment) {
        jg.c.g(noNetworkBigView);
        filterFragment.loadData();
        r.b(filterFragment.X0());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B1(FilterFragment filterFragment) {
        r.c(filterFragment.X0());
        return Unit.f74408a;
    }

    private final void C1(String str) {
        if (this.f54102y == null) {
            e0 e0Var = this.f54087j;
            if (e0Var == null) {
                Intrinsics.z("headerBinding");
                e0Var = null;
            }
            this.f54102y = e0Var.f61389g.inflate();
        }
        View view = this.f54102y;
        if (view != null) {
            jg.c.k(view);
            TextView textView = (TextView) view.findViewById(R$id.tv_no_result);
            if (textView != null) {
                textView.setText(str);
            }
            View findViewById = view.findViewById(R$id.tv_reset);
            if (findViewById != null) {
                findViewById.setOnClickListener(new m(this, view));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(FilterFragment filterFragment, View view, View view2) {
        filterFragment.Q0(filterFragment.f54093p);
        filterFragment.f54091n = null;
        jg.c.g(view);
        filterFragment.f54095r = true;
        filterFragment.loadData();
    }

    private final void E1() {
        List S0;
        if (this.f54095r && (S0 = S0(this.f54093p)) != null) {
            FilterExpandView filterExpandView = this.f54089l;
            FilterExpandView filterExpandView2 = null;
            if (filterExpandView == null) {
                Intrinsics.z("filterView");
                filterExpandView = null;
            }
            if (!filterExpandView.getHasInit()) {
                FilterExpandView filterExpandView3 = this.f54089l;
                if (filterExpandView3 == null) {
                    Intrinsics.z("filterView");
                    filterExpandView3 = null;
                }
                FilterExpandView.updateList$default(filterExpandView3, S0, (HashMap) null, 2, (Object) null);
            } else {
                FilterExpandView filterExpandView4 = this.f54089l;
                if (filterExpandView4 == null) {
                    Intrinsics.z("filterView");
                    filterExpandView4 = null;
                }
                FilterExpandView.updateList$default(filterExpandView4, S0, (HashMap) null, 2, (Object) null);
            }
            FilterExpandView filterExpandView5 = this.f54089l;
            if (filterExpandView5 == null) {
                Intrinsics.z("filterView");
            } else {
                filterExpandView2 = filterExpandView5;
            }
            filterExpandView2.setMovieModel(this.f54085h);
            this.f54095r = false;
        }
    }

    private final void F1(MovieBean movieBean, boolean z10) {
        int i11;
        boolean z11;
        com.transsion.home.adapter.a aVar;
        r6.f h02;
        List<Object> list;
        r6.f h03;
        o oVar;
        LinearLayout b11;
        r6.f h04;
        SwipeRefreshLayout swipeRefreshLayout;
        o oVar2;
        SwipeRefreshLayout swipeRefreshLayout2;
        Integer perPage;
        if (movieBean != null) {
            Pager pager = movieBean.getPager();
            if (pager == null || (perPage = pager.getPerPage()) == null) {
                i11 = 10;
            } else {
                i11 = perPage.intValue();
            }
            this.f54094q = i11;
            if (z10) {
                o oVar3 = (o) getMViewBinding();
                if (!(oVar3 == null || (swipeRefreshLayout = oVar3.f61502d) == null || !swipeRefreshLayout.isRefreshing() || (oVar2 = (o) getMViewBinding()) == null || (swipeRefreshLayout2 = oVar2.f61502d) == null)) {
                    swipeRefreshLayout2.setRefreshing(false);
                }
                com.transsion.home.adapter.a aVar2 = this.f54084g;
                if (aVar2 != null) {
                    aVar2.n1(movieBean.getItems());
                }
                List<MovieItem> items = movieBean.getItems();
                if (items == null || !items.isEmpty()) {
                    c1();
                } else {
                    C1(getString(R$string.no_filter_result));
                }
            } else {
                com.transsion.home.adapter.a aVar3 = this.f54084g;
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
                    com.transsion.home.adapter.a aVar4 = this.f54084g;
                    if (aVar4 != null && (h04 = aVar4.h0()) != null) {
                        r6.f.u(h04, false, 1, (Object) null);
                        return;
                    }
                    return;
                }
                com.transsion.home.adapter.a aVar5 = this.f54084g;
                if (aVar5 != null) {
                    aVar5.q(arrayList);
                }
                com.transsion.home.adapter.a aVar6 = this.f54084g;
                if (!(aVar6 == null || (h03 = aVar6.h0()) == null || !h03.r() || (oVar = (o) getMViewBinding()) == null || (b11 = oVar.getRoot()) == null)) {
                    b11.postDelayed(new e(this), 300);
                }
            }
            Pager pager2 = movieBean.getPager();
            if (pager2 != null) {
                z11 = Intrinsics.c(pager2.getHasMore(), Boolean.FALSE);
            } else {
                z11 = false;
            }
            if (z11 && (aVar = this.f54084g) != null && (h02 = aVar.h0()) != null) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(FilterFragment filterFragment) {
        r6.f h02;
        com.transsion.home.adapter.a aVar = filterFragment.f54084g;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.s();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.StringBuilder} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H1() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.HashMap r1 = r6.f54096s
            java.lang.String r2 = r6.f54093p
            java.lang.Object r1 = r1.get(r2)
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r2 = " • "
            if (r1 == 0) goto L_0x0044
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x001b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0044
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getValue()
            int r5 = com.tn.lib.widget.R$string.all
            java.lang.String r5 = r6.getString(r5)
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 != 0) goto L_0x001b
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            r0.append(r2)
            goto L_0x001b
        L_0x0044:
            r1 = 0
            r3 = 0
            r4 = 2
            boolean r1 = kotlin.text.StringsKt.c0(r0, r2, r3, r4, r1)
            if (r1 == 0) goto L_0x0056
            int r1 = r0.length()
            int r1 = r1 - r4
            java.lang.String r0 = r0.substring(r3, r1)
        L_0x0056:
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0065
            int r0 = com.tn.lib.widget.R$string.all
            java.lang.String r0 = r6.getString(r0)
        L_0x0065:
            g4.a r1 = r6.getMViewBinding()
            gl.o r1 = (gl.o) r1
            if (r1 == 0) goto L_0x007d
            gl.f0 r1 = r1.f61500b
            if (r1 == 0) goto L_0x007d
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f61394b
            if (r1 == 0) goto L_0x007d
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
            jg.c.k(r1)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.FilterFragment.H1():void");
    }

    private final void I1(HashMap hashMap) {
        this.f54095r = false;
        FilterExpandView filterExpandView = this.f54089l;
        FilterExpandView filterExpandView2 = null;
        if (filterExpandView == null) {
            Intrinsics.z("filterView");
            filterExpandView = null;
        }
        if (filterExpandView.getMovieModel() == null) {
            FilterExpandView filterExpandView3 = this.f54089l;
            if (filterExpandView3 == null) {
                Intrinsics.z("filterView");
                filterExpandView3 = null;
            }
            filterExpandView3.setMovieModel(this.f54085h);
        }
        List S0 = S0(this.f54093p);
        if (S0 != null) {
            FilterExpandView filterExpandView4 = this.f54089l;
            if (filterExpandView4 == null) {
                Intrinsics.z("filterView");
            } else {
                filterExpandView2 = filterExpandView4;
            }
            filterExpandView2.updateList(S0, hashMap);
        }
    }

    private final void P0(int i11) {
        int i12;
        String str;
        RecyclerView.m mVar;
        View view;
        RecyclerView recyclerView;
        List<Channel> typeList;
        Channel channel;
        List<Channel> typeList2;
        FilterItems filterItems = this.f54092o;
        if (filterItems == null || (typeList2 = filterItems.getTypeList()) == null) {
            i12 = -1;
        } else {
            i12 = typeList2.size();
        }
        if (i11 >= 0 && i11 < i12) {
            FilterItems filterItems2 = this.f54092o;
            if (filterItems2 == null || (typeList = filterItems2.getTypeList()) == null || (channel = typeList.get(i11)) == null) {
                str = null;
            } else {
                str = channel.getChannelId();
            }
            this.f54093p = str;
            o oVar = (o) getMViewBinding();
            if (oVar == null || (recyclerView = oVar.f61501c) == null) {
                mVar = null;
            } else {
                mVar = recyclerView.getLayoutManager();
            }
            if (mVar instanceof OffsetGridLayoutManager) {
                OffsetGridLayoutManager offsetGridLayoutManager = (OffsetGridLayoutManager) mVar;
                if (offsetGridLayoutManager.U() == Y0()) {
                    a.C0299a.f(lg.a.f27369a, "MovieFragment", "span count is same " + offsetGridLayoutManager.U(), false, 4, (Object) null);
                    return;
                }
            }
            i1();
            View view2 = this.f54086i;
            if (view2 == null) {
                Intrinsics.z("header");
                view2 = null;
            }
            ViewParent parent = view2.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                View view3 = this.f54086i;
                if (view3 == null) {
                    Intrinsics.z("header");
                    view3 = null;
                }
                viewGroup.removeView(view3);
            }
            com.transsion.home.adapter.a aVar = this.f54084g;
            if (aVar != null) {
                View view4 = this.f54086i;
                if (view4 == null) {
                    Intrinsics.z("header");
                    view = null;
                } else {
                    view = view4;
                }
                BaseQuickAdapter.y(aVar, view, 0, 0, 6, (Object) null);
            }
            showLoadingView();
        }
    }

    private final void Q0(String str) {
        HashMap hashMap = (HashMap) this.f54096s.get(str);
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* access modifiers changed from: private */
    public final void R0(String str, HashMap hashMap, boolean z10) {
        MovieViewModel movieViewModel = this.f54085h;
        if (movieViewModel != null) {
            int i11 = this.f54090m;
            this.f54090m = i11 + 1;
            movieViewModel.k(i11, this.f54094q, str, hashMap, z10);
        }
        this.f54099v = hashMap;
    }

    private final List S0(String str) {
        List<Channel> typeList;
        FilterItems filterItems = this.f54092o;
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

    private final List T0() {
        List<Channel> typeList;
        ArrayList arrayList = new ArrayList();
        FilterItems filterItems = this.f54092o;
        if (!(filterItems == null || (typeList = filterItems.getTypeList()) == null)) {
            for (Channel channel : typeList) {
                arrayList.add(new tl.a(String.valueOf(channel.getChannelId()), String.valueOf(channel.getChannelName()), String.valueOf(channel.getSubjectType()), Intrinsics.c(channel.getChannelId(), this.f54093p), (String) null, 16, (DefaultConstructorMarker) null));
            }
        }
        return arrayList;
    }

    private final Map U0(tl.a aVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", str);
        hashMap.put(CampaignEx.JSON_KEY_TITLE, aVar.a());
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, aVar.b());
        hashMap.put("tabId", String.valueOf(e0()));
        return hashMap;
    }

    private final LayoutStyle V0(String str) {
        List<Channel> typeList;
        FilterItems filterItems = this.f54092o;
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

    private final int W0() {
        return R$layout.home_empty_view_loading;
    }

    private final String X0() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HomeFragment) {
            return ((HomeFragment) parentFragment).J0();
        }
        return "";
    }

    private final int Y0() {
        LayoutStyle V0 = V0(this.f54093p);
        int i11 = 1;
        if (V0 != null) {
            int colNum = V0.getColNum();
            FragmentActivity activity = getActivity();
            if (activity == null || !com.transsion.baseui.util.b.a(activity)) {
                i11 = 0;
            }
            return colNum + i11;
        } else if (Intrinsics.c(this.f54093p, "5") || Intrinsics.c(this.f54093p, PrepareException.ERROR_NO_URL) || Intrinsics.c(this.f54093p, "1003") || Intrinsics.c(this.f54093p, "1004")) {
            return 2;
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || !com.transsion.baseui.util.b.a(activity2)) {
                return 3;
            }
            return 4;
        }
    }

    private final void b1() {
        View view = this.f54101x;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void c1() {
        View view = this.f54102y;
        if (view != null) {
            jg.c.g(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.home.view.filter.expand.TabExpandView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.transsion.home.view.filter.expand.FilterExpandView} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void d1() {
        /*
            r6 = this;
            com.transsion.home.bean.FilterItems r0 = r6.f54092o
            r1 = 0
            if (r0 == 0) goto L_0x000a
            java.util.List r0 = r0.getTypeList()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            java.util.HashMap r0 = r6.e1(r0)
            com.transsion.home.bean.FilterItems r2 = r6.f54092o
            if (r2 == 0) goto L_0x001e
            java.util.List r2 = r2.getTypeList()
            if (r2 == 0) goto L_0x001e
            int r2 = r2.size()
            goto L_0x001f
        L_0x001e:
            r2 = 0
        L_0x001f:
            if (r2 > 0) goto L_0x0022
            return
        L_0x0022:
            r3 = 1
            java.lang.String r4 = "channelView"
            if (r2 != r3) goto L_0x0033
            com.transsion.home.view.filter.expand.TabExpandView r2 = r6.f54088k
            if (r2 != 0) goto L_0x002f
            kotlin.jvm.internal.Intrinsics.z(r4)
            r2 = r1
        L_0x002f:
            jg.c.g(r2)
            goto L_0x0050
        L_0x0033:
            com.transsion.home.view.filter.expand.TabExpandView r2 = r6.f54088k
            if (r2 != 0) goto L_0x003b
            kotlin.jvm.internal.Intrinsics.z(r4)
            r2 = r1
        L_0x003b:
            jg.c.k(r2)
            java.util.List r2 = r6.T0()
            com.transsion.home.view.filter.expand.TabExpandView r5 = r6.f54088k
            if (r5 != 0) goto L_0x004a
            kotlin.jvm.internal.Intrinsics.z(r4)
            r5 = r1
        L_0x004a:
            r5.updateData(r2)
            r6.x1(r2)
        L_0x0050:
            java.lang.String r2 = r6.f54093p
            r6.v1(r2, r0)
            java.util.HashMap r2 = r6.f54096s
            java.lang.String r5 = r6.f54093p
            java.lang.Object r2 = r2.get(r5)
            java.util.HashMap r2 = (java.util.HashMap) r2
            r6.I1(r2)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x0087
            com.transsion.home.view.filter.expand.TabExpandView r2 = r6.f54088k
            if (r2 != 0) goto L_0x0070
            kotlin.jvm.internal.Intrinsics.z(r4)
            r2 = r1
        L_0x0070:
            r2.collapse()
            com.transsion.home.view.filter.expand.FilterExpandView r2 = r6.f54089l
            if (r2 != 0) goto L_0x007d
            java.lang.String r2 = "filterView"
            kotlin.jvm.internal.Intrinsics.z(r2)
            goto L_0x007e
        L_0x007d:
            r1 = r2
        L_0x007e:
            int r0 = r0.size()
            int r0 = r0 - r3
            r1.expandFilter(r0)
            goto L_0x0093
        L_0x0087:
            com.transsion.home.view.filter.expand.TabExpandView r0 = r6.f54088k
            if (r0 != 0) goto L_0x008f
            kotlin.jvm.internal.Intrinsics.z(r4)
            goto L_0x0090
        L_0x008f:
            r1 = r0
        L_0x0090:
            r1.expand()
        L_0x0093:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.FilterFragment.d1():void");
    }

    private final HashMap e1(List list) {
        Object obj;
        if (list == null) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        String str = this.f54091n;
        if (!(str == null || str.length() == 0)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f54091n);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject.getString(next);
                    if (Intrinsics.c(next, TmcStartParams.KEY_CHANNEL_ID)) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (Intrinsics.c(((Channel) obj).getChannelId(), string)) {
                                break;
                            }
                        }
                        if (((Channel) obj) == null) {
                            return new HashMap();
                        }
                        this.f54093p = string;
                    } else {
                        hashMap.put(next, string);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return hashMap;
    }

    private final void f1() {
        RecyclerView recyclerView;
        if (this.f54098u == null) {
            hl.b bVar = new hl.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            o oVar = (o) getMViewBinding();
            if (!(oVar == null || (recyclerView = oVar.f61501c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f54098u = bVar;
        }
    }

    private final void g1() {
        FilterExpandView filterExpandView = this.f54089l;
        if (filterExpandView == null) {
            Intrinsics.z("filterView");
            filterExpandView = null;
        }
        filterExpandView.setReportEvent(new FilterFragment$initFilter$1(this));
    }

    private final void h1() {
        List<Channel> typeList;
        this.f54096s.clear();
        FilterItems filterItems = this.f54092o;
        if (filterItems != null && (typeList = filterItems.getTypeList()) != null) {
            for (Channel channelId : typeList) {
                this.f54096s.put(channelId.getChannelId(), new HashMap());
            }
        }
    }

    private final void i1() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        o oVar;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        int Y0 = Y0();
        OffsetGridLayoutManager offsetGridLayoutManager = new OffsetGridLayoutManager(getContext(), Y0, 1, false);
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (recyclerView4 = oVar2.f61501c) == null)) {
            recyclerView4.setLayoutManager(offsetGridLayoutManager);
        }
        com.transsion.home.adapter.a aVar = new com.transsion.home.adapter.a(new ArrayList(), this.f54098u, V0(this.f54093p), Y0);
        aVar.h0().z(true);
        aVar.h0().y(true);
        aVar.h0().D(new k(this));
        aVar.R0(new c());
        aVar.w1(new l(this, aVar));
        this.f54084g = aVar;
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (recyclerView2 = oVar3.f61501c) == null || recyclerView2.getItemDecorationCount() >= 1 || (oVar = (o) getMViewBinding()) == null || (recyclerView3 = oVar.f61501c) == null)) {
            recyclerView3.addItemDecoration(new ig.b(a0.a(4.0f), a0.a(4.0f), a0.a(16.0f), a0.a(16.0f)));
        }
        o oVar4 = (o) getMViewBinding();
        if (oVar4 != null && (recyclerView = oVar4.f61501c) != null) {
            recyclerView.setAdapter(this.f54084g);
        }
    }

    private final void initViewModel() {
        MovieViewModel movieViewModel = this.f54085h;
        if (movieViewModel != null) {
            movieViewModel.i().j(this, new f(new h(this)));
            movieViewModel.l().j(this, new f(new i(this)));
            movieViewModel.n().j(this, new f(new j(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final void j1(FilterFragment filterFragment, com.transsion.home.adapter.a aVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        int i12;
        FilterFragment filterFragment2 = filterFragment;
        BaseQuickAdapter baseQuickAdapter2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter2, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter2.getItem(i11);
        if (item instanceof MovieItem) {
            String Z0 = filterFragment2.Z0(filterFragment2.f54093p, filterFragment2.f54092o);
            MovieItem movieItem = (MovieItem) item;
            String subjectId = movieItem.getSubjectId();
            if (subjectId != null) {
                Integer subjectType = movieItem.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context context = aVar.getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    DownloadManagerApi.e0(a11, (FragmentActivity) context, filterFragment2.Z0(filterFragment2.f54093p, filterFragment2.f54092o), "", movieItem.getOps(), "download_subject", false, new Subject(subjectId, movieItem.getSubjectType(), movieItem.getTitle(), (String) null, (Cover) null, (String) null, movieItem.getDescription(), (String) null, (Integer) null, movieItem.getGenre(), (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, movieItem.getOps(), (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (com.transsion.moviedetailapi.bean.LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -524872, 134217727, (DefaultConstructorMarker) null), (String) null, (Boolean) null, 384, (Object) null);
                    str = "ops";
                } else {
                    String str2 = "ops";
                    Navigator c11 = TheRouter.c("/movie/detail");
                    Integer subjectType2 = movieItem.getSubjectType();
                    if (subjectType2 != null) {
                        i12 = subjectType2.intValue();
                    } else {
                        i12 = SubjectType.MOVIE.getValue();
                    }
                    str = str2;
                    Navigator.x(c11.F("subject_type", i12).K("id", subjectId).K(str, movieItem.getOps()), aVar.getContext(), (bg.c) null, 2, (Object) null);
                }
            } else {
                str = "ops";
            }
            HashMap hashMap = new HashMap();
            String subjectId2 = movieItem.getSubjectId();
            String str3 = "";
            if (subjectId2 == null) {
                subjectId2 = str3;
            }
            hashMap.put("subject_id", subjectId2);
            hashMap.put("sequence", String.valueOf(i11));
            String ops = movieItem.getOps();
            if (ops != null) {
                str3 = ops;
            }
            hashMap.put(str, str3);
            com.transsion.baselib.helper.a.f52514a.f(Z0, hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(FilterFragment filterFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            filterFragment.loadMore();
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
        o oVar = (o) filterFragment.getMViewBinding();
        if (oVar != null && (recyclerView = oVar.f61501c) != null) {
            recyclerView.postDelayed(new n(filterFragment), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void l1(FilterFragment filterFragment) {
        r6.f h02;
        com.transsion.home.adapter.a aVar = filterFragment.f54084g;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        startLoading();
        MovieViewModel movieViewModel = this.f54085h;
        if (movieViewModel != null) {
            movieViewModel.h(Integer.valueOf(e0()), "v2");
        }
    }

    private final void loadMore() {
        String str = this.f54093p;
        R0(str, (HashMap) this.f54096s.get(str), false);
    }

    private final void m1(View view) {
        f0 f0Var;
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (swipeRefreshLayout2 = oVar.f61502d) == null)) {
            swipeRefreshLayout2.setEnabled(false);
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (swipeRefreshLayout = oVar2.f61502d) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new f(this));
        }
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (recyclerView = oVar3.f61501c) == null)) {
            recyclerView.addOnScrollListener(new d(this, view));
        }
        o oVar4 = (o) getMViewBinding();
        if (oVar4 != null && (f0Var = oVar4.f61500b) != null && (constraintLayout = f0Var.f61395c) != null) {
            constraintLayout.setOnClickListener(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void n1(FilterFragment filterFragment) {
        filterFragment.c0();
    }

    /* access modifiers changed from: private */
    public static final void o1(FilterFragment filterFragment, View view) {
        RecyclerView recyclerView;
        o oVar = (o) filterFragment.getMViewBinding();
        if (oVar != null && (recyclerView = oVar.f61501c) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit p1(FilterFragment filterFragment, tl.a aVar) {
        RecyclerView recyclerView;
        List<Channel> typeList;
        Intrinsics.h(aVar, "data");
        a.C0299a.f(lg.a.f27369a, "MovieFragment", "selected tab " + aVar.c(), false, 4, (Object) null);
        FilterItems filterItems = filterFragment.f54092o;
        if (!(filterItems == null || (typeList = filterItems.getTypeList()) == null)) {
            int i11 = 0;
            for (Object next : typeList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                if (Intrinsics.c(((Channel) next).getChannelId(), aVar.c())) {
                    filterFragment.P0(i11);
                }
                i11 = i12;
            }
        }
        filterFragment.y1(aVar);
        hl.b bVar = filterFragment.f54098u;
        if (bVar != null) {
            bVar.e();
        }
        FilterExpandView filterExpandView = null;
        w1(filterFragment, filterFragment.f54093p, (HashMap) null, 2, (Object) null);
        filterFragment.I1((HashMap) filterFragment.f54096s.get(filterFragment.f54093p));
        o oVar = (o) filterFragment.getMViewBinding();
        if (!(oVar == null || (recyclerView = oVar.f61501c) == null)) {
            recyclerView.scrollToPosition(0);
        }
        TabExpandView tabExpandView = filterFragment.f54088k;
        if (tabExpandView == null) {
            Intrinsics.z("channelView");
            tabExpandView = null;
        }
        tabExpandView.collapse();
        FilterExpandView filterExpandView2 = filterFragment.f54089l;
        if (filterExpandView2 == null) {
            Intrinsics.z("filterView");
        } else {
            filterExpandView = filterExpandView2;
        }
        filterExpandView.expandFilter(0);
        if (filterFragment.Y0() > 2) {
            BiddingListManager i02 = filterFragment.i0();
            if (i02 != null) {
                i02.C(false);
            }
        } else {
            BiddingListManager i03 = filterFragment.i0();
            if (i03 != null) {
                i03.C(true);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q1(FilterFragment filterFragment, BaseDto baseDto) {
        SwipeRefreshLayout swipeRefreshLayout;
        if (baseDto == null) {
            return Unit.f74408a;
        }
        if (!Intrinsics.c(baseDto.getCode(), "0")) {
            o oVar = (o) filterFragment.getMViewBinding();
            if (!(oVar == null || (swipeRefreshLayout = oVar.f61502d) == null)) {
                swipeRefreshLayout.postDelayed(new b(filterFragment), 200);
            }
            return Unit.f74408a;
        }
        filterFragment.f54092o = (FilterItems) baseDto.getData();
        filterFragment.P0(0);
        filterFragment.h1();
        filterFragment.d1();
        com.transsion.home.adapter.a aVar = filterFragment.f54084g;
        if (aVar != null) {
            aVar.F1(filterFragment.V0(filterFragment.f54093p));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void r1(FilterFragment filterFragment) {
        filterFragment.hideLoading();
        filterFragment.z1();
    }

    /* access modifiers changed from: private */
    public static final Unit s1(FilterFragment filterFragment, RefreshBaseDto refreshBaseDto) {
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
        o oVar = (o) filterFragment.getMViewBinding();
        if (!(oVar == null || (swipeRefreshLayout3 = oVar.f61502d) == null)) {
            swipeRefreshLayout3.setEnabled(true);
        }
        if (!Intrinsics.c(refreshBaseDto.getCode(), "0")) {
            if (refreshBaseDto.isRefresh()) {
                o oVar2 = (o) filterFragment.getMViewBinding();
                if (!(oVar2 == null || (swipeRefreshLayout = oVar2.f61502d) == null || !swipeRefreshLayout.isRefreshing())) {
                    o oVar3 = (o) filterFragment.getMViewBinding();
                    if (!(oVar3 == null || (swipeRefreshLayout2 = oVar3.f61502d) == null)) {
                        swipeRefreshLayout2.setRefreshing(false);
                    }
                    filterFragment.n0();
                }
            } else {
                com.transsion.home.adapter.a aVar2 = filterFragment.f54084g;
                if (!(aVar2 == null || (h02 = aVar2.h0()) == null || !h02.r() || (aVar = filterFragment.f54084g) == null || (h03 = aVar.h0()) == null)) {
                    h03.v();
                }
            }
            com.transsion.home.adapter.a aVar3 = filterFragment.f54084g;
            if (aVar3 == null || (data = aVar3.getData()) == null || data.size() != 0) {
                if (!m.f34545a.e()) {
                    uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
                } else {
                    uh.b.f35468a.d(com.transsnet.downloader.R$string.str_ad_video_error_tips);
                }
                return Unit.f74408a;
            }
            if (!m.f34545a.e()) {
                filterFragment.z1();
            } else {
                filterFragment.C1(filterFragment.getString(R$string.home_no_network_content));
            }
            return Unit.f74408a;
        }
        hj.b logViewConfig = filterFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        MovieBean movieBean = (MovieBean) refreshBaseDto.getData();
        if (movieBean != null) {
            filterFragment.F1(movieBean, refreshBaseDto.isRefresh());
            filterFragment.E1();
            View view = filterFragment.f54100w;
            if (view != null) {
                jg.c.g(view);
            }
        }
        filterFragment.hideLoading();
        return Unit.f74408a;
    }

    private final void showLoadingView() {
        e0 e0Var = this.f54087j;
        if (e0Var == null) {
            Intrinsics.z("headerBinding");
            e0Var = null;
        }
        ViewStub viewStub = e0Var.f61387e;
        Intrinsics.g(viewStub, "loadingStub");
        viewStub.setLayoutResource(W0());
        if (this.f54101x == null) {
            this.f54101x = viewStub.inflate();
        }
        View view = this.f54101x;
        if (view != null) {
            jg.c.k(view);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t1(FilterFragment filterFragment, tl.a aVar) {
        if (aVar != null) {
            filterFragment.u1(aVar.b(), aVar.c());
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, filterFragment.Z0(filterFragment.f54093p, filterFragment.f54092o), aVar.a(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            hl.b bVar = filterFragment.f54098u;
            if (bVar != null) {
                bVar.e();
            }
        }
        return Unit.f74408a;
    }

    private final void u1(String str, String str2) {
        this.f54090m = 1;
        HashMap hashMap = (HashMap) this.f54096s.get(this.f54093p);
        if (hashMap != null) {
            hashMap.put(str, str2);
        }
        R0(this.f54093p, hashMap, true);
    }

    private final void v1(String str, HashMap hashMap) {
        List<Channel> typeList;
        String str2;
        this.f54090m = 1;
        FilterItems filterItems = this.f54092o;
        if (filterItems != null && (typeList = filterItems.getTypeList()) != null) {
            for (Channel channel : typeList) {
                if (Intrinsics.c(channel.getChannelId(), str)) {
                    if (hashMap == null || hashMap.isEmpty()) {
                        hashMap = (HashMap) this.f54096s.get(str);
                        List<Item> items = channel.getItems();
                        if (items != null) {
                            for (Item item : items) {
                                if (hashMap != null) {
                                    str2 = (String) hashMap.get(item.getFilterType());
                                } else {
                                    str2 = null;
                                }
                                if (str2 == null && hashMap != null) {
                                    hashMap.put(item.getFilterType(), item.getFilterValsV2().get(0).getName());
                                }
                            }
                        }
                    } else {
                        this.f54096s.put(str, hashMap);
                    }
                    R0(str, hashMap, true);
                    return;
                }
            }
        }
    }

    static /* synthetic */ void w1(FilterFragment filterFragment, String str, HashMap hashMap, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hashMap = null;
        }
        filterFragment.v1(str, hashMap);
    }

    private final void x1(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.transsion.baselib.helper.a.f52514a.a("home_filter_page", U0((tl.a) it.next(), "browse_filter"));
        }
    }

    /* access modifiers changed from: private */
    public final void y1(tl.a aVar) {
        com.transsion.baselib.helper.a.f52514a.i("home_filter_page", U0(aVar, "click_filter"));
    }

    private final void z1() {
        if (this.f54100w == null) {
            e0 e0Var = this.f54087j;
            if (e0Var == null) {
                Intrinsics.z("headerBinding");
                e0Var = null;
            }
            this.f54100w = e0Var.f61388f.inflate();
        }
        View view = this.f54100w;
        if (view != null) {
            jg.c.k(view);
            NoNetworkBigView noNetworkBigView = (NoNetworkBigView) view.findViewById(R$id.state_view);
            if (noNetworkBigView != null) {
                NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
                noNetworkBigView.retry(new c(noNetworkBigView, this));
                noNetworkBigView.goToSetting(new d(this));
            }
            r.a(X0());
        }
    }

    public final String Z0(String str, FilterItems filterItems) {
        List<Channel> typeList;
        String d02 = d0();
        if (d02 == null || d02.length() == 0) {
            if (!(filterItems == null || (typeList = filterItems.getTypeList()) == null)) {
                for (Channel channel : typeList) {
                    if (Intrinsics.c(str, channel.getChannelId())) {
                        String channelName = channel.getChannelName();
                        if (channelName == null) {
                            return X0();
                        }
                        return channelName;
                    }
                }
            }
            return X0();
        }
        String d03 = d0();
        if (d03 == null) {
            return "";
        }
        return d03;
    }

    /* renamed from: a1 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void c0() {
        super.c0();
        this.f54090m = 1;
        String str = this.f54093p;
        R0(str, (HashMap) this.f54096s.get(str), true);
        hl.b bVar = this.f54098u;
        if (bVar != null) {
            bVar.e();
        }
    }

    public RecyclerView f0() {
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            return oVar.f61501c;
        }
        return null;
    }

    public String g0() {
        int Y0 = Y0();
        if (Y0 == 2) {
            return "HomeFragmentListGrid2TemplateAd";
        }
        if (Y0 != 3) {
            return "HomeFragmentListLinearTemplateAd";
        }
        return "HomeFragmentListGrid3TemplateAd";
    }

    public void hideLoading() {
        b1();
    }

    public void initView(View view, Bundle bundle) {
        f0 f0Var;
        ConstraintLayout constraintLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        this.f54085h = (MovieViewModel) new v0((y0) this).a(MovieViewModel.class);
        TabExpandView tabExpandView = null;
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.header_filter, (ViewGroup) null);
        e0 a11 = e0.a(inflate);
        this.f54087j = a11;
        if (a11 == null) {
            Intrinsics.z("headerBinding");
            a11 = null;
        }
        this.f54088k = a11.f61384b;
        e0 e0Var = this.f54087j;
        if (e0Var == null) {
            Intrinsics.z("headerBinding");
            e0Var = null;
        }
        this.f54089l = e0Var.f61385c;
        g1();
        f1();
        i1();
        Intrinsics.e(inflate);
        m1(inflate);
        com.transsion.home.adapter.a aVar = this.f54084g;
        if (aVar != null) {
            BaseQuickAdapter.y(aVar, inflate, 0, 0, 6, (Object) null);
        }
        initViewModel();
        setNetListener(new e(this));
        TabExpandView tabExpandView2 = this.f54088k;
        if (tabExpandView2 == null) {
            Intrinsics.z("channelView");
        } else {
            tabExpandView = tabExpandView2;
        }
        tabExpandView.setOnItemClickListener(new a(this));
        this.f54086i = inflate;
        int color = androidx.core.content.b.getColor(requireContext(), R$color.module_01);
        o oVar = (o) getMViewBinding();
        if (oVar != null && (f0Var = oVar.f61500b) != null && (constraintLayout = f0Var.f61395c) != null) {
            constraintLayout.setBackgroundColor(color);
        }
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "wrapperNativeManager");
        if (biddingNativeManager2 != null) {
            MovieItem movieItem = new MovieItem((String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Cover) null, (String) null, (Integer) null, (List) null, (String) null, (Boolean) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Map) null, (BiddingNativeManager) null, (PlayUrl) null, (VipInfo) null, 134217727, (DefaultConstructorMarker) null);
            movieItem.setNonAdDelegate(biddingNativeManager2);
            com.transsion.home.adapter.a aVar = this.f54084g;
            if (aVar == null || (data = aVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 < 0 || i13 > i12) {
                com.transsion.home.adapter.a aVar2 = this.f54084g;
                if (aVar2 != null) {
                    aVar2.p(movieItem);
                    return;
                }
                return;
            }
            com.transsion.home.adapter.a aVar3 = this.f54084g;
            if (aVar3 != null) {
                aVar3.n(i13, movieItem);
            }
        }
    }

    public void lazyLoadData() {
        loadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(X0(), false, 2, (DefaultConstructorMarker) null);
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
        this.f54091n = str;
    }

    public void onDestroyView() {
        b0 m11;
        b0 j11;
        this.f54090m = 1;
        MovieViewModel movieViewModel = this.f54085h;
        if (!(movieViewModel == null || (j11 = movieViewModel.j()) == null)) {
            j11.q((Object) null);
        }
        MovieViewModel movieViewModel2 = this.f54085h;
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
            logPause();
            this.f54097t = SystemClock.elapsedRealtime();
            return;
        }
        logResume();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baselib.helper.a.f52514a.k(Z0(this.f54093p, this.f54092o), i.f61672a.i(), String.valueOf(SystemClock.elapsedRealtime() - this.f54097t));
        hl.b bVar = this.f54098u;
        if (bVar != null) {
            bVar.e();
        }
        int e02 = e0();
        k.l((String) null, this, "tabId=" + e02, 1, (Object) null);
    }

    public void onResume() {
        com.transsion.home.adapter.a aVar;
        List<Object> data;
        super.onResume();
        this.f54097t = SystemClock.elapsedRealtime();
        View view = this.f54100w;
        if (view != null && jg.c.i(view) && m.f34545a.e() && (aVar = this.f54084g) != null && (data = aVar.getData()) != null && data.isEmpty()) {
            View view2 = this.f54100w;
            if (view2 != null) {
                jg.c.g(view2);
            }
            loadData();
        }
        int e02 = e0();
        boolean isVisible = isVisible();
        k.p((String) null, this, "tabId=" + e02 + " visible=" + isVisible, 1, (Object) null);
    }

    public void startLoading() {
        showLoadingView();
    }
}
