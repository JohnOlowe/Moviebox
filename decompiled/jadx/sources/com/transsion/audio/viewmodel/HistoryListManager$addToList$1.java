package com.transsion.audio.viewmodel;

import com.transsion.baselib.db.audio.AudioBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.audio.viewmodel.HistoryListManager$addToList$1", f = "HistoryListManager.kt", l = {101}, m = "invokeSuspend")
/* compiled from: source */
final class HistoryListManager$addToList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AudioBean $audioBean;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.audio.viewmodel.HistoryListManager$addToList$1$1", f = "HistoryListManager.kt", l = {103, 105, 107}, m = "invokeSuspend")
    /* renamed from: com.transsion.audio.viewmodel.HistoryListManager$addToList$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(audioBean, historyListManager, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:29:0x0082 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0025
                if (r1 == r4) goto L_0x0021
                if (r1 == r3) goto L_0x001d
                if (r1 != r2) goto L_0x0015
                kotlin.ResultKt.b(r8)
                goto L_0x0083
            L_0x0015:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x001d:
                kotlin.ResultKt.b(r8)
                goto L_0x0059
            L_0x0021:
                kotlin.ResultKt.b(r8)
                goto L_0x0048
            L_0x0025:
                kotlin.ResultKt.b(r8)
                com.transsion.baselib.db.audio.AudioBean r8 = r3
                long r5 = java.lang.System.currentTimeMillis()
                java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.e(r5)
                r8.setUpdateTimeStamp(r1)
                com.transsion.audio.viewmodel.HistoryListManager r8 = r4
                jj.a r8 = r8.q()
                if (r8 == 0) goto L_0x0048
                com.transsion.baselib.db.audio.AudioBean r1 = r3
                r7.label = r4
                java.lang.Object r8 = r8.h(r1, r7)
                if (r8 != r0) goto L_0x0048
                return r0
            L_0x0048:
                com.transsion.audio.viewmodel.HistoryListManager r8 = r4
                jj.a r8 = r8.q()
                if (r8 == 0) goto L_0x005c
                r7.label = r3
                java.lang.Object r8 = r8.e(r7)
                if (r8 != r0) goto L_0x0059
                return r0
            L_0x0059:
                java.util.List r8 = (java.util.List) r8
                goto L_0x005d
            L_0x005c:
                r8 = 0
            L_0x005d:
                if (r8 == 0) goto L_0x0083
                int r1 = r8.size()
                r3 = 30
                if (r1 <= r3) goto L_0x0083
                com.transsion.audio.viewmodel.HistoryListManager r1 = r4
                jj.a r1 = r1.q()
                if (r1 == 0) goto L_0x0083
                int r3 = r8.size()
                int r3 = r3 - r4
                java.lang.Object r8 = r8.get(r3)
                com.transsion.baselib.db.audio.AudioBean r8 = (com.transsion.baselib.db.audio.AudioBean) r8
                r7.label = r2
                java.lang.Object r8 = r1.b(r8, r7)
                if (r8 != r0) goto L_0x0083
                return r0
            L_0x0083:
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.audio.viewmodel.HistoryListManager$addToList$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HistoryListManager$addToList$1(AudioBean audioBean, HistoryListManager historyListManager, Continuation<? super HistoryListManager$addToList$1> continuation) {
        super(2, continuation);
        this.$audioBean = audioBean;
        this.this$0 = historyListManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryListManager$addToList$1(this.$audioBean, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            i0 b11 = y0.b();
            final AudioBean audioBean = this.$audioBean;
            final HistoryListManager historyListManager = this.this$0;
            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (i.g(b11, r12, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HistoryListManager$addToList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
