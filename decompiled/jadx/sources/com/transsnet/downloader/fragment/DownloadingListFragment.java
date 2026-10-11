package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.w;
import com.danikula.videocache.q;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.dialog.DownloadTaskControlManagerDialog;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import py.b1;
import py.v;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0007*\u0001\\\u0018\u0000 `2\u00020\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J'\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010!J'\u0010#\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001eJ\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b/\u0010.J'\u00100\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b0\u0010.J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u0003R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0002¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010KR\u001d\u0010Q\u001a\u0004\u0018\u00010M8BX\u0002¢\u0006\f\n\u0004\bN\u0010>\u001a\u0004\bO\u0010PR\u001d\u0010V\u001a\u0004\u0018\u00010R8BX\u0002¢\u0006\f\n\u0004\bS\u0010>\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0002¢\u0006\f\n\u0004\bX\u0010>\u001a\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006b"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadingListFragment;", "Lcom/transsnet/downloader/fragment/DownloadListBaseFragment;", "<init>", "()V", "", "b1", "d1", "t1", "u1", "s1", "r1", "", "i1", "()Z", "haveBatteryPermission", "isEnableMember", "l1", "(ZZ)V", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "data", "v1", "(Ljava/util/List;)V", "Z0", "item", "Landroid/view/View;", "view", "", "position", "p1", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "downloadBean", "q1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "o1", "n1", "h1", "(Lcom/transsion/baselib/db/download/DownloadBean;)Z", "initViewData", "initViewModel", "initListener", "Lcom/transsnet/downloader/adapter/k;", "adapter", "o0", "(Lcom/transsnet/downloader/adapter/k;)V", "B0", "(Lcom/transsnet/downloader/adapter/k;Landroid/view/View;I)V", "A0", "C0", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "getPageName", "()Ljava/lang/String;", "onDestroy", "Lpy/b1;", "d", "Lpy/b1;", "titleBinding", "Landroid/os/Handler;", "e", "Lkotlin/Lazy;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "f", "I", "downloadingCount", "g", "Ljava/lang/String;", "premiumProTipTraceId", "Lcom/transsnet/downloader/manager/g;", "h", "Y0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsion/room/api/IAudioApi;", "i", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "j", "getMFloatApi", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Ljj/a;", "k", "X0", "()Ljj/a;", "audioDao", "com/transsnet/downloader/fragment/DownloadingListFragment$b", "l", "Lcom/transsnet/downloader/fragment/DownloadingListFragment$b;", "downloadListener", "m", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadingListFragment extends DownloadListBaseFragment {

    /* renamed from: m  reason: collision with root package name */
    public static final a f71115m = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private b1 f71116d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f71117e = LazyKt.b(new v5());

    /* renamed from: f  reason: collision with root package name */
    private int f71118f;

    /* renamed from: g  reason: collision with root package name */
    private String f71119g = "";

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f71120h = LazyKt.b(new w5());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f71121i = LazyKt.b(new x5());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f71122j = LazyKt.b(new y5());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f71123k = LazyKt.b(new z5());

    /* renamed from: l  reason: collision with root package name */
    private final b f71124l = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ny.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadingListFragment f71125a;

        b(DownloadingListFragment downloadingListFragment) {
            this.f71125a = downloadingListFragment;
        }

        /* access modifiers changed from: private */
        public static final void j(DownloadingListFragment downloadingListFragment) {
            downloadingListFragment.s0().H();
        }

        public void h(DownloadBean downloadBean, int i11) {
            List<Object> data;
            Intrinsics.h(downloadBean, "bean");
            if (i11 == 5) {
                a.C0299a aVar = lg.a.f27369a;
                String tag = this.f71125a.getTAG();
                String name = downloadBean.getName();
                String subjectId = downloadBean.getSubjectId();
                String resourceId = downloadBean.getResourceId();
                aVar.i(tag, "onRefresh,getList status=" + i11 + ",bean=" + name + " subjectId=" + subjectId + ",resourceId=" + resourceId, true);
                this.f71125a.getMHandler().postDelayed(new a6(this.f71125a), 500);
                return;
            }
            k r02 = this.f71125a.r0();
            int i12 = -1;
            if (r02 != null && (data = r02.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((DownloadBean) it.next()).getResourceId(), downloadBean.getResourceId())) {
                        i12 = i13;
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            if (i12 < 0) {
                a.C0299a aVar2 = lg.a.f27369a;
                String tag2 = this.f71125a.getTAG();
                String name2 = downloadBean.getName();
                String subjectId2 = downloadBean.getSubjectId();
                String resourceId2 = downloadBean.getResourceId();
                aVar2.i(tag2, "onRefresh position=" + i12 + ",status=" + i11 + ",bean=" + name2 + " subjectId=" + subjectId2 + ",resourceId=" + resourceId2, true);
                return;
            }
            k r03 = this.f71125a.r0();
            if (r03 != null) {
                r03.notifyItemChanged(i12, downloadBean);
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71126a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71126a = function1;
        }

        public final Function a() {
            return this.f71126a;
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
            this.f71126a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final jj.a V0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    /* access modifiers changed from: private */
    public static final g W0() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final jj.a X0() {
        return (jj.a) this.f71123k.getValue();
    }

    /* access modifiers changed from: private */
    public final g Y0() {
        return (g) this.f71120h.getValue();
    }

    private final void Z0() {
        p5 p5Var = new p5(this);
        String name = my.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, p5Var);
    }

    /* access modifiers changed from: private */
    public static final Unit a1(DownloadingListFragment downloadingListFragment, my.a aVar) {
        Intrinsics.h(aVar, "it");
        try {
            downloadingListFragment.s0().P();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    private final void b1() {
        boolean z10;
        GradientTextView gradientTextView;
        GradientTextView gradientTextView2;
        boolean z11;
        if (isAdded() && !isDetached() && !isRemoving()) {
            com.transsnet.downloader.util.d dVar = com.transsnet.downloader.util.d.f71896a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            boolean j11 = dVar.j(requireContext);
            int i11 = 0;
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.B();
            } else {
                z10 = false;
            }
            b1 b1Var = this.f71116d;
            if (!(b1Var == null || (gradientTextView2 = b1Var.f76343g) == null)) {
                if (z10 || !j11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    i11 = 8;
                }
                gradientTextView2.setVisibility(i11);
            }
            b1 b1Var2 = this.f71116d;
            if (b1Var2 != null && (gradientTextView = b1Var2.f76343g) != null) {
                gradientTextView.setOnClickListener(new u5(this, j11, z10));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(DownloadingListFragment downloadingListFragment, boolean z10, boolean z11, View view) {
        downloadingListFragment.l1(z10, z11);
    }

    private final void d1() {
        TextView textView;
        CardView cardView;
        b1 b1Var = this.f71116d;
        if (!(b1Var == null || (cardView = b1Var.f76339c) == null)) {
            cardView.setOnClickListener(new s5(this));
        }
        b1 b1Var2 = this.f71116d;
        if (!(b1Var2 == null || (textView = b1Var2.f76341e) == null)) {
            textView.setOnClickListener(new t5(this));
        }
        u1();
    }

    /* access modifiers changed from: private */
    public static final void e1(DownloadingListFragment downloadingListFragment, View view) {
        downloadingListFragment.r1();
        downloadingListFragment.t1();
    }

    /* access modifiers changed from: private */
    public static final void f1(DownloadingListFragment downloadingListFragment, View view) {
        downloadingListFragment.r1();
        downloadingListFragment.t1();
    }

    /* access modifiers changed from: private */
    public static final Unit g1(DownloadingListFragment downloadingListFragment, List list) {
        if (list == null) {
            list = CollectionsKt.l();
        }
        downloadingListFragment.f71118f = list.size();
        downloadingListFragment.u1();
        if (list.isEmpty()) {
            return Unit.f74408a;
        }
        downloadingListFragment.v1(list);
        downloadingListFragment.D0(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f71121i.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi getMFloatApi() {
        return (IFloatingApi) this.f71122j.getValue();
    }

    /* access modifiers changed from: private */
    public final Handler getMHandler() {
        return (Handler) this.f71117e.getValue();
    }

    private final boolean h1(DownloadBean downloadBean) {
        long j11;
        long j12;
        String rootPath = downloadBean.getRootPath();
        if (rootPath == null || rootPath.length() <= 0) {
            j11 = w.a();
        } else {
            try {
                j11 = n.j(downloadBean.getRootPath());
            } catch (Throwable unused) {
                return false;
            }
        }
        Long size = downloadBean.getSize();
        if (size != null) {
            j12 = size.longValue();
        } else {
            j12 = 0;
        }
        if (j12 - downloadBean.getProgress() < j11) {
            return false;
        }
        uh.b.f35468a.d(R$string.insufficient_storage_available);
        return true;
    }

    private final boolean i1() {
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            return iPremiumApi.u();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final IAudioApi j1() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi k1() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    private final void l1(boolean z10, boolean z11) {
        DownloadTaskControlManagerDialog downloadTaskControlManagerDialog = new DownloadTaskControlManagerDialog(z10, z11);
        downloadTaskControlManagerDialog.s0(new q5(this));
        downloadTaskControlManagerDialog.k0(com.blankj.utilcode.util.a.b(), "DownloadTaskControlManagerDialog");
        IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0]);
        if (iInterceptReportApi != null) {
            iInterceptReportApi.b();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m1(DownloadingListFragment downloadingListFragment) {
        downloadingListFragment.b1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Handler mHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    private final void n1(DownloadBean downloadBean, View view, int i11) {
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        PopupManager popupManager = new PopupManager(i11, downloadBean);
        popupManager.J(view, 2);
        popupManager.B(new c());
    }

    private final void o1(DownloadBean downloadBean) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadingListFragment$openAudio$1(this, downloadBean, (Continuation<? super DownloadingListFragment$openAudio$1>) null), 3, (Object) null);
    }

    private final void p1(DownloadBean downloadBean, View view, int i11) {
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        if (downloadBean.isVideo()) {
            q1(downloadBean);
        } else {
            o1(downloadBean);
        }
    }

    private final void q1(DownloadBean downloadBean) {
        Context context;
        AppCompatActivity appCompatActivity;
        Context context2;
        AppCompatActivity appCompatActivity2;
        Collection collection;
        String postId;
        if (downloadBean.isShotTV()) {
            Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", downloadBean.getSubjectId()).F("ep", downloadBean.getEp()).K("ops", downloadBean.getOps()).G("ms", downloadBean.getReadProgress()), getContext(), (bg.c) null, 2, (Object) null);
        } else if (downloadBean.isShorts()) {
            View view = getView();
            if (view != null) {
                context2 = view.getContext();
            } else {
                context2 = null;
            }
            if (context2 instanceof AppCompatActivity) {
                appCompatActivity2 = (AppCompatActivity) context2;
            } else {
                appCompatActivity2 = null;
            }
            if (appCompatActivity2 != null) {
                List list = (List) s0().O().f();
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object next : list) {
                        DownloadBean downloadBean2 = (DownloadBean) next;
                        if (!(!downloadBean2.isShorts() || (postId = downloadBean2.getPostId()) == null || postId.length() == 0)) {
                            arrayList.add(next);
                        }
                    }
                    List I0 = CollectionsKt.I0(arrayList, new DownloadingListFragment$openVideo$$inlined$sortedByDescending$1());
                    if (I0 != null) {
                        Iterable<DownloadBean> iterable = I0;
                        collection = new ArrayList(CollectionsKt.v(iterable, 10));
                        for (DownloadBean l11 : iterable) {
                            collection.add(DownloadUtil.f2283a.l(l11));
                        }
                        Navigator.x(TheRouter.c("/post/detailVideo").K("id", downloadBean.getPostId()).K(WebConstants.PAGE_FROM, "download_list").z("video_load_more", true).J("downloaded_shorts_list", new ArrayList(collection)).z("prioritize_downloaded", true), appCompatActivity2, (bg.c) null, 2, (Object) null);
                    }
                }
                collection = CollectionsKt.l();
                Navigator.x(TheRouter.c("/post/detailVideo").K("id", downloadBean.getPostId()).K(WebConstants.PAGE_FROM, "download_list").z("video_load_more", true).J("downloaded_shorts_list", new ArrayList(collection)).z("prioritize_downloaded", true), appCompatActivity2, (bg.c) null, 2, (Object) null);
            }
        } else {
            Y0().k(downloadBean);
            String h11 = Y0().h(downloadBean);
            q.a("proxyUrl = " + h11);
            View view2 = getView();
            if (view2 != null) {
                context = view2.getContext();
            } else {
                context = null;
            }
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                Navigator.x(TheRouter.c("/video/detail").K("extra_local_path", downloadBean.getPath()).K("extra_url", downloadBean.getUrl()).K("extra_proxy_url", h11).K("extra_resource_id", downloadBean.getResourceId()).K("extra_subject_id", downloadBean.getSubjectId()).K("extra_name", downloadBean.getName()).K("extra_post_id", downloadBean.getPostId()).z("extra_completed", false).z("extra_is_series", downloadBean.isSeries()).K("extra_page_from", DownloadPageType.DOWNLOAD.getPageName()).F("extra_height", downloadBean.getVideoHeight()).F("extra_width", downloadBean.getVideoWidth()), appCompatActivity, (bg.c) null, 2, (Object) null);
            }
        }
    }

    private final void r1() {
        f.f52521a.f(DownloadPageType.DOWNLOAD.getPageName(), "downloads/vip_banner", this.f71119g, "", 2);
    }

    private final void s1() {
        this.f71119g = ti.n.f63665a.b();
        f.f52521a.h(DownloadPageType.DOWNLOAD.getPageName(), "downloads/vip_banner", this.f71119g, "", 2);
    }

    private final void t1() {
        Context context = getContext();
        if (context != null) {
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                IPremiumApi.a.b(iPremiumApi, context, new e(this), (Function0) null, "downloadpage", this.f71119g, "downloads/vip_banner", "", 4, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void u1() {
        boolean z10;
        boolean z11;
        CardView cardView;
        boolean z12 = true;
        int i11 = 0;
        if (this.f71118f <= 0 || i1()) {
            z10 = false;
        } else {
            z10 = true;
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z11 = iMemberApi.f();
        } else {
            z11 = false;
        }
        b1 b1Var = this.f71116d;
        if (!(b1Var == null || (cardView = b1Var.f76339c) == null)) {
            if (!z10 || !z11) {
                z12 = false;
            }
            if (!z12) {
                i11 = 8;
            }
            cardView.setVisibility(i11);
        }
        if (z10 && z11) {
            s1();
        }
    }

    private final void v1(List list) {
        AppCompatTextView appCompatTextView;
        b1 b1Var = this.f71116d;
        if (b1Var != null && (appCompatTextView = b1Var.f76342f) != null) {
            appCompatTextView.setText(Utils.a().getString(com.transsnet.downloader.R$string.downloading_title_count, new Object[]{Integer.valueOf(list.size())}));
        }
    }

    public void A0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadBean downloadBean = (DownloadBean) kVar.getItem(i11);
        int id2 = view.getId();
        if (id2 == R$id.iv_more) {
            n1(downloadBean, view, i11);
        } else if (id2 == R$id.iv_cover) {
            p1(downloadBean, view, i11);
        }
    }

    public void B0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadBean downloadBean = (DownloadBean) kVar.getItem(i11);
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        int status = downloadBean.getStatus();
        if (status == 1 || status == 2 || status == 3) {
            Y0().G(downloadBean);
        } else if (!h1(downloadBean)) {
            g.a.a(Y0(), downloadBean, false, 2, (Object) null);
        }
    }

    public void C0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        n1((DownloadBean) kVar.getItem(i11), view, i11);
    }

    public String getPageName() {
        return "";
    }

    public void initListener() {
        super.initListener();
        Y0().e(this.f71124l);
        Z0();
    }

    public void initViewData() {
        LinearLayout linearLayout;
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_downloading_title, (ViewGroup) null);
        this.f71116d = b1.a(inflate);
        v vVar = (v) getMViewBinding();
        if (!(vVar == null || (linearLayout = vVar.f76660d) == null)) {
            linearLayout.addView(inflate, 0);
        }
        super.initViewData();
        b1();
        d1();
    }

    public void initViewModel() {
        super.initViewModel();
        s0().Q().j(this, new d(new r5(this)));
    }

    public hj.b newLogViewConfig() {
        return null;
    }

    public void o0(k kVar) {
        Intrinsics.h(kVar, "adapter");
        kVar.l(R$id.iv_more, R$id.iv_cover);
    }

    public void onDestroy() {
        super.onDestroy();
        getMHandler().removeCallbacksAndMessages((Object) null);
        Y0().x(this.f71124l);
    }

    /* compiled from: source */
    public static final class c implements u0.b {
        c() {
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }

        public void a(int i11, int i12) {
        }
    }

    /* compiled from: source */
    public static final class e implements zm.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadingListFragment f71127a;

        e(DownloadingListFragment downloadingListFragment) {
            this.f71127a = downloadingListFragment;
        }

        public void b() {
            this.f71127a.u1();
        }

        public void a(Integer num, String str) {
        }
    }
}
