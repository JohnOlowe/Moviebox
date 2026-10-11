/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.fragment;

import ak.k;
import ak.t;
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
import androidx.lifecycle.v;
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
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$id;
import com.transsion.home.bean.CategoryBean;
import com.transsion.home.category.CategoryActivity;
import com.transsion.home.category.fragment.CategoryFragment$a;
import com.transsion.home.category.fragment.CategoryFragment$b;
import com.transsion.home.category.fragment.a;
import com.transsion.home.category.fragment.a$a;
import com.transsion.home.viewmodel.CategoryViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f$a;
import ej.f$b;
import fl.e;
import fl.g;
import fl.h;
import fl.i;
import fl.j;
import gl.l;
import hl.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jg.c;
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
import nh.m;
import p6.d;
import r6.f;
import uh.b$a;

public final class CategoryFragment
extends PageStatusFragment {
    public static final CategoryFragment$a h;
    public static final int i;
    private CategoryViewModel a;
    private com.transsion.home.category.adapter.e b;
    private String c;
    private String d;
    private b e;
    private final Lazy f;
    private BiddingListManager g;

    static {
        CategoryFragment$a categoryFragment$a;
        h = categoryFragment$a = new CategoryFragment$a(null);
        i = 8;
    }

    public CategoryFragment() {
        Object object = new g();
        this.f = object = LazyKt.b((Function0)object);
    }

    private final rl.b A0() {
        return (rl.b)this.f.getValue();
    }

    private final void C0(Subject object) {
        if (object == null) {
            return;
        }
        Object object2 = TheRouter.c("/playvideo/detail");
        String string2 = ((Subject)object).getSubjectId();
        object2 = ((Navigator)object2).K("id", string2);
        int n8 = ((Subject)object).getSeason();
        object2 = ((Navigator)object2).F("season", n8);
        String string3 = this.c;
        object = com.transsion.home.category.fragment.a.a((Subject)object, string3);
        object = ((Navigator)object2).K("ops", (String)object);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void D0(CategoryItemBean categoryItemBean, int n8) {
        String string2;
        String string3;
        Object object;
        Object object2;
        String string4;
        String string5;
        Object object3;
        int n9;
        CategoryFragment categoryFragment = this;
        Object object4 = categoryItemBean.getSubject();
        boolean bl = false;
        int n10 = 1;
        String string6 = null;
        if (object4 != null && (n9 = ((Subject)object4).isShortTV()) == n10) {
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            object4 = this.getContext();
            Intrinsics.f(object4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            object3 = object4;
            object3 = (FragmentActivity)object4;
            string5 = this.getPageName();
            object4 = categoryItemBean.getSubject();
            String string7 = this.c;
            string4 = com.transsion.home.category.fragment.a.a((Subject)object4, string7);
            Subject subject = categoryItemBean.getSubject();
            int n11 = 384;
            object2 = "";
            object = "download_subject";
            string3 = null;
            string2 = null;
            DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object3, string5, (String)object2, string4, (String)object, false, subject, null, null, n11, null);
        } else {
            object4 = categoryItemBean.getSubject();
            if (object4 != null && (n9 = ((Subject)object4).isJumpBrowser()) == n10) {
                object4 = categoryItemBean.getSubject();
                if (object4 != null && (object4 = ((Subject)object4).getPlayUrl()) != null && (object4 = ((PlayUrl)object4).getPlayUrl()) != null) {
                    k.i((String)object4);
                }
            } else {
                object4 = categoryItemBean.getSubject();
                if (object4 != null && (n9 = ((Subject)object4).isJumpWebview()) == n10) {
                    object4 = categoryItemBean.getSubject();
                    if (object4 != null && (object4 = ((Subject)object4).getPlayUrl()) != null && (object4 = ((PlayUrl)object4).getPlayUrl()) != null) {
                        k.h((String)object4, null, n10, null);
                    }
                } else {
                    object4 = TheRouter.c("/movie/detail");
                    Object object5 = categoryItemBean.getSubject();
                    if (object5 != null && (object5 = ((Subject)object5).getSubjectType()) != null) {
                        n10 = (Integer)object5;
                    } else {
                        object5 = SubjectType.MOVIE;
                        n10 = ((SubjectType)((Object)object5)).getValue();
                    }
                    String string8 = "subject_type";
                    object4 = ((Navigator)object4).F(string8, n10);
                    object5 = categoryItemBean.getSubject();
                    if (object5 != null) {
                        object5 = ((Subject)object5).getSubjectId();
                    } else {
                        n10 = 0;
                        object5 = null;
                    }
                    string8 = "id";
                    object4 = ((Navigator)object4).K(string8, (String)object5);
                    object5 = categoryItemBean.getSubject();
                    if (object5 != null) {
                        n10 = ((Subject)object5).getSeason();
                    } else {
                        n10 = 0;
                        object5 = null;
                    }
                    object4 = ((Navigator)object4).F("season", n10);
                    object5 = categoryItemBean.getSubject();
                    string8 = categoryFragment.c;
                    object5 = com.transsion.home.category.fragment.a.a((Subject)object5, string8);
                    string8 = "ops";
                    object4 = ((Navigator)object4).K(string8, (String)object5);
                    object5 = this.getContext();
                    int n12 = 2;
                    Navigator.x((Navigator)object4, (Context)object5, null, n12, null);
                }
            }
        }
        object3 = this.A0();
        string5 = this.getPageName();
        object4 = categoryItemBean.getSubject();
        object2 = object4 != null ? (object4 = ((Subject)object4).getSubjectId()) : null;
        object4 = categoryItemBean.getSubject();
        if (object4 != null) {
            string6 = ((Subject)object4).getOps();
        }
        string4 = string6;
        object = n8;
        string3 = categoryItemBean.getItemType();
        object4 = categoryItemBean.getSubject();
        if (object4 != null && (object4 = ((Subject)object4).getHasResource()) != null) {
            bl = (Boolean)object4;
        }
        string2 = categoryFragment.c;
        ((rl.b)object3).b(string5, (String)object2, string4, (Integer)object, string3, bl, string2);
    }

    private static final Unit E0(CategoryFragment categoryFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = categoryFragment;
        int n9 = n8;
        Object object2 = biddingNativeManager;
        Object object3 = "current";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            int n10;
            Subject subject;
            Object object4 = subject;
            int n11 = -1 >>> 5;
            long l8 = 0L;
            long l9 = 0L;
            int n12 = -1;
            subject = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n12, n11, null);
            int n13 = 3;
            object4 = object3;
            object3 = new CategoryItemBean(null, null, subject, n13, null);
            object4 = ((CategoryItemBean)object3).getSubject();
            if (object4 != null) {
                ((Subject)object4).setNonAdDelegate(biddingNativeManager);
            }
            if ((object2 = ((CategoryFragment)object).b) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n9 < n10) {
                object = ((CategoryFragment)object).b;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            } else {
                object = ((CategoryFragment)object).b;
                if (object != null) {
                    ((BaseQuickAdapter)object).p(object3);
                }
            }
        }
        return Unit.a;
    }

    private static final void F0(CategoryFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final void G0(CategoryFragment categoryFragment) {
        Object object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            categoryFragment.loadMore();
        } else {
            object = uh.b.a;
            int n8 = R$string.no_network_toast;
            ((b$a)object).d(n8);
            object = (l)categoryFragment.getMViewBinding();
            if (object != null && (object = ((l)object).e) != null) {
                i i8 = new i(categoryFragment);
                long l8 = 300L;
                ((View)object).postDelayed(i8, l8);
            }
        }
    }

    private static final void H0(CategoryFragment object) {
        object = ((CategoryFragment)object).b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void I0(CategoryFragment categoryFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof CategoryItemBean;
        if (bl) {
            object = (CategoryItemBean)object;
            categoryFragment.D0((CategoryItemBean)object, n8);
        }
    }

    private static final void J0(CategoryFragment categoryFragment, BaseQuickAdapter object, View view, int n8) {
        int n9;
        String string2 = "adapter";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, "view");
        object = com.transsion.baseui.util.c.a;
        int n10 = view.getId();
        long l8 = 2000L;
        boolean bl = ((com.transsion.baseui.util.c)object).a(n10, l8);
        if (bl) {
            return;
        }
        object = categoryFragment.b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (CategoryItemBean)CollectionsKt.l0((List)object, n8);
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (n9 = view.getId()) == (n10 = R$id.ll_download)) {
            categoryFragment.z0((CategoryItemBean)object, n8);
        }
    }

    private static final void K0(CategoryFragment categoryFragment, l object, AppBarLayout view, int n8) {
        Object object2 = categoryFragment.getContext();
        if (object2 == null) {
            return;
        }
        n8 = Math.abs(n8);
        int n9 = ((AppBarLayout)view).getTotalScrollRange();
        object2 = "tvTitleExpand";
        String string2 = "tvTitle";
        if (n8 >= n9) {
            view = ((l)object).f;
            Object object3 = categoryFragment.requireContext();
            int n10 = R$color.bg_01;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            view.setBackgroundColor(n8);
            view = ((l)object).c;
            object3 = categoryFragment.requireContext();
            n10 = R$color.btn_back;
            n8 = androidx.core.content.b.getColor((Context)object3, n10);
            object3 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object3);
            view = ((l)object).g;
            Intrinsics.g(view, string2);
            jg.c.k(view);
            object = ((l)object).h;
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
            boolean bl = true;
            categoryFragment.y0(bl);
        } else {
            view = ((l)object).f;
            Object object4 = categoryFragment.requireContext();
            int n11 = R$color.transparent;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            view.setBackgroundColor(n8);
            view = ((l)object).c;
            object4 = categoryFragment.requireContext();
            n11 = R$color.common_white;
            n8 = androidx.core.content.b.getColor((Context)object4, n11);
            object4 = ColorStateList.valueOf(n8);
            ((ImageView)view).setImageTintList((ColorStateList)object4);
            view = ((l)object).g;
            Intrinsics.g(view, string2);
            jg.c.g(view);
            object = ((l)object).h;
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
            boolean bl = false;
            object = null;
            categoryFragment.y0(false);
        }
    }

    private static final Unit L0(CategoryFragment object, BaseDto object2) {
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
        if (object2 != null && (object3 = (CategoryBean)((BaseDto)object2).getData()) != null && (object3 = ((CategoryBean)object3).getList()) != null) {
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
        object4 = ((CategoryFragment)object).b;
        bl2 = true;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (bl = ((f)object4).r()) == bl2 && (object4 = ((CategoryFragment)object).b) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((f)object4).s();
        }
        object4 = ((BaseDto)object2).getCode();
        bl = Intrinsics.c(object4, "0");
        n8 = 0;
        object3 = null;
        if (bl) {
            object4 = (CategoryBean)((BaseDto)object2).getData();
            if (object4 != null && (object4 = ((CategoryBean)object4).getPager()) != null) {
                object4 = ((Pager)object4).getHasMore();
                comparable = Boolean.FALSE;
                bl = Intrinsics.c(object4, comparable);
            } else {
                bl = false;
                object4 = null;
            }
            if (bl && (object4 = ((CategoryFragment)object).b) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                r6.f.u((f)object4, false, bl2 ? 1 : 0, null);
            }
            object4 = (CategoryBean)((BaseDto)object2).getData();
            ((CategoryFragment)object).O0((CategoryBean)object4);
            object4 = ((PageStatusFragment)object).getLogViewConfig();
            if (object4 != null) {
                ((hj.b)object4).k(bl2);
            }
            if ((object4 = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                if ((object2 = (CategoryBean)((BaseDto)object2).getData()) != null) {
                    string3 = ((CategoryBean)object2).getOps();
                }
                ((hj.b)object4).n(string3);
            }
        } else {
            boolean bl3;
            object2 = ((CategoryFragment)object).b;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && !(bl3 = object2.size())) {
                bl3 = bl2;
            } else {
                bl3 = false;
                object2 = null;
            }
            if (bl3) {
                PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, bl2 ? 1 : 0, null);
            }
        }
        if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object4 = "category_type";
            object = ((CategoryFragment)object).c;
            object2.put(object4, object);
        }
        return Unit.a;
    }

    private final void M0() {
        h h9 = new h(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, h9);
    }

    private static final Unit N0(CategoryFragment object, AddToDownloadEvent object2) {
        block18: {
            int n8;
            block15: {
                Intrinsics.h(object2, "value");
                Iterator iterator = ((CategoryFragment)object).b;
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
                            object3 = (CategoryItemBean)object3;
                            object3 = ((CategoryItemBean)object3).getSubject();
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
            object = ((CategoryFragment)object).b;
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

    private final void O0(CategoryBean object) {
        Object object2;
        if (object != null && (object2 = (l)this.getMViewBinding()) != null) {
            Object object3 = ((l)object2).g;
            Object object4 = ((CategoryBean)object).getDesc();
            ((TextView)object3).setText((CharSequence)object4);
            object3 = ((l)object2).h;
            object4 = ((CategoryBean)object).getDesc();
            ((TextView)object3).setText((CharSequence)object4);
            object = ((CategoryBean)object).getList();
            if (object != null && (object3 = this.b) != null) {
                object = (Collection)object;
                ((BaseQuickAdapter)object3).q((Collection)object);
            }
            if ((object = this.b) != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                object = (Collection)object;
                boolean bl = object.isEmpty();
                boolean bl2 = true;
                if ((bl ^= bl2) == bl2) {
                    object = this.b;
                    if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                        bl2 = false;
                        object3 = null;
                        object = (CategoryItemBean)object.get(0);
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
                    if (object == null || (object5 = ((CategoryItemBean)object).getSubject()) == null || (object5 = ((Subject)object5).getCover()) == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = object4;
                    }
                    object3 = ((f$b)object3).g((String)object5);
                    if (object != null && (object = ((CategoryItemBean)object).getSubject()) != null && (object = ((Subject)object).getCover()) != null && (object = ((Cover)object).getThumbnail()) != null) {
                        object4 = object;
                    }
                    object = ((f$b)object3).l((String)object4);
                    object2 = ((l)object2).d;
                    object3 = "ivCover";
                    Intrinsics.g(object2, (String)object3);
                    ((f$b)object).d((ImageView)object2);
                }
            }
        }
    }

    private final String getPageName() {
        return "category";
    }

    private final void initAd() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = (l)this.getMViewBinding();
        object = object != null ? ((l)object).e : null;
        biddingListManager.F((RecyclerView)object);
        object = v.a(this);
        biddingListManager.A((n0)object);
        biddingListManager.G("PlayListScene");
        object = new j(this);
        biddingListManager.z((Function2)object);
        this.g = biddingListManager;
    }

    public static /* synthetic */ void j0(CategoryFragment categoryFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        CategoryFragment.J0(categoryFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ rl.b k0() {
        return CategoryFragment.x0();
    }

    public static /* synthetic */ void l0(CategoryFragment categoryFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        CategoryFragment.I0(categoryFragment, baseQuickAdapter, view, n8);
    }

    private final void loadData() {
        String string2;
        CategoryViewModel categoryViewModel = this.a;
        if (categoryViewModel == null) {
            Intrinsics.z("viewModel");
            categoryViewModel = null;
        }
        if ((string2 = this.c) == null) {
            string2 = "Nollywood";
        }
        categoryViewModel.i(string2);
    }

    private final void loadMore() {
        this.loadData();
    }

    public static /* synthetic */ void m0(CategoryFragment categoryFragment) {
        CategoryFragment.H0(categoryFragment);
    }

    public static /* synthetic */ void n0(CategoryFragment categoryFragment) {
        CategoryFragment.G0(categoryFragment);
    }

    public static /* synthetic */ Unit o0(CategoryFragment categoryFragment, BaseDto baseDto) {
        return CategoryFragment.L0(categoryFragment, baseDto);
    }

    public static /* synthetic */ void p0(CategoryFragment categoryFragment, View view) {
        CategoryFragment.F0(categoryFragment, view);
    }

    public static /* synthetic */ Unit q0(CategoryFragment categoryFragment, AddToDownloadEvent addToDownloadEvent) {
        return CategoryFragment.N0(categoryFragment, addToDownloadEvent);
    }

    public static /* synthetic */ Unit r0(CategoryFragment categoryFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return CategoryFragment.E0(categoryFragment, n8, biddingNativeManager);
    }

    private final void reload() {
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            this.loadDefaultData();
        } else {
            this.showLoadingView();
            this.showNoNetworkViewDelayed();
        }
    }

    public static /* synthetic */ void s0(CategoryFragment categoryFragment, l l8, AppBarLayout appBarLayout, int n8) {
        CategoryFragment.K0(categoryFragment, l8, appBarLayout, n8);
    }

    public static final /* synthetic */ rl.b t0(CategoryFragment categoryFragment) {
        return categoryFragment.A0();
    }

    public static final /* synthetic */ String u0(CategoryFragment categoryFragment) {
        return categoryFragment.c;
    }

    public static final /* synthetic */ com.transsion.home.category.adapter.e v0(CategoryFragment categoryFragment) {
        return categoryFragment.b;
    }

    public static final /* synthetic */ String w0(CategoryFragment categoryFragment) {
        return categoryFragment.getPageName();
    }

    private static final rl.b x0() {
        rl.b b9 = new rl.b();
        return b9;
    }

    private final void y0(boolean bl) {
        FragmentActivity fragmentActivity;
        boolean bl2;
        boolean bl3 = this.isAdded();
        if (bl3 && (bl2 = (fragmentActivity = this.getActivity()) instanceof CategoryActivity)) {
            fragmentActivity = (CategoryActivity)fragmentActivity;
            ((CategoryActivity)fragmentActivity).e0(bl);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void z0(CategoryItemBean var1_1, int var2_2) {
        block16: {
            var3_3 = this;
            var4_4 = this.getContext();
            if (var4_4 == null) break block16;
            var5_5 = var1_1.getSubject();
            var6_6 = "download_subject";
            var7_7 = false;
            var8_8 = null;
            if (var5_5 == null) ** GOTO lbl-1000
            var9_9 = var5_5.getSubjectType();
            var10_10 = SubjectType.SHORT_TV;
            var11_11 = var10_10.getValue();
            if (var9_9 != null && (var12_12 = var9_9.intValue()) == var11_11) {
                var9_9 = DownloadManagerApi.j.a();
                var4_4 = this.getContext();
                Intrinsics.f(var4_4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                var10_10 = var4_4;
                var10_10 = (FragmentActivity)var4_4;
                var4_4 = this.c;
                var13_13 = com.transsion.home.category.fragment.a.a((Subject)var5_5, (String)var4_4);
                var14_15 = 384;
                var15_17 = null;
                var16_19 = "playlist";
                var17_21 = "";
                var18_24 = "download_subject";
                var19_26 = true;
                var20_28 = false;
                var21_30 = var5_5;
                DownloadManagerApi.e0((DownloadManagerApi)var9_9, (FragmentActivity)var10_10, var16_19, var17_21, var13_13, var18_24, var19_26, (Subject)var5_5, null, null, var14_15, null);
                var22_32 = var6_6;
                var4_4 = var5_5;
            } else lbl-1000:
            // 2 sources

            {
                var9_9 = t.a;
                var12_12 = var9_9.b();
                var13_14 = "play_subject";
                if (var12_12 != 0) {
                    var3_3.C0((Subject)var5_5);
                    var4_4 = var5_5;
                    var22_32 = var13_14;
                } else {
                    var9_9 = DownloadManagerApi.j;
                    var18_25 = var9_9.a();
                    if (var5_5 != null) {
                        var10_10 = var5_5.getSubjectId();
                        var23_33 /* !! */  = var10_10;
                    } else {
                        var19_27 = false;
                        var23_33 /* !! */  = null;
                    }
                    var21_31 = var5_5 != null && (var10_10 = var5_5.getResourceDetector()) != null ? (var10_10 = var10_10.getResourceId()) : null;
                    var20_29 = var5_5 != null && (var11_11 = (int)var5_5.isSeries()) == (var24_34 = 1) ? var24_34 : 0;
                    var14_16 = 8;
                    var15_18 = null;
                    var11_11 = DownloadManagerApi.x0((DownloadManagerApi)var18_25, (String)var23_33 /* !! */ , (String)var21_31, (boolean)var20_29, false, var14_16, null);
                    if (var11_11 != 0) {
                        if (var5_5 != null && (var10_10 = var5_5.getSubjectId()) != null) {
                            var6_6 = var9_9.a();
                            var24_34 = 8;
                            var17_22 = null;
                            var9_9 = "playlist";
                            var18_25 = null;
                            var15_18 = var5_5;
                            var5_5 = var10_10;
                            var11_11 = 0;
                            var10_10 = null;
                            DownloadManagerApi.z0((DownloadManagerApi)var6_6, (String)var5_5, (Context)var4_4, (String)var9_9, null, var24_34, null);
                        } else {
                            var15_18 = var5_5;
                        }
                        var22_32 = var13_14;
                        var4_4 = var15_18;
                    } else {
                        var15_18 = var5_5;
                        var9_9 = var9_9.a();
                        var10_10 = this.requireActivity();
                        Intrinsics.g(var10_10, "requireActivity(...)");
                        var5_5 = var3_3.c;
                        var18_25 = com.transsion.home.category.fragment.a.a((Subject)var15_18, (String)var5_5);
                        if (var15_18 != null && (var5_5 = var15_18.getResourceDetector()) != null && (var5_5 = var5_5.getResourceLink()) != null) lbl-1000:
                        // 2 sources

                        {
                            while (true) {
                                continue;
                                break;
                            }
                        }
                        var5_5 = "";
                        ** continue;
                        var23_33 /* !! */  = var5_5;
                        var25_35 = 960;
                        var17_23 = "playlist";
                        var13_14 = null;
                        var21_31 = null;
                        var20_29 = 0;
                        var14_16 = 0;
                        var16_20 = var15_18;
                        var4_4 = var15_18;
                        DownloadManagerApi.M((DownloadManagerApi)var9_9, (FragmentActivity)var10_10, (Subject)var15_18, var17_23, null, (String)var18_25, (String)var5_5, null, null, null, false, var25_35, null);
                        var22_32 = var6_6;
                    }
                }
            }
            var26_36 = this.A0();
            if (var4_4 != null) {
                var6_6 = var4_4.getSubjectId();
                var27_37 = var6_6;
            } else {
                var27_37 = null;
            }
            if (var4_4 != null) {
                var8_8 = var4_4.getOps();
            }
            var28_38 = var8_8;
            var29_39 = var2_2;
            var30_40 = var1_1.getItemType();
            if (var4_4 != null && (var6_6 = var4_4.getHasResource()) != null) {
                var7_7 = var6_6.booleanValue();
            }
            var6_6 = var3_3.c;
            var31_41 = "playlist";
            var26_36.c(var31_41, (String)var22_32, var27_37, var28_38, var29_39, var30_40, var7_7, (String)var6_6);
        }
    }

    public l B0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = l.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).f) != null) {
            jg.c.e((View)object);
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
        this.c = object;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString("showType");
        }
        this.d = object2;
        object = new ArrayList();
        object2 = (l)this.getMViewBinding();
        if (object2 != null) {
            object3 = ((l)object2).c;
            Object object4 = new fl.b(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((l)object2).e;
            Object object5 = ((View)object3).getContext();
            object4 = new NpaLinearLayoutManager((Context)object5);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object4);
            CategoryFragment$b categoryFragment$b = new CategoryFragment$b(this);
            int n9 = 4;
            float f9 = 0.6f;
            Object object6 = object4;
            object4 = new b(f9, categoryFragment$b, false, n9, null);
            ((b)object4).l(2);
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object4);
            this.e = object4;
            object5 = this.getPageName();
            object6 = this.e;
            String string2 = this.d;
            object4 = new com.transsion.home.category.adapter.e((List)object, (String)object5, (b)object6, string2);
            object = ((BaseQuickAdapter)object4).h0();
            boolean bl = true;
            ((f)object).z(bl);
            ((BaseQuickAdapter)object4).h0().y(bl);
            object = ((BaseQuickAdapter)object4).h0();
            object5 = new fl.c(this);
            ((f)object).D((p6.f)object5);
            object = new fl.d(this);
            ((BaseQuickAdapter)object4).w1((d)object);
            n8 = R$id.ll_download;
            object = new int[]{n8};
            ((BaseQuickAdapter)object4).l((int[])object);
            object = new e(this);
            ((BaseQuickAdapter)object4).s1((p6.b)object);
            this.b = object4;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object4);
            object = ((l)object2).b;
            object3 = new fl.f(this, (l)object2);
            ((AppBarLayout)object).addOnOffsetChangedListener((AppBarLayout$g)object3);
        }
        this.initAd();
    }

    public void initViewModel() {
        Object object = new v0(this);
        Object object2 = CategoryViewModel.class;
        this.a = object = (CategoryViewModel)((v0)object).a((Class)object2);
        if (object == null) {
            Intrinsics.z("viewModel");
            object = null;
        }
        object = ((CategoryViewModel)object).j();
        object2 = new fl.a(this);
        a$a a$a = new a$a((Function1)object2);
        ((LiveData)object).j(this, a$a);
        this.M0();
    }

    public void loadDefaultData() {
        m m8 = m.a;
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
        BiddingListManager biddingListManager = this.g;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onDestroyView() {
        CategoryViewModel categoryViewModel = this.a;
        String string2 = "viewModel";
        if (categoryViewModel == null) {
            Intrinsics.z(string2);
            categoryViewModel = null;
        }
        int n8 = 1;
        categoryViewModel.o(n8);
        categoryViewModel = this.a;
        if (categoryViewModel == null) {
            Intrinsics.z(string2);
            categoryViewModel = null;
        }
        categoryViewModel.j().q(null);
        super.onDestroyView();
    }

    public void onPause() {
        super.onPause();
        b b9 = this.e;
        if (b9 != null) {
            b9.e();
        }
    }

    public void retryLoadData() {
        int n8;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.reload();
        } else {
            LoadMoreStatus loadMoreStatus;
            LoadMoreStatus loadMoreStatus2;
            object = this.b;
            if (object != null && (loadMoreStatus2 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                object = ((BaseQuickAdapter)object).h0();
                ((f)object).w();
            }
        }
    }
}

