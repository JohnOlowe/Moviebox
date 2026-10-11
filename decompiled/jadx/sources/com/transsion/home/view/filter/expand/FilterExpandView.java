package com.transsion.home.view.filter.expand;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.b0;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.viewmodel.MovieViewModel;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import sl.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010\u001f\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00152(\b\u0002\u0010\u001e\u001a\"\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010#R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R0\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/transsion/home/view/filter/expand/FilterExpandView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "index", "", "Ltl/a;", "data", "", "e", "(ILjava/util/List;)V", "", "filterType", "", "Lcom/transsion/home/bean/FilterVal;", "filterList", "selectedVal", "g", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/transsion/home/bean/Item;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "selectItems", "updateList", "(Ljava/util/List;Ljava/util/HashMap;)V", "target", "expandFilter", "(I)V", "", "a", "Z", "getHasInit", "()Z", "setHasInit", "(Z)V", "hasInit", "Lcom/transsion/home/viewmodel/MovieViewModel;", "b", "Lcom/transsion/home/viewmodel/MovieViewModel;", "getMovieModel", "()Lcom/transsion/home/viewmodel/MovieViewModel;", "setMovieModel", "(Lcom/transsion/home/viewmodel/MovieViewModel;)V", "movieModel", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "getReportEvent", "()Lkotlin/jvm/functions/Function1;", "setReportEvent", "(Lkotlin/jvm/functions/Function1;)V", "reportEvent", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public class FilterExpandView extends LinearLayoutCompat {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private boolean f54811a;

    /* renamed from: b  reason: collision with root package name */
    private MovieViewModel f54812b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f54813c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FilterExpandView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        setOrientation(1);
    }

    private final void e(int i11, List list) {
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        TabExpandView tabExpandView = new TabExpandView(context);
        tabExpandView.enableExpand(true);
        tabExpandView.updateData(list);
        tabExpandView.setInParentIndex(i11);
        tabExpandView.setOnItemClickListener(new a(this, tabExpandView));
        addView(tabExpandView);
    }

    /* access modifiers changed from: private */
    public static final Unit f(FilterExpandView filterExpandView, TabExpandView tabExpandView, tl.a aVar) {
        b0 n11;
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        filterExpandView.expandFilter(tabExpandView.getInParentIndex() + 1);
        MovieViewModel movieViewModel = filterExpandView.f54812b;
        if (!(movieViewModel == null || (n11 = movieViewModel.n()) == null)) {
            n11.q(aVar);
        }
        Function1 function1 = filterExpandView.f54813c;
        if (function1 != null) {
            function1.invoke(aVar);
        }
        return Unit.f74408a;
    }

    private final List g(String str, List list, String str2) {
        ArrayList arrayList = new ArrayList();
        if (str2 == null) {
            str2 = ((FilterVal) CollectionsKt.i0(list)).getName();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FilterVal filterVal = (FilterVal) it.next();
            arrayList.add(new tl.a(filterVal.getId(), filterVal.getName(), str, StringsKt.H(str2, filterVal.getName(), true), (String) null, 16, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    public static /* synthetic */ void updateList$default(FilterExpandView filterExpandView, List list, HashMap hashMap, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                hashMap = null;
            }
            filterExpandView.updateList(list, hashMap);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateList");
    }

    public final void expandFilter(int i11) {
        int i12 = 0;
        for (Object next : ViewGroupKt.getChildren(this)) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            View view = (View) next;
            TabExpandView tabExpandView = null;
            if (i12 != i11) {
                if (view instanceof TabExpandView) {
                    tabExpandView = (TabExpandView) view;
                }
                if (tabExpandView != null) {
                    tabExpandView.collapse();
                }
            } else {
                if (view instanceof TabExpandView) {
                    tabExpandView = (TabExpandView) view;
                }
                if (tabExpandView != null) {
                    tabExpandView.expand();
                }
            }
            i12 = i13;
        }
    }

    public final boolean getHasInit() {
        return this.f54811a;
    }

    public final MovieViewModel getMovieModel() {
        return this.f54812b;
    }

    public final Function1<tl.a, Unit> getReportEvent() {
        return this.f54813c;
    }

    public final void setHasInit(boolean z10) {
        this.f54811a = z10;
    }

    public final void setMovieModel(MovieViewModel movieViewModel) {
        this.f54812b = movieViewModel;
    }

    public final void setReportEvent(Function1<? super tl.a, Unit> function1) {
        this.f54813c = function1;
    }

    public final void updateList(List<Item> list, HashMap<String, String> hashMap) {
        String str;
        Intrinsics.h(list, "data");
        this.f54811a = true;
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            String str2 = null;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            Intrinsics.f(childAt, "null cannot be cast to non-null type com.transsion.home.view.filter.expand.TabExpandView");
            TabExpandView tabExpandView = (TabExpandView) childAt;
            if (i11 < list.size()) {
                c.k(tabExpandView);
                tabExpandView.setInParentIndex(i11);
                String filterType = list.get(i11).getFilterType();
                List<FilterVal> filterValsV2 = list.get(i11).getFilterValsV2();
                if (hashMap != null) {
                    str2 = hashMap.get(list.get(i11).getFilterType());
                }
                tabExpandView.updateData(g(filterType, filterValsV2, str2));
            } else {
                c.g(tabExpandView);
            }
            i11++;
        }
        if (list.size() > getChildCount()) {
            int size = list.size();
            for (int childCount2 = getChildCount(); childCount2 < size; childCount2++) {
                String filterType2 = list.get(childCount2).getFilterType();
                List<FilterVal> filterValsV22 = list.get(childCount2).getFilterValsV2();
                if (hashMap != null) {
                    str = hashMap.get(list.get(childCount2).getFilterType());
                } else {
                    str = null;
                }
                e(childCount2, g(filterType2, filterValsV22, str));
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FilterExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        setOrientation(1);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FilterExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        setOrientation(1);
    }
}
