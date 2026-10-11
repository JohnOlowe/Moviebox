/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.expand;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.b0;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.view.filter.expand.TabExpandView;
import com.transsion.home.viewmodel.MovieViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sl.a;

public class FilterExpandView
extends LinearLayoutCompat {
    public static final int $stable = 8;
    private boolean a;
    private MovieViewModel b;
    private Function1 c;

    public FilterExpandView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
        this.setOrientation(1);
    }

    public FilterExpandView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet);
        this.setOrientation(1);
    }

    public FilterExpandView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet, n8);
        this.setOrientation(1);
    }

    public static /* synthetic */ Unit d(FilterExpandView filterExpandView, TabExpandView tabExpandView, tl.a a9) {
        return FilterExpandView.f(filterExpandView, tabExpandView, a9);
    }

    private final void e(int n8, List list2) {
        Context context = this.getContext();
        Intrinsics.g(context, "getContext(...)");
        TabExpandView tabExpandView = new TabExpandView(context);
        tabExpandView.enableExpand(true);
        tabExpandView.updateData(list2);
        tabExpandView.setInParentIndex(n8);
        a a9 = new a(this, tabExpandView);
        tabExpandView.setOnItemClickListener(a9);
        this.addView(tabExpandView);
    }

    private static final Unit f(FilterExpandView object, TabExpandView object2, tl.a a9) {
        String string2 = "item";
        Intrinsics.h(a9, string2);
        int n8 = ((TabExpandView)object2).getInParentIndex() + 1;
        ((FilterExpandView)object).expandFilter(n8);
        object2 = ((FilterExpandView)object).b;
        if (object2 != null && (object2 = ((MovieViewModel)object2).n()) != null) {
            ((b0)object2).q(a9);
        }
        if ((object = ((FilterExpandView)object).c) != null) {
            object.invoke(a9);
        }
        return Unit.a;
    }

    private final List g(String string2, List object, String string3) {
        boolean bl;
        ArrayList<tl.a> arrayList = new ArrayList<tl.a>();
        if (string3 == null) {
            string3 = ((FilterVal)CollectionsKt.i0((List)object)).getName();
        }
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            Object object2 = (FilterVal)object.next();
            String string4 = ((FilterVal)object2).getId();
            String string5 = ((FilterVal)object2).getName();
            object2 = ((FilterVal)object2).getName();
            boolean bl2 = true;
            boolean bl3 = StringsKt.H(string3, (String)object2, bl2);
            int n8 = 16;
            tl.a a9 = new tl.a(string4, string5, string2, bl3, null, n8, null);
            arrayList.add(a9);
        }
        return arrayList;
    }

    public static /* synthetic */ void updateList$default(FilterExpandView object, List list2, HashMap hashMap, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                hashMap = null;
            }
            ((FilterExpandView)object).updateList(list2, hashMap);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateList");
        throw object;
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
            TabExpandView tabExpandView = null;
            if (n9 != n8) {
                n9 = object instanceof TabExpandView;
                if (n9 != 0) {
                    tabExpandView = (TabExpandView)object;
                    tabExpandView = (TabExpandView)object;
                }
                if (tabExpandView != null) {
                    tabExpandView.collapse();
                }
            } else {
                n9 = object instanceof TabExpandView;
                if (n9 != 0) {
                    tabExpandView = (TabExpandView)object;
                    tabExpandView = (TabExpandView)object;
                }
                if (tabExpandView != null) {
                    tabExpandView.expand();
                }
            }
            n9 = n10;
        }
    }

    public final boolean getHasInit() {
        return this.a;
    }

    public final MovieViewModel getMovieModel() {
        return this.b;
    }

    public final Function1 getReportEvent() {
        return this.c;
    }

    public final void setHasInit(boolean bl) {
        this.a = bl;
    }

    public final void setMovieModel(MovieViewModel movieViewModel) {
        this.b = movieViewModel;
    }

    public final void setReportEvent(Function1 function1) {
        this.c = function1;
    }

    public final void updateList(List list2, HashMap hashMap) {
        Object object;
        Object object2;
        Object object3;
        String string2 = "data";
        Intrinsics.h(list2, string2);
        this.a = true;
        int n8 = this.getChildCount();
        int n9 = 0;
        while (true) {
            Object object4 = null;
            if (n9 >= n8) break;
            object3 = this.getChildAt(n9);
            object2 = "null cannot be cast to non-null type com.transsion.home.view.filter.expand.TabExpandView";
            Intrinsics.f(object3, (String)object2);
            object3 = (TabExpandView)object3;
            int n10 = list2.size();
            if (n9 < n10) {
                jg.c.k((View)object3);
                ((TabExpandView)object3).setInParentIndex(n9);
                object2 = ((Item)list2.get(n9)).getFilterType();
                object = ((Item)list2.get(n9)).getFilterValsV2();
                if (hashMap != null) {
                    object4 = ((Item)list2.get(n9)).getFilterType();
                    object4 = (String)hashMap.get(object4);
                }
                object4 = this.g((String)object2, (List)object, (String)object4);
                ((TabExpandView)object3).updateData((List)object4);
            } else {
                jg.c.g((View)object3);
            }
            ++n9;
        }
        n8 = list2.size();
        if (n8 > (n9 = this.getChildCount())) {
            n9 = list2.size();
            for (n8 = this.getChildCount(); n8 < n9; ++n8) {
                object3 = ((Item)list2.get(n8)).getFilterType();
                object2 = ((Item)list2.get(n8)).getFilterValsV2();
                if (hashMap != null) {
                    object = ((Item)list2.get(n8)).getFilterType();
                    object = (String)hashMap.get(object);
                } else {
                    object = null;
                }
                object3 = this.g((String)object3, (List)object2, (String)object);
                this.e(n8, (List)object3);
            }
        }
    }
}

