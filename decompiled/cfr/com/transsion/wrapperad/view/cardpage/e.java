/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.wrapperad.view.cardpage.e$a;
import ey.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class e
extends RecyclerView$Adapter {
    private List a;
    private final int b;

    public e(List list2, int n8) {
        Intrinsics.h(list2, "pageItemDataList");
        this.a = list2;
        this.b = n8;
    }

    public void g(e$a object, int n8) {
        Intrinsics.h(object, "holder");
        object = ((e$a)object).h().getLayoutParams();
        ((ViewGroup.LayoutParams)object).width = n8 = this.b;
    }

    public int getItemCount() {
        List list2 = this.a;
        int n8 = list2.isEmpty();
        if (n8 != 0) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = -1 >>> 1;
        }
        return n8;
    }

    public e$a h(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = c.c(LayoutInflater.from(((View)object).getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        object = ((c)object).b();
        Intrinsics.g(object, "getRoot(...)");
        e$a e$a = new e$a((View)object);
        return e$a;
    }
}

