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
import com.transsion.home.bean.ugc.UGCFilterItem;
import gl.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import sl.j;
import sl.k;
import sl.l;
import sl.m;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0013\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001.B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u001aJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010\u001aJ0\u0010%\u001a\u00020\u000f2!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0!¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b+\u0010,R\"\u00104\u001a\u00020-8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R(\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010=\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\t088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R3\u0010@\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010AR\"\u0010I\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/transsion/home/view/filter/expand/UGCTabExpandView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/transsion/home/bean/ugc/UGCFilterItem;", "list", "", "l", "(Ljava/util/List;)V", "item", "Landroid/view/View;", "itemView", "f", "(Lcom/transsion/home/bean/ugc/UGCFilterItem;Landroid/view/View;)Landroid/view/View;", "m", "(Lcom/transsion/home/bean/ugc/UGCFilterItem;)V", "i", "()V", "", "enable", "enableExpand", "(Z)V", "collapse", "expand", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onItemClickListener", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "", "selectedId", "updateData", "(Ljava/util/List;Ljava/lang/String;)V", "getSelectedItem", "()Lcom/transsion/home/bean/ugc/UGCFilterItem;", "Lgl/l0;", "a", "Lgl/l0;", "getBinding", "()Lgl/l0;", "setBinding", "(Lgl/l0;)V", "binding", "b", "Ljava/util/List;", "datas", "", "c", "Ljava/util/Map;", "rowMap", "d", "itemInRow", "e", "Lkotlin/jvm/functions/Function1;", "mOnItemClickListener", "Lcom/transsion/home/bean/ugc/UGCFilterItem;", "curSelectItem", "g", "I", "getInParentIndex", "()I", "setInParentIndex", "(I)V", "inParentIndex", "Companion", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCTabExpandView extends FrameLayout {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private l0 f54832a;

    /* renamed from: b  reason: collision with root package name */
    private List f54833b;

    /* renamed from: c  reason: collision with root package name */
    private Map f54834c;

    /* renamed from: d  reason: collision with root package name */
    private Map f54835d;

    /* renamed from: e  reason: collision with root package name */
    private Function1 f54836e;

    /* renamed from: f  reason: collision with root package name */
    private UGCFilterItem f54837f;

    /* renamed from: g  reason: collision with root package name */
    private int f54838g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCTabExpandView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(UGCTabExpandView uGCTabExpandView, View view) {
        AppCompatTextView appCompatTextView = uGCTabExpandView.f54832a.f61474c;
        appCompatTextView.setSelected(!appCompatTextView.isSelected());
        if (uGCTabExpandView.f54832a.f61474c.isSelected()) {
            uGCTabExpandView.expand();
        } else {
            uGCTabExpandView.collapse();
        }
    }

    private final View f(UGCFilterItem uGCFilterItem, View view) {
        String str;
        Typeface typeface;
        if (view == null) {
            view = s6.a.a(this, R$layout.adapter_filter_item);
        }
        String categoryId = uGCFilterItem.getCategoryId();
        UGCFilterItem uGCFilterItem2 = this.f54837f;
        if (uGCFilterItem2 != null) {
            str = uGCFilterItem2.getCategoryId();
        } else {
            str = null;
        }
        boolean c11 = Intrinsics.c(categoryId, str);
        TextView textView = (TextView) view.findViewById(R$id.filter_item_name);
        textView.setText(uGCFilterItem.getNameDesc());
        if (c11) {
            textView.setBackgroundResource(R$drawable.bg_selected_filter_item);
            textView.setTextColor(b.getColor(textView.getContext(), R$color.text_01));
            Context context = textView.getContext();
            Intrinsics.g(context, "getContext(...)");
            typeface = jg.a.a(context);
        } else {
            textView.setBackgroundResource(R$color.transparent);
            textView.setTextColor(b.getColor(textView.getContext(), R$color.text_02));
            Context context2 = textView.getContext();
            Intrinsics.g(context2, "getContext(...)");
            typeface = jg.a.d(context2);
        }
        textView.setTypeface(typeface);
        view.setOnClickListener(new j(this, uGCFilterItem));
        return view;
    }

    static /* synthetic */ View g(UGCTabExpandView uGCTabExpandView, UGCFilterItem uGCFilterItem, View view, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            view = null;
        }
        return uGCTabExpandView.f(uGCFilterItem, view);
    }

    /* access modifiers changed from: private */
    public static final void h(UGCTabExpandView uGCTabExpandView, UGCFilterItem uGCFilterItem, View view) {
        uGCTabExpandView.m(uGCFilterItem);
        uGCTabExpandView.l(uGCTabExpandView.f54833b);
        Function1 function1 = uGCTabExpandView.f54836e;
        if (function1 != null) {
            function1.invoke(uGCFilterItem);
        }
        a.C0299a aVar = lg.a.f27369a;
        String categoryId = uGCFilterItem.getCategoryId();
        String name = uGCFilterItem.getName();
        aVar.c("UGCTabExpandView", "item clicked: id=" + categoryId + ", name=" + name, false);
    }

    private final void i() {
        this.f54832a.f61473b.post(new m(this));
    }

    /* access modifiers changed from: private */
    public static final void j(UGCTabExpandView uGCTabExpandView) {
        int rowsCount = uGCTabExpandView.f54832a.f61473b.getRowsCount();
        int i11 = 0;
        for (int i12 = 0; i12 < rowsCount; i12++) {
            ArrayList arrayList = new ArrayList();
            int countInRow = uGCTabExpandView.f54832a.f61473b.getCountInRow(i12);
            int i13 = 0;
            while (i13 < countInRow) {
                int i14 = i11 + 1;
                UGCFilterItem uGCFilterItem = (UGCFilterItem) uGCTabExpandView.f54833b.get(i11);
                Map map = uGCTabExpandView.f54835d;
                String categoryId = uGCFilterItem.getCategoryId();
                if (categoryId == null) {
                    categoryId = "";
                }
                map.put(categoryId, Integer.valueOf(i12));
                arrayList.add(uGCFilterItem);
                i13++;
                i11 = i14;
            }
            uGCTabExpandView.f54834c.put(Integer.valueOf(i12), arrayList);
        }
        if (uGCTabExpandView.f54834c.size() > 1) {
            AppCompatTextView appCompatTextView = uGCTabExpandView.f54832a.f61474c;
            Intrinsics.g(appCompatTextView, "tvExpand");
            c.k(appCompatTextView);
            return;
        }
        AppCompatTextView appCompatTextView2 = uGCTabExpandView.f54832a.f61474c;
        Intrinsics.g(appCompatTextView2, "tvExpand");
        c.h(appCompatTextView2);
    }

    /* access modifiers changed from: private */
    public static final void k(UGCTabExpandView uGCTabExpandView) {
        String str;
        Map map = uGCTabExpandView.f54835d;
        UGCFilterItem uGCFilterItem = uGCTabExpandView.f54837f;
        if (uGCFilterItem != null) {
            str = uGCFilterItem.getCategoryId();
        } else {
            str = null;
        }
        List list = (List) uGCTabExpandView.f54834c.get((Integer) map.get(str));
        if (list == null) {
            list = uGCTabExpandView.f54833b;
        }
        uGCTabExpandView.l(list);
    }

    private final void l(List list) {
        int childCount = this.f54832a.f61473b.getChildCount();
        int i11 = 0;
        if (list.size() <= childCount) {
            while (i11 < childCount) {
                View childAt = this.f54832a.f61473b.getChildAt(i11);
                if (i11 < list.size()) {
                    Intrinsics.e(childAt);
                    c.k(childAt);
                    f((UGCFilterItem) list.get(i11), childAt);
                } else {
                    Intrinsics.e(childAt);
                    c.g(childAt);
                }
                i11++;
            }
            return;
        }
        this.f54832a.f61473b.removeAllViews();
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            UGCFilterItem uGCFilterItem = (UGCFilterItem) next;
            View childAt2 = this.f54832a.f61473b.getChildAt(i11);
            if (childAt2 != null) {
                f(uGCFilterItem, childAt2);
            } else {
                this.f54832a.f61473b.addView(g(this, uGCFilterItem, (View) null, 2, (Object) null));
            }
            i11 = i12;
        }
    }

    private final void m(UGCFilterItem uGCFilterItem) {
        this.f54837f = uGCFilterItem;
    }

    public static /* synthetic */ void updateData$default(UGCTabExpandView uGCTabExpandView, List list, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        uGCTabExpandView.updateData(list, str);
    }

    public final void collapse() {
        this.f54832a.f61473b.setMaxRows(1);
        this.f54832a.f61474c.setSelected(false);
        this.f54832a.f61473b.post(new l(this));
    }

    public final void enableExpand(boolean z10) {
        this.f54832a.f61474c.setEnabled(z10);
    }

    public final void expand() {
        this.f54832a.f61473b.setMaxRows(Integer.MAX_VALUE);
        this.f54832a.f61474c.setSelected(true);
        l(this.f54833b);
    }

    public final l0 getBinding() {
        return this.f54832a;
    }

    public final int getInParentIndex() {
        return this.f54838g;
    }

    public final UGCFilterItem getSelectedItem() {
        return this.f54837f;
    }

    public final void setBinding(l0 l0Var) {
        Intrinsics.h(l0Var, "<set-?>");
        this.f54832a = l0Var;
    }

    public final void setInParentIndex(int i11) {
        this.f54838g = i11;
    }

    public final void setOnItemClickListener(Function1<? super UGCFilterItem, Unit> function1) {
        Intrinsics.h(function1, "onItemClickListener");
        this.f54836e = function1;
    }

    public final void updateData(List<UGCFilterItem> list, String str) {
        Object obj;
        Intrinsics.h(list, "list");
        this.f54833b = list;
        this.f54834c.clear();
        this.f54835d.clear();
        if (str != null) {
            Iterator it = this.f54833b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((UGCFilterItem) obj).getCategoryId(), str)) {
                    break;
                }
            }
            UGCFilterItem uGCFilterItem = (UGCFilterItem) obj;
            if (uGCFilterItem != null) {
                this.f54837f = uGCFilterItem;
            }
        }
        if (this.f54837f == null && !this.f54833b.isEmpty()) {
            this.f54837f = (UGCFilterItem) CollectionsKt.i0(this.f54833b);
        }
        l(list);
        i();
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        aVar.c("UGCTabExpandView", "updateData: size=" + size + ", selectedId=" + str, false);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCTabExpandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCTabExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        l0 c11 = l0.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f54832a = c11;
        this.f54833b = new ArrayList();
        this.f54834c = new LinkedHashMap();
        this.f54835d = new LinkedHashMap();
        this.f54838g = -1;
        this.f54832a.f61474c.setOnClickListener(new k(this));
    }
}
