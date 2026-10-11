/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.memberapi.MemberRight;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class g
extends BaseQuickAdapter {
    public static final int F = 8;

    public g(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_product_info;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, MemberRight object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.iv_item_title;
        Object object3 = (AppCompatTextView)((BaseViewHolder)object).getView(n8);
        Object object4 = ((MemberRight)object2).getDescription();
        ((TextView)object3).setText((CharSequence)object4);
        n8 = R$id.iv_item_image;
        object = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            object3 = f.a;
            object4 = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object4, string2);
            object3 = ((f$a)object3).m((Context)object4);
            object2 = ((MemberRight)object2).getIcon();
            object2 = ((f$b)object3).g((String)object2);
            n8 = R$color.black;
            object2 = ((f$b)object2).i(n8);
            n8 = 36;
            object2 = ((f$b)object2).m(n8).c(n8);
            ((f$b)object2).d((ImageView)object);
        }
    }

    public int getItemCount() {
        return this.getData().size();
    }
}

