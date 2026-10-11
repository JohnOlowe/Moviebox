/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import bu.a;
import bu.b;
import bu.c;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.d;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.mb.config.download.UserPreferOption;
import com.transsion.startup.StartupManager;
import com.transsion.subroom.R$drawable;
import com.transsion.subroom.R$id;
import com.transsion.subroom.R$string;
import com.transsion.subroom.fragment.UserPreferFragment$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import uh.b$a;

public final class UserPreferFragment
extends BaseFragment
implements View.OnClickListener {
    private final String a;
    private com.transsion.subroom.adapter.a b;
    private List c;
    private Function1 d;
    private ViewGroup e;
    private View f;
    private boolean g;
    private TextView h;
    private ProgressBar i;
    private RecyclerView j;
    private TextView k;
    private ProgressBar l;

    public UserPreferFragment() {
        this.a = "UserPrefer-tag";
        Object object = new ArrayList();
        this.c = object;
        this.d = object = new a();
    }

    public static /* synthetic */ void a0(UserPreferFragment userPreferFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UserPreferFragment.g0(userPreferFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit b0(boolean bl) {
        return UserPreferFragment.h0(bl);
    }

    public static /* synthetic */ Unit c0(UserPreferFragment userPreferFragment, boolean bl) {
        return UserPreferFragment.j0(userPreferFragment, bl);
    }

    private final void e0(View view) {
    }

    private final void f0(ViewGroup viewGroup) {
        Object object;
        int n8;
        int n9 = 0;
        Object object2 = null;
        if (viewGroup != null) {
            n8 = R$id.tv_skip;
            object = (TextView)viewGroup.findViewById(n8);
        } else {
            n8 = 0;
            object = null;
        }
        this.h = object;
        if (viewGroup != null) {
            n8 = R$id.pb_skip;
            object = (ProgressBar)viewGroup.findViewById(n8);
        } else {
            n8 = 0;
            object = null;
        }
        this.i = object;
        if (viewGroup != null) {
            n8 = R$id.recycler_view;
            object = (RecyclerView)viewGroup.findViewById(n8);
        } else {
            n8 = 0;
            object = null;
        }
        this.j = object;
        if (viewGroup != null) {
            n8 = R$id.tv_submit;
            object = (TextView)viewGroup.findViewById(n8);
        } else {
            n8 = 0;
            object = null;
        }
        this.k = object;
        if (viewGroup != null) {
            n9 = R$id.load_view;
            object2 = (ProgressBar)viewGroup.findViewById(n9);
        }
        this.l = object2;
        object2 = this.h;
        if (object2 != null) {
            ((View)object2).setOnClickListener(this);
        }
        if ((object2 = this.k) != null) {
            ((View)object2).setOnClickListener(this);
        }
        object2 = this.k;
        n8 = 1;
        if (object2 != null) {
            ((TextView)object2).setSelected(n8 != 0);
        }
        Object object3 = new ArrayList();
        object2 = new com.transsion.subroom.adapter.a((List)object3);
        object3 = new c(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object3);
        object3 = new UserPreferFragment$a();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object3);
        this.b = object2;
        object2 = this.j;
        if (object2 != null) {
            Context context = ((View)object2).getContext();
            object3 = new FlexboxLayoutManager(context);
            context = null;
            ((FlexboxLayoutManager)object3).c0(0);
            ((FlexboxLayoutManager)object3).d0(n8);
            ((FlexboxLayoutManager)object3).e0(0);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            object3 = ((View)object2).getContext();
            object = new d((Context)object3);
            int n10 = 3;
            ((d)object).l(n10);
            object3 = Utils.a();
            int n11 = R$drawable.space_user_perfer_decoration;
            object3 = androidx.core.content.b.getDrawable((Context)object3, n11);
            ((d)object).i((Drawable)object3);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
            object = this.b;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        this.e0(viewGroup);
    }

    private static final void g0(UserPreferFragment object, BaseQuickAdapter object2, View view, int n8) {
        Intrinsics.h(object2, "adapter");
        Object object3 = "view";
        Intrinsics.h(view, (String)object3);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        String string2 = "null cannot be cast to non-null type com.transsion.mb.config.download.UserPreferOption";
        Intrinsics.f(object2, string2);
        object2 = (UserPreferOption)object2;
        n8 = view.isSelected() ? 1 : 0;
        if (n8 != 0) {
            object3 = ((UserPreferFragment)object).c;
            object3.remove(object2);
            boolean bl = n8 ^ 1;
            view.setSelected(bl);
        } else {
            int n9;
            object3 = ((UserPreferFragment)object).c;
            int n10 = object3.size();
            if (n10 >= (n9 = 5)) {
                object2 = uh.b.a;
                int n11 = R$string.choose_up_to_5;
                ((b$a)object2).d(n11);
            } else {
                object3 = ((UserPreferFragment)object).c;
                object3.add(object2);
                boolean bl = n8 ^ 1;
                view.setSelected(bl);
            }
        }
        object2 = ((UserPreferFragment)object).k;
        if (object2 != null) {
            object = ((UserPreferFragment)object).c;
            boolean bl = object.isEmpty();
            ((TextView)object2).setSelected(bl);
        }
    }

    private static final Unit h0(boolean bl) {
        return Unit.a;
    }

    private final void i0() {
        Object object;
        boolean bl;
        Object object2;
        Object object3 = this.k;
        if (object3 != null) {
            object2 = null;
            ((View)object3).setClickable(false);
        }
        if ((object3 = this.k) != null) {
            object2 = "";
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object3 = this.l) != null) {
            jg.c.k((View)object3);
        }
        object3 = new ArrayList();
        object2 = ((Iterable)this.c).iterator();
        while (bl = object2.hasNext()) {
            object = ((UserPreferOption)object2.next()).getId();
            if (object == null) continue;
            object3.add(object);
        }
        object2 = StartupManager.g.a();
        object = new b(this);
        ((StartupManager)object2).p0((List)object3, (Function1)object);
        object3 = this.d;
        object2 = Boolean.FALSE;
        object3.invoke(object2);
    }

    private static final Unit j0(UserPreferFragment object, boolean bl) {
        a$a a$a = lg.a.a;
        String string2 = ((UserPreferFragment)object).a;
        object = new StringBuilder();
        ((StringBuilder)object).append("submit success result = ");
        ((StringBuilder)object).append(bl);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        return Unit.a;
    }

    public au.d d0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = au.d.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View view, Bundle object) {
        Intrinsics.h(view, "view");
        object = view;
        this.e = object = (ViewGroup)view;
        object = this.f;
        if (object != null) {
            Object object2 = lg.a.a;
            int n8 = 4;
            String string2 = "userPrefer";
            String string3 = "userprefer, xml inflate before viewCreated";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.e;
            if (object != null) {
                int n9 = -1;
                object2 = new ViewGroup.LayoutParams(n9, n9);
                ((ViewGroup)object).addView(view, (ViewGroup.LayoutParams)object2);
            }
            view = this.e;
            this.f0((ViewGroup)view);
        } else {
            boolean bl;
            this.g = bl = true;
        }
    }

    public void lazyLoadData() {
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("UserPrefer", false, 2, null);
        return b9;
    }

    public void onClick(View object) {
        int n8;
        int n9;
        if (object != null) {
            n9 = ((View)object).getId();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        int n10 = R$id.tv_skip;
        if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
            object = this.d;
            Boolean bl = Boolean.TRUE;
            object.invoke(bl);
            object = this.i;
            if (object != null) {
                jg.c.k((View)object);
            }
            if ((object = this.h) != null) {
                jg.c.h((View)object);
            }
        } else {
            n10 = R$id.tv_submit;
            if (object != null && (n9 = ((Integer)object).intValue()) == n10) {
                object = this.c;
                n9 = object.isEmpty() ? 1 : 0;
                if (n9 != 0) {
                    object = uh.b.a;
                    n10 = R$string.choose_at_least_one;
                    ((b$a)object).d(n10);
                    return;
                }
                object = m.a;
                n9 = ((m)object).e() ? 1 : 0;
                if (n9 == 0) {
                    object = uh.b.a;
                    n10 = com.tn.lib.widget.R$string.no_network_toast;
                    ((b$a)object).d(n10);
                    return;
                }
                this.i0();
            }
        }
    }
}

