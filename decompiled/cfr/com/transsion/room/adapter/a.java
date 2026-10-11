/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import android.content.Context;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseQuickAdapter
implements i {
    public a(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.adapter_my_room;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, RoomItem object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.iv_cover;
        ShapeableImageView shapeableImageView = (ShapeableImageView)((BaseViewHolder)object).getView(n8);
        int n9 = R$id.tv_name;
        Object object3 = ((RoomItem)object2).getName();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
        n9 = R$id.tv_focus_num;
        object3 = ((RoomItem)object2).getUserCount();
        object3 = object3 != null ? ((Long)object3).toString() : null;
        Object object4 = this.getContext();
        int n10 = R$string.check_in;
        object4 = ((Context)object4).getString(n10);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object4);
        object3 = stringBuilder.toString();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
        object = ((RoomItem)object2).getAvatar();
        if (object != null) {
            object2 = f.a;
            Context context = shapeableImageView.getContext();
            object3 = "getContext(...)";
            Intrinsics.g(context, (String)object3);
            object2 = ((f$a)object2).m(context);
            object = ((f$b)object2).g((String)object);
            float f9 = 48.0f;
            n9 = a0.a(f9);
            object = ((f$b)object).m(n9);
            int n11 = a0.a(f9);
            object = ((f$b)object).c(n11);
            ((f$b)object).d(shapeableImageView);
        }
    }
}

