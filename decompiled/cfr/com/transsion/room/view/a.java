/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public a(List list2) {
        Intrinsics.h(list2, "imageList");
        int n8 = R$layout.adapter_image;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, Image object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.iv_image;
        object = (ShapeableImageView)((BaseViewHolder)object).getView(n8);
        Object object3 = ((Image)object2).getWidth();
        int n9 = 0;
        float f9 = 0.0f;
        if (object3 != null) {
            n8 = (Integer)object3;
        } else {
            n8 = 0;
            object3 = null;
        }
        Object object4 = ((Image)object2).getHeight();
        if (object4 != null) {
            n9 = (Integer)object4;
        }
        if (n8 != 0 && n9 != 0) {
            object4 = this.getData();
            int n10 = object4.size();
            int n11 = 1;
            float f10 = Float.MIN_VALUE;
            if (n10 == n11) {
                if (n8 > n9) {
                    n10 = y.e();
                    f10 = 32.0f;
                    n11 = a0.a(f10);
                    n9 = n9 * (n10 -= n11) / n8;
                } else {
                    float f11 = 288.0f;
                    n10 = a0.a(f11);
                    n8 = n8 * n10 / n9;
                    n9 = n10;
                    n10 = n8;
                }
                object3 = ((View)object).getLayoutParams();
                ((ViewGroup.LayoutParams)object3).width = n10;
            } else {
                n8 = y.e();
                f9 = 48.0f;
                n9 = a0.a(f9);
                n8 -= n9;
                n10 = n9 = n8 / 3;
            }
            object3 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n9;
            object2 = ((Image)object2).getUrl();
            if (object2 != null) {
                object3 = f.a;
                Context context = ((View)object).getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(context, string2);
                object3 = ((f$a)object3).m(context);
                object2 = ((f$b)object3).g((String)object2).m(n10).c(n9);
                ((f$b)object2).d((ImageView)object);
            }
        }
    }
}

