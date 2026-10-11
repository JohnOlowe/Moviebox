package com.transsion.home.view.filter.expand;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.b0;
import com.tn.lib.widget.R$string;
import com.transsion.home.bean.ugc.UGCFilterGrade;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.viewmodel.UGCFilterViewModel;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import sl.f;
import sl.g;
import sl.h;
import sl.i;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 b2\u00020\u0001:\u00014B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010 J\u000f\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010 J\u000f\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010 JM\u0010-\u001a\u00020\u001a2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\b\b\u0002\u0010(\u001a\u00020\f2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010)2\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0011¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\t¢\u0006\u0004\b0\u0010#J\r\u00101\u001a\u00020\u001a¢\u0006\u0004\b1\u0010 J\u0019\u00102\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0)¢\u0006\u0004\b2\u00103R\"\u0010:\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR&\u0010F\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0C8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010K\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010JR\u0018\u0010P\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010JR\u0018\u0010R\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010JR\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010SR\u0001\u0010a\u001af\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(W\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(X\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(Y\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(Z\u0012\u0004\u0012\u00020\u001a\u0018\u00010T8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/transsion/home/view/filter/expand/UGCFilterExpandView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "parentId", "Lcom/transsion/home/bean/ugc/UGCFilterItem;", "q", "(Ljava/lang/String;)Lcom/transsion/home/bean/ugc/UGCFilterItem;", "", "categories", "", "v", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "item", "", "p", "(Lcom/transsion/home/bean/ugc/UGCFilterItem;)Z", "", "j", "(Ljava/util/List;)V", "l", "n", "r", "()V", "parentIndex", "h", "(I)V", "s", "t", "u", "items", "rootParentId", "", "selectedIds", "Lcom/transsion/home/bean/ugc/UGCFilterGrade;", "grades", "updateList", "(Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "target", "expandFilter", "collapseAll", "getSelectedIds", "()Ljava/util/Map;", "a", "Z", "getHasInit", "()Z", "setHasInit", "(Z)V", "hasInit", "Lcom/transsion/home/viewmodel/UGCFilterViewModel;", "b", "Lcom/transsion/home/viewmodel/UGCFilterViewModel;", "getFilterViewModel", "()Lcom/transsion/home/viewmodel/UGCFilterViewModel;", "setFilterViewModel", "(Lcom/transsion/home/viewmodel/UGCFilterViewModel;)V", "filterViewModel", "", "c", "Ljava/util/Map;", "categoryTree", "d", "itemById", "e", "Ljava/lang/String;", "mRootParentId", "f", "selectedLevel2Id", "g", "selectedLevel3Id", "selectedLevel4Id", "i", "selectedGradeId", "Ljava/util/List;", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "level2", "level3", "level4", "grade", "k", "Lkotlin/jvm/functions/Function4;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function4;", "setOnSelectionChanged", "(Lkotlin/jvm/functions/Function4;)V", "onSelectionChanged", "Companion", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCFilterExpandView extends LinearLayoutCompat {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f54821a;

    /* renamed from: b  reason: collision with root package name */
    private UGCFilterViewModel f54822b;

    /* renamed from: c  reason: collision with root package name */
    private final Map f54823c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map f54824d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    private String f54825e = "4";

    /* renamed from: f  reason: collision with root package name */
    private String f54826f;

    /* renamed from: g  reason: collision with root package name */
    private String f54827g;

    /* renamed from: h  reason: collision with root package name */
    private String f54828h;

    /* renamed from: i  reason: collision with root package name */
    private String f54829i;

    /* renamed from: j  reason: collision with root package name */
    private List f54830j = CollectionsKt.l();

    /* renamed from: k  reason: collision with root package name */
    private Function4 f54831k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCFilterExpandView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        setOrientation(1);
    }

    private final void h(int i11) {
        if (this.f54830j.isEmpty()) {
            lg.a.f27369a.x("UGCFilterExpandView", "createGradeTab: grades is empty", false);
            return;
        }
        Iterable<UGCFilterGrade> iterable = this.f54830j;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (UGCFilterGrade uGCFilterGrade : iterable) {
            arrayList.add(new UGCFilterItem(uGCFilterGrade.getGrade(), uGCFilterGrade.getDescName(), (String) null, uGCFilterGrade.getDescName(), Boolean.FALSE));
        }
        List v11 = v(arrayList, "");
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        UGCTabExpandView uGCTabExpandView = new UGCTabExpandView(context);
        uGCTabExpandView.updateData(CollectionsKt.U0(v11), this.f54829i);
        uGCTabExpandView.collapse();
        uGCTabExpandView.setInParentIndex(i11);
        uGCTabExpandView.setTag("grade_tab");
        uGCTabExpandView.setOnItemClickListener(new h(this));
        addView(uGCTabExpandView, getChildCount());
    }

    /* access modifiers changed from: private */
    public static final Unit i(UGCFilterExpandView uGCFilterExpandView, UGCFilterItem uGCFilterItem) {
        b0 l11;
        b0 l12;
        Intrinsics.h(uGCFilterItem, WebConstants.FIELD_ITEM);
        a.C0299a aVar = lg.a.f27369a;
        String categoryId = uGCFilterItem.getCategoryId();
        String name = uGCFilterItem.getName();
        aVar.c("UGCFilterExpandView", "grade selected: id=" + categoryId + ", name=" + name, false);
        if (uGCFilterExpandView.p(uGCFilterItem)) {
            uGCFilterExpandView.f54829i = null;
            uGCFilterExpandView.collapseAll();
            Function4 function4 = uGCFilterExpandView.f54831k;
            if (function4 != null) {
                function4.invoke(uGCFilterExpandView.f54826f, uGCFilterExpandView.f54827g, uGCFilterExpandView.f54828h, uGCFilterExpandView.f54829i);
            }
            UGCFilterViewModel uGCFilterViewModel = uGCFilterExpandView.f54822b;
            if (!(uGCFilterViewModel == null || (l12 = uGCFilterViewModel.l()) == null)) {
                l12.q(uGCFilterItem);
            }
            return Unit.f74408a;
        }
        uGCFilterExpandView.f54829i = uGCFilterItem.getCategoryId();
        uGCFilterExpandView.collapseAll();
        Function4 function42 = uGCFilterExpandView.f54831k;
        if (function42 != null) {
            function42.invoke(uGCFilterExpandView.f54826f, uGCFilterExpandView.f54827g, uGCFilterExpandView.f54828h, uGCFilterExpandView.f54829i);
        }
        UGCFilterViewModel uGCFilterViewModel2 = uGCFilterExpandView.f54822b;
        if (!(uGCFilterViewModel2 == null || (l11 = uGCFilterViewModel2.l()) == null)) {
            l11.q(uGCFilterItem);
        }
        return Unit.f74408a;
    }

    private final void j(List list) {
        if (!list.isEmpty()) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            UGCTabExpandView uGCTabExpandView = new UGCTabExpandView(context);
            uGCTabExpandView.updateData(CollectionsKt.U0(list), this.f54826f);
            uGCTabExpandView.collapse();
            uGCTabExpandView.setInParentIndex(0);
            uGCTabExpandView.setOnItemClickListener(new g(this));
            addView(uGCTabExpandView, 0);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit k(UGCFilterExpandView uGCFilterExpandView, UGCFilterItem uGCFilterItem) {
        b0 l11;
        b0 l12;
        Intrinsics.h(uGCFilterItem, WebConstants.FIELD_ITEM);
        a.C0299a aVar = lg.a.f27369a;
        String categoryId = uGCFilterItem.getCategoryId();
        String name = uGCFilterItem.getName();
        aVar.c("UGCFilterExpandView", "level2 selected: id=" + categoryId + ", name=" + name, false);
        if (uGCFilterExpandView.p(uGCFilterItem)) {
            uGCFilterExpandView.f54826f = null;
            uGCFilterExpandView.f54827g = null;
            uGCFilterExpandView.f54828h = null;
            uGCFilterExpandView.f54829i = null;
            uGCFilterExpandView.t();
            Function4 function4 = uGCFilterExpandView.f54831k;
            if (function4 != null) {
                function4.invoke(uGCFilterExpandView.f54826f, uGCFilterExpandView.f54827g, uGCFilterExpandView.f54828h, uGCFilterExpandView.f54829i);
            }
            UGCFilterViewModel uGCFilterViewModel = uGCFilterExpandView.f54822b;
            if (!(uGCFilterViewModel == null || (l12 = uGCFilterViewModel.l()) == null)) {
                l12.q(uGCFilterItem);
            }
            uGCFilterExpandView.expandFilter(0);
            return Unit.f74408a;
        }
        uGCFilterExpandView.f54826f = uGCFilterItem.getCategoryId();
        uGCFilterExpandView.f54827g = null;
        uGCFilterExpandView.f54828h = null;
        uGCFilterExpandView.f54829i = null;
        uGCFilterExpandView.t();
        List list = (List) uGCFilterExpandView.f54823c.get(uGCFilterItem.getCategoryId());
        if (list == null) {
            list = CollectionsKt.l();
        }
        if (!list.isEmpty()) {
            String categoryId2 = uGCFilterItem.getCategoryId();
            if (categoryId2 == null) {
                categoryId2 = uGCFilterExpandView.f54825e;
            }
            uGCFilterExpandView.l(uGCFilterExpandView.v(list, categoryId2));
            uGCFilterExpandView.expandFilter(1);
        }
        uGCFilterExpandView.r();
        Function4 function42 = uGCFilterExpandView.f54831k;
        if (function42 != null) {
            function42.invoke(uGCFilterExpandView.f54826f, uGCFilterExpandView.f54827g, uGCFilterExpandView.f54828h, uGCFilterExpandView.f54829i);
        }
        UGCFilterViewModel uGCFilterViewModel2 = uGCFilterExpandView.f54822b;
        if (!(uGCFilterViewModel2 == null || (l11 = uGCFilterViewModel2.l()) == null)) {
            l11.q(uGCFilterItem);
        }
        return Unit.f74408a;
    }

    private final void l(List list) {
        if (!list.isEmpty()) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            UGCTabExpandView uGCTabExpandView = new UGCTabExpandView(context);
            uGCTabExpandView.updateData(CollectionsKt.U0(list), this.f54827g);
            uGCTabExpandView.collapse();
            uGCTabExpandView.setInParentIndex(1);
            uGCTabExpandView.setOnItemClickListener(new f(this, uGCTabExpandView));
            addView(uGCTabExpandView, 1);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.transsion.home.bean.ugc.UGCFilterItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v27, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: com.transsion.home.bean.ugc.UGCFilterItem} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit m(com.transsion.home.view.filter.expand.UGCFilterExpandView r8, com.transsion.home.view.filter.expand.UGCTabExpandView r9, com.transsion.home.bean.ugc.UGCFilterItem r10) {
        /*
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r10.getCategoryId()
            java.lang.String r2 = r10.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "level3 selected: id="
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = ", name="
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            java.lang.String r2 = "UGCFilterExpandView"
            r3 = 0
            r0.c(r2, r1, r3)
            boolean r0 = r8.p(r10)
            r1 = 2
            java.lang.String r2 = ""
            r4 = 0
            if (r0 == 0) goto L_0x012d
            r8.f54827g = r4
            r8.f54828h = r4
            r8.f54829i = r4
            r8.s()
            r8.u()
            java.util.Map r0 = r8.f54823c
            java.lang.String r5 = r8.f54826f
            java.lang.Object r0 = r0.get(r5)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x0054
            java.util.List r0 = kotlin.collections.CollectionsKt.l()
        L_0x0054:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x005f:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0086
            java.lang.Object r6 = r0.next()
            com.transsion.home.bean.ugc.UGCFilterItem r6 = (com.transsion.home.bean.ugc.UGCFilterItem) r6
            java.util.Map r7 = r8.f54823c
            java.lang.String r6 = r6.getCategoryId()
            if (r6 != 0) goto L_0x0074
            r6 = r2
        L_0x0074:
            java.lang.Object r6 = r7.get(r6)
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L_0x0080
            java.util.List r6 = kotlin.collections.CollectionsKt.l()
        L_0x0080:
            java.util.Collection r6 = (java.util.Collection) r6
            r5.addAll(r6)
            goto L_0x005f
        L_0x0086:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0094:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00af
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.transsion.home.bean.ugc.UGCFilterItem r7 = (com.transsion.home.bean.ugc.UGCFilterItem) r7
            java.lang.String r7 = r7.getCategoryId()
            boolean r7 = r0.add(r7)
            if (r7 == 0) goto L_0x0094
            r2.add(r6)
            goto L_0x0094
        L_0x00af:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L_0x00e8
            java.lang.String r0 = r8.f54826f
            if (r0 != 0) goto L_0x00bb
            java.lang.String r0 = r8.f54825e
        L_0x00bb:
            java.util.List r0 = r8.v(r2, r0)
            r8.n(r0)
            r8.expandFilter(r1)
            java.lang.String r0 = r8.f54826f
            if (r0 == 0) goto L_0x00d2
            java.util.Map r1 = r8.f54824d
            java.lang.Object r0 = r1.get(r0)
            r4 = r0
            com.transsion.home.bean.ugc.UGCFilterItem r4 = (com.transsion.home.bean.ugc.UGCFilterItem) r4
        L_0x00d2:
            if (r4 == 0) goto L_0x00de
            java.lang.Boolean r0 = r4.getWithGrade()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
        L_0x00de:
            if (r3 == 0) goto L_0x010e
            int r9 = r9.getChildCount()
            r8.h(r9)
            goto L_0x010e
        L_0x00e8:
            r0 = 1
            r8.expandFilter(r0)
            java.lang.String r0 = r8.f54826f
            if (r0 == 0) goto L_0x00f9
            java.util.Map r1 = r8.f54824d
            java.lang.Object r0 = r1.get(r0)
            r4 = r0
            com.transsion.home.bean.ugc.UGCFilterItem r4 = (com.transsion.home.bean.ugc.UGCFilterItem) r4
        L_0x00f9:
            if (r4 == 0) goto L_0x0105
            java.lang.Boolean r0 = r4.getWithGrade()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
        L_0x0105:
            if (r3 == 0) goto L_0x010e
            int r9 = r9.getChildCount()
            r8.h(r9)
        L_0x010e:
            kotlin.jvm.functions.Function4 r9 = r8.f54831k
            if (r9 == 0) goto L_0x011d
            java.lang.String r0 = r8.f54826f
            java.lang.String r1 = r8.f54827g
            java.lang.String r2 = r8.f54828h
            java.lang.String r3 = r8.f54829i
            r9.invoke(r0, r1, r2, r3)
        L_0x011d:
            com.transsion.home.viewmodel.UGCFilterViewModel r8 = r8.f54822b
            if (r8 == 0) goto L_0x012a
            androidx.lifecycle.b0 r8 = r8.l()
            if (r8 == 0) goto L_0x012a
            r8.q(r10)
        L_0x012a:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x012d:
            java.lang.String r9 = r10.getCategoryId()
            r8.f54827g = r9
            r8.f54828h = r4
            r8.f54829i = r4
            r8.u()
            java.util.Map r9 = r8.f54823c
            java.lang.String r0 = r10.getCategoryId()
            java.lang.Object r9 = r9.get(r0)
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L_0x014c
            java.util.List r9 = kotlin.collections.CollectionsKt.l()
        L_0x014c:
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0167
            java.lang.String r0 = r10.getCategoryId()
            if (r0 != 0) goto L_0x015c
            goto L_0x015d
        L_0x015c:
            r2 = r0
        L_0x015d:
            java.util.List r9 = r8.v(r9, r2)
            r8.n(r9)
            r8.expandFilter(r1)
        L_0x0167:
            r8.r()
            kotlin.jvm.functions.Function4 r9 = r8.f54831k
            if (r9 == 0) goto L_0x0179
            java.lang.String r0 = r8.f54826f
            java.lang.String r1 = r8.f54827g
            java.lang.String r2 = r8.f54828h
            java.lang.String r3 = r8.f54829i
            r9.invoke(r0, r1, r2, r3)
        L_0x0179:
            com.transsion.home.viewmodel.UGCFilterViewModel r8 = r8.f54822b
            if (r8 == 0) goto L_0x0186
            androidx.lifecycle.b0 r8 = r8.l()
            if (r8 == 0) goto L_0x0186
            r8.q(r10)
        L_0x0186:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.expand.UGCFilterExpandView.m(com.transsion.home.view.filter.expand.UGCFilterExpandView, com.transsion.home.view.filter.expand.UGCTabExpandView, com.transsion.home.bean.ugc.UGCFilterItem):kotlin.Unit");
    }

    private final void n(List list) {
        if (!list.isEmpty()) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            UGCTabExpandView uGCTabExpandView = new UGCTabExpandView(context);
            uGCTabExpandView.updateData(CollectionsKt.U0(list), this.f54828h);
            uGCTabExpandView.collapse();
            uGCTabExpandView.setInParentIndex(2);
            uGCTabExpandView.setOnItemClickListener(new i(this));
            addView(uGCTabExpandView, 2);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit o(UGCFilterExpandView uGCFilterExpandView, UGCFilterItem uGCFilterItem) {
        b0 l11;
        b0 l12;
        Intrinsics.h(uGCFilterItem, WebConstants.FIELD_ITEM);
        a.C0299a aVar = lg.a.f27369a;
        String categoryId = uGCFilterItem.getCategoryId();
        String name = uGCFilterItem.getName();
        aVar.c("UGCFilterExpandView", "level4 selected: id=" + categoryId + ", name=" + name, false);
        if (uGCFilterExpandView.p(uGCFilterItem)) {
            uGCFilterExpandView.f54828h = null;
            uGCFilterExpandView.f54829i = null;
            uGCFilterExpandView.collapseAll();
            uGCFilterExpandView.r();
            Function4 function4 = uGCFilterExpandView.f54831k;
            if (function4 != null) {
                function4.invoke(uGCFilterExpandView.f54826f, uGCFilterExpandView.f54827g, uGCFilterExpandView.f54828h, uGCFilterExpandView.f54829i);
            }
            UGCFilterViewModel uGCFilterViewModel = uGCFilterExpandView.f54822b;
            if (!(uGCFilterViewModel == null || (l12 = uGCFilterViewModel.l()) == null)) {
                l12.q(uGCFilterItem);
            }
            return Unit.f74408a;
        }
        uGCFilterExpandView.f54828h = uGCFilterItem.getCategoryId();
        uGCFilterExpandView.collapseAll();
        uGCFilterExpandView.r();
        Function4 function42 = uGCFilterExpandView.f54831k;
        if (function42 != null) {
            function42.invoke(uGCFilterExpandView.f54826f, uGCFilterExpandView.f54827g, uGCFilterExpandView.f54828h, uGCFilterExpandView.f54829i);
        }
        UGCFilterViewModel uGCFilterViewModel2 = uGCFilterExpandView.f54822b;
        if (!(uGCFilterViewModel2 == null || (l11 = uGCFilterViewModel2.l()) == null)) {
            l11.q(uGCFilterItem);
        }
        return Unit.f74408a;
    }

    private final boolean p(UGCFilterItem uGCFilterItem) {
        return Intrinsics.c(uGCFilterItem.getName(), getContext().getString(R$string.all));
    }

    private final UGCFilterItem q(String str) {
        return new UGCFilterItem(str + "_all", getContext().getString(R$string.all), str, getContext().getString(R$string.all), (Boolean) null, 16, (DefaultConstructorMarker) null);
    }

    private final void r() {
        boolean z10;
        boolean z11;
        Boolean bool;
        Boolean bool2;
        s();
        String str = this.f54826f;
        if (str != null || this.f54827g != null || this.f54828h != null) {
            boolean z12 = false;
            Boolean bool3 = null;
            if (str != null) {
                UGCFilterItem uGCFilterItem = (UGCFilterItem) this.f54824d.get(str);
                if (uGCFilterItem != null) {
                    bool2 = uGCFilterItem.getWithGrade();
                } else {
                    bool2 = null;
                }
                z10 = Intrinsics.c(bool2, Boolean.TRUE);
            } else {
                z10 = false;
            }
            String str2 = this.f54827g;
            if (str2 != null) {
                UGCFilterItem uGCFilterItem2 = (UGCFilterItem) this.f54824d.get(str2);
                if (uGCFilterItem2 != null) {
                    bool = uGCFilterItem2.getWithGrade();
                } else {
                    bool = null;
                }
                z11 = Intrinsics.c(bool, Boolean.TRUE);
            } else {
                z11 = false;
            }
            String str3 = this.f54828h;
            if (str3 != null) {
                UGCFilterItem uGCFilterItem3 = (UGCFilterItem) this.f54824d.get(str3);
                if (uGCFilterItem3 != null) {
                    bool3 = uGCFilterItem3.getWithGrade();
                }
                z12 = Intrinsics.c(bool3, Boolean.TRUE);
            }
            if (z10 || z11 || z12) {
                h(getChildCount());
            }
        }
    }

    private final void s() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            }
            if (Intrinsics.c(getChildAt(childCount).getTag(), "grade_tab")) {
                removeViewAt(childCount);
                return;
            }
        }
    }

    private final void t() {
        while (getChildCount() > 1) {
            removeViewAt(1);
        }
    }

    private final void u() {
        while (getChildCount() > 2) {
            removeViewAt(2);
        }
    }

    public static /* synthetic */ void updateList$default(UGCFilterExpandView uGCFilterExpandView, List list, String str, Map map, List list2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "4";
        }
        if ((i11 & 4) != 0) {
            map = null;
        }
        if ((i11 & 8) != 0) {
            list2 = CollectionsKt.l();
        }
        uGCFilterExpandView.updateList(list, str, map, list2);
    }

    private final List v(List list, String str) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        List q11 = CollectionsKt.q(q(str));
        q11.addAll(list);
        return q11;
    }

    public final void collapseAll() {
        UGCTabExpandView uGCTabExpandView;
        for (View view : ViewGroupKt.getChildren(this)) {
            if (view instanceof UGCTabExpandView) {
                uGCTabExpandView = (UGCTabExpandView) view;
            } else {
                uGCTabExpandView = null;
            }
            if (uGCTabExpandView != null) {
                uGCTabExpandView.collapse();
            }
        }
    }

    public final void expandFilter(int i11) {
        int i12 = 0;
        for (Object next : ViewGroupKt.getChildren(this)) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            View view = (View) next;
            UGCTabExpandView uGCTabExpandView = null;
            if (i12 != i11) {
                if (view instanceof UGCTabExpandView) {
                    uGCTabExpandView = (UGCTabExpandView) view;
                }
                if (uGCTabExpandView != null) {
                    uGCTabExpandView.collapse();
                }
            } else {
                if (view instanceof UGCTabExpandView) {
                    uGCTabExpandView = (UGCTabExpandView) view;
                }
                if (uGCTabExpandView != null) {
                    uGCTabExpandView.expand();
                }
            }
            i12 = i13;
        }
    }

    public final UGCFilterViewModel getFilterViewModel() {
        return this.f54822b;
    }

    public final boolean getHasInit() {
        return this.f54821a;
    }

    public final Function4<String, String, String, String, Unit> getOnSelectionChanged() {
        return this.f54831k;
    }

    public final Map<String, String> getSelectedIds() {
        Map c11 = MapsKt.c();
        String str = this.f54826f;
        if (str != null) {
            String str2 = (String) c11.put("level2", str);
        }
        String str3 = this.f54827g;
        if (str3 != null) {
            String str4 = (String) c11.put("level3", str3);
        }
        String str5 = this.f54828h;
        if (str5 != null) {
            String str6 = (String) c11.put("level4", str5);
        }
        String str7 = this.f54829i;
        if (str7 != null) {
            c11.put("grade", str7);
        }
        return MapsKt.b(c11);
    }

    public final void setFilterViewModel(UGCFilterViewModel uGCFilterViewModel) {
        this.f54822b = uGCFilterViewModel;
    }

    public final void setHasInit(boolean z10) {
        this.f54821a = z10;
    }

    public final void setOnSelectionChanged(Function4<? super String, ? super String, ? super String, ? super String, Unit> function4) {
        this.f54831k = function4;
    }

    public final void updateList(List<UGCFilterItem> list, String str, Map<String, String> map, List<UGCFilterGrade> list2) {
        Intrinsics.h(list, "items");
        Intrinsics.h(str, "rootParentId");
        Intrinsics.h(list2, "grades");
        this.f54821a = true;
        this.f54825e = str;
        this.f54830j = list2;
        this.f54823c.clear();
        Map map2 = this.f54823c;
        Iterable<UGCFilterItem> iterable = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next : iterable) {
            String parentId = ((UGCFilterItem) next).getParentId();
            if (parentId == null) {
                parentId = str;
            }
            Object obj = linkedHashMap.get(parentId);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(parentId, obj);
            }
            ((List) obj).add(next);
        }
        map2.putAll(linkedHashMap);
        this.f54824d.clear();
        for (UGCFilterItem uGCFilterItem : iterable) {
            String categoryId = uGCFilterItem.getCategoryId();
            if (categoryId != null) {
                this.f54824d.put(categoryId, uGCFilterItem);
            }
        }
        if (map != null) {
            this.f54826f = map.get("level2");
            this.f54827g = map.get("level3");
            this.f54828h = map.get("level4");
            this.f54829i = map.get("grade");
        }
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        int size2 = this.f54823c.size();
        String str2 = this.f54826f;
        String str3 = this.f54827g;
        String str4 = this.f54828h;
        aVar.c("UGCFilterExpandView", "updateList: items size=" + size + ", tree size=" + size2 + ", selected: lv2=" + str2 + ", lv3=" + str3 + ", lv4=" + str4, false);
        removeAllViews();
        List list3 = (List) this.f54823c.get(str);
        if (list3 == null) {
            list3 = CollectionsKt.l();
        }
        if (list3.isEmpty()) {
            aVar.x("UGCFilterExpandView", "updateList: no root categories found", false);
            return;
        }
        j(v(list3, str));
        String str5 = this.f54826f;
        if (str5 != null) {
            UGCFilterItem uGCFilterItem2 = (UGCFilterItem) this.f54824d.get(str5);
            List list4 = (List) this.f54823c.get(str5);
            if (list4 == null) {
                list4 = CollectionsKt.l();
            }
            if (!list4.isEmpty()) {
                l(v(list4, str5));
                String str6 = this.f54827g;
                if (str6 != null) {
                    UGCFilterItem uGCFilterItem3 = (UGCFilterItem) this.f54824d.get(str6);
                    List list5 = (List) this.f54823c.get(str6);
                    if (list5 == null) {
                        list5 = CollectionsKt.l();
                    }
                    if (!list5.isEmpty()) {
                        n(v(list5, str6));
                    }
                }
            }
        }
        r();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCFilterExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        setOrientation(1);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCFilterExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        setOrientation(1);
    }
}
