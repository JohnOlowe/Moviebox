/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;

final class s$d
extends BaseItemProvider {
    private final Integer e;

    public s$d(Integer n8) {
        this.e = n8;
    }

    public void b(BaseViewHolder object, Object object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = object2 instanceof Subject;
        if (n8 != 0) {
            n8 = R$id.iv_cover;
            object3 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
            if (object3 != null) {
                Object object4;
                Object object5;
                int n9;
                int n10;
                Object object6 = this.e;
                if (object6 != null && (n10 = ((Integer)object6).intValue()) == (n9 = 6)) {
                    object6 = ((View)object3).getLayoutParams();
                    n9 = object6 instanceof ConstraintLayout$b;
                    object5 = null;
                    if (n9 != 0) {
                        object6 = (ConstraintLayout$b)object6;
                    } else {
                        n10 = 0;
                        object6 = null;
                    }
                    if (object6 != null) {
                        ((ConstraintLayout$b)object6).I = object4 = "h,160:90";
                        object5 = object6;
                    }
                    ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object5);
                }
                object6 = f.a;
                object4 = ((View)object3).getContext();
                Intrinsics.g(object4, "getContext(...)");
                object6 = ((f$a)object6).m((Context)object4);
                object4 = object2;
                object4 = (Subject)object2;
                object5 = ((Subject)object4).getCover();
                Object object7 = "";
                if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                    object5 = object7;
                }
                object6 = ((f$b)object6).g((String)object5);
                if ((object4 = ((Subject)object4).getCover()) != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
                    object7 = object4;
                }
                object6 = ((f$b)object6).l((String)object7);
                ((f$b)object6).d((ImageView)object3);
            }
            if ((object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.tv_title)) != null) {
                object2 = ((Subject)object2).getTitle();
                ((TextView)object).setText((CharSequence)object2);
            }
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.movie_staff_item_subject;
    }
}

