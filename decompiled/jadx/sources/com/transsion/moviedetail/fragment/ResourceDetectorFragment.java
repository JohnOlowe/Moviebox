package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.adapter.l;
import com.transsion.moviedetail.adapter.n;
import com.transsion.moviedetail.adapter.p;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.helper.o0;
import com.transsion.videodetail.api.IStreamDetailService;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.util.DownloadUtil;
import hj.i;
import ig.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jn.f;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import zm.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 k2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J)\u0010\u001b\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\tJ\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J'\u0010,\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\b\u0010+\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b,\u0010-J)\u0010.\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b.\u0010/J5\u00101\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010$2\b\b\u0002\u00100\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0002¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u0010\u0004J\u001d\u00109\u001a\u00020\u00052\f\u00108\u001a\b\u0012\u0004\u0012\u0002070(H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u000207H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0004R\u0018\u0010A\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010K\u001a\u00020F8BX\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010@R\u0016\u0010P\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010@R(\u0010V\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010OR\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010OR\u001b\u0010h\u001a\u00020d8BX\u0002¢\u0006\f\n\u0004\be\u0010H\u001a\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010O¨\u0006l"}, d2 = {"Lcom/transsion/moviedetail/fragment/ResourceDetectorFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/m;", "<init>", "()V", "", "receiveArguments", "", "isMonitorNetworkState", "()Z", "isAudioShowNoNetworkLayout", "Landroid/view/LayoutInflater;", "inflater", "I0", "(Landroid/view/LayoutInflater;)Lcn/m;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "seasonList", "", "Lcom/transsion/moviedetailapi/bean/ResourcesSeason;", "seasons", "e1", "(Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;Ljava/util/List;)V", "title", "j1", "(Ljava/lang/String;)V", "V0", "k1", "c1", "J0", "", "position", "h1", "(I)V", "", "Lcom/transsion/moviedetailapi/DownloadItem;", "downloadItem", "totalEpisode", "m1", "(Ljava/util/List;Ljava/lang/Integer;)V", "i1", "(ILcom/transsion/moviedetailapi/DownloadItem;Ljava/lang/Integer;)V", "isMultiResolution", "F0", "(Lcom/transsion/moviedetailapi/DownloadItem;Ljava/lang/Integer;II)V", "D0", "T0", "showLoading", "hideLoading", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "audioTracks", "M0", "(Ljava/util/List;)V", "info", "d1", "(Lcom/transsion/moviedetailapi/bean/DubsInfo;)V", "l1", "a", "Ljava/lang/String;", "moduleName", "Lcom/transsion/moviedetailapi/bean/Subject;", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "c", "Lkotlin/Lazy;", "G0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "d", "ops", "e", "Z", "autoPlay", "f", "autoPlayResourceId", "", "g", "Ljava/util/Map;", "resMap", "Lcom/transsion/moviedetail/adapter/n;", "h", "Lcom/transsion/moviedetail/adapter/n;", "resAdapter", "i", "I", "curSeason", "j", "curResolution", "k", "isPreloadDownloadResResponse", "l", "isSeasonResponse", "Lcom/transsion/player/longvideo/helper/o0;", "m", "H0", "()Lcom/transsion/player/longvideo/helper/o0;", "subtitleViewModel", "n", "isAudioDubs", "o", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ResourceDetectorFragment extends PageStatusFragment<m> {

    /* renamed from: o  reason: collision with root package name */
    public static final a f55951o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f55952a;

    /* renamed from: b  reason: collision with root package name */
    private Subject f55953b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f55954c = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new ResourceDetectorFragment$special$$inlined$activityViewModels$default$1(this), new ResourceDetectorFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: d  reason: collision with root package name */
    private String f55955d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f55956e;

    /* renamed from: f  reason: collision with root package name */
    private String f55957f;

    /* renamed from: g  reason: collision with root package name */
    private Map f55958g = new LinkedHashMap();

    /* renamed from: h  reason: collision with root package name */
    private n f55959h;

    /* renamed from: i  reason: collision with root package name */
    private int f55960i = 1;

    /* renamed from: j  reason: collision with root package name */
    private int f55961j = 480;

    /* renamed from: k  reason: collision with root package name */
    private boolean f55962k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f55963l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f55964m = FragmentViewModelLazyKt.a(this, Reflection.b(o0.class), new ResourceDetectorFragment$special$$inlined$activityViewModels$default$3(this), new ResourceDetectorFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: n  reason: collision with root package name */
    private boolean f55965n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ResourceDetectorFragment f55966a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f55967b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ DownloadItem f55968c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List f55969d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ p f55970e;

        b(ResourceDetectorFragment resourceDetectorFragment, int i11, DownloadItem downloadItem, List list, p pVar) {
            this.f55966a = resourceDetectorFragment;
            this.f55967b = i11;
            this.f55968c = downloadItem;
            this.f55969d = list;
            this.f55970e = pVar;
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
            if (this.f55966a.isAdded() && !this.f55966a.isDetached()) {
                this.f55966a.i1(this.f55967b, this.f55968c, ((ResourceDetectors) this.f55969d.get(0)).getTotalEpisode());
            }
        }

        public void f(MemberCheckResult memberCheckResult) {
            a.C0734a.a(this, memberCheckResult);
        }

        public void onFail(String str) {
            boolean z10;
            String resourceId;
            Context context;
            Intrinsics.h(str, "errorMsg");
            a.C0734a.b(this, str);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "co_mem", "ResourceDetectorFragment --> immediateShowList() --> 单集多分辨率 --> " + str, false, 4, (Object) null);
            if (!nh.m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
            }
            if (this.f55966a.isAdded() && !this.f55966a.isDetached()) {
                DownloadManagerApi.a aVar2 = DownloadManagerApi.f2153j;
                DownloadManagerApi a11 = aVar2.a();
                String resourceId2 = this.f55968c.getResourceId();
                Subject D1 = this.f55970e.D1();
                if (D1 != null) {
                    z10 = D1.isSeries();
                } else {
                    z10 = false;
                }
                if (DownloadManagerApi.x0(a11, (String) null, resourceId2, z10, false, 8, (Object) null) && (resourceId = this.f55968c.getResourceId()) != null && (context = this.f55970e.getContext()) != null) {
                    aVar2.a().y0((String) null, context, "subjectdetail", resourceId);
                }
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55971a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55971a = function1;
        }

        public final Function a() {
            return this.f55971a;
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
            this.f55971a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d extends RecyclerView.l {
        d() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i11 = adapter.getItemCount();
            } else {
                i11 = 0;
            }
            if (childAdapterPosition == 0) {
                rect.left = 0;
                rect.right = dk.a.b(4);
            } else if (childAdapterPosition == i11 - 1) {
                rect.left = dk.a.b(4);
                rect.right = 0;
            } else {
                rect.left = dk.a.b(4);
                rect.right = dk.a.b(4);
            }
        }
    }

    private final void D0() {
        RecyclerView recyclerView;
        if (this.f55956e) {
            this.f55956e = false;
            m mVar = (m) getMViewBinding();
            if (mVar != null && (recyclerView = mVar.f50838k) != null) {
                recyclerView.post(new t0(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(ResourceDetectorFragment resourceDetectorFragment) {
        Context context;
        String str = resourceDetectorFragment.f55957f;
        if (str != null && (context = resourceDetectorFragment.getContext()) != null) {
            DownloadManagerApi.f2153j.a().y0((String) null, context, "subjectdetail", str);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x01d6 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01ef A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x001a A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0027 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x003e A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0044 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0048 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x004e A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0109 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x010e A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x011c A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0121 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0127 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012c A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0132 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0137 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0143 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0148 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x014e A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0153 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0161 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0166 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x016f A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0174 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0185 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x019c A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01a1 A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01ac A[Catch:{ all -> 0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01bd A[Catch:{ all -> 0x0013 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F0(com.transsion.moviedetailapi.DownloadItem r97, java.lang.Integer r98, int r99, int r100) {
        /*
            r96 = this;
            r1 = r96
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0013 }
            com.transsion.baselib.db.download.DownloadBean r0 = new com.transsion.baselib.db.download.DownloadBean     // Catch:{ all -> 0x0013 }
            java.lang.String r94 = ""
            if (r97 == 0) goto L_0x0016
            java.lang.String r2 = r97.getUrl()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0011
            goto L_0x0016
        L_0x0011:
            r3 = r2
            goto L_0x0018
        L_0x0013:
            r0 = move-exception
            goto L_0x020f
        L_0x0016:
            r3 = r94
        L_0x0018:
            if (r97 == 0) goto L_0x0023
            java.lang.String r2 = r97.getResourceId()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r4 = r2
            goto L_0x0025
        L_0x0023:
            r4 = r94
        L_0x0025:
            if (r97 == 0) goto L_0x0030
            java.lang.String r2 = r97.getName()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r5 = r2
            goto L_0x0032
        L_0x0030:
            r5 = r94
        L_0x0032:
            com.transsion.moviedetailapi.bean.Subject r2 = r1.f55953b     // Catch:{ all -> 0x0013 }
            r95 = 0
            if (r2 == 0) goto L_0x0044
            com.transsion.moviedetailapi.bean.Cover r2 = r2.getCover()     // Catch:{ all -> 0x0013 }
            if (r2 == 0) goto L_0x0044
            java.lang.String r2 = r2.getUrl()     // Catch:{ all -> 0x0013 }
            r6 = r2
            goto L_0x0046
        L_0x0044:
            r6 = r95
        L_0x0046:
            if (r97 == 0) goto L_0x004e
            java.lang.Long r2 = r97.getSize()     // Catch:{ all -> 0x0013 }
            r7 = r2
            goto L_0x0050
        L_0x004e:
            r7 = r95
        L_0x0050:
            r92 = 65535(0xffff, float:9.1834E-41)
            r93 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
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
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = -32
            r91 = -1
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r39, r40, r41, r42, r43, r45, r46, r47, r49, r50, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x00f5
            java.lang.String r2 = r97.getUploadBy()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x00f7
        L_0x00f5:
            r2 = r94
        L_0x00f7:
            r0.setUploadBy(r2)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x0102
            java.lang.String r2 = r97.getSourceUrl()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0104
        L_0x0102:
            r2 = r94
        L_0x0104:
            r0.setSourceUrl(r2)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x010e
            java.lang.String r2 = r97.getPostId()     // Catch:{ all -> 0x0013 }
            goto L_0x0110
        L_0x010e:
            r2 = r95
        L_0x0110:
            r0.setPostId(r2)     // Catch:{ all -> 0x0013 }
            r2 = 0
            if (r97 == 0) goto L_0x0121
            java.lang.Integer r3 = r97.getEpse()     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0121
            int r3 = r3.intValue()     // Catch:{ all -> 0x0013 }
            goto L_0x0122
        L_0x0121:
            r3 = r2
        L_0x0122:
            r0.setEpse(r3)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x012c
            int r3 = r97.getEp()     // Catch:{ all -> 0x0013 }
            goto L_0x012d
        L_0x012c:
            r3 = r2
        L_0x012d:
            r0.setEp(r3)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x0137
            int r3 = r97.getSe()     // Catch:{ all -> 0x0013 }
            goto L_0x0138
        L_0x0137:
            r3 = r2
        L_0x0138:
            r0.setSe(r3)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x0148
            java.lang.Integer r3 = r97.getResolution()     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0148
            int r3 = r3.intValue()     // Catch:{ all -> 0x0013 }
            goto L_0x0149
        L_0x0148:
            r3 = r2
        L_0x0149:
            r0.setResolution(r3)     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x0153
            java.lang.Integer r3 = r97.getRequireMemberType()     // Catch:{ all -> 0x0013 }
            goto L_0x0155
        L_0x0153:
            r3 = r95
        L_0x0155:
            r0.setRequireMemberType(r3)     // Catch:{ all -> 0x0013 }
            r3 = r99
            r0.setMultiresolution(r3)     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.Subject r3 = r1.f55953b     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0166
            java.lang.String r3 = r3.getSubjectId()     // Catch:{ all -> 0x0013 }
            goto L_0x0168
        L_0x0166:
            r3 = r95
        L_0x0168:
            r0.setSubjectId(r3)     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.Subject r3 = r1.f55953b     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0174
            java.lang.String r3 = r3.getTitle()     // Catch:{ all -> 0x0013 }
            goto L_0x0176
        L_0x0174:
            r3 = r95
        L_0x0176:
            r0.setSubjectName(r3)     // Catch:{ all -> 0x0013 }
            r3 = 1
            int r4 = r100 + 1
            r0.setResourcePosition(r4)     // Catch:{ all -> 0x0013 }
            com.transsion.baselib.db.download.DownloadBean$a r4 = com.transsion.baselib.db.download.DownloadBean.Companion     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.Subject r5 = r1.f55953b     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x0189
            java.lang.Integer r95 = r5.getSubjectType()     // Catch:{ all -> 0x0013 }
        L_0x0189:
            r5 = r95
            int r4 = r4.c(r5)     // Catch:{ all -> 0x0013 }
            r0.setType(r4)     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.Subject r4 = r1.f55953b     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x01a1
            java.lang.Integer r4 = r4.getSubjectType()     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x01a1
            int r4 = r4.intValue()     // Catch:{ all -> 0x0013 }
            goto L_0x01a7
        L_0x01a1:
            com.transsion.moviedetailapi.SubjectType r4 = com.transsion.moviedetailapi.SubjectType.MOVIE     // Catch:{ all -> 0x0013 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0013 }
        L_0x01a7:
            r0.setSubjectType(r4)     // Catch:{ all -> 0x0013 }
            if (r98 == 0) goto L_0x01b0
            int r3 = r98.intValue()     // Catch:{ all -> 0x0013 }
        L_0x01b0:
            r0.setTotalEpisode(r3)     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.Subject r0 = r1.f55953b     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x01d6
            java.util.List r0 = r0.getResourceDetectors()     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x01d6
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ all -> 0x0013 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0013 }
            if (r3 != 0) goto L_0x01d2
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.ResourceDetectors r0 = (com.transsion.moviedetailapi.bean.ResourceDetectors) r0     // Catch:{ all -> 0x0013 }
            java.lang.String r0 = r0.getResourceLink()     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x01d4
        L_0x01d2:
            r0 = r94
        L_0x01d4:
            r8 = r0
            goto L_0x01d8
        L_0x01d6:
            r8 = r94
        L_0x01d8:
            com.transsnet.downloader.DownloadManagerApi$a r0 = com.transsnet.downloader.DownloadManagerApi.f2153j     // Catch:{ all -> 0x0013 }
            com.transsnet.downloader.DownloadManagerApi r2 = r0.a()     // Catch:{ all -> 0x0013 }
            androidx.fragment.app.FragmentActivity r3 = r96.requireActivity()     // Catch:{ all -> 0x0013 }
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r0)     // Catch:{ all -> 0x0013 }
            com.transsion.moviedetailapi.bean.Subject r4 = r1.f55953b     // Catch:{ all -> 0x0013 }
            java.lang.String r5 = "subjectdetail"
            java.lang.String r7 = r1.f55955d     // Catch:{ all -> 0x0013 }
            if (r97 == 0) goto L_0x01f8
            java.lang.String r0 = r97.getResourceId()     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x01f6
            goto L_0x01f8
        L_0x01f6:
            r9 = r0
            goto L_0x01fa
        L_0x01f8:
            r9 = r94
        L_0x01fa:
            java.lang.String r10 = r1.f55952a     // Catch:{ all -> 0x0013 }
            int r13 = r1.f55960i     // Catch:{ all -> 0x0013 }
            r15 = 776(0x308, float:1.087E-42)
            r16 = 0
            r6 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            com.transsnet.downloader.DownloadManagerApi.N(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0013 }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0013 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0013 }
            goto L_0x0218
        L_0x020f:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x0218:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.ResourceDetectorFragment.F0(com.transsion.moviedetailapi.DownloadItem, java.lang.Integer, int, int):void");
    }

    private final MovieDetailViewModel G0() {
        return (MovieDetailViewModel) this.f55954c.getValue();
    }

    private final o0 H0() {
        return (o0) this.f55964m.getValue();
    }

    private final void J0() {
        List<ResourceDetectors> resourceDetectors;
        m mVar;
        RecyclerView recyclerView;
        Subject subject = this.f55953b;
        if (subject != null && (resourceDetectors = subject.getResourceDetectors()) != null && !resourceDetectors.isEmpty() && (mVar = (m) getMViewBinding()) != null && (recyclerView = mVar.f50838k) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.addItemDecoration(new j(a0.a(8.0f)));
            VipInfo vipInfo = null;
            if (resourceDetectors.get(0).isMultiResolution()) {
                p pVar = new p(this.f55953b, resourceDetectors.get(0).getResolutionList());
                Subject D1 = pVar.D1();
                if (D1 != null) {
                    vipInfo = D1.getVipInfo();
                }
                pVar.H1(vipInfo);
                pVar.l(R$id.itemRoot);
                pVar.s1(new u0(pVar, this, resourceDetectors));
                recyclerView.setAdapter(pVar);
                return;
            }
            l lVar = new l(this.f55953b, resourceDetectors);
            Subject D12 = lVar.D1();
            if (D12 != null) {
                vipInfo = D12.getVipInfo();
            }
            lVar.H1(vipInfo);
            lVar.l(R$id.itemRoot);
            lVar.s1(new v0(this));
            recyclerView.setAdapter(lVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(p pVar, ResourceDetectorFragment resourceDetectorFragment, List list, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadItem downloadItem = (DownloadItem) pVar.getData().get(i11);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.o(downloadItem.getResolution(), new b(resourceDetectorFragment, i11, downloadItem, list, pVar));
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(ResourceDetectorFragment resourceDetectorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        resourceDetectorFragment.h1(i11);
    }

    /* access modifiers changed from: private */
    public static final void N0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        List<ResourceDetectors> resourceDetectors;
        String str;
        Subject subject = resourceDetectorFragment.f55953b;
        if (subject != null && (resourceDetectors = subject.getResourceDetectors()) != null && !resourceDetectors.isEmpty()) {
            ResourceDetectors resourceDetectors2 = resourceDetectors.get(0);
            ResourceDetectorDialogFragment.a aVar = ResourceDetectorDialogFragment.f55941e;
            Subject subject2 = resourceDetectorFragment.f55953b;
            if (subject2 == null || (str = subject2.getTitle()) == null) {
                str = "";
            }
            ResourceDetectorDialogFragment a11 = aVar.a(str, resourceDetectors2);
            FragmentManager childFragmentManager = resourceDetectorFragment.getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            a11.show(childFragmentManager, "ResourceDetectorFragment --> ");
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = resourceDetectorFragment.f55953b;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), resourceDetectorFragment.requireContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void P0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        resourceDetectorFragment.l1();
    }

    /* access modifiers changed from: private */
    public static final void Q0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        String subjectId;
        Fragment parentFragment;
        a.C0299a.f(lg.a.f27369a, "VideoEpisodeFragment", "tvLanguage click then switch audio track", false, 4, (Object) null);
        Subject subject = resourceDetectorFragment.f55953b;
        if (subject != null && (subjectId = subject.getSubjectId()) != null && (parentFragment = resourceDetectorFragment.getParentFragment()) != null) {
            IStreamDetailService iStreamDetailService = (IStreamDetailService) TheRouter.d(IStreamDetailService.class, new Object[0]);
            if (iStreamDetailService != null) {
                iStreamDetailService.c(parentFragment, R$id.fl_bottom_dialog_container, subjectId, new r0(resourceDetectorFragment));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(ResourceDetectorFragment resourceDetectorFragment, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "info");
        resourceDetectorFragment.d1(dubsInfo);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void S0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = resourceDetectorFragment.f55953b;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), resourceDetectorFragment.requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void T0() {
        FrameLayout frameLayout;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (frameLayout = mVar.f50834g) != null) {
            frameLayout.setOnClickListener(new q0());
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(View view) {
        uh.b.f35468a.d(com.transsion.moviedetail.R$string.movie_detail_res_loading);
    }

    private final void V0() {
        List<ResourcesSeason> seasons;
        String str;
        if (this.f55963l && this.f55962k && this.f55960i > 1) {
            k1();
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) G0().L().f();
            if (resourcesSeasonList != null && (seasons = resourcesSeasonList.getSeasons()) != null) {
                int t11 = DownloadUtil.f2283a.t(seasons, this.f55960i);
                if (t11 <= 0) {
                    t11 = this.f55961j;
                }
                int i11 = t11;
                a.C0299a aVar = lg.a.f27369a;
                int i12 = this.f55960i;
                aVar.c("ResourceDetectorFragment --> ", "initOtherSe se:" + i12 + " resolution:" + i11, true);
                MovieDetailViewModel G0 = G0();
                Subject subject = this.f55953b;
                if (subject != null) {
                    str = subject.getSubjectId();
                } else {
                    str = null;
                }
                G0.x(str, this.f55960i, 1, 3, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit W0(ResourceDetectorFragment resourceDetectorFragment, Integer num) {
        a.C0299a aVar = lg.a.f27369a;
        int i11 = resourceDetectorFragment.f55960i;
        a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "seObserve:" + i11, false, 4, (Object) null);
        resourceDetectorFragment.k1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(ResourceDetectorFragment resourceDetectorFragment, Pair pair) {
        BLTextView bLTextView;
        a.C0299a aVar = lg.a.f27369a;
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "字幕选择了, name:" + first + ", " + second, false, 4, (Object) null);
        if (resourceDetectorFragment.f55965n) {
            a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "字幕选择了, 是多配音，不展示字幕", false, 4, (Object) null);
            return Unit.f74408a;
        }
        m mVar = (m) resourceDetectorFragment.getMViewBinding();
        if (!(mVar == null || (bLTextView = mVar.f50839l) == null)) {
            bLTextView.setText((CharSequence) pair.getFirst());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(ResourceDetectorFragment resourceDetectorFragment, List list) {
        BLTextView bLTextView;
        BLTextView bLTextView2;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            m mVar = (m) resourceDetectorFragment.getMViewBinding();
            if (!(mVar == null || (bLTextView = mVar.f50839l) == null)) {
                jg.c.g(bLTextView);
            }
            return Unit.f74408a;
        }
        m mVar2 = (m) resourceDetectorFragment.getMViewBinding();
        if (!(mVar2 == null || (bLTextView2 = mVar2.f50839l) == null)) {
            jg.c.k(bLTextView2);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(ResourceDetectorFragment resourceDetectorFragment, ResourcesSeasonList resourcesSeasonList) {
        List<ResourcesSeason> list;
        resourceDetectorFragment.f55963l = true;
        if (resourcesSeasonList != null) {
            list = resourcesSeasonList.getSeasons();
        } else {
            list = null;
        }
        resourceDetectorFragment.e1(resourcesSeasonList, list);
        a.C0299a aVar = lg.a.f27369a;
        int i11 = resourceDetectorFragment.f55960i;
        a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "seasonListObserve:" + i11, false, 4, (Object) null);
        resourceDetectorFragment.V0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit a1(ResourceDetectorFragment resourceDetectorFragment, DownloadListBean downloadListBean) {
        int i11;
        List<DownloadItem> items;
        Integer resolution;
        a.C0299a aVar = lg.a.f27369a;
        int i12 = resourceDetectorFragment.f55960i;
        a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "downloadListPreload Observe:" + i12, false, 4, (Object) null);
        resourceDetectorFragment.f55962k = true;
        if (resourceDetectorFragment.c1()) {
            if (downloadListBean == null || (resolution = downloadListBean.getResolution()) == null) {
                i11 = 480;
            } else {
                i11 = resolution.intValue();
            }
            resourceDetectorFragment.f55961j = i11;
            if (!(downloadListBean == null || (items = downloadListBean.getItems()) == null || items.isEmpty())) {
                resourceDetectorFragment.f55958g.put(Integer.valueOf(resourceDetectorFragment.f55960i), items);
                resourceDetectorFragment.m1(items, downloadListBean.getTotalEpisode());
            }
            resourceDetectorFragment.V0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b1(ResourceDetectorFragment resourceDetectorFragment, DownloadListBean downloadListBean) {
        int i11;
        List<DownloadItem> items;
        Integer resolution;
        resourceDetectorFragment.hideLoading();
        MovieDetailActivity.f55825t.a("获取到数据之后展示数据");
        if (resourceDetectorFragment.c1()) {
            if (downloadListBean == null || (resolution = downloadListBean.getResolution()) == null) {
                i11 = 480;
            } else {
                i11 = resolution.intValue();
            }
            resourceDetectorFragment.f55961j = i11;
            if (!(downloadListBean == null || (items = downloadListBean.getItems()) == null || items.isEmpty())) {
                resourceDetectorFragment.f55958g.put(Integer.valueOf(resourceDetectorFragment.f55960i), items);
                resourceDetectorFragment.m1(items, downloadListBean.getTotalEpisode());
            }
        }
        return Unit.f74408a;
    }

    private final boolean c1() {
        List<ResourceDetectors> resourceDetectors;
        Subject subject = this.f55953b;
        if (subject == null || (resourceDetectors = subject.getResourceDetectors()) == null || resourceDetectors.isEmpty()) {
            return false;
        }
        return resourceDetectors.get(0).isCollection();
    }

    private final void d1(DubsInfo dubsInfo) {
        G0().P().q(dubsInfo);
    }

    private final void e1(ResourcesSeasonList resourcesSeasonList, List list) {
        int i11;
        m mVar;
        BLTextView bLTextView;
        BLTextView bLTextView2;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i11 <= 1) {
            m mVar2 = (m) getMViewBinding();
            if (mVar2 != null && (bLTextView2 = mVar2.f50833f) != null) {
                jg.c.g(bLTextView2);
            }
        } else if (list != null && (mVar = (m) getMViewBinding()) != null && (bLTextView = mVar.f50833f) != null) {
            jg.c.k(bLTextView);
            bLTextView.setOnClickListener(new w0(resourcesSeasonList, this, list));
        }
    }

    /* access modifiers changed from: private */
    public static final void f1(ResourcesSeasonList resourcesSeasonList, ResourceDetectorFragment resourceDetectorFragment, List list, View view) {
        Integer num;
        VideoDetailSeasonsSelectFragment.a aVar = VideoDetailSeasonsSelectFragment.f56045h;
        Subject subject = resourceDetectorFragment.f55953b;
        if (subject != null) {
            num = subject.getSubjectType();
        } else {
            num = null;
        }
        VideoDetailSeasonsSelectFragment a11 = aVar.a(resourcesSeasonList, num);
        a11.x0(resourceDetectorFragment.f55960i);
        Fragment parentFragment = resourceDetectorFragment.getParentFragment();
        if (parentFragment != null) {
            a11.n0(parentFragment, R$id.fl_bottom_dialog_container);
        }
        a11.w0(new x0(list, resourceDetectorFragment));
    }

    /* access modifiers changed from: private */
    public static final Unit g1(List list, ResourceDetectorFragment resourceDetectorFragment, int i11) {
        String str;
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ResourcesSeason) obj).getSe() == i11) {
                break;
            }
        }
        ResourcesSeason resourcesSeason = (ResourcesSeason) obj;
        if (resourcesSeason == null) {
            return Unit.f74408a;
        }
        resourceDetectorFragment.f55960i = resourcesSeason.getSe();
        resourceDetectorFragment.k1();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "seChange:" + resourceDetectorFragment.f55960i, false, 4, (Object) null);
        resourceDetectorFragment.G0().K().q(Integer.valueOf(resourceDetectorFragment.f55960i));
        resourceDetectorFragment.j1(com.transsion.baseui.util.n.a(resourcesSeason.getSe()));
        if (resourceDetectorFragment.f55958g.containsKey(Integer.valueOf(resourcesSeason.getSe()))) {
            a.C0299a.f(aVar, "ResourceDetectorFragment --> ", "se:" + resourceDetectorFragment.f55960i + " 已有缓存, 直接设数据", false, 4, (Object) null);
            List list2 = (List) resourceDetectorFragment.f55958g.get(Integer.valueOf(resourcesSeason.getSe()));
            if (list2 != null) {
                resourceDetectorFragment.m1(list2, Integer.valueOf(resourcesSeason.getMaxEp()));
            }
        } else {
            resourceDetectorFragment.showLoading();
            int t11 = DownloadUtil.f2283a.t(list, resourceDetectorFragment.f55960i);
            if (t11 <= 0) {
                t11 = resourceDetectorFragment.f55961j;
            }
            int i12 = t11;
            aVar.c("ResourceDetectorFragment --> ", "se:" + resourceDetectorFragment.f55960i + " 无缓存，请求数据, resolution:" + i12, true);
            MovieDetailViewModel G0 = resourceDetectorFragment.G0();
            Subject subject = resourceDetectorFragment.f55953b;
            if (subject != null) {
                str = subject.getSubjectId();
            }
            G0.x(str, resourcesSeason.getSe(), 1, 3, i12);
        }
        return Unit.f74408a;
    }

    private final void h1(int i11) {
        String str;
        boolean z10;
        String str2;
        boolean z11;
        List<ResourceDetectors> resourceDetectors;
        String subjectId;
        Context context;
        List<ResourceDetectors> resourceDetectors2;
        String str3;
        int i12 = i11;
        Subject subject = this.f55953b;
        String str4 = "";
        if (subject == null || (resourceDetectors2 = subject.getResourceDetectors()) == null) {
            str = str4;
            z10 = false;
        } else {
            if (!resourceDetectors2.isEmpty()) {
                str3 = resourceDetectors2.get(0).getResourceLink();
                if (str3 == null) {
                    str3 = str4;
                }
                String resourceId = resourceDetectors2.get(0).getResourceId();
                if (resourceId != null) {
                    str4 = resourceId;
                }
                if (resourceDetectors2.get(0).isMultiResolution()) {
                    z10 = true;
                    str = str3;
                }
            } else {
                str3 = str4;
            }
            z10 = false;
            str = str3;
        }
        DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
        DownloadManagerApi a11 = aVar.a();
        Subject subject2 = this.f55953b;
        DownloadItem downloadItem = null;
        if (subject2 != null) {
            str2 = subject2.getSubjectId();
        } else {
            str2 = null;
        }
        Subject subject3 = this.f55953b;
        if (subject3 != null) {
            z11 = subject3.isSeries();
        } else {
            z11 = false;
        }
        if (a11.w0(str2, str4, z11, z10)) {
            Subject subject4 = this.f55953b;
            if (subject4 != null && (subjectId = subject4.getSubjectId()) != null && (context = getContext()) != null) {
                DownloadManagerApi.z0(aVar.a(), subjectId, context, "subjectdetail", (String) null, 8, (Object) null);
                return;
            }
            return;
        }
        Subject subject5 = this.f55953b;
        if (subject5 != null && (resourceDetectors = subject5.getResourceDetectors()) != null && !resourceDetectors.isEmpty()) {
            ResourceDetectors resourceDetectors3 = resourceDetectors.get(0);
            if (resourceDetectors3 == null || !resourceDetectors3.isMultiResolution()) {
                DownloadManagerApi a12 = aVar.a();
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.g(requireActivity, "requireActivity(...)");
                DownloadManagerApi.N(a12, requireActivity, this.f55953b, "subjectdetail", (String) null, this.f55955d, str, (String) null, this.f55952a, (String) null, false, this.f55960i, false, 840, (Object) null);
                return;
            }
            List<DownloadItem> resolutionList = resourceDetectors3.getResolutionList();
            if (resolutionList != null) {
                downloadItem = resolutionList.get(i12);
            }
            if (downloadItem != null) {
                F0(downloadItem, 1, 1, i12);
            }
        }
    }

    private final void hideLoading() {
        FrameLayout frameLayout;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (frameLayout = mVar.f50834g) != null) {
            jg.c.g(frameLayout);
        }
    }

    /* access modifiers changed from: private */
    public final void i1(int i11, DownloadItem downloadItem, Integer num) {
        boolean z10;
        List<ResourceDetectors> resourceDetectors;
        Context context;
        DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
        DownloadManagerApi a11 = aVar.a();
        String resourceId = downloadItem.getResourceId();
        Subject subject = this.f55953b;
        if (subject != null) {
            z10 = subject.isSeries();
        } else {
            z10 = false;
        }
        DownloadItem downloadItem2 = null;
        if (DownloadManagerApi.x0(a11, (String) null, resourceId, z10, false, 8, (Object) null)) {
            String resourceId2 = downloadItem.getResourceId();
            if (resourceId2 != null && (context = getContext()) != null) {
                aVar.a().y0((String) null, context, "subjectdetail", resourceId2);
                return;
            }
            return;
        }
        Subject subject2 = this.f55953b;
        if (subject2 != null && (resourceDetectors = subject2.getResourceDetectors()) != null && !resourceDetectors.isEmpty()) {
            ResourceDetectors resourceDetectors2 = resourceDetectors.get(0);
            if (resourceDetectors2 == null || !resourceDetectors2.isMultiResolution()) {
                F0(downloadItem, num, 0, i11);
                return;
            }
            List<DownloadItem> resolutionList = resourceDetectors2.getResolutionList();
            if (resolutionList != null) {
                downloadItem2 = resolutionList.get(i11);
            }
            if (downloadItem2 != null) {
                F0(downloadItem2, num, 1, i11);
            }
        }
    }

    private final void j1(String str) {
        i iVar = i.f61672a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "season_tab");
        linkedHashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        Unit unit = Unit.f74408a;
        iVar.p("subjectdetail", linkedHashMap);
    }

    private final void k1() {
        m mVar;
        BLTextView bLTextView;
        BLTextView bLTextView2;
        Subject subject = this.f55953b;
        String str = null;
        if (subject == null || !subject.isTvType()) {
            Subject subject2 = this.f55953b;
            if (subject2 != null && subject2.isEduType() && (mVar = (m) getMViewBinding()) != null && (bLTextView = mVar.f50833f) != null) {
                Context context = getContext();
                if (context != null) {
                    str = context.getString(com.transsnet.downloader.R$string.download_video_detail_unit_index, new Object[]{f.a(this.f55960i)});
                }
                bLTextView.setText(str);
                return;
            }
            return;
        }
        m mVar2 = (m) getMViewBinding();
        if (mVar2 != null && (bLTextView2 = mVar2.f50833f) != null) {
            Context context2 = getContext();
            if (context2 != null) {
                str = context2.getString(com.transsnet.downloader.R$string.download_video_detail_season_index, new Object[]{f.a(this.f55960i)});
            }
            bLTextView2.setText(str);
        }
    }

    private final void l1() {
        List<ResourceDetectors> resourceDetectors;
        String resourceLink;
        Subject subject = this.f55953b;
        String str = "";
        if (!(subject == null || (resourceDetectors = subject.getResourceDetectors()) == null || resourceDetectors.isEmpty() || (resourceLink = resourceDetectors.get(0).getResourceLink()) == null)) {
            str = resourceLink;
        }
        DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        DownloadManagerApi.N(a11, requireActivity, this.f55953b, "subjectdetail", (String) null, this.f55955d, str, (String) null, this.f55952a, (String) null, false, this.f55960i, false, 840, (Object) null);
    }

    private final void m1(List list, Integer num) {
        int i11;
        RecyclerView recyclerView;
        String str;
        String str2;
        Integer num2;
        VipInfo vipInfo;
        RecyclerView recyclerView2;
        BLTextView bLTextView;
        List arrayList = new ArrayList();
        Context context = getContext();
        if (context == null || !com.transsion.baseui.util.b.a(context)) {
            i11 = 3;
        } else {
            i11 = 6;
        }
        if (list.size() > i11) {
            arrayList = list.subList(0, i11);
            m mVar = (m) getMViewBinding();
            if (!(mVar == null || (bLTextView = mVar.f50840m) == null)) {
                jg.c.k(bLTextView);
            }
        } else {
            arrayList.addAll(list);
        }
        try {
            Result.Companion companion = Result.Companion;
            n nVar = this.f55959h;
            if (nVar == null) {
                m mVar2 = (m) getMViewBinding();
                RecyclerView recyclerView3 = null;
                if (!(mVar2 == null || (recyclerView = mVar2.f50838k) == null)) {
                    recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), i11));
                    recyclerView.addItemDecoration(new d());
                    Subject subject = this.f55953b;
                    if (subject == null || (str = subject.getTitle()) == null) {
                        str = "";
                    }
                    Subject subject2 = this.f55953b;
                    if (subject2 != null) {
                        str2 = subject2.getDuration();
                    } else {
                        str2 = null;
                    }
                    String str3 = str2;
                    Subject subject3 = this.f55953b;
                    if (subject3 != null) {
                        num2 = subject3.getSubjectType();
                    } else {
                        num2 = null;
                    }
                    n nVar2 = new n(str, str3, arrayList, num2);
                    this.f55959h = nVar2;
                    Subject subject4 = this.f55953b;
                    if (subject4 != null) {
                        vipInfo = subject4.getVipInfo();
                    } else {
                        vipInfo = null;
                    }
                    nVar2.M1(vipInfo);
                    nVar2.L1(this.f55953b);
                    nVar2.l(R$id.itemRoot);
                    nVar2.s1(new s0(this, num));
                    recyclerView.setAdapter(nVar2);
                    m mVar3 = (m) getMViewBinding();
                    if (!(mVar3 == null || (recyclerView2 = mVar3.f50838k) == null)) {
                        recyclerView2.setItemAnimator((RecyclerView.j) null);
                    }
                    recyclerView3 = recyclerView;
                }
                Result.m1constructorimpl(recyclerView3);
            } else if (nVar != null) {
                nVar.n1(arrayList);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final void n1(ResourceDetectorFragment resourceDetectorFragment, Integer num, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DownloadItem downloadItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (baseQuickAdapter.getItemCount() > i11) {
            Object f02 = baseQuickAdapter.f0(i11);
            if (f02 instanceof DownloadItem) {
                downloadItem = (DownloadItem) f02;
            } else {
                downloadItem = null;
            }
            if (downloadItem != null) {
                resourceDetectorFragment.i1(i11, downloadItem, num);
            }
        }
    }

    private final void showLoading() {
        FrameLayout frameLayout;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (frameLayout = mVar.f50834g) != null) {
            jg.c.k(frameLayout);
        }
    }

    /* renamed from: I0 */
    public m getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        m c11 = m.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        BLTextView bLTextView;
        BLTextView bLTextView2;
        AppCompatImageView appCompatImageView2;
        AppCompatTextView appCompatTextView;
        m mVar = (m) getMViewBinding();
        if (!(mVar == null || (appCompatTextView = mVar.f50830c) == null)) {
            appCompatTextView.setOnClickListener(new o0(this));
        }
        m mVar2 = (m) getMViewBinding();
        if (!(mVar2 == null || (appCompatImageView2 = mVar2.f50829b) == null)) {
            appCompatImageView2.setOnClickListener(new y0(this));
        }
        m mVar3 = (m) getMViewBinding();
        if (!(mVar3 == null || (bLTextView2 = mVar3.f50840m) == null)) {
            bLTextView2.setOnClickListener(new z0(this));
        }
        m mVar4 = (m) getMViewBinding();
        if (!(mVar4 == null || (bLTextView = mVar4.f50839l) == null)) {
            bLTextView.setOnClickListener(new a1(this));
        }
        m mVar5 = (m) getMViewBinding();
        if (mVar5 != null && (appCompatImageView = mVar5.f50829b) != null) {
            appCompatImageView.setOnClickListener(new b1(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: com.transsion.moviedetailapi.bean.DubsInfo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initViewData() {
        /*
            r12 = this;
            boolean r0 = r12.c1()
            r1 = 0
            if (r0 == 0) goto L_0x0019
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r0 = r12.G0()
            com.transsion.moviedetailapi.bean.Subject r2 = r12.f55953b
            if (r2 == 0) goto L_0x0014
            java.lang.String r2 = r2.getSubjectId()
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            r0.z(r2)
            goto L_0x001c
        L_0x0019:
            r12.J0()
        L_0x001c:
            r12.D0()
            r12.T0()
            com.transsion.moviedetailapi.bean.Subject r0 = r12.f55953b
            if (r0 == 0) goto L_0x002f
            java.util.List r0 = r0.getDubs()
            if (r0 == 0) goto L_0x002f
            r12.M0(r0)
        L_0x002f:
            com.transsion.moviedetailapi.bean.Subject r0 = r12.f55953b
            if (r0 == 0) goto L_0x00d9
            java.lang.String r2 = r0.getSubjectId()
            java.util.List r3 = r0.getDubs()
            r4 = 1
            if (r3 == 0) goto L_0x0050
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r4
            if (r5 != r4) goto L_0x0050
            int r5 = r3.size()
            if (r5 <= r4) goto L_0x0050
            r5 = r4
            goto L_0x0051
        L_0x0050:
            r5 = 0
        L_0x0051:
            r12.f55965n = r5
            lg.a$a r6 = lg.a.f27369a
            if (r3 == 0) goto L_0x0060
            int r5 = r3.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x0061
        L_0x0060:
            r5 = r1
        L_0x0061:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "video res-dubs size: "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r8 = r7.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "ResourceDetectorFragment --> "
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            boolean r5 = r12.f55965n
            if (r5 == 0) goto L_0x00b8
            if (r3 == 0) goto L_0x00b8
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0086:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x009e
            java.lang.Object r5 = r3.next()
            r6 = r5
            com.transsion.moviedetailapi.bean.DubsInfo r6 = (com.transsion.moviedetailapi.bean.DubsInfo) r6
            java.lang.String r6 = r6.getSubjectId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r2)
            if (r6 == 0) goto L_0x0086
            r1 = r5
        L_0x009e:
            com.transsion.moviedetailapi.bean.DubsInfo r1 = (com.transsion.moviedetailapi.bean.DubsInfo) r1
            if (r1 == 0) goto L_0x00b8
            r1.setSelected(r4)
            g4.a r2 = r12.getMViewBinding()
            cn.m r2 = (cn.m) r2
            if (r2 == 0) goto L_0x00b8
            com.noober.background.view.BLTextView r2 = r2.f50839l
            if (r2 == 0) goto L_0x00b8
            java.lang.String r1 = r1.getLanName()
            r2.setText(r1)
        L_0x00b8:
            java.util.List r0 = r0.getResourceDetectors()
            if (r0 == 0) goto L_0x00d9
            java.lang.Object r0 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.moviedetailapi.bean.ResourceDetectors r0 = (com.transsion.moviedetailapi.bean.ResourceDetectors) r0
            if (r0 == 0) goto L_0x00d9
            g4.a r1 = r12.getMViewBinding()
            cn.m r1 = (cn.m) r1
            if (r1 == 0) goto L_0x00d9
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f50831d
            if (r1 == 0) goto L_0x00d9
            java.lang.String r0 = r0.getUploadBy()
            r1.setText(r0)
        L_0x00d9:
            g4.a r0 = r12.getMViewBinding()
            cn.m r0 = (cn.m) r0
            if (r0 == 0) goto L_0x00e8
            com.transsion.moviedetail.view.WatchModeTipsView r0 = r0.f50837j
            if (r0 == 0) goto L_0x00e8
            r0.checkShow()
        L_0x00e8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.ResourceDetectorFragment.initViewData():void");
    }

    public void initViewModel() {
        BLTextView bLTextView;
        int i11;
        Subject subject;
        BLTextView bLTextView2;
        G0().L().j(this, new c(new c1(this)));
        G0().y().j(this, new c(new d1(this)));
        G0().w().j(this, new c(new e1(this)));
        G0().K().j(this, new c(new f1(this)));
        G0().K().q(Integer.valueOf(this.f55960i));
        Subject subject2 = this.f55953b;
        if ((subject2 == null || !subject2.isMovieType()) && ((subject = this.f55953b) == null || !subject.isTvType())) {
            m mVar = (m) getMViewBinding();
            if (!(mVar == null || (bLTextView2 = mVar.f50839l) == null)) {
                jg.c.g(bLTextView2);
            }
        } else {
            m mVar2 = (m) getMViewBinding();
            if (!(mVar2 == null || (bLTextView = mVar2.f50839l) == null)) {
                if (this.f55965n) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                bLTextView.setVisibility(i11);
            }
        }
        H0().d().j(this, new c(new g1(this)));
        H0().c().j(this, new c(new p0(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void receiveArguments() {
        Serializable serializable;
        Subject subject;
        String str;
        boolean z10;
        String str2;
        int i11;
        Bundle arguments = getArguments();
        String str3 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("data_key_resource_detectors");
        } else {
            serializable = null;
        }
        if (serializable instanceof Subject) {
            subject = (Subject) serializable;
        } else {
            subject = null;
        }
        this.f55953b = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("ops");
        } else {
            str = null;
        }
        this.f55955d = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("auto_play");
        } else {
            z10 = false;
        }
        this.f55956e = z10;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str2 = arguments4.getString("auto_play_resource_id");
        } else {
            str2 = null;
        }
        this.f55957f = str2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str3 = arguments5.getString("module_name");
        }
        this.f55952a = str3;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            i11 = arguments6.getInt("season");
        } else {
            i11 = 1;
        }
        this.f55960i = i11;
        if (i11 <= 0) {
            this.f55960i = 1;
        }
    }

    public void retryLoadData() {
    }

    private final void M0(List list) {
    }
}
