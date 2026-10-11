package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.adapter.g;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.widget.DownloadResLoadMoreView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import py.z;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J'\u0010\u001b\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0004J\u0019\u00102\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010)J\u000f\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010)J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0004J\u0017\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u0014J\u000f\u0010B\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010\u0004J\u0015\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\r¢\u0006\u0004\bG\u0010)J\u0015\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020\r¢\u0006\u0004\bI\u0010\u0014J\r\u0010J\u001a\u00020\r¢\u0006\u0004\bJ\u0010)R\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0016\u0010V\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010]\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010UR\u0016\u0010_\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010PR\u0016\u0010a\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010PR\u0016\u0010c\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\"\u0010g\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bd\u0010U\u001a\u0004\be\u0010)\"\u0004\bf\u0010\u0014R\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010XR\u0018\u0010s\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010XR\u0018\u0010u\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010XR\u0016\u0010w\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010PR\u0016\u0010y\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010PR\u0016\u0010{\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010PR\u0016\u0010}\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010PR\u0016\u0010\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010PR\u0018\u0010\u0001\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010PR&\u0010\u0001\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010U\u001a\u0005\b\u0001\u0010)\"\u0005\b\u0001\u0010\u0014R\u0019\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bP\u0010\u0001R\u0018\u0010\u0001\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010PR\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R0\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0005\b\u0001\u0010\nR\u0016\u0010\u0001\u001a\u0004\u0018\u00010+8F¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadMultiListFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/z;", "<init>", "()V", "", "Lcom/transsion/moviedetailapi/bean/ResourcesSeason;", "seasons", "", "U0", "(Ljava/util/List;)V", "Lcom/transsnet/downloader/bean/DownloadListBean;", "bean", "", "a1", "(Lcom/transsnet/downloader/bean/DownloadListBean;)Z", "initView", "k1", "isSelected", "m1", "(Z)V", "n1", "loadData", "showNotNetError", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "hasMore", "t1", "(Ljava/util/List;Z)V", "targetItem", "s1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "startLoading", "hideLoading", "h1", "()Z", "o1", "", "X0", "()I", "W0", "initViewData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Z0", "(Landroid/view/LayoutInflater;)Lpy/z;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "hidden", "onHiddenChanged", "onDestroy", "Lny/c;", "control", "q1", "(Lny/c;)V", "b1", "selectAll", "l1", "j1", "Lcom/transsnet/downloader/adapter/g;", "l", "Lcom/transsnet/downloader/adapter/g;", "mAdapter", "m", "I", "resolution", "n", "resolutionTabPosition", "o", "Z", "isShowLoading", "p", "Ljava/lang/String;", "pageFrom", "q", "lastPageFrom", "r", "showPremiumIfNeed", "s", "curSeason", "t", "targetSeason", "u", "epIndex", "v", "getHasMoreSeasons", "setHasMoreSeasons", "hasMoreSeasons", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "w", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "currentViewModel", "Lcom/transsion/moviedetailapi/bean/Subject;", "x", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "y", "groupId", "z", "ops", "A", "targetResourceId", "B", "startPosition", "C", "endPosition", "D", "totalPosition", "E", "curTotalPosition", "F", "startEpisode", "G", "endEpisode", "H", "i1", "setSelectAll", "isSelectAll", "", "J", "localTotalSize", "unableSize", "Lkotlinx/coroutines/n0;", "K", "Lkotlinx/coroutines/n0;", "downloadCoroutineScope", "L", "Lny/c;", "tabControl", "M", "Ljava/util/List;", "getSeasonsList", "()Ljava/util/List;", "p1", "seasonsList", "Y0", "()Ljava/lang/Integer;", "maxResolution", "N", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class DownloadMultiListFragment extends DownloadReDetectorBaseFragment<z> {
    public static final a N = new a((DefaultConstructorMarker) null);
    private String A;
    private int B = 1;
    private int C = 1;
    private int D = 1;
    private int E = 1;
    private int F = 1;
    private int G = 1;
    private boolean H;
    /* access modifiers changed from: private */
    public long I;
    /* access modifiers changed from: private */
    public int J;
    private final n0 K = o0.a(y0.b());
    /* access modifiers changed from: private */
    public ny.c L;
    private List M;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public g f70894l;

    /* renamed from: m  reason: collision with root package name */
    private int f70895m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f70896n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f70897o = true;

    /* renamed from: p  reason: collision with root package name */
    private String f70898p = "";

    /* renamed from: q  reason: collision with root package name */
    private String f70899q = "";

    /* renamed from: r  reason: collision with root package name */
    private boolean f70900r;

    /* renamed from: s  reason: collision with root package name */
    private int f70901s;

    /* renamed from: t  reason: collision with root package name */
    private int f70902t;

    /* renamed from: u  reason: collision with root package name */
    private int f70903u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f70904v;

    /* renamed from: w  reason: collision with root package name */
    private DownloadResourcesDetectorViewModel f70905w;

    /* renamed from: x  reason: collision with root package name */
    private Subject f70906x;

    /* renamed from: y  reason: collision with root package name */
    private String f70907y;

    /* renamed from: z  reason: collision with root package name */
    private String f70908z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadMultiListFragment a(String str, String str2, Subject subject, String str3, String str4, String str5, Integer num, int i11, boolean z10, boolean z11, int i12, int i13, int i14) {
            DownloadMultiListFragment downloadMultiListFragment = new DownloadMultiListFragment();
            downloadMultiListFragment.setArguments(d.b(TuplesKt.a("extra_page_from", str), TuplesKt.a("extra_last_page_from", str2), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_group_id", str3), TuplesKt.a("extra_ops", str4), TuplesKt.a("extra_target_resource_id", str5), TuplesKt.a("extra_resolution", num), TuplesKt.a("extra_show_premium_if_need", Boolean.valueOf(z10)), TuplesKt.a("extra_resolution_position", Integer.valueOf(i11)), TuplesKt.a("extra_ep_index", Integer.valueOf(i14)), TuplesKt.a("extra_resolution_is_show_loading", Boolean.valueOf(z11)), TuplesKt.a("extra_season", Integer.valueOf(i12)), TuplesKt.a("extra_series_position", Integer.valueOf(i13))));
            return downloadMultiListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends DiffUtil.e {
        b() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(DownloadBean downloadBean, DownloadBean downloadBean2) {
            Intrinsics.h(downloadBean, "oldItem");
            Intrinsics.h(downloadBean2, "newItem");
            if (!Intrinsics.c(downloadBean.getResourceId(), downloadBean2.getResourceId()) || downloadBean.getStatus() != downloadBean2.getStatus() || downloadBean.getProgress() != downloadBean2.getProgress() || !Intrinsics.c(downloadBean.getUpdateTimeStamp(), downloadBean2.getUpdateTimeStamp())) {
                return false;
            }
            return true;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(DownloadBean downloadBean, DownloadBean downloadBean2) {
            Intrinsics.h(downloadBean, "oldItem");
            Intrinsics.h(downloadBean2, "newItem");
            return Intrinsics.c(downloadBean.getUrl(), downloadBean2.getUrl());
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70909a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70909a = function1;
        }

        public final Function a() {
            return this.f70909a;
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
            this.f70909a.invoke(obj);
        }
    }

    private final void U0(List list) {
        int i11;
        boolean z10 = false;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i11 > 1) {
            z10 = true;
        }
        this.f70904v = z10;
        if (list != null) {
            Pair A2 = DownloadUtil.f2283a.A(list, this.f70901s, this.f70895m);
            this.D = ((Number) A2.getFirst()).intValue();
            this.B = ((Number) A2.getSecond()).intValue();
            this.C = X0();
            this.F = ((Number) A2.getSecond()).intValue();
            this.G = W0();
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.r(aVar, tag, new String[]{"initViewModel,season:" + this.f70901s + ", epIndex:" + this.f70903u + ", resolution:" + this.f70895m + " start:" + this.B + ", end:" + this.C + ", total:" + this.D + ", startEp:" + this.F + ", endEp:" + this.G}, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void V0(DownloadMultiListFragment downloadMultiListFragment, DefaultView defaultView, View view) {
        downloadMultiListFragment.startLoading();
        downloadMultiListFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final int W0() {
        return RangesKt.i(this.F + 19, RangesKt.i(this.E, this.D));
    }

    private final int X0() {
        return RangesKt.i(this.B + 19, this.D);
    }

    private final boolean a1(DownloadListBean downloadListBean) {
        this.B = this.C + 1;
        int X0 = X0();
        this.C = X0;
        if (this.B < X0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(DownloadMultiListFragment downloadMultiListFragment, long j11, boolean z10) {
        downloadMultiListFragment.o1();
        downloadMultiListFragment.k1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final boolean d1(DownloadMultiListFragment downloadMultiListFragment) {
        return downloadMultiListFragment.f70904v;
    }

    /* access modifiers changed from: private */
    public static final void e1(DownloadMultiListFragment downloadMultiListFragment, g gVar) {
        if (m.f34545a.e()) {
            downloadMultiListFragment.loadData();
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        gVar.getRecyclerView().postDelayed(new q0(gVar), 500);
    }

    /* access modifiers changed from: private */
    public static final void f1(g gVar) {
        gVar.h0().v();
    }

    /* access modifiers changed from: private */
    public static final Unit g1(DownloadMultiListFragment downloadMultiListFragment, DownloadListBean downloadListBean) {
        String str;
        f h02;
        f h03;
        g gVar;
        f h04;
        List<Object> data;
        DownloadMultiListFragment downloadMultiListFragment2 = downloadMultiListFragment;
        downloadMultiListFragment.hideLoading();
        Integer num = null;
        if (downloadListBean == null) {
            g gVar2 = downloadMultiListFragment2.f70894l;
            if (gVar2 == null || (data = gVar2.getData()) == null || data.size() != 0) {
                g gVar3 = downloadMultiListFragment2.f70894l;
                if (!(gVar3 == null || (h03 = gVar3.h0()) == null || !h03.r() || (gVar = downloadMultiListFragment2.f70894l) == null || (h04 = gVar.h0()) == null)) {
                    h04.v();
                }
                g gVar4 = downloadMultiListFragment2.f70894l;
                if (!(gVar4 == null || (h02 = gVar4.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
            } else if (m.f34545a.e()) {
                downloadMultiListFragment.showEmpty();
            }
            return Unit.f74408a;
        }
        boolean a12 = downloadMultiListFragment.a1(downloadListBean);
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadMultiListFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        List<DownloadItem> items = downloadListBean.getItems();
        if (items != null) {
            num = Integer.valueOf(items.size());
        }
        int i11 = downloadMultiListFragment2.B;
        int i12 = downloadMultiListFragment2.C;
        int i13 = downloadMultiListFragment2.F;
        int i14 = downloadMultiListFragment2.G;
        a.C0299a.r(aVar, tag, new String[]{"get data from  net, size: " + num + ",hasMore:" + a12 + ",start:" + i11 + ",end:" + i12 + ", startEp:" + i13 + ",endEp:" + i14}, false, 4, (Object) null);
        DownloadUtil downloadUtil = DownloadUtil.f2283a;
        Subject subject = downloadMultiListFragment2.f70906x;
        String str2 = downloadMultiListFragment2.f70907y;
        String str3 = downloadMultiListFragment2.f70898p;
        String str4 = downloadMultiListFragment2.f70899q;
        String str5 = downloadMultiListFragment2.f70908z;
        if (subject == null || (str = subject.getTitle()) == null) {
            str = "";
        }
        downloadMultiListFragment2.t1(DownloadUtil.y(downloadUtil, downloadListBean, subject, str2, str3, str4, str5, str, (List) null, 128, (Object) null), a12);
        return Unit.f74408a;
    }

    private final View getEmptyView(Context context) {
        DefaultView defaultView = new DefaultView(context);
        defaultView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        defaultView.setDefaultImage(R$mipmap.ic_no_content);
        String string = context.getString(R$string.no_content);
        Intrinsics.g(string, "getString(...)");
        defaultView.setDescText(string);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN);
        defaultView.setBtnVisibility(0);
        String string2 = context.getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setBtnText(string2);
        defaultView.setBtnClickListener(new r0(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final boolean h1() {
        f h02;
        g gVar = this.f70894l;
        if (gVar == null || (h02 = gVar.h0()) == null || !h02.r()) {
            return false;
        }
        return true;
    }

    private final void hideLoading() {
        LinearLayout linearLayout;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (linearLayout = zVar.f76712b) == null)) {
            jg.c.g(linearLayout);
        }
        ny.c cVar = this.L;
        if (cVar != null) {
            cVar.w(false);
        }
    }

    private final void initView() {
        String str;
        Integer num;
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (recyclerView2 = zVar.f76714d) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        int i11 = this.f70901s;
        ArrayList arrayList = new ArrayList();
        String str2 = this.f70898p;
        Subject subject = this.f70906x;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Subject subject2 = this.f70906x;
        if (subject2 != null) {
            num = subject2.getSubjectType();
        } else {
            num = null;
        }
        g gVar = new g(i11, arrayList, str2, str, num, Boolean.valueOf(this.f70900r), new m0(this));
        if (this.f70906x == null) {
            gVar.h0().z(false);
            gVar.h0().y(false);
        } else {
            gVar.h0().C(new DownloadResLoadMoreView());
            gVar.h0().z(true);
            gVar.h0().y(true);
            gVar.h0().E(2);
            gVar.h0().D(new n0(this, gVar));
        }
        gVar.R0(new b());
        this.f70894l = gVar;
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (recyclerView = zVar2.f76714d) == null)) {
            recyclerView.setAdapter(this.f70894l);
        }
        g gVar2 = this.f70894l;
        if (gVar2 != null) {
            gVar2.N1(new o0(this));
        }
        z zVar3 = (z) getMViewBinding();
        if (zVar3 != null && (linearLayout = zVar3.f76712b) != null) {
            jg.c.k(linearLayout);
        }
    }

    private final void k1() {
        CopyOnWriteArrayList<DownloadBean> F1;
        ny.c cVar;
        boolean z10;
        g gVar = this.f70894l;
        if (gVar != null && (F1 = gVar.F1()) != null && (cVar = this.L) != null) {
            int i11 = this.f70896n;
            int size = F1.size() + this.J;
            g gVar2 = this.f70894l;
            Intrinsics.e(gVar2);
            if (size == gVar2.getData().size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            cVar.k(i11, F1, z10);
        }
    }

    private final void loadData() {
        String str;
        String str2;
        LinearLayout linearLayout;
        if (m.f34545a.e()) {
            z zVar = (z) getMViewBinding();
            if (!(zVar == null || (linearLayout = zVar.f76713c) == null)) {
                linearLayout.setVisibility(8);
            }
            int i11 = this.C;
            int i12 = this.B;
            if (i11 < i12) {
                this.C = i12 + 1;
            }
            DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = this.f70905w;
            if (downloadResourcesDetectorViewModel != null) {
                Subject subject = this.f70906x;
                if (subject != null) {
                    str = subject.getSubjectId();
                } else {
                    str = null;
                }
                Subject subject2 = this.f70906x;
                if (subject2 != null) {
                    str2 = subject2.getTitle();
                } else {
                    str2 = null;
                }
                DownloadResourcesDetectorViewModel.k(downloadResourcesDetectorViewModel, str, str2, 1, (String) null, 0, this.B, this.C, 0, 0, 0, this.f70895m, 920, (Object) null);
                return;
            }
            return;
        }
        showNotNetError();
    }

    private final void m1(boolean z10) {
        CopyOnWriteArrayList<DownloadBean> F1;
        List<Object> data;
        ny.c cVar = this.L;
        if (cVar != null) {
            cVar.U(true);
        }
        ArrayList arrayList = new ArrayList();
        g gVar = this.f70894l;
        if (!(gVar == null || (data = gVar.getData()) == null)) {
            arrayList.addAll(data);
        }
        g gVar2 = this.f70894l;
        if (!(gVar2 == null || (F1 = gVar2.F1()) == null)) {
            F1.clear();
        }
        int size = arrayList.size();
        t1 unused = k.d(this.K, (CoroutineContext) null, (CoroutineStart) null, new DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1(arrayList, this, z10, size, (Continuation<? super DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1>) null), 3, (Object) null);
    }

    private final void n1(boolean z10) {
        CopyOnWriteArrayList<DownloadBean> F1;
        Integer num;
        boolean z11;
        List<Object> data;
        CopyOnWriteArrayList<DownloadBean> F12;
        List<Object> data2;
        long j11;
        CopyOnWriteArrayList<DownloadBean> F13;
        CopyOnWriteArrayList<DownloadBean> F14;
        g gVar = this.f70894l;
        if (!(gVar == null || (F14 = gVar.F1()) == null)) {
            F14.clear();
        }
        g gVar2 = this.f70894l;
        long j12 = 0;
        if (!(gVar2 == null || (data2 = gVar2.getData()) == null)) {
            Iterator it = data2.iterator();
            long j13 = 0;
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                downloadBean.setCheck(z10);
                if (this.H && !downloadBean.isUnable()) {
                    Long size = downloadBean.getSize();
                    if (size != null) {
                        j11 = size.longValue();
                    } else {
                        j11 = 0;
                    }
                    j13 += j11;
                    g gVar3 = this.f70894l;
                    if (!(gVar3 == null || (F13 = gVar3.F1()) == null)) {
                        F13.add(downloadBean);
                    }
                }
            }
            j12 = j13;
        }
        g gVar4 = this.f70894l;
        if (gVar4 != null) {
            gVar4.notifyDataSetChanged();
        }
        this.I = j12;
        ny.c cVar = this.L;
        if (cVar != null) {
            cVar.x(this.f70896n, Long.valueOf(j12));
        }
        g gVar5 = this.f70894l;
        if (gVar5 != null && (F1 = gVar5.F1()) != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            g gVar6 = this.f70894l;
            Integer num2 = null;
            if (gVar6 == null || (F12 = gVar6.F1()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(F12.size());
            }
            int i11 = this.J;
            g gVar7 = this.f70894l;
            if (!(gVar7 == null || (data = gVar7.getData()) == null)) {
                num2 = Integer.valueOf(data.size());
            }
            a.C0299a.v(aVar, tag, "selectAllWithSizeLessThan30,checkedSize = " + num + ",unableSize = " + i11 + ", dataSize = " + num2, false, 4, (Object) null);
            o1();
            ny.c cVar2 = this.L;
            if (cVar2 != null) {
                int i12 = this.f70896n;
                int size2 = F1.size() + this.J;
                g gVar8 = this.f70894l;
                Intrinsics.e(gVar8);
                if (size2 == gVar8.getData().size()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                cVar2.k(i12, F1, z11);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void o1() {
        b0 A2;
        CopyOnWriteArrayList<DownloadBean> F1;
        ArrayList arrayList = new ArrayList();
        g gVar = this.f70894l;
        if (!(gVar == null || (F1 = gVar.F1()) == null)) {
            for (DownloadBean downloadBean : F1) {
                if (!downloadBean.isUnable()) {
                    arrayList.add(downloadBean.getEpName());
                }
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        int size = arrayList.size();
        a.C0299a.f(aVar, tag, "setCheckItem, size:" + size, false, 4, (Object) null);
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 != null && (A2 = s02.A()) != null) {
            A2.q(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public static final void r1(DownloadMultiListFragment downloadMultiListFragment, View view) {
        if (m.f34545a.e()) {
            downloadMultiListFragment.startLoading();
            downloadMultiListFragment.loadData();
        }
    }

    private final void s1(DownloadBean downloadBean) {
        CopyOnWriteArrayList<DownloadBean> F1;
        boolean z10;
        g gVar = this.f70894l;
        if (gVar != null && (F1 = gVar.F1()) != null) {
            F1.add(downloadBean);
            o1();
            ny.c cVar = this.L;
            if (cVar != null) {
                int i11 = this.f70896n;
                int size = F1.size() + this.J;
                g gVar2 = this.f70894l;
                Intrinsics.e(gVar2);
                if (size == gVar2.getData().size()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                cVar.k(i11, F1, z10);
            }
        }
    }

    private final void showEmpty() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        View emptyView = getEmptyView(requireContext);
        g gVar = this.f70894l;
        if (gVar != null) {
            gVar.Y0(emptyView);
        }
    }

    private final void showNotNetError() {
        AppCompatTextView appCompatTextView;
        LinearLayout linearLayout;
        hideLoading();
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (linearLayout = zVar.f76713c) == null)) {
            linearLayout.setVisibility(0);
        }
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (appCompatTextView = zVar2.f76717g) != null) {
            appCompatTextView.setOnClickListener(new p0(this));
        }
    }

    private final void startLoading() {
        ny.c cVar = this.L;
        if (cVar != null) {
            cVar.w(true);
        }
    }

    private final void t1(List list, boolean z10) {
        Integer num;
        f h02;
        Integer num2;
        List list2;
        boolean z11;
        CopyOnWriteArrayList<DownloadBean> F1;
        g gVar;
        f h03;
        f h04;
        g gVar2;
        f h05;
        HashMap g11;
        List<Object> data;
        DownloadResourcesDetectorViewModel s02;
        b0 A2;
        List<String> list3;
        b0 A3;
        b0 A4;
        List list4;
        int i11;
        DownloadBean downloadBean;
        Integer v11;
        long j11;
        boolean z12 = z10;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        int i12 = this.f70896n;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, tag, "updateList , TabPosition:" + i12 + ", size:" + num + ", hasMore:" + z12, false, 4, (Object) null);
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            g gVar3 = this.f70894l;
            if (gVar3 != null && (h02 = gVar3.h0()) != null) {
                f.u(h02, false, 1, (Object) null);
                return;
            }
            return;
        }
        ArrayList<DownloadBean> arrayList = new ArrayList<>();
        Iterator it = list.iterator();
        boolean z13 = false;
        while (it.hasNext()) {
            DownloadBean downloadBean2 = (DownloadBean) it.next();
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            String resourceId = downloadBean2.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean2.getUrl();
            }
            DownloadBean q11 = a11.q(resourceId);
            if (this.H) {
                if (q11 != null) {
                    q11.setCheck(true);
                }
                downloadBean2.setCheck(true);
                long j12 = this.I;
                Long size = downloadBean2.getSize();
                if (size != null) {
                    j11 = size.longValue();
                } else {
                    j11 = 0;
                }
                this.I = j12 + j11;
            }
            String str = this.A;
            if (str == null || (v11 = StringsKt.v(str)) == null) {
                i11 = -2;
            } else {
                i11 = v11.intValue();
            }
            if (q11 == null) {
                downloadBean = downloadBean2;
            } else {
                downloadBean = q11;
            }
            if (downloadBean.isSeries() ? Intrinsics.c(downloadBean.getResourceId(), this.A) || (downloadBean.getEp() == i11 && i11 > 0 && downloadBean.getSe() == this.f70902t) : !z13 && downloadBean.getResolution() == com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 360)) {
                s1(downloadBean2);
                downloadBean.setCheck(true);
                z13 = true;
            }
            downloadBean.setUploadBy(downloadBean2.getUploadBy());
            int i13 = this.f70895m;
            if (i13 > 0) {
                downloadBean.setResolution(i13);
            }
            arrayList.add(downloadBean);
            if (q11 != null && q11.isUnable()) {
                this.J++;
                a.C0299a aVar2 = lg.a.f27369a;
                String tag2 = getTAG();
                Intrinsics.g(tag2, "<get-TAG>(...)");
                a.C0299a.v(aVar2, tag2, "tabPosition = " + this.f70896n + ", unableSize plus = " + this.J, false, 4, (Object) null);
            }
        }
        DownloadBean downloadBean3 = (DownloadBean) CollectionsKt.k0(arrayList);
        if (downloadBean3 != null && !downloadBean3.isSeries() && !z13) {
            s1(downloadBean3);
            downloadBean3.setCheck(true);
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String tag3 = getTAG();
        Intrinsics.g(tag3, "<get-TAG>(...)");
        DownloadResourcesDetectorViewModel s03 = s0();
        if (s03 == null || (A4 = s03.A()) == null || (list4 = (List) A4.f()) == null) {
            num2 = null;
        } else {
            num2 = Integer.valueOf(list4.size());
        }
        a.C0299a.f(aVar3, tag3, "--updateList, size:" + num2 + "， newList size:" + arrayList.size(), false, 4, (Object) null);
        DownloadResourcesDetectorViewModel s04 = s0();
        if (s04 == null || (A3 = s04.A()) == null) {
            list2 = null;
        } else {
            list2 = (List) A3.f();
        }
        Collection collection2 = list2;
        if (collection2 == null || collection2.isEmpty()) {
            z11 = false;
        } else {
            z11 = false;
            for (DownloadBean downloadBean4 : arrayList) {
                if (!(!downloadBean4.isSeries() || (s02 = s0()) == null || (A2 = s02.A()) == null || (list3 = (List) A2.f()) == null)) {
                    for (String c11 : list3) {
                        if (Intrinsics.c(downloadBean4.getEpName(), c11)) {
                            downloadBean4.setCheck(true);
                            g gVar4 = this.f70894l;
                            if (gVar4 != null) {
                                gVar4.C1(downloadBean4, true);
                            }
                            z11 = true;
                        }
                    }
                }
            }
        }
        g gVar5 = this.f70894l;
        if (gVar5 != null) {
            gVar5.q(arrayList);
        }
        g gVar6 = this.f70894l;
        if (!(gVar6 == null || (data = gVar6.getData()) == null)) {
            int i14 = 0;
            for (Object next : data) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.u();
                }
                DownloadBean downloadBean5 = (DownloadBean) next;
                downloadBean5.setIndex(i14);
                downloadBean5.setResourcePosition(i15);
                i14 = i15;
            }
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            g11.put("size", String.valueOf(arrayList.size()));
        }
        g gVar7 = this.f70894l;
        if (!(gVar7 == null || (h04 = gVar7.h0()) == null || !h04.r() || (gVar2 = this.f70894l) == null || (h05 = gVar2.h0()) == null)) {
            h05.s();
        }
        if (!(z12 || (gVar = this.f70894l) == null || (h03 = gVar.h0()) == null)) {
            f.u(h03, false, 1, (Object) null);
        }
        if (this.H) {
            g gVar8 = this.f70894l;
            if (!(gVar8 == null || (F1 = gVar8.F1()) == null)) {
                F1.addAll(arrayList);
            }
            ny.c cVar = this.L;
            if (cVar != null) {
                cVar.x(this.f70896n, Long.valueOf(this.I));
            }
        }
        if (z11) {
            k1();
        }
    }

    public final Integer Y0() {
        List<Object> data;
        g gVar = this.f70894l;
        if (!(gVar == null || (data = gVar.getData()) == null)) {
            Iterator it = data.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (!it.hasNext()) {
                    DownloadBean downloadBean = (DownloadBean) next;
                } else {
                    int resolution = ((DownloadBean) next).getResolution();
                    do {
                        Object next2 = it.next();
                        int resolution2 = ((DownloadBean) next2).getResolution();
                        if (resolution < resolution2) {
                            next = next2;
                            resolution = resolution2;
                        }
                    } while (it.hasNext());
                }
                DownloadBean downloadBean2 = (DownloadBean) next;
                if (downloadBean2 != null) {
                    return Integer.valueOf(downloadBean2.getResolution());
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        return null;
    }

    /* renamed from: Z0 */
    public z getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        z c11 = z.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final boolean b1() {
        boolean z10;
        List<Object> data;
        Integer requireMemberType;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        g gVar = this.f70894l;
        if (!(gVar == null || (data = gVar.getData()) == null)) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (z10 && (requireMemberType = downloadBean.getRequireMemberType()) != null && requireMemberType.intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final boolean i1() {
        return this.H;
    }

    public void initViewData() {
        initView();
    }

    public void initViewModel() {
        if (this.f70897o) {
            startLoading();
        }
        Fragment parentFragment = getParentFragment();
        Class<DownloadResourcesDetectorViewModel> cls = DownloadResourcesDetectorViewModel.class;
        if (parentFragment != null) {
            DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = (DownloadResourcesDetectorViewModel) new v0((androidx.lifecycle.y0) parentFragment).a(cls);
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) downloadResourcesDetectorViewModel.y().f();
            if (resourcesSeasonList != null) {
                U0(resourcesSeasonList.getSeasons());
            }
            E0(downloadResourcesDetectorViewModel);
        } else {
            U0(this.M);
        }
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel2 = (DownloadResourcesDetectorViewModel) new v0((androidx.lifecycle.y0) this).a(cls);
        downloadResourcesDetectorViewModel2.s().j(this, new c(new l0(this)));
        this.f70905w = downloadResourcesDetectorViewModel2;
        loadData();
        ny.c cVar = this.L;
        if (cVar != null) {
            cVar.k(this.f70896n, new ArrayList(), false);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public final boolean j1() {
        int i11;
        List<Object> data;
        int i12 = this.J;
        g gVar = this.f70894l;
        if (gVar == null || (data = gVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        if (i12 >= i11 || h1()) {
            return false;
        }
        return true;
    }

    public final void l1(boolean z10) {
        int i11;
        List<Object> data;
        List<Object> data2;
        int i12 = this.J;
        g gVar = this.f70894l;
        int i13 = 0;
        if (gVar == null || (data2 = gVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        if (i12 < i11) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.f(aVar, tag, "selectAll click, selectAll = " + z10 + " ", false, 4, (Object) null);
            this.H = z10;
            g gVar2 = this.f70894l;
            if (!(gVar2 == null || (data = gVar2.getData()) == null)) {
                i13 = data.size();
            }
            if (i13 > 30) {
                m1(z10);
            } else {
                n1(z10);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        int i11;
        int i12;
        boolean z10;
        String str;
        String str2;
        Serializable serializable;
        String str3;
        boolean z11;
        int i13;
        int i14;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i15 = 0;
        if (arguments != null) {
            i11 = arguments.getInt("extra_resolution");
        } else {
            i11 = 0;
        }
        this.f70895m = i11;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i12 = arguments2.getInt("extra_resolution_position");
        } else {
            i12 = 0;
        }
        this.f70896n = i12;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("extra_resolution_is_show_loading");
        } else {
            z10 = true;
        }
        this.f70897o = z10;
        Bundle arguments4 = getArguments();
        String str4 = "";
        if (arguments4 == null || (str = arguments4.getString("extra_page_from")) == null) {
            str = str4;
        }
        this.f70898p = str;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str2 = arguments5.getString("extra_last_page_from")) == null) {
            str2 = str4;
        }
        this.f70899q = str2;
        Bundle arguments6 = getArguments();
        String str5 = null;
        if (arguments6 != null) {
            serializable = arguments6.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f70906x = (Subject) serializable;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (str3 = arguments7.getString("extra_ops")) == null) {
            str3 = str4;
        }
        this.f70908z = str3;
        Bundle arguments8 = getArguments();
        if (!(arguments8 == null || (string = arguments8.getString("extra_target_resource_id")) == null)) {
            str4 = string;
        }
        this.A = str4;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            z11 = arguments9.getBoolean("extra_show_premium_if_need");
        } else {
            z11 = false;
        }
        this.f70900r = z11;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            i13 = arguments10.getInt("extra_season");
        } else {
            i13 = 0;
        }
        this.f70901s = i13;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            i14 = arguments11.getInt("extra_series_position");
        } else {
            i14 = 0;
        }
        this.f70902t = i14;
        Bundle arguments12 = getArguments();
        if (arguments12 != null) {
            i15 = arguments12.getInt("extra_ep_index");
        }
        this.f70903u = i15;
        this.E = (i15 + 1) * 50;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f70898p);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.f70899q);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject = this.f70906x;
            if (subject != null) {
                str5 = subject.getSubjectId();
            }
            g13.put("subject_id", str5);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.f70908z);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (logViewConfig5 != null && (g11 = logViewConfig5.g()) != null) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.L = null;
        o0.d(this.K, (CancellationException) null, 1, (Object) null);
    }

    public void onHiddenChanged(boolean z10) {
        Integer num;
        List list;
        CopyOnWriteArrayList<DownloadBean> F1;
        Integer num2;
        List<Object> data;
        CopyOnWriteArrayList<DownloadBean> F12;
        g gVar;
        List<Object> data2;
        List list2;
        boolean z11;
        b0 A2;
        b0 A3;
        b0 A4;
        List list3;
        super.onHiddenChanged(z10);
        if (!z10) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            DownloadResourcesDetectorViewModel s02 = s0();
            Integer num3 = null;
            if (s02 == null || (A4 = s02.A()) == null || (list3 = (List) A4.f()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(list3.size());
            }
            a.C0299a.f(aVar, tag, "--onHiddenChanged, size:" + num, false, 4, (Object) null);
            DownloadResourcesDetectorViewModel s03 = s0();
            if (s03 == null || (A3 = s03.A()) == null) {
                list = null;
            } else {
                list = (List) A3.f();
            }
            Collection collection = list;
            boolean z12 = true;
            if (!(collection == null || collection.isEmpty() || (gVar = this.f70894l) == null || (data2 = gVar.getData()) == null)) {
                Iterator it = data2.iterator();
                while (it.hasNext()) {
                    DownloadBean downloadBean = (DownloadBean) it.next();
                    DownloadResourcesDetectorViewModel s04 = s0();
                    if (s04 == null || (A2 = s04.A()) == null) {
                        list2 = null;
                    } else {
                        list2 = (List) A2.f();
                    }
                    Intrinsics.e(list2);
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z11 = false;
                            break;
                        }
                        if (Intrinsics.c(downloadBean.getEpName(), (String) it2.next())) {
                            z11 = true;
                            break;
                        }
                    }
                    downloadBean.setCheck(z11);
                    g gVar2 = this.f70894l;
                    if (gVar2 != null) {
                        gVar2.C1(downloadBean, z11);
                    }
                }
            }
            g gVar3 = this.f70894l;
            if (gVar3 != null) {
                gVar3.notifyDataSetChanged();
            }
            k1();
            g gVar4 = this.f70894l;
            if (gVar4 != null && (F1 = gVar4.F1()) != null) {
                a.C0299a aVar2 = lg.a.f27369a;
                String tag2 = getTAG();
                Intrinsics.g(tag2, "<get-TAG>(...)");
                int i11 = this.f70896n;
                g gVar5 = this.f70894l;
                if (gVar5 == null || (F12 = gVar5.F1()) == null) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf(F12.size());
                }
                int i12 = this.J;
                g gVar6 = this.f70894l;
                if (!(gVar6 == null || (data = gVar6.getData()) == null)) {
                    num3 = Integer.valueOf(data.size());
                }
                a.C0299a.v(aVar2, tag2, "onHiddenChanged, resolutionTabPosition = " + i11 + ",checkedSize = " + num2 + ",unableSize = " + i12 + ", dataSize = " + num3, false, 4, (Object) null);
                ny.c cVar = this.L;
                if (cVar != null) {
                    int i13 = this.f70896n;
                    int size = F1.size() + this.J;
                    g gVar7 = this.f70894l;
                    Intrinsics.e(gVar7);
                    if (size != gVar7.getData().size()) {
                        z12 = false;
                    }
                    cVar.k(i13, F1, z12);
                }
            }
        }
    }

    public final void p1(List list) {
        this.M = list;
    }

    public final void q1(ny.c cVar) {
        Intrinsics.h(cVar, "control");
        this.L = cVar;
    }

    public void retryLoadData() {
        List<Object> data;
        g gVar = this.f70894l;
        if (gVar != null && (data = gVar.getData()) != null && data.size() == 0) {
            startLoading();
            loadData();
        }
    }

    public void initListener() {
    }
}
