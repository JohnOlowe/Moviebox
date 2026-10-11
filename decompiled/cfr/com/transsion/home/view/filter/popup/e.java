/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.popup;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.b$d;
import androidx.compose.foundation.layout.b$k;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.d0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.l;
import androidx.compose.material.SliderKt;
import androidx.compose.material.j;
import androidx.compose.material.k;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.i$a;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.q;
import androidx.compose.runtime.r2;
import androidx.compose.runtime.snapshots.t;
import androidx.compose.runtime.v1;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.b$a;
import androidx.compose.ui.b$b;
import androidx.compose.ui.b$c;
import androidx.compose.ui.f;
import androidx.compose.ui.graphics.a5;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.h;
import androidx.compose.ui.text.font.h$a;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.p$a;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import com.blankj.utilcode.util.f0;
import com.google.accompanist.systemuicontroller.SystemUiControllerKt;
import com.google.accompanist.systemuicontroller.c;
import com.tn.lib.widget.R$color;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.bean.RangeValue;
import com.transsion.home.view.filter.popup.PopupFilterView;
import com.transsion.home.view.filter.popup.PopupFilterView$a;
import com.transsion.home.view.filter.popup.e$a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import o0.x;
import q.g;
import ul.a;
import ul.d;

public abstract class e {
    private static float a;
    private static float b;
    private static boolean c;

    public static final /* synthetic */ void A(Item item, t t8, androidx.compose.runtime.i i8, int n8) {
        e.k(item, t8, i8, n8);
    }

    public static final /* synthetic */ boolean B(t t8, t t9) {
        return e.D(t8, t9);
    }

    public static final /* synthetic */ void C(List list2, t t8) {
        e.E(list2, t8);
    }

    private static final boolean D(t t8, t object) {
        boolean bl;
        object = object.entrySet().iterator();
        boolean bl2 = false;
        Object k8 = null;
        while (bl = object.hasNext()) {
            Object v8;
            Map.Entry entry = (Map.Entry)object.next();
            Object object2 = entry.getKey();
            boolean bl3 = Intrinsics.c(object2 = t8.get(object2), v8 = entry.getValue());
            if (bl3) continue;
            k8 = entry.getKey();
            entry = entry.getValue();
            t8.put(k8, entry);
            bl2 = true;
        }
        return bl2;
    }

