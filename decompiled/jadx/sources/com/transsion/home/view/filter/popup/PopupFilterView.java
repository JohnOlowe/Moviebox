package com.transsion.home.view.filter.popup;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.runtime.i;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.snapshots.t;
import androidx.compose.runtime.v1;
import com.transsion.home.bean.Item;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2(\b\u0002\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u00172\u001e\u0010\u001c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001b\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00172\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001f\u0010 R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R0\u0010'\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001b\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*²\u0006\u000e\u0010)\u001a\u00020\u00148\n@\nX\u0002"}, d2 = {"Lcom/transsion/home/view/filter/popup/PopupFilterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/transsion/home/bean/Item;", "filterItem", "", "m", "(Ljava/util/List;)Z", "data", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "selectItems", "", "initSelectData", "(Ljava/util/List;Ljava/util/HashMap;)V", "Lkotlin/Function1;", "", "callback", "setOnFilterListener", "(Lkotlin/jvm/functions/Function1;)V", "FilterLinear", "(Ljava/util/List;Landroidx/compose/runtime/i;I)V", "Landroidx/compose/runtime/snapshots/t;", "a", "Landroidx/compose/runtime/snapshots/t;", "selectItemsMap", "b", "Lkotlin/jvm/functions/Function1;", "onFilterChangedListener", "Companion", "currentPopup", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PopupFilterView extends FrameLayout {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final t f54842a = new t();

    /* renamed from: b  reason: collision with root package name */
    private Function1 f54843b;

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

    /* compiled from: source */
    static final class b implements Function2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PopupFilterView f54844a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f54845b;

        b(PopupFilterView popupFilterView, List list) {
            this.f54844a = popupFilterView;
            this.f54845b = list;
        }

        public final void a(i iVar, int i11) {
            if ((i11 & 3) != 2 || !iVar.h()) {
                if (k.H()) {
                    k.Q(486758898, i11, -1, "com.transsion.home.view.filter.popup.PopupFilterView.initSelectData.<anonymous>.<anonymous> (PopupFilterView.kt:93)");
                }
                this.f54844a.FilterLinear(this.f54845b, iVar, 0);
                if (k.H()) {
                    k.P();
                    return;
                }
                return;
            }
            iVar.G();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((i) obj, ((Number) obj2).intValue());
            return Unit.f74408a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopupFilterView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit f(PopupFilterView popupFilterView, Item item, i1 i1Var, String str) {
        if (str != null) {
            popupFilterView.f54842a.put(item.getFilterType(), str);
            Function1 function1 = popupFilterView.f54843b;
            if (function1 != null) {
                function1.invoke(popupFilterView.f54842a.l());
            }
        }
        l(i1Var, "");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g(Item item, i1 i1Var) {
        l(i1Var, item.getFilterType());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(i1 i1Var) {
        l(i1Var, "multi");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit i(PopupFilterView popupFilterView, i1 i1Var, boolean z10) {
        Function1 function1;
        l(i1Var, "");
        if (z10 && (function1 = popupFilterView.f54843b) != null) {
            function1.invoke(popupFilterView.f54842a.l());
        }
        return Unit.f74408a;
    }

    public static /* synthetic */ void initSelectData$default(PopupFilterView popupFilterView, List list, HashMap hashMap, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hashMap = null;
        }
        popupFilterView.initSelectData(list, hashMap);
    }

    /* access modifiers changed from: private */
    public static final Unit j(PopupFilterView popupFilterView, List list, int i11, i iVar, int i12) {
        popupFilterView.FilterLinear(list, iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }

    private static final String k(i1 i1Var) {
        return (String) i1Var.getValue();
    }

    private static final void l(i1 i1Var, String str) {
        i1Var.setValue(str);
    }

    private final boolean m(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Item item = (Item) it.next();
                String str = (String) this.f54842a.get(item.getFilterType());
                if (item.getRangeVals() != null || !Intrinsics.c(item.getShowOut(), "false")) {
                    if (item.getRangeVals() != null) {
                        String a11 = Companion.a(item.getRangeVals().getMinVal(), item.getRangeVals().getMaxVal());
                        if (str != null && !Intrinsics.c(str, a11)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                } else if (str != null && !Intrinsics.c(str, item.getFilterValsV2().get(0).getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v0, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void FilterLinear(java.util.List<com.transsion.home.bean.Item> r41, androidx.compose.runtime.i r42, int r43) {
        /*
            r40 = this;
            r0 = r40
            r1 = r41
            r2 = r43
            r3 = 1
            r4 = 48
            r5 = 541655127(0x20490057, float:1.7025475E-19)
            r6 = r42
            androidx.compose.runtime.i r6 = r6.g(r5)
            r15 = 6
            r7 = r2 & 6
            r8 = 2
            if (r7 != 0) goto L_0x0023
            boolean r7 = r6.A(r1)
            if (r7 == 0) goto L_0x0020
            r7 = 4
            goto L_0x0021
        L_0x0020:
            r7 = r8
        L_0x0021:
            r7 = r7 | r2
            goto L_0x0024
        L_0x0023:
            r7 = r2
        L_0x0024:
            r9 = r2 & 48
            if (r9 != 0) goto L_0x0034
            boolean r9 = r6.A(r0)
            if (r9 == 0) goto L_0x0031
            r9 = 32
            goto L_0x0033
        L_0x0031:
            r9 = 16
        L_0x0033:
            r7 = r7 | r9
        L_0x0034:
            r9 = r7 & 19
            r10 = 18
            if (r9 != r10) goto L_0x0047
            boolean r9 = r6.h()
            if (r9 != 0) goto L_0x0041
            goto L_0x0047
        L_0x0041:
            r6.G()
            r14 = r6
            goto L_0x0596
        L_0x0047:
            boolean r9 = androidx.compose.runtime.k.H()
            if (r9 == 0) goto L_0x0053
            r9 = -1
            java.lang.String r10 = "com.transsion.home.view.filter.popup.PopupFilterView.FilterLinear (PopupFilterView.kt:127)"
            androidx.compose.runtime.k.Q(r5, r7, r9, r10)
        L_0x0053:
            r5 = 0
            if (r1 == 0) goto L_0x0085
            r7 = r1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x0062:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x0086
            java.lang.Object r10 = r7.next()
            r11 = r10
            com.transsion.home.bean.Item r11 = (com.transsion.home.bean.Item) r11
            java.lang.String r13 = r11.getShowOut()
            java.lang.String r14 = "true"
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r13, r14)
            if (r13 == 0) goto L_0x0062
            com.transsion.home.bean.RangeValue r11 = r11.getRangeVals()
            if (r11 != 0) goto L_0x0062
            r9.add(r10)
            goto L_0x0062
        L_0x0085:
            r9 = r5
        L_0x0086:
            if (r1 == 0) goto L_0x00b3
            r7 = r1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x0094:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x00b1
            java.lang.Object r11 = r7.next()
            r13 = r11
            com.transsion.home.bean.Item r13 = (com.transsion.home.bean.Item) r13
            java.lang.String r13 = r13.getShowOut()
            java.lang.String r14 = "false"
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r13, r14)
            if (r13 == 0) goto L_0x0094
            r10.add(r11)
            goto L_0x0094
        L_0x00b1:
            r7 = r10
            goto L_0x00b9
        L_0x00b3:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            goto L_0x00b1
        L_0x00b9:
            java.util.Iterator r10 = r7.iterator()
        L_0x00bd:
            boolean r11 = r10.hasNext()
            r13 = 0
            if (r11 == 0) goto L_0x00fa
            java.lang.Object r11 = r10.next()
            com.transsion.home.bean.Item r11 = (com.transsion.home.bean.Item) r11
            java.util.List r14 = r11.getFilterValsV2()
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            if (r14 != 0) goto L_0x00bd
            androidx.compose.runtime.snapshots.t r14 = r0.f54842a
            java.lang.String r12 = r11.getFilterType()
            java.lang.Object r12 = r14.get(r12)
            if (r12 != 0) goto L_0x00bd
            androidx.compose.runtime.snapshots.t r12 = r0.f54842a
            java.lang.String r14 = r11.getFilterType()
            java.util.List r11 = r11.getFilterValsV2()
            java.lang.Object r11 = r11.get(r13)
            com.transsion.home.bean.FilterVal r11 = (com.transsion.home.bean.FilterVal) r11
            java.lang.String r11 = r11.getId()
            r12.put(r14, r11)
            goto L_0x00bd
        L_0x00fa:
            r10 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r6.P(r10)
            java.lang.Object r10 = r6.y()
            androidx.compose.runtime.i$a r11 = androidx.compose.runtime.i.f5385a
            java.lang.Object r11 = r11.a()
            if (r10 != r11) goto L_0x0115
            java.lang.String r10 = ""
            androidx.compose.runtime.i1 r10 = androidx.compose.runtime.u2.c(r10, r5, r8, r5)
            r6.p(r10)
        L_0x0115:
            r12 = r10
            androidx.compose.runtime.i1 r12 = (androidx.compose.runtime.i1) r12
            r6.K()
            androidx.compose.ui.f$a r10 = androidx.compose.ui.f.f5827a
            r14 = 0
            androidx.compose.ui.f r10 = androidx.compose.foundation.layout.SizeKt.d(r10, r14, r3, r5)
            r11 = 3
            androidx.compose.ui.f r10 = androidx.compose.foundation.layout.SizeKt.p(r10, r5, r13, r11, r5)
            androidx.compose.ui.b$a r11 = androidx.compose.ui.b.f5736a
            androidx.compose.ui.b$c r11 = r11.h()
            androidx.compose.foundation.layout.b r16 = androidx.compose.foundation.layout.b.f4485a
            androidx.compose.foundation.layout.b$d r14 = r16.c()
            androidx.compose.ui.layout.t r11 = androidx.compose.foundation.layout.a0.b(r14, r11, r6, r4)
            int r14 = androidx.compose.runtime.g.a(r6, r13)
            androidx.compose.runtime.s r5 = r6.n()
            androidx.compose.ui.f r10 = androidx.compose.ui.ComposedModifierKt.e(r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.f6873c1
            kotlin.jvm.functions.Function0 r15 = r16.a()
            androidx.compose.runtime.f r4 = r6.i()
            boolean r4 = r4 instanceof androidx.compose.runtime.f
            if (r4 != 0) goto L_0x0154
            androidx.compose.runtime.g.b()
        L_0x0154:
            r6.C()
            boolean r4 = r6.e()
            if (r4 == 0) goto L_0x0161
            r6.F(r15)
            goto L_0x0164
        L_0x0161:
            r6.o()
        L_0x0164:
            androidx.compose.runtime.i r4 = androidx.compose.runtime.f3.a(r6)
            kotlin.jvm.functions.Function2 r15 = r16.c()
            androidx.compose.runtime.f3.b(r4, r11, r15)
            kotlin.jvm.functions.Function2 r11 = r16.e()
            androidx.compose.runtime.f3.b(r4, r5, r11)
            kotlin.jvm.functions.Function2 r5 = r16.b()
            boolean r11 = r4.e()
            if (r11 != 0) goto L_0x018e
            java.lang.Object r11 = r4.y()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r15)
            if (r11 != 0) goto L_0x019c
        L_0x018e:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r14)
            r4.p(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r14)
            r4.k(r11, r5)
        L_0x019c:
            kotlin.jvm.functions.Function2 r5 = r16.d()
            androidx.compose.runtime.f3.b(r4, r10, r5)
            androidx.compose.foundation.layout.d0 r4 = androidx.compose.foundation.layout.d0.f4498a
            if (r9 == 0) goto L_0x01ac
            int r5 = r9.size()
            goto L_0x01ad
        L_0x01ac:
            r5 = r3
        L_0x01ad:
            androidx.compose.runtime.s1 r10 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f()
            java.lang.Object r10 = r6.l(r10)
            android.content.res.Configuration r10 = (android.content.res.Configuration) r10
            int r10 = r10.screenWidthDp
            float r10 = (float) r10
            int r11 = r5 * 46
            float r11 = (float) r11
            r14 = 1112539136(0x42500000, float:52.0)
            float r11 = r11 + r14
            float r10 = r10 - r11
            float r5 = (float) r5
            float r10 = r10 / r5
            float r5 = (float) r8
            float r5 = r5 + r10
            r8 = -1055580859(0xffffffffc1151d45, float:-9.319646)
            r6.P(r8)
            if (r9 != 0) goto L_0x01d4
            r14 = r6
            r31 = r7
            r5 = r12
            r15 = r13
            goto L_0x04a3
        L_0x01d4:
            java.util.Iterator r33 = r9.iterator()
            r8 = r13
        L_0x01d9:
            boolean r9 = r33.hasNext()
            if (r9 == 0) goto L_0x049c
            java.lang.Object r9 = r33.next()
            int r34 = r8 + 1
            if (r8 >= 0) goto L_0x01ea
            kotlin.collections.CollectionsKt.u()
        L_0x01ea:
            com.transsion.home.bean.Item r9 = (com.transsion.home.bean.Item) r9
            androidx.compose.runtime.snapshots.t r8 = r0.f54842a
            java.lang.String r10 = r9.getFilterType()
            java.lang.Object r8 = r8.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L_0x0208
            java.util.List r8 = r9.getFilterValsV2()
            java.lang.Object r8 = r8.get(r13)
            com.transsion.home.bean.FilterVal r8 = (com.transsion.home.bean.FilterVal) r8
            java.lang.String r8 = r8.getId()
        L_0x0208:
            java.util.List r10 = r9.getFilterValsV2()
            java.lang.Object r10 = r10.get(r13)
            com.transsion.home.bean.FilterVal r10 = (com.transsion.home.bean.FilterVal) r10
            java.lang.String r10 = r10.getId()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r8, r10)
            if (r10 != 0) goto L_0x0266
            r10 = -1988249107(0xffffffff897db9ed, float:-3.054119E-33)
            r6.P(r10)
            int r10 = com.tn.lib.widget.R$color.white
            long r10 = i0.b.a(r10, r6, r13)
            int r14 = com.transsion.wrapperad.R$color.white_40
            long r19 = i0.b.a(r14, r6, r13)
            java.util.List r14 = r9.getFilterValsV2()
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L_0x0238:
            boolean r16 = r14.hasNext()
            if (r16 == 0) goto L_0x0251
            java.lang.Object r16 = r14.next()
            r21 = r16
            com.transsion.home.bean.FilterVal r21 = (com.transsion.home.bean.FilterVal) r21
            java.lang.String r15 = r21.getId()
            boolean r15 = kotlin.jvm.internal.Intrinsics.c(r15, r8)
            if (r15 == 0) goto L_0x0238
            goto L_0x0253
        L_0x0251:
            r16 = 0
        L_0x0253:
            com.transsion.home.bean.FilterVal r16 = (com.transsion.home.bean.FilterVal) r16
            if (r16 == 0) goto L_0x025f
            java.lang.String r14 = r16.getName()
            if (r14 != 0) goto L_0x025e
            goto L_0x025f
        L_0x025e:
            r8 = r14
        L_0x025f:
            r6.K()
        L_0x0262:
            r15 = r8
            r35 = r19
            goto L_0x0280
        L_0x0266:
            r8 = -1987907022(0xffffffff8982f232, float:-3.152412E-33)
            r6.P(r8)
            int r8 = com.tn.lib.widget.R$color.text_03
            long r10 = i0.b.a(r8, r6, r13)
            int r8 = com.tn.lib.widget.R$color.transparent
            long r19 = i0.b.a(r8, r6, r13)
            java.lang.String r8 = r9.getTitle()
            r6.K()
            goto L_0x0262
        L_0x0280:
            r8 = -1055550993(0xffffffffc11591ef, float:-9.348128)
            r6.P(r8)
            java.lang.String r8 = k(r12)
            java.lang.String r14 = r9.getFilterType()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r14)
            if (r8 == 0) goto L_0x02c1
            r8 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r6.P(r8)
            boolean r8 = r6.A(r0)
            boolean r14 = r6.A(r9)
            r8 = r8 | r14
            java.lang.Object r14 = r6.y()
            if (r8 != 0) goto L_0x02b1
            androidx.compose.runtime.i$a r8 = androidx.compose.runtime.i.f5385a
            java.lang.Object r8 = r8.a()
            if (r14 != r8) goto L_0x02b9
        L_0x02b1:
            ul.k r14 = new ul.k
            r14.<init>(r0, r9, r12)
            r6.p(r14)
        L_0x02b9:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r6.K()
            ul.w.e(r9, r15, r14, r6, r13)
        L_0x02c1:
            r6.K()
            androidx.compose.ui.b$a r8 = androidx.compose.ui.b.f5736a
            androidx.compose.ui.b$c r8 = r8.h()
            androidx.compose.ui.f$a r14 = androidx.compose.ui.f.f5827a
            r13 = 28
            float r13 = (float) r13
            float r13 = o0.i.g(r13)
            androidx.compose.ui.f r13 = androidx.compose.foundation.layout.SizeKt.e(r14, r13)
            r19 = r15
            float r15 = (float) r3
            float r3 = o0.i.g(r15)
            r20 = r7
            r7 = 100
            float r7 = (float) r7
            float r21 = o0.i.g(r7)
            r23 = r15
            q.f r15 = q.g.c(r21)
            androidx.compose.ui.f r3 = androidx.compose.foundation.BorderKt.e(r13, r3, r10, r15)
            float r7 = o0.i.g(r7)
            q.f r7 = q.g.c(r7)
            r10 = r35
            androidx.compose.ui.f r24 = androidx.compose.foundation.BackgroundKt.a(r3, r10, r7)
            r3 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r6.P(r3)
            boolean r7 = r6.A(r9)
            java.lang.Object r10 = r6.y()
            if (r7 != 0) goto L_0x0317
            androidx.compose.runtime.i$a r7 = androidx.compose.runtime.i.f5385a
            java.lang.Object r7 = r7.a()
            if (r10 != r7) goto L_0x031f
        L_0x0317:
            ul.l r10 = new ul.l
            r10.<init>(r9, r12)
            r6.p(r10)
        L_0x031f:
            r28 = r10
            kotlin.jvm.functions.Function0 r28 = (kotlin.jvm.functions.Function0) r28
            r6.K()
            r29 = 7
            r30 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            androidx.compose.ui.f r7 = androidx.compose.foundation.ClickableKt.d(r24, r25, r26, r27, r28, r29, r30)
            androidx.compose.foundation.layout.b r9 = androidx.compose.foundation.layout.b.f4485a
            androidx.compose.foundation.layout.b$d r9 = r9.c()
            r15 = 48
            androidx.compose.ui.layout.t r8 = androidx.compose.foundation.layout.a0.b(r9, r8, r6, r15)
            r9 = 0
            int r10 = androidx.compose.runtime.g.a(r6, r9)
            androidx.compose.runtime.s r9 = r6.n()
            androidx.compose.ui.f r7 = androidx.compose.ui.ComposedModifierKt.e(r6, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.f6873c1
            kotlin.jvm.functions.Function0 r13 = r11.a()
            androidx.compose.runtime.f r3 = r6.i()
            boolean r3 = r3 instanceof androidx.compose.runtime.f
            if (r3 != 0) goto L_0x035e
            androidx.compose.runtime.g.b()
        L_0x035e:
            r6.C()
            boolean r3 = r6.e()
            if (r3 == 0) goto L_0x036b
            r6.F(r13)
            goto L_0x036e
        L_0x036b:
            r6.o()
        L_0x036e:
            androidx.compose.runtime.i r3 = androidx.compose.runtime.f3.a(r6)
            kotlin.jvm.functions.Function2 r13 = r11.c()
            androidx.compose.runtime.f3.b(r3, r8, r13)
            kotlin.jvm.functions.Function2 r8 = r11.e()
            androidx.compose.runtime.f3.b(r3, r9, r8)
            kotlin.jvm.functions.Function2 r8 = r11.b()
            boolean r9 = r3.e()
            if (r9 != 0) goto L_0x0398
            java.lang.Object r9 = r3.y()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r13)
            if (r9 != 0) goto L_0x03a6
        L_0x0398:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r3.p(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r3.k(r9, r8)
        L_0x03a6:
            kotlin.jvm.functions.Function2 r8 = r11.d()
            androidx.compose.runtime.f3.b(r3, r7, r8)
            androidx.compose.foundation.layout.d0 r3 = androidx.compose.foundation.layout.d0.f4498a
            r3 = 12
            float r3 = (float) r3
            float r3 = o0.i.g(r3)
            androidx.compose.ui.f r3 = androidx.compose.foundation.layout.SizeKt.l(r14, r3)
            r7 = 6
            androidx.compose.foundation.layout.e0.a(r3, r6, r7)
            int r3 = com.tn.lib.widget.R$color.white
            r13 = 0
            long r8 = i0.b.a(r3, r6, r13)
            r3 = 14
            long r10 = o0.x.c(r3)
            androidx.compose.ui.text.font.h$a r3 = androidx.compose.ui.text.font.h.f7774b
            androidx.compose.ui.text.font.s r3 = r3.b()
            r16 = r12
            r12 = r14
            r15 = 0
            r14 = r3
            androidx.compose.ui.text.font.p$a r3 = androidx.compose.ui.text.font.p.f7799b
            androidx.compose.ui.text.font.p r3 = r3.c()
            r13 = r3
            androidx.compose.ui.text.style.p$a r3 = androidx.compose.ui.text.style.p.f8092a
            int r21 = r3.b()
            float r3 = o0.i.g(r5)
            r35 = r5
            r1 = 1
            r5 = 0
            androidx.compose.ui.f r3 = androidx.compose.foundation.layout.SizeKt.n(r12, r15, r3, r1, r5)
            r17 = r7
            r31 = r20
            r7 = r3
            r29 = 3120(0xc30, float:4.372E-42)
            r30 = 120720(0x1d790, float:1.69165E-40)
            r3 = 0
            r37 = r12
            r5 = r16
            r1 = 16
            r12 = r3
            r24 = 0
            r32 = r15
            r3 = r17
            r27 = r19
            r38 = r23
            r39 = 48
            r15 = r24
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 1
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 199680(0x30c00, float:2.79811E-40)
            r42 = r6
            r6 = r27
            r27 = r42
            androidx.compose.material3.TextKt.a(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            int r6 = com.transsion.baseui.R$drawable.ic_arrow_down
            r14 = r42
            r15 = 0
            androidx.compose.ui.graphics.painter.Painter r6 = i0.e.c(r6, r14, r15)
            int r7 = com.tn.lib.widget.R$color.white
            long r9 = i0.b.a(r7, r14, r15)
            float r7 = (float) r1
            float r7 = o0.i.g(r7)
            r13 = r37
            androidx.compose.ui.f r7 = androidx.compose.foundation.layout.SizeKt.l(r13, r7)
            r8 = 17
            float r8 = (float) r8
            float r8 = o0.i.g(r8)
            androidx.compose.ui.f r16 = androidx.compose.foundation.layout.SizeKt.e(r7, r8)
            float r18 = o0.i.g(r38)
            r21 = 13
            r22 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            androidx.compose.ui.f r8 = androidx.compose.foundation.layout.PaddingKt.i(r16, r17, r18, r19, r20, r21, r22)
            r12 = 432(0x1b0, float:6.05E-43)
            r16 = 0
            java.lang.String r7 = "open"
            r11 = r14
            r1 = r13
            r13 = r16
            androidx.compose.material3.IconKt.a(r6, r7, r8, r9, r11, r12, r13)
            r6 = 10
            float r6 = (float) r6
            float r6 = o0.i.g(r6)
            androidx.compose.ui.f r6 = androidx.compose.foundation.layout.SizeKt.l(r1, r6)
            androidx.compose.foundation.layout.e0.a(r6, r14, r3)
            r14.r()
            r6 = 8
            float r6 = (float) r6
            float r6 = o0.i.g(r6)
            androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.l(r1, r6)
            androidx.compose.foundation.layout.e0.a(r1, r14, r3)
            r1 = r41
            r12 = r5
            r6 = r14
            r13 = r15
            r7 = r31
            r8 = r34
            r5 = r35
            r3 = 1
            goto L_0x01d9
        L_0x049c:
            r14 = r6
            r31 = r7
            r5 = r12
            r15 = r13
            kotlin.Unit r1 = kotlin.Unit.f74408a
        L_0x04a3:
            r14.K()
            androidx.compose.ui.f$a r1 = androidx.compose.ui.f.f5827a
            float r3 = (float) r15
            float r3 = o0.i.g(r3)
            androidx.compose.ui.f r20 = androidx.compose.foundation.layout.SizeKt.l(r1, r3)
            r23 = 2
            r24 = 0
            r21 = 1065353216(0x3f800000, float:1.0)
            r22 = 0
            r19 = r4
            androidx.compose.ui.f r3 = androidx.compose.foundation.layout.b0.a(r19, r20, r21, r22, r23, r24)
            androidx.compose.foundation.layout.e0.a(r3, r14, r15)
            r3 = -1055474072(0xffffffffc116be68, float:-9.421486)
            r14.P(r3)
            boolean r3 = r31.isEmpty()
            if (r3 != 0) goto L_0x0546
            boolean r3 = r40.m(r41)
            if (r3 == 0) goto L_0x04e5
            r3 = 1640111020(0x61c21bac, float:4.475828E20)
            r14.P(r3)
            int r3 = com.tn.lib.widget.R$color.brand
            long r3 = i0.b.a(r3, r14, r15)
            r14.K()
        L_0x04e3:
            r9 = r3
            goto L_0x04f5
        L_0x04e5:
            r3 = 1640207244(0x61c3938c, float:4.5096837E20)
            r14.P(r3)
            int r3 = com.tn.lib.widget.R$color.white
            long r3 = i0.b.a(r3, r14, r15)
            r14.K()
            goto L_0x04e3
        L_0x04f5:
            int r3 = com.transsion.home.R$mipmap.ic_sub_operation_filter
            androidx.compose.ui.graphics.painter.Painter r6 = i0.e.c(r3, r14, r15)
            r3 = 24
            float r3 = (float) r3
            float r4 = o0.i.g(r3)
            androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.l(r1, r4)
            float r3 = o0.i.g(r3)
            androidx.compose.ui.f r16 = androidx.compose.foundation.layout.SizeKt.e(r1, r3)
            r1 = 5004770(0x4c5de2, float:7.013177E-39)
            r14.P(r1)
            java.lang.Object r1 = r14.y()
            androidx.compose.runtime.i$a r3 = androidx.compose.runtime.i.f5385a
            java.lang.Object r3 = r3.a()
            if (r1 != r3) goto L_0x0528
            ul.m r1 = new ul.m
            r1.<init>(r5)
            r14.p(r1)
        L_0x0528:
            r20 = r1
            kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
            r14.K()
            r21 = 7
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.ui.f r8 = androidx.compose.foundation.ClickableKt.d(r16, r17, r18, r19, r20, r21, r22)
            r12 = 48
            r13 = 0
            java.lang.String r7 = "filter"
            r11 = r14
            androidx.compose.material3.IconKt.a(r6, r7, r8, r9, r11, r12, r13)
        L_0x0546:
            r14.K()
            r1 = -1055450448(0xffffffffc1171ab0, float:-9.4440155)
            r14.P(r1)
            java.lang.String r1 = k(r5)
            java.lang.String r3 = "multi"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r1 == 0) goto L_0x0587
            androidx.compose.runtime.snapshots.t r1 = r0.f54842a
            r3 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r14.P(r3)
            boolean r3 = r14.A(r0)
            java.lang.Object r4 = r14.y()
            if (r3 != 0) goto L_0x0575
            androidx.compose.runtime.i$a r3 = androidx.compose.runtime.i.f5385a
            java.lang.Object r3 = r3.a()
            if (r4 != r3) goto L_0x057d
        L_0x0575:
            ul.n r4 = new ul.n
            r4.<init>(r0, r5)
            r14.p(r4)
        L_0x057d:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r14.K()
            r10 = r31
            com.transsion.home.view.filter.popup.e.p(r10, r1, r4, r14, r15)
        L_0x0587:
            r14.K()
            r14.r()
            boolean r1 = androidx.compose.runtime.k.H()
            if (r1 == 0) goto L_0x0596
            androidx.compose.runtime.k.P()
        L_0x0596:
            androidx.compose.runtime.g2 r1 = r14.j()
            if (r1 == 0) goto L_0x05a6
            ul.o r3 = new ul.o
            r4 = r41
            r3.<init>(r0, r4, r2)
            r1.a(r3)
        L_0x05a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.popup.PopupFilterView.FilterLinear(java.util.List, androidx.compose.runtime.i, int):void");
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [android.content.Context] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void initSelectData(java.util.List<com.transsion.home.bean.Item> r8, java.util.HashMap<java.lang.String, java.lang.String> r9) {
        /*
            r7 = this;
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000c
            goto L_0x0010
        L_0x000c:
            jg.c.k(r7)
            goto L_0x0013
        L_0x0010:
            jg.c.g(r7)
        L_0x0013:
            r7.removeAllViews()
            androidx.compose.runtime.snapshots.t r0 = r7.f54842a
            r0.clear()
            if (r9 == 0) goto L_0x0022
            androidx.compose.runtime.snapshots.t r0 = r7.f54842a
            r0.putAll(r9)
        L_0x0022:
            androidx.compose.ui.platform.ComposeView r9 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r2 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r0)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            android.content.Context r0 = r9.getContext()
            boolean r1 = r0 instanceof androidx.lifecycle.u
            r2 = 0
            if (r1 == 0) goto L_0x0041
            androidx.lifecycle.u r0 = (androidx.lifecycle.u) r0
            goto L_0x0042
        L_0x0041:
            r0 = r2
        L_0x0042:
            androidx.lifecycle.ViewTreeLifecycleOwner.b(r9, r0)
            android.content.Context r0 = r9.getContext()
            boolean r1 = r0 instanceof androidx.lifecycle.y0
            if (r1 == 0) goto L_0x0050
            androidx.lifecycle.y0 r0 = (androidx.lifecycle.y0) r0
            goto L_0x0051
        L_0x0050:
            r0 = r2
        L_0x0051:
            androidx.lifecycle.ViewTreeViewModelStoreOwner.b(r9, r0)
            android.content.Context r0 = r9.getContext()
            boolean r1 = r0 instanceof androidx.savedstate.e
            if (r1 == 0) goto L_0x005f
            r2 = r0
            androidx.savedstate.e r2 = (androidx.savedstate.e) r2
        L_0x005f:
            androidx.savedstate.ViewTreeSavedStateRegistryOwner.b(r9, r2)
            com.transsion.home.view.filter.popup.PopupFilterView$b r0 = new com.transsion.home.view.filter.popup.PopupFilterView$b
            r0.<init>(r7, r8)
            r8 = 486758898(0x1d0359f2, float:1.7384206E-21)
            r1 = 1
            androidx.compose.runtime.internal.a r8 = androidx.compose.runtime.internal.b.b(r8, r1, r0)
            r9.setContent(r8)
            r7.addView(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.popup.PopupFilterView.initSelectData(java.util.List, java.util.HashMap):void");
    }

    public final void setOnFilterListener(Function1<? super Map<String, String>, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f54843b = function1;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopupFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopupFilterView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
    }
}
