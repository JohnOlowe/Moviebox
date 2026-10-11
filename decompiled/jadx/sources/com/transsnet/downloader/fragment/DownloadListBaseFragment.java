package com.transsnet.downloader.fragment;

import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import hj.b;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import py.v;
import py.w;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u001f\u0010\u001c\u001a\u00020\u00052\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J'\u0010,\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b.\u0010-J'\u0010/\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\u000fH&¢\u0006\u0004\b0\u0010\u0011J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103R\u001a\u00107\u001a\u00020\u000f8\u0004X\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0011R$\u0010=\u001a\u0004\u0018\u00010$8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010'R\u001b\u0010A\u001a\u0002018DX\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u00103¨\u0006B"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadListBaseFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lpy/v;", "<init>", "()V", "", "u0", "Landroidx/fragment/app/Fragment;", "fragment", "p0", "(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment;", "Landroid/view/LayoutInflater;", "inflater", "t0", "(Landroid/view/LayoutInflater;)Lpy/v;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "initViewData", "initViewModel", "initListener", "retryLoadData", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "D0", "(Ljava/util/List;)V", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsnet/downloader/adapter/k;", "adapter", "o0", "(Lcom/transsnet/downloader/adapter/k;)V", "Landroid/view/View;", "view", "", "position", "B0", "(Lcom/transsnet/downloader/adapter/k;Landroid/view/View;I)V", "A0", "C0", "getPageName", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "q0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "a", "Ljava/lang/String;", "getTAG", "TAG", "b", "Lcom/transsnet/downloader/adapter/k;", "r0", "()Lcom/transsnet/downloader/adapter/k;", "setMAdapter", "mAdapter", "c", "Lkotlin/Lazy;", "s0", "mViewModel", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class DownloadListBaseFragment extends PageStatusFragment<v> {

    /* renamed from: a  reason: collision with root package name */
    private final String f70881a;

    /* renamed from: b  reason: collision with root package name */
    private k f70882b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f70883c = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new DownloadListBaseFragment$special$$inlined$activityViewModels$default$1(this), new DownloadListBaseFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(DownloadBean downloadBean, DownloadBean downloadBean2) {
            Intrinsics.h(downloadBean, "oldItem");
            Intrinsics.h(downloadBean2, "newItem");
            if (downloadBean.getStatus() == downloadBean2.getStatus() && downloadBean.getProgress() == downloadBean2.getProgress()) {
                return true;
            }
            return false;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(DownloadBean downloadBean, DownloadBean downloadBean2) {
            Intrinsics.h(downloadBean, "oldItem");
            Intrinsics.h(downloadBean2, "newItem");
            return Intrinsics.c(downloadBean.getResourceId(), downloadBean2.getResourceId());
        }
    }

    public DownloadListBaseFragment() {
        String simpleName = getClass().getSimpleName();
        this.f70881a = "DownloadList_" + simpleName;
    }

    private final Fragment p0(Fragment fragment) {
        for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof DownloadMainFragment) {
                return parentFragment;
            }
        }
        return null;
    }

    private final void u0() {
        c0 c0Var = new c0(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = LocalVideoEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, c0Var);
        d0 d0Var = new d0(this);
        String name2 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, d0Var);
    }

    /* access modifiers changed from: private */
    public static final Unit v0(DownloadListBaseFragment downloadListBaseFragment, LocalVideoEvent localVideoEvent) {
        List<Object> data;
        List<Object> data2;
        Intrinsics.h(localVideoEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            a.C0299a.f(lg.a.f27369a, "LocalVideo-d", "observeEvent resourceId:" + localVideoEvent.getResourceId() + ",readProgress: " + localVideoEvent.getReadProgress() + ", isSeries: " + localVideoEvent.isSeries(), false, 4, (Object) null);
            k kVar = downloadListBaseFragment.f70882b;
            int i11 = -1;
            int i12 = 0;
            if (kVar != null && (data2 = kVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((DownloadBean) it.next()).getResourceId(), localVideoEvent.getResourceId())) {
                        i11 = i13;
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            if (!localVideoEvent.isSeries() || !(downloadListBaseFragment instanceof DownloadedListFragment) || i11 >= 0) {
                if (i11 >= 0) {
                    k kVar2 = downloadListBaseFragment.f70882b;
                    if (kVar2 != null) {
                        i12 = kVar2.getItemCount();
                    }
                    if (i11 < i12) {
                        k kVar3 = downloadListBaseFragment.f70882b;
                        if (!(kVar3 == null || (data = kVar3.getData()) == null)) {
                            DownloadBean downloadBean = (DownloadBean) data.get(i11);
                            if (downloadBean != null) {
                                a.C0299a.f(lg.a.f27369a, "LocalVideo-d", "observeEvent index:" + i11 + ", " + downloadBean.getTotalTitleName(), false, 4, (Object) null);
                                if (localVideoEvent.getReadProgress() >= 0) {
                                    downloadBean.setReadProgress(localVideoEvent.getReadProgress());
                                }
                                if (localVideoEvent.getDuration() >= 0) {
                                    downloadBean.setDuration(Long.valueOf(localVideoEvent.getDuration()));
                                }
                                if (localVideoEvent.getRefreshItemAll()) {
                                    k kVar4 = downloadListBaseFragment.f70882b;
                                    if (kVar4 != null) {
                                        kVar4.notifyItemChanged(i11);
                                    }
                                } else {
                                    k kVar5 = downloadListBaseFragment.f70882b;
                                    if (kVar5 != null) {
                                        kVar5.notifyItemChanged(i11, downloadBean);
                                    }
                                }
                            }
                        }
                        return Unit.f74408a;
                    }
                }
                return Unit.f74408a;
            }
            DownloadViewModel.N(downloadListBaseFragment.s0(), false, 1, (Object) null);
            return Unit.f74408a;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit w0(com.transsnet.downloader.fragment.DownloadListBaseFragment r6, com.transsnet.flow.event.sync.event.DownloadRefreshEvent r7) {
        /*
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.String r0 = r7.getResourceId()
            if (r0 == 0) goto L_0x0090
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0013
            goto L_0x0090
        L_0x0013:
            java.lang.String r0 = r7.getSubjectId()
            r1 = 0
            r2 = -1
            if (r0 == 0) goto L_0x004f
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0022
            goto L_0x004f
        L_0x0022:
            com.transsnet.downloader.adapter.k r0 = r6.f70882b
            if (r0 == 0) goto L_0x004f
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x004f
            java.util.Iterator r0 = r0.iterator()
            r3 = r1
        L_0x0031:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x004f
            java.lang.Object r4 = r0.next()
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.String r4 = r4.getSubjectId()
            java.lang.String r5 = r7.getSubjectId()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x004c
            goto L_0x0050
        L_0x004c:
            int r3 = r3 + 1
            goto L_0x0031
        L_0x004f:
            r3 = r2
        L_0x0050:
            if (r3 < 0) goto L_0x005a
            com.transsnet.downloader.adapter.k r6 = r6.f70882b
            if (r6 == 0) goto L_0x0090
            r6.notifyItemChanged(r3)
            goto L_0x0090
        L_0x005a:
            com.transsnet.downloader.adapter.k r0 = r6.f70882b
            if (r0 == 0) goto L_0x0087
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x0087
            java.util.Iterator r0 = r0.iterator()
        L_0x0068:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0087
            java.lang.Object r3 = r0.next()
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            java.lang.String r3 = r3.getResourceId()
            java.lang.String r4 = r7.getResourceId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)
            if (r3 == 0) goto L_0x0084
            r2 = r1
            goto L_0x0087
        L_0x0084:
            int r1 = r1 + 1
            goto L_0x0068
        L_0x0087:
            if (r2 < 0) goto L_0x0090
            com.transsnet.downloader.adapter.k r6 = r6.f70882b
            if (r6 == 0) goto L_0x0090
            r6.notifyItemChanged(r2)
        L_0x0090:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadListBaseFragment.w0(com.transsnet.downloader.fragment.DownloadListBaseFragment, com.transsnet.flow.event.sync.event.DownloadRefreshEvent):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final void x0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c.f52699a.a(view.getId(), 1000)) {
            downloadListBaseFragment.B0((k) baseQuickAdapter, view, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c.f52699a.a(view.getId(), 1000)) {
            downloadListBaseFragment.A0((k) baseQuickAdapter, view, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean z0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (c.f52699a.a(view.getId(), 1000)) {
            return false;
        }
        downloadListBaseFragment.C0((k) baseQuickAdapter, view, i11);
        return false;
    }

    public abstract void A0(k kVar, View view, int i11);

    public abstract void B0(k kVar, View view, int i11);

    public abstract void C0(k kVar, View view, int i11);

    public void D0(List list) {
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        k kVar = this.f70882b;
        if (kVar != null) {
            kVar.n1(list);
        }
    }

    public abstract String getPageName();

    public String getPageStateLayoutTitle() {
        return "";
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.f70881a;
    }

    public void initListener() {
        u0();
    }

    public void initViewData() {
        RecyclerView recyclerView;
        DownloadMainFragment downloadMainFragment;
        w wVar;
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView;
        k kVar = new k(q0());
        kVar.R0(new a());
        kVar.w1(new z(this));
        o0(kVar);
        kVar.s1(new a0(this));
        kVar.y1(new b0(this));
        this.f70882b = kVar;
        v vVar = (v) getMViewBinding();
        if (vVar != null && (recyclerView = vVar.f76661e) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f70882b);
            Fragment p02 = p0(this);
            if (p02 instanceof DownloadMainFragment) {
                downloadMainFragment = (DownloadMainFragment) p02;
            } else {
                downloadMainFragment = null;
            }
            if (downloadMainFragment != null && (wVar = (w) downloadMainFragment.getMViewBinding()) != null && (biddingFloatingIrregularAnimationView = wVar.f76666b) != null) {
                biddingFloatingIrregularAnimationView.setRecyclerView(recyclerView);
            }
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public b newLogViewConfig() {
        return new b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public abstract void o0(k kVar);

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        com.transsion.baseui.activity.k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public DownloadViewModel q0() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final k r0() {
        return this.f70882b;
    }

    /* access modifiers changed from: protected */
    public final DownloadViewModel s0() {
        return (DownloadViewModel) this.f70883c.getValue();
    }

    /* renamed from: t0 */
    public v getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        v c11 = v.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
