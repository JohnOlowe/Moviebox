/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.postdetail.ui.adapter.d$a;
import kotlin.jvm.internal.Intrinsics;
import so.v;

public final class d
extends RecyclerView$Adapter {
    private final String a;

    public d(String string2) {
        this.a = string2;
    }

    public void g(d$a object, int n8) {
        Intrinsics.h(object, "holder");
        object = ((d$a)object).f().b;
        String string2 = this.a;
        ((TextView)object).setText(string2);
    }

    public int getItemCount() {
        return 1;
    }

    public d$a h(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = v.c(LayoutInflater.from(((View)object).getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        d$a d$a = new d$a(this, (v)object);
        return d$a;
    }
}

