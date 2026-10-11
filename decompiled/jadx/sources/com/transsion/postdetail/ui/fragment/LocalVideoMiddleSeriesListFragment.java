package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.postdetail.R$anim;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import so.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u001f\u0010(\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b*\u0010\u001dJ6\u0010/\u001a\u00020\u00052'\u0010.\u001a#\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050+¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0010¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u001f¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u00020&8\u0002XD¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010L\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u00108R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010:R\u0018\u0010P\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR9\u0010S\u001a%\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0005\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/LocalVideoMiddleSeriesListFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lso/m;", "<init>", "()V", "", "initAdapter", "k0", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "insertList", "u0", "(Ljava/util/List;)V", "bean", "p0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "", "position", "q0", "(I)V", "Landroid/view/LayoutInflater;", "inflater", "f0", "(Landroid/view/LayoutInflater;)Lso/m;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "transit", "", "enter", "nextAnim", "Landroid/view/animation/Animation;", "onCreateAnimation", "(IZI)Landroid/view/animation/Animation;", "lazyLoadData", "", "pageFrom", "r0", "(Lcom/transsion/baselib/db/download/DownloadBean;Ljava/lang/String;)V", "initData", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "callback", "s0", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/fragment/app/Fragment;", "fragment", "id", "t0", "(Landroidx/fragment/app/Fragment;I)V", "force", "n0", "(Z)V", "a", "Ljava/lang/String;", "TAG", "b", "I", "scrollOffset", "Lcom/transsion/postdetail/ui/adapter/c;", "c", "Lcom/transsion/postdetail/ui/adapter/c;", "seriesAdapter", "Lcom/transsion/postdetail/viewmodel/LocalVideoDetailViewModel;", "d", "Lcom/transsion/postdetail/viewmodel/LocalVideoDetailViewModel;", "viewModel", "e", "Z", "m0", "()Z", "setRemoved", "isRemoved", "f", "g", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "h", "Lkotlin/jvm/functions/Function2;", "itemClickCallback", "i", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalVideoMiddleSeriesListFragment extends BaseFragment<m> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f58429i = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f58430a = "LocalVideoMiddleSeriesListFragment";

    /* renamed from: b  reason: collision with root package name */
    private final int f58431b = a0.a(280.0f);

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.postdetail.ui.adapter.c f58432c;

    /* renamed from: d  reason: collision with root package name */
    private LocalVideoDetailViewModel f58433d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f58434e = true;

    /* renamed from: f  reason: collision with root package name */
    private String f58435f = "";

    /* renamed from: g  reason: collision with root package name */
    private DownloadBean f58436g;

    /* renamed from: h  reason: collision with root package name */
    private Function2 f58437h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalVideoMiddleSeriesListFragment a() {
            return new LocalVideoMiddleSeriesListFragment();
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
            return Intrinsics.c(downloadBean.getResourceId(), downloadBean2.getResourceId());
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58438a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58438a = function1;
        }

        public final Function a() {
            return this.f58438a;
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
            this.f58438a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Integer num;
        String str;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000) && !baseQuickAdapter.getData().isEmpty()) {
            Object obj = baseQuickAdapter.getData().get(i11);
            Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
            DownloadBean downloadBean = (DownloadBean) obj;
            a.C0299a aVar = lg.a.f27369a;
            String str2 = localVideoMiddleSeriesListFragment.f58430a;
            DownloadBean downloadBean2 = localVideoMiddleSeriesListFragment.f58436g;
            String str3 = null;
            if (downloadBean2 != null) {
                num = Integer.valueOf(downloadBean2.getEpse());
            } else {
                num = null;
            }
            DownloadBean downloadBean3 = localVideoMiddleSeriesListFragment.f58436g;
            if (downloadBean3 != null) {
                str = downloadBean3.getResourceId();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, str2, "item click, current epse = " + num + ",resourceId=" + str + ",  click epse = " + downloadBean.getEpse() + ",resourceId=" + downloadBean.getResourceId(), false, 4, (Object) null);
            String resourceId = downloadBean.getResourceId();
            DownloadBean downloadBean4 = localVideoMiddleSeriesListFragment.f58436g;
            if (downloadBean4 != null) {
                str3 = downloadBean4.getResourceId();
            }
            if (!Intrinsics.c(resourceId, str3)) {
                if (downloadBean.getCanPlay()) {
                    localVideoMiddleSeriesListFragment.f58436g = downloadBean;
                }
                Function2 function2 = localVideoMiddleSeriesListFragment.f58437h;
                if (function2 != null) {
                    function2.invoke(downloadBean, Integer.valueOf(i11));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit h0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, List list) {
        Integer num;
        a.C0299a aVar = lg.a.f27369a;
        String str = localVideoMiddleSeriesListFragment.f58430a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, str, "2--fragment, on get series from local, size = " + num, false, 4, (Object) null);
        localVideoMiddleSeriesListFragment.u0(list);
        DownloadBean downloadBean = localVideoMiddleSeriesListFragment.f58436g;
        if (downloadBean != null) {
            localVideoMiddleSeriesListFragment.p0(downloadBean);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit i0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, DownloadBean downloadBean) {
        com.transsion.postdetail.ui.adapter.c cVar;
        List<Object> data;
        List<Object> data2;
        String str;
        int i11 = 0;
        if (downloadBean != null) {
            downloadBean.setPlaying(false);
        }
        com.transsion.postdetail.ui.adapter.c cVar2 = localVideoMiddleSeriesListFragment.f58432c;
        int i12 = -1;
        if (cVar2 != null && (data2 = cVar2.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String resourceId = ((DownloadBean) it.next()).getResourceId();
                if (downloadBean != null) {
                    str = downloadBean.getResourceId();
                } else {
                    str = null;
                }
                if (Intrinsics.c(resourceId, str)) {
                    i12 = i13;
                    break;
                }
                i13++;
            }
        }
        if (i12 >= 0) {
            com.transsion.postdetail.ui.adapter.c cVar3 = localVideoMiddleSeriesListFragment.f58432c;
            if (!(cVar3 == null || (data = cVar3.getData()) == null)) {
                i11 = data.size();
            }
            if (i12 < i11 && (cVar = localVideoMiddleSeriesListFragment.f58432c) != null) {
                cVar.notifyItemChanged(i12, Boolean.FALSE);
            }
        }
        return Unit.f74408a;
    }

    private final void initAdapter() {
        com.transsion.postdetail.ui.adapter.c cVar = new com.transsion.postdetail.ui.adapter.c(new ArrayList(), true);
        cVar.w1(new c1(this));
        cVar.R0(new b());
        this.f58432c = cVar;
    }

    /* access modifiers changed from: private */
    public static final Unit j0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, DownloadBean downloadBean) {
        com.transsion.postdetail.ui.adapter.c cVar;
        List<Object> data;
        List<Object> data2;
        String str;
        if (downloadBean != null) {
            downloadBean.setPlaying(true);
        }
        com.transsion.postdetail.ui.adapter.c cVar2 = localVideoMiddleSeriesListFragment.f58432c;
        int i11 = -1;
        int i12 = 0;
        if (cVar2 != null && (data2 = cVar2.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String resourceId = ((DownloadBean) it.next()).getResourceId();
                if (downloadBean != null) {
                    str = downloadBean.getResourceId();
                } else {
                    str = null;
                }
                if (Intrinsics.c(resourceId, str)) {
                    i11 = i13;
                    break;
                }
                i13++;
            }
        }
        if (i11 >= 0) {
            com.transsion.postdetail.ui.adapter.c cVar3 = localVideoMiddleSeriesListFragment.f58432c;
            if (!(cVar3 == null || (data = cVar3.getData()) == null)) {
                i12 = data.size();
            }
            if (i11 < i12 && (cVar = localVideoMiddleSeriesListFragment.f58432c) != null) {
                cVar.notifyItemChanged(i11, Boolean.TRUE);
            }
        }
        return Unit.f74408a;
    }

    private final void k0() {
        RecyclerView recyclerView;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (recyclerView = mVar.f63454c) != null) {
            int a11 = a0.a(4.0f);
            recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
            int i11 = a11 * 2;
            int i12 = a11 * 3;
            recyclerView.addItemDecoration(new ig.a(i11, i11, i12, i12));
            recyclerView.setAdapter(this.f58432c);
        }
    }

    /* access modifiers changed from: private */
    public static final void l0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, View view) {
        o0(localVideoMiddleSeriesListFragment, false, 1, (Object) null);
    }

    public static /* synthetic */ void o0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        localVideoMiddleSeriesListFragment.n0(z10);
    }

    private final void p0(DownloadBean downloadBean) {
        List<Object> data;
        List<Object> data2;
        com.transsion.postdetail.ui.adapter.c cVar = this.f58432c;
        int i11 = -1;
        int i12 = 0;
        if (cVar != null && (data2 = cVar.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.c(((DownloadBean) it.next()).getResourceId(), downloadBean.getResourceId())) {
                    i11 = i13;
                    break;
                } else {
                    i13++;
                }
            }
        }
        if (i11 > 0) {
            com.transsion.postdetail.ui.adapter.c cVar2 = this.f58432c;
            if (!(cVar2 == null || (data = cVar2.getData()) == null)) {
                i12 = data.size();
            }
            if (i11 < i12) {
                q0(i11);
            }
        }
    }

    private final void q0(int i11) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f58430a;
        a.C0299a.v(aVar, str, "seriesScrollToPosition = " + i11, false, 4, (Object) null);
        if (i11 >= 0) {
            try {
                m mVar2 = (m) getMViewBinding();
                if (!(mVar2 == null || (recyclerView2 = mVar2.f63454c) == null)) {
                    recyclerView2.scrollToPosition(i11);
                }
                m mVar3 = (m) getMViewBinding();
                if (mVar3 == null || (recyclerView = mVar3.f63454c) == null) {
                    mVar = null;
                } else {
                    mVar = recyclerView.getLayoutManager();
                }
                if (mVar instanceof GridLayoutManager) {
                    ((GridLayoutManager) mVar).scrollToPositionWithOffset(i11, this.f58431b);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private final void u0(List list) {
        List<Object> list2;
        ArrayList arrayList;
        List<Object> data;
        List<Object> data2;
        com.transsion.postdetail.ui.adapter.c cVar = this.f58432c;
        if (cVar == null || (data2 = cVar.getData()) == null || !data2.isEmpty()) {
            com.transsion.postdetail.ui.adapter.c cVar2 = this.f58432c;
            if (cVar2 == null || (list2 = cVar2.getData()) == null) {
                list2 = CollectionsKt.l();
            }
            Integer num = null;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object next : list) {
                    if (!list2.contains((DownloadBean) next)) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                a.C0299a.f(lg.a.f27369a, this.f58430a, "全部去重了~", false, 4, (Object) null);
                return;
            }
            com.transsion.postdetail.ui.adapter.c cVar3 = this.f58432c;
            if (cVar3 != null) {
                cVar3.q(arrayList);
            }
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f58430a;
            com.transsion.postdetail.ui.adapter.c cVar4 = this.f58432c;
            if (!(cVar4 == null || (data = cVar4.getData()) == null)) {
                num = Integer.valueOf(data.size());
            }
            a.C0299a.f(aVar, str, "3--fragment, on get series from net, totalSize = " + num, false, 4, (Object) null);
            return;
        }
        com.transsion.postdetail.ui.adapter.c cVar5 = this.f58432c;
        if (cVar5 != null) {
            cVar5.n1(list);
        }
    }

    /* renamed from: f0 */
    public m getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        m c11 = m.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initData(View view, Bundle bundle) {
        b0 e11;
        b0 f11;
        b0 i11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LocalVideoDetailViewModel localVideoDetailViewModel = (LocalVideoDetailViewModel) new v0((y0) activity, (v0.c) new v0.d()).a(LocalVideoDetailViewModel.class);
            this.f58433d = localVideoDetailViewModel;
            if (!(localVideoDetailViewModel == null || (i11 = localVideoDetailViewModel.i()) == null)) {
                i11.j(activity, new c(new y0(this)));
            }
            LocalVideoDetailViewModel localVideoDetailViewModel2 = this.f58433d;
            if (!(localVideoDetailViewModel2 == null || (f11 = localVideoDetailViewModel2.f()) == null)) {
                f11.j(activity, new c(new z0(this)));
            }
            LocalVideoDetailViewModel localVideoDetailViewModel3 = this.f58433d;
            if (localVideoDetailViewModel3 != null && (e11 = localVideoDetailViewModel3.e()) != null) {
                e11.j(activity, new c(new a1(this)));
            }
        }
    }

    public void initView(View view, Bundle bundle) {
        AppCompatImageView appCompatImageView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        initAdapter();
        k0();
        m mVar = (m) getMViewBinding();
        if (mVar != null && (appCompatImageView = mVar.f63453b) != null) {
            appCompatImageView.setOnClickListener(new b1(this));
        }
    }

    public final boolean m0() {
        return this.f58434e;
    }

    public final void n0(boolean z10) {
        if (!this.f58434e || z10) {
            this.f58434e = true;
            try {
                FragmentManager parentFragmentManager = getParentFragmentManager();
                parentFragmentManager.g1();
                w p11 = parentFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction(...)");
                p11.r(this);
                p11.j();
                Intrinsics.e(parentFragmentManager);
            } catch (Throwable unused) {
            }
        }
    }

    public Animation onCreateAnimation(int i11, boolean z10, int i12) {
        if (z10) {
            return AnimationUtils.loadAnimation(getActivity(), R$anim.enter_bottom_menu);
        }
        return AnimationUtils.loadAnimation(getActivity(), R$anim.exit_bottom_menu);
    }

    public final void r0(DownloadBean downloadBean, String str) {
        Intrinsics.h(str, "pageFrom");
        this.f58436g = downloadBean;
        this.f58435f = str;
    }

    public final void s0(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.f58437h = function2;
    }

    public final void t0(Fragment fragment, int i11) {
        Intrinsics.h(fragment, "fragment");
        if (this.f58434e) {
            this.f58434e = false;
            try {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
                w p11 = childFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction()");
                p11.t(i11, this, "LocalVideoMiddleSeriesList");
                p11.j();
            } catch (Throwable unused) {
            }
        }
    }

    public void lazyLoadData() {
    }
}
