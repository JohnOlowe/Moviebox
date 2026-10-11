/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.R$color;
import com.transsion.postdetail.comment.n;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class u
extends RecyclerView$l {
    private final int a;
    private final int b;
    private Paint c;

    public u() {
        int n8;
        this.a = n8 = dk.a.b(1);
        this.b = n8 = dk.a.b(52);
    }

    private final Paint d(Context object) {
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint();
            paint.setAntiAlias(true);
            Paint.Style style2 = Paint.Style.FILL;
            paint.setStyle(style2);
            int n8 = R$color.line_01;
            int n9 = androidx.core.content.b.getColor((Context)object, n8);
            paint.setColor(n9);
            this.c = paint;
        }
        object = this.c;
        Intrinsics.e(object);
        return object;
    }

    private final boolean e(a a9, a a10) {
        int n8;
        int n9 = a9.getItemType();
        int n10 = a10.getItemType();
        int n11 = 0;
        if (n10 != 0) {
            return false;
        }
        n10 = 1;
        if (n9 == 0 || n9 == n10 || n9 == (n8 = 2)) {
            n11 = n10;
        }
        return n11 != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void getItemOffsets(Rect rect, View object, RecyclerView object2, RecyclerView$y object3) {
        int n8;
        block10: {
            block9: {
                Intrinsics.h(rect, "outRect");
                Intrinsics.h(object, "view");
                Intrinsics.h(object2, "parent");
                String string2 = "state";
                Intrinsics.h(object3, string2);
                n8 = ((RecyclerView)object2).getChildAdapterPosition((View)object);
                int n9 = -1;
                if (n8 == n9) {
                    return;
                }
                n9 = (object2 = ((RecyclerView)object2).getAdapter()) instanceof n;
                if (n9 == 0) return;
                object2 = (n)object2;
                if (object2 == null) {
                    return;
                }
                try {
                    object3 = ((BaseQuickAdapter)object2).getItem(n8);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    return;
                }
                object3 = (a)object3;
                if (object3 != null) break block9;
                return;
            }
            int n10 = object3.getItemType();
            if (n10 != 0) {
                return;
            }
            if (n8 <= 0) return;
            n8 += -1;
            object = ((BaseQuickAdapter)object2).getItem(n8);
            object = (a)object;
            if (object != null) break block10;
            return;
        }
        n8 = this.e((a)object, (a)object3) ? 1 : 0;
        if (n8 == 0) return;
        rect.top = n8 = this.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView$y object) {
        Intrinsics.h(canvas, "c");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(object, string2);
        object = recyclerView.getAdapter();
        int n8 = object instanceof n;
        if (n8 == 0) return;
        object = (n)object;
        if (object == null) {
            return;
        }
        n8 = recyclerView.getChildCount();
        int n9 = 0;
        while (true) {
            block8: {
                int n10;
                Object object2;
                int n11;
                if (n9 >= n8) {
                    return;
                }
                Object object3 = recyclerView.getChildAt(n9);
                int n12 = recyclerView.getChildAdapterPosition((View)object3);
                if (n12 == (n11 = -1) || n12 == 0) break block8;
                try {
                    object2 = ((BaseQuickAdapter)object).getItem(n12);
                    object2 = (a)object2;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
                if (object2 != null && (n10 = object2.getItemType()) == 0) {
                    n12 += -1;
                    Object object4 = ((BaseQuickAdapter)object).getItem(n12);
                    object4 = (a)object4;
                    if (object4 != null && (n12 = (int)(this.e((a)object4, (a)object2) ? 1 : 0)) != 0) {
                        n12 = this.b;
                        n11 = recyclerView.getWidth();
                        float f9 = ((View)object3).getTop();
                        int n13 = this.a;
                        float f10 = n13;
                        float f11 = f9 + f10;
                        float f12 = n12;
                        float f13 = n11;
                        object3 = recyclerView.getContext();
                        object4 = "getContext(...)";
                        Intrinsics.g(object3, (String)object4);
                        Paint paint = this.d((Context)object3);
                        canvas.drawRect(f12, f9, f13, f11, paint);
                    }
                }
            }
            ++n9;
        }
    }
}

