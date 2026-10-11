/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.expand;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tn.lib.view.FlowLayout;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import gl.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import s6.a;
import sl.b;
import sl.c;
import sl.d;
import sl.e;

public final class TabExpandView
extends FrameLayout {
    public static final int $stable = 8;
    private l0 a;
    private List b;
    private Map c;
    private Map d;
    private Function1 e;
    private tl.a f;
    private int g;

    public TabExpandView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public TabExpandView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public TabExpandView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = l0.c(LayoutInflater.from(this.getContext()), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        object = new ArrayList();
        this.b = object;
        super();
        this.c = object;
        super();
        this.d = object;
        this.g = -1;
        object = this.a.c;
        object2 = new c(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public static /* synthetic */ void a(TabExpandView tabExpandView) {
        TabExpandView.j(tabExpandView);
    }

    public static /* synthetic */ void b(TabExpandView tabExpandView, tl.a a9, View view, View view2) {
        TabExpandView.h(tabExpandView, a9, view, view2);
    }

    public static /* synthetic */ void c(TabExpandView tabExpandView, View view) {
        TabExpandView.e(tabExpandView, view);
    }

    public static /* synthetic */ void d(TabExpandView tabExpandView) {
        TabExpandView.k(tabExpandView);
    }

    private static final void e(TabExpandView tabExpandView, View view) {
        view = tabExpandView.a.c;
        boolean bl = view.isSelected() ^ true;
        view.setSelected(bl);
        view = tabExpandView.a.c;
        boolean bl2 = view.isSelected();
        if (bl2) {
            tabExpandView.expand();
        } else {
            tabExpandView.collapse();
        }
    }

    private final View f(tl.a a9, View view) {
        if (view == null) {
            int n8 = R$layout.adapter_filter_item;
            view = s6.a.a(this, n8);
        }
        int n9 = R$id.filter_item_name;
        Object object = (TextView)view.findViewById(n9);
        Object object2 = a9.a();
        ((TextView)object).setText((CharSequence)object2);
        int n10 = a9.d();
        if (n10 != 0) {
            this.f = a9;
            n10 = R$drawable.bg_selected_filter_item;
            ((View)object).setBackgroundResource(n10);
            object2 = ((View)object).getContext();
            int n11 = R$color.text_01;
            n10 = androidx.core.content.b.getColor((Context)object2, n11);
            ((TextView)object).setTextColor(n10);
            n10 = 1;
            object2 = Typeface.defaultFromStyle(n10);
        } else {
            n10 = R$color.transparent;
            ((View)object).setBackgroundResource(n10);
            object2 = ((View)object).getContext();
            int n12 = R$color.text_02;
            n10 = androidx.core.content.b.getColor((Context)object2, n12);
            ((TextView)object).setTextColor(n10);
            n10 = 0;
            object2 = Typeface.defaultFromStyle(0);
        }
        ((TextView)object).setTypeface((Typeface)object2);
        object = new e(this, a9, view);
        view.setOnClickListener((View.OnClickListener)object);
        return view;
    }

    static /* synthetic */ View g(TabExpandView tabExpandView, tl.a a9, View view, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            view = null;
        }
        return tabExpandView.f(a9, view);
    }

    private static final void h(TabExpandView object, tl.a a9, View view, View view2) {
        ((TabExpandView)object).m(a9);
        ((TabExpandView)object).f(a9, view);
        object = ((TabExpandView)object).e;
        if (object != null) {
            object.invoke(a9);
        }
    }

    private final void i() {
        FlowLayout flowLayout = this.a.b;
        b b9 = new b(this);
        flowLayout.post(b9);
    }

    private static final void j(TabExpandView view) {
        int n8;
        Object object = view.a.b;
        int n9 = ((FlowLayout)object).getRowsCount();
        String string2 = null;
        int n10 = 0;
        tl.a a9 = null;
        for (n8 = 0; n8 < n9; ++n8) {
            ArrayList<tl.a> arrayList = new ArrayList<tl.a>();
            Object object2 = view.a.b;
            int n11 = ((FlowLayout)object2).getCountInRow(n8);
            Map map2 = null;
            for (int i8 = 0; i8 < n11; ++i8) {
                Object object3 = view.b;
                int n12 = n10 + 1;
                a9 = (tl.a)object3.get(n10);
                object3 = n8;
                Map map3 = view.d;
                String string3 = a9.c();
                map3.put(string3, object3);
                arrayList.add(a9);
                n10 = n12;
            }
            object2 = n8;
            map2 = view.c;
            map2.put(object2, arrayList);
        }
        object = view.c;
        n9 = object.size();
        string2 = "tvExpand";
        n8 = 1;
        if (n9 > n8) {
            view = view.a.c;
            Intrinsics.g(view, string2);
            jg.c.k(view);
        } else {
            view = view.a.c;
            Intrinsics.g(view, string2);
            jg.c.h(view);
        }
    }

    private static final void k(TabExpandView tabExpandView) {
        Object object = tabExpandView.d;
        Object object2 = tabExpandView.f;
        object2 = object2 != null ? ((tl.a)object2).c() : null;
        object = (Integer)object.get(object2);
        object2 = tabExpandView.c;
        if ((object = (List)object2.get(object)) == null) {
            object = tabExpandView.b;
        }
        tabExpandView.l((List)object);
    }

    private final void l(List object) {
        int n8;
        Object object2 = this.a.b;
        int n9 = ((ViewGroup)object2).getChildCount();
        int n10 = object.size();
        View view = null;
        if (n10 <= n9) {
            for (n8 = 0; n8 < n9; ++n8) {
                View view2 = this.a.b.getChildAt(n8);
                int n11 = object.size();
                if (n8 < n11) {
                    Intrinsics.e(view2);
                    jg.c.k(view2);
                    tl.a a9 = (tl.a)object.get(n8);
                    this.f(a9, view2);
                    continue;
                }
                Intrinsics.e(view2);
                jg.c.g(view2);
            }
        } else {
            object2 = this.a.b;
            ((ViewGroup)object2).removeAllViews();
            object = ((Iterable)object).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = object.next();
                n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object2 = (tl.a)object2;
                FlowLayout flowLayout = this.a.b;
                view = flowLayout.getChildAt(n8);
                if (view != null) {
                    this.f((tl.a)object2, view);
                } else {
                    view = this.a.b;
                    int n12 = 2;
                    object2 = TabExpandView.g(this, (tl.a)object2, null, n12, null);
                    ((ViewGroup)view).addView((View)object2);
                }
                n8 = n10;
            }
        }
    }

    private final void m(tl.a a9) {
        boolean bl;
        Iterator iterator = ((Iterable)this.b).iterator();
        while (bl = iterator.hasNext()) {
            tl.a a10 = (tl.a)iterator.next();
            boolean bl2 = Intrinsics.c(a10, a9);
            a10.e(bl2);
        }
        this.f = a9;
    }

    public final void collapse() {
        this.a.b.setMaxRows(1);
        ((View)this.a.c).setSelected(false);
        FlowLayout flowLayout = this.a.b;
        d d9 = new d(this);
        flowLayout.post(d9);
    }

    public final void enableExpand(boolean bl) {
        ((View)this.a.c).setEnabled(bl);
    }

    public final void expand() {
        this.a.b.setMaxRows(-1 >>> 1);
        ((View)this.a.c).setSelected(true);
        List list2 = this.b;
        this.l(list2);
    }

    public final l0 getBinding() {
        return this.a;
    }

    public final int getInParentIndex() {
        return this.g;
    }

    public final void setBinding(l0 l02) {
        Intrinsics.h(l02, "<set-?>");
        this.a = l02;
    }

    public final void setInParentIndex(int n8) {
        this.g = n8;
    }

    public final void setOnItemClickListener(Function1 function1) {
        Intrinsics.h(function1, "onItemClickListener");
        this.e = function1;
    }

    public final void updateData(List list2) {
        Intrinsics.h(list2, "list");
        this.b = list2;
        this.c.clear();
        this.d.clear();
        this.l(list2);
        this.i();
    }
}

