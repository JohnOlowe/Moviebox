/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.adapter.e;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.e0;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import hj.i;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import qv.h;

public final class UGCImmVideoSettingSubtitleFragment
extends BaseFragment {
    private final Lazy a;
    private final Lazy b;
    private e c;
    private Function1 d;
    private Function0 e;

    public UGCImmVideoSettingSubtitleFragment() {
        Object object = Reflection.b(UGCImmVideoDetailViewModel.class);
        Lambda lambda = new UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(a.class);
        super(this);
        super(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    public static /* synthetic */ void a0(List list2, UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCImmVideoSettingSubtitleFragment.e0(list2, uGCImmVideoSettingSubtitleFragment, baseQuickAdapter, view, n8);
    }

    private final a b0() {
        return (a)this.b.getValue();
    }

    private final void d0() {
        e0 e02;
        int n8;
        Object object;
        Object object2;
        block8: {
            boolean bl;
            Object object3;
            int n9;
            Object object4;
            object2 = (List)this.b0().d().f();
            if (object2 == null) {
                return;
            }
            object = (h)this.getMViewBinding();
            n8 = 0;
            e02 = null;
            if (object != null && (object = ((h)object).b) != null) {
                object4 = ((View)object).getContext();
                n9 = 1;
                object3 = new LinearLayoutManager((Context)object4, n9, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            }
            object = (eu.a)this.b0().c().f();
            object3 = object2.iterator();
            while (bl = object3.hasNext()) {
                Object object5;
                object4 = ((eu.a)object3.next()).b().getId();
                if (object != null && (object5 = ((eu.a)object).b()) != null) {
                    object5 = ((SubtitleDownloadTable)object5).getId();
                } else {
                    n9 = 0;
                    object5 = null;
                }
                bl = Intrinsics.c(object4, object5);
                if (!bl) {
                    ++n8;
                    continue;
                }
                break block8;
            }
            n8 = -1;
        }
        object = new e((List)object2);
        if (n8 >= 0) {
            ((e)object).D1(n8);
        }
        e02 = new e0((List)object2, this);
        ((BaseQuickAdapter)object).w1(e02);
        this.c = object;
        object2 = (h)this.getMViewBinding();
        if (object2 != null && (object2 = ((h)object2).b) != null) {
            object = this.c;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private static final void e0(List object, UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Object object4 = "view";
        Intrinsics.h(object3, (String)object4);
        int n9 = object2 instanceof e;
        object2 = n9 != 0 ? (e)object2 : null;
        if (object2 != null) {
            ((e)object2).D1(n8);
        }
        object = (eu.a)object.get(n8);
        object2 = i.a;
        object3 = TuplesKt.a("dialog_name", "half_screen");
        Object object5 = TuplesKt.a("module_name", "subtitle");
        object4 = ((eu.a)object).b().getLanName();
        object4 = TuplesKt.a("type", object4);
        int n10 = 3;
        Pair[] pairArray = new Pair[n10];
        pairArray[0] = object3;
        pairArray[1] = object5;
        n9 = 2;
        pairArray[n9] = object4;
        object3 = MapsKt.l(pairArray);
        object5 = "/ugc_video/immersive_detail";
        ((i)object2).p((String)object5, (Map)object3);
        object2 = uGCImmVideoSettingSubtitleFragment.d;
        if (object2 != null) {
            object2.invoke(object);
        }
        if ((object = uGCImmVideoSettingSubtitleFragment.e) != null) {
            object.invoke();
        }
    }

    public h c0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void f0(Function0 function0) {
        this.e = function0;
    }

    public final void g0(Function1 function1) {
        this.d = function1;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void initListener() {
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.d0();
    }

    public void lazyLoadData() {
    }
}

