package com.transsion.shorttv._channel.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import sr.h;
import sr.i;
import sr.j;
import sr.k;
import sr.r;
import yr.b;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 =2\u00020\u0001:\u0001-B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\"\u0010\u0015JG\u0010&\u001a\u00020\u00132\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2(\b\u0002\u0010%\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010#j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001`$¢\u0006\u0004\b&\u0010'J-\u0010+\u001a\u00020\u00132\u001e\u0010*\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160)\u0012\u0004\u0012\u00020\u00130(¢\u0006\u0004\b+\u0010,R0\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160#j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`$8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R0\u00102\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160)\u0012\u0004\u0012\u00020\u0013\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010;¨\u0006>"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/widget/ShortTvPopupFilterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/transsion/shorttv/_channel/model/ShortTvItem;", "filterItem", "", "i", "(Ljava/util/List;)Z", "data", "", "e", "(Ljava/util/List;)V", "", "text", "isSelected", "Landroid/view/View;", "h", "(Ljava/lang/String;Z)Landroid/view/View;", "anchor", "item", "selectedId", "l", "(Landroid/view/View;Lcom/transsion/shorttv/_channel/model/ShortTvItem;Ljava/lang/String;)V", "innerData", "j", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "selectItems", "initSelectData", "(Ljava/util/List;Ljava/util/HashMap;)V", "Lkotlin/Function1;", "", "callback", "setOnFilterListener", "(Lkotlin/jvm/functions/Function1;)V", "a", "Ljava/util/HashMap;", "selectItemsMap", "b", "Lkotlin/jvm/functions/Function1;", "onFilterChangedListener", "c", "Ljava/util/List;", "mData", "Lsr/r;", "d", "Lsr/r;", "mSingleFilterPopup", "Lcom/transsion/shorttv/_channel/ui/widget/a;", "Lcom/transsion/shorttv/_channel/ui/widget/a;", "mMultiFilterPopup", "Companion", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvPopupFilterView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final HashMap f64863a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Function1 f64864b;

    /* renamed from: c  reason: collision with root package name */
    private List f64865c;

    /* renamed from: d  reason: collision with root package name */
    private r f64866d;

    /* renamed from: e  reason: collision with root package name */
    private a f64867e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(float f11, float f12) {
            return ((int) f11) + "," + ((int) f12);
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvPopupFilterView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    private final void e(List list) {
        boolean z10;
        Object obj;
        String str;
        Iterable iterable = list;
        ArrayList<ShortTvItem> arrayList = new ArrayList<>();
        for (Object next : iterable) {
            ShortTvItem shortTvItem = (ShortTvItem) next;
            if (Intrinsics.c(shortTvItem.getShowOut(), "true") && shortTvItem.getRangeVals() == null) {
                arrayList.add(next);
            }
        }
        ArrayList<ShortTvItem> arrayList2 = new ArrayList<>();
        for (Object next2 : iterable) {
            if (Intrinsics.c(((ShortTvItem) next2).getShowOut(), "false")) {
                arrayList2.add(next2);
            }
        }
        for (ShortTvItem shortTvItem2 : arrayList2) {
            if (!shortTvItem2.getFilterValsV2().isEmpty() && this.f64863a.get(shortTvItem2.getFilterType()) == null) {
                this.f64863a.put(shortTvItem2.getFilterType(), shortTvItem2.getFilterValsV2().get(0).getId());
            }
        }
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
        horizontalScrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        for (ShortTvItem shortTvItem3 : arrayList) {
            String str2 = (String) this.f64863a.get(shortTvItem3.getFilterType());
            if (str2 == null) {
                if (!shortTvItem3.getFilterValsV2().isEmpty()) {
                    str2 = shortTvItem3.getFilterValsV2().get(0).getId();
                } else {
                    str2 = "";
                }
            }
            if (shortTvItem3.getFilterValsV2().isEmpty() || Intrinsics.c(str2, shortTvItem3.getFilterValsV2().get(0).getId())) {
                z10 = false;
            } else {
                z10 = true;
            }
            Iterator it = shortTvItem3.getFilterValsV2().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((ShortTvFilterVal) obj).getId(), str2)) {
                    break;
                }
            }
            ShortTvFilterVal shortTvFilterVal = (ShortTvFilterVal) obj;
            if (!z10) {
                str = shortTvItem3.getTitle();
            } else if (shortTvFilterVal == null || (str = shortTvFilterVal.getName()) == null) {
                str = str2;
            }
            View h11 = h(str, z10);
            h11.setOnClickListener(new h(this, h11, shortTvItem3, str2));
            linearLayout.addView(h11);
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(a0.a(8.0f), 1));
            linearLayout.addView(view);
        }
        View view2 = new View(getContext());
        view2.setLayoutParams(new LinearLayout.LayoutParams(0, 1, 1.0f));
        linearLayout.addView(view2);
        if (!arrayList2.isEmpty()) {
            boolean i11 = i(list);
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R$mipmap.short_tv_ic_sub_operation_filter);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(a0.a(24.0f), a0.a(24.0f)));
            if (i11) {
                imageView.setColorFilter(imageView.getContext().getResources().getColor(R$color.brand));
            } else {
                imageView.setColorFilter(imageView.getContext().getResources().getColor(R$color.short_tv_white));
            }
            imageView.setOnClickListener(new i(this, arrayList2));
            linearLayout.addView(imageView);
        }
        horizontalScrollView.addView(linearLayout);
        addView(horizontalScrollView);
    }

    /* access modifiers changed from: private */
    public static final void f(ShortTvPopupFilterView shortTvPopupFilterView, View view, ShortTvItem shortTvItem, String str, View view2) {
        shortTvPopupFilterView.l(view, shortTvItem, str);
    }

    /* access modifiers changed from: private */
    public static final void g(ShortTvPopupFilterView shortTvPopupFilterView, List list, View view) {
        shortTvPopupFilterView.j(list);
    }

    private final View h(String str, boolean z10) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, a0.a(28.0f)));
        linearLayout.setPadding(a0.a(12.0f), 0, a0.a(10.0f), 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius((float) a0.a(100.0f));
        if (z10) {
            gradientDrawable.setStroke(a0.a(1.0f), linearLayout.getContext().getResources().getColor(R$color.short_tv_white));
            gradientDrawable.setColor(linearLayout.getContext().getResources().getColor(R$color.short_tv_white_40));
        } else {
            gradientDrawable.setStroke(a0.a(1.0f), linearLayout.getContext().getResources().getColor(R$color.short_tv_gray_light_40));
            gradientDrawable.setColor(0);
        }
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(a0.a(120.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R$drawable.short_tv_ic_arrow_down);
        imageView.setColorFilter(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a0.a(16.0f), a0.a(16.0f));
        layoutParams.setMarginStart(a0.a(4.0f));
        imageView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        linearLayout.addView(imageView);
        return linearLayout;
    }

    private final boolean i(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ShortTvItem shortTvItem = (ShortTvItem) it.next();
                String str = (String) this.f64863a.get(shortTvItem.getFilterType());
                if (shortTvItem.getRangeVals() != null || !Intrinsics.c(shortTvItem.getShowOut(), "false")) {
                    if (shortTvItem.getRangeVals() != null) {
                        String a11 = Companion.a(shortTvItem.getRangeVals().getMinVal(), shortTvItem.getRangeVals().getMaxVal());
                        if (str != null && !Intrinsics.c(str, a11)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                } else if (str != null && !shortTvItem.getFilterValsV2().isEmpty() && !Intrinsics.c(str, shortTvItem.getFilterValsV2().get(0).getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void initSelectData$default(ShortTvPopupFilterView shortTvPopupFilterView, List list, HashMap hashMap, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hashMap = null;
        }
        shortTvPopupFilterView.initSelectData(list, hashMap);
    }

    private final void j(List list) {
        if (this.f64867e == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            this.f64867e = new a(context);
        }
        a aVar = this.f64867e;
        if (aVar != null) {
            aVar.l(list, this.f64863a, new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit k(ShortTvPopupFilterView shortTvPopupFilterView, boolean z10) {
        if (z10) {
            Function1 function1 = shortTvPopupFilterView.f64864b;
            if (function1 != null) {
                function1.invoke(shortTvPopupFilterView.f64863a);
            }
            List list = shortTvPopupFilterView.f64865c;
            if (list != null) {
                shortTvPopupFilterView.initSelectData(list, shortTvPopupFilterView.f64863a);
            }
        }
        return Unit.f74408a;
    }

    private final void l(View view, ShortTvItem shortTvItem, String str) {
        if (this.f64866d == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            this.f64866d = new r(context);
        }
        r rVar = this.f64866d;
        if (rVar != null) {
            rVar.j(shortTvItem, str, new j(this, shortTvItem));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m(ShortTvPopupFilterView shortTvPopupFilterView, ShortTvItem shortTvItem, String str) {
        if (str != null) {
            shortTvPopupFilterView.f64863a.put(shortTvItem.getFilterType(), str);
            Function1 function1 = shortTvPopupFilterView.f64864b;
            if (function1 != null) {
                function1.invoke(shortTvPopupFilterView.f64863a);
            }
            List list = shortTvPopupFilterView.f64865c;
            if (list != null) {
                shortTvPopupFilterView.initSelectData(list, shortTvPopupFilterView.f64863a);
            }
        }
        return Unit.f74408a;
    }

    public final void initSelectData(List<ShortTvItem> list, HashMap<String, String> hashMap) {
        this.f64865c = list;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            b.b(this);
            return;
        }
        b.e(this);
        this.f64863a.clear();
        if (hashMap != null) {
            this.f64863a.putAll(hashMap);
        }
        removeAllViews();
        e(list);
    }

    public final void setOnFilterListener(Function1<? super Map<String, String>, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f64864b = function1;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvPopupFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvPopupFilterView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
    }
}
