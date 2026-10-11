/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv._channel.model.ShortTvFilterVal;
import com.transsion.shorttv._channel.model.ShortTvItem;
import com.transsion.shorttv._channel.model.ShortTvRangeValue;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView$a;
import com.transsion.shorttv._channel.ui.widget.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import sr.h;
import sr.i;
import sr.j;
import sr.k;
import sr.r;
import yr.b;

public final class ShortTvPopupFilterView
extends FrameLayout {
    public static final ShortTvPopupFilterView$a Companion;
    private final HashMap a;
    private Function1 b;
    private List c;
    private r d;
    private a e;

    static {
        ShortTvPopupFilterView$a shortTvPopupFilterView$a;
        Companion = shortTvPopupFilterView$a = new ShortTvPopupFilterView$a(null);
    }

    public ShortTvPopupFilterView(Context hashMap) {
        Intrinsics.h(hashMap, "context");
        super((Context)((Object)hashMap));
        this.a = hashMap = new HashMap();
    }

    public ShortTvPopupFilterView(Context hashMap, AttributeSet attributeSet) {
        Intrinsics.h(hashMap, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)((Object)hashMap), attributeSet);
        this.a = hashMap = new HashMap();
    }

    public ShortTvPopupFilterView(Context hashMap, AttributeSet attributeSet, int n8) {
        Intrinsics.h(hashMap, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)((Object)hashMap), attributeSet, n8);
        this.a = hashMap = new HashMap();
    }

    public static /* synthetic */ void a(ShortTvPopupFilterView shortTvPopupFilterView, View view, ShortTvItem shortTvItem, String string2, View view2) {
        ShortTvPopupFilterView.f(shortTvPopupFilterView, view, shortTvItem, string2, view2);
    }

    public static /* synthetic */ Unit b(ShortTvPopupFilterView shortTvPopupFilterView, boolean bl) {
        return ShortTvPopupFilterView.k(shortTvPopupFilterView, bl);
    }

    public static /* synthetic */ Unit c(ShortTvPopupFilterView shortTvPopupFilterView, ShortTvItem shortTvItem, String string2) {
        return ShortTvPopupFilterView.m(shortTvPopupFilterView, shortTvItem, string2);
    }

    public static /* synthetic */ void d(ShortTvPopupFilterView shortTvPopupFilterView, List list2, View view) {
        ShortTvPopupFilterView.g(shortTvPopupFilterView, list2, view);
    }

    private final void e(List object) {
        float f9;
        int n8;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        int n10;
        Object object6 = object;
        object6 = (Iterable)object;
        Object object7 = new ArrayList();
        ArrayList<Object> arrayList = object6.iterator();
        while ((n10 = arrayList.hasNext()) != 0) {
            object4 = object5 = arrayList.next();
            object4 = (ShortTvItem)object5;
            object3 = ((ShortTvItem)object4).getShowOut();
            n9 = Intrinsics.c(object3, object2 = "true");
            if (n9 == 0 || (object4 = ((ShortTvItem)object4).getRangeVals()) != null) continue;
            object7.add(object5);
        }
        arrayList = new ArrayList<Object>();
        object6 = object6.iterator();
        while ((n10 = object6.hasNext()) != 0) {
            object4 = object5 = object6.next();
            object4 = ((ShortTvItem)object5).getShowOut();
            n8 = Intrinsics.c(object4, object3 = "false");
            if (n8 == 0) continue;
            arrayList.add(object5);
        }
        object6 = arrayList.iterator();
        while (true) {
            n10 = object6.hasNext();
            n8 = 0;
            f9 = 0.0f;
            object4 = null;
            if (n10 == 0) break;
            object5 = (ShortTvItem)object6.next();
            object3 = ((ShortTvItem)object5).getFilterValsV2();
            n9 = object3.isEmpty();
            if (n9 != 0) continue;
            object3 = this.a;
            object2 = ((ShortTvItem)object5).getFilterType();
            if ((object3 = ((HashMap)object3).get(object2)) != null) continue;
            object3 = this.a;
            object2 = ((ShortTvItem)object5).getFilterType();
            object5 = ((ShortTvFilterVal)((ShortTvItem)object5).getFilterValsV2().get(0)).getId();
            object3.put(object2, object5);
        }
        object5 = this.getContext();
        object6 = new HorizontalScrollView((Context)object5);
        n9 = -1;
        int n11 = -2;
        float f10 = 0.0f / 0.0f;
        object5 = new FrameLayout.LayoutParams(n9, n11);
        ((View)object6).setLayoutParams((ViewGroup.LayoutParams)object5);
        n10 = 1;
        float f11 = Float.MIN_VALUE;
        ((HorizontalScrollView)object6).setFillViewport(n10 != 0);
        ((View)object6).setHorizontalScrollBarEnabled(false);
        Object object8 = this.getContext();
        LinearLayout linearLayout = new LinearLayout((Context)object8);
        linearLayout.setOrientation(0);
        int n12 = 16;
        float f12 = 2.2E-44f;
        linearLayout.setGravity(n12);
        object8 = new FrameLayout.LayoutParams(n9, n11);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)object8);
        object7 = object7.iterator();
        while ((n9 = (int)(object7.hasNext() ? 1 : 0)) != 0) {
            Object object9;
            Object object10;
            block14: {
                boolean bl;
                object3 = (ShortTvItem)object7.next();
                object2 = this.a;
                object8 = ((ShortTvItem)object3).getFilterType();
                if ((object2 = (String)((HashMap)object2).get(object8)) == null) {
                    object2 = ((ShortTvItem)object3).getFilterValsV2();
                    n11 = object2.isEmpty() ? 1 : 0;
                    object2 = n11 == 0 ? ((ShortTvFilterVal)((ShortTvItem)object3).getFilterValsV2().get(0)).getId() : "";
                }
                if ((n12 = (int)((object8 = (Collection)((ShortTvItem)object3).getFilterValsV2()).isEmpty() ? 1 : 0)) == 0 && (n12 = (int)(Intrinsics.c(object2, object8 = ((ShortTvFilterVal)((ShortTvItem)object3).getFilterValsV2().get(0)).getId()) ? 1 : 0)) == 0) {
                    n12 = n10;
                    f12 = f11;
                } else {
                    n12 = 0;
                    object8 = null;
                    f12 = 0.0f;
                }
                object10 = ((Iterable)((ShortTvItem)object3).getFilterValsV2()).iterator();
                while (bl = object10.hasNext()) {
                    object9 = object10.next();
                    Object object11 = object9;
                    object11 = ((ShortTvFilterVal)object9).getId();
                    boolean bl2 = Intrinsics.c(object11, object2);
                    if (!bl2) continue;
                    break block14;
                }
                bl = false;
                object9 = null;
            }
            object9 = (ShortTvFilterVal)object9;
            if (n12 != 0) {
                if (object9 == null || (object10 = ((ShortTvFilterVal)object9).getName()) == null) {
                    object10 = object2;
                }
            } else {
                object10 = ((ShortTvItem)object3).getTitle();
            }
            object8 = this.h((String)object10, n12 != 0);
            object10 = new h(this, (View)object8, (ShortTvItem)object3, (String)object2);
            ((View)object8).setOnClickListener((View.OnClickListener)object10);
            linearLayout.addView((View)object8);
            object2 = this.getContext();
            object3 = new View((Context)object2);
            f12 = 8.0f;
            n12 = a0.a(f12);
            object2 = new LinearLayout.LayoutParams(n12, n10);
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
            linearLayout.addView((View)object3);
        }
        object3 = this.getContext();
        object7 = new View((Context)object3);
        n11 = 1065353216;
        f10 = 1.0f;
        object3 = new LinearLayout.LayoutParams(0, n10, f10);
        ((View)object7).setLayoutParams((ViewGroup.LayoutParams)object3);
        linearLayout.addView((View)object7);
        boolean bl = arrayList.isEmpty();
        if (!bl) {
            int n13 = this.i((List)object);
            object5 = this.getContext();
            object7 = new ImageView((Context)object5);
            n10 = R$mipmap.short_tv_ic_sub_operation_filter;
            ((ImageView)object7).setImageResource(n10);
            f9 = 24.0f;
            n9 = a0.a(f9);
            n8 = a0.a(f9);
            object5 = new LinearLayout.LayoutParams(n9, n8);
            ((View)object7).setLayoutParams((ViewGroup.LayoutParams)object5);
            if (n13 != 0) {
                object = ((View)object7).getContext().getResources();
                n10 = R$color.brand;
                n13 = ((Resources)object).getColor(n10);
                ((ImageView)object7).setColorFilter(n13);
            } else {
                object = ((View)object7).getContext().getResources();
                n10 = R$color.short_tv_white;
                n13 = ((Resources)object).getColor(n10);
                ((ImageView)object7).setColorFilter(n13);
            }
            object = new i(this, arrayList);
            ((View)object7).setOnClickListener((View.OnClickListener)object);
            linearLayout.addView((View)object7);
        }
        ((HorizontalScrollView)object6).addView(linearLayout);
        this.addView((View)object6);
    }

    private static final void f(ShortTvPopupFilterView shortTvPopupFilterView, View view, ShortTvItem shortTvItem, String string2, View view2) {
        shortTvPopupFilterView.l(view, shortTvItem, string2);
    }

    private static final void g(ShortTvPopupFilterView shortTvPopupFilterView, List list2, View view) {
        shortTvPopupFilterView.j(list2);
    }

    private final View h(String object, boolean bl) {
        Object object2;
        Object object3 = this.getContext();
        LinearLayout linearLayout = new LinearLayout((Context)object3);
        int n8 = 0;
        object3 = null;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int n9 = a0.a(28.0f);
        int n10 = -2;
        Object object4 = new LinearLayout.LayoutParams(n10, n9);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)object4);
        float f9 = 12.0f;
        int n11 = a0.a(f9);
        n9 = a0.a(10.0f);
        linearLayout.setPadding(n11, 0, n9, 0);
        object4 = new GradientDrawable();
        ((GradientDrawable)object4).setShape(0);
        float f10 = a0.a(100.0f);
        ((GradientDrawable)object4).setCornerRadius(f10);
        n9 = 1065353216;
        f10 = 1.0f;
        if (bl) {
            int n12 = a0.a(f10);
            object3 = linearLayout.getContext().getResources();
            n9 = R$color.short_tv_white;
            n8 = ((Resources)object3).getColor(n9);
            ((GradientDrawable)object4).setStroke(n12, n8);
            object2 = linearLayout.getContext().getResources();
            n8 = R$color.short_tv_white_40;
            int n13 = ((Resources)object2).getColor(n8);
            ((GradientDrawable)object4).setColor(n13);
        } else {
            int n14 = a0.a(f10);
            Resources resources = linearLayout.getContext().getResources();
            n10 = R$color.short_tv_gray_light_40;
            n9 = resources.getColor(n10);
            ((GradientDrawable)object4).setStroke(n14, n9);
            ((GradientDrawable)object4).setColor(0);
        }
        linearLayout.setBackground((Drawable)object4);
        object3 = this.getContext();
        object2 = new TextView((Context)object3);
        ((TextView)object2).setText((CharSequence)object);
        ((TextView)object2).setTextSize(14.0f);
        int n15 = -1;
        ((TextView)object2).setTextColor(n15);
        object3 = Typeface.DEFAULT_BOLD;
        ((TextView)object2).setTypeface((Typeface)object3);
        ((TextView)object2).setMaxLines(1);
        object3 = TextUtils.TruncateAt.END;
        ((TextView)object2).setEllipsize((TextUtils.TruncateAt)((Object)object3));
        n8 = a0.a(120.0f);
        ((TextView)object2).setMaxWidth(n8);
        object4 = this.getContext();
        object3 = new ImageView((Context)object4);
        n11 = R$drawable.short_tv_ic_arrow_down;
        ((ImageView)object3).setImageResource(n11);
        ((ImageView)object3).setColorFilter(n15);
        f9 = 16.0f;
        n9 = a0.a(f9);
        n11 = a0.a(f9);
        object = new LinearLayout.LayoutParams(n9, n11);
        n11 = a0.a(4.0f);
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(n11);
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object);
        linearLayout.addView((View)object2);
        linearLayout.addView((View)object3);
        return linearLayout;
    }

    private final boolean i(List object) {
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2;
                boolean bl2;
                Object object3 = (ShortTvItem)object.next();
                Object object4 = this.a;
                Object object5 = ((ShortTvItem)object3).getFilterType();
                object4 = (String)((HashMap)object4).get(object5);
                object5 = ((ShortTvItem)object3).getRangeVals();
                boolean bl3 = true;
                if (object5 == null && (bl2 = Intrinsics.c(object5 = ((ShortTvItem)object3).getShowOut(), object2 = "false"))) {
                    if (object4 == null || (bl2 = (object5 = (Collection)((ShortTvItem)object3).getFilterValsV2()).isEmpty()) || (bl = Intrinsics.c(object4, object3 = ((ShortTvFilterVal)((ShortTvItem)object3).getFilterValsV2().get(0)).getId()))) continue;
                    return bl3;
                }
                object5 = ((ShortTvItem)object3).getRangeVals();
                if (object5 == null) continue;
                object5 = Companion;
                object2 = ((ShortTvItem)object3).getRangeVals();
                float f9 = ((ShortTvRangeValue)object2).getMinVal();
                float f10 = ((ShortTvItem)object3).getRangeVals().getMaxVal();
                object3 = ((ShortTvPopupFilterView$a)object5).a(f9, f10);
                if (object4 == null || (bl = Intrinsics.c(object4, object3))) continue;
                return bl3;
            }
        }
        return false;
    }

    public static /* synthetic */ void initSelectData$default(ShortTvPopupFilterView shortTvPopupFilterView, List list2, HashMap hashMap, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            hashMap = null;
        }
        shortTvPopupFilterView.initSelectData(list2, hashMap);
    }

    private final void j(List list2) {
        Object object;
        Object object2;
        a a9 = this.e;
        if (a9 == null) {
            object2 = this.getContext();
            object = "getContext(...)";
            Intrinsics.g(object2, (String)object);
            this.e = a9 = new a((Context)object2);
        }
        if ((a9 = this.e) != null) {
            object2 = this.a;
            object = new k(this);
            a9.l(list2, (Map)object2, (Function1)object);
        }
    }

    private static final Unit k(ShortTvPopupFilterView shortTvPopupFilterView, boolean bl) {
        if (bl) {
            HashMap hashMap;
            Object object = shortTvPopupFilterView.b;
            if (object != null) {
                hashMap = shortTvPopupFilterView.a;
                object.invoke(hashMap);
            }
            if ((object = shortTvPopupFilterView.c) != null) {
                hashMap = shortTvPopupFilterView.a;
                shortTvPopupFilterView.initSelectData((List)object, hashMap);
            }
        }
        return Unit.a;
    }

    private final void l(View callback, ShortTvItem shortTvItem, String string2) {
        Object object;
        callback = this.d;
        if (callback == null) {
            object = this.getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object, string3);
            callback = new r((Context)object);
            this.d = callback;
        }
        if ((callback = this.d) != null) {
            object = new j(this, shortTvItem);
            ((r)callback).j(shortTvItem, string2, (Function1)object);
        }
    }

    private static final Unit m(ShortTvPopupFilterView shortTvPopupFilterView, ShortTvItem object, String object2) {
        if (object2 != null) {
            HashMap hashMap = shortTvPopupFilterView.a;
            object = ((ShortTvItem)object).getFilterType();
            hashMap.put(object, object2);
            object = shortTvPopupFilterView.b;
            if (object != null) {
                object2 = shortTvPopupFilterView.a;
                object.invoke(object2);
            }
            if ((object = shortTvPopupFilterView.c) != null) {
                object2 = shortTvPopupFilterView.a;
                shortTvPopupFilterView.initSelectData((List)object, (HashMap)object2);
            }
        }
        return Unit.a;
    }

    public final void initSelectData(List list2, HashMap hashMap) {
        boolean bl;
        this.c = list2;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            yr.b.e(this);
            object = this.a;
            ((HashMap)object).clear();
            if (hashMap != null) {
                object = this.a;
                ((HashMap)object).putAll(hashMap);
            }
            this.removeAllViews();
            this.e(list2);
            return;
        }
        yr.b.b(this);
    }

    public final void setOnFilterListener(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.b = function1;
    }
}

