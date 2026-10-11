/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.popup;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.b$d;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.d0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.g;
import androidx.compose.runtime.i;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.q;
import androidx.compose.runtime.r2;
import androidx.compose.runtime.snapshots.t;
import androidx.compose.runtime.v1;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.b$c;
import androidx.compose.ui.f;
import androidx.compose.ui.graphics.a5;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.font.h;
import androidx.compose.ui.text.font.p;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.u;
import androidx.lifecycle.y0;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.transsion.baseui.R$drawable;
import com.transsion.home.R$mipmap;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.bean.RangeValue;
import com.transsion.home.view.filter.popup.PopupFilterView$a;
import com.transsion.home.view.filter.popup.PopupFilterView$b;
import com.transsion.home.view.filter.popup.e;
import com.transsion.wrapperad.R$color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import o0.x;
import ul.l;
import ul.m;
import ul.n;
import ul.o;
import ul.w;

public final class PopupFilterView
extends FrameLayout {
    public static final int $stable;
    public static final PopupFilterView$a Companion;
    private final t a;
    private Function1 b;

    static {
        PopupFilterView$a popupFilterView$a;
        Companion = popupFilterView$a = new PopupFilterView$a(null);
        $stable = 8;
    }

    public PopupFilterView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.a = object = new t();
    }

    public PopupFilterView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)object, attributeSet);
        this.a = object = new t();
    }

    public PopupFilterView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)object, attributeSet, n8);
        this.a = object = new t();
    }

    public static /* synthetic */ Unit a(Item item, i1 i12) {
        return PopupFilterView.g(item, i12);
    }

    public static /* synthetic */ Unit b(i1 i12) {
        return PopupFilterView.h(i12);
    }

    public static /* synthetic */ Unit c(PopupFilterView popupFilterView, List list2, int n8, i i8, int n9) {
        return PopupFilterView.j(popupFilterView, list2, n8, i8, n9);
    }

    public static /* synthetic */ Unit d(PopupFilterView popupFilterView, Item item, i1 i12, String string2) {
        return PopupFilterView.f(popupFilterView, item, i12, string2);
    }

    public static /* synthetic */ Unit e(PopupFilterView popupFilterView, i1 i12, boolean bl) {
        return PopupFilterView.i(popupFilterView, i12, bl);
    }

    private static final Unit f(PopupFilterView object, Item object2, i1 i12, String string2) {
        if (string2 != null) {
            t t8 = ((PopupFilterView)object).a;
            object2 = ((Item)object2).getFilterType();
            t8.put(object2, string2);
            object2 = ((PopupFilterView)object).b;
            if (object2 != null) {
                object = ((PopupFilterView)object).a.l();
                object2.invoke(object);
            }
        }
        PopupFilterView.l(i12, "");
        return Unit.a;
    }

    private static final Unit g(Item object, i1 i12) {
        object = ((Item)object).getFilterType();
        PopupFilterView.l(i12, (String)object);
        return Unit.a;
    }

    private static final Unit h(i1 i12) {
        PopupFilterView.l(i12, "multi");
        return Unit.a;
    }

    private static final Unit i(PopupFilterView object, i1 object2, boolean bl) {
        String string2 = "";
        PopupFilterView.l((i1)object2, string2);
        if (bl && (object2 = ((PopupFilterView)object).b) != null) {
            object = ((PopupFilterView)object).a.l();
            object2.invoke(object);
        }
        return Unit.a;
    }

    public static /* synthetic */ void initSelectData$default(PopupFilterView popupFilterView, List list2, HashMap hashMap, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            hashMap = null;
        }
        popupFilterView.initSelectData(list2, hashMap);
    }

    private static final Unit j(PopupFilterView popupFilterView, List list2, int n8, i i8, int n9) {
        n8 = v1.a(n8 | 1);
        popupFilterView.FilterLinear(list2, i8, n8);
        return Unit.a;
    }

    private static final String k(i1 i12) {
        return (String)i12.getValue();
    }

    private static final void l(i1 i12, String string2) {
        i12.setValue(string2);
    }

    private final boolean m(List object) {
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2;
                boolean bl2;
                Object object3 = (Item)object.next();
                Object object4 = this.a;
                Object object5 = ((Item)object3).getFilterType();
                object4 = (String)((t)object4).get(object5);
                object5 = ((Item)object3).getRangeVals();
                boolean bl3 = true;
                if (object5 == null && (bl2 = Intrinsics.c(object5 = ((Item)object3).getShowOut(), object2 = "false"))) {
                    if (object4 == null || (bl = Intrinsics.c(object4, object3 = ((FilterVal)((Item)object3).getFilterValsV2().get(0)).getId()))) continue;
                    return bl3;
                }
                object5 = ((Item)object3).getRangeVals();
                if (object5 == null) continue;
                object5 = Companion;
                object2 = ((Item)object3).getRangeVals();
                float f9 = ((RangeValue)object2).getMinVal();
                float f10 = ((Item)object3).getRangeVals().getMaxVal();
                object3 = ((PopupFilterView$a)object5).a(f9, f10);
                if (object4 == null || (bl = Intrinsics.c(object4, object3))) continue;
                return bl3;
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void FilterLinear(List list2, i object, int n8) {
        Object object2;
        Object object3;
        Object object4;
        float f9;
        PopupFilterView popupFilterView = this;
        Object object5 = list2;
        int n9 = n8;
        int n10 = 1;
        float f10 = Float.MIN_VALUE;
        int n11 = 48;
        float f11 = 6.7E-44f;
        int n12 = 541655127;
        float f12 = 1.7025475E-19f;
        Object object6 = object;
        object6 = object.g(n12);
        int n13 = 6;
        float f13 = 8.4E-45f;
        int n14 = n8 & 6;
        int n15 = 2;
        float f14 = 2.8E-45f;
        if (n14 == 0) {
            n14 = object6.A(list2) ? 1 : 0;
            if (n14 != 0) {
                n14 = 4;
                f9 = 5.6E-45f;
            } else {
                n14 = n15;
                f9 = f14;
            }
            n14 |= n9;
        } else {
            n14 = n8;
        }
        int n16 = n9 & 0x30;
        if (n16 == 0) {
            n16 = object6.A(popupFilterView) ? 1 : 0;
            n16 = n16 != 0 ? 32 : 16;
            n14 |= n16;
        }
        n16 = n14 & 0x13;
        int n17 = 18;
        float f15 = 2.5E-44f;
        if (n16 == n17 && (n16 = (int)(object6.h() ? 1 : 0)) != 0) {
            object6.G();
            object4 = object6;
        } else {
            int n18;
            float f16;
            long l8;
            int n19;
            int n20;
            float f17;
            int n21;
            f f18;
            float f19;
            float f20;
            Object object7;
            Object object8;
            Object object9;
            Object object10;
            Iterator iterator;
            int n22;
            float f21;
            int n23;
            int n24;
            Object object11;
            Object object12;
            Object object13;
            Object object14;
            Object object15;
            n16 = k.H() ? 1 : 0;
            if (n16 != 0) {
                n16 = -1;
                object15 = "com.transsion.home.view.filter.popup.PopupFilterView.FilterLinear (PopupFilterView.kt:127)";
                k.Q(n12, n14, n16, (String)object15);
            }
            n12 = 0;
            f12 = 0.0f;
            Iterator iterator2 = null;
            if (object5 != null) {
                object14 = object5;
                object14 = (Iterable)object5;
                object13 = new ArrayList();
                object14 = object14.iterator();
                while ((n17 = (int)(object14.hasNext() ? 1 : 0)) != 0) {
                    object12 = object15 = object14.next();
                    object12 = (Item)object15;
                    object11 = ((Item)object12).getShowOut();
                    n24 = Intrinsics.c(object11, object4 = "true");
                    if (n24 == 0 || (object12 = ((Item)object12).getRangeVals()) != null) continue;
                    object13.add(object15);
                }
            } else {
                n16 = 0;
                object13 = null;
            }
            if (object5 != null) {
                object14 = object5;
                object14 = (Iterable)object5;
                object15 = new ArrayList();
                object14 = object14.iterator();
                while ((n23 = object14.hasNext()) != 0) {
                    object11 = object12 = object14.next();
                    object11 = ((Item)object12).getShowOut();
                    n24 = Intrinsics.c(object11, object4 = "false");
                    if (n24 == 0) continue;
                    object15.add(object12);
                }
            } else {
                object15 = new ArrayList();
            }
            object14 = object15;
            object15 = object15.iterator();
            while (true) {
                n23 = object15.hasNext();
                n24 = 0;
                f21 = 0.0f;
                object11 = null;
                if (n23 == 0) break;
                object12 = (Item)object15.next();
                object4 = ((Item)object12).getFilterValsV2();
                n22 = object4.isEmpty();
                if (n22 != 0) continue;
                object4 = popupFilterView.a;
                iterator = ((Item)object12).getFilterType();
                if ((iterator = ((t)object4).get(iterator)) != null) continue;
                iterator = popupFilterView.a;
                object4 = ((Item)object12).getFilterType();
                object12 = ((FilterVal)((Item)object12).getFilterValsV2().get(0)).getId();
                iterator.put(object4, object12);
            }
            n17 = 1849434622;
            f15 = 1.4556069E28f;
            object6.P(n17);
            object15 = object6.y();
            object12 = i.a.a();
            if (object15 == object12) {
                object15 = r2.f("", null, n15, null);
                object6.p(object15);
            }
            iterator = object15;
            iterator = (i1)object15;
            object6.K();
            object15 = f.a;
            float f22 = 0.0f;
            object15 = SizeKt.d((f)object15, 0.0f, n10, null);
            n23 = 3;
            float f23 = 4.2E-45f;
            object15 = SizeKt.p((f)object15, null, false, n23, null);
            object12 = androidx.compose.ui.b.a.h();
            object4 = androidx.compose.foundation.layout.b.a.c();
            object12 = a0.b((b$d)object4, (b$c)object12, (i)object6, n11);
            n22 = g.a((i)object6, 0);
            iterator2 = object6.n();
            object15 = ComposedModifierKt.e((i)object6, (f)object15);
            Object object16 = ComposeUiNode.c1;
            Object object17 = ((ComposeUiNode$Companion)object16).a();
            object3 = object6.i();
            n11 = object3 instanceof androidx.compose.runtime.f;
            if (n11 == 0) {
                g.b();
            }
            object6.C();
            n11 = object6.e() ? 1 : 0;
            if (n11 != 0) {
                object6.F((Function0)object17);
            } else {
                object6.o();
            }
            object3 = f3.a((i)object6);
            object17 = ((ComposeUiNode$Companion)object16).c();
            f3.b((i)object3, object12, (Function2)object17);
            object12 = ((ComposeUiNode$Companion)object16).e();
            f3.b((i)object3, iterator2, (Function2)object12);
            iterator2 = ((ComposeUiNode$Companion)object16).b();
            n23 = object3.e() ? 1 : 0;
            if (n23 != 0 || (n23 = (int)(Intrinsics.c(object12 = object3.y(), object17 = Integer.valueOf(n22)) ? 1 : 0)) == 0) {
                object12 = n22;
                object3.p(object12);
                object12 = n22;
                object3.k(object12, (Function2)((Object)iterator2));
            }
            iterator2 = ((ComposeUiNode$Companion)object16).d();
            f3.b((i)object3, object15, (Function2)((Object)iterator2));
            object3 = d0.a;
            if (object13 != null) {
                n12 = object13.size();
            } else {
                n12 = n10;
                f12 = f10;
            }
            object15 = AndroidCompositionLocals_androidKt.f();
            object15 = (Configuration)object6.l((q)object15);
            n17 = ((Configuration)object15).screenWidthDp;
            f15 = n17;
            n23 = n12 * 46;
            f23 = n23;
            n22 = 1112539136;
            f22 = 52.0f;
            f15 -= (f23 += f22);
            f12 = n12;
            f15 /= f12;
            f12 = (float)n15 + f15;
            n15 = -1055580859;
            f14 = -9.319646f;
            object6.P(n15);
            if (object13 == null) {
                object4 = object6;
                object10 = object14;
                iterator2 = iterator;
                n13 = 0;
                object17 = null;
                f13 = 0.0f;
            } else {
                Iterator iterator3 = object13.iterator();
                n15 = 0;
                object9 = null;
                f14 = 0.0f;
                while ((n16 = (int)(iterator3.hasNext() ? 1 : 0)) != 0) {
                    boolean bl;
                    long l9;
                    long l10;
                    object13 = iterator3.next();
                    int n25 = n15 + 1;
                    if (n15 < 0) {
                        CollectionsKt.u();
                    }
                    object13 = (Item)object13;
                    object9 = popupFilterView.a;
                    object15 = ((Item)object13).getFilterType();
                    if ((object9 = (String)((t)object9).get(object15)) == null) {
                        object9 = ((FilterVal)((Item)object13).getFilterValsV2().get(0)).getId();
                    }
                    if ((n17 = (int)(Intrinsics.c(object9, object15 = ((FilterVal)((Item)object13).getFilterValsV2().get(0)).getId()) ? 1 : 0)) == 0) {
                        block46: {
                            f15 = -3.054119E-33f;
                            object6.P(-1988249107);
                            n17 = com.tn.lib.widget.R$color.white;
                            l10 = i0.b.a(n17, (i)object6, 0);
                            n22 = R$color.white_40;
                            l9 = i0.b.a(n22, (i)object6, 0);
                            object4 = ((Iterable)((Item)object13).getFilterValsV2()).iterator();
                            while (bl = object4.hasNext()) {
                                Object object18 = object16 = object4.next();
                                object18 = (FilterVal)object16;
                                object17 = ((FilterVal)object18).getId();
                                n13 = Intrinsics.c(object17, object9) ? 1 : 0;
                                if (n13 == 0) continue;
                                break block46;
                            }
                            bl = false;
                            object16 = null;
                        }
                        object16 = (FilterVal)object16;
                        if (object16 != null && (object4 = ((FilterVal)object16).getName()) != null) {
                            object9 = object4;
                        }
                        object6.K();
                    } else {
                        f14 = -3.152412E-33f;
                        object6.P(-1987907022);
                        l10 = i0.b.a(com.tn.lib.widget.R$color.text_03, (i)object6, 0);
                        n15 = com.tn.lib.widget.R$color.transparent;
                        l9 = i0.b.a(n15, (i)object6, 0);
                        object9 = ((Item)object13).getTitle();
                        object6.K();
                    }
                    object17 = object9;
                    long l11 = l9;
                    f14 = -9.348128f;
                    object6.P(-1055550993);
                    object9 = PopupFilterView.k((i1)((Object)iterator));
                    object4 = ((Item)object13).getFilterType();
                    n15 = Intrinsics.c(object9, object4) ? 1 : 0;
                    if (n15 != 0) {
                        f14 = -1.5122568E-24f;
                        object6.P(-1746271574);
                        n15 = object6.A(popupFilterView) ? 1 : 0;
                        n22 = object6.A(object13) ? 1 : 0;
                        object4 = object6.y();
                        if ((n15 |= n22) != 0 || object4 == (object9 = i.a.a())) {
                            object4 = new ul.k(popupFilterView, (Item)object13, (i1)((Object)iterator));
                            object6.p(object4);
                        }
                        object4 = (Function1)object4;
                        object6.K();
                        w.e((Item)object13, (String)object17, (Function1)object4, (i)object6, 0);
                    }
                    object6.K();
                    object9 = androidx.compose.ui.b.a.h();
                    object4 = f.a;
                    n24 = 28;
                    f21 = o0.i.g(n24);
                    object11 = SizeKt.e((f)object4, f21);
                    object8 = object17;
                    f13 = n10;
                    f10 = o0.i.g(f13);
                    object7 = object14;
                    f9 = 100;
                    f20 = o0.i.g(f9);
                    f19 = f13;
                    object17 = q.g.c(f20);
                    object2 = BorderKt.e((f)object11, f10, l10, (a5)object17);
                    f9 = o0.i.g(f9);
                    object14 = q.g.c(f9);
                    l10 = l11;
                    f18 = BackgroundKt.a((f)object2, l11, (a5)object14);
                    n10 = -1633490746;
                    f10 = -1.724869E-20f;
                    object6.P(n10);
                    n14 = object6.A(object13) ? 1 : 0;
                    object15 = object6.y();
                    if (n14 != 0 || object15 == (object14 = i.a.a())) {
                        object15 = new l((Item)object13, (i1)((Object)iterator));
                        object6.p(object15);
                    }
                    Object object19 = object15;
                    object19 = (Function0)object15;
                    object6.K();
                    int n26 = 7;
                    int n27 = 0;
                    object14 = ClickableKt.d(f18, false, null, null, (Function0)object19, n26, null);
                    object13 = androidx.compose.foundation.layout.b.a.c();
                    n13 = 48;
                    f13 = 6.7E-44f;
                    object9 = a0.b((b$d)object13, (b$c)object9, (i)object6, n13);
                    n16 = 0;
                    n17 = g.a((i)object6, 0);
                    object13 = object6.n();
                    object14 = ComposedModifierKt.e((i)object6, (f)object14);
                    object12 = ComposeUiNode.c1;
                    object11 = ((ComposeUiNode$Companion)object12).a();
                    object2 = object6.i();
                    n10 = object2 instanceof androidx.compose.runtime.f;
                    if (n10 == 0) {
                        g.b();
                    }
                    object6.C();
                    n10 = object6.e() ? 1 : 0;
                    if (n10 != 0) {
                        object6.F((Function0)object11);
                    } else {
                        object6.o();
                    }
                    object2 = f3.a((i)object6);
                    object11 = ((ComposeUiNode$Companion)object12).c();
                    f3.b((i)object2, object9, (Function2)object11);
                    object9 = ((ComposeUiNode$Companion)object12).e();
                    f3.b((i)object2, object13, (Function2)object9);
                    object9 = ((ComposeUiNode$Companion)object12).b();
                    n16 = object2.e() ? 1 : 0;
                    if (n16 != 0 || (n16 = (int)(Intrinsics.c(object13 = object2.y(), object11 = Integer.valueOf(n17)) ? 1 : 0)) == 0) {
                        object13 = n17;
                        object2.p(object13);
                        object13 = n17;
                        object2.k(object13, (Function2)object9);
                    }
                    object9 = ((ComposeUiNode$Companion)object12).d();
                    f3.b((i)object2, object14, (Function2)object9);
                    object2 = d0.a;
                    f10 = o0.i.g(12);
                    object2 = SizeKt.l((f)object4, f10);
                    n14 = 6;
                    e0.a((f)object2, (i)object6, n14);
                    long l12 = i0.b.a(com.tn.lib.widget.R$color.white, (i)object6, 0);
                    l10 = x.c(14);
                    object2 = h.b.b();
                    object16 = iterator;
                    iterator = object4;
                    object4 = object2;
                    object11 = p.b.c();
                    n21 = androidx.compose.ui.text.style.p.a.b();
                    f10 = o0.i.g(f12);
                    n12 = 0;
                    object2 = SizeKt.n((f)((Object)iterator), 0.0f, f10, 1, null);
                    f17 = 8.4E-45f;
                    object10 = object7;
                    object14 = object2;
                    n26 = 3120;
                    n27 = 120720;
                    object2 = null;
                    iterator2 = object16;
                    n20 = 16;
                    long l13 = 0L;
                    n10 = n14;
                    f10 = f17;
                    float f24 = f19;
                    l9 = 0L;
                    n19 = 1;
                    f19 = Float.MIN_VALUE;
                    f18 = null;
                    int n28 = 199680;
                    object = object6;
                    object6 = object8;
                    TextKt.a((String)object8, (f)object14, l12, l10, null, (p)object11, (h)object4, l13, null, null, l9, n21, false, n19, 0, null, null, (i)object, n28, n26, n27);
                    int n29 = R$drawable.ic_arrow_down;
                    object4 = object;
                    n13 = 0;
                    f13 = 0.0f;
                    object17 = null;
                    object6 = i0.e.c(n29, (i)object, 0);
                    n14 = com.tn.lib.widget.R$color.white;
                    l8 = i0.b.a(n14, (i)object, 0);
                    f9 = o0.i.g(n20);
                    object11 = iterator;
                    object14 = SizeKt.l((f)((Object)iterator), f9);
                    f14 = o0.i.g(17);
                    object16 = SizeKt.e((f)object14, f14);
                    f16 = o0.i.g(f24);
                    n21 = 13;
                    f20 = 1.8E-44f;
                    f17 = 0.0f;
                    object8 = null;
                    object7 = null;
                    object9 = PaddingKt.i((f)object16, 0.0f, f16, 0.0f, 0.0f, n21, null);
                    n18 = 432;
                    bl = false;
                    object16 = null;
                    object12 = object;
                    object5 = iterator;
                    IconKt.a((Painter)object6, "open", (f)object9, l8, (i)object, n18, 0);
                    float f25 = o0.i.g(10);
                    e0.a(SizeKt.l((f)((Object)iterator), f25), (i)object, n10);
                    object.r();
                    n29 = 8;
                    f25 = o0.i.g(n29);
                    e0.a(SizeKt.l((f)((Object)iterator), f25), (i)object, n10);
                    object5 = list2;
                    iterator = iterator2;
                    object6 = object;
                    n24 = 0;
                    object11 = null;
                    f21 = 0.0f;
                    object14 = object10;
                    n15 = n25;
                    n10 = 1;
                    f10 = Float.MIN_VALUE;
                }
                object4 = object6;
                object10 = object14;
                iterator2 = iterator;
                n13 = 0;
                object17 = null;
                f13 = 0.0f;
                object5 = Unit.a;
            }
            object4.K();
            object5 = f.a;
            f10 = o0.i.g(0.0f);
            object7 = SizeKt.l((f)object5, f10);
            n19 = 2;
            f19 = 2.8E-45f;
            f18 = null;
            n21 = 1065353216;
            f20 = 1.0f;
            object8 = object3;
            object2 = b0.a((c0)object3, (f)object7, f20, false, n19, null);
            e0.a((f)object2, (i)object4, 0);
            f10 = -9.421486f;
            object4.P(-1055474072);
            n10 = object10.isEmpty() ? 1 : 0;
            if (n10 == 0) {
                long l14;
                n10 = this.m(list2) ? 1 : 0;
                if (n10 != 0) {
                    f10 = 4.475828E20f;
                    object4.P(1640111020);
                    n10 = com.tn.lib.widget.R$color.brand;
                    l14 = i0.b.a(n10, (i)object4, 0);
                    object4.K();
                } else {
                    f10 = 4.5096837E20f;
                    object4.P(1640207244);
                    n10 = com.tn.lib.widget.R$color.white;
                    l14 = i0.b.a(n10, (i)object4, 0);
                    object4.K();
                }
                l8 = l14;
                object6 = i0.e.c(R$mipmap.ic_sub_operation_filter, object4, 0);
                n10 = 24;
                f10 = n10;
                f11 = o0.i.g(f10);
                object5 = SizeKt.l((f)object5, f11);
                f10 = o0.i.g(f10);
                object16 = SizeKt.e((f)object5, f10);
                n20 = 5004770;
                object4.P(n20);
                object5 = object4.y();
                object2 = i.a.a();
                if (object5 == object2) {
                    object5 = new m((i1)((Object)iterator2));
                    object4.p(object5);
                }
                object7 = object5;
                object7 = (Function0)object5;
                object4.K();
                n21 = 7;
                f20 = 9.8E-45f;
                f17 = 0.0f;
                f16 = 0.0f;
                object8 = null;
                object9 = ClickableKt.d((f)object16, false, null, null, (Function0)object7, n21, null);
                n18 = 48;
                n24 = 0;
                f21 = 0.0f;
                object11 = null;
                object14 = "filter";
                object12 = object4;
                IconKt.a((Painter)object6, (String)object14, (f)object9, l8, (i)object4, n18, 0);
            }
            object4.K();
            object4.P(-1055450448);
            object5 = PopupFilterView.k((i1)((Object)iterator2));
            object2 = "multi";
            n20 = Intrinsics.c(object5, object2);
            if (n20 != 0) {
                object5 = popupFilterView.a;
                f10 = -1.724869E-20f;
                object4.P(-1633490746);
                n10 = object4.A(popupFilterView) ? 1 : 0;
                object3 = object4.y();
                if (n10 != 0 || object3 == (object2 = i.a.a())) {
                    object3 = new n(popupFilterView, (i1)((Object)iterator2));
                    object4.p(object3);
                }
                object3 = (Function1)object3;
                object4.K();
                object15 = object10;
                e.p(object10, (t)object5, (Function1)object3, (i)object4, 0);
            }
            object4.K();
            object4.r();
            n20 = k.H();
            if (n20 != 0) {
                k.P();
            }
        }
        object5 = object4.j();
        if (object5 != null) {
            object3 = list2;
            object2 = new o(popupFilterView, list2, n9);
            object5.a((Function2)object2);
        }
    }

    public final void initSelectData(List object, HashMap object2) {
        boolean bl;
        Object object3 = object;
        object3 = (Collection)object;
        if (object3 != null && !(bl = object3.isEmpty())) {
            c.k(this);
        } else {
            c.g(this);
        }
        this.removeAllViews();
        object3 = this.a;
        ((t)object3).clear();
        if (object2 != null) {
            object3 = this.a;
            ((t)object3).putAll((Map)object2);
        }
        Object object4 = this.getContext();
        Intrinsics.g(object4, "getContext(...)");
        int n8 = 6;
        object2 = new ComposeView((Context)object4, null, 0, n8, null);
        object3 = ((View)object2).getContext();
        boolean bl2 = object3 instanceof u;
        object4 = null;
        if (bl2) {
            object3 = (u)object3;
        } else {
            bl = false;
            object3 = null;
        }
        ViewTreeLifecycleOwner.b((View)object2, (u)object3);
        object3 = ((View)object2).getContext();
        bl2 = object3 instanceof y0;
        if (bl2) {
            object3 = (y0)object3;
        } else {
            bl = false;
            object3 = null;
        }
        ViewTreeViewModelStoreOwner.b((View)object2, (y0)object3);
        object3 = ((View)object2).getContext();
        bl2 = object3 instanceof androidx.savedstate.e;
        if (bl2) {
            object4 = object3;
            object4 = (androidx.savedstate.e)object3;
        }
        ViewTreeSavedStateRegistryOwner.b((View)object2, (androidx.savedstate.e)object4);
        object3 = new PopupFilterView$b(this, (List)object);
        object = androidx.compose.runtime.internal.b.b(486758898, true, object3);
        ((ComposeView)object2).setContent((Function2)object);
        this.addView((View)object2);
    }

    public final void setOnFilterListener(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.b = function1;
    }
}

