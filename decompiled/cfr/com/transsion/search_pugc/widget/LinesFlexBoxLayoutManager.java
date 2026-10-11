/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView$t;
import androidx.recyclerview.widget.RecyclerView$y;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class LinesFlexBoxLayoutManager
extends FlexboxLayoutManager {
    private int B;
    private Function0 C;
    private List D;

    public LinesFlexBoxLayoutManager(Context arrayList) {
        Intrinsics.h(arrayList, "context");
        super((Context)((Object)arrayList));
        this.D = arrayList = new ArrayList();
    }

    public void attachView(View view) {
        Intrinsics.h(view, "child");
        ViewParent viewParent = view.getParent();
        if (viewParent != null) {
            viewParent = view.getParent();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(viewParent, string2);
            viewParent = (ViewGroup)viewParent;
            ((ViewGroup)viewParent).removeView(view);
        }
        super.attachView(view);
    }

    public List getFlexLinesInternal() {
        Object object;
        List list2;
        int n8;
        List list3 = super.getFlexLinesInternal();
        int n9 = list3.size();
        if (n9 > (n8 = (list2 = this.D).size())) {
            int n10;
            this.D.clear();
            Intrinsics.e(list3);
            object = list3;
            object = ((Iterable)list3).iterator();
            n8 = 0;
            list2 = null;
            while ((n10 = object.hasNext()) != 0) {
                b b9 = (b)object.next();
                List list4 = this.D;
                int n11 = n8 + 1;
                Integer n12 = n11;
                int n13 = b9.b() + n8;
                Integer n14 = n13;
                Pair pair = new Pair(n12, n14);
                list4.add(pair);
                n10 = b9.b();
                n8 += n10;
            }
        }
        if ((n9 = this.B) == 0) {
            Intrinsics.e(list3);
            return list3;
        }
        n9 = list3.size();
        if (n9 > (n8 = this.B)) {
            n9 = list3.size();
            list3.subList(n8, n9).clear();
            object = this.C;
            if (object != null) {
                object.invoke();
            }
        }
        Intrinsics.e(list3);
        return list3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final int n0() {
        List list2 = this.D;
        int n8 = list2.size();
        if (n8 == 0) {
            list2 = super.getFlexLinesInternal();
            return list2.size();
        }
        list2 = this.D;
        return list2.size();
    }

    public final int o0() {
        boolean bl;
        Iterator iterator = ((Iterable)this.D).iterator();
        int n8 = 0;
        Number number = null;
        int n9 = 0;
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            int n10 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object = (Pair)object;
            int n11 = this.B;
            if (n9 < n11) {
                number = (Number)((Pair)object).getSecond();
                n8 = number.intValue();
            }
            n9 = n10;
        }
        return n8;
    }

    public void onLayoutChildren(RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        try {
            super.onLayoutChildren(recyclerView$t, recyclerView$y);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void p0() {
        this.D.clear();
    }

    public final void q0(int n8) {
        this.B = n8;
        this.requestLayout();
    }
}

