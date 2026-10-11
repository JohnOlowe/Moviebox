/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$r;
import bt.b;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.ui.adapter.o;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$b;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$c;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$d;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv_pugc.ui.fragment.c0;
import com.transsion.shorttv_pugc.ui.fragment.d0;
import com.transsion.shorttv_pugc.ui.fragment.e0;
import com.transsion.shorttv_pugc.ui.fragment.f0;
import com.transsion.shorttv_pugc.ui.fragment.g0;
import com.transsion.shorttv_pugc.ui.fragment.h0;
import com.transsion.shorttv_pugc.ui.widget.UGCVideoDetailHorLoadMoreView;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import ms.w;
import ot.b$b;
import p6.d;
import q6.a;
import r6.f;
import r6.g;

public final class ShotTvDialogListFragment
extends PageStatusFragment {
    public static final ShotTvDialogListFragment$a p;
    private final Lazy i;
    private o j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private final b o;

    static {
        ShotTvDialogListFragment$a shotTvDialogListFragment$a;
        p = shotTvDialogListFragment$a = new ShotTvDialogListFragment$a(null);
    }

    public ShotTvDialogListFragment() {
        Object object = Reflection.b(ShortTvViewModel.class);
        Object object2 = new ShotTvDialogListFragment$special$$inlined$activityViewModels$default$1(this);
        ShotTvDialogListFragment$special$$inlined$activityViewModels$default$2 shotTvDialogListFragment$special$$inlined$activityViewModels$default$2 = new ShotTvDialogListFragment$special$$inlined$activityViewModels$default$2(this);
        this.i = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, shotTvDialogListFragment$special$$inlined$activityViewModels$default$2);
        ShotTvDialogListFragment$b shotTvDialogListFragment$b = new ShotTvDialogListFragment$b(this);
        object2 = object;
        this.o = object = new b(0.6f, shotTvDialogListFragment$b, false, 4, null);
    }

    public static /* synthetic */ void f0(ShotTvDialogListFragment shotTvDialogListFragment, o o8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShotTvDialogListFragment.v0(shotTvDialogListFragment, o8, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void g0(LinearLayoutManager linearLayoutManager, int n8) {
        ShotTvDialogListFragment.z0(linearLayoutManager, n8);
    }

    public static /* synthetic */ Unit h0(ShotTvDialogListFragment shotTvDialogListFragment, Pair pair) {
        return ShotTvDialogListFragment.s0(shotTvDialogListFragment, pair);
    }

    public static /* synthetic */ void i0(LinearLayoutManager linearLayoutManager, int n8) {
        ShotTvDialogListFragment.y0(linearLayoutManager, n8);
    }

    public static /* synthetic */ void j0(ShotTvDialogListFragment shotTvDialogListFragment) {
        ShotTvDialogListFragment.x0(shotTvDialogListFragment);
    }

    public static /* synthetic */ void k0(ShotTvDialogListFragment shotTvDialogListFragment) {
        ShotTvDialogListFragment.w0(shotTvDialogListFragment);
    }

    public static final /* synthetic */ o l0(ShotTvDialogListFragment shotTvDialogListFragment) {
        return shotTvDialogListFragment.j;
    }

    public static final /* synthetic */ ShortTvViewModel m0(ShotTvDialogListFragment shotTvDialogListFragment) {
        return shotTvDialogListFragment.q0();
    }

    public static final /* synthetic */ void n0(ShotTvDialogListFragment shotTvDialogListFragment) {
        shotTvDialogListFragment.t0();
    }

    public static final /* synthetic */ void o0(ShotTvDialogListFragment shotTvDialogListFragment) {
        shotTvDialogListFragment.u0();
    }

    private final ShortTvViewModel q0() {
        return (ShortTvViewModel)this.i.getValue();
    }

    private final int r0(RecyclerView recyclerView) {
        int n8;
        int n9 = yr.a.a(68);
        if (n9 > 0) {
            n8 = recyclerView.getHeight() / n9;
        } else {
            n8 = 0;
            recyclerView = null;
        }
        return n8;
    }

    private static final Unit s0(ShotTvDialogListFragment object, Pair object2) {
        block33: {
            block35: {
                int n8;
                int n9;
                int n10;
                Object object3;
                int n11;
                Object object4;
                int n12;
                block36: {
                    Object object5;
                    block32: {
                        int n13;
                        block38: {
                            block37: {
                                int n14;
                                Object object6;
                                block34: {
                                    if (object2 == null) break block33;
                                    object6 = ((Pair)object2).getFirst();
                                    n12 = object6 instanceof b.b;
                                    if (n12 != 0 || (object6 = (Collection)((Pair)object2).getSecond()) != null && (n12 = object6.isEmpty()) == 0) break block34;
                                    object2 = ((ShotTvDialogListFragment)object).j;
                                    if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                                        ((f)object2).v();
                                    }
                                    if ((object2 = ((ShotTvDialogListFragment)object).j) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                                        ((f)object2).z(false);
                                    }
                                    if ((object = ((ShotTvDialogListFragment)object).j) != null && (object = ((BaseQuickAdapter)object).o0()) != null) {
                                        ((g)object).e(false);
                                    }
                                    break block33;
                                }
                                object2 = (List)((Pair)object2).getSecond();
                                n12 = 0;
                                object6 = null;
                                if (object2 != null) {
                                    object2 = (Iterable)object2;
                                    object4 = new ArrayList();
                                    object2 = object2.iterator();
                                    while ((n11 = object2.hasNext()) != 0) {
                                        Object e9 = object2.next();
                                        object3 = e9;
                                        object3 = (ShorttvModel$UGCVideo)e9;
                                        n13 = ((ShotTvDialogListFragment)object).k;
                                        n14 = ((ShotTvDialogListFragment)object).l;
                                        n10 = ((ShorttvModel$UGCVideo)object3).getEp();
                                        if (n13 > n10 || n10 > n14) continue;
                                        object4.add(e9);
                                    }
                                } else {
                                    n9 = 0;
                                    object4 = null;
                                }
                                if (object4 == null || (n8 = object4.isEmpty()) != 0) break block35;
                                object2 = (w)((PageStatusFragment)object).getMViewBinding();
                                if (object2 != null && (object2 = ((w)object2).b) != null) {
                                    yr.b.b((View)object2);
                                }
                                object2 = ((ShotTvDialogListFragment)object).j;
                                n11 = 1;
                                if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null || (object2 = ShortTvExtKt.i((List)object2, object4)) == null) break block36;
                                n10 = object2.size();
                                if (n10 <= n11) break block32;
                                object3 = object2;
                                object3 = ((Iterable)object2).iterator();
                                n13 = object3.hasNext() ? 1 : 0;
                                if (n13 == 0) {
                                    object3 = CollectionsKt.l();
                                } else {
                                    boolean bl;
                                    object5 = new ArrayList();
                                    Object object7 = object3.next();
                                    while (bl = object3.hasNext()) {
                                        Object e10 = object3.next();
                                        Object object8 = e10;
                                        object8 = (Number)e10;
                                        int n15 = ((Number)object8).intValue();
                                        n14 = ((Number)object7).intValue();
                                        object7 = n15 -= n14;
                                        object5.add(object7);
                                        object7 = e10;
                                    }
                                    object3 = object5;
                                }
                                object3 = (Iterable)object3;
                                n13 = object3 instanceof Collection;
                                if (n13 == 0) break block37;
                                object5 = object3;
                                object5 = (Collection)object3;
                                n13 = object5.isEmpty() ? 1 : 0;
                                if (n13 != 0) break block38;
                            }
                            object3 = ((Iterable)object3).iterator();
                            while ((n13 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                                object5 = (Number)object3.next();
                                n13 = ((Number)object5).intValue();
                                if (n13 == n11) {
                                    continue;
                                }
                                break block32;
                            }
                        }
                        object3 = ((ShotTvDialogListFragment)object).j;
                        if (object3 == null) break block36;
                        object5 = (Number)CollectionsKt.i0((List)object2);
                        n13 = ((Number)object5).intValue();
                        n8 = object2.size();
                        ((RecyclerView$Adapter)object3).notifyItemRangeInserted(n13, n8);
                        break block36;
                    }
                    object2 = ((Iterable)object2).iterator();
                    while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                        object3 = (Number)object2.next();
                        n10 = ((Number)object3).intValue();
                        object5 = ((ShotTvDialogListFragment)object).j;
                        if (object5 == null) continue;
                        ((RecyclerView$Adapter)object5).notifyItemInserted(n10);
                    }
                }
                if ((object2 = ((ShotTvDialogListFragment)object).j) != null && (object2 = ((BaseQuickAdapter)object2).o0()) != null) {
                    ((g)object2).e(false);
                }
                if ((object2 = (ShorttvModel$UGCVideo)CollectionsKt.v0(object4)) != null) {
                    n8 = ((ShorttvModel$UGCVideo)object2).getEp();
                    object2 = n8;
                } else {
                    n8 = 0;
                    object2 = null;
                }
                object4 = (ShorttvModel$UGCVideo)CollectionsKt.k0(object4);
                if (object4 != null) {
                    n9 = ((ShorttvModel$UGCVideo)object4).getEp();
                    object4 = n9;
                } else {
                    n9 = 0;
                    object4 = null;
                }
                object3 = (ShorttvModel$UGCVideo)CollectionsKt.v0(super.q0().p());
                if (object3 != null) {
                    n10 = ((ShorttvModel$UGCVideo)object3).getEp();
                    object3 = n10;
                } else {
                    n10 = 0;
                    object3 = null;
                }
                n10 = Intrinsics.c(object2, object3) ? 1 : 0;
                if (n10 != 0) {
                    object2 = ((ShotTvDialogListFragment)object).j;
                    if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                        f.u((f)object2, false, n11, null);
                    }
                    if ((object = ((ShotTvDialogListFragment)object).j) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        ((f)object).z(false);
                    }
                } else {
                    n12 = ((ShotTvDialogListFragment)object).l;
                    if (object2 != null && (n8 = ((Integer)object2).intValue()) == n12) {
                        object = ((ShotTvDialogListFragment)object).j;
                        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                            ((f)object).z(false);
                        }
                    } else {
                        n8 = ((ShotTvDialogListFragment)object).k;
                        if (object4 != null && (n12 = ((Integer)object4).intValue()) == n8) {
                            object = ((ShotTvDialogListFragment)object).j;
                            if (object != null && (object = ((BaseQuickAdapter)object).o0()) != null) {
                                ((g)object).d(false);
                            }
                        } else {
                            object = ((ShotTvDialogListFragment)object).j;
                            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                                ((f)object).s();
                            }
                        }
                    }
                }
                break block33;
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private final void t0() {
        int n8;
        int n9;
        Object object = this.j;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (ShorttvModel$UGCVideo)CollectionsKt.v0((List)object)) != null && (n9 = ((ShorttvModel$UGCVideo)object).getEp()) == (n8 = this.l)) {
            return;
        }
        object = this.q0().r();
        Object object2 = this.j;
        n8 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (ShorttvModel$UGCVideo)CollectionsKt.v0((List)object2)) != null ? ((ShorttvModel$UGCVideo)object2).getEp() : this.k;
        int n10 = n8 + 10;
        int n11 = this.l;
        n10 = Math.min(n10, n11);
        this.q0().Z((String)object, n8, n10);
    }

    private final void u0() {
        int n8;
        int n9;
        Object object = this.j;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (ShorttvModel$UGCVideo)CollectionsKt.k0((List)object)) != null) {
            n9 = ((ShorttvModel$UGCVideo)object).getEp();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        int n10 = 1;
        if (object == null) {
            n9 = this.k;
            n8 = n9 + 10;
        } else {
            n8 = this.k;
            int n11 = (Integer)object;
            if (n11 == n8) {
                return;
            }
            n9 = (Integer)object - n10;
            n8 = this.k;
            n8 = Math.max(n9, n8);
            n9 = n8 + -10;
            n11 = this.k;
            n9 = Math.max(n9, n11);
        }
        Object object2 = this.j;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).o0()) != null) {
            ((g)object2).e(n10 != 0);
        }
        String string2 = this.q0().r();
        this.q0().Z(string2, n9, n8);
    }

    private static final void v0(ShotTvDialogListFragment shotTvDialogListFragment, o object, BaseQuickAdapter object2, View object3, int n8) {
        block5: {
            long l8;
            String string2;
            block4: {
                string2 = "<unused var>";
                Intrinsics.h(object2, string2);
                Intrinsics.h(object3, string2);
                l8 = shotTvDialogListFragment.m;
                long l9 = 0L;
                long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (l10 == false) break block4;
                l8 = System.currentTimeMillis();
                l9 = shotTvDialogListFragment.m;
                long l11 = (l8 -= l9) - (l9 = 1000L);
                l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l10 <= 0) break block5;
            }
            shotTvDialogListFragment.m = l8 = System.currentTimeMillis();
            object = (ShorttvModel$UGCVideo)((BaseQuickAdapter)object).getData().get(n8);
            object2 = ut.a.a;
            object3 = shotTvDialogListFragment.q0().I();
            if (object3 == null) {
                object3 = "";
            }
            String string3 = "item";
            string2 = "up Next";
            ((ut.a)object2).a(string3, (ShorttvModel$UGCVideo)object, string2, (String)object3);
            shotTvDialogListFragment.A0((ShorttvModel$UGCVideo)object);
        }
    }

    private static final void w0(ShotTvDialogListFragment shotTvDialogListFragment) {
        shotTvDialogListFragment.t0();
    }

    private static final void x0(ShotTvDialogListFragment shotTvDialogListFragment) {
        shotTvDialogListFragment.u0();
    }

    private static final void y0(LinearLayoutManager linearLayoutManager, int n8) {
        linearLayoutManager.scrollToPositionWithOffset(n8, 0);
    }

    private static final void z0(LinearLayoutManager linearLayoutManager, int n8) {
        linearLayoutManager.scrollToPositionWithOffset(n8, 0);
    }

    public final void A0(ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        Intrinsics.h(shorttvModel$UGCVideo, "item");
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof ShortTvEpisodeListDialog;
        if (bl) {
            fragment = this.getParentFragment();
            String string2 = "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog";
            Intrinsics.f(fragment, string2);
            fragment = (ShortTvEpisodeListDialog)fragment;
            ((ShortTvEpisodeListDialog)fragment).n0(shorttvModel$UGCVideo);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
    }

    public void initViewModel() {
        LiveData liveData = this.q0().u();
        u u8 = this.getViewLifecycleOwner();
        c0 c02 = new c0(this);
        ShotTvDialogListFragment$d shotTvDialogListFragment$d = new ShotTvDialogListFragment$d(c02);
        liveData.j(u8, shotTvDialogListFragment$d);
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object != null) {
            object2 = "start";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = this.k;
        }
        this.k = n8;
        object = this.getArguments();
        if (object != null) {
            object2 = "end";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = this.l;
        }
        this.l = n8;
        object = this.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager((Context)object);
        object = (w)this.getMViewBinding();
        int n9 = 1;
        if (object != null) {
            ShotTvDialogListFragment$c shotTvDialogListFragment$c;
            int n10;
            Object object4;
            int n11;
            int n12;
            Object object5;
            Object object6;
            int n13;
            ((w)object).c.setLayoutManager(linearLayoutManager);
            object3 = ((w)object).c;
            Object object7 = this.o;
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object7);
            object3 = ((w)object).c;
            object7 = new o();
            Object object8 = this.q0().z();
            Object object9 = new ArrayList();
            object8 = object8.iterator();
            while ((n13 = object8.hasNext()) != 0) {
                object6 = object8.next();
                object5 = object6;
                object5 = (ShorttvModel$UGCVideo)object6;
                n12 = this.k;
                int n14 = this.l;
                n11 = ((ShorttvModel$UGCVideo)object5).getEp();
                if (n12 > n11 || n11 > n14) continue;
                object9.add(object6);
            }
            int n15 = object9.isEmpty();
            if (n15 != 0) {
                object8 = this.q0().r();
                n13 = this.k;
                n11 = n13 + 10;
                n12 = this.l;
                n11 = Math.min(n11, n12);
                object4 = this.q0();
                ((ShortTvViewModel)object4).Z((String)object8, n13, n11);
                object8 = ((w)object).b;
                object6 = "loading";
                Intrinsics.g(object8, object6);
                yr.b.e((View)object8);
            }
            ((BaseQuickAdapter)object7).n1((Collection)object9);
            this.j = object7;
            object8 = ((Iterable)this.q0().z()).iterator();
            while ((n10 = object8.hasNext()) != 0) {
                object9 = (ShorttvModel$UGCVideo)object8.next();
                n13 = ((ShorttvModel$UGCVideo)object9).getEp();
                object5 = (Integer)this.q0().s().f();
                if (object5 != null && n13 == (n11 = ((Integer)object5).intValue())) {
                    n13 = n9;
                } else {
                    n13 = 0;
                    object6 = null;
                }
                ((ShorttvModel$UGCVideo)object9).setSelected(n13 != 0);
            }
            object8 = new d0(this, (o)object7);
            ((BaseQuickAdapter)object7).w1((d)object8);
            object8 = ((BaseQuickAdapter)object7).h0();
            object9 = new UGCVideoDetailHorLoadMoreView();
            ((f)object8).C((a)object9);
            ((BaseQuickAdapter)object7).h0().z(n9 != 0);
            ((BaseQuickAdapter)object7).h0().y(n9 != 0);
            ((BaseQuickAdapter)object7).h0().E(3);
            object8 = ((BaseQuickAdapter)object7).h0();
            object9 = new e0(this);
            ((f)object8).D((p6.f)object9);
            ((BaseQuickAdapter)object7).o0().d(n9 != 0);
            object8 = ((BaseQuickAdapter)object7).o0();
            n10 = 2;
            ((g)object8).c(n10);
            object8 = ((BaseQuickAdapter)object7).o0();
            object9 = new f0(this);
            ((g)object8).b((p6.g)object9);
            object8 = (Integer)this.q0().s().f();
            n15 = object8 != null ? (Integer)object8 : n9;
            n10 = this.k;
            n13 = n15 - n10;
            n11 = this.l;
            if (n15 <= n11 && n10 <= n15) {
                n11 = n11 - n10 + n9;
                object8 = ((w)object).c;
                object9 = "rv";
                Intrinsics.g(object8, (String)object9);
                n15 = this.r0((RecyclerView)object8);
                if (n13 <= (n11 -= n15)) {
                    object8 = ((w)object).c;
                    object9 = new g0(linearLayoutManager, n13);
                    ((View)object8).post((Runnable)object9);
                } else {
                    object8 = ((w)object).c;
                    object9 = new h0(linearLayoutManager, n11);
                    ((View)object8).post((Runnable)object9);
                }
            }
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object7);
            object7 = new Ref$BooleanRef();
            object6 = new Object();
            object4 = ((w)object).c;
            n15 = 3;
            n11 = 3;
            object3 = shotTvDialogListFragment$c;
            object9 = this;
            shotTvDialogListFragment$c = new ShotTvDialogListFragment$c(linearLayoutManager, (Ref$BooleanRef)object7, n15, this, (Ref$BooleanRef)object6, n11);
            ((RecyclerView)object4).addOnScrollListener(shotTvDialogListFragment$c);
            float f9 = 500.0f;
            int n16 = com.blankj.utilcode.util.i.e(f9);
            object = ((w)object).c.getLayoutParams();
            ((ViewGroup.LayoutParams)object).height = n16;
        }
        this.n = n9;
    }

    public w p0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = w.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
    }
}

