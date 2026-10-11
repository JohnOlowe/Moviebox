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
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.adapter.g;
import com.transsnet.downloader.bean.DownloadListBean;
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
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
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
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 §\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002¨\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J'\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0004J\u0019\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010%J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010%J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0004J\u0017\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010\u000fJ\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\u0004J<\u0010E\u001a\u00020\n2-\u0010D\u001a)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140@\u0012\u0013\u0012\u00110\u0007¢\u0006\f\bA\u0012\b\bB\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020\n0?¢\u0006\u0004\bE\u0010FJ#\u0010H\u001a\u00020\n2\u0014\u0010D\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u00020\n0G¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020\n2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0G¢\u0006\u0004\bJ\u0010IJ!\u0010K\u001a\u00020\n2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0G¢\u0006\u0004\bK\u0010IJ\r\u0010L\u001a\u00020\u0007¢\u0006\u0004\bL\u0010%J\u0015\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0007¢\u0006\u0004\bN\u0010\u000fJ\r\u0010O\u001a\u00020\u0007¢\u0006\u0004\bO\u0010%R\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010^\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010ZR\u0016\u0010d\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010UR\u0016\u0010f\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010UR\"\u0010j\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bg\u0010Z\u001a\u0004\bh\u0010%\"\u0004\bi\u0010\u000fR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010t\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010]R\u0018\u0010v\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010]R\u0018\u0010x\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010]R\u0018\u0010z\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010]R\u0016\u0010|\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010UR\u0016\u0010~\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010UR\u0017\u0010\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010UR\u0018\u0010\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010UR\u0018\u0010\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010UR\u0018\u0010\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010UR\u0018\u0010\u0001\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010]R\u0017\u0010\u0001\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010]R\u0018\u0010\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010UR%\u0010C\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010Z\u001a\u0005\b\u0001\u0010%\"\u0005\b\u0001\u0010\u000fR\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010]R\u0018\u0010\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010UR\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R3\u0010\u0001\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140@\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R)\u0010\u0001\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u00020\n\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010¡\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0001R'\u0010£\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0001R\u0016\u0010¦\u0001\u001a\u0004\u0018\u00010'8F¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001¨\u0006©\u0001"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorGroupFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/z;", "<init>", "()V", "Lcom/transsnet/downloader/bean/DownloadListBean;", "bean", "", "c1", "(Lcom/transsnet/downloader/bean/DownloadListBean;)Z", "", "initView", "m1", "isSelected", "o1", "(Z)V", "p1", "loadData", "showNotNetError", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "hasMore", "y1", "(Ljava/util/List;Z)V", "targetItem", "x1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "startLoading", "hideLoading", "j1", "()Z", "q1", "", "Z0", "()I", "Y0", "initViewData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "b1", "(Landroid/view/LayoutInflater;)Lpy/z;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "hidden", "onHiddenChanged", "onDestroy", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "isSelectAll", "listener", "r1", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "s1", "(Lkotlin/jvm/functions/Function1;)V", "v1", "u1", "d1", "selectAll", "n1", "l1", "Lcom/transsnet/downloader/adapter/g;", "l", "Lcom/transsnet/downloader/adapter/g;", "mAdapter", "m", "I", "resolution", "n", "resolutionTabPosition", "o", "Z", "isShowLoading", "p", "Ljava/lang/String;", "pageFrom", "q", "lastPageFrom", "r", "showPremiumIfNeed", "s", "curSeason", "t", "epIndex", "u", "getHasMoreSeasons", "setHasMoreSeasons", "hasMoreSeasons", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "v", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "currentViewModel", "Lcom/transsion/moviedetailapi/bean/Subject;", "w", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "x", "curSubjectId", "y", "groupId", "z", "ops", "A", "targetResourceId", "B", "startPosition", "C", "endPosition", "D", "totalPosition", "E", "curTotalPosition", "F", "startEpisode", "G", "endEpisode", "H", "loadType", "nextPage", "J", "perPage", "K", "k1", "t1", "", "L", "localTotalSize", "M", "formatSize", "N", "unableSize", "Lkotlinx/coroutines/n0;", "O", "Lkotlinx/coroutines/n0;", "downloadCoroutineScope", "P", "Lkotlin/jvm/functions/Function2;", "checkListListener", "Q", "Lkotlin/jvm/functions/Function1;", "formatSizeListener", "R", "loadingListener", "S", "selessctAllLoadinVisibilityListener", "a1", "()Ljava/lang/Integer;", "maxResolution", "T", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class DownloadReDetectorGroupFragment extends DownloadReDetectorBaseFragment<z> {
    public static final a T = new a((DefaultConstructorMarker) null);
    private String A;
    private int B = 1;
    private int C = 1;
    private int D = 1;
    private int E = 1;
    private int F = 1;
    private int G = 1;
    private String H = "PAGE";
    private String I = "1";
    private int J = 20;
    private boolean K;
    /* access modifiers changed from: private */
    public long L;
    /* access modifiers changed from: private */
    public String M = "";
    /* access modifiers changed from: private */
    public int N;
    private final n0 O = o0.a(y0.b());
    /* access modifiers changed from: private */
    public Function2 P;
    /* access modifiers changed from: private */
    public Function1 Q;
    private Function1 R;
    /* access modifiers changed from: private */
    public Function1 S;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public g f70967l;

    /* renamed from: m  reason: collision with root package name */
    private int f70968m;

    /* renamed from: n  reason: collision with root package name */
    private int f70969n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f70970o = true;

    /* renamed from: p  reason: collision with root package name */
    private String f70971p = "";

    /* renamed from: q  reason: collision with root package name */
    private String f70972q = "";

    /* renamed from: r  reason: collision with root package name */
    private boolean f70973r;

    /* renamed from: s  reason: collision with root package name */
    private int f70974s;

    /* renamed from: t  reason: collision with root package name */
    private int f70975t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f70976u;

    /* renamed from: v  reason: collision with root package name */
    private DownloadResourcesDetectorViewModel f70977v;

    /* renamed from: w  reason: collision with root package name */
    private Subject f70978w;

    /* renamed from: x  reason: collision with root package name */
    private String f70979x;

    /* renamed from: y  reason: collision with root package name */
    private String f70980y;

    /* renamed from: z  reason: collision with root package name */
    private String f70981z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorGroupFragment a(String str, String str2, Subject subject, String str3, String str4, String str5, String str6, Integer num, int i11, boolean z10, boolean z11, int i12, int i13) {
            DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = new DownloadReDetectorGroupFragment();
            downloadReDetectorGroupFragment.setArguments(d.b(TuplesKt.a("extra_page_from", str), TuplesKt.a("extra_last_page_from", str2), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_subject_id", str3), TuplesKt.a("extra_group_id", str4), TuplesKt.a("extra_ops", str5), TuplesKt.a("extra_target_resource_id", str6), TuplesKt.a("extra_resolution", num), TuplesKt.a("extra_show_premium_if_need", Boolean.valueOf(z10)), TuplesKt.a("extra_resolution_position", Integer.valueOf(i11)), TuplesKt.a("extra_resolution_is_show_loading", Boolean.valueOf(z11)), TuplesKt.a("extra_season", Integer.valueOf(i12)), TuplesKt.a("extra_ep_index", Integer.valueOf(i13))));
            return downloadReDetectorGroupFragment;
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
        private final /* synthetic */ Function1 f70982a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70982a = function1;
        }

        public final Function a() {
            return this.f70982a;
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
            this.f70982a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DefaultView defaultView, View view) {
        downloadReDetectorGroupFragment.startLoading();
        downloadReDetectorGroupFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final int Y0() {
        return RangesKt.i(this.F + 19, RangesKt.i(this.E, this.D));
    }

    private final int Z0() {
        return RangesKt.i(this.B + 19, RangesKt.i(this.E, this.D));
    }

    private final boolean c1(DownloadListBean downloadListBean) {
        String str;
        Boolean hasMore;
        boolean z10;
        Boolean hasMore2;
        String str2 = this.H;
        if (Intrinsics.c(str2, "POSITION")) {
            this.B = this.C + 1;
            int Z0 = Z0();
            this.C = Z0;
            if (this.B >= Z0) {
                return false;
            }
        } else if (Intrinsics.c(str2, "EPISODE")) {
            this.F = this.G + 1;
            this.G = Y0();
            Pager pager = downloadListBean.getPager();
            if (pager == null || (hasMore2 = pager.getHasMore()) == null) {
                z10 = false;
            } else {
                z10 = hasMore2.booleanValue();
            }
            if (!z10 || this.F >= this.G) {
                return false;
            }
        } else {
            Pager pager2 = downloadListBean.getPager();
            if (pager2 == null || (str = pager2.getNextPage()) == null) {
                str = "1";
            }
            this.I = str;
            Pager pager3 = downloadListBean.getPager();
            if (pager3 == null || (hasMore = pager3.getHasMore()) == null) {
                return false;
            }
            return hasMore.booleanValue();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, long j11, boolean z10) {
        downloadReDetectorGroupFragment.q1();
        downloadReDetectorGroupFragment.m1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final boolean f1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.f70976u;
    }

    /* access modifiers changed from: private */
    public static final void g1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, g gVar) {
        if (m.f34545a.e()) {
            downloadReDetectorGroupFragment.loadData();
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        gVar.getRecyclerView().postDelayed(new z1(gVar), 500);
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
        defaultView.setBtnClickListener(new a2(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    /* access modifiers changed from: private */
    public static final void h1(g gVar) {
        gVar.h0().v();
    }

    private final void hideLoading() {
        Function1 function1 = this.R;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DownloadListBean downloadListBean) {
        Integer num;
        String str;
        f h02;
        f h03;
        g gVar;
        f h04;
        List<Object> data;
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment2 = downloadReDetectorGroupFragment;
        downloadReDetectorGroupFragment.hideLoading();
        String str2 = null;
        if (downloadListBean == null) {
            g gVar2 = downloadReDetectorGroupFragment2.f70967l;
            if (gVar2 == null || (data = gVar2.getData()) == null || data.size() != 0) {
                g gVar3 = downloadReDetectorGroupFragment2.f70967l;
                if (!(gVar3 == null || (h03 = gVar3.h0()) == null || !h03.r() || (gVar = downloadReDetectorGroupFragment2.f70967l) == null || (h04 = gVar.h0()) == null)) {
                    h04.v();
                }
                g gVar4 = downloadReDetectorGroupFragment2.f70967l;
                if (!(gVar4 == null || (h02 = gVar4.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
            } else if (m.f34545a.e()) {
                downloadReDetectorGroupFragment.showEmpty();
            }
            return Unit.f74408a;
        }
        boolean c12 = downloadReDetectorGroupFragment.c1(downloadListBean);
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadReDetectorGroupFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        List<DownloadItem> items = downloadListBean.getItems();
        if (items != null) {
            num = Integer.valueOf(items.size());
        } else {
            num = null;
        }
        a.C0299a.r(aVar, tag, new String[]{"get data from  net, size: " + num + ",loadType:" + downloadReDetectorGroupFragment2.H + ",hasMore:" + c12 + ",start:" + downloadReDetectorGroupFragment2.B + ",end:" + downloadReDetectorGroupFragment2.C + ", startEp:" + downloadReDetectorGroupFragment2.F + ",endEp:" + downloadReDetectorGroupFragment2.G}, false, 4, (Object) null);
        String subjectId = downloadListBean.getSubjectId();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("initViewModel#resDataLiveData: subjectId:");
        sb2.append(subjectId);
        DownloadUtil downloadUtil = DownloadUtil.f2283a;
        Subject subject = downloadReDetectorGroupFragment2.f70978w;
        String str3 = downloadReDetectorGroupFragment2.f70980y;
        String str4 = downloadReDetectorGroupFragment2.f70971p;
        String str5 = downloadReDetectorGroupFragment2.f70972q;
        String str6 = downloadReDetectorGroupFragment2.f70981z;
        String subjectTitle = downloadListBean.getSubjectTitle();
        if (subjectTitle == null) {
            Subject subject2 = downloadReDetectorGroupFragment2.f70978w;
            if (subject2 != null) {
                str2 = subject2.getTitle();
            }
            if (str2 == null) {
                str2 = "";
            }
            str = str2;
        } else {
            str = subjectTitle;
        }
        downloadReDetectorGroupFragment2.y1(DownloadUtil.y(downloadUtil, downloadListBean, subject, str3, str4, str5, str6, str, (List) null, 128, (Object) null), c12);
        return Unit.f74408a;
    }

    private final void initView() {
        Integer num;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (recyclerView2 = zVar.f76714d) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        int i11 = this.f70974s;
        ArrayList arrayList = new ArrayList();
        String str = this.f70971p;
        String str2 = this.f70979x;
        Subject subject = this.f70978w;
        if (subject != null) {
            num = subject.getSubjectType();
        } else {
            num = null;
        }
        g gVar = new g(i11, arrayList, str, str2, num, Boolean.valueOf(this.f70973r), new u1(this));
        if (this.f70978w == null) {
            gVar.h0().z(false);
            gVar.h0().y(false);
        } else {
            gVar.h0().C(new DownloadResLoadMoreView());
            gVar.h0().z(true);
            gVar.h0().y(true);
            gVar.h0().E(2);
            gVar.h0().D(new v1(this, gVar));
        }
        gVar.R0(new b());
        this.f70967l = gVar;
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (recyclerView = zVar2.f76714d) == null)) {
            recyclerView.setAdapter(this.f70967l);
        }
        g gVar2 = this.f70967l;
        if (gVar2 != null) {
            gVar2.N1(new w1(this));
        }
    }

    private final boolean j1() {
        f h02;
        g gVar = this.f70967l;
        if (gVar == null || (h02 = gVar.h0()) == null || !h02.r()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r1.intValue() != r3) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004d, code lost:
        if (r1.intValue() != r3) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        r1 = r0.C;
        r3 = r0.B;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        if (r1 >= r3) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0055, code lost:
        r0.C = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005d, code lost:
        if (r0.D <= 50) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005f, code lost:
        r4 = r0.f70977v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
        if (r4 == null) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0063, code lost:
        r5 = r0.f70979x;
        r1 = r0.f70978w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0067, code lost:
        if (r1 == null) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0069, code lost:
        r2 = r1.getTitle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006d, code lost:
        com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r4, r5, r2, 2, (java.lang.String) null, 0, 0, 0, r0.f70974s, r0.F, r0.G, r0.f70968m, 120, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0082, code lost:
        r1 = "EPISODE";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0085, code lost:
        r1 = r0.f70977v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0087, code lost:
        if (r1 == null) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0089, code lost:
        r3 = r0.f70979x;
        r4 = r0.f70978w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008d, code lost:
        if (r4 == null) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008f, code lost:
        r2 = r4.getTitle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0093, code lost:
        com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r1, r3, r2, 1, (java.lang.String) null, 0, r0.B, r0.C, 0, 0, 0, r0.f70968m, 920, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a7, code lost:
        r1 = "POSITION";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a9, code lost:
        r0.H = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void loadData() {
        /*
            r18 = this;
            r0 = r18
            nh.m r1 = nh.m.f34545a
            boolean r1 = r1.e()
            if (r1 == 0) goto L_0x00d3
            g4.a r1 = r18.getMViewBinding()
            py.z r1 = (py.z) r1
            if (r1 == 0) goto L_0x001b
            android.widget.LinearLayout r1 = r1.f76713c
            if (r1 == 0) goto L_0x001b
            r2 = 8
            r1.setVisibility(r2)
        L_0x001b:
            int r1 = r0.f70974s
            r2 = 0
            if (r1 == 0) goto L_0x00ac
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f70978w
            if (r1 == 0) goto L_0x0038
            java.lang.Integer r1 = r1.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.TV
            int r3 = r3.getValue()
            if (r1 != 0) goto L_0x0031
            goto L_0x0038
        L_0x0031:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x0038
            goto L_0x004f
        L_0x0038:
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f70978w
            if (r1 == 0) goto L_0x00ac
            java.lang.Integer r1 = r1.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.EDUCATION
            int r3 = r3.getValue()
            if (r1 != 0) goto L_0x0049
            goto L_0x00ac
        L_0x0049:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x00ac
        L_0x004f:
            int r1 = r0.C
            int r3 = r0.B
            if (r1 >= r3) goto L_0x0059
            int r3 = r3 + 1
            r0.C = r3
        L_0x0059:
            int r1 = r0.D
            r3 = 50
            if (r1 <= r3) goto L_0x0085
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r4 = r0.f70977v
            if (r4 == 0) goto L_0x0082
            java.lang.String r5 = r0.f70979x
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f70978w
            if (r1 == 0) goto L_0x006d
            java.lang.String r2 = r1.getTitle()
        L_0x006d:
            r6 = r2
            int r12 = r0.f70974s
            int r13 = r0.F
            int r14 = r0.G
            int r15 = r0.f70968m
            r16 = 120(0x78, float:1.68E-43)
            r17 = 0
            r7 = 2
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L_0x0082:
            java.lang.String r1 = "EPISODE"
            goto L_0x00a9
        L_0x0085:
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r1 = r0.f70977v
            if (r1 == 0) goto L_0x00a7
            java.lang.String r3 = r0.f70979x
            com.transsion.moviedetailapi.bean.Subject r4 = r0.f70978w
            if (r4 == 0) goto L_0x0093
            java.lang.String r2 = r4.getTitle()
        L_0x0093:
            r4 = r2
            int r8 = r0.B
            int r9 = r0.C
            int r13 = r0.f70968m
            r14 = 920(0x398, float:1.289E-42)
            r15 = 0
            r5 = 1
            r6 = 0
            r7 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r2 = r1
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L_0x00a7:
            java.lang.String r1 = "POSITION"
        L_0x00a9:
            r0.H = r1
            goto L_0x00d6
        L_0x00ac:
            java.lang.String r1 = "PAGE"
            r0.H = r1
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r3 = r0.f70977v
            if (r3 == 0) goto L_0x00d6
            java.lang.String r4 = r0.f70979x
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f70978w
            if (r1 == 0) goto L_0x00be
            java.lang.String r2 = r1.getTitle()
        L_0x00be:
            r5 = r2
            java.lang.String r7 = r0.I
            int r8 = r0.J
            int r14 = r0.f70968m
            r15 = 992(0x3e0, float:1.39E-42)
            r16 = 0
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel.k(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L_0x00d6
        L_0x00d3:
            r18.showNotNetError()
        L_0x00d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment.loadData():void");
    }

    private final void m1() {
        CopyOnWriteArrayList<DownloadBean> F1;
        Function2 function2;
        boolean z10;
        g gVar = this.f70967l;
        if (gVar != null && (F1 = gVar.F1()) != null && (function2 = this.P) != null) {
            int size = F1.size() + this.N;
            g gVar2 = this.f70967l;
            Intrinsics.e(gVar2);
            if (size == gVar2.getData().size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            function2.invoke(F1, Boolean.valueOf(z10));
        }
    }

    private final void o1(boolean z10) {
        CopyOnWriteArrayList<DownloadBean> F1;
        List<Object> data;
        Function1 function1 = this.S;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        ArrayList arrayList = new ArrayList();
        g gVar = this.f70967l;
        if (!(gVar == null || (data = gVar.getData()) == null)) {
            arrayList.addAll(data);
        }
        g gVar2 = this.f70967l;
        if (!(gVar2 == null || (F1 = gVar2.F1()) == null)) {
            F1.clear();
        }
        int size = arrayList.size();
        t1 unused = k.d(this.O, (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1(arrayList, this, z10, size, (Continuation<? super DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1>) null), 3, (Object) null);
    }

    private final void p1(boolean z10) {
        CopyOnWriteArrayList<DownloadBean> F1;
        Integer num;
        List<Object> data;
        CopyOnWriteArrayList<DownloadBean> F12;
        List<Object> data2;
        long j11;
        CopyOnWriteArrayList<DownloadBean> F13;
        CopyOnWriteArrayList<DownloadBean> F14;
        g gVar = this.f70967l;
        if (!(gVar == null || (F14 = gVar.F1()) == null)) {
            F14.clear();
        }
        g gVar2 = this.f70967l;
        long j12 = 0;
        if (!(gVar2 == null || (data2 = gVar2.getData()) == null)) {
            Iterator it = data2.iterator();
            long j13 = 0;
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                downloadBean.setCheck(z10);
                if (this.K && !downloadBean.isUnable()) {
                    Long size = downloadBean.getSize();
                    if (size != null) {
                        j11 = size.longValue();
                    } else {
                        j11 = 0;
                    }
                    j13 += j11;
                    g gVar3 = this.f70967l;
                    if (!(gVar3 == null || (F13 = gVar3.F1()) == null)) {
                        F13.add(downloadBean);
                    }
                }
            }
            j12 = j13;
        }
        g gVar4 = this.f70967l;
        if (gVar4 != null) {
            gVar4.notifyDataSetChanged();
        }
        this.L = j12;
        boolean z11 = true;
        Integer num2 = null;
        if (z10) {
            String a11 = oh.b.a(j12, 1);
            this.M = a11;
            Function1 function1 = this.Q;
            if (function1 != null) {
                function1.invoke(a11);
            }
        } else {
            Function1 function12 = this.Q;
            if (function12 != null) {
                function12.invoke((Object) null);
            }
        }
        g gVar5 = this.f70967l;
        if (gVar5 != null && (F1 = gVar5.F1()) != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            g gVar6 = this.f70967l;
            if (gVar6 == null || (F12 = gVar6.F1()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(F12.size());
            }
            int i11 = this.N;
            g gVar7 = this.f70967l;
            if (!(gVar7 == null || (data = gVar7.getData()) == null)) {
                num2 = Integer.valueOf(data.size());
            }
            a.C0299a.v(aVar, tag, "selectAllWithSizeLessThan30,checkedSize = " + num + ",unableSize = " + i11 + ", dataSize = " + num2, false, 4, (Object) null);
            q1();
            Function2 function2 = this.P;
            if (function2 != null) {
                int size2 = F1.size() + this.N;
                g gVar8 = this.f70967l;
                Intrinsics.e(gVar8);
                if (size2 != gVar8.getData().size()) {
                    z11 = false;
                }
                function2.invoke(F1, Boolean.valueOf(z11));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void q1() {
        b0 A2;
        CopyOnWriteArrayList<DownloadBean> F1;
        ArrayList arrayList = new ArrayList();
        g gVar = this.f70967l;
        if (!(gVar == null || (F1 = gVar.F1()) == null)) {
            for (DownloadBean downloadBean : F1) {
                if (!downloadBean.isUnable() && downloadBean.isSeries()) {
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

    private final void showEmpty() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        View emptyView = getEmptyView(requireContext);
        g gVar = this.f70967l;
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
            appCompatTextView.setOnClickListener(new x1(this));
        }
    }

    private final void startLoading() {
        Function1 function1 = this.R;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public static final void w1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, View view) {
        if (m.f34545a.e()) {
            downloadReDetectorGroupFragment.startLoading();
            downloadReDetectorGroupFragment.loadData();
        }
    }

    private final void x1(DownloadBean downloadBean) {
        CopyOnWriteArrayList<DownloadBean> F1;
        boolean z10;
        g gVar = this.f70967l;
        if (gVar != null && (F1 = gVar.F1()) != null) {
            F1.add(downloadBean);
            q1();
            Function2 function2 = this.P;
            if (function2 != null) {
                int size = F1.size() + this.N;
                g gVar2 = this.f70967l;
                Intrinsics.e(gVar2);
                if (size == gVar2.getData().size()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                function2.invoke(F1, Boolean.valueOf(z10));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e9, code lost:
        if (r12.getResolution() == com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 360)) goto L_0x00eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0108, code lost:
        if (r11 <= 0) goto L_0x00ed;
     */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x005f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0132  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y1(java.util.List r17, boolean r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r16.getTAG()
            java.lang.String r8 = "<get-TAG>(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r8)
            int r4 = r0.f70969n
            r9 = 0
            if (r17 == 0) goto L_0x001d
            int r5 = r17.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x001e
        L_0x001d:
            r5 = r9
        L_0x001e:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "updateList , TabPosition:"
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = ", size:"
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = ", hasMore:"
            r6.append(r4)
            r6.append(r1)
            java.lang.String r4 = r6.toString()
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            r2 = r17
            java.util.Collection r2 = (java.util.Collection) r2
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x02f5
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0055
            goto L_0x02f5
        L_0x0055:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r5 = r17.iterator()
            r6 = r3
        L_0x005f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0165
            java.lang.Object r7 = r5.next()
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            com.transsnet.downloader.manager.DownloadEsHelper$a r10 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r10 = r10.a()
            java.lang.String r11 = r7.getResourceId()
            if (r11 != 0) goto L_0x007b
            java.lang.String r11 = r7.getUrl()
        L_0x007b:
            com.transsion.baselib.db.download.DownloadBean r10 = r10.q(r11)
            boolean r11 = r0.K
            if (r11 == 0) goto L_0x009d
            if (r10 == 0) goto L_0x0088
            r10.setCheck(r4)
        L_0x0088:
            r7.setCheck(r4)
            long r11 = r0.L
            java.lang.Long r13 = r7.getSize()
            if (r13 == 0) goto L_0x0098
            long r13 = r13.longValue()
            goto L_0x009a
        L_0x0098:
            r13 = 0
        L_0x009a:
            long r11 = r11 + r13
            r0.L = r11
        L_0x009d:
            java.lang.String r11 = r0.A
            if (r11 == 0) goto L_0x00ac
            java.lang.Integer r11 = kotlin.text.StringsKt.v(r11)
            if (r11 == 0) goto L_0x00ac
            int r11 = r11.intValue()
            goto L_0x00ad
        L_0x00ac:
            r11 = -2
        L_0x00ad:
            if (r10 != 0) goto L_0x00b1
            r12 = r7
            goto L_0x00b2
        L_0x00b1:
            r12 = r10
        L_0x00b2:
            boolean r13 = r12.isSeries()
            if (r13 != 0) goto L_0x00ef
            if (r6 != 0) goto L_0x00ed
            boolean r11 = r12.isUnable()
            if (r11 == 0) goto L_0x00c1
            goto L_0x00ed
        L_0x00c1:
            java.lang.String r11 = r0.A
            if (r11 == 0) goto L_0x00d7
            int r11 = r11.length()
            if (r11 != 0) goto L_0x00cc
            goto L_0x00d7
        L_0x00cc:
            java.lang.String r11 = r12.getResourceId()
            java.lang.String r13 = r0.A
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r13)
            goto L_0x010b
        L_0x00d7:
            int r11 = r12.getResolution()
            com.transsion.baselib.report.launch.b r13 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r13 = r13.b()
            java.lang.String r14 = "download_last_resolution"
            r15 = 360(0x168, float:5.04E-43)
            int r13 = r13.getInt(r14, r15)
            if (r11 != r13) goto L_0x00ed
        L_0x00eb:
            r11 = r4
            goto L_0x010b
        L_0x00ed:
            r11 = r3
            goto L_0x010b
        L_0x00ef:
            boolean r13 = r12.isUnable()
            if (r13 == 0) goto L_0x00f6
            goto L_0x00ed
        L_0x00f6:
            java.lang.String r13 = r12.getResourceId()
            java.lang.String r14 = r0.A
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r13, r14)
            if (r13 != 0) goto L_0x00eb
            int r13 = r12.getEp()
            if (r13 != r11) goto L_0x00ed
            if (r11 <= 0) goto L_0x00ed
            goto L_0x00eb
        L_0x010b:
            if (r11 == 0) goto L_0x0114
            r0.x1(r7)
            r12.setCheck(r4)
            r6 = r4
        L_0x0114:
            java.lang.String r7 = r7.getUploadBy()
            r12.setUploadBy(r7)
            int r7 = r0.f70968m
            if (r7 <= 0) goto L_0x0122
            r12.setResolution(r7)
        L_0x0122:
            r2.add(r12)
            if (r10 == 0) goto L_0x012f
            boolean r7 = r10.isUnable()
            if (r7 != r4) goto L_0x012f
            r7 = r4
            goto L_0x0130
        L_0x012f:
            r7 = r3
        L_0x0130:
            if (r7 == 0) goto L_0x005f
            int r7 = r0.N
            int r7 = r7 + r4
            r0.N = r7
            lg.a$a r10 = lg.a.f27369a
            java.lang.String r11 = r16.getTAG()
            kotlin.jvm.internal.Intrinsics.g(r11, r8)
            int r7 = r0.f70969n
            int r12 = r0.N
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "tabPosition = "
            r13.append(r14)
            r13.append(r7)
            java.lang.String r7 = ", unableSize plus = "
            r13.append(r7)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r14 = 4
            r15 = 0
            r13 = 0
            lg.a.C0299a.v(r10, r11, r12, r13, r14, r15)
            goto L_0x005f
        L_0x0165:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r2)
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            if (r5 == 0) goto L_0x0181
            boolean r7 = r5.isSeries()
            if (r7 != 0) goto L_0x0181
            if (r6 != 0) goto L_0x0181
            boolean r6 = r5.isUnable()
            if (r6 != 0) goto L_0x0181
            r0.x1(r5)
            r5.setCheck(r4)
        L_0x0181:
            lg.a$a r10 = lg.a.f27369a
            java.lang.String r11 = r16.getTAG()
            kotlin.jvm.internal.Intrinsics.g(r11, r8)
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r5 = r16.s0()
            if (r5 == 0) goto L_0x01a7
            androidx.lifecycle.b0 r5 = r5.A()
            if (r5 == 0) goto L_0x01a7
            java.lang.Object r5 = r5.f()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L_0x01a7
            int r5 = r5.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x01a8
        L_0x01a7:
            r5 = r9
        L_0x01a8:
            int r6 = r2.size()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "--updateList, size:"
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = "， newList size:"
            r7.append(r5)
            r7.append(r6)
            java.lang.String r12 = r7.toString()
            r14 = 4
            r15 = 0
            r13 = 0
            lg.a.C0299a.f(r10, r11, r12, r13, r14, r15)
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r5 = r16.s0()
            if (r5 == 0) goto L_0x01de
            androidx.lifecycle.b0 r5 = r5.A()
            if (r5 == 0) goto L_0x01de
            java.lang.Object r5 = r5.f()
            java.util.List r5 = (java.util.List) r5
            goto L_0x01df
        L_0x01de:
            r5 = r9
        L_0x01df:
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L_0x01ec
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x01ea
            goto L_0x01ec
        L_0x01ea:
            r5 = r3
            goto L_0x01ed
        L_0x01ec:
            r5 = r4
        L_0x01ed:
            if (r5 != 0) goto L_0x0248
            java.util.Iterator r5 = r2.iterator()
            r6 = r3
        L_0x01f4:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0249
            java.lang.Object r7 = r5.next()
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            boolean r8 = r7.isSeries()
            if (r8 == 0) goto L_0x01f4
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r8 = r16.s0()
            if (r8 == 0) goto L_0x01f4
            androidx.lifecycle.b0 r8 = r8.A()
            if (r8 == 0) goto L_0x01f4
            java.lang.Object r8 = r8.f()
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L_0x01f4
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L_0x0220:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x01f4
            java.lang.Object r10 = r8.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r11 = r7.getEpName()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r11, r10)
            if (r10 == 0) goto L_0x0220
            boolean r10 = r7.isUnable()
            if (r10 != 0) goto L_0x0220
            r7.setCheck(r4)
            com.transsnet.downloader.adapter.g r6 = r0.f70967l
            if (r6 == 0) goto L_0x0246
            r6.C1(r7, r4)
        L_0x0246:
            r6 = r4
            goto L_0x0220
        L_0x0248:
            r6 = r3
        L_0x0249:
            com.transsnet.downloader.adapter.g r5 = r0.f70967l
            if (r5 == 0) goto L_0x0250
            r5.q(r2)
        L_0x0250:
            com.transsnet.downloader.adapter.g r5 = r0.f70967l
            if (r5 == 0) goto L_0x027c
            java.util.List r5 = r5.getData()
            if (r5 == 0) goto L_0x027c
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r7 = r3
        L_0x0261:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x027c
            java.lang.Object r8 = r5.next()
            int r10 = r7 + 1
            if (r7 >= 0) goto L_0x0272
            kotlin.collections.CollectionsKt.u()
        L_0x0272:
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            r8.setIndex(r7)
            r8.setResourcePosition(r10)
            r7 = r10
            goto L_0x0261
        L_0x027c:
            hj.b r5 = r16.getLogViewConfig()
            if (r5 == 0) goto L_0x0285
            r5.k(r4)
        L_0x0285:
            hj.b r5 = r16.getLogViewConfig()
            if (r5 == 0) goto L_0x029e
            java.util.HashMap r5 = r5.g()
            if (r5 == 0) goto L_0x029e
            int r7 = r2.size()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "size"
            r5.put(r8, r7)
        L_0x029e:
            com.transsnet.downloader.adapter.g r5 = r0.f70967l
            if (r5 == 0) goto L_0x02b0
            r6.f r5 = r5.h0()
            if (r5 == 0) goto L_0x02b0
            boolean r5 = r5.r()
            if (r5 != r4) goto L_0x02b0
            r5 = r4
            goto L_0x02b1
        L_0x02b0:
            r5 = r3
        L_0x02b1:
            if (r5 == 0) goto L_0x02c0
            com.transsnet.downloader.adapter.g r5 = r0.f70967l
            if (r5 == 0) goto L_0x02c0
            r6.f r5 = r5.h0()
            if (r5 == 0) goto L_0x02c0
            r5.s()
        L_0x02c0:
            if (r1 != 0) goto L_0x02cf
            com.transsnet.downloader.adapter.g r1 = r0.f70967l
            if (r1 == 0) goto L_0x02cf
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x02cf
            r6.f.u(r1, r3, r4, r9)
        L_0x02cf:
            boolean r1 = r0.K
            if (r1 == 0) goto L_0x02ef
            com.transsnet.downloader.adapter.g r1 = r0.f70967l
            if (r1 == 0) goto L_0x02e0
            java.util.concurrent.CopyOnWriteArrayList r1 = r1.F1()
            if (r1 == 0) goto L_0x02e0
            r1.addAll(r2)
        L_0x02e0:
            long r1 = r0.L
            java.lang.String r1 = oh.b.a(r1, r4)
            r0.M = r1
            kotlin.jvm.functions.Function1 r2 = r0.Q
            if (r2 == 0) goto L_0x02ef
            r2.invoke(r1)
        L_0x02ef:
            if (r6 == 0) goto L_0x02f4
            r16.m1()
        L_0x02f4:
            return
        L_0x02f5:
            java.lang.String r2 = r0.H
            java.lang.String r5 = "EPISODE"
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r5)
            if (r2 == 0) goto L_0x032f
            if (r1 == 0) goto L_0x031f
            com.transsnet.downloader.adapter.g r2 = r0.f70967l
            if (r2 == 0) goto L_0x031f
            r6.f r2 = r2.h0()
            if (r2 == 0) goto L_0x031f
            boolean r2 = r2.r()
            if (r2 != r4) goto L_0x031f
            com.transsnet.downloader.adapter.g r1 = r0.f70967l
            if (r1 == 0) goto L_0x032e
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x032e
            r1.s()
            goto L_0x032e
        L_0x031f:
            if (r1 != 0) goto L_0x032e
            com.transsnet.downloader.adapter.g r1 = r0.f70967l
            if (r1 == 0) goto L_0x032e
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x032e
            r6.f.u(r1, r3, r4, r9)
        L_0x032e:
            return
        L_0x032f:
            com.transsnet.downloader.adapter.g r1 = r0.f70967l
            if (r1 == 0) goto L_0x033c
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x033c
            r6.f.u(r1, r3, r4, r9)
        L_0x033c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment.y1(java.util.List, boolean):void");
    }

    public final Integer a1() {
        List<Object> data;
        g gVar = this.f70967l;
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

    /* renamed from: b1 */
    public z getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        z c11 = z.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final boolean d1() {
        boolean z10;
        List<Object> data;
        Integer requireMemberType;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        g gVar = this.f70967l;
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

    public void initViewData() {
        initView();
    }

    public void initViewModel() {
        Fragment parentFragment;
        int i11;
        if (this.f70970o) {
            startLoading();
        }
        Fragment parentFragment2 = getParentFragment();
        Class<DownloadResourcesDetectorViewModel> cls = DownloadResourcesDetectorViewModel.class;
        if (!(parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null)) {
            DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = (DownloadResourcesDetectorViewModel) new v0((androidx.lifecycle.y0) parentFragment).a(cls);
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) downloadResourcesDetectorViewModel.y().f();
            if (resourcesSeasonList != null) {
                List<ResourcesSeason> seasons = resourcesSeasonList.getSeasons();
                boolean z10 = false;
                if (seasons != null) {
                    i11 = seasons.size();
                } else {
                    i11 = 0;
                }
                if (i11 > 1) {
                    z10 = true;
                }
                this.f70976u = z10;
                List<ResourcesSeason> seasons2 = resourcesSeasonList.getSeasons();
                if (seasons2 != null) {
                    Pair A2 = DownloadUtil.f2283a.A(seasons2, this.f70974s, this.f70968m);
                    this.D = ((Number) A2.getFirst()).intValue();
                    this.B = ((Number) A2.getSecond()).intValue() + (this.f70975t * 50);
                    this.C = Z0();
                    this.F = (this.f70975t * 50) + 1;
                    this.G = Y0();
                    a.C0299a aVar = lg.a.f27369a;
                    String tag = getTAG();
                    Intrinsics.g(tag, "<get-TAG>(...)");
                    a.C0299a.r(aVar, tag, new String[]{"initViewModel,season:" + this.f70974s + ", epIndex:" + this.f70975t + ", resolution:" + this.f70968m + " start:" + this.B + ", end:" + this.C + ", total:" + this.D + ", startEp:" + this.F + ", endEp:" + this.G}, false, 4, (Object) null);
                }
            }
            E0(downloadResourcesDetectorViewModel);
        }
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel2 = (DownloadResourcesDetectorViewModel) new v0((androidx.lifecycle.y0) this).a(cls);
        downloadResourcesDetectorViewModel2.s().j(this, new c(new y1(this)));
        this.f70977v = downloadResourcesDetectorViewModel2;
        loadData();
        Function2 function2 = this.P;
        if (function2 != null) {
            function2.invoke(new ArrayList(), Boolean.FALSE);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public final boolean k1() {
        return this.K;
    }

    public final boolean l1() {
        int i11;
        List<Object> data;
        int i12 = this.N;
        g gVar = this.f70967l;
        if (gVar == null || (data = gVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        if (i12 >= i11 || j1()) {
            return false;
        }
        return true;
    }

    public final void n1(boolean z10) {
        int i11;
        List<Object> data;
        List<Object> data2;
        int i12 = this.N;
        g gVar = this.f70967l;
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
            this.K = z10;
            g gVar2 = this.f70967l;
            if (!(gVar2 == null || (data = gVar2.getData()) == null)) {
                i13 = data.size();
            }
            if (i13 > 30) {
                o1(z10);
            } else {
                p1(z10);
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
        String str4;
        boolean z11;
        int i13;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i14 = 0;
        if (arguments != null) {
            i11 = arguments.getInt("extra_resolution");
        } else {
            i11 = 0;
        }
        this.f70968m = i11;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i12 = arguments2.getInt("extra_resolution_position");
        } else {
            i12 = 0;
        }
        this.f70969n = i12;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("extra_resolution_is_show_loading");
        } else {
            z10 = true;
        }
        this.f70970o = z10;
        Bundle arguments4 = getArguments();
        String str5 = "";
        if (arguments4 == null || (str = arguments4.getString("extra_page_from")) == null) {
            str = str5;
        }
        this.f70971p = str;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str2 = arguments5.getString("extra_last_page_from")) == null) {
            str2 = str5;
        }
        this.f70972q = str2;
        Bundle arguments6 = getArguments();
        String str6 = null;
        if (arguments6 != null) {
            serializable = arguments6.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f70978w = (Subject) serializable;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str3 = arguments7.getString("extra_subject_id");
        } else {
            str3 = null;
        }
        this.f70979x = str3;
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (str4 = arguments8.getString("extra_ops")) == null) {
            str4 = str5;
        }
        this.f70981z = str4;
        Bundle arguments9 = getArguments();
        if (!(arguments9 == null || (string = arguments9.getString("extra_target_resource_id")) == null)) {
            str5 = string;
        }
        this.A = str5;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            z11 = arguments10.getBoolean("extra_show_premium_if_need");
        } else {
            z11 = false;
        }
        this.f70973r = z11;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            i13 = arguments11.getInt("extra_season");
        } else {
            i13 = 0;
        }
        this.f70974s = i13;
        Bundle arguments12 = getArguments();
        if (arguments12 != null) {
            i14 = arguments12.getInt("extra_ep_index");
        }
        this.f70975t = i14;
        this.E = (i14 + 1) * 50;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f70971p);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.f70972q);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject = this.f70978w;
            if (subject != null) {
                str6 = subject.getSubjectId();
            }
            g13.put("subject_id", str6);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.f70981z);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (logViewConfig5 != null && (g11 = logViewConfig5.g()) != null) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
    }

    public void onDestroy() {
        super.onDestroy();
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
            if (!(collection == null || collection.isEmpty() || (gVar = this.f70967l) == null || (data2 = gVar.getData()) == null)) {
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
                        if (Intrinsics.c(downloadBean.getEpName(), (String) it2.next()) && !downloadBean.isUnable()) {
                            z11 = true;
                            break;
                        }
                    }
                    downloadBean.setCheck(z11);
                    g gVar2 = this.f70967l;
                    if (gVar2 != null) {
                        gVar2.C1(downloadBean, z11);
                    }
                }
            }
            g gVar3 = this.f70967l;
            if (gVar3 != null) {
                gVar3.notifyDataSetChanged();
            }
            m1();
            g gVar4 = this.f70967l;
            if (gVar4 != null && (F1 = gVar4.F1()) != null) {
                a.C0299a aVar2 = lg.a.f27369a;
                String tag2 = getTAG();
                Intrinsics.g(tag2, "<get-TAG>(...)");
                int i11 = this.f70969n;
                g gVar5 = this.f70967l;
                if (gVar5 == null || (F12 = gVar5.F1()) == null) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf(F12.size());
                }
                int i12 = this.N;
                g gVar6 = this.f70967l;
                if (!(gVar6 == null || (data = gVar6.getData()) == null)) {
                    num3 = Integer.valueOf(data.size());
                }
                a.C0299a.v(aVar2, tag2, "onHiddenChanged, resolutionTabPosition = " + i11 + ",checkedSize = " + num2 + ",unableSize = " + i12 + ", dataSize = " + num3, false, 4, (Object) null);
                Function2 function2 = this.P;
                if (function2 != null) {
                    int size = F1.size() + this.N;
                    g gVar7 = this.f70967l;
                    Intrinsics.e(gVar7);
                    if (size != gVar7.getData().size()) {
                        z12 = false;
                    }
                    function2.invoke(F1, Boolean.valueOf(z12));
                }
            }
        }
    }

    public final void r1(Function2 function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.P = function2;
    }

    public void retryLoadData() {
        List<Object> data;
        g gVar = this.f70967l;
        if (gVar != null && (data = gVar.getData()) != null && data.size() == 0) {
            startLoading();
            loadData();
        }
    }

    public final void s1(Function1 function1) {
        Intrinsics.h(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.Q = function1;
    }

    public final void t1(boolean z10) {
        this.K = z10;
    }

    public final void u1(Function1 function1) {
        Intrinsics.h(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.S = function1;
    }

    public final void v1(Function1 function1) {
        Intrinsics.h(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.R = function1;
    }

    public void initListener() {
    }
}
