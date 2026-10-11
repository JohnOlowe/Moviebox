/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.text.a;
import com.transsion.shorttv.base.adapter.BaseBindingQuickAdapter;
import com.transsion.shorttv.bean.DubsInfo;
import kotlin.jvm.internal.Intrinsics;
import ms.f0;

public final class k
extends BaseBindingQuickAdapter {
    public k() {
        super(null, 1, null);
    }

    public f0 H1(LayoutInflater object, ViewGroup viewGroup) {
        Intrinsics.h(object, "inflater");
        Intrinsics.h(viewGroup, "parent");
        object = f0.c(LayoutInflater.from(this.getContext()), viewGroup, false);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * WARNING - void declaration
     */
    public void I1(f0 f02, DubsInfo object) {
        void var4_8;
        Intrinsics.h(f02, "binding");
        Intrinsics.h(object, "item");
        Object object2 = f02.b;
        boolean n8 = ((DubsInfo)object).isSelected();
        ((View)object2).setSelected(n8);
        object2 = f02.c;
        String string2 = ((DubsInfo)object).getLanName();
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        ((TextView)object2).setText(string2);
        object2 = f02.d;
        string2 = ((DubsInfo)object).getLanName();
        if (string2 != null) {
            string3 = string2;
        }
        ((TextView)object2).setText(string3);
        object2 = f02.c;
        string2 = "tvName";
        Intrinsics.g(object2, string2);
        boolean bl = ((DubsInfo)object).isSelected();
        int n9 = 8;
        int n10 = 0;
        if (!bl) {
            boolean bl2 = false;
            string2 = null;
        } else {
            int n11 = n9;
        }
        ((View)object2).setVisibility((int)var4_8);
        object2 = f02.d;
        string2 = "tvNameSelected";
        Intrinsics.g(object2, string2);
        boolean bl3 = ((DubsInfo)object).isSelected();
        if (bl3) {
            n9 = 0;
            string3 = null;
        }
        ((View)object2).setVisibility(n9);
        object = ((DubsInfo)object).getLanName();
        if (object != null) {
            object2 = a.c();
            n10 = ((a)object2).f((String)object) ? 1 : 0;
        }
        f02.b.setLayoutDirection(n10);
    }
}

