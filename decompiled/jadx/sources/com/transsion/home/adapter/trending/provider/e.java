package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.m;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesContentItem;
import com.transsion.home.bean.HomePreferencesSelectType;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class e extends BaseItemProvider {

    /* renamed from: r  reason: collision with root package name */
    public static final a f53857r = new a((DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    public static final int f53858s = 8;

    /* renamed from: e  reason: collision with root package name */
    private final Set f53859e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    private Function1 f53860f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f53861g;

    /* renamed from: h  reason: collision with root package name */
    private Function3 f53862h;

    /* renamed from: i  reason: collision with root package name */
    private Function1 f53863i;

    /* renamed from: j  reason: collision with root package name */
    private final int f53864j = a0.a(12.0f);

    /* renamed from: k  reason: collision with root package name */
    private final int f53865k = a0.a(32.0f);

    /* renamed from: l  reason: collision with root package name */
    private final int f53866l = a0.a(68.0f);

    /* renamed from: m  reason: collision with root package name */
    private final int f53867m = a0.a(8.0f);

    /* renamed from: n  reason: collision with root package name */
    private final int f53868n = a0.a(16.0f);

    /* renamed from: o  reason: collision with root package name */
    private final int f53869o = a0.a(4.0f);

    /* renamed from: p  reason: collision with root package name */
    private final TextPaint f53870p;

    /* renamed from: q  reason: collision with root package name */
    private final Map f53871q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public e() {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize((float) a0.a(12.0f));
        this.f53870p = textPaint;
        this.f53871q = new LinkedHashMap();
    }

    private final void A(LinearLayout linearLayout, List list, boolean z10, int i11, LinearLayout linearLayout2) {
        int i12;
        int a11 = a0.a(8.0f);
        int i13 = 0;
        for (Object next : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                CollectionsKt.u();
            }
            LinearLayout E = E(linearLayout, (HomePreferencesContentItem) next, z10, i11, linearLayout2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, this.f53865k);
            if (i13 == 0) {
                i12 = a11;
            } else {
                i12 = this.f53867m;
            }
            layoutParams.setMarginStart(i12);
            linearLayout.addView(E, layoutParams);
            i13 = i14;
        }
    }

    private final void B(GradientTextView gradientTextView, Context context, boolean z10) {
        int color = b.getColor(context, R$color.white_80);
        int color2 = b.getColor(context, R$color.brand_new_gradient_start);
        int color3 = b.getColor(context, R$color.brand_new_gradient_center);
        int color4 = b.getColor(context, R$color.brand_new_gradient_end);
        if (!z10) {
            color2 = color;
        }
        if (!z10) {
            color3 = color;
        }
        if (z10) {
            color = color4;
        }
        gradientTextView.setGradientColors(color2, color3, color);
    }

    /* access modifiers changed from: private */
    public static final void D(e eVar, HomePreferencesConfig homePreferencesConfig, View view) {
        Function1 function1 = eVar.f53860f;
        if (function1 != null) {
            function1.invoke(homePreferencesConfig);
        }
    }

    private final LinearLayout E(ViewGroup viewGroup, HomePreferencesContentItem homePreferencesContentItem, boolean z10, int i11, LinearLayout linearLayout) {
        int i12;
        Context context = viewGroup.getContext();
        boolean contains = this.f53859e.contains(homePreferencesContentItem.getValue());
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setMinimumWidth(this.f53866l);
        int i13 = this.f53864j;
        linearLayout2.setPadding(i13, 0, i13, 0);
        linearLayout2.setBackground(b.getDrawable(context, R$drawable.bg_preferences_tag));
        linearLayout2.setSelected(contains);
        linearLayout2.setTag(homePreferencesContentItem.getValue());
        Intrinsics.e(context);
        GradientTextView gradientTextView = new GradientTextView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        gradientTextView.setText(homePreferencesContentItem.getName());
        gradientTextView.setTextSize(12.0f);
        gradientTextView.setMaxLines(1);
        gradientTextView.setGravity(17);
        gradientTextView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        B(gradientTextView, context, contains);
        ImageView imageView = new ImageView(context);
        if (contains) {
            i12 = R$drawable.ic_preferences_heart_selected;
        } else {
            i12 = R$drawable.ic_preferences_heart_unselected;
        }
        imageView.setImageResource(i12);
        int i14 = this.f53868n;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i14, i14);
        layoutParams.setMarginStart(this.f53869o);
        imageView.setLayoutParams(layoutParams);
        linearLayout2.addView(gradientTextView);
        linearLayout2.addView(imageView);
        linearLayout2.setOnClickListener(new d(z10, this, homePreferencesContentItem, linearLayout, i11, context, linearLayout2, imageView, gradientTextView));
        return linearLayout2;
    }

    /* access modifiers changed from: private */
    public static final void F(boolean z10, e eVar, HomePreferencesContentItem homePreferencesContentItem, LinearLayout linearLayout, int i11, Context context, LinearLayout linearLayout2, ImageView imageView, GradientTextView gradientTextView, View view) {
        int i12;
        if (z10) {
            if (eVar.f53859e.contains(homePreferencesContentItem.getValue())) {
                eVar.f53859e.remove(homePreferencesContentItem.getValue());
            } else {
                eVar.f53859e.clear();
                eVar.f53859e.add(homePreferencesContentItem.getValue());
            }
            eVar.I(linearLayout);
        } else {
            boolean contains = eVar.f53859e.contains(homePreferencesContentItem.getValue());
            boolean z11 = !contains;
            if (contains) {
                eVar.f53859e.remove(homePreferencesContentItem.getValue());
            } else if (i11 <= 0 || eVar.f53859e.size() < i11) {
                eVar.f53859e.add(homePreferencesContentItem.getValue());
            } else {
                String string = context.getString(R$string.home_preferences_max_select_tips, new Object[]{Integer.valueOf(i11)});
                Intrinsics.g(string, "getString(...)");
                m.f(string);
                return;
            }
            linearLayout2.setSelected(z11);
            if (!contains) {
                i12 = R$drawable.ic_preferences_heart_selected;
            } else {
                i12 = R$drawable.ic_preferences_heart_unselected;
            }
            imageView.setImageResource(i12);
            Intrinsics.e(context);
            eVar.B(gradientTextView, context, z11);
        }
        Function1 function1 = eVar.f53861g;
        if (function1 != null) {
            function1.invoke(CollectionsKt.R0(eVar.f53859e));
        }
    }

    private final List G(List list, int i11) {
        List[] listArr = new List[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            listArr[i12] = new ArrayList();
        }
        float[] fArr = new float[i11];
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HomePreferencesContentItem homePreferencesContentItem = (HomePreferencesContentItem) it.next();
            float H = H(homePreferencesContentItem.getName());
            float f11 = Float.MAX_VALUE;
            int i13 = -1;
            for (int i14 = 0; i14 < i11; i14++) {
                if (listArr[i14].size() < 8) {
                    float f12 = fArr[i14];
                    if (f12 < f11) {
                        i13 = i14;
                        f11 = f12;
                    }
                }
            }
            if (i13 == -1) {
                break;
            }
            listArr[i13].add(homePreferencesContentItem);
            fArr[i13] = fArr[i13] + H + ((float) this.f53867m);
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i15 = 0; i15 < i11; i15++) {
            arrayList.add(CollectionsKt.R0(listArr[i15]));
        }
        return arrayList;
    }

    private final float H(String str) {
        return Math.max(((float) (this.f53864j * 2)) + this.f53870p.measureText(str) + ((float) this.f53869o) + ((float) this.f53868n), (float) this.f53866l);
    }

    /* JADX WARNING: type inference failed for: r6v2, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void I(android.view.ViewGroup r13) {
        /*
            r12 = this;
            int r0 = r13.getChildCount()
            r1 = 0
            r2 = r1
        L_0x0006:
            if (r2 >= r0) goto L_0x007f
            android.view.View r3 = r13.getChildAt(r2)
            boolean r4 = r3 instanceof android.widget.LinearLayout
            if (r4 == 0) goto L_0x007c
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            int r4 = r3.getChildCount()
            r5 = r1
        L_0x0017:
            if (r5 >= r4) goto L_0x007c
            android.view.View r6 = r3.getChildAt(r5)
            boolean r7 = r6 instanceof android.widget.LinearLayout
            if (r7 == 0) goto L_0x0079
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            java.lang.Object r7 = r6.getTag()
            boolean r7 = r7 instanceof java.lang.String
            if (r7 == 0) goto L_0x0079
            java.lang.Object r7 = r6.getTag()
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.f(r7, r8)
            java.lang.String r7 = (java.lang.String) r7
            java.util.Set r8 = r12.f53859e
            boolean r7 = r8.contains(r7)
            r6.setSelected(r7)
            int r8 = r6.getChildCount()
            r9 = 2
            if (r8 < r9) goto L_0x0079
            android.view.View r8 = r6.getChildAt(r1)
            boolean r9 = r8 instanceof com.transsion.baseui.widget.GradientTextView
            r10 = 0
            if (r9 == 0) goto L_0x0052
            com.transsion.baseui.widget.GradientTextView r8 = (com.transsion.baseui.widget.GradientTextView) r8
            goto L_0x0053
        L_0x0052:
            r8 = r10
        L_0x0053:
            if (r8 == 0) goto L_0x0061
            android.content.Context r9 = r6.getContext()
            java.lang.String r11 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r9, r11)
            r12.B(r8, r9, r7)
        L_0x0061:
            r8 = 1
            android.view.View r6 = r6.getChildAt(r8)
            boolean r8 = r6 instanceof android.widget.ImageView
            if (r8 == 0) goto L_0x006d
            r10 = r6
            android.widget.ImageView r10 = (android.widget.ImageView) r10
        L_0x006d:
            if (r10 == 0) goto L_0x0079
            if (r7 == 0) goto L_0x0074
            int r6 = com.transsion.home.R$drawable.ic_preferences_heart_selected
            goto L_0x0076
        L_0x0074:
            int r6 = com.transsion.home.R$drawable.ic_preferences_heart_unselected
        L_0x0076:
            r10.setImageResource(r6)
        L_0x0079:
            int r5 = r5 + 1
            goto L_0x0017
        L_0x007c:
            int r2 = r2 + 1
            goto L_0x0006
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.provider.e.I(android.view.ViewGroup):void");
    }

    /* renamed from: C */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String str;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        e eVar = this;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        Intrinsics.h(baseViewHolder2, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        long nanoTime = System.nanoTime();
        HomePreferencesConfig homePreferencesConfig = operateItem.getHomePreferencesConfig();
        if (homePreferencesConfig != null) {
            List<HomePreferencesContentItem> options = homePreferencesConfig.getOptions();
            if (!options.isEmpty()) {
                TextView textView = (TextView) baseViewHolder2.getViewOrNull(R$id.tv_title);
                if (textView != null) {
                    textView.setText(homePreferencesConfig.getTitle());
                }
                ImageView imageView = (ImageView) baseViewHolder2.getViewOrNull(R$id.iv_close);
                if (imageView != null) {
                    imageView.setOnClickListener(new c(eVar, homePreferencesConfig));
                }
                LinearLayout linearLayout = (LinearLayout) baseViewHolder2.getViewOrNull(R$id.ll_rows_container);
                if (linearLayout != null) {
                    boolean c11 = Intrinsics.c(homePreferencesConfig.getSelectType(), HomePreferencesSelectType.SINGLE.getValue());
                    String labelId = homePreferencesConfig.getLabelId();
                    List list = (List) eVar.f53871q.get(labelId);
                    if (list != null) {
                        List x10 = CollectionsKt.x(list);
                        if (x10.size() == options.size()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            Iterable<HomePreferencesContentItem> iterable = x10;
                            ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
                            for (HomePreferencesContentItem value : iterable) {
                                arrayList.add(value.getValue());
                            }
                            Iterable<HomePreferencesContentItem> iterable2 = options;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable2, 10));
                            for (HomePreferencesContentItem value2 : iterable2) {
                                arrayList2.add(value2.getValue());
                            }
                            z11 = Intrinsics.c(arrayList, arrayList2);
                        } else {
                            z11 = false;
                        }
                        if (!z10 || !z11) {
                            if (options.size() <= 8) {
                                i12 = 1;
                            } else {
                                i12 = (int) ((float) Math.ceil((double) (((float) options.size()) / ((float) 8))));
                            }
                            list = eVar.G(options, i12);
                            eVar.f53871q.put(labelId, list);
                        }
                    } else {
                        if (options.size() <= 8) {
                            i11 = 1;
                        } else {
                            i11 = (int) ((float) Math.ceil((double) (((float) options.size()) / ((float) 8))));
                        }
                        list = eVar.G(options, i11);
                        eVar.f53871q.put(labelId, list);
                    }
                    int size = list.size();
                    Object tag = linearLayout.getTag();
                    if (tag instanceof String) {
                        str = (String) tag;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.c(str, labelId) || linearLayout.getChildCount() == 0) {
                        linearLayout.removeAllViews();
                        int i13 = 0;
                        for (Object next : list) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                CollectionsKt.u();
                            }
                            List list2 = (List) next;
                            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                            linearLayout2.setOrientation(0);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            if (i13 > 0) {
                                layoutParams.topMargin = eVar.f53867m;
                            }
                            linearLayout2.setLayoutParams(layoutParams);
                            A(linearLayout2, list2, c11, homePreferencesConfig.getMaxSelectNum(), linearLayout);
                            linearLayout.addView(linearLayout2);
                            eVar = this;
                            i13 = i14;
                        }
                        linearLayout.setTag(labelId);
                    }
                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) baseViewHolder2.getViewOrNull(R$id.hsv_tags);
                    if (horizontalScrollView != null) {
                        horizontalScrollView.scrollTo(0, 0);
                    }
                    a.C0299a aVar = lg.a.f27369a;
                    int size2 = options.size();
                    a.C0299a.f(aVar, "HomePreferencesProvider", "convert cost=" + (((float) (System.nanoTime() - nanoTime)) / 1000000.0f) + "ms, items=" + size2 + ", rows=" + size, false, 4, (Object) null);
                }
            }
        }
    }

    public final void J(Function1 function1) {
        this.f53860f = function1;
    }

    public final void K(Function1 function1) {
        this.f53863i = function1;
    }

    public final void L(Function3 function3) {
        this.f53862h = function3;
    }

    public int l() {
        return PostItemType.PREFERENCES.ordinal();
    }

    public int m() {
        return R$layout.item_home_preferences;
    }

    public void t(BaseViewHolder baseViewHolder) {
        OperateItem operateItem;
        HomePreferencesConfig homePreferencesConfig;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        BaseProviderMultiAdapter g11 = g();
        OperateItem operateItem2 = null;
        if (g11 == null || (data = g11.getData()) == null) {
            operateItem = null;
        } else {
            operateItem = (OperateItem) CollectionsKt.l0(data, bindingAdapterPosition);
        }
        if (operateItem instanceof OperateItem) {
            operateItem2 = operateItem;
        }
        if (operateItem2 != null && (homePreferencesConfig = operateItem2.getHomePreferencesConfig()) != null) {
            a.C0299a.f(lg.a.f27369a, "HomePreferencesProvider", "onViewAttachedToWindow: labelId=" + homePreferencesConfig.getLabelId(), false, 4, (Object) null);
            Function1 function1 = this.f53863i;
            if (function1 != null) {
                function1.invoke(homePreferencesConfig);
            }
        }
    }

    public void u(BaseViewHolder baseViewHolder) {
        OperateItem operateItem;
        HomePreferencesConfig homePreferencesConfig;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        BaseProviderMultiAdapter g11 = g();
        OperateItem operateItem2 = null;
        if (g11 == null || (data = g11.getData()) == null) {
            operateItem = null;
        } else {
            operateItem = (OperateItem) CollectionsKt.l0(data, bindingAdapterPosition);
        }
        if (operateItem instanceof OperateItem) {
            operateItem2 = operateItem;
        }
        if (operateItem2 != null && (homePreferencesConfig = operateItem2.getHomePreferencesConfig()) != null) {
            Iterable<HomePreferencesContentItem> options = homePreferencesConfig.getOptions();
            ArrayList arrayList = new ArrayList(CollectionsKt.v(options, 10));
            for (HomePreferencesContentItem value : options) {
                arrayList.add(value.getValue());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object next : arrayList) {
                if (this.f53859e.contains((String) next)) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.isEmpty()) {
                a.C0299a.f(lg.a.f27369a, "HomePreferencesProvider", "onViewDetachedFromWindow: no selection, skip submit, labelId=" + homePreferencesConfig.getLabelId(), false, 4, (Object) null);
                return;
            }
            a.C0299a.f(lg.a.f27369a, "HomePreferencesProvider", "onViewDetachedFromWindow: try submit, labelId=" + homePreferencesConfig.getLabelId() + ", options=" + arrayList2, false, 4, (Object) null);
            Function3 function3 = this.f53862h;
            if (function3 != null) {
                function3.invoke(homePreferencesConfig, arrayList2, "opt_scroll");
            }
        }
    }
}
