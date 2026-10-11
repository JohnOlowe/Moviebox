package com.transsion.shorttv.viewmodel;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$loadCache$1", f = "ShortTvViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$loadCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$loadCache$1$1", f = "ShortTvViewModel.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.shorttv.viewmodel.ShortTvViewModel$loadCache$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        /* access modifiers changed from: private */
        public static final Unit d() {
            a.C0299a.z(a.f27369a, "ShortTvViewModel", "Cache---没有运营位缓存", false, 4, (Object) null);
            return Unit.f74408a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(shortTvViewModel, context, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x003b A[Catch:{ all -> 0x0027 }] */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0085 A[Catch:{ all -> 0x0027 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r0 = r8.label
                if (r0 != 0) goto L_0x009a
                kotlin.ResultKt.b(r9)
                com.transsion.shorttv.viewmodel.ShortTvViewModel r9 = r7
                android.content.Context r0 = r1
                kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0027 }
                com.transsion.shorttv.utils.h r1 = com.transsion.shorttv.utils.h.f65860a     // Catch:{ all -> 0x0027 }
                com.tencent.mmkv.MMKV r1 = r1.d()     // Catch:{ all -> 0x0027 }
                java.lang.String r2 = "short_tv_operating_data"
                java.lang.String r3 = ""
                java.lang.String r1 = r1.getString(r2, r3)     // Catch:{ all -> 0x0027 }
                if (r1 == 0) goto L_0x0029
                int r2 = r1.length()     // Catch:{ all -> 0x0027 }
                if (r2 != 0) goto L_0x0031
                goto L_0x0029
            L_0x0027:
                r9 = move-exception
                goto L_0x008e
            L_0x0029:
                ps.a r1 = r9.k0()     // Catch:{ all -> 0x0027 }
                java.lang.String r1 = r1.a(r0)     // Catch:{ all -> 0x0027 }
            L_0x0031:
                java.lang.Class<com.transsion.shorttv.bean.OperatingResp> r0 = com.transsion.shorttv.bean.OperatingResp.class
                java.lang.Object r0 = com.blankj.utilcode.util.o.d(r1, r0)     // Catch:{ all -> 0x0027 }
                com.transsion.shorttv.bean.OperatingResp r0 = (com.transsion.shorttv.bean.OperatingResp) r0     // Catch:{ all -> 0x0027 }
                if (r0 == 0) goto L_0x0085
                java.lang.String r1 = "from_cache"
                r0.setSourceFrom(r1)     // Catch:{ all -> 0x0027 }
                lg.a$a r2 = lg.a.f27369a     // Catch:{ all -> 0x0027 }
                java.lang.String r3 = "ShortTvViewModel"
                java.util.List r1 = r0.getBanners()     // Catch:{ all -> 0x0027 }
                if (r1 == 0) goto L_0x0053
                int r1 = r1.size()     // Catch:{ all -> 0x0027 }
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)     // Catch:{ all -> 0x0027 }
                goto L_0x0054
            L_0x0053:
                r1 = 0
            L_0x0054:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0027 }
                r4.<init>()     // Catch:{ all -> 0x0027 }
                java.lang.String r5 = "Cache---有运营位缓存 banner:"
                r4.append(r5)     // Catch:{ all -> 0x0027 }
                r4.append(r1)     // Catch:{ all -> 0x0027 }
                java.lang.String r1 = " "
                r4.append(r1)     // Catch:{ all -> 0x0027 }
                java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x0027 }
                java.lang.String[] r4 = new java.lang.String[]{r1}     // Catch:{ all -> 0x0027 }
                r6 = 4
                r7 = 0
                r5 = 0
                lg.a.C0299a.r(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0027 }
                r1 = 1
                r0.setCache(r1)     // Catch:{ all -> 0x0027 }
                r9.M0(r0)     // Catch:{ all -> 0x0027 }
                androidx.lifecycle.b0 r9 = r9.i0()     // Catch:{ all -> 0x0027 }
                r9.n(r0)     // Catch:{ all -> 0x0027 }
                kotlin.Unit r9 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0027 }
                goto L_0x008a
            L_0x0085:
                com.transsion.shorttv.viewmodel.o r9 = new com.transsion.shorttv.viewmodel.o     // Catch:{ all -> 0x0027 }
                r9.<init>()     // Catch:{ all -> 0x0027 }
            L_0x008a:
                kotlin.Result.m1constructorimpl(r9)     // Catch:{ all -> 0x0027 }
                goto L_0x0097
            L_0x008e:
                kotlin.Result$Companion r0 = kotlin.Result.Companion
                java.lang.Object r9 = kotlin.ResultKt.a(r9)
                kotlin.Result.m1constructorimpl(r9)
            L_0x0097:
                kotlin.Unit r9 = kotlin.Unit.f74408a
                return r9
            L_0x009a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvViewModel$loadCache$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$loadCache$1(ShortTvViewModel shortTvViewModel, Context context, Continuation<? super ShortTvViewModel$loadCache$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvViewModel;
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvViewModel$loadCache$1 shortTvViewModel$loadCache$1 = new ShortTvViewModel$loadCache$1(this.this$0, this.$context, continuation);
        shortTvViewModel$loadCache$1.L$0 = obj;
        return shortTvViewModel$loadCache$1;
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            final ShortTvViewModel shortTvViewModel = this.this$0;
            final Context context = this.$context;
            t1 unused = k.d((n0) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1((Continuation<? super AnonymousClass1>) null), 3, (Object) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$loadCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
