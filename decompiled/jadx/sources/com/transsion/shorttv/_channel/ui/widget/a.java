package com.transsion.shorttv._channel.ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.slider.RangeSlider;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.model.ShortTvFilterVal;
import com.transsion.shorttv._channel.model.ShortTvItem;
import com.transsion.shorttv._channel.model.ShortTvRangeValue;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sr.d;
import sr.e;
import sr.f;
import sr.g;

/* compiled from: source */
public final class a extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView f64875a;

    /* renamed from: b  reason: collision with root package name */
    private View f64876b;

    /* renamed from: c  reason: collision with root package name */
    private View f64877c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f64878d;

    /* renamed from: e  reason: collision with root package name */
    private b f64879e;

    /* renamed from: f  reason: collision with root package name */
    private List f64880f = CollectionsKt.l();

    /* renamed from: g  reason: collision with root package name */
    private Map f64881g = new LinkedHashMap();

    /* renamed from: h  reason: collision with root package name */
    private Function1 f64882h;

    /* renamed from: i  reason: collision with root package name */
    private final Map f64883i = new LinkedHashMap();

    /* renamed from: com.transsion.shorttv._channel.ui.widget.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0744a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f64884a;

        /* renamed from: b  reason: collision with root package name */
        private final FlexboxLayout f64885b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0744a(View view, TextView textView, FlexboxLayout flexboxLayout) {
            super(view);
            Intrinsics.h(view, "itemView");
            Intrinsics.h(textView, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.h(flexboxLayout, "flexbox");
            this.f64884a = textView;
            this.f64885b = flexboxLayout;
        }

        public final FlexboxLayout f() {
            return this.f64885b;
        }

        public final TextView g() {
            return this.f64884a;
        }
    }

    /* compiled from: source */
    public final class b extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        private final List f64886a;

        /* renamed from: b  reason: collision with root package name */
        private final Map f64887b;

        /* renamed from: c  reason: collision with root package name */
        private final int f64888c;

        /* renamed from: d  reason: collision with root package name */
        private final int f64889d = 1;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a f64890e;

        public b(a aVar, List list, Map map) {
            Intrinsics.h(list, "items");
            Intrinsics.h(map, "selectItems");
            this.f64890e = aVar;
            this.f64886a = list;
            this.f64887b = map;
        }

        private final View i(String str, boolean z10, int i11) {
            LinearLayout linearLayout = new LinearLayout(this.f64890e.getContext());
            linearLayout.setGravity(17);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius((float) a0.a(100.0f));
            if (z10) {
                gradientDrawable.setStroke(a0.a(1.0f), -1);
                gradientDrawable.setColor(linearLayout.getContext().getResources().getColor(R$color.short_tv_white_40));
            } else {
                gradientDrawable.setStroke(a0.a(1.0f), linearLayout.getContext().getResources().getColor(R$color.short_tv_gray_light_40));
                gradientDrawable.setColor(0);
            }
            linearLayout.setBackground(gradientDrawable);
            TextView textView = new TextView(this.f64890e.getContext());
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setTextColor(-1);
            textView.setTypeface(Typeface.DEFAULT);
            linearLayout.addView(textView);
            return linearLayout;
        }

        /* access modifiers changed from: private */
        public static final void j(b bVar, ShortTvItem shortTvItem, ShortTvFilterVal shortTvFilterVal, int i11, View view) {
            bVar.f64887b.put(shortTvItem.getFilterType(), shortTvFilterVal.getId());
            bVar.notifyItemChanged(i11);
        }

        /* access modifiers changed from: private */
        public static final void k(RecyclerView.b0 b0Var, b bVar, ShortTvItem shortTvItem, RangeSlider rangeSlider, float f11, boolean z10) {
            Intrinsics.h(rangeSlider, "slider");
            List<Float> values = rangeSlider.getValues();
            Intrinsics.g(values, "getValues(...)");
            if (values.size() >= 2) {
                Float f12 = values.get(0);
                Float f13 = values.get(1);
                c cVar = (c) b0Var;
                cVar.h().setText(String.valueOf((int) f12.floatValue()));
                cVar.f().setText(String.valueOf((int) f13.floatValue()));
                Map map = bVar.f64887b;
                String filterType = shortTvItem.getFilterType();
                ShortTvPopupFilterView.a aVar = ShortTvPopupFilterView.Companion;
                Intrinsics.e(f12);
                float floatValue = f12.floatValue();
                Intrinsics.e(f13);
                map.put(filterType, aVar.a(floatValue, f13.floatValue()));
            }
        }

        public int getItemCount() {
            return this.f64886a.size();
        }

        public int getItemViewType(int i11) {
            if (((ShortTvItem) this.f64886a.get(i11)).getRangeVals() != null) {
                return this.f64889d;
            }
            return this.f64888c;
        }

        public void onBindViewHolder(RecyclerView.b0 b0Var, int i11) {
            List list;
            float f11;
            float f12;
            String str;
            Float t11;
            String str2;
            Float t12;
            Intrinsics.h(b0Var, "holder");
            ShortTvItem shortTvItem = (ShortTvItem) this.f64886a.get(i11);
            if (b0Var instanceof C0744a) {
                C0744a aVar = (C0744a) b0Var;
                aVar.g().setText(shortTvItem.getTitle());
                aVar.f().removeAllViews();
                int a11 = (this.f64890e.getContext().getResources().getDisplayMetrics().widthPixels - a0.a(44.0f)) / 2;
                int i12 = 0;
                for (Object next : shortTvItem.getFilterValsV2()) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    ShortTvFilterVal shortTvFilterVal = (ShortTvFilterVal) next;
                    View i14 = i(shortTvFilterVal.getName(), Intrinsics.c(this.f64887b.get(shortTvItem.getFilterType()), shortTvFilterVal.getId()), a11);
                    i14.setOnClickListener(new f(this, shortTvItem, shortTvFilterVal, i11));
                    FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(a11, a0.a(32.0f));
                    if (i12 % 2 == 0) {
                        layoutParams.rightMargin = a0.a(12.0f);
                    } else {
                        layoutParams.rightMargin = 0;
                    }
                    layoutParams.bottomMargin = a0.a(12.0f);
                    i14.setLayoutParams(layoutParams);
                    aVar.f().addView(i14);
                    i12 = i13;
                }
            } else if (b0Var instanceof c) {
                c cVar = (c) b0Var;
                cVar.i().setText(shortTvItem.getTitle());
                ShortTvRangeValue rangeVals = shortTvItem.getRangeVals();
                if (rangeVals != null) {
                    cVar.g().setValueFrom(rangeVals.getMinVal());
                    cVar.g().setValueTo(rangeVals.getMaxVal());
                    cVar.g().setStepSize(1.0f);
                    String str3 = (String) this.f64887b.get(shortTvItem.getFilterType());
                    if (str3 != null) {
                        list = StringsKt.S0(str3, new String[]{","}, false, 0, 6, (Object) null);
                    } else {
                        list = null;
                    }
                    if (list == null || (str2 = (String) CollectionsKt.l0(list, 0)) == null || (t12 = StringsKt.t(str2)) == null) {
                        f11 = rangeVals.getMinVal();
                    } else {
                        f11 = t12.floatValue();
                    }
                    if (list == null || (str = (String) CollectionsKt.l0(list, 1)) == null || (t11 = StringsKt.t(str)) == null) {
                        f12 = rangeVals.getMaxVal();
                    } else {
                        f12 = t11.floatValue();
                    }
                    cVar.g().setValues(Float.valueOf(f11), Float.valueOf(f12));
                    cVar.h().setText(String.valueOf((int) f11));
                    cVar.f().setText(String.valueOf((int) f12));
                    cVar.g().addOnChangeListener(new g(b0Var, this, shortTvItem));
                }
            }
        }

        public RecyclerView.b0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
            Intrinsics.h(viewGroup, "parent");
            LinearLayout linearLayout = new LinearLayout(this.f64890e.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            linearLayout.setPadding(0, 0, 0, a0.a(16.0f));
            TextView textView = new TextView(this.f64890e.getContext());
            textView.setTextSize(16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(Typeface.DEFAULT);
            textView.setPadding(0, 0, 0, a0.a(12.0f));
            linearLayout.addView(textView);
            if (i11 == this.f64888c) {
                FlexboxLayout flexboxLayout = new FlexboxLayout(this.f64890e.getContext());
                flexboxLayout.setFlexDirection(0);
                flexboxLayout.setFlexWrap(1);
                linearLayout.addView(flexboxLayout);
                return new C0744a(linearLayout, textView, flexboxLayout);
            }
            LinearLayout linearLayout2 = new LinearLayout(this.f64890e.getContext());
            linearLayout2.setOrientation(1);
            linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            RangeSlider rangeSlider = new RangeSlider(this.f64890e.getContext());
            rangeSlider.setValues(Float.valueOf(0.0f), Float.valueOf(100.0f));
            rangeSlider.setTrackActiveTintList(ColorStateList.valueOf(-1));
            rangeSlider.setTrackInactiveTintList(ColorStateList.valueOf(rangeSlider.getContext().getResources().getColor(R$color.short_tv_white_40)));
            rangeSlider.setThumbTintList(ColorStateList.valueOf(-1));
            rangeSlider.setTickVisible(false);
            LinearLayout linearLayout3 = new LinearLayout(this.f64890e.getContext());
            linearLayout3.setOrientation(0);
            TextView textView2 = new TextView(this.f64890e.getContext());
            textView2.setTextSize(12.0f);
            textView2.setTextColor(-1);
            Typeface typeface = Typeface.DEFAULT_BOLD;
            textView2.setTypeface(typeface);
            TextView textView3 = new TextView(this.f64890e.getContext());
            textView3.setTextSize(12.0f);
            textView3.setTextColor(-1);
            textView3.setTypeface(typeface);
            linearLayout3.addView(textView2);
            View view = new View(this.f64890e.getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
            linearLayout3.addView(view);
            linearLayout3.addView(textView3);
            linearLayout2.addView(rangeSlider);
            linearLayout2.addView(linearLayout3);
            linearLayout.addView(linearLayout2);
            return new c(linearLayout, textView, rangeSlider, textView2, textView3);
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f64891a;

        /* renamed from: b  reason: collision with root package name */
        private final RangeSlider f64892b;

        /* renamed from: c  reason: collision with root package name */
        private final TextView f64893c;

        /* renamed from: d  reason: collision with root package name */
        private final TextView f64894d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(View view, TextView textView, RangeSlider rangeSlider, TextView textView2, TextView textView3) {
            super(view);
            Intrinsics.h(view, "itemView");
            Intrinsics.h(textView, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.h(rangeSlider, "slider");
            Intrinsics.h(textView2, "startLabel");
            Intrinsics.h(textView3, "endLabel");
            this.f64891a = textView;
            this.f64892b = rangeSlider;
            this.f64893c = textView2;
            this.f64894d = textView3;
        }

        public final TextView f() {
            return this.f64894d;
        }

        public final RangeSlider g() {
            return this.f64892b;
        }

        public final TextView h() {
            return this.f64893c;
        }

        public final TextView i() {
            return this.f64891a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, 16973834);
        Intrinsics.h(context, "context");
    }

    private final View e() {
        View view = new View(getContext());
        view.setBackgroundColor(view.getContext().getResources().getColor(R$color.short_tv_white_10));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, a0.a(1.0f)));
        return view;
    }

    private final boolean f() {
        if (this.f64881g.size() != this.f64883i.size()) {
            return true;
        }
        for (Map.Entry entry : this.f64881g.entrySet()) {
            if (!Intrinsics.c(this.f64883i.get((String) entry.getKey()), (String) entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "v");
        Intrinsics.h(windowInsetsCompat, "insets");
        z0.c insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.g(insets, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets.f21406d);
        return WindowInsetsCompat.CONSUMED;
    }

    /* access modifiers changed from: private */
    public static final void h(a aVar, View view) {
        aVar.k();
    }

    /* access modifiers changed from: private */
    public static final void i(a aVar, View view) {
        Function1 function1;
        if (aVar.f() && (function1 = aVar.f64882h) != null) {
            function1.invoke(Boolean.TRUE);
        }
        aVar.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void j(a aVar, View view) {
        aVar.dismiss();
        Function1 function1 = aVar.f64882h;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    private final void k() {
        for (ShortTvItem shortTvItem : this.f64880f) {
            if (shortTvItem.getRangeVals() != null) {
                this.f64881g.put(shortTvItem.getFilterType(), ShortTvPopupFilterView.Companion.a(shortTvItem.getRangeVals().getMinVal(), shortTvItem.getRangeVals().getMaxVal()));
            } else if (!shortTvItem.getFilterValsV2().isEmpty()) {
                this.f64881g.put(shortTvItem.getFilterType(), shortTvItem.getFilterValsV2().get(0).getId());
            }
        }
        b bVar = this.f64879e;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
    }

    public final void l(List list, Map map, Function1 function1) {
        Intrinsics.h(list, "items");
        Intrinsics.h(map, "selectItems");
        Intrinsics.h(function1, "callback");
        this.f64880f = list;
        this.f64881g.clear();
        this.f64881g.putAll(map);
        this.f64883i.clear();
        this.f64883i.putAll(map);
        this.f64882h = function1;
        this.f64879e = new b(this, this.f64880f, this.f64881g);
        RecyclerView recyclerView = this.f64875a;
        if (recyclerView != null) {
            if (recyclerView == null) {
                Intrinsics.z("mRecyclerView");
                recyclerView = null;
            }
            recyclerView.setAdapter(this.f64879e);
        }
        if (!isShowing()) {
            show();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        RecyclerView recyclerView;
        Window window;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 35 && (window = getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            View findViewById = window.getDecorView().findViewById(16908290);
            Intrinsics.e(findViewById);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById, new sr.b());
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.addFlags(Integer.MIN_VALUE);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setStatusBarColor(getContext().getResources().getColor(R$color.short_tv_black_90));
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(linearLayout.getContext().getResources().getColor(R$color.short_tv_black_90));
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(a0.a(16.0f), a0.a(12.0f), a0.a(16.0f), a0.a(12.0f));
        TextView textView = new TextView(getContext());
        textView.setText(textView.getContext().getString(R$string.short_tv_filter_more_title));
        textView.setTextSize(18.0f);
        textView.setTextColor(-1);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R$drawable.short_tv_music_iv_close);
        imageView.setColorFilter(imageView.getContext().getResources().getColor(R$color.short_tv_white));
        imageView.setLayoutParams(new LinearLayout.LayoutParams(a0.a(21.0f), a0.a(21.0f)));
        imageView.setOnClickListener(new sr.c(this));
        this.f64878d = imageView;
        linearLayout2.addView(textView);
        ImageView imageView2 = this.f64878d;
        if (imageView2 == null) {
            Intrinsics.z("mCloseBtn");
            imageView2 = null;
        }
        linearLayout2.addView(imageView2);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(e());
        RecyclerView recyclerView2 = new RecyclerView(getContext());
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        recyclerView2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        recyclerView2.setPadding(a0.a(16.0f), a0.a(12.0f), a0.a(16.0f), a0.a(12.0f));
        recyclerView2.setClipToPadding(false);
        this.f64875a = recyclerView2;
        linearLayout.addView(recyclerView2);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(1);
        linearLayout3.setBackgroundColor(linearLayout3.getContext().getResources().getColor(R$color.short_tv_black_90));
        linearLayout3.addView(e());
        LinearLayout linearLayout4 = new LinearLayout(getContext());
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(a0.a(16.0f), a0.a(12.0f), a0.a(16.0f), a0.a(16.0f));
        LinearLayout linearLayout5 = new LinearLayout(getContext());
        linearLayout5.setLayoutParams(new LinearLayout.LayoutParams(-2, a0.a(48.0f)));
        linearLayout5.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius((float) a0.a(100.0f));
        gradientDrawable.setStroke(a0.a(1.0f), linearLayout5.getContext().getResources().getColor(R$color.short_tv_white));
        gradientDrawable.setColor(0);
        linearLayout5.setBackground(gradientDrawable);
        linearLayout5.setOnClickListener(new d(this));
        TextView textView2 = new TextView(linearLayout5.getContext());
        textView2.setText(textView2.getContext().getString(R$string.short_tv_filter_reset));
        textView2.setTextSize(18.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(typeface);
        textView2.setPadding(a0.a(24.0f), 0, a0.a(24.0f), 0);
        linearLayout5.addView(textView2);
        this.f64876b = linearLayout5;
        LinearLayout linearLayout6 = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, a0.a(48.0f), 1.0f);
        layoutParams.setMarginStart(a0.a(12.0f));
        linearLayout6.setLayoutParams(layoutParams);
        linearLayout6.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius((float) a0.a(100.0f));
        gradientDrawable2.setColor(linearLayout6.getContext().getResources().getColor(R$color.short_tv_white));
        linearLayout6.setBackground(gradientDrawable2);
        linearLayout6.setOnClickListener(new e(this));
        TextView textView3 = new TextView(linearLayout6.getContext());
        textView3.setText(textView3.getContext().getString(R$string.short_tv_filter_confirm));
        textView3.setTextSize(18.0f);
        textView3.setTextColor(textView3.getContext().getResources().getColor(R$color.short_tv_black));
        textView3.setTypeface(typeface);
        linearLayout6.addView(textView3);
        this.f64877c = linearLayout6;
        View view = this.f64876b;
        if (view == null) {
            Intrinsics.z("mResetBtn");
            view = null;
        }
        linearLayout4.addView(view);
        View view2 = this.f64877c;
        if (view2 == null) {
            Intrinsics.z("mConfirmBtn");
            view2 = null;
        }
        linearLayout4.addView(view2);
        linearLayout3.addView(linearLayout4);
        linearLayout.addView(linearLayout3);
        setContentView(linearLayout);
        if (this.f64879e != null) {
            RecyclerView recyclerView3 = this.f64875a;
            if (recyclerView3 == null) {
                Intrinsics.z("mRecyclerView");
                recyclerView = null;
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setAdapter(this.f64879e);
        }
    }
}
