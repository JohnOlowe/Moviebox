package com.transsnet.downloader.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.noober.background.view.BLFrameLayout;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.adapter.l;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import hj.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import ok.b;
import py.b0;
import zm.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b!\u0010\"JQ\u0010+\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010#2\b\u0010'\u001a\u0004\u0018\u00010#2\b\u0010(\u001a\u0004\u0018\u00010#2\b\u0010)\u001a\u0004\u0018\u00010#2\u0006\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0005J\u0019\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020;H\u0016¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J-\u0010G\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u00102\f\u0010E\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010F\u001a\u00020;H\u0016¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u00102\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020;H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00062\u0006\u0010M\u001a\u00020;H\u0016¢\u0006\u0004\bP\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010VR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010VR\u0018\u0010(\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010VR\u0018\u0010a\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010VR\u0018\u0010c\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010VR\u0016\u0010f\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010i\u001a\u00020I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010VR\u0014\u0010n\u001a\u00020l8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010mR\u0016\u0010p\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010oR\u0016\u0010r\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010uR(\u0010z\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\"\u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020;0w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010yR$\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010I0w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010yR\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010oR\u0018\u0010\u0001\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010eR!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorMultiFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/b0;", "Lny/c;", "<init>", "()V", "", "initView", "", "Lcom/transsion/moviedetailapi/bean/ResourcesSeason;", "data", "p1", "(Ljava/util/List;)V", "V0", "Lcom/google/android/material/tabs/TabLayout;", "tabView", "", "right", "s1", "(Lcom/google/android/material/tabs/TabLayout;I)V", "Lcom/transsnet/downloader/bean/DownloadListBean;", "listBean", "m1", "(Lcom/transsnet/downloader/bean/DownloadListBean;)V", "o1", "n1", "k1", "j1", "Lcom/transsnet/downloader/fragment/DownloadMultiListFragment;", "Z0", "()Lcom/transsnet/downloader/fragment/DownloadMultiListFragment;", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "X0", "()Ljava/util/List;", "", "pageName", "pageFrom", "subjectId", "postId", "ops", "resourceId", "taskId", "Y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "W0", "a1", "()I", "initViewData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "c1", "(Landroid/view/LayoutInflater;)Lpy/b0;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "x0", "onDestroy", "position", "selectedList", "all", "k", "(ILjava/util/List;Z)V", "", "size", "x", "(ILjava/lang/Long;)V", "show", "w", "(Z)V", "U", "Lcom/transsnet/downloader/adapter/l;", "l", "Lcom/transsnet/downloader/adapter/l;", "mAdapter", "m", "Ljava/lang/String;", "n", "lastPageFrom", "Lcom/transsion/moviedetailapi/bean/Subject;", "o", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "p", "groupId", "q", "r", "targetResourceId", "s", "moduleName", "t", "Z", "isSelectAll", "u", "J", "localTotalSize", "v", "formatSize", "Lkotlinx/coroutines/n0;", "Lkotlinx/coroutines/n0;", "downloadCoroutineScope", "I", "targetSeason", "y", "curSeason", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "z", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "groupMainViewModel", "", "A", "Ljava/util/Map;", "checkedList", "B", "allCheckMap", "C", "sizeMap", "D", "Ljava/lang/Integer;", "currentResolution", "E", "resolution", "F", "showPremiumIfNeed", "Lcom/transsnet/downloader/manager/StartDownloadHelper;", "G", "Lkotlin/Lazy;", "b1", "()Lcom/transsnet/downloader/manager/StartDownloadHelper;", "startDownloadHelper", "H", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadReDetectorMultiFragment extends DownloadReDetectorBaseFragment<b0> implements ny.c {
    public static final a H = new a((DefaultConstructorMarker) null);
    private Map A = new LinkedHashMap();
    private Map B = new LinkedHashMap();
    private Map C = new LinkedHashMap();
    private Integer D;
    private int E;
    private boolean F;
    private final Lazy G = LazyKt.b(new e3());

    /* renamed from: l  reason: collision with root package name */
    private l f71022l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public String f71023m = "";

    /* renamed from: n  reason: collision with root package name */
    private String f71024n = "";
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public Subject f71025o;

    /* renamed from: p  reason: collision with root package name */
    private String f71026p;

    /* renamed from: q  reason: collision with root package name */
    private String f71027q;

    /* renamed from: r  reason: collision with root package name */
    private String f71028r;

    /* renamed from: s  reason: collision with root package name */
    private String f71029s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f71030t;

    /* renamed from: u  reason: collision with root package name */
    private long f71031u;

    /* renamed from: v  reason: collision with root package name */
    private String f71032v = "";

    /* renamed from: w  reason: collision with root package name */
    private final n0 f71033w = o0.a(y0.b());

    /* renamed from: x  reason: collision with root package name */
    private int f71034x;

    /* renamed from: y  reason: collision with root package name */
    private int f71035y = 1;

    /* renamed from: z  reason: collision with root package name */
    private DownloadResourcesDetectorViewModel f71036z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorMultiFragment a(String str, String str2, Subject subject, String str3, String str4, String str5, String str6, int i11) {
            DownloadReDetectorMultiFragment downloadReDetectorMultiFragment = new DownloadReDetectorMultiFragment();
            downloadReDetectorMultiFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("extra_page_from", str), TuplesKt.a("extra_last_page_from", str2), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_group_id", str3), TuplesKt.a("extra_ops", str4), TuplesKt.a("extra_target_resource_id", str5), TuplesKt.a("extra_module_name", str6), TuplesKt.a("extra_season", Integer.valueOf(i11))));
            return downloadReDetectorMultiFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ok.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorMultiFragment f71037a;

        b(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
            this.f71037a = downloadReDetectorMultiFragment;
        }

        /* access modifiers changed from: private */
        public static final Unit c(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
            downloadReDetectorMultiFragment.k1();
            return Unit.f74408a;
        }

        public void a(boolean z10) {
            b.a.a(this, z10);
        }

        public void onFail() {
            ok.c cVar = ok.c.f62876a;
            String classTag = this.f71037a.getClassTag();
            cVar.a(classTag + " --> interception() --> onFail() --> 失败了");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r1 = r5.f71037a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onSuccess() {
            /*
                r5 = this;
                com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment r0 = r5.f71037a
                androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                if (r0 == 0) goto L_0x001e
                com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment r1 = r5.f71037a
                com.transsion.moviedetailapi.bean.Subject r2 = r1.f71025o
                if (r2 == 0) goto L_0x001e
                com.transsnet.downloader.manager.f$a r3 = com.transsnet.downloader.manager.f.f2247a
                com.transsnet.downloader.manager.f r3 = r3.a()
                com.transsnet.downloader.fragment.n3 r4 = new com.transsnet.downloader.fragment.n3
                r4.<init>(r1)
                r3.j(r0, r2, r4)
            L_0x001e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment.b.onSuccess():void");
        }
    }

    /* compiled from: source */
    public static final class c implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorMultiFragment f71038a;

        c(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
            this.f71038a = downloadReDetectorMultiFragment;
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
            this.f71038a.n1();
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
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71039a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71039a = function1;
        }

        public final Function a() {
            return this.f71039a;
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
            this.f71039a.invoke(obj);
        }
    }

    private final void V0(List list) {
        int i11;
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null) {
            TabLayout tabLayout = b0Var.f76326m;
            Intrinsics.g(tabLayout, "subjectTab");
            boolean z10 = true;
            if (list.size() <= 1) {
                z10 = false;
            }
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            tabLayout.setVisibility(i11);
            p1(list);
            int i12 = 0;
            int i13 = 0;
            for (Object next : list) {
                int i14 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                if (((ResourcesSeason) next).getSe() == this.f71034x) {
                    i13 = i12;
                }
                i12 = i14;
            }
            TabLayout tabLayout2 = b0Var.f76326m;
            Intrinsics.g(tabLayout2, "subjectTab");
            s1(tabLayout2, dk.a.b(12));
            if (!b0Var.f76336w.isFakeDragging()) {
                b0Var.f76336w.setCurrentItem(i13, false);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void W0() {
        AppCompatImageView appCompatImageView;
        boolean z10;
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null && (appCompatImageView = b0Var.f76320g) != null) {
            Boolean bool = (Boolean) this.B.get(Integer.valueOf(a1()));
            if (bool != null) {
                z10 = bool.booleanValue();
            } else {
                z10 = false;
            }
            appCompatImageView.setSelected(z10);
        }
    }

    private final List X0() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry value : this.A.entrySet()) {
            arrayList.addAll((Collection) value.getValue());
        }
        return arrayList;
    }

    private final void Y0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("subject_id", str3);
        hashMap.put("post_id", str4);
        hashMap.put("ops", str5);
        hashMap.put("resource_id", str6);
        hashMap.put("task_id", str7);
        hashMap.put("module_name", this.f71029s);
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

    private final DownloadMultiListFragment Z0() {
        int i11;
        ViewPager2 viewPager2;
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var == null || (viewPager2 = b0Var.f76336w) == null) {
            i11 = 0;
        } else {
            i11 = viewPager2.getCurrentItem();
        }
        int f11 = RangesKt.f(i11, 0);
        l lVar = this.f71022l;
        if (lVar != null) {
            return lVar.g(f11);
        }
        return null;
    }

    private final int a1() {
        TabLayout tabLayout;
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var == null || (tabLayout = b0Var.f76326m) == null) {
            return 0;
        }
        return tabLayout.getSelectedTabPosition();
    }

    private final StartDownloadHelper b1() {
        return (StartDownloadHelper) this.G.getValue();
    }

    /* access modifiers changed from: private */
    public static final void d1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        String str;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        List X0 = downloadReDetectorMultiFragment.X0();
        if (X0.isEmpty()) {
            uh.b.f35468a.d(com.transsnet.downloader.R$string.download_unselected_tips);
            return;
        }
        DownloadBean downloadBean = (DownloadBean) CollectionsKt.k0(X0);
        if (downloadBean != null) {
            com.transsion.baselib.report.launch.b.f1681a.b().putInt("download_last_resolution", downloadBean.getResolution());
        }
        ITaskCenterApi iTaskCenterApi = (ITaskCenterApi) TheRouter.d(ITaskCenterApi.class, new Object[0]);
        if (iTaskCenterApi != null) {
            Integer num = downloadReDetectorMultiFragment.D;
            DownloadBean downloadBean2 = (DownloadBean) CollectionsKt.k0(X0);
            if (downloadBean2 != null) {
                str = downloadBean2.getGenre();
            } else {
                str = null;
            }
            iTaskCenterApi.f(num, str, new b(downloadReDetectorMultiFragment), MemberSceneType.SCENE_HDDL);
        }
    }

    /* access modifiers changed from: private */
    public static final void e1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        downloadReDetectorMultiFragment.m0();
    }

    /* access modifiers changed from: private */
    public static final void f1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        downloadReDetectorMultiFragment.o1();
    }

    /* access modifiers changed from: private */
    public static final void g1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        downloadReDetectorMultiFragment.o1();
    }

    /* access modifiers changed from: private */
    public static final Unit h1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, int i11, ResourcesSeasonList resourcesSeasonList) {
        List<ResourcesSeason> seasons;
        Integer num;
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadReDetectorMultiFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        int i12 = downloadReDetectorMultiFragment.f71035y;
        a.C0299a.f(aVar, tag, "获取当前季跟分辨率的信息,resolution:" + i11 + ", curSeason:" + i12, false, 4, (Object) null);
        Subject subject = downloadReDetectorMultiFragment.f71025o;
        if (subject != null) {
            if (resourcesSeasonList != null) {
                num = resourcesSeasonList.getSubjectType();
            } else {
                num = null;
            }
            subject.setSubjectType(num);
        }
        if (!(resourcesSeasonList == null || (seasons = resourcesSeasonList.getSeasons()) == null)) {
            downloadReDetectorMultiFragment.V0(seasons);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit i1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, DownloadListBean downloadListBean) {
        downloadReDetectorMultiFragment.m1(downloadListBean);
        return Unit.f74408a;
    }

    private final void initView() {
        LinearLayoutCompat linearLayoutCompat;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        ImageView imageView;
        CoordinatorLayout coordinatorLayout;
        ViewGroup.LayoutParams layoutParams;
        b0 b0Var = (b0) getMViewBinding();
        if (!(b0Var == null || (coordinatorLayout = b0Var.f76316c) == null || (layoutParams = coordinatorLayout.getLayoutParams()) == null)) {
            layoutParams.height = q0();
        }
        b0 b0Var2 = (b0) getMViewBinding();
        if (!(b0Var2 == null || (imageView = b0Var2.f76321h) == null)) {
            imageView.setOnClickListener(new h3(this));
        }
        b0 b0Var3 = (b0) getMViewBinding();
        if (!(b0Var3 == null || (appCompatTextView = b0Var3.f76330q) == null)) {
            appCompatTextView.setOnClickListener(new i3(this));
        }
        b0 b0Var4 = (b0) getMViewBinding();
        if (!(b0Var4 == null || (appCompatImageView = b0Var4.f76320g) == null)) {
            appCompatImageView.setOnClickListener(new j3(this));
        }
        b0 b0Var5 = (b0) getMViewBinding();
        if (b0Var5 != null && (linearLayoutCompat = b0Var5.f76315b) != null) {
            linearLayoutCompat.setOnClickListener(new k3(this));
        }
    }

    private final void j1() {
        androidx.lifecycle.b0 p11;
        androidx.lifecycle.b0 i11;
        List X0 = X0();
        if (!X0.isEmpty()) {
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (i11 = s02.i()) == null)) {
                i11.q(new com.transsnet.downloader.viewmodel.b(X0.size(), this.f71032v, (DownloadBean) X0.get(0), false));
            }
            DownloadResourcesDetectorViewModel s03 = s0();
            if (s03 != null && (p11 = s03.p()) != null) {
                p11.q(3);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void k1() {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        View view;
        FrameLayout frameLayout;
        if (!u0(this.f71031u)) {
            b0 b0Var = (b0) getMViewBinding();
            if (b0Var == null || (frameLayout = b0Var.f76318e) == null || frameLayout.getVisibility() != 0) {
                a.C0299a aVar = lg.a.f27369a;
                String tag = getTAG();
                Intrinsics.g(tag, "<get-TAG>(...)");
                a.C0299a.f(aVar, tag, "onDownload ", false, 4, (Object) null);
                b0 b0Var2 = (b0) getMViewBinding();
                if (!(b0Var2 == null || (view = b0Var2.f76334u) == null)) {
                    jg.c.k(view);
                }
                b0 b0Var3 = (b0) getMViewBinding();
                if (!(b0Var3 == null || (appCompatImageView = b0Var3.f76319f) == null)) {
                    jg.c.g(appCompatImageView);
                }
                b0 b0Var4 = (b0) getMViewBinding();
                if (!(b0Var4 == null || (appCompatTextView = b0Var4.f76327n) == null)) {
                    jg.c.g(appCompatTextView);
                }
                b0 b0Var5 = (b0) getMViewBinding();
                if (!(b0Var5 == null || (progressBar2 = b0Var5.f76324k) == null)) {
                    jg.c.k(progressBar2);
                }
                List X0 = X0();
                int i11 = 0;
                for (Object next : X0) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    DownloadBean downloadBean = (DownloadBean) next;
                    String uuid = UUID.randomUUID().toString();
                    Intrinsics.g(uuid, "toString(...)");
                    downloadBean.setTaskId(uuid);
                    Y0(this.f71023m, this.f71024n, downloadBean.getSubjectId(), downloadBean.getPostId(), this.f71027q, downloadBean.getResourceId(), uuid);
                    a.C0299a aVar2 = lg.a.f27369a;
                    String subjectId = downloadBean.getSubjectId();
                    String resourceId = downloadBean.getResourceId();
                    String totalTitleName = downloadBean.getTotalTitleName();
                    aVar2.p("download", new String[]{"剧集多资源，下载点击，开始下载: subjectId = " + subjectId + ",resourceId = " + resourceId + ", name = " + totalTitleName}, true);
                    i11 = i12;
                }
                p0().D(X0);
                b1().f(X0);
                t1 unused = k.d(this.f71033w, (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorMultiFragment$onDownload$2(X0, this, (Continuation<? super DownloadReDetectorMultiFragment$onDownload$2>) null), 3, (Object) null);
                long size = ((long) ((X0.size() / 20) * 100)) + 300;
                b0 b0Var6 = (b0) getMViewBinding();
                if (b0Var6 != null && (progressBar = b0Var6.f76324k) != null) {
                    progressBar.postDelayed(new l3(this), size);
                    return;
                }
                return;
            }
            lg.a.f27369a.p("download", new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> 当前正在全选中"}, true);
        }
    }

    /* access modifiers changed from: private */
    public static final void l1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        downloadReDetectorMultiFragment.j1();
    }

    private final void m1(DownloadListBean downloadListBean) {
        int i11;
        if (downloadListBean != null && downloadListBean.getResolutionList() != null) {
            this.F = true;
            Integer resolution = downloadListBean.getResolution();
            if (resolution != null) {
                i11 = resolution.intValue();
            } else {
                i11 = 0;
            }
            this.E = i11;
            l lVar = this.f71022l;
            if (lVar != null) {
                lVar.m(Integer.valueOf(i11));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void n1() {
        b0 b0Var;
        AppCompatImageView appCompatImageView;
        DownloadMultiListFragment Z0 = Z0();
        if ((Z0 == null || Z0.j1()) && (b0Var = (b0) getMViewBinding()) != null && (appCompatImageView = b0Var.f76320g) != null) {
            appCompatImageView.setSelected(!appCompatImageView.isSelected());
            this.f71030t = appCompatImageView.isSelected();
            DownloadMultiListFragment Z02 = Z0();
            if (Z02 != null) {
                Z02.l1(this.f71030t);
            }
        }
    }

    private final void o1() {
        DownloadMultiListFragment Z0;
        Integer num;
        if (this.f71030t || (Z0 = Z0()) == null || !Z0.b1()) {
            n1();
            return;
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            DownloadMultiListFragment Z02 = Z0();
            if (Z02 != null) {
                num = Z02.Y0();
            } else {
                num = null;
            }
            iMemberApi.o(num, new c(this));
        }
    }

    private final void p1(List list) {
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            l lVar = new l(requireActivity, this);
            lVar.k(this.f71027q);
            lVar.o(this.f71025o);
            lVar.i(this.f71026p);
            lVar.l(this.f71023m);
            lVar.j(this.f71024n);
            lVar.n(this.F);
            lVar.p(this.f71028r);
            lVar.q(this.f71034x);
            lVar.setData(list);
            this.f71022l = lVar;
            b0Var.f76336w.setAdapter(lVar);
            new TabLayoutMediator(b0Var.f76326m, b0Var.f76336w, new m3(this)).attach();
            b0Var.f76326m.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new e(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void q1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, TabLayout.Tab tab, int i11) {
        Integer num;
        ResourcesSeason h11;
        Intrinsics.h(tab, "tab");
        l lVar = downloadReDetectorMultiFragment.f71022l;
        if (lVar == null || (h11 = lVar.h(i11)) == null) {
            num = null;
        } else {
            num = Integer.valueOf(h11.getSe());
        }
        tab.setText((CharSequence) "Unit " + num);
    }

    /* access modifiers changed from: private */
    public static final StartDownloadHelper r1() {
        return new StartDownloadHelper();
    }

    private final void s1(TabLayout tabLayout, int i11) {
        int b11 = dk.a.b(28);
        int tabCount = tabLayout.getTabCount();
        int i12 = 0;
        while (i12 < tabCount) {
            if (tabLayout.getTabAt(i12) != null) {
                View childAt = tabLayout.getChildAt(0);
                Intrinsics.f(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                View childAt2 = ((ViewGroup) childAt).getChildAt(i12);
                Intrinsics.g(childAt2, "getChildAt(...)");
                ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, 0, i11, 0);
                marginLayoutParams.height = b11;
                i12++;
            } else {
                return;
            }
        }
        tabLayout.requestLayout();
    }

    public void U(boolean z10) {
        FrameLayout frameLayout;
        int i11;
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null && (frameLayout = b0Var.f76318e) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            frameLayout.setVisibility(i11);
        }
    }

    /* renamed from: c1 */
    public b0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b0 c11 = b0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorMultiFragment --> initViewData()", false, 4, (Object) null);
        initView();
    }

    public void initViewModel() {
        String subjectId;
        DownloadResourcesDetectorViewModel s02;
        androidx.lifecycle.b0 y10;
        int i11 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 0);
        DownloadResourcesDetectorViewModel s03 = s0();
        if (!(s03 == null || (y10 = s03.y()) == null)) {
            y10.j(this, new d(new f3(this, i11)));
        }
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = (DownloadResourcesDetectorViewModel) new v0((androidx.lifecycle.y0) this).a(DownloadResourcesDetectorViewModel.class);
        downloadResourcesDetectorViewModel.s().j(this, new d(new g3(this)));
        this.f71036z = downloadResourcesDetectorViewModel;
        Subject subject = this.f71025o;
        if (!(subject == null || (subjectId = subject.getSubjectId()) == null || (s02 = s0()) == null)) {
            s02.u(subjectId);
        }
        DownloadResourcesDetectorViewModel s04 = s0();
        if (s04 != null) {
            s04.v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void k(int i11, List list, boolean z10) {
        long j11;
        Intrinsics.h(list, "selectedList");
        if (isAdded() && !isDetached() && !isRemoving()) {
            this.A.put(Integer.valueOf(i11), list);
            this.B.put(Integer.valueOf(i11), Boolean.valueOf(z10));
            a.C0299a.f(lg.a.f27369a, "zxb_log", "DownloadReDetectorGroupMainFragment --> onSelectData() --> selectedList.size = " + this.A.size(), false, 4, (Object) null);
            Iterator it = list.iterator();
            long j12 = 0;
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (!downloadBean.isUnable()) {
                    Long size = downloadBean.getSize();
                    if (size != null) {
                        j11 = size.longValue();
                    } else {
                        j11 = 0;
                    }
                    j12 += j11;
                }
            }
            x(i11, Long.valueOf(j12));
            W0();
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        Serializable serializable;
        String str3;
        String str4;
        int i11;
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
        this.f71023m = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("extra_last_page_from")) == null) {
            str2 = str5;
        }
        this.f71024n = str2;
        Bundle arguments3 = getArguments();
        String str6 = null;
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f71025o = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("extra_ops")) == null) {
            str3 = str5;
        }
        this.f71027q = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("extra_target_resource_id")) == null) {
            str4 = str5;
        }
        this.f71028r = str4;
        Bundle arguments6 = getArguments();
        if (!(arguments6 == null || (string = arguments6.getString("extra_module_name")) == null)) {
            str5 = string;
        }
        this.f71029s = str5;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            i11 = arguments7.getInt("extra_season");
        } else {
            i11 = 0;
        }
        this.f71034x = i11;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f71023m);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.f71024n);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject = this.f71025o;
            if (subject != null) {
                str6 = subject.getSubjectId();
            }
            g13.put("subject_id", str6);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.f71027q);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (logViewConfig5 != null && (g11 = logViewConfig5.g()) != null) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
    }

    public void onDestroy() {
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().Y((androidx.lifecycle.b0) null);
        try {
            aVar.a().A().clear();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.onDestroy();
    }

    public void retryLoadData() {
        loadDefaultData();
    }

    public void w(boolean z10) {
        BLFrameLayout bLFrameLayout;
        int i11;
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null && (bLFrameLayout = b0Var.f76317d) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            bLFrameLayout.setVisibility(i11);
        }
    }

    public void x(int i11, Long l11) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        long j11;
        if (isAdded() && !isDetached() && !isRemoving()) {
            this.C.put(Integer.valueOf(i11), l11);
            long j12 = 0;
            for (Map.Entry value : this.C.entrySet()) {
                Long l12 = (Long) value.getValue();
                if (l12 != null) {
                    j11 = l12.longValue();
                } else {
                    j11 = 0;
                }
                j12 += j11;
            }
            if (j12 <= 0) {
                b0 b0Var = (b0) getMViewBinding();
                if (b0Var != null && (appCompatTextView2 = b0Var.f76327n) != null) {
                    appCompatTextView2.setText(getString(com.transsnet.downloader.R$string.str_download));
                    return;
                }
                return;
            }
            b0 b0Var2 = (b0) getMViewBinding();
            if (b0Var2 != null && (appCompatTextView = b0Var2.f76327n) != null) {
                appCompatTextView.setText(getString(com.transsnet.downloader.R$string.str_download) + " · " + oh.b.a(j12, 1));
            }
        }
    }

    public void x0() {
        super.x0();
        if (G0()) {
            F0();
        }
    }

    public void initListener() {
    }

    /* compiled from: source */
    public static final class e implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorMultiFragment f71040a;

        e(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
            this.f71040a = downloadReDetectorMultiFragment;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            this.f71040a.W0();
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}
