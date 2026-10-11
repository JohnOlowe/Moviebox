/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.m;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.adapter.trending.provider.c;
import com.transsion.home.adapter.trending.provider.d;
import com.transsion.home.adapter.trending.provider.e$a;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesContentItem;
import com.transsion.home.bean.HomePreferencesSelectType;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class e
extends BaseItemProvider {
    public static final e$a r;
    public static final int s;
    private final Set e;
    private Function1 f;
    private Function1 g;
    private Function3 h;
    private Function1 i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final TextPaint p;
    private final Map q;

    static {
        e$a e$a;
        r = e$a = new e$a(null);
        s = 8;
    }

    public e() {
        int n8;
        Cloneable cloneable;
        this.e = cloneable = new Cloneable();
        float f9 = 12.0f;
        this.j = n8 = a0.a(f9);
        this.k = n8 = a0.a(32.0f);
        this.l = n8 = a0.a(68.0f);
        this.m = n8 = a0.a(8.0f);
        this.n = n8 = a0.a(16.0f);
        this.o = n8 = a0.a(4.0f);
        TextPaint textPaint = new TextPaint(1);
        f9 = a0.a(f9);
        textPaint.setTextSize(f9);
        this.p = textPaint;
        this.q = cloneable;
    }

    private final void A(LinearLayout linearLayout, List object, boolean bl, int n8, LinearLayout linearLayout2) {
        boolean bl2;
        float f9 = 8.0f;
        int n9 = a0.a(f9);
        object = ((Iterable)object).iterator();
        int n10 = 0;
        while (bl2 = object.hasNext()) {
            Object object2 = object.next();
            int n11 = n10 + 1;
            if (n10 < 0) {
                CollectionsKt.u();
            }
            Object object3 = object2;
            object3 = (HomePreferencesContentItem)object2;
            Object object4 = this;
            object2 = this.E(linearLayout, (HomePreferencesContentItem)object3, bl, n8, linearLayout2);
            int n12 = -2;
            int n13 = this.k;
            object4 = new LinearLayout.LayoutParams(n12, n13);
            n10 = n10 == 0 ? n9 : this.m;
            ((ViewGroup.MarginLayoutParams)object4).setMarginStart(n10);
            linearLayout.addView((View)object2, (ViewGroup.LayoutParams)object4);
            n10 = n11;
        }
    }

    private final void B(GradientTextView gradientTextView, Context context, boolean bl) {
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

    private static final void D(e object, HomePreferencesConfig homePreferencesConfig, View view) {
        object = ((e)object).f;
        if (object != null) {
            object.invoke(homePreferencesConfig);
        }
    }

    private final LinearLayout E(ViewGroup viewGroup, HomePreferencesContentItem homePreferencesContentItem, boolean bl, int n8, LinearLayout linearLayout) {
        d d9;
        GradientTextView gradientTextView;
        e e9 = this;
        Context context = viewGroup.getContext();
        Object object = this.e;
        Object object2 = homePreferencesContentItem.getValue();
        boolean bl2 = object.contains(object2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int n9 = 17;
        linearLayout2.setGravity(n9);
        int n10 = this.l;
        linearLayout2.setMinimumWidth(n10);
        n10 = this.j;
        linearLayout2.setPadding(n10, 0, n10, 0);
        n10 = R$drawable.bg_preferences_tag;
        object = b.getDrawable(context, n10);
        linearLayout2.setBackground((Drawable)object);
        linearLayout2.setSelected(bl2);
        object = homePreferencesContentItem.getValue();
        linearLayout2.setTag(object);
        Intrinsics.e(context);
        int n11 = 6;
        object = gradientTextView;
        object2 = context;
        gradientTextView = new GradientTextView(context, null, 0, n11, null);
        object = homePreferencesContentItem.getName();
        gradientTextView.setText((CharSequence)object);
        gradientTextView.setTextSize(12.0f);
        n10 = 1;
        gradientTextView.setMaxLines(n10);
        gradientTextView.setGravity(n9);
        int n12 = -2;
        float f9 = 1.0f;
        object = new LinearLayout.LayoutParams(0, n12, f9);
        gradientTextView.setLayoutParams((ViewGroup.LayoutParams)object);
        this.B(gradientTextView, context, bl2);
        ImageView imageView = new ImageView(context);
        n10 = bl2 ? R$drawable.ic_preferences_heart_selected : R$drawable.ic_preferences_heart_unselected;
        imageView.setImageResource(n10);
        n12 = e9.n;
        object = new LinearLayout.LayoutParams(n12, n12);
        n12 = e9.o;
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(n12);
        imageView.setLayoutParams((ViewGroup.LayoutParams)object);
        linearLayout2.addView(gradientTextView);
        linearLayout2.addView(imageView);
        object = d9;
        n12 = bl ? 1 : 0;
        d9 = new d(bl, this, homePreferencesContentItem, linearLayout, n8, context, linearLayout2, imageView, gradientTextView);
        linearLayout2.setOnClickListener(d9);
        return linearLayout2;
    }

    /*
     * WARNING - void declaration
     */
    private static final void F(boolean bl, e object, HomePreferencesContentItem objectArray, LinearLayout object2, int n8, Context context, LinearLayout linearLayout, ImageView imageView, GradientTextView gradientTextView, View view) {
        String string2;
        Object[] objectArray2;
        Object object3;
        Object object4;
        int n9 = 1;
        if (bl) {
            object3 = ((e)object4).e;
            String string3 = objectArray2.getValue();
            boolean bl2 = object3.contains(string3);
            if (bl2) {
                object3 = ((e)object4).e;
                objectArray2 = objectArray2.getValue();
                object3.remove(objectArray2);
            } else {
                ((e)object4).e.clear();
                object3 = ((e)object4).e;
                objectArray2 = objectArray2.getValue();
                object3.add(objectArray2);
            }
            super.I((ViewGroup)((Object)string2));
        } else {
            void var8_14;
            void var0_6;
            void var7_13;
            void var6_12;
            void var5_11;
            object3 = ((e)object4).e;
            string2 = objectArray2.getValue();
            boolean bl3 = object3.contains(string2);
            boolean bl4 = bl3 ^ true;
            if (!bl3) {
                Set set;
                int n10;
                void var4_10;
                if (var4_10 > 0 && (n10 = (set = ((e)object4).e).size()) >= var4_10) {
                    int n11 = R$string.home_preferences_max_select_tips;
                    object4 = (int)var4_10;
                    objectArray2 = new Object[n9];
                    objectArray2[0] = object4;
                    object3 = var5_11.getString(n11, objectArray2);
                    Intrinsics.g(object3, "getString(...)");
                    com.transsion.baseui.util.m.f((String)object3);
                    return;
                }
                Set set2 = ((e)object4).e;
                objectArray2 = objectArray2.getValue();
                set2.add(objectArray2);
            } else {
                Set set = ((e)object4).e;
                objectArray2 = objectArray2.getValue();
                set.remove(objectArray2);
            }
            var6_12.setSelected(bl4);
            if (!bl3) {
                int n12 = R$drawable.ic_preferences_heart_selected;
            } else {
                int n13 = R$drawable.ic_preferences_heart_unselected;
            }
            var7_13.setImageResource((int)var0_6);
            Intrinsics.e(var5_11);
            super.B((GradientTextView)var8_14, (Context)var5_11, bl4);
        }
        object3 = ((e)object4).g;
        if (object3 != null) {
            object4 = CollectionsKt.R0(((e)object4).e);
            object3.invoke(object4);
        }
    }

    private final List G(List arrayList, int n8) {
        boolean bl;
        Object object;
        List[] listArray = new List[n8];
        int n9 = 0;
        Object object2 = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            object = new ArrayList();
            listArray[i8] = object;
        }
        object2 = new float[n8];
        arrayList = arrayList.iterator();
        while (bl = arrayList.hasNext()) {
            object = (HomePreferencesContentItem)arrayList.next();
            String string2 = ((HomePreferencesContentItem)object).getName();
            float f9 = this.H(string2);
            int n10 = -1;
            float f10 = 0.0f / 0.0f;
            float f11 = Float.MAX_VALUE;
            int n11 = n10;
            for (int i9 = 0; i9 < n8; ++i9) {
                float f12;
                float f13;
                int n12;
                List list2 = listArray[i9];
                int n13 = list2.size();
                if (n13 >= (n12 = 8) || (n12 = (int)((f13 = (f12 = object2[i9]) - f11) == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1))) >= 0) continue;
                n11 = i9;
                f11 = f12;
            }
            if (n11 == n10) break;
            List list3 = listArray[n11];
            list3.add(object);
            float f14 = object2[n11];
            n10 = this.m;
            f10 = n10;
            object2[n11] = f14 += (f9 += f10);
        }
        arrayList = new ArrayList<float[]>(n8);
        while (n9 < n8) {
            object2 = CollectionsKt.R0(listArray[n9]);
            arrayList.add((float[])object2);
            ++n9;
        }
        return arrayList;
    }

    private final float H(String string2) {
        float f9 = this.p.measureText(string2);
        float f10 = (float)(this.j * 2) + f9;
        f9 = this.o;
        f10 += f9;
        f9 = this.n;
        f10 += f9;
        f9 = this.l;
        return Math.max(f10, f9);
    }

    private final void I(ViewGroup viewGroup) {
        int n8 = viewGroup.getChildCount();
        for (int i8 = 0; i8 < n8; ++i8) {
            View view = viewGroup.getChildAt(i8);
            int n9 = view instanceof LinearLayout;
            if (n9 == 0) continue;
            view = (LinearLayout)view;
            n9 = ((ViewGroup)view).getChildCount();
            for (int i9 = 0; i9 < n9; ++i9) {
                Object object;
                View view2 = ((ViewGroup)view).getChildAt(i9);
                boolean bl = view2 instanceof LinearLayout;
                if (!bl || !(bl = (object = (view2 = (LinearLayout)view2).getTag()) instanceof String)) continue;
                object = view2.getTag();
                Intrinsics.f(object, "null cannot be cast to non-null type kotlin.String");
                object = (String)object;
                Object object2 = this.e;
                bl = object2.contains(object);
                view2.setSelected(bl);
                int n10 = ((ViewGroup)view2).getChildCount();
                int n11 = 2;
                if (n10 < n11) continue;
                object2 = ((ViewGroup)view2).getChildAt(0);
                n11 = object2 instanceof GradientTextView;
                View view3 = null;
                if (n11 != 0) {
                    object2 = (GradientTextView)object2;
                } else {
                    n10 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    Context context = view2.getContext();
                    String string2 = "getContext(...)";
                    Intrinsics.g(context, string2);
                    this.B((GradientTextView)object2, context, bl);
                }
                if ((n10 = (view2 = ((ViewGroup)view2).getChildAt(1)) instanceof ImageView) != 0) {
                    view3 = view2;
                    view3 = (ImageView)view2;
                }
                if (view3 == null) continue;
                int n12 = bl ? R$drawable.ic_preferences_heart_selected : R$drawable.ic_preferences_heart_unselected;
                ((ImageView)view3).setImageResource(n12);
            }
        }
    }

    public static /* synthetic */ void y(boolean bl, e e9, HomePreferencesContentItem homePreferencesContentItem, LinearLayout linearLayout, int n8, Context context, LinearLayout linearLayout2, ImageView imageView, GradientTextView gradientTextView, View view) {
        com.transsion.home.adapter.trending.provider.e.F(bl, e9, homePreferencesContentItem, linearLayout, n8, context, linearLayout2, imageView, gradientTextView, view);
    }

    public static /* synthetic */ void z(e e9, HomePreferencesConfig homePreferencesConfig, View view) {
        com.transsion.home.adapter.trending.provider.e.D(e9, homePreferencesConfig, view);
    }

    public void C(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        double d9;
        float f9;
        int n8;
        Object object;
        Iterator iterator;
        int n9;
        int n10;
        int n11;
        Object object2;
        Object object3 = this;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        Intrinsics.h(baseViewHolder, "helper");
        Object object4 = "item";
        Object object5 = operateItem;
        Intrinsics.h(operateItem, (String)object4);
        long l8 = System.nanoTime();
        HomePreferencesConfig homePreferencesConfig = operateItem.getHomePreferencesConfig();
        if (homePreferencesConfig == null) {
            return;
        }
        List list2 = homePreferencesConfig.getOptions();
        int n12 = list2.isEmpty();
        if (n12 != 0) {
            return;
        }
        n12 = R$id.tv_title;
        object4 = (TextView)baseViewHolder.getViewOrNull(n12);
        if (object4 != null) {
            object5 = homePreferencesConfig.getTitle();
            ((TextView)object4).setText((CharSequence)object5);
        }
        if ((object4 = (ImageView)baseViewHolder2.getViewOrNull(n12 = R$id.iv_close)) != null) {
            object5 = new c((e)object3, homePreferencesConfig);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        n12 = R$id.ll_rows_container;
        object4 = baseViewHolder2.getViewOrNull(n12);
        Object object6 = object4;
        object6 = (LinearLayout)object4;
        if (object6 == null) {
            return;
        }
        object4 = homePreferencesConfig.getSelectType();
        object5 = HomePreferencesSelectType.SINGLE.getValue();
        boolean bl = Intrinsics.c(object4, object5);
        String string2 = homePreferencesConfig.getLabelId();
        object4 = (List)((e)object3).q.get(string2);
        int n13 = 8;
        float f10 = 1.1E-44f;
        if (object4 != null) {
            int n14;
            object2 = object4;
            object2 = CollectionsKt.x((Iterable)object4);
            n11 = object2.size();
            n11 = n11 == (n14 = list2.size()) ? 1 : 0;
            if (n11 != 0) {
                ArrayList<Object> arrayList;
                object2 = (Iterable)object2;
                n10 = 10;
                n9 = CollectionsKt.v((Iterable)object2, n10);
                iterator = new Iterator(n9);
                object2 = object2.iterator();
                while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                    arrayList = ((HomePreferencesContentItem)object2.next()).getValue();
                    iterator.add(arrayList);
                }
                object2 = list2;
                object2 = list2;
                n10 = CollectionsKt.v((Iterable)object2, n10);
                arrayList = new ArrayList<Object>(n10);
                object = object2.iterator();
                while ((n8 = object.hasNext()) != 0) {
                    object2 = ((HomePreferencesContentItem)object.next()).getValue();
                    arrayList.add(object2);
                }
                n10 = Intrinsics.c(iterator, arrayList) ? 1 : 0;
            } else {
                n10 = 0;
                object = null;
            }
            if (n11 == 0 || n10 == 0) {
                n12 = list2.size();
                if (n12 <= n13) {
                    n10 = 1;
                } else {
                    n12 = list2.size();
                    f9 = n12;
                    f10 = n13;
                    d9 = Math.ceil(f9 / f10);
                    f9 = (float)d9;
                    n10 = (int)f9;
                }
                object4 = ((e)object3).G(list2, n10);
                object5 = ((e)object3).q;
                object5.put(string2, object4);
            }
        } else {
            n12 = list2.size();
            if (n12 <= n13) {
                n10 = 1;
            } else {
                n12 = list2.size();
                f9 = n12;
                f10 = n13;
                d9 = Math.ceil(f9 / f10);
                f9 = (float)d9;
                n10 = (int)f9;
            }
            object4 = ((e)object3).G(list2, n10);
            object5 = ((e)object3).q;
            object5.put(string2, object4);
        }
        n9 = object4.size();
        object5 = ((View)object6).getTag();
        n10 = object5 instanceof String;
        if (n10 != 0) {
            object5 = (String)object5;
        } else {
            n13 = 0;
            f10 = 0.0f;
            object5 = null;
        }
        n13 = Intrinsics.c(object5, string2) ? 1 : 0;
        if (n13 == 0 || (n13 = ((ViewGroup)object6).getChildCount()) == 0) {
            ((ViewGroup)object6).removeAllViews();
            Iterator iterator2 = ((Iterable)object4).iterator();
            n12 = 0;
            f9 = 0.0f;
            object4 = null;
            while ((n13 = (int)(iterator2.hasNext() ? 1 : 0)) != 0) {
                object5 = iterator2.next();
                int n15 = n12 + 1;
                if (n12 < 0) {
                    CollectionsKt.u();
                }
                object = object5;
                object = (List)object5;
                object5 = ((View)object6).getContext();
                iterator = new Iterator((Context)object5);
                n13 = 0;
                f10 = 0.0f;
                ((LinearLayout)((Object)iterator)).setOrientation(0);
                n8 = -2;
                object5 = new LinearLayout.LayoutParams(n8, n8);
                if (n12 > 0) {
                    ((LinearLayout.LayoutParams)object5).topMargin = n12 = ((e)object3).m;
                }
                ((View)((Object)iterator)).setLayoutParams((ViewGroup.LayoutParams)object5);
                n11 = homePreferencesConfig.getMaxSelectNum();
                object4 = this;
                object5 = iterator;
                n8 = bl ? 1 : 0;
                object3 = iterator;
                iterator = object6;
                this.A((LinearLayout)object5, (List)object, bl, n11, (LinearLayout)object6);
                ((ViewGroup)object6).addView((View)object5);
                object3 = this;
                n12 = n15;
            }
            ((View)object6).setTag(string2);
        }
        if ((object4 = (HorizontalScrollView)baseViewHolder2.getViewOrNull(n12 = R$id.hsv_tags)) != null) {
            n13 = 0;
            f10 = 0.0f;
            object5 = null;
            ((HorizontalScrollView)object4).scrollTo(0, 0);
        }
        f9 = (float)(System.nanoTime() - l8) / 1000000.0f;
        object5 = lg.a.a;
        n10 = list2.size();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("convert cost=");
        ((StringBuilder)object2).append(f9);
        ((StringBuilder)object2).append("ms, items=");
        ((StringBuilder)object2).append(n10);
        ((StringBuilder)object2).append(", rows=");
        ((StringBuilder)object2).append(n9);
        object2 = ((StringBuilder)object2).toString();
        a$a.f((a$a)object5, "HomePreferencesProvider", (String)object2, false, 4, null);
    }

    public final void J(Function1 function1) {
        this.f = function1;
    }

    public final void K(Function1 function1) {
        this.i = function1;
    }

    public final void L(Function3 function3) {
        this.h = function3;
    }

    public int l() {
        return PostItemType.PREFERENCES.ordinal();
    }

    public int m() {
        return R$layout.item_home_preferences;
    }

    public void t(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        super.t((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        Object object2 = this.g();
        Object object3 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            object = (OperateItem)CollectionsKt.l0((List)object2, n8);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof OperateItem;
        if (bl) {
            object3 = object;
        }
        if (object3 == null) {
            return;
        }
        object = ((OperateItem)object3).getHomePreferencesConfig();
        if (object == null) {
            return;
        }
        object2 = lg.a.a;
        object3 = ((HomePreferencesConfig)object).getLabelId();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onViewAttachedToWindow: labelId=");
        charSequence.append((String)object3);
        charSequence = charSequence.toString();
        int n9 = 4;
        object3 = "HomePreferencesProvider";
        a$a.f((a$a)object2, (String)object3, (String)charSequence, false, n9, null);
        object2 = this.i;
        if (object2 != null) {
            object2.invoke(object);
        }
    }

    public void u(BaseViewHolder object) {
        Object object2;
        Object object3;
        Object object4;
        Intrinsics.h(object, "holder");
        super.u((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        Serializable serializable = this.g();
        boolean bl = false;
        Object object5 = null;
        if (serializable != null && (serializable = ((BaseQuickAdapter)((Object)serializable)).getData()) != null) {
            object = (OperateItem)CollectionsKt.l0((List)((Object)serializable), n8);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl2 = object instanceof OperateItem;
        if (bl2) {
            object5 = object;
        }
        if (object5 == null) {
            return;
        }
        object = ((OperateItem)object5).getHomePreferencesConfig();
        if (object == null) {
            return;
        }
        serializable = ((HomePreferencesConfig)object).getOptions();
        int n9 = CollectionsKt.v((Iterable)((Object)serializable), 10);
        object5 = new ArrayList(n9);
        serializable = serializable.iterator();
        while ((n9 = (int)(serializable.hasNext() ? 1 : 0)) != 0) {
            object4 = ((HomePreferencesContentItem)serializable.next()).getValue();
            object5.add(object4);
        }
        serializable = new ArrayList();
        object5 = object5.iterator();
        while ((n9 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
            object4 = object5.next();
            object3 = object4;
            object2 = this.e;
            object3 = object4;
            boolean bl3 = object2.contains(object3);
            if (!bl3) continue;
            serializable.add(object4);
        }
        bl = serializable.isEmpty();
        if (bl) {
            object4 = lg.a.a;
            object = ((HomePreferencesConfig)object).getLabelId();
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("onViewDetachedFromWindow: no selection, skip submit, labelId=");
            ((StringBuilder)serializable).append((String)object);
            object2 = ((StringBuilder)serializable).toString();
            a$a.f((a$a)object4, "HomePreferencesProvider", (String)object2, false, 4, null);
            return;
        }
        a$a a$a = lg.a.a;
        object5 = ((HomePreferencesConfig)object).getLabelId();
        object4 = new StringBuilder();
        object3 = "onViewDetachedFromWindow: try submit, labelId=";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(", options=");
        ((StringBuilder)object4).append(serializable);
        String string2 = ((StringBuilder)object4).toString();
        int n10 = 4;
        String string3 = "HomePreferencesProvider";
        a$a.f(a$a, string3, string2, false, n10, null);
        object5 = this.h;
        if (object5 != null) {
            object4 = "opt_scroll";
            object5.invoke(object, serializable, object4);
        }
    }
}

