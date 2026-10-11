/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.model.ShortTvFilterVal;
import com.transsion.shorttv._channel.model.ShortTvItem;
import com.transsion.shorttv._channel.model.ShortTvRangeValue;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView$a;
import com.transsion.shorttv._channel.ui.widget.a$b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import sr.b;
import sr.c;
import sr.d;
import sr.e;

public final class a
extends Dialog {
    private RecyclerView a;
    private View b;
    private View c;
    private ImageView d;
    private a$b e;
    private List f;
    private Map g;
    private Function1 h;
    private final Map i;

    public a(Context linkedHashMap) {
        Intrinsics.h(linkedHashMap, "context");
        super((Context)((Object)linkedHashMap), 16973834);
        linkedHashMap = CollectionsKt.l();
        this.f = linkedHashMap;
        this.g = linkedHashMap = new LinkedHashMap();
        this.i = linkedHashMap = new LinkedHashMap();
    }

    public static /* synthetic */ WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
        return com.transsion.shorttv._channel.ui.widget.a.g(view, windowInsetsCompat);
    }

    public static /* synthetic */ void b(a a9, View view) {
        com.transsion.shorttv._channel.ui.widget.a.j(a9, view);
    }

    public static /* synthetic */ void c(a a9, View view) {
        com.transsion.shorttv._channel.ui.widget.a.h(a9, view);
    }

    public static /* synthetic */ void d(a a9, View view) {
        com.transsion.shorttv._channel.ui.widget.a.i(a9, view);
    }

    private final View e() {
        Object object = this.getContext();
        View view = new View((Context)object);
        object = view.getContext().getResources();
        int n8 = R$color.short_tv_white_10;
        int n9 = ((Resources)object).getColor(n8);
        view.setBackgroundColor(n9);
        n8 = a0.a(1.0f);
        object = new LinearLayout.LayoutParams(-1, n8);
        view.setLayoutParams((ViewGroup.LayoutParams)object);
        return view;
    }

    private final boolean f() {
        Object object = this.g;
        int n8 = object.size();
        Object object2 = this.i;
        int n9 = object2.size();
        boolean bl = true;
        if (n8 != n9) {
            return bl;
        }
        object = this.g.entrySet().iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object2 = (Map.Entry)object.next();
            String string2 = (String)object2.getKey();
            object2 = (String)object2.getValue();
            Map map2 = this.i;
            n9 = Intrinsics.c(string2 = map2.get(string2), object2) ? 1 : 0;
            if (n9 != 0) continue;
            return bl;
        }
        return false;
    }

    private static final WindowInsetsCompat g(View view, WindowInsetsCompat object) {
        Intrinsics.h(view, "v");
        Intrinsics.h(object, "insets");
        int n8 = WindowInsetsCompat$Type.systemBars();
        object = ((WindowInsetsCompat)object).getInsets(n8);
        Intrinsics.g(object, "getInsets(...)");
        n8 = view.getPaddingLeft();
        int n9 = view.getPaddingTop();
        int n10 = view.getPaddingRight();
        int n11 = ((z0.c)object).d;
        view.setPadding(n8, n9, n10, n11);
        return WindowInsetsCompat.CONSUMED;
    }

    private static final void h(a a9, View view) {
        a9.k();
    }

    private static final void i(a a9, View object) {
        boolean bl = a9.f();
        if (bl && (object = a9.h) != null) {
            Boolean bl2 = Boolean.TRUE;
            object.invoke(bl2);
        }
        a9.dismiss();
    }

    private static final void j(a object, View object2) {
        ((Dialog)object).dismiss();
        object = ((a)object).h;
        if (object != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
        }
    }

    private final void k() {
        boolean bl;
        Object object = ((Iterable)this.f).iterator();
        while (bl = object.hasNext()) {
            ShortTvPopupFilterView$a shortTvPopupFilterView$a;
            String string2;
            Object object2 = (ShortTvItem)object.next();
            Object object3 = ((ShortTvItem)object2).getRangeVals();
            if (object3 != null) {
                object3 = this.g;
                string2 = ((ShortTvItem)object2).getFilterType();
                shortTvPopupFilterView$a = ShortTvPopupFilterView.Companion;
                ShortTvRangeValue shortTvRangeValue = ((ShortTvItem)object2).getRangeVals();
                float f9 = shortTvRangeValue.getMinVal();
                float f10 = ((ShortTvItem)object2).getRangeVals().getMaxVal();
                object2 = shortTvPopupFilterView$a.a(f9, f10);
                object3.put(string2, object2);
                continue;
            }
            object3 = ((ShortTvItem)object2).getFilterValsV2();
            boolean bl2 = object3.isEmpty();
            if (bl2) continue;
            object3 = this.g;
            string2 = ((ShortTvItem)object2).getFilterType();
            object2 = ((ShortTvItem)object2).getFilterValsV2();
            shortTvPopupFilterView$a = null;
            object2 = ((ShortTvFilterVal)object2.get(0)).getId();
            object3.put(string2, object2);
        }
        object = this.e;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public final void l(List object, Map object2, Function1 object3) {
        boolean bl;
        Intrinsics.h(object, "items");
        Intrinsics.h(object2, "selectItems");
        String string2 = "callback";
        Intrinsics.h(object3, string2);
        this.f = object;
        this.g.clear();
        this.g.putAll(object2);
        this.i.clear();
        this.i.putAll(object2);
        this.h = object3;
        object2 = this.f;
        object3 = this.g;
        this.e = object = new a$b(this, (List)object2, (Map)object3);
        object = this.a;
        if (object != null) {
            if (object == null) {
                Intrinsics.z("mRecyclerView");
                bl = false;
                object = null;
            }
            object2 = this.e;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        if (!(bl = this.isShowing())) {
            this.show();
        }
    }

    protected void onCreate(Bundle bundle) {
        int n8;
        Object object;
        int n9;
        Object object2;
        Object object3;
        a a9 = this;
        super.onCreate(bundle);
        int n10 = Build.VERSION.SDK_INT;
        int n11 = 35;
        float f9 = 4.9E-44f;
        int n12 = 0;
        float f10 = 0.0f;
        Object object4 = null;
        if (n10 >= n11 && (object3 = this.getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows((Window)object3, false);
            object3 = ((Window)object3).getDecorView();
            n11 = 0x1020002;
            f9 = 2.3877235E-38f;
            object3 = ((View)object3).findViewById(n11);
            Intrinsics.e(object3);
            object2 = new b();
            ViewCompat.setOnApplyWindowInsetsListener((View)object3, (OnApplyWindowInsetsListener)object2);
        }
        if ((object3 = this.getWindow()) != null) {
            object2 = new ColorDrawable(0);
            ((Window)object3).setBackgroundDrawable((Drawable)object2);
        }
        object3 = this.getWindow();
        n11 = -1;
        f9 = 0.0f / 0.0f;
        if (object3 != null) {
            ((Window)object3).setLayout(n11, n11);
        }
        if ((object3 = this.getWindow()) != null) {
            n9 = -1 << -1;
            ((Window)object3).addFlags(n9);
        }
        if ((object3 = this.getWindow()) != null) {
            object = this.getContext().getResources();
            n8 = R$color.short_tv_black_90;
            n9 = ((Resources)object).getColor(n8);
            ((Window)object3).setStatusBarColor(n9);
        }
        object = this.getContext();
        object3 = new LinearLayout((Context)object);
        n9 = 1;
        ((LinearLayout)object3).setOrientation(n9);
        Object object5 = ((View)object3).getContext().getResources();
        int n13 = R$color.short_tv_black_90;
        n8 = ((Resources)object5).getColor(n13);
        ((View)object3).setBackgroundColor(n8);
        object5 = new ViewGroup.LayoutParams(n11, n11);
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object5);
        Object object6 = this.getContext();
        object5 = new LinearLayout((Context)object6);
        ((LinearLayout)object5).setOrientation(0);
        ((LinearLayout)object5).setGravity(16);
        n13 = 1098907648;
        float f11 = 16.0f;
        int n14 = a0.a(f11);
        int n15 = 0x41400000;
        float f12 = 12.0f;
        int n16 = a0.a(f12);
        int n17 = a0.a(f11);
        int n18 = a0.a(f12);
        ((View)object5).setPadding(n14, n16, n17, n18);
        Object object7 = this.getContext();
        Object object8 = new TextView((Context)object7);
        object7 = ((View)object8).getContext();
        n17 = R$string.short_tv_filter_more_title;
        object7 = ((Context)object7).getString(n17);
        ((TextView)object8).setText((CharSequence)object7);
        float f13 = 18.0f;
        ((TextView)object8).setTextSize(f13);
        ((TextView)object8).setTextColor(n11);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        ((TextView)object8).setTypeface(typeface);
        int n19 = -2;
        float f14 = 0.0f / 0.0f;
        float f15 = 1.0f;
        Object object9 = new LinearLayout.LayoutParams(0, n19, f15);
        ((View)object8).setLayoutParams((ViewGroup.LayoutParams)object9);
        Object object10 = this.getContext();
        object9 = new ImageView((Context)object10);
        int n20 = R$drawable.short_tv_music_iv_close;
        ((ImageView)object9).setImageResource(n20);
        object10 = ((View)object9).getContext().getResources();
        int n21 = R$color.short_tv_white;
        n20 = ((Resources)object10).getColor(n21);
        ((ImageView)object9).setColorFilter(n20);
        float f16 = 21.0f;
        n16 = a0.a(f16);
        n21 = a0.a(f16);
        object10 = new LinearLayout.LayoutParams(n16, n21);
        ((View)object9).setLayoutParams((ViewGroup.LayoutParams)object10);
        object7 = new c(a9);
        ((View)object9).setOnClickListener((View.OnClickListener)object7);
        a9.d = object9;
        ((ViewGroup)object5).addView((View)object8);
        object8 = a9.d;
        if (object8 == null) {
            Intrinsics.z("mCloseBtn");
            n14 = 0;
            object8 = null;
        }
        ((ViewGroup)object5).addView((View)object8);
        ((ViewGroup)object3).addView((View)object5);
        object5 = this.e();
        ((ViewGroup)object3).addView((View)object5);
        object8 = this.getContext();
        object5 = new RecyclerView((Context)object8);
        object9 = ((View)object5).getContext();
        object8 = new LinearLayoutManager((Context)object9);
        ((RecyclerView)object5).setLayoutManager((RecyclerView$m)object8);
        object8 = new LinearLayout.LayoutParams(n11, 0, f15);
        ((View)object5).setLayoutParams((ViewGroup.LayoutParams)object8);
        n14 = a0.a(f11);
        n18 = a0.a(f12);
        n20 = a0.a(f11);
        n21 = a0.a(f12);
        ((View)object5).setPadding(n14, n18, n20, n21);
        ((RecyclerView)object5).setClipToPadding(false);
        a9.a = object5;
        ((ViewGroup)object3).addView((View)object5);
        object8 = this.getContext();
        object5 = new LinearLayout((Context)object8);
        ((LinearLayout)object5).setOrientation(n9);
        object = ((View)object5).getContext().getResources();
        n14 = R$color.short_tv_black_90;
        n9 = ((Resources)object).getColor(n14);
        ((View)object5).setBackgroundColor(n9);
        object = this.e();
        ((ViewGroup)object5).addView((View)object);
        object8 = this.getContext();
        object = new LinearLayout((Context)object8);
        ((LinearLayout)object).setOrientation(0);
        n14 = a0.a(f11);
        n18 = a0.a(f12);
        n20 = a0.a(f11);
        n13 = a0.a(f11);
        ((View)object).setPadding(n14, n18, n20, n13);
        object8 = this.getContext();
        object6 = new LinearLayout((Context)object8);
        n18 = 0x42400000;
        float f17 = 48.0f;
        n20 = a0.a(f17);
        object8 = new LinearLayout.LayoutParams(n19, n20);
        ((View)object6).setLayoutParams((ViewGroup.LayoutParams)object8);
        n14 = 17;
        ((LinearLayout)object6).setGravity(n14);
        Object object11 = new GradientDrawable();
        ((GradientDrawable)object11).setShape(0);
        float f18 = 100.0f;
        f16 = a0.a(f18);
        ((GradientDrawable)object11).setCornerRadius(f16);
        n21 = a0.a(f15);
        Context context = ((View)object6).getContext();
        object7 = context.getResources();
        n20 = R$color.short_tv_white;
        n16 = ((Resources)object7).getColor(n20);
        ((GradientDrawable)object11).setStroke(n21, n16);
        ((GradientDrawable)object11).setColor(0);
        ((View)object6).setBackground((Drawable)object11);
        object7 = new d(a9);
        ((View)object6).setOnClickListener((View.OnClickListener)object7);
        object11 = ((View)object6).getContext();
        object7 = new TextView((Context)object11);
        object11 = ((View)object7).getContext();
        n20 = R$string.short_tv_filter_reset;
        object11 = ((Context)object11).getString(n20);
        ((TextView)object7).setText((CharSequence)object11);
        f14 = 18.0f;
        ((TextView)object7).setTextSize(f14);
        ((TextView)object7).setTextColor(n11);
        ((TextView)object7).setTypeface(typeface);
        f9 = 24.0f;
        n19 = a0.a(f9);
        n11 = a0.a(f9);
        ((TextView)object7).setPadding(n19, 0, n11, 0);
        ((ViewGroup)object6).addView((View)object7);
        a9.b = object6;
        object6 = this.getContext();
        object2 = new LinearLayout((Context)object6);
        n16 = a0.a(f17);
        object6 = new LinearLayout.LayoutParams(0, n16, f15);
        n15 = a0.a(f12);
        ((ViewGroup.MarginLayoutParams)object6).setMarginStart(n15);
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object6);
        ((LinearLayout)object2).setGravity(n14);
        object6 = new GradientDrawable();
        ((GradientDrawable)object6).setShape(0);
        f10 = a0.a(100.0f);
        ((GradientDrawable)object6).setCornerRadius(f10);
        object4 = ((View)object2).getContext().getResources();
        n14 = R$color.short_tv_white;
        n12 = ((Resources)object4).getColor(n14);
        ((GradientDrawable)object6).setColor(n12);
        ((View)object2).setBackground((Drawable)object6);
        object4 = new e(a9);
        ((View)object2).setOnClickListener((View.OnClickListener)object4);
        object6 = ((View)object2).getContext();
        object4 = new TextView((Context)object6);
        object6 = ((View)object4).getContext();
        n14 = R$string.short_tv_filter_confirm;
        object6 = ((Context)object6).getString(n14);
        ((TextView)object4).setText((CharSequence)object6);
        f11 = 18.0f;
        ((TextView)object4).setTextSize(f11);
        object6 = ((View)object4).getContext().getResources();
        n14 = R$color.short_tv_black;
        n13 = ((Resources)object6).getColor(n14);
        ((TextView)object4).setTextColor(n13);
        ((TextView)object4).setTypeface(typeface);
        ((ViewGroup)object2).addView((View)object4);
        a9.c = object2;
        object2 = a9.b;
        if (object2 == null) {
            Intrinsics.z("mResetBtn");
            n11 = 0;
            f9 = 0.0f;
            object2 = null;
        }
        ((ViewGroup)object).addView((View)object2);
        object2 = a9.c;
        if (object2 == null) {
            Intrinsics.z("mConfirmBtn");
            n11 = 0;
            f9 = 0.0f;
            object2 = null;
        }
        ((ViewGroup)object).addView((View)object2);
        ((ViewGroup)object5).addView((View)object);
        ((ViewGroup)object3).addView((View)object5);
        a9.setContentView((View)object3);
        object3 = a9.e;
        if (object3 != null) {
            object3 = a9.a;
            if (object3 == null) {
                object3 = "mRecyclerView";
                Intrinsics.z((String)object3);
                n16 = 0;
                f13 = 0.0f;
                object7 = null;
            } else {
                object7 = object3;
            }
            object3 = a9.e;
            ((RecyclerView)object7).setAdapter((RecyclerView$Adapter)object3);
        }
    }
}

