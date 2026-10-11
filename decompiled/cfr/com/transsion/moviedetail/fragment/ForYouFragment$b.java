/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.util.k;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

final class ForYouFragment$b {
    private final RecyclerView a;
    private final Function2 b;
    private final SparseArray c;
    private int d;
    private int e;
    private int f;
    private List g;
    private int h;

    public ForYouFragment$b(RecyclerView object, Function2 function2) {
        int n8;
        Intrinsics.h(object, "recyclerView");
        Intrinsics.h(function2, "callback");
        this.a = object;
        this.b = function2;
        object = new SparseArray();
        this.c = object;
        this.d = n8 = -1;
        this.e = n8;
        this.f = 3;
        object = Collections.emptyList();
        Intrinsics.g(object, "emptyList(...)");
        this.g = object;
        this.h = n8 = i.e(40.0f);
    }

    private final void b(int n8) {
        long l8;
        long l9;
        long l10;
        long l11;
        Object object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("reportItemView line:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        String[] stringArray = new String[]{charSequence};
        int n9 = 4;
        Long l12 = null;
        charSequence = "Foryou";
        int n10 = 0;
        a$a.r((a$a)object, (String)charSequence, stringArray, false, n9, null);
        object = (Long)this.c.get(n8);
        if (object != null && (l11 = (l10 = (l9 = ((Number)object).longValue()) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            l11 = this.f;
            n10 = l11 * n8;
            l11 *= ++n8;
            while (n10 < l11) {
                Function2 function2 = this.b;
                Integer n11 = n10;
                long l13 = SystemClock.elapsedRealtime() - l9;
                l12 = l13;
                function2.invoke(n11, l12);
                ++n10;
            }
        }
    }

    public final void a() {
        int n8;
        IntIterator intIterator = k.a(this.c);
        while ((n8 = intIterator.hasNext()) != 0) {
            Number number = (Number)intIterator.next();
            n8 = number.intValue();
            this.b(n8);
        }
        this.c.clear();
    }

    public final void c() {
        int n8 = this.d;
        int n9 = this.e;
        this.d(n8, n9);
    }

    public final void d(int n8, int n9) {
        if (n8 >= 0 && n9 >= 0) {
            int n10;
            this.d = n8;
            this.e = n9;
            Object object = lg.a.a;
            Object object2 = new StringBuilder();
            ((StringBuilder)object2).append("scrollWithLine startLine:");
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(", endLine:");
            ((StringBuilder)object2).append(n9);
            Object object3 = ((StringBuilder)object2).toString();
            String[] stringArray = new String[]{object3};
            int n11 = 4;
            object2 = "Foryou";
            a$a.r((a$a)object, (String)object2, stringArray, false, n11, null);
            object3 = new ArrayList();
            Object object4 = k.a(this.c);
            while ((n10 = object4.hasNext()) != 0) {
                object = (Number)object4.next();
                n10 = ((Number)object).intValue();
                int n12 = this.d;
                int n13 = this.e;
                if (n10 < n13 && n12 <= n10) continue;
                this.b(n10);
                object = n10;
                object3.add(object);
            }
            object3 = object3.iterator();
            while ((n9 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                object4 = (Number)object3.next();
                n9 = ((Number)object4).intValue();
                object = this.c;
                ((SparseArray)object).remove(n9);
            }
            n9 = this.e;
            for (n8 = this.d; n8 < n9; ++n8) {
                object = (Long)this.c.get(n8);
                if (object != null) continue;
                object = this.c;
                long l8 = SystemClock.elapsedRealtime();
                object2 = l8;
                ((SparseArray)object).put(n8, object2);
            }
        }
    }

    public final void e(List list2) {
        this.a();
        if (list2 == null) {
            list2 = Collections.emptyList();
            String string2 = "emptyList(...)";
            Intrinsics.g(list2, string2);
        }
        this.g = list2;
    }
}

