/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import ab.n;
import ab.n$b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.a;
import com.transsion.baseui.widget.PileLayout;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$drawable;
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

public final class d
extends BaseQuickAdapter
implements i {
    private final int F;
    private n G;

    public d(List object) {
        Intrinsics.h(object, "dataList");
        int n8 = R$layout.adapter_hot_room;
        super(n8, (List)object);
        float f9 = 20.0f;
        this.F = n8 = a0.a(f9);
        object = n.a().q(0, f9);
        ab.d d9 = n.m;
        object = ((n$b)object).p(d9).m();
        Intrinsics.g(object, "build(...)");
        this.G = object;
    }

    protected void B1(BaseViewHolder hashMap, RoomItem object) {
        int n8;
        int n9;
        int n10;
        float f9;
        Object object2;
        Object object3;
        Intrinsics.h(hashMap, "holder");
        Intrinsics.h(object, "item");
        int n11 = R$id.iv_cover;
        Object object4 = (ShapeableImageView)((BaseViewHolder)((Object)hashMap)).getView(n11);
        Object object5 = ((RoomItem)object).getAvatar();
        if (object5 != null) {
            object3 = f.a;
            object2 = this.getContext();
            object3 = ((f$a)object3).m((Context)object2);
            object5 = ((f$b)object3).g((String)object5);
            f9 = 48.0f;
            n10 = a0.a(f9);
            object5 = ((f$b)object5).m(n10);
            n9 = a0.a(f9);
            object5 = ((f$b)object5).c(n9);
            ((f$b)object5).d((ImageView)object4);
        }
        n11 = R$id.tv_name;
        object5 = ((RoomItem)object).getName();
        ((BaseViewHolder)((Object)hashMap)).setText(n11, (CharSequence)object5);
        n11 = R$id.tv_desc;
        object5 = ((RoomItem)object).getDescription();
        ((BaseViewHolder)((Object)hashMap)).setText(n11, (CharSequence)object5);
        n11 = R$id.tv_focus_num;
        object5 = ((RoomItem)object).getPostCount();
        n9 = 0;
        f9 = 0.0f;
        object3 = null;
        if (object5 != null) {
            object5 = ((Long)object5).toString();
        } else {
            n8 = 0;
            object5 = null;
        }
        object2 = this.getContext().getResources();
        int n12 = R$string.str_checkin;
        object2 = ((Resources)object2).getString(n12);
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append((String)object5);
        ((StringBuilder)object6).append((String)object2);
        object5 = ((StringBuilder)object6).toString();
        ((BaseViewHolder)((Object)hashMap)).setText(n11, (CharSequence)object5);
        n11 = R$id.pl_member_ic;
        hashMap = (PileLayout)((BaseViewHolder)((Object)hashMap)).getView(n11);
        ((ViewGroup)((Object)hashMap)).removeAllViews();
        object4 = ((RoomItem)object).getMemberAvatars();
        n8 = 0;
        object5 = null;
        if (object4 != null) {
            n11 = object4.size();
        } else {
            n11 = 0;
            object4 = null;
        }
        while (n8 < n11) {
            object2 = ((RoomItem)object).getMemberAvatars();
            if (object2 != null) {
                object2 = (String)object2.get(n8);
            } else {
                n10 = 0;
                object2 = null;
            }
            Object object7 = this.getContext();
            object6 = new ShapeableImageView((Context)object7);
            object7 = a.a;
            Context context = this.getContext();
            float f10 = 1.0f;
            float f11 = ((a)object7).a(context, f10);
            ((ShapeableImageView)object6).setStrokeWidth(f11);
            object7 = this.getContext();
            int n13 = 17170443;
            object7 = b.getColorStateList((Context)object7, n13);
            ((ShapeableImageView)object6).setStrokeColor((ColorStateList)object7);
            object7 = this.G;
            ((ShapeableImageView)object6).setShapeAppearanceModel((n)object7);
            if (object2 != null) {
                object7 = f.a;
                context = this.getContext();
                object7 = ((f$a)object7).m(context);
                object2 = ((f$b)object7).g((String)object2);
                int n14 = this.F;
                object2 = ((f$b)object2).m(n14);
                n14 = this.F;
                object2 = ((f$b)object2).c(n14);
                n14 = R$drawable.ic_avatar_default;
                object2 = ((f$b)object2).i(n14);
                ((f$b)object2).d((ImageView)object6);
            }
            n10 = this.F;
            ((ViewGroup)((Object)hashMap)).addView((View)object6, n10, n10);
            ++n8;
        }
        hashMap = new HashMap<String, Object>();
        object4 = ((RoomItem)object).getGroupId();
        if (object4 == null) {
            object4 = "";
        }
        hashMap.put("group_id", object4);
        object = String.valueOf(this.g0(object));
        hashMap.put("sequence", object);
        com.transsion.baselib.helper.a.a.a("rooms", hashMap);
    }

    public final int C1() {
        return this.F;
    }
}

