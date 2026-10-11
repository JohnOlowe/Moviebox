package com.transsnet.downloader.fragment;

import ak.k;
import ak.t;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.ad.utils.CommonLogUtil;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.AdvRecyclerView;
import com.tn.lib.view.NoNetworkSmallView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.room.api.IAudioApi;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.DownloadExpandAdapter;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.v0;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.bean.MovieRecBean;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.widget.DownloadPanelForYouFootView;
import com.transsnet.downloader.widget.DownloadResLoadMoreView;
import com.transsnet.downloader.widget.DownloadTransferLaterTipsView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import nh.n;
import okhttp3.internal.http2.Settings;
import py.x;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0006*\u0004¢\u0001¦\u0001\u0018\u0000 ª\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\\B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J!\u0010\u001e\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010\u0005J\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\u00020\u00062\f\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b9\u0010'J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010\u0005J\u0019\u0010=\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J!\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010D\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bD\u0010CJ\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0005J\r\u0010F\u001a\u00020\u0006¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0005J\u0017\u0010K\u001a\u00020\u00022\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0005J\u000f\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\u0005J\u0017\u0010S\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u000eH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020\u00062\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0006¢\u0006\u0004\bY\u0010\u0005J\u000f\u0010Z\u001a\u00020\u0006H\u0016¢\u0006\u0004\bZ\u0010\u0005R\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001d\u0010d\u001a\u0004\u0018\u00010_8BX\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0002¢\u0006\f\n\u0004\bf\u0010a\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0002¢\u0006\f\n\u0004\bk\u0010a\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0002¢\u0006\f\n\u0004\bp\u0010a\u001a\u0004\bq\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001b\u0010|\u001a\u00020x8BX\u0002¢\u0006\f\n\u0004\by\u0010a\u001a\u0004\bz\u0010{R\u0016\u0010\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010~R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010¡\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010 \u0001R\u0018\u0010¥\u0001\u001a\u00030¢\u00018\u0002X\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010©\u0001\u001a\u00030¦\u00018\u0002X\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001¨\u0006«\u0001"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadPanelFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lpy/x;", "Lzm/e;", "<init>", "()V", "", "initViewModel", "Lcom/transsion/baselib/db/download/DownloadBean;", "seriesBean", "i1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "", "list", "", "deduplicate", "M1", "(Ljava/util/List;Z)V", "initAdapter", "M0", "loadData", "L1", "j1", "F1", "c1", "b1", "Lcom/transsion/moviedetailapi/bean/Subject;", "subjectItem", "Landroid/content/Context;", "context", "N0", "(Lcom/transsion/moviedetailapi/bean/Subject;Landroid/content/Context;)V", "I1", "d1", "a1", "()Z", "Lcom/transsnet/downloader/bean/MovieRecBean;", "movieRecBean", "E1", "(Lcom/transsnet/downloader/bean/MovieRecBean;)V", "", "getPageName", "()Ljava/lang/String;", "z1", "m1", "l1", "L0", "resourceId", "", "W0", "(Ljava/lang/String;)I", "seriesList", "v1", "(Ljava/util/List;)V", "item", "Z0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "B1", "w1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onMemberStateChange", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "A1", "startLoading", "onPause", "Landroid/view/LayoutInflater;", "inflater", "Y0", "(Landroid/view/LayoutInflater;)Lpy/x;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onStart", "onDestroy", "hidden", "onHiddenChanged", "(Z)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "x1", "onResume", "Lcom/transsnet/downloader/adapter/DownloadExpandAdapter;", "a", "Lcom/transsnet/downloader/adapter/DownloadExpandAdapter;", "mAdapter", "Lcom/transsion/room/api/IAudioApi;", "b", "Lkotlin/Lazy;", "Q0", "()Lcom/transsion/room/api/IAudioApi;", "audioApi", "Lcom/transsnet/downloader/manager/g;", "c", "R0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "d", "U0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "e", "V0", "()Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "outDataViewModel", "Lcom/transsnet/downloader/adapter/v0;", "f", "Lcom/transsnet/downloader/adapter/v0;", "mMovieRecAdapter", "Lry/a;", "g", "T0", "()Lry/a;", "downloadReport", "h", "I", "pageType", "i", "Z", "isFirstStart", "j", "isFirstHasData", "k", "Ljava/util/List;", "lastList", "l", "showTransferLaterGuide", "m", "movieRecPage", "Lcom/transsnet/downloader/widget/DownloadPanelForYouFootView;", "n", "Lcom/transsnet/downloader/widget/DownloadPanelForYouFootView;", "forYouFootView", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "o", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "S0", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "setDownloadNativeManager", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "downloadNativeManager", "p", "X0", "y1", "seriesNativeManager", "q", "isShowAd", "Lsj/b;", "r", "Lsj/b;", "exposureHelper", "com/transsnet/downloader/fragment/DownloadPanelFragment$b", "s", "Lcom/transsnet/downloader/fragment/DownloadPanelFragment$b;", "audioListener", "com/transsnet/downloader/fragment/DownloadPanelFragment$c", "t", "Lcom/transsnet/downloader/fragment/DownloadPanelFragment$c;", "downloadListener", "u", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadPanelFragment extends BaseFragment<x> implements zm.e {

    /* renamed from: u  reason: collision with root package name */
    public static final a f70910u = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public DownloadExpandAdapter f70911a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f70912b = LazyKt.b(new l1());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f70913c = LazyKt.b(new m1());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f70914d = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new DownloadPanelFragment$special$$inlined$activityViewModels$default$1(this), new DownloadPanelFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f70915e = FragmentViewModelLazyKt.a(this, Reflection.b(HistoricalPlayRecordViewModel.class), new DownloadPanelFragment$special$$inlined$activityViewModels$default$3(this), new DownloadPanelFragment$special$$inlined$activityViewModels$default$4(this));
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public v0 f70916f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f70917g = LazyKt.b(new n1());

    /* renamed from: h  reason: collision with root package name */
    private int f70918h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f70919i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f70920j;

    /* renamed from: k  reason: collision with root package name */
    private List f70921k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f70922l = true;

    /* renamed from: m  reason: collision with root package name */
    private int f70923m = 1;

    /* renamed from: n  reason: collision with root package name */
    private DownloadPanelForYouFootView f70924n;

    /* renamed from: o  reason: collision with root package name */
    private BiddingNativeManager f70925o;

    /* renamed from: p  reason: collision with root package name */
    private BiddingNativeManager f70926p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f70927q;

    /* renamed from: r  reason: collision with root package name */
    private final sj.b f70928r = new sj.b(0.4f, new d(this), false, 4, (DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    private final b f70929s = new b(this);

    /* renamed from: t  reason: collision with root package name */
    private final c f70930t = new c(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsion.player.orplayer.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadPanelFragment f70931a;

        b(DownloadPanelFragment downloadPanelFragment) {
            this.f70931a = downloadPanelFragment;
        }

        private final DownloadBean a(String str) {
            int i11;
            List<Object> data;
            DownloadExpandAdapter x02 = this.f70931a.f70911a;
            if (x02 == null || (data = x02.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data.size();
            }
            for (int i12 = 0; i12 < i11; i12++) {
                DownloadExpandAdapter x03 = this.f70931a.f70911a;
                Intrinsics.e(x03);
                n6.a aVar = (n6.a) x03.getData().get(i12);
                if (aVar instanceof DownloadBean) {
                    DownloadBean downloadBean = (DownloadBean) aVar;
                    if (Intrinsics.c(downloadBean.getUrl(), str)) {
                        return downloadBean;
                    }
                }
            }
            return null;
        }

        public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
            f.a.a(this, z10, i11, i12, dVar);
        }

        public void initPlayer() {
            f.a.b(this);
        }

        public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
            f.a.c(this, eVar);
        }

        public void onBufferedPosition(long j11, ao.e eVar) {
            f.a.d(this, j11, eVar);
        }

        public void onCompletion(ao.e eVar) {
            String str;
            DownloadBean a11;
            f.a.e(this, eVar);
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (str != null && (a11 = a(eVar.k())) != null) {
                a.C0299a aVar = lg.a.f27369a;
                String name = a11.getName();
                a.C0299a.v(aVar, "audioPlay", "---onCompletion, to play, name = " + name, false, 4, (Object) null);
                a11.setAudioStatus(6);
                com.transsion.player.orplayer.f audioListener = a11.getAudioListener();
                if (audioListener != null) {
                    audioListener.onCompletion(eVar);
                }
            }
        }

        public void onFocusChange(boolean z10) {
            f.a.g(this, z10);
        }

        public void onIsPlayingChanged(boolean z10) {
            f.a.h(this, z10);
        }

        public void onLoadingBegin(ao.e eVar) {
            f.a.i(this, eVar);
        }

        public void onLoadingEnd(ao.e eVar) {
            f.a.k(this, eVar);
        }

        public void onLoadingProgress(int i11, float f11, ao.e eVar) {
            f.a.m(this, i11, f11, eVar);
        }

        public void onLoopingStart() {
            f.a.o(this);
        }

        public void onMediaItemTransition(String str) {
            f.a.p(this, str);
        }

        public void onPlayError(PlayError playError, ao.e eVar) {
            f.a.q(this, playError, eVar);
        }

        public void onPlayerRelease(ao.e eVar) {
            String str;
            DownloadBean a11;
            f.a.e(this, eVar);
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (str != null && (a11 = a(eVar.k())) != null) {
                a.C0299a aVar = lg.a.f27369a;
                String name = a11.getName();
                a.C0299a.v(aVar, "audioPlay", "---onPlayerRelease, top, name = " + name, false, 4, (Object) null);
                a11.setAudioStatus(4);
                com.transsion.player.orplayer.f audioListener = a11.getAudioListener();
                if (audioListener != null) {
                    audioListener.onVideoPause(eVar);
                }
            }
        }

        public void onPlayerReset() {
            f.a.v(this);
        }

        public void onPrepare(ao.e eVar) {
            f.a.w(this, eVar);
        }

        public void onProgress(long j11, ao.e eVar) {
            String str;
            DownloadBean a11;
            f.a.y(this, j11, eVar);
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (str != null && (a11 = a(eVar.k())) != null) {
                a11.setAudioStatus(3);
                com.transsion.player.orplayer.f audioListener = a11.getAudioListener();
                if (audioListener != null) {
                    audioListener.onProgress(j11, eVar);
                }
            }
        }

        public void onRenderFirstFrame() {
            f.a.A(this);
        }

        public void onSetDataSource() {
            f.a.B(this);
        }

        public void onTracksAudioBitrateChange(int i11) {
            f.a.C(this, i11);
        }

        public void onTracksChange(mo.c cVar) {
            f.a.D(this, cVar);
        }

        public void onTracksVideoBitrateChange(int i11) {
            f.a.E(this, i11);
        }

        public void onVideoPause(ao.e eVar) {
            String str;
            DownloadBean a11;
            f.a.F(this, eVar);
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (str != null && (a11 = a(eVar.k())) != null) {
                a.C0299a aVar = lg.a.f27369a;
                String name = a11.getName();
                a.C0299a.f(aVar, "audioPlay", "---onVideoPause, to play, name = " + name, false, 4, (Object) null);
                a11.setAudioStatus(4);
                com.transsion.player.orplayer.f audioListener = a11.getAudioListener();
                if (audioListener != null) {
                    audioListener.onVideoPause(eVar);
                }
            }
        }

        public void onVideoSizeChanged(int i11, int i12) {
            f.a.H(this, i11, i12);
        }

        public void onVideoStart(ao.e eVar) {
            String str;
            DownloadBean a11;
            f.a.I(this, eVar);
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (str != null && (a11 = a(eVar.k())) != null) {
                a.C0299a aVar = lg.a.f27369a;
                String name = a11.getName();
                a.C0299a.f(aVar, "audioPlay", "---onVideoStart, to play, name = " + name, false, 4, (Object) null);
                a11.setAudioStatus(3);
                com.transsion.player.orplayer.f audioListener = a11.getAudioListener();
                if (audioListener != null) {
                    audioListener.onVideoStart(eVar);
                }
            }
        }

        public void setOnSeekCompleteListener() {
            f.a.K(this);
        }
    }

    /* compiled from: source */
    public static final class c extends ny.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadPanelFragment f70932a;

        c(DownloadPanelFragment downloadPanelFragment) {
            this.f70932a = downloadPanelFragment;
        }

        public void h(DownloadBean downloadBean, int i11) {
            Intrinsics.h(downloadBean, "bean");
            if (i11 == 5) {
                a.C0299a aVar = lg.a.f27369a;
                String name = downloadBean.getName();
                String subjectId = downloadBean.getSubjectId();
                String resourceId = downloadBean.getResourceId();
                aVar.i("download", "onRefresh,getList status=" + i11 + ",bean=" + name + " subjectId=" + subjectId + ",resourceId=" + resourceId, true);
                DownloadListManager.a aVar2 = DownloadListManager.f2287m;
                aVar2.a().H(aVar2.a().V(), true, this.f70932a.S0());
                this.f70932a.V0().N();
                return;
            }
            Integer num = (Integer) DownloadListManager.f2287m.a().C().get(downloadBean.getResourceId());
            if (num == null || num.intValue() < 0) {
                num = Integer.valueOf(this.f70932a.W0(downloadBean.getResourceId()));
            }
            if (num.intValue() < 0) {
                a.C0299a aVar3 = lg.a.f27369a;
                String name2 = downloadBean.getName();
                String subjectId2 = downloadBean.getSubjectId();
                String resourceId2 = downloadBean.getResourceId();
                aVar3.i("download", "onRefresh position=" + num + ",status=" + i11 + ",bean=" + name2 + " subjectId=" + subjectId2 + ",resourceId=" + resourceId2, true);
                return;
            }
            DownloadExpandAdapter x02 = this.f70932a.f70911a;
            if (x02 != null) {
                x02.notifyItemChanged(num.intValue(), downloadBean);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadPanelFragment f70933a;

        d(DownloadPanelFragment downloadPanelFragment) {
            this.f70933a = downloadPanelFragment;
        }

        public void a(int i11, long j11, View view) {
            Subject subject;
            List<Object> data;
            v0 y02 = this.f70933a.f70916f;
            if (y02 == null || (data = y02.getData()) == null) {
                subject = null;
            } else {
                subject = (Subject) CollectionsKt.l0(data, i11);
            }
            Subject subject2 = subject;
            if (subject2 != null) {
                this.f70933a.T0().a(this.f70933a.getPageName(), subject2, i11, j11);
            }
        }
    }

    /* compiled from: source */
    public static final class e implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u0.b f70934a;

        e(u0.b bVar) {
            this.f70934a = bVar;
        }

        public void a(int i11, int i12) {
            u0.b bVar = this.f70934a;
            if (bVar != null) {
                bVar.a(i11, i12);
            }
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }
    }

    /* compiled from: source */
    public static final class f extends DiffUtil.e {
        f() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(n6.a aVar, n6.a aVar2) {
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            if (!(aVar instanceof DownloadBean) || !(aVar2 instanceof DownloadBean)) {
                return false;
            }
            DownloadBean downloadBean = (DownloadBean) aVar;
            DownloadBean downloadBean2 = (DownloadBean) aVar2;
            if (downloadBean.getStatus() == downloadBean2.getStatus() && downloadBean.getProgress() == downloadBean2.getProgress()) {
                return true;
            }
            return false;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(n6.a aVar, n6.a aVar2) {
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            if (!(aVar instanceof DownloadBean) || !(aVar2 instanceof DownloadBean)) {
                return false;
            }
            return Intrinsics.c(((DownloadBean) aVar).getResourceId(), ((DownloadBean) aVar2).getResourceId());
        }
    }

    /* compiled from: source */
    public static final class g implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadPanelFragment f70935a;

        g(DownloadPanelFragment downloadPanelFragment) {
            this.f70935a = downloadPanelFragment;
        }

        private final void c() {
            FileManagerFragment fileManagerFragment;
            Fragment parentFragment = this.f70935a.getParentFragment();
            if (parentFragment instanceof FileManagerFragment) {
                fileManagerFragment = (FileManagerFragment) parentFragment;
            } else {
                fileManagerFragment = null;
            }
            if (fileManagerFragment != null) {
                fileManagerFragment.b1();
            }
        }

        public void a(int i11, int i12) {
            DownloadTransferLaterTipsView downloadTransferLaterTipsView;
            if (i12 == 4 || i12 == 5) {
                c();
            } else if (i12 == 6 && this.f70935a.f70922l) {
                com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("download_transfer_later_guide", false);
                x xVar = (x) this.f70935a.getMViewBinding();
                if (!(xVar == null || (downloadTransferLaterTipsView = xVar.f76683d) == null)) {
                    downloadTransferLaterTipsView.setVisibility(0);
                    downloadTransferLaterTipsView.startCountdown();
                }
                this.f70935a.f70922l = false;
            }
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }
    }

    /* compiled from: source */
    public static final class h implements AdvRecyclerView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadPanelFragment f70936a;

        h(DownloadPanelFragment downloadPanelFragment) {
            this.f70936a = downloadPanelFragment;
        }

        public void a() {
            this.f70936a.loadData();
        }

        public void b() {
            this.f70936a.loadData();
        }
    }

    /* compiled from: source */
    public static final class i implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadPanelFragment f70937a;

        i(DownloadPanelFragment downloadPanelFragment) {
            this.f70937a = downloadPanelFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onDisconnected() {
            this.f70937a.I1();
            this.f70937a.c1();
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            this.f70937a.d1();
            this.f70937a.F1();
        }
    }

    /* compiled from: source */
    static final class j implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70939a;

        j(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70939a = function1;
        }

        public final Function a() {
            return this.f70939a;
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
            this.f70939a.invoke(obj);
        }
    }

    private final void B1(MovieRecBean movieRecBean) {
        List<Subject> items;
        DownloadPanelForYouFootView downloadPanelForYouFootView;
        RecyclerView recyclerView;
        AdvRecyclerView advRecyclerView;
        List<Subject> items2;
        Pager pager;
        String nextPage;
        Integer v11;
        r6.f h02;
        r6.f h03;
        r6.f h04;
        DownloadExpandAdapter downloadExpandAdapter = this.f70911a;
        int i11 = 1;
        if (!(downloadExpandAdapter == null || (h04 = downloadExpandAdapter.h0()) == null)) {
            h04.t(true);
        }
        DownloadExpandAdapter downloadExpandAdapter2 = this.f70911a;
        if (!(downloadExpandAdapter2 == null || (h03 = downloadExpandAdapter2.h0()) == null)) {
            h03.z(false);
        }
        DownloadExpandAdapter downloadExpandAdapter3 = this.f70911a;
        if (!(downloadExpandAdapter3 == null || (h02 = downloadExpandAdapter3.h0()) == null)) {
            h02.y(false);
        }
        if (!(movieRecBean == null || (pager = movieRecBean.getPager()) == null || (nextPage = pager.getNextPage()) == null || (v11 = StringsKt.v(nextPage)) == null)) {
            i11 = v11.intValue();
        }
        this.f70923m = i11;
        if (this.f70924n == null) {
            Context context = getContext();
            if (context != null) {
                DownloadPanelForYouFootView downloadPanelForYouFootView2 = new DownloadPanelForYouFootView(context);
                if (!(movieRecBean == null || (items2 = movieRecBean.getItems()) == null)) {
                    DownloadExpandAdapter downloadExpandAdapter4 = this.f70911a;
                    if (downloadExpandAdapter4 != null) {
                        BaseQuickAdapter.u(downloadExpandAdapter4, downloadPanelForYouFootView2, 0, 0, 6, (Object) null);
                    }
                    downloadPanelForYouFootView2.post(new e1(this, items2));
                }
                downloadPanelForYouFootView2.setRefreshClickCallback(new f1(this));
                x xVar = (x) getMViewBinding();
                if (xVar == null || (advRecyclerView = xVar.f76681b) == null) {
                    recyclerView = null;
                } else {
                    recyclerView = advRecyclerView.getRecyclerView();
                }
                downloadPanelForYouFootView2.initBrowseReport(recyclerView);
                this.f70924n = downloadPanelForYouFootView2;
            }
        } else if (movieRecBean != null && (items = movieRecBean.getItems()) != null && (downloadPanelForYouFootView = this.f70924n) != null) {
            downloadPanelForYouFootView.setData(items);
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(DownloadPanelFragment downloadPanelFragment, List list) {
        DownloadPanelForYouFootView downloadPanelForYouFootView = downloadPanelFragment.f70924n;
        if (downloadPanelForYouFootView != null) {
            downloadPanelForYouFootView.setData(list);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D1(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.w1();
        return Unit.f74408a;
    }

    private final void E1(MovieRecBean movieRecBean) {
        AdvRecyclerView advRecyclerView;
        List<Subject> list;
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            x xVar = (x) getMViewBinding();
            if (xVar == null || (advRecyclerView = xVar.f76681b) == null || !advRecyclerView.isShowEmpty()) {
                B1(movieRecBean);
                return;
            }
            v0 v0Var = this.f70916f;
            if (v0Var != null) {
                if (movieRecBean != null) {
                    list = movieRecBean.getItems();
                } else {
                    list = null;
                }
                v0Var.n1(list);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void F1() {
        AdvRecyclerView advRecyclerView;
        AdvRecyclerView advRecyclerView2;
        View obtainEmptyView;
        RecyclerView recyclerView;
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            x xVar = (x) getMViewBinding();
            if (xVar == null || (advRecyclerView = xVar.f76681b) == null || !advRecyclerView.isShowEmpty()) {
                w1();
                return;
            }
            x xVar2 = (x) getMViewBinding();
            if (xVar2 != null && (advRecyclerView2 = xVar2.f76681b) != null && (obtainEmptyView = advRecyclerView2.obtainEmptyView()) != null && (recyclerView = (RecyclerView) obtainEmptyView.findViewById(R$id.movie_rec_list)) != null) {
                jg.c.k(recyclerView);
                if (!a1()) {
                    DownloadViewModel U0 = U0();
                    if (U0 != null) {
                        U0.S(1, 9);
                    }
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                    v0 v0Var = new v0(new ArrayList());
                    v0Var.w1(new z0(this));
                    v0Var.l(R$id.download);
                    v0Var.s1(new a1(this, v0Var));
                    this.f70916f = v0Var;
                    recyclerView.setAdapter(v0Var);
                    recyclerView.addOnScrollListener(this.f70928r);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(DownloadPanelFragment downloadPanelFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            downloadPanelFragment.Z0(subject);
            downloadPanelFragment.T0().b(downloadPanelFragment.getPageName(), subject, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(DownloadPanelFragment downloadPanelFragment, v0 v0Var, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Subject subject;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof Subject) {
                subject = (Subject) item;
            } else {
                subject = null;
            }
            if (view.getId() == R$id.download) {
                downloadPanelFragment.N0(subject, v0Var.getContext());
            }
        }
    }

    /* access modifiers changed from: private */
    public final void I1() {
        AdvRecyclerView advRecyclerView;
        x xVar;
        AdvRecyclerView advRecyclerView2;
        View obtainEmptyView;
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (advRecyclerView = xVar2.f76681b) != null && advRecyclerView.isShowEmpty() && (xVar = (x) getMViewBinding()) != null && (advRecyclerView2 = xVar.f76681b) != null && (obtainEmptyView = advRecyclerView2.obtainEmptyView()) != null) {
            NoNetworkSmallView noNetworkSmallView = (NoNetworkSmallView) obtainEmptyView.findViewById(R$id.no_network_view);
            if (noNetworkSmallView != null) {
                if (!jg.c.i(noNetworkSmallView)) {
                    jg.c.k(noNetworkSmallView);
                    noNetworkSmallView.retry(new b1(noNetworkSmallView, this));
                    noNetworkSmallView.goToSetting(new c1(this));
                } else {
                    return;
                }
            }
            r.a(getPageName());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit J1(NoNetworkSmallView noNetworkSmallView, DownloadPanelFragment downloadPanelFragment) {
        if (m.f34545a.e()) {
            jg.c.g(noNetworkSmallView);
        }
        r.b(downloadPanelFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IAudioApi K0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit K1(DownloadPanelFragment downloadPanelFragment) {
        r.c(downloadPanelFragment.getPageName());
        return Unit.f74408a;
    }

    private final void L0() {
        DownloadExpandAdapter downloadExpandAdapter = this.f70911a;
        if (downloadExpandAdapter != null) {
            downloadExpandAdapter.K1();
        }
        List<DownloadBean> list = this.f70921k;
        if (list != null) {
            for (DownloadBean wrapNativeManager : list) {
                wrapNativeManager.setWrapNativeManager((TAdditionalListener) null);
            }
        }
    }

    private final void L1() {
        AdvRecyclerView advRecyclerView;
        x xVar = (x) getMViewBinding();
        if (!(xVar == null || (advRecyclerView = xVar.f76681b) == null)) {
            advRecyclerView.showEmpty();
            Unit unit = Unit.f74408a;
        }
        j1();
        if (!m.f34545a.e()) {
            I1();
        } else {
            d1();
            F1();
        }
        DownloadPageType.DOWNLOAD.ordinal();
    }

    private final void M0() {
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        DownloadListManager.I(aVar.a(), aVar.a().V(), false, this.f70925o, 2, (Object) null);
    }

    private final void M1(List list, boolean z10) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            L1();
            return;
        }
        A1();
        DownloadPageType.DOWNLOAD.ordinal();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        DownloadExpandAdapter downloadExpandAdapter = this.f70911a;
        if (downloadExpandAdapter != null) {
            downloadExpandAdapter.X1(list);
        }
        if (!this.f70927q) {
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadPanelFragment$updateList$1(this, (Continuation<? super DownloadPanelFragment$updateList$1>) null), 3, (Object) null);
        }
    }

    private final void N0(Subject subject, Context context) {
        String str;
        boolean z10;
        String str2;
        Subject subject2 = subject;
        Context context2 = context;
        if (subject2 != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            String str3 = "download_subject";
            if (subjectType != null && subjectType.intValue() == value) {
                DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                DownloadManagerApi.e0(a11, (FragmentActivity) context2, getPageName(), "", (String) null, "download_subject", true, subject, (String) null, (Boolean) null, 384, (Object) null);
                T0().c(getPageName(), subject2, str3);
            } else if (t.f50110a.b()) {
                Z0(subject);
                T0().c(getPageName(), subject2, "play_subject");
            } else {
                DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
                DownloadManagerApi a12 = aVar.a();
                String subjectId = subject.getSubjectId();
                ResourceDetectors resourceDetector = subject.getResourceDetector();
                if (resourceDetector != null) {
                    str = resourceDetector.getResourceId();
                } else {
                    str = null;
                }
                String str4 = str;
                if (subject.isSeries()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (DownloadManagerApi.x0(a12, subjectId, str4, z10, false, 8, (Object) null)) {
                    String subjectId2 = subject.getSubjectId();
                    if (subjectId2 != null) {
                        DownloadManagerApi.z0(aVar.a(), subjectId2, context, getPageName(), (String) null, 8, (Object) null);
                    }
                    str3 = "play_subject";
                } else {
                    DownloadManagerApi a13 = aVar.a();
                    FragmentActivity requireActivity = requireActivity();
                    Intrinsics.g(requireActivity, "requireActivity(...)");
                    String pageName = getPageName();
                    String ops = subject.getOps();
                    ResourceDetectors resourceDetector2 = subject.getResourceDetector();
                    if (resourceDetector2 == null || (str2 = resourceDetector2.getResourceLink()) == null) {
                        str2 = "";
                    }
                    DownloadManagerApi.M(a13, requireActivity, subject, pageName, (String) null, ops, str2, (String) null, (String) null, (String) null, false, 960, (Object) null);
                }
                T0().c(getPageName(), subject2, str3);
            }
        }
    }

    static /* synthetic */ void N1(DownloadPanelFragment downloadPanelFragment, List list, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        downloadPanelFragment.M1(list, z10);
    }

    /* access modifiers changed from: private */
    public static final com.transsnet.downloader.manager.g O0() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public static final ry.a P0() {
        return new ry.a();
    }

    private final IAudioApi Q0() {
        return (IAudioApi) this.f70912b.getValue();
    }

    private final com.transsnet.downloader.manager.g R0() {
        return (com.transsnet.downloader.manager.g) this.f70913c.getValue();
    }

    /* access modifiers changed from: private */
    public final ry.a T0() {
        return (ry.a) this.f70917g.getValue();
    }

    private final DownloadViewModel U0() {
        return (DownloadViewModel) this.f70914d.getValue();
    }

    /* access modifiers changed from: private */
    public final HistoricalPlayRecordViewModel V0() {
        return (HistoricalPlayRecordViewModel) this.f70915e.getValue();
    }

    /* access modifiers changed from: private */
    public final int W0(String str) {
        int i11;
        List<Object> data;
        DownloadExpandAdapter downloadExpandAdapter = this.f70911a;
        if (downloadExpandAdapter == null || (data = downloadExpandAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        for (int i12 = 0; i12 < i11; i12++) {
            DownloadExpandAdapter downloadExpandAdapter2 = this.f70911a;
            Intrinsics.e(downloadExpandAdapter2);
            n6.a aVar = (n6.a) downloadExpandAdapter2.getData().get(i12);
            if ((aVar instanceof DownloadBean) && Intrinsics.c(((DownloadBean) aVar).getResourceId(), str)) {
                return i12;
            }
        }
        return -1;
    }

    private final void Z0(Subject subject) {
        int i11;
        if (subject != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                Context context = getContext();
                Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                DownloadManagerApi.e0(a11, (FragmentActivity) context, getPageName(), "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
                return;
            }
        }
        Navigator c11 = TheRouter.c("/movie/detail");
        Integer subjectType2 = subject.getSubjectType();
        if (subjectType2 != null) {
            i11 = subjectType2.intValue();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        k.p(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("ops", subject.getOps()));
    }

    private final boolean a1() {
        int i11;
        v0 v0Var = this.f70916f;
        if (v0Var != null) {
            i11 = v0Var.getItemCount();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            return true;
        }
        return false;
    }

    private final void b1() {
        AdvRecyclerView advRecyclerView;
        x xVar;
        AdvRecyclerView advRecyclerView2;
        View obtainEmptyView;
        LinearLayoutCompat linearLayoutCompat;
        r6.f h02;
        r6.f h03;
        r6.f h04;
        DownloadExpandAdapter downloadExpandAdapter = this.f70911a;
        if (!(downloadExpandAdapter == null || (h04 = downloadExpandAdapter.h0()) == null)) {
            h04.t(true);
        }
        DownloadExpandAdapter downloadExpandAdapter2 = this.f70911a;
        if (!(downloadExpandAdapter2 == null || (h03 = downloadExpandAdapter2.h0()) == null)) {
            h03.z(false);
        }
        DownloadExpandAdapter downloadExpandAdapter3 = this.f70911a;
        if (!(downloadExpandAdapter3 == null || (h02 = downloadExpandAdapter3.h0()) == null)) {
            h02.y(false);
        }
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (advRecyclerView = xVar2.f76681b) != null && advRecyclerView.isShowEmpty() && (xVar = (x) getMViewBinding()) != null && (advRecyclerView2 = xVar.f76681b) != null && (obtainEmptyView = advRecyclerView2.obtainEmptyView()) != null && (linearLayoutCompat = (LinearLayoutCompat) obtainEmptyView.findViewById(R$id.ll_movie_rec)) != null) {
            jg.c.g(linearLayoutCompat);
        }
    }

    /* access modifiers changed from: private */
    public final void c1() {
        AdvRecyclerView advRecyclerView;
        x xVar;
        AdvRecyclerView advRecyclerView2;
        View obtainEmptyView;
        RecyclerView recyclerView;
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (advRecyclerView = xVar2.f76681b) != null && advRecyclerView.isShowEmpty() && (xVar = (x) getMViewBinding()) != null && (advRecyclerView2 = xVar.f76681b) != null && (obtainEmptyView = advRecyclerView2.obtainEmptyView()) != null && (recyclerView = (RecyclerView) obtainEmptyView.findViewById(R$id.movie_rec_list)) != null) {
            jg.c.g(recyclerView);
        }
    }

    /* access modifiers changed from: private */
    public final void d1() {
        AdvRecyclerView advRecyclerView;
        x xVar;
        AdvRecyclerView advRecyclerView2;
        View obtainEmptyView;
        NoNetworkSmallView noNetworkSmallView;
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (advRecyclerView = xVar2.f76681b) != null && advRecyclerView.isShowEmpty() && (xVar = (x) getMViewBinding()) != null && (advRecyclerView2 = xVar.f76681b) != null && (obtainEmptyView = advRecyclerView2.obtainEmptyView()) != null && (noNetworkSmallView = (NoNetworkSmallView) obtainEmptyView.findViewById(R$id.no_network_view)) != null) {
            jg.c.g(noNetworkSmallView);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e1(DownloadPanelFragment downloadPanelFragment, int i11, View view, DownloadBean downloadBean, int i12, u0.b bVar) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(downloadBean, "bean");
        PopupManager popupManager = new PopupManager(i11, downloadBean);
        popupManager.J(view, i12);
        popupManager.C(new y0(downloadPanelFragment));
        popupManager.B(new e(bVar));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(DownloadPanelFragment downloadPanelFragment) {
        if (downloadPanelFragment.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            downloadPanelFragment.U0().J().q(1);
            downloadPanelFragment.U0().j0().q(0);
        } else {
            com.transsnet.downloader.popup.b bVar = new com.transsnet.downloader.popup.b(1, 0);
            String name = com.transsnet.downloader.popup.b.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, bVar, 0);
            FragmentActivity activity = downloadPanelFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void g1(DownloadExpandAdapter downloadExpandAdapter, DownloadPanelFragment downloadPanelFragment) {
        if (m.f34545a.e()) {
            downloadExpandAdapter.h0().w();
            downloadPanelFragment.w1();
            return;
        }
        downloadExpandAdapter.h0().t(true);
    }

    /* access modifiers changed from: private */
    public final String getPageName() {
        int i11 = this.f70918h;
        DownloadPageType downloadPageType = DownloadPageType.SERIES;
        if (i11 == downloadPageType.ordinal()) {
            return downloadPageType.getPageName();
        }
        return DownloadPageType.DOWNLOAD.getPageName();
    }

    /* access modifiers changed from: private */
    public static final void h1(DownloadPanelFragment downloadPanelFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (view.getId() == R$id.v_all_ep_btn) {
            downloadPanelFragment.z1();
        }
    }

    private final void i1(DownloadBean downloadBean) {
        Object obj;
        String string;
        if (!downloadBean.getSeriesList().isEmpty()) {
            Iterator it = downloadBean.getSeriesList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((DownloadBean) obj).getStatus() == 14) {
                    break;
                }
            }
            if (((DownloadBean) obj) != null) {
                if (downloadBean.getSeriesList().size() == 1) {
                    downloadBean.getSeriesList().clear();
                }
            } else if (downloadBean.getTotalEpisode() > downloadBean.getSeriesList().size()) {
                if (downloadBean.getType() == 1) {
                    string = Utils.a().getResources().getString(R$string.download_series_all_chapters);
                } else {
                    string = Utils.a().getResources().getString(R$string.download_series_all_episodes);
                }
                DownloadBean downloadBean2 = new DownloadBean("allEp", "allEp", string, "", 0L, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                downloadBean2.setStatus(14);
                downloadBean.getSeriesList().add(downloadBean2);
            }
        }
    }

    private final void initAdapter() {
        RecyclerView recyclerView;
        AdvRecyclerView advRecyclerView;
        AdvRecyclerView advRecyclerView2;
        x xVar;
        AdvRecyclerView advRecyclerView3;
        if (!(this.f70918h == DownloadPageType.SERIES.ordinal() || (xVar = (x) getMViewBinding()) == null || (advRecyclerView3 = xVar.f76681b) == null)) {
            advRecyclerView3.resetEmptyView(R$layout.layout_download_empty_default);
        }
        x xVar2 = (x) getMViewBinding();
        AdvRecyclerView advRecyclerView4 = null;
        if (xVar2 == null || (advRecyclerView2 = xVar2.f76681b) == null) {
            recyclerView = null;
        } else {
            recyclerView = advRecyclerView2.getRecyclerView();
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
        }
        int i11 = this.f70918h;
        x xVar3 = (x) getMViewBinding();
        if (xVar3 != null) {
            advRecyclerView4 = xVar3.f76681b;
        }
        DownloadExpandAdapter downloadExpandAdapter = new DownloadExpandAdapter(i11, this, advRecyclerView4, this.f70925o, new s0(this));
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            downloadExpandAdapter.h0().C(new DownloadResLoadMoreView());
            downloadExpandAdapter.h0().z(true);
            downloadExpandAdapter.h0().y(true);
            downloadExpandAdapter.h0().E(4);
            downloadExpandAdapter.h0().D(new d1(downloadExpandAdapter, this));
        }
        downloadExpandAdapter.R0(new f());
        downloadExpandAdapter.W1(new g(this));
        downloadExpandAdapter.l(R$id.v_all_ep_btn);
        downloadExpandAdapter.s1(new g1(this));
        this.f70911a = downloadExpandAdapter;
        if (recyclerView != null) {
            recyclerView.setAdapter(downloadExpandAdapter);
        }
        x xVar4 = (x) getMViewBinding();
        if (xVar4 != null && (advRecyclerView = xVar4.f76681b) != null) {
            advRecyclerView.setOnStateClickListener(new h(this));
        }
    }

    private final void initViewModel() {
        b0 T;
        boolean z10;
        this.f70925o = new BiddingNativeManager();
        int i11 = this.f70918h;
        if (i11 == DownloadPageType.DOWNLOAD.ordinal()) {
            DownloadListManager.a aVar = DownloadListManager.f2287m;
            Collection collection = (Collection) aVar.a().B().f();
            if (collection == null || collection.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f70920j = !z10;
            aVar.a().B().j(this, new j(new u0(this)));
        } else if (i11 == DownloadPageType.SERIES.ordinal()) {
            DownloadListManager.f2287m.a().K().j(this, new j(new v0(this)));
        }
        DownloadViewModel U0 = U0();
        if (U0 != null && (T = U0.T()) != null) {
            T.j(this, new j(new w0(this)));
        }
    }

    private final void j1() {
        AdvRecyclerView advRecyclerView;
        TextView textView;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (advRecyclerView = xVar.f76681b) != null && (textView = (TextView) advRecyclerView.findViewById(R$id.tv_transfer)) != null) {
            textView.setOnClickListener(new x0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(DownloadPanelFragment downloadPanelFragment, View view) {
        downloadPanelFragment.U0().J().q(1);
        downloadPanelFragment.U0().j0().q(0);
    }

    private final void l1() {
        setNetListener(new i(this));
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            startLoading();
            DownloadListManager.I(DownloadListManager.f2287m.a(), false, false, this.f70925o, 3, (Object) null);
            return;
        }
        DownloadPageType.SERIES.ordinal();
    }

    private final void m1() {
        h1 h1Var = new h1(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = LocalVideoEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state, y0.c().d(), false, h1Var);
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            i1 i1Var = new i1(this);
            String name2 = DownloadRefreshEvent.class.getName();
            Intrinsics.g(name2, "getName(...)");
            Lifecycle.State state2 = state;
            ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, i1Var);
            j1 j1Var = new j1(this);
            String name3 = AddToDownloadEvent.class.getName();
            Intrinsics.g(name3, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name3, state2, y0.c().d(), false, j1Var);
        }
        k1 k1Var = new k1(this);
        String name4 = uy.a.class.getName();
        Intrinsics.g(name4, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name4, state, y0.c().d(), false, k1Var);
    }

    /* access modifiers changed from: private */
    public static final Unit n1(DownloadPanelFragment downloadPanelFragment, LocalVideoEvent localVideoEvent) {
        List<Object> data;
        Intrinsics.h(localVideoEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            a.C0299a.f(lg.a.f27369a, "LocalVideo-d", "observeEvent resourceId:" + localVideoEvent.getResourceId() + ",readProgress: " + localVideoEvent.getReadProgress() + ", isSeries: " + localVideoEvent.isSeries(), false, 4, (Object) null);
            DownloadExpandAdapter downloadExpandAdapter = downloadPanelFragment.f70911a;
            int i11 = -1;
            int i12 = 0;
            if (downloadExpandAdapter != null && (data = downloadExpandAdapter.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    n6.a aVar = (n6.a) it.next();
                    if ((aVar instanceof DownloadBean) && Intrinsics.c(((DownloadBean) aVar).getResourceId(), localVideoEvent.getResourceId())) {
                        i11 = i13;
                        break;
                    }
                    i13++;
                }
            }
            if (!localVideoEvent.isSeries() || downloadPanelFragment.f70918h != DownloadPageType.DOWNLOAD.ordinal() || i11 >= 0) {
                if (i11 >= 0) {
                    DownloadExpandAdapter downloadExpandAdapter2 = downloadPanelFragment.f70911a;
                    if (downloadExpandAdapter2 != null) {
                        i12 = downloadExpandAdapter2.getItemCount();
                    }
                    if (i11 < i12) {
                        DownloadExpandAdapter downloadExpandAdapter3 = downloadPanelFragment.f70911a;
                        Intrinsics.e(downloadExpandAdapter3);
                        Object obj = downloadExpandAdapter3.getData().get(i11);
                        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
                        DownloadBean downloadBean = (DownloadBean) obj;
                        a.C0299a.f(lg.a.f27369a, "LocalVideo-d", "observeEvent index:" + i11 + ", " + downloadBean.getTotalTitleName(), false, 4, (Object) null);
                        if (localVideoEvent.getReadProgress() >= 0) {
                            downloadBean.setReadProgress(localVideoEvent.getReadProgress());
                        }
                        if (localVideoEvent.getDuration() >= 0) {
                            downloadBean.setDuration(Long.valueOf(localVideoEvent.getDuration()));
                        }
                        if (localVideoEvent.getRefreshItemAll()) {
                            DownloadExpandAdapter downloadExpandAdapter4 = downloadPanelFragment.f70911a;
                            if (downloadExpandAdapter4 != null) {
                                downloadExpandAdapter4.notifyItemChanged(i11);
                            }
                        } else {
                            DownloadExpandAdapter downloadExpandAdapter5 = downloadPanelFragment.f70911a;
                            if (downloadExpandAdapter5 != null) {
                                downloadExpandAdapter5.notifyItemChanged(i11, downloadBean);
                            }
                        }
                    }
                }
                return Unit.f74408a;
            }
            DownloadListManager.a aVar2 = DownloadListManager.f2287m;
            DownloadListManager.I(aVar2.a(), aVar2.a().V(), false, downloadPanelFragment.f70925o, 2, (Object) null);
            return Unit.f74408a;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit o1(DownloadPanelFragment downloadPanelFragment, DownloadRefreshEvent downloadRefreshEvent) {
        DownloadExpandAdapter downloadExpandAdapter;
        DownloadExpandAdapter downloadExpandAdapter2;
        List<Object> data;
        boolean z10;
        Intrinsics.h(downloadRefreshEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String resourceId = downloadRefreshEvent.getResourceId();
        if (resourceId == null || resourceId.length() == 0) {
            DownloadListManager.a aVar = DownloadListManager.f2287m;
            DownloadListManager.I(aVar.a(), aVar.a().V(), false, downloadPanelFragment.f70925o, 2, (Object) null);
        } else {
            String subjectId = downloadRefreshEvent.getSubjectId();
            int i11 = -1;
            if (subjectId != null && subjectId.length() != 0 && (downloadExpandAdapter2 = downloadPanelFragment.f70911a) != null && (data = downloadExpandAdapter2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    n6.a aVar2 = (n6.a) it.next();
                    if (aVar2 instanceof DownloadBean) {
                        z10 = Intrinsics.c(((DownloadBean) aVar2).getSubjectId(), downloadRefreshEvent.getSubjectId());
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (i11 >= 0) {
                DownloadExpandAdapter downloadExpandAdapter3 = downloadPanelFragment.f70911a;
                if (downloadExpandAdapter3 != null) {
                    downloadExpandAdapter3.notifyItemChanged(i11);
                }
            } else {
                Integer num = (Integer) DownloadListManager.f2287m.a().C().get(downloadRefreshEvent.getResourceId());
                if (!(num == null || num.intValue() < 0 || (downloadExpandAdapter = downloadPanelFragment.f70911a) == null)) {
                    downloadExpandAdapter.notifyItemChanged(num.intValue());
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p1(DownloadPanelFragment downloadPanelFragment, AddToDownloadEvent addToDownloadEvent) {
        AdvRecyclerView advRecyclerView;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        x xVar = (x) downloadPanelFragment.getMViewBinding();
        if (xVar != null && (advRecyclerView = xVar.f76681b) != null && advRecyclerView.isShowEmpty() && downloadPanelFragment.isVisible() && addToDownloadEvent.getAdd()) {
            downloadPanelFragment.lazyLoadData();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q1(DownloadPanelFragment downloadPanelFragment, uy.a aVar) {
        Intrinsics.h(aVar, "it");
        DownloadExpandAdapter downloadExpandAdapter = downloadPanelFragment.f70911a;
        if (downloadExpandAdapter != null) {
            downloadExpandAdapter.notifyItemChanged(0);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void r1(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.M0();
    }

    /* access modifiers changed from: private */
    public static final Unit s1(DownloadPanelFragment downloadPanelFragment, List list) {
        SwipeRefreshLayout swipeRefreshLayout;
        x xVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        x xVar2 = (x) downloadPanelFragment.getMViewBinding();
        if (!(xVar2 == null || (swipeRefreshLayout = xVar2.f76682c) == null || !swipeRefreshLayout.isRefreshing() || (xVar = (x) downloadPanelFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = xVar.f76682c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        if (downloadPanelFragment.f70920j) {
            downloadPanelFragment.f70920j = false;
            return Unit.f74408a;
        }
        N1(downloadPanelFragment, list, false, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t1(DownloadPanelFragment downloadPanelFragment, DownloadBean downloadBean) {
        SwipeRefreshLayout swipeRefreshLayout;
        x xVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        x xVar2 = (x) downloadPanelFragment.getMViewBinding();
        if (!(xVar2 == null || (swipeRefreshLayout = xVar2.f76682c) == null || !swipeRefreshLayout.isRefreshing() || (xVar = (x) downloadPanelFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = xVar.f76682c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        if (downloadBean != null) {
            a.C0299a aVar = lg.a.f27369a;
            int size = downloadBean.getSeriesList().size();
            a.C0299a.f(aVar, "LocalVideo", "updateSeries fragment, size = " + size, false, 4, (Object) null);
            downloadPanelFragment.v1(downloadBean.getSeriesList());
            downloadPanelFragment.i1(downloadBean);
            downloadPanelFragment.M1(downloadBean.getSeriesList(), false);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u1(DownloadPanelFragment downloadPanelFragment, BaseDto baseDto) {
        if (!Intrinsics.c(baseDto.getCode(), "0") || baseDto.getData() == null) {
            downloadPanelFragment.b1();
        } else {
            downloadPanelFragment.E1((MovieRecBean) baseDto.getData());
        }
        return Unit.f74408a;
    }

    private final void v1(List list) {
        List<DownloadBean> list2 = list;
        if (!list.isEmpty()) {
            boolean z10 = false;
            boolean z11 = false;
            for (DownloadBean downloadBean : list2) {
                if (!z10 && downloadBean.getStatus() < 10) {
                    z10 = true;
                }
                if (downloadBean.getAdProvide() != null || downloadBean.getWrapNativeManager() != null) {
                    z11 = true;
                }
            }
            if (!z10) {
                list.clear();
            } else if (!z11) {
                DownloadBean downloadBean2 = new DownloadBean(CommonLogUtil.TAG_AD, CommonLogUtil.TAG_AD, CommonLogUtil.TAG_AD, "", 0L, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                downloadBean2.setStatus(13);
                downloadBean2.setWrapNativeManager(this.f70926p);
                int p11 = com.transsion.ad.scene.a.p(com.transsion.ad.scene.a.f51559a, "DownloadTvListScene", 0, 2, (Object) null);
                if (p11 >= list.size()) {
                    list2.add(downloadBean2);
                } else {
                    list2.add(p11, downloadBean2);
                }
            }
        }
    }

    private final void w1() {
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            U0().S(this.f70923m, 9);
        }
    }

    /* JADX WARNING: type inference failed for: r2v15, types: [n6.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z1() {
        /*
            r69 = this;
            r0 = r69
            com.transsnet.downloader.adapter.DownloadExpandAdapter r1 = r0.f70911a
            if (r1 == 0) goto L_0x0160
            if (r1 == 0) goto L_0x0017
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L_0x0017
            boolean r1 = r1.isEmpty()
            r2 = 1
            if (r1 != r2) goto L_0x0017
            goto L_0x0160
        L_0x0017:
            com.transsnet.downloader.adapter.DownloadExpandAdapter r1 = r0.f70911a
            kotlin.jvm.internal.Intrinsics.e(r1)
            java.util.List r1 = r1.getData()
            java.util.Iterator r1 = r1.iterator()
        L_0x0024:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0049
            java.lang.Object r2 = r1.next()
            n6.a r2 = (n6.a) r2
            boolean r4 = r2 instanceof com.transsion.baselib.db.download.DownloadBean
            if (r4 == 0) goto L_0x0039
            r4 = r2
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            goto L_0x003a
        L_0x0039:
            r4 = r3
        L_0x003a:
            if (r4 == 0) goto L_0x0040
            java.lang.String r3 = r4.getSubjectId()
        L_0x0040:
            if (r3 == 0) goto L_0x0024
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x0024
            r3 = r2
        L_0x0049:
            if (r3 != 0) goto L_0x005b
            uh.b$a r1 = uh.b.f35468a
            android.app.Application r2 = com.blankj.utilcode.util.Utils.a()
            int r3 = com.tn.lib.widget.R$string.no_error_content
            java.lang.String r2 = r2.getString(r3)
            r1.e(r2)
            return
        L_0x005b:
            com.transsion.moviedetailapi.bean.Subject r1 = new com.transsion.moviedetailapi.bean.Subject
            r4 = r1
            r67 = 134217727(0x7ffffff, float:3.8518597E-34)
            r68 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = -1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r45, r46, r47, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68)
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            java.lang.String r2 = r3.getSubjectId()
            r1.setSubjectId(r2)
            java.lang.String r2 = r3.getOps()
            r1.setOps(r2)
            java.lang.String r2 = r3.getSubjectName()
            r1.setTitle(r2)
            com.transsion.baselib.db.download.DownloadBean$a r2 = com.transsion.baselib.db.download.DownloadBean.Companion
            int r4 = r3.getType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r2 = r2.a(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.setSubjectType(r2)
            boolean r2 = r3.isShotTV()
            if (r2 == 0) goto L_0x012e
            com.transsnet.downloader.DownloadManagerApi$a r2 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r3 = r2.a()
            android.content.Context r2 = r69.getContext()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.f(r2, r4)
            r4 = r2
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            java.lang.String r5 = r69.getPageName()
            java.lang.String r7 = r1.getOps()
            r13 = 384(0x180, float:5.38E-43)
            r14 = 0
            java.lang.String r6 = ""
            java.lang.String r8 = "download_subject"
            r9 = 1
            r11 = 0
            r12 = 0
            r10 = r1
            com.transsnet.downloader.DownloadManagerApi.e0(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        L_0x012e:
            com.transsnet.downloader.DownloadManagerApi$a r2 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r2 = r2.a()
            androidx.fragment.app.FragmentActivity r4 = r69.requireActivity()
            java.lang.String r5 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)
            com.transsnet.downloader.api.DownloadPageType r5 = com.transsnet.downloader.api.DownloadPageType.SERIES
            java.lang.String r6 = r5.getPageName()
            java.lang.String r7 = r3.getGroupId()
            java.lang.String r8 = r3.getOps()
            java.lang.String r3 = r3.getSourceUrl()
            if (r3 != 0) goto L_0x0153
            java.lang.String r3 = ""
        L_0x0153:
            r9 = r3
            r14 = 960(0x3c0, float:1.345E-42)
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r3 = r2
            r5 = r1
            com.transsnet.downloader.DownloadManagerApi.M(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L_0x0160:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadPanelFragment.z1():void");
    }

    public final void A1() {
        AdvRecyclerView advRecyclerView;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (advRecyclerView = xVar.f76681b) != null) {
            advRecyclerView.showData();
        }
    }

    public final BiddingNativeManager S0() {
        return this.f70925o;
    }

    public final BiddingNativeManager X0() {
        return this.f70926p;
    }

    /* renamed from: Y0 */
    public x getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        x c11 = x.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        initViewModel();
        initAdapter();
        m1();
        l1();
        this.f70922l = com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("download_transfer_later_guide", true);
        if (this.f70918h != DownloadPageType.DOWNLOAD.ordinal() && this.f70918h == DownloadPageType.SERIES.ordinal()) {
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadPanelFragment$initData$1(this, (Continuation<? super DownloadPanelFragment$initData$1>) null), 3, (Object) null);
        }
    }

    public void initView(View view, Bundle bundle) {
        SwipeRefreshLayout swipeRefreshLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        IAudioApi Q0 = Q0();
        if (Q0 != null) {
            Q0.addPlayerListener(this.f70929s);
        }
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            R0().e(this.f70930t);
        }
        x xVar = (x) getMViewBinding();
        if (xVar != null && (swipeRefreshLayout = xVar.f76682c) != null) {
            if (this.f70918h == DownloadPageType.SERIES.ordinal()) {
                swipeRefreshLayout.setEnabled(false);
            }
            swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.bg_01));
            swipeRefreshLayout.setColorSchemeColors(androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.main_gradient_center), androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.main_gradient_start));
            swipeRefreshLayout.setOnRefreshListener(new t0(this));
        }
    }

    public void lazyLoadData() {
        loadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        DownloadPanelForYouFootView downloadPanelForYouFootView = this.f70924n;
        if (downloadPanelForYouFootView != null) {
            downloadPanelForYouFootView.configChange();
        }
    }

    public void onCreate(Bundle bundle) {
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("extra_page_type");
        } else {
            i11 = 0;
        }
        this.f70918h = i11;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
    }

    public void onDestroy() {
        BiddingNativeManager biddingNativeManager;
        IAudioApi Q0 = Q0();
        if (Q0 != null) {
            Q0.removePlayerListener(this.f70929s);
        }
        super.onDestroy();
        if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
            BiddingNativeManager biddingNativeManager2 = this.f70925o;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.V();
            }
            R0().x(this.f70930t);
        } else if (this.f70918h == DownloadPageType.SERIES.ordinal() && (biddingNativeManager = this.f70926p) != null) {
            biddingNativeManager.V();
        }
        L0();
        this.f70927q = false;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.t(this);
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            x1();
        }
        if (isResumed() && z10) {
            this.f70928r.f();
        }
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        com.transsion.baseui.activity.k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onMemberStateChange() {
        BiddingNativeManager biddingNativeManager = this.f70925o;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f70925o = null;
        DownloadListManager.I(DownloadListManager.f2287m.a(), false, false, (BiddingNativeManager) null, 3, (Object) null);
    }

    public void onPause() {
        super.onPause();
        this.f70928r.f();
    }

    public void onResume() {
        super.onResume();
        DownloadPanelForYouFootView downloadPanelForYouFootView = this.f70924n;
        if (downloadPanelForYouFootView != null) {
            downloadPanelForYouFootView.onPageResume();
        }
    }

    public void onStart() {
        super.onStart();
        if (isVisible()) {
            if (this.f70919i) {
                this.f70919i = false;
            } else if (this.f70918h == DownloadPageType.DOWNLOAD.ordinal()) {
                DownloadListManager.a aVar = DownloadListManager.f2287m;
                DownloadListManager.I(aVar.a(), aVar.a().V(), false, this.f70925o, 2, (Object) null);
            }
        }
    }

    public void startLoading() {
        AdvRecyclerView advRecyclerView;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (advRecyclerView = xVar.f76681b) != null) {
            advRecyclerView.showProgress();
        }
    }

    public final void x1() {
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        DownloadListManager.I(aVar.a(), aVar.a().V(), false, this.f70925o, 2, (Object) null);
    }

    public final void y1(BiddingNativeManager biddingNativeManager) {
        this.f70926p = biddingNativeManager;
    }
}
