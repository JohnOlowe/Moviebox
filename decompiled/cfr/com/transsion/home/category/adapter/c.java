/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.moviedetailapi.R$mipmap;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import ej.f;
import ej.f$b;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

public final class c
extends BaseItemProvider {
    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_cast;
    }

    public void y(BaseViewHolder object, Staff object2) {
        int n8;
        Iterator iterator;
        Object object3;
        int n9;
        Object object4;
        int n10;
        int n11 = 0;
        Object object5 = null;
        int n12 = 1;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int n13 = R$id.iv_cover;
        Object object6 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n13);
        if (object6 != null) {
            n10 = R$mipmap.movie_staff_default_avatar;
            object4 = ((Staff)object2).getAvatarUrl();
            if (object4 != null && (n9 = object4.length()) != 0) {
                object4 = f.a;
                object3 = ((View)object6).getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object3, string2);
                object4 = object4.m((Context)object3);
                object3 = ((Staff)object2).getAvatarUrl();
                if (object3 == null) {
                    object3 = "";
                }
                object4 = object4.g((String)object3);
                iterator = object4.i(n10);
                ((f$b)((Object)iterator)).d((ImageView)object6);
            } else {
                ((AppCompatImageView)object6).setImageResource(n10);
            }
        }
        n13 = R$id.tv_title;
        iterator = ((Staff)object2).getName();
        ((BaseViewHolder)object).setText(n13, (CharSequence)((Object)iterator));
        n13 = R$id.tv_subject_num;
        iterator = StringCompanionObject.a;
        iterator = this.k();
        n9 = R$string.subject_num;
        iterator = ((Context)((Object)iterator)).getString(n9);
        Intrinsics.g(iterator, "getString(...)");
        object4 = ((Staff)object2).getSubjectNum();
        object3 = new Object[n12];
        object3[0] = object4;
        object4 = Arrays.copyOf(object3, n12);
        iterator = String.format((String)((Object)iterator), object4);
        object4 = "format(...)";
        Intrinsics.g(iterator, (String)object4);
        ((BaseViewHolder)object).setText(n13, (CharSequence)((Object)iterator));
        object6 = new StringBuilder();
        iterator = ((Staff)object2).getStaffTypes();
        if (iterator != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object4 = ((StaffType)iterator.next()).getName();
                ((StringBuilder)object6).append((String)object4);
                object4 = "\u2022";
                ((StringBuilder)object6).append((String)object4);
            }
        }
        char[] cArray = new char[n12];
        cArray[0] = n10 = 8226;
        object5 = StringsKt.q1((CharSequence)object6, cArray);
        n12 = R$id.tv_desc;
        ((BaseViewHolder)object).setText(n12, (CharSequence)object5);
        object5 = this.g();
        if (object5 != null) {
            n8 = ((BaseQuickAdapter)object5).g0(object2);
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == 0) {
            n8 = R$id.divider;
            object2 = ((BaseViewHolder)object).getViewOrNull(n8);
            if (object2 != null) {
                jg.c.k((View)object2);
            }
            if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                jg.c.k((View)object2);
            }
            if ((object = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                n8 = R$drawable.bg_category_first_item;
                ((View)object).setBackgroundResource(n8);
            }
        } else {
            n8 = R$id.divider;
            object2 = ((BaseViewHolder)object).getViewOrNull(n8);
            if (object2 != null) {
                jg.c.g((View)object2);
            }
            if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                jg.c.g((View)object2);
            }
            if ((object = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                object2 = this.k();
                n11 = R$color.bg_01;
                n8 = b.getColor((Context)object2, n11);
                ((View)object).setBackgroundColor(n8);
            }
        }
    }
}

