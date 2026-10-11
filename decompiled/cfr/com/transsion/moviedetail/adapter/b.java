/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.bean.Staff;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseQuickAdapter {
    public b(List list2) {
        Intrinsics.h(list2, "staffList");
        int n8 = R$layout.adapter_crew_related;
        list2 = CollectionsKt.U0(list2);
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, Staff object2) {
        float f9;
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Context context = this.getContext();
        int n9 = com.transsion.baseui.util.b.a(context);
        int n10 = R$id.tv_staff_name;
        Object object3 = (TextView)((BaseViewHolder)object).getView(n10);
        Object object4 = ((Staff)object2).getName();
        int n11 = 1;
        float f10 = Float.MIN_VALUE;
        int n12 = 0;
        float f11 = 0.0f;
        if (object4 != null && (n8 = object4.length()) != 0) {
            n8 = 0;
            object4 = null;
            f9 = 0.0f;
        } else {
            n8 = n11;
            f9 = f10;
        }
        int n13 = 8;
        float f12 = 1.1E-44f;
        if (n8 == 0) {
            n8 = 0;
            object4 = null;
            f9 = 0.0f;
        } else {
            n8 = n13;
            f9 = f12;
        }
        ((View)object3).setVisibility(n8);
        object4 = ((Staff)object2).getName();
        ((TextView)object3).setText((CharSequence)object4);
        n10 = R$id.tv_staff_job;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        object4 = ((Staff)object2).getCharacter();
        if (object4 != null && (n8 = object4.length()) != 0) {
            n11 = 0;
            f10 = 0.0f;
        }
        if (n11 != 0) {
            n12 = n13;
            f11 = f12;
        }
        ((View)object3).setVisibility(n12);
        object4 = ((Staff)object2).getCharacter();
        ((TextView)object3).setText((CharSequence)object4);
        n10 = R$id.iv_staff_avatar;
        object = (ImageView)((BaseViewHolder)object).getView(n10);
        n10 = 1065353216;
        float f13 = 1.0f;
        n8 = 0x40000000;
        f9 = 2.0f;
        if (n9 != 0) {
            n11 = n8;
            f10 = f9;
        } else {
            n11 = n10;
            f10 = f13;
        }
        n12 = 1122762752;
        f11 = 118.0f;
        n11 = a0.a(f10 *= f11);
        if (n9 != 0) {
            n10 = n8;
            f13 = f9;
        }
        float f14 = 88.0f;
        n9 = a0.a(f13 *= f14);
        object3 = ((View)object).getLayoutParams();
        ((ViewGroup.LayoutParams)object3).height = n11;
        ((ViewGroup.LayoutParams)object3).width = n9;
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
        object3 = ((Staff)object2).getAvatarUrl();
        if (object3 != null && (n10 = object3.length()) != 0) {
            object3 = f.a;
            object4 = this.getContext();
            object3 = ((f$a)object3).m((Context)object4);
            object2 = ((Staff)object2).getAvatarUrl();
            object2 = ((f$b)object3).g((String)object2).m(n9).c(n11);
            ((f$b)object2).d((ImageView)object);
        }
    }
}

