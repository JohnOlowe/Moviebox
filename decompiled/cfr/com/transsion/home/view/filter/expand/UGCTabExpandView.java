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
import androidx.core.content.b;
import com.tn.lib.view.FlowLayout;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.view.filter.expand.UGCTabExpandView$a;
import gl.l0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import s6.a;
import sl.j;
import sl.k;
import sl.l;
import sl.m;

public final class UGCTabExpandView
extends FrameLayout {
    public static final int $stable;
    public static final UGCTabExpandView$a Companion;
    private l0 a;
    private List b;
    private Map c;
    private Map d;
    private Function1 e;
    private UGCFilterItem f;
    private int g;

    static {
        UGCTabExpandView$a uGCTabExpandView$a;
        Companion = uGCTabExpandView$a = new UGCTabExpandView$a(null);
        $stable = 8;
    }

    public UGCTabExpandView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCTabExpandView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCTabExpandView(Context object, AttributeSet object2, int n8) {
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
        object2 = new k(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public static /* synthetic */ void a(UGCTabExpandView uGCTabExpandView, UGCFilterItem uGCFilterItem, View view) {
        UGCTabExpandView.h(uGCTabExpandView, uGCFilterItem, view);
    }

    public static /* synthetic */ void b(UGCTabExpandView uGCTabExpandView) {
        UGCTabExpandView.j(uGCTabExpandView);
    }

    public static /* synthetic */ void c(UGCTabExpandView uGCTabExpandView, View view) {
        UGCTabExpandView.e(uGCTabExpandView, view);
    }

    public static /* synthetic */ void d(UGCTabExpandView uGCTabExpandView) {
        UGCTabExpandView.k(uGCTabExpandView);
    }

    private static final void e(UGCTabExpandView uGCTabExpandView, View view) {
        view = uGCTabExpandView.a.c;
        boolean bl = view.isSelected() ^ true;
        view.setSelected(bl);
        view = uGCTabExpandView.a.c;
        boolean bl2 = view.isSelected();
        if (bl2) {
            uGCTabExpandView.expand();
        } else {
            uGCTabExpandView.collapse();
        }
    }

    private final View f(UGCFilterItem uGCFilterItem, View view) {
        int n8;
        if (view == null) {
            int n9 = R$layout.adapter_filter_item;
            view = s6.a.a(this, n9);
        }
        Object object = uGCFilterItem.getCategoryId();
        Object object2 = this.f;
        if (object2 != null) {
            object2 = ((UGCFilterItem)object2).getCategoryId();
        } else {
            n8 = 0;
            object2 = null;
        }
        int n10 = Intrinsics.c(object, object2);
        n8 = R$id.filter_item_name;
        object2 = (TextView)view.findViewById(n8);
        String string2 = uGCFilterItem.getNameDesc();
        ((TextView)object2).setText(string2);
        string2 = "getContext(...)";
        if (n10 != 0) {
            n10 = R$drawable.bg_selected_filter_item;
            ((View)object2).setBackgroundResource(n10);
            object = ((View)object2).getContext();
            int n11 = R$color.text_01;
            n10 = androidx.core.content.b.getColor((Context)object, n11);
            ((TextView)object2).setTextColor(n10);
            object = ((View)object2).getContext();
            Intrinsics.g(object, string2);
            object = jg.a.a((Context)object);
        } else {
            n10 = R$color.transparent;
            ((View)object2).setBackgroundResource(n10);
            object = ((View)object2).getContext();
            int n12 = R$color.text_02;
            n10 = androidx.core.content.b.getColor((Context)object, n12);
            ((TextView)object2).setTextColor(n10);
            object = ((View)object2).getContext();
            Intrinsics.g(object, string2);
            object = jg.a.d((Context)object);
        }
        ((TextView)object2).setTypeface((Typeface)object);
        object = new j(this, uGCFilterItem);
        view.setOnClickListener((View.OnClickListener)object);
        return view;
    }

    static /* synthetic */ View g(UGCTabExpandView uGCTabExpandView, UGCFilterItem uGCFilterItem, View view, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            view = null;
        }
        return uGCTabExpandView.f(uGCFilterItem, view);
    }

    private static final void h(UGCTabExpandView object, UGCFilterItem object2, View object3) {
        ((UGCTabExpandView)object).m((UGCFilterItem)object2);
        object3 = ((UGCTabExpandView)object).b;
        ((UGCTabExpandView)object).l((List)object3);
        object = ((UGCTabExpandView)object).e;
        if (object != null) {
            object.invoke(object2);
        }
        object = lg.a.a;
        object3 = ((UGCFilterItem)object2).getCategoryId();
        object2 = ((UGCFilterItem)object2).getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("item clicked: id=");
        stringBuilder.append((String)object3);
        stringBuilder.append(", name=");
        stringBuilder.append((String)object2);
        object2 = stringBuilder.toString();
        ((a$a)object).c("UGCTabExpandView", (String)object2, false);
    }

    private final void i() {
        FlowLayout flowLayout = this.a.b;
        m m8 = new m(this);
        flowLayout.post(m8);
    }

    private static final void j(UGCTabExpandView view) {
        int n8;
        Object object = view.a.b;
        int n9 = ((FlowLayout)object).getRowsCount();
        String string2 = null;
        int n10 = 0;
        UGCFilterItem uGCFilterItem = null;
        for (n8 = 0; n8 < n9; ++n8) {
            ArrayList<UGCFilterItem> arrayList = new ArrayList<UGCFilterItem>();
            Object object2 = view.a.b;
            int n11 = ((FlowLayout)object2).getCountInRow(n8);
            Map map2 = null;
            for (int i8 = 0; i8 < n11; ++i8) {
                Object object3 = view.b;
                int n12 = n10 + 1;
                uGCFilterItem = (UGCFilterItem)object3.get(n10);
                object3 = view.d;
                String string3 = uGCFilterItem.getCategoryId();
                if (string3 == null) {
                    string3 = "";
                }
                Integer n13 = n8;
                object3.put(string3, n13);
                arrayList.add(uGCFilterItem);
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

    private static final void k(UGCTabExpandView uGCTabExpandView) {
        Object object = uGCTabExpandView.d;
        Object object2 = uGCTabExpandView.f;
        object2 = object2 != null ? ((UGCFilterItem)object2).getCategoryId() : null;
        object = (Integer)object.get(object2);
        object2 = uGCTabExpandView.c;
        if ((object = (List)object2.get(object)) == null) {
            object = uGCTabExpandView.b;
        }
        uGCTabExpandView.l((List)object);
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
                    UGCFilterItem uGCFilterItem = (UGCFilterItem)object.get(n8);
                    this.f(uGCFilterItem, view2);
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
                object2 = (UGCFilterItem)object2;
                FlowLayout flowLayout = this.a.b;
                view = flowLayout.getChildAt(n8);
                if (view != null) {
                    this.f((UGCFilterItem)object2, view);
                } else {
                    view = this.a.b;
                    int n12 = 2;
                    object2 = UGCTabExpandView.g(this, (UGCFilterItem)object2, null, n12, null);
                    ((ViewGroup)view).addView((View)object2);
                }
                n8 = n10;
            }
        }
    }

    private final void m(UGCFilterItem uGCFilterItem) {
        this.f = uGCFilterItem;
    }

    public static /* synthetic */ void updateData$default(UGCTabExpandView uGCTabExpandView, List list2, String string2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        uGCTabExpandView.updateData(list2, string2);
    }

    public final void collapse() {
        this.a.b.setMaxRows(1);
        ((View)this.a.c).setSelected(false);
        FlowLayout flowLayout = this.a.b;
        l l8 = new l(this);
        flowLayout.post(l8);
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

    public final UGCFilterItem getSelectedItem() {
        return this.f;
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

    public final void updateData(List object, String string2) {
        boolean bl;
        Object object2;
        Intrinsics.h(object, "list");
        this.b = object;
        this.c.clear();
        Object object3 = this.d;
        object3.clear();
        if (string2 != null) {
            block4: {
                boolean bl2;
                object3 = ((Iterable)this.b).iterator();
                while (bl2 = object3.hasNext()) {
                    object2 = object3.next();
                    Object object4 = object2;
                    object4 = ((UGCFilterItem)object2).getCategoryId();
                    boolean bl3 = Intrinsics.c(object4, string2);
                    if (!bl3) continue;
                    break block4;
                }
                bl2 = false;
                object2 = null;
            }
            object2 = (UGCFilterItem)object2;
            if (object2 != null) {
                this.f = object2;
            }
        }
        if ((object3 = this.f) == null && !(bl = (object3 = (Collection)this.b).isEmpty())) {
            this.f = object3 = (UGCFilterItem)CollectionsKt.i0(this.b);
        }
        this.l((List)object);
        this.i();
        object3 = lg.a.a;
        int n8 = object.size();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("updateData: size=");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append(", selectedId=");
        ((StringBuilder)object2).append(string2);
        object = ((StringBuilder)object2).toString();
        ((a$a)object3).c("UGCTabExpandView", (String)object, false);
    }
}

