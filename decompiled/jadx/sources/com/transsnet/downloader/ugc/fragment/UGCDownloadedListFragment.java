package com.transsnet.downloader.ugc.fragment;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.core.os.d;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import my.g;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedListFragment;", "Lcom/transsnet/downloader/ugc/fragment/UGCStaggeredListBaseFragment;", "<init>", "()V", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "", "w1", "(Ljava/util/List;)V", "q1", "", "tabTitle", "p1", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "receiveArguments", "initViewModel", "initListener", "bean", "Landroid/view/View;", "view", "", "position", "S0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "E0", "()Ljava/lang/String;", "l", "Ljava/lang/String;", "tabTitleArg", "m", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCDownloadedListFragment extends UGCStaggeredListBaseFragment {

    /* renamed from: m  reason: collision with root package name */
    public static final a f71704m = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private String f71705l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCDownloadedListFragment a(String str) {
            Intrinsics.h(str, "tabTitle");
            UGCDownloadedListFragment uGCDownloadedListFragment = new UGCDownloadedListFragment();
            uGCDownloadedListFragment.setArguments(d.b(TuplesKt.a("arg_tab_title", str)));
            return uGCDownloadedListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadedListFragment f71706a;

        b(UGCDownloadedListFragment uGCDownloadedListFragment) {
            this.f71706a = uGCDownloadedListFragment;
        }

        public void a(int i11, int i12) {
            if (i12 == 4) {
                DownloadViewModel.N(this.f71706a.x0(), false, 1, (Object) null);
            }
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71707a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71707a = function1;
        }

        public final Function a() {
            return this.f71707a;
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
            this.f71707a.invoke(obj);
        }
    }

    private final String p1(String str) {
        Application a11 = Utils.a();
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_video))) {
            return "video";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_music))) {
            return "music";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_education))) {
            return "education";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_short_tv))) {
            return "short_tv";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_sport))) {
            return "sport";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_room))) {
            return PlaceTypes.ROOM;
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_novel))) {
            return "novel";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_live))) {
            return "live";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_kids))) {
            return "kids";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_recreation))) {
            return "recreation";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_movie))) {
            return "movie";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_tv))) {
            return "tv";
        }
        if (Intrinsics.c(str, a11.getString(R$string.ugc_tab_post))) {
            return "post";
        }
        if (Intrinsics.c(str, "TAB_ALL")) {
            return IntegrationConstants.NAVIGATION_BAR_ALL_ACTION;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        return StringsKt.Q(lowerCase, " ", "_", false, 4, (Object) null);
    }

    private final void q1() {
        w wVar = new w(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = my.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, wVar);
        x xVar = new x(this);
        String name2 = g.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, xVar);
    }

    /* access modifiers changed from: private */
    public static final Unit r1(UGCDownloadedListFragment uGCDownloadedListFragment, my.a aVar) {
        Intrinsics.h(aVar, "it");
        try {
            DownloadViewModel.N(uGCDownloadedListFragment.x0(), false, 1, (Object) null);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0052 A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0071 A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007f A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0086 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit s1(com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment r9, my.g r10) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0030 }
            r0.<init>()     // Catch:{ all -> 0x0030 }
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r9.D0()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0088
            java.util.List r1 = r1.getData()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0088
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x0030 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0030 }
            r2 = 0
            r3 = r2
        L_0x001e:
            boolean r4 = r1.hasNext()     // Catch:{ all -> 0x0030 }
            if (r4 == 0) goto L_0x0088
            java.lang.Object r4 = r1.next()     // Catch:{ all -> 0x0030 }
            int r5 = r3 + 1
            if (r3 >= 0) goto L_0x0033
            kotlin.collections.CollectionsKt.u()     // Catch:{ all -> 0x0030 }
            goto L_0x0033
        L_0x0030:
            r9 = move-exception
            goto L_0x00a4
        L_0x0033:
            com.transsnet.downloader.ugc.adapter.c r4 = (com.transsnet.downloader.ugc.adapter.c) r4     // Catch:{ all -> 0x0030 }
            boolean r6 = r4 instanceof com.transsnet.downloader.ugc.adapter.c.b     // Catch:{ all -> 0x0030 }
            if (r6 == 0) goto L_0x0086
            com.transsnet.downloader.ugc.adapter.c$b r4 = (com.transsnet.downloader.ugc.adapter.c.b) r4     // Catch:{ all -> 0x0030 }
            com.transsion.baselib.db.download.DownloadBean r4 = r4.b()     // Catch:{ all -> 0x0030 }
            java.lang.String r6 = r4.getUgcVideoCollectionId()     // Catch:{ all -> 0x0030 }
            r7 = 1
            if (r6 == 0) goto L_0x004f
            int r6 = r6.length()     // Catch:{ all -> 0x0030 }
            if (r6 != 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r6 = r2
            goto L_0x0050
        L_0x004f:
            r6 = r7
        L_0x0050:
            if (r6 != 0) goto L_0x0071
            java.lang.String r6 = r4.getUgcVideoCollectionId()     // Catch:{ all -> 0x0030 }
            java.lang.String r8 = r10.a()     // Catch:{ all -> 0x0030 }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r8)     // Catch:{ all -> 0x0030 }
            if (r6 == 0) goto L_0x006f
            java.lang.String r4 = r4.getUgcVideoId()     // Catch:{ all -> 0x0030 }
            java.lang.String r6 = r10.c()     // Catch:{ all -> 0x0030 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r6)     // Catch:{ all -> 0x0030 }
            if (r4 == 0) goto L_0x006f
            goto L_0x007d
        L_0x006f:
            r7 = r2
            goto L_0x007d
        L_0x0071:
            java.lang.String r4 = r4.getUgcVideoId()     // Catch:{ all -> 0x0030 }
            java.lang.String r6 = r10.c()     // Catch:{ all -> 0x0030 }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r4, r6)     // Catch:{ all -> 0x0030 }
        L_0x007d:
            if (r7 == 0) goto L_0x0086
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0030 }
            r0.add(r3)     // Catch:{ all -> 0x0030 }
        L_0x0086:
            r3 = r5
            goto L_0x001e
        L_0x0088:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0030 }
        L_0x008c:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x00a7
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0030 }
            java.lang.Number r1 = (java.lang.Number) r1     // Catch:{ all -> 0x0030 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0030 }
            long r2 = r10.b()     // Catch:{ all -> 0x0030 }
            r9.g1(r1, r2)     // Catch:{ all -> 0x0030 }
            goto L_0x008c
        L_0x00a4:
            r9.printStackTrace()
        L_0x00a7:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment.s1(com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment, my.g):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit t1(UGCDownloadedListFragment uGCDownloadedListFragment, Map map) {
        List list;
        Collection values;
        if (Intrinsics.c(uGCDownloadedListFragment.f71705l, "TAB_ALL")) {
            if (map == null || (values = map.values()) == null || (list = CollectionsKt.x(values)) == null) {
                list = CollectionsKt.l();
            }
        } else if (map == null || (list = (List) map.get(uGCDownloadedListFragment.f71705l)) == null) {
            list = CollectionsKt.l();
        }
        if (list.size() > 3) {
            list = list.subList(0, 3);
        }
        uGCDownloadedListFragment.w1(list);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.util.List} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit u1(com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment r2, java.util.Map r3) {
        /*
            java.lang.String r0 = r2.f71705l
            java.lang.String r1 = "TAB_ALL"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            r1 = 0
            if (r0 == 0) goto L_0x001a
            if (r3 == 0) goto L_0x0025
            java.util.Collection r3 = r3.values()
            if (r3 == 0) goto L_0x0025
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r1 = kotlin.collections.CollectionsKt.x(r3)
            goto L_0x0025
        L_0x001a:
            if (r3 == 0) goto L_0x0025
            java.lang.String r0 = r2.f71705l
            java.lang.Object r3 = r3.get(r0)
            r1 = r3
            java.util.List r1 = (java.util.List) r1
        L_0x0025:
            r2.w1(r1)
            kotlin.Unit r2 = kotlin.Unit.f74408a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment.u1(com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment, java.util.Map):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit v1(UGCDownloadedListFragment uGCDownloadedListFragment) {
        Navigator.x(TheRouter.c("/download/transfer"), uGCDownloadedListFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final void w1(List list) {
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            arrayList.add(c.d.f71598a);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new c.b((DownloadBean) it.next()));
            }
        }
        a1(arrayList);
        UGCDownloadStaggeredAdapter D0 = D0();
        if (D0 != null) {
            D0.n1(arrayList);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig == null || !logViewConfig.i()) {
            u0();
            hj.b logViewConfig2 = getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
        }
        b1();
    }

    public String E0() {
        String str;
        String str2;
        if (Intrinsics.c(C0(), "ugc_sub")) {
            str = "/download/ugc_my_downloaded";
        } else {
            str = "/download/ugc_downloaded";
        }
        String str3 = this.f71705l;
        if (str3 == null || (str2 = p1(str3)) == null) {
            str2 = "";
        }
        if (str2.length() <= 0) {
            return str;
        }
        return str + "_" + str2;
    }

    public void S0(DownloadBean downloadBean, View view, int i11) {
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
        PopupManager popupManager = new PopupManager(i11, downloadBean);
        popupManager.J(view, 1);
        popupManager.C(new y(this));
        popupManager.B(new b(this));
    }

    public void initListener() {
        super.initListener();
        q1();
    }

    public void initViewModel() {
        super.initViewModel();
        String C0 = C0();
        if (Intrinsics.c(C0, "ugc_home")) {
            x0().L().j(this, new c(new u(this)));
        } else if (Intrinsics.c(C0, "ugc_sub")) {
            x0().L().j(this, new c(new v(this)));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71705l = arguments.getString("arg_tab_title");
        }
    }

    public void receiveArguments() {
        super.receiveArguments();
    }
}
