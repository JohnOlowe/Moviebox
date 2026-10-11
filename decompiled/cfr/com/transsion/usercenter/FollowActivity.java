/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.usercenter.FollowActivity$a;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.b;
import com.transsion.usercenter.c;
import com.transsion.usercenter.d;
import com.transsion.usercenter.e;
import com.transsion.usercenter.f;
import com.transsion.usercenter.g;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class FollowActivity
extends BaseActivity {
    public static final FollowActivity$a c;
    private int a = 1;
    private g b;

    static {
        FollowActivity$a followActivity$a;
        c = followActivity$a = new FollowActivity$a(null);
    }

    public static /* synthetic */ void e0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        FollowActivity.m0(baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void f0(FollowActivity followActivity) {
        FollowActivity.n0(followActivity);
    }

    public static /* synthetic */ void g0(FollowActivity followActivity) {
        FollowActivity.t0(followActivity);
    }

    public static /* synthetic */ void h0(FollowActivity followActivity) {
        FollowActivity.p0(followActivity);
    }

    public static /* synthetic */ void i0(FollowActivity followActivity) {
        FollowActivity.r0(followActivity);
    }

    private final List j0() {
        return CollectionsKt.q("A", "B", "C", "D", "E");
    }

    private final void l0() {
        int n8 = this.a;
        Object object = new g(n8);
        this.b = object;
        object = ((fw.c)this.getMViewBinding()).b;
        Object object2 = this.b;
        Object object3 = null;
        String string2 = "followAdapter";
        if (object2 == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object2 = null;
        }
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        object = ((fw.c)this.getMViewBinding()).b;
        object2 = new LinearLayoutManager(this);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        n8 = R$id.btnFollow;
        object2 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int[])object2);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        object = new b();
        ((BaseQuickAdapter)object3).s1((p6.b)object);
        object = ((fw.c)this.getMViewBinding()).c;
        object2 = new c(this);
        ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        this.o0();
        ((fw.c)this.getMViewBinding()).c.setRefreshing(true);
        this.q0();
    }

    private static final void m0(BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        object = h.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u70b9\u51fb\u4e86\u7b2c");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append("\u4e2a");
        object2 = ((StringBuilder)object2).toString();
        ((h)object).a((CharSequence)object2);
    }

    private static final void n0(FollowActivity followActivity) {
        followActivity.q0();
    }

    private final void o0() {
        Object object = this.b;
        Object object2 = null;
        String string2 = "followAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((BaseQuickAdapter)object).h0();
        int n8 = 1;
        ((r6.f)object).z(n8 != 0);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((BaseQuickAdapter)object).h0().y(n8 != 0);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((BaseQuickAdapter)object).h0().B(n8 != 0);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((BaseQuickAdapter)object).h0().A(false);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((BaseQuickAdapter)object).h0().r();
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((BaseQuickAdapter)object).h0().E(n8);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((BaseQuickAdapter)object2).h0();
        object2 = new e(this);
        ((r6.f)object).D((p6.f)object2);
    }

    private static final void p0(FollowActivity followActivity) {
        followActivity.s0();
    }

    private final void q0() {
        LinearLayoutCompat linearLayoutCompat = ((fw.c)this.getMViewBinding()).b();
        d d9 = new d(this);
        linearLayoutCompat.postDelayed(d9, 2000L);
    }

    private static final void r0(FollowActivity object) {
        ((fw.c)((BaseCommonActivity)object).getMViewBinding()).c.setRefreshing(false);
        g g9 = ((FollowActivity)object).b;
        if (g9 == null) {
            Intrinsics.z("followAdapter");
            g9 = null;
        }
        object = ((FollowActivity)object).j0();
        g9.n1((Collection)object);
    }

    private final void s0() {
        int n8;
        int n9;
        Object object = this.b;
        Object object2 = null;
        String string2 = "followAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object = null;
        }
        if ((n9 = (object = ((BaseQuickAdapter)object).getData()).size()) > (n8 = 20)) {
            object = this.b;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            ((BaseQuickAdapter)object2).h0().t(false);
            return;
        }
        object = ((fw.c)this.getMViewBinding()).b();
        object2 = new f(this);
        ((View)object).postDelayed((Runnable)object2, 2000L);
    }

    private static final void t0(FollowActivity object) {
        g g9 = ((FollowActivity)object).b;
        Object object2 = null;
        String string2 = "followAdapter";
        if (g9 == null) {
            Intrinsics.z(string2);
            g9 = null;
        }
        Collection collection = ((FollowActivity)object).j0();
        g9.q(collection);
        object = ((FollowActivity)object).b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        ((BaseQuickAdapter)object2).h0().s();
    }

    public boolean isTranslucent() {
        return true;
    }

    public fw.c k0() {
        fw.c c9 = fw.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    protected void onCreate(Bundle object) {
        int n8;
        super.onCreate((Bundle)object);
        object = this.getIntent();
        int n9 = 1;
        this.a = n8 = ((Intent)object).getIntExtra("follow_type_key", n9);
        object = ((fw.c)this.getMViewBinding()).b();
        String string2 = "getRoot(...)";
        Intrinsics.g(object, string2);
        jg.c.e((View)object);
        object = ((fw.c)this.getMViewBinding()).d;
        ((TitleLayout)object).goneRightViewLayout();
        int n10 = this.a;
        String string3 = "getString(...)";
        if (n10 == n9) {
            n10 = R$string.user_center_follow_following;
            string2 = this.getString(n10);
            Intrinsics.g(string2, string3);
            ((TitleLayout)object).setTitleText(string2);
        } else {
            n10 = R$string.user_center_follow_followers;
            string2 = this.getString(n10);
            Intrinsics.g(string2, string3);
            ((TitleLayout)object).setTitleText(string2);
        }
        this.l0();
    }
}

