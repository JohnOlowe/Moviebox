/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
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
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.ShortTvCategoryFragment$a;
import com.transsion.shorttv._channel.ShortTvCategoryFragment$b;
import com.transsion.shorttv._channel.a;
import com.transsion.shorttv._channel.a$a;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv._channel.ui.activity.ShortTvCategoryActivity;
import com.transsion.shorttv._channel.ui.adapter.b;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvCategoryViewModel;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.Subject;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f$a;
import ej.f$b;
import fs.b$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import mr.c;
import mr.d;
import mr.e;
import mr.g;
import mr.h;
import mr.i;
import mr.j;
import ms.v;
import nh.m;
import r6.f;

public final class ShortTvCategoryFragment
extends PageStatusFragment {
    public static final ShortTvCategoryFragment$a p;
    private ShortTvCategoryViewModel i;
    private b j;
    private String k;
    private String l;
    private xr.b m;
    private final Lazy n;
    private BiddingListManager o;

    static {
        ShortTvCategoryFragment$a shortTvCategoryFragment$a;
        p = shortTvCategoryFragment$a = new ShortTvCategoryFragment$a(null);
    }

    public ShortTvCategoryFragment() {
        Object object = new mr.a();
        this.n = object = LazyKt.b((Function0)object);
    }

    private static final void A0(ShortTvCategoryFragment shortTvCategoryFragment) {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            shortTvCategoryFragment.loadMore();
        } else {
            object = fs.b.a;
            int n8 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n8);
            object = (v)shortTvCategoryFragment.getMViewBinding();
            if (object != null && (object = ((v)object).e) != null) {
                h h9 = new h(shortTvCategoryFragment);
                long l8 = 300L;
                ((View)object).postDelayed(h9, l8);
            }
        }
    }

    private static final void B0(ShortTvCategoryFragment object) {
        object = ((ShortTvCategoryFragment)object).j;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void C0(BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof ShortTvCategoryItemBean;
        if (bl) {
            object = ((ShortTvCategoryItemBean)object).getSubject();
            tr.b.c((Subject)object);
        }
    }

    private static final void D0(ShortTvCategoryFragment shortTvCategoryFragment, BaseQuickAdapter object, View view, int n8) {
        int n9;
        String string2 = "adapter";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, "view");
        object = ds.d.a;
        int n10 = view.getId();
        long l8 = 2000L;
        boolean bl = ((ds.d)object).a(n10, l8);
        if (bl) {
            return;
        }
        object = shortTvCategoryFragment.j;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (ShortTvCategoryItemBean)CollectionsKt.l0((List)object, n8);
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (n9 = view.getId()) == (n10 = R$id.ll_download)) {
            shortTvCategoryFragment.v0((ShortTvCategoryItemBean)object, n8);
        }
    }

    private static final void E0(ShortTvCategoryFragment shortTvCategoryFragment, v object, AppBarLayout view, int n8) {
        Object object2 = shortTvCategoryFragment.getContext();
        if (object2 == null) {
            return;
        }
        n8 = Math.abs(n8);
        int n9 = ((AppBarLayout)view).getTotalScrollRange();
        object2 = "tvTitleExpand";
        String string2 = "tvTitle";
        if (n8 >= n9) {
            view = ((v)object).f;
            Object object3 = shortTvCategoryFragment.requireContext();
            int n10 = R$color.short_tv_bg;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            view.setBackgroundColor(n8);
            view = ((v)object).c;
            object3 = shortTvCategoryFragment.requireContext();
            n10 = R$color.short_tv_white;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            object3 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object3);
            view = ((v)object).g;
            Intrinsics.g(view, string2);
            yr.b.e(view);
            object = ((v)object).h;
            Intrinsics.g(object, (String)object2);
            yr.b.b((View)object);
            boolean bl = true;
            shortTvCategoryFragment.u0(bl);
        } else {
            view = ((v)object).f;
            Object object4 = shortTvCategoryFragment.requireContext();
            int n11 = R$color.short_tv_transparent;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            view.setBackgroundColor(n8);
            view = ((v)object).c;
            object4 = shortTvCategoryFragment.requireContext();
            n11 = R$color.short_tv_white;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            object4 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object4);
            view = ((v)object).g;
            Intrinsics.g(view, string2);
            yr.b.b(view);
            object = ((v)object).h;
            Intrinsics.g(object, (String)object2);
            yr.b.e((View)object);
            boolean bl = false;
            object = null;
            shortTvCategoryFragment.u0(false);
        }
    }

    private static final Unit F0(ShortTvCategoryFragment object, BaseDto object2) {
        boolean bl;
        int n8;
        Object object3;
        boolean bl2;
        String string2;
        Object object4 = lg.a.a;
        String string3 = null;
        if (object2 != null) {
            string2 = ((BaseDto)object2).getCode();
        } else {
            bl2 = false;
            string2 = null;
        }
        if (object2 != null && (object3 = (ShortTvCategoryBean)((BaseDto)object2).getData()) != null && (object3 = ((ShortTvCategoryBean)object3).getList()) != null) {
            n8 = object3.size();
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        Comparable<StringBuilder> comparable = new StringBuilder();
        String string4 = "return code=";
        comparable.append(string4);
        comparable.append(string2);
        comparable.append(" size=");
        comparable.append(object3);
        object3 = comparable.toString();
        int n9 = 4;
        string2 = "CategoryFragment";
        comparable = null;
        lg.a$a.f((lg.a$a)object4, string2, (String)object3, false, n9, null);
        if (object2 == null) {
            return Unit.a;
        }
        ((PageStatusFragment)object).showContentView();
        object4 = ((ShortTvCategoryFragment)object).j;
        bl2 = true;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (bl = ((f)object4).r()) == bl2 && (object4 = ((ShortTvCategoryFragment)object).j) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((f)object4).s();
        }
        object4 = ((BaseDto)object2).getCode();
        bl = Intrinsics.c(object4, "0");
        n8 = 0;
        object3 = null;
        if (bl) {
            object4 = (ShortTvCategoryBean)((BaseDto)object2).getData();
            if (object4 != null && (object4 = ((ShortTvCategoryBean)object4).getPager()) != null) {
                object4 = ((Pager)object4).getHasMore();
                comparable = Boolean.FALSE;
                bl = Intrinsics.c(object4, comparable);
            } else {
                bl = false;
                object4 = null;
            }
            if (bl && (object4 = ((ShortTvCategoryFragment)object).j) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                f.u((f)object4, false, bl2 ? 1 : 0, null);
            }
            object4 = (ShortTvCategoryBean)((BaseDto)object2).getData();
            ((ShortTvCategoryFragment)object).I0((ShortTvCategoryBean)object4);
            object4 = ((PageStatusFragment)object).getLogViewConfig();
            if (object4 != null) {
                ((hj.b)object4).k(bl2);
            }
            if ((object4 = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                if ((object2 = (ShortTvCategoryBean)((BaseDto)object2).getData()) != null) {
                    string3 = ((ShortTvCategoryBean)object2).getOps();
                }
                ((hj.b)object4).n(string3);
            }
        } else {
            boolean bl3;
            object2 = ((ShortTvCategoryFragment)object).j;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && !(bl3 = object2.size())) {
                bl3 = bl2;
            } else {
                bl3 = false;
                object2 = null;
            }
            if (bl3) {
                PageStatusFragment.c0((PageStatusFragment)object, false, bl2 ? 1 : 0, null);
            }
        }
        if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object4 = "category_type";
            object = ((ShortTvCategoryFragment)object).k;
            object2.put(object4, object);
        }
        return Unit.a;
    }

    private final void G0() {
        i i8 = new i(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, i8);
    }

    private static final Unit H0(ShortTvCategoryFragment object, AddToDownloadEvent object2) {
        block18: {
            int n8;
            block15: {
                Intrinsics.h(object2, "value");
                Iterator iterator = ((ShortTvCategoryFragment)object).j;
                n8 = -1;
                if (iterator == null) break block15;
                iterator = ((BaseQuickAdapter)((Object)iterator)).getData();
                if (iterator == null) break block15;
                iterator = iterator.iterator();
                int n9 = 0;
                while (true) {
                    Object object3;
                    boolean bl;
                    block17: {
                        block16: {
                            bl = iterator.hasNext();
                            if (!bl) break;
                            object3 = iterator.next();
                            object3 = (ShortTvCategoryItemBean)object3;
                            object3 = ((ShortTvCategoryItemBean)object3).getSubject();
                            if (object3 == null) break block16;
                            object3 = ((Subject)object3).getSubjectId();
                            break block17;
                        }
                        bl = false;
                        object3 = null;
                    }
                    String string2 = ((AddToDownloadEvent)object2).getSubjectId();
                    bl = Intrinsics.c(object3, string2);
                    if (bl) {
                        n8 = n9;
                        break;
                    }
                    ++n9;
                    continue;
                    break;
                }
            }
            if (n8 < 0) break block18;
            object = ((ShortTvCategoryFragment)object).j;
            if (object == null) break block18;
            try {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
            catch (Exception exception) {
                object = lg.a.a;
                object2 = " callback change data fail";
                int n10 = 2;
                lg.a$a.g((lg.a$a)object, (String)object2, false, n10, null);
            }
        }
        return Unit.a;
    }

    private final void I0(ShortTvCategoryBean object) {
        Object object2;
        if (object != null && (object2 = (v)this.getMViewBinding()) != null) {
            Object object3 = ((v)object2).g;
            Object object4 = ((ShortTvCategoryBean)object).getDesc();
            ((TextView)object3).setText((CharSequence)object4);
            object3 = ((v)object2).h;
            object4 = ((ShortTvCategoryBean)object).getDesc();
            ((TextView)object3).setText((CharSequence)object4);
            object = ((ShortTvCategoryBean)object).getList();
            if (object != null && (object3 = this.j) != null) {
                object = (Collection)object;
                ((BaseQuickAdapter)object3).q((Collection)object);
            }
            if ((object = this.j) != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                object = (Collection)object;
                boolean bl = object.isEmpty();
                boolean bl2 = true;
                if ((bl ^= bl2) == bl2) {
                    object = this.j;
                    if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                        bl2 = false;
                        object3 = null;
                        object = (ShortTvCategoryItemBean)object.get(0);
                    } else {
                        bl = false;
                        object = null;
                    }
                    object3 = ej.f.a;
                    object4 = this.requireContext();
                    Object object5 = "requireContext(...)";
                    Intrinsics.g(object4, (String)object5);
                    object3 = ((f$a)object3).m((Context)object4);
                    object4 = "";
                    if (object == null || (object5 = ((ShortTvCategoryItemBean)object).getSubject()) == null || (object5 = ((Subject)object5).getCover()) == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = object4;
                    }
                    object3 = ((f$b)object3).g((String)object5);
                    if (object != null && (object = ((ShortTvCategoryItemBean)object).getSubject()) != null && (object = ((Subject)object).getCover()) != null && (object = ((Cover)object).getThumbnail()) != null) {
                        object4 = object;
                    }
                    object = ((f$b)object3).l((String)object4);
                    object2 = ((v)object2).d;
                    object3 = "ivCover";
                    Intrinsics.g(object2, (String)object3);
                    ((f$b)object).d((ImageView)object2);
                }
            }
        }
    }

    public static /* synthetic */ void f0(ShortTvCategoryFragment shortTvCategoryFragment, View view) {
        ShortTvCategoryFragment.z0(shortTvCategoryFragment, view);
    }

    public static /* synthetic */ Unit g0(ShortTvCategoryFragment shortTvCategoryFragment, BaseDto baseDto) {
        return ShortTvCategoryFragment.F0(shortTvCategoryFragment, baseDto);
    }

    private final String getPageName() {
        return "category";
    }

    public static /* synthetic */ Unit h0(ShortTvCategoryFragment shortTvCategoryFragment, AddToDownloadEvent addToDownloadEvent) {
        return ShortTvCategoryFragment.H0(shortTvCategoryFragment, addToDownloadEvent);
    }

    public static /* synthetic */ void i0(ShortTvCategoryFragment shortTvCategoryFragment) {
        ShortTvCategoryFragment.B0(shortTvCategoryFragment);
    }

    private final void initAd() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = (v)this.getMViewBinding();
        object = object != null ? ((v)object).e : null;
        biddingListManager.F((RecyclerView)object);
        object = androidx.lifecycle.v.a(this);
        biddingListManager.A((n0)object);
        biddingListManager.G("PlayListScene");
        object = new j(this);
        biddingListManager.z((Function2)object);
        this.o = biddingListManager;
    }

    public static /* synthetic */ void j0(ShortTvCategoryFragment shortTvCategoryFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvCategoryFragment.D0(shortTvCategoryFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void k0(ShortTvCategoryFragment shortTvCategoryFragment) {
        ShortTvCategoryFragment.A0(shortTvCategoryFragment);
    }

    public static /* synthetic */ void l0(ShortTvCategoryFragment shortTvCategoryFragment, v v8, AppBarLayout appBarLayout, int n8) {
        ShortTvCategoryFragment.E0(shortTvCategoryFragment, v8, appBarLayout, n8);
    }

    private final void loadData() {
        String string2;
        ShortTvCategoryViewModel shortTvCategoryViewModel = this.i;
        if (shortTvCategoryViewModel == null) {
            Intrinsics.z("viewModel");
            shortTvCategoryViewModel = null;
        }
        if ((string2 = this.k) == null) {
            string2 = "Nollywood";
        }
        shortTvCategoryViewModel.i(string2);
    }

    private final void loadMore() {
        this.loadData();
    }

    public static /* synthetic */ tr.a m0() {
        return ShortTvCategoryFragment.t0();
    }

    public static /* synthetic */ Unit n0(ShortTvCategoryFragment shortTvCategoryFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return ShortTvCategoryFragment.y0(shortTvCategoryFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void o0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvCategoryFragment.C0(baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ tr.a p0(ShortTvCategoryFragment shortTvCategoryFragment) {
        return shortTvCategoryFragment.w0();
    }

    public static final /* synthetic */ String q0(ShortTvCategoryFragment shortTvCategoryFragment) {
        return shortTvCategoryFragment.k;
    }

    public static final /* synthetic */ b r0(ShortTvCategoryFragment shortTvCategoryFragment) {
        return shortTvCategoryFragment.j;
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

    public static final /* synthetic */ String s0(ShortTvCategoryFragment shortTvCategoryFragment) {
        return shortTvCategoryFragment.getPageName();
    }

    private static final tr.a t0() {
        tr.a a9 = new tr.a();
        return a9;
    }

    private final void u0(boolean bl) {
        FragmentActivity fragmentActivity;
        boolean bl2;
        boolean bl3 = this.isAdded();
        if (bl3 && (bl2 = (fragmentActivity = this.getActivity()) instanceof ShortTvCategoryActivity)) {
            fragmentActivity = (ShortTvCategoryActivity)fragmentActivity;
            ((ShortTvCategoryActivity)fragmentActivity).Z(bl);
        }
    }

    private final void v0(ShortTvCategoryItemBean shortTvCategoryItemBean, int n8) {
        ShortTvCategoryFragment shortTvCategoryFragment = this;
        Object object = this.getContext();
        if (object != null) {
            Subject subject = shortTvCategoryItemBean.getSubject();
            Object object2 = ns.a.a;
            Context context = object;
            context = (FragmentActivity)object;
            object = this.k;
            String string2 = a.a(subject, (String)object);
            Boolean bl = Boolean.TRUE;
            int n9 = 64;
            String string3 = "playlist";
            String string4 = "download_subject";
            boolean bl2 = true;
            ns.a.b((ns.a)object2, (FragmentActivity)context, string3, string2, string4, bl2, subject, null, bl, n9, null);
            tr.a a9 = this.w0();
            boolean bl3 = false;
            object = null;
            Object object3 = subject != null ? (object2 = subject.getSubjectId()) : null;
            if (subject != null) {
                object = subject.getOps();
            }
            Object object4 = object;
            Integer n10 = n8;
            String string5 = shortTvCategoryItemBean.getItemType();
            if (subject != null && (object = subject.getHasResource()) != null) {
                bl3 = (Boolean)object;
            } else {
                bl3 = false;
                object = null;
            }
            object = shortTvCategoryFragment.k;
            String string6 = "playlist";
            String string7 = "download_subject";
            a9.b(string6, string7, (String)object3, (String)object4, n10, string5, bl3, (String)object);
        }
    }

    private final tr.a w0() {
        return (tr.a)this.n.getValue();
    }

    private static final Unit y0(ShortTvCategoryFragment shortTvCategoryFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = shortTvCategoryFragment;
        int n9 = n8;
        Object object2 = biddingNativeManager;
        Object object3 = "current";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            int n10;
            Subject subject;
            Object object4 = subject;
            int n11 = -1 >>> 2;
            long l8 = 0L;
            long l9 = 0L;
            int n12 = -1;
            subject = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, false, null, null, 0, 0, null, 0, null, 0, null, n12, n11, null);
            int n13 = 3;
            object4 = object3;
            object3 = new ShortTvCategoryItemBean(null, null, subject, n13, null);
            object4 = ((ShortTvCategoryItemBean)object3).getSubject();
            if (object4 != null) {
                ((Subject)object4).setNonAdDelegate(biddingNativeManager);
            }
            if ((object2 = ((ShortTvCategoryFragment)object).j) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n9 < n10) {
                object = ((ShortTvCategoryFragment)object).j;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            } else {
                object = ((ShortTvCategoryFragment)object).j;
                if (object != null) {
                    ((BaseQuickAdapter)object).p(object3);
                }
            }
        }
        return Unit.a;
    }

    private static final void z0(ShortTvCategoryFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object = (v)this.getMViewBinding();
        if (object != null && (object = ((v)object).f) != null) {
            tr.b.a((View)object);
        }
        this.pageStateFitStatusBar();
    }

    public void initViewData(View object, Bundle object2) {
        int n8;
        Object object3;
        Intrinsics.h(object, "view");
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            object3 = "category_type";
            object = ((BaseBundle)object).getString((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        this.k = object;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString("showType");
        }
        this.l = object2;
        object = new ArrayList();
        object2 = (v)this.getMViewBinding();
        if (object2 != null) {
            object3 = ((v)object2).c;
            Object object4 = new c(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((v)object2).e;
            Object object5 = ((View)object3).getContext();
            object4 = new LinearLayoutManager((Context)object5);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object4);
            ShortTvCategoryFragment$b shortTvCategoryFragment$b = new ShortTvCategoryFragment$b(this);
            int n9 = 4;
            float f9 = 0.6f;
            Object object6 = object4;
            object4 = new xr.b(f9, shortTvCategoryFragment$b, false, n9, null);
            ((xr.b)object4).l(2);
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object4);
            this.m = object4;
            object5 = this.getPageName();
            object6 = this.m;
            String string2 = this.l;
            object4 = new b((List)object, (String)object5, (xr.b)object6, string2);
            object = ((BaseQuickAdapter)object4).h0();
            boolean bl = true;
            ((f)object).z(bl);
            ((BaseQuickAdapter)object4).h0().y(bl);
            object = ((BaseQuickAdapter)object4).h0();
            object5 = new d(this);
            ((f)object).D((p6.f)object5);
            object = new e();
            ((BaseQuickAdapter)object4).w1((p6.d)object);
            n8 = R$id.ll_download;
            object = new int[]{n8};
            ((BaseQuickAdapter)object4).l((int[])object);
            object = new mr.f(this);
            ((BaseQuickAdapter)object4).s1((p6.b)object);
            this.j = object4;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object4);
            object = ((v)object2).b;
            object3 = new g(this, (v)object2);
            ((AppBarLayout)object).addOnOffsetChangedListener((AppBarLayout$g)object3);
        }
        this.initAd();
    }

    public void initViewModel() {
        Object object = new v0(this);
        Object object2 = ShortTvCategoryViewModel.class;
        this.i = object = (ShortTvCategoryViewModel)((v0)object).a((Class)object2);
        if (object == null) {
            Intrinsics.z("viewModel");
            object = null;
        }
        object = ((ShortTvCategoryViewModel)object).j();
        object2 = new mr.b(this);
        a$a a$a = new a$a((Function1)object2);
        ((LiveData)object).j(this, a$a);
        this.G0();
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
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.o;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onDestroyView() {
        ShortTvCategoryViewModel shortTvCategoryViewModel = this.i;
        String string2 = "viewModel";
        if (shortTvCategoryViewModel == null) {
            Intrinsics.z(string2);
            shortTvCategoryViewModel = null;
        }
        int n8 = 1;
        shortTvCategoryViewModel.o(n8);
        shortTvCategoryViewModel = this.i;
        if (shortTvCategoryViewModel == null) {
            Intrinsics.z(string2);
            shortTvCategoryViewModel = null;
        }
        shortTvCategoryViewModel.j().q(null);
        super.onDestroyView();
    }

    public void onPause() {
        super.onPause();
        xr.b b9 = this.m;
        if (b9 != null) {
            b9.e();
        }
    }

    public void retryLoadData() {
        int n8;
        Object object = this.j;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.reload();
        } else {
            LoadMoreStatus loadMoreStatus;
            LoadMoreStatus loadMoreStatus2;
            object = this.j;
            if (object != null && (loadMoreStatus2 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                object = ((BaseQuickAdapter)object).h0();
                ((f)object).w();
            }
        }
    }

    public v x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = v.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

