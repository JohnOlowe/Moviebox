package com.transsion.shorttv._channel.ui.fragment;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.net.Network;
import android.net.NetworkCapabilities;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.model.ShortTvChannel;
import com.transsion.shorttv._channel.model.ShortTvFilterItems;
import com.transsion.shorttv._channel.model.ShortTvItem;
import com.transsion.shorttv._channel.model.ShortTvLayoutStyle;
import com.transsion.shorttv._channel.model.ShortTvMovieBean;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import com.transsion.shorttv._channel.model.ShortTvRefreshBaseDto;
import com.transsion.shorttv._channel.ui.ShortTvOffsetGridLayoutManager;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.Trailer;
import hj.i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import ms.a0;
import ms.d0;
import nh.m;
import org.json.JSONObject;
import qr.g;
import qr.h;
import qr.j;
import qr.k;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 £\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002¤\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J!\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0004J7\u0010#\u001a\u00020\t2&\u0010\"\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010 j\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u0001`!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0004J\u0019\u0010(\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0*H\u0002¢\u0006\u0004\b,\u0010-J7\u00100\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010*2\u0006\u0010/\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010/\u001a\u00020\u001cH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u0010\u0004J\u0019\u0010;\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b;\u0010)J\u0019\u0010<\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b<\u0010)J\u000f\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0018H\u0002¢\u0006\u0004\bC\u0010?J\u0017\u0010E\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u001cH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u000fH\u0002¢\u0006\u0004\bH\u0010\u0011J\u000f\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010\u0004J\u0017\u0010L\u001a\u00020\u00022\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u000fH\u0016¢\u0006\u0004\bN\u0010\u0011J\u000f\u0010O\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010\u0004J\u0019\u0010P\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bR\u0010\u000bJ\u001f\u0010W\u001a\u00020\t2\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020\t2\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010_\u001a\u00020\t*\u00020]2\u0006\u0010^\u001a\u00020\u001c¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\tH\u0016¢\u0006\u0004\ba\u0010\u0004J\u000f\u0010b\u001a\u00020\tH\u0016¢\u0006\u0004\bb\u0010\u0004J\u000f\u0010c\u001a\u00020\tH\u0016¢\u0006\u0004\bc\u0010\u0004J\u000f\u0010d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bd\u0010\u001eJ\u000f\u0010e\u001a\u00020\tH\u0016¢\u0006\u0004\be\u0010\u0004J\u0017\u0010g\u001a\u00020\t2\u0006\u0010f\u001a\u00020\u001cH\u0016¢\u0006\u0004\bg\u0010FJ\u000f\u0010h\u001a\u00020\tH\u0016¢\u0006\u0004\bh\u0010\u0004J\u000f\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\tH\u0016¢\u0006\u0004\bl\u0010\u0004J\r\u0010m\u001a\u00020\u000f¢\u0006\u0004\bm\u0010\u0011R\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010x\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zRq\u0010\u0001\u001aZ\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0 j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`!0 j,\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0 j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`!`!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010wR\u001a\u0010 \u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010wR\u001a\u0010¢\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010w¨\u0006¥\u0001"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/fragment/ShortTvMovieFragment;", "Lcom/transsion/shorttv/base/fragment/PageStatusFragment;", "Lms/a0;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initScrollListener", "T0", "U0", "", "H0", "()Ljava/lang/String;", "R0", "channelId", "", "Lcom/transsion/shorttv/_channel/model/ShortTvItem;", "G0", "(Ljava/lang/String;)Ljava/util/List;", "", "position", "C0", "(I)V", "", "O0", "()Z", "h1", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "selectItems", "p1", "(Ljava/util/HashMap;)V", "loadData", "k1", "loadMore", "f1", "(Ljava/lang/String;)V", "", "selectedMap", "e1", "(Ljava/util/Map;)V", "selectedItems", "isRefresh", "E0", "(Ljava/lang/String;Ljava/util/Map;Z)V", "Lcom/transsion/shorttv/_channel/model/ShortTvMovieBean;", "movieBean", "n1", "(Lcom/transsion/shorttv/_channel/model/ShortTvMovieBean;Z)V", "startLoading", "hideLoading", "j1", "P0", "string", "l1", "D0", "Q0", "L0", "()I", "Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "I0", "(Ljava/lang/String;)Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "J0", "show", "g1", "(Z)V", "S0", "K0", "F0", "Landroid/view/LayoutInflater;", "inflater", "N0", "(Landroid/view/LayoutInflater;)Lms/a0;", "getPageStateLayoutTitle", "initViewData", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/google/android/material/tabs/TabLayout$Tab;", "selected", "i1", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "initViewModel", "initListener", "retryLoadData", "isShowPageStateLayoutTitle", "onResume", "hidden", "onHiddenChanged", "onPause", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroyView", "M0", "Lcom/transsion/shorttv/_channel/ui/adapter/c;", "i", "Lcom/transsion/shorttv/_channel/ui/adapter/c;", "mAdapter", "Lcom/transsion/shorttv/_channel/ui/viewmodel/ShortTvMovieViewModel;", "j", "Lcom/transsion/shorttv/_channel/ui/viewmodel/ShortTvMovieViewModel;", "mMovieModel", "k", "Landroid/view/View;", "header", "l", "I", "mPage", "Lcom/transsion/shorttv/_channel/model/ShortTvFilterItems;", "m", "Lcom/transsion/shorttv/_channel/model/ShortTvFilterItems;", "mFilterItems", "n", "Ljava/lang/String;", "mChannelId", "o", "mDeeplinkChannelId", "p", "mFilterJson", "q", "mPerPage", "r", "Ljava/util/HashMap;", "mSubjectTypeMap", "Lcom/transsion/shorttv/_channel/ui/widget/ShortTvPopupFilterView;", "s", "Lcom/transsion/shorttv/_channel/ui/widget/ShortTvPopupFilterView;", "mFilterView", "", "t", "J", "startShowTime", "u", "mPageFrom", "Lxr/b;", "v", "Lxr/b;", "mExposureHelper", "w", "Ljava/util/Map;", "mLatestSelectItems", "x", "mNoNetworkView", "y", "mLoadingView", "z", "mNoResultView", "A", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvMovieFragment extends PageStatusFragment<a0> {
    public static final a A = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public com.transsion.shorttv._channel.ui.adapter.c f64802i;

    /* renamed from: j  reason: collision with root package name */
    private ShortTvMovieViewModel f64803j;

    /* renamed from: k  reason: collision with root package name */
    private View f64804k;

    /* renamed from: l  reason: collision with root package name */
    private int f64805l = 1;

    /* renamed from: m  reason: collision with root package name */
    private ShortTvFilterItems f64806m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f64807n;

    /* renamed from: o  reason: collision with root package name */
    private String f64808o;

    /* renamed from: p  reason: collision with root package name */
    private String f64809p;

    /* renamed from: q  reason: collision with root package name */
    private int f64810q = 12;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public HashMap f64811r = new HashMap();

    /* renamed from: s  reason: collision with root package name */
    private ShortTvPopupFilterView f64812s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public long f64813t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f64814u = i.f61672a.i();
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public xr.b f64815v;

    /* renamed from: w  reason: collision with root package name */
    private Map f64816w;

    /* renamed from: x  reason: collision with root package name */
    private View f64817x;

    /* renamed from: y  reason: collision with root package name */
    private View f64818y;

    /* renamed from: z  reason: collision with root package name */
    private View f64819z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTvMovieFragment a(boolean z10, String str) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("hide_header_bg", z10);
            bundle.putString("filter_json", str);
            ShortTvMovieFragment shortTvMovieFragment = new ShortTvMovieFragment();
            shortTvMovieFragment.setArguments(bundle);
            return shortTvMovieFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvMovieFragment f64820a;

        b(ShortTvMovieFragment shortTvMovieFragment) {
            this.f64820a = shortTvMovieFragment;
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
                this.f64820a.i1(tab, true);
            }
            this.f64820a.f64813t = SystemClock.elapsedRealtime();
            ShortTvMovieFragment shortTvMovieFragment = this.f64820a;
            shortTvMovieFragment.f64814u = shortTvMovieFragment.M0();
            if (tab != null) {
                this.f64820a.C0(tab.getPosition());
                tr.b.e(this.f64820a.f64814u, this.f64820a.f64814u, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                xr.b u02 = this.f64820a.f64815v;
                if (u02 != null) {
                    u02.e();
                }
                ShortTvMovieFragment shortTvMovieFragment2 = this.f64820a;
                shortTvMovieFragment2.f1(shortTvMovieFragment2.f64807n);
                ShortTvMovieFragment shortTvMovieFragment3 = this.f64820a;
                shortTvMovieFragment3.p1((HashMap) shortTvMovieFragment3.f64811r.get(this.f64820a.f64807n));
                a0 a0Var = (a0) this.f64820a.getMViewBinding();
                if (a0Var != null && (recyclerView = a0Var.f75702c) != null) {
                    recyclerView.scrollToPosition(0);
                }
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            Integer num;
            if (tab != null) {
                this.f64820a.i1(tab, false);
            }
            tr.b.f(this.f64820a.M0(), this.f64820a.f64814u, String.valueOf(SystemClock.elapsedRealtime() - this.f64820a.f64813t));
            a.C0299a aVar = lg.a.f27369a;
            if (tab != null) {
                num = Integer.valueOf(tab.getPosition());
            } else {
                num = null;
            }
            a.C0299a.f(aVar, "MovieFragment", "unselected tab " + num, false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c implements xr.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvMovieFragment f64821a;

        c(ShortTvMovieFragment shortTvMovieFragment) {
            this.f64821a = shortTvMovieFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            ShortTvMovieItem shortTvMovieItem;
            String str;
            String ops;
            com.transsion.shorttv._channel.ui.adapter.c s02 = this.f64821a.f64802i;
            if (s02 != null && (data = s02.getData()) != null) {
                int size = data.size();
                ShortTvMovieFragment shortTvMovieFragment = this.f64821a;
                if (i11 < size) {
                    com.transsion.shorttv._channel.ui.adapter.c s03 = shortTvMovieFragment.f64802i;
                    Boolean bool = null;
                    if (s03 != null) {
                        shortTvMovieItem = (ShortTvMovieItem) s03.getItem(i11);
                    } else {
                        shortTvMovieItem = null;
                    }
                    HashMap hashMap = new HashMap();
                    String str2 = "";
                    if (shortTvMovieItem == null || (str = shortTvMovieItem.getSubjectId()) == null) {
                        str = str2;
                    }
                    hashMap.put("subject_id", str);
                    if (shortTvMovieItem != null) {
                        bool = shortTvMovieItem.getHasResource();
                    }
                    hashMap.put("has_resource", String.valueOf(bool));
                    hashMap.put("sequence", String.valueOf(i11));
                    if (!(shortTvMovieItem == null || (ops = shortTvMovieItem.getOps()) == null)) {
                        str2 = ops;
                    }
                    hashMap.put("ops", str2);
                    hashMap.put("filter_name", shortTvMovieFragment.H0());
                    hashMap.put("browse_duration", String.valueOf(j11));
                    i.f61672a.D(shortTvMovieFragment.M0(), hashMap);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(ShortTvMovieItem shortTvMovieItem, ShortTvMovieItem shortTvMovieItem2) {
            Intrinsics.h(shortTvMovieItem, "oldItem");
            Intrinsics.h(shortTvMovieItem2, "newItem");
            return Intrinsics.c(shortTvMovieItem.getSubjectId(), shortTvMovieItem2.getSubjectId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(ShortTvMovieItem shortTvMovieItem, ShortTvMovieItem shortTvMovieItem2) {
            Intrinsics.h(shortTvMovieItem, "oldItem");
            Intrinsics.h(shortTvMovieItem2, "newItem");
            return Intrinsics.c(shortTvMovieItem.getSubjectType(), shortTvMovieItem2.getSubjectType());
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int[] f64822a;

        /* renamed from: b  reason: collision with root package name */
        private int f64823b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ShortTvMovieFragment f64824c;

        e(ShortTvMovieFragment shortTvMovieFragment) {
            this.f64824c = shortTvMovieFragment;
        }

        private final void d(RecyclerView recyclerView) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                if (this.f64822a == null) {
                    this.f64822a = new int[((StaggeredGridLayoutManager) layoutManager).Q()];
                }
                ((StaggeredGridLayoutManager) layoutManager).E(this.f64822a);
                this.f64823b = e(this.f64822a);
            } else if (layoutManager instanceof GridLayoutManager) {
                this.f64823b = ((GridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            } else if (layoutManager instanceof LinearLayoutManager) {
                this.f64823b = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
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
            com.transsion.shorttv._channel.ui.adapter.c s02;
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
            if (i11 == 0 && i12 > 0 && this.f64823b >= i13 - 1) {
                com.transsion.shorttv._channel.ui.adapter.c s03 = this.f64824c.f64802i;
                if (s03 == null || (h03 = s03.h0()) == null) {
                    loadMoreStatus = null;
                } else {
                    loadMoreStatus = h03.i();
                }
                if (loadMoreStatus == LoadMoreStatus.Fail && (s02 = this.f64824c.f64802i) != null && (h02 = s02.h0()) != null) {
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
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64825a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64825a = function1;
        }

        public final Function a() {
            return this.f64825a;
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
            this.f64825a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void C0(int i11) {
        int i12;
        String str;
        RecyclerView recyclerView;
        List<ShortTvChannel> typeList;
        ShortTvChannel shortTvChannel;
        List<ShortTvChannel> typeList2;
        ShortTvFilterItems shortTvFilterItems = this.f64806m;
        if (shortTvFilterItems == null || (typeList2 = shortTvFilterItems.getTypeList()) == null) {
            i12 = -1;
        } else {
            i12 = typeList2.size();
        }
        if (i11 >= 0 && i11 < i12) {
            RecyclerView.m mVar = null;
            if (O0()) {
                str = this.f64808o;
            } else {
                ShortTvFilterItems shortTvFilterItems2 = this.f64806m;
                if (shortTvFilterItems2 == null || (typeList = shortTvFilterItems2.getTypeList()) == null || (shortTvChannel = typeList.get(i11)) == null) {
                    str = null;
                } else {
                    str = shortTvChannel.getChannelId();
                }
            }
            this.f64807n = str;
            this.f64808o = null;
            View view = this.f64804k;
            if (view != null) {
                a0 a0Var = (a0) getMViewBinding();
                if (!(a0Var == null || (recyclerView = a0Var.f75702c) == null)) {
                    mVar = recyclerView.getLayoutManager();
                }
                if (mVar instanceof ShortTvOffsetGridLayoutManager) {
                    ShortTvOffsetGridLayoutManager shortTvOffsetGridLayoutManager = (ShortTvOffsetGridLayoutManager) mVar;
                    if (shortTvOffsetGridLayoutManager.U() == L0()) {
                        a.C0299a.f(lg.a.f27369a, "MovieFragment", "span count is same " + shortTvOffsetGridLayoutManager.U(), false, 4, (Object) null);
                        return;
                    }
                }
                U0();
                ViewParent parent = view.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(view);
                }
                com.transsion.shorttv._channel.ui.adapter.c cVar = this.f64802i;
                if (cVar != null) {
                    BaseQuickAdapter.y(cVar, view, 0, 0, 6, (Object) null);
                }
                j1();
            }
        }
    }

    private final void D0(String str) {
        HashMap hashMap = (HashMap) this.f64811r.get(str);
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    private final void E0(String str, Map map, boolean z10) {
        ShortTvMovieViewModel shortTvMovieViewModel = this.f64803j;
        if (shortTvMovieViewModel != null) {
            int i11 = this.f64805l;
            this.f64805l = i11 + 1;
            shortTvMovieViewModel.k(i11, this.f64810q, str, map, z10);
        }
        this.f64816w = map;
    }

    private final void F0() {
        this.f64805l = 1;
        String str = this.f64807n;
        E0(str, (Map) this.f64811r.get(str), true);
        xr.b bVar = this.f64815v;
        if (bVar != null) {
            bVar.e();
        }
    }

    private final List G0(String str) {
        List<ShortTvChannel> typeList;
        ShortTvFilterItems shortTvFilterItems = this.f64806m;
        if (shortTvFilterItems == null || (typeList = shortTvFilterItems.getTypeList()) == null) {
            return null;
        }
        for (ShortTvChannel shortTvChannel : typeList) {
            if (Intrinsics.c(shortTvChannel.getChannelId(), str)) {
                return shortTvChannel.getItems();
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final String H0() {
        String str;
        HashMap hashMap = (HashMap) this.f64811r.get(this.f64807n);
        if (hashMap == null || (str = (String) hashMap.get("sort")) == null) {
            str = "";
        }
        return "filter_" + str;
    }

    private final ShortTvLayoutStyle I0(String str) {
        List<ShortTvChannel> typeList;
        ShortTvFilterItems shortTvFilterItems = this.f64806m;
        if (shortTvFilterItems == null || (typeList = shortTvFilterItems.getTypeList()) == null) {
            return null;
        }
        for (ShortTvChannel shortTvChannel : typeList) {
            if (Intrinsics.c(shortTvChannel.getChannelId(), str)) {
                return shortTvChannel.getStyle();
            }
        }
        return null;
    }

    private final int J0() {
        return R$layout.short_tv_home_empty_view_loading;
    }

    private final String K0() {
        return "movie_filter_page";
    }

    private final int L0() {
        ShortTvLayoutStyle I0 = I0(this.f64807n);
        int i11 = 1;
        if (I0 != null) {
            int colNum = I0.getColNum();
            FragmentActivity activity = getActivity();
            if (activity == null || !ds.a.a(activity)) {
                i11 = 0;
            }
            return colNum + i11;
        } else if (Intrinsics.c(this.f64807n, "5") || Intrinsics.c(this.f64807n, PrepareException.ERROR_NO_URL) || Intrinsics.c(this.f64807n, "1003") || Intrinsics.c(this.f64807n, "1004")) {
            return 2;
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || !ds.a.a(activity2)) {
                return 3;
            }
            return 4;
        }
    }

    private final boolean O0() {
        ShortTvFilterItems shortTvFilterItems;
        List<ShortTvChannel> typeList;
        String str = this.f64808o;
        if (!(str == null || str.length() == 0 || (shortTvFilterItems = this.f64806m) == null || (typeList = shortTvFilterItems.getTypeList()) == null)) {
            for (ShortTvChannel channelId : typeList) {
                if (Intrinsics.c(channelId.getChannelId(), this.f64808o)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void P0() {
        View view = this.f64818y;
        if (view != null) {
            yr.b.b(view);
        }
    }

    private final void Q0() {
        View view = this.f64819z;
        if (view != null) {
            yr.b.b(view);
        }
    }

    private final void R0() {
        int i11;
        TabLayout tabLayout;
        List<ShortTvChannel> typeList;
        d0 d0Var;
        d0 d0Var2;
        List<ShortTvChannel> typeList2;
        ShortTvFilterItems shortTvFilterItems = this.f64806m;
        int i12 = 0;
        if (shortTvFilterItems == null || (typeList2 = shortTvFilterItems.getTypeList()) == null) {
            i11 = 0;
        } else {
            i11 = typeList2.size();
        }
        if (i11 > 0) {
            a0 a0Var = (a0) getMViewBinding();
            ConstraintLayout constraintLayout = null;
            if (a0Var == null || (d0Var2 = a0Var.f75701b) == null) {
                tabLayout = null;
            } else {
                tabLayout = d0Var2.f75760d;
            }
            a0 a0Var2 = (a0) getMViewBinding();
            if (!(a0Var2 == null || (d0Var = a0Var2.f75701b) == null)) {
                constraintLayout = d0Var.f75759c;
            }
            if (i11 == 1) {
                if (constraintLayout != null) {
                    yr.b.b(constraintLayout);
                }
                f1(this.f64807n);
                p1((HashMap) this.f64811r.get(this.f64807n));
                return;
            }
            if (constraintLayout != null) {
                yr.b.e(constraintLayout);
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
            ShortTvFilterItems shortTvFilterItems2 = this.f64806m;
            if (shortTvFilterItems2 != null && (typeList = shortTvFilterItems2.getTypeList()) != null) {
                for (Object next : typeList) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    ShortTvChannel shortTvChannel = (ShortTvChannel) next;
                    if (tabLayout != null) {
                        tabLayout.addTab(tabLayout.newTab().setText((CharSequence) shortTvChannel.getChannelName()), Intrinsics.c(shortTvChannel.getChannelId(), this.f64807n));
                    }
                    i12 = i13;
                }
            }
        }
    }

    private final void S0() {
        RecyclerView recyclerView;
        if (this.f64815v == null) {
            xr.b bVar = new xr.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
            a0 a0Var = (a0) getMViewBinding();
            if (!(a0Var == null || (recyclerView = a0Var.f75702c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f64815v = bVar;
        }
    }

    private final void T0() {
        List<ShortTvChannel> typeList;
        this.f64811r.clear();
        ShortTvFilterItems shortTvFilterItems = this.f64806m;
        if (shortTvFilterItems != null && (typeList = shortTvFilterItems.getTypeList()) != null) {
            for (ShortTvChannel channelId : typeList) {
                this.f64811r.put(channelId.getChannelId(), new HashMap());
            }
        }
    }

    private final void U0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        a0 a0Var;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        int L0 = L0();
        ShortTvOffsetGridLayoutManager shortTvOffsetGridLayoutManager = new ShortTvOffsetGridLayoutManager(getContext(), L0, 1, false);
        a0 a0Var2 = (a0) getMViewBinding();
        if (!(a0Var2 == null || (recyclerView4 = a0Var2.f75702c) == null)) {
            recyclerView4.setLayoutManager(shortTvOffsetGridLayoutManager);
        }
        com.transsion.shorttv._channel.ui.adapter.c cVar = new com.transsion.shorttv._channel.ui.adapter.c(new ArrayList(), this.f64815v, I0(this.f64807n), L0);
        cVar.h0().z(true);
        cVar.h0().y(true);
        cVar.h0().D(new j(this));
        cVar.R0(new d());
        cVar.w1(new k(this));
        this.f64802i = cVar;
        a0 a0Var3 = (a0) getMViewBinding();
        if (!(a0Var3 == null || (recyclerView2 = a0Var3.f75702c) == null || recyclerView2.getItemDecorationCount() >= 2 || (a0Var = (a0) getMViewBinding()) == null || (recyclerView3 = a0Var.f75702c) == null)) {
            recyclerView3.addItemDecoration(new or.b(com.blankj.utilcode.util.a0.a(4.0f), com.blankj.utilcode.util.a0.a(4.0f), com.blankj.utilcode.util.a0.a(16.0f), com.blankj.utilcode.util.a0.a(16.0f)));
        }
        a0 a0Var4 = (a0) getMViewBinding();
        if (a0Var4 != null && (recyclerView = a0Var4.f75702c) != null) {
            recyclerView.setAdapter(this.f64802i);
        }
    }

    /* access modifiers changed from: private */
    public static final void V0(ShortTvMovieFragment shortTvMovieFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        BaseQuickAdapter baseQuickAdapter2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter2, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter2.getItem(i11);
        if (item instanceof ShortTvMovieItem) {
            ShortTvMovieItem shortTvMovieItem = (ShortTvMovieItem) item;
            String subjectId = shortTvMovieItem.getSubjectId();
            if (subjectId != null) {
                tr.b.c(new Subject(subjectId, shortTvMovieItem.getSubjectType(), shortTvMovieItem.getTitle(), (String) null, (Cover) null, (String) null, shortTvMovieItem.getDescription(), (String) null, (Integer) null, shortTvMovieItem.getGenre(), (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, shortTvMovieItem.getOps(), (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, shortTvMovieItem.getPlayUrl(), 0, 0, (List) null, 0, (SkuInfo) null, 0, (Set) null, -524872, 1069547519, (DefaultConstructorMarker) null));
            }
            HashMap hashMap = new HashMap();
            String subjectId2 = shortTvMovieItem.getSubjectId();
            String str = "";
            if (subjectId2 == null) {
                subjectId2 = str;
            }
            hashMap.put("subject_id", subjectId2);
            hashMap.put("sequence", String.valueOf(i11));
            String ops = shortTvMovieItem.getOps();
            if (ops != null) {
                str = ops;
            }
            hashMap.put("ops", str);
            hashMap.put("filter_name", shortTvMovieFragment.H0());
            i.f61672a.p(shortTvMovieFragment.M0(), hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(ShortTvMovieFragment shortTvMovieFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            shortTvMovieFragment.loadMore();
            return;
        }
        fs.b.f73077a.d(R$string.short_tv_no_network_toast);
        a0 a0Var = (a0) shortTvMovieFragment.getMViewBinding();
        if (a0Var != null && (recyclerView = a0Var.f75702c) != null) {
            recyclerView.postDelayed(new qr.b(shortTvMovieFragment), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(ShortTvMovieFragment shortTvMovieFragment) {
        r6.f h02;
        com.transsion.shorttv._channel.ui.adapter.c cVar = shortTvMovieFragment.f64802i;
        if (cVar != null && (h02 = cVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(ShortTvMovieFragment shortTvMovieFragment) {
        shortTvMovieFragment.F0();
    }

    /* access modifiers changed from: private */
    public static final void Z0(ShortTvMovieFragment shortTvMovieFragment) {
        shortTvMovieFragment.loadData();
    }

    /* access modifiers changed from: private */
    public static final Unit a1(ShortTvMovieFragment shortTvMovieFragment, BaseDto baseDto) {
        SwipeRefreshLayout swipeRefreshLayout;
        if (baseDto == null) {
            return Unit.f74408a;
        }
        if (!Intrinsics.c(baseDto.getCode(), "0")) {
            a0 a0Var = (a0) shortTvMovieFragment.getMViewBinding();
            if (!(a0Var == null || (swipeRefreshLayout = a0Var.f75706g) == null)) {
                swipeRefreshLayout.postDelayed(new h(shortTvMovieFragment), 200);
            }
            return Unit.f74408a;
        }
        shortTvMovieFragment.f64806m = (ShortTvFilterItems) baseDto.getData();
        shortTvMovieFragment.C0(0);
        shortTvMovieFragment.T0();
        shortTvMovieFragment.R0();
        com.transsion.shorttv._channel.ui.adapter.c cVar = shortTvMovieFragment.f64802i;
        if (cVar != null) {
            cVar.F1(shortTvMovieFragment.I0(shortTvMovieFragment.f64807n));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void b1(ShortTvMovieFragment shortTvMovieFragment) {
        shortTvMovieFragment.hideLoading();
        shortTvMovieFragment.k1();
    }

    /* access modifiers changed from: private */
    public static final Unit c1(ShortTvMovieFragment shortTvMovieFragment, ShortTvRefreshBaseDto shortTvRefreshBaseDto) {
        List<Object> data;
        r6.f h02;
        com.transsion.shorttv._channel.ui.adapter.c cVar;
        r6.f h03;
        SwipeRefreshLayout swipeRefreshLayout;
        a0 a0Var;
        SwipeRefreshLayout swipeRefreshLayout2;
        SwipeRefreshLayout swipeRefreshLayout3;
        if (shortTvRefreshBaseDto == null) {
            return Unit.f74408a;
        }
        a0 a0Var2 = (a0) shortTvMovieFragment.getMViewBinding();
        if (!(a0Var2 == null || (swipeRefreshLayout3 = a0Var2.f75706g) == null)) {
            swipeRefreshLayout3.setEnabled(true);
        }
        if (!Intrinsics.c(shortTvRefreshBaseDto.getCode(), "0")) {
            if (shortTvRefreshBaseDto.isRefresh()) {
                a0 a0Var3 = (a0) shortTvMovieFragment.getMViewBinding();
                if (!(a0Var3 == null || (swipeRefreshLayout = a0Var3.f75706g) == null || !swipeRefreshLayout.isRefreshing() || (a0Var = (a0) shortTvMovieFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = a0Var.f75706g) == null)) {
                    swipeRefreshLayout2.setRefreshing(false);
                }
            } else {
                com.transsion.shorttv._channel.ui.adapter.c cVar2 = shortTvMovieFragment.f64802i;
                if (!(cVar2 == null || (h02 = cVar2.h0()) == null || !h02.r() || (cVar = shortTvMovieFragment.f64802i) == null || (h03 = cVar.h0()) == null)) {
                    h03.v();
                }
            }
            com.transsion.shorttv._channel.ui.adapter.c cVar3 = shortTvMovieFragment.f64802i;
            if (cVar3 == null || (data = cVar3.getData()) == null || data.size() != 0) {
                if (!m.f34545a.e()) {
                    fs.b.f73077a.d(R$string.short_tv_no_network_toast);
                } else {
                    fs.b.f73077a.d(R$string.short_tv_str_ad_video_error_tips);
                }
                shortTvMovieFragment.P0();
                return Unit.f74408a;
            }
            if (!m.f34545a.e()) {
                shortTvMovieFragment.k1();
            } else {
                shortTvMovieFragment.l1(shortTvMovieFragment.getString(R$string.short_tv_no_network));
            }
            shortTvMovieFragment.P0();
            return Unit.f74408a;
        }
        hj.b logViewConfig = shortTvMovieFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        ShortTvMovieBean shortTvMovieBean = (ShortTvMovieBean) shortTvRefreshBaseDto.getData();
        if (shortTvMovieBean != null) {
            shortTvMovieFragment.n1(shortTvMovieBean, shortTvRefreshBaseDto.isRefresh());
            View view = shortTvMovieFragment.f64817x;
            if (view != null) {
                yr.b.b(view);
            }
        }
        shortTvMovieFragment.hideLoading();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(ShortTvMovieFragment shortTvMovieFragment, Map map) {
        Intrinsics.h(map, "it");
        shortTvMovieFragment.e1(map);
        tr.b.e(shortTvMovieFragment.M0(), map.toString(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        xr.b bVar = shortTvMovieFragment.f64815v;
        if (bVar != null) {
            bVar.e();
        }
        return Unit.f74408a;
    }

    private final void e1(Map map) {
        this.f64805l = 1;
        HashMap hashMap = (HashMap) this.f64811r.get(this.f64807n);
        if (hashMap != null) {
            hashMap.clear();
        }
        if (hashMap != null) {
            hashMap.putAll(map);
        }
        E0(this.f64807n, hashMap, true);
    }

    /* access modifiers changed from: private */
    public final void f1(String str) {
        List<ShortTvChannel> typeList;
        String str2;
        String str3;
        this.f64805l = 1;
        ShortTvFilterItems shortTvFilterItems = this.f64806m;
        if (shortTvFilterItems != null && (typeList = shortTvFilterItems.getTypeList()) != null) {
            for (ShortTvChannel shortTvChannel : typeList) {
                if (Intrinsics.c(shortTvChannel.getChannelId(), str)) {
                    HashMap hashMap = (HashMap) this.f64811r.get(str);
                    String str4 = this.f64809p;
                    if (str4 == null || str4.length() <= 0) {
                        List<ShortTvItem> items = shortTvChannel.getItems();
                        if (items != null) {
                            for (ShortTvItem shortTvItem : items) {
                                if (hashMap != null) {
                                    str2 = (String) hashMap.get(shortTvItem.getFilterType());
                                } else {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    if (shortTvItem.getRangeVals() != null) {
                                        String a11 = ShortTvPopupFilterView.Companion.a(shortTvItem.getRangeVals().getMinVal(), shortTvItem.getRangeVals().getMaxVal());
                                        if (hashMap != null) {
                                            hashMap.put(shortTvItem.getFilterType(), a11);
                                        }
                                    } else if (!shortTvItem.getFilterValsV2().isEmpty() && hashMap != null) {
                                        hashMap.put(shortTvItem.getFilterType(), shortTvItem.getFilterValsV2().get(0).getId());
                                    }
                                }
                            }
                        }
                    } else {
                        try {
                            String str5 = this.f64809p;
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
                            List<ShortTvItem> items2 = shortTvChannel.getItems();
                            if (items2 != null) {
                                for (ShortTvItem shortTvItem2 : items2) {
                                    if (hashMap != null) {
                                        str3 = (String) hashMap.get(shortTvItem2.getFilterType());
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 == null && hashMap != null) {
                                        hashMap.put(shortTvItem2.getFilterType(), shortTvItem2.getFilterValsV2().get(0).getId());
                                    }
                                }
                                Unit unit2 = Unit.f74408a;
                            }
                        }
                    }
                    this.f64809p = null;
                    E0(str, hashMap, true);
                }
            }
        }
    }

    private final void h1() {
        ShortTvPopupFilterView shortTvPopupFilterView = this.f64812s;
        if (shortTvPopupFilterView != null) {
            ShortTvPopupFilterView.initSelectData$default(shortTvPopupFilterView, G0(this.f64807n), (HashMap) null, 2, (Object) null);
        }
    }

    private final void hideLoading() {
        P0();
    }

    private final void initScrollListener() {
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        a0 a0Var = (a0) getMViewBinding();
        if (!(a0Var == null || (swipeRefreshLayout2 = a0Var.f75706g) == null)) {
            swipeRefreshLayout2.setEnabled(false);
        }
        a0 a0Var2 = (a0) getMViewBinding();
        if (!(a0Var2 == null || (swipeRefreshLayout = a0Var2.f75706g) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new qr.i(this));
        }
        a0 a0Var3 = (a0) getMViewBinding();
        if (a0Var3 != null && (recyclerView = a0Var3.f75702c) != null) {
            recyclerView.addOnScrollListener(new e(this));
        }
    }

    private final void initView(View view, Bundle bundle) {
        ShortTvPopupFilterView shortTvPopupFilterView;
        a0 a0Var;
        View view2;
        View view3;
        a0 a0Var2 = (a0) getMViewBinding();
        if (!(a0Var2 == null || (view3 = a0Var2.f75705f) == null)) {
            view3.getLayoutParams().height = com.blankj.utilcode.util.d.c();
        }
        Bundle arguments = getArguments();
        if (!(arguments == null || !arguments.getBoolean("hide_header_bg", false) || (a0Var = (a0) getMViewBinding()) == null || (view2 = a0Var.f75705f) == null)) {
            yr.b.b(view2);
        }
        this.f64803j = (ShortTvMovieViewModel) new v0((y0) this).a(ShortTvMovieViewModel.class);
        a0 a0Var3 = (a0) getMViewBinding();
        if (a0Var3 != null) {
            shortTvPopupFilterView = a0Var3.f75703d;
        } else {
            shortTvPopupFilterView = null;
        }
        this.f64812s = shortTvPopupFilterView;
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.short_tv_header_movie, (ViewGroup) null);
        this.f64804k = inflate;
        if (inflate != null) {
            S0();
            U0();
            initScrollListener();
            com.transsion.shorttv._channel.ui.adapter.c cVar = this.f64802i;
            if (cVar != null) {
                BaseQuickAdapter.y(cVar, inflate, 0, 0, 6, (Object) null);
            }
            initViewModel();
            inflate.post(new qr.e(this));
        }
    }

    private final void j1() {
        View view = this.f64804k;
        if (view != null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.loading_stub);
            if (viewStub != null) {
                viewStub.setLayoutResource(J0());
            }
            if (this.f64818y == null) {
                this.f64818y = viewStub.inflate();
            }
            View view2 = this.f64818y;
            if (view2 != null) {
                yr.b.e(view2);
            }
        }
    }

    private final void k1() {
        showNoNetworkView(false);
    }

    private final void l1(String str) {
        View view = this.f64804k;
        if (view != null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.no_result_stub);
            if (this.f64819z == null) {
                this.f64819z = viewStub.inflate();
            }
            View view2 = this.f64819z;
            if (view2 != null) {
                yr.b.e(view2);
                TextView textView = (TextView) view2.findViewById(R$id.tv_no_result);
                if (textView != null) {
                    textView.setText(str);
                }
                View findViewById = view2.findViewById(R$id.tv_reset);
                if (findViewById != null) {
                    findViewById.setOnClickListener(new g(this, view2));
                }
            }
        }
    }

    private final void loadData() {
        startLoading();
        ShortTvMovieViewModel shortTvMovieViewModel = this.f64803j;
        if (shortTvMovieViewModel != null) {
            shortTvMovieViewModel.h("v3");
        }
    }

    private final void loadMore() {
        String str = this.f64807n;
        E0(str, (Map) this.f64811r.get(str), false);
    }

    /* access modifiers changed from: private */
    public static final void m1(ShortTvMovieFragment shortTvMovieFragment, View view, View view2) {
        shortTvMovieFragment.D0(shortTvMovieFragment.f64807n);
        shortTvMovieFragment.f1(shortTvMovieFragment.f64807n);
        yr.b.b(view);
        shortTvMovieFragment.startLoading();
        shortTvMovieFragment.h1();
    }

    private final void n1(ShortTvMovieBean shortTvMovieBean, boolean z10) {
        int i11;
        boolean z11;
        com.transsion.shorttv._channel.ui.adapter.c cVar;
        r6.f h02;
        List<Object> list;
        r6.f h03;
        a0 a0Var;
        LinearLayout b11;
        r6.f h04;
        SwipeRefreshLayout swipeRefreshLayout;
        a0 a0Var2;
        SwipeRefreshLayout swipeRefreshLayout2;
        Integer perPage;
        if (shortTvMovieBean != null) {
            Pager pager = shortTvMovieBean.getPager();
            if (pager == null || (perPage = pager.getPerPage()) == null) {
                i11 = 10;
            } else {
                i11 = perPage.intValue();
            }
            this.f64810q = i11;
            if (z10) {
                a0 a0Var3 = (a0) getMViewBinding();
                if (!(a0Var3 == null || (swipeRefreshLayout = a0Var3.f75706g) == null || !swipeRefreshLayout.isRefreshing() || (a0Var2 = (a0) getMViewBinding()) == null || (swipeRefreshLayout2 = a0Var2.f75706g) == null)) {
                    swipeRefreshLayout2.setRefreshing(false);
                }
                com.transsion.shorttv._channel.ui.adapter.c cVar2 = this.f64802i;
                if (cVar2 != null) {
                    cVar2.n1(shortTvMovieBean.getItems());
                }
                List<ShortTvMovieItem> items = shortTvMovieBean.getItems();
                if (items == null || !items.isEmpty()) {
                    Q0();
                } else {
                    l1(getString(R$string.short_tv_no_filter_result));
                }
            } else {
                com.transsion.shorttv._channel.ui.adapter.c cVar3 = this.f64802i;
                if (cVar3 != null) {
                    list = cVar3.getData();
                } else {
                    list = null;
                }
                ArrayList arrayList = new ArrayList();
                List<ShortTvMovieItem> items2 = shortTvMovieBean.getItems();
                if (items2 == null) {
                    items2 = CollectionsKt.l();
                }
                if (list == null || !(!list.isEmpty())) {
                    arrayList.addAll(items2);
                } else {
                    for (ShortTvMovieItem next : items2) {
                        if (!list.contains(next)) {
                            arrayList.add(next);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    com.transsion.shorttv._channel.ui.adapter.c cVar4 = this.f64802i;
                    if (cVar4 != null && (h04 = cVar4.h0()) != null) {
                        r6.f.u(h04, false, 1, (Object) null);
                        return;
                    }
                    return;
                }
                com.transsion.shorttv._channel.ui.adapter.c cVar5 = this.f64802i;
                if (cVar5 != null) {
                    cVar5.q(arrayList);
                }
                com.transsion.shorttv._channel.ui.adapter.c cVar6 = this.f64802i;
                if (!(cVar6 == null || (h03 = cVar6.h0()) == null || !h03.r() || (a0Var = (a0) getMViewBinding()) == null || (b11 = a0Var.getRoot()) == null)) {
                    b11.postDelayed(new qr.f(this), 300);
                }
            }
            Pager pager2 = shortTvMovieBean.getPager();
            if (pager2 != null) {
                z11 = Intrinsics.c(pager2.getHasMore(), Boolean.FALSE);
            } else {
                z11 = false;
            }
            if (z11 && (cVar = this.f64802i) != null && (h02 = cVar.h0()) != null) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void o1(ShortTvMovieFragment shortTvMovieFragment) {
        r6.f h02;
        com.transsion.shorttv._channel.ui.adapter.c cVar = shortTvMovieFragment.f64802i;
        if (cVar != null && (h02 = cVar.h0()) != null) {
            h02.s();
        }
    }

    /* access modifiers changed from: private */
    public final void p1(HashMap hashMap) {
        ShortTvPopupFilterView shortTvPopupFilterView = this.f64812s;
        if (shortTvPopupFilterView != null) {
            shortTvPopupFilterView.initSelectData(G0(this.f64807n), hashMap);
        }
    }

    private final void startLoading() {
        j1();
    }

    public final String M0() {
        return "movie_filter_page";
    }

    /* renamed from: N0 */
    public a0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        a0 c11 = a0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void i1(TabLayout.Tab tab, boolean z10) {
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

    public void initViewModel() {
        ShortTvMovieViewModel shortTvMovieViewModel = this.f64803j;
        if (shortTvMovieViewModel != null) {
            shortTvMovieViewModel.i().j(this, new f(new qr.a(this)));
            shortTvMovieViewModel.l().j(this, new f(new qr.c(this)));
            ShortTvPopupFilterView shortTvPopupFilterView = this.f64812s;
            if (shortTvPopupFilterView != null) {
                shortTvPopupFilterView.setOnFilterListener(new qr.d(this));
            }
        }
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(K0(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        com.transsion.shorttv._channel.ui.adapter.c cVar = this.f64802i;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        int i11;
        ShortTvMovieItem shortTvMovieItem;
        String str;
        r6.f h02;
        List<Object> data;
        List<Object> data2;
        List<Object> data3;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        if (isResumed()) {
            com.transsion.shorttv._channel.ui.adapter.c cVar = this.f64802i;
            if (cVar == null || (data3 = cVar.getData()) == null || !data3.isEmpty()) {
                com.transsion.shorttv._channel.ui.adapter.c cVar2 = this.f64802i;
                if (cVar2 == null || (data2 = cVar2.getData()) == null) {
                    i11 = 0;
                } else {
                    i11 = data2.size();
                }
                if (i11 > 0) {
                    com.transsion.shorttv._channel.ui.adapter.c cVar3 = this.f64802i;
                    Map<String, String> map = null;
                    if (cVar3 == null || (data = cVar3.getData()) == null) {
                        shortTvMovieItem = null;
                    } else {
                        shortTvMovieItem = (ShortTvMovieItem) data.get(i11 - 1);
                    }
                    String str2 = this.f64807n;
                    if (shortTvMovieItem != null) {
                        str = shortTvMovieItem.getChannelId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(str2, str)) {
                        Map map2 = this.f64816w;
                        if (shortTvMovieItem != null) {
                            map = shortTvMovieItem.getSelectItems();
                        }
                        if (Intrinsics.c(map2, map)) {
                            com.transsion.shorttv._channel.ui.adapter.c cVar4 = this.f64802i;
                            if (cVar4 != null && (h02 = cVar4.h0()) != null) {
                                h02.w();
                                return;
                            }
                            return;
                        }
                    }
                    E0(this.f64807n, this.f64816w, true);
                    return;
                }
                E0(this.f64807n, this.f64816w, true);
                return;
            }
            View view = this.f64817x;
            if (view != null) {
                yr.b.b(view);
            }
            loadData();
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
        this.f64809p = str;
    }

    public void onDestroyView() {
        b0 m11;
        b0 j11;
        this.f64805l = 1;
        ShortTvMovieViewModel shortTvMovieViewModel = this.f64803j;
        if (!(shortTvMovieViewModel == null || (j11 = shortTvMovieViewModel.j()) == null)) {
            j11.q((Object) null);
        }
        ShortTvMovieViewModel shortTvMovieViewModel2 = this.f64803j;
        if (!(shortTvMovieViewModel2 == null || (m11 = shortTvMovieViewModel2.m()) == null)) {
            m11.q((Object) null);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        com.transsion.shorttv.base.activity.g.d((String) null, this, z10, "", 1, (Object) null);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            g1(false);
            logPause();
            this.f64813t = SystemClock.elapsedRealtime();
            return;
        }
        logResume();
        g1(true);
    }

    public void onPause() {
        super.onPause();
        xr.b bVar = this.f64815v;
        if (bVar != null) {
            bVar.e();
        }
        com.transsion.shorttv.base.activity.g.h((String) null, this, "", 1, (Object) null);
        g1(false);
    }

    public void onResume() {
        com.transsion.shorttv._channel.ui.adapter.c cVar;
        List<Object> data;
        super.onResume();
        this.f64813t = SystemClock.elapsedRealtime();
        View view = this.f64817x;
        if (view != null && yr.b.d(view) && m.f34545a.e() && (cVar = this.f64802i) != null && (data = cVar.getData()) != null && data.isEmpty()) {
            View view2 = this.f64817x;
            if (view2 != null) {
                yr.b.b(view2);
            }
            loadData();
        }
        boolean isVisible = isVisible();
        com.transsion.shorttv.base.activity.g.l((String) null, this, "visible=" + isVisible, 1, (Object) null);
        g1(true);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initView(view, bundle);
    }

    public void initListener() {
    }

    public void initViewData() {
    }

    public void retryLoadData() {
    }

    private final void g1(boolean z10) {
    }
}
