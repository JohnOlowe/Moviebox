/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.usercenter.setting.labelsfeedback.j$a;
import fw.h0;
import kotlin.jvm.internal.Intrinsics;

public final class j
extends RecyclerView$Adapter {
    public void g(j$a j$a, int n8) {
        Intrinsics.h(j$a, "holder");
    }

    public int getItemCount() {
        return 1;
    }

    public j$a h(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = h0.c(LayoutInflater.from(((View)object).getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        j$a j$a = new j$a(this, (h0)object);
        return j$a;
    }
}

