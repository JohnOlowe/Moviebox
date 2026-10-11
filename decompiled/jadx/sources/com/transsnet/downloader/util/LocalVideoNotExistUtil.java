package com.transsnet.downloader.util;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.n0;
import my.b;
import my.e;

/* compiled from: source */
public final class LocalVideoNotExistUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final LocalVideoNotExistUtil f71876a = new LocalVideoNotExistUtil();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f71877b = LazyKt.b(new u());

    private LocalVideoNotExistUtil() {
    }

    /* access modifiers changed from: private */
    public final void k(Context context, String str, DownloadBean downloadBean, Function1 function1) {
        if (downloadBean == null) {
            downloadBean = DownloadEsHelper.f2194m.a().q(str);
        }
        if (downloadBean == null || downloadBean.getType() == 1) {
            function1.invoke((Object) null);
            return;
        }
        DownloadReDetectorMainDialog c11 = DownloadReDetectorMainDialog.f71001v.c();
        c11.k0(context, "download_anima");
        c11.A0(new w(downloadBean, function1));
    }

    /* access modifiers changed from: private */
    public static final Unit l(DownloadBean downloadBean, Function1 function1, b bVar) {
        Intrinsics.h(bVar, "it");
        downloadBean.setPath(DownloadUtil.f2283a.s(downloadBean));
        function1.invoke(downloadBean.getPath());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void m(String str, String str2, boolean z10, int i11, String str3) {
        DownloadBean q11 = DownloadEsHelper.f2194m.a().q(str);
        if (q11 != null) {
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "LocalVideoNotExistUtil", "3 delete, resourceId = " + str, false, 4, (Object) null);
            p.f71502a.a(Utils.a()).l(q11, new x(z10, i11));
            return;
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoNotExistUtil$delete$2(str, str2, z10, i11, str3, (Continuation<? super LocalVideoNotExistUtil$delete$2>) null), 3, (Object) null);
    }

    static /* synthetic */ void n(LocalVideoNotExistUtil localVideoNotExistUtil, String str, String str2, boolean z10, int i11, String str3, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            str3 = null;
        }
        localVideoNotExistUtil.m(str, str2, z10, i11, str3);
    }

    /* access modifiers changed from: private */
    public static final Unit o(boolean z10, int i11, boolean z11) {
        if (z10) {
            f71876a.u(i11);
        }
        DownloadRefreshEvent downloadRefreshEvent = new DownloadRefreshEvent("", "", false, false, 12, (DefaultConstructorMarker) null);
        String name = DownloadRefreshEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadRefreshEvent, 0);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void p(String str, String str2, boolean z10, int i11) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoNotExistUtil$download$1(str, str2, z10, i11, (Continuation<? super LocalVideoNotExistUtil$download$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final n0 q() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    /* access modifiers changed from: private */
    public final n0 r() {
        return (n0) f71877b.getValue();
    }

    /* access modifiers changed from: private */
    public final void s(Context context, String str, List list) {
        DownloadBean downloadBean;
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    downloadBean = null;
                    break;
                }
                downloadBean = (DownloadBean) it.next();
                if (downloadBean.getStatus() < 10) {
                    a.C0299a.f(a.f27369a, "LocalVideoNotExistUtil", "合集列表, 展示路径选择弹窗2", false, 4, (Object) null);
                    break;
                }
            }
            if (downloadBean != null) {
                f71876a.k(context, str, downloadBean, new v(list, str));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t(List list, String str, String str2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DownloadBean downloadBean = (DownloadBean) it.next();
            if (downloadBean.getStatus() < 10) {
                if (str2 != null && str2.length() > 0) {
                    downloadBean.setPath(DownloadUtil.f2283a.s(downloadBean));
                }
                a.C0299a aVar = a.f27369a;
                aVar.i("long_video_play", "剧集, 本地源文件不存在，开始重新下载, resourceId = " + str + ", path = " + str2, true);
                LocalVideoNotExistUtil localVideoNotExistUtil = f71876a;
                String resourceId = downloadBean.getResourceId();
                if (resourceId == null) {
                    resourceId = downloadBean.getUrl();
                }
                localVideoNotExistUtil.p(resourceId, downloadBean.getPath(), false, -1);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void u(int i11) {
        DownloadListManager a11;
        if (i11 >= 0) {
            DownloadListManager.a aVar = DownloadListManager.f2287m;
            DownloadBean downloadBean = (DownloadBean) aVar.a().K().f();
            if (downloadBean != null) {
                try {
                    List<DownloadBean> seriesList = downloadBean.getSeriesList();
                    if (seriesList != null) {
                        DownloadBean remove = seriesList.remove(i11);
                    }
                } catch (Throwable unused) {
                    a11 = DownloadListManager.f2287m.a();
                }
            }
            a11 = aVar.a();
            a11.K().n(downloadBean);
        }
    }

    private final void x(Context context, boolean z10, List list, String str, String str2, boolean z11, int i11) {
        LocalVideoEvent localVideoEvent = new LocalVideoEvent(str, 0, 0, false, true, 14, (DefaultConstructorMarker) null);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = LocalVideoEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name, localVideoEvent, 0);
        e eVar = new e(true, false);
        String name2 = e.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name2, eVar, 0);
        Context context2 = context;
        if (context2 instanceof Application) {
            context2 = l.f1671a.o();
        }
        Context context3 = context2;
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoNotExistUtil$showErrorDialog$1(context3, z10, str, list, str2, z11, i11, (Continuation<? super LocalVideoNotExistUtil$showErrorDialog$1>) null), 3, (Object) null);
    }

    public final void v(Context context, DownloadBean downloadBean, int i11) {
        boolean z10;
        Intrinsics.h(context, "context");
        Intrinsics.h(downloadBean, "bean");
        if (downloadBean.getStatus() == 10) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        List<DownloadBean> seriesList = downloadBean.getSeriesList();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        x(context, z11, seriesList, resourceId, downloadBean.getPath(), downloadBean.isSeries(), i11);
    }

    public final void w(Context context, String str, String str2, boolean z10, int i11) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "resourceId");
        x(context, false, (List) null, str, str2, z10, i11);
    }
}
