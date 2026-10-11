/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b$d;
import androidx.compose.foundation.layout.d0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.g;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.k;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.b$c;
import androidx.compose.ui.f;
import androidx.compose.ui.f$a;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion;
import androidx.compose.ui.text.font.h;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.s;
import com.transsion.home.R$color;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.fragment.rank.RankAllFragment;
import com.transsion.home.fragment.rank.RankListFragment;
import com.transsion.home.fragment.rank.i;
import com.transsion.home.viewmodel.RankAllViewModel;
import i0.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import o0.x;

final class RankAllFragment$b
implements Function3 {
    final /* synthetic */ CategoryType a;
    final /* synthetic */ RankAllFragment b;
    final /* synthetic */ int c;
    final /* synthetic */ i1 d;

    RankAllFragment$b(CategoryType categoryType, RankAllFragment rankAllFragment, int n8, i1 i12) {
        this.a = categoryType;
        this.b = rankAllFragment;
        this.c = n8;
        this.d = i12;
    }

    public static /* synthetic */ Unit a(CategoryType categoryType, RankAllFragment rankAllFragment, int n8, i1 i12) {
        return RankAllFragment$b.c(categoryType, rankAllFragment, n8, i12);
    }

    private static final Unit c(CategoryType categoryType, RankAllFragment rankAllFragment, int n8, i1 object) {
        String string2;
        Object object2 = RankAllFragment.n0((i1)object);
        boolean bl = Intrinsics.c(object2, string2 = categoryType.getType());
        if (!bl) {
            object2 = categoryType.getType();
            RankAllFragment.o0((i1)object, (String)object2);
            object2 = RankAllFragment.p0(rankAllFragment);
            if (object2 != null) {
                ((RankListFragment)object2).startLoading();
            }
            if ((object2 = RankAllFragment.t0(rankAllFragment)) != null) {
                object = RankAllFragment.n0((i1)object);
                int n9 = RankAllFragment.s0(rankAllFragment);
                String string3 = RankAllFragment.r0(rankAllFragment);
                ((RankAllViewModel)object2).k((String)object, n9, string3);
            }
            RankAllFragment.u0(rankAllFragment, categoryType, n8);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(androidx.compose.foundation.lazy.b b9, androidx.compose.runtime.i i8, int n8) {
        f f9;
        int n9;
        Object object;
        float f10;
        int n10;
        Object object2;
        float f11;
        RankAllFragment$b rankAllFragment$b = this;
        Object object3 = i8;
        int n11 = n8;
        Object object4 = "$this$item";
        Intrinsics.h(b9, (String)object4);
        int n12 = n8 & 0x11;
        int n13 = 16;
        float f12 = 2.2E-44f;
        if (n12 == n13 && (n12 = (int)(i8.h() ? 1 : 0)) != 0) {
            i8.G();
            return;
        }
        n12 = k.H() ? 1 : 0;
        if (n12 != 0) {
            n12 = -1;
            f11 = 0.0f / 0.0f;
            object2 = "com.transsion.home.fragment.rank.RankAllFragment.SetRankCategoryUI.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RankAllFragment.kt:282)";
            n10 = -1073765077;
            f10 = -1.997228f;
            k.Q(n10, n11, n12, (String)object2);
        }
        n12 = (n11 = (int)(Intrinsics.c(object = RankAllFragment.n0(rankAllFragment$b.d), object4 = rankAllFragment$b.a.getType()) ? 1 : 0)) != 0 ? R$color.rank_all_list_background : R$color.rank_all_category_background;
        object2 = androidx.compose.ui.b.a.h();
        f$a f$a = f.a;
        int n14 = 0;
        Object object5 = null;
        n10 = 1;
        f10 = Float.MIN_VALUE;
        Object object6 = SizeKt.d(f$a, 0.0f, n10, null);
        s s8 = null;
        int n15 = 3;
        Object object7 = SizeKt.p((f)object6, null, false, n15, null);
        long l8 = i0.b.a(n12, (androidx.compose.runtime.i)object3, 0);
        int n16 = 2;
        int n17 = 0;
        int n18 = 0;
        object4 = BackgroundKt.b((f)object7, l8, null, n16, null);
        float f13 = o0.i.g(0.0f);
        object7 = rankAllFragment$b.b.getActivity();
        if (object7 != null && (n9 = com.transsion.baseui.util.b.a((Context)object7)) == n10) {
            n10 = 20;
            f10 = n10;
        } else {
            f10 = n13;
        }
        f10 = o0.i.g(f10);
        object7 = PaddingKt.f((f)object4, f13, f10);
        f11 = -7.935202E-6f;
        object3.P(-1224400529);
        object4 = rankAllFragment$b.a;
        n12 = object3.A(object4) ? 1 : 0;
        Object object8 = rankAllFragment$b.b;
        n10 = object3.A(object8) ? 1 : 0;
        n12 |= n10;
        n10 = rankAllFragment$b.c;
        n10 = object3.c(n10) ? 1 : 0;
        n12 |= n10;
        object8 = rankAllFragment$b.a;
        object6 = rankAllFragment$b.b;
        int n19 = rankAllFragment$b.c;
        Object object9 = rankAllFragment$b.d;
        object5 = i8.y();
        if (n12 != 0 || object5 == (object4 = androidx.compose.runtime.i.a.a())) {
            object5 = new i((CategoryType)object8, (RankAllFragment)object6, n19, (i1)object9);
            object3.p(object5);
        }
        Object object10 = object5;
        object10 = (Function0)object5;
        i8.K();
        n17 = 7;
        n19 = 0;
        n18 = 0;
        object4 = ClickableKt.d((f)object7, false, null, null, (Function0)object10, n17, null);
        object8 = rankAllFragment$b.a;
        object6 = androidx.compose.foundation.layout.b.a.c();
        n14 = 48;
        object2 = a0.b((b$d)object6, (b$c)object2, (androidx.compose.runtime.i)object3, n14);
        int n20 = g.a((androidx.compose.runtime.i)object3, 0);
        object5 = i8.n();
        object4 = ComposedModifierKt.e((androidx.compose.runtime.i)object3, (f)object4);
        object7 = ComposeUiNode.c1;
        Object object11 = ((ComposeUiNode$Companion)object7).a();
        object9 = i8.i();
        boolean bl = object9 instanceof androidx.compose.runtime.f;
        if (!bl) {
            g.b();
        }
        i8.C();
        bl = i8.e();
        if (bl) {
            object3.F((Function0)object11);
        } else {
            i8.o();
        }
        object11 = f3.a(i8);
        object9 = ((ComposeUiNode$Companion)object7).c();
        f3.b((androidx.compose.runtime.i)object11, object2, (Function2)object9);
        object2 = ((ComposeUiNode$Companion)object7).e();
        f3.b((androidx.compose.runtime.i)object11, object5, (Function2)object2);
        object2 = ((ComposeUiNode$Companion)object7).b();
        n14 = object11.e() ? 1 : 0;
        if (n14 != 0 || (n14 = (int)(Intrinsics.c(object5 = object11.y(), object9 = Integer.valueOf(n20)) ? 1 : 0)) == 0) {
            object5 = n20;
            object11.p(object5);
            object6 = n20;
            object11.k(object6, (Function2)object2);
        }
        object2 = ((ComposeUiNode$Companion)object7).d();
        f3.b((androidx.compose.runtime.i)object11, object4, (Function2)object2);
        object4 = d0.a;
        n12 = 1353739126;
        f11 = 2.367866E10f;
        object3.P(n12);
        if (n11 != 0) {
            f11 = o0.i.g(n15);
            object4 = SizeKt.l(f$a, f11);
            f12 = o0.i.g(n13);
            f9 = SizeKt.e((f)object4, f12);
            n12 = com.tn.lib.widget.R$color.brand;
            long l9 = i0.b.a(n12, (androidx.compose.runtime.i)object3, 0);
            n18 = 2;
            boolean bl2 = false;
            object10 = null;
            bl = false;
            object9 = null;
            object4 = BackgroundKt.b(f9, l9, null, n18, null);
            BoxKt.a((f)object4, (androidx.compose.runtime.i)object3, 0);
        }
        i8.K();
        n11 = n11 != 0 ? com.tn.lib.widget.R$color.brand : R$color.rank_all_category_text;
        object4 = ((CategoryType)object8).getName();
        if (object4 == null) {
            object4 = "";
        }
        long l10 = i0.b.a(n11, (androidx.compose.runtime.i)object3, 0);
        long l11 = x.c(14);
        s8 = h.b.b();
        object6 = p.b.c();
        n18 = androidx.compose.ui.text.style.p.a.b();
        n11 = 12;
        float f14 = o0.i.g(n11);
        n14 = 2;
        object = PaddingKt.g(f$a, f14, 0.0f, n14, null);
        int n21 = 3504;
        int n22 = 116624;
        f$a = null;
        long l12 = 0L;
        n15 = 0;
        f9 = null;
        n9 = 0;
        object7 = null;
        l8 = 0L;
        boolean bl3 = true;
        n17 = 2;
        int n23 = 199728;
        object3 = object4;
        TextKt.a((String)object4, (f)object, l10, l11, null, (p)object6, s8, l12, null, null, l8, n18, bl3, n17, 0, null, null, i8, n23, n21, n22);
        i8.r();
        boolean bl4 = k.H();
        if (!bl4) return;
        k.P();
    }
}

