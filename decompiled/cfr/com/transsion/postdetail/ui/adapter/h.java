/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.postdetail.bean.ReportReason;
import com.transsion.postdetail.ui.adapter.g;
import com.transsion.postdetail.ui.adapter.h$a;
import com.transsion.postdetail.ui.adapter.h$b;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import so.x;

public final class h
extends RecyclerView$Adapter {
    public static final h$a d;
    private final List a;
    private Integer b;
    private Function1 c;

    static {
        h$a h$a;
        d = h$a = new h$a(null);
    }

    public h(List list2) {
        Intrinsics.h(list2, "reasons");
        this.a = list2;
    }

    public static /* synthetic */ void g(h h9, int n8, x x8, View view) {
        h.k(h9, n8, x8, view);
    }

    private static final void k(h h9, int n8, x object, View object2) {
        Object object3;
        int n9;
        Integer n10;
        int n11;
        object2 = h9.b;
        Object object4 = null;
        if (object2 != null && (n11 = ((Integer)object2).intValue()) == n8) {
            n11 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        h9.b = n10;
        object = ((x)object).b;
        if (n10 != null && (n11 = n10.intValue()) == n8) {
            n11 = 1;
        } else {
            n11 = 0;
            n10 = null;
        }
        ((View)object).setSelected(n11 != 0);
        if (object2 != null && (n9 = ((Number)object2).intValue()) != n8) {
            object3 = "selection_changed";
            h9.notifyItemChanged(n9, object3);
        }
        if ((object3 = h9.c) != null) {
            object = h9.b;
            if (object != null) {
                n9 = ((Number)object).intValue();
                h9 = h9.a.get(n9);
                object4 = h9;
                object4 = (ReportReason)((Object)h9);
            }
            object3.invoke(object4);
        }
    }

    public int getItemCount() {
        return this.a.size();
    }

    public final Integer h() {
        return this.b;
    }

    public void i(h$b object, int n8) {
        int n9;
        Intrinsics.h(object, "holder");
        Object object2 = (ReportReason)this.a.get(n8);
        Object object3 = this.b;
        int n10 = 1;
        if (object3 != null && (n9 = ((Integer)object3).intValue()) == n8) {
            n9 = n10;
        } else {
            n9 = 0;
            object3 = null;
        }
        object = ((h$b)object).f();
        AppCompatTextView appCompatTextView = ((x)object).c;
        object2 = ((ReportReason)object2).getTitle();
        appCompatTextView.setText((CharSequence)object2);
        ((View)((x)object).b).setSelected(n9 != 0);
        object2 = this.a;
        int n11 = object2.size() - n10;
        if (n8 == n11) {
            object2 = ((x)object).b();
            n9 = R$drawable.bg_radius_bottom_6_color_white_6p;
            ((View)object2).setBackgroundResource(n9);
        } else if (n8 == 0) {
            object2 = ((x)object).b();
            n9 = R$drawable.bg_radius_top_6_color_white_6p;
            ((View)object2).setBackgroundResource(n9);
        } else {
            object2 = ((x)object).b();
            n9 = R$color.white_6;
            ((View)object2).setBackgroundResource(n9);
        }
        object2 = ((x)object).b();
        object3 = new g(this, n8, (x)object);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
    }

    public void j(h$b object, int n8, List object2) {
        Intrinsics.h(object, "holder");
        String string2 = "payloads";
        Intrinsics.h(object2, string2);
        boolean bl = object2.isEmpty();
        if (bl) {
            super.onBindViewHolder((RecyclerView$b0)object, n8, (List)object2);
        } else {
            int n9;
            object = ((h$b)object).f().b;
            object2 = this.b;
            n8 = object2 != null && (n9 = ((Integer)object2).intValue()) == n8 ? 1 : 0;
            ((View)object).setSelected(n8 != 0);
        }
    }

    public h$b l(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = x.c(LayoutInflater.from(((View)object).getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        h$b h$b = new h$b(this, (x)object);
        return h$b;
    }

    public final void m(Function1 function1) {
        this.c = function1;
    }
}

