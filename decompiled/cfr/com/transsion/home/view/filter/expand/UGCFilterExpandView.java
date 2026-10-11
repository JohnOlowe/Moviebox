/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.expand;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.b0;
import com.tn.lib.widget.R$string;
import com.transsion.home.bean.ugc.UGCFilterGrade;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.view.filter.expand.UGCFilterExpandView$a;
import com.transsion.home.view.filter.expand.UGCTabExpandView;
import com.transsion.home.viewmodel.UGCFilterViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import sl.f;
import sl.g;
import sl.h;
import sl.i;

public final class UGCFilterExpandView
extends LinearLayoutCompat {
    public static final int $stable;
    public static final UGCFilterExpandView$a Companion;
    private boolean a;
    private UGCFilterViewModel b;
    private final Map c;
    private final Map d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private List j;
    private Function4 k;

    static {
        UGCFilterExpandView$a uGCFilterExpandView$a;
        Companion = uGCFilterExpandView$a = new UGCFilterExpandView$a(null);
        $stable = 8;
    }

    public UGCFilterExpandView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        object = new LinkedHashMap();
        this.c = object;
        object = new LinkedHashMap();
        this.d = object;
        this.e = "4";
        this.j = object = CollectionsKt.l();
        this.setOrientation(1);
    }

    public UGCFilterExpandView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)object, attributeSet);
        object = new LinkedHashMap();
        this.c = object;
        object = new LinkedHashMap();
        this.d = object;
        this.e = "4";
        this.j = object = CollectionsKt.l();
        this.setOrientation(1);
    }

    public UGCFilterExpandView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)object, attributeSet, n8);
        object = new LinkedHashMap();
        this.c = object;
        object = new LinkedHashMap();
        this.d = object;
        this.e = "4";
        this.j = object = CollectionsKt.l();
        this.setOrientation(1);
    }

    public static /* synthetic */ Unit d(UGCFilterExpandView uGCFilterExpandView, UGCFilterItem uGCFilterItem) {
        return UGCFilterExpandView.i(uGCFilterExpandView, uGCFilterItem);
    }

    public static /* synthetic */ Unit e(UGCFilterExpandView uGCFilterExpandView, UGCFilterItem uGCFilterItem) {
        return UGCFilterExpandView.k(uGCFilterExpandView, uGCFilterItem);
    }

    public static /* synthetic */ Unit f(UGCFilterExpandView uGCFilterExpandView, UGCTabExpandView uGCTabExpandView, UGCFilterItem uGCFilterItem) {
        return UGCFilterExpandView.m(uGCFilterExpandView, uGCTabExpandView, uGCFilterItem);
    }

    public static /* synthetic */ Unit g(UGCFilterExpandView uGCFilterExpandView, UGCFilterItem uGCFilterItem) {
        return UGCFilterExpandView.o(uGCFilterExpandView, uGCFilterItem);
    }

    private final void h(int n8) {
        Object object;
        Object object2 = this.j;
        boolean bl = object2.isEmpty();
        if (bl) {
            lg.a.a.x("UGCFilterExpandView", "createGradeTab: grades is empty", false);
            return;
        }
        object2 = this.j;
        int n9 = CollectionsKt.v((Iterable)object2, 10);
        Object object3 = new ArrayList(n9);
        object2 = object2.iterator();
        while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            object = (UGCFilterGrade)object2.next();
            String string2 = ((UGCFilterGrade)object).getGrade();
            String string3 = ((UGCFilterGrade)object).getDescName();
            String string4 = ((UGCFilterGrade)object).getDescName();
            Boolean bl2 = Boolean.FALSE;
            UGCFilterItem uGCFilterItem = new UGCFilterItem(string2, string3, null, string4, bl2);
            object3.add(uGCFilterItem);
        }
        object2 = this.v((List)object3, "");
        object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object3 = new UGCTabExpandView((Context)object);
        object2 = CollectionsKt.U0((Collection)object2);
        object = this.i;
        ((UGCTabExpandView)object3).updateData((List)object2, (String)object);
        ((UGCTabExpandView)object3).collapse();
        ((UGCTabExpandView)object3).setInParentIndex(n8);
        ((View)object3).setTag("grade_tab");
        h h9 = new h(this);
        ((UGCTabExpandView)object3).setOnItemClickListener(h9);
        n8 = this.getChildCount();
        this.addView((View)object3, n8);
    }

    private static final Unit i(UGCFilterExpandView object, UGCFilterItem uGCFilterItem) {
        Intrinsics.h(uGCFilterItem, "item");
        Object object2 = lg.a.a;
        String string2 = uGCFilterItem.getCategoryId();
        String string3 = uGCFilterItem.getName();
        CharSequence charSequence = new StringBuilder();
        String string4 = "grade selected: id=";
        charSequence.append(string4);
        charSequence.append(string2);
        charSequence.append(", name=");
        charSequence.append(string3);
        string2 = charSequence.toString();
        string3 = null;
        charSequence = "UGCFilterExpandView";
        ((a$a)object2).c((String)charSequence, string2, false);
        boolean bl = ((UGCFilterExpandView)object).p(uGCFilterItem);
        if (bl) {
            bl = false;
            ((UGCFilterExpandView)object).i = null;
            ((UGCFilterExpandView)object).collapseAll();
            object2 = ((UGCFilterExpandView)object).k;
            if (object2 != null) {
                string2 = ((UGCFilterExpandView)object).f;
                string3 = ((UGCFilterExpandView)object).g;
                charSequence = ((UGCFilterExpandView)object).h;
                string4 = ((UGCFilterExpandView)object).i;
                object2.invoke(string2, string3, charSequence, string4);
            }
            if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
                ((b0)object).q(uGCFilterItem);
            }
            return Unit.a;
        }
        ((UGCFilterExpandView)object).i = object2 = uGCFilterItem.getCategoryId();
        ((UGCFilterExpandView)object).collapseAll();
        object2 = ((UGCFilterExpandView)object).k;
        if (object2 != null) {
            string2 = ((UGCFilterExpandView)object).f;
            string3 = ((UGCFilterExpandView)object).g;
            charSequence = ((UGCFilterExpandView)object).h;
            string4 = ((UGCFilterExpandView)object).i;
            object2.invoke(string2, string3, charSequence, string4);
        }
        if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
            ((b0)object).q(uGCFilterItem);
        }
        return Unit.a;
    }

    private final void j(List list2) {
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        UGCTabExpandView uGCTabExpandView = new UGCTabExpandView((Context)object);
        list2 = CollectionsKt.U0(list2);
        object = this.f;
        uGCTabExpandView.updateData(list2, (String)object);
        uGCTabExpandView.collapse();
        uGCTabExpandView.setInParentIndex(0);
        object = new g(this);
        uGCTabExpandView.setOnItemClickListener((Function1)object);
        this.addView((View)uGCTabExpandView, 0);
    }

    private static final Unit k(UGCFilterExpandView object, UGCFilterItem uGCFilterItem) {
        Intrinsics.h(uGCFilterItem, "item");
        Object object2 = lg.a.a;
        Object object3 = uGCFilterItem.getCategoryId();
        String string2 = uGCFilterItem.getName();
        CharSequence charSequence = new StringBuilder();
        String string3 = "level2 selected: id=";
        charSequence.append(string3);
        charSequence.append((String)object3);
        charSequence.append(", name=");
        charSequence.append(string2);
        object3 = charSequence.toString();
        string2 = "UGCFilterExpandView";
        charSequence = null;
        ((a$a)object2).c(string2, (String)object3, false);
        boolean n8 = super.p(uGCFilterItem);
        boolean bl = false;
        object3 = null;
        if (n8) {
            ((UGCFilterExpandView)object).f = null;
            ((UGCFilterExpandView)object).g = null;
            ((UGCFilterExpandView)object).h = null;
            ((UGCFilterExpandView)object).i = null;
            super.t();
            object2 = ((UGCFilterExpandView)object).k;
            if (object2 != null) {
                object3 = ((UGCFilterExpandView)object).f;
                string2 = ((UGCFilterExpandView)object).g;
                string3 = ((UGCFilterExpandView)object).h;
                String string4 = ((UGCFilterExpandView)object).i;
                object2.invoke(object3, string2, string3, string4);
            }
            if ((object2 = ((UGCFilterExpandView)object).b) != null && (object2 = ((UGCFilterViewModel)object2).l()) != null) {
                ((b0)object2).q(uGCFilterItem);
            }
            ((UGCFilterExpandView)object).expandFilter(0);
            return Unit.a;
        }
        ((UGCFilterExpandView)object).f = object2 = uGCFilterItem.getCategoryId();
        ((UGCFilterExpandView)object).g = null;
        ((UGCFilterExpandView)object).h = null;
        ((UGCFilterExpandView)object).i = null;
        super.t();
        object2 = ((UGCFilterExpandView)object).c;
        object3 = uGCFilterItem.getCategoryId();
        object2 = (List)object2.get(object3);
        if (object2 == null) {
            object2 = CollectionsKt.l();
        }
        object3 = object2;
        object3 = (Collection)object2;
        bl = object3.isEmpty();
        if (!bl) {
            object3 = uGCFilterItem.getCategoryId();
            if (object3 == null) {
                object3 = ((UGCFilterExpandView)object).e;
            }
            object2 = super.v((List)object2, (String)object3);
            super.l((List)object2);
            int n9 = 1;
            ((UGCFilterExpandView)object).expandFilter(n9);
        }
        super.r();
        object2 = ((UGCFilterExpandView)object).k;
        if (object2 != null) {
            object3 = ((UGCFilterExpandView)object).f;
            string2 = ((UGCFilterExpandView)object).g;
            charSequence = ((UGCFilterExpandView)object).h;
            string3 = ((UGCFilterExpandView)object).i;
            object2.invoke(object3, string2, charSequence, string3);
        }
        if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
            ((b0)object).q(uGCFilterItem);
        }
        return Unit.a;
    }

    private final void l(List list2) {
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        UGCTabExpandView uGCTabExpandView = new UGCTabExpandView((Context)object);
        list2 = CollectionsKt.U0(list2);
        object = this.g;
        uGCTabExpandView.updateData(list2, (String)object);
        uGCTabExpandView.collapse();
        int n8 = 1;
        uGCTabExpandView.setInParentIndex(n8);
        object = new f(this, uGCTabExpandView);
        uGCTabExpandView.setOnItemClickListener((Function1)object);
        this.addView((View)uGCTabExpandView, n8);
    }

    private static final Unit m(UGCFilterExpandView object, UGCTabExpandView object2, UGCFilterItem uGCFilterItem) {
        Intrinsics.h(uGCFilterItem, "item");
        Object object3 = lg.a.a;
        Object object4 = uGCFilterItem.getCategoryId();
        Object object5 = uGCFilterItem.getName();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("level3 selected: id=");
        charSequence.append((String)object4);
        charSequence.append(", name=");
        charSequence.append((String)object5);
        object4 = charSequence.toString();
        boolean bl = false;
        charSequence = null;
        ((a$a)object3).c("UGCFilterExpandView", (String)object4, false);
        boolean n8 = super.p(uGCFilterItem);
        int n9 = 2;
        object5 = "";
        Object object6 = null;
        if (n8) {
            Object object7;
            Collection collection;
            boolean bl2;
            ((UGCFilterExpandView)object).g = null;
            ((UGCFilterExpandView)object).h = null;
            ((UGCFilterExpandView)object).i = null;
            super.s();
            super.u();
            object3 = ((UGCFilterExpandView)object).c;
            Object object8 = ((UGCFilterExpandView)object).f;
            object3 = (List)object3.get(object8);
            if (object3 == null) {
                object3 = CollectionsKt.l();
            }
            object8 = new ArrayList();
            object3 = ((Iterable)object3).iterator();
            while (bl2 = object3.hasNext()) {
                collection = (UGCFilterItem)object3.next();
                object7 = ((UGCFilterExpandView)object).c;
                if ((collection = ((UGCFilterItem)((Object)collection)).getCategoryId()) == null) {
                    collection = object5;
                }
                if ((collection = (List)object7.get(collection)) == null) {
                    collection = CollectionsKt.l();
                }
                collection = collection;
                object8.addAll(collection);
            }
            object3 = new HashSet();
            object5 = new ArrayList();
            object8 = object8.iterator();
            while (bl2 = object8.hasNext()) {
                collection = object8.next();
                object7 = collection;
                object7 = ((UGCFilterItem)((Object)collection)).getCategoryId();
                boolean bl3 = ((HashSet)object3).add(object7);
                if (!bl3) continue;
                ((ArrayList)object5).add(collection);
            }
            boolean bl4 = object5.isEmpty();
            if (!bl4) {
                object3 = ((UGCFilterExpandView)object).f;
                if (object3 == null) {
                    object3 = ((UGCFilterExpandView)object).e;
                }
                object3 = super.v((List)object5, (String)object3);
                super.n((List)object3);
                ((UGCFilterExpandView)object).expandFilter(n9);
                object3 = ((UGCFilterExpandView)object).f;
                if (object3 != null) {
                    object4 = ((UGCFilterExpandView)object).d;
                    object6 = object3 = object4.get(object3);
                    object6 = (UGCFilterItem)object3;
                }
                if (object6 != null) {
                    object3 = ((UGCFilterItem)object6).getWithGrade();
                    object4 = Boolean.TRUE;
                    bl = Intrinsics.c(object3, object4);
                }
                if (bl) {
                    int n10 = ((ViewGroup)object2).getChildCount();
                    super.h(n10);
                }
            } else {
                int n11 = 1;
                ((UGCFilterExpandView)object).expandFilter(n11);
                object3 = ((UGCFilterExpandView)object).f;
                if (object3 != null) {
                    object4 = ((UGCFilterExpandView)object).d;
                    object6 = object3 = object4.get(object3);
                    object6 = (UGCFilterItem)object3;
                }
                if (object6 != null) {
                    object3 = ((UGCFilterItem)object6).getWithGrade();
                    object4 = Boolean.TRUE;
                    bl = Intrinsics.c(object3, object4);
                }
                if (bl) {
                    int n12 = ((ViewGroup)object2).getChildCount();
                    super.h(n12);
                }
            }
            if ((object2 = ((UGCFilterExpandView)object).k) != null) {
                object3 = ((UGCFilterExpandView)object).f;
                object4 = ((UGCFilterExpandView)object).g;
                object5 = ((UGCFilterExpandView)object).h;
                charSequence = ((UGCFilterExpandView)object).i;
                object2.invoke(object3, object4, object5, charSequence);
            }
            if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
                ((b0)object).q(uGCFilterItem);
            }
            return Unit.a;
        }
        ((UGCFilterExpandView)object).g = object2 = uGCFilterItem.getCategoryId();
        ((UGCFilterExpandView)object).h = null;
        ((UGCFilterExpandView)object).i = null;
        super.u();
        object2 = ((UGCFilterExpandView)object).c;
        object3 = uGCFilterItem.getCategoryId();
        object2 = (List)object2.get(object3);
        if (object2 == null) {
            object2 = CollectionsKt.l();
        }
        object3 = object2;
        object3 = (Collection)object2;
        boolean bl5 = object3.isEmpty();
        if (!bl5) {
            object3 = uGCFilterItem.getCategoryId();
            if (object3 != null) {
                object5 = object3;
            }
            object2 = super.v((List)object2, (String)object5);
            super.n((List)object2);
            ((UGCFilterExpandView)object).expandFilter(n9);
        }
        super.r();
        object2 = ((UGCFilterExpandView)object).k;
        if (object2 != null) {
            object3 = ((UGCFilterExpandView)object).f;
            object4 = ((UGCFilterExpandView)object).g;
            object5 = ((UGCFilterExpandView)object).h;
            charSequence = ((UGCFilterExpandView)object).i;
            object2.invoke(object3, object4, object5, charSequence);
        }
        if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
            ((b0)object).q(uGCFilterItem);
        }
        return Unit.a;
    }

    private final void n(List list2) {
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        UGCTabExpandView uGCTabExpandView = new UGCTabExpandView((Context)object);
        list2 = CollectionsKt.U0(list2);
        object = this.h;
        uGCTabExpandView.updateData(list2, (String)object);
        uGCTabExpandView.collapse();
        int n8 = 2;
        uGCTabExpandView.setInParentIndex(n8);
        object = new i(this);
        uGCTabExpandView.setOnItemClickListener((Function1)object);
        this.addView((View)uGCTabExpandView, n8);
    }

    private static final Unit o(UGCFilterExpandView object, UGCFilterItem uGCFilterItem) {
        Intrinsics.h(uGCFilterItem, "item");
        Object object2 = lg.a.a;
        String string2 = uGCFilterItem.getCategoryId();
        String string3 = uGCFilterItem.getName();
        CharSequence charSequence = new StringBuilder();
        String string4 = "level4 selected: id=";
        charSequence.append(string4);
        charSequence.append(string2);
        charSequence.append(", name=");
        charSequence.append(string3);
        string2 = charSequence.toString();
        string3 = null;
        charSequence = "UGCFilterExpandView";
        ((a$a)object2).c((String)charSequence, string2, false);
        boolean bl = ((UGCFilterExpandView)object).p(uGCFilterItem);
        if (bl) {
            bl = false;
            ((UGCFilterExpandView)object).h = null;
            ((UGCFilterExpandView)object).i = null;
            ((UGCFilterExpandView)object).collapseAll();
            ((UGCFilterExpandView)object).r();
            object2 = ((UGCFilterExpandView)object).k;
            if (object2 != null) {
                string2 = ((UGCFilterExpandView)object).f;
                string3 = ((UGCFilterExpandView)object).g;
                charSequence = ((UGCFilterExpandView)object).h;
                string4 = ((UGCFilterExpandView)object).i;
                object2.invoke(string2, string3, charSequence, string4);
            }
            if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
                ((b0)object).q(uGCFilterItem);
            }
            return Unit.a;
        }
        ((UGCFilterExpandView)object).h = object2 = uGCFilterItem.getCategoryId();
        ((UGCFilterExpandView)object).collapseAll();
        ((UGCFilterExpandView)object).r();
        object2 = ((UGCFilterExpandView)object).k;
        if (object2 != null) {
            string2 = ((UGCFilterExpandView)object).f;
            string3 = ((UGCFilterExpandView)object).g;
            charSequence = ((UGCFilterExpandView)object).h;
            string4 = ((UGCFilterExpandView)object).i;
            object2.invoke(string2, string3, charSequence, string4);
        }
        if ((object = ((UGCFilterExpandView)object).b) != null && (object = ((UGCFilterViewModel)object).l()) != null) {
            ((b0)object).q(uGCFilterItem);
        }
        return Unit.a;
    }

    private final boolean p(UGCFilterItem object) {
        object = ((UGCFilterItem)object).getName();
        Object object2 = this.getContext();
        int n8 = R$string.all;
        object2 = ((Context)object2).getString(n8);
        return Intrinsics.c(object, object2);
    }

    private final UGCFilterItem q(String string2) {
        Object object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append("_all");
        String string3 = ((StringBuilder)object).toString();
        object = this.getContext();
        int n8 = R$string.all;
        String string4 = ((Context)object).getString(n8);
        object = this.getContext();
        n8 = R$string.all;
        String string5 = ((Context)object).getString(n8);
        object = new UGCFilterItem(string3, string4, string2, string5, null, 16, null);
        return object;
    }

    private final void r() {
        boolean bl;
        Object object;
        int n8;
        Object object2;
        Object object3;
        this.s();
        Object object4 = this.f;
        if (object4 == null && (object3 = this.g) == null && (object3 = this.h) == null) {
            return;
        }
        boolean bl2 = false;
        object3 = null;
        Boolean bl3 = null;
        if (object4 != null) {
            object2 = this.d;
            if ((object4 = (UGCFilterItem)object2.get(object4)) != null) {
                object4 = ((UGCFilterItem)object4).getWithGrade();
            } else {
                n8 = 0;
                object4 = null;
            }
            object2 = Boolean.TRUE;
            n8 = Intrinsics.c(object4, object2);
        } else {
            n8 = 0;
            object4 = null;
        }
        object2 = this.g;
        if (object2 != null) {
            object = this.d;
            if ((object2 = (UGCFilterItem)object.get(object2)) != null) {
                object2 = ((UGCFilterItem)object2).getWithGrade();
            } else {
                bl = false;
                object2 = null;
            }
            object = Boolean.TRUE;
            bl = Intrinsics.c(object2, object);
        } else {
            bl = false;
            object2 = null;
        }
        object = this.h;
        if (object != null) {
            object3 = (UGCFilterItem)this.d.get(object);
            if (object3 != null) {
                bl3 = ((UGCFilterItem)object3).getWithGrade();
            }
            object3 = Boolean.TRUE;
            bl2 = Intrinsics.c(bl3, object3);
        }
        if (n8 != 0 || bl || bl2) {
            n8 = this.getChildCount();
            this.h(n8);
        }
    }

    private final void s() {
        int n8;
        for (int i8 = this.getChildCount() + -1; (n8 = -1) < i8; i8 += -1) {
            String string2;
            Object object = this.getChildAt(i8).getTag();
            n8 = Intrinsics.c(object, string2 = "grade_tab") ? 1 : 0;
            if (n8 == 0) continue;
            this.removeViewAt(i8);
            break;
        }
    }

    private final void t() {
        int n8;
        int n9;
        while ((n9 = this.getChildCount()) > (n8 = 1)) {
            this.removeViewAt(n8);
        }
    }

    private final void u() {
        int n8;
        int n9;
        while ((n9 = this.getChildCount()) > (n8 = 2)) {
            this.removeViewAt(n8);
        }
    }

    public static /* synthetic */ void updateList$default(UGCFilterExpandView uGCFilterExpandView, List list2, String string2, Map map2, List list3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "4";
        }
        if ((n9 = n8 & 4) != 0) {
            map2 = null;
        }
        if ((n8 &= 8) != 0) {
            list3 = CollectionsKt.l();
        }
        uGCFilterExpandView.updateList(list2, string2, map2, list3);
    }

    private final List v(List collection, String object) {
        boolean bl = collection.isEmpty();
        if (bl) {
            collection = new Collection();
            return collection;
        }
        object = this.q((String)object);
        Object[] objectArray = new UGCFilterItem[]{object};
        object = CollectionsKt.q(objectArray);
        collection = collection;
        object.addAll(collection);
        return object;
    }

    public final void collapseAll() {
        boolean bl;
        Iterator iterator = ViewGroupKt.getChildren(this).iterator();
        while (bl = iterator.hasNext()) {
            View view = (View)iterator.next();
            boolean bl2 = view instanceof UGCTabExpandView;
            if (bl2) {
                view = (UGCTabExpandView)view;
            } else {
                bl = false;
                view = null;
            }
            if (view == null) continue;
            ((UGCTabExpandView)view).collapse();
        }
    }

    public final void expandFilter(int n8) {
        boolean bl;
        Iterator iterator = ViewGroupKt.getChildren(this).iterator();
        int n9 = 0;
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            int n10 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object = (View)object;
            UGCTabExpandView uGCTabExpandView = null;
            if (n9 != n8) {
                n9 = object instanceof UGCTabExpandView;
                if (n9 != 0) {
                    uGCTabExpandView = (UGCTabExpandView)object;
                    uGCTabExpandView = (UGCTabExpandView)object;
                }
                if (uGCTabExpandView != null) {
                    uGCTabExpandView.collapse();
                }
            } else {
                n9 = object instanceof UGCTabExpandView;
                if (n9 != 0) {
                    uGCTabExpandView = (UGCTabExpandView)object;
                    uGCTabExpandView = (UGCTabExpandView)object;
                }
                if (uGCTabExpandView != null) {
                    uGCTabExpandView.expand();
                }
            }
            n9 = n10;
        }
    }

    public final UGCFilterViewModel getFilterViewModel() {
        return this.b;
    }

    public final boolean getHasInit() {
        return this.a;
    }

    public final Function4 getOnSelectionChanged() {
        return this.k;
    }

    public final Map getSelectedIds() {
        String string2;
        Map map2 = MapsKt.c();
        String string3 = this.f;
        if (string3 != null) {
            string2 = "level2";
            string3 = map2.put(string2, string3);
        }
        if ((string3 = this.g) != null) {
            string2 = "level3";
            string3 = map2.put(string2, string3);
        }
        if ((string3 = this.h) != null) {
            string2 = "level4";
            string3 = map2.put(string2, string3);
        }
        if ((string3 = this.i) != null) {
            string2 = "grade";
            map2.put(string2, string3);
        }
        return MapsKt.b(map2);
    }

    public final void setFilterViewModel(UGCFilterViewModel uGCFilterViewModel) {
        this.b = uGCFilterViewModel;
    }

    public final void setHasInit(boolean bl) {
        this.a = bl;
    }

    public final void setOnSelectionChanged(Function4 function4) {
        this.k = function4;
    }

    public final void updateList(List object, String object2, Map object3, List object4) {
        boolean bl;
        Object object5;
        Object object6;
        boolean bl2;
        boolean bl3;
        Intrinsics.h(object, "items");
        Intrinsics.h(object2, "rootParentId");
        Intrinsics.h(object4, "grades");
        this.a = bl3 = true;
        this.e = object2;
        this.j = object4;
        this.c.clear();
        object4 = this.c;
        Object object7 = object;
        object7 = (Iterable)object;
        Object object8 = new LinkedHashMap();
        Object object9 = object7.iterator();
        while (bl2 = object9.hasNext()) {
            Object object10;
            object6 = object9.next();
            object5 = object6;
            object5 = ((UGCFilterItem)object6).getParentId();
            if (object5 == null) {
                object5 = object2;
            }
            if ((object10 = object8.get(object5)) == null) {
                object10 = new ArrayList();
                object8.put(object5, object10);
            }
            object10 = (List)object10;
            object10.add(object6);
        }
        object4.putAll(object8);
        this.d.clear();
        object4 = object7.iterator();
        while (bl3 = object4.hasNext()) {
            object7 = (UGCFilterItem)object4.next();
            object8 = ((UGCFilterItem)object7).getCategoryId();
            if (object8 == null) continue;
            object9 = this.d;
            object9.put(object8, object7);
        }
        if (object3 != null) {
            this.f = object4 = (String)object3.get("level2");
            this.g = object4 = (String)object3.get("level3");
            this.h = object4 = (String)object3.get("level4");
            object4 = "grade";
            this.i = object3 = (String)object3.get(object4);
        }
        object3 = lg.a.a;
        int n8 = object.size();
        int n9 = this.c.size();
        object7 = this.f;
        object8 = this.g;
        object9 = this.h;
        object6 = new StringBuilder();
        object5 = "updateList: items size=";
        ((StringBuilder)object6).append((String)object5);
        ((StringBuilder)object6).append(n8);
        ((StringBuilder)object6).append(", tree size=");
        ((StringBuilder)object6).append(n9);
        ((StringBuilder)object6).append(", selected: lv2=");
        ((StringBuilder)object6).append((String)object7);
        ((StringBuilder)object6).append(", lv3=");
        ((StringBuilder)object6).append((String)object8);
        ((StringBuilder)object6).append(", lv4=");
        ((StringBuilder)object6).append((String)object9);
        object = ((StringBuilder)object6).toString();
        object4 = "UGCFilterExpandView";
        bl3 = false;
        object7 = null;
        ((a$a)object3).c((String)object4, (String)object, false);
        this.removeAllViews();
        object = (List)this.c.get(object2);
        if (object == null) {
            object = CollectionsKt.l();
        }
        if (bl = object.isEmpty()) {
            ((a$a)object3).x((String)object4, "updateList: no root categories found", false);
            return;
        }
        object = this.v((List)object, (String)object2);
        this.j((List)object);
        object = this.f;
        if (object != null) {
            object2 = (UGCFilterItem)this.d.get(object);
            object2 = (List)this.c.get(object);
            if (object2 == null) {
                object2 = CollectionsKt.l();
            }
            object3 = object2;
            object3 = (Collection)object2;
            boolean bl4 = object3.isEmpty();
            if (!bl4) {
                object = this.v((List)object2, (String)object);
                this.l((List)object);
                object = this.g;
                if (object != null) {
                    object2 = (UGCFilterItem)this.d.get(object);
                    object2 = (List)this.c.get(object);
                    if (object2 == null) {
                        object2 = CollectionsKt.l();
                    }
                    object3 = object2;
                    object3 = (Collection)object2;
                    bl4 = object3.isEmpty();
                    if (!bl4) {
                        object = this.v((List)object2, (String)object);
                        this.n((List)object);
                    }
                }
            }
        }
        this.r();
    }
}

