/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.content.Context;
import android.graphics.Typeface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.rank.RankListFragment$a;
import com.transsion.home.fragment.rank.RankListFragment$b;
import com.transsion.home.fragment.rank.RankListFragment$c;
import com.transsion.home.fragment.rank.j;
import com.transsion.home.fragment.rank.k;
import com.transsion.home.fragment.rank.l;
import com.transsion.home.fragment.rank.m;
import com.transsion.home.viewmodel.RankAllViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.usercenter.R$color;
import gl.v;
import ig.f;
import il.a;
import java.util.ArrayList;
import java.util.Collection;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import uh.b$a;

public final class RankListFragment
extends BaseFragment {
    private RankAllViewModel a;
    private BaseQuickAdapter b;
    private TextView c;

    public static /* synthetic */ Unit a0(RankListFragment rankListFragment, RankAllData rankAllData) {
        return RankListFragment.h0(rankListFragment, rankAllData);
    }

    public static /* synthetic */ void b0(RankListFragment rankListFragment) {
        RankListFragment.g0(rankListFragment);
    }

    public static /* synthetic */ void c0(RankListFragment rankListFragment) {
        RankListFragment.f0(rankListFragment);
    }

    public static /* synthetic */ void d0(RankListFragment rankListFragment, RankAllData rankAllData) {
        RankListFragment.i0(rankListFragment, rankAllData);
    }

    private static final void f0(RankListFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (bl) {
            object = ((RankListFragment)object).a;
            if (object != null) {
                ((RankAllViewModel)object).l();
            }
        } else {
            object2 = uh.b.a;
            int n8 = R$string.no_network_toast;
            ((b$a)object2).d(n8);
            object2 = (v)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((v)object2).b) != null) {
                m m8 = new m((RankListFragment)object);
                long l8 = 500L;
                ((View)object2).postDelayed(m8, l8);
            }
        }
    }

    private static final void g0(RankListFragment object) {
        object = ((RankListFragment)object).b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private static final Unit h0(RankListFragment object, RankAllData rankAllData) {
        if (rankAllData == null) {
            object = ((RankListFragment)object).b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).v();
            }
        } else {
            Object object2;
            Object object3 = ((RankListFragment)object).b;
            if (object3 != null) {
                object2 = rankAllData.getSubjects();
                object2 = object2 != null ? (Collection)object2 : new ArrayList();
                ((BaseQuickAdapter)object3).q((Collection)object2);
            }
            if ((object3 = (v)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((v)object3).b()) != null) {
                object2 = new l((RankListFragment)object, rankAllData);
                long l8 = 300L;
                ((View)object3).postDelayed((Runnable)object2, l8);
            }
        }
        return Unit.a;
    }

    private static final void i0(RankListFragment object, RankAllData object2) {
        boolean bl;
        int n8;
        Object object3 = ((RankListFragment)object).b;
        int n9 = 1;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = ((r6.f)object3).r()) == n9 && (object3 = ((RankListFragment)object).b) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
            ((r6.f)object3).s();
        }
        object2 = ((RankAllData)object2).getPager();
        n8 = 0;
        object3 = null;
        if (object2 != null) {
            object2 = ((Pager)object2).getHasMore();
            Boolean bl2 = Boolean.TRUE;
            bl = Intrinsics.c(object2, bl2);
        } else {
            bl = false;
            object2 = null;
        }
        if (!bl && (object = ((RankListFragment)object).b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            bl = false;
            object2 = null;
            r6.f.u((r6.f)object, false, n9, null);
        }
    }

    public v e0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        Object object2 = this.getActivity();
        if (object2 != null) {
            v0 v02 = new v0((y0)object2);
            this.a = object2 = (RankAllViewModel)v02.a(RankAllViewModel.class);
        }
        object = v.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void hideLoading() {
        Object object = (v)this.getMViewBinding();
        if (object != null && (object = ((v)object).c) != null) {
            jg.c.h((View)object);
        }
    }

    public void initView(View object, Bundle object2) {
        int n8;
        Object object3;
        Intrinsics.h(object, "view");
        object = this.getParentFragment();
        int n9 = 0;
        object2 = null;
        if (object != null && (object = ((Fragment)object).getArguments()) != null) {
            object3 = "tabId";
            n8 = ((BaseBundle)object).getInt((String)object3);
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        object3 = HomeTabId.Companion;
        boolean bl = true;
        n8 = ((HomeTabId$a)object3).h((Integer)object, bl) ? 1 : 0;
        object = n8 != 0 ? new RankListFragment$a() : new RankListFragment$b();
        this.b = object;
        object = (v)this.getMViewBinding();
        if (object != null && (object = ((v)object).b) != null) {
            object3 = this.b;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            Context context = ((View)object).getContext();
            object3 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            ((RecyclerView)object).setItemAnimator(null);
            n9 = ((RecyclerView)object).getItemDecorationCount();
            if (n9 == 0) {
                int n10 = 5;
                bl = false;
                context = null;
                float f9 = 16.0f;
                object3 = object2;
                object2 = new f(0.0f, f9, 0.0f, n10, null);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            }
        }
    }

    public final void j0(View view) {
        Intrinsics.h(view, "errorView");
        BaseQuickAdapter baseQuickAdapter = this.b;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.n1(null);
        }
        if ((baseQuickAdapter = this.b) != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public final void k0(RankAllData object) {
        boolean bl;
        int n8;
        Object object2 = this.b;
        if (object2 != null) {
            Collection collection;
            if (object != null) {
                collection = ((RankAllData)object).getSubjects();
            } else {
                n8 = 0;
                collection = null;
            }
            collection = collection;
            ((BaseQuickAdapter)object2).n1(collection);
        }
        object2 = this.c;
        n8 = 1;
        if (object2 == null) {
            float f9;
            int n9;
            Object object3 = this.getContext();
            object2 = new TextView((Context)object3);
            if (object != null) {
                object3 = ((RankAllData)object).getTitle();
            } else {
                n9 = 0;
                object3 = null;
                f9 = 0.0f;
            }
            ((TextView)object2).setText((CharSequence)object3);
            f9 = 12.0f;
            int n10 = a0.a(f9);
            float f10 = 16.0f;
            int n11 = a0.a(f10);
            n9 = a0.a(f9);
            ((TextView)object2).setPadding(n10, n11, n9, 0);
            n9 = 2;
            f9 = 2.8E-45f;
            ((TextView)object2).setTextSize(n9, f10);
            Object object4 = ((View)object2).getContext();
            int n12 = R$color.pair_text_191F2B;
            n10 = androidx.core.content.b.getColor((Context)object4, n12);
            ((TextView)object2).setTextColor(n10);
            ((TextView)object2).setMaxLines(n9);
            n9 = il.a.d();
            ((TextView)object2).setGravity(n9);
            object3 = TextUtils.TruncateAt.END;
            ((TextView)object2).setEllipsize((TextUtils.TruncateAt)((Object)object3));
            object3 = Typeface.create("ans-serif", n8);
            ((TextView)object2).setTypeface((Typeface)object3);
            object3 = this.b;
            if (object3 != null) {
                int n13 = 6;
                n12 = 0;
                f10 = 0.0f;
                n11 = 0;
                object4 = object2;
                BaseQuickAdapter.y((BaseQuickAdapter)object3, (View)object2, 0, 0, n13, null);
            }
            this.c = object2;
        } else if (object2 != null) {
            String string2;
            if (object != null) {
                string2 = ((RankAllData)object).getTitle();
            } else {
                boolean bl2 = false;
                string2 = null;
                float f11 = 0.0f;
            }
            ((TextView)object2).setText(string2);
        }
        if (object != null && (object = ((RankAllData)object).getPager()) != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).z(n8 != 0);
            }
            if ((object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).y(n8 != 0);
            }
        } else {
            object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((r6.f)object, false, n8, null);
            }
        }
        if ((object = (v)this.getMViewBinding()) != null && (object = ((v)object).b) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    public void lazyLoadData() {
        Object object;
        Object object2 = this.b;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            object = new j(this);
            ((r6.f)object2).D((p6.f)object);
        }
        if ((object2 = this.a) != null && (object2 = ((RankAllViewModel)object2).i()) != null) {
            object = new k(this);
            RankListFragment$c rankListFragment$c = new RankListFragment$c((Function1)object);
            ((LiveData)object2).j(this, rankListFragment$c);
        }
    }

    public void startLoading() {
        Object object = (v)this.getMViewBinding();
        if (object != null && (object = ((v)object).c) != null) {
            jg.c.k((View)object);
        }
    }
}

