/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.flexbox.FlexboxLayout$LayoutParams;
import com.google.android.material.slider.RangeSlider;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv._channel.model.ShortTvFilterVal;
import com.transsion.shorttv._channel.model.ShortTvItem;
import com.transsion.shorttv._channel.model.ShortTvRangeValue;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView$a;
import com.transsion.shorttv._channel.ui.widget.a;
import com.transsion.shorttv._channel.ui.widget.a$a;
import com.transsion.shorttv._channel.ui.widget.a$c;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sr.f;
import sr.g;

public final class a$b
extends RecyclerView$Adapter {
    private final List a;
    private final Map b;
    private final int c;
    private final int d;
    final /* synthetic */ a e;

    public a$b(a a9, List list2, Map map2) {
        Intrinsics.h(list2, "items");
        Intrinsics.h(map2, "selectItems");
        this.e = a9;
        this.a = list2;
        this.b = map2;
        this.d = 1;
    }

    public static /* synthetic */ void g(a$b a$b, ShortTvItem shortTvItem, ShortTvFilterVal shortTvFilterVal, int n8, View view) {
        a$b.j(a$b, shortTvItem, shortTvFilterVal, n8, view);
    }

    public static /* synthetic */ void h(RecyclerView$b0 recyclerView$b0, a$b a$b, ShortTvItem shortTvItem, RangeSlider rangeSlider, float f9, boolean bl) {
        a$b.k(recyclerView$b0, a$b, shortTvItem, rangeSlider, f9, bl);
    }

    private final View i(String object, boolean bl, int n8) {
        Object object2;
        Object object3 = this.e.getContext();
        LinearLayout linearLayout = new LinearLayout((Context)object3);
        int n9 = 17;
        linearLayout.setGravity(n9);
        object3 = new GradientDrawable();
        int n10 = 0;
        ((GradientDrawable)object3).setShape(0);
        float f9 = a0.a(100.0f);
        ((GradientDrawable)object3).setCornerRadius(f9);
        int n11 = -1;
        f9 = 0.0f / 0.0f;
        int n12 = 1065353216;
        float f10 = 1.0f;
        if (bl) {
            int n13 = a0.a(f10);
            ((GradientDrawable)object3).setStroke(n13, n11);
            object2 = linearLayout.getContext().getResources();
            n10 = R$color.short_tv_white_40;
            int n14 = ((Resources)object2).getColor(n10);
            ((GradientDrawable)object3).setColor(n14);
        } else {
            int n15 = a0.a(f10);
            Resources resources = linearLayout.getContext().getResources();
            int n16 = R$color.short_tv_gray_light_40;
            n12 = resources.getColor(n16);
            ((GradientDrawable)object3).setStroke(n15, n12);
            ((GradientDrawable)object3).setColor(0);
        }
        linearLayout.setBackground((Drawable)object3);
        object3 = this.e.getContext();
        object2 = new TextView((Context)object3);
        ((TextView)object2).setText((CharSequence)object);
        ((TextView)object2).setTextSize(14.0f);
        ((TextView)object2).setTextColor(n11);
        object = Typeface.DEFAULT;
        ((TextView)object2).setTypeface((Typeface)object);
        linearLayout.addView((View)object2);
        return linearLayout;
    }

    private static final void j(a$b a$b, ShortTvItem object, ShortTvFilterVal object2, int n8, View object3) {
        object3 = a$b.b;
        object = ((ShortTvItem)object).getFilterType();
        object2 = ((ShortTvFilterVal)object2).getId();
        object3.put(object, object2);
        a$b.notifyItemChanged(n8);
    }

    private static final void k(RecyclerView$b0 object, a$b object2, ShortTvItem object3, RangeSlider object4, float f9, boolean n8) {
        Intrinsics.h(object4, "slider");
        object4 = ((RangeSlider)object4).getValues();
        Object object5 = "getValues(...)";
        Intrinsics.g(object4, (String)object5);
        int n9 = object4.size();
        n8 = 2;
        float f10 = 2.8E-45f;
        if (n9 >= n8) {
            n9 = 0;
            object5 = (Float)object4.get(0);
            object4 = (Float)object4.get(1);
            object = (a$c)object;
            Object object6 = ((a$c)object).h();
            float f11 = ((Float)object5).floatValue();
            int n10 = (int)f11;
            String string2 = String.valueOf(n10);
            ((TextView)object6).setText(string2);
            object = ((a$c)object).f();
            f10 = ((Float)object4).floatValue();
            n8 = (int)f10;
            object6 = String.valueOf(n8);
            ((TextView)object).setText((CharSequence)object6);
            object = ((a$b)object2).b;
            object2 = ((ShortTvItem)object3).getFilterType();
            object3 = ShortTvPopupFilterView.Companion;
            Intrinsics.e(object5);
            f9 = ((Float)object5).floatValue();
            Intrinsics.e(object4);
            float f12 = ((Float)object4).floatValue();
            object3 = ((ShortTvPopupFilterView$a)object3).a(f9, f12);
            object.put(object2, object3);
        }
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int n8) {
        List list2 = this.a;
        ShortTvRangeValue shortTvRangeValue = ((ShortTvItem)list2.get(n8)).getRangeVals();
        n8 = shortTvRangeValue != null ? this.d : this.c;
        return n8;
    }

    public void onBindViewHolder(RecyclerView$b0 recyclerView$b0, int n8) {
        int n9 = 1;
        int n10 = 2;
        Intrinsics.h(recyclerView$b0, "holder");
        ShortTvItem shortTvItem = (ShortTvItem)this.a.get(n8);
        int n11 = recyclerView$b0 instanceof a$a;
        if (n11 != 0) {
            boolean bl;
            recyclerView$b0 = (a$a)recyclerView$b0;
            Object object = ((a$a)recyclerView$b0).g();
            Object object2 = shortTvItem.getTitle();
            ((TextView)object).setText((CharSequence)object2);
            ((a$a)recyclerView$b0).f().removeAllViews();
            object = this.e.getContext().getResources().getDisplayMetrics();
            n11 = ((DisplayMetrics)object).widthPixels;
            float f9 = 44.0f;
            int n12 = a0.a(f9);
            n11 = (n11 - n12) / n10;
            object2 = ((Iterable)shortTvItem.getFilterValsV2()).iterator();
            int n13 = 0;
            FlexboxLayout flexboxLayout = null;
            float f10 = 0.0f;
            while (bl = object2.hasNext()) {
                Object object3 = object2.next();
                int n14 = n13 + 1;
                if (n13 < 0) {
                    CollectionsKt.u();
                }
                object3 = (ShortTvFilterVal)object3;
                Object object4 = this.b;
                Object object5 = shortTvItem.getFilterType();
                object4 = object4.get(object5);
                object5 = ((ShortTvFilterVal)object3).getId();
                boolean bl2 = Intrinsics.c(object4, object5);
                object5 = ((ShortTvFilterVal)object3).getName();
                object4 = this.i((String)object5, bl2, n11);
                object5 = new f(this, shortTvItem, (ShortTvFilterVal)object3, n8);
                ((View)object4).setOnClickListener((View.OnClickListener)object5);
                int n15 = a0.a(32.0f);
                object3 = new FlexboxLayout$LayoutParams(n11, n15);
                n15 = 0x41400000;
                float f11 = 12.0f;
                ((ViewGroup.MarginLayoutParams)object3).rightMargin = (n13 %= n10) == 0 ? (n13 = a0.a(f11)) : 0;
                ((ViewGroup.MarginLayoutParams)object3).bottomMargin = n13 = a0.a(f11);
                ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object3);
                flexboxLayout = ((a$a)recyclerView$b0).f();
                flexboxLayout.addView((View)object4);
                n13 = n14;
            }
        } else {
            n8 = recyclerView$b0 instanceof a$c;
            if (n8 != 0) {
                Float f12;
                Object object;
                Object object6 = recyclerView$b0;
                object6 = (a$c)recyclerView$b0;
                Object object7 = ((a$c)object6).i();
                Object object8 = shortTvItem.getTitle();
                ((TextView)object7).setText((CharSequence)object8);
                object7 = shortTvItem.getRangeVals();
                if (object7 == null) {
                    return;
                }
                object8 = ((a$c)object6).g();
                float f13 = ((ShortTvRangeValue)object7).getMinVal();
                ((RangeSlider)object8).setValueFrom(f13);
                object8 = ((a$c)object6).g();
                f13 = ((ShortTvRangeValue)object7).getMaxVal();
                ((RangeSlider)object8).setValueTo(f13);
                object8 = ((a$c)object6).g();
                int n16 = 1065353216;
                f13 = 1.0f;
                ((RangeSlider)object8).setStepSize(f13);
                object8 = this.b;
                Object object9 = shortTvItem.getFilterType();
                object9 = object8 = object8.get(object9);
                object9 = (String)object8;
                if (object9 != null) {
                    object = new String[]{","};
                    int n17 = 6;
                    float f14 = 8.4E-45f;
                    boolean bl = false;
                    f12 = null;
                    boolean bl3 = false;
                    Object var17_27 = null;
                    object8 = StringsKt.S0((CharSequence)object9, object, false, 0, n17, null);
                } else {
                    boolean bl = false;
                    float f15 = 0.0f;
                    object8 = null;
                }
                f13 = object8 != null && (object9 = (String)CollectionsKt.l0((List)object8, 0)) != null && (object9 = StringsKt.t((String)object9)) != null ? ((Float)object9).floatValue() : ((ShortTvRangeValue)object7).getMinVal();
                float f16 = object8 != null && (object8 = (String)CollectionsKt.l0((List)object8, n9)) != null && (object8 = StringsKt.t((String)object8)) != null ? ((Float)object8).floatValue() : ((ShortTvRangeValue)object7).getMaxVal();
                object8 = ((a$c)object6).g();
                object = Float.valueOf(f13);
                f12 = Float.valueOf(f16);
                Object object10 = new Float[n10];
                object10[0] = object;
                object10[n9] = f12;
                ((RangeSlider)object8).setValues((Float)object10);
                Object object11 = ((a$c)object6).h();
                object10 = String.valueOf((int)f13);
                ((TextView)object11).setText((CharSequence)object10);
                object11 = ((a$c)object6).f();
                n10 = (int)f16;
                object10 = String.valueOf(n10);
                ((TextView)object11).setText((CharSequence)object10);
                object6 = ((a$c)object6).g();
                object11 = new g(recyclerView$b0, this, shortTvItem);
                ((RangeSlider)object6).addOnChangeListener((com.google.android.material.slider.a)object11);
            }
        }
    }

    public RecyclerView$b0 onCreateViewHolder(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = this.e.getContext();
        LinearLayout linearLayout = new LinearLayout((Context)object);
        int n9 = 1;
        linearLayout.setOrientation(n9);
        int n10 = -1;
        int n11 = -2;
        Object object2 = new ViewGroup.LayoutParams(n10, n11);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)object2);
        float f9 = 16.0f;
        int n12 = a0.a(f9);
        linearLayout.setPadding(0, 0, 0, n12);
        Object object3 = this.e.getContext();
        Object object4 = new TextView((Context)object3);
        ((TextView)object4).setTextSize(f9);
        ((TextView)object4).setTextColor(n10);
        object2 = Typeface.DEFAULT;
        ((TextView)object4).setTypeface((Typeface)object2);
        f9 = 12.0f;
        int n13 = a0.a(f9);
        ((TextView)object4).setPadding(0, 0, 0, n13);
        linearLayout.addView((View)object4);
        n13 = this.c;
        if (n8 == n13) {
            object2 = this.e.getContext();
            FlexboxLayout flexboxLayout = new FlexboxLayout((Context)object2);
            flexboxLayout.setFlexDirection(0);
            flexboxLayout.setFlexWrap(n9);
            linearLayout.addView(flexboxLayout);
            object = new a$a(linearLayout, (TextView)object4, flexboxLayout);
            return object;
        }
        object3 = this.e.getContext();
        LinearLayout linearLayout2 = new LinearLayout((Context)object3);
        linearLayout2.setOrientation(n9);
        object3 = new ViewGroup.LayoutParams(n10, n11);
        linearLayout2.setLayoutParams((ViewGroup.LayoutParams)object3);
        Object object5 = this.e.getContext();
        object3 = new RangeSlider((Context)object5);
        object5 = Float.valueOf(0.0f);
        Object object6 = Float.valueOf(100.0f);
        Object object7 = new Float[2];
        object7[0] = object5;
        object7[n9] = object6;
        ((RangeSlider)object3).setValues((Float[])object7);
        object = ColorStateList.valueOf(n10);
        ((RangeSlider)object3).setTrackActiveTintList((ColorStateList)object);
        object = ((View)object3).getContext().getResources();
        n11 = R$color.short_tv_white_40;
        object = ColorStateList.valueOf(((Resources)object).getColor(n11));
        ((RangeSlider)object3).setTrackInactiveTintList((ColorStateList)object);
        object = ColorStateList.valueOf(n10);
        ((RangeSlider)object3).setThumbTintList((ColorStateList)object);
        ((RangeSlider)object3).setTickVisible(false);
        object5 = this.e.getContext();
        object = new LinearLayout((Context)object5);
        ((LinearLayout)object).setOrientation(0);
        object5 = this.e.getContext();
        object6 = new TextView((Context)object5);
        ((TextView)object6).setTextSize(f9);
        ((TextView)object6).setTextColor(n10);
        object5 = Typeface.DEFAULT_BOLD;
        ((TextView)object6).setTypeface((Typeface)object5);
        Context context = this.e.getContext();
        object7 = new TextView(context);
        ((TextView)object7).setTextSize(f9);
        ((TextView)object7).setTextColor(n10);
        ((TextView)object7).setTypeface((Typeface)object5);
        ((ViewGroup)object).addView((View)object6);
        Object object8 = this.e.getContext();
        object2 = new View((Context)object8);
        object8 = new LinearLayout.LayoutParams(0, 0, 1.0f);
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object8);
        ((ViewGroup)object).addView((View)object2);
        ((ViewGroup)object).addView((View)object7);
        linearLayout2.addView((View)object3);
        linearLayout2.addView((View)object);
        linearLayout.addView(linearLayout2);
        object8 = object;
        object5 = object4;
        object4 = object3;
        object3 = object7;
        object = new a$c(linearLayout, (TextView)object5, (RangeSlider)object4, (TextView)object6, (TextView)object7);
        return object;
    }
}

