package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.os.d;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import my.g;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J'\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010'\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCCollectionDownloadedListFragment;", "Lcom/transsnet/downloader/ugc/fragment/UGCStaggeredListBaseFragment;", "<init>", "()V", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "", "u1", "(Ljava/util/List;)V", "t1", "G0", "loadData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewModel", "Lcom/transsnet/downloader/ugc/adapter/c;", "item", "Landroid/view/View;", "view", "", "position", "U0", "(Lcom/transsnet/downloader/ugc/adapter/c;Landroid/view/View;I)V", "bean", "S0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "", "E0", "()Ljava/lang/String;", "l", "Ljava/lang/String;", "collectionId", "m", "subjectId", "n", "I", "parentPosition", "o", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCCollectionDownloadedListFragment extends UGCStaggeredListBaseFragment {

    /* renamed from: o  reason: collision with root package name */
    public static final a f71657o = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private String f71658l;

    /* renamed from: m  reason: collision with root package name */
    private String f71659m;

    /* renamed from: n  reason: collision with root package name */
    private int f71660n = -1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCCollectionDownloadedListFragment a(String str, String str2, int i11) {
            UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment = new UGCCollectionDownloadedListFragment();
            uGCCollectionDownloadedListFragment.setArguments(d.b(TuplesKt.a("collection_id", str), TuplesKt.a("subject_id", str2), TuplesKt.a("extra_parent_position", Integer.valueOf(i11))));
            return uGCCollectionDownloadedListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCCollectionDownloadedListFragment f71661a;

        b(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment) {
            this.f71661a = uGCCollectionDownloadedListFragment;
        }

        public void a(int i11, int i12) {
            if (i12 == 4) {
                this.f71661a.loadData();
            }
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71662a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71662a = function1;
        }

        public final Function a() {
            return this.f71662a;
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
            this.f71662a.invoke(obj);
        }
    }

    private final void G0() {
        c cVar = new c(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = my.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, cVar);
        d dVar = new d(this);
        String name2 = g.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, dVar);
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        String str = this.f71658l;
        if (str != null) {
            x0().m0(str);
            return;
        }
        String str2 = this.f71659m;
        if (str2 != null) {
            x0().n0(str2);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit p1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, my.a aVar) {
        Intrinsics.h(aVar, "it");
        try {
            uGCCollectionDownloadedListFragment.loadData();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, g gVar) {
        List<Object> data;
        Intrinsics.h(gVar, NotificationCompat.CATEGORY_EVENT);
        try {
            UGCDownloadStaggeredAdapter D0 = uGCCollectionDownloadedListFragment.D0();
            int i11 = -1;
            if (D0 != null && (data = D0.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.transsnet.downloader.ugc.adapter.c cVar = (com.transsnet.downloader.ugc.adapter.c) it.next();
                    if ((cVar instanceof c.b) && Intrinsics.c(((c.b) cVar).b().getUgcVideoCollectionId(), gVar.a()) && Intrinsics.c(((c.b) cVar).b().getUgcVideoId(), gVar.c())) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (i11 >= 0) {
                uGCCollectionDownloadedListFragment.g1(i11, gVar.b());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment, List list) {
        uGCCollectionDownloadedListFragment.u1(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s1(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment) {
        Navigator.x(TheRouter.c("/download/transfer"), uGCCollectionDownloadedListFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void t1() {
        /*
            r20 = this;
            com.transsnet.downloader.viewmodel.DownloadViewModel r0 = r20.x0()
            androidx.lifecycle.b0 r0 = r0.I()
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0019
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x001d
        L_0x0019:
            r0 = r20
            goto L_0x008f
        L_0x001d:
            android.content.Context r1 = r20.getContext()
            boolean r2 = r1 instanceof androidx.fragment.app.FragmentActivity
            r3 = 0
            if (r2 == 0) goto L_0x002a
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            r5 = r1
            goto L_0x002b
        L_0x002a:
            r5 = r3
        L_0x002b:
            if (r5 == 0) goto L_0x0039
            boolean r1 = r5.isFinishing()
            if (r1 != 0) goto L_0x0039
            boolean r1 = r5.isDestroyed()
            if (r1 == 0) goto L_0x003c
        L_0x0039:
            r0 = r20
            goto L_0x008f
        L_0x003c:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0042:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0058
            java.lang.Object r1 = r0.next()
            r2 = r1
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            int r2 = r2.getStatus()
            r4 = 14
            if (r2 == r4) goto L_0x0042
            r3 = r1
        L_0x0058:
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            if (r3 != 0) goto L_0x005d
            return
        L_0x005d:
            r0 = r20
            java.lang.String r6 = r0.f71658l
            if (r6 == 0) goto L_0x008f
            java.lang.String r1 = r3.getUgcVideoCollectionName()
            if (r1 != 0) goto L_0x006b
            java.lang.String r1 = ""
        L_0x006b:
            r8 = r1
            java.lang.String r9 = r3.getUgcVideoType()
            com.transsnet.downloader.DownloadManagerApi$a r1 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r4 = r1.a()
            java.lang.String r11 = r3.getOps()
            java.lang.String r12 = r3.getSubjectId()
            r18 = 7940(0x1f04, float:1.1126E-41)
            r19 = 0
            r7 = 0
            java.lang.String r10 = "/download/ugc_collection_list"
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            com.transsnet.downloader.DownloadManagerApi.g0(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment.t1():void");
    }

    private final void u1(List list) {
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            arrayList.add(c.d.f71598a);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (downloadBean.getStatus() == 14) {
                    arrayList.add(new c.a(downloadBean));
                } else {
                    arrayList.add(new c.b(downloadBean));
                }
            }
        }
        UGCDownloadStaggeredAdapter D0 = D0();
        if (D0 != null) {
            D0.n1(arrayList);
        }
    }

    public String E0() {
        return DownloadPageType.DOWNLOAD.getPageName();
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
        popupManager.C(new b(this));
        popupManager.B(new b(this));
    }

    /* access modifiers changed from: protected */
    public void U0(com.transsnet.downloader.ugc.adapter.c cVar, View view, int i11) {
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (cVar instanceof c.a) {
            t1();
        } else {
            super.U0(cVar, view, i11);
        }
    }

    public void initViewModel() {
        super.initViewModel();
        x0().I().j(this, new c(new a(this)));
        G0();
        loadData();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c1("ugc_sub");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71658l = arguments.getString("collection_id");
            this.f71659m = arguments.getString("subject_id");
            this.f71660n = arguments.getInt("extra_parent_position", -1);
        }
    }
}
