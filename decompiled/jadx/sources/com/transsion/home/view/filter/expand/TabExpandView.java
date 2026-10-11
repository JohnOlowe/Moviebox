package com.transsion.home.view.filter.expand;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import gl.l0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import sl.d;
import sl.e;
import tl.a;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u001aJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010\u001aJ0\u0010%\u001a\u00020\u000f2!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0!¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b'\u0010\u0011R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R(\u00106\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\"\u00109\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00105R3\u0010<\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010=R\"\u0010E\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/transsion/home/view/filter/expand/TabExpandView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Ltl/a;", "list", "", "l", "(Ljava/util/List;)V", "item", "Landroid/view/View;", "itemView", "f", "(Ltl/a;Landroid/view/View;)Landroid/view/View;", "m", "(Ltl/a;)V", "i", "()V", "", "enable", "enableExpand", "(Z)V", "collapse", "expand", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onItemClickListener", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "updateData", "Lgl/l0;", "a", "Lgl/l0;", "getBinding", "()Lgl/l0;", "setBinding", "(Lgl/l0;)V", "binding", "b", "Ljava/util/List;", "datas", "", "c", "Ljava/util/Map;", "rowMap", "", "d", "itemInRow", "e", "Lkotlin/jvm/functions/Function1;", "mOnItemClickListener", "Ltl/a;", "curSelectItem", "g", "I", "getInParentIndex", "()I", "setInParentIndex", "(I)V", "inParentIndex", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TabExpandView extends FrameLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private l0 f54814a;

    /* renamed from: b  reason: collision with root package name */
    private List f54815b;

    /* renamed from: c  reason: collision with root package name */
    private Map f54816c;

    /* renamed from: d  reason: collision with root package name */
    private Map f54817d;

    /* renamed from: e  reason: collision with root package name */
    private Function1 f54818e;

    /* renamed from: f  reason: collision with root package name */
    private a f54819f;

    /* renamed from: g  reason: collision with root package name */
    private int f54820g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TabExpandView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(TabExpandView tabExpandView, View view) {
        AppCompatTextView appCompatTextView = tabExpandView.f54814a.f61474c;
        appCompatTextView.setSelected(!appCompatTextView.isSelected());
        if (tabExpandView.f54814a.f61474c.isSelected()) {
            tabExpandView.expand();
        } else {
            tabExpandView.collapse();
        }
    }

    private final View f(a aVar, View view) {
        Typeface typeface;
        if (view == null) {
            view = s6.a.a(this, R$layout.adapter_filter_item);
        }
        TextView textView = (TextView) view.findViewById(R$id.filter_item_name);
        textView.setText(aVar.a());
        if (aVar.d()) {
            this.f54819f = aVar;
            textView.setBackgroundResource(R$drawable.bg_selected_filter_item);
            textView.setTextColor(b.getColor(textView.getContext(), R$color.text_01));
            typeface = Typeface.defaultFromStyle(1);
        } else {
            textView.setBackgroundResource(R$color.transparent);
            textView.setTextColor(b.getColor(textView.getContext(), R$color.text_02));
            typeface = Typeface.defaultFromStyle(0);
        }
        textView.setTypeface(typeface);
        view.setOnClickListener(new e(this, aVar, view));
        return view;
    }

    static /* synthetic */ View g(TabExpandView tabExpandView, a aVar, View view, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            view = null;
        }
        return tabExpandView.f(aVar, view);
    }

    /* access modifiers changed from: private */
    public static final void h(TabExpandView tabExpandView, a aVar, View view, View view2) {
        tabExpandView.m(aVar);
        tabExpandView.f(aVar, view);
        Function1 function1 = tabExpandView.f54818e;
        if (function1 != null) {
            function1.invoke(aVar);
        }
    }

    private final void i() {
        this.f54814a.f61473b.post(new sl.b(this));
    }

    /* access modifiers changed from: private */
    public static final void j(TabExpandView tabExpandView) {
        int rowsCount = tabExpandView.f54814a.f61473b.getRowsCount();
        int i11 = 0;
        for (int i12 = 0; i12 < rowsCount; i12++) {
            ArrayList arrayList = new ArrayList();
            int countInRow = tabExpandView.f54814a.f61473b.getCountInRow(i12);
            int i13 = 0;
            while (i13 < countInRow) {
                int i14 = i11 + 1;
                a aVar = (a) tabExpandView.f54815b.get(i11);
                tabExpandView.f54817d.put(aVar.c(), Integer.valueOf(i12));
                arrayList.add(aVar);
                i13++;
                i11 = i14;
            }
            tabExpandView.f54816c.put(Integer.valueOf(i12), arrayList);
        }
        if (tabExpandView.f54816c.size() > 1) {
            AppCompatTextView appCompatTextView = tabExpandView.f54814a.f61474c;
            Intrinsics.g(appCompatTextView, "tvExpand");
            c.k(appCompatTextView);
            return;
        }
        AppCompatTextView appCompatTextView2 = tabExpandView.f54814a.f61474c;
        Intrinsics.g(appCompatTextView2, "tvExpand");
        c.h(appCompatTextView2);
    }

    /* access modifiers changed from: private */
    public static final void k(TabExpandView tabExpandView) {
        String str;
        Map map = tabExpandView.f54817d;
        a aVar = tabExpandView.f54819f;
        if (aVar != null) {
            str = aVar.c();
        } else {
            str = null;
        }
        List list = (List) tabExpandView.f54816c.get((Integer) map.get(str));
        if (list == null) {
            list = tabExpandView.f54815b;
        }
        tabExpandView.l(list);
    }

    private final void l(List list) {
        int childCount = this.f54814a.f61473b.getChildCount();
        int i11 = 0;
        if (list.size() <= childCount) {
            while (i11 < childCount) {
                View childAt = this.f54814a.f61473b.getChildAt(i11);
                if (i11 < list.size()) {
                    Intrinsics.e(childAt);
                    c.k(childAt);
                    f((a) list.get(i11), childAt);
                } else {
                    Intrinsics.e(childAt);
                    c.g(childAt);
                }
                i11++;
            }
            return;
        }
        this.f54814a.f61473b.removeAllViews();
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            a aVar = (a) next;
            View childAt2 = this.f54814a.f61473b.getChildAt(i11);
            if (childAt2 != null) {
                f(aVar, childAt2);
            } else {
                this.f54814a.f61473b.addView(g(this, aVar, (View) null, 2, (Object) null));
            }
            i11 = i12;
        }
    }

    private final void m(a aVar) {
        for (a aVar2 : this.f54815b) {
            aVar2.e(Intrinsics.c(aVar2, aVar));
        }
        this.f54819f = aVar;
    }

    public final void collapse() {
        this.f54814a.f61473b.setMaxRows(1);
        this.f54814a.f61474c.setSelected(false);
        this.f54814a.f61473b.post(new d(this));
    }

    public final void enableExpand(boolean z10) {
        this.f54814a.f61474c.setEnabled(z10);
    }

    public final void expand() {
        this.f54814a.f61473b.setMaxRows(Integer.MAX_VALUE);
        this.f54814a.f61474c.setSelected(true);
        l(this.f54815b);
    }

    public final l0 getBinding() {
        return this.f54814a;
    }

    public final int getInParentIndex() {
        return this.f54820g;
    }

    public final void setBinding(l0 l0Var) {
        Intrinsics.h(l0Var, "<set-?>");
        this.f54814a = l0Var;
    }

    public final void setInParentIndex(int i11) {
        this.f54820g = i11;
    }

    public final void setOnItemClickListener(Function1<? super a, Unit> function1) {
        Intrinsics.h(function1, "onItemClickListener");
        this.f54818e = function1;
    }

    public final void updateData(List<a> list) {
        Intrinsics.h(list, "list");
        this.f54815b = list;
        this.f54816c.clear();
        this.f54817d.clear();
        l(list);
        i();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TabExpandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        l0 c11 = l0.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f54814a = c11;
        this.f54815b = new ArrayList();
        this.f54816c = new LinkedHashMap();
        this.f54817d = new LinkedHashMap();
        this.f54820g = -1;
        this.f54814a.f61474c.setOnClickListener(new sl.c(this));
    }
}
