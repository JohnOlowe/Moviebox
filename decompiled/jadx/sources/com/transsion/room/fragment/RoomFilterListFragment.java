package com.transsion.room.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import bq.p;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.RoomFilter;
import com.transsion.moviedetailapi.bean.RoomFilterClasses;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomFilterTabListAdapter;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.usercenter.R$string;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/transsion/room/fragment/RoomFilterListFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lbq/p;", "<init>", "()V", "", "loadData", "checkToShowEmptyView", "Lcom/transsion/moviedetailapi/bean/RoomFilter;", "filter", "s0", "(Lcom/transsion/moviedetailapi/bean/RoomFilter;)V", "t0", "u0", "p0", "", "cid", "Landroidx/fragment/app/Fragment;", "m0", "(Ljava/lang/Integer;)Landroidx/fragment/app/Fragment;", "Landroid/view/LayoutInflater;", "inflater", "o0", "(Landroid/view/LayoutInflater;)Lbq/p;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "getEmptyDescText", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "isShowPageStateLayoutTitle", "initViewData", "initViewModel", "initListener", "lazyLoadData", "retryLoadData", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/room/adapter/RoomFilterTabListAdapter;", "a", "Lcom/transsion/room/adapter/RoomFilterTabListAdapter;", "mAdapter", "Lcom/transsion/room/viewmodel/RoomViewModel;", "b", "Lkotlin/Lazy;", "n0", "()Lcom/transsion/room/viewmodel/RoomViewModel;", "mViewModel", "c", "Ljava/lang/Integer;", "curSelectCid", "d", "Z", "isSelectRoom", "e", "Landroid/view/View;", "loadingView", "f", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomFilterListFragment extends LazyFragment<p> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f60305f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private RoomFilterTabListAdapter f60306a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60307b = FragmentViewModelLazyKt.a(this, Reflection.b(RoomViewModel.class), new RoomFilterListFragment$special$$inlined$activityViewModels$default$1(this), new RoomFilterListFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private Integer f60308c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f60309d;

    /* renamed from: e  reason: collision with root package name */
    private View f60310e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomFilterListFragment a(boolean z10) {
            RoomFilterListFragment roomFilterListFragment = new RoomFilterListFragment();
            roomFilterListFragment.setArguments(d.b(TuplesKt.a("is_select_room", Boolean.valueOf(z10))));
            return roomFilterListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60311a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60311a = function1;
        }

        public final Function a() {
            return this.f60311a;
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
            this.f60311a.invoke(obj);
        }
    }

    private final void checkToShowEmptyView() {
        if (!m.f34545a.e()) {
            showLocalNoNetworkView(false);
        } else {
            showEmptyView(false);
        }
    }

    private final void loadData() {
        n0().E();
    }

    private final Fragment m0(Integer num) {
        return RoomListFragment.f60359v.a(num, this.f60309d);
    }

    private final RoomViewModel n0() {
        return (RoomViewModel) this.f60307b.getValue();
    }

    private final void p0() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment p11 : y02) {
            getChildFragmentManager().p().p(p11).l();
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(RoomFilterListFragment roomFilterListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.RoomFilter");
            roomFilterListFragment.s0((RoomFilter) item);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r0(RoomFilterListFragment roomFilterListFragment, RoomFilterClasses roomFilterClasses) {
        Collection classes;
        RecyclerView recyclerView;
        RoomFilter next;
        Integer cid;
        if (roomFilterClasses == null || (classes = roomFilterClasses.getClasses()) == null || classes.isEmpty()) {
            roomFilterListFragment.checkToShowEmptyView();
        } else {
            List<RoomFilter> classes2 = roomFilterClasses.getClasses();
            Intrinsics.e(classes2);
            Iterator<RoomFilter> it = classes2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                Integer num = roomFilterListFragment.f60308c;
                if ((num == null || !Intrinsics.c(num, next.getCid())) && ((roomFilterClasses.getDefCid() == null || !Intrinsics.c(next.getCid(), roomFilterClasses.getDefCid())) && ((cid = next.getCid()) == null || cid.intValue() != -1))) {
                }
            }
            next.setSelected(true);
            roomFilterListFragment.f60308c = next.getCid();
            roomFilterListFragment.u0(next);
            roomFilterListFragment.showContentView();
            p pVar = (p) roomFilterListFragment.getMViewBinding();
            if (!(pVar == null || (recyclerView = pVar.f50580c) == null)) {
                jg.c.k(recyclerView);
            }
            RoomFilterTabListAdapter roomFilterTabListAdapter = roomFilterListFragment.f60306a;
            if (roomFilterTabListAdapter != null) {
                roomFilterTabListAdapter.n1(roomFilterClasses.getClasses());
            }
        }
        return Unit.f74408a;
    }

    private final void s0(RoomFilter roomFilter) {
        if (!Intrinsics.c(this.f60308c, roomFilter.getCid())) {
            t0(roomFilter);
            this.f60308c = roomFilter.getCid();
            u0(roomFilter);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.moviedetailapi.bean.RoomFilter} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.transsion.moviedetailapi.bean.RoomFilter} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.transsion.moviedetailapi.bean.RoomFilter} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.transsion.moviedetailapi.bean.RoomFilter} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x005c A[EDGE_INSN: B:59:0x005c->B:22:0x005c ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void t0(com.transsion.moviedetailapi.bean.RoomFilter r9) {
        /*
            r8 = this;
            com.transsion.room.adapter.RoomFilterTabListAdapter r0 = r8.f60306a
            r1 = 0
            r2 = -1
            if (r0 == 0) goto L_0x002d
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x002d
            java.util.Iterator r0 = r0.iterator()
            r3 = r1
        L_0x0011:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x002d
            java.lang.Object r4 = r0.next()
            com.transsion.moviedetailapi.bean.RoomFilter r4 = (com.transsion.moviedetailapi.bean.RoomFilter) r4
            java.lang.Integer r5 = r8.f60308c
            java.lang.Integer r4 = r4.getCid()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r5, r4)
            if (r4 == 0) goto L_0x002a
            goto L_0x002e
        L_0x002a:
            int r3 = r3 + 1
            goto L_0x0011
        L_0x002d:
            r3 = r2
        L_0x002e:
            com.transsion.room.adapter.RoomFilterTabListAdapter r0 = r8.f60306a
            if (r0 == 0) goto L_0x005c
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x005c
            java.util.Iterator r0 = r0.iterator()
            r4 = r1
        L_0x003d:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x005c
            java.lang.Object r5 = r0.next()
            com.transsion.moviedetailapi.bean.RoomFilter r5 = (com.transsion.moviedetailapi.bean.RoomFilter) r5
            java.lang.Integer r6 = r9.getCid()
            java.lang.Integer r5 = r5.getCid()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r6, r5)
            if (r5 == 0) goto L_0x0059
            r2 = r4
            goto L_0x005c
        L_0x0059:
            int r4 = r4 + 1
            goto L_0x003d
        L_0x005c:
            r0 = 0
            if (r3 < 0) goto L_0x009a
            com.transsion.room.adapter.RoomFilterTabListAdapter r4 = r8.f60306a
            if (r4 == 0) goto L_0x0091
            java.util.List r4 = r4.getData()
            if (r4 == 0) goto L_0x0091
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x006f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0089
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.transsion.moviedetailapi.bean.RoomFilter r6 = (com.transsion.moviedetailapi.bean.RoomFilter) r6
            java.lang.Integer r7 = r8.f60308c
            java.lang.Integer r6 = r6.getCid()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r7, r6)
            if (r6 == 0) goto L_0x006f
            goto L_0x008a
        L_0x0089:
            r5 = r0
        L_0x008a:
            com.transsion.moviedetailapi.bean.RoomFilter r5 = (com.transsion.moviedetailapi.bean.RoomFilter) r5
            if (r5 == 0) goto L_0x0091
            r5.setSelected(r1)
        L_0x0091:
            com.transsion.room.adapter.RoomFilterTabListAdapter r1 = r8.f60306a
            if (r1 == 0) goto L_0x009a
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r1.notifyItemChanged(r3, r4)
        L_0x009a:
            if (r2 < 0) goto L_0x00d9
            com.transsion.room.adapter.RoomFilterTabListAdapter r1 = r8.f60306a
            if (r1 == 0) goto L_0x00d0
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L_0x00d0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x00ac:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00c8
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.transsion.moviedetailapi.bean.RoomFilter r4 = (com.transsion.moviedetailapi.bean.RoomFilter) r4
            java.lang.Integer r5 = r9.getCid()
            java.lang.Integer r4 = r4.getCid()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r5, r4)
            if (r4 == 0) goto L_0x00ac
            r0 = r3
        L_0x00c8:
            com.transsion.moviedetailapi.bean.RoomFilter r0 = (com.transsion.moviedetailapi.bean.RoomFilter) r0
            if (r0 == 0) goto L_0x00d0
            r9 = 1
            r0.setSelected(r9)
        L_0x00d0:
            com.transsion.room.adapter.RoomFilterTabListAdapter r9 = r8.f60306a
            if (r9 == 0) goto L_0x00d9
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r9.notifyItemChanged(r2, r0)
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.fragment.RoomFilterListFragment.t0(com.transsion.moviedetailapi.bean.RoomFilter):void");
    }

    private final void u0(RoomFilter roomFilter) {
        String str = roomFilter.getTitle() + roomFilter.getCid();
        a.C0299a.f(lg.a.f27369a, "RoomFilter", "showFragment tag = " + str, false, 4, (Object) null);
        p0();
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 == null) {
            k02 = m0(roomFilter.getCid());
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.fl_container, k02, str).l();
        }
    }

    public String getEmptyDescText() {
        String string = getString(R$string.profile_not_content);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public View getLoadingView() {
        if (this.f60310e == null) {
            this.f60310e = LayoutInflater.from(requireContext()).inflate(R$layout.layout_room_list_filter_loading, getFlStateView(), false);
        }
        return this.f60310e;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        boolean z10;
        RecyclerView recyclerView;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("is_select_room");
        } else {
            z10 = false;
        }
        this.f60309d = z10;
        RoomFilterTabListAdapter roomFilterTabListAdapter = new RoomFilterTabListAdapter();
        roomFilterTabListAdapter.w1(new h0(this));
        this.f60306a = roomFilterTabListAdapter;
        p pVar = (p) getMViewBinding();
        if (pVar != null && (recyclerView = pVar.f50580c) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.f60306a);
        }
    }

    public void initViewModel() {
        n0().I().j(this, new b(new i0(this)));
        if (!m.f34545a.e()) {
            showNoNetworkView(false);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        showLoadingView();
        loadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("room_list", false, 2, (DefaultConstructorMarker) null);
    }

    /* renamed from: o0 */
    public p getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        p c11 = p.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void retryLoadData() {
        loadData();
    }

    public void initListener() {
    }
}
