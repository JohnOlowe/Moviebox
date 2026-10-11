/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$b;
import androidx.recyclerview.widget.RecyclerView$y;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvOffsetGridLayoutManager
extends GridLayoutManager {
    private final HashMap j;

    public ShortTvOffsetGridLayoutManager(Context hashMap, int n8, int n9, boolean bl) {
        super((Context)((Object)hashMap), n8, n9, bl);
        this.j = hashMap = new HashMap();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int computeVerticalScrollOffset(RecyclerView$y recyclerView$y) {
        int n8;
        View view;
        int n9;
        int n10;
        block6: {
            String string2 = "state";
            Intrinsics.h(recyclerView$y, string2);
            n10 = this.getChildCount();
            n9 = 0;
            if (n10 == 0) {
                return 0;
            }
            try {
                n10 = this.findFirstVisibleItemPosition();
                view = this.findViewByPosition(n10);
                int n11 = 0;
                break block6;
            }
            catch (Exception exception) {}
            exception.printStackTrace();
            return super.computeVerticalScrollOffset(recyclerView$y);
        }
        for (int i8 = 0; i8 < n10; n11 += n8, ++i8) {
            Serializable serializable = this.j;
            Integer n12 = i8;
            serializable = ((HashMap)serializable).get(n12);
            if ((serializable = (Integer)serializable) != null) {
                n8 = (Integer)serializable;
                continue;
            }
            n8 = 0;
            serializable = null;
        }
        if (view != null) {
            n9 = view.getTop();
        }
        return n11 -= n9;
    }

    public void onLayoutCompleted(RecyclerView$y recyclerView$y) {
        int n8;
        super.onLayoutCompleted(recyclerView$y);
        int n9 = this.findLastVisibleItemPosition();
        if (n8 >= 0 && n9 >= 0 && n9 >= n8) {
            for (n8 = this.findFirstVisibleItemPosition(); n8 < n9; ++n8) {
                Object object = this.getChildAt(n8);
                if (object == null) continue;
                Object object2 = ((View)object).getLayoutParams();
                Object object3 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams";
                Intrinsics.f(object2, (String)object3);
                object2 = (GridLayoutManager$b)object2;
                int n10 = ((GridLayoutManager$b)object2).a();
                if (n10 == 0) {
                    object2 = n8;
                    object3 = this.j;
                    int n11 = ((View)object).getHeight();
                    object = n11;
                    object3.put(object2, object);
                    continue;
                }
                object = n8;
                object2 = this.j;
                object3 = 0;
                object2.put(object, object3);
            }
        }
    }
}

