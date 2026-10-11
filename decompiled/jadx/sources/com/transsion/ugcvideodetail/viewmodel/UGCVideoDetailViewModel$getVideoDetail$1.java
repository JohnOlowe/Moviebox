package com.transsion.ugcvideodetail.viewmodel;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1", f = "UGCVideoDetailViewModel.kt", l = {264}, m = "invokeSuspend")
/* compiled from: source */
final class UGCVideoDetailViewModel$getVideoDetail$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1", f = "UGCVideoDetailViewModel.kt", l = {288, 289}, m = "invokeSuspend")
    /* renamed from: com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 r02 = new AnonymousClass1(uGCVideoDetailViewModel, str, str2, continuation);
            r02.L$0 = obj;
            return r02;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x00ac  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00b1  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00c0  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00c4  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0026
                if (r1 == r3) goto L_0x001e
                if (r1 != r2) goto L_0x0016
                java.lang.Object r0 = r12.L$0
                com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r0
                kotlin.ResultKt.b(r13)
                goto L_0x0075
            L_0x0016:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x001e:
                java.lang.Object r1 = r12.L$0
                kotlinx.coroutines.r0 r1 = (kotlinx.coroutines.r0) r1
                kotlin.ResultKt.b(r13)
                goto L_0x0066
            L_0x0026:
                kotlin.ResultKt.b(r13)
                java.lang.Object r13 = r12.L$0
                kotlinx.coroutines.n0 r13 = (kotlinx.coroutines.n0) r13
                kotlinx.coroutines.i0 r5 = kotlinx.coroutines.y0.b()
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1$detailDeferred$1 r7 = new com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1$detailDeferred$1
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r1 = r1
                java.lang.String r4 = r3
                java.lang.String r6 = r4
                r10 = 0
                r7.<init>(r1, r4, r6, r10)
                r8 = 2
                r9 = 0
                r6 = 0
                r4 = r13
                kotlinx.coroutines.r0 r1 = kotlinx.coroutines.k.b(r4, r5, r6, r7, r8, r9)
                kotlinx.coroutines.i0 r5 = kotlinx.coroutines.y0.b()
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1$playInfoDeferred$1 r7 = new com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1$playInfoDeferred$1
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r4 = r1
                java.lang.String r6 = r3
                r7.<init>(r4, r6, r10)
                r6 = 0
                r4 = r13
                kotlinx.coroutines.r0 r13 = kotlinx.coroutines.k.b(r4, r5, r6, r7, r8, r9)
                r12.L$0 = r13
                r12.label = r3
                java.lang.Object r1 = r1.i(r12)
                if (r1 != r0) goto L_0x0063
                return r0
            L_0x0063:
                r11 = r1
                r1 = r13
                r13 = r11
            L_0x0066:
                com.transsion.ugcvideodetail.api.bean.UGCVideo r13 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r13
                r12.L$0 = r13
                r12.label = r2
                java.lang.Object r1 = r1.i(r12)
                if (r1 != r0) goto L_0x0073
                return r0
            L_0x0073:
                r0 = r13
                r13 = r1
            L_0x0075:
                com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r13 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r13
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r1 = r1
                androidx.lifecycle.b0 r1 = r1.f68588n
                r1.q(r0)
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r1 = r1
                androidx.lifecycle.b0 r1 = r1.f68590p
                r1.q(r13)
                if (r0 == 0) goto L_0x00ef
                com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r13 = r0.getBelongToCollection()
                if (r13 == 0) goto L_0x00ef
                com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r0 = r1
                androidx.lifecycle.b0 r1 = r0.B()
                java.lang.Object r1 = r1.f()
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L_0x00a6
                java.lang.String r1 = r13.getCollectionId()
                if (r1 != 0) goto L_0x00a6
                goto L_0x00ef
            L_0x00a6:
                java.lang.Integer r13 = r13.getPosition()
                if (r13 == 0) goto L_0x00b1
                int r13 = r13.intValue()
                goto L_0x00b2
            L_0x00b1:
                r13 = r3
            L_0x00b2:
                int r13 = r13 + -4
                int r13 = java.lang.Math.max(r13, r3)
                int r2 = r13 + 7
                boolean r4 = r0.k0(r1, r13, r2)
                if (r4 == 0) goto L_0x00c4
                r0.X(r1, r13, r2, r3)
                goto L_0x00ef
            L_0x00c4:
                lg.a$a r5 = lg.a.f27369a
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r3 = "Skip duplicate playList request: collectionId="
                r0.append(r3)
                r0.append(r1)
                java.lang.String r1 = ", start="
                r0.append(r1)
                r0.append(r13)
                java.lang.String r13 = ", end="
                r0.append(r13)
                r0.append(r2)
                java.lang.String r7 = r0.toString()
                r9 = 4
                r10 = 0
                java.lang.String r6 = "UGCVideoDetailViewModel"
                r8 = 0
                lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            L_0x00ef:
                kotlin.Unit r13 = kotlin.Unit.f74408a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCVideoDetailViewModel$getVideoDetail$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String str, String str2, Continuation<? super UGCVideoDetailViewModel$getVideoDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCVideoDetailViewModel;
        this.$ugcVideoId = str;
        this.$collectionId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCVideoDetailViewModel$getVideoDetail$1(this.this$0, this.$ugcVideoId, this.$collectionId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            final UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
            final String str = this.$ugcVideoId;
            final String str2 = this.$collectionId;
            AnonymousClass1 r72 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (o0.e(r72, this) == f11) {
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
        return ((UGCVideoDetailViewModel$getVideoDetail$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
