/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.moviedetail.staff.s$c;
import kotlin.jvm.internal.Intrinsics;

public final class s$c$a
extends RecyclerView$r {
    final /* synthetic */ s$c a;

    s$c$a(s$c c9) {
        this.a = c9;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        int n10;
        Intrinsics.h(object, "recyclerView");
        super.onScrolled((RecyclerView)object, n8, n9);
        object = ((RecyclerView)object).getLayoutManager();
        Object object2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
        Intrinsics.f(object, (String)object2);
        object = (LinearLayoutManager)object;
        n8 = ((LinearLayoutManager)object).findFirstVisibleItemPosition();
        n9 = ((LinearLayoutManager)object).findLastVisibleItemPosition();
        Object object3 = ((LinearLayoutManager)object).findViewByPosition(n8);
        int n11 = 70;
        if (object3 != null) {
            Rect rect = new Rect();
            ((View)object3).getLocalVisibleRect(rect);
            int n12 = rect.width() * 100;
            n10 = ((View)object3).getWidth();
            if ((n12 /= n10) < n11) {
                ++n8;
            }
        }
        if ((object = ((LinearLayoutManager)object).findViewByPosition(n9)) != null) {
            object3 = new Rect();
            ((View)object).getLocalVisibleRect((Rect)object3);
            n10 = ((Rect)object3).width() * 100;
            int n13 = ((View)object).getWidth();
            if ((n10 /= n13) < n11) {
                n9 += -1;
            }
        }
        object = this.a.A();
        object2 = n8;
        Integer n14 = n9;
        object.invoke(object2, n14);
    }
}

