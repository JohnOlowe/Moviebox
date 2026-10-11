/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import ak.s;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.publish.R$layout;
import com.transsion.publish.adapter.SelectLocationAdapter$SelectLocationItemVH;
import com.transsion.room.api.bean.LocationPlace;
import hp.j;
import kotlin.jvm.internal.Intrinsics;

public final class SelectLocationAdapter
extends BaseQuickAdapter {
    private Double F;
    private Double G;

    public SelectLocationAdapter() {
        int n8 = R$layout.item_select_location;
        super(n8, null, 2, null);
    }

    protected void B1(SelectLocationAdapter$SelectLocationItemVH selectLocationAdapter$SelectLocationItemVH, LocationPlace object) {
        double d9;
        double d10;
        double d11;
        double d12;
        int n8;
        Intrinsics.h(selectLocationAdapter$SelectLocationItemVH, "holder");
        Intrinsics.h(object, "item");
        Object object2 = selectLocationAdapter$SelectLocationItemVH.f().c;
        Object object3 = ((LocationPlace)object).getName();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = ((LocationPlace)object).getDistance();
        if ((object2 == null || (n8 = object2.length()) == 0) && (n8 = (int)((d12 = (d11 = (object2 = this.F) != null ? (Double)object2 : d10) - (d10 = 0.0)) == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1))) > 0 && (n8 = (int)((d9 = (d11 = (object2 = this.G) != null ? (Double)object2 : d10) - d10) == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1))) > 0) {
            object2 = this.F;
            if (object2 != null && (object2 = this.G) != null && (object2 = ((LocationPlace)object).getLat()) != null && (object2 = ((LocationPlace)object).getLon()) != null) {
                object3 = s.a;
                object2 = this.F;
                Intrinsics.e(object2);
                double d13 = (Double)object2;
                object2 = this.G;
                Intrinsics.e(object2);
                double d14 = (Double)object2;
                object2 = ((LocationPlace)object).getLat();
                Intrinsics.e(object2);
                double d15 = (Double)object2;
                object2 = ((LocationPlace)object).getLon();
                Intrinsics.e(object2);
                double d16 = (Double)object2;
                object2 = ((s)object3).a(d13, d14, d15, d16);
            } else {
                n8 = 0;
                object2 = null;
            }
        } else {
            object2 = ((LocationPlace)object).getDistance();
        }
        object3 = new StringBuilder();
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = ((LocationPlace)object).getDistance();
            ((StringBuilder)object3).append((String)object2);
            object2 = "\u00b7";
            ((StringBuilder)object3).append((String)object2);
        }
        object = ((LocationPlace)object).getAddress();
        ((StringBuilder)object3).append((String)object);
        selectLocationAdapter$SelectLocationItemVH.f().b.setText((CharSequence)object3);
    }

    protected SelectLocationAdapter$SelectLocationItemVH C1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = j.c(LayoutInflater.from(this.getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        SelectLocationAdapter$SelectLocationItemVH selectLocationAdapter$SelectLocationItemVH = new SelectLocationAdapter$SelectLocationItemVH((j)object);
        return selectLocationAdapter$SelectLocationItemVH;
    }

    public final void D1(Double d9, Double d10) {
        this.F = d9;
        this.G = d10;
    }
}

