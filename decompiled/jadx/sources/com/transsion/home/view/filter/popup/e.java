package com.transsion.home.view.filter.popup;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.l;
import androidx.compose.foundation.lazy.b;
import androidx.compose.foundation.lazy.u;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.g;
import androidx.compose.runtime.g2;
import androidx.compose.runtime.i;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.t;
import androidx.compose.runtime.v1;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.f;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.font.h;
import androidx.compose.ui.text.font.n;
import androidx.compose.ui.text.font.p;
import com.blankj.utilcode.util.f0;
import com.google.accompanist.systemuicontroller.c;
import com.tn.lib.widget.R$color;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import o0.x;

/* compiled from: source */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private static float f54854a;

    /* renamed from: b  reason: collision with root package name */
    private static float f54855b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f54856c;

    /* compiled from: source */
    static final class a implements Function2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f54857a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f54858b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f54859c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List f54860d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ t f54861e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Function1 f54862f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ t f54863g;

        /* renamed from: com.transsion.home.view.filter.popup.e$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        static final class C0682a implements Function3 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Item f54864a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ t f54865b;

            C0682a(Item item, t tVar) {
                this.f54864a = item;
                this.f54865b = tVar;
            }

            public final void a(b bVar, i iVar, int i11) {
                Intrinsics.h(bVar, "$this$item");
                if ((i11 & 17) != 16 || !iVar.h()) {
                    if (k.H()) {
                        k.Q(807301957, i11, -1, "com.transsion.home.view.filter.popup.MultiFilterPopup.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MultiFilterPopupWindow.kt:175)");
                    }
                    e.k(this.f54864a, this.f54865b, iVar, 0);
                    if (k.H()) {
                        k.P();
                        return;
                    }
                    return;
                }
                iVar.G();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((b) obj, (i) obj2, ((Number) obj3).intValue());
                return Unit.f74408a;
            }
        }

        a(long j11, float f11, float f12, List list, t tVar, Function1 function1, t tVar2) {
            this.f54857a = j11;
            this.f54858b = f11;
            this.f54859c = f12;
            this.f54860d = list;
            this.f54861e = tVar;
            this.f54862f = function1;
            this.f54863g = tVar2;
        }

        /* access modifiers changed from: private */
        public static final Unit f(t tVar, t tVar2, Function1 function1) {
            function1.invoke(Boolean.valueOf(e.D(tVar, tVar2)));
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit g(List list, t tVar) {
            e.E(list, tVar);
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit h(Function1 function1) {
            function1.invoke(Boolean.FALSE);
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit i(List list, t tVar, u uVar) {
            Intrinsics.h(uVar, "$this$LazyColumn");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Item item = (Item) it.next();
                androidx.compose.foundation.lazy.t.a(uVar, item.getFilterType(), (Object) null, androidx.compose.runtime.internal.b.b(807301957, true, new C0682a(item, tVar)), 2, (Object) null);
            }
            return Unit.f74408a;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v2, resolved type: kotlin.jvm.functions.Function0} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: kotlin.jvm.functions.Function1} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v5, resolved type: kotlin.jvm.functions.Function0} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v9, resolved type: kotlin.jvm.functions.Function0} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void e(androidx.compose.runtime.i r48, int r49) {
            /*
                r47 = this;
                r0 = r47
                r14 = r48
                r1 = r49
                r2 = r1 & 3
                r15 = 2
                if (r2 != r15) goto L_0x0017
                boolean r2 = r48.h()
                if (r2 != 0) goto L_0x0012
                goto L_0x0017
            L_0x0012:
                r48.G()
                goto L_0x068d
            L_0x0017:
                boolean r2 = androidx.compose.runtime.k.H()
                if (r2 == 0) goto L_0x0026
                r2 = -1
                java.lang.String r3 = "com.transsion.home.view.filter.popup.MultiFilterPopup.<anonymous> (MultiFilterPopupWindow.kt:122)"
                r4 = -1419240635(0xffffffffab681b45, float:-8.24608E-13)
                androidx.compose.runtime.k.Q(r4, r1, r2, r3)
            L_0x0026:
                androidx.compose.ui.f$a r13 = androidx.compose.ui.f.f5827a
                long r6 = r0.f54857a
                r9 = 2
                r10 = 0
                r8 = 0
                r5 = r13
                androidx.compose.ui.f r1 = androidx.compose.foundation.BackgroundKt.b(r5, r6, r8, r9, r10)
                r12 = 0
                r10 = 1
                r11 = 0
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.b(r1, r12, r10, r11)
                float r4 = r0.f54858b
                float r6 = r0.f54859c
                java.util.List r9 = r0.f54860d
                androidx.compose.runtime.snapshots.t r8 = r0.f54861e
                kotlin.jvm.functions.Function1 r7 = r0.f54862f
                androidx.compose.runtime.snapshots.t r5 = r0.f54863g
                androidx.compose.ui.b$a r26 = androidx.compose.ui.b.f5736a
                androidx.compose.ui.b r2 = r26.m()
                r3 = 0
                androidx.compose.ui.layout.t r2 = androidx.compose.foundation.layout.BoxKt.h(r2, r3)
                int r16 = androidx.compose.runtime.g.a(r14, r3)
                androidx.compose.runtime.s r3 = r48.n()
                androidx.compose.ui.f r1 = androidx.compose.ui.ComposedModifierKt.e(r14, r1)
                androidx.compose.ui.node.ComposeUiNode$Companion r27 = androidx.compose.ui.node.ComposeUiNode.f6873c1
                kotlin.jvm.functions.Function0 r15 = r27.a()
                androidx.compose.runtime.f r10 = r48.i()
                boolean r10 = r10 instanceof androidx.compose.runtime.f
                if (r10 != 0) goto L_0x006d
                androidx.compose.runtime.g.b()
            L_0x006d:
                r48.C()
                boolean r10 = r48.e()
                if (r10 == 0) goto L_0x007a
                r14.F(r15)
                goto L_0x007d
            L_0x007a:
                r48.o()
            L_0x007d:
                androidx.compose.runtime.i r10 = androidx.compose.runtime.f3.a(r48)
                kotlin.jvm.functions.Function2 r15 = r27.c()
                androidx.compose.runtime.f3.b(r10, r2, r15)
                kotlin.jvm.functions.Function2 r2 = r27.e()
                androidx.compose.runtime.f3.b(r10, r3, r2)
                kotlin.jvm.functions.Function2 r2 = r27.b()
                boolean r3 = r10.e()
                if (r3 != 0) goto L_0x00a7
                java.lang.Object r3 = r10.y()
                java.lang.Integer r15 = java.lang.Integer.valueOf(r16)
                boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r15)
                if (r3 != 0) goto L_0x00b5
            L_0x00a7:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
                r10.p(r3)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
                r10.k(r3, r2)
            L_0x00b5:
                kotlin.jvm.functions.Function2 r2 = r27.d()
                androidx.compose.runtime.f3.b(r10, r1, r2)
                androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.f4393a
                r10 = 1
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.SizeKt.b(r13, r12, r10, r11)
                r1 = 5
                r15 = 0
                r3 = 0
                r16 = 0
                r12 = 0
                r28 = r5
                r5 = r16
                r29 = r7
                r7 = r1
                r1 = r8
                r8 = r15
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.PaddingKt.i(r2, r3, r4, r5, r6, r7, r8)
                androidx.compose.foundation.layout.b r30 = androidx.compose.foundation.layout.b.f4485a
                androidx.compose.foundation.layout.b$k r3 = r30.d()
                androidx.compose.ui.b$b r4 = r26.i()
                androidx.compose.ui.layout.t r3 = androidx.compose.foundation.layout.i.a(r3, r4, r14, r12)
                int r4 = androidx.compose.runtime.g.a(r14, r12)
                androidx.compose.runtime.s r5 = r48.n()
                androidx.compose.ui.f r2 = androidx.compose.ui.ComposedModifierKt.e(r14, r2)
                kotlin.jvm.functions.Function0 r6 = r27.a()
                androidx.compose.runtime.f r7 = r48.i()
                boolean r7 = r7 instanceof androidx.compose.runtime.f
                if (r7 != 0) goto L_0x00ff
                androidx.compose.runtime.g.b()
            L_0x00ff:
                r48.C()
                boolean r7 = r48.e()
                if (r7 == 0) goto L_0x010c
                r14.F(r6)
                goto L_0x010f
            L_0x010c:
                r48.o()
            L_0x010f:
                androidx.compose.runtime.i r6 = androidx.compose.runtime.f3.a(r48)
                kotlin.jvm.functions.Function2 r7 = r27.c()
                androidx.compose.runtime.f3.b(r6, r3, r7)
                kotlin.jvm.functions.Function2 r3 = r27.e()
                androidx.compose.runtime.f3.b(r6, r5, r3)
                kotlin.jvm.functions.Function2 r3 = r27.b()
                boolean r5 = r6.e()
                if (r5 != 0) goto L_0x0139
                java.lang.Object r5 = r6.y()
                java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r7)
                if (r5 != 0) goto L_0x0147
            L_0x0139:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                r6.p(r5)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r6.k(r4, r3)
            L_0x0147:
                kotlin.jvm.functions.Function2 r3 = r27.d()
                androidx.compose.runtime.f3.b(r6, r2, r3)
                androidx.compose.foundation.layout.l r31 = androidx.compose.foundation.layout.l.f4509a
                r2 = 12
                float r15 = (float) r2
                float r2 = o0.i.g(r15)
                r3 = 16
                float r7 = (float) r3
                float r3 = o0.i.g(r7)
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.PaddingKt.f(r13, r3, r2)
                androidx.compose.foundation.layout.b$d r3 = r30.c()
                androidx.compose.ui.b$c r4 = r26.j()
                androidx.compose.ui.layout.t r3 = androidx.compose.foundation.layout.a0.b(r3, r4, r14, r12)
                int r4 = androidx.compose.runtime.g.a(r14, r12)
                androidx.compose.runtime.s r5 = r48.n()
                androidx.compose.ui.f r2 = androidx.compose.ui.ComposedModifierKt.e(r14, r2)
                kotlin.jvm.functions.Function0 r6 = r27.a()
                androidx.compose.runtime.f r8 = r48.i()
                boolean r8 = r8 instanceof androidx.compose.runtime.f
                if (r8 != 0) goto L_0x0189
                androidx.compose.runtime.g.b()
            L_0x0189:
                r48.C()
                boolean r8 = r48.e()
                if (r8 == 0) goto L_0x0196
                r14.F(r6)
                goto L_0x0199
            L_0x0196:
                r48.o()
            L_0x0199:
                androidx.compose.runtime.i r6 = androidx.compose.runtime.f3.a(r48)
                kotlin.jvm.functions.Function2 r8 = r27.c()
                androidx.compose.runtime.f3.b(r6, r3, r8)
                kotlin.jvm.functions.Function2 r3 = r27.e()
                androidx.compose.runtime.f3.b(r6, r5, r3)
                kotlin.jvm.functions.Function2 r3 = r27.b()
                boolean r5 = r6.e()
                if (r5 != 0) goto L_0x01c3
                java.lang.Object r5 = r6.y()
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r8)
                if (r5 != 0) goto L_0x01d1
            L_0x01c3:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                r6.p(r5)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r6.k(r4, r3)
            L_0x01d1:
                kotlin.jvm.functions.Function2 r3 = r27.d()
                androidx.compose.runtime.f3.b(r6, r2, r3)
                androidx.compose.foundation.layout.d0 r32 = androidx.compose.foundation.layout.d0.f4498a
                int r2 = com.transsion.home.R$string.filter_more_title
                java.lang.String r2 = i0.h.a(r2, r14, r12)
                r3 = r1
                r1 = r2
                androidx.compose.ui.text.font.h$a r33 = androidx.compose.ui.text.font.h.f7774b
                androidx.compose.ui.text.font.s r2 = r33.b()
                r4 = r9
                r9 = r2
                androidx.compose.ui.text.font.p$a r34 = androidx.compose.ui.text.font.p.f7799b
                androidx.compose.ui.text.font.p r8 = r34.e()
                androidx.compose.ui.text.style.p$a r2 = androidx.compose.ui.text.style.p.f8092a
                int r16 = r2.b()
                r35 = 18
                long r5 = o0.x.c(r35)
                androidx.compose.ui.graphics.u1$a r2 = androidx.compose.ui.graphics.u1.f6307b
                long r19 = r2.f()
                r36 = r3
                r2 = r4
                r3 = r19
                float r10 = (float) r12
                float r10 = o0.i.g(r10)
                androidx.compose.ui.f r20 = androidx.compose.foundation.layout.SizeKt.l(r13, r10)
                r23 = 2
                r24 = 0
                r21 = 1065353216(0x3f800000, float:1.0)
                r22 = 0
                r19 = r32
                androidx.compose.ui.f r10 = androidx.compose.foundation.layout.b0.a(r19, r20, r21, r22, r23, r24)
                r37 = r2
                r2 = r10
                r24 = 48
                r25 = 128912(0x1f790, float:1.80644E-40)
                r10 = 0
                r38 = r7
                r7 = r10
                r19 = 0
                r10 = r19
                r19 = 0
                r12 = r19
                r18 = 0
                r39 = r13
                r13 = r18
                r18 = 0
                r40 = r15
                r14 = r18
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r23 = 200064(0x30d80, float:2.8035E-40)
                r22 = r48
                androidx.compose.material3.TextKt.a(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                float r1 = o0.i.g(r40)
                r14 = r39
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.l(r14, r1)
                r15 = 6
                r13 = r48
                androidx.compose.foundation.layout.e0.a(r1, r13, r15)
                int r1 = com.transsion.videodetail.R$drawable.music_iv_close
                r12 = 0
                androidx.compose.ui.graphics.painter.Painter r1 = i0.e.c(r1, r13, r12)
                int r2 = com.tn.lib.widget.R$color.white
                long r4 = i0.b.a(r2, r13, r12)
                r2 = 21
                float r2 = (float) r2
                float r3 = o0.i.g(r2)
                androidx.compose.ui.f r3 = androidx.compose.foundation.layout.SizeKt.l(r14, r3)
                float r2 = o0.i.g(r2)
                androidx.compose.ui.f r16 = androidx.compose.foundation.layout.SizeKt.e(r3, r2)
                r2 = 5004770(0x4c5de2, float:7.013177E-39)
                r13.P(r2)
                r11 = r29
                boolean r2 = r13.O(r11)
                java.lang.Object r3 = r48.y()
                if (r2 != 0) goto L_0x029a
                androidx.compose.runtime.i$a r2 = androidx.compose.runtime.i.f5385a
                java.lang.Object r2 = r2.a()
                if (r3 != r2) goto L_0x02a2
            L_0x029a:
                com.transsion.home.view.filter.popup.a r3 = new com.transsion.home.view.filter.popup.a
                r3.<init>(r11)
                r13.p(r3)
            L_0x02a2:
                r20 = r3
                kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
                r48.K()
                r21 = 7
                r22 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                androidx.compose.ui.f r3 = androidx.compose.foundation.ClickableKt.d(r16, r17, r18, r19, r20, r21, r22)
                r7 = 48
                r8 = 0
                java.lang.String r2 = "open"
                r6 = r48
                androidx.compose.material3.IconKt.a(r1, r2, r3, r4, r6, r7, r8)
                r48.r()
                int r1 = com.tn.lib.widget.R$color.white_10
                long r2 = i0.b.a(r1, r13, r12)
                r10 = 1
                float r9 = (float) r10
                float r4 = o0.i.g(r9)
                r7 = 384(0x180, float:5.38E-43)
                r8 = 9
                r1 = 0
                r5 = 0
                androidx.compose.material.DividerKt.a(r1, r2, r4, r5, r6, r7, r8)
                float r1 = o0.i.g(r40)
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.e(r14, r1)
                androidx.compose.foundation.layout.e0.a(r1, r13, r15)
                r1 = 2
                r2 = 0
                r7 = 1065353216(0x3f800000, float:1.0)
                r8 = 0
                r5 = r31
                r6 = r14
                r16 = r9
                r9 = r1
                r1 = r10
                r10 = r2
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.j.a(r5, r6, r7, r8, r9, r10)
                float r3 = o0.i.g(r38)
                r8 = 0
                r9 = 0
                r10 = 2
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.PaddingKt.g(r2, r3, r9, r10, r8)
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.d(r2, r9, r1, r8)
                r7 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r13.P(r7)
                r6 = r37
                boolean r2 = r13.A(r6)
                r5 = r36
                boolean r3 = r13.O(r5)
                r2 = r2 | r3
                java.lang.Object r3 = r48.y()
                if (r2 != 0) goto L_0x0325
                androidx.compose.runtime.i$a r2 = androidx.compose.runtime.i.f5385a
                java.lang.Object r2 = r2.a()
                if (r3 != r2) goto L_0x032d
            L_0x0325:
                com.transsion.home.view.filter.popup.b r3 = new com.transsion.home.view.filter.popup.b
                r3.<init>(r6, r5)
                r13.p(r3)
            L_0x032d:
                r17 = r3
                kotlin.jvm.functions.Function1 r17 = (kotlin.jvm.functions.Function1) r17
                r48.K()
                r18 = 0
                r19 = 254(0xfe, float:3.56E-43)
                r2 = 0
                r3 = 0
                r4 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r23 = 0
                r41 = r5
                r5 = r20
                r42 = r6
                r6 = r21
                r7 = r22
                r8 = r23
                r9 = r17
                r10 = r48
                r43 = r11
                r11 = r18
                r15 = r12
                r12 = r19
                androidx.compose.foundation.lazy.LazyDslKt.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                int r1 = com.tn.lib.widget.R$color.white_10
                long r2 = i0.b.a(r1, r13, r15)
                float r4 = o0.i.g(r16)
                r7 = 384(0x180, float:5.38E-43)
                r8 = 9
                r1 = 0
                r5 = 0
                r6 = r48
                androidx.compose.material.DividerKt.a(r1, r2, r4, r5, r6, r7, r8)
                float r1 = o0.i.g(r40)
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.e(r14, r1)
                r12 = 6
                androidx.compose.foundation.layout.e0.a(r1, r13, r12)
                float r1 = o0.i.g(r38)
                r2 = 2
                r7 = 0
                r10 = 0
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.PaddingKt.g(r14, r1, r7, r2, r10)
                androidx.compose.foundation.layout.b$d r3 = r30.c()
                androidx.compose.ui.b$c r4 = r26.j()
                androidx.compose.ui.layout.t r3 = androidx.compose.foundation.layout.a0.b(r3, r4, r13, r15)
                int r4 = androidx.compose.runtime.g.a(r13, r15)
                androidx.compose.runtime.s r5 = r48.n()
                androidx.compose.ui.f r1 = androidx.compose.ui.ComposedModifierKt.e(r13, r1)
                kotlin.jvm.functions.Function0 r6 = r27.a()
                androidx.compose.runtime.f r8 = r48.i()
                boolean r8 = r8 instanceof androidx.compose.runtime.f
                if (r8 != 0) goto L_0x03b0
                androidx.compose.runtime.g.b()
            L_0x03b0:
                r48.C()
                boolean r8 = r48.e()
                if (r8 == 0) goto L_0x03bd
                r13.F(r6)
                goto L_0x03c0
            L_0x03bd:
                r48.o()
            L_0x03c0:
                androidx.compose.runtime.i r6 = androidx.compose.runtime.f3.a(r48)
                kotlin.jvm.functions.Function2 r8 = r27.c()
                androidx.compose.runtime.f3.b(r6, r3, r8)
                kotlin.jvm.functions.Function2 r3 = r27.e()
                androidx.compose.runtime.f3.b(r6, r5, r3)
                kotlin.jvm.functions.Function2 r3 = r27.b()
                boolean r5 = r6.e()
                if (r5 != 0) goto L_0x03ea
                java.lang.Object r5 = r6.y()
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r8)
                if (r5 != 0) goto L_0x03f8
            L_0x03ea:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                r6.p(r5)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r6.k(r4, r3)
            L_0x03f8:
                kotlin.jvm.functions.Function2 r3 = r27.d()
                androidx.compose.runtime.f3.b(r6, r1, r3)
                androidx.compose.ui.b$b r1 = r26.f()
                androidx.compose.foundation.layout.b$e r3 = r30.b()
                r4 = 48
                float r11 = (float) r4
                float r4 = o0.i.g(r11)
                androidx.compose.ui.f r4 = androidx.compose.foundation.layout.SizeKt.e(r14, r4)
                float r5 = o0.i.g(r16)
                int r6 = com.tn.lib.widget.R$color.white
                long r8 = i0.b.a(r6, r13, r15)
                r6 = 100
                float r6 = (float) r6
                float r16 = o0.i.g(r6)
                q.f r12 = q.g.c(r16)
                androidx.compose.ui.f r16 = androidx.compose.foundation.BorderKt.e(r4, r5, r8, r12)
                r4 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                r13.P(r4)
                r4 = r42
                boolean r5 = r13.A(r4)
                r12 = r41
                boolean r8 = r13.O(r12)
                r5 = r5 | r8
                java.lang.Object r8 = r48.y()
                if (r5 != 0) goto L_0x044c
                androidx.compose.runtime.i$a r5 = androidx.compose.runtime.i.f5385a
                java.lang.Object r5 = r5.a()
                if (r8 != r5) goto L_0x0454
            L_0x044c:
                com.transsion.home.view.filter.popup.c r8 = new com.transsion.home.view.filter.popup.c
                r8.<init>(r4, r12)
                r13.p(r8)
            L_0x0454:
                r20 = r8
                kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
                r48.K()
                r21 = 7
                r22 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                androidx.compose.ui.f r4 = androidx.compose.foundation.ClickableKt.d(r16, r17, r18, r19, r20, r21, r22)
                r8 = 54
                androidx.compose.ui.layout.t r1 = androidx.compose.foundation.layout.i.a(r3, r1, r13, r8)
                int r3 = androidx.compose.runtime.g.a(r13, r15)
                androidx.compose.runtime.s r5 = r48.n()
                androidx.compose.ui.f r4 = androidx.compose.ui.ComposedModifierKt.e(r13, r4)
                kotlin.jvm.functions.Function0 r9 = r27.a()
                androidx.compose.runtime.f r8 = r48.i()
                boolean r8 = r8 instanceof androidx.compose.runtime.f
                if (r8 != 0) goto L_0x048a
                androidx.compose.runtime.g.b()
            L_0x048a:
                r48.C()
                boolean r8 = r48.e()
                if (r8 == 0) goto L_0x0497
                r13.F(r9)
                goto L_0x049a
            L_0x0497:
                r48.o()
            L_0x049a:
                androidx.compose.runtime.i r8 = androidx.compose.runtime.f3.a(r48)
                kotlin.jvm.functions.Function2 r9 = r27.c()
                androidx.compose.runtime.f3.b(r8, r1, r9)
                kotlin.jvm.functions.Function2 r1 = r27.e()
                androidx.compose.runtime.f3.b(r8, r5, r1)
                kotlin.jvm.functions.Function2 r1 = r27.b()
                boolean r5 = r8.e()
                if (r5 != 0) goto L_0x04c4
                java.lang.Object r5 = r8.y()
                java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r9)
                if (r5 != 0) goto L_0x04d2
            L_0x04c4:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
                r8.p(r5)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r8.k(r3, r1)
            L_0x04d2:
                kotlin.jvm.functions.Function2 r1 = r27.d()
                androidx.compose.runtime.f3.b(r8, r4, r1)
                int r1 = com.transsion.home.R$string.filter_reset
                java.lang.String r1 = i0.h.a(r1, r13, r15)
                long r3 = o0.x.c(r35)
                r29 = r6
                r5 = r3
                androidx.compose.ui.text.font.s r9 = r33.b()
                androidx.compose.ui.text.font.p r8 = r34.e()
                r3 = 54
                int r4 = com.tn.lib.widget.R$color.white
                long r16 = i0.b.a(r4, r13, r15)
                r3 = r16
                r15 = 24
                float r15 = (float) r15
                float r15 = o0.i.g(r15)
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.PaddingKt.g(r14, r15, r7, r2, r10)
                r24 = 0
                r25 = 130960(0x1ff90, float:1.83514E-40)
                r7 = 0
                r15 = 0
                r31 = r11
                r10 = r15
                r15 = 0
                r44 = r12
                r16 = 6
                r12 = r15
                r13 = r15
                r17 = 0
                r45 = r14
                r14 = r17
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r23 = 199728(0x30c30, float:2.79879E-40)
                r22 = r48
                androidx.compose.material3.TextKt.a(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r48.r()
                float r1 = o0.i.g(r40)
                r14 = r45
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.l(r14, r1)
                r15 = r48
                r13 = 6
                androidx.compose.foundation.layout.e0.a(r1, r15, r13)
                androidx.compose.ui.b$b r1 = r26.f()
                androidx.compose.foundation.layout.b$e r2 = r30.b()
                float r3 = o0.i.g(r31)
                androidx.compose.ui.f r20 = androidx.compose.foundation.layout.SizeKt.e(r14, r3)
                r23 = 2
                r24 = 0
                r21 = 1065353216(0x3f800000, float:1.0)
                r22 = 0
                r19 = r32
                androidx.compose.ui.f r3 = androidx.compose.foundation.layout.b0.a(r19, r20, r21, r22, r23, r24)
                int r4 = com.tn.lib.widget.R$color.white
                r7 = 0
                long r4 = i0.b.a(r4, r15, r7)
                float r6 = o0.i.g(r29)
                q.f r6 = q.g.c(r6)
                androidx.compose.ui.f r16 = androidx.compose.foundation.BackgroundKt.a(r3, r4, r6)
                r3 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
                r15.P(r3)
                r3 = r28
                boolean r4 = r15.O(r3)
                r5 = r44
                boolean r6 = r15.O(r5)
                r4 = r4 | r6
                r6 = r43
                boolean r8 = r15.O(r6)
                r4 = r4 | r8
                java.lang.Object r8 = r48.y()
                if (r4 != 0) goto L_0x059b
                androidx.compose.runtime.i$a r4 = androidx.compose.runtime.i.f5385a
                java.lang.Object r4 = r4.a()
                if (r8 != r4) goto L_0x05a3
            L_0x059b:
                com.transsion.home.view.filter.popup.d r8 = new com.transsion.home.view.filter.popup.d
                r8.<init>(r3, r5, r6)
                r15.p(r8)
            L_0x05a3:
                r20 = r8
                kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
                r48.K()
                r21 = 7
                r22 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                androidx.compose.ui.f r3 = androidx.compose.foundation.ClickableKt.d(r16, r17, r18, r19, r20, r21, r22)
                r4 = 54
                androidx.compose.ui.layout.t r1 = androidx.compose.foundation.layout.i.a(r2, r1, r15, r4)
                int r2 = androidx.compose.runtime.g.a(r15, r7)
                androidx.compose.runtime.s r4 = r48.n()
                androidx.compose.ui.f r3 = androidx.compose.ui.ComposedModifierKt.e(r15, r3)
                kotlin.jvm.functions.Function0 r5 = r27.a()
                androidx.compose.runtime.f r6 = r48.i()
                boolean r6 = r6 instanceof androidx.compose.runtime.f
                if (r6 != 0) goto L_0x05d9
                androidx.compose.runtime.g.b()
            L_0x05d9:
                r48.C()
                boolean r6 = r48.e()
                if (r6 == 0) goto L_0x05e6
                r15.F(r5)
                goto L_0x05e9
            L_0x05e6:
                r48.o()
            L_0x05e9:
                androidx.compose.runtime.i r5 = androidx.compose.runtime.f3.a(r48)
                kotlin.jvm.functions.Function2 r6 = r27.c()
                androidx.compose.runtime.f3.b(r5, r1, r6)
                kotlin.jvm.functions.Function2 r1 = r27.e()
                androidx.compose.runtime.f3.b(r5, r4, r1)
                kotlin.jvm.functions.Function2 r1 = r27.b()
                boolean r4 = r5.e()
                if (r4 != 0) goto L_0x0613
                java.lang.Object r4 = r5.y()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
                boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r6)
                if (r4 != 0) goto L_0x0621
            L_0x0613:
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                r5.p(r4)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r5.k(r2, r1)
            L_0x0621:
                kotlin.jvm.functions.Function2 r1 = r27.d()
                androidx.compose.runtime.f3.b(r5, r3, r1)
                int r1 = com.transsion.home.R$string.filter_confirm
                java.lang.String r1 = i0.h.a(r1, r15, r7)
                long r5 = o0.x.c(r35)
                androidx.compose.ui.text.font.s r9 = r33.b()
                androidx.compose.ui.text.font.p r8 = r34.e()
                int r2 = com.tn.lib.widget.R$color.black
                long r3 = i0.b.a(r2, r15, r7)
                r24 = 0
                r25 = 130962(0x1ff92, float:1.83517E-40)
                r2 = 0
                r7 = 0
                r10 = 0
                r12 = 0
                r16 = 0
                r13 = r16
                r16 = 0
                r46 = r14
                r14 = r16
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r23 = 199680(0x30c00, float:2.79811E-40)
                r22 = r48
                androidx.compose.material3.TextKt.a(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r48.r()
                r48.r()
                float r1 = o0.i.g(r40)
                r2 = r46
                androidx.compose.ui.f r1 = androidx.compose.foundation.layout.SizeKt.e(r2, r1)
                r2 = r48
                r3 = 6
                androidx.compose.foundation.layout.e0.a(r1, r2, r3)
                r48.r()
                r48.r()
                boolean r1 = androidx.compose.runtime.k.H()
                if (r1 == 0) goto L_0x068d
                androidx.compose.runtime.k.P()
            L_0x068d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.popup.e.a.e(androidx.compose.runtime.i, int):void");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            e((i) obj, ((Number) obj2).intValue());
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean D(t tVar, t tVar2) {
        boolean z10 = false;
        for (Map.Entry entry : tVar2.entrySet()) {
            if (!Intrinsics.c(tVar.get(entry.getKey()), entry.getValue())) {
                tVar.put(entry.getKey(), entry.getValue());
                z10 = true;
            }
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static final void E(List list, t tVar) {
        f54856c = true;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Item item = (Item) it.next();
            if (item.getRangeVals() != null) {
                tVar.put(item.getFilterType(), PopupFilterView.Companion.a(item.getRangeVals().getMinVal(), item.getRangeVals().getMaxVal()));
            } else if (!item.getFilterValsV2().isEmpty()) {
                tVar.put(item.getFilterType(), item.getFilterValsV2().get(0).getId());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k(Item item, t tVar, i iVar, int i11) {
        int i12;
        i iVar2;
        int i13;
        int i14;
        int i15;
        Item item2 = item;
        t tVar2 = tVar;
        int i16 = i11;
        i g11 = iVar.g(1506355035);
        if ((i16 & 6) == 0) {
            if (g11.A(item2)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i12 = i15 | i16;
        } else {
            i12 = i16;
        }
        if ((i16 & 48) == 0) {
            if (g11.O(tVar2)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i12 |= i14;
        }
        int i17 = i12;
        if ((i17 & 19) != 18 || !g11.h()) {
            if (k.H()) {
                k.Q(1506355035, i17, -1, "com.transsion.home.view.filter.popup.FilterItemView (MultiFilterPopupWindow.kt:280)");
            }
            f.a aVar = f.f5827a;
            androidx.compose.ui.layout.t a11 = androidx.compose.foundation.layout.i.a(androidx.compose.foundation.layout.b.f4485a.d(), androidx.compose.ui.b.f5736a.i(), g11, 0);
            int a12 = g.a(g11, 0);
            s n11 = g11.n();
            f e11 = ComposedModifierKt.e(g11, aVar);
            ComposeUiNode.Companion companion = ComposeUiNode.f6873c1;
            Function0 a13 = companion.a();
            if (!(g11.i() instanceof androidx.compose.runtime.f)) {
                g.b();
            }
            g11.C();
            if (g11.e()) {
                g11.F(a13);
            } else {
                g11.o();
            }
            i a14 = f3.a(g11);
            f3.b(a14, a11, companion.c());
            f3.b(a14, n11, companion.e());
            Function2 b11 = companion.b();
            if (a14.e() || !Intrinsics.c(a14.y(), Integer.valueOf(a12))) {
                a14.p(Integer.valueOf(a12));
                a14.k(Integer.valueOf(a12), b11);
            }
            f3.b(a14, e11, companion.d());
            l lVar = l.f4509a;
            int i18 = 0;
            TextKt.a(item.getTitle(), (f) null, i0.b.a(R$color.white, g11, 0), x.c(16), (n) null, p.f7799b.c(), h.f7774b.b(), 0, (androidx.compose.ui.text.style.i) null, (androidx.compose.ui.text.style.h) null, 0, 0, false, 0, 0, (Function1) null, (d0) null, g11, 199680, 0, 130962);
            if (item.getRangeVals() == null) {
                g11.P(727601012);
                int i19 = (((Configuration) g11.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp - 44) / 2;
                for (List<FilterVal> list : CollectionsKt.a0(item.getFilterValsV2(), 2)) {
                    f i20 = PaddingKt.i(SizeKt.d(f.f5827a, 0.0f, 1, (Object) null), 0.0f, o0.i.g((float) 12), 0.0f, 0.0f, 13, (Object) null);
                    androidx.compose.ui.layout.t b12 = a0.b(androidx.compose.foundation.layout.b.f4485a.c(), androidx.compose.ui.b.f5736a.j(), g11, i18);
                    int a15 = g.a(g11, i18);
                    s n12 = g11.n();
                    f e12 = ComposedModifierKt.e(g11, i20);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.f6873c1;
                    Function0 a16 = companion2.a();
                    if (!(g11.i() instanceof androidx.compose.runtime.f)) {
                        g.b();
                    }
                    g11.C();
                    if (g11.e()) {
                        g11.F(a16);
                    } else {
                        g11.o();
                    }
                    i a17 = f3.a(g11);
                    f3.b(a17, b12, companion2.c());
                    f3.b(a17, n12, companion2.e());
                    Function2 b13 = companion2.b();
                    if (a17.e() || !Intrinsics.c(a17.y(), Integer.valueOf(a15))) {
                        a17.p(Integer.valueOf(a15));
                        a17.k(Integer.valueOf(a15), b13);
                    }
                    f3.b(a17, e12, companion2.d());
                    androidx.compose.foundation.layout.d0 d0Var = androidx.compose.foundation.layout.d0.f4498a;
                    g11.P(-1743407500);
                    for (FilterVal filterVal : list) {
                        f.a aVar2 = f.f5827a;
                        int i21 = i19;
                        int i22 = i17;
                        int i23 = i18;
                        i iVar3 = g11;
                        m(item, filterVal, tVar, SizeKt.l(aVar2, o0.i.g((float) i19)), g11, (i17 & 14) | ((i17 << 3) & 896));
                        iVar3.P(-1743402035);
                        if (!Intrinsics.c(filterVal, CollectionsKt.u0(list))) {
                            i13 = 0;
                            e0.a(b0.a(d0Var, aVar2, 1.0f, false, 2, (Object) null), iVar3, 0);
                        } else {
                            i13 = 0;
                        }
                        iVar3.K();
                        i18 = i13;
                        g11 = iVar3;
                        i19 = i21;
                        i17 = i22;
                    }
                    int i24 = i17;
                    int i25 = i18;
                    int i26 = i19;
                    i iVar4 = g11;
                    iVar4.K();
                    iVar4.r();
                    i19 = i26;
                }
                iVar2 = g11;
                iVar2.K();
            } else {
                iVar2 = g11;
                iVar2.P(728374648);
                u(item2, tVar2, iVar2, i17 & 126);
                iVar2.K();
            }
            e0.a(SizeKt.e(f.f5827a, o0.i.g((float) 32)), iVar2, 6);
            iVar2.r();
            if (k.H()) {
                k.P();
            }
        } else {
            g11.G();
            iVar2 = g11;
        }
        g2 j11 = iVar2.j();
        if (j11 != null) {
            j11.a(new ul.e(item2, tVar2, i16));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit l(Item item, t tVar, int i11, i iVar, int i12) {
        k(item, tVar, iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v0, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final void m(com.transsion.home.bean.Item r31, com.transsion.home.bean.FilterVal r32, androidx.compose.runtime.snapshots.t r33, androidx.compose.ui.f r34, androidx.compose.runtime.i r35, int r36) {
        /*
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r36
            r0 = 973616320(0x3a0834c0, float:5.1958486E-4)
            r6 = r35
            androidx.compose.runtime.i r15 = r6.g(r0)
            r6 = r5 & 6
            if (r6 != 0) goto L_0x0022
            boolean r6 = r15.A(r1)
            if (r6 == 0) goto L_0x001f
            r6 = 4
            goto L_0x0020
        L_0x001f:
            r6 = 2
        L_0x0020:
            r6 = r6 | r5
            goto L_0x0023
        L_0x0022:
            r6 = r5
        L_0x0023:
            r7 = r5 & 48
            r8 = 32
            if (r7 != 0) goto L_0x0034
            boolean r7 = r15.O(r2)
            if (r7 == 0) goto L_0x0031
            r7 = r8
            goto L_0x0033
        L_0x0031:
            r7 = 16
        L_0x0033:
            r6 = r6 | r7
        L_0x0034:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L_0x0044
            boolean r7 = r15.O(r3)
            if (r7 == 0) goto L_0x0041
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0043
        L_0x0041:
            r7 = 128(0x80, float:1.8E-43)
        L_0x0043:
            r6 = r6 | r7
        L_0x0044:
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L_0x0054
            boolean r7 = r15.O(r4)
            if (r7 == 0) goto L_0x0051
            r7 = 2048(0x800, float:2.87E-42)
            goto L_0x0053
        L_0x0051:
            r7 = 1024(0x400, float:1.435E-42)
        L_0x0053:
            r6 = r6 | r7
        L_0x0054:
            r7 = r6 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r7 != r10) goto L_0x0067
            boolean r7 = r15.h()
            if (r7 != 0) goto L_0x0061
            goto L_0x0067
        L_0x0061:
            r15.G()
            r0 = r15
            goto L_0x01ef
        L_0x0067:
            boolean r7 = androidx.compose.runtime.k.H()
            if (r7 == 0) goto L_0x0073
            r7 = -1
            java.lang.String r10 = "com.transsion.home.view.filter.popup.GridItem (MultiFilterPopupWindow.kt:323)"
            androidx.compose.runtime.k.Q(r0, r6, r7, r10)
        L_0x0073:
            java.lang.String r0 = r31.getFilterType()
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r7 = r32.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r7)
            r7 = 0
            if (r0 == 0) goto L_0x009c
            r0 = 1089913522(0x40f6c2b2, float:7.7112665)
            r15.P(r0)
            int r0 = com.tn.lib.widget.R$color.white
            long r10 = i0.b.a(r0, r15, r7)
            int r0 = com.transsion.wrapperad.R$color.white_40
            long r12 = i0.b.a(r0, r15, r7)
            r15.K()
            goto L_0x00b1
        L_0x009c:
            r0 = 1090061733(0x40f905a5, float:7.781939)
            r15.P(r0)
            int r0 = com.tn.lib.widget.R$color.text_03
            long r10 = i0.b.a(r0, r15, r7)
            int r0 = com.tn.lib.widget.R$color.transparent
            long r12 = i0.b.a(r0, r15, r7)
            r15.K()
        L_0x00b1:
            androidx.compose.ui.b$a r0 = androidx.compose.ui.b.f5736a
            androidx.compose.ui.b r0 = r0.d()
            float r14 = (float) r8
            float r14 = o0.i.g(r14)
            androidx.compose.ui.f r14 = androidx.compose.foundation.layout.SizeKt.e(r4, r14)
            r7 = 1
            float r8 = (float) r7
            float r8 = o0.i.g(r8)
            r7 = 100
            float r7 = (float) r7
            float r18 = o0.i.g(r7)
            q.f r9 = q.g.c(r18)
            androidx.compose.ui.f r8 = androidx.compose.foundation.BorderKt.e(r14, r8, r10, r9)
            float r7 = o0.i.g(r7)
            q.f r7 = q.g.c(r7)
            androidx.compose.ui.f r20 = androidx.compose.foundation.BackgroundKt.a(r8, r12, r7)
            r7 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r15.P(r7)
            r7 = r6 & 896(0x380, float:1.256E-42)
            r8 = 256(0x100, float:3.59E-43)
            if (r7 != r8) goto L_0x00ef
            r7 = 1
            goto L_0x00f0
        L_0x00ef:
            r7 = 0
        L_0x00f0:
            boolean r8 = r15.A(r1)
            r7 = r7 | r8
            r6 = r6 & 112(0x70, float:1.57E-43)
            r8 = 32
            if (r6 != r8) goto L_0x00fe
            r17 = 1
            goto L_0x0100
        L_0x00fe:
            r17 = 0
        L_0x0100:
            r6 = r7 | r17
            java.lang.Object r7 = r15.y()
            if (r6 != 0) goto L_0x0110
            androidx.compose.runtime.i$a r6 = androidx.compose.runtime.i.f5385a
            java.lang.Object r6 = r6.a()
            if (r7 != r6) goto L_0x0118
        L_0x0110:
            ul.i r7 = new ul.i
            r7.<init>(r3, r1, r2)
            r15.p(r7)
        L_0x0118:
            r24 = r7
            kotlin.jvm.functions.Function0 r24 = (kotlin.jvm.functions.Function0) r24
            r15.K()
            r25 = 7
            r26 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            androidx.compose.ui.f r6 = androidx.compose.foundation.ClickableKt.d(r20, r21, r22, r23, r24, r25, r26)
            r7 = 0
            androidx.compose.ui.layout.t r0 = androidx.compose.foundation.layout.BoxKt.h(r0, r7)
            int r8 = androidx.compose.runtime.g.a(r15, r7)
            androidx.compose.runtime.s r7 = r15.n()
            androidx.compose.ui.f r6 = androidx.compose.ui.ComposedModifierKt.e(r15, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.f6873c1
            kotlin.jvm.functions.Function0 r10 = r9.a()
            androidx.compose.runtime.f r11 = r15.i()
            boolean r11 = r11 instanceof androidx.compose.runtime.f
            if (r11 != 0) goto L_0x014f
            androidx.compose.runtime.g.b()
        L_0x014f:
            r15.C()
            boolean r11 = r15.e()
            if (r11 == 0) goto L_0x015c
            r15.F(r10)
            goto L_0x015f
        L_0x015c:
            r15.o()
        L_0x015f:
            androidx.compose.runtime.i r10 = androidx.compose.runtime.f3.a(r15)
            kotlin.jvm.functions.Function2 r11 = r9.c()
            androidx.compose.runtime.f3.b(r10, r0, r11)
            kotlin.jvm.functions.Function2 r0 = r9.e()
            androidx.compose.runtime.f3.b(r10, r7, r0)
            kotlin.jvm.functions.Function2 r0 = r9.b()
            boolean r7 = r10.e()
            if (r7 != 0) goto L_0x0189
            java.lang.Object r7 = r10.y()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r11)
            if (r7 != 0) goto L_0x0197
        L_0x0189:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            r10.p(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            r10.k(r7, r0)
        L_0x0197:
            kotlin.jvm.functions.Function2 r0 = r9.d()
            androidx.compose.runtime.f3.b(r10, r6, r0)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.f4393a
            java.lang.String r6 = r32.getName()
            r0 = 14
            long r10 = o0.x.c(r0)
            androidx.compose.ui.text.font.h$a r0 = androidx.compose.ui.text.font.h.f7774b
            androidx.compose.ui.text.font.s r14 = r0.b()
            androidx.compose.ui.text.font.p$a r0 = androidx.compose.ui.text.font.p.f7799b
            androidx.compose.ui.text.font.p r13 = r0.c()
            int r0 = com.tn.lib.widget.R$color.white
            r7 = 0
            long r8 = i0.b.a(r0, r15, r7)
            r29 = 0
            r30 = 130962(0x1ff92, float:1.83517E-40)
            r7 = 0
            r12 = 0
            r16 = 0
            r0 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 199680(0x30c00, float:2.79811E-40)
            r27 = r0
            androidx.compose.material3.TextKt.a(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r0.r()
            boolean r6 = androidx.compose.runtime.k.H()
            if (r6 == 0) goto L_0x01ef
            androidx.compose.runtime.k.P()
        L_0x01ef:
            androidx.compose.runtime.g2 r6 = r0.j()
            if (r6 == 0) goto L_0x0208
            ul.j r7 = new ul.j
            r0 = r7
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r36
            r0.<init>(r1, r2, r3, r4, r5)
            r6.a(r7)
        L_0x0208:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.popup.e.m(com.transsion.home.bean.Item, com.transsion.home.bean.FilterVal, androidx.compose.runtime.snapshots.t, androidx.compose.ui.f, androidx.compose.runtime.i, int):void");
    }

    /* access modifiers changed from: private */
    public static final Unit n(t tVar, Item item, FilterVal filterVal) {
        tVar.put(item.getFilterType(), filterVal.getId());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o(Item item, FilterVal filterVal, t tVar, f fVar, int i11, i iVar, int i12) {
        m(item, filterVal, tVar, fVar, iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void p(java.util.List r24, androidx.compose.runtime.snapshots.t r25, kotlin.jvm.functions.Function1 r26, androidx.compose.runtime.i r27, int r28) {
        /*
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r28
            java.lang.String r0 = "filterItems"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            java.lang.String r0 = "selectItems"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "dismiss"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            r0 = 1096788014(0x415fa82e, float:13.9785595)
            r1 = r27
            androidx.compose.runtime.i r13 = r1.g(r0)
            r1 = r12 & 6
            if (r1 != 0) goto L_0x002f
            boolean r1 = r13.A(r9)
            if (r1 == 0) goto L_0x002c
            r1 = 4
            goto L_0x002d
        L_0x002c:
            r1 = 2
        L_0x002d:
            r1 = r1 | r12
            goto L_0x0030
        L_0x002f:
            r1 = r12
        L_0x0030:
            r2 = r12 & 48
            if (r2 != 0) goto L_0x0040
            boolean r2 = r13.O(r10)
            if (r2 == 0) goto L_0x003d
            r2 = 32
            goto L_0x003f
        L_0x003d:
            r2 = 16
        L_0x003f:
            r1 = r1 | r2
        L_0x0040:
            r2 = r12 & 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L_0x0051
            boolean r2 = r13.A(r11)
            if (r2 == 0) goto L_0x004e
            r2 = r5
            goto L_0x0050
        L_0x004e:
            r2 = 128(0x80, float:1.8E-43)
        L_0x0050:
            r1 = r1 | r2
        L_0x0051:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r2 != r6) goto L_0x0063
            boolean r2 = r13.h()
            if (r2 != 0) goto L_0x005e
            goto L_0x0063
        L_0x005e:
            r13.G()
            goto L_0x0231
        L_0x0063:
            boolean r2 = androidx.compose.runtime.k.H()
            if (r2 == 0) goto L_0x006f
            r2 = -1
            java.lang.String r6 = "com.transsion.home.view.filter.popup.MultiFilterPopup (MultiFilterPopupWindow.kt:66)"
            androidx.compose.runtime.k.Q(r0, r1, r2, r6)
        L_0x006f:
            r0 = 0
            r2 = 0
            r14 = 1
            com.google.accompanist.systemuicontroller.c r6 = com.google.accompanist.systemuicontroller.SystemUiControllerKt.e(r0, r13, r2, r14)
            int r7 = com.tn.lib.widget.R$color.black_80
            long r7 = i0.b.a(r7, r13, r2)
            android.os.Handler r15 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r15.<init>(r0)
            r0 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r13.P(r0)
            boolean r16 = r13.O(r6)
            boolean r17 = r13.d(r7)
            r16 = r16 | r17
            java.lang.Object r14 = r13.y()
            if (r16 != 0) goto L_0x00a3
            androidx.compose.runtime.i$a r16 = androidx.compose.runtime.i.f5385a
            java.lang.Object r2 = r16.a()
            if (r14 != r2) goto L_0x00ab
        L_0x00a3:
            ul.a r14 = new ul.a
            r14.<init>(r6, r7)
            r13.p(r14)
        L_0x00ab:
            java.lang.Runnable r14 = (java.lang.Runnable) r14
            r13.K()
            r3 = 100
            r15.postDelayed(r14, r3)
            r13.P(r0)
            boolean r0 = r13.O(r6)
            r1 = r1 & 896(0x380, float:1.256E-42)
            if (r1 != r5) goto L_0x00c2
            r1 = 1
            goto L_0x00c3
        L_0x00c2:
            r1 = 0
        L_0x00c3:
            r0 = r0 | r1
            java.lang.Object r1 = r13.y()
            if (r0 != 0) goto L_0x00d2
            androidx.compose.runtime.i$a r0 = androidx.compose.runtime.i.f5385a
            java.lang.Object r0 = r0.a()
            if (r1 != r0) goto L_0x00da
        L_0x00d2:
            ul.b r1 = new ul.b
            r1.<init>(r6, r11)
            r13.p(r1)
        L_0x00da:
            r14 = r1
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r13.K()
            androidx.compose.runtime.snapshots.t r6 = new androidx.compose.runtime.snapshots.t
            r6.<init>()
            r6.putAll(r10)
            androidx.compose.runtime.s1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.g()
            java.lang.Object r0 = r13.l(r0)
            android.content.Context r0 = (android.content.Context) r0
            androidx.compose.runtime.s1 r1 = androidx.compose.ui.platform.CompositionLocalsKt.c()
            java.lang.Object r1 = r13.l(r1)
            o0.e r1 = (o0.e) r1
            boolean r3 = r0 instanceof android.app.Activity
            if (r3 == 0) goto L_0x0104
            r3 = r0
            android.app.Activity r3 = (android.app.Activity) r3
            goto L_0x0105
        L_0x0104:
            r3 = 0
        L_0x0105:
            if (r3 == 0) goto L_0x0118
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L_0x0118
            android.view.View r3 = r3.getDecorView()
            if (r3 == 0) goto L_0x0118
            androidx.core.view.WindowInsetsCompat r3 = androidx.core.view.ViewCompat.getRootWindowInsets(r3)
            goto L_0x0119
        L_0x0118:
            r3 = 0
        L_0x0119:
            r4 = 5004770(0x4c5de2, float:7.013177E-39)
            r13.P(r4)
            boolean r5 = r13.O(r0)
            java.lang.Object r15 = r13.y()
            if (r5 != 0) goto L_0x0131
            androidx.compose.runtime.i$a r5 = androidx.compose.runtime.i.f5385a
            java.lang.Object r5 = r5.a()
            if (r15 != r5) goto L_0x01b8
        L_0x0131:
            int r5 = android.os.Build.VERSION.SDK_INT
            r15 = 35
            if (r5 < r15) goto L_0x019e
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r5 = "dimen"
            java.lang.String r15 = "android"
            java.lang.String r2 = "status_bar_height"
            int r2 = r0.getIdentifier(r2, r5, r15)
            if (r2 <= 0) goto L_0x014c
            int r0 = r0.getDimensionPixelSize(r2)
            goto L_0x014d
        L_0x014c:
            r0 = 0
        L_0x014d:
            if (r3 == 0) goto L_0x015c
            int r2 = androidx.core.view.WindowInsetsCompat.Type.statusBars()
            z0.c r2 = r3.getInsets(r2)
            if (r2 == 0) goto L_0x015c
            int r2 = r2.f21404b
            goto L_0x015d
        L_0x015c:
            r2 = 0
        L_0x015d:
            int r0 = java.lang.Math.max(r0, r2)
            if (r3 == 0) goto L_0x0172
            int r2 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            z0.c r2 = r3.getInsets(r2)
            if (r2 == 0) goto L_0x0172
            int r2 = r2.f21406d
        L_0x016f:
            r3 = 16
            goto L_0x0174
        L_0x0172:
            r2 = 0
            goto L_0x016f
        L_0x0174:
            float r3 = (float) r3
            float r5 = r1.getDensity()
            float r3 = r3 * r5
            int r3 = (int) r3
            if (r2 <= 0) goto L_0x017f
            int r2 = r2 + r3
            goto L_0x0188
        L_0x017f:
            r2 = 32
            float r2 = (float) r2
            float r3 = r1.getDensity()
            float r2 = r2 * r3
            int r2 = (int) r2
        L_0x0188:
            float r0 = r1.x0(r0)
            o0.i r0 = o0.i.d(r0)
            float r1 = r1.x0(r2)
            o0.i r1 = o0.i.d(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.a(r0, r1)
        L_0x019c:
            r15 = r0
            goto L_0x01b5
        L_0x019e:
            r0 = 0
            float r0 = (float) r0
            float r1 = o0.i.g(r0)
            o0.i r1 = o0.i.d(r1)
            float r0 = o0.i.g(r0)
            o0.i r0 = o0.i.d(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.a(r1, r0)
            goto L_0x019c
        L_0x01b5:
            r13.p(r15)
        L_0x01b8:
            kotlin.Pair r15 = (kotlin.Pair) r15
            r13.K()
            java.lang.Object r0 = r15.component1()
            o0.i r0 = (o0.i) r0
            float r3 = r0.l()
            java.lang.Object r0 = r15.component2()
            o0.i r0 = (o0.i) r0
            float r5 = r0.l()
            r13.P(r4)
            boolean r0 = r13.O(r14)
            java.lang.Object r1 = r13.y()
            if (r0 != 0) goto L_0x01e6
            androidx.compose.runtime.i$a r0 = androidx.compose.runtime.i.f5385a
            java.lang.Object r0 = r0.a()
            if (r1 != r0) goto L_0x01ee
        L_0x01e6:
            ul.c r1 = new ul.c
            r1.<init>(r14)
            r13.p(r1)
        L_0x01ee:
            r15 = r1
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            r13.K()
            androidx.compose.ui.window.c r16 = new androidx.compose.ui.window.c
            r22 = 3
            r23 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r18 = r16
            r18.<init>((boolean) r19, (boolean) r20, (boolean) r21, (int) r22, (kotlin.jvm.internal.DefaultConstructorMarker) r23)
            com.transsion.home.view.filter.popup.e$a r4 = new com.transsion.home.view.filter.popup.e$a
            r0 = r4
            r1 = r7
            r8 = r4
            r4 = r5
            r5 = r24
            r7 = r14
            r14 = r8
            r8 = r25
            r0.<init>(r1, r3, r4, r5, r6, r7, r8)
            r0 = 54
            r1 = -1419240635(0xffffffffab681b45, float:-8.24608E-13)
            r2 = 1
            androidx.compose.runtime.internal.a r3 = androidx.compose.runtime.internal.b.d(r1, r2, r14, r13, r0)
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            r1 = r15
            r2 = r16
            r4 = r13
            androidx.compose.ui.window.AndroidDialog_androidKt.a(r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.k.H()
            if (r0 == 0) goto L_0x0231
            androidx.compose.runtime.k.P()
        L_0x0231:
            androidx.compose.runtime.g2 r0 = r13.j()
            if (r0 == 0) goto L_0x023f
            ul.d r1 = new ul.d
            r1.<init>(r9, r10, r11, r12)
            r0.a(r1)
        L_0x023f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.popup.e.p(java.util.List, androidx.compose.runtime.snapshots.t, kotlin.jvm.functions.Function1, androidx.compose.runtime.i, int):void");
    }

    /* access modifiers changed from: private */
    public static final void q(c cVar, long j11) {
        com.google.accompanist.systemuicontroller.b.b(cVar, j11, false, false, (Function1) null, 14, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit r(c cVar, Function1 function1, boolean z10) {
        com.google.accompanist.systemuicontroller.b.b(cVar, u1.f6307b.d(), false, false, (Function1) null, 14, (Object) null);
        function1.invoke(Boolean.valueOf(z10));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t(List list, t tVar, Function1 function1, int i11, i iVar, int i12) {
        p(list, tVar, function1, iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final void u(com.transsion.home.bean.Item r41, androidx.compose.runtime.snapshots.t r42, androidx.compose.runtime.i r43, int r44) {
        /*
            r0 = r41
            r1 = r42
            r2 = r44
            r3 = -945657323(0xffffffffc7a26a15, float:-83156.164)
            r4 = r43
            androidx.compose.runtime.i r15 = r4.g(r3)
            r4 = r2 & 6
            r5 = 2
            if (r4 != 0) goto L_0x001f
            boolean r4 = r15.A(r0)
            if (r4 == 0) goto L_0x001c
            r4 = 4
            goto L_0x001d
        L_0x001c:
            r4 = r5
        L_0x001d:
            r4 = r4 | r2
            goto L_0x0020
        L_0x001f:
            r4 = r2
        L_0x0020:
            r6 = r2 & 48
            if (r6 != 0) goto L_0x0030
            boolean r6 = r15.O(r1)
            if (r6 == 0) goto L_0x002d
            r6 = 32
            goto L_0x002f
        L_0x002d:
            r6 = 16
        L_0x002f:
            r4 = r4 | r6
        L_0x0030:
            r12 = r4
            r4 = r12 & 19
            r6 = 18
            if (r4 != r6) goto L_0x0045
            boolean r4 = r15.h()
            if (r4 != 0) goto L_0x003e
            goto L_0x0045
        L_0x003e:
            r15.G()
            r29 = r15
            goto L_0x037b
        L_0x0045:
            boolean r4 = androidx.compose.runtime.k.H()
            if (r4 == 0) goto L_0x0051
            r4 = -1
            java.lang.String r6 = "com.transsion.home.view.filter.popup.StepRangeSlider (MultiFilterPopupWindow.kt:375)"
            androidx.compose.runtime.k.Q(r3, r12, r4, r6)
        L_0x0051:
            com.transsion.home.bean.RangeValue r3 = r41.getRangeVals()
            kotlin.jvm.internal.Intrinsics.e(r3)
            float r4 = r3.getMinVal()
            float r6 = r3.getMaxVal()
            java.lang.String r7 = r41.getFilterType()
            java.lang.Object r7 = r1.get(r7)
            r16 = r7
            java.lang.String r16 = (java.lang.String) r16
            r7 = 0
            if (r16 == 0) goto L_0x0082
            java.lang.String r8 = ","
            java.lang.String[] r17 = new java.lang.String[]{r8}
            r20 = 6
            r21 = 0
            r18 = 0
            r19 = 0
            java.util.List r8 = kotlin.text.StringsKt.S0(r16, r17, r18, r19, r20, r21)
            goto L_0x0083
        L_0x0082:
            r8 = r7
        L_0x0083:
            r13 = 0
            if (r8 == 0) goto L_0x008b
            int r9 = r8.size()
            goto L_0x008c
        L_0x008b:
            r9 = r13
        L_0x008c:
            r14 = 1
            if (r9 < r5) goto L_0x00c1
            if (r8 == 0) goto L_0x00a4
            java.lang.Object r4 = r8.get(r13)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x00a4
            java.lang.Float r4 = kotlin.text.StringsKt.t(r4)
            if (r4 == 0) goto L_0x00a4
            float r4 = r4.floatValue()
            goto L_0x00a8
        L_0x00a4:
            float r4 = r3.getMinVal()
        L_0x00a8:
            if (r8 == 0) goto L_0x00bd
            java.lang.Object r6 = r8.get(r14)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x00bd
            java.lang.Float r6 = kotlin.text.StringsKt.t(r6)
            if (r6 == 0) goto L_0x00bd
            float r6 = r6.floatValue()
            goto L_0x00c1
        L_0x00bd:
            float r6 = r3.getMaxVal()
        L_0x00c1:
            r8 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r15.P(r8)
            java.lang.Object r8 = r15.y()
            androidx.compose.runtime.i$a r29 = androidx.compose.runtime.i.f5385a
            java.lang.Object r9 = r29.a()
            if (r8 != r9) goto L_0x00de
            kotlin.ranges.ClosedFloatingPointRange r8 = kotlin.ranges.RangesKt.b(r4, r6)
            androidx.compose.runtime.i1 r8 = androidx.compose.runtime.u2.c(r8, r7, r5, r7)
            r15.p(r8)
        L_0x00de:
            r7 = r8
            androidx.compose.runtime.i1 r7 = (androidx.compose.runtime.i1) r7
            r15.K()
            boolean r5 = f54856c
            if (r5 == 0) goto L_0x00f1
            kotlin.ranges.ClosedFloatingPointRange r4 = kotlin.ranges.RangesKt.b(r4, r6)
            w(r7, r4)
            f54856c = r13
        L_0x00f1:
            androidx.compose.ui.f$a r8 = androidx.compose.ui.f.f5827a
            androidx.compose.foundation.layout.b r30 = androidx.compose.foundation.layout.b.f4485a
            androidx.compose.foundation.layout.b$k r4 = r30.d()
            androidx.compose.ui.b$a r31 = androidx.compose.ui.b.f5736a
            androidx.compose.ui.b$b r5 = r31.i()
            androidx.compose.ui.layout.t r4 = androidx.compose.foundation.layout.i.a(r4, r5, r15, r13)
            int r5 = androidx.compose.runtime.g.a(r15, r13)
            androidx.compose.runtime.s r6 = r15.n()
            androidx.compose.ui.f r9 = androidx.compose.ui.ComposedModifierKt.e(r15, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r32 = androidx.compose.ui.node.ComposeUiNode.f6873c1
            kotlin.jvm.functions.Function0 r10 = r32.a()
            androidx.compose.runtime.f r11 = r15.i()
            boolean r11 = r11 instanceof androidx.compose.runtime.f
            if (r11 != 0) goto L_0x0120
            androidx.compose.runtime.g.b()
        L_0x0120:
            r15.C()
            boolean r11 = r15.e()
            if (r11 == 0) goto L_0x012d
            r15.F(r10)
            goto L_0x0130
        L_0x012d:
            r15.o()
        L_0x0130:
            androidx.compose.runtime.i r10 = androidx.compose.runtime.f3.a(r15)
            kotlin.jvm.functions.Function2 r11 = r32.c()
            androidx.compose.runtime.f3.b(r10, r4, r11)
            kotlin.jvm.functions.Function2 r4 = r32.e()
            androidx.compose.runtime.f3.b(r10, r6, r4)
            kotlin.jvm.functions.Function2 r4 = r32.b()
            boolean r6 = r10.e()
            if (r6 != 0) goto L_0x015a
            java.lang.Object r6 = r10.y()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r11)
            if (r6 != 0) goto L_0x0168
        L_0x015a:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r10.p(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r10.k(r5, r4)
        L_0x0168:
            kotlin.jvm.functions.Function2 r4 = r32.d()
            androidx.compose.runtime.f3.b(r10, r9, r4)
            androidx.compose.foundation.layout.l r4 = androidx.compose.foundation.layout.l.f4509a
            kotlin.ranges.ClosedFloatingPointRange r4 = v(r7)
            java.lang.Comparable r4 = r4.j()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r33 = kotlin.math.MathKt.d(r4)
            kotlin.ranges.ClosedFloatingPointRange r4 = v(r7)
            java.lang.Comparable r4 = r4.e()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r34 = kotlin.math.MathKt.d(r4)
            kotlin.ranges.ClosedFloatingPointRange r35 = v(r7)
            float r4 = r3.getMinVal()
            float r5 = r3.getMaxVal()
            kotlin.ranges.ClosedFloatingPointRange r36 = kotlin.ranges.RangesKt.b(r4, r5)
            float r3 = r3.getMaxVal()
            int r3 = (int) r3
            int r3 = r3 - r14
            androidx.compose.material.k r4 = androidx.compose.material.k.f5067a
            int r5 = com.tn.lib.widget.R$color.white
            long r5 = i0.b.a(r5, r15, r13)
            int r9 = com.tn.lib.widget.R$color.white
            long r9 = i0.b.a(r9, r15, r13)
            int r11 = com.tn.lib.widget.R$color.white_40
            long r16 = i0.b.a(r11, r15, r13)
            r11 = r13
            r37 = r14
            r13 = r16
            r16 = r7
            int r7 = com.tn.lib.widget.R$color.transparent
            long r17 = i0.b.a(r7, r15, r11)
            int r7 = com.tn.lib.widget.R$color.transparent
            long r19 = i0.b.a(r7, r15, r11)
            int r27 = androidx.compose.material.k.f5068b
            r28 = 810(0x32a, float:1.135E-42)
            r21 = 0
            r39 = r8
            r38 = r16
            r7 = r21
            r40 = r12
            r11 = r21
            r43 = r15
            r15 = r21
            r23 = 0
            r26 = 0
            r25 = r43
            androidx.compose.material.j r11 = r4.a(r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r26, r27, r28)
            r4 = 5004770(0x4c5de2, float:7.013177E-39)
            r15 = r43
            r15.P(r4)
            java.lang.Object r4 = r15.y()
            java.lang.Object r5 = r29.a()
            if (r4 != r5) goto L_0x020d
            ul.f r4 = new ul.f
            r8 = r38
            r4.<init>(r8)
            r15.p(r4)
            goto L_0x020f
        L_0x020d:
            r8 = r38
        L_0x020f:
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r15.K()
            r4 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r15.P(r4)
            r4 = r40 & 112(0x70, float:1.57E-43)
            r6 = 32
            if (r4 != r6) goto L_0x0224
            r13 = r37
            goto L_0x0225
        L_0x0224:
            r13 = 0
        L_0x0225:
            boolean r4 = r15.A(r0)
            r4 = r4 | r13
            java.lang.Object r6 = r15.y()
            if (r4 != 0) goto L_0x0236
            java.lang.Object r4 = r29.a()
            if (r6 != r4) goto L_0x023e
        L_0x0236:
            ul.g r6 = new ul.g
            r6.<init>(r1, r0, r8)
            r15.p(r6)
        L_0x023e:
            r10 = r6
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r15.K()
            r13 = 48
            r14 = 12
            r6 = 0
            r7 = 0
            r4 = r35
            r8 = r36
            r9 = r3
            r12 = r15
            androidx.compose.material.SliderKt.b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            androidx.compose.foundation.layout.b$d r3 = r30.c()
            androidx.compose.ui.b$c r4 = r31.j()
            r13 = 0
            androidx.compose.ui.layout.t r3 = androidx.compose.foundation.layout.a0.b(r3, r4, r15, r13)
            int r4 = androidx.compose.runtime.g.a(r15, r13)
            androidx.compose.runtime.s r5 = r15.n()
            r14 = r39
            androidx.compose.ui.f r6 = androidx.compose.ui.ComposedModifierKt.e(r15, r14)
            kotlin.jvm.functions.Function0 r7 = r32.a()
            androidx.compose.runtime.f r8 = r15.i()
            boolean r8 = r8 instanceof androidx.compose.runtime.f
            if (r8 != 0) goto L_0x027d
            androidx.compose.runtime.g.b()
        L_0x027d:
            r15.C()
            boolean r8 = r15.e()
            if (r8 == 0) goto L_0x028a
            r15.F(r7)
            goto L_0x028d
        L_0x028a:
            r15.o()
        L_0x028d:
            androidx.compose.runtime.i r7 = androidx.compose.runtime.f3.a(r15)
            kotlin.jvm.functions.Function2 r8 = r32.c()
            androidx.compose.runtime.f3.b(r7, r3, r8)
            kotlin.jvm.functions.Function2 r3 = r32.e()
            androidx.compose.runtime.f3.b(r7, r5, r3)
            kotlin.jvm.functions.Function2 r3 = r32.b()
            boolean r5 = r7.e()
            if (r5 != 0) goto L_0x02b7
            java.lang.Object r5 = r7.y()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r8)
            if (r5 != 0) goto L_0x02c5
        L_0x02b7:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r7.p(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7.k(r4, r3)
        L_0x02c5:
            kotlin.jvm.functions.Function2 r3 = r32.d()
            androidx.compose.runtime.f3.b(r7, r6, r3)
            androidx.compose.foundation.layout.d0 r3 = androidx.compose.foundation.layout.d0.f4498a
            java.lang.String r4 = java.lang.String.valueOf(r33)
            r29 = 12
            long r8 = o0.x.c(r29)
            androidx.compose.ui.text.font.h$a r30 = androidx.compose.ui.text.font.h.f7774b
            androidx.compose.ui.text.font.s r12 = r30.b()
            androidx.compose.ui.text.font.p$a r31 = androidx.compose.ui.text.font.p.f7799b
            androidx.compose.ui.text.font.p r11 = r31.e()
            int r5 = com.tn.lib.widget.R$color.white
            long r6 = i0.b.a(r5, r15, r13)
            r5 = 5
            float r5 = (float) r5
            float r17 = o0.i.g(r5)
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r16 = r14
            androidx.compose.ui.f r5 = androidx.compose.foundation.layout.PaddingKt.i(r16, r17, r18, r19, r20, r21, r22)
            r27 = 0
            r28 = 130960(0x1ff90, float:1.83514E-40)
            r10 = 0
            r16 = 0
            r32 = r14
            r13 = r16
            r16 = 0
            r43 = r15
            r15 = r16
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 199728(0x30c30, float:2.79879E-40)
            r25 = r43
            androidx.compose.material3.TextKt.a(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r20 = 2
            r21 = 0
            r18 = 1065353216(0x3f800000, float:1.0)
            r16 = r3
            r17 = r32
            androidx.compose.ui.f r3 = androidx.compose.foundation.layout.b0.a(r16, r17, r18, r19, r20, r21)
            r15 = r43
            r5 = 0
            androidx.compose.foundation.layout.e0.a(r3, r15, r5)
            java.lang.String r4 = java.lang.String.valueOf(r34)
            long r8 = o0.x.c(r29)
            androidx.compose.ui.text.font.s r12 = r30.b()
            androidx.compose.ui.text.font.p r11 = r31.e()
            int r3 = com.tn.lib.widget.R$color.white
            long r6 = i0.b.a(r3, r15, r5)
            r28 = 130962(0x1ff92, float:1.83517E-40)
            r5 = 0
            r13 = 0
            r3 = 0
            r29 = r15
            r15 = r3
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r26 = 199680(0x30c00, float:2.79811E-40)
            r25 = r29
            androidx.compose.material3.TextKt.a(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r29.r()
            r29.r()
            boolean r3 = androidx.compose.runtime.k.H()
            if (r3 == 0) goto L_0x037b
            androidx.compose.runtime.k.P()
        L_0x037b:
            androidx.compose.runtime.g2 r3 = r29.j()
            if (r3 == 0) goto L_0x0389
            ul.h r4 = new ul.h
            r4.<init>(r0, r1, r2)
            r3.a(r4)
        L_0x0389:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.view.filter.popup.e.u(com.transsion.home.bean.Item, androidx.compose.runtime.snapshots.t, androidx.compose.runtime.i, int):void");
    }

    private static final ClosedFloatingPointRange v(i1 i1Var) {
        return (ClosedFloatingPointRange) i1Var.getValue();
    }

    private static final void w(i1 i1Var, ClosedFloatingPointRange closedFloatingPointRange) {
        i1Var.setValue(closedFloatingPointRange);
    }

    /* access modifiers changed from: private */
    public static final Unit x(i1 i1Var, ClosedFloatingPointRange closedFloatingPointRange) {
        float f11;
        Intrinsics.h(closedFloatingPointRange, "it");
        if (((Number) closedFloatingPointRange.j()).floatValue() == ((Number) v(i1Var).j()).floatValue()) {
            f11 = ((Number) closedFloatingPointRange.e()).floatValue();
        } else {
            f11 = ((Number) closedFloatingPointRange.j()).floatValue();
        }
        if (((int) f11) != ((int) f54855b)) {
            f0.b(20);
        }
        f54855b = f11;
        w(i1Var, closedFloatingPointRange);
        if (((Number) closedFloatingPointRange.j()).floatValue() == ((Number) closedFloatingPointRange.e()).floatValue()) {
            f54854a = ((Number) closedFloatingPointRange.j()).floatValue();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y(t tVar, Item item, i1 i1Var) {
        if (((Number) v(i1Var).j()).floatValue() > ((Number) v(i1Var).e()).floatValue()) {
            float f11 = f54854a;
            w(i1Var, RangesKt.b(f11, f11));
        }
        tVar.put(item.getFilterType(), PopupFilterView.Companion.a(((Number) v(i1Var).j()).floatValue(), ((Number) v(i1Var).e()).floatValue()));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z(Item item, t tVar, int i11, i iVar, int i12) {
        u(item, tVar, iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }
}
