package com.transsnet.downloader.ugc.fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.w;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.internal.http2.Settings;

@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0007*\u0001*\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J'\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J'\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u0016J'\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCDownloadingListFragment;", "Lcom/transsnet/downloader/ugc/fragment/UGCStaggeredListBaseFragment;", "<init>", "()V", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "", "w1", "(Ljava/util/List;)V", "s1", "downloadBean", "", "v1", "(Lcom/transsion/baselib/db/download/DownloadBean;)Z", "initViewModel", "bean", "Landroid/view/View;", "view", "", "position", "R0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "", "E0", "()Ljava/lang/String;", "initListener", "item", "S0", "Y0", "onDestroy", "Landroid/os/Handler;", "l", "Lkotlin/Lazy;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "Lcom/transsnet/downloader/manager/g;", "m", "r1", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "com/transsnet/downloader/ugc/fragment/UGCDownloadingListFragment$b", "n", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadingListFragment$b;", "downloadListener", "o", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCDownloadingListFragment extends UGCStaggeredListBaseFragment {

    /* renamed from: o  reason: collision with root package name */
    public static final a f71714o = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f71715l = LazyKt.b(new b0());

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f71716m = LazyKt.b(new c0());

    /* renamed from: n  reason: collision with root package name */
    private final b f71717n = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCDownloadingListFragment a() {
            return new UGCDownloadingListFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ny.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadingListFragment f71718a;

        b(UGCDownloadingListFragment uGCDownloadingListFragment) {
            this.f71718a = uGCDownloadingListFragment;
        }

        /* access modifiers changed from: private */
        public static final void j(UGCDownloadingListFragment uGCDownloadingListFragment) {
            uGCDownloadingListFragment.x0().H();
        }

        public void h(DownloadBean downloadBean, int i11) {
            com.transsnet.downloader.ugc.adapter.c cVar;
            List<Object> data;
            List<Object> data2;
            Intrinsics.h(downloadBean, "bean");
            if (i11 == 5) {
                a.C0299a.f(lg.a.f27369a, this.f71718a.getTAG(), "onRefresh completed -> refresh all", false, 4, (Object) null);
                this.f71718a.getMHandler().postDelayed(new f0(this.f71718a), 500);
                return;
            }
            UGCDownloadStaggeredAdapter D0 = this.f71718a.D0();
            int i12 = -1;
            if (D0 != null && (data2 = D0.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.transsnet.downloader.ugc.adapter.c cVar2 = (com.transsnet.downloader.ugc.adapter.c) it.next();
                    if ((cVar2 instanceof c.C0772c) && Intrinsics.c(((c.C0772c) cVar2).b().getResourceId(), downloadBean.getResourceId())) {
                        i12 = i13;
                        break;
                    }
                    i13++;
                }
            }
            if (i12 >= 0) {
                UGCDownloadStaggeredAdapter D02 = this.f71718a.D0();
                c.C0772c cVar3 = null;
                if (D02 != null) {
                    cVar = (com.transsnet.downloader.ugc.adapter.c) D02.getItem(i12);
                } else {
                    cVar = null;
                }
                if (cVar instanceof c.C0772c) {
                    cVar3 = (c.C0772c) cVar;
                }
                if (cVar3 != null) {
                    c.C0772c a11 = cVar3.a(downloadBean);
                    UGCDownloadStaggeredAdapter D03 = this.f71718a.D0();
                    if (!(D03 == null || (data = D03.getData()) == null)) {
                        com.transsnet.downloader.ugc.adapter.c cVar4 = (com.transsnet.downloader.ugc.adapter.c) data.set(i12, a11);
                    }
                    UGCDownloadStaggeredAdapter D04 = this.f71718a.D0();
                    if (D04 != null) {
                        D04.notifyItemChanged(i12, downloadBean);
                    }
                }
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71719a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71719a = function1;
        }

        public final Function a() {
            return this.f71719a;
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
            this.f71719a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final Handler getMHandler() {
        return (Handler) this.f71715l.getValue();
    }

    /* access modifiers changed from: private */
    public static final Handler mHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final g q1() {
        return p.f71502a.a(Utils.a());
    }

    private final g r1() {
        return (g) this.f71716m.getValue();
    }

    private final void s1() {
        a0 a0Var = new a0(this);
        String name = my.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, a0Var);
    }

    /* access modifiers changed from: private */
    public static final Unit t1(UGCDownloadingListFragment uGCDownloadingListFragment, my.a aVar) {
        Intrinsics.h(aVar, "it");
        try {
            uGCDownloadingListFragment.x0().P();
        } catch (Throwable unused) {
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u1(UGCDownloadingListFragment uGCDownloadingListFragment, List list) {
        uGCDownloadingListFragment.w1(list);
        return Unit.f74408a;
    }

    private final boolean v1(DownloadBean downloadBean) {
        long j11;
        long j12;
        String rootPath = downloadBean.getRootPath();
        if (rootPath == null || rootPath.length() == 0) {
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

    private final void w1(List list) {
        List list2;
        String str;
        List<Object> data;
        UGCDownloadStaggeredAdapter D0 = D0();
        if (D0 == null || (data = D0.getData()) == null || (list2 = CollectionsKt.U0(data)) == null) {
            list2 = new ArrayList();
        }
        CollectionsKt.I(list2, new e0());
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            String C0 = C0();
            if (Intrinsics.c(C0, "ugc_home")) {
                if (list.size() <= 3) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new c.C0772c((DownloadBean) it.next()));
                    }
                } else {
                    Iterable iterable = list;
                    List<DownloadBean> K0 = CollectionsKt.K0(iterable, 3);
                    List d02 = CollectionsKt.d0(iterable, 3);
                    DownloadBean downloadBean = (DownloadBean) CollectionsKt.l0(d02, 0);
                    if (downloadBean != null) {
                        str = downloadBean.getCover();
                    } else {
                        str = null;
                    }
                    DownloadBean downloadBean2 = new DownloadBean("moreBean", "moreBean", "", str, 0L, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                    downloadBean2.setMore(true);
                    downloadBean2.setCount(d02.size());
                    downloadBean2.getSeriesList().clear();
                    downloadBean2.getSeriesList().addAll(CollectionsKt.K0(d02, 2));
                    a.C0299a.f(lg.a.f27369a, getTAG(), "updateDownloadingList: hasMore:true, modeArg:MODE_UGC_HOME", false, 4, (Object) null);
                    for (DownloadBean cVar : K0) {
                        arrayList.add(new c.C0772c(cVar));
                    }
                    arrayList.add(new c.C0772c(downloadBean2));
                }
            } else if (Intrinsics.c(C0, "ugc_sub")) {
                a.C0299a.f(lg.a.f27369a, getTAG(), "updateDownloadingList,  modeArg:MODE_UGC_SUB", false, 4, (Object) null);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new c.C0772c((DownloadBean) it2.next()));
                }
            }
        }
        a1(list2);
        if (arrayList.isEmpty() && list2.isEmpty()) {
            list2.add(c.d.f71598a);
        }
        list2.addAll(0, arrayList);
        UGCDownloadStaggeredAdapter D02 = D0();
        if (D02 != null) {
            D02.n1(list2);
        }
        b1();
    }

    /* access modifiers changed from: private */
    public static final boolean x1(com.transsnet.downloader.ugc.adapter.c cVar) {
        Intrinsics.h(cVar, "it");
        return cVar instanceof c.C0772c;
    }

    public String E0() {
        if (Intrinsics.c(C0(), "ugc_sub")) {
            return "/download/ugc_my_downloading";
        }
        return "/download/ugc_downloading";
    }

    /* access modifiers changed from: protected */
    public void R0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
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
            r1().G(downloadBean);
        } else if (!v1(downloadBean)) {
            g.a.a(r1(), downloadBean, false, 2, (Object) null);
        }
    }

    public void S0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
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

    /* access modifiers changed from: protected */
    public void Y0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        DownloadBean q11 = a11.q(resourceId);
        if (q11 != null) {
            downloadBean = q11;
        }
        UGCDownloadOpenUtil.f71823a.r(view, getPageName(), i11, downloadBean);
    }

    public void initListener() {
        super.initListener();
        r1().e(this.f71717n);
        s1();
    }

    public void initViewModel() {
        super.initViewModel();
        x0().Q().j(this, new d(new d0(this)));
    }

    public void onDestroy() {
        super.onDestroy();
        getMHandler().removeCallbacksAndMessages((Object) null);
        r1().x(this.f71717n);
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
}
