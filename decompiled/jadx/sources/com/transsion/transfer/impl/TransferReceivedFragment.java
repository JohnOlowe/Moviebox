package com.transsion.transfer.impl;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.transfer.impl.entity.FileData;
import gv.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@SourceDebugExtension
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0004R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/transsion/transfer/impl/TransferReceivedFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgv/h;", "<init>", "()V", "", "v0", "Landroid/view/LayoutInflater;", "inflater", "n0", "(Landroid/view/LayoutInflater;)Lgv/h;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "m0", "t0", "u0", "Lcom/transsion/transfer/impl/ClientViewModel;", "a", "Lkotlin/Lazy;", "j0", "()Lcom/transsion/transfer/impl/ClientViewModel;", "clientViewModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/transsion/transfer/impl/entity/FileData;", "b", "k0", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "data", "Lcom/transsion/transfer/impl/adapter/b;", "c", "l0", "()Lcom/transsion/transfer/impl/adapter/b;", "mAdapter", "d", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TransferReceivedFragment extends BaseFragment<h> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f67759d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f67760a = LazyKt.b(new p(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f67761b = LazyKt.b(new q());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f67762c = LazyKt.b(new r(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransferReceivedFragment a() {
            TransferReceivedFragment transferReceivedFragment = new TransferReceivedFragment();
            transferReceivedFragment.setArguments(d.a());
            return transferReceivedFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f67763a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f67763a = function1;
        }

        public final Function a() {
            return this.f67763a;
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
            this.f67763a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final ClientViewModel h0(TransferReceivedFragment transferReceivedFragment) {
        FragmentActivity requireActivity = transferReceivedFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        return (ClientViewModel) new v0((y0) requireActivity).a(ClientViewModel.class);
    }

    /* access modifiers changed from: private */
    public static final CopyOnWriteArrayList i0() {
        return new CopyOnWriteArrayList();
    }

    private final ClientViewModel j0() {
        return (ClientViewModel) this.f67760a.getValue();
    }

    private final CopyOnWriteArrayList k0() {
        return (CopyOnWriteArrayList) this.f67761b.getValue();
    }

    private final com.transsion.transfer.impl.adapter.b l0() {
        return (com.transsion.transfer.impl.adapter.b) this.f67762c.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit o0(TransferReceivedFragment transferReceivedFragment, Pair pair) {
        Object obj;
        Iterator it = mv.a.f76015a.d().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.c(((FileData) obj).getFileRemotePath(), pair.getFirst())) {
                break;
            }
        }
        FileData fileData = (FileData) obj;
        if (fileData != null) {
            transferReceivedFragment.l0().I1((String) pair.getFirst(), fileData);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p0(TransferReceivedFragment transferReceivedFragment, List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Iterable data = transferReceivedFragment.l0().getData();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(data, 10)), 16));
            for (Object next : data) {
                linkedHashMap.put(((FileData) next).getFileRemotePath(), next);
            }
            Iterable iterable = list;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(iterable, 10)), 16));
            for (Object next2 : iterable) {
                linkedHashMap2.put(((FileData) next2).getFileRemotePath(), next2);
            }
            List R0 = CollectionsKt.R0(MapsKt.o(linkedHashMap, linkedHashMap2).values());
            transferReceivedFragment.k0().clear();
            Collection collection2 = R0;
            transferReceivedFragment.k0().addAll(CollectionsKt.U0(collection2));
            transferReceivedFragment.l0().notifyDataSetChanged();
            transferReceivedFragment.j0().C(CollectionsKt.U0(collection2));
        }
        transferReceivedFragment.v0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q0(TransferReceivedFragment transferReceivedFragment, boolean z10, String str) {
        Intrinsics.h(str, "error");
        if (z10) {
            transferReceivedFragment.j0().s(false);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final com.transsion.transfer.impl.adapter.b r0(TransferReceivedFragment transferReceivedFragment) {
        u viewLifecycleOwner = transferReceivedFragment.getViewLifecycleOwner();
        Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.transsion.transfer.impl.adapter.b bVar = new com.transsion.transfer.impl.adapter.b(v.a(viewLifecycleOwner), false, transferReceivedFragment.k0());
        bVar.J1(new s(transferReceivedFragment));
        return bVar;
    }

    /* access modifiers changed from: private */
    public static final Unit s0(TransferReceivedFragment transferReceivedFragment, FileData fileData) {
        Intrinsics.h(fileData, "it");
        transferReceivedFragment.j0().y(fileData);
        return Unit.f74408a;
    }

    private final void v0() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (k0().isEmpty()) {
            h hVar = (h) getMViewBinding();
            if (hVar != null && (linearLayout2 = hVar.f73741c) != null) {
                c.k(linearLayout2);
                return;
            }
            return;
        }
        h hVar2 = (h) getMViewBinding();
        if (hVar2 != null && (linearLayout = hVar2.f73741c) != null) {
            c.g(linearLayout);
        }
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (recyclerView = hVar.f73740b) == null)) {
            recyclerView.setItemAnimator((RecyclerView.j) null);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(l0());
        }
        j0().u().j(this, new b(new n(this)));
        j0().v().j(this, new b(new o(this)));
        v0();
    }

    public void lazyLoadData() {
        if (!j0().x()) {
            j0().k(new m(this));
        } else {
            j0().s(false);
        }
    }

    public final void m0() {
        j0().s(true);
    }

    /* renamed from: n0 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void t0() {
        l0().H1();
    }

    public final void u0() {
        List d11 = mv.a.f76015a.d();
        if (!d11.isEmpty()) {
            Iterable data = l0().getData();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(data, 10)), 16));
            for (Object next : data) {
                linkedHashMap.put(((FileData) next).getFileRemotePath(), next);
            }
            Iterable iterable = d11;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(iterable, 10)), 16));
            for (Object next2 : iterable) {
                linkedHashMap2.put(((FileData) next2).getFileRemotePath(), next2);
            }
            List R0 = CollectionsKt.R0(MapsKt.o(linkedHashMap, linkedHashMap2).values());
            k0().clear();
            k0().addAll(CollectionsKt.U0(R0));
            l0().notifyDataSetChanged();
        }
        v0();
    }
}
