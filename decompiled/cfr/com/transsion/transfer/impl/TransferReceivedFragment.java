/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.TransferReceivedFragment$a;
import com.transsion.transfer.impl.TransferReceivedFragment$b;
import com.transsion.transfer.impl.adapter.b;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.m;
import com.transsion.transfer.impl.n;
import com.transsion.transfer.impl.o;
import com.transsion.transfer.impl.p;
import com.transsion.transfer.impl.q;
import com.transsion.transfer.impl.r;
import com.transsion.transfer.impl.s;
import gv.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;
import mv.a;

public final class TransferReceivedFragment
extends BaseFragment {
    public static final TransferReceivedFragment$a d;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;

    static {
        TransferReceivedFragment$a transferReceivedFragment$a;
        d = transferReceivedFragment$a = new TransferReceivedFragment$a(null);
    }

    public TransferReceivedFragment() {
        Object object = new p(this);
        this.a = object = LazyKt.b((Function0)object);
        object = new q();
        this.b = object = LazyKt.b((Function0)object);
        object = new r(this);
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ ClientViewModel a0(TransferReceivedFragment transferReceivedFragment) {
        return TransferReceivedFragment.h0(transferReceivedFragment);
    }

    public static /* synthetic */ Unit b0(TransferReceivedFragment transferReceivedFragment, List list2) {
        return TransferReceivedFragment.p0(transferReceivedFragment, list2);
    }

    public static /* synthetic */ Unit c0(TransferReceivedFragment transferReceivedFragment, FileData fileData) {
        return TransferReceivedFragment.s0(transferReceivedFragment, fileData);
    }

    public static /* synthetic */ CopyOnWriteArrayList d0() {
        return TransferReceivedFragment.i0();
    }

    public static /* synthetic */ b e0(TransferReceivedFragment transferReceivedFragment) {
        return TransferReceivedFragment.r0(transferReceivedFragment);
    }

    public static /* synthetic */ Unit f0(TransferReceivedFragment transferReceivedFragment, Pair pair) {
        return TransferReceivedFragment.o0(transferReceivedFragment, pair);
    }

    public static /* synthetic */ Unit g0(TransferReceivedFragment transferReceivedFragment, boolean bl, String string2) {
        return TransferReceivedFragment.q0(transferReceivedFragment, bl, string2);
    }

    private static final ClientViewModel h0(TransferReceivedFragment y02) {
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        v0 v02 = new v0(y02);
        return (ClientViewModel)v02.a(ClientViewModel.class);
    }

    private static final CopyOnWriteArrayList i0() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        return copyOnWriteArrayList;
    }

    private final ClientViewModel j0() {
        return (ClientViewModel)this.a.getValue();
    }

    private final CopyOnWriteArrayList k0() {
        return (CopyOnWriteArrayList)this.b.getValue();
    }

    private final b l0() {
        return (b)this.c.getValue();
    }

    private static final Unit o0(TransferReceivedFragment object, Pair object2) {
        Object object3;
        block2: {
            boolean bl;
            Iterator iterator = ((Iterable)mv.a.a.d()).iterator();
            while (bl = iterator.hasNext()) {
                Object object4;
                Object object5 = object3 = iterator.next();
                object5 = ((FileData)object3).getFileRemotePath();
                boolean bl2 = Intrinsics.c(object5, object4 = ((Pair)object2).getFirst());
                if (!bl2) continue;
                break block2;
            }
            bl = false;
            object3 = null;
        }
        object3 = (FileData)object3;
        if (object3 != null) {
            object = ((TransferReceivedFragment)object).l0();
            object2 = (String)((Pair)object2).getFirst();
            ((b)object).I1((String)object2, (FileData)object3);
        }
        return Unit.a;
    }

    private static final Unit p0(TransferReceivedFragment transferReceivedFragment, List object) {
        int n8;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            Object object3;
            object2 = transferReceivedFragment.l0().getData();
            int n9 = 10;
            int n10 = MapsKt.e(CollectionsKt.v((Iterable)object2, n9));
            int n11 = 16;
            n10 = RangesKt.f(n10, n11);
            LinkedHashMap linkedHashMap = new LinkedHashMap(n10);
            object2 = object2.iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                Object object4 = object3 = object2.next();
                object4 = ((FileData)object3).getFileRemotePath();
                linkedHashMap.put(object4, object3);
            }
            object = (Iterable)object;
            n8 = RangesKt.f(MapsKt.e(CollectionsKt.v((Iterable)object, n9)), n11);
            Object object5 = new LinkedHashMap(n8);
            object = object.iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = object.next();
                object3 = object2;
                object3 = ((FileData)object2).getFileRemotePath();
                object5.put(object3, object2);
            }
            object = CollectionsKt.R0(MapsKt.o(linkedHashMap, object5).values());
            transferReceivedFragment.k0().clear();
            object2 = transferReceivedFragment.k0();
            object = (Collection)object;
            object5 = CollectionsKt.U0((Collection)object);
            ((CopyOnWriteArrayList)object2).addAll(object5);
            transferReceivedFragment.l0().notifyDataSetChanged();
            object2 = transferReceivedFragment.j0();
            object = CollectionsKt.U0((Collection)object);
            ((ClientViewModel)object2).C((List)object);
        }
        transferReceivedFragment.v0();
        return Unit.a;
    }

    private static final Unit q0(TransferReceivedFragment object, boolean bl, String string2) {
        String string3 = "error";
        Intrinsics.h(string2, string3);
        if (bl) {
            object = ((TransferReceivedFragment)object).j0();
            bl = false;
            ((ClientViewModel)object).s(false);
        }
        return Unit.a;
    }

    private static final b r0(TransferReceivedFragment transferReceivedFragment) {
        Object object = transferReceivedFragment.getViewLifecycleOwner();
        Intrinsics.g(object, "getViewLifecycleOwner(...)");
        object = v.a((u)object);
        CopyOnWriteArrayList copyOnWriteArrayList = transferReceivedFragment.k0();
        b b9 = new b((n0)object, false, copyOnWriteArrayList);
        object = new s(transferReceivedFragment);
        b9.J1((Function1)object);
        return b9;
    }

    private static final Unit s0(TransferReceivedFragment transferReceivedFragment, FileData fileData) {
        Intrinsics.h(fileData, "it");
        transferReceivedFragment.j0().y(fileData);
        return Unit.a;
    }

    private final void v0() {
        Object object = this.k0();
        boolean bl = ((CopyOnWriteArrayList)object).isEmpty();
        if (bl) {
            object = (h)this.getMViewBinding();
            if (object != null && (object = ((h)object).c) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (h)this.getMViewBinding();
            if (object != null && (object = ((h)object).c) != null) {
                jg.c.g((View)object);
            }
        }
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (h)this.getMViewBinding();
        if (object != null && (object = ((h)object).b) != null) {
            ((RecyclerView)object).setItemAnimator(null);
            object3 = ((View)object).getContext();
            int n8 = 1;
            object2 = new LinearLayoutManager((Context)object3, n8, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.l0();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        object = this.j0().u();
        object2 = new n(this);
        object3 = new TransferReceivedFragment$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.j0().v();
        object2 = new o(this);
        object3 = new TransferReceivedFragment$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        this.v0();
    }

    public void lazyLoadData() {
        ClientViewModel clientViewModel = this.j0();
        boolean bl = clientViewModel.x();
        if (!bl) {
            clientViewModel = this.j0();
            m m8 = new m(this);
            clientViewModel.k(m8);
        } else {
            clientViewModel = this.j0();
            Object var3_4 = null;
            clientViewModel.s(false);
        }
    }

    public final void m0() {
        this.j0().s(true);
    }

    public h n0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void t0() {
        this.l0().H1();
    }

    public final void u0() {
        Object object;
        Object object2 = object = mv.a.a.d();
        object2 = (Collection)object;
        int n8 = object2.isEmpty();
        if (n8 == 0) {
            Object object3;
            object2 = this.l0().getData();
            int n9 = 10;
            int n10 = MapsKt.e(CollectionsKt.v((Iterable)object2, n9));
            int n11 = 16;
            n10 = RangesKt.f(n10, n11);
            LinkedHashMap linkedHashMap = new LinkedHashMap(n10);
            object2 = object2.iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                Object object4 = object3 = object2.next();
                object4 = ((FileData)object3).getFileRemotePath();
                linkedHashMap.put(object4, object3);
            }
            object = (Iterable)object;
            n8 = RangesKt.f(MapsKt.e(CollectionsKt.v((Iterable)object, n9)), n11);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(n8);
            object = object.iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = object.next();
                object3 = object2;
                object3 = ((FileData)object2).getFileRemotePath();
                linkedHashMap2.put(object3, object2);
            }
            object = CollectionsKt.R0(MapsKt.o(linkedHashMap, linkedHashMap2).values());
            this.k0().clear();
            object2 = this.k0();
            object = CollectionsKt.U0((Collection)object);
            ((CopyOnWriteArrayList)object2).addAll(object);
            object = this.l0();
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        this.v0();
    }
}

