/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.usercenter.setting.labelsfeedback.b;
import com.transsion.usercenter.setting.labelsfeedback.c$a;
import com.transsion.usercenter.setting.labelsfeedback.d;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import fw.f0;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import zw.a;

public final class c
extends RecyclerView$Adapter {
    private final FbDataModel a;
    private d b;
    private a c;

    public c(FbDataModel fbDataModel) {
        Intrinsics.h(fbDataModel, "model");
        this.a = fbDataModel;
    }

    public static /* synthetic */ void g(int n8, c c9, View view) {
        com.transsion.usercenter.setting.labelsfeedback.c.i(n8, c9, view);
    }

    private static final void i(int n8, c c9, View object) {
        int n9;
        Object object2;
        object = n8;
        int n10 = 1;
        Object object3 = new Integer[n10];
        int n11 = 0;
        Integer n12 = null;
        object3[0] = object;
        object = SetsKt.h((Object[])object3);
        object3 = c9.a.getSelectedIndex();
        if (object3 != null) {
            n10 = ((Number)object3).intValue();
            object3 = n10;
            object.add(object3);
        }
        if ((n12 = ((FbDataModel)(object3 = c9.a)).getSelectedIndex()) != null && (n11 = n12.intValue()) == n8) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = n8;
        }
        ((FbDataModel)object3).setSelectedIndex((Integer)object2);
        object = (Iterable)object;
        object2 = object.iterator();
        while ((n9 = object2.hasNext()) != 0) {
            object = (Number)object2.next();
            n9 = ((Number)object).intValue();
            c9.notifyItemChanged(n9);
        }
        c9.a.setSelectedId(null);
        object2 = c9.a.getSelectedIndex();
        if (object2 != null) {
            n8 = ((Number)object2).intValue();
            object = c9.a;
            object3 = ((FbDataModel)object).getOptions();
            n8 = ((FbOption)object3.get(n8)).getId();
            object2 = n8;
            ((FbDataModel)object).setSelectedId((Integer)object2);
        }
        if ((object2 = c9.b) != null) {
            object2.m(c9);
        }
    }

    public int getItemCount() {
        return this.a.getOptions().size();
    }

    public int getItemViewType(int n8) {
        return super.getItemViewType(n8);
    }

    public void h(c$a object, int n8) {
        int n9;
        Intrinsics.h(object, "holder");
        Object object2 = (FbOption)this.a.getOptions().get(n8);
        Object object3 = this.a.getSelectedIndex();
        int n10 = 1;
        if (object3 != null && (n9 = ((Integer)object3).intValue()) == n8) {
            n9 = n10;
        } else {
            n9 = 0;
            object3 = null;
        }
        AppCompatTextView appCompatTextView = ((c$a)object).i();
        object2 = ((FbOption)object2).getName();
        appCompatTextView.setText((CharSequence)object2);
        ((c$a)object).h().setChecked(n9 != 0);
        object2 = ((c$a)object).f();
        if (n8 == 0) {
            object3 = ((c$a)object).g();
            jg.c.g((View)object3);
            n9 = R$drawable.bg_radius_top_6_color_white_6p;
        } else {
            object3 = this.a.getOptions();
            n9 = object3.size() - n10;
            n9 = n8 == n9 ? R$drawable.bg_radius_bottom_6_color_white_6p : R$color.white_6;
        }
        ((View)object2).setBackgroundResource(n9);
        object = ((c$a)object).i();
        object2 = new b(n8, this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public c$a j(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = f0.c(LayoutInflater.from(((View)object).getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        c$a c$a = new c$a(this, (f0)object);
        return c$a;
    }

    public final void k(a a9) {
        this.c = a9;
    }

    public final void l(d d9) {
        this.b = d9;
    }
}

