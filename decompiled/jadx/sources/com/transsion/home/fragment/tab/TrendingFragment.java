package com.transsion.home.fragment.tab;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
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
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.k;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.home.R$id;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.bean.TrendingRespItemType;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$string;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import gl.m0;
import gl.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0016\b\u0007\u0018\u0000 Î\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002Ï\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J!\u0010\u001f\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\b\u0012\u0004\u0012\u00020$0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0'2\u0006\u0010)\u001a\u00020\"H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020$0'H\u0002¢\u0006\u0004\b-\u0010.J!\u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010'2\u0006\u0010/\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u000203H\u0002¢\u0006\u0004\b7\u00105J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0005J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u0005J#\u0010@\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u000e2\b\b\u0002\u0010?\u001a\u000209H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020BH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u000eH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u000e2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010!H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u0010\u0005J\u000f\u0010N\u001a\u00020\u000eH\u0002¢\u0006\u0004\bN\u0010IJ\u000f\u0010O\u001a\u000209H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010\u0005J\u001d\u0010R\u001a\u0002092\f\u0010,\u001a\b\u0012\u0004\u0012\u00020$0!H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u000203H\u0002¢\u0006\u0004\bT\u00105J\u000f\u0010U\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010\u0005J\u000f\u0010V\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010W\u001a\u00020\u0006H\u0002¢\u0006\u0004\bW\u0010\u0005J\u000f\u0010X\u001a\u00020\u0006H\u0002¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010Y\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010\u0005J\u0019\u0010\\\u001a\u00020\u00062\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\u00022\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ!\u0010g\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00162\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u00062\u0006\u0010i\u001a\u00020ZH\u0016¢\u0006\u0004\bj\u0010]J!\u0010k\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00162\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\bk\u0010hJ\u0017\u0010m\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u000eH\u0016¢\u0006\u0004\bm\u0010\u0011J\u000f\u0010n\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u0010\u0005J\u000f\u0010o\u001a\u00020\u0006H\u0016¢\u0006\u0004\bo\u0010\u0005J\r\u0010p\u001a\u00020\u0006¢\u0006\u0004\bp\u0010\u0005J\u000f\u0010q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bq\u0010\u0005J\u000f\u0010r\u001a\u00020\u0006H\u0016¢\u0006\u0004\br\u0010\u0005J\u000f\u0010s\u001a\u00020\u0006H\u0016¢\u0006\u0004\bs\u0010\u0005J\u000f\u0010u\u001a\u00020tH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u0006H\u0016¢\u0006\u0004\bw\u0010\u0005J\u000f\u0010x\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010\u0005J\u000f\u0010y\u001a\u000203H\u0016¢\u0006\u0004\by\u00105J\u0011\u0010{\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b{\u0010|J\"\u0010\u0001\u001a\u00020\u00062\u0006\u0010}\u001a\u0002092\u0006\u0010\u001a\u00020~H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0001\u0010\u0005J\u000f\u0010\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0001\u0010\u0005R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0018\u0010¡\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010 \u0001R\u0019\u0010£\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0001R#\u0010¯\u0001\u001a\u0005\u0018\u00010ª\u00018BX\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b­\u0001\u0010®\u0001R!\u0010´\u0001\u001a\u00030°\u00018BX\u0002¢\u0006\u0010\n\u0006\b±\u0001\u0010¬\u0001\u001a\u0006\b²\u0001\u0010³\u0001R(\u0010¸\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0006\u0018\u00010µ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R)\u0010½\u0001\u001a\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002030º\u0001\u0018\u00010¹\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R1\u0010¿\u0001\u001a\u001c\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060µ\u0001\u0012\u0004\u0012\u00020\u00060µ\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010·\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0019\u0010Ä\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010\u0001R\u0019\u0010Æ\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010\u0001R\u0019\u0010É\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010È\u0001R\u0018\u0010Í\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010 \u0001¨\u0006Ð\u0001"}, d2 = {"Lcom/transsion/home/fragment/tab/TrendingFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/z;", "Lzm/e;", "<init>", "()V", "", "M1", "initViewModel", "i1", "Lcom/transsion/memberapi/MemberRemindData;", "remindData", "W1", "(Lcom/transsion/memberapi/MemberRemindData;)V", "", "showProgress", "Y1", "(Z)V", "p2", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "t1", "hideProgress", "b2", "Lcom/transsion/home/bean/TrendingRespData;", "baseBean", "isRefresh", "r2", "(Lcom/transsion/home/bean/TrendingRespData;Z)V", "", "Lcom/transsion/home/bean/TrendingRespItem;", "feedsList", "Lcom/transsion/home/bean/OperateItem;", "k2", "(Ljava/util/List;)Ljava/util/List;", "", "newList", "item", "f1", "(Ljava/util/List;Lcom/transsion/home/bean/TrendingRespItem;)V", "opreateItems", "F1", "(Ljava/util/List;)V", "it", "Lcom/transsion/home/bean/BannerData;", "G1", "(Lcom/transsion/home/bean/OperateItem;)Ljava/util/List;", "", "C1", "()Ljava/lang/String;", "initExposureHelper", "getPageName", "n1", "", "position", "l2", "(I)V", "g1", "hasTopBanner", "retryCount", "p1", "(ZI)V", "", "alpha", "o2", "(F)V", "y1", "()F", "I1", "()Z", "items", "J1", "(Ljava/util/List;)Z", "X1", "H1", "B1", "()I", "j2", "A1", "(Ljava/util/List;)I", "w1", "initAd", "c2", "a2", "g2", "h1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "E1", "(Landroid/view/LayoutInflater;)Lgl/z;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onViewCreated", "hidden", "onHiddenChanged", "logResume", "p0", "h2", "lazyLoadData", "onDestroyView", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onResume", "onPause", "g0", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "c0", "m2", "Lhl/b;", "g", "Lhl/b;", "exposureHelper", "h", "Ljava/lang/String;", "nextPage", "i", "I", "mPerPage", "Lcom/transsion/home/viewmodel/TrendingViewModel;", "j", "Lcom/transsion/home/viewmodel/TrendingViewModel;", "mPostListModel", "Lcom/transsion/home/adapter/trending/b;", "k", "Lcom/transsion/home/adapter/trending/b;", "mAdapter", "Lhl/c;", "l", "Lhl/c;", "D1", "()Lhl/c;", "setPostListReport", "(Lhl/c;)V", "postListReport", "Landroid/os/Handler;", "m", "Landroid/os/Handler;", "mHandler", "n", "mHeaderBgHeight", "Lcom/transsion/home/bean/MainOperateData;", "o", "Lcom/transsion/home/bean/MainOperateData;", "operatingResp", "p", "mPageName", "Lcom/transsion/fissionapi/IFissionProvider;", "q", "Lkotlin/Lazy;", "x1", "()Lcom/transsion/fissionapi/IFissionProvider;", "fissionProvider", "Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "r", "z1", "()Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "homePreferencesViewModel", "Lkotlin/Function1;", "s", "Lkotlin/jvm/functions/Function1;", "mPermissionCallback", "Landroidx/activity/result/b;", "", "t", "Landroidx/activity/result/b;", "mLauncher", "u", "mOnAppointmentClick", "v", "Landroid/view/View;", "mNoNetworkView", "w", "mProgressViewStartOffset", "x", "mProgressViewEndOffset", "y", "Z", "hasAd", "z", "isAdLoadDisabled", "A", "adHandler", "B", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TrendingFragment extends BaseHomeSubFragment<z> implements zm.e {
    public static final a B = new a((DefaultConstructorMarker) null);
    public static final int C = 8;
    private final Handler A = new Handler(Looper.getMainLooper());

    /* renamed from: g  reason: collision with root package name */
    private hl.b f1774g;

    /* renamed from: h  reason: collision with root package name */
    private String f1775h = "1";

    /* renamed from: i  reason: collision with root package name */
    private int f1776i = 12;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public TrendingViewModel f1777j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public com.transsion.home.adapter.trending.b f1778k;

    /* renamed from: l  reason: collision with root package name */
    private hl.c f1779l;

    /* renamed from: m  reason: collision with root package name */
    private final Handler f1780m = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f1781n;

    /* renamed from: o  reason: collision with root package name */
    private volatile MainOperateData f1782o;

    /* renamed from: p  reason: collision with root package name */
    private String f1783p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f1784q = LazyKt.b(new f1());

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f1785r = LazyKt.b(new o1(this));

    /* renamed from: s  reason: collision with root package name */
    private Function1 f1786s;

    /* renamed from: t  reason: collision with root package name */
    private androidx.activity.result.b f1787t;

    /* renamed from: u  reason: collision with root package name */
    private final Function1 f1788u = new p1(this);

    /* renamed from: v  reason: collision with root package name */
    private View f1789v;

    /* renamed from: w  reason: collision with root package name */
    private int f1790w;

    /* renamed from: x  reason: collision with root package name */
    private int f1791x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f1792y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f1793z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TrendingFragment a(int i11, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            lg.a.f27369a.c("TrendingFragment", "create trending fragment", true);
            TrendingFragment trendingFragment = new TrendingFragment();
            trendingFragment.setArguments(bundle);
            return trendingFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54458a;

        b(TrendingFragment trendingFragment) {
            this.f54458a = trendingFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (this.f54458a.I1()) {
                int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                TrendingFragment trendingFragment = this.f54458a;
                trendingFragment.o2(RangesKt.h((((float) computeVerticalScrollOffset) * 1.0f) / ((float) trendingFragment.f1781n), 1.0f));
                if (!this.f54458a.k0() && this.f54458a.y1() < 0.7f) {
                    this.f54458a.b0(true);
                } else if (this.f54458a.k0() && this.f54458a.y1() >= 0.7f) {
                    this.f54458a.b0(false);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54459a;

        c(TrendingFragment trendingFragment) {
            this.f54459a = trendingFragment;
        }

        public boolean onPreDraw() {
            RecyclerView recyclerView;
            ViewTreeObserver viewTreeObserver;
            z zVar = (z) this.f54459a.getMViewBinding();
            if (!(zVar == null || (recyclerView = zVar.f61572d) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            com.transsion.startup.pref.consume.c.f66723a.o(this.f54459a.getActivity());
            return true;
        }
    }

    /* compiled from: source */
    public static final class d implements CustomSwipeRefreshLayout.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54460a;

        d(TrendingFragment trendingFragment) {
            this.f54460a = trendingFragment;
        }

        /* access modifiers changed from: private */
        public static final void d(TrendingFragment trendingFragment) {
            trendingFragment.c0();
        }

        /* access modifiers changed from: private */
        public static final void e(TrendingFragment trendingFragment) {
            trendingFragment.c0();
        }

        /* JADX WARNING: type inference failed for: r1v4, types: [androidx.fragment.app.FragmentActivity] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(java.lang.String r7, float r8, float r9) {
            /*
                r6 = this;
                java.lang.String r0 = "action"
                kotlin.jvm.internal.Intrinsics.h(r7, r0)
                java.lang.String r0 = "DOWN"
                boolean r1 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
                r2 = 0
                r3 = 0
                if (r1 == 0) goto L_0x0028
                com.transsion.home.fragment.tab.TrendingFragment r1 = r6.f54460a
                androidx.fragment.app.FragmentActivity r4 = r1.getActivity()
                boolean r5 = r4 instanceof com.transsion.baseui.activity.BaseActivity
                if (r5 == 0) goto L_0x001c
                com.transsion.baseui.activity.BaseActivity r4 = (com.transsion.baseui.activity.BaseActivity) r4
                goto L_0x001d
            L_0x001c:
                r4 = r2
            L_0x001d:
                if (r4 == 0) goto L_0x0024
                boolean r4 = r4.hasAd()
                goto L_0x0025
            L_0x0024:
                r4 = r3
            L_0x0025:
                r1.f1792y = r4
            L_0x0028:
                com.transsion.home.fragment.tab.TrendingFragment r1 = r6.f54460a
                boolean r1 = r1.f1792y
                if (r1 != 0) goto L_0x006e
                boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
                if (r7 == 0) goto L_0x005a
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x005a
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x005a
                com.transsion.home.fragment.tab.TrendingFragment r8 = r6.f54460a
                int r8 = r8.f1781n
                com.transsion.home.fragment.tab.TrendingFragment r9 = r6.f54460a
                int r9 = r9.f1781n
                r0 = 1112014848(0x42480000, float:50.0)
                int r0 = com.blankj.utilcode.util.a0.a(r0)
                int r9 = r9 + r0
                r7.setProgressViewOffset(r3, r8, r9)
            L_0x005a:
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x006d
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x006d
                java.lang.String r8 = "IDLE"
                r7.setCurrentState(r8)
            L_0x006d:
                return
            L_0x006e:
                com.transsion.home.fragment.tab.TrendingFragment r1 = r6.f54460a
                androidx.fragment.app.FragmentActivity r1 = r1.getActivity()
                boolean r4 = r1 instanceof com.transsion.baseui.activity.BaseActivity
                if (r4 == 0) goto L_0x007b
                r2 = r1
                com.transsion.baseui.activity.BaseActivity r2 = (com.transsion.baseui.activity.BaseActivity) r2
            L_0x007b:
                if (r2 == 0) goto L_0x0080
                r2.onAction(r7, r8, r9)
            L_0x0080:
                int r8 = r7.hashCode()
                r9 = -1435393951(0xffffffffaa71a061, float:-2.1460743E-13)
                r1 = 300(0x12c, double:1.48E-321)
                r4 = 1
                if (r8 == r9) goto L_0x00f1
                r9 = 2715(0xa9b, float:3.805E-42)
                if (r8 == r9) goto L_0x00eb
                r9 = 2104482(0x201ca2, float:2.949007E-39)
                if (r8 == r9) goto L_0x00d0
                r9 = 1803427515(0x6b7e1ebb, float:3.0721228E26)
                if (r8 == r9) goto L_0x009c
                goto L_0x0123
            L_0x009c:
                java.lang.String r8 = "REFRESH"
                boolean r7 = r7.equals(r8)
                if (r7 != 0) goto L_0x00a6
                goto L_0x0123
            L_0x00a6:
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x00b7
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x00b7
                r7.setRefreshing(r4)
            L_0x00b7:
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x0123
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x0123
                com.transsion.home.fragment.tab.TrendingFragment r8 = r6.f54460a
                com.transsion.home.fragment.tab.w1 r9 = new com.transsion.home.fragment.tab.w1
                r9.<init>(r8)
                r7.postDelayed(r9, r1)
                goto L_0x0123
            L_0x00d0:
                boolean r7 = r7.equals(r0)
                if (r7 != 0) goto L_0x00d7
                goto L_0x0123
            L_0x00d7:
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x0123
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x0123
                r8 = -600(0xfffffffffffffda8, float:NaN)
                r7.setProgressViewOffset(r3, r8, r8)
                goto L_0x0123
            L_0x00eb:
                java.lang.String r8 = "UP"
                r7.equals(r8)
                goto L_0x0123
            L_0x00f1:
                java.lang.String r8 = "SECOND_FLOOR"
                boolean r7 = r7.equals(r8)
                if (r7 != 0) goto L_0x00fa
                goto L_0x0123
            L_0x00fa:
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x010b
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x010b
                r7.setRefreshing(r4)
            L_0x010b:
                com.transsion.home.fragment.tab.TrendingFragment r7 = r6.f54460a
                g4.a r7 = r7.getMViewBinding()
                gl.z r7 = (gl.z) r7
                if (r7 == 0) goto L_0x0123
                com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r7 = r7.f61573e
                if (r7 == 0) goto L_0x0123
                com.transsion.home.fragment.tab.TrendingFragment r8 = r6.f54460a
                com.transsion.home.fragment.tab.x1 r9 = new com.transsion.home.fragment.tab.x1
                r9.<init>(r8)
                r7.postDelayed(r9, r1)
            L_0x0123:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingFragment.d.a(java.lang.String, float, float):void");
        }
    }

    /* compiled from: source */
    public static final class e implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54461a;

        e(TrendingFragment trendingFragment) {
            this.f54461a = trendingFragment;
        }

        public void a(int i11, long j11, View view) {
            List<BannerData> banners;
            b0 W;
            List<BannerData> items;
            try {
                com.transsion.home.adapter.trending.b V0 = this.f54461a.f1778k;
                com.transsion.home.adapter.trending.b bVar = null;
                if (V0 == null) {
                    Intrinsics.z("mAdapter");
                    V0 = null;
                }
                OperateItem operateItem = (OperateItem) V0.getData().get(i11);
                this.f54461a.l2(i11);
                String type = operateItem.getType();
                if (Intrinsics.c(type, PostItemType.OP_SUBJECTS_MOVIE.getValue())) {
                    List<AppointSubject> subjects = operateItem.getSubjects();
                    if (subjects != null) {
                        rl.c.f63044a.s(operateItem, operateItem.getType() + "_Full", subjects, j11, i11);
                    }
                } else if (Intrinsics.c(type, PostItemType.CUSTOM_DATA.getValue())) {
                    CustomData customData = operateItem.getCustomData();
                    if (customData != null && (items = customData.getItems()) != null) {
                        rl.c.f63044a.b(operateItem, operateItem.getType() + "_Full", items, j11, i11);
                    }
                } else {
                    if (!Intrinsics.c(type, PostItemType.HORIZONTAL_BANNER.getValue())) {
                        if (!Intrinsics.c(type, PostItemType.BANNER.getValue())) {
                            if (Intrinsics.c(type, PostItemType.SPORT_LIVE.getValue())) {
                                List<LiveListItem> liveList = operateItem.getLiveList();
                                if (liveList != null) {
                                    rl.c.f63044a.t(operateItem, operateItem.getType() + "_Full", liveList, j11, i11);
                                    return;
                                }
                                return;
                            } else if (Intrinsics.c(type, PostItemType.ROOM.getValue())) {
                                TrendingViewModel X0 = this.f54461a.f1777j;
                                if (X0 != null && (W = X0.W()) != null) {
                                    RoomEntranceResponse roomEntranceResponse = (RoomEntranceResponse) W.f();
                                    return;
                                }
                                return;
                            } else if (Intrinsics.c(type, PostItemType.SINGLE_IMAGE.getValue())) {
                                rl.c.f63044a.e(i11, j11, operateItem);
                                return;
                            } else {
                                hl.c D1 = this.f54461a.D1();
                                if (D1 != null) {
                                    com.transsion.home.adapter.trending.b V02 = this.f54461a.f1778k;
                                    if (V02 == null) {
                                        Intrinsics.z("mAdapter");
                                    } else {
                                        bVar = V02;
                                    }
                                    D1.a(bVar, i11, j11);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    BannerBean banner = operateItem.getBanner();
                    if (banner != null && (banners = banner.getBanners()) != null) {
                        rl.c.f63044a.b(operateItem, operateItem.getType() + "_Full", banners, j11, i11);
                    }
                }
            } catch (Exception e11) {
                String message = e11.getMessage();
                if (message != null) {
                    a.C0299a.f(lg.a.f27369a, "reportExposure", message, false, 4, (Object) null);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class f extends DiffUtil.e {
        f() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(OperateItem operateItem, OperateItem operateItem2) {
            String str;
            Intrinsics.h(operateItem, "oldItem");
            Intrinsics.h(operateItem2, "newItem");
            Subject feedsSubject = operateItem.getFeedsSubject();
            String str2 = null;
            if (feedsSubject != null) {
                str = feedsSubject.getSubjectId();
            } else {
                str = null;
            }
            String valueOf = String.valueOf(str);
            Subject feedsSubject2 = operateItem2.getFeedsSubject();
            if (feedsSubject2 != null) {
                str2 = feedsSubject2.getSubjectId();
            }
            return Intrinsics.c(valueOf, String.valueOf(str2));
        }

        /* renamed from: b */
        public boolean areItemsTheSame(OperateItem operateItem, OperateItem operateItem2) {
            Intrinsics.h(operateItem, "oldItem");
            Intrinsics.h(operateItem2, "newItem");
            return Intrinsics.c(operateItem.getType(), operateItem2.getType());
        }
    }

    /* compiled from: source */
    public static final class g extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54462e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f54463f;

        g(TrendingFragment trendingFragment, int i11) {
            this.f54462e = trendingFragment;
            this.f54463f = i11;
        }

        public int f(int i11) {
            com.transsion.home.adapter.trending.b V0 = this.f54462e.f1778k;
            com.transsion.home.adapter.trending.b bVar = null;
            if (V0 == null) {
                Intrinsics.z("mAdapter");
                V0 = null;
            }
            if (!V0.T1()) {
                return this.f54463f;
            }
            com.transsion.home.adapter.trending.b V02 = this.f54462e.f1778k;
            if (V02 == null) {
                Intrinsics.z("mAdapter");
            } else {
                bVar = V02;
            }
            if (Intrinsics.c(((OperateItem) bVar.getItem(i11)).getType(), PostItemType.SUBJECT.getValue())) {
                return 1;
            }
            return this.f54463f;
        }
    }

    /* compiled from: source */
    public static final class h implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54464a;

        h(TrendingFragment trendingFragment) {
            this.f54464a = trendingFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onDisconnected() {
            this.f54464a.X1();
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            this.f54464a.j2();
            if (this.f54464a.isResumed()) {
                com.transsion.home.adapter.trending.b V0 = this.f54464a.f1778k;
                if (V0 == null) {
                    Intrinsics.z("mAdapter");
                    V0 = null;
                }
                if (V0.getData().isEmpty() || PreloadTrendingData.f1831n.a().K().f() == null) {
                    a.C0299a.f(lg.a.f27369a, "TrendingFragment", "onConnected", false, 4, (Object) null);
                    this.f54464a.Y1(false);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class i implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFragment f54465a;

        i(TrendingFragment trendingFragment) {
            this.f54465a = trendingFragment;
        }

        public boolean onPreDraw() {
            RecyclerView recyclerView;
            ViewTreeObserver viewTreeObserver;
            Unit unit;
            TrendingFragment trendingFragment = this.f54465a;
            try {
                Result.Companion companion = Result.Companion;
                FragmentActivity activity = trendingFragment.getActivity();
                if (activity != null) {
                    activity.reportFullyDrawn();
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            z zVar = (z) this.f54465a.getMViewBinding();
            if (zVar == null || (recyclerView = zVar.f61572d) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                return true;
            }
            viewTreeObserver.removeOnPreDrawListener(this);
            return true;
        }
    }

    /* compiled from: source */
    static final class j implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54466a;

        j(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54466a = function1;
        }

        public final Function a() {
            return this.f54466a;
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
            this.f54466a.invoke(obj);
        }
    }

    private final int A1(List list) {
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            if (Intrinsics.c(((OperateItem) next).getType(), PostItemType.BANNER.getValue())) {
                return i12;
            }
            i11 = i12;
        }
        return 0;
    }

    private final int B1() {
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        int i11 = 0;
        for (Object next : bVar.getData()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            if (Intrinsics.c(((OperateItem) next).getType(), PostItemType.NO_NETWORK.getValue())) {
                return i11;
            }
            i11 = i12;
        }
        return -1;
    }

    private final String C1() {
        String str;
        if (this.f1783p == null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof HomeFragment) {
                this.f1783p = ((HomeFragment) parentFragment).J0();
            }
        }
        if (!TextUtils.isEmpty(this.f1783p) && (str = this.f1783p) != null) {
            return str;
        }
        return "Trending";
    }

    private final void F1(List list) {
        int i11;
        int i12;
        Integer groupPos;
        int i13;
        Integer groupPos2;
        Integer groupPos3;
        int A1;
        HashMap g11;
        List<OperateItem> items;
        List<OperateItem> I0;
        ArrayList arrayList;
        List<BannerData> list2;
        List list3 = list;
        MainOperateData mainOperateData = this.f1782o;
        String str = null;
        if (!(mainOperateData == null || (items = mainOperateData.getItems()) == null || (I0 = CollectionsKt.I0(items, new TrendingFragment$handleOpList$$inlined$sortedBy$1())) == null)) {
            for (OperateItem operateItem : I0) {
                String type = operateItem.getType();
                if (Intrinsics.c(type, PostItemType.BANNER.getValue())) {
                    BannerBean banner = operateItem.getBanner();
                    if (banner != null) {
                        list2 = banner.getBanners();
                    } else {
                        list2 = null;
                    }
                    Collection collection = list2;
                    if (collection != null && !collection.isEmpty()) {
                        BannerBean banner2 = operateItem.getBanner();
                        if (banner2 != null) {
                            banner2.setBanners(G1(operateItem));
                        }
                    }
                }
                if (Intrinsics.c(type, PostItemType.SPORT_LIVE.getValue())) {
                    List<LiveListItem> liveList = operateItem.getLiveList();
                    if (liveList != null) {
                        arrayList = new ArrayList();
                        for (Object next : liveList) {
                            if (!Intrinsics.c(((LiveListItem) next).getStatus(), SportLiveAdapter.P)) {
                                arrayList.add(next);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        if (arrayList.isEmpty()) {
                        }
                    }
                }
                com.transsion.home.adapter.trending.b bVar = this.f1778k;
                if (bVar == null) {
                    Intrinsics.z("mAdapter");
                    bVar = null;
                }
                Set<String> keySet = bVar.S1().keySet();
                Intrinsics.g(keySet, "<get-keys>(...)");
                if (CollectionsKt.b0(keySet, type)) {
                    List<AppointSubject> subjects = operateItem.getSubjects();
                    if (subjects != null) {
                        int size = subjects.size();
                        if (Intrinsics.c(type, PostItemType.OP_SUBJECTS_MOVIE.getValue()) && size < 3) {
                        }
                    }
                    list3.add(operateItem);
                }
            }
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            MainOperateData mainOperateData2 = this.f1782o;
            if (mainOperateData2 != null) {
                str = mainOperateData2.getSourceFrom();
            }
            String str2 = (String) g11.put("fill_opt_type", str);
        }
        if (!m.f34545a.e() && (A1 = A1(list)) >= 0 && A1 < list.size()) {
            list3.add(A1, new OperateItem((String) null, PostItemType.NO_NETWORK.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null));
        }
        list3.add(new OperateItem(getString(R$string.short_tv_most_trending), PostItemType.FEEDS_TITLE.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483644, (DefaultConstructorMarker) null));
        MainOperateData mainOperateData3 = this.f1782o;
        boolean z10 = false;
        if (mainOperateData3 == null || (groupPos3 = mainOperateData3.getGroupPos()) == null) {
            i11 = 0;
        } else {
            i11 = groupPos3.intValue();
        }
        if (i11 > 0) {
            aq.h.f50200a.m(true);
            MainOperateData mainOperateData4 = this.f1782o;
            if (mainOperateData4 == null || (groupPos2 = mainOperateData4.getGroupPos()) == null) {
                i13 = 0;
            } else {
                i13 = groupPos2.intValue();
            }
            if (i13 >= list.size()) {
                list3.add(new OperateItem((String) null, PostItemType.ROOM.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null));
            } else {
                list3.add(i13, new OperateItem((String) null, PostItemType.ROOM.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null));
            }
        }
        aq.h hVar = aq.h.f50200a;
        MainOperateData mainOperateData5 = this.f1782o;
        if (mainOperateData5 == null || (groupPos = mainOperateData5.getGroupPos()) == null) {
            i12 = 0;
        } else {
            i12 = groupPos.intValue();
        }
        if (i12 > 0) {
            z10 = true;
        }
        hVar.m(z10);
        HomePreferencesUiHelperKt.f(d0(), z1(), list3);
    }

    private final List G1(OperateItem operateItem) {
        List<BannerData> banners;
        BannerBean banner = operateItem.getBanner();
        if (banner != null) {
            banner.setRefreshAd(true);
        }
        BannerBean banner2 = operateItem.getBanner();
        if (banner2 == null || (banners = banner2.getBanners()) == null) {
            return null;
        }
        return CollectionsKt.U0(banners);
    }

    private final boolean H1() {
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        Iterator it = bVar.getData().iterator();
        while (it.hasNext()) {
            if (Intrinsics.c(((OperateItem) it.next()).getType(), PostItemType.NO_NETWORK.getValue())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean I1() {
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        com.transsion.home.adapter.trending.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        if (bVar.getData().size() <= 0) {
            return false;
        }
        com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
        if (bVar3 == null) {
            Intrinsics.z("mAdapter");
        } else {
            bVar2 = bVar3;
        }
        return Intrinsics.c(((OperateItem) bVar2.getData().get(0)).getType(), PostItemType.BANNER.getValue());
    }

    private final boolean J1(List list) {
        String str;
        OperateItem operateItem;
        if (list == null || (operateItem = (OperateItem) CollectionsKt.k0(list)) == null) {
            str = null;
        } else {
            str = operateItem.getType();
        }
        return Intrinsics.c(str, PostItemType.BANNER.getValue());
    }

    /* access modifiers changed from: private */
    public static final HomePreferencesViewModel K1(TrendingFragment trendingFragment) {
        Fragment requireParentFragment = trendingFragment.requireParentFragment();
        Intrinsics.g(requireParentFragment, "requireParentFragment(...)");
        return (HomePreferencesViewModel) new v0((y0) requireParentFragment).a(HomePreferencesViewModel.class);
    }

    /* access modifiers changed from: private */
    public static final void L1(TrendingFragment trendingFragment) {
        int i11;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        z zVar = (z) trendingFragment.getMViewBinding();
        int i12 = 0;
        if (zVar == null || (customSwipeRefreshLayout2 = zVar.f61573e) == null) {
            i11 = 0;
        } else {
            i11 = customSwipeRefreshLayout2.getProgressViewStartOffset();
        }
        trendingFragment.f1790w = i11;
        z zVar2 = (z) trendingFragment.getMViewBinding();
        if (!(zVar2 == null || (customSwipeRefreshLayout = zVar2.f61573e) == null)) {
            i12 = customSwipeRefreshLayout.getProgressViewEndOffset();
        }
        trendingFragment.f1791x = i12;
    }

    private final void M1() {
        int i11;
        boolean z10;
        com.transsion.home.adapter.trending.provider.e eVar;
        RecyclerView recyclerView;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        Context context = getContext();
        if (context == null || !com.transsion.baseui.util.b.a(context)) {
            i11 = 3;
        } else if (y.e() > y.c()) {
            i11 = 5;
        } else {
            i11 = 4;
        }
        hl.b bVar = this.f1774g;
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type com.transsion.home.preload.MainXMLPreload");
        com.transsion.home.preload.b d11 = ((com.transsion.home.preload.a) activity).d();
        TrendingViewModel trendingViewModel = this.f1777j;
        Function1 function1 = this.f1788u;
        Context context2 = getContext();
        if (context2 == null || !com.transsion.baseui.util.b.a(context2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        com.transsion.home.adapter.trending.b bVar2 = new com.transsion.home.adapter.trending.b(bVar, d11, this, trendingViewModel, function1, z10, i11);
        bVar2.h0().z(true);
        bVar2.h0().y(true);
        bVar2.h0().E(4);
        bVar2.h0().D(new v1(this));
        bVar2.R0(new f());
        bVar2.w1(new v0(this));
        bVar2.l(R$id.ll_download);
        bVar2.s1(new w0(this, bVar2));
        bVar2.U1(new x0(this));
        this.f1778k = bVar2;
        BaseItemProvider baseItemProvider = bVar2.S1().get(PostItemType.PREFERENCES.getValue());
        com.transsion.home.adapter.trending.b bVar3 = null;
        if (baseItemProvider instanceof com.transsion.home.adapter.trending.provider.e) {
            eVar = (com.transsion.home.adapter.trending.provider.e) baseItemProvider;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            HomePreferencesViewModel z12 = z1();
            com.transsion.home.adapter.trending.b bVar4 = this.f1778k;
            if (bVar4 == null) {
                Intrinsics.z("mAdapter");
                bVar4 = null;
            }
            int e02 = e0();
            String d02 = d0();
            if (d02 == null) {
                d02 = "";
            }
            HomePreferencesUiHelperKt.j(eVar, z12, bVar4, e02, d02);
        }
        NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(requireContext(), i11);
        g gVar = new g(this, i11);
        gVar.i(true);
        npaGridLayoutManager.d0(gVar);
        initExposureHelper();
        z zVar = (z) getMViewBinding();
        if (zVar != null) {
            recyclerView = zVar.f61572d;
        } else {
            recyclerView = null;
        }
        hl.b bVar5 = this.f1774g;
        if (!(bVar5 == null || recyclerView == null)) {
            recyclerView.addOnScrollListener(bVar5);
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(npaGridLayoutManager);
            npaGridLayoutManager.setInitialPrefetchItemCount(6);
            ig.h hVar = new ig.h(a0.a(12.0f), i11);
            hVar.d(a0.a(6.0f));
            recyclerView.addItemDecoration(hVar);
            recyclerView.setItemAnimator((RecyclerView.j) null);
            com.transsion.home.adapter.trending.b bVar6 = this.f1778k;
            if (bVar6 == null) {
                Intrinsics.z("mAdapter");
                bVar6 = null;
            }
            recyclerView.setAdapter(bVar6);
            com.transsion.home.adapter.trending.b bVar7 = this.f1778k;
            if (bVar7 == null) {
                Intrinsics.z("mAdapter");
            } else {
                bVar3 = bVar7;
            }
            recyclerView.addOnScrollListener(new fk.a(bVar3.h0()));
        }
        if (recyclerView != null) {
            HomePreferencesUiHelperKt.h(this, recyclerView, npaGridLayoutManager, z1(), new y0(this));
        }
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (customSwipeRefreshLayout = zVar2.f61573e) != null) {
            customSwipeRefreshLayout.setOnRefreshListener(new z0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit N1(TrendingFragment trendingFragment) {
        if (m.f34545a.e()) {
            trendingFragment.j2();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void O1(TrendingFragment trendingFragment) {
        trendingFragment.b2();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r2 = (com.transsion.home.bean.OperateItem) r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void P1(com.transsion.home.fragment.tab.TrendingFragment r1, com.chad.library.adapter.base.BaseQuickAdapter r2, android.view.View r3, int r4) {
        /*
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.h(r2, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.h(r3, r0)
            java.lang.Object r2 = r2.getItem(r4)
            boolean r3 = r2 instanceof com.transsion.home.bean.OperateItem
            if (r3 == 0) goto L_0x0040
            com.transsion.home.bean.OperateItem r2 = (com.transsion.home.bean.OperateItem) r2
            com.transsion.moviedetailapi.bean.Subject r3 = r2.getFeedsSubject()
            if (r3 == 0) goto L_0x0040
            java.lang.String r3 = r3.getSubjectId()
            if (r3 == 0) goto L_0x0040
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x0040
            com.transsion.moviedetailapi.bean.Subject r3 = r2.getFeedsSubject()
            kotlin.jvm.internal.Intrinsics.e(r3)
            java.lang.String r0 = "opt_feeds"
            rl.h.f(r3, r0)
            hl.c r1 = r1.f1779l
            if (r1 == 0) goto L_0x0040
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getFeedsSubject()
            kotlin.jvm.internal.Intrinsics.e(r2)
            r1.b(r4, r2)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingFragment.P1(com.transsion.home.fragment.tab.TrendingFragment, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Q1(com.transsion.home.fragment.tab.TrendingFragment r4, com.transsion.home.adapter.trending.b r5, com.chad.library.adapter.base.BaseQuickAdapter r6, android.view.View r7, int r8) {
        /*
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            com.transsion.baseui.util.c r0 = com.transsion.baseui.util.c.f52699a
            int r1 = r7.getId()
            r2 = 2000(0x7d0, double:9.88E-321)
            boolean r0 = r0.a(r1, r2)
            if (r0 == 0) goto L_0x0019
            return
        L_0x0019:
            java.lang.Object r6 = r6.getItem(r8)
            boolean r0 = r6 instanceof com.transsion.home.bean.OperateItem
            r1 = 0
            if (r0 == 0) goto L_0x0025
            com.transsion.home.bean.OperateItem r6 = (com.transsion.home.bean.OperateItem) r6
            goto L_0x0026
        L_0x0025:
            r6 = r1
        L_0x0026:
            int r7 = r7.getId()
            int r0 = com.transsion.home.R$id.ll_download
            if (r7 != r0) goto L_0x0042
            if (r6 == 0) goto L_0x0034
            com.transsion.moviedetailapi.bean.Subject r1 = r6.getFeedsSubject()
        L_0x0034:
            java.lang.String r7 = r4.getPageName()
            android.content.Context r5 = r5.getContext()
            java.lang.String r0 = "opt_feeds"
            java.lang.String r1 = rl.h.g(r1, r7, r5, r0)
        L_0x0042:
            if (r6 == 0) goto L_0x0055
            com.transsion.moviedetailapi.bean.Subject r5 = r6.getFeedsSubject()
            if (r5 == 0) goto L_0x0055
            com.transsion.home.viewmodel.TrendingViewModel r4 = r4.f1777j
            if (r4 == 0) goto L_0x0055
            if (r1 != 0) goto L_0x0052
            java.lang.String r1 = ""
        L_0x0052:
            r4.a0(r5, r8, r1)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingFragment.Q1(com.transsion.home.fragment.tab.TrendingFragment, com.transsion.home.adapter.trending.b, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    /* access modifiers changed from: private */
    public static final int R1(TrendingFragment trendingFragment) {
        com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        return bVar.getData().size();
    }

    /* access modifiers changed from: private */
    public static final void S1(TrendingFragment trendingFragment) {
        trendingFragment.c0();
        trendingFragment.c2();
    }

    /* access modifiers changed from: private */
    public static final void T1(TrendingFragment trendingFragment, Map map) {
        RecyclerView recyclerView;
        Intrinsics.h(map, "permissions");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        for (Map.Entry value : map.entrySet()) {
            if (!((Boolean) value.getValue()).booleanValue()) {
                booleanRef.element = false;
            }
        }
        z zVar = (z) trendingFragment.getMViewBinding();
        if (zVar != null && (recyclerView = zVar.f61572d) != null) {
            recyclerView.post(new s1(trendingFragment, booleanRef));
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(TrendingFragment trendingFragment, Ref.BooleanRef booleanRef) {
        Function1 function1 = trendingFragment.f1786s;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(booleanRef.element));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit V1(TrendingFragment trendingFragment, TrendingRespData trendingRespData) {
        int i11;
        boolean z10;
        List<OperateItem> items;
        MainOperateData mainOperateData = trendingFragment.f1782o;
        boolean z11 = false;
        if (mainOperateData == null || (items = mainOperateData.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        if (i11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            if (bVar.getData().size() > 0 && Intrinsics.c(trendingFragment.f1775h, "1")) {
                z11 = true;
            }
        }
        a.C0299a.f(lg.a.f27369a, "PreloadTrending", "load feeds isFresh " + z11 + " hasOperating " + z10, false, 4, (Object) null);
        trendingFragment.r2(trendingRespData, z11);
        return Unit.f74408a;
    }

    private final void W1(MemberRemindData memberRemindData) {
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        com.transsion.home.adapter.trending.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        if (!bVar.getData().isEmpty()) {
            OperateItem operateItem = new OperateItem((String) null, PostItemType.MEMBER_BANNER.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, memberRemindData, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2130706429, (DefaultConstructorMarker) null);
            com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
            if (bVar3 == null) {
                Intrinsics.z("mAdapter");
            } else {
                bVar2 = bVar3;
            }
            bVar2.n(1, operateItem);
        }
    }

    /* access modifiers changed from: private */
    public final void X1() {
        if (!H1()) {
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            int A1 = A1(bVar.getData());
            if (A1 >= 0) {
                com.transsion.home.adapter.trending.b bVar2 = this.f1778k;
                if (bVar2 == null) {
                    Intrinsics.z("mAdapter");
                    bVar2 = null;
                }
                if (A1 < bVar2.getData().size()) {
                    com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
                    if (bVar3 == null) {
                        Intrinsics.z("mAdapter");
                        bVar3 = null;
                    }
                    List<Object> data = bVar3.getData();
                    OperateItem operateItem = r5;
                    OperateItem operateItem2 = new OperateItem((String) null, PostItemType.NO_NETWORK.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null);
                    data.add(A1, operateItem);
                    com.transsion.home.adapter.trending.b bVar4 = this.f1778k;
                    if (bVar4 == null) {
                        Intrinsics.z("mAdapter");
                        bVar4 = null;
                    }
                    bVar4.notifyItemInserted(A1);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void Y1(boolean z10) {
        if (z10) {
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            if (bVar.getData().size() <= 2) {
                showProgress();
            }
        }
        PreloadTrendingData a11 = PreloadTrendingData.f1831n.a();
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        a11.U(requireContext);
    }

    static /* synthetic */ void Z1(TrendingFragment trendingFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        trendingFragment.Y1(z10);
    }

    private final void a2() {
        BiddingFloatingIrregularView biddingFloatingIrregularView;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (biddingFloatingIrregularView = zVar.f61570b) != null) {
            biddingFloatingIrregularView.loadAd();
        }
    }

    private final void b2() {
        int i11 = this.f1776i;
        if (i11 <= 0) {
            i11 = 12;
        }
        TrendingViewModel trendingViewModel = this.f1777j;
        if (trendingViewModel != null) {
            String str = this.f1775h;
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            trendingViewModel.Y(str, i11, bVar.T1());
        }
    }

    private final void c2() {
        this.A.removeCallbacksAndMessages((Object) null);
        if (!this.f1792y) {
            this.A.postDelayed(new u1(this), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(TrendingFragment trendingFragment) {
        BaseActivity baseActivity;
        FragmentActivity activity = trendingFragment.getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.loadTwoLevelAd();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e2(TrendingFragment trendingFragment, Function1 function1) {
        Intrinsics.h(function1, "callback");
        trendingFragment.f1786s = function1;
        androidx.activity.result.b bVar = trendingFragment.f1787t;
        if (bVar != null) {
            bVar.a(new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"});
        }
        return Unit.f74408a;
    }

    private final void f1(List list, TrendingRespItem trendingRespItem) {
        Integer type = trendingRespItem.getType();
        int value = TrendingRespItemType.SUBJECT.getValue();
        if (type != null && type.intValue() == value && trendingRespItem.getSubject() != null) {
            list.add(new OperateItem((String) null, PostItemType.SUBJECT.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, trendingRespItem.getSubject(), (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147479549, (DefaultConstructorMarker) null));
        }
    }

    /* access modifiers changed from: private */
    public static final void f2(int i11, int i12, TrendingFragment trendingFragment, OperateItem operateItem) {
        com.transsion.home.adapter.trending.b bVar = null;
        if (i11 < 0 || i11 > i12) {
            com.transsion.home.adapter.trending.b bVar2 = trendingFragment.f1778k;
            if (bVar2 == null) {
                Intrinsics.z("mAdapter");
            } else {
                bVar = bVar2;
            }
            bVar.p(operateItem);
            return;
        }
        com.transsion.home.adapter.trending.b bVar3 = trendingFragment.f1778k;
        if (bVar3 == null) {
            Intrinsics.z("mAdapter");
        } else {
            bVar = bVar3;
        }
        bVar.n(i11, operateItem);
    }

    private final void g1() {
        RecyclerView recyclerView;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (recyclerView = zVar.f61572d) != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARNING: type inference failed for: r0v11, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void g2() {
        /*
            r6 = this;
            boolean r0 = r6.f1792y
            if (r0 == 0) goto L_0x007e
            g4.a r0 = r6.getMViewBinding()
            gl.z r0 = (gl.z) r0
            r1 = 0
            if (r0 == 0) goto L_0x0016
            com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout r0 = r0.f61573e
            if (r0 == 0) goto L_0x0016
            java.lang.String r0 = r0.getCurrentState()
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            if (r0 == 0) goto L_0x007e
            int r2 = r0.hashCode()
            r3 = -1435393951(0xffffffffaa71a061, float:-2.1460743E-13)
            java.lang.String r4 = "IDLE"
            r5 = 0
            if (r2 == r3) goto L_0x0065
            r3 = 2242516(0x2237d4, float:3.142434E-39)
            if (r2 == r3) goto L_0x005e
            r3 = 1803427515(0x6b7e1ebb, float:3.0721228E26)
            if (r2 == r3) goto L_0x0030
            goto L_0x007e
        L_0x0030:
            java.lang.String r2 = "REFRESH"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0039
            goto L_0x007e
        L_0x0039:
            com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$a r0 = com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout.Companion
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0044
            java.lang.String r0 = "HOVER_FULL"
            goto L_0x0046
        L_0x0044:
            java.lang.String r0 = "HOVER_HALF"
        L_0x0046:
            boolean r2 = r6.isVisible()
            if (r2 == 0) goto L_0x004d
            r4 = r0
        L_0x004d:
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            boolean r2 = r0 instanceof com.transsion.baseui.activity.BaseActivity
            if (r2 == 0) goto L_0x0058
            r1 = r0
            com.transsion.baseui.activity.BaseActivity r1 = (com.transsion.baseui.activity.BaseActivity) r1
        L_0x0058:
            if (r1 == 0) goto L_0x007e
            r1.onAction(r4, r5, r5)
            goto L_0x007e
        L_0x005e:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x006e
            goto L_0x007e
        L_0x0065:
            java.lang.String r2 = "SECOND_FLOOR"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x006e
            goto L_0x007e
        L_0x006e:
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            boolean r2 = r0 instanceof com.transsion.baseui.activity.BaseActivity
            if (r2 == 0) goto L_0x0079
            r1 = r0
            com.transsion.baseui.activity.BaseActivity r1 = (com.transsion.baseui.activity.BaseActivity) r1
        L_0x0079:
            if (r1 == 0) goto L_0x007e
            r1.onAction(r4, r5, r5)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingFragment.g2():void");
    }

    private final View getEmptyView(Context context) {
        DefaultView defaultView = new DefaultView(context);
        defaultView.setDefaultImageViewVisibility(0);
        defaultView.setDefaultImage(R$mipmap.ic_no_content);
        String string = context.getString(com.tn.lib.widget.R$string.no_content);
        Intrinsics.g(string, "getString(...)");
        defaultView.setDescText(string);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN);
        defaultView.setBtnVisibility(0);
        String string2 = context.getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setBtnText(string2);
        defaultView.setBtnClickListener(new l1(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final String getPageName() {
        return C1();
    }

    private final void h1() {
        BaseActivity baseActivity;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (customSwipeRefreshLayout = zVar.f61573e) == null)) {
            customSwipeRefreshLayout.setCurrentState(CustomSwipeRefreshLayout.IDLE);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.onAction(CustomSwipeRefreshLayout.IDLE, 0.0f, 0.0f);
        }
    }

    private final void hideProgress() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        CustomSwipeRefreshLayout customSwipeRefreshLayout3;
        m0 m0Var;
        ConstraintLayout constraintLayout;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (m0Var = zVar.f61571c) == null || (constraintLayout = m0Var.f61483h) == null)) {
            jg.c.g(constraintLayout);
        }
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (customSwipeRefreshLayout3 = zVar2.f61573e) == null)) {
            customSwipeRefreshLayout3.setEnabled(true);
        }
        z zVar3 = (z) getMViewBinding();
        if (zVar3 != null && (customSwipeRefreshLayout = zVar3.f61573e) != null && customSwipeRefreshLayout.isRefreshing()) {
            z zVar4 = (z) getMViewBinding();
            if (!(zVar4 == null || (customSwipeRefreshLayout2 = zVar4.f61573e) == null)) {
                customSwipeRefreshLayout2.setRefreshing(false);
            }
            g2();
        }
    }

    private final void i1() {
        d1 d1Var = new d1(this);
        a.C0299a aVar = lg.a.f27369a;
        PreloadTrendingData.a aVar2 = PreloadTrendingData.f1831n;
        b0 J = aVar2.a().J();
        b0 K = aVar2.a().K();
        a.C0299a.f(aVar, "lgx", "preObserve fragment:" + this + " " + J + "  " + K, false, 4, (Object) null);
        aVar2.a().J().j(this, new j(new e1(this, d1Var)));
        aVar2.a().K().j(this, new j(new g1(this, d1Var)));
    }

    /* access modifiers changed from: private */
    public static final void i2(TrendingFragment trendingFragment) {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        z zVar = (z) trendingFragment.getMViewBinding();
        if (!(zVar == null || (customSwipeRefreshLayout = zVar.f61573e) == null)) {
            customSwipeRefreshLayout.setRefreshing(true);
        }
        trendingFragment.c0();
    }

    private final void initAd() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (customSwipeRefreshLayout2 = zVar.f61573e) == null)) {
            customSwipeRefreshLayout2.post(new c1(this));
        }
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (customSwipeRefreshLayout = zVar2.f61573e) != null) {
            customSwipeRefreshLayout.setOnSwipeActionListener(new d(this));
        }
    }

    private final void initExposureHelper() {
        this.f1779l = new hl.c(getPageName());
        hl.b bVar = new hl.b(0.6f, new e(this), false, 4, (DefaultConstructorMarker) null);
        this.f1774g = bVar;
        bVar.l(2);
    }

    private final void initViewModel() {
        TrendingViewModel trendingViewModel = this.f1777j;
        if (trendingViewModel != null) {
            trendingViewModel.X().j(this, new j(new a1(this)));
        }
        com.transsion.home.adapter.trending.b bVar = null;
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TrendingFragment$initViewModel$2(this, (Continuation<? super TrendingFragment$initViewModel$2>) null), 3, (Object) null);
        i1();
        HomePreferencesViewModel z12 = z1();
        com.transsion.home.adapter.trending.b bVar2 = this.f1778k;
        if (bVar2 == null) {
            Intrinsics.z("mAdapter");
        } else {
            bVar = bVar2;
        }
        HomePreferencesUiHelperKt.o(this, z12, bVar);
    }

    /* access modifiers changed from: private */
    public static final Unit j1(TrendingFragment trendingFragment, boolean z10) {
        int i11;
        String str;
        int i12;
        z zVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        ViewTreeObserver viewTreeObserver;
        RecyclerView recyclerView4;
        TrendingViewModel trendingViewModel;
        Integer groupPos;
        hj.b logViewConfig = trendingFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        MainOperateData mainOperateData = trendingFragment.f1782o;
        if (mainOperateData == null || (groupPos = mainOperateData.getGroupPos()) == null) {
            i11 = 0;
        } else {
            i11 = groupPos.intValue();
        }
        if (i11 > 0 && (trendingViewModel = trendingFragment.f1777j) != null) {
            trendingViewModel.T(z10);
        }
        ArrayList arrayList = new ArrayList();
        trendingFragment.F1(arrayList);
        String d02 = trendingFragment.d0();
        if (d02 != null) {
            trendingFragment.z1().E(d02, arrayList);
        }
        MainOperateData mainOperateData2 = trendingFragment.f1782o;
        if (mainOperateData2 != null) {
            str = mainOperateData2.getOps();
        } else {
            str = null;
        }
        rl.h.c(arrayList, str);
        boolean J1 = trendingFragment.J1(arrayList);
        z zVar2 = (z) trendingFragment.getMViewBinding();
        if (!(zVar2 == null || (recyclerView4 = zVar2.f61572d) == null)) {
            recyclerView4.post(new j1(trendingFragment, arrayList, J1));
        }
        z zVar3 = (z) trendingFragment.getMViewBinding();
        if (!(zVar3 == null || (recyclerView3 = zVar3.f61572d) == null || (viewTreeObserver = recyclerView3.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnPreDrawListener(new c(trendingFragment));
        }
        a.C0299a.f(lg.a.f27369a, "lgx", "hide1 fragment:" + trendingFragment, false, 4, (Object) null);
        trendingFragment.hideProgress();
        z zVar4 = (z) trendingFragment.getMViewBinding();
        if (zVar4 == null || (recyclerView2 = zVar4.f61572d) == null) {
            i12 = 0;
        } else {
            i12 = recyclerView2.computeVerticalScrollOffset();
        }
        if (!(i12 <= 10 || (zVar = (z) trendingFragment.getMViewBinding()) == null || (recyclerView = zVar.f61572d) == null)) {
            recyclerView.scrollBy(0, 1);
        }
        if (!z10) {
            com.transsion.home.preload.c.b(arrayList);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void j2() {
        int B1 = B1();
        if (B1 >= 0) {
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            com.transsion.home.adapter.trending.b bVar2 = null;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            if (B1 < bVar.getData().size()) {
                com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
                if (bVar3 == null) {
                    Intrinsics.z("mAdapter");
                    bVar3 = null;
                }
                bVar3.getData().remove(B1);
                com.transsion.home.adapter.trending.b bVar4 = this.f1778k;
                if (bVar4 == null) {
                    Intrinsics.z("mAdapter");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.notifyItemRemoved(B1);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(TrendingFragment trendingFragment, List list, boolean z10) {
        com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        bVar.n1(list);
        trendingFragment.W1((MemberRemindData) null);
        q1(trendingFragment, z10, 0, 2, (Object) null);
    }

    private final List k2(List list) {
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList = new ArrayList();
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        ArrayList<OperateItem> arrayList2 = new ArrayList<>();
        for (Object next : bVar.getData()) {
            if (((OperateItem) next).getFeedsSubject() != null) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.v(arrayList2, 10));
        for (OperateItem feedsSubject : arrayList2) {
            Subject feedsSubject2 = feedsSubject.getFeedsSubject();
            if (feedsSubject2 != null) {
                str4 = feedsSubject2.getSubjectId();
            } else {
                str4 = null;
            }
            arrayList3.add(str4);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TrendingRespItem trendingRespItem = (TrendingRespItem) it.next();
            if (trendingRespItem.getSubject() != null) {
                Subject subject = trendingRespItem.getSubject();
                if (subject != null) {
                    str = subject.getSubjectId();
                } else {
                    str = null;
                }
                if (arrayList3.contains(str)) {
                    a.C0299a aVar = lg.a.f27369a;
                    Subject subject2 = trendingRespItem.getSubject();
                    if (subject2 != null) {
                        str2 = subject2.getTitle();
                    } else {
                        str2 = null;
                    }
                    Subject subject3 = trendingRespItem.getSubject();
                    if (subject3 != null) {
                        str3 = subject3.getSubjectId();
                    } else {
                        str3 = null;
                    }
                    a.C0299a.f(aVar, "Trending", "find same item title..." + str2 + " id  " + str3, false, 4, (Object) null);
                }
            }
            f1(arrayList, trendingRespItem);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final Unit l1(TrendingFragment trendingFragment, Function1 function1, MainOperateData mainOperateData) {
        HashMap g11;
        Integer num;
        List<OperateItem> items;
        a.C0299a.f(lg.a.f27369a, "lgx", "observe1 fragment:" + trendingFragment, false, 4, (Object) null);
        hj.b logViewConfig = trendingFragment.getLogViewConfig();
        List<OperateItem> list = null;
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            if (mainOperateData == null || (items = mainOperateData.getItems()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(items.size());
            }
            g11.put("enterCache", String.valueOf(num));
        }
        com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        if (bVar.getData().size() == 0) {
            if (mainOperateData != null) {
                list = mainOperateData.getItems();
            }
            Collection collection = list;
            if (collection != null && !collection.isEmpty()) {
                trendingFragment.f1782o = mainOperateData;
                function1.invoke(Boolean.TRUE);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void l2(int i11) {
        int i12;
        HashMap g11;
        HashMap g12;
        String str;
        Integer v11;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig == null || (g12 = logViewConfig.g()) == null || (str = (String) g12.get("scrollPosition")) == null || (v11 = StringsKt.v(str)) == null) {
            i12 = 0;
        } else {
            i12 = v11.intValue();
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null && (g11 = logViewConfig2.g()) != null) {
            g11.put("scrollPosition", String.valueOf(RangesKt.f(i12, i11)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m1(TrendingFragment trendingFragment, Function1 function1, MainOperateData mainOperateData) {
        Integer num;
        Integer num2;
        List<OperateItem> list;
        List<OperateItem> items;
        z zVar;
        List<OperateItem> list2;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        HashMap g11;
        Integer num3;
        Integer num4;
        List<OperateItem> items2;
        List<OperateItem> items3;
        List<OperateItem> items4;
        List<OperateItem> items5;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "lgx", "observe2 fragment:" + trendingFragment, false, 4, (Object) null);
        MainOperateData mainOperateData2 = (MainOperateData) PreloadTrendingData.f1831n.a().J().f();
        if (mainOperateData2 == null || (items5 = mainOperateData2.getItems()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(items5.size());
        }
        if (mainOperateData == null || (items4 = mainOperateData.getItems()) == null) {
            num2 = null;
        } else {
            num2 = Integer.valueOf(items4.size());
        }
        aVar.c("PreloadTrending", "operating preload cache " + num + "  net:" + num2, true);
        hj.b logViewConfig = trendingFragment.getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            if (mainOperateData2 == null || (items3 = mainOperateData2.getItems()) == null) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(items3.size());
            }
            if (mainOperateData == null || (items2 = mainOperateData.getItems()) == null) {
                num4 = null;
            } else {
                num4 = Integer.valueOf(items2.size());
            }
            g11.put("enterNet", "cache:" + num3 + " net:" + num4);
        }
        if (mainOperateData != null) {
            list = mainOperateData.getItems();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            trendingFragment.f1782o = mainOperateData;
        } else if (trendingFragment.f1782o == null) {
            trendingFragment.f1782o = mainOperateData2;
        }
        com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        if (bVar.getData().size() > 0 && ((zVar = (z) trendingFragment.getMViewBinding()) == null || (customSwipeRefreshLayout = zVar.f61573e) == null || !customSwipeRefreshLayout.isRefreshing())) {
            if (mainOperateData != null) {
                list2 = mainOperateData.getItems();
            } else {
                list2 = null;
            }
            Collection collection2 = list2;
            if (collection2 == null || collection2.isEmpty()) {
                return Unit.f74408a;
            }
        }
        MainOperateData mainOperateData3 = trendingFragment.f1782o;
        if (mainOperateData3 == null || (items = mainOperateData3.getItems()) == null || !(!items.isEmpty())) {
            trendingFragment.b2();
            q1(trendingFragment, false, 0, 3, (Object) null);
        } else {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.f74408a;
    }

    private final void n1() {
        hl.b bVar = this.f1774g;
        if (bVar != null) {
            bVar.e();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit n2(TrendingFragment trendingFragment, String str) {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        Intrinsics.h(str, "state");
        z zVar = (z) trendingFragment.getMViewBinding();
        if (!(zVar == null || (customSwipeRefreshLayout = zVar.f61573e) == null)) {
            customSwipeRefreshLayout.setCurrentState(str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IFissionProvider o1() {
        return (IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void o2(float f11) {
        View view;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (view = zVar.f61574f) != null) {
            view.setAlpha(f11);
        }
    }

    private final void p1(boolean z10, int i11) {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        FrameLayout.LayoutParams layoutParams;
        int i12;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        View view;
        CustomSwipeRefreshLayout customSwipeRefreshLayout3;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (customSwipeRefreshLayout = zVar.f61573e) != null) {
            ViewGroup.LayoutParams layoutParams2 = customSwipeRefreshLayout.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                if (i11 < 2) {
                    customSwipeRefreshLayout.post(new t1(this, z10, i11));
                }
            } else if (z10) {
                layoutParams.topMargin = 0;
                z zVar2 = (z) getMViewBinding();
                if (!(zVar2 == null || (customSwipeRefreshLayout3 = zVar2.f61573e) == null)) {
                    int i13 = this.f1781n;
                    customSwipeRefreshLayout3.setProgressViewOffset(false, i13, a0.a(50.0f) + i13);
                }
                o2(0.0f);
                b0(true);
            } else {
                z zVar3 = (z) getMViewBinding();
                if (zVar3 == null || (view = zVar3.f61574f) == null) {
                    i12 = 0;
                } else {
                    i12 = view.getHeight();
                }
                if (i12 <= 0) {
                    i12 = this.f1781n;
                }
                layoutParams.topMargin = i12;
                z zVar4 = (z) getMViewBinding();
                if (!(zVar4 == null || (customSwipeRefreshLayout2 = zVar4.f61573e) == null)) {
                    customSwipeRefreshLayout2.setProgressViewOffset(false, 0, a0.a(50.0f));
                }
                o2(1.0f);
                b0(false);
            }
        }
    }

    private final void p2() {
        this.f1780m.postDelayed(new k1(this), 200);
    }

    static /* synthetic */ void q1(TrendingFragment trendingFragment, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = trendingFragment.I1();
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        trendingFragment.p1(z10, i11);
    }

    /* access modifiers changed from: private */
    public static final void q2(TrendingFragment trendingFragment) {
        if (!trendingFragment.isDetached() && trendingFragment.isAdded() && trendingFragment.getContext() != null) {
            trendingFragment.hideProgress();
            Context requireContext = trendingFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View t12 = trendingFragment.t1(requireContext);
            com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            bVar.Y0(t12);
        }
    }

    /* access modifiers changed from: private */
    public static final void r1(TrendingFragment trendingFragment, boolean z10, int i11) {
        if (trendingFragment.isAdded()) {
            trendingFragment.p1(z10, i11 + 1);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x00b4: MOVE  (r11v11 java.util.Collection) = 
          (r10v1 java.util.List<com.transsion.home.bean.TrendingRespItem>)
        
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    private final void r2(com.transsion.home.bean.TrendingRespData r10, boolean r11) {
        /*
            r9 = this;
            lg.a$a r6 = lg.a.f27369a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "updateTrendingList baseBean.data="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r2 = r0.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "PreloadTrending"
            r3 = 0
            r0 = r6
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            java.lang.String r7 = "mAdapter"
            r8 = 0
            if (r10 != 0) goto L_0x005b
            com.transsion.home.bean.MainOperateData r10 = r9.f1782o
            if (r10 == 0) goto L_0x002a
            java.util.List r10 = r10.getItems()
            goto L_0x002b
        L_0x002a:
            r10 = r8
        L_0x002b:
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L_0x0035
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x0038
        L_0x0035:
            r9.p2()
        L_0x0038:
            com.transsion.home.adapter.trending.b r10 = r9.f1778k
            if (r10 != 0) goto L_0x0040
            kotlin.jvm.internal.Intrinsics.z(r7)
            r10 = r8
        L_0x0040:
            r6.f r10 = r10.h0()
            boolean r10 = r10.r()
            if (r10 == 0) goto L_0x005a
            com.transsion.home.adapter.trending.b r10 = r9.f1778k
            if (r10 != 0) goto L_0x0052
            kotlin.jvm.internal.Intrinsics.z(r7)
            goto L_0x0053
        L_0x0052:
            r8 = r10
        L_0x0053:
            r6.f r10 = r8.h0()
            r10.v()
        L_0x005a:
            return
        L_0x005b:
            r9.hideProgress()
            java.util.List r0 = r10.getItems()
            if (r0 == 0) goto L_0x006d
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x006e
        L_0x006d:
            r0 = r8
        L_0x006e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "updateTrendingList subjectBean "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "TrendingFragment"
            r3 = 0
            r0 = r6
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            com.transsion.moviedetailapi.bean.Pager r0 = r10.getPager()
            if (r0 == 0) goto L_0x0099
            java.lang.Integer r0 = r0.getPerPage()
            if (r0 == 0) goto L_0x0099
            int r0 = r0.intValue()
            goto L_0x009b
        L_0x0099:
            int r0 = r9.f1776i
        L_0x009b:
            r9.f1776i = r0
            com.transsion.moviedetailapi.bean.Pager r0 = r10.getPager()
            if (r0 == 0) goto L_0x00a9
            java.lang.String r0 = r0.getNextPage()
            if (r0 != 0) goto L_0x00ab
        L_0x00a9:
            java.lang.String r0 = "1"
        L_0x00ab:
            r9.f1775h = r0
            java.util.List r10 = r10.getItems()
            if (r11 == 0) goto L_0x00e5
            r11 = r10
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto L_0x00e5
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L_0x00bf
            goto L_0x00e5
        L_0x00bf:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
        L_0x00c8:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x00d8
            java.lang.Object r0 = r10.next()
            com.transsion.home.bean.TrendingRespItem r0 = (com.transsion.home.bean.TrendingRespItem) r0
            r9.f1(r11, r0)
            goto L_0x00c8
        L_0x00d8:
            com.transsion.home.adapter.trending.b r10 = r9.f1778k
            if (r10 != 0) goto L_0x00e0
            kotlin.jvm.internal.Intrinsics.z(r7)
            goto L_0x00e1
        L_0x00e0:
            r8 = r10
        L_0x00e1:
            r8.n1(r11)
            return
        L_0x00e5:
            com.transsion.home.adapter.trending.b r11 = r9.f1778k
            if (r11 != 0) goto L_0x00ed
            kotlin.jvm.internal.Intrinsics.z(r7)
            goto L_0x00ee
        L_0x00ed:
            r8 = r11
        L_0x00ee:
            java.util.List r11 = r8.getData()
            int r11 = r11.size()
            if (r11 != 0) goto L_0x0107
            r11 = r10
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto L_0x0103
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L_0x0107
        L_0x0103:
            r9.showEmpty()
            goto L_0x012b
        L_0x0107:
            r0 = 200(0xc8, double:9.9E-322)
            if (r10 != 0) goto L_0x0116
            android.os.Handler r10 = r9.f1780m
            com.transsion.home.fragment.tab.h1 r11 = new com.transsion.home.fragment.tab.h1
            r11.<init>(r9)
            r10.postDelayed(r11, r0)
            goto L_0x012b
        L_0x0116:
            java.util.List r10 = r9.k2(r10)
            android.content.Context r11 = r9.getContext()
            com.transsion.home.preload.c.a(r11, r10)
            android.os.Handler r11 = r9.f1780m
            com.transsion.home.fragment.tab.i1 r2 = new com.transsion.home.fragment.tab.i1
            r2.<init>(r9, r10)
            r11.postDelayed(r2, r0)
        L_0x012b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingFragment.r2(com.transsion.home.bean.TrendingRespData, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void s1(TrendingFragment trendingFragment, DefaultView defaultView, View view) {
        Z1(trendingFragment, false, 1, (Object) null);
        defaultView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void s2(TrendingFragment trendingFragment) {
        com.transsion.home.adapter.trending.b bVar = trendingFragment.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        bVar.h0().v();
    }

    private final void showEmpty() {
        hideProgress();
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        View emptyView = getEmptyView(requireContext);
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        bVar.Y0(emptyView);
    }

    private final void showProgress() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        m0 m0Var;
        ConstraintLayout constraintLayout;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (m0Var = zVar.f61571c) == null || (constraintLayout = m0Var.f61483h) == null)) {
            jg.c.k(constraintLayout);
        }
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (customSwipeRefreshLayout = zVar2.f61573e) != null) {
            customSwipeRefreshLayout.setEnabled(false);
        }
    }

    private final View t1(Context context) {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(context);
        this.f1789v = noNetworkBigView;
        noNetworkBigView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
        noNetworkBigView.retry(new m1(this));
        noNetworkBigView.goToSetting(new n1(this));
        r.a(getPageName());
        return noNetworkBigView;
    }

    /* access modifiers changed from: private */
    public static final void t2(TrendingFragment trendingFragment, List list) {
        if (trendingFragment.getContext() != null) {
            com.transsion.home.adapter.trending.b bVar = null;
            if (list.isEmpty()) {
                com.transsion.home.adapter.trending.b bVar2 = trendingFragment.f1778k;
                if (bVar2 == null) {
                    Intrinsics.z("mAdapter");
                    bVar2 = null;
                }
                r6.f.u(bVar2.h0(), false, 1, (Object) null);
                return;
            }
            com.transsion.home.adapter.trending.b bVar3 = trendingFragment.f1778k;
            if (bVar3 == null) {
                Intrinsics.z("mAdapter");
                bVar3 = null;
            }
            bVar3.q(list);
            com.transsion.home.adapter.trending.b bVar4 = trendingFragment.f1778k;
            if (bVar4 == null) {
                Intrinsics.z("mAdapter");
                bVar4 = null;
            }
            if (bVar4.h0().r()) {
                com.transsion.home.adapter.trending.b bVar5 = trendingFragment.f1778k;
                if (bVar5 == null) {
                    Intrinsics.z("mAdapter");
                } else {
                    bVar = bVar5;
                }
                bVar.h0().s();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u1(TrendingFragment trendingFragment) {
        Z1(trendingFragment, false, 1, (Object) null);
        r.b(trendingFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v1(TrendingFragment trendingFragment) {
        r.c(trendingFragment.getPageName());
        return Unit.f74408a;
    }

    private final String w1() {
        return ay.a.f64482a.b();
    }

    private final IFissionProvider x1() {
        return (IFissionProvider) this.f1784q.getValue();
    }

    /* access modifiers changed from: private */
    public final float y1() {
        View view;
        z zVar = (z) getMViewBinding();
        if (zVar == null || (view = zVar.f61574f) == null) {
            return 0.0f;
        }
        return view.getAlpha();
    }

    private final HomePreferencesViewModel z1() {
        return (HomePreferencesViewModel) this.f1785r.getValue();
    }

    public final hl.c D1() {
        return this.f1779l;
    }

    /* renamed from: E1 */
    public z getViewBinding(LayoutInflater layoutInflater) {
        Boolean bool;
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type com.transsion.home.preload.MainXMLPreload");
        com.transsion.home.preload.b d11 = ((com.transsion.home.preload.a) activity).d();
        View view = null;
        if (d11 != null) {
            bool = Boolean.valueOf(d11.e());
        } else {
            bool = null;
        }
        if (d11 != null) {
            view = d11.f();
        }
        if (view == null || !Intrinsics.c(bool, Boolean.FALSE)) {
            z c11 = z.c(layoutInflater);
            Intrinsics.g(c11, "inflate(...)");
            return c11;
        }
        a.C0299a.f(lg.a.f27369a, "MainXMLPreload", "postlist root ", false, 4, (Object) null);
        z a11 = z.a(view);
        Intrinsics.g(a11, "bind(...)");
        return a11;
    }

    public void c0() {
        String str;
        super.c0();
        BiddingListManager i02 = i0();
        if (i02 != null) {
            i02.C(true);
        }
        this.f1775h = "1";
        Context context = getContext();
        if (context != null) {
            PreloadTrendingData a11 = PreloadTrendingData.f1831n.a();
            MainOperateData mainOperateData = this.f1782o;
            if (mainOperateData == null || (str = mainOperateData.getVersion()) == null) {
                str = "";
            }
            if (!a11.X(context, str)) {
                hideProgress();
            }
        }
    }

    public RecyclerView f0() {
        z zVar = (z) getMViewBinding();
        if (zVar != null) {
            return zVar.f61572d;
        }
        return null;
    }

    public String g0() {
        return w1();
    }

    public final void h2() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        RecyclerView recyclerView;
        if (isAdded()) {
            z zVar = (z) getMViewBinding();
            if (!(zVar == null || (recyclerView = zVar.f61572d) == null)) {
                recyclerView.scrollToPosition(0);
            }
            z zVar2 = (z) getMViewBinding();
            if (zVar2 != null && (customSwipeRefreshLayout = zVar2.f61573e) != null) {
                customSwipeRefreshLayout.post(new r1(this));
            }
        }
    }

    public void initView(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        View view2;
        ViewGroup.LayoutParams layoutParams3;
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        TrendingViewModel trendingViewModel = this.f1777j;
        if (trendingViewModel != null) {
            trendingViewModel.N(getPageName());
        }
        M1();
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.l("trending_list");
        initViewModel();
        appStartReport.l("trending_vm");
        setNetListener(new h(this));
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (recyclerView = zVar.f61572d) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnPreDrawListener(new i(this));
        }
        this.f1787t = registerForActivityResult(new f.h(), new u0(this));
        g1();
        this.f1781n = h0();
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (view2 = zVar2.f61574f) == null || (layoutParams3 = view2.getLayoutParams()) == null)) {
            layoutParams3.height = this.f1781n;
        }
        z zVar3 = (z) getMViewBinding();
        if (zVar3 == null || (customSwipeRefreshLayout2 = zVar3.f61573e) == null) {
            layoutParams = null;
        } else {
            layoutParams = customSwipeRefreshLayout2.getLayoutParams();
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            layoutParams2.topMargin = this.f1781n;
            z zVar4 = (z) getMViewBinding();
            if (!(zVar4 == null || (customSwipeRefreshLayout = zVar4.f61573e) == null)) {
                customSwipeRefreshLayout.setLayoutParams(layoutParams2);
            }
        }
        if (bundle != null && bundle.getBoolean("operate_items", false)) {
            a.C0299a.f(lg.a.f27369a, "lgx", "get save instance", false, 4, (Object) null);
            List L = PreloadTrendingData.f1831n.a().L();
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            bVar.n1(L);
            q1(this, J1(L), 0, 2, (Object) null);
        }
        initAd();
        appStartReport.l("trending_view_init");
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        String str;
        RecyclerView recyclerView;
        int i12 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "wrapperNativeManager");
        if (biddingNativeManager2 != null) {
            OperateItem operateItem = new OperateItem((String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, Integer.MAX_VALUE, (DefaultConstructorMarker) null);
            operateItem.setNonAdDelegate(biddingNativeManager2);
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            com.transsion.home.adapter.trending.b bVar2 = null;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            int size = bVar.getData().size();
            com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
            if (bVar3 == null) {
                Intrinsics.z("mAdapter");
                bVar3 = null;
            }
            if (bVar3.T1()) {
                if (1 <= i12 && i12 < size) {
                    com.transsion.home.adapter.trending.b bVar4 = this.f1778k;
                    if (bVar4 == null) {
                        Intrinsics.z("mAdapter");
                    } else {
                        bVar2 = bVar4;
                    }
                    if (!Intrinsics.c(((OperateItem) bVar2.getData().get(i12)).getType(), PostItemType.SUBJECT.getValue())) {
                        str = PostItemType.TRENDING_NATIVE_AD.getValue();
                    }
                }
                str = PostItemType.SUBJECT.getValue();
            } else {
                str = PostItemType.TRENDING_NATIVE_AD.getValue();
            }
            operateItem.setType(str);
            if (Intrinsics.c(operateItem.getType(), PostItemType.SUBJECT.getValue())) {
                BiddingListManager i02 = i0();
                if (i02 != null) {
                    i02.C(false);
                    return;
                }
                return;
            }
            z zVar = (z) getMViewBinding();
            if (zVar != null && (recyclerView = zVar.f61572d) != null) {
                recyclerView.post(new b1(i12, size, this, operateItem));
            }
        }
    }

    public void lazyLoadData() {
        boolean z10;
        List<OperateItem> items;
        MainOperateData mainOperateData = this.f1782o;
        if (mainOperateData == null || (items = mainOperateData.getItems()) == null || !(!items.isEmpty())) {
            a.C0299a aVar = lg.a.f27369a;
            if (this.f1782o == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            aVar.c("PreloadTrending", "lazyLoadData " + z10 + " " + bVar.getData().size(), true);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("load1 fragment:");
            sb2.append(this);
            a.C0299a.f(aVar, "lgx", sb2.toString(), false, 4, (Object) null);
            Z1(this, false, 1, (Object) null);
        }
    }

    public void logResume() {
        super.logResume();
        IFissionProvider x12 = x1();
        if (x12 != null) {
            IFissionProvider.a.a(x12, false, 1, (Object) null);
        }
        IFissionProvider x13 = x1();
        if (x13 != null) {
            x13.c(false);
        }
        rm.e.f2496a.h();
    }

    public final void m2() {
        BaseActivity baseActivity;
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.setStateCallback(new q1(this));
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        com.transsion.home.adapter.trending.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        if (bVar.T1()) {
            com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
            if (bVar3 == null) {
                Intrinsics.z("mAdapter");
            } else {
                bVar2 = bVar3;
            }
            bVar2.notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle bundle) {
        HashMap g11;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            g11.put("onCreate", "true");
        }
        AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.TRENDING_CREATE, 0, 2, (DefaultConstructorMarker) null));
        super.onCreate(bundle);
        this.f1777j = (TrendingViewModel) new v0((y0) this).a(TrendingViewModel.class);
        m2();
    }

    public void onDestroy() {
        super.onDestroy();
        this.f1780m.removeCallbacksAndMessages((Object) null);
        rl.c.f63044a.a();
        BannerADDataHelper.f53774a.j();
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            h1();
        }
        if (isResumed()) {
            if (z10) {
                logPause();
                n1();
            } else {
                logResume();
                a2();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onPause() {
        super.onPause();
        n1();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        Integer num;
        HashMap g11;
        super.onResume();
        a.C0299a aVar = lg.a.f27369a;
        View view = this.f1789v;
        if (view != null) {
            num = Integer.valueOf(view.getVisibility());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "TrendingFragment", "visible = " + num + "  " + this, false, 4, (Object) null);
        View view2 = this.f1789v;
        if (view2 != null && view2.getVisibility() == 0 && m.f34545a.e()) {
            com.transsion.home.adapter.trending.b bVar = this.f1778k;
            if (bVar == null) {
                Intrinsics.z("mAdapter");
                bVar = null;
            }
            if (bVar.getData().size() < 2) {
                Z1(this, false, 1, (Object) null);
            }
        }
        k.p((String) null, this, "visible=" + isVisible(), 1, (Object) null);
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            g11.put("scrollPosition", "0");
        }
        if (!this.f1793z) {
            c2();
            a2();
            this.f1793z = true;
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        com.transsion.home.adapter.trending.b bVar = this.f1778k;
        com.transsion.home.adapter.trending.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.z("mAdapter");
            bVar = null;
        }
        if (bVar.getData().size() > 0) {
            PreloadTrendingData a11 = PreloadTrendingData.f1831n.a();
            com.transsion.home.adapter.trending.b bVar3 = this.f1778k;
            if (bVar3 == null) {
                Intrinsics.z("mAdapter");
            } else {
                bVar2 = bVar3;
            }
            a11.b0(bVar2.getData());
            bundle.putBoolean("operate_items", true);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.TRENDING_RENDER, 0, 2, (DefaultConstructorMarker) null));
    }

    public void p0() {
        RecyclerView recyclerView;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (recyclerView = zVar.f61572d) != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }
}