    private static final void E(List object, t t8) {
        boolean bl = true;
        float f9 = Float.MIN_VALUE;
        c = bl;
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            PopupFilterView$a popupFilterView$a;
            Object object2 = (Item)object.next();
            Object object3 = ((Item)object2).getRangeVals();
            if (object3 != null) {
                object3 = ((Item)object2).getFilterType();
                popupFilterView$a = PopupFilterView.Companion;
                RangeValue rangeValue = ((Item)object2).getRangeVals();
                float f10 = rangeValue.getMinVal();
                f9 = ((Item)object2).getRangeVals().getMaxVal();
                object2 = popupFilterView$a.a(f10, f9);
                t8.put(object3, object2);
                continue;
            }
            object3 = ((Item)object2).getFilterValsV2();
            boolean bl2 = object3.isEmpty();
            if (bl2) continue;
            object3 = ((Item)object2).getFilterType();
            object2 = ((Item)object2).getFilterValsV2();
            popupFilterView$a = null;
            object2 = ((FilterVal)object2.get(0)).getId();
            t8.put(object3, object2);
        }
    }

    public static /* synthetic */ Unit a(c c9, Function1 function1, boolean bl) {
        return e.r(c9, function1, bl);
    }

    public static /* synthetic */ Unit b(Function1 function1) {
        return e.s(function1);
    }

    public static /* synthetic */ Unit c(t t8, Item item, i1 i12) {
        return e.y(t8, item, i12);
    }

    public static /* synthetic */ Unit d(Item item, t t8, int n8, androidx.compose.runtime.i i8, int n9) {
        return e.z(item, t8, n8, i8, n9);
    }

    public static /* synthetic */ Unit e(t t8, Item item, FilterVal filterVal) {
        return e.n(t8, item, filterVal);
    }

    public static /* synthetic */ void f(c c9, long l8) {
        e.q(c9, l8);
    }

    public static /* synthetic */ Unit g(Item item, FilterVal filterVal, t t8, f f9, int n8, androidx.compose.runtime.i i8, int n9) {
        return e.o(item, filterVal, t8, f9, n8, i8, n9);
    }

    public static /* synthetic */ Unit h(List list2, t t8, Function1 function1, int n8, androidx.compose.runtime.i i8, int n9) {
        return e.t(list2, t8, function1, n8, i8, n9);
    }

    public static /* synthetic */ Unit i(Item item, t t8, int n8, androidx.compose.runtime.i i8, int n9) {
        return e.l(item, t8, n8, i8, n9);
    }

    public static /* synthetic */ Unit j(i1 i12, ClosedFloatingPointRange closedFloatingPointRange) {
        return e.x(i12, closedFloatingPointRange);
    }

    private static final void k(Item item, t t8, androidx.compose.runtime.i i8, int n8) {
        Object object;
        Object object2;
        float f9;
        Item item2 = item;
        t t9 = t8;
        int n9 = n8;
        int n10 = 1506355035;
        float f10 = 7.077468E15f;
        Object object3 = i8;
        Object object4 = i8.g(n10);
        int n11 = 6;
        int n12 = n8 & 6;
        int n13 = 2;
        float f11 = 2.8E-45f;
        if (n12 == 0) {
            n12 = object4.A(item) ? 1 : 0;
            if (n12 != 0) {
                n12 = 4;
                f9 = 5.6E-45f;
            } else {
                n12 = n13;
                f9 = f11;
            }
            n12 |= n9;
        } else {
            n12 = n8;
        }
        int n14 = n9 & 0x30;
        int n15 = 16;
        int n16 = 32;
        float f12 = 4.5E-44f;
        if (n14 == 0) {
            n14 = object4.O(t9) ? 1 : 0;
            n14 = n14 != 0 ? n16 : n15;
            n12 |= n14;
        }
        n14 = n12;
        int n17 = 18;
        if ((n12 &= 0x13) == n17 && (n12 = (int)(object4.h() ? 1 : 0)) != 0) {
            object4.G();
            object2 = object4;
        } else {
            n12 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n12 != 0) {
                n12 = -1;
                f9 = 0.0f / 0.0f;
                object2 = "com.transsion.home.view.filter.popup.FilterItemView (MultiFilterPopupWindow.kt:280)";
                androidx.compose.runtime.k.Q(n10, n14, n12, (String)object2);
            }
            object = f.a;
            object3 = androidx.compose.foundation.layout.b.a.d();
            object2 = androidx.compose.ui.b.a.i();
            Object object5 = null;
            object3 = i.a((b$k)object3, (b$b)object2, (androidx.compose.runtime.i)object4, 0);
            n17 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object4, 0);
            Object object6 = object4.n();
            object = ComposedModifierKt.e((androidx.compose.runtime.i)object4, (f)object);
            Iterator iterator = ComposeUiNode.c1;
            Object object7 = ((ComposeUiNode$Companion)((Object)iterator)).a();
            Object object8 = object4.i();
            n11 = object8 instanceof androidx.compose.runtime.f;
            if (n11 == 0) {
                androidx.compose.runtime.g.b();
            }
            object4.C();
            n11 = object4.e() ? 1 : 0;
            if (n11 != 0) {
                object4.F((Function0)object7);
            } else {
                object4.o();
            }
            object8 = f3.a((androidx.compose.runtime.i)object4);
            object7 = ((ComposeUiNode$Companion)((Object)iterator)).c();
            f3.b((androidx.compose.runtime.i)object8, object3, (Function2)object7);
            object3 = ((ComposeUiNode$Companion)((Object)iterator)).e();
            f3.b((androidx.compose.runtime.i)object8, object6, (Function2)object3);
            object3 = ((ComposeUiNode$Companion)((Object)iterator)).b();
            int n18 = object8.e();
            if (n18 != 0 || (n18 = Intrinsics.c(object6 = object8.y(), object7 = Integer.valueOf(n17))) == 0) {
                object6 = n17;
                object8.p(object6);
                object2 = n17;
                object8.k(object2, (Function2)object3);
            }
            object3 = ((ComposeUiNode$Companion)((Object)iterator)).d();
            f3.b((androidx.compose.runtime.i)object8, object, (Function2)object3);
            object = l.a;
            object2 = item.getTitle();
            long l8 = x.c(n15);
            Object object9 = h.b.b();
            p p8 = p.b.c();
            long l9 = i0.b.a(R$color.white, (androidx.compose.runtime.i)object4, 0);
            n11 = 0;
            object8 = null;
            int n19 = 130962;
            n15 = 0;
            Iterator iterator2 = null;
            n10 = 0;
            f10 = 0.0f;
            n12 = n16;
            f9 = f12;
            n16 = 0;
            Object object10 = null;
            f12 = 0.0f;
            long l10 = 0L;
            int n20 = 0;
            long l11 = 0L;
            int n21 = 199680;
            TextKt.a((String)object2, null, l9, l8, null, p8, (h)object9, l10, null, null, l11, 0, false, 0, 0, null, null, (androidx.compose.runtime.i)object4, n21, 0, n19);
            object = item.getRangeVals();
            if (object == null) {
                n10 = 727601012;
                f10 = 7.8980507E-13f;
                object4.P(n10);
                object = CollectionsKt.a0(item.getFilterValsV2(), n13);
                object2 = AndroidCompositionLocals_androidKt.f();
                object2 = (Configuration)object4.l((q)object2);
                n17 = (((Configuration)object2).screenWidthDp + -44) / n13;
                iterator2 = object.iterator();
                while ((n10 = (int)(iterator2.hasNext() ? 1 : 0)) != 0) {
                    int n22;
                    int n23;
                    object5 = object = iterator2.next();
                    object5 = (List)object;
                    object = f.a;
                    n13 = 1;
                    f11 = Float.MIN_VALUE;
                    boolean bl = false;
                    object7 = SizeKt.d((f)object, 0.0f, n13, null);
                    n10 = 12;
                    f10 = n10;
                    float f13 = o0.i.g(f10);
                    int n24 = 13;
                    float f14 = 1.8E-44f;
                    n16 = 0;
                    f12 = 0.0f;
                    object9 = null;
                    int n25 = 0;
                    object = PaddingKt.i((f)object7, 0.0f, f13, 0.0f, 0.0f, n24, null);
                    Object object11 = androidx.compose.foundation.layout.b.a.c();
                    object6 = androidx.compose.ui.b.a.j();
                    object11 = a0.b((b$d)object11, (b$c)object6, (androidx.compose.runtime.i)object4, 0);
                    n18 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object4, 0);
                    iterator = object4.n();
                    object = ComposedModifierKt.e((androidx.compose.runtime.i)object4, (f)object);
                    object7 = ComposeUiNode.c1;
                    object10 = ((ComposeUiNode$Companion)object7).a();
                    object3 = object4.i();
                    n12 = object3 instanceof androidx.compose.runtime.f;
                    if (n12 == 0) {
                        androidx.compose.runtime.g.b();
                    }
                    object4.C();
                    n12 = object4.e() ? 1 : 0;
                    if (n12 != 0) {
                        object4.F((Function0)object10);
                    } else {
                        object4.o();
                    }
                    object3 = f3.a((androidx.compose.runtime.i)object4);
                    object10 = ((ComposeUiNode$Companion)object7).c();
                    f3.b((androidx.compose.runtime.i)object3, object11, (Function2)object10);
                    object11 = ((ComposeUiNode$Companion)object7).e();
                    f3.b((androidx.compose.runtime.i)object3, iterator, (Function2)object11);
                    object11 = ((ComposeUiNode$Companion)object7).b();
                    bl = object3.e();
                    if (bl || !(bl = Intrinsics.c(iterator = object3.y(), object10 = Integer.valueOf(n18)))) {
                        iterator = n18;
                        object3.p(iterator);
                        object6 = n18;
                        object3.k(object6, (Function2)object11);
                    }
                    object11 = ((ComposeUiNode$Companion)object7).d();
                    f3.b((androidx.compose.runtime.i)object3, object, (Function2)object11);
                    object6 = d0.a;
                    n10 = -1743407500;
                    f10 = -1.9349914E-24f;
                    object4.P(n10);
                    iterator = object5.iterator();
                    while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                        object7 = object = iterator.next();
                        object7 = (FilterVal)object;
                        object10 = f.a;
                        f10 = o0.i.g(n17);
                        object9 = SizeKt.l((f)object10, f10);
                        n10 = n14 & 0xE;
                        n12 = n14 << 3 & 0x380;
                        n25 = n10 | n12;
                        object = item;
                        n13 = 32;
                        f11 = 4.5E-44f;
                        object3 = object7;
                        n23 = n17;
                        n17 = n13;
                        object11 = t8;
                        n22 = n14;
                        n17 = 0;
                        object8 = object4;
                        object2 = object4;
                        e.m(item, (FilterVal)object7, t8, (f)object9, (androidx.compose.runtime.i)object4, n25);
                        f10 = -1.9360692E-24f;
                        object4.P(-1743402035);
                        object = CollectionsKt.u0((List)object5);
                        n10 = Intrinsics.c(object7, object) ? 1 : 0;
                        if (n10 == 0) {
                            n20 = 2;
                            n24 = 1065353216;
                            f14 = 1.0f;
                            object9 = object6;
                            object = b0.a((c0)object6, (f)object10, f14, false, n20, null);
                            n12 = 0;
                            f9 = 0.0f;
                            object3 = null;
                            e0.a((f)object, (androidx.compose.runtime.i)object4, 0);
                        } else {
                            n12 = 0;
                            f9 = 0.0f;
                            object3 = null;
                        }
                        object2.K();
                        n11 = 0;
                        object8 = null;
                        object4 = object2;
                        n17 = n23;
                        n14 = n22;
                    }
                    n22 = n14;
                    object3 = null;
                    n23 = n17;
                    object2 = object4;
                    object4.K();
                    object4.r();
                    n12 = 32;
                    f9 = 4.5E-44f;
                }
                object2 = object4;
                object4.K();
            } else {
                int n26 = n14;
                object2 = object4;
                f10 = 8.3174396E-13f;
                object4.P(728374648);
                n10 = n14 & 0x7E;
                e.u(item2, t9, (androidx.compose.runtime.i)object4, n10);
                object4.K();
            }
            object = f.a;
            f9 = o0.i.g(32);
            object = SizeKt.e((f)object, f9);
            n12 = 6;
            f9 = 8.4E-45f;
            e0.a((f)object, (androidx.compose.runtime.i)object2, n12);
            object2.r();
            n10 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n10 != 0) {
                androidx.compose.runtime.k.P();
            }
        }
        object = object2.j();
        if (object != null) {
            object3 = new ul.e(item2, t9, n9);
            object.a((Function2)object3);
        }
    }

    private static final Unit l(Item item, t t8, int n8, androidx.compose.runtime.i i8, int n9) {
        n8 = v1.a(n8 | 1);
        e.k(item, t8, i8, n8);
        return Unit.a;
    }

    private static final void m(Item item, FilterVal filterVal, t t8, f f9, androidx.compose.runtime.i i8, int n8) {
        Object object;
        Object object2;
        int n9;
        float f10;
        Item item2 = item;
        FilterVal filterVal2 = filterVal;
        t t9 = t8;
        f f11 = f9;
        int n10 = n8;
        int n11 = 973616320;
        Object object3 = i8;
        androidx.compose.runtime.i i9 = i8.g(n11);
        int n12 = n8 & 6;
        if (n12 == 0) {
            n12 = i9.A(item) ? 1 : 0;
            n12 = n12 != 0 ? 4 : 2;
            n12 |= n10;
        } else {
            n12 = n8;
        }
        int n13 = n10 & 0x30;
        int n14 = 32;
        float f12 = 4.5E-44f;
        if (n13 == 0) {
            n13 = i9.O(filterVal2) ? 1 : 0;
            if (n13 != 0) {
                n13 = n14;
                f10 = f12;
            } else {
                n13 = 16;
                f10 = 2.2E-44f;
            }
            n12 |= n13;
        }
        if ((n13 = n10 & 0x180) == 0) {
            n13 = i9.O(t9) ? 1 : 0;
            if (n13 != 0) {
                n13 = 256;
                f10 = 3.59E-43f;
            } else {
                n13 = 128;
                f10 = 1.8E-43f;
            }
            n12 |= n13;
        }
        if ((n13 = n10 & 0xC00) == 0) {
            n13 = i9.O(f11) ? 1 : 0;
            if (n13 != 0) {
                n13 = 2048;
                f10 = 2.87E-42f;
            } else {
                n13 = 1024;
                f10 = 1.435E-42f;
            }
            n12 |= n13;
        }
        if ((n13 = n12 & 0x493) == (n9 = 1170) && (n13 = (int)(i9.h() ? 1 : 0)) != 0) {
            i9.G();
            object2 = i9;
        } else {
            long l8;
            long l9;
            Object object4;
            n13 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n13 != 0) {
                n13 = -1;
                f10 = 0.0f / 0.0f;
                object4 = "com.transsion.home.view.filter.popup.GridItem (MultiFilterPopupWindow.kt:323)";
                androidx.compose.runtime.k.Q(n11, n12, n13, (String)object4);
            }
            object2 = item.getFilterType();
            object2 = t9.get(object2);
            object = filterVal.getId();
            n11 = Intrinsics.c(object2, object) ? 1 : 0;
            n13 = 0;
            f10 = 0.0f;
            object = null;
            if (n11 != 0) {
                i9.P(1089913522);
                l9 = i0.b.a(R$color.white, i9, 0);
                n11 = com.transsion.wrapperad.R$color.white_40;
                l8 = i0.b.a(n11, i9, 0);
                i9.K();
            } else {
                i9.P(1090061733);
                l9 = i0.b.a(R$color.text_03, i9, 0);
                n11 = R$color.transparent;
                l8 = i0.b.a(n11, i9, 0);
                i9.K();
            }
            object2 = androidx.compose.ui.b.a.d();
            float f13 = o0.i.g(n14);
            Object object5 = SizeKt.e(f11, f13);
            f12 = o0.i.g(1.0f);
            f10 = 100;
            float f14 = o0.i.g(f10);
            Object object6 = g.c(f14);
            f f15 = BorderKt.e((f)object5, f12, l9, (a5)object6);
            object = g.c(o0.i.g(f10));
            f f16 = BackgroundKt.a(f15, l8, (a5)object);
            f10 = -1.5122568E-24f;
            i9.P(-1746271574);
            n13 = n12 & 0x380;
            n14 = 256;
            f12 = 3.59E-43f;
            if (n13 == n14) {
                n13 = 1;
                f10 = Float.MIN_VALUE;
            } else {
                n13 = 0;
                f10 = 0.0f;
                object = null;
            }
            n14 = i9.A(item2) ? 1 : 0;
            n13 |= n14;
            n14 = 32;
            f12 = 4.5E-44f;
            int n15 = (n12 &= 0x70) == n14 ? 1 : 0;
            n12 = n13 | n15;
            object = i9.y();
            if (n12 != 0 || object == (object3 = androidx.compose.runtime.i.a.a())) {
                object = new ul.i(t9, item2, filterVal2);
                i9.p(object);
            }
            Object object7 = object;
            object7 = (Function0)object;
            i9.K();
            int n16 = 7;
            object3 = ClickableKt.d(f16, false, null, null, (Function0)object7, n16, null);
            n13 = 0;
            f10 = 0.0f;
            object2 = BoxKt.h((androidx.compose.ui.b)object2, false);
            n14 = androidx.compose.runtime.g.a(i9, 0);
            object = i9.n();
            object3 = ComposedModifierKt.e(i9, (f)object3);
            object6 = ComposeUiNode.c1;
            object4 = ((ComposeUiNode$Companion)object6).a();
            Object object8 = i9.i();
            boolean bl = object8 instanceof androidx.compose.runtime.f;
            if (!bl) {
                androidx.compose.runtime.g.b();
            }
            i9.C();
            bl = i9.e();
            if (bl) {
                i9.F((Function0)object4);
            } else {
                i9.o();
            }
            object4 = f3.a(i9);
            object8 = ((ComposeUiNode$Companion)object6).c();
            f3.b((androidx.compose.runtime.i)object4, object2, (Function2)object8);
            object2 = ((ComposeUiNode$Companion)object6).e();
            f3.b((androidx.compose.runtime.i)object4, object, (Function2)object2);
            object2 = ((ComposeUiNode$Companion)object6).b();
            n13 = object4.e() ? 1 : 0;
            if (n13 != 0 || (n13 = (int)(Intrinsics.c(object = object4.y(), object8 = Integer.valueOf(n14)) ? 1 : 0)) == 0) {
                object = n14;
                object4.p(object);
                object = n14;
                object4.k(object, (Function2)object2);
            }
            object2 = ((ComposeUiNode$Companion)object6).d();
            f3.b((androidx.compose.runtime.i)object4, object3, (Function2)object2);
            object2 = BoxScopeInstance.a;
            object3 = filterVal.getName();
            l9 = x.c(14);
            object5 = h.b.b();
            p p8 = p.b.c();
            n11 = R$color.white;
            long l10 = i0.b.a(n11, i9, 0);
            int n17 = 130962;
            n13 = 0;
            f10 = 0.0f;
            object = null;
            long l11 = 0L;
            object2 = i9;
            n15 = 0;
            f14 = 0.0f;
            long l12 = 0L;
            object7 = null;
            n16 = 0;
            int n18 = 199680;
            TextKt.a((String)object3, null, l10, l9, null, p8, (h)object5, l11, null, null, l12, 0, false, 0, 0, null, null, i9, n18, 0, n17);
            i9.r();
            n12 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n12 != 0) {
                androidx.compose.runtime.k.P();
            }
        }
        object3 = object2.j();
        if (object3 != null) {
            object2 = object;
            item2 = item;
            filterVal2 = filterVal;
            t9 = t8;
            f11 = f9;
            n10 = n8;
            object = new ul.j(item, filterVal, t8, f9, n8);
            object3.a((Function2)object);
        }
    }

    private static final Unit n(t t8, Item object, FilterVal object2) {
        object = ((Item)object).getFilterType();
        object2 = ((FilterVal)object2).getId();
        t8.put(object, object2);
        return Unit.a;
    }

    private static final Unit o(Item item, FilterVal filterVal, t t8, f f9, int n8, androidx.compose.runtime.i i8, int n9) {
        int n10 = v1.a(n8 | 1);
        e.m(item, filterVal, t8, f9, i8, n10);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final void p(List list2, t t8, Function1 function1, androidx.compose.runtime.i i8, int n8) {
        int n9;
        float f9;
        float f10;
        List list3 = list2;
        t t9 = t8;
        Function1 function12 = function1;
        int n10 = n8;
        Intrinsics.h(list2, "filterItems");
        Intrinsics.h(t8, "selectItems");
        Object object = "dismiss";
        Intrinsics.h(function1, (String)object);
        int n11 = 1096788014;
        float f11 = 13.9785595f;
        Object object2 = i8;
        androidx.compose.runtime.i i9 = i8.g(n11);
        int n12 = n8 & 6;
        if (n12 == 0) {
            n12 = i9.A(list2) ? 1 : 0;
            if (n12 != 0) {
                n12 = 4;
                f10 = 5.6E-45f;
            } else {
                n12 = 2;
                f10 = 2.8E-45f;
            }
            n12 |= n10;
        } else {
            n12 = n8;
        }
        int n13 = n10 & 0x30;
        if (n13 == 0) {
            n13 = i9.O(t9) ? 1 : 0;
            if (n13 != 0) {
                n13 = 32;
                f9 = 4.5E-44f;
            } else {
                n13 = 16;
                f9 = 2.2E-44f;
            }
            n12 |= n13;
        }
        n13 = n10 & 0x180;
        int n14 = 256;
        float f12 = 3.59E-43f;
        if (n13 == 0) {
            n13 = i9.A(function12) ? 1 : 0;
            if (n13 != 0) {
                n13 = n14;
                f9 = f12;
            } else {
                n13 = 128;
                f9 = 1.8E-43f;
            }
            n12 |= n13;
        }
        if ((n13 = n12 & 0x93) == (n9 = 146) && (n13 = (int)(i9.h() ? 1 : 0)) != 0) {
            i9.G();
        } else {
            Object object3;
            Object object4;
            float f13;
            Object object5;
            Object object6;
            Object object7;
            n13 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n13 != 0) {
                n13 = -1;
                f9 = 0.0f / 0.0f;
                object7 = "com.transsion.home.view.filter.popup.MultiFilterPopup (MultiFilterPopupWindow.kt:66)";
                androidx.compose.runtime.k.Q(n11, n12, n13, (String)object7);
            }
            n13 = 0;
            f9 = 0.0f;
            Object object8 = null;
            int n15 = 1;
            object7 = SystemUiControllerKt.e(null, i9, 0, n15);
            int n16 = R$color.black_80;
            long l8 = i0.b.a(n16, i9, 0);
            object = Looper.getMainLooper();
            Object object9 = new Handler((Looper)object);
            n11 = -1633490746;
            f11 = -1.724869E-20f;
            i9.P(n11);
            boolean bl = i9.O(object7);
            boolean bl2 = i9.d(l8);
            Object object10 = i9.y();
            if ((bl |= bl2) || object10 == (object8 = ((i$a)(object6 = androidx.compose.runtime.i.a)).a())) {
                object10 = new a((c)object7, l8);
                i9.p(object10);
            }
            object10 = (Runnable)object10;
            i9.K();
            long l9 = 100;
            ((Handler)object9).postDelayed((Runnable)object10, l9);
            i9.P(n11);
            n11 = i9.O(object7) ? 1 : 0;
            if ((n12 &= 0x380) == n14) {
                n12 = 1;
                f10 = Float.MIN_VALUE;
            } else {
                n12 = 0;
                f10 = 0.0f;
                object2 = null;
            }
            object2 = i9.y();
            if ((n11 |= n12) != 0 || object2 == (object = androidx.compose.runtime.i.a.a())) {
                object2 = new ul.b((c)object7, function12);
                i9.p(object2);
            }
            object10 = object2;
            object10 = (Function1)object2;
            i9.K();
            object7 = new t();
            ((t)object7).putAll((Map)t9);
            object = AndroidCompositionLocals_androidKt.g();
            object = (Context)i9.l((q)object);
            object2 = CompositionLocalsKt.c();
            object2 = (o0.e)i9.l((q)object2);
            int n17 = object instanceof Activity;
            if (n17 != 0) {
                object5 = object;
                object5 = (Activity)object;
            } else {
                n17 = 0;
                f13 = 0.0f;
                object5 = null;
            }
            if (object5 != null && (object5 = ((Activity)object5).getWindow()) != null && (object5 = ((Window)object5).getDecorView()) != null) {
                object5 = ViewCompat.getRootWindowInsets((View)object5);
            } else {
                n17 = 0;
                f13 = 0.0f;
                object5 = null;
            }
            int n18 = 5004770;
            i9.P(n18);
            n14 = i9.O(object) ? 1 : 0;
            object9 = i9.y();
            if (n14 != 0 || object9 == (object4 = androidx.compose.runtime.i.a.a())) {
                n14 = Build.VERSION.SDK_INT;
                int n19 = 35;
                if (n14 >= n19) {
                    n13 = ((Resources)(object = ((Context)object).getResources())).getIdentifier((String)(object8 = "status_bar_height"), (String)(object4 = "dimen"), (String)(object9 = "android"));
                    if (n13 > 0) {
                        n11 = ((Resources)object).getDimensionPixelSize(n13);
                    } else {
                        n11 = 0;
                        f11 = 0.0f;
                        object = null;
                    }
                    if (object5 != null && (object8 = ((WindowInsetsCompat)object5).getInsets(n13 = WindowInsetsCompat$Type.statusBars())) != null) {
                        n13 = ((z0.c)object8).b;
                    } else {
                        n13 = 0;
                        f9 = 0.0f;
                        object8 = null;
                    }
                    n11 = Math.max(n11, n13);
                    if (object5 != null && (object8 = ((WindowInsetsCompat)object5).getInsets(n13 = WindowInsetsCompat$Type.navigationBars())) != null) {
                        n13 = ((z0.c)object8).d;
                    } else {
                        n13 = 0;
                        f9 = 0.0f;
                        object8 = null;
                    }
                    n17 = 16;
                    f13 = 2.2E-44f;
                    f13 = n17;
                    f12 = object2.getDensity();
                    n17 = (int)(f13 *= f12);
                    if (n13 > 0) {
                        n13 += n17;
                    } else {
                        f9 = 32;
                        f13 = object2.getDensity();
                        n13 = (int)(f9 *= f13);
                    }
                    f11 = object2.x0(n11);
                    object = o0.i.d(f11);
                    f10 = object2.x0(n13);
                    object2 = o0.i.d(f10);
                    object = TuplesKt.a(object, object2);
                } else {
                    n11 = 0;
                    f11 = 0.0f;
                    f10 = o0.i.g(f11);
                    object2 = o0.i.d(f10);
                    f11 = o0.i.g(f11);
                    object = o0.i.d(f11);
                    object = TuplesKt.a(object2, object);
                }
                object9 = object;
                i9.p(object);
            }
            object9 = (Pair)object9;
            i9.K();
            f13 = ((o0.i)((Pair)object9).component1()).l();
            object = (o0.i)((Pair)object9).component2();
            f12 = ((o0.i)object).l();
            i9.P(n18);
            n11 = i9.O(object10) ? 1 : 0;
            object2 = i9.y();
            if (n11 != 0 || object2 == (object = androidx.compose.runtime.i.a.a())) {
                object2 = new ul.c((Function1)object10);
                i9.p(object2);
            }
            object9 = object2;
            object9 = (Function0)object2;
            i9.K();
            int n20 = 3;
            object6 = new androidx.compose.ui.window.c(false, false, false, n20, null);
            object = object3;
            object4 = list2;
            Object object11 = object10;
            object10 = object3;
            object3 = new e$a(l8, f13, f12, list2, (t)object7, (Function1)object11, t8);
            f11 = 7.6E-44f;
            n12 = -1419240635;
            f10 = -8.24608E-13f;
            n13 = 1;
            f9 = Float.MIN_VALUE;
            object5 = androidx.compose.runtime.internal.b.d(n12, n13 != 0, object3, i9, 54);
            n14 = 432;
            f12 = 6.05E-43f;
            n9 = 0;
            object7 = null;
            object2 = object9;
            object8 = object6;
            object3 = i9;
            AndroidDialog_androidKt.a((Function0)object9, (androidx.compose.ui.window.c)object6, (Function2)object5, i9, n14, 0);
            n11 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n11 != 0) {
                androidx.compose.runtime.k.P();
            }
        }
        object = i9.j();
        if (object != null) {
            object2 = new d(list3, t9, function12, n10);
            object.a((Function2)object2);
        }
    }

    private static final void q(c c9, long l8) {
        com.google.accompanist.systemuicontroller.b.b(c9, l8, false, false, null, 14, null);
    }

    private static final Unit r(c object, Function1 function1, boolean bl) {
        long l8 = u1.b.d();
        com.google.accompanist.systemuicontroller.b.b((c)object, l8, false, false, null, 14, null);
        object = bl;
        function1.invoke(object);
        return Unit.a;
    }

    private static final Unit s(Function1 function1) {
        Boolean bl = Boolean.FALSE;
        function1.invoke(bl);
        return Unit.a;
    }

    private static final Unit t(List list2, t t8, Function1 function1, int n8, androidx.compose.runtime.i i8, int n9) {
        n8 = v1.a(n8 | 1);
        e.p(list2, t8, function1, i8, n8);
        return Unit.a;
    }

    private static final void u(Item item, t t8, androidx.compose.runtime.i i8, int n8) {
        Object object;
        Object object2;
        float f9;
        float f10;
        Item item2 = item;
        t t9 = t8;
        int n9 = n8;
        int n10 = -945657323;
        float f11 = -83156.164f;
        Object object3 = i8;
        androidx.compose.runtime.i i9 = i8.g(n10);
        int n11 = n8 & 6;
        int n12 = 2;
        float f12 = 2.8E-45f;
        if (n11 == 0) {
            n11 = i9.A(item) ? 1 : 0;
            if (n11 != 0) {
                n11 = 4;
                f10 = 5.6E-45f;
            } else {
                n11 = n12;
                f10 = f12;
            }
            n11 |= n9;
        } else {
            n11 = n8;
        }
        int n13 = n9 & 0x30;
        if (n13 == 0) {
            n13 = i9.O(t9) ? 1 : 0;
            if (n13 != 0) {
                n13 = 32;
                f9 = 4.5E-44f;
            } else {
                n13 = 16;
                f9 = 2.2E-44f;
            }
            n11 |= n13;
        }
        int n14 = n11;
        n13 = 18;
        f9 = 2.5E-44f;
        if ((n11 &= 0x13) == n13 && (n11 = (int)(i9.h() ? 1 : 0)) != 0) {
            i9.G();
            object2 = i9;
        } else {
            Object object4;
            int n15;
            int n16;
            Object object5;
            float f13;
            int n17;
            Object object6;
            Object object7;
            n11 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n11 != 0) {
                n11 = -1;
                f10 = 0.0f / 0.0f;
                object7 = "com.transsion.home.view.filter.popup.StepRangeSlider (MultiFilterPopupWindow.kt:375)";
                androidx.compose.runtime.k.Q(n10, n14, n11, (String)object7);
            }
            object = item.getRangeVals();
            Intrinsics.e(object);
            f10 = ((RangeValue)object).getMinVal();
            f9 = ((RangeValue)object).getMaxVal();
            Object object8 = item.getFilterType();
            Object object9 = object8 = t9.get(object8);
            object9 = (String)object8;
            int n18 = 0;
            object8 = null;
            if (object9 != null) {
                object6 = new String[]{","};
                n17 = 6;
                f13 = 0.0f;
                object5 = StringsKt.S0((CharSequence)object9, object6, false, 0, n17, null);
            } else {
                n16 = 0;
                object5 = null;
            }
            int n19 = 0;
            if (object5 != null) {
                n15 = object5.size();
            } else {
                n15 = 0;
                object4 = null;
            }
            int n20 = 1;
            float f14 = Float.MIN_VALUE;
            if (n15 >= n12) {
                f10 = object5 != null && (object3 = (String)object5.get(0)) != null && (object3 = StringsKt.t((String)object3)) != null ? ((Float)object3).floatValue() : ((RangeValue)object).getMinVal();
                f9 = object5 != null && (object7 = (String)object5.get(n20)) != null && (object7 = StringsKt.t((String)object7)) != null ? ((Float)object7).floatValue() : ((RangeValue)object).getMaxVal();
            }
            n16 = 1849434622;
            i9.P(n16);
            object5 = i9.y();
            object2 = androidx.compose.runtime.i.a;
            object4 = ((i$a)object2).a();
            if (object5 == object4) {
                object5 = r2.f(RangesKt.b(f10, f9), null, n12, null);
                i9.p(object5);
            }
            object8 = object5;
            object8 = (i1)object5;
            i9.K();
            n12 = c ? 1 : 0;
            if (n12 != 0) {
                object3 = RangesKt.b(f10, f9);
                e.w((i1)object8, (ClosedFloatingPointRange)object3);
                c = false;
            }
            object5 = f.a;
            Object object10 = androidx.compose.foundation.layout.b.a;
            object3 = ((b)object10).d();
            Object object11 = androidx.compose.ui.b.a;
            Object object12 = ((b$a)object11).i();
            object3 = i.a((b$k)object3, (b$b)object12, i9, 0);
            n12 = androidx.compose.runtime.g.a(i9, 0);
            object7 = i9.n();
            object4 = ComposedModifierKt.e(i9, (f)object5);
            Object object13 = ComposeUiNode.c1;
            Object object14 = ((ComposeUiNode$Companion)object13).a();
            Object object15 = i9.i();
            boolean bl = object15 instanceof androidx.compose.runtime.f;
            if (!bl) {
                androidx.compose.runtime.g.b();
            }
            i9.C();
            bl = i9.e();
            if (bl) {
                i9.F((Function0)object14);
            } else {
                i9.o();
            }
            object14 = f3.a(i9);
            object15 = ((ComposeUiNode$Companion)object13).c();
            f3.b((androidx.compose.runtime.i)object14, object3, (Function2)object15);
            object3 = ((ComposeUiNode$Companion)object13).e();
            f3.b((androidx.compose.runtime.i)object14, object7, (Function2)object3);
            object3 = ((ComposeUiNode$Companion)object13).b();
            n13 = object14.e() ? 1 : 0;
            if (n13 != 0 || (n13 = (int)(Intrinsics.c(object7 = object14.y(), object15 = Integer.valueOf(n12)) ? 1 : 0)) == 0) {
                object7 = n12;
                object14.p(object7);
                object12 = n12;
                object14.k(object12, (Function2)object3);
            }
            object3 = ((ComposeUiNode$Companion)object13).d();
            f3.b((androidx.compose.runtime.i)object14, object4, (Function2)object3);
            object3 = l.a;
            int n21 = MathKt.d(((Number)((Object)e.v((i1)object8).j())).floatValue());
            int n22 = MathKt.d(((Number)((Object)e.v((i1)object8).e())).floatValue());
            ClosedFloatingPointRange closedFloatingPointRange = e.v((i1)object8);
            f10 = ((RangeValue)object).getMinVal();
            f12 = ((RangeValue)object).getMaxVal();
            ClosedFloatingPointRange closedFloatingPointRange2 = RangesKt.b(f10, f12);
            f11 = ((RangeValue)object).getMaxVal();
            n10 = (int)f11 - n20;
            object3 = k.a;
            n12 = R$color.white;
            long l8 = i0.b.a(n12, i9, 0);
            n15 = R$color.white;
            long l9 = i0.b.a(n15, i9, 0);
            long l10 = i0.b.a(R$color.white_40, i9, 0);
            bl = false;
            int n23 = n20;
            long l11 = l10;
            object9 = object8;
            long l12 = i0.b.a(R$color.transparent, i9, 0);
            n18 = R$color.transparent;
            long l13 = i0.b.a(n18, i9, 0);
            int n24 = k.b;
            int n25 = 810;
            long l14 = 0L;
            Object object16 = object5;
            int n26 = n14;
            i8 = i9;
            long l15 = 0L;
            int n27 = 0;
            object15 = ((k)object3).a(l8, l14, l9, l14, l10, l14, l12, l13, l14, l15, i9, 0, n24, n25);
            n11 = 5004770;
            f10 = 7.013177E-39f;
            i9.P(n11);
            object3 = i9.y();
            object12 = ((i$a)object2).a();
            if (object3 == object12) {
                object5 = object8;
                object3 = new ul.f((i1)object8);
                i9.p(object3);
            } else {
                object5 = object8;
            }
            object12 = object3;
            object12 = (Function1)object3;
            i9.K();
            f10 = -1.5122568E-24f;
            i9.P(-1746271574);
            n11 = n26 & 0x70;
            n13 = 32;
            f9 = 4.5E-44f;
            n19 = n11 == n13 ? n23 : 0;
            n11 = i9.A(item2) | n19;
            object7 = i9.y();
            if (n11 != 0 || object7 == (object3 = ((i$a)object2).a())) {
                object7 = new ul.g(t9, item2, (i1)object5);
                i9.p(object7);
            }
            object14 = object7;
            object14 = (Function0)object7;
            i9.K();
            n20 = 12;
            f14 = 1.7E-44f;
            n13 = 0;
            f9 = 0.0f;
            n18 = 0;
            object3 = closedFloatingPointRange;
            object5 = closedFloatingPointRange2;
            n15 = n10;
            Object object17 = i9;
            SliderKt.b(closedFloatingPointRange, (Function1)object12, null, false, closedFloatingPointRange2, n10, (Function0)object14, (j)object15, i9, 48, n20);
            object = ((b)object10).c();
            object3 = ((b$a)object11).j();
            n19 = 0;
            object = a0.b((b$d)object, (b$c)object3, i9, 0);
            n11 = androidx.compose.runtime.g.a(i9, 0);
            object12 = i9.n();
            Object object18 = object16;
            object7 = ComposedModifierKt.e(i9, (f)object16);
            object8 = ((ComposeUiNode$Companion)object13).a();
            object5 = i9.i();
            n16 = object5 instanceof androidx.compose.runtime.f;
            if (n16 == 0) {
                androidx.compose.runtime.g.b();
            }
            i9.C();
            n16 = i9.e() ? 1 : 0;
            if (n16 != 0) {
                i9.F((Function0)object8);
            } else {
                i9.o();
            }
            object8 = f3.a(i9);
            object5 = ((ComposeUiNode$Companion)object13).c();
            f3.b((androidx.compose.runtime.i)object8, object, (Function2)object5);
            object = ((ComposeUiNode$Companion)object13).e();
            f3.b((androidx.compose.runtime.i)object8, object12, (Function2)object);
            object = ((ComposeUiNode$Companion)object13).b();
            n12 = object8.e() ? 1 : 0;
            if (n12 != 0 || (n12 = (int)(Intrinsics.c(object12 = object8.y(), object5 = Integer.valueOf(n11)) ? 1 : 0)) == 0) {
                object12 = n11;
                object8.p(object12);
                object3 = n11;
                object8.k(object3, (Function2)object);
            }
            object = ((ComposeUiNode$Companion)object13).d();
            f3.b((androidx.compose.runtime.i)object8, object7, (Function2)object);
            object = d0.a;
            object3 = String.valueOf(n21);
            int n28 = 12;
            long l16 = x.c(n28);
            object10 = h.b;
            object17 = ((h$a)object10).b();
            object11 = p.b;
            object15 = ((p$a)object11).e();
            long l17 = i0.b.a(R$color.white, i9, 0);
            float f15 = o0.i.g(5);
            object9 = object18;
            object12 = PaddingKt.i((f)object18, f15, 0.0f, 0.0f, 0.0f, 14, null);
            n24 = 0;
            object14 = null;
            l10 = 0L;
            object13 = object18;
            l11 = l10;
            i8 = i9;
            TextKt.a((String)object3, (f)object12, l17, l16, null, (p)object15, (h)object17, l10, null, null, 0L, 0, false, 0, 0, null, null, i9, 199728, 0, 130960);
            f13 = 1.0f;
            object9 = object;
            object6 = object18;
            e0.a(b0.a((c0)object, (f)object18, f13, false, 2, null), i9, 0);
            object3 = String.valueOf(n22);
            l16 = x.c(n28);
            object17 = ((h$a)object10).b();
            object15 = ((p$a)object11).e();
            l17 = i0.b.a(R$color.white, i9, 0);
            n25 = 130962;
            n12 = 0;
            f12 = 0.0f;
            object12 = null;
            l11 = 0L;
            f11 = 0.0f;
            object = null;
            object2 = i9;
            i9 = null;
            object9 = null;
            l12 = 0L;
            n17 = 0;
            n27 = 199680;
            TextKt.a((String)object3, null, l17, l16, null, (p)object15, (h)object17, l11, null, null, l12, 0, false, 0, 0, null, null, i8, n27, 0, n25);
            i8.r();
            i8.r();
            n10 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n10 != 0) {
                androidx.compose.runtime.k.P();
            }
        }
        object = object2.j();
        if (object != null) {
            object3 = new ul.h(item2, t9, n9);
            object.a((Function2)object3);
        }
    }

    private static final ClosedFloatingPointRange v(i1 i12) {
        return (ClosedFloatingPointRange)i12.getValue();
    }

    private static final void w(i1 i12, ClosedFloatingPointRange closedFloatingPointRange) {
        i12.setValue(closedFloatingPointRange);
    }

    private static final Unit x(i1 object, ClosedFloatingPointRange closedFloatingPointRange) {
        Intrinsics.h(closedFloatingPointRange, "it");
        Number number = (Number)((Object)closedFloatingPointRange.j());
        float f9 = number.floatValue();
        Number number2 = (Number)((Object)e.v((i1)object).j());
        float f10 = number2.floatValue();
        float f11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        if (f11 == false) {
            number = (Number)((Object)closedFloatingPointRange.e());
            f9 = number.floatValue();
        } else {
            number = (Number)((Object)closedFloatingPointRange.j());
            f9 = number.floatValue();
        }
        int n8 = (int)f9;
        float f12 = b;
        int n9 = (int)f12;
        if (n8 != n9) {
            long l8 = 20;
            f0.b(l8);
        }
        b = f9;
        e.w((i1)object, closedFloatingPointRange);
        object = (Number)((Object)closedFloatingPointRange.j());
        float f13 = ((Number)object).floatValue();
        number = (Number)((Object)closedFloatingPointRange.e());
        f9 = number.floatValue();
        float f14 = f13 == f9 ? 0 : (f13 < f9 ? -1 : 1);
        if (f14 == false) {
            object = (Number)((Object)closedFloatingPointRange.j());
            a = f13 = ((Number)object).floatValue();
        }
        return Unit.a;
    }

    private static final Unit y(t t8, Item object, i1 object2) {
        Number number;
        float f9;
        Object object3 = (Number)((Object)e.v((i1)object2).j());
        float f10 = ((Number)object3).floatValue();
        float f11 = f10 - (f9 = (number = (Number)((Object)e.v((i1)object2).e())).floatValue());
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            f10 = a;
            object3 = RangesKt.b(f10, f10);
            e.w((i1)object2, (ClosedFloatingPointRange)object3);
        }
        object = ((Item)object).getFilterType();
        object3 = PopupFilterView.Companion;
        f9 = ((Number)((Object)e.v((i1)object2).j())).floatValue();
        float f13 = ((Number)((Object)e.v((i1)object2).e())).floatValue();
        object2 = ((PopupFilterView$a)object3).a(f9, f13);
        t8.put(object, object2);
        return Unit.a;
    }

    private static final Unit z(Item item, t t8, int n8, androidx.compose.runtime.i i8, int n9) {
        n8 = v1.a(n8 | 1);
        e.u(item, t8, i8, n8);
        return Unit.a;
    }
}

