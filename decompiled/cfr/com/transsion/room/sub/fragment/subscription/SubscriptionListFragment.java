/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.subscription;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import bq.u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.room.sub.adapter.subscription.s;
import com.transsion.room.sub.bean.subscription.SubscriptionFollowingsData;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;
import com.transsion.room.sub.fragment.subscription.SubscriptionListFragment$a;
import com.transsion.room.sub.fragment.subscription.SubscriptionListFragment$b;
import com.transsion.room.sub.viewmodel.subscription.SubFollowingsViewModel;
import hj.i;
import iq.n;
import iq.o;
import iq.p;
import iq.q;
import iq.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import r6.f;
import sj.b;

public final class SubscriptionListFragment
extends PageStatusFragment
implements com.transsion.room.sub.adapter.subscription.b {
    public static final SubscriptionListFragment$a j;
    private boolean a;
    private SubFollowingsViewModel b;
    private Boolean c;
    private String d;
    private s e;
    private b f;
    private long g;
    private long h;
    private final String i;

    static {
        SubscriptionListFragment$a subscriptionListFragment$a;
        j = subscriptionListFragment$a = new SubscriptionListFragment$a(null);
    }

    public SubscriptionListFragment() {
        Boolean bl;
        this.c = bl = Boolean.FALSE;
        this.i = "/subscription/my_subscription";
    }

    public static /* synthetic */ void j0(SubscriptionListFragment subscriptionListFragment, View view) {
        SubscriptionListFragment.v0(subscriptionListFragment, view);
    }

    public static /* synthetic */ void k0(SubscriptionListFragment subscriptionListFragment) {
        SubscriptionListFragment.u0(subscriptionListFragment);
    }

    public static /* synthetic */ void l0(SubscriptionListFragment subscriptionListFragment) {
        SubscriptionListFragment.r0(subscriptionListFragment);
    }

    public static /* synthetic */ void m0(SubscriptionListFragment subscriptionListFragment) {
        SubscriptionListFragment.y0(subscriptionListFragment);
    }

    public static /* synthetic */ Unit n0(SubscriptionListFragment subscriptionListFragment, SubscriptionFollowingsData subscriptionFollowingsData) {
        return SubscriptionListFragment.w0(subscriptionListFragment, subscriptionFollowingsData);
    }

    public static /* synthetic */ void o0(SubscriptionListFragment subscriptionListFragment) {
        SubscriptionListFragment.s0(subscriptionListFragment);
    }

    private final s q0() {
        Object object = new ArrayList();
        Object object2 = this.f;
        s s8 = new s((List)object, (b)object2, false);
        object = s8.h0();
        boolean bl = true;
        ((f)object).z(bl);
        s8.h0().y(bl);
        s8.h0().E(2);
        object = s8.h0();
        object2 = new q(this);
        ((f)object).D((p6.f)object2);
        this.e = s8;
        Intrinsics.e(s8);
        return s8;
    }

    private static final void r0(SubscriptionListFragment object) {
        Object object2 = m.a;
        boolean bl = ((m)object2).e();
        if (bl && (object2 = ((SubscriptionListFragment)object).c) != null) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "SubscriptionListFragment";
            String string3 = "initSubscriptionListAdapter: trigger load more";
            a$a.f(a$a, string2, string3, false, n8, null);
            object2 = ((SubscriptionListFragment)object).b;
            if (object2 != null) {
                object = ((SubscriptionListFragment)object).d;
                ((SubFollowingsViewModel)object2).h((String)object);
            }
        } else {
            Object object3 = lg.a.a;
            int n9 = 4;
            String string4 = "SubscriptionListFragment";
            String string5 = "initSubscriptionListAdapter: no network, load more failed";
            a$a.z((a$a)object3, string4, string5, false, n9, null);
            object2 = (u)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((u)object2).c) != null) {
                object3 = new r((SubscriptionListFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
        }
    }

    private static final void s0(SubscriptionListFragment object) {
        object = ((SubscriptionListFragment)object).e;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private final void t0() {
        Object object;
        Object object2 = (u)this.getMViewBinding();
        boolean bl = true;
        if (object2 != null && (object2 = ((u)object2).f) != null) {
            ((SwipeRefreshLayout)object2).setEnabled(bl);
            object = new p(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
        object = this.getContext();
        object2 = new LinearLayoutManager((Context)object);
        ((LinearLayoutManager)object2).setOrientation(bl ? 1 : 0);
        ((RecyclerView$m)object2).setItemPrefetchEnabled(false);
        object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).c) != null) {
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        if ((object2 = (u)this.getMViewBinding()) != null && (object2 = ((u)object2).c) != null) {
            ((RecyclerView)object2).setHasFixedSize(bl);
        }
        this.e = object2 = this.q0();
        if (object2 != null) {
            ((s)object2).Q1(this);
        }
        if ((object2 = (u)this.getMViewBinding()) != null && (object2 = ((u)object2).c) != null) {
            s s8 = this.e;
            ((RecyclerView)object2).setAdapter(s8);
        }
    }

    private static final void u0(SubscriptionListFragment object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "SubscriptionListFragment";
        String string3 = "initRecyclerView: user pull to refresh";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = ((SubscriptionListFragment)object).b;
        if (object != null) {
            ((SubFollowingsViewModel)object).i();
        }
    }

    private static final void v0(SubscriptionListFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((ComponentActivity)e9).onBackPressed();
        }
    }

    private static final Unit w0(SubscriptionListFragment object, SubscriptionFollowingsData object2) {
        int n8;
        Object object3;
        boolean bl;
        int n9 = 0;
        Object object4 = null;
        if (object2 != null) {
            bl = ((SubscriptionFollowingsData)object2).getHasMore();
            object3 = bl;
        } else {
            bl = false;
            object3 = null;
        }
        ((SubscriptionListFragment)object).c = object3;
        if (object2 != null) {
            object3 = ((SubscriptionFollowingsData)object2).getNextCursor();
        } else {
            bl = false;
            object3 = null;
        }
        ((SubscriptionListFragment)object).d = object3;
        object3 = ((SubscriptionListFragment)object).b;
        if (object3 != null) {
            bl = ((SubFollowingsViewModel)object3).g();
            object3 = bl;
        } else {
            bl = false;
            object3 = null;
        }
        a$a a$a = lg.a.a;
        int n10 = 4;
        String string2 = "SubscriptionListFragment";
        CharSequence charSequence = "Followings observe start";
        Object object5 = a$a;
        a$a.f(a$a, string2, (String)charSequence, false, n10, null);
        ((PageStatusFragment)object).showContentView();
        object5 = ((SubscriptionListFragment)object).e;
        int n11 = 1;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null && (n8 = ((f)object5).r()) == n11) {
            object5 = ((SubscriptionListFragment)object).e;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                ((f)object5).s();
            }
            n10 = 4;
            string2 = "SubscriptionListFragment";
            charSequence = "Followings observe loadMoreComplete";
            object5 = a$a;
            a$a.f(a$a, string2, (String)charSequence, false, n10, null);
        }
        if (object2 != null) {
            object5 = ((SubscriptionFollowingsData)object2).getUsers();
        } else {
            n8 = 0;
            object5 = null;
        }
        if (object5 != null) {
            Object object6;
            object5 = ((SubscriptionFollowingsData)object2).getUsers();
            if (object5 != null) {
                n8 = object5.size();
                object6 = object5 = Integer.valueOf(n8);
            } else {
                object6 = null;
            }
            object5 = ((SubscriptionListFragment)object).e;
            boolean bl2 = ((SubscriptionFollowingsData)object2).getHasMore();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("subscriptionFollowingsBean: received ");
            ((StringBuilder)charSequence).append(object6);
            ((StringBuilder)charSequence).append(" items, currentListSize=");
            ((StringBuilder)charSequence).append(object5);
            ((StringBuilder)charSequence).append("?.data?.size}, hasMore=");
            ((StringBuilder)charSequence).append(bl2);
            charSequence = ((StringBuilder)charSequence).toString();
            n10 = 4;
            string2 = "SubscriptionListFragment";
            object5 = a$a;
            a$a.f(a$a, string2, (String)charSequence, false, n10, null);
            object5 = ((SubscriptionListFragment)object).c;
            Boolean bl3 = Boolean.TRUE;
            n8 = Intrinsics.c(object5, bl3) ? 1 : 0;
            if (n8 == 0 || (object5 = ((SubscriptionListFragment)object).c) == null) {
                n10 = 4;
                string2 = "SubscriptionListFragment";
                charSequence = "ugcVideoFavoriteBean: no more data, load more end";
                object5 = a$a;
                a$a.f(a$a, string2, (String)charSequence, false, n10, null);
                object5 = ((SubscriptionListFragment)object).e;
                if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
                    r6.f.u((f)object5, false, n11, null);
                }
                if ((object4 = ((SubscriptionListFragment)object).e) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    ((f)object4).z(false);
                }
                if ((object4 = ((SubscriptionListFragment)object).e) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    ((f)object4).y(false);
                }
                n10 = 4;
                string2 = "SubscriptionListFragment";
                charSequence = "Followings observe loadMoreEnd";
                object5 = a$a;
                a$a.f(a$a, string2, (String)charSequence, false, n10, null);
            }
            if ((object4 = ((SubscriptionListFragment)object).e) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (n9 = object4.isEmpty()) == n11 && object6 != null && (n9 = ((Integer)object6).intValue()) == 0) {
                n10 = 4;
                object5 = a$a;
                a$a.f(a$a, "SubscriptionListFragment", "subscriptionFollowingsBean: empty data", false, n10, null);
                string2 = "SubscriptionListFragment";
                charSequence = "Followings observe setEmptyView";
                a$a.f(a$a, string2, (String)charSequence, false, n10, null);
                object2 = ((SubscriptionListFragment)object).e;
                if (object2 != null) {
                    object4 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object2).Y0((View)object4);
                }
            } else {
                int n12;
                object2 = ((SubscriptionFollowingsData)object2).getUsers();
                Intrinsics.e(object2);
                super.z0((List)object2);
                if (object6 != null && (n12 = ((Integer)object6).intValue()) == 0 && (n12 = (int)(Intrinsics.c(object3, bl3) ? 1 : 0)) != 0 && (object2 = ((SubscriptionListFragment)object).e) != null) {
                    object4 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object2).Y0((View)object4);
                }
                n10 = 4;
                string2 = "SubscriptionListFragment";
                charSequence = "Followings observe updateFollowingsData";
                object5 = a$a;
                a$a.f(a$a, string2, (String)charSequence, false, n10, null);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                ((hj.b)object2).k(n11 != 0);
            }
        }
        if ((object = (u)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((u)object).f) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
        return Unit.a;
    }

    private final void x0() {
        Object object;
        this.showLoadingView();
        boolean bl = this.a;
        if (bl) {
            return;
        }
        this.a = bl = true;
        Object object2 = this.b;
        if (object2 != null) {
            object = "";
            ((SubFollowingsViewModel)object2).f((String)object);
        }
        if ((object2 = (u)this.getMViewBinding()) != null && (object2 = ((u)object2).b()) != null) {
            object = new o(this);
            long l8 = 2000L;
            ((View)object2).postDelayed((Runnable)object, l8);
        }
    }

    private static final void y0(SubscriptionListFragment object) {
        if ((object = (u)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((u)object).f) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    private final void z0(List object) {
        int n8;
        Object object2 = this.e;
        int n9 = 0;
        s s8 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object3 = this.b;
        if (object3 != null) {
            boolean bl = ((SubFollowingsViewModel)object3).g();
            object3 = bl;
        } else {
            boolean bl = false;
            object3 = null;
        }
        Boolean bl = Boolean.TRUE;
        int n10 = Intrinsics.c(object3, bl);
        String string2 = " -> ";
        if (n10 == 0 && n8 != 0) {
            Object object4;
            Object object5 = this.e;
            if (object5 != null) {
                object4 = object;
                object4 = (Collection)object;
                ((BaseQuickAdapter)object5).q((Collection)object4);
            }
            if ((object5 = this.e) != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                n9 = object5.size();
            }
            object4 = lg.a.a;
            n10 = object.size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("updateData: load more, add ");
            charSequence.append(n10);
            object5 = " items, list size: ";
            charSequence.append((String)object5);
            charSequence.append(n8);
            charSequence.append(string2);
            charSequence.append(n9);
            String string3 = charSequence.toString();
            int n11 = 4;
            charSequence = "SubscriptionListFragment";
            a$a.f((a$a)object4, (String)charSequence, string3, false, n11, null);
        } else {
            Object object6;
            s8 = this.e;
            if (s8 != null) {
                object6 = object;
                object6 = (Collection)object;
                s8.n1((Collection)object6);
            }
            a$a a$a = lg.a.a;
            n9 = object.size();
            object6 = new StringBuilder();
            ((StringBuilder)object6).append("updateData: refresh or first load, replace data. size: ");
            ((StringBuilder)object6).append(n8);
            ((StringBuilder)object6).append(string2);
            ((StringBuilder)object6).append(n9);
            String string4 = ((StringBuilder)object6).toString();
            int n12 = 4;
            String string5 = "SubscriptionListFragment";
            a$a.f(a$a, string5, string4, false, n12, null);
        }
        n9 = Intrinsics.c(object3, bl) ? 1 : 0;
        if (n9 != 0 || n8 == 0) {
            object2 = object;
            object2 = (Collection)object;
            n8 = object2.isEmpty() ? 1 : 0;
            if (n8 == 0) {
                object = (UserInfoFollowings)CollectionsKt.k0((List)object);
            }
        }
    }

    public void b(String object) {
        object = TheRouter.c("/profile/user_profile").K("userId", (String)object);
        Context context = this.getContext();
        Navigator.x((Navigator)object, context, null, 2, null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        long l8;
        this.g = l8 = SystemClock.elapsedRealtime();
        this.t0();
        Object object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).d) != null) {
            n n8 = new n(this);
            ((View)object).setOnClickListener(n8);
        }
    }

    public void initViewModel() {
        Object object = this.b;
        if (object != null && (object = ((SubFollowingsViewModel)object).e()) != null) {
            iq.m m8 = new iq.m(this);
            SubscriptionListFragment$b subscriptionListFragment$b = new SubscriptionListFragment$b(m8);
            ((LiveData)object).j(this, subscriptionListFragment$b);
        }
    }

    public void loadDefaultData() {
        this.x0();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.i;
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        long l8 = SystemClock.elapsedRealtime();
        long l9 = this.g;
        this.h = l8 -= l9;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u9875\u9762\u505c\u7559\u65f6\u957f\u4e3a: ");
        charSequence.append(l8);
        charSequence.append(" ");
        a a9 = com.transsion.baselib.helper.a.a;
        String string2 = this.i;
        charSequence = hj.i.a.i();
        String string3 = String.valueOf(this.h);
        a9.k(string2, (String)charSequence, string3);
    }

    public u p0(LayoutInflater object) {
        Object object2 = "inflater";
        Intrinsics.h(object, (String)object2);
        object = this.getActivity();
        if (object != null) {
            object2 = new v0((y0)object);
            this.b = object = (SubFollowingsViewModel)((v0)object2).a(SubFollowingsViewModel.class);
        }
        object = u.c(this.getLayoutInflater());
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
        this.x0();
    }
}

