package com.transsion.home.fragment.home;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.fragment.home.HomeFragment$updateMenuButtonVisibility$1", f = "HomeFragment.kt", l = {419}, m = "invokeSuspend")
/* compiled from: source */
final class HomeFragment$updateMenuButtonVisibility$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int label;
    final /* synthetic */ HomeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HomeFragment$updateMenuButtonVisibility$1(HomeFragment homeFragment, Continuation<? super HomeFragment$updateMenuButtonVisibility$1> continuation) {
        super(2, continuation);
        this.this$0 = homeFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeFragment$updateMenuButtonVisibility$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x001d
            if (r2 != r3) goto L_0x0015
            int r2 = r0.I$1
            int r4 = r0.I$0
            kotlin.ResultKt.b(r19)
            goto L_0x0038
        L_0x0015:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001d:
            kotlin.ResultKt.b(r19)
            r2 = 0
            r4 = 3
            r17 = r4
            r4 = r2
            r2 = r17
        L_0x0027:
            if (r4 >= r2) goto L_0x007f
            r0.I$0 = r4
            r0.I$1 = r2
            r0.label = r3
            r5 = 3500(0xdac, double:1.729E-320)
            java.lang.Object r5 = kotlinx.coroutines.u0.a(r5, r0)
            if (r5 != r1) goto L_0x0038
            return r1
        L_0x0038:
            sm.f$a r5 = sm.f.f2508c
            sm.f r5 = r5.a()
            java.lang.String r6 = "home_tab_menu_show"
            com.transsion.mb.config.manager.ConfigBean r5 = r5.c(r6, r3)
            if (r5 == 0) goto L_0x004b
            java.lang.String r5 = r5.getValue()
            goto L_0x004c
        L_0x004b:
            r5 = 0
        L_0x004c:
            if (r5 == 0) goto L_0x005d
            int r6 = r5.length()
            if (r6 != 0) goto L_0x0055
            goto L_0x005d
        L_0x0055:
            com.transsion.home.fragment.home.HomeFragment r1 = r0.this$0
            r1.s1(r5)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x005d:
            int r4 = r4 + r3
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Cloud config retry #"
            r6.append(r7)
            r6.append(r4)
            java.lang.String r7 = ", value still null"
            r6.append(r7)
            java.lang.String r7 = r6.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "HomeFragment"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            goto L_0x0027
        L_0x007f:
            lg.a$a r11 = lg.a.f27369a
            r15 = 4
            r16 = 0
            java.lang.String r12 = "HomeFragment"
            java.lang.String r13 = "Cloud config max retries reached, using default (hidden)"
            r14 = 0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment$updateMenuButtonVisibility$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HomeFragment$updateMenuButtonVisibility$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
