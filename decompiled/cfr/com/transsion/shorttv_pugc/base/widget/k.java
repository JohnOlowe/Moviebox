/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.core.text.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class k
extends RecyclerView$l {
    private final float a;
    private final float b;
    private final float c;

    public k() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public k(float f9, float f10, float f11) {
        this.a = f9;
        this.b = f10;
        this.c = f11;
    }

    public /* synthetic */ k(float f9, float f10, float f11, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            f9 = 0.0f;
        }
        if ((n9 = n8 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((n8 &= 4) != 0) {
            f11 = 0.0f;
        }
        this(f9, f10, f11);
    }

    public void getItemOffsets(Rect rect, View object, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        float f9;
        float f10;
        float f11;
        float f12;
        int n8;
        float f13;
        float f14;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(object, "view");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        super.getItemOffsets(rect, (View)object, recyclerView, recyclerView$y);
        int n9 = recyclerView.getChildAdapterPosition((View)object);
        int n10 = 0;
        recyclerView = null;
        if (n9 != 0) {
            float f15;
            f14 = this.a;
            float f16 = f14 - 0.0f;
            f13 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
            if (f13 > 0) {
                rect.left = n8 = a0.a(f14);
            }
            if ((f13 = (f15 = (f14 = this.b) - 0.0f) == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1)) > 0) {
                rect.top = n8 = a0.a(f14);
            }
        }
        int n11 = recyclerView$y.b();
        n8 = 1;
        f14 = Float.MIN_VALUE;
        n11 -= n8;
        float f17 = this.c;
        float f18 = f17 - 0.0f;
        float f19 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
        if (f19 > 0 && (f19 = (f12 = (f11 = this.a) - 0.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1)) > 0) {
            if (n9 == 0) {
                f13 = a0.a(f17);
                rect.left = (int)f13;
            }
            if (n9 == n11) {
                f17 = this.c;
                f13 = a0.a(f17);
                rect.right = (int)f13;
            }
        }
        if ((f19 = (f10 = (f17 = this.c) - 0.0f) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) > 0 && (n10 = (f9 = (f11 = this.b) - 0.0f) == 0.0f ? 0 : (f9 > 0.0f ? 1 : -1)) > 0) {
            if (n9 == 0) {
                rect.top = n10 = a0.a(f17);
            }
            if (n9 == n11) {
                float f20 = this.c;
                rect.bottom = n9 = a0.a(f20);
            }
        }
        if ((n9 = v.a((Locale)(object = Locale.getDefault()))) == n8) {
            n9 = rect.left;
            rect.left = n10 = rect.right;
            rect.right = n9;
        }
    }
}

