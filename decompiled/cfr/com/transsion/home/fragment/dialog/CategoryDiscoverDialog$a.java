/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.NameImage;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$a$a;
import com.transsion.home.fragment.dialog.c;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class CategoryDiscoverDialog$a
extends BaseQuickAdapter {
    private static final CategoryDiscoverDialog$a$a G;
    public static final int H = 0;
    public static final float I = 22.0f;
    public static final float J = 120.0f;
    private final int F;

    static {
        CategoryDiscoverDialog$a$a categoryDiscoverDialog$a$a;
        G = categoryDiscoverDialog$a$a = new CategoryDiscoverDialog$a$a(null);
        H = 8;
    }

    public CategoryDiscoverDialog$a(List list2, int n8) {
        Intrinsics.h(list2, "data");
        int n9 = R$layout.item_category_discover_layout;
        super(n9, list2);
        this.F = n8;
    }

    public static /* synthetic */ Unit B1(AppCompatImageView appCompatImageView, String string2, View view, boolean bl, boolean bl2, long l8) {
        return CategoryDiscoverDialog$a.D1(appCompatImageView, string2, view, bl, bl2, l8);
    }

    private static final Unit D1(AppCompatImageView appCompatImageView, String string2, View view, boolean bl, boolean bl2, long l8) {
        Object object = appCompatImageView.getTag();
        int n8 = Intrinsics.c(object, string2);
        if (n8 == 0) {
            return Unit.a;
        }
        if (!bl) {
            n8 = 8;
            ((View)appCompatImageView).setVisibility(n8);
            appCompatImageView = null;
            view.setVisibility(0);
        }
        return Unit.a;
    }

    protected void C1(BaseViewHolder object, HomeTabItem object2) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n9 = R$id.tvCategoryName;
        Object object3 = ((HomeTabItem)object2).getName();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
        n9 = R$id.tvCategoryName;
        View view = ((BaseViewHolder)object).getView(n9);
        int n10 = R$id.ivCategoryNameImage;
        object3 = (AppCompatImageView)((BaseViewHolder)object).getView(n10);
        view.setVisibility(0);
        int n11 = 8;
        ((View)object3).setVisibility(n11);
        ViewGroup.LayoutParams layoutParams = null;
        ((AppCompatImageView)object3).setImageDrawable(null);
        Object object4 = ((HomeTabItem)object2).getNameImage();
        object4 = object4 != null ? ((NameImage)object4).getUrl() : null;
        if (object4 != null && (n8 = StringsKt.q0((CharSequence)object4)) == 0) {
            int n12;
            float f9;
            object = ((RecyclerView$b0)object).itemView.getContext();
            float f10 = 120.0f;
            n8 = a0.a(f10);
            float f11 = 22.0f;
            int n13 = a0.a(f11);
            if ((object2 = ((HomeTabItem)object2).getNameImage()) != null && (object2 = ((NameImage)object2).getWidth()) != null) {
                f9 = ((Integer)object2).intValue();
                n12 = a0.a(f9);
                object2 = n12;
            } else {
                n12 = 0;
                object2 = null;
                f9 = 0.0f;
            }
            if (object2 != null) {
                n12 = RangesKt.i((Integer)object2, n8);
            } else {
                n12 = -2;
                f9 = 0.0f / 0.0f;
            }
            ViewGroup.LayoutParams layoutParams2 = ((View)object3).getLayoutParams();
            boolean bl = layoutParams2 instanceof ConstraintLayout$b;
            if (bl) {
                layoutParams = layoutParams2;
                layoutParams = (ConstraintLayout$b)layoutParams2;
            }
            if (layoutParams != null) {
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n12;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n13;
                ((View)object3).setLayoutParams(layoutParams);
            }
            ((View)object3).setTag(object4);
            ((View)object3).setVisibility(0);
            view.setVisibility(n11);
            object2 = f.a;
            Intrinsics.e(object);
            object = ((f$a)object2).m((Context)object).g((String)object4);
            n12 = R$color.transparent;
            object = ((f$b)object).i(n12);
            object2 = new c((AppCompatImageView)object3, (String)object4, view);
            object = ((f$b)object).b((Function3)object2);
            ((f$b)object).d((ImageView)object3);
        }
    }
}

