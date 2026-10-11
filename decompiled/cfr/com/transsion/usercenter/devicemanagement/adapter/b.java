/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import jw.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class b
extends BaseQuickAdapter {
    public b() {
        int n8 = R$layout.item_linked_device;
        super(n8, null, 2, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void B1(BaseViewHolder object, d d9) {
        int n8;
        String string2;
        Object object2;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(d9, "item");
        int n10 = R$id.deviceIcon;
        Object object3 = (ImageView)((BaseViewHolder)object).getView(n10);
        Object object4 = d9.a();
        if (object4 != null && (n9 = StringsKt.q0((CharSequence)object4)) == 0) {
            object4 = f.a;
            object2 = ((View)object3).getContext();
            string2 = "getContext(...)";
            Intrinsics.g(object2, string2);
            object4 = ((f$a)object4).m((Context)object2);
            object2 = d9.a();
            object4 = ((f$b)object4).g((String)object2);
            n8 = d9.c();
            object4 = ((f$b)object4).i(n8);
            ((f$b)object4).d((ImageView)object3);
        } else {
            n9 = d9.c();
            ((ImageView)object3).setImageResource(n9);
        }
        n10 = R$id.deviceName;
        object4 = d9.d();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        n10 = R$id.currentDeviceTag;
        object3 = ((BaseViewHolder)object).getView(n10);
        n9 = d9.e() ? 1 : 0;
        n8 = 8;
        string2 = null;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            n9 = n8;
        }
        ((View)object3).setVisibility(n9);
        n10 = R$id.loginTimeLayout;
        object3 = ((BaseViewHolder)object).getView(n10);
        n9 = d9.e() ? 1 : 0;
        if (n9 != 0) {
            n9 = n8;
        } else {
            n9 = 0;
            object4 = null;
        }
        ((View)object3).setVisibility(n9);
        n10 = R$id.lastLoginTime;
        object4 = d9.b();
        if (object4 == null) {
            object4 = "";
        }
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        n10 = R$id.deviceDivider;
        object3 = ((BaseViewHolder)object).getView(n10);
        n9 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        List list2 = this.getData();
        int n11 = CollectionsKt.n(list2);
        if (n9 != n11) {
            n9 = 1;
        } else {
            n9 = 0;
            object4 = null;
        }
        if (n9 != 0) {
            n8 = 0;
            object2 = null;
        }
        ((View)object3).setVisibility(n8);
        object = ((RecyclerView$b0)object).itemView;
        object3 = ((View)object).getLayoutParams();
        int n12 = d9.e();
        n12 = n12 != 0 ? 74 : 69;
        n12 = a.b(n12);
        ((ViewGroup.LayoutParams)object3).height = n12;
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
    }
}

