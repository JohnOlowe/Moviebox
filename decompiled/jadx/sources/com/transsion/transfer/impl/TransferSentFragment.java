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
import gv.i;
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
import kotlin.Triple;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0004R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/transsion/transfer/impl/TransferSentFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgv/i;", "<init>", "()V", "", "r0", "Landroid/view/LayoutInflater;", "inflater", "k0", "(Landroid/view/LayoutInflater;)Lgv/i;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "p0", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/transsion/transfer/impl/entity/FileData;", "a", "Lkotlin/Lazy;", "h0", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "data", "Lcom/transsion/transfer/impl/adapter/b;", "b", "i0", "()Lcom/transsion/transfer/impl/adapter/b;", "mAdapter", "Lcom/transsion/transfer/impl/k;", "c", "j0", "()Lcom/transsion/transfer/impl/k;", "serverViewModel", "d", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TransferSentFragment extends BaseFragment<i> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f67764d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f67765a = LazyKt.b(new t());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f67766b = LazyKt.b(new u(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f67767c = LazyKt.b(new v(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransferSentFragment a() {
            TransferSentFragment transferSentFragment = new TransferSentFragment();
            transferSentFragment.setArguments(d.a());
            return transferSentFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f67768a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f67768a = function1;
        }

        public final Function a() {
            return this.f67768a;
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
            this.f67768a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final CopyOnWriteArrayList g0() {
        return new CopyOnWriteArrayList();
    }

    private final CopyOnWriteArrayList h0() {
        return (CopyOnWriteArrayList) this.f67765a.getValue();
    }

    private final com.transsion.transfer.impl.adapter.b i0() {
        return (com.transsion.transfer.impl.adapter.b) this.f67766b.getValue();
    }

    private final k j0() {
        return (k) this.f67767c.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit l0(TransferSentFragment transferSentFragment, Pair pair) {
        kv.b.f75613a.q(((List) pair.getSecond()).size(), transferSentFragment.j0().t());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(TransferSentFragment transferSentFragment, Triple triple) {
        Object obj;
        Iterator it = mv.b.f76017a.d().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.c(triple.getSecond(), ((FileData) obj).getFileRemotePath())) {
                break;
            }
        }
        FileData fileData = (FileData) obj;
        if (fileData != null) {
            transferSentFragment.i0().I1((String) triple.getSecond(), fileData);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n0(TransferSentFragment transferSentFragment, Pair pair) {
        if (!((Boolean) pair.getSecond()).booleanValue()) {
            transferSentFragment.i0().H1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final com.transsion.transfer.impl.adapter.b o0(TransferSentFragment transferSentFragment) {
        u viewLifecycleOwner = transferSentFragment.getViewLifecycleOwner();
        Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return new com.transsion.transfer.impl.adapter.b(v.a(viewLifecycleOwner), true, transferSentFragment.h0());
    }

    /* access modifiers changed from: private */
    public static final k q0(TransferSentFragment transferSentFragment) {
        FragmentActivity requireActivity = transferSentFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        return (k) new v0((y0) requireActivity).a(k.class);
    }

    private final void r0() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (h0().isEmpty()) {
            i iVar = (i) getMViewBinding();
            if (iVar != null && (linearLayout2 = iVar.f73744c) != null) {
                c.k(linearLayout2);
                return;
            }
            return;
        }
        i iVar2 = (i) getMViewBinding();
        if (iVar2 != null && (linearLayout = iVar2.f73744c) != null) {
            c.g(linearLayout);
        }
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (recyclerView = iVar.f73743b) == null)) {
            recyclerView.setItemAnimator((RecyclerView.j) null);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(i0());
        }
        j0().u().j(this, new b(new w(this)));
        j0().v().j(this, new b(new x(this)));
        j0().o().j(this, new b(new y(this)));
        r0();
    }

    /* renamed from: k0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
        h0().addAll(mv.b.f76017a.d());
        i0().notifyDataSetChanged();
        r0();
    }

    public final void p0() {
        List d11 = mv.b.f76017a.d();
        if (!d11.isEmpty()) {
            Iterable data = i0().getData();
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
            h0().clear();
            h0().addAll(CollectionsKt.U0(R0));
            i0().notifyDataSetChanged();
        }
        r0();
    }
}
