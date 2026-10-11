/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.adapter.h;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment$c;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment$d;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.p1;
import com.transsion.ugcvideodetail.fragment.q1;
import com.transsion.ugcvideodetail.fragment.r1;
import com.transsion.ugcvideodetail.fragment.s1;
import com.transsion.ugcvideodetail.fragment.t1;
import com.transsion.ugcvideodetail.fragment.u1;
import com.transsion.ugcvideodetail.fragment.v1;
import com.transsion.ugcvideodetail.fragment.w1;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import dk.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import jg.c;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import p6.d;
import qv.k;

public final class UGCVideoDialogPlayListTabFragment
extends BaseBottomDialogFragment {
    public static final UGCVideoDialogPlayListTabFragment$a j;
    private final Lazy b;
    private final Lazy c;
    private h d;
    private int e;
    private boolean f;
    private boolean g;
    private UGCVideoPlayFrom h;
    private List i;

    static {
        UGCVideoDialogPlayListTabFragment$a uGCVideoDialogPlayListTabFragment$a;
        j = uGCVideoDialogPlayListTabFragment$a = new UGCVideoDialogPlayListTabFragment$a(null);
    }

    public UGCVideoDialogPlayListTabFragment() {
        Object object = Reflection.b(UGCVideoDetailViewModel.class);
        Lambda lambda = new UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(UGCLocalVideoDetailViewModel.class);
        super(this);
        super(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = UGCVideoPlayFrom.ON_LINE_VIDEO;
        this.h = object;
        object = new ArrayList();
        this.i = object;
    }

    private static final void A0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, View view) {
        BaseBottomDialogFragment.m0(uGCVideoDialogPlayListTabFragment, false, 1, null);
    }

    private final void B0() {
        int n8 = 0;
        int n9 = 1;
        Object object = new h(null, n9, null);
        Object object2 = new q1(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        this.d = object;
        object = (k)this.getMViewBinding();
        if (object != null && (object = ((k)object).e) != null) {
            Context context = ((View)object).getContext();
            object2 = new LinearLayoutManager(context, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.d;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            n8 = a.b(8);
            n9 = a.b(12);
            UGCVideoDialogPlayListTabFragment$c uGCVideoDialogPlayListTabFragment$c = new UGCVideoDialogPlayListTabFragment$c(n9, n8);
            ((RecyclerView)object).addItemDecoration(uGCVideoDialogPlayListTabFragment$c);
        }
    }

    private static final void C0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, BaseQuickAdapter object, View view, int n8) {
        String string2 = "adapter";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, "view");
        object = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        boolean bl = ((com.transsion.baseui.util.c)object).a(n9, l8);
        if (bl) {
            return;
        }
        uGCVideoDialogPlayListTabFragment.e = n8;
        object = uGCVideoDialogPlayListTabFragment.d;
        if (object != null) {
            ((h)object).D1(n8);
        }
        uGCVideoDialogPlayListTabFragment.F0(n8);
    }

    private static final Unit D0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, Integer n8) {
        int n9;
        if (n8 != null) {
            n9 = n8;
        } else {
            n9 = 0;
            n8 = null;
        }
        uGCVideoDialogPlayListTabFragment.I0(n9);
        return Unit.a;
    }

    private static final Unit E0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, List list2) {
        boolean bl;
        Collection collection = list2;
        collection = list2;
        if (collection != null && !(bl = collection.isEmpty())) {
            uGCVideoDialogPlayListTabFragment.i = list2;
            int n8 = list2.size();
            uGCVideoDialogPlayListTabFragment.I0(n8);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void F0(int n8) {
        Object object;
        int n9;
        Object object2;
        Object object3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayListTabFragment_");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = object3 = this.getChildFragmentManager().k0(string2);
        if (object3 == null) {
            int n10;
            object3 = this.h;
            object2 = UGCVideoDialogPlayListTabFragment$b.a;
            n9 = ((Enum)object3).ordinal();
            int n11 = 1;
            if ((n9 = object2[n9]) != n11) {
                n10 = 2;
                if (n9 != n10) {
                    NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
                    throw noWhenBranchMatchedException;
                }
                object3 = this.i;
                n9 = object3.size();
            } else {
                object3 = (Integer)this.y0().N().f();
                if (object3 != null) {
                    n9 = (Integer)object3;
                } else {
                    n9 = 0;
                    object3 = null;
                }
            }
            n10 = n8 * 50 + n11;
            n11 = (n8 + 1) * 50;
            n9 = Math.min(n11, n9);
            object2 = UGCVideoDialogPlayListFragment.l;
            UGCVideoPlayFrom uGCVideoPlayFrom = this.h;
            ref$ObjectRef.element = object = ((UGCVideoDialogPlayListFragment$a)object2).a(n8, n10, n9, uGCVideoPlayFrom);
        }
        this.z0();
        object = (Fragment)ref$ObjectRef.element;
        n8 = ((Fragment)object).isAdded() ? 1 : 0;
        if (n8 != 0) {
            object = this.getChildFragmentManager().p();
            Fragment fragment = (Fragment)ref$ObjectRef.element;
            object = ((w)object).y(fragment);
            ((w)object).l();
        } else {
            object = this.getChildFragmentManager().p();
            n9 = R$id.fragmentContainer;
            object2 = (Fragment)ref$ObjectRef.element;
            object = ((w)object).c(n9, (Fragment)object2, string2);
            ((w)object).l();
        }
        object = this.h;
        UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object == uGCVideoPlayFrom && (n8 = (object = ref$ObjectRef.element) instanceof UGCVideoDialogPlayListFragment) != 0) {
            object = this.getView();
            if (object == null) return;
            v1 v12 = new v1(ref$ObjectRef);
            ((View)object).post(v12);
            return;
        }
        object = ref$ObjectRef.element;
        n8 = object instanceof UGCVideoDialogPlayListFragment;
        if (n8 == 0) return;
        object = this.getView();
        if (object == null) return;
        w1 w12 = new w1(ref$ObjectRef);
        ((View)object).post(w12);
    }

    private static final void G0(Ref$ObjectRef ref$ObjectRef) {
        ((UGCVideoDialogPlayListFragment)ref$ObjectRef.element).s0();
        ((UGCVideoDialogPlayListFragment)ref$ObjectRef.element).K0();
    }

    private static final void H0(Ref$ObjectRef ref$ObjectRef) {
        ((UGCVideoDialogPlayListFragment)ref$ObjectRef.element).K0();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void I0(int var1_1) {
        block44: {
            block43: {
                var2_2 = 2;
                var3_3 = 1;
                var4_4 = 0;
                var5_5 /* !! */  = null;
                var6_6 = 50;
                if (var1_1 /* !! */  <= 0) {
                    return;
                }
                if (var1_1 /* !! */  <= var6_6) {
                    var7_7 = (k)this.getMViewBinding();
                    if (var7_7 != null && (var7_7 = var7_7.e) != null) {
                        jg.c.g((View)var7_7);
                    }
                    var7_7 = new Ref$ObjectRef();
                    var8_9 = this.getChildFragmentManager();
                    var9_11 = "PlayListTabFragment_0";
                    var7_7.element = var8_9 = var8_9.k0(var9_11);
                    if (var8_9 == null) {
                        var8_9 = UGCVideoDialogPlayListFragment.l;
                        var10_13 = this.h;
                        var7_7.element = var11_15 /* !! */  = var8_9.a(0, var3_3, var1_1 /* !! */ , var10_13);
                    }
                    if ((var1_1 /* !! */  = (int)(var11_15 /* !! */  = (Fragment)var7_7.element).isAdded()) != 0) {
                        var11_15 /* !! */  = this.getChildFragmentManager().p();
                        var5_5 /* !! */  = (Fragment)var7_7.element;
                        var11_15 /* !! */  = var11_15 /* !! */ .y(var5_5 /* !! */ );
                        var11_15 /* !! */ .l();
                    } else {
                        var11_15 /* !! */  = this.getChildFragmentManager().p();
                        var4_4 = R$id.fragmentContainer;
                        var8_9 = (Fragment)var7_7.element;
                        var11_15 /* !! */  = var11_15 /* !! */ .c(var4_4, (Fragment)var8_9, var9_11);
                        var11_15 /* !! */ .l();
                    }
                    var1_1 /* !! */  = (int)this.g;
                    if (var1_1 /* !! */  == 0) {
                        var11_15 /* !! */  = this.h;
                        var5_5 /* !! */  = UGCVideoPlayFrom.ON_LINE_VIDEO;
                        if (var11_15 /* !! */  == var5_5 /* !! */  && (var1_1 /* !! */  = (var11_15 /* !! */  = var7_7.element) instanceof UGCVideoDialogPlayListFragment) != 0) {
                            var11_15 /* !! */  = this.getView();
                            if (var11_15 /* !! */  != null) {
                                var5_5 /* !! */  = new t1((Ref$ObjectRef)var7_7);
                                var11_15 /* !! */ .post((Runnable)var5_5 /* !! */ );
                            }
                        } else {
                            var11_15 /* !! */  = var7_7.element;
                            var1_1 /* !! */  = var11_15 /* !! */  instanceof UGCVideoDialogPlayListFragment;
                            if (var1_1 /* !! */  != 0 && (var11_15 /* !! */  = this.getView()) != null) {
                                var5_5 /* !! */  = new u1((Ref$ObjectRef)var7_7);
                                var11_15 /* !! */ .post((Runnable)var5_5 /* !! */ );
                            }
                        }
                        this.g = var3_3;
                    }
                    return;
                }
                var9_12 = (k)this.getMViewBinding();
                if (var9_12 != null && (var9_12 = var9_12.e) != null) {
                    jg.c.k((View)var9_12);
                }
                var12_17 = (var1_1 /* !! */  + 49) / var6_6;
                var9_12 = RangesKt.t(0, var12_17);
                var13_18 = CollectionsKt.v((Iterable)var9_12, 10);
                var10_14 = new ArrayList<Object[]>(var13_18);
                var9_12 = var9_12.iterator();
                while ((var13_18 = (int)var9_12.hasNext()) != 0) {
                    var14_19 = var9_12;
                    var13_18 = ((IntIterator)var9_12).a();
                    var15_20 = var13_18 * 50 + var3_3;
                    var13_18 = Math.min((var13_18 + var3_3) * var6_6, var1_1 /* !! */ );
                    var16_21 = StringCompanionObject.a;
                    var16_21 = Locale.US;
                    var17_22 = var15_20;
                    var14_19 = var13_18;
                    var18_23 = new Object[var2_2];
                    var18_23[0] = var17_22;
                    var18_23[var3_3] = var14_19;
                    var14_19 = Arrays.copyOf(var18_23, var2_2);
                    var14_19 = String.format((Locale)var16_21, "%d-%d", (Object[])var14_19);
                    var17_22 = "format(...)";
                    Intrinsics.g(var14_19, (String)var17_22);
                    var10_14.add((Object[])var14_19);
                }
                var11_16 = this.d;
                if (var11_16 != null) {
                    var9_12 = CollectionsKt.U0(var10_14);
                    var11_16.n1((Collection)var9_12);
                }
                if ((var1_1 /* !! */  = (int)this.f) != 0) {
                    var1_1 /* !! */  = var10_14.size();
                    var12_17 = this.e;
                    if (var12_17 >= 0 && var12_17 < var1_1 /* !! */ ) {
                        var11_16 = this.d;
                        if (var11_16 != null) {
                            var11_16.D1(var12_17);
                        }
                        return;
                    }
                }
                var11_16 = this.h;
                var9_12 = UGCVideoDialogPlayListTabFragment$b.a;
                var1_1 /* !! */  = var11_16.ordinal();
                var1_1 /* !! */  = (int)var9_12[var1_1 /* !! */ ];
                var12_17 = 0;
                var9_12 = null;
                if (var1_1 /* !! */  == var3_3) ** GOTO lbl148
                if (var1_1 /* !! */  != var2_2) ** GOTO lbl146
                var11_16 = (DownloadBean)this.w0().i().f();
                if (var11_16 != null) {
                    var11_16 = var11_16.getUgcVideoId();
                } else {
                    var1_1 /* !! */  = 0;
                    var11_16 = null;
                }
                var7_8 = ((Iterable)this.i).iterator();
                while ((var13_18 = (int)var7_8.hasNext()) != 0) {
                    var17_22 = var14_19 = var7_8.next();
                    var17_22 = (DownloadBean)var14_19;
                    if (var17_22 != null) {
                        var17_22 = var17_22.getUgcVideoId();
                        var15_20 = (int)Intrinsics.c(var17_22, var11_16);
                    } else {
                        var15_20 = 0;
                        var17_22 = null;
                    }
                    if (var15_20 == 0) continue;
                    break block43;
                }
                var13_18 = 0;
                var14_19 = null;
            }
            var1_1 /* !! */  = var14_19 instanceof DownloadBean;
            if (var1_1 /* !! */  != 0) {
                var14_19 = (DownloadBean)var14_19;
            } else {
                var13_18 = 0;
                var14_19 = null;
            }
            if (var14_19 != null) {
                var9_12 = var14_19.getUgcVideoPosition();
            }
            if (var9_12 != null) {
                var11_16 = var14_19.getUgcVideoPosition();
                Intrinsics.e(var11_16);
                var1_1 /* !! */  = (var11_16.intValue() - var3_3) / var6_6;
            } else {
                block45: {
                    var1_1 /* !! */  = var10_14.size();
                    var2_2 = this.e;
                    if (var2_2 >= 0 && var2_2 < var1_1 /* !! */ ) {
                        var1_1 /* !! */  = var3_3;
                    } else {
                        var1_1 /* !! */  = 0;
                        var11_16 = null;
                    }
                    if (var1_1 /* !! */  != 0) lbl-1000:
                    // 2 sources

                    {
                        while (true) {
                            var1_1 /* !! */  = var2_2;
                            break block44;
                            break;
                        }
                    }
                    while (true) {
                        var1_1 /* !! */  = 0;
                        var11_16 = null;
                        break block44;
                        break;
                    }
lbl146:
                    // 1 sources

                    var11_16 = new NoWhenBranchMatchedException();
                    throw var11_16;
lbl148:
                    // 1 sources

                    var11_16 = (UGCVideo)this.y0().G().f();
                    if (var11_16 != null) {
                        var11_16 = var11_16.getUgcVideoId();
                    } else {
                        var1_1 /* !! */  = 0;
                        var11_16 = null;
                    }
                    var7_8 = (List)this.y0().C().f();
                    if (var7_8 != null) {
                        var7_8 = ((Iterable)var7_8).iterator();
                        while ((var6_6 = (int)var7_8.hasNext()) != 0) {
                            var8_10 = var7_8.next();
                            var14_19 = var8_10;
                            var14_19 = var8_10.getUgcVideoId();
                            var13_18 = (int)Intrinsics.c(var14_19, var11_16);
                            if (var13_18 == 0) continue;
                            break block45;
                        }
                        var6_6 = 0;
                        var8_10 = null;
                    } else {
                        var6_6 = 0;
                        var8_10 = null;
                    }
                }
                if (var8_10 != null) {
                    var1_1 /* !! */  = var8_10.getPlayListPosition();
                    var9_12 = var1_1 /* !! */ ;
                }
                if (var9_12 != null) {
                    var11_16 = this.y0();
                    var2_2 = var8_10.getPlayListPosition();
                    var1_1 /* !! */  = var11_16.S(var2_2);
                } else {
                    var1_1 /* !! */  = var10_14.size();
                    var2_2 = this.e;
                    if (var2_2 >= 0 && var2_2 < var1_1 /* !! */ ) {
                        var1_1 /* !! */  = var3_3;
                    } else {
                        var1_1 /* !! */  = 0;
                        var11_16 = null;
                    }
                    if (var1_1 /* !! */  == 0) ** continue;
                    ** continue;
                }
            }
        }
        var2_2 = var10_14.size() - var3_3;
        this.e = var1_1 /* !! */  = RangesKt.m(var1_1 /* !! */ , 0, var2_2);
        var7_8 = this.d;
        if (var7_8 != null) {
            var7_8.D1(var1_1 /* !! */ );
        }
        this.f = var3_3;
        var1_1 /* !! */  = this.e;
        this.F0(var1_1 /* !! */ );
    }

    private static final void J0(Ref$ObjectRef ref$ObjectRef) {
        ((UGCVideoDialogPlayListFragment)ref$ObjectRef.element).s0();
        ((UGCVideoDialogPlayListFragment)ref$ObjectRef.element).K0();
    }

    private static final void K0(Ref$ObjectRef ref$ObjectRef) {
        ((UGCVideoDialogPlayListFragment)ref$ObjectRef.element).K0();
    }

    public static /* synthetic */ void o0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, View view) {
        UGCVideoDialogPlayListTabFragment.A0(uGCVideoDialogPlayListTabFragment, view);
    }

    public static /* synthetic */ void p0(Ref$ObjectRef ref$ObjectRef) {
        UGCVideoDialogPlayListTabFragment.G0(ref$ObjectRef);
    }

    public static /* synthetic */ Unit q0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, List list2) {
        return UGCVideoDialogPlayListTabFragment.E0(uGCVideoDialogPlayListTabFragment, list2);
    }

    public static /* synthetic */ void r0(Ref$ObjectRef ref$ObjectRef) {
        UGCVideoDialogPlayListTabFragment.H0(ref$ObjectRef);
    }

    public static /* synthetic */ Unit s0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, Integer n8) {
        return UGCVideoDialogPlayListTabFragment.D0(uGCVideoDialogPlayListTabFragment, n8);
    }

    public static /* synthetic */ void t0(Ref$ObjectRef ref$ObjectRef) {
        UGCVideoDialogPlayListTabFragment.K0(ref$ObjectRef);
    }

    public static /* synthetic */ void u0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoDialogPlayListTabFragment.C0(uGCVideoDialogPlayListTabFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void v0(Ref$ObjectRef ref$ObjectRef) {
        UGCVideoDialogPlayListTabFragment.J0(ref$ObjectRef);
    }

    private final UGCLocalVideoDetailViewModel w0() {
        return (UGCLocalVideoDetailViewModel)this.c.getValue();
    }

    private final UGCVideoDetailViewModel y0() {
        return (UGCVideoDetailViewModel)this.b.getValue();
    }

    private final void z0() {
        boolean bl;
        Object object = this.getChildFragmentManager().y0();
        Object object2 = "getFragments(...)";
        Intrinsics.g(object, (String)object2);
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            object2 = (Fragment)object.next();
            boolean bl2 = object2 instanceof UGCVideoDialogPlayListFragment;
            if (!bl2) continue;
            w w8 = this.getChildFragmentManager().p();
            object2 = w8.p((Fragment)object2);
            ((w)object2).l();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (k)this.getMViewBinding();
        if (object != null && (object = ((k)object).d) != null) {
            p1 p12 = new p1(this);
            ((View)object).setOnClickListener(p12);
        }
    }

    public void initViewData() {
        this.B0();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void initViewModel() {
        Object object = this.h;
        int[] nArray = UGCVideoDialogPlayListTabFragment$b.a;
        int n8 = ((Enum)object).ordinal();
        int n9 = 1;
        if ((n8 = nArray[n8]) == n9) {
            object = this.y0().N();
            r1 r12 = new r1(this);
            UGCVideoDialogPlayListTabFragment$d uGCVideoDialogPlayListTabFragment$d = new UGCVideoDialogPlayListTabFragment$d(r12);
            ((LiveData)object).j(this, uGCVideoDialogPlayListTabFragment$d);
            return;
        }
        n9 = 2;
        if (n8 == n9) {
            object = this.w0().k();
            s1 s12 = new s1(this);
            UGCVideoDialogPlayListTabFragment$d uGCVideoDialogPlayListTabFragment$d = new UGCVideoDialogPlayListTabFragment$d(s12);
            ((LiveData)object).j(this, uGCVideoDialogPlayListTabFragment$d);
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public void receiveArguments() {
        int n8;
        Object object;
        super.receiveArguments();
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = "VIDEO_FROM";
            n8 = ((BaseBundle)object2).getInt((String)object);
        } else {
            object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
            n8 = ((UGCVideoPlayFrom)((Object)object2)).getValue();
        }
        object = UGCVideoPlayFrom.ON_LINE_VIDEO;
        int n9 = ((UGCVideoPlayFrom)((Object)object)).getValue();
        if (n8 != n9) {
            object = UGCVideoPlayFrom.LOCAL_VIDEO;
        }
        this.h = object;
    }

    public void retryLoadData() {
    }

    public k x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = k.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

