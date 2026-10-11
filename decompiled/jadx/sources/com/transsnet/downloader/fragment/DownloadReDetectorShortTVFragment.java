package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;
import com.noober.background.view.BLFrameLayout;
import com.noober.background.view.BLImageView;
import com.noober.background.view.BLView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.DefaultView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.DownloadShortTvEpListAdapter;
import com.transsnet.downloader.adapter.t;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.d0;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.widget.DownloadInfoExtendView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import hj.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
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
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import py.f0;
import ry.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 ±\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002²\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u00020$H\u0002¢\u0006\u0004\b7\u0010'J\u0019\u0010:\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b<\u00105J/\u0010B\u001a\u00020\u00052\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=2\u0006\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020$H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00052\u0006\u0010A\u001a\u00020$H\u0002¢\u0006\u0004\bD\u0010'J\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u0005H\u0002¢\u0006\u0004\bH\u0010\u0004J\u000f\u0010I\u001a\u00020\u001eH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u001eH\u0002¢\u0006\u0004\bK\u0010JJ)\u0010P\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020\u000f2\b\b\u0002\u0010O\u001a\u00020\u0012H\u0002¢\u0006\u0004\bP\u0010QJ\u0011\u0010R\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bR\u0010JJ\u000f\u0010S\u001a\u00020\u0005H\u0002¢\u0006\u0004\bS\u0010\u0004J\u0017\u0010U\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u0012H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u0012H\u0002¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020\u0012H\u0002¢\u0006\u0004\bX\u0010\u0014J\u0017\u0010Z\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\u0012H\u0002¢\u0006\u0004\bZ\u0010VJ\u0017\u0010[\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\u0012H\u0002¢\u0006\u0004\b[\u0010VJ\u0017\u0010\\\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b\\\u0010.JQ\u0010d\u001a\u00020\u00052\b\u0010]\u001a\u0004\u0018\u00010\u000f2\u0006\u0010^\u001a\u00020\u000f2\b\u0010_\u001a\u0004\u0018\u00010\u000f2\b\u0010`\u001a\u0004\u0018\u00010\u000f2\b\u0010a\u001a\u0004\u0018\u00010\u000f2\b\u0010b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010c\u001a\u00020\u000fH\u0002¢\u0006\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010gR\u001b\u0010p\u001a\u00020k8BX\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8BX\u0002¢\u0006\f\n\u0004\br\u0010m\u001a\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020v8BX\u0002¢\u0006\f\n\u0004\bw\u0010m\u001a\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010gR\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010gR$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020>0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020>0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010gR\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010gR\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010gR\u0018\u0010^\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010_\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010a\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010¡\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010|R\u0018\u0010£\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010|R\u0017\u0010¤\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010gR\u0019\u0010¦\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010¬\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010|R\"\u0010°\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010­\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001¨\u0006³\u0001"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorShortTVFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/f0;", "<init>", "()V", "", "initViewData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "A1", "(Landroid/view/LayoutInflater;)Lpy/f0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "onStart", "onDestroy", "b2", "initHistory", "initView", "Landroid/view/View;", "view", "V1", "(Landroid/view/View;)V", "T1", "Y1", "", "position", "U1", "(I)V", "p1", "loadData", "l2", "", "totalSize", "X1", "(J)V", "type", "Z1", "(Ljava/lang/String;)V", "Lcom/transsnet/downloader/bean/DownloadListBean;", "listBean", "n2", "(Lcom/transsnet/downloader/bean/DownloadListBean;)V", "totalEpisode", "m1", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "S1", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "n1", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "start", "end", "o2", "(Ljava/util/List;II)V", "o1", "showNotNetError", "k2", "showLoading", "j2", "w1", "()Landroid/view/View;", "v1", "Landroid/content/Context;", "context", "desText", "showRightBtn", "s1", "(Landroid/content/Context;Ljava/lang/String;Z)Landroid/view/View;", "r1", "W1", "selectAll", "c2", "(Z)V", "e2", "P1", "isSelected", "g2", "f2", "Q1", "pageName", "pageFrom", "subjectId", "postId", "ops", "resourceId", "taskId", "q1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "l", "I", "padding", "m", "itemHeight", "Lcom/transsnet/downloader/manager/StartDownloadHelper;", "n", "Lkotlin/Lazy;", "z1", "()Lcom/transsnet/downloader/manager/StartDownloadHelper;", "startDownloadHelper", "Lcom/transsion/baselib/db/video/ShortTVPlayDao;", "o", "x1", "()Lcom/transsion/baselib/db/video/ShortTVPlayDao;", "shortTVPlayDao", "Lry/f;", "p", "y1", "()Lry/f;", "shortTVReporter", "q", "Z", "isContentDataRequested", "Lcom/transsnet/downloader/adapter/DownloadShortTvEpListAdapter;", "r", "Lcom/transsnet/downloader/adapter/DownloadShortTvEpListAdapter;", "shortTVEpAdapter", "s", "curUnlockAllCount", "t", "perUnlockCount", "", "u", "Ljava/util/Map;", "unlockDownloadLst", "v", "inDownloadStatusMap", "w", "startPosition", "x", "endPosition", "y", "curDownloadTabPosition", "z", "Ljava/lang/String;", "A", "lastPageFrom", "Lcom/transsion/moviedetailapi/bean/Subject;", "B", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "C", "D", "groupId", "E", "F", "moduleName", "G", "scroll2Download", "H", "isSelectAll", "unableSize", "J", "formatSize", "Lcom/transsion/share/share/ShareDialogFragment;", "K", "Lcom/transsion/share/share/ShareDialogFragment;", "shareDialog", "L", "isRequestingData", "Lkotlin/Function0;", "M", "Lkotlin/jvm/functions/Function0;", "selectAllCallback", "N", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public class DownloadReDetectorShortTVFragment extends DownloadReDetectorBaseFragment<f0> {
    public static final a N = new a((DefaultConstructorMarker) null);
    private String A = "";
    /* access modifiers changed from: private */
    public Subject B;
    /* access modifiers changed from: private */
    public String C;
    private String D;
    private String E;
    private String F;
    private boolean G;
    private boolean H;
    private int I;
    private String J = "";
    private ShareDialogFragment K;
    private boolean L;
    private Function0 M;

    /* renamed from: l  reason: collision with root package name */
    private final int f71057l = a0.a(12.0f);

    /* renamed from: m  reason: collision with root package name */
    private final int f71058m = ((y.e() - a0.a(24.0f)) / 5);

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f71059n = LazyKt.b(new z3());

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f71060o = LazyKt.b(new a4());

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f71061p = LazyKt.b(new b4());

    /* renamed from: q  reason: collision with root package name */
    private boolean f71062q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public DownloadShortTvEpListAdapter f71063r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public int f71064s;

    /* renamed from: t  reason: collision with root package name */
    private int f71065t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final Map f71066u = new LinkedHashMap();

    /* renamed from: v  reason: collision with root package name */
    private final Map f71067v = new LinkedHashMap();

    /* renamed from: w  reason: collision with root package name */
    private int f71068w = 1;

    /* renamed from: x  reason: collision with root package name */
    private int f71069x = 1;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public int f71070y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public String f71071z = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorShortTVFragment a(String str, String str2, Subject subject, String str3, String str4, String str5, String str6, boolean z10) {
            DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = new DownloadReDetectorShortTVFragment();
            downloadReDetectorShortTVFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("extra_page_from", str), TuplesKt.a("extra_last_page_from", str2), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_subject_id", str3), TuplesKt.a("extra_group_id", str4), TuplesKt.a("extra_ops", str5), TuplesKt.a("extra_module_name", str6), TuplesKt.a("extra_download_scroll_to_download", Boolean.valueOf(z10))));
            return downloadReDetectorShortTVFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorShortTVFragment f71073a;

        c(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
            this.f71073a = downloadReDetectorShortTVFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            GridLayoutManager gridLayoutManager;
            int i13;
            f0 f0Var;
            TabLayout tabLayout;
            TabLayout.Tab tabAt;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            if (gridLayoutManager != null) {
                i13 = gridLayoutManager.findFirstVisibleItemPosition();
            } else {
                i13 = 0;
            }
            int i14 = (i13 + 24) / 25;
            if (i14 != this.f71073a.f71070y && (f0Var = (f0) this.f71073a.getMViewBinding()) != null && (tabLayout = f0Var.f76421t) != null && (tabAt = tabLayout.getTabAt(i14)) != null) {
                tabAt.select();
            }
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71074a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71074a = function1;
        }

        public final Function a() {
            return this.f71074a;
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
            this.f71074a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void B1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        downloadReDetectorShortTVFragment.m0();
    }

    /* access modifiers changed from: private */
    public static final void C1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Intrinsics.e(view);
        downloadReDetectorShortTVFragment.V1(view);
    }

    /* access modifiers changed from: private */
    public static final void D1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Intrinsics.e(view);
        downloadReDetectorShortTVFragment.T1(view);
    }

    /* access modifiers changed from: private */
    public static final void E1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Intrinsics.e(view);
        downloadReDetectorShortTVFragment.Y1(view);
    }

    /* access modifiers changed from: private */
    public static final void F1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        downloadReDetectorShortTVFragment.W1();
    }

    /* access modifiers changed from: private */
    public static final void G1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        downloadReDetectorShortTVFragment.W1();
    }

    /* access modifiers changed from: private */
    public static final void H1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Map map;
        long j11;
        b0 G2;
        Long l11;
        b0 F2;
        FrameLayout frameLayout;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            f0 f0Var = (f0) downloadReDetectorShortTVFragment.getMViewBinding();
            if (f0Var == null || (frameLayout = f0Var.f76408g) == null || frameLayout.getVisibility() != 0) {
                DownloadResourcesDetectorViewModel s02 = downloadReDetectorShortTVFragment.s0();
                if (s02 == null || (F2 = s02.F()) == null) {
                    map = null;
                } else {
                    map = (Map) F2.f();
                }
                if (map == null || map.isEmpty()) {
                    uh.b.f35468a.e(Utils.a().getString(com.transsnet.downloader.R$string.download_short_tv_unselected_toast));
                    return;
                }
                DownloadResourcesDetectorViewModel s03 = downloadReDetectorShortTVFragment.s0();
                if (s03 == null || (G2 = s03.G()) == null || (l11 = (Long) G2.f()) == null) {
                    j11 = 0;
                } else {
                    j11 = l11.longValue();
                }
                downloadReDetectorShortTVFragment.Q1(j11);
                return;
            }
            lg.a.f27369a.p("download", new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> 当前正在全选中"}, true);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit I1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, int i11) {
        downloadReDetectorShortTVFragment.U1(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DownloadListBean downloadListBean) {
        Integer num;
        String str;
        int i11;
        List data;
        downloadReDetectorShortTVFragment.j2();
        if (downloadListBean == null) {
            DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = downloadReDetectorShortTVFragment.f71063r;
            if (!(downloadShortTvEpListAdapter == null || (data = downloadShortTvEpListAdapter.getData()) == null || data.size() != 0)) {
                downloadReDetectorShortTVFragment.k2();
            }
            return Unit.f74408a;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadReDetectorShortTVFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        List<DownloadItem> items = downloadListBean.getItems();
        if (items != null) {
            num = Integer.valueOf(items.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, tag, "get data from  net, size = " + num, false, 4, (Object) null);
        Integer totalEpisode = downloadListBean.getTotalEpisode();
        if (totalEpisode != null && totalEpisode.intValue() == 0) {
            Subject subject = downloadReDetectorShortTVFragment.B;
            if (subject != null) {
                i11 = subject.getTotalEpisode();
            } else {
                i11 = 0;
            }
            downloadListBean.setTotalEpisode(Integer.valueOf(i11));
        }
        downloadReDetectorShortTVFragment.n2(downloadListBean);
        DownloadUtil downloadUtil = DownloadUtil.f2283a;
        Subject subject2 = downloadReDetectorShortTVFragment.B;
        String str2 = downloadReDetectorShortTVFragment.D;
        String str3 = downloadReDetectorShortTVFragment.f71071z;
        String str4 = downloadReDetectorShortTVFragment.A;
        String str5 = downloadReDetectorShortTVFragment.E;
        if (subject2 == null || (str = subject2.getTitle()) == null) {
            str = "";
        }
        downloadReDetectorShortTVFragment.o2(DownloadUtil.y(downloadUtil, downloadListBean, subject2, str2, str3, str4, str5, str, (List) null, 128, (Object) null), downloadListBean.getStartPosition(), downloadListBean.getEndPosition());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Map map) {
        downloadReDetectorShortTVFragment.p1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Long l11) {
        Intrinsics.e(l11);
        downloadReDetectorShortTVFragment.X1(l11.longValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, String str) {
        Intrinsics.e(str);
        downloadReDetectorShortTVFragment.Z1(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N1(Integer num) {
        int i11;
        if (num != null && num.intValue() == 0) {
            i11 = R$string.failed_toast;
        } else if (num != null && num.intValue() == 2) {
            i11 = com.transsnet.downloader.R$string.short_tv_favorite_remove_toast;
        } else {
            i11 = com.transsnet.downloader.R$string.short_tv_favorite_toast;
        }
        uh.b.f35468a.d(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, uy.c cVar) {
        BLImageView bLImageView;
        ShortTVFavInfo shortTVFavInfo;
        Intrinsics.h(cVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            if (!TextUtils.equals(cVar.c(), downloadReDetectorShortTVFragment.C)) {
                return Unit.f74408a;
            }
            Subject subject = downloadReDetectorShortTVFragment.B;
            if (!(subject == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null)) {
                shortTVFavInfo.setFavoriteNum(cVar.b());
                shortTVFavInfo.setHasFavorite(cVar.a());
            }
            f0 f0Var = (f0) downloadReDetectorShortTVFragment.getMViewBinding();
            if (!(f0Var == null || (bLImageView = f0Var.f76415n) == null)) {
                bLImageView.setSelected(cVar.a());
            }
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final boolean P1() {
        if (this.I < this.f71064s) {
            return true;
        }
        return false;
    }

    private final void Q1(long j11) {
        ProgressBar progressBar;
        int i11;
        BLFrameLayout bLFrameLayout;
        ProgressBar progressBar2;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        View view;
        b0 F2;
        Map map;
        DownloadBean downloadBean;
        if (!u0(j11)) {
            ArrayList arrayList = new ArrayList();
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (F2 = s02.F()) == null || (map = (Map) F2.f()) == null)) {
                for (Map.Entry entry : map.entrySet()) {
                    if (this.f71066u.containsKey(entry.getKey()) && (downloadBean = (DownloadBean) this.f71066u.get(entry.getKey())) != null) {
                        arrayList.add(downloadBean);
                    }
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.f(aVar, tag, "onDownload ", false, 4, (Object) null);
            f0 f0Var = (f0) getMViewBinding();
            if (!(f0Var == null || (view = f0Var.F) == null)) {
                jg.c.k(view);
            }
            f0 f0Var2 = (f0) getMViewBinding();
            if (!(f0Var2 == null || (appCompatImageView = f0Var2.f76411j) == null)) {
                jg.c.g(appCompatImageView);
            }
            f0 f0Var3 = (f0) getMViewBinding();
            if (!(f0Var3 == null || (appCompatTextView = f0Var3.f76423v) == null)) {
                jg.c.g(appCompatTextView);
            }
            f0 f0Var4 = (f0) getMViewBinding();
            if (!(f0Var4 == null || (progressBar2 = f0Var4.f76417p) == null)) {
                jg.c.k(progressBar2);
            }
            f0 f0Var5 = (f0) getMViewBinding();
            if (!(f0Var5 == null || (bLFrameLayout = f0Var5.f76407f) == null)) {
                jg.c.k(bLFrameLayout);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int i12 = 0;
            for (T next : arrayList) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                T t11 = (DownloadBean) next;
                String uuid = UUID.randomUUID().toString();
                Intrinsics.g(uuid, "toString(...)");
                t11.setTaskId(uuid);
                if (objectRef.element != null) {
                    int ep2 = t11.getEp();
                    DownloadBean downloadBean2 = (DownloadBean) objectRef.element;
                    if (downloadBean2 != null) {
                        i11 = downloadBean2.getEp();
                    } else {
                        i11 = 0;
                    }
                    if (ep2 >= i11) {
                        q1(this.f71071z, this.A, t11.getSubjectId(), t11.getPostId(), this.E, t11.getResourceId(), uuid);
                        lg.a.f27369a.p("download", new String[]{"剧集多资源，下载点击，开始下载: subjectId = " + t11.getSubjectId() + ",resourceId = " + t11.getResourceId() + ", name = " + t11.getTotalTitleName()}, true);
                        i12 = i13;
                    }
                }
                objectRef.element = t11;
                q1(this.f71071z, this.A, t11.getSubjectId(), t11.getPostId(), this.E, t11.getResourceId(), uuid);
                lg.a.f27369a.p("download", new String[]{"剧集多资源，下载点击，开始下载: subjectId = " + t11.getSubjectId() + ",resourceId = " + t11.getResourceId() + ", name = " + t11.getTotalTitleName()}, true);
                i12 = i13;
            }
            p0().D(arrayList);
            z1().f(arrayList);
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVFragment$onDownload$3(this, (Continuation<? super DownloadReDetectorShortTVFragment$onDownload$3>) null), 3, (Object) null);
            long size = ((long) ((arrayList.size() / 20) * 100)) + 300;
            f0 f0Var6 = (f0) getMViewBinding();
            if (f0Var6 != null && (progressBar = f0Var6.f76417p) != null) {
                progressBar.postDelayed(new d4(arrayList, this, objectRef), size);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void R1(java.util.List r5, com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment r6, kotlin.jvm.internal.Ref.ObjectRef r7) {
        /*
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r0 = r6.s0()
            if (r0 == 0) goto L_0x0018
            androidx.lifecycle.b0 r0 = r0.m()
            if (r0 == 0) goto L_0x0018
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.q(r1)
        L_0x0018:
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r0 = r6.s0()
            if (r0 == 0) goto L_0x0044
            androidx.lifecycle.b0 r0 = r0.i()
            if (r0 == 0) goto L_0x0044
            com.transsnet.downloader.viewmodel.b r1 = new com.transsnet.downloader.viewmodel.b
            int r2 = r5.size()
            java.lang.String r3 = r6.J
            T r7 = r7.element
            r4 = 0
            if (r7 == 0) goto L_0x0037
            kotlin.jvm.internal.Intrinsics.e(r7)
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            goto L_0x003e
        L_0x0037:
            java.lang.Object r5 = r5.get(r4)
            r7 = r5
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
        L_0x003e:
            r1.<init>(r2, r3, r7, r4)
            r0.q(r1)
        L_0x0044:
            r6.m0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment.R1(java.util.List, com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment, kotlin.jvm.internal.Ref$ObjectRef):void");
    }

    /* access modifiers changed from: private */
    public final void S1(TabLayout.Tab tab) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        f0 f0Var;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        if (tab != null && tab.isSelected()) {
            this.f71070y = tab.getPosition();
            int position = tab.getPosition() * 25;
            f0 f0Var2 = (f0) getMViewBinding();
            GridLayoutManager gridLayoutManager = null;
            if (f0Var2 == null || (recyclerView3 = f0Var2.f76419r) == null) {
                mVar = null;
            } else {
                mVar = recyclerView3.getLayoutManager();
            }
            if (mVar instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) mVar;
            }
            if (gridLayoutManager != null) {
                int findFirstCompletelyVisibleItemPosition = ((position - gridLayoutManager.findFirstCompletelyVisibleItemPosition()) / 5) * this.f71058m;
                f0 f0Var3 = (f0) getMViewBinding();
                if (f0Var3 != null && (recyclerView = f0Var3.f76419r) != null && recyclerView.canScrollVertically(findFirstCompletelyVisibleItemPosition) && (f0Var = (f0) getMViewBinding()) != null && (recyclerView2 = f0Var.f76419r) != null) {
                    recyclerView2.scrollBy(0, findFirstCompletelyVisibleItemPosition);
                }
            }
        }
    }

    private final void T1(View view) {
        boolean z10;
        ShortTVFavInfo shortTVFavInfo;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            f y12 = y1();
            String str = this.C;
            Subject subject = this.B;
            if (subject == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null) {
                z10 = false;
            } else {
                z10 = shortTVFavInfo.getHasFavorite();
            }
            y12.e(str, "", z10, "minitv_download");
            DownloadResourcesDetectorViewModel s02 = s0();
            if (s02 != null) {
                s02.f(this.B);
            }
        }
    }

    private final void U1(int i11) {
        long j11;
        b0 G2;
        b0 G3;
        b0 G4;
        Long l11;
        Long size;
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.f71063r;
        Intrinsics.e(downloadShortTvEpListAdapter);
        List data = downloadShortTvEpListAdapter.getData();
        if (i11 < data.size()) {
            my.c cVar = (my.c) data.get(i11);
            if (!cVar.b()) {
                if (cVar.c()) {
                    DownloadResourcesDetectorViewModel s02 = s0();
                    if (s02 != null) {
                        s02.L(cVar);
                    }
                    DownloadBean downloadBean = (DownloadBean) this.f71066u.get(Integer.valueOf(i11));
                    long j12 = 0;
                    if (downloadBean == null || (size = downloadBean.getSize()) == null) {
                        j11 = 0;
                    } else {
                        j11 = size.longValue();
                    }
                    DownloadResourcesDetectorViewModel s03 = s0();
                    if (!(s03 == null || (G4 = s03.G()) == null || (l11 = (Long) G4.f()) == null)) {
                        j12 = l11.longValue();
                    }
                    if (cVar.d()) {
                        cVar.g(false);
                        DownloadResourcesDetectorViewModel s04 = s0();
                        if (!(s04 == null || (G3 = s04.G()) == null)) {
                            G3.q(Long.valueOf(j12 - j11));
                        }
                    } else {
                        cVar.g(true);
                        DownloadResourcesDetectorViewModel s05 = s0();
                        if (!(s05 == null || (G2 = s05.G()) == null)) {
                            G2.q(Long.valueOf(j12 + j11));
                        }
                    }
                    DownloadShortTvEpListAdapter downloadShortTvEpListAdapter2 = this.f71063r;
                    if (downloadShortTvEpListAdapter2 != null) {
                        downloadShortTvEpListAdapter2.notifyItemChanged(i11, cVar);
                    }
                } else if (i11 == this.f71064s) {
                    l2();
                } else {
                    uh.b.f35468a.d(com.transsnet.downloader.R$string.unlock_in_order);
                }
            }
        }
    }

    private final void V1(View view) {
        String str;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Navigator c11 = TheRouter.c(ls.a.f75642a.b());
            Subject subject = this.B;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            Navigator.x(c11.K("id", str), requireContext(), (bg.c) null, 2, (Object) null);
            m0();
        }
    }

    private final void W1() {
        AppCompatImageView appCompatImageView;
        if (!com.transsion.baseui.util.c.f52699a.a(-912345, 1000)) {
            if (!P1()) {
                uh.b.f35468a.d(com.transsnet.downloader.R$string.download_no_options_toast);
                return;
            }
            f0 f0Var = (f0) getMViewBinding();
            if (f0Var != null && (appCompatImageView = f0Var.f76412k) != null) {
                boolean z10 = !appCompatImageView.isSelected();
                this.H = z10;
                c2(z10);
            }
        }
    }

    private final void X1(long j11) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        if (j11 <= 0) {
            f0 f0Var = (f0) getMViewBinding();
            if (f0Var != null && (appCompatTextView2 = f0Var.f76423v) != null) {
                appCompatTextView2.setText(Utils.a().getString(com.transsnet.downloader.R$string.str_download));
                return;
            }
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.v(aVar, tag, "observe totalSize:" + j11, false, 4, (Object) null);
        this.J = oh.b.a(j11, 1);
        f0 f0Var2 = (f0) getMViewBinding();
        if (f0Var2 != null && (appCompatTextView = f0Var2.f76423v) != null) {
            appCompatTextView.setText(Utils.a().getString(com.transsnet.downloader.R$string.str_download) + " · " + this.J);
        }
    }

    private final void Y1(View view) {
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            String str = null;
            f.g(y1(), this.C, (String) null, 2, (Object) null);
            if (this.K == null) {
                ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
                PostType postType = PostType.SHORT_TV_TYPE;
                String str2 = this.C;
                String value = ReportType.SUBJECT.getValue();
                Subject subject = this.B;
                if (subject != null) {
                    str = subject.getTitle();
                }
                ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar, postType, str2, "", value, str, (String) null, false, false, false, "subjectdetail", (String) null, (String) null, 3072, (Object) null);
                this.K = b11;
                if (b11 != null) {
                    b11.G0(new d());
                }
            }
            try {
                if (isAdded()) {
                    Context context = getContext();
                    m0();
                    ShareDialogFragment shareDialogFragment = this.K;
                    if (shareDialogFragment != null) {
                        shareDialogFragment.K0(context, "share");
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private final void Z1(String str) {
        int i11;
        int i12;
        String str2;
        Map map;
        int i13;
        b0 F2;
        int i14;
        my.c cVar;
        List data;
        List data2;
        List data3;
        b0 F3;
        List data4;
        int i15;
        List data5;
        List data6;
        int hashCode = str.hashCode();
        if (hashCode != -1747705881) {
            if (hashCode != 229859771) {
                if (hashCode == 298697238) {
                    str.equals("ad_cancel");
                    return;
                }
                return;
            } else if (!str.equals("ad_load_fail")) {
                return;
            }
        } else if (!str.equals("ad_success")) {
            return;
        }
        int i16 = this.f71069x;
        this.f71068w = i16 + 1;
        int i17 = i16 + this.f71065t;
        this.f71069x = i17;
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.f71063r;
        if (downloadShortTvEpListAdapter == null || (data6 = downloadShortTvEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data6.size();
        }
        if (i17 > i11) {
            DownloadShortTvEpListAdapter downloadShortTvEpListAdapter2 = this.f71063r;
            if (downloadShortTvEpListAdapter2 == null || (data5 = downloadShortTvEpListAdapter2.getData()) == null) {
                i15 = 0;
            } else {
                i15 = data5.size();
            }
            this.f71069x = i15;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "广告解锁成功 , 请求新数据， start：" + this.f71068w + ", end:" + this.f71069x, false, 4, (Object) null);
        d0 d0Var = d0.f71898a;
        String str3 = this.C;
        if (str3 == null) {
            str3 = "";
        }
        d0Var.g(str3, this.f71069x);
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter3 = this.f71063r;
        if (downloadShortTvEpListAdapter3 == null || (data4 = downloadShortTvEpListAdapter3.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data4.size();
        }
        if (i12 - this.f71064s <= this.f71065t) {
            str2 = Utils.a().getString(com.transsnet.downloader.R$string.download_short_tv_watch_ad_all);
        } else {
            str2 = String.valueOf((this.f71069x - this.f71068w) + 1);
        }
        Intrinsics.e(str2);
        new Handler().postDelayed(new e4(str2), 400);
        StringBuilder sb2 = new StringBuilder();
        int i18 = this.f71068w;
        int i19 = this.f71069x;
        if (i18 <= i19) {
            while (true) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(i18);
                if (i18 == i19) {
                    break;
                }
                i18++;
            }
        }
        f y12 = y1();
        Subject subject = this.B;
        String sb3 = sb2.toString();
        Intrinsics.g(sb3, "toString(...)");
        f.i(y12, subject, str, sb3, (String) null, 8, (Object) null);
        int i20 = this.f71064s;
        int i21 = this.f71069x;
        if (i20 < i21) {
            this.f71064s = i21;
            DownloadResourcesDetectorViewModel s02 = s0();
            if (s02 == null || (F3 = s02.F()) == null) {
                map = null;
            } else {
                map = (Map) F3.f();
            }
            if (map == null) {
                map = new LinkedHashMap();
            }
            DownloadShortTvEpListAdapter downloadShortTvEpListAdapter4 = this.f71063r;
            if (downloadShortTvEpListAdapter4 == null || (data3 = downloadShortTvEpListAdapter4.getData()) == null) {
                i13 = 0;
            } else {
                i13 = data3.size();
            }
            int i22 = this.f71069x;
            if (i13 >= i22) {
                for (int i23 = this.f71068w - 1; i23 < i22; i23++) {
                    DownloadShortTvEpListAdapter downloadShortTvEpListAdapter5 = this.f71063r;
                    if (downloadShortTvEpListAdapter5 == null || (data2 = downloadShortTvEpListAdapter5.getData()) == null) {
                        i14 = 0;
                    } else {
                        i14 = data2.size();
                    }
                    if (i23 < i14) {
                        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter6 = this.f71063r;
                        if (downloadShortTvEpListAdapter6 == null || (data = downloadShortTvEpListAdapter6.getData()) == null) {
                            cVar = null;
                        } else {
                            cVar = (my.c) data.get(i23);
                        }
                        if (cVar != null) {
                            if (this.H) {
                                cVar.g(true);
                                map.put(Integer.valueOf(i23), cVar);
                            }
                            cVar.f(true);
                            DownloadShortTvEpListAdapter downloadShortTvEpListAdapter7 = this.f71063r;
                            if (downloadShortTvEpListAdapter7 != null) {
                                downloadShortTvEpListAdapter7.notifyItemChanged(i23, cVar);
                            }
                        }
                    }
                }
            }
            DownloadResourcesDetectorViewModel s03 = s0();
            if (!(s03 == null || (F2 = s03.F()) == null)) {
                F2.q(map);
            }
        }
        loadData();
    }

    /* access modifiers changed from: private */
    public static final void a2(String str) {
        uh.b.f35468a.e(Utils.a().getString(com.transsnet.downloader.R$string.download_short_tv_unlock_success_toast, new Object[]{str}));
    }

    private final void b2() {
        String str;
        BiddingInterstitialManager.Companion companion = BiddingInterstitialManager.f51323w;
        com.transsion.ad.strategy.d dVar = com.transsion.ad.strategy.d.f51589a;
        Subject subject = this.B;
        String str2 = null;
        if (subject != null) {
            str = subject.getGenre();
        } else {
            str = null;
        }
        companion.a("ShortTvInterstitialScene", dVar.a(str));
        BiddingVideoManager.Companion companion2 = BiddingVideoManager.f51407w;
        Subject subject2 = this.B;
        if (subject2 != null) {
            str2 = subject2.getGenre();
        }
        companion2.a("ShortTvVideoScene", dVar.a(str2));
    }

    private final void c2(boolean z10) {
        FrameLayout frameLayout;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "selectAll click, selectAll = " + z10 + " ", false, 4, (Object) null);
        this.H = z10;
        if (this.L) {
            f0 f0Var = (f0) getMViewBinding();
            if (!(f0Var == null || (frameLayout = f0Var.f76408g) == null)) {
                jg.c.k(frameLayout);
            }
            this.M = new f4(this, z10);
            return;
        }
        e2(z10);
    }

    /* access modifiers changed from: private */
    public static final Unit d2(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, boolean z10) {
        downloadReDetectorShortTVFragment.e2(z10);
        downloadReDetectorShortTVFragment.M = null;
        return Unit.f74408a;
    }

    private final void e2(boolean z10) {
        if (this.f71064s > 30) {
            g2(z10);
        } else {
            f2(z10);
        }
    }

    private final void f2(boolean z10) {
        Map map;
        b0 G2;
        b0 F2;
        int i11;
        my.c cVar;
        DownloadBean downloadBean;
        long j11;
        Long size;
        List data;
        List data2;
        b0 F3;
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 == null || (F3 = s02.F()) == null) {
            map = null;
        } else {
            map = (Map) F3.f();
        }
        if (map == null) {
            map = new LinkedHashMap();
        }
        map.clear();
        int i12 = this.f71064s;
        long j12 = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.f71063r;
            if (downloadShortTvEpListAdapter == null || (data2 = downloadShortTvEpListAdapter.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data2.size();
            }
            if (i13 < i11) {
                DownloadShortTvEpListAdapter downloadShortTvEpListAdapter2 = this.f71063r;
                if (downloadShortTvEpListAdapter2 == null || (data = downloadShortTvEpListAdapter2.getData()) == null) {
                    cVar = null;
                } else {
                    cVar = (my.c) data.get(i13);
                }
                if (this.f71066u.containsKey(Integer.valueOf(i13)) && (((downloadBean = (DownloadBean) this.f71066u.get(Integer.valueOf(i13))) == null || !downloadBean.isUnable()) && cVar != null)) {
                    cVar.g(z10);
                    if (z10) {
                        if (downloadBean == null || (size = downloadBean.getSize()) == null) {
                            j11 = 0;
                        } else {
                            j11 = size.longValue();
                        }
                        j12 += j11;
                        map.put(Integer.valueOf(i13), cVar);
                    } else {
                        map.remove(Integer.valueOf(i13));
                    }
                }
            }
        }
        DownloadResourcesDetectorViewModel s03 = s0();
        if (!(s03 == null || (F2 = s03.F()) == null)) {
            F2.q(map);
        }
        DownloadResourcesDetectorViewModel s04 = s0();
        if (!(s04 == null || (G2 = s04.G()) == null)) {
            G2.q(Long.valueOf(j12));
        }
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter3 = this.f71063r;
        if (downloadShortTvEpListAdapter3 != null) {
            downloadShortTvEpListAdapter3.notifyItemRangeChanged(0, this.f71064s);
        }
    }

    private final void g2(boolean z10) {
        T t11;
        b0 F2;
        FrameLayout frameLayout;
        f0 f0Var = (f0) getMViewBinding();
        if (!(f0Var == null || (frameLayout = f0Var.f76408g) == null)) {
            jg.c.k(frameLayout);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 == null || (F2 = s02.F()) == null) {
            t11 = null;
        } else {
            t11 = (Map) F2.f();
        }
        objectRef.element = t11;
        if (t11 == null) {
            objectRef.element = new LinkedHashMap();
        }
        ((Map) objectRef.element).clear();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1(this, z10, objectRef, (Continuation<? super DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ShortTVPlayDao h2() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).x1();
    }

    /* access modifiers changed from: private */
    public static final f i2() {
        return new f();
    }

    private final void initHistory() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVFragment$initHistory$1(this, (Continuation<? super DownloadReDetectorShortTVFragment$initHistory$1>) null), 3, (Object) null);
    }

    private final void initView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        AppBarLayout appBarLayout;
        AppCompatTextView appCompatTextView;
        String str;
        f0 f0Var = (f0) getMViewBinding();
        if (!(f0Var == null || (appCompatTextView = f0Var.C) == null)) {
            Subject subject = this.B;
            if (subject != null) {
                str = subject.getTitle();
            } else {
                str = null;
            }
            appCompatTextView.setText(str);
        }
        f0 f0Var2 = (f0) getMViewBinding();
        if (!(f0Var2 == null || (appBarLayout = f0Var2.f76403b) == null)) {
            appBarLayout.setExpanded(!this.G);
        }
        f0 f0Var3 = (f0) getMViewBinding();
        if (!(f0Var3 == null || (recyclerView2 = f0Var3.f76419r) == null)) {
            int i11 = this.f71057l;
            recyclerView2.setPadding(i11, 0, i11, 0);
            recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getContext(), 5, 1, false));
            recyclerView2.addOnScrollListener(new c(this));
        }
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = new DownloadShortTvEpListAdapter();
        downloadShortTvEpListAdapter.l(new c4(this));
        this.f71063r = downloadShortTvEpListAdapter;
        f0 f0Var4 = (f0) getMViewBinding();
        if (f0Var4 != null && (recyclerView = f0Var4.f76419r) != null) {
            recyclerView.setAdapter(this.f71063r);
        }
    }

    private final void j2() {
        FrameLayout frameLayout;
        f0 f0Var = (f0) getMViewBinding();
        if (f0Var != null && (frameLayout = f0Var.f76409h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
        }
    }

    private final void k2() {
        FrameLayout frameLayout;
        f0 f0Var = (f0) getMViewBinding();
        if (f0Var != null && (frameLayout = f0Var.f76409h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(v1());
        }
    }

    private final void l2() {
        int i11;
        String str;
        b0 p11;
        b0 H2;
        b0 D2;
        List data;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "showWatchAd", false, 4, (Object) null);
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.f71063r;
        if (downloadShortTvEpListAdapter == null || (data = downloadShortTvEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        int i12 = i11 - this.f71064s;
        int i13 = this.f71065t;
        if (i12 <= i13) {
            str = Utils.a().getString(com.transsnet.downloader.R$string.download_short_tv_watch_ad_all);
        } else {
            str = String.valueOf(i13);
        }
        Intrinsics.e(str);
        DownloadResourcesDetectorViewModel s02 = s0();
        if (!(s02 == null || (D2 = s02.D()) == null)) {
            D2.q(str);
        }
        DownloadResourcesDetectorViewModel s03 = s0();
        if (!(s03 == null || (H2 = s03.H()) == null)) {
            H2.q(this.C);
        }
        DownloadResourcesDetectorViewModel s04 = s0();
        if (!(s04 == null || (p11 = s04.p()) == null)) {
            p11.q(6);
        }
        f.d(y1(), this.C, "dialog_minitv_download_unlock", (String) null, 4, (Object) null);
    }

    private final void loadData() {
        String str;
        if (m.f34545a.e()) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.f(aVar, tag, "loadData ,  startPosition:" + this.f71068w + ", endPosition:" + this.f71069x, false, 4, (Object) null);
            this.L = true;
            DownloadListManager a11 = DownloadListManager.f2287m.a();
            Subject subject = this.B;
            String str2 = null;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            int i11 = this.f71068w;
            int i12 = this.f71069x;
            Subject subject2 = this.B;
            if (subject2 != null) {
                str2 = subject2.getTitle();
            }
            DownloadListManager.N(a11, str, i11, i12, str2, 0, 16, (Object) null);
            return;
        }
        showNotNetError();
    }

    private final void m1(int i11) {
        TabLayout tabLayout;
        TabLayout tabLayout2;
        TabLayout tabLayout3;
        int i12 = (i11 + 24) / 25;
        if (i12 <= 1) {
            f0 f0Var = (f0) getMViewBinding();
            if (f0Var != null && (tabLayout3 = f0Var.f76421t) != null) {
                jg.c.g(tabLayout3);
                return;
            }
            return;
        }
        f0 f0Var2 = (f0) getMViewBinding();
        if (!(f0Var2 == null || (tabLayout2 = f0Var2.f76421t) == null)) {
            tabLayout2.removeAllTabs();
            tabLayout2.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b(this));
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 25;
            int i15 = i14 + 1;
            int i16 = RangesKt.i(i14 + 25, i11);
            f0 f0Var3 = (f0) getMViewBinding();
            if (!(f0Var3 == null || (tabLayout = f0Var3.f76421t) == null)) {
                TabLayout.Tab newTab = tabLayout.newTab();
                tabLayout.addTab(newTab.setText((CharSequence) i15 + "-" + i16));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final StartDownloadHelper m2() {
        return new StartDownloadHelper();
    }

    private final void n1(DownloadListBean downloadListBean) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Collection tags = downloadListBean.getTags();
        if (tags == null || tags.isEmpty()) {
            f0 f0Var = (f0) getMViewBinding();
            if (f0Var != null && (recyclerView = f0Var.f76420s) != null) {
                jg.c.g(recyclerView);
                return;
            }
            return;
        }
        List<String> tags2 = downloadListBean.getTags();
        Intrinsics.e(tags2);
        t tVar = new t(tags2);
        f0 f0Var2 = (f0) getMViewBinding();
        if (f0Var2 != null && (recyclerView2 = f0Var2.f76420s) != null) {
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView2.getContext());
            flexboxLayoutManager.c0(0);
            flexboxLayoutManager.d0(1);
            flexboxLayoutManager.e0(0);
            recyclerView2.setLayoutManager(flexboxLayoutManager);
            com.google.android.flexbox.d dVar = new com.google.android.flexbox.d(recyclerView2.getContext());
            dVar.l(3);
            dVar.i(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.space_short_tv_tag_decoration));
            recyclerView2.addItemDecoration(dVar);
            recyclerView2.setAdapter(tVar);
        }
    }

    private final void n2(DownloadListBean downloadListBean) {
        int i11;
        ShortTVFavInfo shortTVFavInfo;
        int i12;
        int i13;
        List data;
        String str;
        boolean z10;
        String subjectId;
        DownloadInfoExtendView downloadInfoExtendView;
        BLImageView bLImageView;
        boolean z11;
        AppCompatTextView appCompatTextView;
        ShapeableImageView shapeableImageView;
        String str2;
        String str3;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        Subject subject;
        String str4;
        boolean z12;
        String str5;
        int i14;
        if (!this.f71062q) {
            Integer totalEpisode = downloadListBean.getTotalEpisode();
            if (totalEpisode == null || totalEpisode.intValue() != 0) {
                int i15 = this.f71064s;
                Integer totalEpisode2 = downloadListBean.getTotalEpisode();
                if (totalEpisode2 != null) {
                    i11 = totalEpisode2.intValue();
                } else {
                    i11 = 1;
                }
                if (i15 > i11) {
                    Integer totalEpisode3 = downloadListBean.getTotalEpisode();
                    if (totalEpisode3 != null) {
                        i14 = totalEpisode3.intValue();
                    } else {
                        i14 = 1;
                    }
                    this.f71064s = i14;
                }
                if (this.B == null) {
                    this.B = new Subject(downloadListBean.getSubjectId(), Integer.valueOf(downloadListBean.getSubjectType()), downloadListBean.getSubjectTitle(), (String) null, (Cover) null, (String) null, downloadListBean.getDescription(), (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -72, 134217727, (DefaultConstructorMarker) null);
                }
                Subject subject2 = this.B;
                String str6 = null;
                if (subject2 != null) {
                    shortTVFavInfo = subject2.getShortTVFavInfo();
                } else {
                    shortTVFavInfo = null;
                }
                if (shortTVFavInfo == null && (subject = this.B) != null) {
                    ShortTVFavInfo shortTVFavInfo2 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo2 != null) {
                        str4 = shortTVFavInfo2.getFavoriteNum();
                    } else {
                        str4 = null;
                    }
                    ShortTVFavInfo shortTVFavInfo3 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo3 != null) {
                        z12 = shortTVFavInfo3.getHasFavorite();
                    } else {
                        z12 = false;
                    }
                    ShortTVFavInfo shortTVFavInfo4 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo4 != null) {
                        str5 = shortTVFavInfo4.getFavoriteTime();
                    } else {
                        str5 = null;
                    }
                    subject.setShortTVFavInfo(new ShortTVFavInfo(str4, z12, str5));
                }
                this.f71062q = true;
                f0 f0Var = (f0) getMViewBinding();
                if (!(f0Var == null || (appCompatTextView3 = f0Var.D) == null)) {
                    appCompatTextView3.setText(downloadListBean.getSubjectTitle());
                }
                f0 f0Var2 = (f0) getMViewBinding();
                if (!(f0Var2 == null || (appCompatTextView2 = f0Var2.C) == null)) {
                    appCompatTextView2.setText(downloadListBean.getSubjectTitle());
                }
                f0 f0Var3 = (f0) getMViewBinding();
                if (!(f0Var3 == null || (shapeableImageView = f0Var3.f76414m) == null)) {
                    f.a aVar = ej.f.f61182a;
                    Context requireContext = requireContext();
                    Intrinsics.g(requireContext, "requireContext(...)");
                    f.b m11 = aVar.m(requireContext);
                    Cover cover = downloadListBean.getCover();
                    if (cover == null || (str2 = cover.getUrl()) == null) {
                        str2 = "";
                    }
                    f.b c11 = m11.g(str2).i(R$color.module_04).m(shapeableImageView.getWidth()).c(shapeableImageView.getHeight());
                    Cover cover2 = downloadListBean.getCover();
                    if (cover2 == null || (str3 = cover2.getThumbnail()) == null) {
                        str3 = "";
                    }
                    c11.l(str3).d(shapeableImageView);
                }
                n1(downloadListBean);
                String genre = downloadListBean.getGenre();
                if (!(genre == null || genre.length() == 0)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    String releaseDate = downloadListBean.getReleaseDate();
                    if (releaseDate != null && releaseDate.length() > 0) {
                        Date l11 = com.blankj.utilcode.util.c0.l(downloadListBean.getReleaseDate(), "yyyy-MM-dd");
                        Calendar instance = Calendar.getInstance();
                        instance.setTime(l11);
                        stringBuffer.append(String.valueOf(instance.get(1)));
                    }
                    String genre2 = downloadListBean.getGenre();
                    if (genre2 != null && genre2.length() > 0) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(" • ");
                        }
                        String genre3 = downloadListBean.getGenre();
                        if (genre3 != null) {
                            str6 = StringsKt.Q(genre3, "，", " • ", false, 4, (Object) null);
                        }
                        stringBuffer.append(str6);
                    }
                    String countryName = downloadListBean.getCountryName();
                    if (countryName != null && countryName.length() > 0) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(" • ");
                        }
                        stringBuffer.append(downloadListBean.getCountryName());
                    }
                    f0 f0Var4 = (f0) getMViewBinding();
                    if (!(f0Var4 == null || (appCompatTextView = f0Var4.f76426y) == null)) {
                        appCompatTextView.setText(stringBuffer);
                    }
                }
                f0 f0Var5 = (f0) getMViewBinding();
                if (!(f0Var5 == null || (bLImageView = f0Var5.f76415n) == null)) {
                    ShortTVFavInfo shortTVFavInfo5 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo5 != null) {
                        z11 = shortTVFavInfo5.getHasFavorite();
                    } else {
                        z11 = false;
                    }
                    bLImageView.setSelected(z11);
                }
                f0 f0Var6 = (f0) getMViewBinding();
                if (!(f0Var6 == null || (downloadInfoExtendView = f0Var6.f76410i) == null)) {
                    String description = downloadListBean.getDescription();
                    if (description == null) {
                        description = "";
                    }
                    downloadInfoExtendView.showData(description);
                }
                Subject subject3 = this.B;
                if (subject3 != null) {
                    i12 = subject3.getTotalEpisode();
                } else {
                    i12 = 0;
                }
                Integer totalEpisode4 = downloadListBean.getTotalEpisode();
                if (totalEpisode4 != null) {
                    i13 = totalEpisode4.intValue();
                } else {
                    i13 = 0;
                }
                int max = Math.max(i12, i13);
                if (max > 0) {
                    m1(max);
                    for (int i16 = 0; i16 < max; i16++) {
                        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.f71063r;
                        if (!(downloadShortTvEpListAdapter == null || (data = downloadShortTvEpListAdapter.getData()) == null)) {
                            Subject subject4 = this.B;
                            if (subject4 == null || (subjectId = subject4.getSubjectId()) == null) {
                                str = "";
                            } else {
                                str = subjectId;
                            }
                            if (i16 < this.f71064s) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            data.add(new my.c(str, i16, z10, false, this.f71067v.containsKey(Integer.valueOf(i16)), 8, (DefaultConstructorMarker) null));
                        }
                    }
                    DownloadShortTvEpListAdapter downloadShortTvEpListAdapter2 = this.f71063r;
                    if (downloadShortTvEpListAdapter2 != null) {
                        downloadShortTvEpListAdapter2.notifyItemRangeChanged(0, max);
                    }
                }
            }
        }
    }

    private final void o1(int i11) {
        int i12 = this.f71064s;
        if (i11 >= i12) {
            this.L = false;
            Function0 function0 = this.M;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        int i13 = i12 - i11;
        if (i13 > 20) {
            this.f71068w = i11 + 1;
            this.f71069x = i11 + 20;
        } else {
            int i14 = i11 + 1;
            this.f71068w = i14;
            this.f71069x = (i14 + i13) - 1;
        }
        loadData();
    }

    private final void o2(List list, int i11, int i12) {
        Integer num;
        long j11;
        HashMap g11;
        b0 G2;
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter;
        int i13;
        my.c cVar;
        List data;
        List data2;
        long j12;
        b0 G3;
        Long l11;
        List list2 = list;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        if (list2 != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, tag, "updateList ,  size = " + num, false, 4, (Object) null);
        Collection collection = list2;
        if (collection == null || collection.isEmpty()) {
            this.L = false;
            Function0 function0 = this.M;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 == null || (G3 = s02.G()) == null || (l11 = (Long) G3.f()) == null) {
            j11 = 0;
        } else {
            j11 = l11.longValue();
        }
        String tag2 = getTAG();
        Intrinsics.g(tag2, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag2, "before curTotalSize:" + j11, false, 4, (Object) null);
        int size = collection.size();
        long j13 = j11;
        boolean z10 = false;
        for (int i14 = 0; i14 < size; i14++) {
            int i15 = (i11 + i14) - 1;
            DownloadBean downloadBean = (DownloadBean) list2.get(i14);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean.getUrl();
            }
            DownloadBean q11 = a11.q(resourceId);
            if (this.H) {
                if (q11 != null) {
                    q11.setCheck(true);
                }
                downloadBean.setCheck(true);
                Long size2 = downloadBean.getSize();
                if (size2 != null) {
                    j12 = size2.longValue();
                } else {
                    j12 = 0;
                }
                j13 += j12;
            }
            if (q11 != null) {
                q11.setUploadBy(downloadBean.getUploadBy());
                arrayList.add(q11);
                q11.setPosition(i15);
                this.f71066u.put(Integer.valueOf(i15), q11);
                a.C0299a aVar2 = lg.a.f27369a;
                String tag3 = getTAG();
                Intrinsics.g(tag3, "<get-TAG>(...)");
                a.C0299a.f(aVar2, tag3, "in download ep:" + q11.getEp() + ", status:" + q11.getStatus(), false, 4, (Object) null);
            } else {
                downloadBean.setPosition(i15);
                arrayList.add(downloadBean);
                this.f71066u.put(Integer.valueOf(i15), downloadBean);
            }
            if (q11 != null && q11.isUnable()) {
                this.I++;
                this.f71067v.put(Integer.valueOf(i15), q11);
                a.C0299a aVar3 = lg.a.f27369a;
                String tag4 = getTAG();
                Intrinsics.g(tag4, "<get-TAG>(...)");
                a.C0299a.v(aVar3, tag4, "unable index:" + i15 + "， plus size = " + this.I, false, 4, (Object) null);
                DownloadShortTvEpListAdapter downloadShortTvEpListAdapter2 = this.f71063r;
                if (downloadShortTvEpListAdapter2 == null || (data2 = downloadShortTvEpListAdapter2.getData()) == null) {
                    i13 = 0;
                } else {
                    i13 = data2.size();
                }
                if (i15 < i13) {
                    DownloadShortTvEpListAdapter downloadShortTvEpListAdapter3 = this.f71063r;
                    if (downloadShortTvEpListAdapter3 == null || (data = downloadShortTvEpListAdapter3.getData()) == null) {
                        cVar = null;
                    } else {
                        cVar = (my.c) CollectionsKt.l0(data, i15);
                    }
                    if (cVar != null) {
                        cVar.e(true);
                    }
                    z10 = true;
                }
            }
        }
        if (z10 && (downloadShortTvEpListAdapter = this.f71063r) != null) {
            downloadShortTvEpListAdapter.notifyItemRangeChanged(i11 - 1, list.size());
        }
        a.C0299a aVar4 = lg.a.f27369a;
        String tag5 = getTAG();
        Intrinsics.g(tag5, "<get-TAG>(...)");
        a.C0299a.v(aVar4, tag5, "update data curTotalSize:" + j13, false, 4, (Object) null);
        DownloadResourcesDetectorViewModel s03 = s0();
        if (!(s03 == null || (G2 = s03.G()) == null)) {
            G2.q(Long.valueOf(j13));
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            g11.put("size", String.valueOf(arrayList.size()));
        }
        o1(i12);
    }

    private final void p1() {
        int i11;
        boolean z10;
        AppCompatTextView appCompatTextView;
        boolean z11;
        int i12;
        AppCompatImageView appCompatImageView;
        b0 F2;
        Map map;
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 == null || (F2 = s02.F()) == null || (map = (Map) F2.f()) == null) {
            i11 = 0;
        } else {
            i11 = map.size();
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "checkSelectAll, selectedCount: " + i11 + ", curUnlockCount:" + this.f71064s + ", downloadize:" + this.f71067v.size(), false, 4, (Object) null);
        if (i11 == this.f71064s - this.f71067v.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.H = z10;
        f0 f0Var = (f0) getMViewBinding();
        if (!(f0Var == null || (appCompatImageView = f0Var.f76412k) == null)) {
            appCompatImageView.setSelected(this.H);
        }
        f0 f0Var2 = (f0) getMViewBinding();
        if (f0Var2 != null && (appCompatTextView = f0Var2.f76424w) != null) {
            if (i11 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            appCompatTextView.setVisibility(i12);
            appCompatTextView.setText(Utils.a().getString(com.transsnet.downloader.R$string.download_ep_selected_count, new Object[]{String.valueOf(i11)}));
        }
    }

    private final void q1(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("subject_id", str3);
        hashMap.put("post_id", str4);
        hashMap.put("ops", str5);
        hashMap.put("resource_id", str6);
        hashMap.put("task_id", str7);
        hashMap.put("module_name", this.F);
        i iVar = i.f61672a;
        if (str == null) {
            str = "download_click";
        }
        iVar.p(str, hashMap);
        Bundle bundle = new Bundle();
        bundle.putString("resource_id", str6);
        bundle.putString("subject_id", str3);
        com.transsion.baselib.report.e.f1667a.l("download_click", bundle, getContext());
    }

    private final View r1() {
        FrameLayout frameLayout;
        LayoutInflater from = LayoutInflater.from(requireContext());
        int i11 = R$layout.layout_download_short_tv_loading;
        f0 f0Var = (f0) getMViewBinding();
        if (f0Var != null) {
            frameLayout = f0Var.f76409h;
        } else {
            frameLayout = null;
        }
        return from.inflate(i11, frameLayout, false);
    }

    private final View s1(Context context, String str, boolean z10) {
        int i11;
        DefaultView defaultView = new DefaultView(context, DefaultView.ModelStyle.MODEL_STYLE_NIGHT);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_DES_BTN);
        defaultView.setDescText(str);
        defaultView.setDescTextColor(-1);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_NO_IMAGE);
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        defaultView.setBtnVisibility(i11);
        String string = context.getString(R$string.go_to_setting);
        Intrinsics.g(string, "getString(...)");
        defaultView.setBtnText(string);
        defaultView.setTipOperationVisibility(8);
        defaultView.setBtnBg(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.download_empty_btn_bg));
        defaultView.setBtnTextColor(-1);
        defaultView.setBackgroundColor(0);
        defaultView.setBtnClickListener(new h4(defaultView));
        defaultView.setLeftBtnVisibility(0);
        String string2 = context.getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setLeftBtnText(string2);
        defaultView.setLeftBtnBg(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.download_empty_btn_bg));
        defaultView.setLeftBtnTextColor(-1);
        defaultView.setLeftBtnClickListener(new i4(this, defaultView));
        defaultView.setTitleViewVisibility(8);
        int a11 = a0.a(16.0f);
        defaultView.setPadding(a11, a0.a(110.0f), a11, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final void showLoading() {
        FrameLayout frameLayout;
        f0 f0Var = (f0) getMViewBinding();
        if (f0Var != null && (frameLayout = f0Var.f76409h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(r1());
        }
    }

    private final void showNotNetError() {
        FrameLayout frameLayout;
        f0 f0Var = (f0) getMViewBinding();
        if (f0Var != null && (frameLayout = f0Var.f76409h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(w1());
        }
    }

    /* access modifiers changed from: private */
    public static final void t1(DefaultView defaultView, View view) {
        try {
            Result.Companion companion = Result.Companion;
            NetworkUtils.v();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final void u1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DefaultView defaultView, View view) {
        downloadReDetectorShortTVFragment.showLoading();
        downloadReDetectorShortTVFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final View v1() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        String string = Utils.a().getString(R$string.error_load_failed);
        Intrinsics.g(string, "getString(...)");
        return s1(requireContext, string, false);
    }

    private final View w1() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        String string = Utils.a().getString(R$string.no_network_title);
        Intrinsics.g(string, "getString(...)");
        return s1(requireContext, string, true);
    }

    /* access modifiers changed from: private */
    public final ShortTVPlayDao x1() {
        return (ShortTVPlayDao) this.f71060o.getValue();
    }

    private final ry.f y1() {
        return (ry.f) this.f71061p.getValue();
    }

    private final StartDownloadHelper z1() {
        return (StartDownloadHelper) this.f71059n.getValue();
    }

    /* renamed from: A1 */
    public f0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        f0 c11 = f0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        LinearLayoutCompat linearLayoutCompat;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        BLImageView bLImageView;
        BLImageView bLImageView2;
        BLView bLView;
        ImageView imageView;
        f0 f0Var = (f0) getMViewBinding();
        if (!(f0Var == null || (imageView = f0Var.f76413l) == null)) {
            imageView.setOnClickListener(new v3(this));
        }
        f0 f0Var2 = (f0) getMViewBinding();
        if (!(f0Var2 == null || (bLView = f0Var2.G) == null)) {
            bLView.setOnClickListener(new g4(this));
        }
        f0 f0Var3 = (f0) getMViewBinding();
        if (!(f0Var3 == null || (bLImageView2 = f0Var3.f76415n) == null)) {
            bLImageView2.setOnClickListener(new j4(this));
        }
        f0 f0Var4 = (f0) getMViewBinding();
        if (!(f0Var4 == null || (bLImageView = f0Var4.f76416o) == null)) {
            bLImageView.setOnClickListener(new k4(this));
        }
        f0 f0Var5 = (f0) getMViewBinding();
        if (!(f0Var5 == null || (appCompatTextView = f0Var5.A) == null)) {
            appCompatTextView.setOnClickListener(new l4(this));
        }
        f0 f0Var6 = (f0) getMViewBinding();
        if (!(f0Var6 == null || (appCompatImageView = f0Var6.f76412k) == null)) {
            appCompatImageView.setOnClickListener(new m4(this));
        }
        f0 f0Var7 = (f0) getMViewBinding();
        if (f0Var7 != null && (linearLayoutCompat = f0Var7.f76405d) != null) {
            linearLayoutCompat.setOnClickListener(new n4(this));
        }
    }

    public void initViewData() {
        initView();
        b2();
    }

    public void initViewModel() {
        b0 E2;
        b0 I2;
        b0 G2;
        b0 F2;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (F2 = s02.F()) == null)) {
                F2.j(parentFragment, new e(new o4(this)));
            }
            DownloadResourcesDetectorViewModel s03 = s0();
            if (!(s03 == null || (G2 = s03.G()) == null)) {
                G2.j(parentFragment, new e(new p4(this)));
            }
            DownloadResourcesDetectorViewModel s04 = s0();
            if (!(s04 == null || (I2 = s04.I()) == null)) {
                I2.j(parentFragment, new e(new q4(this)));
            }
            DownloadResourcesDetectorViewModel s05 = s0();
            if (!(s05 == null || (E2 = s05.E()) == null)) {
                E2.j(parentFragment, new e(new w3()));
            }
        }
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        x3 x3Var = new x3(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = uy.c.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, x3Var);
        Fragment parentFragment2 = getParentFragment();
        if (parentFragment2 != null) {
            int i11 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 0);
            DownloadListManager.a aVar = DownloadListManager.f2287m;
            aVar.a().r(i11);
            b0 b0Var = (b0) aVar.a().A().get(Integer.valueOf(i11));
            if (b0Var != null) {
                b0Var.j(parentFragment2, new e(new y3(this)));
            }
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar2, tag, "initViewModel ,loadData", false, 4, (Object) null);
        showLoading();
        loadData();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        Serializable serializable;
        String str3;
        String str4;
        String str5;
        boolean z10;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        String subjectId;
        String str6;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str7 = "";
        if (arguments == null || (str = arguments.getString("extra_page_from")) == null) {
            str = str7;
        }
        this.f71071z = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("extra_last_page_from")) == null) {
            str2 = str7;
        }
        this.A = str2;
        Bundle arguments3 = getArguments();
        String str8 = null;
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.B = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("extra_subject_id")) == null) {
            str3 = str7;
        }
        this.C = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("extra_ops")) == null) {
            str4 = str7;
        }
        this.E = str4;
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (str5 = arguments6.getString("extra_module_name")) == null) {
            str5 = str7;
        }
        this.F = str5;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z10 = arguments7.getBoolean("extra_download_scroll_to_download");
        } else {
            z10 = false;
        }
        this.G = z10;
        Subject subject = this.B;
        if (subject != null) {
            if (subject != null) {
                str6 = subject.getSubjectId();
            } else {
                str6 = null;
            }
            this.C = str6;
        }
        d0 d0Var = d0.f71898a;
        Subject subject2 = this.B;
        if (!(subject2 == null || (subjectId = subject2.getSubjectId()) == null)) {
            str7 = subjectId;
        }
        this.f71064s = d0Var.c(str7);
        this.f71065t = d0Var.e();
        int i11 = this.f71064s;
        if (i11 > 20) {
            i11 = 20;
        }
        this.f71069x = i11;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f71071z);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.A);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject3 = this.B;
            if (subject3 != null) {
                str8 = subject3.getSubjectId();
            }
            g13.put("subject_id", str8);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.E);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (!(logViewConfig5 == null || (g11 = logViewConfig5.g()) == null)) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
        ry.f.d(y1(), this.C, "dialog_minitv_download", (String) null, 4, (Object) null);
    }

    public void onDestroy() {
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().Y((b0) null);
        try {
            aVar.a().A().clear();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.onDestroy();
    }

    public void onStart() {
        super.onStart();
        initHistory();
    }

    public void retryLoadData() {
        List data;
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.f71063r;
        if (downloadShortTvEpListAdapter != null && (data = downloadShortTvEpListAdapter.getData()) != null && data.size() == 0) {
            showLoading();
            loadData();
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorShortTVFragment f71072a;

        b(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
            this.f71072a = downloadReDetectorShortTVFragment;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            this.f71072a.S1(tab);
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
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
