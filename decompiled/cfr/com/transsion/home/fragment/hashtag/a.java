/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

final class a
extends RecyclerView$l {
    private int a;
    private int b;
    private int c;
    private int d;

    public a(int n8, int n9, int n10, int n11) {
        this.a = n8;
        this.b = n9;
        this.c = n10;
        this.d = n11;
    }

    public void getItemOffsets(Rect rect, View object, RecyclerView object2, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "parent");
        Intrinsics.h(recyclerView$y, "state");
        super.getItemOffsets(rect, (View)object, (RecyclerView)object2, recyclerView$y);
        int n8 = ((RecyclerView)object2).getChildAdapterPosition((View)object);
        Object object3 = ((RecyclerView)object2).getLayoutManager();
        int n9 = object3 instanceof GridLayoutManager;
        if (n9 != 0) {
            int n10;
            object3 = (GridLayoutManager)object3;
            int n11 = ((GridLayoutManager)object3).U();
            object3 = ((GridLayoutManager)object3).Y();
            int n12 = ((GridLayoutManager$c)object3).e(n8, n11);
            Locale locale = Locale.getDefault();
            n9 = TextUtils.getLayoutDirectionFromLocale(locale);
            if (n9 == (n10 = 1)) {
                n9 = n10;
            } else {
                n9 = 0;
                locale = null;
            }
            if (n12 == 0) {
                if (n9 != 0) {
                    rect.left = n12 = this.b;
                    rect.right = n12 = this.a;
                } else {
                    rect.left = n12 = this.a;
                    rect.right = n12 = this.b;
                }
            } else {
                int n13 = n11 + -1;
                if (n12 == n13) {
                    if (n9 != 0) {
                        rect.left = n12 = this.a;
                        rect.right = n12 = this.b;
                    } else {
                        rect.left = n12 = this.b;
                        rect.right = n12 = this.a;
                    }
                } else {
                    rect.left = n12 = this.b;
                    rect.right = n12;
                }
            }
            object2 = ((RecyclerView)object2).getAdapter();
            if (object2 != null) {
                n12 = ((RecyclerView$Adapter)object2).getItemCount();
            } else {
                n12 = 0;
                object3 = null;
            }
            int n14 = object2 instanceof BaseQuickAdapter;
            if (n14 != 0) {
                if (n8 == 0) {
                    rect.left = 0;
                    rect.right = 0;
                    rect.top = 0;
                    rect.bottom = n11 = this.d / 2;
                    return;
                }
                n8 += -1;
            }
            n14 = n12 / n11;
            if ((n12 %= n11) != 0) {
                n12 = n10;
            } else {
                n12 = 0;
                object3 = null;
            }
            n14 += n12;
            if ((n8 /= n11) == 0) {
                rect.top = 0;
                rect.bottom = n11 = this.d / 2;
            } else if (n8 == (n14 -= n10)) {
                rect.top = n11 = this.c / 2;
                rect.bottom = 0;
            } else {
                rect.top = n11 = this.c / 2;
                rect.bottom = n11 = this.d / 2;
            }
        } else {
            int n15 = object3 instanceof StaggeredGridLayoutManager;
            if (n15 != 0) {
                object3 = (StaggeredGridLayoutManager)object3;
                ((StaggeredGridLayoutManager)object3).Q();
                object = ((View)object).getLayoutParams();
                object2 = "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams";
                Intrinsics.f(object, (String)object2);
                object = (StaggeredGridLayoutManager$b)object;
                int n16 = ((StaggeredGridLayoutManager$b)object).a();
                if (n8 == 0) {
                    rect.left = 0;
                    rect.right = 0;
                } else {
                    float f9 = 16.0f;
                    rect.bottom = n15 = a0.a(f9);
                    if (n16 == 0) {
                        rect.left = n16 = this.a;
                        rect.right = n16 = this.b;
                    } else {
                        rect.left = n16 = this.b;
                        rect.right = n16 = this.a;
                    }
                }
            }
        }
    }
}

