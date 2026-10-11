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
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.adapter.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$c;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.g1;
import com.transsion.ugcvideodetail.fragment.h1;
import com.transsion.ugcvideodetail.fragment.i1;
import com.transsion.ugcvideodetail.fragment.j1;
import com.transsion.ugcvideodetail.fragment.k1;
import com.transsion.ugcvideodetail.fragment.l1;
import com.transsion.ugcvideodetail.fragment.m1;
import com.transsion.ugcvideodetail.fragment.n1;
import com.transsion.ugcvideodetail.fragment.o1;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import dk.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import lg.a$a;
import nh.m;
import p6.d;
import qv.l;
import r6.f;
import sj.b;

public final class UGCVideoDialogPlayListFragment
extends PageStatusFragment {
    public static final UGCVideoDialogPlayListFragment$a l;
    private final Lazy a;
    private final Lazy b;
    private g c;
    private String d;
    private UGCVideoPlayFrom e;
    private b f;
    private String g;
    private int h;
    private int i;
    private int j;
    private final int k;

    static {
        UGCVideoDialogPlayListFragment$a uGCVideoDialogPlayListFragment$a;
        l = uGCVideoDialogPlayListFragment$a = new UGCVideoDialogPlayListFragment$a(null);
    }

    public UGCVideoDialogPlayListFragment() {
        Object object = Reflection.b(UGCVideoDetailViewModel.class);
        Lambda lambda = new UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(UGCLocalVideoDetailViewModel.class);
        super(this);
        super(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = UGCVideoPlayFrom.ON_LINE_VIDEO;
        this.e = object;
        this.i = 1;
        this.j = 50;
        int n8 = y.e() / 2;
        int n9 = dk.a.b(80);
        this.k = n8 -= n9;
    }

    private static final void A0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        uGCVideoDialogPlayListFragment.J0();
    }

    private static final void B0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            uGCVideoDialogPlayListFragment.M0();
        }
    }

    private static final Unit C0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, List object) {
        int n8;
        Collection collection = object;
        collection = (Collection)object;
        if (collection != null && (n8 = collection.isEmpty()) == 0) {
            boolean bl;
            Object e9;
            boolean bl2;
            object = (Iterable)object;
            collection = new Collection();
            object = object.iterator();
            while (bl2 = object.hasNext()) {
                e9 = object.next();
                Object object2 = e9;
                object2 = (UGCVideo)e9;
                int n9 = ((UGCVideo)object2).getPlayListPosition();
                int n10 = uGCVideoDialogPlayListFragment.i;
                int n11 = uGCVideoDialogPlayListFragment.j;
                if (n9 > n11 || n10 > n9) continue;
                collection.add(e9);
            }
            object = uGCVideoDialogPlayListFragment.c;
            bl2 = false;
            e9 = null;
            if (object != null) {
                object = ((BaseQuickAdapter)object).getData();
            } else {
                bl = false;
                object = null;
            }
            object = (Collection)object;
            if ((object == null || (bl = object.isEmpty())) && !(bl = collection.isEmpty())) {
                object = uGCVideoDialogPlayListFragment.c;
                if (object != null) {
                    collection = CollectionsKt.U0(collection);
                    ((BaseQuickAdapter)object).n1(collection);
                }
                if ((object = (UGCVideo)uGCVideoDialogPlayListFragment.v0().G().f()) != null && (object = ((UGCVideo)object).getUgcVideoId()) != null) {
                    n8 = 2;
                    UGCVideoDialogPlayListFragment.P0(uGCVideoDialogPlayListFragment, (String)object, null, n8, null);
                    uGCVideoDialogPlayListFragment.H0((String)object);
                }
                uGCVideoDialogPlayListFragment.hideLoading();
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit D0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, UGCVideoList uGCVideoList) {
        if (uGCVideoList != null) {
            uGCVideoDialogPlayListFragment.x0(uGCVideoList);
        }
        return Unit.a;
    }

    private static final Unit E0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, List object) {
        int n8;
        Collection collection = object;
        collection = (Collection)object;
        if (collection != null && (n8 = collection.isEmpty()) == 0) {
            Object object2;
            boolean bl;
            object = (Iterable)object;
            collection = new Collection();
            object = object.iterator();
            while (bl = object.hasNext()) {
                object2 = object.next();
                Object object3 = object2;
                object3 = (DownloadBean)object2;
                int n9 = 0;
                if (object3 != null && (object3 = ((DownloadBean)object3).getUgcVideoPosition()) != null) {
                    n9 = (Integer)object3;
                }
                int n10 = uGCVideoDialogPlayListFragment.i;
                int n11 = uGCVideoDialogPlayListFragment.j;
                if (n9 > n11 || n10 > n9) continue;
                collection.add(object2);
            }
            object = uGCVideoDialogPlayListFragment.c;
            if (object != null) {
                collection = CollectionsKt.U0(collection);
                object2 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.baselib.db.download.UGCVideoPlayable>";
                Intrinsics.f(collection, object2);
                collection = TypeIntrinsics.c(collection);
                ((BaseQuickAdapter)object).n1(collection);
            }
            if ((object = (DownloadBean)uGCVideoDialogPlayListFragment.t0().i().f()) != null && (object = ((DownloadBean)object).getUgcVideoId()) != null) {
                n8 = 2;
                bl = false;
                object2 = null;
                UGCVideoDialogPlayListFragment.P0(uGCVideoDialogPlayListFragment, (String)object, null, n8, null);
                uGCVideoDialogPlayListFragment.H0((String)object);
            }
            uGCVideoDialogPlayListFragment.hideLoading();
        }
        return Unit.a;
    }

    private static final Unit F0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, DownloadBean object) {
        if (object != null && (object = ((DownloadBean)object).getUgcVideoId()) != null) {
            int n8 = 2;
            UGCVideoDialogPlayListFragment.P0(uGCVideoDialogPlayListFragment, (String)object, null, n8, null);
            uGCVideoDialogPlayListFragment.H0((String)object);
        }
        return Unit.a;
    }

    private final boolean G0(List object) {
        int n8;
        Integer n9;
        int n10;
        int n11 = object.isEmpty();
        boolean bl = true;
        if (n11 != 0) {
            return bl;
        }
        object = (Iterable)object;
        Serializable serializable = new ArrayList();
        object = object.iterator();
        while ((n10 = object.hasNext()) != 0) {
            n10 = ((lj.i1)object.next()).videoUGCPosition();
            n9 = n10;
            serializable.add(n9);
        }
        int n12 = serializable.isEmpty();
        if (n12 != 0) {
            return bl;
        }
        object = (Integer)CollectionsKt.y0(serializable);
        n10 = 0;
        n9 = null;
        if (object != null) {
            n12 = (Integer)object;
        } else {
            n12 = 0;
            object = null;
        }
        serializable = (Integer)CollectionsKt.w0(serializable);
        if (serializable != null) {
            n11 = (Integer)serializable;
        } else {
            n11 = 0;
            serializable = null;
        }
        int n13 = this.j;
        if (n12 > n13 || n11 < (n8 = this.i)) {
            bl = false;
        }
        a$a a$a = lg.a.a;
        n10 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isDataForCurrentTab: data range[");
        stringBuilder.append(n12);
        object = "-";
        stringBuilder.append((String)object);
        stringBuilder.append(n11);
        stringBuilder.append("], tab range[");
        stringBuilder.append(n10);
        stringBuilder.append((String)object);
        stringBuilder.append(n13);
        stringBuilder.append("], hasIntersection=");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "UGCVideoDialogPlayListFragment", string2, false, 4, null);
        return bl;
    }

    private final void H0(String string2) {
        Object object;
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0 && (object = this.getMViewBinding()) != null && (object = this.c) != null && (object = (l)this.getMViewBinding()) != null && (object = ((l)object).c) != null) {
            o1 o12 = new o1(this, string2);
            long l8 = 200L;
            ((View)object).postDelayed(o12, l8);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void I0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, String object) {
        Throwable throwable2;
        block11: {
            int n8;
            CharSequence charSequence;
            a$a a$a;
            int n9;
            Object object2 = uGCVideoDialogPlayListFragment.c;
            int n10 = -1;
            int n11 = 0;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                boolean bl;
                object2 = object2.iterator();
                n9 = 0;
                a$a = null;
                while (bl = object2.hasNext()) {
                    charSequence = ((lj.i1)object2.next()).videoUGCId();
                    bl = Intrinsics.c(charSequence, object);
                    if (bl) {
                        n10 = n9;
                        break;
                    }
                    ++n9;
                }
            }
            a$a = lg.a.a;
            object2 = uGCVideoDialogPlayListFragment.c;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n8 = object2.size();
            } else {
                n8 = 0;
                object2 = null;
            }
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("listScrollToPosition id:");
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(", position:");
            ((StringBuilder)charSequence).append(n10);
            object = ", dataSize:";
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(n8);
            String string2 = ((StringBuilder)charSequence).toString();
            int n12 = 4;
            charSequence = "UGCVideoDialogPlayListFragment";
            a$a.f(a$a, (String)charSequence, string2, false, n12, null);
            if (n10 < 0) {
                return;
            }
            try {
                object = Result.Companion;
                object = uGCVideoDialogPlayListFragment.getMViewBinding();
                object = (l)object;
                n8 = 0;
                object2 = null;
                object = object != null && (object = ((l)object).c) != null ? ((RecyclerView)object).getLayoutManager() : null;
            }
            catch (Throwable throwable2) {
                break block11;
            }
            n9 = object instanceof LinearLayoutManager;
            object = n9 != 0 ? (LinearLayoutManager)object : null;
            {
                if (object != null) {
                    int n13 = uGCVideoDialogPlayListFragment.k;
                    if (n13 > 0) {
                        n11 = n13;
                    }
                    ((LinearLayoutManager)object).scrollToPositionWithOffset(n10, n11);
                    object2 = Unit.a;
                }
                Result.constructor-impl(object2);
                return;
            }
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private final void J0() {
        int n8;
        int n9;
        Object object = (String)this.v0().B().f();
        if (object == null) {
            return;
        }
        Object object2 = this.c;
        if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
            object2 = CollectionsKt.l();
        }
        object2 = (lj.i1)CollectionsKt.v0((List)object2);
        int n10 = 0;
        int n11 = 1;
        if (object2 != null) {
            n9 = object2 instanceof UGCVideo;
            if (n9 != 0) {
                object2 = (UGCVideo)object2;
                n8 = ((UGCVideo)object2).getPlayListPosition();
            } else {
                n8 = 0;
                object2 = null;
            }
        } else {
            n8 = this.i - n11;
        }
        n9 = this.j;
        if (n8 >= n9) {
            object = this.c;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                n8 = 0;
                object2 = null;
                r6.f.u((f)object, false, n11, null);
            }
            if ((object = this.c) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).z(false);
            }
            a$a a$a = lg.a.a;
            int n12 = this.j;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("loadMoreData: reached tab end position ");
            ((StringBuilder)object2).append(n12);
            ((StringBuilder)object2).append(", stop loading");
            String string2 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "UGCVideoDialogPlayListFragment", string2, false, 4, null);
            return;
        }
        n10 = n8 + 1;
        n8 = Math.min(n8 + 9, n9);
        a$a a$a = lg.a.a;
        int n13 = this.h;
        int n14 = this.i;
        int n15 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadMoreData: tabIndex=");
        stringBuilder.append(n13);
        stringBuilder.append(", startPosition=");
        stringBuilder.append(n10);
        stringBuilder.append(", endPosition=");
        stringBuilder.append(n8);
        stringBuilder.append(", tabRange=[");
        stringBuilder.append(n14);
        stringBuilder.append("-");
        stringBuilder.append(n15);
        stringBuilder.append("]");
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "UGCVideoDialogPlayListFragment", string3, false, 4, null);
        this.v0().X((String)object, n10, n8, n11 != 0);
    }

    private final void L0(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            int n9;
            int n10;
            boolean bl;
            Object object = this.c;
            if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
                object = CollectionsKt.l();
            }
            if (bl = object.isEmpty()) {
                a$a.f(lg.a.a, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: Tab data is empty, skipping sync", false, 4, null);
                return;
            }
            object = (Iterable)object;
            ArrayList<lj.i1> arrayList = new ArrayList<lj.i1>();
            object = object.iterator();
            while ((n10 = object.hasNext()) != 0) {
                lj.i1 i12 = (lj.i1)object.next();
                n9 = i12 instanceof UGCVideo;
                if (n9 != 0) {
                    i12 = (UGCVideo)i12;
                } else {
                    n10 = 0;
                    i12 = null;
                }
                if (i12 == null) continue;
                arrayList.add(i12);
            }
            n8 = arrayList.isEmpty() ? 1 : 0;
            if (n8 != 0) {
                a$a.f(lg.a.a, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: No UGCVideo items, skipping sync", false, 4, null);
                return;
            }
            a$a a$a = lg.a.a;
            n8 = arrayList.size();
            n10 = this.i;
            n9 = this.j;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("syncTabDataToDetailPlayList: Syncing ");
            stringBuilder.append(n8);
            stringBuilder.append(" items from tab[");
            stringBuilder.append(n10);
            stringBuilder.append("-");
            stringBuilder.append(n9);
            stringBuilder.append("] to detail play list via ViewModel for video ");
            stringBuilder.append(string2);
            String string3 = stringBuilder.toString();
            a$a.f(a$a, "UGCVideoDialogPlayListFragment", string3, false, 4, null);
            this.v0().i0(arrayList, string2);
            return;
        }
        a$a.f(lg.a.a, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: clickedVideoId is empty, skipping sync", false, 4, null);
    }

    private final void M0() {
        int n8;
        int n9;
        Object object = (String)this.v0().B().f();
        if (object == null) {
            return;
        }
        Object object2 = this.c;
        if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
            object2 = CollectionsKt.l();
        }
        if ((object2 = (lj.i1)CollectionsKt.k0((List)object2)) != null) {
            n9 = object2 instanceof UGCVideo;
            if (n9 != 0) {
                object2 = (UGCVideo)object2;
                n8 = ((UGCVideo)object2).getPlayListPosition();
            } else {
                n8 = 0;
                object2 = null;
            }
        } else {
            n8 = this.i;
        }
        n9 = this.i;
        if (n8 <= n9) {
            object = this.c;
            if (object != null && (object = ((BaseQuickAdapter)object).o0()) != null) {
                ((r6.g)object).d(false);
            }
            a$a a$a = lg.a.a;
            int n10 = this.i;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("upFetchData: reached tab start position ");
            ((StringBuilder)object2).append(n10);
            ((StringBuilder)object2).append(", stop loading");
            String string2 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "UGCVideoDialogPlayListFragment", string2, false, 4, null);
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
        Object object3 = this.c;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).o0()) != null) {
            ((r6.g)object3).e(n9 != 0);
        }
        n9 = n8 + -1;
        n8 += -9;
        int n11 = this.i;
        n8 = Math.max(n8, n11);
        object3 = lg.a.a;
        int n12 = this.h;
        int n13 = this.i;
        int n14 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("upFetchData: tabIndex=");
        stringBuilder.append(n12);
        stringBuilder.append(", startPosition=");
        stringBuilder.append(n8);
        stringBuilder.append(", endPosition=");
        stringBuilder.append(n9);
        stringBuilder.append(", tabRange=[");
        stringBuilder.append(n13);
        stringBuilder.append("-");
        stringBuilder.append(n14);
        stringBuilder.append("]");
        String string3 = stringBuilder.toString();
        a$a.f((a$a)object3, "UGCVideoDialogPlayListFragment", string3, false, 4, null);
        this.v0().X((String)object, n8, n9, false);
    }

    private final void N0(boolean bl, List object, UGCVideoList object2) {
        boolean bl2;
        Object object3;
        int n8;
        boolean bl3;
        Object object4 = this.c;
        if (object4 != null) {
            object4 = ((BaseQuickAdapter)object4).getData();
        } else {
            bl3 = false;
            object4 = null;
        }
        object4 = (Collection)object4;
        if ((object4 == null || (bl3 = object4.isEmpty())) && (object4 = this.d) != null) {
            n8 = 2;
            UGCVideoDialogPlayListFragment.P0(this, (String)object4, null, n8, null);
        }
        bl3 = false;
        object4 = null;
        if (bl) {
            if (object2 != null && (object2 = ((UGCVideoList)object2).getPager()) != null) {
                object2 = ((Pager)object2).getHasMore();
                object3 = Boolean.TRUE;
                bl2 = Intrinsics.c(object2, object3);
            } else {
                bl2 = false;
                object2 = null;
            }
            if (bl2) {
                object2 = this.c;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((f)object2).s();
                }
            } else {
                object2 = this.c;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    n8 = 1;
                    r6.f.u((f)object2, false, n8, null);
                }
                if ((object2 = this.c) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((f)object2).z(false);
                }
            }
            if ((object2 = this.c) != null) {
                object4 = object;
                object4 = (Collection)object;
                ((BaseQuickAdapter)object2).q((Collection)object4);
            }
        } else {
            object2 = this.c;
            if (object2 != null) {
                object3 = object;
                object3 = (Collection)object;
                ((BaseQuickAdapter)object2).o(0, (Collection)object3);
            }
            if ((object2 = this.c) != null && (object2 = ((BaseQuickAdapter)object2).o0()) != null) {
                ((r6.g)object2).e(false);
            }
        }
        object2 = object;
        object2 = (Collection)object;
        bl2 = object2.isEmpty();
        if (!bl2) {
            this.hideLoading();
        }
        if ((object2 = this.e) == (object4 = UGCVideoPlayFrom.ON_LINE_VIDEO)) {
            object = (Iterable)object;
            object2 = new ArrayList();
            object = object.iterator();
            while (bl3 = object.hasNext()) {
                object4 = (lj.i1)object.next();
                n8 = object4 instanceof UGCVideo;
                if (n8 != 0) {
                    object4 = (UGCVideo)object4;
                } else {
                    bl3 = false;
                    object4 = null;
                }
                if (object4 == null) continue;
                object2.add(object4);
            }
            boolean bl4 = object2.isEmpty();
            if (!bl4) {
                object = this.v0();
                ((UGCVideoDetailViewModel)object).u((List)object2, bl);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void O0(String object, String object2) {
        Object object3;
        Object object4;
        int n8 = 2;
        int n9 = 1;
        if (object2 == null) {
            object4 = UGCVideoDialogPlayListFragment$b.a;
            object2 = this.e;
            int n10 = ((Enum)object2).ordinal();
            Object object5 = object4[n10];
            if (object5 != n9) {
                if (object5 != n8) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                object2 = this.v0().E();
            } else {
                object2 = this.d;
            }
        }
        object4 = this.e;
        int[] nArray = UGCVideoDialogPlayListFragment$b.a;
        int n11 = ((Enum)object4).ordinal();
        if ((n11 = nArray[n11]) != n9) {
            if (n11 != n8) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object3 = this.v0();
            ((UGCVideoDetailViewModel)object3).f0((String)object);
        } else {
            object3 = this.t0().f();
            ((b0)object3).q(object);
        }
        this.d = object;
        object3 = this.c;
        if (object3 != null) {
            ((g)object3).E1((String)object, (String)object2);
        }
    }

    static /* synthetic */ void P0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        uGCVideoDialogPlayListFragment.O0(string2, string3);
    }

    private final void hideLoading() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private final void initExposureHelper() {
        Object object = this.e;
        Object object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object == object2 && (object = this.getMViewBinding()) != null) {
            object = this.getParentFragment();
            boolean bl = object instanceof UGCVideoDetailBaseFragment;
            String string2 = null;
            object = bl ? (UGCVideoDetailBaseFragment)object : null;
            com.transsion.ugcvideodetail.hepler.g g9 = com.transsion.ugcvideodetail.hepler.g.a;
            object2 = this.getMViewBinding();
            Intrinsics.e(object2);
            RecyclerView recyclerView = ((l)object2).c;
            object2 = "recyclerView";
            Intrinsics.g(recyclerView, (String)object2);
            UGCVideoDetailViewModel uGCVideoDetailViewModel = this.v0();
            String string3 = this.g;
            n1 n12 = new n1(this);
            Object object3 = object != null ? (object2 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            UGCVideoPlayFrom uGCVideoPlayFrom = object != null ? (object2 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            if (object != null) {
                string2 = ((UGCVideoDetailBaseFragment)object).z0();
            }
            int n8 = 128;
            this.f = object = com.transsion.ugcvideodetail.hepler.g.b(g9, recyclerView, uGCVideoDetailViewModel, string3, n12, (String)object3, (String)((Object)uGCVideoPlayFrom), string2, null, n8, null);
        }
    }

    public static /* synthetic */ UGCVideo j0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, int n8) {
        return UGCVideoDialogPlayListFragment.y0(uGCVideoDialogPlayListFragment, n8);
    }

    public static /* synthetic */ Unit k0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, DownloadBean downloadBean) {
        return UGCVideoDialogPlayListFragment.F0(uGCVideoDialogPlayListFragment, downloadBean);
    }

    public static /* synthetic */ Unit l0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, List list2) {
        return UGCVideoDialogPlayListFragment.E0(uGCVideoDialogPlayListFragment, list2);
    }

    public static /* synthetic */ Unit m0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, List list2) {
        return UGCVideoDialogPlayListFragment.C0(uGCVideoDialogPlayListFragment, list2);
    }

    public static /* synthetic */ void n0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        UGCVideoDialogPlayListFragment.B0(uGCVideoDialogPlayListFragment);
    }

    public static /* synthetic */ Unit o0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, UGCVideoList uGCVideoList) {
        return UGCVideoDialogPlayListFragment.D0(uGCVideoDialogPlayListFragment, uGCVideoList);
    }

    public static /* synthetic */ void p0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, String string2) {
        UGCVideoDialogPlayListFragment.I0(uGCVideoDialogPlayListFragment, string2);
    }

    public static /* synthetic */ void q0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        UGCVideoDialogPlayListFragment.A0(uGCVideoDialogPlayListFragment);
    }

    public static /* synthetic */ void r0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, g g9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoDialogPlayListFragment.z0(uGCVideoDialogPlayListFragment, g9, baseQuickAdapter, view, n8);
    }

    private final void showLoading() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b) != null) {
            jg.c.k((View)object);
        }
    }

    private final UGCLocalVideoDetailViewModel t0() {
        return (UGCLocalVideoDetailViewModel)this.b.getValue();
    }

    private final UGCVideoDetailViewModel v0() {
        return (UGCVideoDetailViewModel)this.a.getValue();
    }

    private final void w0(boolean bl, boolean bl2) {
        if (!bl) {
            return;
        }
        if (bl2) {
            Object object = this.c;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).s();
            }
        } else {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "UGCVideoDialogPlayListFragment";
            String string3 = "handleLoadMoreState false";
            a$a.v(a$a, string2, string3, false, n8, null);
            Object object = this.c;
            bl2 = false;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                int n9 = 1;
                string2 = null;
                r6.f.u((f)object, false, n9, null);
            }
            if ((object = this.c) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).z(false);
            }
        }
    }

    private final void x0(UGCVideoList uGCVideoList) {
        int n8;
        int n9;
        boolean bl;
        UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment = this;
        Serializable serializable = uGCVideoList;
        Collection<Object> collection = uGCVideoList.getItems();
        if (collection == null) {
            return;
        }
        Object object = this.c;
        if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
            object = CollectionsKt.l();
        }
        int n10 = collection.isEmpty();
        boolean bl2 = false;
        if (n10 != 0) {
            object = lg.a.a;
            int n11 = 4;
            String string2 = "UGCVideoDialogPlayListFragment";
            String string3 = "handlePlayListData isEmpty";
            boolean bl3 = false;
            Iterator iterator = object;
            a$a.v((a$a)object, string2, string3, false, n11, null);
            boolean bl4 = uGCVideoDialogPlayListFragment.G0((List)collection);
            if (!bl4) {
                a$a.f((a$a)object, "UGCVideoDialogPlayListFragment", "handlePlayListData: Empty data not for current tab, ignoring", false, 4, null);
                return;
            }
            bl4 = uGCVideoList.isLoadDown();
            serializable = uGCVideoList.getPager();
            if (serializable != null) {
                serializable = ((Pager)serializable).getHasMore();
                object = Boolean.TRUE;
                bl2 = Intrinsics.c(serializable, object);
            }
            uGCVideoDialogPlayListFragment.w0(bl4, bl2);
            return;
        }
        n10 = uGCVideoDialogPlayListFragment.G0((List)collection);
        if (n10 == 0) {
            a$a a$a = lg.a.a;
            int n12 = uGCVideoDialogPlayListFragment.i;
            int n13 = uGCVideoDialogPlayListFragment.j;
            object = new StringBuilder();
            ((StringBuilder)object).append("handlePlayListData: Data not for current tab (tab range: ");
            ((StringBuilder)object).append(n12);
            ((StringBuilder)object).append("-");
            ((StringBuilder)object).append(n13);
            ((StringBuilder)object).append("), ignoring");
            String string4 = ((StringBuilder)object).toString();
            a$a.f(a$a, "UGCVideoDialogPlayListFragment", string4, false, 4, null);
            return;
        }
        a$a a$a = lg.a.a;
        Object object2 = (UGCVideo)CollectionsKt.k0((List)collection);
        if (object2 != null) {
            n10 = ((UGCVideo)object2).getPlayListPosition();
            object2 = n10;
        } else {
            n10 = 0;
            object2 = null;
        }
        Object object3 = new StringBuilder();
        Object object4 = "handlePlayListData playListPosition:";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(object2);
        String string5 = ((StringBuilder)object3).toString();
        int n14 = 4;
        String string6 = "UGCVideoDialogPlayListFragment";
        a$a.v(a$a, string6, string5, false, n14, null);
        collection = collection;
        object2 = new ArrayList();
        collection = collection.iterator();
        while (bl = collection.hasNext()) {
            object4 = object3 = collection.next();
            object4 = (UGCVideo)object3;
            n9 = ((UGCVideo)object4).videoUGCPosition();
            int n15 = uGCVideoDialogPlayListFragment.i;
            n8 = uGCVideoDialogPlayListFragment.j;
            if (n9 > n8 || n15 > n9) continue;
            object2.add(object3);
        }
        boolean bl5 = object2.isEmpty();
        if (bl5) {
            object3 = lg.a.a;
            int n16 = 4;
            object4 = "UGCVideoDialogPlayListFragment";
            String string7 = "\u5f53\u524d tab \u6ca1\u6709\u65b0\u6570\u636e\uff0c\u53ea\u5904\u7406 loadmore \u72b6\u6001";
            n8 = 0;
            a$a.v((a$a)object3, (String)object4, string7, false, n16, null);
            bl5 = uGCVideoList.isLoadDown();
            serializable = uGCVideoList.getPager();
            if (serializable != null) {
                serializable = ((Pager)serializable).getHasMore();
                object = Boolean.TRUE;
                bl2 = Intrinsics.c(serializable, object);
            }
            uGCVideoDialogPlayListFragment.w0(bl5, bl2);
            return;
        }
        bl5 = object.isEmpty();
        if (bl5) {
            bl5 = uGCVideoList.isLoadDown();
            object = CollectionsKt.U0((Collection)object2);
            uGCVideoDialogPlayListFragment.N0(bl5, (List)object, (UGCVideoList)serializable);
            this.hideLoading();
            return;
        }
        object = (Iterable)object;
        collection = new Collection<Object>();
        object = object.iterator();
        while (bl = object.hasNext()) {
            object3 = ((lj.i1)object.next()).videoUGCId();
            if (object3 == null) continue;
            collection.add(object3);
        }
        collection = CollectionsKt.W0(collection);
        object = new ArrayList();
        object2 = object2.iterator();
        while (bl = object2.hasNext()) {
            object4 = object3 = object2.next();
            object4 = (UGCVideo)object3;
            Iterable<Object> iterable = collection;
            iterable = collection;
            n9 = CollectionsKt.b0(iterable, object4 = ((UGCVideo)object4).videoUGCId()) ? 1 : 0;
            if (n9 != 0) continue;
            object.add(object3);
        }
        bl5 = object.isEmpty();
        if (!bl5) {
            bl5 = uGCVideoList.isLoadDown();
            object = CollectionsKt.U0((Collection)object);
            uGCVideoDialogPlayListFragment.N0(bl5, (List)object, (UGCVideoList)serializable);
            this.hideLoading();
        } else {
            bl5 = uGCVideoList.isLoadDown();
            serializable = uGCVideoList.getPager();
            if (serializable != null) {
                serializable = ((Pager)serializable).getHasMore();
                object = Boolean.TRUE;
                bl2 = Intrinsics.c(serializable, object);
            }
            uGCVideoDialogPlayListFragment.w0(bl5, bl2);
        }
    }

    private static final UGCVideo y0(UGCVideoDialogPlayListFragment object, int n8) {
        object = ((UGCVideoDialogPlayListFragment)object).c;
        Object object2 = null;
        n8 = (object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null ? (lj.i1)CollectionsKt.l0((List)object, n8) : null) instanceof UGCVideo;
        if (n8 != 0) {
            object2 = object;
            object2 = (UGCVideo)object;
        }
        return object2;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static final void z0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, g g9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoPlayFrom uGCVideoPlayFrom;
        void var12_14;
        Object object = uGCVideoDialogPlayListFragment;
        Object object2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        object2 = view;
        Intrinsics.h(view, "view");
        Object object3 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        boolean bl = ((com.transsion.baseui.util.c)object3).a(n9, l8);
        if (bl) {
            return;
        }
        object3 = uGCVideoDialogPlayListFragment.c;
        if (object3 == null) return;
        if ((object3 = ((BaseQuickAdapter)object3).getData()) == null) return;
        if ((object3 = (lj.i1)CollectionsKt.l0((List)object3, n8)) == null) {
            return;
        }
        object2 = object3.videoUGCId();
        UGCVideoPlayFrom uGCVideoPlayFrom2 = uGCVideoDialogPlayListFragment.e;
        int[] nArray = UGCVideoDialogPlayListFragment$b.a;
        int n10 = uGCVideoPlayFrom2.ordinal();
        n10 = nArray[n10];
        int n11 = 2;
        int n12 = 1;
        if (n10 != n12) {
            if (n10 != n11) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            String string2 = uGCVideoDialogPlayListFragment.v0().E();
        } else {
            String string3 = uGCVideoDialogPlayListFragment.d;
        }
        boolean bl2 = Intrinsics.c(object2, var12_14);
        if (bl2 && object2 != null) {
            n9 = object2.length();
            if (n9 != 0) return;
        }
        object2 = uGCVideoDialogPlayListFragment.getParentFragment();
        bl2 = object2 instanceof UGCVideoDetailBaseFragment;
        String string4 = null;
        if (bl2) {
            object2 = (UGCVideoDetailBaseFragment)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (var12_14 != null && (n10 = var12_14.length()) != 0 && object2 != null) {
            ((UGCVideoDetailBaseFragment)object2).M0();
        }
        UGCVideoPlayFrom uGCVideoPlayFrom3 = ((UGCVideoDialogPlayListFragment)object).e;
        n10 = uGCVideoPlayFrom3.ordinal();
        if ((n10 = nArray[n10]) != n12) {
            if (n10 != n11) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            UGCVideoDetailViewModel uGCVideoDetailViewModel = uGCVideoDialogPlayListFragment.v0();
            Object object4 = object3.videoUGCId();
            if (object4 == null) {
                object4 = "";
            }
            String string5 = (String)uGCVideoDialogPlayListFragment.v0().B().f();
            uGCVideoDetailViewModel.c0((String)object4, string5);
            n10 = object3 instanceof UGCVideo;
            if (n10 != 0) {
                com.transsion.ugcvideodetail.hepler.g g10 = com.transsion.ugcvideodetail.hepler.g.a;
                object4 = object3;
                object4 = (UGCVideo)object3;
                string5 = ((UGCVideoDialogPlayListFragment)object).g;
                Object object5 = object2 != null ? ((UGCVideoDetailBaseFragment)object2).C0() : null;
                String string6 = object2 != null ? ((UGCVideoDetailBaseFragment)object2).A0() : null;
                Object object6 = object2 != null ? (object2 = ((UGCVideoDetailBaseFragment)object2).z0()) : null;
                object2 = g10;
                Object object7 = object4;
                object4 = string5;
                string4 = object5;
                string5 = string6;
                object5 = object6;
                ((com.transsion.ugcvideodetail.hepler.g)object2).c((UGCVideo)object7, n8, (String)object4, string4, string6, (String)object6);
            }
        } else {
            object2 = object3.videoResourceId();
            if (object2 != null) {
                UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel = uGCVideoDialogPlayListFragment.t0();
                uGCLocalVideoDetailViewModel.h((String)object2);
            }
        }
        object2 = ((UGCVideoDialogPlayListFragment)object).e;
        n9 = ((Enum)object2).ordinal();
        if ((n9 = nArray[n9]) != n12) {
            if (n9 != n11) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object2 = uGCVideoDialogPlayListFragment.v0().E();
        } else {
            object2 = ((UGCVideoDialogPlayListFragment)object).d;
        }
        String string7 = ((lj.i1)object3).videoUGCId();
        g9.E1(string7, (String)object2);
        object2 = ((lj.i1)object3).videoUGCId();
        if (object2 != null) {
            uGCVideoDialogPlayListFragment.H0((String)object2);
        }
        if ((object2 = ((UGCVideoDialogPlayListFragment)object).e) != (uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO)) return;
        object3 = ((lj.i1)object3).videoUGCId();
        uGCVideoDialogPlayListFragment.L0((String)object3);
    }

    /*
     * Unable to fully structure code
     */
    public final void K0() {
        block10: {
            block11: {
                block9: {
                    var1_1 = this.e;
                    var2_2 = UGCVideoDialogPlayListFragment$b.a;
                    var3_3 = var1_1.ordinal();
                    var3_3 = var2_2[var3_3];
                    var4_4 = 1;
                    var5_5 = 2;
                    if (var3_3 == var4_4) ** GOTO lbl19
                    if (var3_3 != var5_5) ** GOTO lbl17
                    var1_1 = (UGCVideo)this.v0().G().f();
                    if (var1_1 != null) {
                        var1_1 = var1_1.getUgcVideoId();
                    } else {
                        while (true) {
                            var3_3 = 0;
                            var1_1 = null;
                            break block9;
                            break;
                        }
lbl17:
                        // 1 sources

                        var1_1 = new NoWhenBranchMatchedException();
                        throw var1_1;
lbl19:
                        // 1 sources

                        if ((var1_1 = (DownloadBean)this.t0().i().f()) == null) ** continue;
                        var1_1 = var1_1.getUgcVideoId();
                    }
                }
                if (var1_1 == null || (var4_4 = var1_1.length()) == 0) break block10;
                var2_2 = this.c;
                if (var2_2 == null || (var2_2 = var2_2.getData()) == null) {
                    var2_2 = CollectionsKt.l();
                }
                var6_6 = var2_2;
                var6_6 = (Collection)var2_2;
                var7_7 = var6_6.isEmpty();
                if (var7_7) break block10;
                var7_7 = (var2_2 = (Iterable)var2_2) instanceof Collection;
                if (!var7_7) break block11;
                var6_6 = var2_2;
                var6_6 = (Collection)var2_2;
                var7_7 = var6_6.isEmpty();
                if (var7_7) break block10;
            }
            var2_2 = ((Iterable)var2_2).iterator();
            while (var7_7 = var2_2.hasNext()) {
                var6_6 = ((lj.i1)var2_2.next()).videoUGCId();
                var7_7 = Intrinsics.c(var6_6, var1_1);
                if (!var7_7) continue;
                UGCVideoDialogPlayListFragment.P0(this, (String)var1_1, null, var5_5, null);
                this.H0((String)var1_1);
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
        Object object;
        boolean bl = true;
        Object object2 = new g(bl);
        Object object3 = new k1(this, (g)object2);
        ((BaseQuickAdapter)object2).w1((d)object3);
        object3 = this.e;
        Object object4 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object3 == object4) {
            ((BaseQuickAdapter)object2).h0().z(bl);
            ((BaseQuickAdapter)object2).h0().y(bl);
            object3 = ((BaseQuickAdapter)object2).h0();
            int n8 = 3;
            ((f)object3).E(n8);
            object3 = ((BaseQuickAdapter)object2).h0();
            object4 = new l1(this);
            ((f)object3).D((p6.f)object4);
            ((BaseQuickAdapter)object2).o0().d(bl);
            object = ((BaseQuickAdapter)object2).o0();
            int n9 = 2;
            ((r6.g)object).c(n9);
            object = ((BaseQuickAdapter)object2).o0();
            object3 = new m1(this);
            ((r6.g)object).b((p6.g)object3);
        }
        this.c = object2;
        object2 = (l)this.getMViewBinding();
        if (object2 != null && (object2 = ((l)object2).c) != null) {
            object3 = this.requireContext();
            object = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.c;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        this.initExposureHelper();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void initViewModel() {
        Object object = this.e;
        int[] nArray = UGCVideoDialogPlayListFragment$b.a;
        int n8 = ((Enum)object).ordinal();
        int n9 = 1;
        if ((n8 = nArray[n8]) == n9) {
            object = this.t0().k();
            i1 i12 = new i1(this);
            UGCVideoDialogPlayListFragment$c uGCVideoDialogPlayListFragment$c = new UGCVideoDialogPlayListFragment$c(i12);
            ((LiveData)object).j(this, uGCVideoDialogPlayListFragment$c);
            object = this.t0().i();
            j1 j12 = new j1(this);
            uGCVideoDialogPlayListFragment$c = new UGCVideoDialogPlayListFragment$c(j12);
            ((LiveData)object).j(this, uGCVideoDialogPlayListFragment$c);
            return;
        }
        n9 = 2;
        if (n8 == n9) {
            object = this.v0().C();
            g1 g12 = new g1(this);
            UGCVideoDialogPlayListFragment$c uGCVideoDialogPlayListFragment$c = new UGCVideoDialogPlayListFragment$c(g12);
            ((LiveData)object).j(this, uGCVideoDialogPlayListFragment$c);
            object = this.v0().M();
            h1 h12 = new h1(this);
            uGCVideoDialogPlayListFragment$c = new UGCVideoDialogPlayListFragment$c(h12);
            ((LiveData)object).j(this, uGCVideoDialogPlayListFragment$c);
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public void onHiddenChanged(boolean bl) {
        b b9;
        super.onHiddenChanged(bl);
        if (bl && (b9 = this.f) != null) {
            b9.f();
        }
    }

    public void onPause() {
        super.onPause();
        b b9 = this.f;
        if (b9 != null) {
            b9.f();
        }
    }

    public void receiveArguments() {
        int n8;
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        int n9 = 0;
        Object object2 = null;
        if (object != null) {
            string2 = "tab_index";
            n9 = ((BaseBundle)object).getInt(string2, 0);
        }
        this.h = n9;
        object = this.getArguments();
        n9 = 1;
        if (object != null) {
            string2 = "tab_start_position";
            n9 = ((BaseBundle)object).getInt(string2, n9);
        }
        this.i = n9;
        object = this.getArguments();
        n9 = 50;
        if (object != null) {
            string2 = "tab_end_position";
            n9 = ((BaseBundle)object).getInt(string2, n9);
        }
        this.j = n9;
        object = this.getArguments();
        if (object != null) {
            object2 = "video_from";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            object = UGCVideoPlayFrom.ON_LINE_VIDEO;
            n8 = ((UGCVideoPlayFrom)((Object)object)).getValue();
        }
        object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        int n10 = ((UGCVideoPlayFrom)((Object)object2)).getValue();
        if (n8 != n10) {
            object2 = UGCVideoPlayFrom.LOCAL_VIDEO;
        }
        this.e = object2;
        object = this.getParentFragment();
        n9 = 0;
        object2 = null;
        if (object != null && (object = ((Fragment)object).getParentFragment()) != null && (n10 = object instanceof UGCVideoDetailBaseFragment) != 0) {
            object = (UGCVideoDetailBaseFragment)object;
            object2 = ((UGCVideoDetailBaseFragment)object).x0();
        }
        this.g = object2;
    }

    public void retryLoadData() {
    }

    public final void s0() {
        int n8;
        int n9;
        int n10;
        Object object;
        block10: {
            Object object2;
            block9: {
                boolean bl;
                object = this.e;
                object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
                if (object != object2) {
                    return;
                }
                object = this.c;
                if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
                    object = CollectionsKt.l();
                }
                if (!(bl = (object = (Collection)object).isEmpty())) {
                    this.hideLoading();
                    return;
                }
                object = (List)this.v0().C().f();
                if (object == null) {
                    object = CollectionsKt.l();
                }
                if ((n10 = (object = (Iterable)object) instanceof Collection) == 0) break block9;
                object2 = object;
                object2 = (Collection)object;
                n10 = object2.isEmpty();
                if (n10 != 0) break block10;
            }
            object = ((Iterable)object).iterator();
            while ((n10 = object.hasNext()) != 0) {
                object2 = (UGCVideo)object.next();
                n10 = ((UGCVideo)object2).getPlayListPosition();
                n9 = this.i;
                n8 = this.j;
                if (n10 > n8 || n9 > n10) continue;
                this.hideLoading();
                return;
            }
        }
        this.showLoading();
        object = (String)this.v0().B().f();
        if (object == null) {
            return;
        }
        n10 = this.i + 8;
        n9 = this.j;
        n10 = Math.min(n10, n9);
        Object object3 = lg.a.a;
        n8 = this.h;
        int n11 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("checkAndLoadDataIfNeeded: tabIndex=");
        stringBuilder.append(n8);
        stringBuilder.append(", requesting data range=[");
        stringBuilder.append(n11);
        stringBuilder.append("-");
        stringBuilder.append(n10);
        stringBuilder.append("]");
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object3, "UGCVideoDialogPlayListFragment", string2, false, 4, null);
        object3 = this.v0();
        n8 = this.i;
        ((UGCVideoDetailViewModel)object3).X((String)object, n8, n10, true);
    }

    public l u0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.l.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

