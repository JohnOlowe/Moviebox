/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.transfer.impl.TransferSentFragment$a;
import com.transsion.transfer.impl.TransferSentFragment$b;
import com.transsion.transfer.impl.adapter.b;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.k;
import com.transsion.transfer.impl.t;
import com.transsion.transfer.impl.u;
import com.transsion.transfer.impl.v;
import com.transsion.transfer.impl.w;
import com.transsion.transfer.impl.x;
import com.transsion.transfer.impl.y;
import gv.i;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;

public final class TransferSentFragment
extends BaseFragment {
    public static final TransferSentFragment$a d;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;

    static {
        TransferSentFragment$a transferSentFragment$a;
        d = transferSentFragment$a = new TransferSentFragment$a(null);
    }

    public TransferSentFragment() {
        Object object = new t();
        this.a = object = LazyKt.b((Function0)object);
        object = new u(this);
        this.b = object = LazyKt.b((Function0)object);
        object = new v(this);
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b a0(TransferSentFragment transferSentFragment) {
        return TransferSentFragment.o0(transferSentFragment);
    }

    public static /* synthetic */ Unit b0(TransferSentFragment transferSentFragment, Triple triple) {
        return TransferSentFragment.m0(transferSentFragment, triple);
    }

    public static /* synthetic */ k c0(TransferSentFragment transferSentFragment) {
        return TransferSentFragment.q0(transferSentFragment);
    }

    public static /* synthetic */ Unit d0(TransferSentFragment transferSentFragment, Pair pair) {
        return TransferSentFragment.n0(transferSentFragment, pair);
    }

    public static /* synthetic */ CopyOnWriteArrayList e0() {
        return TransferSentFragment.g0();
    }

    public static /* synthetic */ Unit f0(TransferSentFragment transferSentFragment, Pair pair) {
        return TransferSentFragment.l0(transferSentFragment, pair);
    }

    private static final CopyOnWriteArrayList g0() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        return copyOnWriteArrayList;
    }

    private final CopyOnWriteArrayList h0() {
        return (CopyOnWriteArrayList)this.a.getValue();
    }

    private final b i0() {
        return (b)this.b.getValue();
    }

    private final k j0() {
        return (k)this.c.getValue();
    }

    private static final Unit l0(TransferSentFragment object, Pair object2) {
        object2 = (List)((Pair)object2).getSecond();
        kv.b b9 = kv.b.a;
        int n8 = object2.size();
        object = ((TransferSentFragment)object).j0().t();
        b9.q(n8, (String)object);
        return Unit.a;
    }

    private static final Unit m0(TransferSentFragment object, Triple object2) {
        Object object3;
        block2: {
            boolean bl;
            Iterator iterator = ((Iterable)mv.b.a.d()).iterator();
            while (bl = iterator.hasNext()) {
                object3 = iterator.next();
                Object object4 = object3;
                object4 = (FileData)object3;
                Object object5 = ((Triple)object2).getSecond();
                boolean bl2 = Intrinsics.c(object5, object4 = ((FileData)object4).getFileRemotePath());
                if (!bl2) continue;
                break block2;
            }
            bl = false;
            object3 = null;
        }
        object3 = (FileData)object3;
        if (object3 != null) {
            object = ((TransferSentFragment)object).i0();
            object2 = (String)((Triple)object2).getSecond();
            ((b)object).I1((String)object2, (FileData)object3);
        }
        return Unit.a;
    }

    private static final Unit n0(TransferSentFragment object, Pair serializable) {
        boolean bl = (Boolean)(serializable = (Boolean)((Pair)serializable).getSecond());
        if (!bl) {
            object = ((TransferSentFragment)object).i0();
            ((b)object).H1();
        }
        return Unit.a;
    }

    private static final b o0(TransferSentFragment object) {
        Object object2 = ((Fragment)object).getViewLifecycleOwner();
        Intrinsics.g(object2, "getViewLifecycleOwner(...)");
        object2 = androidx.lifecycle.v.a((androidx.lifecycle.u)object2);
        object = ((TransferSentFragment)object).h0();
        b b9 = new b((n0)object2, true, (CopyOnWriteArrayList)object);
        return b9;
    }

    private static final k q0(TransferSentFragment y02) {
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        v0 v02 = new v0(y02);
        return (k)v02.a(k.class);
    }

    private final void r0() {
        Object object = this.h0();
        boolean bl = ((CopyOnWriteArrayList)object).isEmpty();
        if (bl) {
            object = (i)this.getMViewBinding();
            if (object != null && (object = ((i)object).c) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (i)this.getMViewBinding();
            if (object != null && (object = ((i)object).c) != null) {
                jg.c.g((View)object);
            }
        }
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).b) != null) {
            ((RecyclerView)object).setItemAnimator(null);
            object3 = ((View)object).getContext();
            int n8 = 1;
            object2 = new LinearLayoutManager((Context)object3, n8, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.i0();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        object = this.j0().u();
        object2 = new w(this);
        object3 = new TransferSentFragment$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.j0().v();
        object2 = new x(this);
        object3 = new TransferSentFragment$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.j0().o();
        object2 = new y(this);
        object3 = new TransferSentFragment$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        this.r0();
    }

    public i k0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.h0();
        Collection collection = mv.b.a.d();
        copyOnWriteArrayList.addAll(collection);
        this.i0().notifyDataSetChanged();
        this.r0();
    }

    public final void p0() {
        Object object;
        Object object2 = object = mv.b.a.d();
        object2 = (Collection)object;
        int n8 = object2.isEmpty();
        if (n8 == 0) {
            Object object3;
            object2 = this.i0().getData();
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
            this.h0().clear();
            object2 = this.h0();
            object = CollectionsKt.U0((Collection)object);
            ((CopyOnWriteArrayList)object2).addAll(object);
            object = this.i0();
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        this.r0();
    }
}

