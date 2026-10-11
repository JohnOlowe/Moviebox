/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.adapter.b;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1;
import com.transsion.ugcvideodetail.fragment.m;
import com.transsion.ugcvideodetail.fragment.n;
import com.transsion.ugcvideodetail.fragment.o;
import com.transsion.ugcvideodetail.fragment.p;
import com.transsion.ugcvideodetail.fragment.q;
import com.transsion.ugcvideodetail.fragment.r;
import com.transsion.ugcvideodetail.fragment.s;
import com.transsion.ugcvideodetail.fragment.t;
import com.transsion.ugcvideodetail.hepler.g;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import dk.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;
import qv.l;
import r6.f;

public final class UGCImmVideoDialogPlayListFragment
extends PageStatusFragment {
    public static final UGCImmVideoDialogPlayListFragment$a m;
    private final Lazy a;
    private final Lazy b;
    private b c;
    private sj.b d;
    private String e;
    private boolean f;
    private UGCImmVideo g;
    private int h;
    private int i;
    private int j;
    private final int k;
    private final c0 l;

    static {
        UGCImmVideoDialogPlayListFragment$a uGCImmVideoDialogPlayListFragment$a;
        m = uGCImmVideoDialogPlayListFragment$a = new UGCImmVideoDialogPlayListFragment$a(null);
    }

    public UGCImmVideoDialogPlayListFragment() {
        int n8;
        Object object = UGCImmVideoDetailViewModel.class;
        Object object2 = Reflection.b(object);
        Lambda lambda = new UGCImmVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new UGCImmVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object2 = FragmentViewModelLazyKt.a(this, (KClass)object2, lambda, lambda2);
        object2 = new UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1(this);
        object = Reflection.b(object);
        super((Function0)object2);
        super((Function0)object2, this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.f = n8 = 1;
        this.i = n8;
        this.j = 50;
        n8 = y.e() / 2;
        int n9 = dk.a.b(80);
        this.k = n8 -= n9;
        this.l = object = new m(this);
    }

    private static final Unit A0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            n8 = 2;
            UGCImmVideoDialogPlayListFragment.J0(uGCImmVideoDialogPlayListFragment, string2, null, n8, null);
        }
        return Unit.a;
    }

    private final void B0(List list2, boolean bl, boolean bl2) {
        Object object;
        int n8;
        Serializable serializable;
        int n9;
        boolean bl3 = bl;
        b b9 = this.c;
        if (b9 == null) {
            return;
        }
        Object object2 = b9.getData();
        boolean bl4 = object2.isEmpty();
        int n10 = 1;
        if (bl4) {
            object2 = list2;
            object2 = CollectionsKt.U0(list2);
            b9.n1((Collection)object2);
            if (bl) {
                if (bl2) {
                    f f9 = b9.h0();
                    f9.s();
                } else {
                    r6.f.u(b9.h0(), false, n10, null);
                    f f10 = b9.h0();
                    f10.z(false);
                }
            } else {
                r6.g g9 = b9.o0();
                g9.e(false);
            }
            return;
        }
        object2 = (Iterable)object2;
        Object object3 = new ArrayList();
        object2 = object2.iterator();
        while ((n9 = object2.hasNext()) != 0) {
            serializable = ((UGCImmVideo)object2.next()).getUgcVideo();
            if (serializable != null) {
                n9 = ((UGCVideo)serializable).videoUGCPosition();
                serializable = Integer.valueOf(n9);
            } else {
                n9 = 0;
                serializable = null;
            }
            if (serializable == null) continue;
            object3.add((UGCVideo)serializable);
        }
        object2 = CollectionsKt.W0(object3);
        object3 = list2;
        object3 = list2;
        serializable = new ArrayList();
        object3 = object3.iterator();
        while (true) {
            Integer n11;
            boolean bl5 = object3.hasNext();
            n8 = -1;
            if (!bl5) break;
            Object e9 = object3.next();
            object = e9;
            object = ((UGCImmVideo)e9).getUgcVideo();
            if (object != null) {
                n8 = ((UGCVideo)object).videoUGCPosition();
            }
            if (n8 <= 0 || (n8 = (int)(object2.contains(n11 = Integer.valueOf(n8)) ? 1 : 0)) != 0) continue;
            serializable.add(e9);
        }
        int n12 = serializable.isEmpty();
        if (n12 != 0) {
            if (bl3) {
                if (bl2) {
                    f f11 = b9.h0();
                    f11.s();
                } else {
                    r6.f.u(b9.h0(), false, n10, null);
                    f f12 = b9.h0();
                    f12.z(false);
                }
            } else {
                r6.g g10 = b9.o0();
                g10.e(false);
            }
            return;
        }
        if (bl3) {
            b9.q((Collection)((Object)serializable));
        } else {
            b9.o(0, (Collection)((Object)serializable));
        }
        if (bl3) {
            if (bl2) {
                object2 = b9.h0();
                ((f)object2).s();
            } else {
                r6.f.u(b9.h0(), false, n10, null);
                object2 = b9.h0();
                ((f)object2).z(false);
            }
        } else {
            object2 = b9.o0();
            ((r6.g)object2).e(false);
        }
        object2 = (UGCImmVideo)CollectionsKt.k0(b9.getData());
        if (object2 != null && (object2 = ((UGCImmVideo)object2).getUgcVideo()) != null) {
            n8 = ((UGCVideo)object2).videoUGCPosition();
        }
        if (n8 > n10) {
            object2 = b9.o0();
            ((r6.g)object2).d(n10 != 0);
        }
        object = lg.a.a;
        n12 = serializable.size();
        int n13 = b9.getData().size();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("insertCollectionList: isLoadDown=");
        ((StringBuilder)object3).append(bl3);
        ((StringBuilder)object3).append(", inserted=");
        ((StringBuilder)object3).append(n12);
        ((StringBuilder)object3).append(", adapterSize=");
        ((StringBuilder)object3).append(n13);
        ((StringBuilder)object3).append(", firstPosition=");
        ((StringBuilder)object3).append(n8);
        String string2 = ((StringBuilder)object3).toString();
        a$a.f((a$a)object, "UGCImmVideoDialogPlayListFragment", string2, false, 4, null);
    }

    private final void C0(String string2) {
        Object object;
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0 && (object = this.getMViewBinding()) != null && (object = this.c) != null && (object = (l)this.getMViewBinding()) != null && (object = ((l)object).c) != null) {
            t t8 = new t(this, string2);
            long l8 = 200L;
            ((View)object).postDelayed(t8, l8);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void D0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String object) {
        Throwable throwable2;
        block13: {
            int n8;
            Object object2;
            a$a a$a;
            Object object3 = uGCImmVideoDialogPlayListFragment.c;
            int n9 = -1;
            int n10 = 0;
            Unit unit = null;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                boolean bl;
                object3 = object3.iterator();
                int n11 = 0;
                a$a = null;
                while (bl = object3.hasNext()) {
                    object2 = ((UGCImmVideo)object3.next()).getUgcVideo();
                    if (object2 != null) {
                        object2 = ((UGCVideo)object2).videoUGCId();
                    } else {
                        bl = false;
                        object2 = null;
                    }
                    bl = Intrinsics.c(object2, object);
                    if (bl) {
                        n9 = n11;
                        break;
                    }
                    ++n11;
                }
            }
            a$a = lg.a.a;
            object3 = uGCImmVideoDialogPlayListFragment.c;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                n8 = object3.size();
            } else {
                n8 = 0;
                object3 = null;
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("listScrollToPosition id:");
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(", position:");
            ((StringBuilder)object2).append(n9);
            object = ", dataSize:";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(n8);
            String string2 = ((StringBuilder)object2).toString();
            int n12 = 4;
            object2 = "UGCImmVideoDialogPlayListFragment";
            a$a.f(a$a, (String)object2, string2, false, n12, null);
            if (n9 < 0) {
                return;
            }
            try {
                object = Result.Companion;
                object = uGCImmVideoDialogPlayListFragment.getMViewBinding();
                object = (l)object;
                object = object != null && (object = ((l)object).c) != null ? ((RecyclerView)object).getLayoutManager() : null;
            }
            catch (Throwable throwable2) {
                break block13;
            }
            n8 = object instanceof LinearLayoutManager;
            object = n8 != 0 ? (LinearLayoutManager)object : null;
            {
                if (object != null) {
                    int n13 = uGCImmVideoDialogPlayListFragment.k;
                    if (n13 > 0) {
                        n10 = n13;
                    }
                    ((LinearLayoutManager)object).scrollToPositionWithOffset(n9, n10);
                    unit = Unit.a;
                }
                Result.constructor-impl(unit);
                return;
            }
        }
        object = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }

    private final void E0() {
        String string2;
        Object object = this.g;
        if (object != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null && (object = ((UGCVideo)object).getBelongToCollection()) != null && (string2 = ((UGCVideoBelongToCollection)object).getCollectionId()) != null) {
            int n8;
            object = this.c;
            if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
                object = CollectionsKt.l();
            }
            object = (UGCImmVideo)CollectionsKt.v0((List)object);
            int n9 = 1;
            int n10 = object != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null ? ((UGCVideo)object).videoUGCPosition() : this.i - n9;
            if (n10 >= (n8 = this.j)) {
                a$a a$a;
                object = this.c;
                string2 = null;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    n8 = 0;
                    a$a = null;
                    r6.f.u((f)object, false, n9, null);
                }
                if ((object = this.c) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).z(false);
                }
                a$a = lg.a.a;
                n10 = this.j;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("loadMoreData: reached tab end position ");
                stringBuilder.append(n10);
                stringBuilder.append(", stop loading");
                String string3 = stringBuilder.toString();
                a$a.f(a$a, "UGCImmVideoDialogPlayListFragment", string3, false, 4, null);
                return;
            }
            n9 = n10 + 1;
            int n11 = Math.min(n10 + 9, n8);
            a$a a$a = lg.a.a;
            n10 = this.h;
            n8 = this.i;
            int bl = this.j;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("loadMoreData: tabIndex=");
            charSequence.append(n10);
            charSequence.append(", startPosition=");
            charSequence.append(n9);
            charSequence.append(", endPosition=");
            charSequence.append(n11);
            charSequence.append(", tabRange=[");
            charSequence.append(n8);
            charSequence.append("-");
            charSequence.append(bl);
            object = "]";
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            int n12 = 4;
            String string3 = "UGCImmVideoDialogPlayListFragment";
            a$a.f(a$a, string3, (String)charSequence, false, n12, null);
            n10 = this.f ? 1 : 0;
            if (n10 != 0) {
                UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.u0();
                n8 = this.i;
                int n13 = 16;
                boolean bl2 = true;
                boolean bl3 = false;
                string3 = null;
                UGCImmVideoDetailViewModel.Q0(uGCImmVideoDetailViewModel, string2, n8, n11, bl2, false, n13, null);
            } else {
                UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.s0();
                n8 = this.i;
                boolean bl4 = true;
                boolean bl5 = true;
                uGCImmVideoDetailViewModel.P0(string2, n8, n11, bl4, bl5);
            }
        }
    }

    private static final void F0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, UGCImmVideoContent serializable) {
        int n8;
        boolean bl;
        Object object;
        uGCImmVideoDialogPlayListFragment.hideLoading();
        if (serializable != null) {
            object = ((UGCImmVideoContent)serializable).getList();
        } else {
            bl = false;
            object = null;
        }
        ArrayList arrayList = object;
        arrayList = (Collection)object;
        if (arrayList != null && (n8 = arrayList.isEmpty()) == 0) {
            boolean bl2;
            arrayList = (UGCImmVideo)CollectionsKt.k0((List)object);
            int n9 = -1;
            int n10 = 1;
            boolean bl3 = false;
            if (arrayList != null && (n8 = ((UGCImmVideo)((Object)arrayList)).isCollectionList()) == n10 || (n8 = (arrayList = (UGCImmVideo)CollectionsKt.k0((List)object)) != null && (arrayList = ((UGCImmVideo)((Object)arrayList)).getUgcVideo()) != null ? ((UGCVideo)((Object)arrayList)).videoUGCPosition() : n9) != n9) {
                n8 = n10;
            } else {
                n8 = 0;
                arrayList = null;
            }
            if (n8 == 0) {
                return;
            }
            object = (Iterable)object;
            arrayList = new ArrayList();
            object = object.iterator();
            while (bl2 = object.hasNext()) {
                Object e9 = object.next();
                Object object2 = e9;
                object2 = ((UGCImmVideo)e9).getUgcVideo();
                int n11 = object2 != null ? ((UGCVideo)object2).videoUGCPosition() : n9;
                int n12 = uGCImmVideoDialogPlayListFragment.i;
                int n13 = uGCImmVideoDialogPlayListFragment.j;
                if (n11 <= n13 && n12 <= n11) {
                    n11 = n10;
                } else {
                    n11 = 0;
                    object2 = null;
                }
                if (n11 == 0) continue;
                arrayList.add(e9);
            }
            bl = arrayList.isEmpty();
            if (bl) {
                return;
            }
            bl = ((UGCImmVideoContent)serializable).isLoadDown();
            if ((serializable = ((UGCImmVideoContent)serializable).getPager()) != null) {
                serializable = ((Pager)serializable).getHasMore();
                Boolean bl4 = Boolean.TRUE;
                bl3 = Intrinsics.c(serializable, bl4);
            }
            uGCImmVideoDialogPlayListFragment.B0(arrayList, bl, bl3);
        }
    }

    private final void H0() {
        String string2;
        Object object = this.g;
        if (object != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null && (object = ((UGCVideo)object).getBelongToCollection()) != null && (string2 = ((UGCVideoBelongToCollection)object).getCollectionId()) != null) {
            object = this.c;
            if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
                object = CollectionsKt.l();
            }
            int n8 = (object = (UGCImmVideo)CollectionsKt.k0((List)object)) != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null ? ((UGCVideo)object).videoUGCPosition() : this.i;
            int n9 = this.i;
            int n10 = 0;
            Object object2 = null;
            if (n8 <= n9) {
                object = this.c;
                if (object != null && (object = ((BaseQuickAdapter)object).o0()) != null) {
                    ((r6.g)object).d(false);
                }
                a$a a$a = lg.a.a;
                n8 = this.i;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("upFetchData: reached tab start position ");
                stringBuilder.append(n8);
                stringBuilder.append(", stop loading");
                String string3 = stringBuilder.toString();
                a$a.f(a$a, "UGCImmVideoDialogPlayListFragment", string3, false, 4, null);
                return;
            }
            n9 = 1;
            if (n8 <= n9) {
                object = this.c;
                if (object != null && (object = ((BaseQuickAdapter)object).o0()) != null) {
                    ((r6.g)object).d(false);
                }
                return;
            }
            object2 = this.c;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).o0()) != null) {
                ((r6.g)object2).e(n9 != 0);
            }
            int n11 = n8 + -1;
            n8 += -9;
            n9 = this.i;
            n8 = Math.max(n8, n9);
            a$a a$a = lg.a.a;
            n9 = this.h;
            n10 = this.i;
            int bl = this.j;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("upFetchData: tabIndex=");
            charSequence.append(n9);
            Object object3 = ", startPosition=";
            charSequence.append((String)object3);
            charSequence.append(n8);
            charSequence.append(", endPosition=");
            charSequence.append(n11);
            charSequence.append(", tabRange=[");
            charSequence.append(n10);
            charSequence.append("-");
            charSequence.append(bl);
            object = "]";
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            int n12 = 4;
            String string4 = "UGCImmVideoDialogPlayListFragment";
            a$a.f(a$a, string4, (String)charSequence, false, n12, null);
            n8 = this.f ? 1 : 0;
            if (n8 != 0) {
                object3 = this.u0();
                n10 = this.i;
                int n13 = 16;
                boolean bl2 = true;
                boolean bl3 = false;
                string4 = null;
                UGCImmVideoDetailViewModel.Q0((UGCImmVideoDetailViewModel)object3, string2, n10, n11, bl2, false, n13, null);
            } else {
                object3 = this.s0();
                n10 = this.i;
                boolean bl4 = true;
                boolean bl5 = true;
                ((UGCImmVideoDetailViewModel)object3).P0(string2, n10, n11, bl4, bl5);
            }
        }
    }

    private final void I0(String string2, String string3) {
        this.e = string2;
        b b9 = this.c;
        if (b9 != null) {
            if (string3 == null) {
                string3 = string2;
            }
            b9.E1(string2, string3);
        }
    }

    static /* synthetic */ void J0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        uGCImmVideoDialogPlayListFragment.I0(string2, string3);
    }

    private final void hideLoading() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private final void initExposureHelper() {
        Object object = com.transsion.ugcvideodetail.hepler.g.a;
        Object object2 = this.getMViewBinding();
        Intrinsics.e(object2);
        object2 = ((l)object2).c;
        Intrinsics.g(object2, "recyclerView");
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.u0();
        r r8 = new r(this);
        String string2 = this.u0().T();
        String string3 = this.u0().P();
        String string4 = this.u0().O();
        Boolean bl = this.u0().Y0();
        this.d = object = ((g)object).a((RecyclerView)object2, uGCImmVideoDetailViewModel, "/ugc_video/immersive_detail", r8, string2, string3, string4, bl);
    }

    public static /* synthetic */ Navigator j0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, Navigator navigator) {
        return UGCImmVideoDialogPlayListFragment.x0(uGCImmVideoDialogPlayListFragment, navigator);
    }

    public static /* synthetic */ void k0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        UGCImmVideoDialogPlayListFragment.z0(uGCImmVideoDialogPlayListFragment);
    }

    public static /* synthetic */ UGCVideo l0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, int n8) {
        return UGCImmVideoDialogPlayListFragment.v0(uGCImmVideoDialogPlayListFragment, n8);
    }

    public static /* synthetic */ void m0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String string2) {
        UGCImmVideoDialogPlayListFragment.D0(uGCImmVideoDialogPlayListFragment, string2);
    }

    public static /* synthetic */ void n0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCImmVideoDialogPlayListFragment.w0(uGCImmVideoDialogPlayListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        UGCImmVideoDialogPlayListFragment.y0(uGCImmVideoDialogPlayListFragment);
    }

    public static /* synthetic */ void p0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, UGCImmVideoContent uGCImmVideoContent) {
        UGCImmVideoDialogPlayListFragment.F0(uGCImmVideoDialogPlayListFragment, uGCImmVideoContent);
    }

    public static /* synthetic */ Unit q0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String string2) {
        return UGCImmVideoDialogPlayListFragment.A0(uGCImmVideoDialogPlayListFragment, string2);
    }

    private final UGCImmVideoDetailViewModel s0() {
        return (UGCImmVideoDetailViewModel)this.b.getValue();
    }

    private final void showLoading() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b) != null) {
            jg.c.k((View)object);
        }
    }

    private final UGCImmVideoDetailViewModel u0() {
        return (UGCImmVideoDetailViewModel)this.a.getValue();
    }

    private static final UGCVideo v0(UGCImmVideoDialogPlayListFragment object, int n8) {
        object = ((UGCImmVideoDialogPlayListFragment)object).c;
        object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (UGCImmVideo)CollectionsKt.l0((List)object, n8)) != null ? ((UGCImmVideo)object).getUgcVideo() : null;
        return object;
    }

    private static final void w0(UGCImmVideoDialogPlayListFragment fragment, BaseQuickAdapter object, View object2, int n8) {
        Object object3 = "<unused var>";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "view");
        object = com.transsion.baseui.util.c.a;
        int n9 = ((View)object2).getId();
        long l8 = 2000L;
        boolean n10 = ((com.transsion.baseui.util.c)object).a(n9, l8);
        if (n10) {
            return;
        }
        object = ((UGCImmVideoDialogPlayListFragment)fragment).c;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (UGCImmVideo)CollectionsKt.l0((List)object, n8)) != null) {
            boolean bl;
            int n11;
            object2 = ((UGCImmVideo)object).getUgcVideo();
            object3 = null;
            if (object2 != null) {
                object2 = ((UGCVideo)object2).videoUGCId();
            } else {
                n9 = 0;
                object2 = null;
            }
            Object object4 = ((UGCImmVideoDialogPlayListFragment)fragment).g;
            if (object4 != null && (object4 = ((UGCImmVideo)object4).getUgcVideo()) != null) {
                object4 = ((UGCVideo)object4).getUgcVideoId();
            } else {
                n11 = 0;
                object4 = null;
            }
            n11 = Intrinsics.c(object2, object4);
            if (n11 != 0 && object2 != null && (n11 = object2.length()) != 0) {
                return;
            }
            UGCVideo uGCVideo = ((UGCImmVideo)object).getUgcVideo();
            if (uGCVideo != null) {
                g g9 = com.transsion.ugcvideodetail.hepler.g.a;
                String string2 = super.u0().T();
                String string3 = super.u0().P();
                object4 = super.u0();
                String string4 = ((UGCVideoDetailViewModel)object4).O();
                String string5 = "/ugc_video/immersive_detail";
                g9.c(uGCVideo, n8, string5, string2, string3, string4);
            }
            if ((n8 = (int)(((UGCImmVideoDialogPlayListFragment)fragment).f ? 1 : 0)) != 0) {
                b0 b02 = super.u0().O0();
                if ((object = ((UGCImmVideo)object).getUgcVideo()) != null) {
                    int n12 = ((UGCVideo)object).videoUGCPosition();
                    object = n12;
                } else {
                    boolean bl2 = false;
                    object = null;
                }
                b02.q(object);
            } else if ((object = ((UGCImmVideo)object).getUgcVideo()) != null) {
                s s8 = new s((UGCImmVideoDialogPlayListFragment)fragment);
                pv.b.a((UGCVideo)object, s8);
            }
            if (object2 != null) {
                super.C0((String)object2);
            }
            if (bl = (fragment = fragment.getParentFragment()) instanceof BaseDialog) {
                object3 = fragment;
                object3 = (BaseDialog)fragment;
            }
            if (object3 != null) {
                ((DialogFragment)object3).dismissAllowingStateLoss();
            }
        }
    }

    private static final Navigator x0(UGCImmVideoDialogPlayListFragment object, Navigator object2) {
        Intrinsics.h(object2, "navigator");
        String string2 = (String)((UGCImmVideoDialogPlayListFragment)object).u0().D().f();
        object2 = ((Navigator)object2).K("parent_video_id", string2);
        object = ((UGCImmVideoDialogPlayListFragment)object).u0().T();
        object = ((Navigator)object2).K("parent_track_id", (String)object);
        object2 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
        return ((Navigator)object).K("videoStyle", (String)object2);
    }

    private static final void y0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        uGCImmVideoDialogPlayListFragment.E0();
    }

    private static final void z0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            uGCImmVideoDialogPlayListFragment.H0();
        }
    }

    public final void G0() {
        block8: {
            boolean bl;
            Object object;
            Object object2;
            Object object3;
            block9: {
                object3 = this.g;
                if (object3 == null || (object3 = ((UGCImmVideo)object3).getUgcVideo()) == null || (object3 = ((UGCVideo)object3).getUgcVideoId()) == null) break block8;
                object2 = this.c;
                if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                    object2 = CollectionsKt.l();
                }
                object = object2;
                object = (Collection)object2;
                bl = object.isEmpty();
                if (bl) break block8;
                bl = (object2 = (Iterable)object2) instanceof Collection;
                if (!bl) break block9;
                object = object2;
                object = (Collection)object2;
                bl = object.isEmpty();
                if (bl) break block8;
            }
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                object = ((UGCImmVideo)object2.next()).getUgcVideo();
                if (object != null) {
                    object = ((UGCVideo)object).videoUGCId();
                } else {
                    bl = false;
                    object = null;
                }
                if (!(bl = Intrinsics.c(object, object3))) continue;
                int n8 = 2;
                UGCImmVideoDialogPlayListFragment.J0(this, (String)object3, null, n8, null);
                this.C0((String)object3);
                break;
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object = (UGCImmVideo)this.u0().L0().f();
        this.g = object;
        boolean bl = true;
        object = new b(bl);
        Object object2 = new n(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        ((BaseQuickAdapter)object).h0().z(bl);
        ((BaseQuickAdapter)object).h0().y(bl);
        object2 = ((BaseQuickAdapter)object).h0();
        int n8 = 3;
        ((f)object2).E(n8);
        object2 = ((BaseQuickAdapter)object).h0();
        o o8 = new o(this);
        ((f)object2).D(o8);
        ((BaseQuickAdapter)object).o0().d(bl);
        Object object3 = ((BaseQuickAdapter)object).o0();
        int n9 = 2;
        ((r6.g)object3).c(n9);
        object3 = ((BaseQuickAdapter)object).o0();
        object2 = new p(this);
        ((r6.g)object3).b((p6.g)object2);
        this.c = object;
        object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).c) != null) {
            object2 = this.requireContext();
            object3 = new NpaLinearLayoutManager((Context)object2);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            object3 = this.c;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
        this.initExposureHelper();
    }

    public void initViewModel() {
        boolean bl = this.f;
        if (bl) {
            UGCImmVideoDialogPlayListFragment$b uGCImmVideoDialogPlayListFragment$b;
            Object object;
            int n8;
            Object object2 = (List)this.u0().H0().f();
            if (object2 != null && (n8 = object2.isEmpty()) == 0) {
                boolean bl2;
                object2 = (Iterable)object2;
                object = new ArrayList();
                object2 = object2.iterator();
                while (bl2 = object2.hasNext()) {
                    uGCImmVideoDialogPlayListFragment$b = object2.next();
                    Object object3 = uGCImmVideoDialogPlayListFragment$b;
                    object3 = ((UGCImmVideo)((Object)uGCImmVideoDialogPlayListFragment$b)).getUgcVideo();
                    int n9 = object3 != null ? ((UGCVideo)object3).videoUGCPosition() : -1;
                    int n10 = this.i;
                    int n11 = this.j;
                    if (n9 > n11 || n10 > n9) continue;
                    object.add(uGCImmVideoDialogPlayListFragment$b);
                }
                object2 = this.c;
                bl2 = false;
                uGCImmVideoDialogPlayListFragment$b = null;
                if (object2 != null) {
                    object2 = ((BaseQuickAdapter)object2).getData();
                } else {
                    bl = false;
                    object2 = null;
                }
                object2 = (Collection)object2;
                if ((object2 == null || (bl = object2.isEmpty())) && !(bl = object.isEmpty())) {
                    object2 = this.c;
                    if (object2 != null) {
                        object = CollectionsKt.U0((Collection)object);
                        ((BaseQuickAdapter)object2).n1((Collection)object);
                    }
                    if ((object2 = (String)this.u0().D().f()) != null) {
                        n8 = 2;
                        UGCImmVideoDialogPlayListFragment.J0(this, (String)object2, null, n8, null);
                        this.C0((String)object2);
                    }
                    this.hideLoading();
                }
            }
            object2 = this.u0().R0();
            object = this.l;
            ((LiveData)object2).j(this, (c0)object);
            object2 = this.u0().D();
            object = new q(this);
            uGCImmVideoDialogPlayListFragment$b = new UGCImmVideoDialogPlayListFragment$b((Function1)object);
            ((LiveData)object2).j(this, uGCImmVideoDialogPlayListFragment$b);
        } else {
            LiveData liveData = this.s0().R0();
            c0 c02 = this.l;
            liveData.j(this, c02);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void onHiddenChanged(boolean bl) {
        sj.b b9;
        super.onHiddenChanged(bl);
        if (bl && (b9 = this.d) != null) {
            b9.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b b9 = this.d;
        if (b9 != null) {
            b9.f();
        }
    }

    public final void r0() {
        String string2;
        int n8;
        Object object;
        int n9;
        int n10;
        Object object2;
        block10: {
            block11: {
                object2 = this.c;
                if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                    object2 = CollectionsKt.l();
                }
                if ((n10 = (object2 = (Collection)object2).isEmpty()) == 0) {
                    this.hideLoading();
                    return;
                }
                n10 = this.f;
                if (n10 == 0) break block10;
                object2 = (List)this.u0().H0().f();
                if (object2 == null) {
                    object2 = CollectionsKt.l();
                }
                if ((n9 = (object2 = (Iterable)object2) instanceof Collection) == 0) break block11;
                object = object2;
                object = (Collection)object2;
                n9 = object.isEmpty();
                if (n9 != 0) break block10;
            }
            object2 = ((Iterable)object2).iterator();
            while ((n9 = object2.hasNext()) != 0) {
                object = ((UGCImmVideo)object2.next()).getUgcVideo();
                n9 = object != null ? ((UGCVideo)object).videoUGCPosition() : -1;
                int n11 = this.i;
                n8 = this.j;
                if (n9 > n8 || n11 > n9) continue;
                this.hideLoading();
                return;
            }
        }
        this.showLoading();
        object2 = this.g;
        if (object2 != null && (object2 = ((UGCImmVideo)object2).getUgcVideo()) != null && (object2 = ((UGCVideo)object2).getBelongToCollection()) != null && (string2 = ((UGCVideoBelongToCollection)object2).getCollectionId()) != null) {
            n10 = this.i + 8;
            n9 = this.j;
            int n12 = Math.min(n10, n9);
            a$a a$a = lg.a.a;
            n10 = this.h;
            n9 = this.i;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("checkAndLoadDataIfNeeded: tabIndex=");
            stringBuilder.append(n10);
            stringBuilder.append(", requesting data range=[");
            stringBuilder.append(n9);
            stringBuilder.append("-");
            stringBuilder.append(n12);
            object2 = "]";
            stringBuilder.append((String)object2);
            String string3 = stringBuilder.toString();
            int n13 = 4;
            String string4 = "UGCImmVideoDialogPlayListFragment";
            a$a.f(a$a, string4, string3, false, n13, null);
            n10 = this.f ? 1 : 0;
            if (n10 != 0) {
                object = this.u0();
                n8 = this.i;
                int n14 = 16;
                boolean bl = true;
                boolean bl2 = false;
                string4 = null;
                UGCImmVideoDetailViewModel.Q0((UGCImmVideoDetailViewModel)object, string2, n8, n12, bl, false, n14, null);
            } else {
                object = this.s0();
                n8 = this.i;
                boolean bl = true;
                boolean bl3 = true;
                ((UGCImmVideoDetailViewModel)object).P0(string2, n8, n12, bl, bl3);
            }
        }
    }

    public void receiveArguments() {
        int n8;
        String string2;
        super.receiveArguments();
        Bundle bundle = this.getArguments();
        int n9 = 1;
        if (bundle != null) {
            string2 = "ISC_COLLECTION_LIST";
            n8 = bundle.getBoolean(string2, n9 != 0);
        } else {
            n8 = n9;
        }
        this.f = n8;
        bundle = this.getArguments();
        int n10 = 0;
        string2 = null;
        if (bundle != null) {
            String string3 = "tab_index";
            n10 = bundle.getInt(string3, 0);
        }
        this.h = n10;
        bundle = this.getArguments();
        if (bundle != null) {
            string2 = "tab_start_position";
            n9 = bundle.getInt(string2, n9);
        }
        this.i = n9;
        bundle = this.getArguments();
        n9 = 50;
        if (bundle != null) {
            string2 = "tab_end_position";
            n9 = bundle.getInt(string2, n9);
        }
        this.j = n9;
    }

    public void retryLoadData() {
    }

    public l t0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.l.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

