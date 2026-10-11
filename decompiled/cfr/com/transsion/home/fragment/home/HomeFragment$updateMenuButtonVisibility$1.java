/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.fragment.home.HomeFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;
import sm.f;

final class HomeFragment$updateMenuButtonVisibility$1
extends SuspendLambda
implements Function2 {
    int I$0;
    int I$1;
    int label;
    final /* synthetic */ HomeFragment this$0;

    HomeFragment$updateMenuButtonVisibility$1(HomeFragment homeFragment, Continuation continuation) {
        this.this$0 = homeFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HomeFragment homeFragment = this.this$0;
        object = new HomeFragment$updateMenuButtonVisibility$1(homeFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HomeFragment$updateMenuButtonVisibility$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HomeFragment$updateMenuButtonVisibility$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block3: {
            block4: {
                var2_2 = this;
                var3_3 = IntrinsicsKt.f();
                var4_4 = this.label;
                var5_5 = 1;
                if (var4_4 == 0) break block3;
                if (var4_4 != var5_5) break block4;
                var4_4 = this.I$1;
                var6_6 = this.I$0;
                ResultKt.b(var1_1);
                ** GOTO lbl27
            }
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
        }
        ResultKt.b(var1_1);
        var7_7 = 3;
        var6_6 = 0;
        var4_4 = var7_7;
        while (var6_6 < var4_4) {
            var2_2.I$0 = var6_6;
            var2_2.I$1 = var4_4;
            var2_2.label = var5_5;
            var8_8 = 3500L;
            var10_9 = u0.a(var8_8, var2_2);
            if (var10_9 == var3_3) {
                return var3_3;
            }
lbl27:
            // 3 sources

            var10_9 = f.c.a();
            var11_10 = "home_tab_menu_show";
            var10_9 = var10_9.c((String)var11_10, (boolean)var5_5);
            var10_9 = var10_9 != null ? var10_9.getValue() : null;
            if (var10_9 != null && (var12_11 = var10_9.length()) != 0) {
                HomeFragment.A0(var2_2.this$0, (String)var10_9);
                return Unit.a;
            }
            var10_9 = a.a;
            var11_10 = new StringBuilder();
            var11_10.append("Cloud config retry #");
            var11_10.append(var6_6 += var5_5);
            var11_10.append(", value still null");
            var13_12 = var11_10.toString();
            var14_13 = 4;
            var11_10 = "HomeFragment";
            a$a.f((a$a)var10_9, (String)var11_10, var13_12, false, var14_13, null);
        }
        a$a.f(a.a, "HomeFragment", "Cloud config max retries reached, using default (hidden)", false, 4, null);
        return Unit.a;
    }
}

