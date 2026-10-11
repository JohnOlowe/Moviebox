package com.transsion.home.view.filter.linear;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.HorizontalRecyclerview;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.home.R$layout;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.viewmodel.MovieViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import jg.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e¢\u0006\u0004\b\"\u0010#JC\u0010'\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e2&\u0010&\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010$j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u0001`%¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e¢\u0006\u0004\b)\u0010#J%\u0010*\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b*\u0010+R\"\u00103\u001a\u00020,8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/transsion/home/view/filter/linear/FilterView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "filterType", "", "Lcom/transsion/home/bean/FilterVal;", "filterList", "", "Ltl/a;", "f", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "selectedVal", "Lkotlin/Pair;", "g", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lkotlin/Pair;", "Lcom/tn/lib/view/HorizontalRecyclerview;", "recyclerview", "selectIndex", "size", "", "h", "(Lcom/tn/lib/view/HorizontalRecyclerview;II)V", "Lcom/transsion/home/bean/Item;", "datas", "setDatas", "(Ljava/util/List;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "selectItems", "updateSelectedFilterItems", "(Ljava/util/List;Ljava/util/HashMap;)V", "updateDatas", "createTabs", "(Ljava/util/List;I)V", "", "a", "Z", "getHasInit", "()Z", "setHasInit", "(Z)V", "hasInit", "Lcom/transsion/home/viewmodel/MovieViewModel;", "b", "Lcom/transsion/home/viewmodel/MovieViewModel;", "getMovieModel", "()Lcom/transsion/home/viewmodel/MovieViewModel;", "setMovieModel", "(Lcom/transsion/home/viewmodel/MovieViewModel;)V", "movieModel", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public class FilterView extends LinearLayoutCompat {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private boolean f54839a;

    /* renamed from: b  reason: collision with root package name */
    private MovieViewModel f54840b;

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(tl.a aVar, tl.a aVar2) {
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            return Intrinsics.c(aVar.c(), aVar2.c());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(tl.a aVar, tl.a aVar2) {
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            return Intrinsics.c(aVar.b(), aVar2.b());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FilterView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        setOrientation(1);
    }

    public static /* synthetic */ void createTabs$default(FilterView filterView, List list, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 2) != 0) {
                i11 = 0;
            }
            filterView.createTabs(list, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTabs");
    }

    /* access modifiers changed from: private */
    public static final void e(FilterView filterView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        boolean z10;
        MovieViewModel movieViewModel;
        b0 n11;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        int i12 = 0;
        for (Object next : baseQuickAdapter.getData()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            if (next instanceof tl.a) {
                tl.a aVar = (tl.a) next;
                if (i12 == i11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aVar.e(z10);
                if (!(i12 != i11 || (movieViewModel = filterView.f54840b) == null || (n11 = movieViewModel.n()) == null)) {
                    n11.q(next);
                }
            }
            i12 = i13;
        }
        baseQuickAdapter.notifyDataSetChanged();
    }

    private final List f(String str, List list) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            FilterVal filterVal = (FilterVal) next;
            String id2 = filterVal.getId();
            String name = filterVal.getName();
            if (i11 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            arrayList.add(new tl.a(id2, name, str, z10, (String) null, 16, (DefaultConstructorMarker) null));
            i11 = i12;
        }
        return arrayList;
    }

    private final Pair g(String str, List list, String str2) {
        String str3;
        tl.a aVar;
        String str4 = str2;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        for (Object next : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            FilterVal filterVal = (FilterVal) next;
            String id2 = filterVal.getId();
            Locale locale = Locale.ROOT;
            String lowerCase = id2.toLowerCase(locale);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (str4 != null) {
                str3 = str4.toLowerCase(locale);
                Intrinsics.g(str3, "toLowerCase(...)");
            } else {
                str3 = null;
            }
            if (Intrinsics.c(lowerCase, str3)) {
                aVar = new tl.a(filterVal.getId(), filterVal.getName(), str, true, (String) null, 16, (DefaultConstructorMarker) null);
            } else {
                i12 = i11;
                aVar = new tl.a(filterVal.getId(), filterVal.getName(), str, false, (String) null, 16, (DefaultConstructorMarker) null);
            }
            arrayList.add(aVar);
            i11 = i12;
            i12 = i13;
        }
        return new Pair(Integer.valueOf(i11), arrayList);
    }

    private final void h(HorizontalRecyclerview horizontalRecyclerview, int i11, int i12) {
        if (i11 > 5 || i11 < i12 - 3) {
            horizontalRecyclerview.scrollToPosition(i11 - 3);
        } else {
            horizontalRecyclerview.scrollToPosition(i11);
        }
    }

    public final void createTabs(List<tl.a> list, int i11) {
        Intrinsics.h(list, "datas");
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        HorizontalRecyclerview horizontalRecyclerview = new HorizontalRecyclerview(context);
        horizontalRecyclerview.setLayoutParams(new LinearLayoutCompat.a(-1, -2));
        horizontalRecyclerview.setLayoutManager(new NpaLinearLayoutManager(getContext(), 0, false));
        a aVar = new a(R$layout.adapter_filter_item, list);
        aVar.w1(new b(this));
        aVar.R0(new a());
        horizontalRecyclerview.setAdapter(aVar);
        h(horizontalRecyclerview, i11, list.size());
        addView(horizontalRecyclerview);
    }

    public final boolean getHasInit() {
        return this.f54839a;
    }

    public final MovieViewModel getMovieModel() {
        return this.f54840b;
    }

    public final void setDatas(List<Item> list) {
        Intrinsics.h(list, "datas");
        for (Item item : list) {
            createTabs$default(this, f(item.getFilterType(), item.getFilterValsV2()), 0, 2, (Object) null);
        }
        this.f54839a = true;
    }

    public final void setHasInit(boolean z10) {
        this.f54839a = z10;
    }

    public final void setMovieModel(MovieViewModel movieViewModel) {
        this.f54840b = movieViewModel;
    }

    public final void updateDatas(List<Item> list) {
        Intrinsics.h(list, "datas");
        if (list.size() <= getChildCount()) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                Intrinsics.f(childAt, "null cannot be cast to non-null type com.tn.lib.view.HorizontalRecyclerview");
                HorizontalRecyclerview horizontalRecyclerview = (HorizontalRecyclerview) childAt;
                if (i11 < list.size()) {
                    c.k(horizontalRecyclerview);
                    RecyclerView.Adapter adapter = horizontalRecyclerview.getAdapter();
                    Intrinsics.f(adapter, "null cannot be cast to non-null type com.transsion.home.view.filter.linear.FilterItemAdapter");
                    ((a) adapter).q1(f(list.get(i11).getFilterType(), list.get(i11).getFilterValsV2()));
                    horizontalRecyclerview.scrollToPosition(0);
                } else {
                    c.g(horizontalRecyclerview);
                }
            }
            return;
        }
        int size = list.size();
        for (int childCount2 = getChildCount(); childCount2 < size; childCount2++) {
            createTabs$default(this, f(list.get(childCount2).getFilterType(), list.get(childCount2).getFilterValsV2()), 0, 2, (Object) null);
        }
    }

    public final void updateSelectedFilterItems(List<Item> list, HashMap<String, String> hashMap) {
        String str;
        String str2;
        Intrinsics.h(list, "datas");
        this.f54839a = true;
        if (list.size() <= getChildCount()) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                Intrinsics.f(childAt, "null cannot be cast to non-null type com.tn.lib.view.HorizontalRecyclerview");
                HorizontalRecyclerview horizontalRecyclerview = (HorizontalRecyclerview) childAt;
                if (i11 < list.size()) {
                    c.k(horizontalRecyclerview);
                    String filterType = list.get(i11).getFilterType();
                    List<FilterVal> filterValsV2 = list.get(i11).getFilterValsV2();
                    if (hashMap != null) {
                        str2 = hashMap.get(list.get(i11).getFilterType());
                    } else {
                        str2 = null;
                    }
                    Pair g11 = g(filterType, filterValsV2, str2);
                    RecyclerView.Adapter adapter = horizontalRecyclerview.getAdapter();
                    Intrinsics.f(adapter, "null cannot be cast to non-null type com.transsion.home.view.filter.linear.FilterItemAdapter");
                    ((a) adapter).q1((List) g11.getSecond());
                    h(horizontalRecyclerview, ((Number) g11.getFirst()).intValue(), list.size());
                } else {
                    c.g(horizontalRecyclerview);
                }
            }
            return;
        }
        int size = list.size();
        for (int childCount2 = getChildCount(); childCount2 < size; childCount2++) {
            String filterType2 = list.get(childCount2).getFilterType();
            List<FilterVal> filterValsV22 = list.get(childCount2).getFilterValsV2();
            if (hashMap != null) {
                str = hashMap.get(list.get(childCount2).getFilterType());
            } else {
                str = null;
            }
            Pair g12 = g(filterType2, filterValsV22, str);
            createTabs((List) g12.getSecond(), ((Number) g12.getFirst()).intValue());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        setOrientation(1);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FilterView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        setOrientation(1);
    }
}
