/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.y;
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

public final class a
extends BaseQuickAdapter {
    private final int F;

    public a(List list2) {
        int n8;
        Intrinsics.h(list2, "staffList");
        int n9 = R$layout.adapter_crew;
        list2 = CollectionsKt.U0(list2);
        super(n9, list2);
        this.F = n8 = y.e();
    }

    protected void B1(BaseViewHolder object, Staff object2) {
        Object object3;
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n9 = R$id.tv_staff_name;
        TextView textView = (TextView)((BaseViewHolder)object).getView(n9);
        String string2 = ((Staff)object2).getName();
        int n10 = 1;
        int n11 = 0;
        Context context = null;
        if (string2 != null && (n8 = string2.length()) != 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n10;
        }
        int n12 = 8;
        if (n8 == 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n12;
        }
        textView.setVisibility(n8);
        string2 = ((Staff)object2).getName();
        textView.setText(string2);
        n9 = R$id.tv_staff_job;
        textView = (TextView)((BaseViewHolder)object).getView(n9);
        string2 = ((Staff)object2).getCharacter();
        if (string2 != null && (n8 = string2.length()) != 0) {
            n10 = 0;
            object3 = null;
        }
        if (n10 != 0) {
            n11 = n12;
        }
        textView.setVisibility(n11);
        string2 = ((Staff)object2).getCharacter();
        textView.setText(string2);
        n9 = R$id.iv_staff_avatar;
        object = (ImageView)((BaseViewHolder)object).getView(n9);
        n9 = this.F / 4;
        n8 = n9 * 4 / 3;
        object3 = f.a;
        context = this.getContext();
        object3 = ((f$a)object3).m(context);
        object2 = ((Staff)object2).getAvatarUrl();
        ((f$b)object3).g((String)object2).m(n9).c(n8).d((ImageView)object);
    }

    public void w0(BaseViewHolder baseViewHolder, int n8) {
        Intrinsics.h(baseViewHolder, "holder");
        super.w0(baseViewHolder, n8);
    }
}

