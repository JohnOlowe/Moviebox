/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.subscription;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import bq.t;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.PagerTrending;
import com.transsion.room.sub.bean.subscription.SubscriptionFeedBean;
import com.transsion.room.sub.bean.subscription.SubscriptionStatsBean;
import com.transsion.room.sub.bean.subscription.UgcTrendingHomeBean;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$TabType;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$a;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$b;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$c;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$d;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$e;
import com.transsion.room.sub.view.SubscriptionLoadMoreView;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionFeedListViewModel;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionViewModel;
import com.transsion.room.sub.viewmodel.subscription.UgcTrendingHomeViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import hj.i;
import iq.b;
import iq.c;
import iq.d;
import iq.e;
import iq.f;
import iq.g;
import iq.h;
import iq.j;
import iq.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import q6.a;

public final class SubscriptionFragment
extends PageStatusFragment
implements com.transsion.room.sub.adapter.subscription.a,
dz.a,
com.transsion.baselib.report.g {
    public static final SubscriptionFragment$a z;
    private String a;
    private String b;
    private Boolean c;
    private Boolean d;
    private Boolean e;
    private long f;
    private boolean g;
    private boolean h;
    private sj.b i;
    private sj.b j;
    private com.transsion.room.sub.adapter.subscription.c k;
    private k l;
    private boolean m;
    private boolean n;
    private SubscriptionFragment$TabType o;
    private SubscriptionViewModel p;
    private SubscriptionFeedListViewModel q;
    private UgcLikesViewModel r;
    private UgcTrendingHomeViewModel s;
    private com.transsion.room.sub.viewmodel.subscription.a t;
    private ShareDialogFragment u;
    private final Lazy v;
    private boolean w;
    private String x;
    private long y;

    static {
        SubscriptionFragment$a subscriptionFragment$a;
        z = subscriptionFragment$a = new SubscriptionFragment$a(null);
    }

    public SubscriptionFragment() {
        Object object;
        this.c = object = Boolean.FALSE;
        this.d = object;
        this.e = object;
        object = SubscriptionFragment$TabType.HOTTEST;
        this.o = object;
        object = LazyKt.b((Function0)object);
        this.v = object;
        this.x = "";
    }

    private static final Unit A0(SubscriptionFragment subscriptionFragment, SubscriptionStatsBean object) {
        int n8;
        Object object2;
        boolean bl;
        if (object == null && !(bl = ((m)(object2 = nh.m.a)).e())) {
            subscriptionFragment.showNoNetworkView(false);
        }
        if (object != null) {
            object = ((SubscriptionStatsBean)object).getFollowingCount();
        } else {
            n8 = 0;
            object = null;
        }
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("followingCount \uff1a");
        ((StringBuilder)object2).append(object);
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string3 = "SubscriptionFragment";
        object2 = a$a;
        a$a.f(a$a, string3, string2, false, n9, null);
        if (object != null) {
            n8 = (Integer)object;
            if (n8 > 0) {
                n9 = 4;
                string3 = "SubscriptionFragment";
                string2 = "\u6709\u8ba2\u9605\uff0c\u8d70\u8ba2\u9605\u63a5\u53e3";
                a$a.f(a$a, string3, string2, false, n9, null);
                subscriptionFragment.g = true;
                n8 = subscriptionFragment.h ? 1 : 0;
                if (n8 != 0) {
                    object = subscriptionFragment.q;
                    if (object != null) {
                        ((SubscriptionFeedListViewModel)object).i();
                    }
                } else {
                    subscriptionFragment.c = object = Boolean.TRUE;
                    subscriptionFragment.T0();
                    object = (t)subscriptionFragment.getMViewBinding();
                    if (object != null && (object = ((t)object).c) != null) {
                        object2 = subscriptionFragment.k;
                        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
                    }
                }
            } else {
                n9 = 4;
                string3 = "SubscriptionFragment";
                string2 = "\u65e0\u8ba2\u9605\uff0c\u8d70\u63a8\u8350\u63a5\u53e3";
                a$a.f(a$a, string3, string2, false, n9, null);
                subscriptionFragment.g = false;
                n8 = subscriptionFragment.h ? 1 : 0;
                if (n8 != 0) {
                    object = subscriptionFragment.s;
                    if (object != null) {
                        ((UgcTrendingHomeViewModel)object).i();
                    }
                } else {
                    subscriptionFragment.V0();
                }
                if ((object = (t)subscriptionFragment.getMViewBinding()) != null && (object = ((t)object).c) != null) {
                    object2 = subscriptionFragment.l;
                    ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
                }
            }
            subscriptionFragment.h = false;
        }
        return Unit.a;
    }

    private final void C0(UGCVideo uGCVideo, int n8) {
        if (uGCVideo != null) {
            j j8 = new j(n8);
            pv.b.a(uGCVideo, j8);
        }
    }

    private static final Navigator D0(int n8, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        return navigator.F("ugc_bottom_fragment_selected", n8);
    }

    private final void E0() {
        sj.b b9 = this.i;
        if (b9 == null) {
            SubscriptionFragment$b subscriptionFragment$b = new SubscriptionFragment$b(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new sj.b(f9, subscriptionFragment$b, false, n8, null);
            object = (t)this.getMViewBinding();
            if (object != null && (object = ((t)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.i = b9;
        }
    }

    private final com.transsion.room.sub.adapter.subscription.c F0() {
        a$a.f(lg.a.a, "SubscriptionFragment", "initFeedAdapter", false, 4, null);
        Object object = new ArrayList();
        Object object2 = this.i;
        com.transsion.room.sub.adapter.subscription.c c9 = new com.transsion.room.sub.adapter.subscription.c((List)object, (sj.b)object2, false);
        object = c9.h0();
        boolean bl = true;
        ((r6.f)object).z(bl);
        c9.h0().y(bl);
        c9.h0().E(2);
        object = c9.h0();
        object2 = new SubscriptionLoadMoreView();
        ((r6.f)object).C((a)object2);
        object = c9.h0();
        object2 = new iq.i(this);
        ((r6.f)object).D((p6.f)object2);
        this.k = c9;
        c9.Q1(this);
        return this.k;
    }

    private static final void G0(SubscriptionFragment object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object2 = "SubscriptionFragment";
        String string2 = "initSubscriptionListAdapter: trigger";
        Object object3 = a$a;
        a$a.f(a$a, (String)object2, string2, false, n8, null);
        object3 = nh.m.a;
        boolean bl = ((m)object3).e();
        if (bl) {
            n8 = 4;
            object3 = a$a;
            a$a.f(a$a, "SubscriptionFragment", "initSubscriptionListAdapter: trigger load more", false, n8, null);
            object3 = ((SubscriptionFragment)object).a;
            object2 = new StringBuilder();
            string2 = "sub observe cursorFeed : ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object3);
            object3 = ((SubscriptionFragment)object).q;
            if (object3 != null) {
                object = ((SubscriptionFragment)object).a;
                ((SubscriptionFeedListViewModel)object3).h((String)object);
            }
        } else {
            n8 = 4;
            object2 = "SubscriptionFragment";
            string2 = "initSubscriptionListAdapter: no network, load more failed";
            object3 = a$a;
            a$a.z(a$a, (String)object2, string2, false, n8, null);
            object3 = (t)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((t)object3).c) != null) {
                object2 = new b((SubscriptionFragment)object);
                long l8 = 300L;
                ((View)object3).postDelayed((Runnable)object2, l8);
            }
        }
    }

    private static final void H0(SubscriptionFragment object) {
        object = ((SubscriptionFragment)object).k;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private final void I0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "Subscription";
        Object object3 = "initFeedListRecyclerView";
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = (t)this.getMViewBinding();
        int n9 = 1;
        if (object != null && (object = ((t)object).d) != null) {
            ((SwipeRefreshLayout)object).setEnabled(n9 != 0);
            object3 = new e(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object3);
        }
        object3 = this.getContext();
        object = new LinearLayoutManager((Context)object3);
        ((LinearLayoutManager)object).setOrientation(n9);
        n9 = 2;
        ((LinearLayoutManager)object).setInitialPrefetchItemCount(n9);
        this.E0();
        this.K0();
        object2 = this.i;
        if (object2 != null) {
            ((sj.b)object2).f();
        }
        if ((object2 = this.j) != null) {
            ((sj.b)object2).f();
        }
        if ((object2 = (t)this.getMViewBinding()) != null && (object2 = ((t)object2).c) != null) {
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        this.k = object = this.F0();
        this.l = object = this.N0();
    }

    private static final void J0(SubscriptionFragment object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "SubscriptionFragment";
        String string3 = "initRecyclerView: user pull to refresh";
        a$a.f(a$a, string2, string3, false, n8, null);
        boolean bl = ((SubscriptionFragment)object).g;
        boolean bl2 = true;
        if (bl == bl2) {
            n8 = 4;
            string2 = "SubscriptionFragment";
            string3 = "initRecyclerView: user pull to refresh \u5173\u6ce8";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = ((SubscriptionFragment)object).q;
            if (object != null) {
                ((SubscriptionFeedListViewModel)object).i();
            }
        } else {
            n8 = 4;
            string2 = "SubscriptionFragment";
            string3 = "initRecyclerView: user pull to refresh \u6ca1\u6709\u5173\u6ce8";
            a$a.f(a$a, string2, string3, false, n8, null);
            ((SubscriptionFragment)object).Y0();
        }
    }

    private final void K0() {
        sj.b b9 = this.j;
        if (b9 == null) {
            SubscriptionFragment$c subscriptionFragment$c = new SubscriptionFragment$c(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new sj.b(f9, subscriptionFragment$c, false, n8, null);
            object = (t)this.getMViewBinding();
            if (object != null && (object = ((t)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.j = b9;
        }
    }

    private final void L0() {
        Object object = this.q;
        if (object != null && (object = ((SubscriptionFeedListViewModel)object).e()) != null) {
            f f9 = new f(this);
            SubscriptionFragment$e subscriptionFragment$e = new SubscriptionFragment$e(f9);
            ((LiveData)object).j(this, subscriptionFragment$e);
        }
    }

    private static final Unit M0(SubscriptionFragment object, SubscriptionFeedBean object2) {
        boolean bl;
        int n8;
        boolean bl2;
        Object object3;
        super.y0();
        ((PageStatusFragment)object).showContentView();
        a$a a$a = lg.a.a;
        int n82 = 4;
        Object object4 = "SubscriptionFragment";
        CharSequence charSequence = "sub observe start";
        Object object5 = a$a;
        a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
        Object object6 = null;
        if (object2 != null) {
            boolean bl3 = ((SubscriptionFeedBean)object2).getHasMore();
            object5 = bl3;
        } else {
            boolean bl4 = false;
            object5 = null;
        }
        ((SubscriptionFragment)object).d = object5;
        if (object2 != null) {
            object5 = ((SubscriptionFeedBean)object2).getNextCursor();
        } else {
            boolean bl5 = false;
            object5 = null;
        }
        ((SubscriptionFragment)object).a = object5;
        object5 = ((SubscriptionFragment)object).q;
        if (object5 != null) {
            boolean bl6 = ((SubscriptionFeedListViewModel)object5).g();
            object3 = object5 = Boolean.valueOf(bl6);
        } else {
            object3 = null;
        }
        object5 = ((SubscriptionFragment)object).d;
        object4 = new StringBuilder();
        String string2 = "hasMoreFeedData ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(object5);
        charSequence = ((StringBuilder)object4).toString();
        n82 = 4;
        object4 = "SubscriptionFragment";
        object5 = a$a;
        a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
        object5 = ((SubscriptionFragment)object).k;
        boolean bl7 = true;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null && (bl2 = ((r6.f)object5).r()) == bl7) {
            n82 = 4;
            object4 = "SubscriptionFragment";
            charSequence = "sub observe loadMoreComplete";
            object5 = a$a;
            a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
            object5 = ((SubscriptionFragment)object).k;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                ((r6.f)object5).s();
            }
        }
        if (object2 != null) {
            object5 = ((SubscriptionFeedBean)object2).getFeedItems();
        } else {
            boolean bl8 = false;
            object5 = null;
        }
        if (object5 != null) {
            int n9;
            int n10;
            boolean bl9;
            boolean bl10;
            Object object7;
            object5 = ((SubscriptionFeedBean)object2).getFeedItems();
            if (object5 != null) {
                int n11 = object5.size();
                object7 = object5 = Integer.valueOf(n11);
            } else {
                object7 = null;
            }
            object5 = ((SubscriptionFragment)object).k;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                int n12 = object5.size();
                object5 = n12;
            } else {
                boolean bl11 = false;
                object5 = null;
            }
            boolean bl12 = ((SubscriptionFeedBean)object2).getHasMore();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("subscriptionFeedBean: received ");
            ((StringBuilder)charSequence).append(object7);
            ((StringBuilder)charSequence).append(" items, currentListSize=");
            ((StringBuilder)charSequence).append(object5);
            ((StringBuilder)charSequence).append(", hasMore=");
            ((StringBuilder)charSequence).append(bl12);
            charSequence = ((StringBuilder)charSequence).toString();
            n82 = 4;
            object4 = "SubscriptionFragment";
            object5 = a$a;
            a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
            Boolean bl13 = Boolean.TRUE;
            boolean bl14 = Intrinsics.c(object3, bl13);
            if (!bl14 && !(bl10 = Intrinsics.c(object5 = ((SubscriptionFragment)object).d, bl13))) {
                n82 = 4;
                object5 = a$a;
                a$a.f(a$a, "SubscriptionFragment", "subscriptionFeedBean: no more data, load more end", false, n82, null);
                object4 = "SubscriptionFragment";
                charSequence = "sub observe loadMoreEnd";
                a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
                object5 = ((SubscriptionFragment)object).k;
                if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                    r6.f.u((r6.f)object5, false, bl7 ? 1 : 0, null);
                }
            }
            if ((object5 = ((SubscriptionFragment)object).k) != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null && (bl9 = object5.isEmpty()) == bl7 && object7 != null && (n10 = ((Integer)object7).intValue()) == 0) {
                n82 = 4;
                object4 = "SubscriptionFragment";
                charSequence = "subscriptionFeedBean: empty data";
                object5 = a$a;
                a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
            } else if (object7 != null && (n9 = ((Integer)object7).intValue()) > 0) {
                boolean bl15 = Intrinsics.c(object3, bl13);
                if (bl15 && (object5 = (t)((PageStatusFragment)object).getMViewBinding()) != null && (object5 = ((t)object5).c) != null) {
                    object4 = ((SubscriptionFragment)object).k;
                    ((RecyclerView)object5).setAdapter((RecyclerView$Adapter)object4);
                }
                n82 = 4;
                object4 = "SubscriptionFragment";
                charSequence = "sub observe updateData";
                object5 = a$a;
                a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
                object5 = ((SubscriptionFeedBean)object2).getFeedItems();
                super.Z0((List)object5);
                object5 = ((PageStatusFragment)object).getLogViewConfig();
                if (object5 != null) {
                    ((hj.b)object5).k(bl7);
                }
            }
        }
        if ((object5 = ((SubscriptionFragment)object).k) != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null && (n8 = object5.size()) == 0 || (bl = Intrinsics.c(object3, object5 = Boolean.TRUE))) {
            int n13;
            if (object2 != null) {
                object6 = ((SubscriptionFeedBean)object2).getFeedItems();
            }
            if ((object6 == null || (object2 = ((SubscriptionFeedBean)object2).getFeedItems()) != null && (n13 = object2.size()) == 0) && (n13 = (int)(Intrinsics.c(object2 = ((SubscriptionFragment)object).d, object6 = Boolean.FALSE) ? 1 : 0)) != 0) {
                object2 = ((SubscriptionFragment)object).c;
                object5 = Boolean.TRUE;
                n13 = Intrinsics.c(object2, object5) ? 1 : 0;
                if (n13 != 0 && (n13 = (int)(Intrinsics.c(object3, object5) ? 1 : 0)) == 0) {
                    n82 = 4;
                    object5 = a$a;
                    a$a.f(a$a, "SubscriptionFragment", "sub observe loadUgcTrendingHomeData", false, n82, null);
                    object4 = "SubscriptionFragment";
                    charSequence = "\u53d1\u9001\u63a8\u8350\u63a5\u53e3\u7684\u8bf7\u6c42";
                    a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
                    ((SubscriptionFragment)object).g = false;
                    super.V0();
                    ((SubscriptionFragment)object).c = object6;
                    object2 = (t)((PageStatusFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((t)object2).c) != null) {
                        object5 = ((SubscriptionFragment)object).l;
                        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object5);
                    }
                } else {
                    object2 = ((SubscriptionFragment)object).c;
                    n13 = Intrinsics.c(object2, object6) ? 1 : 0;
                    if (n13 != 0 && (n13 = (int)(Intrinsics.c(object3, object5) ? 1 : 0)) != 0) {
                        n82 = 4;
                        object4 = "SubscriptionFragment";
                        charSequence = "sub observe UgcTrending refresh";
                        object5 = a$a;
                        a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
                        ((SubscriptionFragment)object).g = false;
                        object2 = ((SubscriptionFragment)object).s;
                        if (object2 != null) {
                            ((UgcTrendingHomeViewModel)object2).i();
                        }
                        if ((object2 = (t)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((t)object2).c) != null) {
                            object5 = ((SubscriptionFragment)object).l;
                            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object5);
                        }
                    }
                }
            } else {
                n82 = 4;
                object4 = "SubscriptionFragment";
                charSequence = "\u8ba2\u9605\u8bf7\u6c42\u6709\u6570\u636e\uff0c\u4e0d\u53d1\u9001\u63a8\u8350\u63a5\u53e3\u7684\u8bf7\u6c42";
                object5 = a$a;
                a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
            }
        } else {
            int n14;
            object5 = ((SubscriptionFragment)object).d;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(object5);
            charSequence = ((StringBuilder)object4).toString();
            n82 = 4;
            object4 = "loadMoreModule";
            object5 = a$a;
            a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
            if (object2 != null) {
                object5 = ((SubscriptionFeedBean)object2).getFeedItems();
            } else {
                boolean bl16 = false;
                object5 = null;
            }
            if (object5 != null && ((object2 = ((SubscriptionFeedBean)object2).getFeedItems()) == null || (n14 = object2.size()) != 0) && (n14 = (int)(Intrinsics.c(object2 = ((SubscriptionFragment)object).d, object5 = Boolean.FALSE) ? 1 : 0)) != 0) {
                n82 = 4;
                object4 = "loadMoreModule";
                charSequence = "subscriptionFeedBean: no more data, load more end";
                object5 = a$a;
                a$a.f(a$a, (String)object4, (String)charSequence, false, n82, null);
                object2 = ((SubscriptionFragment)object).k;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    r6.f.u((r6.f)object2, false, bl7 ? 1 : 0, null);
                }
            }
        }
        ((SubscriptionFragment)object).m = false;
        if ((object = (t)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((t)object).d) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
        return Unit.a;
    }

    private final k N0() {
        Object object = new ArrayList();
        Object object2 = this.j;
        k k8 = new k((List)object, (sj.b)object2, false);
        object = k8.h0();
        boolean bl = true;
        ((r6.f)object).z(bl);
        k8.h0().y(bl);
        k8.h0().E(2);
        object = k8.h0();
        object2 = new SubscriptionLoadMoreView();
        ((r6.f)object).C((a)object2);
        object = k8.h0();
        object2 = new h(this);
        ((r6.f)object).D((p6.f)object2);
        this.l = k8;
        k8.Q1(this);
        return this.l;
    }

    private static final void O0(SubscriptionFragment object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object2 = "SubscriptionFragment";
        String string2 = "initSubscriptionListAdapter: trigger ";
        Object object3 = a$a;
        a$a.f(a$a, (String)object2, string2, false, n8, null);
        object3 = nh.m.a;
        boolean n9 = ((m)object3).e();
        if (n9) {
            n8 = 4;
            object2 = "SubscriptionFragment";
            string2 = "initSubscriptionListAdapter: trigger load more";
            object3 = a$a;
            a$a.f(a$a, (String)object2, string2, false, n8, null);
            object3 = ((SubscriptionFragment)object).b;
            if (object3 != null) {
                int n10 = Integer.parseInt((String)object3);
                object3 = n10;
            } else {
                boolean bl = false;
                object3 = null;
            }
            object = ((SubscriptionFragment)object).s;
            if (object != null) {
                ((UgcTrendingHomeViewModel)object).h((Integer)object3);
            }
        } else {
            n8 = 4;
            object2 = "SubscriptionFragment";
            string2 = "initSubscriptionListAdapter: no network, load more failed";
            object3 = a$a;
            a$a.z(a$a, (String)object2, string2, false, n8, null);
            object3 = (t)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((t)object3).c) != null) {
                object2 = new c((SubscriptionFragment)object);
                long l8 = 300L;
                ((View)object3).postDelayed((Runnable)object2, l8);
            }
        }
    }

    private static final void P0(SubscriptionFragment object) {
        object = ((SubscriptionFragment)object).l;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private final void Q0() {
        Object object = this.s;
        if (object != null && (object = ((UgcTrendingHomeViewModel)object).f()) != null) {
            g g9 = new g(this);
            SubscriptionFragment$e subscriptionFragment$e = new SubscriptionFragment$e(g9);
            ((LiveData)object).j(this, subscriptionFragment$e);
        }
    }

    private static final Unit R0(SubscriptionFragment object, UgcTrendingHomeBean object2) {
        boolean bl;
        super.y0();
        Object object3 = ((SubscriptionFragment)object).s;
        if (object3 != null) {
            ((UgcTrendingHomeViewModel)object3).g();
        }
        ((PageStatusFragment)object).showContentView();
        object3 = lg.a.a;
        int n8 = 4;
        Object object4 = "SubscriptionFragment";
        CharSequence charSequence = "recommend observe loadUgcTrendingHomeData";
        Object object5 = object3;
        a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
        if (object2 != null && (object5 = ((UgcTrendingHomeBean)object2).getPager()) != null) {
            boolean bl2 = ((PagerTrending)object5).getHasMore();
            object5 = bl2;
        } else {
            boolean bl3 = false;
            object5 = null;
        }
        ((SubscriptionFragment)object).e = object5;
        if (object2 != null && (object5 = ((UgcTrendingHomeBean)object2).getPager()) != null) {
            object5 = ((PagerTrending)object5).getNextPage();
        } else {
            boolean bl4 = false;
            object5 = null;
        }
        ((SubscriptionFragment)object).b = object5;
        if (object2 != null && (object5 = ((UgcTrendingHomeBean)object2).getItems()) != null) {
            object5.size();
        }
        object5 = ((SubscriptionFragment)object).b;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("pageNext : ");
        ((StringBuilder)object4).append((String)object5);
        charSequence = ((StringBuilder)object4).toString();
        n8 = 4;
        object5 = object3;
        a$a.f((a$a)object3, "SubscriptionFragment", (String)charSequence, false, n8, null);
        object5 = ((SubscriptionFragment)object).e;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("hasMoreUgcHomeData ");
        ((StringBuilder)object4).append(object5);
        charSequence = ((StringBuilder)object4).toString();
        object4 = "SubscriptionFragment";
        object5 = object3;
        a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
        object5 = ((SubscriptionFragment)object).l;
        boolean bl5 = true;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null && (bl = ((r6.f)object5).r()) == bl5) {
            object5 = ((SubscriptionFragment)object).l;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                ((r6.f)object5).s();
            }
            n8 = 4;
            object4 = "SubscriptionFragment";
            charSequence = "recommend observe loadMoreComplete";
            object5 = object3;
            a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
        }
        if (object2 != null) {
            object5 = ((UgcTrendingHomeBean)object2).getItems();
        } else {
            boolean bl6 = false;
            object5 = null;
        }
        if (object5 != null) {
            int n9;
            boolean bl7;
            Object object6;
            object5 = ((UgcTrendingHomeBean)object2).getItems();
            if (object5 != null) {
                int n10 = object5.size();
                object6 = object5 = Integer.valueOf(n10);
            } else {
                object6 = null;
            }
            object5 = ((SubscriptionFragment)object).k;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                int n11 = object5.size();
                object5 = n11;
            } else {
                boolean bl8 = false;
                object5 = null;
            }
            boolean bl9 = ((UgcTrendingHomeBean)object2).getPager().getHasMore();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("ugcTrendingHomeData: received ");
            ((StringBuilder)charSequence).append(object6);
            ((StringBuilder)charSequence).append(" items, currentListSize=");
            ((StringBuilder)charSequence).append(object5);
            ((StringBuilder)charSequence).append(", hasMore=");
            ((StringBuilder)charSequence).append(bl9);
            charSequence = ((StringBuilder)charSequence).toString();
            n8 = 4;
            object5 = object3;
            a$a.f((a$a)object3, "SubscriptionFragment", (String)charSequence, false, n8, null);
            object5 = ((SubscriptionFragment)object).e;
            object4 = Boolean.TRUE;
            boolean bl10 = Intrinsics.c(object5, object4);
            if (!bl10) {
                n8 = 4;
                object4 = "SubscriptionFragment";
                charSequence = "ugcTrendingHomeData: no more data, load more end";
                object5 = object3;
                a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
                object5 = ((SubscriptionFragment)object).l;
                if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                    r6.f.u((r6.f)object5, false, bl5 ? 1 : 0, null);
                }
                n8 = 4;
                object4 = "SubscriptionFragment";
                charSequence = "recommend observe loadMoreEnd";
                object5 = object3;
                a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
            }
            if ((object5 = ((SubscriptionFragment)object).l) != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null && (bl7 = object5.isEmpty()) == bl5 && object6 != null && (n9 = ((Integer)object6).intValue()) == 0) {
                n8 = 4;
                object5 = object3;
                a$a.f((a$a)object3, "SubscriptionFragment", "subscriptionFeedBean: empty data", false, n8, null);
                object4 = "SubscriptionFragment";
                charSequence = "recommend observe setEmptyView";
                a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
                object2 = ((SubscriptionFragment)object).l;
                if (object2 != null) {
                    object3 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object2).Y0((View)object3);
                }
            } else {
                object5 = ((SubscriptionFragment)object).l;
                if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                    ((r6.f)object5).s();
                }
                n8 = 4;
                object4 = "SubscriptionFragment";
                charSequence = "recommend observe loadMoreComplete";
                object5 = object3;
                a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
                object2 = ((UgcTrendingHomeBean)object2).getItems();
                Intrinsics.e(object2);
                super.a1((List)object2);
                object2 = ((PageStatusFragment)object).getLogViewConfig();
                if (object2 != null) {
                    ((hj.b)object2).k(bl5);
                }
            }
            if ((object = (t)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((t)object).d) != null) {
                ((SwipeRefreshLayout)object).setRefreshing(false);
            }
        }
        return Unit.a;
    }

    private final boolean S0() {
        return this.w;
    }

    private final void T0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "Subscription";
        String string2 = "loadFeedData";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        boolean bl = this.m;
        if (bl) {
            return;
        }
        this.m = bl = true;
        object = this.q;
        if (object != null) {
            object2 = "";
            ((SubscriptionFeedListViewModel)object).f((String)object2);
        }
        if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).b()) != null) {
            object2 = new l(this);
            long l8 = 2000L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
    }

    private static final void U0(SubscriptionFragment object) {
        if ((object = (t)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((t)object).d) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    private final void V0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "SubscriptionFragment";
        String string2 = "loadUgcTrendingHomeData";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        boolean n9 = this.n;
        if (n9) {
            return;
        }
        int n10 = 1;
        this.n = n10;
        object = n10;
        object2 = this.s;
        if (object2 != null) {
            string2 = this.o.getApiValue();
            ((UgcTrendingHomeViewModel)object2).e((Integer)object, string2);
        }
        if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).b()) != null) {
            object2 = new iq.k(this);
            long l8 = 2000L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
    }

    private static final void W0(SubscriptionFragment object) {
        if ((object = (t)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((t)object).d) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    private static final ILoginApi X0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void Y0() {
        boolean bl;
        this.h = bl = true;
        Object object = this.getLoginApi();
        String string2 = null;
        if (object != null) {
            object = object.i();
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            string2 = ((UserInfo)object).getUserId();
        }
        if ((object = this.p) != null) {
            string2 = String.valueOf(string2);
            ((SubscriptionViewModel)object).e(string2);
        }
    }

    private final void Z0(List object) {
        boolean bl;
        int n8;
        Object object2 = this.k;
        int n9 = 0;
        Object object3 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object4 = this.q;
        Integer n10 = null;
        if (object4 != null) {
            bl = ((SubscriptionFeedListViewModel)object4).g();
            object4 = bl;
        } else {
            bl = false;
            object4 = null;
        }
        Object object5 = Boolean.TRUE;
        bl = Intrinsics.c(object4, object5);
        object5 = " -> ";
        if (!bl && n8 != 0) {
            Object object6;
            object4 = this.k;
            if (object4 != null) {
                Intrinsics.e(object);
                object6 = object;
                object6 = (Collection)object;
                ((BaseQuickAdapter)object4).q((Collection)object6);
            }
            if ((object4 = this.k) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                n9 = object4.size();
            }
            object6 = lg.a.a;
            if (object != null) {
                int n11 = object.size();
                n10 = n11;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append("updateData: load more, add ");
            ((StringBuilder)object).append(n10);
            object4 = " items, list size: ";
            ((StringBuilder)object).append((String)object4);
            ((StringBuilder)object).append(n8);
            ((StringBuilder)object).append((String)object5);
            ((StringBuilder)object).append(n9);
            String string2 = ((StringBuilder)object).toString();
            int n12 = 4;
            String string3 = "SubscriptionFragment";
            a$a.f((a$a)object6, string3, string2, false, n12, null);
        } else {
            object3 = this.k;
            if (object3 != null) {
                object4 = object;
                object4 = (Collection)object;
                ((BaseQuickAdapter)object3).n1((Collection)object4);
            }
            a$a a$a = lg.a.a;
            if (object != null) {
                int n13 = object.size();
                n10 = n13;
            }
            object = new StringBuilder();
            object3 = "updateData: refresh or first load, replace data. size: ";
            ((StringBuilder)object).append((String)object3);
            ((StringBuilder)object).append(n8);
            ((StringBuilder)object).append((String)object5);
            ((StringBuilder)object).append(n10);
            String string4 = ((StringBuilder)object).toString();
            int n14 = 4;
            String string5 = "SubscriptionFragment";
            a$a.f(a$a, string5, string4, false, n14, null);
        }
    }

    private final void a1(List list2) {
        int n9;
        SubscriptionFragment subscriptionFragment = this;
        Object object = this.l;
        int n10 = 0;
        Object object2 = null;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        Object object3 = subscriptionFragment.s;
        Object object4 = null;
        if (object3 != null) {
            boolean n8 = ((UgcTrendingHomeViewModel)object3).g();
            object3 = n8;
        } else {
            boolean bl = false;
            object3 = null;
        }
        Object object5 = Boolean.TRUE;
        boolean bl = Intrinsics.c(object3, object5);
        object5 = " -> ";
        if (!bl && n9 != 0) {
            object3 = subscriptionFragment.l;
            if (object3 != null) {
                object4 = list2;
                object4 = list2;
                ((BaseQuickAdapter)object3).q((Collection)object4);
            }
            if ((object3 = subscriptionFragment.l) != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                n10 = object3.size();
            }
            a$a a$a = lg.a.a;
            int n8 = list2.size();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("updateData: load more, add ");
            ((StringBuilder)object4).append(n8);
            object3 = " items, list size: ";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(n9);
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(n10);
            String string2 = ((StringBuilder)object4).toString();
            int n11 = 4;
            String string3 = "SubscriptionFragment";
            a$a.f(a$a, string3, string2, false, n11, null);
        } else {
            String string4;
            String string5;
            int n12;
            Object object6;
            object2 = subscriptionFragment.l;
            if (object2 == null) {
                object6 = lg.a.a;
                n12 = 4;
                string5 = "SubscriptionFragment";
                string4 = "FeedTrendingAdapter ==null";
                a$a.f((a$a)object6, string5, string4, false, n12, null);
            } else {
                a$a a$a = lg.a.a;
                object3 = new StringBuilder();
                object6 = "FeedTrendingAdapter ==";
                ((StringBuilder)object3).append((String)object6);
                ((StringBuilder)object3).append(object2);
                String string6 = ((StringBuilder)object3).toString();
                int n13 = 4;
                String string7 = "SubscriptionFragment";
                a$a.f(a$a, string7, string6, false, n13, null);
            }
            object2 = subscriptionFragment.l;
            if (object2 != null) {
                object3 = list2;
                object3 = list2;
                ((BaseQuickAdapter)object2).n1((Collection)object3);
            }
            object6 = lg.a.a;
            if (list2 != null) {
                n10 = list2.size();
                object4 = n10;
            }
            object2 = new StringBuilder();
            object3 = "updateData: refresh or first load, replace data. size: ";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(n9);
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append(object4);
            string4 = ((StringBuilder)object2).toString();
            n12 = 4;
            string5 = "SubscriptionFragment";
            a$a.f((a$a)object6, string5, string4, false, n12, null);
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.v.getValue();
    }

    public static /* synthetic */ Unit j0(SubscriptionFragment subscriptionFragment, SubscriptionStatsBean subscriptionStatsBean) {
        return SubscriptionFragment.A0(subscriptionFragment, subscriptionStatsBean);
    }

    public static /* synthetic */ ILoginApi k0() {
        return SubscriptionFragment.X0();
    }

    public static /* synthetic */ void l0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.P0(subscriptionFragment);
    }

    public static /* synthetic */ void m0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.H0(subscriptionFragment);
    }

    public static /* synthetic */ Navigator n0(int n8, Navigator navigator) {
        return SubscriptionFragment.D0(n8, navigator);
    }

    public static /* synthetic */ void o0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.O0(subscriptionFragment);
    }

    public static /* synthetic */ void p0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.J0(subscriptionFragment);
    }

    public static /* synthetic */ void q0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.W0(subscriptionFragment);
    }

    public static /* synthetic */ Unit r0(SubscriptionFragment subscriptionFragment, UgcTrendingHomeBean ugcTrendingHomeBean) {
        return SubscriptionFragment.R0(subscriptionFragment, ugcTrendingHomeBean);
    }

    public static /* synthetic */ void s0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.G0(subscriptionFragment);
    }

    public static /* synthetic */ void t0(SubscriptionFragment subscriptionFragment) {
        SubscriptionFragment.U0(subscriptionFragment);
    }

    public static /* synthetic */ Unit u0(SubscriptionFragment subscriptionFragment, SubscriptionFeedBean subscriptionFeedBean) {
        return SubscriptionFragment.M0(subscriptionFragment, subscriptionFeedBean);
    }

    public static final /* synthetic */ boolean v0(SubscriptionFragment subscriptionFragment) {
        return subscriptionFragment.g;
    }

    public static final /* synthetic */ com.transsion.room.sub.adapter.subscription.c w0(SubscriptionFragment subscriptionFragment) {
        return subscriptionFragment.k;
    }

    public static final /* synthetic */ k x0(SubscriptionFragment subscriptionFragment) {
        return subscriptionFragment.l;
    }

    private final void y0() {
        long l8 = this.f;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.f;
            l8 -= l9;
            Object object = this.getLogViewConfig();
            if (object != null && (object = ((hj.b)object).g()) != null) {
                String string2 = "load_duration";
                String string3 = String.valueOf(l8);
                string3 = ((HashMap)object).put(string2, string3);
            }
        }
    }

    private final void z0(String string2) {
        this.showLoadingView();
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "SubscriptionFragment";
        Object object3 = "checkHasFollowings\u9636\u6bb5";
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = this.p;
        if (object != null && (object = ((SubscriptionViewModel)object).d()) != null) {
            object2 = new d(this);
            object3 = new SubscriptionFragment$e((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        if ((object = this.p) != null) {
            string2 = String.valueOf(string2);
            ((SubscriptionViewModel)object).e(string2);
        }
    }

    public t B0(LayoutInflater object) {
        Object object2 = "inflater";
        Intrinsics.h(object, (String)object2);
        object = this.getActivity();
        if (object != null) {
            object2 = new v0((y0)object);
            this.p = object2 = (SubscriptionViewModel)((v0)object2).a(SubscriptionViewModel.class);
            object2 = new v0((y0)object);
            this.q = object2 = (SubscriptionFeedListViewModel)((v0)object2).a(SubscriptionFeedListViewModel.class);
            object2 = new v0((y0)object);
            this.r = object2 = (UgcLikesViewModel)((v0)object2).a(UgcLikesViewModel.class);
            object2 = new v0((y0)object);
            Class<com.transsion.room.sub.viewmodel.subscription.a> clazz = com.transsion.room.sub.viewmodel.subscription.a.class;
            this.t = object2 = (com.transsion.room.sub.viewmodel.subscription.a)((v0)object2).a(clazz);
            object2 = new v0((y0)object);
            this.s = object = (UgcTrendingHomeViewModel)((v0)object2).a(UgcTrendingHomeViewModel.class);
        }
        object = bq.t.c(this.getLayoutInflater());
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void D(UGCVideo uGCVideo) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "SubscriptionFragment";
        String string3 = "onClickVideoTrendingDetailItem";
        a$a.f(a$a, string2, string3, false, n8, null);
        if (uGCVideo != null) {
            int n9 = 1;
            string2 = null;
            pv.b.b(uGCVideo, null, n9, null);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void H(String string2, String string3) {
        block9: {
            SubscriptionFragment subscriptionFragment = this;
            String string4 = "share";
            Object object = lg.a.a;
            int n8 = 4;
            Object object2 = null;
            Object object3 = "onClickShareItem";
            boolean bl = false;
            Object object4 = null;
            a$a.f((a$a)object, "SubscriptionFragment", (String)object3, false, n8, null);
            object = this.u;
            if (object == null) {
                Exception exception2;
                block10: {
                    boolean bl2;
                    object = this.getLoginApi();
                    if (object != null) {
                        object = object.i();
                    } else {
                        bl2 = false;
                        object = null;
                    }
                    object3 = ShareDialogFragment.s;
                    object4 = PostType.UGC_VIDEO;
                    object2 = object != null ? (object = ((UserInfo)object).getUserId()) : null;
                    String string5 = ReportType.UFC_VIDEO.getValue();
                    int n9 = 2048;
                    String string6 = "UGCVideoDetail";
                    subscriptionFragment.u = object = ShareDialogFragment$a.b((ShareDialogFragment$a)object3, (PostType)((Object)object4), string2, (String)object2, string5, string3, null, false, false, false, string6, string3, null, n9, null);
                    if (object != null) {
                        object3 = new SubscriptionFragment$d();
                        ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object3);
                    }
                    try {
                        boolean bl3;
                        object = this.getParentFragment();
                        if (object == null || (bl2 = ((Fragment)object).isAdded()) != (bl3 = true) || (object = this.getParentFragment()) == null || (object = ((Fragment)object).getChildFragmentManager()) == null) break block9;
                        ((FragmentManager)object).g0();
                        object4 = subscriptionFragment.u;
                        if (object4 != null && (bl = ((Fragment)object4).isAdded()) == bl3) {
                            return;
                        }
                    }
                    catch (Exception exception2) {
                        break block10;
                    }
                    object3 = ((FragmentManager)object).k0(string4);
                    if (object3 != null) {
                        return;
                    }
                    object3 = subscriptionFragment.u;
                    if (object3 != null) {
                        ((DialogFragment)object3).show((FragmentManager)object, string4);
                    }
                    break block9;
                }
                exception2.printStackTrace();
            }
        }
        subscriptionFragment.u = null;
    }

    public void a(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, "item");
        pv.b.b(uGCVideo, null, 1, null);
    }

    public void b(String object) {
        Object object2 = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("userId111 \uff1a");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object2, "SubscriptionFragment", string2, false, 4, null);
        object = TheRouter.c("/profile/user_profile").K("userId", (String)object);
        object2 = this.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    /*
     * Unable to fully structure code
     */
    public void initViewData() {
        this.f = var1_1 = System.currentTimeMillis();
        var3_2 = this.getLoginApi();
        var4_3 = null;
        if (var3_2 != null) {
            var3_2 = var3_2.i();
        } else {
            var5_4 = 0;
            var3_2 = null;
        }
        if (var3_2 != null) {
            var6_5 = var3_2.getUserId();
        } else {
            var7_6 = 0;
            var6_5 = null;
        }
        if (var6_5 == null || (var7_6 = var6_5.length()) == 0) ** GOTO lbl-1000
        if (var3_2 != null) {
            var3_2 = var3_2.getUserId();
        } else {
            var5_4 = 0;
            var3_2 = null;
        }
        var6_5 = this.getLoginApi();
        if (var6_5 != null && (var6_5 = var6_5.i()) != null) {
            var4_3 = var6_5.getUserId();
        }
        if ((var5_4 = Intrinsics.c(var3_2, var4_3)) == 0) {
            var5_4 = 0;
            var3_2 = null;
        } else lbl-1000:
        // 2 sources

        {
            var5_4 = 1;
        }
        this.w = var5_4;
        var5_4 = this.S0();
        if (var5_4 != 0) {
            var4_3 = lg.a.a;
            var8_7 = 4;
            var6_5 = "SubscriptionFragment";
            var9_9 = "isSelf : true";
            a$a.f((a$a)var4_3, (String)var6_5, var9_9, false, var8_7, null);
            var3_2 = this.getLoginApi();
            if (var3_2 != null) {
                var3_2.g(this);
            }
        } else {
            var4_3 = lg.a.a;
            var8_8 = 4;
            var6_5 = "SubscriptionFragment";
            var9_10 = "isSelf : false";
            a$a.f((a$a)var4_3, (String)var6_5, var9_10, false, var8_8, null);
        }
        this.I0();
        var3_2 = this.x;
        var5_4 = var3_2.length();
        if (var5_4 == 0) {
            this.x = var3_2 = hj.i.a.i();
        }
        if ((var3_2 = this.getLogViewConfig()) != null && (var3_2 = var3_2.g()) != null) {
            var4_3 = "page_from";
            var6_5 = this.x;
            var3_2 = (String)var3_2.put(var4_3, var6_5);
        }
    }

    public void initViewModel() {
        this.L0();
        this.Q0();
    }

    public void loadDefaultData() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "loadDefaultData\u9636\u6bb5";
        a$a.f((a$a)object, "SubscriptionFragment", string2, false, n8, null);
        object = this.getLoginApi();
        String string3 = null;
        object = object != null ? object.i() : null;
        if (object != null) {
            string3 = ((UserInfo)object).getUserId();
        }
        this.z0(string3);
    }

    public void logPause() {
        super.logPause();
        long l8 = this.y;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.y;
            Object object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("Subscription fb log duration:");
            charSequence.append(l8 -= l9);
            charSequence = charSequence.toString();
            String[] stringArray = new String[]{charSequence};
            int n8 = 4;
            a$a.r((a$a)object, "Report", stringArray, false, n8, null);
            object = com.transsion.baselib.report.e.a;
            Long l11 = l8;
            Context context = this.getContext();
            charSequence = "Subscription";
            ((com.transsion.baselib.report.e)object).n((String)charSequence, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.y = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/subscription/subscription", false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.getLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        dz.a$a.a(this, userInfo);
        a$a.f(lg.a.a, "SubscriptionFragment", "onLogin\u9636\u6bb5", false, 4, null);
        this.Y0();
    }

    public void onLogout() {
        dz.a$a.b(this);
        a$a.f(lg.a.a, "SubscriptionFragment", "onLogout\u9636\u6bb5", false, 4, null);
        this.Y0();
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        super.onResume();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a$a.f(lg.a.a, "SubscriptionFragment", "onUpdateUserInfo\u9636\u6bb5", false, 4, null);
    }

    public void r(UGCVideo uGCVideo) {
        a$a.f(lg.a.a, "SubscriptionFragment", "onClickCommentReply", false, 4, null);
        this.C0(uGCVideo, 1);
    }

    public void retryLoadData() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "retryLoadData\u9636\u6bb5";
        a$a.f((a$a)object, "SubscriptionFragment", string2, false, n8, null);
        object = this.getLoginApi();
        String string3 = null;
        object = object != null ? object.i() : null;
        if (object != null) {
            string3 = ((UserInfo)object).getUserId();
        }
        this.z0(string3);
    }

    public void u(boolean bl, String string2) {
        Intrinsics.h(string2, "ugcVideoId");
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = "SubscriptionFragment";
        String string4 = "onClickCommentLike";
        a$a.f(a$a, string3, string4, false, n8, null);
        UgcLikesViewModel ugcLikesViewModel = this.r;
        if (ugcLikesViewModel != null) {
            ugcLikesViewModel.j(string2, bl);
        }
    }
}

