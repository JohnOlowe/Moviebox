/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$n;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.flexbox.FlexboxLayout$LayoutParams;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.GradeGroup;
import com.transsion.home.bean.GradeItem;
import com.transsion.home.fragment.dialog.GradeSelectDialog;
import com.transsion.home.fragment.dialog.h;
import jg.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

final class GradeSelectDialog$b
extends BaseQuickAdapter {
    private final Function1 F;
    private final Function0 G;
    private String H;
    private final int I;
    private final int J;
    private final int K;
    private final float L;
    final /* synthetic */ GradeSelectDialog M;

    public GradeSelectDialog$b(GradeSelectDialog gradeSelectDialog, String string2, Function1 function1, Function0 function0) {
        float f9;
        Intrinsics.h(string2, "initialSelectedId");
        Intrinsics.h(function1, "onGradeClick");
        Intrinsics.h(function0, "onDismiss");
        this.M = gradeSelectDialog;
        int n8 = R$layout.item_grade_group;
        super(n8, null, 2, null);
        this.F = function1;
        this.G = function0;
        this.H = string2;
        this.I = n8 = a0.a(12.0f);
        int n9 = y.e();
        this.J = n9 = (n9 - (n8 *= 4)) / 3;
        this.K = n8 = a0.a(44.0f);
        this.L = f9 = (float)a0.a(999.0f);
    }

    public static /* synthetic */ void B1(GradeSelectDialog$b gradeSelectDialog$b, GradeItem gradeItem, View view) {
        GradeSelectDialog$b.G1(gradeSelectDialog$b, gradeItem, view);
    }

    private final void C1(TnTextView tnTextView, boolean bl) {
        Object object;
        Object object2 = tnTextView.getContext();
        float f9 = this.L;
        if (bl) {
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            int n8 = R$color.brand_new_gradient_start_20;
            n8 = b.getColor((Context)object2, n8);
            int n9 = R$color.brand_new_gradient_end_20;
            int n10 = b.getColor((Context)object2, n9);
            object2 = new int[]{n8, n10};
            object = new GradientDrawable(orientation, (int[])object2);
            ((GradientDrawable)object).setCornerRadius(f9);
        } else {
            object = new GradientDrawable();
            Object var6_7 = null;
            ((GradientDrawable)object).setShape(0);
            ((GradientDrawable)object).setCornerRadius(f9);
            int n11 = R$color.white_10;
            int n12 = b.getColor((Context)object2, n11);
            ((GradientDrawable)object).setColor(n12);
        }
        tnTextView.setBackground((Drawable)object);
        object = a.c(this.getContext());
        tnTextView.setTypeface((Typeface)object);
    }

    private final void D1(GradientTextView gradientTextView, Context context, boolean bl) {
        int n8 = R$color.white_80;
        n8 = b.getColor(context, n8);
        int n9 = R$color.brand_new_gradient_start;
        n9 = b.getColor(context, n9);
        int n10 = R$color.brand_new_gradient_center;
        n10 = b.getColor(context, n10);
        int n11 = R$color.brand_new_gradient_end;
        int n12 = b.getColor(context, n11);
        if (!bl) {
            n9 = n8;
        }
        if (!bl) {
            n10 = n8;
        }
        if (bl) {
            n8 = n12;
        }
        gradientTextView.setGradientColors(n9, n10, n8);
    }

    private final GradientTextView F1(Context object, GradeItem gradeItem) {
        GradientTextView gradientTextView;
        int n8 = 6;
        int n9 = 0;
        String string2 = null;
        int n10 = 0;
        Object object2 = gradientTextView;
        Object object3 = object;
        gradientTextView = new GradientTextView((Context)object, null, 0, n8, null);
        boolean bl2 = false;
        object2 = null;
        if (gradeItem != null) {
            object3 = gradeItem.getName();
        } else {
            boolean bl = false;
            object3 = null;
        }
        gradientTextView.setText((CharSequence)object3);
        gradientTextView.setTextSize(14.0f);
        int n11 = 17;
        gradientTextView.setGravity(n11);
        n9 = this.J;
        n10 = this.K;
        object3 = new FlexboxLayout$LayoutParams(n9, n10);
        n9 = this.I;
        n10 = 0;
        ((ViewGroup.MarginLayoutParams)object3).setMargins(0, 0, n9, n9);
        gradientTextView.setLayoutParams((ViewGroup.LayoutParams)object3);
        if (gradeItem != null) {
            object3 = gradeItem.getGrade();
        } else {
            boolean bl = false;
            object3 = null;
        }
        string2 = this.H;
        boolean bl = Intrinsics.c(object3, string2);
        this.C1(gradientTextView, bl);
        if (gradeItem != null) {
            object2 = gradeItem.getGrade();
        }
        object3 = this.H;
        bl2 = Intrinsics.c(object2, object3);
        this.D1(gradientTextView, (Context)object, bl2);
        object = new h(this, gradeItem);
        gradientTextView.setOnClickListener((View.OnClickListener)object);
        return gradientTextView;
    }

    private static final void G1(GradeSelectDialog$b gradeSelectDialog$b, GradeItem gradeItem, View view) {
        gradeSelectDialog$b.I1(gradeItem);
    }

    private final void I1(GradeItem object) {
        boolean bl;
        Object object2;
        if (object != null) {
            object2 = ((GradeItem)object).getGrade();
        } else {
            bl = false;
            object2 = null;
        }
        Object object3 = this.H;
        bl = Intrinsics.c(object2, object3);
        if (bl) {
            this.G.invoke();
            return;
        }
        object2 = "";
        if (object == null || (object3 = ((GradeItem)object).getGrade()) == null) {
            object3 = object2;
        }
        this.H = object3;
        this.notifyDataSetChanged();
        this.F.invoke(object);
        object3 = this.M;
        if (object != null && (object = ((GradeItem)object).getGrade()) != null) {
            object2 = object;
        }
        GradeSelectDialog.t0((GradeSelectDialog)object3, (String)object2);
    }

    protected void E1(BaseViewHolder object, GradeGroup iterator) {
        String string2;
        int n8;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(iterator, "item");
        Object object2 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        int n10 = object2 instanceof RecyclerView$n;
        if (n10 != 0) {
            object2 = (RecyclerView$n)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        n10 = 0;
        Object object3 = null;
        if (object2 != null) {
            float f9;
            n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
            if (n8 == 0) {
                n8 = 0;
                string2 = null;
                f9 = 0.0f;
            } else {
                f9 = 20.0f;
                n8 = a0.a(f9);
            }
            ((ViewGroup.MarginLayoutParams)object2).topMargin = n8;
        }
        ((RecyclerView$b0)object).itemView.setLayoutParams((ViewGroup.LayoutParams)object2);
        n9 = R$id.tvGroupName;
        object2 = (TnTextView)((BaseViewHolder)object).getView(n9);
        string2 = ((GradeGroup)((Object)iterator)).getTitle();
        if (string2 != null && (n8 = string2.length()) != 0) {
            ((View)object2).setVisibility(0);
            object3 = ((GradeGroup)((Object)iterator)).getTitle();
            ((TextView)object2).setText((CharSequence)object3);
        } else {
            n10 = 8;
            ((View)object2).setVisibility(n10);
        }
        n9 = R$id.flexboxGrades;
        object = (FlexboxLayout)((BaseViewHolder)object).getView(n9);
        ((ViewGroup)object).removeAllViews();
        iterator = ((GradeGroup)((Object)iterator)).getGrades();
        if (iterator != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object2 = (GradeItem)iterator.next();
                object3 = ((View)object).getContext();
                string2 = "getContext(...)";
                Intrinsics.g(object3, string2);
                object2 = this.F1((Context)object3, (GradeItem)object2);
                ((ViewGroup)object).addView((View)object2);
            }
        }
    }

    public final String H1() {
        return this.H;
    }
}

