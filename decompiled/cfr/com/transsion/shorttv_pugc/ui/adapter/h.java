/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.transsion.shorttv_pugc.base.adapter.BaseBindingQuickAdapter;
import com.transsion.shorttv_pugc.bean.DubsInfo;
import kotlin.jvm.internal.Intrinsics;
import ms.e;

public final class h
extends BaseBindingQuickAdapter {
    public h() {
        super(null, 1, null);
    }

    public e H1(LayoutInflater object, ViewGroup viewGroup) {
        Intrinsics.h(object, "inflater");
        Intrinsics.h(viewGroup, "parent");
        object = e.c(LayoutInflater.from(this.getContext()), viewGroup, false);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void I1(e object, DubsInfo dubsInfo) {
        Intrinsics.h(object, "binding");
        Intrinsics.h(dubsInfo, "item");
        Object object2 = ((e)object).b;
        int n8 = dubsInfo.isSelected();
        ((View)object2).setSelected(n8 != 0);
        object2 = ((e)object).c;
        String string2 = dubsInfo.getLanName();
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        ((TextView)object2).setText(string2);
        object2 = ((e)object).d;
        string2 = dubsInfo.getLanName();
        if (string2 != null) {
            string3 = string2;
        }
        ((TextView)object2).setText(string3);
        object2 = ((e)object).c;
        string2 = "tvName";
        Intrinsics.g(object2, string2);
        n8 = dubsInfo.isSelected();
        int n9 = 8;
        if (n8 == 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n9;
        }
        ((View)object2).setVisibility(n8);
        object = ((e)object).d;
        object2 = "tvNameSelected";
        Intrinsics.g(object, (String)object2);
        boolean bl = dubsInfo.isSelected();
        if (bl) {
            n9 = 0;
            string3 = null;
        }
        ((View)object).setVisibility(n9);
    }
}

