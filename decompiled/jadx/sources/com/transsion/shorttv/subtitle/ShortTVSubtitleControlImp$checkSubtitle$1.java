package com.transsion.shorttv.subtitle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$checkSubtitle$1", f = "ShortTVSubtitleControlImp.kt", l = {177, 179, 184}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVSubtitleControlImp$checkSubtitle$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVSubtitleControlImp$checkSubtitle$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp, Continuation<? super ShortTVSubtitleControlImp$checkSubtitle$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTVSubtitleControlImp;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVSubtitleControlImp$checkSubtitle$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e8 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x002b
            if (r1 == r4) goto L_0x0027
            if (r1 == r3) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            kotlin.ResultKt.b(r12)
            goto L_0x00e9
        L_0x0017:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x001f:
            java.lang.Object r1 = r11.L$0
            com.transsion.shorttv.bean.ShortTvInnerPlayBean r1 = (com.transsion.shorttv.bean.ShortTvInnerPlayBean) r1
            kotlin.ResultKt.b(r12)
            goto L_0x006f
        L_0x0027:
            kotlin.ResultKt.b(r12)
            goto L_0x004f
        L_0x002b:
            kotlin.ResultKt.b(r12)
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r12 = r11.this$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r12 = r12.f65268d
            if (r12 == 0) goto L_0x0053
            qs.h r12 = r12.A0()
            if (r12 == 0) goto L_0x0053
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r1 = r11.this$0
            js.e r1 = r1.f65269e
            java.lang.String r1 = r1.e()
            r11.label = r4
            java.lang.Object r12 = r12.c(r1, r11)
            if (r12 != r0) goto L_0x004f
            return r0
        L_0x004f:
            com.transsion.shorttv.bean.ShortTvInnerPlayBean r12 = (com.transsion.shorttv.bean.ShortTvInnerPlayBean) r12
            r1 = r12
            goto L_0x0054
        L_0x0053:
            r1 = r5
        L_0x0054:
            com.transsion.shorttv.subtitle.manager.b$a r12 = com.transsion.shorttv.subtitle.manager.b.f65297a
            com.transsion.shorttv.subtitle.manager.b r12 = r12.b()
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r6 = r11.this$0
            js.e r6 = r6.f65269e
            java.lang.String r6 = r6.f()
            r11.L$0 = r1
            r11.label = r3
            java.lang.Object r12 = r12.a(r6, r11)
            if (r12 != r0) goto L_0x006f
            return r0
        L_0x006f:
            java.util.List r12 = (java.util.List) r12
            r6 = r12
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L_0x008c
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x007d
            goto L_0x008c
        L_0x007d:
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r6 = r11.this$0
            kotlin.jvm.functions.Function1 r6 = r6.f65273i
            if (r6 == 0) goto L_0x008c
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            r6.invoke(r4)
        L_0x008c:
            lg.a$a r4 = lg.a.f27369a
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r6 = r11.this$0
            js.e r6 = r6.f65269e
            java.lang.String r6 = r6.f()
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r7 = r11.this$0
            js.e r7 = r7.f65269e
            java.lang.String r7 = r7.e()
            if (r12 == 0) goto L_0x00ad
            int r8 = r12.size()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)
            goto L_0x00ae
        L_0x00ad:
            r8 = r5
        L_0x00ae:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "checkSubtitle subtitleResId:"
            r9.append(r10)
            r9.append(r6)
            java.lang.String r6 = ", subjectId:"
            r9.append(r6)
            r9.append(r7)
            java.lang.String r6 = ", size:"
            r9.append(r6)
            r9.append(r8)
            java.lang.String r6 = r9.toString()
            r7 = 0
            lg.a.C0299a.g(r4, r6, r7, r3, r5)
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$checkSubtitle$1$1 r4 = new com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$checkSubtitle$1$1
            com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp r6 = r11.this$0
            r4.<init>(r12, r6, r1, r5)
            r11.L$0 = r5
            r11.label = r2
            java.lang.Object r12 = kotlinx.coroutines.i.g(r3, r4, r11)
            if (r12 != r0) goto L_0x00e9
            return r0
        L_0x00e9:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$checkSubtitle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVSubtitleControlImp$checkSubtitle$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
