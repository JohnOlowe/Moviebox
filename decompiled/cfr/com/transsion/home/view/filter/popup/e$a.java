/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.popup;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b$d;
import androidx.compose.foundation.layout.b$k;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.d0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.u;
import androidx.compose.material.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.g;
import androidx.compose.runtime.k;
import androidx.compose.runtime.snapshots.t;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.b$a;
import androidx.compose.ui.b$b;
import androidx.compose.ui.b$c;
import androidx.compose.ui.f;
import androidx.compose.ui.f$a;
import androidx.compose.ui.graphics.a5;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion;
import androidx.compose.ui.text.font.h;
import androidx.compose.ui.text.font.h$a;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.p$a;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$string;
import com.transsion.home.bean.Item;
import com.transsion.home.view.filter.popup.a;
import com.transsion.home.view.filter.popup.b;
import com.transsion.home.view.filter.popup.c;
import com.transsion.home.view.filter.popup.d;
import com.transsion.home.view.filter.popup.e;
import com.transsion.home.view.filter.popup.e$a$a;
import com.transsion.videodetail.R$drawable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import o0.x;

final class e$a
implements Function2 {
    final /* synthetic */ long a;
    final /* synthetic */ float b;
    final /* synthetic */ float c;
    final /* synthetic */ List d;
    final /* synthetic */ t e;
    final /* synthetic */ Function1 f;
    final /* synthetic */ t g;

    e$a(long l8, float f9, float f10, List list2, t t8, Function1 function1, t t9) {
        this.a = l8;
        this.b = f9;
        this.c = f10;
        this.d = list2;
        this.e = t8;
        this.f = function1;
        this.g = t9;
    }

    public static /* synthetic */ Unit a(Function1 function1) {
        return e$a.h(function1);
    }

    public static /* synthetic */ Unit b(t t8, t t9, Function1 function1) {
        return e$a.f(t8, t9, function1);
    }

    public static /* synthetic */ Unit c(List list2, t t8, u u8) {
        return e$a.i(list2, t8, u8);
    }

    public static /* synthetic */ Unit d(List list2, t t8) {
        return e$a.g(list2, t8);
    }

    private static final Unit f(t object, t t8, Function1 function1) {
        object = com.transsion.home.view.filter.popup.e.B((t)object, t8);
        function1.invoke(object);
        return Unit.a;
    }

    private static final Unit g(List list2, t t8) {
        com.transsion.home.view.filter.popup.e.C(list2, t8);
        return Unit.a;
    }

    private static final Unit h(Function1 function1) {
        Boolean bl = Boolean.FALSE;
        function1.invoke(bl);
        return Unit.a;
    }

    private static final Unit i(List object, t t8, u u8) {
        int n8;
        Object object2 = "$this$LazyColumn";
        Intrinsics.h(u8, (String)object2);
        object = ((Iterable)object).iterator();
        while ((n8 = object.hasNext()) != 0) {
            object2 = (Item)object.next();
            String string2 = ((Item)object2).getFilterType();
            Object object3 = new e$a$a((Item)object2, t8);
            n8 = 807301957;
            androidx.compose.runtime.internal.a a9 = androidx.compose.runtime.internal.b.b(n8, true, object3);
            int n9 = 2;
            object3 = u8;
            androidx.compose.foundation.lazy.t.a(u8, string2, null, a9, n9, null);
        }
        return Unit.a;
    }

    public final void e(androidx.compose.runtime.i i8, int n8) {
        e$a e$a = this;
        Object object = i8;
        int n9 = n8;
        int n10 = n8 & 3;
        int n11 = 2;
        float f9 = 2.8E-45f;
        if (n10 == n11 && (n10 = (int)(i8.h() ? 1 : 0)) != 0) {
            i8.G();
        } else {
            long l8;
            long l9;
            float f10;
            int n12;
            Object object2;
            float f11;
            n10 = k.H() ? 1 : 0;
            if (n10 != 0) {
                n10 = -1;
                f11 = 0.0f / 0.0f;
                object2 = "com.transsion.home.view.filter.popup.MultiFilterPopup.<anonymous> (MultiFilterPopupWindow.kt:122)";
                n12 = -1419240635;
                f10 = -8.24608E-13f;
                k.Q(n12, n9, n10, (String)object2);
            }
            Object object3 = androidx.compose.ui.f.a;
            long l10 = e$a.a;
            int n13 = 2;
            float f12 = 2.8E-45f;
            int n14 = 0;
            Object object4 = object3;
            Object object5 = BackgroundKt.b((f)object3, l10, null, n13, null);
            int n15 = 0;
            Object object6 = null;
            float f13 = Float.MIN_VALUE;
            float f14 = 0.0f;
            Function1 function1 = null;
            object5 = SizeKt.b((f)object5, 0.0f, 1, null);
            f10 = e$a.b;
            float f15 = e$a.c;
            Object object7 = e$a.d;
            Object object8 = e$a.e;
            Object object9 = e$a.f;
            object4 = e$a.g;
            b$a b$a = androidx.compose.ui.b.a;
            Object object10 = b$a.m();
            int n16 = 0;
            float f16 = 0.0f;
            object10 = BoxKt.h((androidx.compose.ui.b)object10, false);
            int n17 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object, 0);
            object2 = i8.n();
            object5 = ComposedModifierKt.e((androidx.compose.runtime.i)object, (f)object5);
            ComposeUiNode$Companion composeUiNode$Companion = ComposeUiNode.c1;
            Object object11 = composeUiNode$Companion.a();
            Object object12 = i8.i();
            int n18 = object12 instanceof androidx.compose.runtime.f;
            if (n18 == 0) {
                androidx.compose.runtime.g.b();
            }
            i8.C();
            n18 = i8.e();
            if (n18 != 0) {
                object.F((Function0)object11);
            } else {
                i8.o();
            }
            object12 = f3.a(i8);
            object11 = composeUiNode$Companion.c();
            f3.b((androidx.compose.runtime.i)object12, object10, (Function2)object11);
            object10 = composeUiNode$Companion.e();
            f3.b((androidx.compose.runtime.i)object12, object2, (Function2)object10);
            object10 = composeUiNode$Companion.b();
            n16 = object12.e();
            if (n16 != 0 || (n16 = Intrinsics.c(object2 = object12.y(), object11 = Integer.valueOf(n17))) == 0) {
                object2 = n17;
                object12.p(object2);
                object2 = n17;
                object12.k(object2, (Function2)object10);
            }
            object10 = composeUiNode$Companion.d();
            f3.b((androidx.compose.runtime.i)object12, object5, (Function2)object10);
            object5 = BoxScopeInstance.a;
            n18 = 1;
            f13 = Float.MIN_VALUE;
            object10 = SizeKt.b((f)object3, 0.0f, n18, null);
            n9 = 5;
            float f17 = 7.0E-45f;
            n11 = 0;
            f9 = 0.0f;
            object11 = null;
            n16 = 0;
            f16 = 0.0f;
            n17 = 0;
            float f18 = 0.0f;
            f f19 = null;
            n15 = 0;
            object6 = null;
            Object object13 = object4;
            boolean bl = false;
            float f20 = 0.0f;
            Function1 function12 = object9;
            int n19 = n9;
            float f21 = f17;
            object5 = object8;
            n14 = 0;
            object8 = null;
            object10 = PaddingKt.i((f)object10, 0.0f, f10, 0.0f, f15, n9, null);
            androidx.compose.foundation.layout.b b9 = androidx.compose.foundation.layout.b.a;
            object2 = b9.d();
            Object object14 = b$a.i();
            object2 = i.a((b$k)object2, (b$b)object14, (androidx.compose.runtime.i)object, 0);
            n12 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object, 0);
            object4 = i8.n();
            object10 = ComposedModifierKt.e((androidx.compose.runtime.i)object, (f)object10);
            Object object15 = composeUiNode$Companion.a();
            object9 = i8.i();
            n19 = object9 instanceof androidx.compose.runtime.f;
            if (n19 == 0) {
                androidx.compose.runtime.g.b();
            }
            i8.C();
            n19 = i8.e() ? 1 : 0;
            if (n19 != 0) {
                object.F((Function0)object15);
            } else {
                i8.o();
            }
            object15 = f3.a(i8);
            object9 = composeUiNode$Companion.c();
            f3.b((androidx.compose.runtime.i)object15, object2, (Function2)object9);
            object2 = composeUiNode$Companion.e();
            f3.b((androidx.compose.runtime.i)object15, object4, (Function2)object2);
            object2 = composeUiNode$Companion.b();
            bl = object15.e();
            if (bl || !(bl = Intrinsics.c(object4 = object15.y(), object9 = Integer.valueOf(n12)))) {
                object4 = n12;
                object15.p(object4);
                object14 = n12;
                object15.k(object14, (Function2)object2);
            }
            object2 = composeUiNode$Companion.d();
            f3.b((androidx.compose.runtime.i)object15, object10, (Function2)object2);
            l l11 = l.a;
            n10 = 12;
            f9 = n10;
            f11 = o0.i.g(f9);
            n16 = 16;
            f21 = n16;
            f16 = o0.i.g(f21);
            object10 = PaddingKt.f((f)object3, f16, f11);
            object2 = b9.c();
            object14 = b$a.j();
            object2 = a0.b((b$d)object2, (b$c)object14, (androidx.compose.runtime.i)object, 0);
            n12 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object, 0);
            object4 = i8.n();
            object10 = ComposedModifierKt.e((androidx.compose.runtime.i)object, (f)object10);
            object15 = composeUiNode$Companion.a();
            object8 = i8.i();
            n14 = object8 instanceof androidx.compose.runtime.f;
            if (n14 == 0) {
                androidx.compose.runtime.g.b();
            }
            i8.C();
            n14 = i8.e();
            if (n14 != 0) {
                object.F((Function0)object15);
            } else {
                i8.o();
            }
            object15 = f3.a(i8);
            object8 = composeUiNode$Companion.c();
            f3.b((androidx.compose.runtime.i)object15, object2, (Function2)object8);
            object2 = composeUiNode$Companion.e();
            f3.b((androidx.compose.runtime.i)object15, object4, (Function2)object2);
            object2 = composeUiNode$Companion.b();
            bl = object15.e();
            if (bl || !(bl = Intrinsics.c(object4 = object15.y(), object8 = Integer.valueOf(n12)))) {
                object4 = n12;
                object15.p(object4);
                object14 = n12;
                object15.k(object14, (Function2)object2);
            }
            object2 = composeUiNode$Companion.d();
            f3.b((androidx.compose.runtime.i)object15, object10, (Function2)object2);
            d0 d02 = d0.a;
            object10 = i0.h.a(R$string.filter_more_title, (androidx.compose.runtime.i)object, 0);
            object2 = object5;
            object5 = object10;
            h$a h$a = h.b;
            object10 = h$a.b();
            object14 = object7;
            object7 = object10;
            p$a p$a = p.b;
            object8 = p$a.e();
            n17 = androidx.compose.ui.text.style.p.a.b();
            int n20 = 18;
            long l12 = x.c(n20);
            long l13 = u1.b.f();
            Object object16 = object2;
            object10 = object14;
            long l14 = l13;
            f13 = o0.i.g(0.0f);
            Object object17 = SizeKt.l((f)object3, f13);
            object12 = b0.a(d02, (f)object17, 1.0f, false, 2, null);
            Object object18 = object14;
            object10 = object12;
            int n21 = 48;
            int n22 = 128912;
            n18 = 0;
            f13 = 0.0f;
            object12 = null;
            float f22 = f21;
            n19 = 0;
            object9 = null;
            f21 = 0.0f;
            long l15 = l13 = 0L;
            f$a f$a = object3;
            int n23 = 0;
            long l16 = 0L;
            float f23 = f9;
            Object object19 = null;
            int n24 = 0;
            object17 = null;
            int n25 = 0;
            float f24 = 0.0f;
            int n26 = 200064;
            TextKt.a((String)object5, (f)object10, l14, l12, null, (p)object8, (h)object7, l13, null, null, l16, n17, false, 0, 0, null, null, i8, n26, n21, n22);
            f17 = o0.i.g(f9);
            object = object3;
            object5 = SizeKt.l((f)object3, f17);
            n11 = 6;
            f9 = 8.4E-45f;
            object3 = i8;
            e0.a((f)object5, i8, n11);
            n9 = R$drawable.music_iv_close;
            n15 = 0;
            object6 = null;
            object5 = i0.e.c(n9, i8, 0);
            long l17 = i0.b.a(R$color.white, i8, 0);
            f11 = 21;
            f16 = o0.i.g(f11);
            object2 = SizeKt.l(f$a, f16);
            f11 = o0.i.g(f11);
            f19 = SizeKt.e((f)object2, f11);
            f11 = 7.013177E-39f;
            i8.P(5004770);
            function1 = function12;
            n10 = i8.O(function12) ? 1 : 0;
            object2 = i8.y();
            if (n10 != 0 || object2 == (object10 = androidx.compose.runtime.i.a.a())) {
                object2 = new a(function1);
                object3.p(object2);
            }
            object17 = object2;
            object17 = (Function0)object2;
            i8.K();
            n25 = 7;
            f24 = 9.8E-45f;
            object19 = null;
            n24 = 0;
            object2 = ClickableKt.d(f19, false, null, null, (Function0)object17, n25, null);
            object15 = i8;
            IconKt.a((Painter)object5, "open", (f)object2, l17, i8, 48, 0);
            i8.r();
            long l18 = i0.b.a(R$color.white_10, (androidx.compose.runtime.i)object3, 0);
            n18 = 1;
            f12 = n18;
            f10 = o0.i.g(f12);
            bl = false;
            f20 = 0.0f;
            DividerKt.a(null, l18, f10, 0.0f, i8, 384, 9);
            f17 = o0.i.g(f23);
            e0.a(SizeKt.e((f)object, f17), (androidx.compose.runtime.i)object3, n11);
            f11 = 0.0f;
            object4 = l11;
            object15 = object;
            f18 = f12;
            n13 = 2;
            f12 = 2.8E-45f;
            n9 = n18;
            f17 = Float.MIN_VALUE;
            object12 = null;
            object10 = j.a(l11, (f)object, 1.0f, false, n13, null);
            f16 = o0.i.g(f22);
            n14 = 0;
            object8 = null;
            n13 = 0;
            f12 = 0.0f;
            object7 = null;
            n18 = 2;
            f13 = 2.8E-45f;
            object10 = PaddingKt.g((f)object10, f16, 0.0f, n18, null);
            object5 = SizeKt.d((f)object10, 0.0f, n9, null);
            n19 = -1633490746;
            f21 = -1.724869E-20f;
            object3.P(n19);
            object15 = object18;
            n10 = object3.A(object18) ? 1 : 0;
            object4 = object16;
            n16 = object3.O(object16) ? 1 : 0;
            object2 = i8.y();
            if ((n10 |= n16) != 0 || object2 == (object10 = androidx.compose.runtime.i.a.a())) {
                object2 = new b((List)object15, (t)object4);
                object3.p(object2);
            }
            object19 = object2;
            object19 = (Function1)object2;
            i8.K();
            n24 = 254;
            object10 = null;
            n16 = 0;
            f16 = 0.0f;
            object17 = null;
            n25 = 0;
            f24 = 0.0f;
            n26 = 0;
            Object object20 = object4;
            Object object21 = object15;
            int n27 = 0;
            f15 = 0.0f;
            object7 = object19;
            object12 = i8;
            Function1 function13 = function1;
            function1 = null;
            f14 = 0.0f;
            n11 = 0;
            object11 = null;
            f9 = 0.0f;
            n15 = n24;
            LazyDslKt.a((f)object5, null, null, false, null, null, null, false, (Function1)object19, i8, 0, n24);
            l18 = i0.b.a(R$color.white_10, (androidx.compose.runtime.i)object3, 0);
            f10 = o0.i.g(f18);
            n9 = 0;
            bl = false;
            f20 = 0.0f;
            object15 = i8;
            DividerKt.a(null, l18, f10, 0.0f, i8, 384, 9);
            f17 = o0.i.g(f23);
            object5 = SizeKt.e((f)object, f17);
            n15 = 6;
            e0.a((f)object5, (androidx.compose.runtime.i)object3, n15);
            f17 = o0.i.g(f22);
            n10 = 2;
            f11 = 2.8E-45f;
            n19 = 0;
            f21 = 0.0f;
            object9 = null;
            n18 = 0;
            f13 = 0.0f;
            object12 = null;
            object5 = PaddingKt.g((f)object, f17, 0.0f, n10, null);
            object2 = b9.c();
            object14 = b$a.j();
            object2 = a0.b((b$d)object2, (b$c)object14, (androidx.compose.runtime.i)object3, 0);
            n12 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object3, 0);
            object4 = i8.n();
            object5 = ComposedModifierKt.e((androidx.compose.runtime.i)object3, (f)object5);
            object15 = composeUiNode$Companion.a();
            object8 = i8.i();
            n14 = object8 instanceof androidx.compose.runtime.f;
            if (n14 == 0) {
                androidx.compose.runtime.g.b();
            }
            i8.C();
            n14 = i8.e();
            if (n14 != 0) {
                object3.F((Function0)object15);
            } else {
                i8.o();
            }
            object15 = f3.a(i8);
            object8 = composeUiNode$Companion.c();
            f3.b((androidx.compose.runtime.i)object15, object2, (Function2)object8);
            object2 = composeUiNode$Companion.e();
            f3.b((androidx.compose.runtime.i)object15, object4, (Function2)object2);
            object2 = composeUiNode$Companion.b();
            bl = object15.e();
            if (bl || !(bl = Intrinsics.c(object4 = object15.y(), object8 = Integer.valueOf(n12)))) {
                object4 = n12;
                object15.p(object4);
                object14 = n12;
                object15.k(object14, (Function2)object2);
            }
            object2 = composeUiNode$Companion.d();
            f3.b((androidx.compose.runtime.i)object15, object5, (Function2)object2);
            object5 = b$a.f();
            object2 = b9.b();
            f14 = 48;
            f10 = o0.i.g(f14);
            object14 = SizeKt.e((f)object, f10);
            f20 = o0.i.g(f18);
            long l19 = i0.b.a(R$color.white, (androidx.compose.runtime.i)object3, 0);
            n27 = 100;
            f15 = n27;
            f18 = o0.i.g(f15);
            object6 = q.g.c(f18);
            f19 = BorderKt.e((f)object14, f20, l19, (a5)object6);
            n12 = -1633490746;
            f10 = -1.724869E-20f;
            object3.P(n12);
            object14 = object21;
            bl = object3.A(object21);
            object6 = object20;
            n14 = object3.O(object20);
            object8 = i8.y();
            if ((bl |= n14) || object8 == (object4 = androidx.compose.runtime.i.a.a())) {
                object8 = new c((List)object14, (t)object6);
                object3.p(object8);
            }
            object17 = object8;
            object17 = (Function0)object8;
            i8.K();
            n25 = 7;
            f24 = 9.8E-45f;
            object19 = null;
            n24 = 0;
            object14 = ClickableKt.d(f19, false, null, null, (Function0)object17, n25, null);
            object5 = i.a((b$k)object2, (b$b)object5, (androidx.compose.runtime.i)object3, 54);
            n16 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object3, 0);
            object4 = i8.n();
            object14 = ComposedModifierKt.e((androidx.compose.runtime.i)object3, (f)object14);
            object7 = composeUiNode$Companion.a();
            object8 = i8.i();
            n14 = object8 instanceof androidx.compose.runtime.f;
            if (n14 == 0) {
                androidx.compose.runtime.g.b();
            }
            i8.C();
            n14 = i8.e();
            if (n14 != 0) {
                object3.F((Function0)object7);
            } else {
                i8.o();
            }
            object8 = f3.a(i8);
            object7 = composeUiNode$Companion.c();
            f3.b((androidx.compose.runtime.i)object8, object5, (Function2)object7);
            object5 = composeUiNode$Companion.e();
            f3.b((androidx.compose.runtime.i)object8, object4, (Function2)object5);
            object5 = composeUiNode$Companion.b();
            bl = object8.e();
            if (bl || !(bl = Intrinsics.c(object4 = object8.y(), object7 = Integer.valueOf(n16)))) {
                object4 = n16;
                object8.p(object4);
                object2 = n16;
                object8.k(object2, (Function2)object5);
            }
            object5 = composeUiNode$Companion.d();
            f3.b((androidx.compose.runtime.i)object8, object14, (Function2)object5);
            n9 = R$string.filter_reset;
            object5 = i0.h.a(n9, (androidx.compose.runtime.i)object3, 0);
            l12 = x.c(n20);
            object7 = h$a.b();
            object8 = p$a.e();
            l14 = l9 = i0.b.a(R$color.white, (androidx.compose.runtime.i)object3, 0);
            f9 = o0.i.g(24);
            object10 = PaddingKt.g((f)object, f9, 0.0f, n10, null);
            n22 = 130960;
            l15 = l8 = 0L;
            n11 = 0;
            f9 = 0.0f;
            Object object22 = object6;
            n15 = 0;
            object6 = null;
            object3 = null;
            long l20 = 0L;
            n17 = 0;
            f18 = 0.0f;
            object19 = null;
            n24 = 0;
            TextKt.a((String)object5, (f)object10, l9, l12, null, (p)object8, (h)object7, l8, null, null, l20, 0, false, 0, 0, null, null, i8, 199728, 0, n22);
            i8.r();
            f17 = o0.i.g(f23);
            object5 = SizeKt.l((f)object, f17);
            object11 = i8;
            n23 = 6;
            e0.a((f)object5, i8, n23);
            object5 = b$a.f();
            object10 = b9.b();
            f16 = o0.i.g(f14);
            object17 = SizeKt.e((f)object, f16);
            n26 = 2;
            n21 = 0;
            n25 = 1065353216;
            f24 = 1.0f;
            object2 = b0.a(d02, (f)object17, f24, false, n26, null);
            n12 = R$color.white;
            n19 = 0;
            f21 = 0.0f;
            object9 = null;
            l17 = i0.b.a(n12, i8, 0);
            f15 = o0.i.g(f15);
            object15 = q.g.c(f15);
            f19 = BackgroundKt.a((f)object2, l17, (a5)object15);
            n16 = -1746271574;
            f16 = -1.5122568E-24f;
            i8.P(n16);
            object2 = object13;
            n12 = i8.O(object13) ? 1 : 0;
            object4 = object22;
            n27 = i8.O(object22) ? 1 : 0;
            n12 |= n27;
            object15 = function13;
            n14 = i8.O(function13);
            object8 = i8.y();
            if ((n12 |= n14) != 0 || object8 == (object14 = androidx.compose.runtime.i.a.a())) {
                object8 = new d((t)object2, (t)object4, (Function1)object15);
                object11.p(object8);
            }
            object17 = object8;
            object17 = (Function0)object8;
            i8.K();
            n25 = 7;
            f24 = 9.8E-45f;
            object19 = null;
            n24 = 0;
            object2 = ClickableKt.d(f19, false, null, null, (Function0)object17, n25, null);
            n12 = 54;
            f10 = 7.6E-44f;
            object5 = i.a((b$k)object10, (b$b)object5, (androidx.compose.runtime.i)object11, n12);
            n10 = androidx.compose.runtime.g.a((androidx.compose.runtime.i)object11, 0);
            object14 = i8.n();
            object2 = ComposedModifierKt.e((androidx.compose.runtime.i)object11, (f)object2);
            object4 = composeUiNode$Companion.a();
            object15 = i8.i();
            n27 = object15 instanceof androidx.compose.runtime.f;
            if (n27 == 0) {
                androidx.compose.runtime.g.b();
            }
            i8.C();
            n27 = i8.e() ? 1 : 0;
            if (n27 != 0) {
                object11.F((Function0)object4);
            } else {
                i8.o();
            }
            object4 = f3.a(i8);
            object15 = composeUiNode$Companion.c();
            f3.b((androidx.compose.runtime.i)object4, object5, (Function2)object15);
            object5 = composeUiNode$Companion.e();
            f3.b((androidx.compose.runtime.i)object4, object14, (Function2)object5);
            object5 = composeUiNode$Companion.b();
            n12 = object4.e() ? 1 : 0;
            if (n12 != 0 || (n12 = (int)(Intrinsics.c(object14 = object4.y(), object15 = Integer.valueOf(n10)) ? 1 : 0)) == 0) {
                object14 = n10;
                object4.p(object14);
                object10 = n10;
                object4.k(object10, (Function2)object5);
            }
            object5 = composeUiNode$Companion.d();
            f3.b((androidx.compose.runtime.i)object4, object2, (Function2)object5);
            object5 = i0.h.a(R$string.filter_confirm, (androidx.compose.runtime.i)object11, 0);
            l12 = x.c(n20);
            object7 = h$a.b();
            object8 = p$a.e();
            l14 = i0.b.a(R$color.black, (androidx.compose.runtime.i)object11, 0);
            n21 = 0;
            n22 = 130962;
            n10 = 0;
            f11 = 0.0f;
            n19 = 0;
            f21 = 0.0f;
            object9 = null;
            l15 = 0L;
            n15 = 0;
            object6 = null;
            n23 = 0;
            object3 = null;
            l9 = 0L;
            n17 = 0;
            f18 = 0.0f;
            f19 = null;
            object19 = null;
            n24 = 0;
            object17 = null;
            n25 = 0;
            f24 = 0.0f;
            n26 = 199680;
            TextKt.a((String)object5, null, l14, l12, null, (p)object8, (h)object7, l15, null, null, l9, 0, false, 0, 0, null, null, i8, n26, 0, n22);
            i8.r();
            i8.r();
            f17 = o0.i.g(f23);
            object10 = object;
            object5 = SizeKt.e((f)object, f17);
            object10 = i8;
            n16 = 6;
            f16 = 8.4E-45f;
            e0.a((f)object5, i8, n16);
            i8.r();
            i8.r();
            n9 = k.H() ? 1 : 0;
            if (n9 != 0) {
                k.P();
            }
        }
    }
}

