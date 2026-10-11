/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetail.staff.s;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

public final class u
extends RecyclerView$l {
    private int a;
    private int b;
    private int c;
    private int d;
    private final int e;

    public u(int n8, int n9, int n10, int n11, int n12) {
        this.a = n8;
        this.b = n9;
        this.c = n10;
        this.d = n11;
        this.e = n12;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y object2) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        Intrinsics.h(object2, "state");
        super.getItemOffsets(rect, view, (RecyclerView)object, (RecyclerView$y)object2);
        int n8 = ((RecyclerView)object).getChildAdapterPosition(view);
        object2 = ((RecyclerView)object).getLayoutManager();
        Locale locale = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale(locale);
        int n10 = 1;
        if (n9 == n10) {
            n9 = n10;
        } else {
            n9 = 0;
            locale = null;
        }
        int n11 = object2 instanceof GridLayoutManager;
        if (n11 != 0) {
            n11 = this.e;
            if (n11 <= 0) {
                n11 = n10;
            }
            n11 = n8 % n11;
            object = ((RecyclerView)object).getAdapter();
            String string2 = "null cannot be cast to non-null type com.transsion.moviedetail.staff.MovieStaffAdapter";
            Intrinsics.f(object, string2);
            object = (s)object;
            n8 = ((BaseQuickAdapter)object).getItemViewType(n8);
            if (n8 != n10) {
                int n12 = 2;
                if (n8 != n12) {
                    rect.left = 0;
                    rect.right = 0;
                } else {
                    rect.left = n8 = this.a;
                    rect.right = n8;
                }
            } else if (n9 != 0) {
                if (n11 == 0) {
                    rect.right = n8 = this.a;
                    rect.left = n8 = this.b;
                } else {
                    n8 = this.e - n10;
                    if (n11 == n8) {
                        rect.right = n8 = this.b;
                        rect.left = n8 = this.a;
                    } else {
                        rect.left = n8 = this.b;
                        rect.right = n8;
                    }
                }
            } else if (n11 == 0) {
                rect.left = n8 = this.a;
                rect.right = n8 = this.b;
            } else {
                n8 = this.e - n10;
                if (n11 == n8) {
                    rect.left = n8 = this.b;
                    rect.right = n8 = this.a;
                } else {
                    rect.left = n8 = this.b;
                    rect.right = n8;
                }
            }
            rect.bottom = n8 = this.d;
        }
    }
}

