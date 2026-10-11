/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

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
import androidx.recyclerview.widget.LinearLayoutManager;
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
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.model.ShortTvPlayListResp;
import com.transsion.shorttv._channel.model.ShortTvPlayListType;
import com.transsion.shorttv._channel.ui.activity.ShortTvPlayListActivity;
import com.transsion.shorttv._channel.ui.adapter.e;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment$a;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment$b;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment$c;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvPlayListViewModel;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.Staff;
import com.transsion.shorttv.bean.Subject;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f$a;
import ej.f$b;
import fs.b$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import lg.a$a;
import ms.b0;
import nh.m;
import ns.a;
import org.json.JSONObject;
import qr.l;
import qr.n;
import qr.o;
import qr.p;
import qr.q;
import qr.r;
import qr.s;
import qr.t;
import qr.u;
import qr.v;
import qr.w;
import qr.x;
import r6.f;
import tr.b;
import tr.d;

public final class ShortTvPlayListFragment
extends PageStatusFragment {
    public static final ShortTvPlayListFragment$a t;
    private ShortTvPlayListViewModel i;
    private String j;
    private String k;
    private String l;
    private String m;
    private int n;
    private xr.b o;
    private e p;
    private com.transsion.shorttv._channel.ui.adapter.a q;
    private final Lazy r;
    private BiddingListManager s;

    static {
        ShortTvPlayListFragment$a shortTvPlayListFragment$a;
        t = shortTvPlayListFragment$a = new ShortTvPlayListFragment$a(null);
    }

    public ShortTvPlayListFragment() {
        Object object = new p();
        this.r = object = LazyKt.b((Function0)object);
    }

    private final void A0(Subject subject, int n8) {
        ShortTvPlayListFragment shortTvPlayListFragment = this;
        Object object = this.getContext();
        if (object != null) {
            String string2;
            Object object2 = a.a;
            Object object3 = object;
            object3 = (FragmentActivity)object;
            boolean bl = false;
            object = null;
            String string3 = subject != null ? (string2 = subject.getOps()) : null;
            Boolean bl2 = Boolean.TRUE;
            int n9 = 64;
            string2 = "playlist";
            String string4 = "download_subject";
            boolean bl3 = true;
            a.b((a)object2, (FragmentActivity)object3, string2, string3, string4, bl3, subject, null, bl2, n9, null);
            d d9 = this.B0();
            Object object4 = subject != null ? (object2 = subject.getSubjectId()) : null;
            if (subject != null) {
                object = subject.getOps();
            }
            Context context = object;
            Integer n10 = n8;
            if (subject != null && (object = subject.getHasResource()) != null) {
                bl = (Boolean)object;
            } else {
                bl = false;
                object = null;
            }
            object = shortTvPlayListFragment.k;
            object2 = shortTvPlayListFragment.l;
            object3 = shortTvPlayListFragment.j;
            String string5 = "playlist";
            String string6 = "download_subject";
            d9.a(string5, string6, (String)object4, (String)((Object)context), n10, bl, (String)object, (String)object2, (String)object3);
        }
    }

    private final d B0() {
        return (d)this.r.getValue();
    }

    private static final Unit D0(ShortTvPlayListFragment shortTvPlayListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = shortTvPlayListFragment;
        int n9 = n8;
        Object object2 = biddingNativeManager;
        Object object3 = "current";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            boolean bl = shortTvPlayListFragment.Q0();
            int n10 = 0;
            if (bl) {
                object3 = new Staff();
                ((Staff)object3).setNonAdDelegate(biddingNativeManager);
                object2 = shortTvPlayListFragment.q;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    n10 = object2.size();
                }
                if (n9 < n10) {
                    object = ((ShortTvPlayListFragment)object).q;
                    if (object != null) {
                        ((BaseQuickAdapter)object).n(n9, object3);
                    }
                } else {
                    object = ((ShortTvPlayListFragment)object).q;
                    if (object != null) {
                        ((BaseQuickAdapter)object).p(object3);
                    }
                }
            } else {
                int n11 = -1 >>> 2;
                long l8 = 0L;
                long l9 = 0L;
                int n12 = -1;
                object3 = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, false, null, null, 0, 0, null, 0, null, 0, null, n12, n11, null);
                ((Subject)object3).setNonAdDelegate(biddingNativeManager);
                object2 = shortTvPlayListFragment.p;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    n10 = object2.size();
                }
                if (n9 < n10) {
                    object = ((ShortTvPlayListFragment)object).p;
                    if (object != null) {
                        ((BaseQuickAdapter)object).n(n9, object3);
                    }
                } else {
                    object = ((ShortTvPlayListFragment)object).p;
                    if (object != null) {
                        ((BaseQuickAdapter)object).p(object3);
                    }
                }
            }
        }
        return Unit.a;
    }

    private final com.transsion.shorttv._channel.ui.adapter.a E0() {
        Object object = new ArrayList();
        Object object2 = this.o;
        com.transsion.shorttv._channel.ui.adapter.a a9 = new com.transsion.shorttv._channel.ui.adapter.a((List)object, (xr.b)object2);
        object = a9.h0();
        boolean bl = true;
        ((f)object).z(bl);
        a9.h0().y(bl);
        object = a9.h0();
        object2 = new t(this);
        ((f)object).D((p6.f)object2);
        object = new u(this);
        a9.w1((p6.d)object);
        this.q = a9;
        return a9;
    }

    private static final void F0(ShortTvPlayListFragment shortTvPlayListFragment) {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            shortTvPlayListFragment.loadMore();
        } else {
            object = fs.b.a;
            int n8 = R$string.short_tv_no_network;
            ((b$a)object).d(n8);
            object = (b0)shortTvPlayListFragment.getMViewBinding();
            if (object != null && (object = ((b0)object).e) != null) {
                n n9 = new n(shortTvPlayListFragment);
                long l8 = 300L;
                ((View)object).postDelayed(n9, l8);
            }
        }
    }

    private static final void G0(ShortTvPlayListFragment object) {
        object = ((ShortTvPlayListFragment)object).q;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void H0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Object object3 = "view";
        Intrinsics.h(object2, (String)object3);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Staff;
        if (bl) {
            object2 = TheRouter.c("/movie/staff");
            object3 = object;
            object3 = (Staff)object;
            String string2 = ((Staff)object3).getStaffId();
            object2 = ((Navigator)object2).K("id", string2);
            string2 = "staff";
            object = (Serializable)object;
            object = ((Navigator)object2).J(string2, (Serializable)object);
            object2 = shortTvPlayListFragment.requireContext();
            int n9 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
            d d9 = shortTvPlayListFragment.B0();
            String string3 = ((Staff)object3).getStaffId();
            String string4 = ((Staff)object3).getOps();
            Integer n10 = n8;
            String string5 = shortTvPlayListFragment.k;
            String string6 = shortTvPlayListFragment.l;
            String string7 = shortTvPlayListFragment.j;
            String string8 = "playlist";
            d9.c(string8, string3, string4, n10, string5, string6, string7);
        }
    }

    private final e I0() {
        Object object = new ArrayList();
        Object object2 = this.o;
        e e9 = new e((List)object, (xr.b)object2);
        object = e9.h0();
        boolean bl = true;
        ((f)object).z(bl);
        e9.h0().y(bl);
        object = e9.h0();
        object2 = new w(this);
        ((f)object).D((p6.f)object2);
        object = new x(this);
        e9.w1((p6.d)object);
        int n8 = R$id.ll_download;
        object = new int[]{n8};
        e9.l((int[])object);
        object = new qr.m(this);
        e9.s1((p6.b)object);
        this.p = e9;
        return e9;
    }

    private static final void J0(ShortTvPlayListFragment shortTvPlayListFragment) {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            shortTvPlayListFragment.loadMore();
        } else {
            object = fs.b.a;
            int n8 = R$string.short_tv_no_network;
            ((b$a)object).d(n8);
            object = (b0)shortTvPlayListFragment.getMViewBinding();
            if (object != null && (object = ((b0)object).e) != null) {
                o o8 = new o(shortTvPlayListFragment);
                long l8 = 300L;
                ((View)object).postDelayed(o8, l8);
            }
        }
    }

    private static final void K0(ShortTvPlayListFragment object) {
        object = ((ShortTvPlayListFragment)object).p;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void L0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            boolean bl2;
            object = (Subject)object;
            b.c((Subject)object);
            object2 = shortTvPlayListFragment.B0();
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
            String string4 = shortTvPlayListFragment.k;
            String string5 = shortTvPlayListFragment.l;
            String string6 = shortTvPlayListFragment.j;
            String string7 = "playlist";
            ((d)object2).e(string7, string2, string3, n9, bl2, string4, string5, string6);
        }
    }

    private static final void M0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        ds.d d9 = ds.d.a;
        int n9 = view.getId();
        long l8 = 2000L;
        int n10 = d9.a(n9, l8);
        if (n10 != 0) {
            return;
        }
        n10 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof Subject;
        object = n10 != 0 ? (Subject)object : null;
        int n11 = view.getId();
        if (n11 == (n10 = R$id.ll_download)) {
            shortTvPlayListFragment.A0((Subject)object, n8);
        }
    }

    private static final void N0(ShortTvPlayListFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final void O0(ShortTvPlayListFragment shortTvPlayListFragment, b0 object, AppBarLayout view, int n8) {
        Object object2 = shortTvPlayListFragment.getContext();
        if (object2 == null) {
            return;
        }
        n8 = Math.abs(n8);
        int n9 = ((AppBarLayout)view).getTotalScrollRange();
        object2 = "tvTitleExpand";
        String string2 = "tvTitle";
        if (n8 >= n9) {
            view = ((b0)object).f;
            Object object3 = shortTvPlayListFragment.requireContext();
            int n10 = R$color.short_tv_bg;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            view.setBackgroundColor(n8);
            view = ((b0)object).c;
            object3 = shortTvPlayListFragment.requireContext();
            n10 = R$color.short_tv_white;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            object3 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object3);
            view = ((b0)object).g;
            Intrinsics.g(view, string2);
            yr.b.e(view);
            object = ((b0)object).h;
            Intrinsics.g(object, (String)object2);
            yr.b.b((View)object);
            boolean bl = true;
            shortTvPlayListFragment.z0(bl);
        } else {
            view = ((b0)object).f;
            Object object4 = shortTvPlayListFragment.requireContext();
            int n11 = R$color.short_tv_transparent;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            view.setBackgroundColor(n8);
            view = ((b0)object).c;
            object4 = shortTvPlayListFragment.requireContext();
            n11 = R$color.short_tv_white;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            object4 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object4);
            view = ((b0)object).g;
            Intrinsics.g(view, string2);
            yr.b.b(view);
            object = ((b0)object).h;
            Intrinsics.g(object, (String)object2);
            yr.b.e((View)object);
            boolean bl = false;
            object = null;
            shortTvPlayListFragment.z0(false);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit P0(ShortTvPlayListFragment object, ShortTvPlayListResp object2) {
        ((PageStatusFragment)object).showContentView();
        super.U0((ShortTvPlayListResp)object2);
        boolean n8 = super.Q0();
        int n9 = 4;
        int n10 = 1;
        if (n8) {
            int n11;
            Object object3 = ((ShortTvPlayListFragment)object).q;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n11 = ((f)object3).r()) == n10 && (object3 = ((ShortTvPlayListFragment)object).q) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).s();
            }
            if (object2 != null) {
                Object object4;
                void var2_6;
                object3 = ((ShortTvPlayListResp)object2).getStaffs();
                if (object3 != null) {
                    int n12 = object3.size();
                } else {
                    boolean bl = false;
                    object3 = null;
                }
                if (var2_6 < n9 && (object4 = ((ShortTvPlayListFragment)object).q) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    f.u((f)object4, false, n10, null);
                }
                if ((object4 = ((ShortTvPlayListFragment)object).q) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (n9 = object4.size()) == 0 && var2_6 == false) {
                    PageStatusFragment.c0((PageStatusFragment)object, false, n10, null);
                } else {
                    super.V0((ShortTvPlayListResp)object2);
                }
                object = ((PageStatusFragment)object).getLogViewConfig();
                if (object != null) {
                    ((hj.b)object).k(n10 != 0);
                }
            } else {
                int n13;
                object2 = ((ShortTvPlayListFragment)object).q;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n13 = object2.size()) == 0) {
                    PageStatusFragment.c0((PageStatusFragment)object, false, n10, null);
                }
            }
        } else {
            int n14;
            Object object5 = ((ShortTvPlayListFragment)object).p;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null && (n14 = ((f)object5).r()) == n10 && (object5 = ((ShortTvPlayListFragment)object).p) != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                ((f)object5).s();
            }
            if (object2 != null) {
                Object object6;
                void var2_10;
                object5 = ((ShortTvPlayListResp)object2).getSubjects();
                if (object5 != null) {
                    int n15 = object5.size();
                } else {
                    boolean bl = false;
                    object5 = null;
                }
                if (var2_10 < n9 && (object6 = ((ShortTvPlayListFragment)object).p) != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                    f.u((f)object6, false, n10, null);
                }
                if ((object6 = ((ShortTvPlayListFragment)object).p) != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null && (n9 = object6.size()) == 0 && var2_10 == false) {
                    PageStatusFragment.c0((PageStatusFragment)object, false, n10, null);
                } else {
                    super.V0((ShortTvPlayListResp)object2);
                }
                object = ((PageStatusFragment)object).getLogViewConfig();
                if (object != null) {
                    ((hj.b)object).k(n10 != 0);
                }
            } else {
                int n16;
                object2 = ((ShortTvPlayListFragment)object).p;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n16 = object2.size()) == 0) {
                    PageStatusFragment.c0((PageStatusFragment)object, false, n10, null);
                }
            }
        }
        return Unit.a;
    }

    private final boolean Q0() {
        String string2 = this.k;
        String string3 = ShortTvPlayListType.CAST.getValue();
        return Intrinsics.c(string2, string3);
    }

    private static final d R0() {
        d d9 = new d();
        return d9;
    }

    private final void S0() {
        q q8 = new q(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, q8);
    }

    private static final Unit T0(ShortTvPlayListFragment object, AddToDownloadEvent addToDownloadEvent) {
        block15: {
            int n8;
            Iterator iterator;
            block14: {
                Intrinsics.h(addToDownloadEvent, "value");
                iterator = ((ShortTvPlayListFragment)object).p;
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
            object = ((ShortTvPlayListFragment)object).p;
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

    private final void U0(ShortTvPlayListResp iterator) {
        int n8;
        int n9;
        String string2 = iterator != null ? ((ShortTvPlayListResp)((Object)iterator)).getOps() : null;
        Object object = string2 != null && (n9 = string2.length()) != 0 ? new JSONObject(string2) : new JSONObject();
        Object object2 = this.l;
        ((JSONObject)object).put("rec_type", object2);
        object2 = this.j;
        ((JSONObject)object).put("label", object2);
        string2 = ((JSONObject)object).toString();
        if (iterator != null && (object = ((ShortTvPlayListResp)((Object)iterator)).getStaffs()) != null) {
            object = ((Iterable)object).iterator();
            while ((n8 = object.hasNext()) != 0) {
                int n10;
                object2 = (Staff)object.next();
                String string3 = ((Staff)object2).getOps();
                if (string3 != null && (n10 = string3.length()) != 0) continue;
                ((Staff)object2).setOps(string2);
            }
        }
        if (iterator != null && (iterator = ((ShortTvPlayListResp)((Object)iterator)).getSubjects()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = (Subject)iterator.next();
                object2 = ((Subject)object).getOps();
                if (object2 != null && (n8 = object2.length()) != 0) continue;
                ((Subject)object).setOps(string2);
            }
        }
    }

    private final void V0(ShortTvPlayListResp object) {
        Object object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        object2 = (b0)this.getMViewBinding();
        if (object2 != null) {
            String string2;
            int n8;
            Object object3 = ((ShortTvPlayListResp)object).getTitle();
            if (object3 != null && (n8 = object3.length()) > 0) {
                object3 = ((b0)object2).g;
                string2 = ((ShortTvPlayListResp)object).getTitle();
                ((TextView)object3).setText(string2);
                object3 = ((b0)object2).h;
                string2 = ((ShortTvPlayListResp)object).getTitle();
                ((TextView)object3).setText(string2);
            }
            n8 = this.Q0() ? 1 : 0;
            string2 = "ivCover";
            String string3 = "requireContext(...)";
            Object object4 = null;
            Object object5 = "";
            boolean bl = true;
            if (n8 != 0) {
                boolean bl2;
                if ((object = ((ShortTvPlayListResp)object).getStaffs()) != null && (object3 = this.q) != null) {
                    object = (Collection)object;
                    ((BaseQuickAdapter)object3).q((Collection)object);
                }
                if ((object = this.q) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = (object = (Collection)object).isEmpty() ^ bl) == bl) {
                    object = this.q;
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
                    object2 = ((b0)object2).d;
                    Intrinsics.g(object2, string2);
                    ((f$b)object).d((ImageView)object2);
                }
            } else {
                boolean bl3;
                object3 = ((ShortTvPlayListResp)object).getSubjects();
                if (object3 != null) {
                    boolean bl4;
                    object = ((ShortTvPlayListResp)object).getShowRank();
                    Object object6 = this.p;
                    if (object6 != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null && (bl4 = object6.isEmpty()) == bl && object != null && (object6 = this.p) != null) {
                        bl3 = (Boolean)object;
                        ((e)object6).T1(bl3);
                    }
                    if ((object = this.p) != null) {
                        object3 = (Collection)object3;
                        ((BaseQuickAdapter)object).q((Collection)object3);
                    }
                }
                if ((object = this.p) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl3 = (object = (Collection)object).isEmpty() ^ bl) == bl) {
                    object = this.p;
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
                    object2 = ((b0)object2).d;
                    Intrinsics.g(object2, string2);
                    ((f$b)object).d((ImageView)object2);
                }
            }
        }
    }

    public static /* synthetic */ void f0(ShortTvPlayListFragment shortTvPlayListFragment) {
        ShortTvPlayListFragment.F0(shortTvPlayListFragment);
    }

    public static /* synthetic */ void g0(ShortTvPlayListFragment shortTvPlayListFragment) {
        ShortTvPlayListFragment.K0(shortTvPlayListFragment);
    }

    public static /* synthetic */ Unit h0(ShortTvPlayListFragment shortTvPlayListFragment, AddToDownloadEvent addToDownloadEvent) {
        return ShortTvPlayListFragment.T0(shortTvPlayListFragment, addToDownloadEvent);
    }

    public static /* synthetic */ void i0(ShortTvPlayListFragment shortTvPlayListFragment) {
        ShortTvPlayListFragment.J0(shortTvPlayListFragment);
    }

    private final void initAd() {
        Object object;
        Object object2 = com.transsion.ad.strategy.d.a.a("");
        Object object3 = this.k;
        if (object3 != null) {
            object = "category";
            object2.put(object, object3);
        }
        object3 = new BiddingListManager();
        object = (b0)this.getMViewBinding();
        object = object != null ? ((b0)object).e : null;
        ((BiddingListManager)object3).F((RecyclerView)object);
        object = androidx.lifecycle.v.a(this);
        ((BiddingListManager)object3).A((n0)object);
        ((BiddingListManager)object3).G("PlayListScene");
        ((BiddingListManager)object3).B((Map)object2);
        object2 = new v(this);
        ((BiddingListManager)object3).z((Function2)object2);
        this.s = object3;
    }

    public static /* synthetic */ void j0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvPlayListFragment.H0(shortTvPlayListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void k0(ShortTvPlayListFragment shortTvPlayListFragment, b0 b02, AppBarLayout appBarLayout, int n8) {
        ShortTvPlayListFragment.O0(shortTvPlayListFragment, b02, appBarLayout, n8);
    }

    public static /* synthetic */ void l0(ShortTvPlayListFragment shortTvPlayListFragment, View view) {
        ShortTvPlayListFragment.N0(shortTvPlayListFragment, view);
    }

    private final void loadData() {
        String string2;
        String string3;
        String string4;
        Object object = this.i;
        if (object == null) {
            Intrinsics.z("viewModel");
            object = null;
        }
        ShortTvPlayListViewModel shortTvPlayListViewModel = object;
        object = this.j;
        Object object2 = "";
        if (object == null) {
            object = object2;
        }
        if ((string4 = this.k) == null) {
            string4 = object2;
        }
        if ((string3 = this.l) == null) {
            string3 = object2;
        }
        if ((string2 = this.m) == null) {
            string2 = object2;
        }
        int n8 = this.n;
        object2 = object;
        shortTvPlayListViewModel.f((String)object, string4, string3, string2, n8);
    }

    private final void loadMore() {
        this.loadData();
    }

    public static /* synthetic */ Unit m0(ShortTvPlayListFragment shortTvPlayListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return ShortTvPlayListFragment.D0(shortTvPlayListFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void n0(ShortTvPlayListFragment shortTvPlayListFragment) {
        ShortTvPlayListFragment.G0(shortTvPlayListFragment);
    }

    public static /* synthetic */ d o0() {
        return ShortTvPlayListFragment.R0();
    }

    public static /* synthetic */ void p0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvPlayListFragment.M0(shortTvPlayListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void q0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvPlayListFragment.L0(shortTvPlayListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit r0(ShortTvPlayListFragment shortTvPlayListFragment, ShortTvPlayListResp shortTvPlayListResp) {
        return ShortTvPlayListFragment.P0(shortTvPlayListFragment, shortTvPlayListResp);
    }

    private final void reload() {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.loadDefaultData();
        } else {
            this.showLoadingView();
            this.showNoNetworkViewDelayed();
        }
    }

    public static final /* synthetic */ com.transsion.shorttv._channel.ui.adapter.a s0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.q;
    }

    public static final /* synthetic */ String t0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.k;
    }

    public static final /* synthetic */ String u0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.j;
    }

    public static final /* synthetic */ d v0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.B0();
    }

    public static final /* synthetic */ String w0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.l;
    }

    public static final /* synthetic */ e x0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.p;
    }

    public static final /* synthetic */ boolean y0(ShortTvPlayListFragment shortTvPlayListFragment) {
        return shortTvPlayListFragment.Q0();
    }

    private final void z0(boolean bl) {
        FragmentActivity fragmentActivity;
        boolean bl2;
        boolean bl3 = this.isAdded();
        if (bl3 && (bl2 = (fragmentActivity = this.getActivity()) instanceof ShortTvPlayListActivity)) {
            fragmentActivity = (ShortTvPlayListActivity)fragmentActivity;
            ((ShortTvPlayListActivity)fragmentActivity).Z(bl);
        }
    }

    public b0 C0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = b0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.S0();
    }

    public void initViewData() {
        Object object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).f) != null) {
            b.a((View)object);
        }
        this.pageStateFitStatusBar();
        this.initAd();
        object = (b0)this.getMViewBinding();
        if (object != null) {
            object = (b0)this.getMViewBinding();
            if (object != null && (object = ((b0)object).f) != null) {
                b.a((View)object);
            }
            this.pageStateFitStatusBar();
            this.initAd();
            object = (b0)this.getMViewBinding();
            if (object != null) {
                View view = ((b0)object).c;
                Object object2 = new r(this);
                view.setOnClickListener((View.OnClickListener)object2);
                view = ((b0)object).e;
                Context context = view.getContext();
                object2 = new LinearLayoutManager(context);
                ((RecyclerView)view).setLayoutManager((RecyclerView$m)object2);
                ShortTvPlayListFragment$b shortTvPlayListFragment$b = new ShortTvPlayListFragment$b(this);
                int n8 = 4;
                float f9 = 0.6f;
                object2 = new xr.b(f9, shortTvPlayListFragment$b, false, n8, null);
                int n9 = 2;
                ((xr.b)object2).l(n9);
                ((RecyclerView)view).addOnScrollListener((RecyclerView$r)object2);
                this.o = object2;
                boolean bl = this.Q0();
                object2 = bl ? this.E0() : this.I0();
                ((RecyclerView)view).setAdapter((RecyclerView$Adapter)object2);
                view = ((b0)object).b;
                object2 = new s(this, (b0)object);
                ((AppBarLayout)view).addOnOffsetChangedListener((AppBarLayout$g)object2);
            }
        }
    }

    public void initViewModel() {
        Object object = new v0(this);
        this.i = object = (ShortTvPlayListViewModel)((v0)object).a(ShortTvPlayListViewModel.class);
        Object object2 = null;
        Object object3 = "viewModel";
        if (object == null) {
            Intrinsics.z((String)object3);
            object = null;
        }
        int n8 = 1;
        ((ShortTvPlayListViewModel)object).i(n8);
        object = this.i;
        if (object == null) {
            Intrinsics.z((String)object3);
        } else {
            object2 = object;
        }
        object = ((ShortTvPlayListViewModel)object2).g();
        object2 = new l(this);
        object3 = new ShortTvPlayListFragment$c((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return true;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void loadDefaultData() {
        m m8 = nh.m.a;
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
        BiddingListManager biddingListManager = this.s;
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
            this.j = string2 = ((BaseBundle)object).getString(string4);
            this.k = string2 = ((BaseBundle)object).getString(string3);
            this.l = string2 = ((BaseBundle)object).getString("recType");
            this.m = string2 = ((BaseBundle)object).getString("topIds");
            string2 = "tab_id";
            this.n = n8 = ((BaseBundle)object).getInt(string2, 0);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            string2 = this.j;
            ((HashMap)object).put(string4, string2);
            string4 = this.k;
            ((HashMap)object).put(string3, string4);
            string3 = "rec_type";
            string4 = this.l;
            ((HashMap)object).put(string3, string4);
        }
    }

    public void retryLoadData() {
        int n8 = this.Q0();
        if (n8 != 0) {
            Object object = this.q;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
                this.reload();
            } else {
                LoadMoreStatus loadMoreStatus;
                LoadMoreStatus loadMoreStatus2;
                object = this.q;
                if (object != null && (loadMoreStatus2 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                    object = ((BaseQuickAdapter)object).h0();
                    ((f)object).w();
                }
            }
        } else {
            Object object = this.p;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
                this.reload();
            } else {
                LoadMoreStatus loadMoreStatus;
                LoadMoreStatus loadMoreStatus3;
                object = this.p;
                if (object != null && (loadMoreStatus3 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                    object = ((BaseQuickAdapter)object).h0();
                    ((f)object).w();
                }
            }
        }
    }
}

