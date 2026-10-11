/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$id;
import com.transsion.home.bean.PlayListResp;
import com.transsion.home.category.PlayListActivity;
import com.transsion.home.category.adapter.j;
import com.transsion.home.category.fragment.PlayListFragment$a;
import com.transsion.home.category.fragment.PlayListFragment$b;
import com.transsion.home.category.fragment.PlayListFragment$c;
import com.transsion.home.viewmodel.PlayListViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PlayListType;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f$a;
import ej.f$b;
import fl.k;
import fl.l;
import fl.m;
import fl.n;
import fl.o;
import fl.p;
import fl.q;
import fl.r;
import fl.s;
import fl.t;
import fl.u;
import fl.v;
import fl.w;
import hl.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import org.json.JSONObject;
import r6.f;
import rl.h;
import rl.i;
import uh.b$a;

public final class PlayListFragment
extends PageStatusFragment {
    public static final PlayListFragment$a l;
    public static final int m;
    private PlayListViewModel a;
    private String b;
    private String c;
    private String d;
    private String e;
    private int f;
    private b g;
    private j h;
    private com.transsion.home.category.adapter.b i;
    private final Lazy j;
    private BiddingListManager k;

    static {
        PlayListFragment$a playListFragment$a;
        l = playListFragment$a = new PlayListFragment$a(null);
        m = 8;
    }

    public PlayListFragment() {
        Object object = new r();
        this.j = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ String A0(PlayListFragment playListFragment) {
        return playListFragment.d;
    }

    public static final /* synthetic */ j B0(PlayListFragment playListFragment) {
        return playListFragment.h;
    }

    public static final /* synthetic */ boolean C0(PlayListFragment playListFragment) {
        return playListFragment.U0();
    }

    private final void D0(boolean bl) {
        FragmentActivity fragmentActivity;
        boolean bl2;
        boolean bl3 = this.isAdded();
        if (bl3 && (bl2 = (fragmentActivity = this.getActivity()) instanceof PlayListActivity)) {
            fragmentActivity = (PlayListActivity)fragmentActivity;
            ((PlayListActivity)fragmentActivity).e0(bl);
        }
    }

    private final void E0(Subject serializable, int n8) {
        Object object = this.getContext();
        if (object != null) {
            boolean bl;
            object = this.requireContext();
            Intrinsics.g(object, "requireContext(...)");
            String string2 = "play_list_page";
            String string3 = "playlist";
            String string4 = rl.h.g((Subject)serializable, string3, (Context)object, string2);
            i i8 = this.F0();
            object = null;
            String string5 = serializable != null ? (string2 = ((Subject)serializable).getSubjectId()) : null;
            if (serializable != null) {
                object = ((Subject)serializable).getOps();
            }
            Context context = object;
            Integer n9 = n8;
            if (serializable != null && (serializable = ((Subject)serializable).getHasResource()) != null) {
                bl = (Boolean)serializable;
            } else {
                bl = false;
                serializable = null;
            }
            String string6 = this.c;
            String string7 = this.d;
            String string8 = this.b;
            String string9 = "playlist";
            i8.a(string9, string4, string5, (String)((Object)context), n9, bl, string6, string7, string8);
        }
    }

    private final i F0() {
        return (i)this.j.getValue();
    }

    private static final Unit H0(PlayListFragment playListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = playListFragment;
        int n9 = n8;
        Object object2 = biddingNativeManager;
        Object object3 = "current";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            boolean bl = playListFragment.U0();
            int n10 = 0;
            if (bl) {
                object3 = new Staff();
                ((Staff)object3).setNonAdDelegate(biddingNativeManager);
                object2 = playListFragment.i;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    n10 = object2.size();
                }
                if (n9 < n10) {
                    object = ((PlayListFragment)object).i;
                    if (object != null) {
                        ((BaseQuickAdapter)object).n(n9, object3);
                    }
                } else {
                    object = ((PlayListFragment)object).i;
                    if (object != null) {
                        ((BaseQuickAdapter)object).p(object3);
                    }
                }
            } else {
                int n11 = -1 >>> 5;
                long l8 = 0L;
                long l9 = 0L;
                int n12 = -1;
                object3 = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n12, n11, null);
                ((Subject)object3).setNonAdDelegate(biddingNativeManager);
                object2 = playListFragment.h;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    n10 = object2.size();
                }
                if (n9 < n10) {
                    object = ((PlayListFragment)object).h;
                    if (object != null) {
                        ((BaseQuickAdapter)object).n(n9, object3);
                    }
                } else {
                    object = ((PlayListFragment)object).h;
                    if (object != null) {
                        ((BaseQuickAdapter)object).p(object3);
                    }
                }
            }
        }
        return Unit.a;
    }

    private final com.transsion.home.category.adapter.b I0() {
        Object object = new ArrayList();
        Object object2 = this.g;
        com.transsion.home.category.adapter.b b9 = new com.transsion.home.category.adapter.b((List)object, (b)object2);
        object = b9.h0();
        boolean bl = true;
        ((f)object).z(bl);
        b9.h0().y(bl);
        object = b9.h0();
        object2 = new w(this);
        ((f)object).D((p6.f)object2);
        object = new l(b9, this);
        b9.w1((p6.d)object);
        this.i = b9;
        return b9;
    }

    private static final void J0(PlayListFragment playListFragment) {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            playListFragment.loadMore();
        } else {
            object = uh.b.a;
            int n8 = R$string.no_network;
            ((b$a)object).d(n8);
            object = (gl.t)playListFragment.getMViewBinding();
            if (object != null && (object = ((gl.t)object).e) != null) {
                m m8 = new m(playListFragment);
                long l8 = 300L;
                ((View)object).postDelayed(m8, l8);
            }
        }
    }

    private static final void K0(PlayListFragment object) {
        object = ((PlayListFragment)object).i;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void L0(com.transsion.home.category.adapter.b object, PlayListFragment playListFragment, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Object object4 = "view";
        Intrinsics.h(object3, (String)object4);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        int n9 = object2 instanceof Staff;
        if (n9 != 0) {
            object3 = TheRouter.c("/movie/staff");
            object4 = object2;
            object4 = (Staff)object2;
            String string2 = ((Staff)object4).getStaffId();
            object3 = ((Navigator)object3).K("id", string2);
            object2 = (Serializable)object2;
            object2 = ((Navigator)object3).J("staff", (Serializable)object2);
            object = ((BaseQuickAdapter)object).getContext();
            n9 = 2;
            string2 = null;
            Navigator.x((Navigator)object2, (Context)object, null, n9, null);
            i i8 = playListFragment.F0();
            String string3 = ((Staff)object4).getStaffId();
            String string4 = ((Staff)object4).getOps();
            Integer n10 = n8;
            String string5 = playListFragment.c;
            String string6 = playListFragment.d;
            String string7 = playListFragment.b;
            String string8 = "playlist";
            i8.c(string8, string3, string4, n10, string5, string6, string7);
        }
    }

    private final j M0() {
        Object object = new ArrayList();
        Object object2 = this.g;
        j j8 = new j((List)object, (b)object2);
        object = j8.h0();
        boolean bl = true;
        ((f)object).z(bl);
        j8.h0().y(bl);
        object = j8.h0();
        object2 = new t(this);
        ((f)object).D((p6.f)object2);
        object = new u(this);
        j8.w1((p6.d)object);
        int n8 = R$id.ll_download;
        object = new int[]{n8};
        j8.l((int[])object);
        object = new v(this);
        j8.s1((p6.b)object);
        this.h = j8;
        return j8;
    }

    private static final void N0(PlayListFragment playListFragment) {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            playListFragment.loadMore();
        } else {
            object = uh.b.a;
            int n8 = R$string.no_network;
            ((b$a)object).d(n8);
            object = (gl.t)playListFragment.getMViewBinding();
            if (object != null && (object = ((gl.t)object).e) != null) {
                n n9 = new n(playListFragment);
                long l8 = 300L;
                ((View)object).postDelayed(n9, l8);
            }
        }
    }

    private static final void O0(PlayListFragment object) {
        object = ((PlayListFragment)object).h;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void P0(PlayListFragment playListFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Object object3 = "view";
        Intrinsics.h(object2, (String)object3);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            boolean bl2;
            object = (Subject)object;
            object2 = "play_list_page";
            rl.h.f((Subject)object, (String)object2);
            object3 = playListFragment.F0();
            String string2 = ((Subject)object).getSubjectId();
            String string3 = ((Subject)object).getOps();
            Integer n9 = n8;
            object = ((Subject)object).getHasResource();
            if (object != null) {
                bl2 = (Boolean)object;
            } else {
                bl2 = false;
                object = null;
            }
            String string4 = playListFragment.c;
            String string5 = playListFragment.d;
            String string6 = playListFragment.b;
            String string7 = "playlist";
            ((i)object3).e(string7, string2, string3, n9, bl2, string4, string5, string6);
        }
    }

    private static final void Q0(PlayListFragment playListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        int n10 = c9.a(n9, l8);
        if (n10 != 0) {
            return;
        }
        n10 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof Subject;
        object = n10 != 0 ? (Subject)object : null;
        int n11 = view.getId();
        if (n11 == (n10 = R$id.ll_download)) {
            playListFragment.E0((Subject)object, n8);
        }
    }

    private static final void R0(PlayListFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final void S0(PlayListFragment playListFragment, gl.t object, AppBarLayout view, int n8) {
        Object object2 = playListFragment.getContext();
        if (object2 == null) {
            return;
        }
        n8 = Math.abs(n8);
        int n9 = ((AppBarLayout)view).getTotalScrollRange();
        object2 = "tvTitleExpand";
        String string2 = "tvTitle";
        if (n8 >= n9) {
            view = ((gl.t)object).f;
            Object object3 = playListFragment.requireContext();
            int n10 = R$color.bg_01;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            view.setBackgroundColor(n8);
            view = ((gl.t)object).c;
            object3 = playListFragment.requireContext();
            n10 = R$color.btn_back;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            object3 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object3);
            view = ((gl.t)object).g;
            Intrinsics.g(view, string2);
            jg.c.k(view);
            object = ((gl.t)object).h;
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
            boolean bl = true;
            playListFragment.D0(bl);
        } else {
            view = ((gl.t)object).f;
            Object object4 = playListFragment.requireContext();
            int n11 = R$color.transparent;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            view.setBackgroundColor(n8);
            view = ((gl.t)object).c;
            object4 = playListFragment.requireContext();
            n11 = R$color.common_white;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            object4 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object4);
            view = ((gl.t)object).g;
            Intrinsics.g(view, string2);
            jg.c.g(view);
            object = ((gl.t)object).h;
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
            boolean bl = false;
            object = null;
            playListFragment.D0(false);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit T0(PlayListFragment object, PlayListResp object2) {
        ((PageStatusFragment)object).showContentView();
        super.Y0((PlayListResp)object2);
        boolean n8 = super.U0();
        int n9 = 4;
        int n10 = 1;
        if (n8) {
            int n11;
            Object object3 = ((PlayListFragment)object).i;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n11 = ((f)object3).r()) == n10 && (object3 = ((PlayListFragment)object).i) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).s();
            }
            if (object2 != null) {
                Object object4;
                void var2_6;
                object3 = ((PlayListResp)object2).getStaffs();
                if (object3 != null) {
                    int n12 = object3.size();
                } else {
                    boolean bl = false;
                    object3 = null;
                }
                if (var2_6 < n9 && (object4 = ((PlayListFragment)object).i) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    r6.f.u((f)object4, false, n10, null);
                }
                if ((object4 = ((PlayListFragment)object).i) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (n9 = object4.size()) == 0 && var2_6 == false) {
                    PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, n10, null);
                } else {
                    super.Z0((PlayListResp)object2);
                }
                object = ((PageStatusFragment)object).getLogViewConfig();
                if (object != null) {
                    ((hj.b)object).k(n10 != 0);
                }
            } else {
                int n13;
                object2 = ((PlayListFragment)object).i;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n13 = object2.size()) == 0) {
                    PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, n10, null);
                }
            }
        } else {
            int n14;
            Object object5 = ((PlayListFragment)object).h;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null && (n14 = ((f)object5).r()) == n10 && (object5 = ((PlayListFragment)object).h) != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                ((f)object5).s();
            }
            if (object2 != null) {
                Object object6;
                void var2_10;
                object5 = ((PlayListResp)object2).getSubjects();
                if (object5 != null) {
                    int n15 = object5.size();
                } else {
                    boolean bl = false;
                    object5 = null;
                }
                if (var2_10 < n9 && (object6 = ((PlayListFragment)object).h) != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                    r6.f.u((f)object6, false, n10, null);
                }
                if ((object6 = ((PlayListFragment)object).h) != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null && (n9 = object6.size()) == 0 && var2_10 == false) {
                    PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, n10, null);
                } else {
                    super.Z0((PlayListResp)object2);
                }
                object = ((PageStatusFragment)object).getLogViewConfig();
                if (object != null) {
                    ((hj.b)object).k(n10 != 0);
                }
            } else {
                int n16;
                object2 = ((PlayListFragment)object).h;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n16 = object2.size()) == 0) {
                    PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, n10, null);
                }
            }
        }
        return Unit.a;
    }

    private final boolean U0() {
        String string2 = this.c;
        String string3 = PlayListType.CAST.getValue();
        return Intrinsics.c(string2, string3);
    }

    private static final i V0() {
        i i8 = new i();
        return i8;
    }

    private final void W0() {
        q q8 = new q(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, q8);
    }

    private static final Unit X0(PlayListFragment object, AddToDownloadEvent addToDownloadEvent) {
        block15: {
            int n8;
            Iterator iterator;
            block14: {
                Intrinsics.h(addToDownloadEvent, "value");
                iterator = ((PlayListFragment)object).h;
                n8 = -1;
                if (iterator == null) break block14;
                iterator = ((BaseQuickAdapter)((Object)iterator)).getData();
                if (iterator == null) break block14;
                iterator = iterator.iterator();
                int n9 = 0;
                while (true) {
                    boolean bl = iterator.hasNext();
                    if (!bl) break;
                    Object object2 = iterator.next();
                    object2 = (Subject)object2;
                    object2 = ((Subject)object2).getSubjectId();
                    String string2 = addToDownloadEvent.getSubjectId();
                    bl = Intrinsics.c(object2, string2);
                    if (bl) {
                        n8 = n9;
                        break;
                    }
                    ++n9;
                    continue;
                    break;
                }
            }
            if (n8 < 0) break block15;
            object = ((PlayListFragment)object).h;
            if (object == null) break block15;
            try {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
            catch (Exception exception) {
                object = lg.a.a;
                int n10 = 2;
                iterator = null;
                String string3 = " callback change data fail";
                a$a.g((a$a)object, string3, false, n10, null);
            }
        }
        return Unit.a;
    }

    private final void Y0(PlayListResp iterator) {
        int n8;
        int n9;
        String string2 = iterator != null ? ((PlayListResp)((Object)iterator)).getOps() : null;
        Object object = string2 != null && (n9 = string2.length()) != 0 ? new JSONObject(string2) : new JSONObject();
        Object object2 = this.d;
        ((JSONObject)object).put("rec_type", object2);
        object2 = this.b;
        ((JSONObject)object).put("label", object2);
        string2 = ((JSONObject)object).toString();
        if (iterator != null && (object = ((PlayListResp)((Object)iterator)).getStaffs()) != null) {
            object = ((Iterable)object).iterator();
            while ((n8 = object.hasNext()) != 0) {
                int n10;
                object2 = (Staff)object.next();
                String string3 = ((Staff)object2).getOps();
                if (string3 != null && (n10 = string3.length()) != 0) continue;
                ((Staff)object2).setOps(string2);
            }
        }
        if (iterator != null && (iterator = ((PlayListResp)((Object)iterator)).getSubjects()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = (Subject)iterator.next();
                object2 = ((Subject)object).getOps();
                if (object2 != null && (n8 = object2.length()) != 0) continue;
                ((Subject)object).setOps(string2);
            }
        }
    }

    private final void Z0(PlayListResp object) {
        Object object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        object2 = (gl.t)this.getMViewBinding();
        if (object2 != null) {
            String string2;
            int n8;
            Object object3 = ((PlayListResp)object).getTitle();
            if (object3 != null && (n8 = object3.length()) > 0) {
                object3 = ((gl.t)object2).g;
                string2 = ((PlayListResp)object).getTitle();
                ((TextView)object3).setText(string2);
                object3 = ((gl.t)object2).h;
                string2 = ((PlayListResp)object).getTitle();
                ((TextView)object3).setText(string2);
            }
            n8 = this.U0() ? 1 : 0;
            string2 = "ivCover";
            String string3 = "requireContext(...)";
            Object object4 = null;
            Object object5 = "";
            boolean bl = true;
            if (n8 != 0) {
                boolean bl2;
                if ((object = ((PlayListResp)object).getStaffs()) != null && (object3 = this.i) != null) {
                    object = (Collection)object;
                    ((BaseQuickAdapter)object3).q((Collection)object);
                }
                if ((object = this.i) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = (object = (Collection)object).isEmpty() ^ bl) == bl) {
                    object = this.i;
                    if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                        object4 = object = object.get(0);
                        object4 = (Staff)object;
                    }
                    object = ej.f.a;
                    object3 = this.requireContext();
                    Intrinsics.g(object3, string3);
                    object = ((f$a)object).m((Context)object3);
                    if (object4 != null && (object3 = ((Staff)object4).getAvatarUrl()) != null) {
                        object5 = object3;
                    }
                    object = ((f$b)object).g((String)object5);
                    object2 = ((gl.t)object2).d;
                    Intrinsics.g(object2, string2);
                    ((f$b)object).d((ImageView)object2);
                }
            } else {
                boolean bl3;
                object3 = ((PlayListResp)object).getSubjects();
                if (object3 != null) {
                    boolean bl4;
                    object = ((PlayListResp)object).getShowRank();
                    Object object6 = this.h;
                    if (object6 != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null && (bl4 = object6.isEmpty()) == bl && object != null && (object6 = this.h) != null) {
                        bl3 = (Boolean)object;
                        ((j)object6).T1(bl3);
                    }
                    if ((object = this.h) != null) {
                        object3 = (Collection)object3;
                        ((BaseQuickAdapter)object).q((Collection)object3);
                    }
                }
                if ((object = this.h) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl3 = (object = (Collection)object).isEmpty() ^ bl) == bl) {
                    object = this.h;
                    if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                        object4 = object = object.get(0);
                        object4 = (Subject)object;
                    }
                    object = ej.f.a;
                    object3 = this.requireContext();
                    Intrinsics.g(object3, string3);
                    object = ((f$a)object).m((Context)object3);
                    if (object4 == null || (object3 = ((Subject)object4).getCover()) == null || (object3 = ((Cover)object3).getUrl()) == null) {
                        object3 = object5;
                    }
                    object = ((f$b)object).g((String)object3);
                    if (object4 != null && (object3 = ((Subject)object4).getCover()) != null && (object3 = ((Cover)object3).getThumbnail()) != null) {
                        object5 = object3;
                    }
                    object = ((f$b)object).l((String)object5);
                    object2 = ((gl.t)object2).d;
                    Intrinsics.g(object2, string2);
                    ((f$b)object).d((ImageView)object2);
                }
            }
        }
    }

    private final void initAd() {
        Object object;
        Object object2 = com.transsion.ad.strategy.d.a.a("");
        Object object3 = this.c;
        if (object3 != null) {
            object = "category";
            object2.put(object, object3);
        }
        object3 = new BiddingListManager();
        object = (gl.t)this.getMViewBinding();
        object = object != null ? ((gl.t)object).e : null;
        ((BiddingListManager)object3).F((RecyclerView)object);
        object = androidx.lifecycle.v.a(this);
        ((BiddingListManager)object3).A((n0)object);
        ((BiddingListManager)object3).G("PlayListScene");
        ((BiddingListManager)object3).B((Map)object2);
        object2 = new s(this);
        ((BiddingListManager)object3).z((Function2)object2);
        this.k = object3;
    }

    public static /* synthetic */ void j0(PlayListFragment playListFragment, gl.t t8, AppBarLayout appBarLayout, int n8) {
        PlayListFragment.S0(playListFragment, t8, appBarLayout, n8);
    }

    public static /* synthetic */ void k0(PlayListFragment playListFragment) {
        PlayListFragment.K0(playListFragment);
    }

    public static /* synthetic */ Unit l0(PlayListFragment playListFragment, PlayListResp playListResp) {
        return PlayListFragment.T0(playListFragment, playListResp);
    }

    private final void loadData() {
        String string2;
        String string3;
        String string4;
        Object object = this.a;
        if (object == null) {
            Intrinsics.z("viewModel");
            object = null;
        }
        PlayListViewModel playListViewModel = object;
        object = this.b;
        Object object2 = "";
        if (object == null) {
            object = object2;
        }
        if ((string4 = this.c) == null) {
            string4 = object2;
        }
        if ((string3 = this.d) == null) {
            string3 = object2;
        }
        if ((string2 = this.e) == null) {
            string2 = object2;
        }
        int n8 = this.f;
        object2 = object;
        playListViewModel.f((String)object, string4, string3, string2, n8);
    }

    private final void loadMore() {
        this.loadData();
    }

    public static /* synthetic */ Unit m0(PlayListFragment playListFragment, AddToDownloadEvent addToDownloadEvent) {
        return PlayListFragment.X0(playListFragment, addToDownloadEvent);
    }

    public static /* synthetic */ Unit n0(PlayListFragment playListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return PlayListFragment.H0(playListFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void o0(com.transsion.home.category.adapter.b b9, PlayListFragment playListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PlayListFragment.L0(b9, playListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void p0(PlayListFragment playListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PlayListFragment.Q0(playListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void q0(PlayListFragment playListFragment) {
        PlayListFragment.O0(playListFragment);
    }

    public static /* synthetic */ void r0(PlayListFragment playListFragment, View view) {
        PlayListFragment.R0(playListFragment, view);
    }

    private final void reload() {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.loadDefaultData();
        } else {
            this.showLoadingView();
            this.showNoNetworkViewDelayed();
        }
    }

    public static /* synthetic */ void s0(PlayListFragment playListFragment) {
        PlayListFragment.J0(playListFragment);
    }

    public static /* synthetic */ void t0(PlayListFragment playListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PlayListFragment.P0(playListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ i u0() {
        return PlayListFragment.V0();
    }

    public static /* synthetic */ void v0(PlayListFragment playListFragment) {
        PlayListFragment.N0(playListFragment);
    }

    public static final /* synthetic */ com.transsion.home.category.adapter.b w0(PlayListFragment playListFragment) {
        return playListFragment.i;
    }

    public static final /* synthetic */ String x0(PlayListFragment playListFragment) {
        return playListFragment.c;
    }

    public static final /* synthetic */ String y0(PlayListFragment playListFragment) {
        return playListFragment.b;
    }

    public static final /* synthetic */ i z0(PlayListFragment playListFragment) {
        return playListFragment.F0();
    }

    public gl.t G0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.t.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.W0();
    }

    public void initViewData() {
        Object object = (gl.t)this.getMViewBinding();
        if (object != null && (object = ((gl.t)object).f) != null) {
            jg.c.e((View)object);
        }
        this.pageStateFitStatusBar();
        this.initAd();
        object = (gl.t)this.getMViewBinding();
        if (object != null) {
            View view = ((gl.t)object).c;
            Object object2 = new o(this);
            view.setOnClickListener((View.OnClickListener)object2);
            view = ((gl.t)object).e;
            Context context = view.getContext();
            object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)view).setLayoutManager((RecyclerView$m)object2);
            PlayListFragment$b playListFragment$b = new PlayListFragment$b(this);
            int n8 = 4;
            float f9 = 0.6f;
            object2 = new b(f9, playListFragment$b, false, n8, null);
            int n9 = 2;
            ((b)object2).l(n9);
            ((RecyclerView)view).addOnScrollListener((RecyclerView$r)object2);
            this.g = object2;
            boolean bl = this.U0();
            object2 = bl ? this.I0() : this.M0();
            ((RecyclerView)view).setAdapter((RecyclerView$Adapter)object2);
            view = ((gl.t)object).b;
            object2 = new p(this, (gl.t)object);
            ((AppBarLayout)view).addOnOffsetChangedListener((AppBarLayout$g)object2);
        }
    }

    public void initViewModel() {
        Object object = new v0(this);
        this.a = object = (PlayListViewModel)((v0)object).a(PlayListViewModel.class);
        Object object2 = null;
        Object object3 = "viewModel";
        if (object == null) {
            Intrinsics.z((String)object3);
            object = null;
        }
        int n8 = 1;
        ((PlayListViewModel)object).i(n8);
        object = this.a;
        if (object == null) {
            Intrinsics.z((String)object3);
        } else {
            object2 = object;
        }
        object = ((PlayListViewModel)object2).g();
        object2 = new k(this);
        object3 = new PlayListFragment$c((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void loadDefaultData() {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.showLoadingView();
            this.loadData();
        }
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("playlist", false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.k;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void receiveArguments() {
        String string2;
        Object object = this.getArguments();
        String string3 = "category";
        String string4 = "label";
        if (object != null) {
            int n8;
            this.b = string2 = ((BaseBundle)object).getString(string4);
            this.c = string2 = ((BaseBundle)object).getString(string3);
            this.d = string2 = ((BaseBundle)object).getString("recType");
            this.e = string2 = ((BaseBundle)object).getString("topIds");
            string2 = "tabId";
            this.f = n8 = ((BaseBundle)object).getInt(string2, 0);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            string2 = this.b;
            ((HashMap)object).put(string4, string2);
            string4 = this.c;
            ((HashMap)object).put(string3, string4);
            string3 = "rec_type";
            string4 = this.d;
            ((HashMap)object).put(string3, string4);
        }
    }

    public void retryLoadData() {
        int n8 = this.U0();
        if (n8 != 0) {
            Object object = this.i;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
                this.reload();
            } else {
                LoadMoreStatus loadMoreStatus;
                LoadMoreStatus loadMoreStatus2;
                object = this.i;
                if (object != null && (loadMoreStatus2 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                    object = ((BaseQuickAdapter)object).h0();
                    ((f)object).w();
                }
            }
        } else {
            Object object = this.h;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
                this.reload();
            } else {
                LoadMoreStatus loadMoreStatus;
                LoadMoreStatus loadMoreStatus3;
                object = this.h;
                if (object != null && (loadMoreStatus3 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                    object = ((BaseQuickAdapter)object).h0();
                    ((f)object).w();
                }
            }
        }
    }
}

