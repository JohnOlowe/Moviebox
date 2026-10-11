package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLConstraintLayout;
import com.noober.background.view.BLFrameLayout;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.view.DownloadMovieAdView;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.viewmodel.k0;
import com.transsnet.downloader.widget.DownloadGridTabView;
import com.transsnet.downloader.widget.DownloadResolutionTabView;
import com.transsnet.downloader.widget.e;
import hj.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import py.a0;
import ti.n;
import zm.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 °\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002±\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J%\u00100\u001a\u00020\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0$2\u0006\u0010/\u001a\u00020)H\u0002¢\u0006\u0004\b0\u0010,J\u000f\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u0010\u0004JI\u00108\u001a\u00020\u00052\u0006\u00103\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\b\u00104\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00105\u001a\u0004\u0018\u00010)2\b\b\u0002\u00106\u001a\u00020)2\b\b\u0002\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0005H\u0002¢\u0006\u0004\b:\u0010\u0004J)\u0010<\u001a\u00020;2\u0006\u00103\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\b\b\u0002\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0004\b<\u0010=J%\u0010A\u001a\u00020\u00052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0$2\u0006\u0010@\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0005H\u0002¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004JQ\u0010N\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010\u00102\u0006\u0010H\u001a\u00020\u00102\b\u0010I\u001a\u0004\u0018\u00010\u00102\b\u0010J\u001a\u0004\u0018\u00010\u00102\b\u0010K\u001a\u0004\u0018\u00010\u00102\b\u0010L\u001a\u0004\u0018\u00010\u00102\u0006\u0010M\u001a\u00020\u0010H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00052\u0006\u00103\u001a\u00020)H\u0002¢\u0006\u0004\bP\u0010QJ\u001d\u0010T\u001a\u00020\u00052\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0$H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0005H\u0002¢\u0006\u0004\bV\u0010\u0004J\u0017\u0010X\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u0010H\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0005H\u0002¢\u0006\u0004\bZ\u0010\u0004J\u000f\u0010[\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\u0004J'\u0010_\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u0013H\u0002¢\u0006\u0004\b_\u0010`R\u0016\u0010H\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010bR\u0018\u0010l\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010bR\u0018\u0010K\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010bR\u0018\u0010o\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010bR\u0018\u0010q\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010bR\u0016\u0010t\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010sR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010bR\u0015\u0010\u0001\u001a\u00020}8\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010R\u001b\u0010\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R \u0010\u0001\u001a\t\u0012\u0004\u0012\u00020>0\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010bR\u0018\u0010\u0001\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010sR \u0010¡\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u000f\n\u0005\by\u0010\u0001\u001a\u0006\b\u0001\u0010 \u0001R!\u0010¦\u0001\u001a\u00030¢\u00018BX\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R!\u0010«\u0001\u001a\u00030§\u00018BX\u0002¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010­\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u0010bR\u0018\u0010¯\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b®\u0001\u0010b¨\u0006²\u0001"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorGroupMainFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/a0;", "<init>", "()V", "", "initViewData", "onResume", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "x1", "(Landroid/view/LayoutInflater;)Lpy/a0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "v0", "x0", "w0", "y0", "onDestroy", "initView", "Lcom/transsnet/downloader/bean/DownloadListBean;", "listBean", "V1", "(Lcom/transsnet/downloader/bean/DownloadListBean;)V", "", "Lcom/transsion/moviedetailapi/bean/DownloadResolutionItem;", "resolutionList", "a2", "(Ljava/util/List;)Ljava/util/List;", "", "resolutionPosition", "G1", "(Ljava/util/List;I)V", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "dubsList", "dubsPosition", "A1", "I1", "l1", "resolution", "audioChannel", "season", "tabIndex", "isShowLoading", "d2", "(IILjava/lang/String;Ljava/lang/Integer;IZ)V", "z1", "Lcom/transsnet/downloader/fragment/DownloadReDetectorGroupFragment;", "n1", "(IIZ)Lcom/transsnet/downloader/fragment/DownloadReDetectorGroupFragment;", "Lcom/transsion/baselib/db/download/DownloadBean;", "selectedList", "selectAll", "Y1", "(Ljava/util/List;Z)V", "X1", "W1", "T1", "S1", "pageName", "pageFrom", "subjectId", "postId", "ops", "resourceId", "taskId", "t1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "b2", "(I)V", "Lcom/transsnet/downloader/widget/e;", "titleList", "E1", "(Ljava/util/List;)V", "m1", "title", "Z1", "(Ljava/lang/String;)V", "f2", "s1", "isVipSubject", "hasFreeEpisode", "isVipResource", "c2", "(ZZZ)V", "l", "Ljava/lang/String;", "m", "lastPageFrom", "Lcom/transsion/moviedetailapi/bean/Subject;", "n", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "o", "curSubjectId", "p", "groupId", "q", "r", "targetResourceId", "s", "moduleName", "t", "Z", "dialogStyle", "u", "isSelectAll", "", "v", "J", "localTotalSize", "w", "formatSize", "Lkotlinx/coroutines/n0;", "x", "Lkotlinx/coroutines/n0;", "downloadCoroutineScope", "y", "Lcom/transsnet/downloader/fragment/DownloadReDetectorGroupFragment;", "curFragment", "z", "I", "targetSeason", "A", "curSeason", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "B", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "commonNavigator", "C", "curTabIndex", "D", "curTotalEpisode", "Ljava/util/concurrent/CopyOnWriteArrayList;", "E", "Ljava/util/concurrent/CopyOnWriteArrayList;", "checkedList", "F", "Ljava/lang/Integer;", "currentResolution", "G", "currentResolutionPosition", "H", "selectedCurrentAudioSubjectId", "showPremiumIfNeed", "Lcom/transsnet/downloader/manager/StartDownloadHelper;", "Lkotlin/Lazy;", "w1", "()Lcom/transsnet/downloader/manager/StartDownloadHelper;", "startDownloadHelper", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "K", "v1", "()Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "groupMainViewModel", "Lcom/transsnet/downloader/viewmodel/k0;", "L", "u1", "()Lcom/transsnet/downloader/viewmodel/k0;", "detailDownloadViewModel", "M", "traceId", "N", "interceptTypeSceneId", "O", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadReDetectorGroupMainFragment extends DownloadReDetectorBaseFragment<a0> {
    public static final a O = new a((DefaultConstructorMarker) null);
    private int A = 1;
    private ORCommonNavigator B;
    private int C;
    private int D;
    /* access modifiers changed from: private */
    public CopyOnWriteArrayList E = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */
    public Integer F;
    private int G;
    private String H;
    private boolean I;
    private final Lazy J = LazyKt.b(new t2());
    private final Lazy K = LazyKt.b(new u2(this));
    private final Lazy L = FragmentViewModelLazyKt.a(this, Reflection.b(k0.class), new DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$1(this), new DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$2(this));
    /* access modifiers changed from: private */
    public String M = "";
    /* access modifiers changed from: private */
    public String N = "";
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f70983l = "";

    /* renamed from: m  reason: collision with root package name */
    private String f70984m = "";
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public Subject f70985n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public String f70986o;

    /* renamed from: p  reason: collision with root package name */
    private String f70987p;

    /* renamed from: q  reason: collision with root package name */
    private String f70988q;

    /* renamed from: r  reason: collision with root package name */
    private String f70989r;

    /* renamed from: s  reason: collision with root package name */
    private String f70990s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f70991t = true;

    /* renamed from: u  reason: collision with root package name */
    private boolean f70992u;

    /* renamed from: v  reason: collision with root package name */
    private long f70993v;

    /* renamed from: w  reason: collision with root package name */
    private String f70994w = "";

    /* renamed from: x  reason: collision with root package name */
    private final n0 f70995x = o0.a(y0.b());

    /* renamed from: y  reason: collision with root package name */
    private DownloadReDetectorGroupFragment f70996y;

    /* renamed from: z  reason: collision with root package name */
    private int f70997z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorGroupMainFragment a(String str, String str2, Subject subject, String str3, String str4, String str5, String str6, int i11, boolean z10) {
            DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = new DownloadReDetectorGroupMainFragment();
            downloadReDetectorGroupMainFragment.setArguments(d.b(TuplesKt.a("extra_page_from", str), TuplesKt.a("extra_last_page_from", str2), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_group_id", str3), TuplesKt.a("extra_ops", str4), TuplesKt.a("extra_target_resource_id", str5), TuplesKt.a("extra_module_name", str6), TuplesKt.a("extra_season", Integer.valueOf(i11)), TuplesKt.a("extra_dialog_style", Boolean.valueOf(z10))));
            return downloadReDetectorGroupMainFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorGroupMainFragment f70998a;

        b(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
            this.f70998a = downloadReDetectorGroupMainFragment;
        }

        public void a(MemberCheckResult memberCheckResult) {
            a.C0734a.f(this, memberCheckResult);
        }

        public void b(MemberCheckResult memberCheckResult) {
            a.C0734a.d(this, memberCheckResult);
        }

        public void c(MemberCheckResult memberCheckResult) {
            a.C0734a.g(this, memberCheckResult);
        }

        public void d(MemberCheckResult memberCheckResult) {
            a.C0734a.e(this, memberCheckResult);
        }

        public void e() {
            a.C0734a.c(this);
            this.f70998a.W1();
        }

        public void f(MemberCheckResult memberCheckResult) {
            a.C0734a.a(this, memberCheckResult);
        }

        public void onFail(String str) {
            Intrinsics.h(str, "errorMsg");
            a.C0734a.b(this, str);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "co_mem", "DownloadReDetectorGroupMainFragment --> onSelectAllClickIfNeed() --> 剧集全选 --> " + str, false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70999a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70999a = function1;
        }

        public final Function a() {
            return this.f70999a;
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
            this.f70999a.invoke(obj);
        }
    }

    private final void A1(List list, int i11) {
        DownloadResolutionTabView downloadResolutionTabView;
        DownloadResolutionTabView downloadResolutionTabView2;
        DownloadResourcesDetectorViewModel s02;
        b0 o11;
        DownloadResolutionTabView downloadResolutionTabView3;
        a0 a0Var = (a0) getMViewBinding();
        if (!(a0Var == null || (downloadResolutionTabView3 = a0Var.A) == null)) {
            downloadResolutionTabView3.setAudioClickListener(new v2(this));
        }
        Fragment parentFragment = getParentFragment();
        if (!(parentFragment == null || (s02 = s0()) == null || (o11 = s02.o()) == null)) {
            o11.j(parentFragment, new c(new c2(this)));
        }
        a0 a0Var2 = (a0) getMViewBinding();
        if (!(a0Var2 == null || (downloadResolutionTabView2 = a0Var2.A) == null)) {
            downloadResolutionTabView2.setAudioItemClickListener(new d2(this));
        }
        a0 a0Var3 = (a0) getMViewBinding();
        if (a0Var3 != null && (downloadResolutionTabView = a0Var3.A) != null) {
            downloadResolutionTabView.setAudioContentData(list, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit B1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        b0 p11;
        DownloadResourcesDetectorViewModel s02 = downloadReDetectorGroupMainFragment.s0();
        if (!(s02 == null || (p11 = s02.p()) == null)) {
            p11.q(9);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DubsInfo dubsInfo) {
        DownloadResolutionTabView downloadResolutionTabView;
        b0 g11;
        BLFrameLayout bLFrameLayout;
        String subjectId = dubsInfo.getSubjectId();
        if (subjectId != null) {
            a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
            if (!(a0Var == null || (bLFrameLayout = a0Var.f76288f) == null)) {
                jg.c.k(bLFrameLayout);
            }
            downloadReDetectorGroupMainFragment.f70986o = subjectId;
            DownloadResourcesDetectorViewModel s02 = downloadReDetectorGroupMainFragment.s0();
            if (!(s02 == null || (g11 = s02.g()) == null)) {
                g11.q(subjectId);
            }
            DownloadResourcesDetectorViewModel s03 = downloadReDetectorGroupMainFragment.s0();
            if (s03 != null) {
                s03.u(subjectId);
            }
            a0 a0Var2 = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
            if (!(a0Var2 == null || (downloadResolutionTabView = a0Var2.A) == null)) {
                downloadResolutionTabView.updateAudioTrack(dubsInfo.getLanName());
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int i11, DubsInfo dubsInfo) {
        b0 g11;
        BLFrameLayout bLFrameLayout;
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        String subjectId = dubsInfo.getSubjectId();
        if (subjectId != null) {
            a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
            if (!(a0Var == null || (bLFrameLayout = a0Var.f76288f) == null)) {
                jg.c.k(bLFrameLayout);
            }
            downloadReDetectorGroupMainFragment.f70986o = subjectId;
            DownloadResourcesDetectorViewModel s02 = downloadReDetectorGroupMainFragment.s0();
            if (!(s02 == null || (g11 = s02.g()) == null)) {
                g11.q(downloadReDetectorGroupMainFragment.f70986o);
            }
            downloadReDetectorGroupMainFragment.getTAG();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("initAudioTab: 切换音轨到:");
            sb2.append(dubsInfo);
            DownloadResourcesDetectorViewModel s03 = downloadReDetectorGroupMainFragment.s0();
            if (s03 != null) {
                s03.u(subjectId);
            }
        }
        return Unit.f74408a;
    }

    private final void E1(List list) {
        DownloadGridTabView downloadGridTabView;
        a0 a0Var = (a0) getMViewBinding();
        if (a0Var != null && (downloadGridTabView = a0Var.f76308z) != null) {
            downloadGridTabView.setItemClickCallback(new n2(this, list));
            downloadGridTabView.setDataList(list);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List list, int i11, e eVar) {
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadReDetectorGroupMainFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        Integer num = downloadReDetectorGroupMainFragment.F;
        a.C0299a.f(aVar, tag, "ep tab click, resolution:" + num + ", index:" + i11, false, 4, (Object) null);
        downloadReDetectorGroupMainFragment.Z1(((e) list.get(i11)).a());
        Integer num2 = downloadReDetectorGroupMainFragment.F;
        if (num2 != null) {
            e2(downloadReDetectorGroupMainFragment, num2.intValue(), downloadReDetectorGroupMainFragment.G, downloadReDetectorGroupMainFragment.f70986o, (Integer) null, i11, false, 40, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void G1(List list, int i11) {
        DownloadResolutionTabView downloadResolutionTabView;
        DownloadResolutionTabView downloadResolutionTabView2;
        a0 a0Var = (a0) getMViewBinding();
        if (!(a0Var == null || (downloadResolutionTabView2 = a0Var.A) == null)) {
            downloadResolutionTabView2.setResolutionItemClickListener(new e2(this));
        }
        a0 a0Var2 = (a0) getMViewBinding();
        if (a0Var2 != null && (downloadResolutionTabView = a0Var2.A) != null) {
            downloadResolutionTabView.setResolutionContentData(list, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit H1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int i11, DownloadResolutionItem downloadResolutionItem) {
        Intrinsics.h(downloadResolutionItem, WebConstants.FIELD_ITEM);
        downloadReDetectorGroupMainFragment.b2(downloadResolutionItem.getResolution());
        e2(downloadReDetectorGroupMainFragment, downloadResolutionItem.getResolution(), i11, downloadReDetectorGroupMainFragment.f70986o, (Integer) null, 0, false, 24, (Object) null);
        return Unit.f74408a;
    }

    private final void I1() {
        DownloadResolutionTabView downloadResolutionTabView;
        DownloadResourcesDetectorViewModel s02;
        b0 z10;
        Fragment parentFragment = getParentFragment();
        if (!(parentFragment == null || (s02 = s0()) == null || (z10 = s02.z()) == null)) {
            z10.j(parentFragment, new c(new f2(this)));
        }
        a0 a0Var = (a0) getMViewBinding();
        if (a0Var != null && (downloadResolutionTabView = a0Var.A) != null) {
            downloadResolutionTabView.setSeasonClickListener(new g2(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit J1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Integer num) {
        int i11;
        int i12;
        Integer resolution;
        DownloadResolutionTabView downloadResolutionTabView;
        a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
        if (!(a0Var == null || (downloadResolutionTabView = a0Var.A) == null)) {
            Intrinsics.e(num);
            downloadResolutionTabView.setSeason(num.intValue());
        }
        Integer num2 = downloadReDetectorGroupMainFragment.F;
        if (num2 != null) {
            i11 = num2.intValue();
        } else {
            i11 = 360;
        }
        e2(downloadReDetectorGroupMainFragment, i11, downloadReDetectorGroupMainFragment.G, downloadReDetectorGroupMainFragment.f70986o, num, 0, false, 16, (Object) null);
        downloadReDetectorGroupMainFragment.m1();
        DownloadListBean downloadListBean = (DownloadListBean) downloadReDetectorGroupMainFragment.v1().s().f();
        if (downloadListBean == null || (resolution = downloadListBean.getResolution()) == null) {
            i12 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 0);
        } else {
            i12 = resolution.intValue();
        }
        downloadReDetectorGroupMainFragment.b2(i12);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        b0 p11;
        DownloadResourcesDetectorViewModel s02 = downloadReDetectorGroupMainFragment.s0();
        if (!(s02 == null || (p11 = s02.p()) == null)) {
            p11.q(8);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void L1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        downloadReDetectorGroupMainFragment.m0();
    }

    /* access modifiers changed from: private */
    public static final void M1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        downloadReDetectorGroupMainFragment.X1();
    }

    /* access modifiers changed from: private */
    public static final void N1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        downloadReDetectorGroupMainFragment.X1();
    }

    /* access modifiers changed from: private */
    public static final void O1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        DownloadMovieAdView downloadMovieAdView;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
        } else if (downloadReDetectorGroupMainFragment.E.isEmpty()) {
            uh.b.f35468a.d(com.transsnet.downloader.R$string.download_unselected_tips);
        } else {
            DownloadBean downloadBean = (DownloadBean) CollectionsKt.k0(downloadReDetectorGroupMainFragment.E);
            if (downloadBean != null) {
                com.transsion.baselib.report.launch.b.f1681a.b().putInt("download_last_resolution", downloadBean.getResolution());
            }
            a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
            if (!(a0Var == null || (downloadMovieAdView = a0Var.B) == null)) {
                downloadMovieAdView.download();
            }
            a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorGroupMainFragment --> btnDownload{} --> 点进下载按钮", false, 4, (Object) null);
            downloadReDetectorGroupMainFragment.u1().b().q(Boolean.TRUE);
            t1 unused = k.d(v.a(downloadReDetectorGroupMainFragment), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorGroupMainFragment$initView$4$2(downloadReDetectorGroupMainFragment, (Continuation<? super DownloadReDetectorGroupMainFragment$initView$4$2>) null), 3, (Object) null);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit P1(com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment r6, com.transsion.moviedetailapi.bean.DubsInfoData r7) {
        /*
            if (r7 == 0) goto L_0x008c
            java.util.List r7 = r7.getDubs()
            if (r7 == 0) goto L_0x008c
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x001d
            java.lang.String r0 = r6.f70986o
            if (r0 == 0) goto L_0x0083
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r2 = r6.s0()
            if (r2 == 0) goto L_0x0083
            r2.u(r0)
            goto L_0x0083
        L_0x001d:
            com.transsion.moviedetailapi.bean.Subject r0 = r6.f70985n
            r2 = 0
            if (r0 == 0) goto L_0x0027
            java.lang.String r0 = r0.getSubjectId()
            goto L_0x0028
        L_0x0027:
            r0 = r2
        L_0x0028:
            r6.f70986o = r0
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r0 = r6.s0()
            if (r0 == 0) goto L_0x003b
            androidx.lifecycle.b0 r0 = r0.g()
            if (r0 == 0) goto L_0x003b
            java.lang.String r3 = r6.f70986o
            r0.q(r3)
        L_0x003b:
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0042:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0064
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.transsion.moviedetailapi.bean.DubsInfo r4 = (com.transsion.moviedetailapi.bean.DubsInfo) r4
            java.lang.String r4 = r4.getSubjectId()
            com.transsion.moviedetailapi.bean.Subject r5 = r6.f70985n
            if (r5 == 0) goto L_0x005c
            java.lang.String r5 = r5.getSubjectId()
            goto L_0x005d
        L_0x005c:
            r5 = r2
        L_0x005d:
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0042
            r2 = r3
        L_0x0064:
            com.transsion.moviedetailapi.bean.DubsInfo r2 = (com.transsion.moviedetailapi.bean.DubsInfo) r2
            if (r2 == 0) goto L_0x0070
            r0 = 1
            r2.setSelected(r0)
            int r1 = r7.indexOf(r2)
        L_0x0070:
            com.transsion.moviedetailapi.bean.Subject r0 = r6.f70985n
            if (r0 == 0) goto L_0x0083
            java.lang.String r0 = r0.getSubjectId()
            if (r0 == 0) goto L_0x0083
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r2 = r6.s0()
            if (r2 == 0) goto L_0x0083
            r2.u(r0)
        L_0x0083:
            java.util.Collection r7 = (java.util.Collection) r7
            java.util.List r7 = kotlin.collections.CollectionsKt.U0(r7)
            r6.A1(r7, r1)
        L_0x008c:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment.P1(com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment, com.transsion.moviedetailapi.bean.DubsInfoData):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit Q1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DownloadListBean downloadListBean) {
        downloadReDetectorGroupMainFragment.V1(downloadListBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x013a, code lost:
        if (r1.intValue() != r3) goto L_0x013d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0152, code lost:
        if (r1.intValue() != r3) goto L_0x019a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0156, code lost:
        if (r9.f70997z > 0) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0158, code lost:
        r9.f70997z = r9.A;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x015c, code lost:
        r1 = r24.s0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0160, code lost:
        if (r1 == null) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0162, code lost:
        r1 = r1.h();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0166, code lost:
        if (r1 == null) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0168, code lost:
        r1.q(java.lang.Integer.valueOf(r9.f70997z));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0171, code lost:
        r10 = r24.v1();
        r11 = r9.f70986o;
        r1 = r9.f70985n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0179, code lost:
        if (r1 == null) goto L_0x0181;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x017b, code lost:
        r12 = r1.getTitle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0181, code lost:
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0182, code lost:
        com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r10, r11, r12, 0, (java.lang.String) null, 1, 0, 0, 0, 0, 0, r25, 1000, (java.lang.Object) null);
        r11 = r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit R1(com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment r24, int r25, com.transsion.moviedetailapi.bean.ResourcesSeasonList r26) {
        /*
            r9 = r24
            r0 = r25
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r24.getTAG()
            java.lang.String r7 = "<get-TAG>(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r7)
            int r3 = r9.A
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "获取当前季跟分辨率的信息,resolution:"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r5 = "， , curSeason:"
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            com.transsion.moviedetailapi.bean.Subject r1 = r9.f70985n
            r2 = 0
            if (r1 == 0) goto L_0x0040
            if (r26 == 0) goto L_0x003c
            java.lang.Integer r3 = r26.getSubjectType()
            goto L_0x003d
        L_0x003c:
            r3 = r2
        L_0x003d:
            r1.setSubjectType(r3)
        L_0x0040:
            g4.a r1 = r24.getMViewBinding()
            py.a0 r1 = (py.a0) r1
            if (r1 == 0) goto L_0x004f
            com.noober.background.view.BLFrameLayout r1 = r1.f76288f
            if (r1 == 0) goto L_0x004f
            jg.c.g(r1)
        L_0x004f:
            if (r26 == 0) goto L_0x01e8
            java.util.List r8 = r26.getSeasons()
            if (r8 == 0) goto L_0x01e8
            r1 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r3 = r1.iterator()
        L_0x005e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0074
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.transsion.moviedetailapi.bean.ResourcesSeason r5 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r5
            int r5 = r5.getSe()
            int r6 = r9.A
            if (r5 != r6) goto L_0x005e
            goto L_0x0075
        L_0x0074:
            r4 = r2
        L_0x0075:
            com.transsion.moviedetailapi.bean.ResourcesSeason r4 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r4
            if (r4 == 0) goto L_0x007e
            int r1 = r4.getSe()
            goto L_0x00bc
        L_0x007e:
            java.util.Iterator r1 = r1.iterator()
            boolean r3 = r1.hasNext()
            if (r3 != 0) goto L_0x008a
            r3 = r2
            goto L_0x00b1
        L_0x008a:
            java.lang.Object r3 = r1.next()
            boolean r4 = r1.hasNext()
            if (r4 != 0) goto L_0x0095
            goto L_0x00b1
        L_0x0095:
            r4 = r3
            com.transsion.moviedetailapi.bean.ResourcesSeason r4 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r4
            int r4 = r4.getSe()
        L_0x009c:
            java.lang.Object r5 = r1.next()
            r6 = r5
            com.transsion.moviedetailapi.bean.ResourcesSeason r6 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r6
            int r6 = r6.getSe()
            if (r4 <= r6) goto L_0x00ab
            r3 = r5
            r4 = r6
        L_0x00ab:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L_0x009c
        L_0x00b1:
            com.transsion.moviedetailapi.bean.ResourcesSeason r3 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r3
            if (r3 == 0) goto L_0x00ba
            int r1 = r3.getSe()
            goto L_0x00bc
        L_0x00ba:
            int r1 = r9.A
        L_0x00bc:
            r9.A = r1
            com.transsnet.downloader.util.DownloadUtil r3 = com.transsnet.downloader.util.DownloadUtil.f2283a
            kotlin.Pair r1 = r3.A(r8, r1, r0)
            java.lang.Object r3 = r1.getFirst()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r4 = r1 + 19
            int r4 = kotlin.ranges.RangesKt.i(r4, r3)
            lg.a$a r10 = lg.a.f27369a
            java.lang.String r11 = r24.getTAG()
            kotlin.jvm.internal.Intrinsics.g(r11, r7)
            int r5 = r9.A
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "加载第一刷数据，curSeason:"
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = ", start:"
            r6.append(r5)
            r6.append(r1)
            java.lang.String r1 = ", end:"
            r6.append(r1)
            r6.append(r4)
            java.lang.String r1 = ", total:"
            r6.append(r1)
            r6.append(r3)
            java.lang.String r1 = ", resolution:"
            r6.append(r1)
            r6.append(r0)
            java.lang.String r1 = "， audioChannel"
            r6.append(r1)
            java.lang.String r12 = r6.toString()
            r14 = 4
            r15 = 0
            r13 = 0
            lg.a.C0299a.f(r10, r11, r12, r13, r14, r15)
            com.transsion.moviedetailapi.bean.Subject r1 = r9.f70985n
            if (r1 == 0) goto L_0x013d
            java.lang.Integer r1 = r1.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.TV
            int r3 = r3.getValue()
            if (r1 != 0) goto L_0x0136
            goto L_0x013d
        L_0x0136:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x013d
            goto L_0x0154
        L_0x013d:
            com.transsion.moviedetailapi.bean.Subject r1 = r9.f70985n
            if (r1 == 0) goto L_0x019a
            java.lang.Integer r1 = r1.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.EDUCATION
            int r3 = r3.getValue()
            if (r1 != 0) goto L_0x014e
            goto L_0x019a
        L_0x014e:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x019a
        L_0x0154:
            int r1 = r9.f70997z
            if (r1 > 0) goto L_0x015c
            int r1 = r9.A
            r9.f70997z = r1
        L_0x015c:
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r1 = r24.s0()
            if (r1 == 0) goto L_0x0171
            androidx.lifecycle.b0 r1 = r1.h()
            if (r1 == 0) goto L_0x0171
            int r3 = r9.f70997z
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.q(r3)
        L_0x0171:
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r10 = r24.v1()
            java.lang.String r11 = r9.f70986o
            com.transsion.moviedetailapi.bean.Subject r1 = r9.f70985n
            if (r1 == 0) goto L_0x0181
            java.lang.String r1 = r1.getTitle()
            r12 = r1
            goto L_0x0182
        L_0x0181:
            r12 = r2
        L_0x0182:
            r22 = 1000(0x3e8, float:1.401E-42)
            r23 = 0
            r13 = 0
            r14 = 0
            r15 = 1
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = r25
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r11 = r8
            goto L_0x01c4
        L_0x019a:
            r0 = 0
            r9.A = r0
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r1 = r24.s0()
            if (r1 == 0) goto L_0x01b0
            androidx.lifecycle.b0 r1 = r1.h()
            if (r1 == 0) goto L_0x01b0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.q(r0)
        L_0x01b0:
            r0 = 1
            r9.I = r0
            java.lang.String r3 = r9.f70986o
            r7 = 56
            r10 = 0
            r1 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r24
            r11 = r8
            r8 = r10
            e2(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L_0x01c4:
            g4.a r0 = r24.getMViewBinding()
            py.a0 r0 = (py.a0) r0
            if (r0 == 0) goto L_0x01d7
            com.transsnet.downloader.widget.DownloadResolutionTabView r0 = r0.A
            if (r0 == 0) goto L_0x01d7
            int r1 = r11.size()
            r0.setSeasons(r1)
        L_0x01d7:
            g4.a r0 = r24.getMViewBinding()
            py.a0 r0 = (py.a0) r0
            if (r0 == 0) goto L_0x01e8
            com.transsnet.downloader.widget.DownloadResolutionTabView r0 = r0.A
            if (r0 == 0) goto L_0x01e8
            int r1 = r9.A
            r0.setSeason(r1)
        L_0x01e8:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment.R1(com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment, int, com.transsion.moviedetailapi.bean.ResourcesSeasonList):kotlin.Unit");
    }

    private final void S1() {
        b0 p11;
        b0 i11;
        if (!this.E.isEmpty()) {
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (i11 = s02.i()) == null)) {
                int size = this.E.size();
                String str = this.f70994w;
                Object obj = this.E.get(0);
                Intrinsics.g(obj, "get(...)");
                i11.q(new com.transsnet.downloader.viewmodel.b(size, str, (DownloadBean) obj, false));
            }
            DownloadResourcesDetectorViewModel s03 = s0();
            if (s03 != null && (p11 = s03.p()) != null) {
                p11.q(3);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void T1() {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        View view;
        FrameLayout frameLayout;
        u1().b().q(Boolean.FALSE);
        if (!u0(this.f70993v)) {
            a0 a0Var = (a0) getMViewBinding();
            if (a0Var == null || (frameLayout = a0Var.f76290h) == null || frameLayout.getVisibility() != 0) {
                a.C0299a aVar = lg.a.f27369a;
                String tag = getTAG();
                Intrinsics.g(tag, "<get-TAG>(...)");
                a.C0299a.f(aVar, tag, "onDownload ", false, 4, (Object) null);
                a0 a0Var2 = (a0) getMViewBinding();
                if (!(a0Var2 == null || (view = a0Var2.f76307y) == null)) {
                    jg.c.k(view);
                }
                a0 a0Var3 = (a0) getMViewBinding();
                if (!(a0Var3 == null || (appCompatImageView = a0Var3.f76291i) == null)) {
                    jg.c.g(appCompatImageView);
                }
                a0 a0Var4 = (a0) getMViewBinding();
                if (!(a0Var4 == null || (appCompatTextView = a0Var4.f76299q) == null)) {
                    jg.c.g(appCompatTextView);
                }
                a0 a0Var5 = (a0) getMViewBinding();
                if (!(a0Var5 == null || (progressBar2 = a0Var5.f76297o) == null)) {
                    jg.c.k(progressBar2);
                }
                int i11 = 0;
                for (Object next : this.E) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    DownloadBean downloadBean = (DownloadBean) next;
                    String uuid = UUID.randomUUID().toString();
                    Intrinsics.g(uuid, "toString(...)");
                    downloadBean.setTaskId(uuid);
                    t1(this.f70983l, this.f70984m, downloadBean.getSubjectId(), downloadBean.getPostId(), this.f70988q, downloadBean.getResourceId(), uuid);
                    a.C0299a aVar2 = lg.a.f27369a;
                    String subjectId = downloadBean.getSubjectId();
                    String resourceId = downloadBean.getResourceId();
                    String totalTitleName = downloadBean.getTotalTitleName();
                    aVar2.p("download", new String[]{"剧集多资源，下载点击，开始下载: subjectId = " + subjectId + ",resourceId = " + resourceId + ", name = " + totalTitleName}, true);
                    i11 = i12;
                }
                p0().D(this.E);
                w1().f(this.E);
                String str = null;
                t1 unused = k.d(this.f70995x, (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorGroupMainFragment$onDownload$2(this, (Continuation<? super DownloadReDetectorGroupMainFragment$onDownload$2>) null), 3, (Object) null);
                long size = ((long) ((this.E.size() / 20) * 100)) + 300;
                a0 a0Var6 = (a0) getMViewBinding();
                if (!(a0Var6 == null || (progressBar = a0Var6.f76297o) == null)) {
                    progressBar.postDelayed(new h2(this), size);
                }
                BiddingNativeManager.Companion companion = BiddingNativeManager.f51374y;
                com.transsion.ad.strategy.d dVar = com.transsion.ad.strategy.d.f51589a;
                Subject subject = this.f70985n;
                if (subject != null) {
                    str = subject.getGenre();
                }
                companion.a("DownloadPopupScene", dVar.a(str));
                return;
            }
            lg.a.f27369a.p("download", new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> 当前正在全选中"}, true);
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        downloadReDetectorGroupMainFragment.S1();
    }

    private final void V1(DownloadListBean downloadListBean) {
        List<DownloadResolutionItem> resolutionList;
        int i11;
        int i12;
        int i13;
        int i14;
        if (downloadListBean != null && (resolutionList = downloadListBean.getResolutionList()) != null) {
            List<DownloadResolutionItem> resolutionList2 = downloadListBean.getResolutionList();
            if (resolutionList2 != null) {
                for (DownloadResolutionItem vipInfo : resolutionList2) {
                    vipInfo.setVipInfo(downloadListBean.getVipInfo());
                }
            }
            if (this.B == null) {
                Integer resolution = downloadListBean.getResolution();
                if (resolution != null) {
                    i14 = resolution.intValue();
                } else {
                    i14 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 0);
                }
                b2(i14);
            }
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.f(aVar, tag, "onGetDefResolutionData 首次，curSeason:" + this.A + ",resolutionList: :" + resolutionList, false, 4, (Object) null);
            List a22 = a2(resolutionList);
            I1();
            if (a22.size() > 1) {
                this.I = false;
                Integer resolution2 = downloadListBean.getResolution();
                if (resolution2 != null) {
                    i12 = resolution2.intValue();
                } else {
                    i12 = 0;
                }
                int i15 = -1;
                int i16 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", -1);
                Iterator it = a22.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i17 = -1;
                        break;
                    } else if (((DownloadResolutionItem) it.next()).getResolution() == i16) {
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i17 < 0 && i12 > 0) {
                    Iterator it2 = a22.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        } else if (((DownloadResolutionItem) it2.next()).getResolution() == i12) {
                            i15 = i18;
                            break;
                        } else {
                            i18++;
                        }
                    }
                    i17 = i15;
                }
                if (i17 < 0) {
                    i13 = 0;
                } else {
                    i13 = i17;
                }
                int i19 = 0;
                int i20 = 0;
                for (Object next : a22) {
                    int i21 = i20 + 1;
                    if (i20 < 0) {
                        CollectionsKt.u();
                    }
                    DownloadResolutionItem downloadResolutionItem = (DownloadResolutionItem) next;
                    if (i20 == i13) {
                        i19 = downloadResolutionItem.getResolution();
                        downloadResolutionItem.setSelected(true);
                    } else {
                        downloadResolutionItem.setSelected(false);
                    }
                    i20 = i21;
                }
                G1(a22, i13);
                e2(this, i19, i13, this.f70986o, (Integer) null, 0, false, 56, (Object) null);
                return;
            }
            G1(a22, 0);
            this.I = true;
            Integer resolution3 = downloadListBean.getResolution();
            if (resolution3 != null) {
                i11 = resolution3.intValue();
            } else {
                i11 = 0;
            }
            e2(this, i11, 0, this.f70986o, (Integer) null, 0, false, 56, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void W1() {
        a0 a0Var;
        AppCompatImageView appCompatImageView;
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.f70996y;
        if ((downloadReDetectorGroupFragment == null || downloadReDetectorGroupFragment.l1()) && (a0Var = (a0) getMViewBinding()) != null && (appCompatImageView = a0Var.f76292j) != null) {
            appCompatImageView.setSelected(!appCompatImageView.isSelected());
            boolean isSelected = appCompatImageView.isSelected();
            this.f70992u = isSelected;
            DownloadReDetectorGroupFragment downloadReDetectorGroupFragment2 = this.f70996y;
            if (downloadReDetectorGroupFragment2 != null) {
                downloadReDetectorGroupFragment2.n1(isSelected);
            }
        }
    }

    private final void X1() {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment;
        Integer num;
        if (this.f70992u || (downloadReDetectorGroupFragment = this.f70996y) == null || !downloadReDetectorGroupFragment.d1()) {
            W1();
            return;
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            DownloadReDetectorGroupFragment downloadReDetectorGroupFragment2 = this.f70996y;
            if (downloadReDetectorGroupFragment2 != null) {
                num = downloadReDetectorGroupFragment2.a1();
            } else {
                num = null;
            }
            iMemberApi.o(num, new b(this));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01cb, code lost:
        if (r2 != false) goto L_0x01cd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Y1(java.util.List r14, boolean r15) {
        /*
            r13 = this;
            boolean r0 = r13.isAdded()
            if (r0 == 0) goto L_0x01e6
            boolean r0 = r13.isDetached()
            if (r0 != 0) goto L_0x01e6
            boolean r0 = r13.isRemoving()
            if (r0 == 0) goto L_0x0014
            goto L_0x01e6
        L_0x0014:
            java.util.concurrent.CopyOnWriteArrayList r0 = r13.E
            r0.clear()
            java.util.concurrent.CopyOnWriteArrayList r0 = r13.E
            r1 = r14
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            lg.a$a r2 = lg.a.f27369a
            java.util.concurrent.CopyOnWriteArrayList r0 = r13.E
            int r0 = r0.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "DownloadReDetectorGroupMainFragment --> onSelectData() --> checkedList.size = "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "zxb_log"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            r0 = r14
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r2 = r0.iterator()
            r3 = 0
            r5 = r3
        L_0x004c:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x006c
            java.lang.Object r7 = r2.next()
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            boolean r8 = r7.isUnable()
            if (r8 != 0) goto L_0x004c
            java.lang.Long r7 = r7.getSize()
            if (r7 == 0) goto L_0x0069
            long r7 = r7.longValue()
            goto L_0x006a
        L_0x0069:
            r7 = r3
        L_0x006a:
            long r5 = r5 + r7
            goto L_0x004c
        L_0x006c:
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r7 = r2
            r8 = r7
            r9 = r8
        L_0x0074:
            boolean r10 = r0.hasNext()
            r11 = 1
            if (r10 == 0) goto L_0x00dd
            java.lang.Object r10 = r0.next()
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10
            com.transsion.baselib.db.download.VipInfo r12 = r10.getVipInfo()
            if (r12 == 0) goto L_0x00b6
            java.lang.Integer r12 = r12.getRequireMemberType()
            if (r12 != 0) goto L_0x008e
            goto L_0x00b6
        L_0x008e:
            int r12 = r12.intValue()
            if (r12 != r11) goto L_0x00b6
            int r12 = r10.getEp()
            if (r12 <= 0) goto L_0x00b4
            int r12 = r10.getEp()
            com.transsion.baselib.db.download.VipInfo r10 = r10.getVipInfo()
            if (r10 == 0) goto L_0x00af
            java.lang.Integer r10 = r10.getFreeEpisodeCount()
            if (r10 == 0) goto L_0x00af
            int r10 = r10.intValue()
            goto L_0x00b0
        L_0x00af:
            r10 = r2
        L_0x00b0:
            if (r12 > r10) goto L_0x00b4
            r9 = r11
            goto L_0x0074
        L_0x00b4:
            r8 = r11
            goto L_0x0074
        L_0x00b6:
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r7 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object[] r12 = new java.lang.Object[r2]
            java.lang.Object r7 = com.therouter.TheRouter.d(r7, r12)
            com.transsion.memberapi.IPremiumApi r7 = (com.transsion.memberapi.IPremiumApi) r7
            if (r7 == 0) goto L_0x00c7
            int r7 = r7.t()
            goto L_0x00c9
        L_0x00c7:
            r7 = 720(0x2d0, float:1.009E-42)
        L_0x00c9:
            com.transsnet.downloader.util.b0 r12 = com.transsnet.downloader.util.b0.f71893a
            int r10 = r10.getResolution()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            int r10 = r12.a(r10)
            if (r10 < r7) goto L_0x00db
            r7 = r11
            goto L_0x0074
        L_0x00db:
            r7 = r2
            goto L_0x0074
        L_0x00dd:
            r13.f70993v = r5
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0121
            g4.a r15 = r13.getMViewBinding()
            py.a0 r15 = (py.a0) r15
            if (r15 == 0) goto L_0x00f8
            androidx.appcompat.widget.AppCompatTextView r15 = r15.f76299q
            if (r15 == 0) goto L_0x00f8
            int r0 = com.transsnet.downloader.R$string.str_download
            java.lang.String r0 = r13.getString(r0)
            r15.setText(r0)
        L_0x00f8:
            g4.a r15 = r13.getMViewBinding()
            py.a0 r15 = (py.a0) r15
            if (r15 == 0) goto L_0x0107
            androidx.appcompat.widget.AppCompatImageView r15 = r15.f76292j
            if (r15 == 0) goto L_0x0107
            r15.setSelected(r2)
        L_0x0107:
            g4.a r15 = r13.getMViewBinding()
            py.a0 r15 = (py.a0) r15
            if (r15 == 0) goto L_0x0118
            androidx.appcompat.widget.AppCompatImageView r15 = r15.f76292j
            if (r15 == 0) goto L_0x0118
            int r0 = com.transsnet.downloader.R$drawable.selector_download_group_check
            r15.setImageResource(r0)
        L_0x0118:
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r15 = r13.f70996y
            if (r15 == 0) goto L_0x01b7
            r15.t1(r2)
            goto L_0x01b7
        L_0x0121:
            java.lang.String r0 = oh.b.a(r5, r11)
            r13.f70994w = r0
            g4.a r0 = r13.getMViewBinding()
            py.a0 r0 = (py.a0) r0
            if (r0 == 0) goto L_0x0152
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f76299q
            if (r0 == 0) goto L_0x0152
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r4 = com.transsnet.downloader.R$string.str_download
            java.lang.String r4 = r13.getString(r4)
            r3.append(r4)
            java.lang.String r4 = " · "
            r3.append(r4)
            java.lang.String r4 = r13.f70994w
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.setText(r3)
        L_0x0152:
            g4.a r0 = r13.getMViewBinding()
            py.a0 r0 = (py.a0) r0
            if (r0 == 0) goto L_0x0161
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f76292j
            if (r0 == 0) goto L_0x0161
            r0.setSelected(r15)
        L_0x0161:
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r0 = r13.f70996y
            if (r0 == 0) goto L_0x0168
            r0.t1(r15)
        L_0x0168:
            com.transsion.moviedetailapi.bean.Subject r0 = r13.f70985n
            if (r0 == 0) goto L_0x0173
            boolean r0 = r0.isEduType()
            if (r0 != r11) goto L_0x0173
            goto L_0x017d
        L_0x0173:
            com.transsion.moviedetailapi.bean.Subject r0 = r13.f70985n
            if (r0 == 0) goto L_0x017e
            boolean r0 = r0.isMusicType()
            if (r0 != r11) goto L_0x017e
        L_0x017d:
            r7 = r2
        L_0x017e:
            if (r15 == 0) goto L_0x01a6
            if (r7 == 0) goto L_0x0194
            g4.a r15 = r13.getMViewBinding()
            py.a0 r15 = (py.a0) r15
            if (r15 == 0) goto L_0x01b7
            androidx.appcompat.widget.AppCompatImageView r15 = r15.f76292j
            if (r15 == 0) goto L_0x01b7
            int r0 = com.transsnet.downloader.R$mipmap.p_v2_ic_download_group_selected
            r15.setImageResource(r0)
            goto L_0x01b7
        L_0x0194:
            g4.a r15 = r13.getMViewBinding()
            py.a0 r15 = (py.a0) r15
            if (r15 == 0) goto L_0x01b7
            androidx.appcompat.widget.AppCompatImageView r15 = r15.f76292j
            if (r15 == 0) goto L_0x01b7
            int r0 = com.transsnet.downloader.R$mipmap.ic_download_group_selected
            r15.setImageResource(r0)
            goto L_0x01b7
        L_0x01a6:
            g4.a r15 = r13.getMViewBinding()
            py.a0 r15 = (py.a0) r15
            if (r15 == 0) goto L_0x01b7
            androidx.appcompat.widget.AppCompatImageView r15 = r15.f76292j
            if (r15 == 0) goto L_0x01b7
            int r0 = com.transsnet.downloader.R$drawable.selector_download_group_check
            r15.setImageResource(r0)
        L_0x01b7:
            com.transsion.moviedetailapi.bean.Subject r15 = r13.f70985n
            if (r15 == 0) goto L_0x01c0
            boolean r15 = r15.isTvType()
            goto L_0x01c1
        L_0x01c0:
            r15 = r2
        L_0x01c1:
            if (r15 != 0) goto L_0x01cd
            com.transsion.moviedetailapi.bean.Subject r15 = r13.f70985n
            if (r15 == 0) goto L_0x01cb
            boolean r2 = r15.isMovieType()
        L_0x01cb:
            if (r2 == 0) goto L_0x01d0
        L_0x01cd:
            r13.c2(r8, r9, r7)
        L_0x01d0:
            boolean r15 = r1.isEmpty()
            if (r15 != 0) goto L_0x01e6
            java.lang.Object r14 = kotlin.collections.CollectionsKt.u0(r14)
            com.transsion.baselib.db.download.DownloadBean r14 = (com.transsion.baselib.db.download.DownloadBean) r14
            int r14 = r14.getResolution()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r13.F = r14
        L_0x01e6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment.Y1(java.util.List, boolean):void");
    }

    private final void Z1(String str) {
        i iVar = i.f61672a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(WebConstants.PAGE_FROM, this.f70983l);
        linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "episode_tab");
        linkedHashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        Unit unit = Unit.f74408a;
        iVar.p("download", linkedHashMap);
    }

    private final List a2(List list) {
        b0 y10;
        ResourcesSeasonList resourcesSeasonList;
        List<ResourcesSeason> seasons;
        Object obj;
        ArrayList arrayList = new ArrayList();
        DownloadResourcesDetectorViewModel s02 = s0();
        if (!(s02 == null || (y10 = s02.y()) == null || (resourcesSeasonList = (ResourcesSeasonList) y10.f()) == null || (seasons = resourcesSeasonList.getSeasons()) == null)) {
            Iterator it = seasons.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((ResourcesSeason) obj).getSe() == this.A) {
                    break;
                }
            }
            ResourcesSeason resourcesSeason = (ResourcesSeason) obj;
            if (resourcesSeason != null) {
                Collection resolutions = resourcesSeason.getResolutions();
                if (resolutions == null || resolutions.isEmpty()) {
                    return list;
                }
                List<ResolutionItem> resolutions2 = resourcesSeason.getResolutions();
                if (resolutions2 == null || resolutions2.size() != list.size()) {
                    List<ResolutionItem> resolutions3 = resourcesSeason.getResolutions();
                    if (resolutions3 != null) {
                        for (ResolutionItem resolutionItem : resolutions3) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                DownloadResolutionItem downloadResolutionItem = (DownloadResolutionItem) it2.next();
                                if (resolutionItem.getResolution() == downloadResolutionItem.getResolution()) {
                                    arrayList.add(downloadResolutionItem);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return list;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return list;
        }
        return arrayList;
    }

    private final void b2(int i11) {
        ViewGroup.LayoutParams layoutParams;
        boolean z10;
        DownloadGridTabView downloadGridTabView;
        DownloadResolutionTabView downloadResolutionTabView;
        DownloadGridTabView downloadGridTabView2;
        b0 y10;
        ResourcesSeasonList resourcesSeasonList;
        Iterable seasons;
        Object obj;
        ResolutionItem resolutionItem;
        Object obj2;
        Object obj3;
        DownloadResourcesDetectorViewModel s02 = s0();
        LinearLayout.LayoutParams layoutParams2 = null;
        if (!(s02 == null || (y10 = s02.y()) == null || (resourcesSeasonList = (ResourcesSeasonList) y10.f()) == null || (seasons = resourcesSeasonList.getSeasons()) == null)) {
            Iterator it = seasons.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((ResourcesSeason) obj).getSe() == this.A) {
                    break;
                }
            }
            ResourcesSeason resourcesSeason = (ResourcesSeason) obj;
            if (resourcesSeason != null) {
                if (i11 == 0) {
                    Iterable resolutions = resourcesSeason.getResolutions();
                    if (resolutions != null) {
                        Iterator it2 = resolutions.iterator();
                        if (!it2.hasNext()) {
                            obj3 = null;
                        } else {
                            obj3 = it2.next();
                            if (it2.hasNext()) {
                                int epNum = ((ResolutionItem) obj3).getEpNum();
                                do {
                                    Object next = it2.next();
                                    int epNum2 = ((ResolutionItem) next).getEpNum();
                                    if (epNum < epNum2) {
                                        obj3 = next;
                                        epNum = epNum2;
                                    }
                                } while (it2.hasNext());
                            }
                        }
                        ResolutionItem resolutionItem2 = (ResolutionItem) obj3;
                        if (resolutionItem2 != null) {
                            this.D = resolutionItem2.getEpNum();
                        }
                    }
                } else {
                    Iterable resolutions2 = resourcesSeason.getResolutions();
                    if (resolutions2 != null) {
                        Iterator it3 = resolutions2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it3.next();
                            if (i11 == ((ResolutionItem) obj2).getResolution()) {
                                break;
                            }
                        }
                        ResolutionItem resolutionItem3 = (ResolutionItem) obj2;
                        if (resolutionItem3 != null) {
                            this.D = resolutionItem3.getEpNum();
                        }
                    }
                    List<ResolutionItem> resolutions3 = resourcesSeason.getResolutions();
                    if (!(resolutions3 == null || (resolutionItem = (ResolutionItem) CollectionsKt.k0(resolutions3)) == null)) {
                        this.D = resolutionItem.getEpNum();
                    }
                }
            }
        }
        int i12 = (this.D + 49) / 50;
        if (i12 <= 1) {
            a0 a0Var = (a0) getMViewBinding();
            if (a0Var != null && (downloadGridTabView2 = a0Var.f76308z) != null) {
                jg.c.g(downloadGridTabView2);
                return;
            }
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "setSeasonOrEpTitleTab, totalEpisode:" + this.D + ", titleCount:" + i12, false, 4, (Object) null);
        a0 a0Var2 = (a0) getMViewBinding();
        if (a0Var2 == null || (downloadResolutionTabView = a0Var2.A) == null) {
            layoutParams = null;
        } else {
            layoutParams = downloadResolutionTabView.getLayoutParams();
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = com.blankj.utilcode.util.a0.a(12.0f);
        }
        a0 a0Var3 = (a0) getMViewBinding();
        if (!(a0Var3 == null || (downloadGridTabView = a0Var3.f76308z) == null)) {
            jg.c.k(downloadGridTabView);
        }
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 50;
            String str = (i14 + 1) + "-" + RangesKt.i(i14 + 50, this.D);
            if (i13 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            arrayList.add(new e(str, z10));
        }
        E1(arrayList);
    }

    private final void c2(boolean z10, boolean z11, boolean z12) {
        boolean z13;
        LinearLayoutCompat linearLayoutCompat;
        a0 a0Var;
        AppCompatTextView appCompatTextView;
        LinearLayoutCompat linearLayoutCompat2;
        LinearLayoutCompat linearLayoutCompat3;
        a0 a0Var2;
        AppCompatTextView appCompatTextView2;
        LinearLayoutCompat linearLayoutCompat4;
        LinearLayoutCompat linearLayoutCompat5;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView3;
        Subject subject;
        AppCompatTextView appCompatTextView4;
        VipInfo vipInfo;
        Integer requireMemberType;
        int i11 = 0;
        Class<IPremiumApi> cls = IPremiumApi.class;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi != null) {
            z13 = iPremiumApi.c();
        } else {
            z13 = false;
        }
        IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi2 != null) {
            i11 = iPremiumApi2.f();
        }
        this.N = "default";
        if (!z13 && i11 < 1) {
            Context context = getContext();
            if (context != null) {
                if (z10 || z11 || !((subject = this.f70985n) == null || (vipInfo = subject.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1)) {
                    a0 a0Var3 = (a0) getMViewBinding();
                    if (!(a0Var3 == null || (appCompatTextView3 = a0Var3.f76299q) == null)) {
                        appCompatTextView3.setText(androidx.core.content.b.getString(context, com.transsnet.downloader.R$string.p_v2_unlock_downloads));
                    }
                } else {
                    a0 a0Var4 = (a0) getMViewBinding();
                    if (!(a0Var4 == null || (appCompatTextView4 = a0Var4.f76299q) == null)) {
                        appCompatTextView4.setText(androidx.core.content.b.getString(context, com.transsnet.downloader.R$string.p_v2_unlock_hd_downloads));
                    }
                }
            }
            a0 a0Var5 = (a0) getMViewBinding();
            if (!(a0Var5 == null || (appCompatImageView = a0Var5.f76291i) == null)) {
                appCompatImageView.setImageResource(R$mipmap.p_v2_premium);
            }
            a0 a0Var6 = (a0) getMViewBinding();
            if (!(a0Var6 == null || (linearLayoutCompat5 = a0Var6.f76284b) == null)) {
                linearLayoutCompat5.setBackgroundResource(R$drawable.p_v2_download_bg);
            }
            s1();
            this.N = "download/stream_restriction";
        } else if (z10) {
            a0 a0Var7 = (a0) getMViewBinding();
            if (!(a0Var7 == null || (linearLayoutCompat4 = a0Var7.f76284b) == null)) {
                linearLayoutCompat4.setBackgroundResource(R$drawable.p_v2_download_bg);
            }
            if (!z13) {
                Context context2 = getContext();
                if (!(context2 == null || (a0Var2 = (a0) getMViewBinding()) == null || (appCompatTextView2 = a0Var2.f76299q) == null)) {
                    appCompatTextView2.setText(androidx.core.content.b.getString(context2, com.transsnet.downloader.R$string.p_v2_unlock_downloads));
                }
                s1();
                this.N = "download/vip_content_block";
            }
        } else if (z11) {
            a0 a0Var8 = (a0) getMViewBinding();
            if (a0Var8 != null && (linearLayoutCompat3 = a0Var8.f76284b) != null) {
                linearLayoutCompat3.setBackgroundResource(com.transsnet.downloader.R$drawable.shape_download_group_button);
            }
        } else if (z12) {
            a0 a0Var9 = (a0) getMViewBinding();
            if (!(a0Var9 == null || (linearLayoutCompat2 = a0Var9.f76284b) == null)) {
                linearLayoutCompat2.setBackgroundResource(R$drawable.p_v2_download_bg);
            }
            if (!z13) {
                Context context3 = getContext();
                if (!(context3 == null || (a0Var = (a0) getMViewBinding()) == null || (appCompatTextView = a0Var.f76299q) == null)) {
                    appCompatTextView.setText(androidx.core.content.b.getString(context3, com.transsnet.downloader.R$string.p_v2_unlock_hd_downloads));
                }
                s1();
                this.N = "download/hd_restriction";
            }
        } else {
            a0 a0Var10 = (a0) getMViewBinding();
            if (a0Var10 != null && (linearLayoutCompat = a0Var10.f76284b) != null) {
                linearLayoutCompat.setBackgroundResource(com.transsnet.downloader.R$drawable.shape_download_group_button);
            }
        }
    }

    private final void d2(int i11, int i12, String str, Integer num, int i13, boolean z10) {
        int i14;
        b0 h11;
        b0 g11;
        if (isAdded() && !isDetached() && !isRemoving()) {
            Integer num2 = this.F;
            if (num2 != null && i11 == num2.intValue() && i13 == this.C && Intrinsics.c(str, this.H)) {
                int i15 = this.A;
                if (num != null && num.intValue() == i15) {
                    a.C0299a aVar = lg.a.f27369a;
                    String tag = getTAG();
                    Intrinsics.g(tag, "<get-TAG>(...)");
                    a.C0299a.f(aVar, tag, "分辨率未切换，不处理, resolution = " + i11 + ", tabIndex = " + i13, false, 4, (Object) null);
                    return;
                }
            }
            String str2 = "fragment_download_group-" + i11 + "-" + this.f70986o + "-" + i13 + "-" + num;
            a.C0299a aVar2 = lg.a.f27369a;
            String tag2 = getTAG();
            Intrinsics.g(tag2, "<get-TAG>(...)");
            a.C0299a.f(aVar2, tag2, "group showFragment, resolution:" + i11 + ",  curEpTabPosition:" + i13 + "， curSubjectId：" + this.f70986o + " season:" + num, false, 4, (Object) null);
            this.F = Integer.valueOf(i11);
            this.C = i13;
            this.G = i12;
            this.H = str;
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (g11 = s02.g()) == null)) {
                g11.q(str);
            }
            if (num != null) {
                i14 = num.intValue();
            } else {
                i14 = 1;
            }
            this.A = i14;
            DownloadResourcesDetectorViewModel s03 = s0();
            if (!(s03 == null || (h11 = s03.h()) == null)) {
                h11.q(Integer.valueOf(this.A));
            }
            z1();
            Fragment k02 = getChildFragmentManager().k0(str2);
            if (k02 == null) {
                k02 = n1(i11, i12, z10);
            }
            Intrinsics.f(k02, "null cannot be cast to non-null type com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment");
            DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = (DownloadReDetectorGroupFragment) k02;
            this.f70996y = downloadReDetectorGroupFragment;
            if (downloadReDetectorGroupFragment != null) {
                downloadReDetectorGroupFragment.t1(this.f70992u);
            }
            if (downloadReDetectorGroupFragment.isAdded()) {
                getChildFragmentManager().p().y(k02).l();
            } else {
                getChildFragmentManager().p().c(R$id.fl_content, k02, str2).l();
            }
        }
    }

    static /* synthetic */ void e2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int i11, int i12, String str, Integer num, int i13, boolean z10, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            num = Integer.valueOf(downloadReDetectorGroupMainFragment.A);
        }
        Integer num2 = num;
        if ((i14 & 16) != 0) {
            i13 = 0;
        }
        int i15 = i13;
        if ((i14 & 32) != 0) {
            z10 = true;
        }
        downloadReDetectorGroupMainFragment.d2(i11, i12, str, num2, i15, z10);
    }

    private final void f2() {
        boolean z10;
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        FrameLayout frameLayout2;
        LinearLayout linearLayout2;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            z10 = iPremiumApi.c();
        } else {
            z10 = false;
        }
        if (z10) {
            a0 a0Var = (a0) getMViewBinding();
            if (!(a0Var == null || (linearLayout2 = a0Var.f76295m) == null)) {
                linearLayout2.setVisibility(8);
            }
            a0 a0Var2 = (a0) getMViewBinding();
            if (a0Var2 != null && (frameLayout2 = a0Var2.f76289g) != null) {
                frameLayout2.setVisibility(0);
                return;
            }
            return;
        }
        a0 a0Var3 = (a0) getMViewBinding();
        if (!(a0Var3 == null || (linearLayout = a0Var3.f76295m) == null)) {
            linearLayout.setVisibility(0);
        }
        a0 a0Var4 = (a0) getMViewBinding();
        if (a0Var4 != null && (frameLayout = a0Var4.f76289g) != null) {
            frameLayout.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final StartDownloadHelper g2() {
        return new StartDownloadHelper();
    }

    private final void initView() {
        int i11;
        DownloadMovieAdView downloadMovieAdView;
        String str;
        BLFrameLayout bLFrameLayout;
        LinearLayoutCompat linearLayoutCompat;
        TextView textView;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        ImageView imageView;
        BLConstraintLayout bLConstraintLayout;
        ViewGroup.LayoutParams layoutParams;
        a0 a0Var;
        BLConstraintLayout bLConstraintLayout2;
        if (!(this.f70991t || (a0Var = (a0) getMViewBinding()) == null || (bLConstraintLayout2 = a0Var.f76285c) == null)) {
            bLConstraintLayout2.setBackground(new DrawableCreator.Builder().setSolidColor(requireActivity().getResources().getColor(R$color.gray_dark_00)).build());
        }
        a0 a0Var2 = (a0) getMViewBinding();
        if (!(a0Var2 == null || (bLConstraintLayout = a0Var2.f76285c) == null || (layoutParams = bLConstraintLayout.getLayoutParams()) == null)) {
            layoutParams.height = o0();
        }
        a0 a0Var3 = (a0) getMViewBinding();
        if (!(a0Var3 == null || (imageView = a0Var3.f76293k) == null)) {
            imageView.setOnClickListener(new p2(this));
        }
        a0 a0Var4 = (a0) getMViewBinding();
        if (!(a0Var4 == null || (appCompatTextView = a0Var4.f76303u) == null)) {
            appCompatTextView.setOnClickListener(new q2(this));
        }
        f2();
        a0 a0Var5 = (a0) getMViewBinding();
        if (!(a0Var5 == null || (appCompatImageView = a0Var5.f76292j) == null)) {
            appCompatImageView.setOnClickListener(new r2(this));
        }
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            i11 = iPremiumApi.f();
        } else {
            i11 = 0;
        }
        a0 a0Var6 = (a0) getMViewBinding();
        if (!(a0Var6 == null || (textView = a0Var6.f76300r) == null)) {
            textView.setText(String.valueOf(i11));
        }
        a0 a0Var7 = (a0) getMViewBinding();
        if (!(a0Var7 == null || (linearLayoutCompat = a0Var7.f76284b) == null)) {
            linearLayoutCompat.setOnClickListener(new s2(this));
        }
        a0 a0Var8 = (a0) getMViewBinding();
        if (!(a0Var8 == null || (bLFrameLayout = a0Var8.f76288f) == null)) {
            bLFrameLayout.setVisibility(0);
        }
        a0 a0Var9 = (a0) getMViewBinding();
        if (a0Var9 != null && (downloadMovieAdView = a0Var9.B) != null) {
            Subject subject = this.f70985n;
            if (subject != null) {
                str = subject.getGenre();
            } else {
                str = null;
            }
            downloadMovieAdView.loadAd(str);
        }
    }

    private final void m1() {
        List<DownloadResolutionItem> resolutionList;
        int i11;
        int i12;
        boolean z10;
        DownloadListBean downloadListBean = (DownloadListBean) v1().s().f();
        if (downloadListBean != null && (resolutionList = downloadListBean.getResolutionList()) != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.r(aVar, tag, new String[]{"checkSeason2RestResolution curSeason:" + this.A + ",resolutionList: :" + resolutionList}, false, 4, (Object) null);
            List a22 = a2(resolutionList);
            if (a22.size() > 1) {
                Integer resolution = downloadListBean.getResolution();
                if (resolution != null) {
                    i11 = resolution.intValue();
                } else {
                    i11 = 0;
                }
                int i13 = -1;
                int i14 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", -1);
                Iterator it = a22.iterator();
                int i15 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i15 = -1;
                        break;
                    }
                    int resolution2 = ((DownloadResolutionItem) it.next()).getResolution();
                    Integer num = this.F;
                    if (num != null && resolution2 == num.intValue()) {
                        break;
                    }
                    i15++;
                }
                if (i12 < 0) {
                    Iterator it2 = a22.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i12 = -1;
                            break;
                        } else if (((DownloadResolutionItem) it2.next()).getResolution() == i14) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                if (i12 < 0 && i11 > 0) {
                    Iterator it3 = a22.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        } else if (((DownloadResolutionItem) it3.next()).getResolution() == i11) {
                            i13 = i16;
                            break;
                        } else {
                            i16++;
                        }
                    }
                    i12 = i13;
                }
                if (i12 < 0) {
                    i12 = 0;
                }
                int i17 = 0;
                for (Object next : a22) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        CollectionsKt.u();
                    }
                    DownloadResolutionItem downloadResolutionItem = (DownloadResolutionItem) next;
                    if (i17 == i12) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    downloadResolutionItem.setSelected(z10);
                    i17 = i18;
                }
                G1(a22, i12);
                return;
            }
            G1(a22, 0);
        }
    }

    private final DownloadReDetectorGroupFragment n1(int i11, int i12, boolean z10) {
        DownloadReDetectorGroupFragment a11 = DownloadReDetectorGroupFragment.T.a(this.f70983l, this.f70984m, this.f70985n, this.f70986o, this.f70987p, this.f70988q, this.f70989r, Integer.valueOf(i11), i12, this.I, z10, this.A, this.C);
        a11.r1(new i2(this));
        a11.s1(new j2(a11, this));
        a11.u1(new k2(this));
        a11.v1(new l2(this));
        return a11;
    }

    /* access modifiers changed from: private */
    public static final Unit o1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List list, boolean z10) {
        Intrinsics.h(list, "list");
        downloadReDetectorGroupMainFragment.Y1(list, z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, String str) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        if (!downloadReDetectorGroupFragment.isAdded() || downloadReDetectorGroupFragment.isDetached() || downloadReDetectorGroupFragment.isRemoving()) {
            return Unit.f74408a;
        }
        if (str == null || str.length() == 0) {
            a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
            if (!(a0Var == null || (appCompatTextView = a0Var.f76299q) == null)) {
                appCompatTextView.setText(downloadReDetectorGroupFragment.getString(com.transsnet.downloader.R$string.str_download));
            }
        } else {
            a0 a0Var2 = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
            if (!(a0Var2 == null || (appCompatTextView2 = a0Var2.f76299q) == null)) {
                appCompatTextView2.setText(downloadReDetectorGroupFragment.getString(com.transsnet.downloader.R$string.str_download) + " · " + str);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, boolean z10) {
        FrameLayout frameLayout;
        int i11;
        a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
        if (!(a0Var == null || (frameLayout = a0Var.f76290h) == null)) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            frameLayout.setVisibility(i11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, boolean z10) {
        BLFrameLayout bLFrameLayout;
        int i11;
        a0 a0Var = (a0) downloadReDetectorGroupMainFragment.getMViewBinding();
        if (!(a0Var == null || (bLFrameLayout = a0Var.f76288f) == null)) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            bLFrameLayout.setVisibility(i11);
        }
        return Unit.f74408a;
    }

    private final void s1() {
        String str;
        if (TextUtils.isEmpty(this.M)) {
            String b11 = n.f63665a.b();
            this.M = b11;
            f fVar = f.f52521a;
            String str2 = this.f70983l;
            Subject subject = this.f70985n;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            fVar.h(str2, "download/vip_content_block", b11, str, 0);
        }
    }

    private final void t1(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("subject_id", str3);
        hashMap.put("post_id", str4);
        hashMap.put("ops", str5);
        hashMap.put("resource_id", str6);
        hashMap.put("task_id", str7);
        hashMap.put("module_name", this.f70990s);
        i iVar = i.f61672a;
        if (str == null) {
            str = "download_click";
        }
        iVar.s(str, "download_click", hashMap);
        Bundle bundle = new Bundle();
        bundle.putString("resource_id", str6);
        bundle.putString("subject_id", str3);
        com.transsion.baselib.report.e.f1667a.l("download_click", bundle, getContext());
    }

    private final k0 u1() {
        return (k0) this.L.getValue();
    }

    private final DownloadResourcesDetectorViewModel v1() {
        return (DownloadResourcesDetectorViewModel) this.K.getValue();
    }

    private final StartDownloadHelper w1() {
        return (StartDownloadHelper) this.J.getValue();
    }

    /* access modifiers changed from: private */
    public static final DownloadResourcesDetectorViewModel y1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return (DownloadResourcesDetectorViewModel) new v0((androidx.lifecycle.y0) downloadReDetectorGroupMainFragment).a(DownloadResourcesDetectorViewModel.class);
    }

    private final void z1() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment p11 : y02) {
            getChildFragmentManager().p().p(p11).l();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorGroupMainFragment --> initViewData()", false, 4, (Object) null);
        initView();
        l1();
    }

    public void initViewModel() {
        String subjectId;
        b0 g11;
        b0 n11;
        b0 y10;
        a0 a0Var;
        DownloadResolutionTabView downloadResolutionTabView;
        int i11 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 0);
        Subject subject = this.f70985n;
        if (!(subject == null || (a0Var = (a0) getMViewBinding()) == null || (downloadResolutionTabView = a0Var.A) == null)) {
            downloadResolutionTabView.setSubject(subject);
        }
        DownloadResourcesDetectorViewModel s02 = s0();
        if (!(s02 == null || (y10 = s02.y()) == null)) {
            y10.j(this, new c(new b2(this, i11)));
        }
        DownloadResourcesDetectorViewModel s03 = s0();
        if (!(s03 == null || (n11 = s03.n()) == null)) {
            n11.j(this, new c(new m2(this)));
        }
        v1().s().j(this, new c(new o2(this)));
        Subject subject2 = this.f70985n;
        if (!(subject2 == null || (subjectId = subject2.getSubjectId()) == null)) {
            this.f70986o = subjectId;
            DownloadResourcesDetectorViewModel s04 = s0();
            if (!(s04 == null || (g11 = s04.g()) == null)) {
                g11.q(this.f70986o);
            }
            DownloadResourcesDetectorViewModel s05 = s0();
            if (s05 != null) {
                s05.t(subjectId);
            }
        }
        getParentFragment();
        DownloadResourcesDetectorViewModel s06 = s0();
        if (s06 != null) {
            s06.v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        Serializable serializable;
        String str3;
        String str4;
        int i11;
        boolean z10;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str5 = "";
        if (arguments == null || (str = arguments.getString("extra_page_from")) == null) {
            str = str5;
        }
        this.f70983l = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("extra_last_page_from")) == null) {
            str2 = str5;
        }
        this.f70984m = str2;
        Bundle arguments3 = getArguments();
        String str6 = null;
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f70985n = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("extra_ops")) == null) {
            str3 = str5;
        }
        this.f70988q = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("extra_target_resource_id")) == null) {
            str4 = str5;
        }
        this.f70989r = str4;
        Bundle arguments6 = getArguments();
        if (!(arguments6 == null || (string = arguments6.getString("extra_module_name")) == null)) {
            str5 = string;
        }
        this.f70990s = str5;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            i11 = arguments7.getInt("extra_season");
        } else {
            i11 = 0;
        }
        this.f70997z = i11;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            z10 = arguments8.getBoolean("extra_dialog_style");
        } else {
            z10 = true;
        }
        this.f70991t = z10;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f70983l);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.f70984m);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject = this.f70985n;
            if (subject != null) {
                str6 = subject.getSubjectId();
            }
            g13.put("subject_id", str6);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.f70988q);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (logViewConfig5 != null && (g11 = logViewConfig5.g()) != null) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
    }

    public void onDestroy() {
        DownloadMovieAdView downloadMovieAdView;
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().Y((b0) null);
        try {
            aVar.a().A().clear();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        a0 a0Var = (a0) getMViewBinding();
        if (!(a0Var == null || (downloadMovieAdView = a0Var.B) == null)) {
            downloadMovieAdView.onDestroy();
        }
        super.onDestroy();
    }

    public void onResume() {
        super.onResume();
        l1();
    }

    public void v0() {
        super.v0();
    }

    public void w0() {
        super.w0();
    }

    public void x0() {
        super.x0();
    }

    /* renamed from: x1 */
    public a0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        a0 c11 = a0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void y0() {
        super.y0();
    }

    private final void l1() {
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
