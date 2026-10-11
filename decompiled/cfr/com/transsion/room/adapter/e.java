/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.helper.a;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class e
extends BaseQuickAdapter
implements i {
    public e(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.adapter_personal_room;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder hashMap, RoomItem object) {
        int n8;
        Object object2;
        Object object3;
        Intrinsics.h(hashMap, "holder");
        Intrinsics.h(object, "item");
        int n9 = R$id.iv_cover;
        Object object4 = (ShapeableImageView)((BaseViewHolder)((Object)hashMap)).getView(n9);
        Object object5 = ((RoomItem)object).getAvatar();
        if (object5 != null) {
            object3 = f.a;
            object2 = this.getContext();
            object3 = ((f$a)object3).m((Context)object2);
            object5 = ((f$b)object3).g((String)object5);
            float f9 = 46.0f;
            n8 = a0.a(f9);
            object5 = ((f$b)object5).m(n8);
            int n10 = a0.a(f9);
            object5 = ((f$b)object5).c(n10);
            ((f$b)object5).d((ImageView)object4);
        }
        n9 = R$id.tv_name;
        object5 = ((RoomItem)object).getName();
        ((BaseViewHolder)((Object)hashMap)).setText(n9, (CharSequence)object5);
        n9 = R$id.tv_focus_num;
        object5 = ((RoomItem)object).getUserCount();
        object5 = object5 != null ? ((Long)object5).toString() : null;
        object3 = this.getContext();
        n8 = R$string.check_in;
        object3 = ((Context)object3).getString(n8);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object5);
        ((StringBuilder)object2).append((String)object3);
        object5 = ((StringBuilder)object2).toString();
        ((BaseViewHolder)((Object)hashMap)).setText(n9, (CharSequence)object5);
        object4 = ((RoomItem)object).getNewPostCount();
        long l8 = 0L;
        long l9 = object4 != null ? (Long)object4 : l8;
        n9 = R$id.tv_post_num;
        boolean bl = true;
        ((BaseViewHolder)((Object)hashMap)).setVisible(n9, bl);
        n9 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (n9 <= 0) {
            n9 = R$id.tv_post_num;
            object5 = null;
            ((BaseViewHolder)((Object)hashMap)).setVisible(n9, false);
        } else {
            long l10 = 99;
            long l11 = l9 - l10;
            n9 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n9 > 0) {
                n9 = R$id.tv_post_num;
                object5 = "99+";
                ((BaseViewHolder)((Object)hashMap)).setText(n9, (CharSequence)object5);
            } else {
                n9 = R$id.tv_post_num;
                object5 = String.valueOf(l9);
                ((BaseViewHolder)((Object)hashMap)).setText(n9, (CharSequence)object5);
            }
        }
        hashMap = new HashMap<String, Object>();
        object4 = ((RoomItem)object).getGroupId();
        if (object4 == null) {
            object4 = "";
        }
        hashMap.put("group_id", object4);
        object = String.valueOf(this.g0(object));
        hashMap.put("sequence", object);
        a.a.a("rooms", hashMap);
    }
}

