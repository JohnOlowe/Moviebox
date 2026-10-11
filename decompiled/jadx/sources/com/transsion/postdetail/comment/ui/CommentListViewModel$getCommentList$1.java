package com.transsion.postdetail.comment.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.comment.ui.CommentListViewModel$getCommentList$1", f = "CommentListViewModel.kt", l = {49}, m = "invokeSuspend")
/* compiled from: source */
final class CommentListViewModel$getCommentList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommentListViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CommentListViewModel$getCommentList$1(CommentListViewModel commentListViewModel, Continuation<? super CommentListViewModel$getCommentList$1> continuation) {
        super(2, continuation);
        this.this$0 = commentListViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommentListViewModel$getCommentList$1 commentListViewModel$getCommentList$1 = new CommentListViewModel$getCommentList$1(this.this$0, continuation);
        commentListViewModel$getCommentList$1.L$0 = obj;
        return commentListViewModel$getCommentList$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            java.lang.Object r0 = r11.L$0
            com.transsion.postdetail.comment.ui.CommentListViewModel r0 = (com.transsion.postdetail.comment.ui.CommentListViewModel) r0
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0013 }
            goto L_0x0061
        L_0x0013:
            r12 = move-exception
            goto L_0x00b5
        L_0x0016:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x001e:
            kotlin.ResultKt.b(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.n0 r12 = (kotlinx.coroutines.n0) r12
            com.transsion.postdetail.comment.ui.CommentListViewModel r12 = r11.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0013 }
            bh.b$a r1 = bh.b.f21719a     // Catch:{ all -> 0x0013 }
            com.transsion.postdetail.bean.PagerBody r3 = new com.transsion.postdetail.bean.PagerBody     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = r12.f57678e     // Catch:{ all -> 0x0013 }
            int r5 = r12.f57679f     // Catch:{ all -> 0x0013 }
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)     // Catch:{ all -> 0x0013 }
            r3.<init>(r4, r5)     // Catch:{ all -> 0x0013 }
            java.lang.String r3 = com.blankj.utilcode.util.o.j(r3)     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)     // Catch:{ all -> 0x0013 }
            okhttp3.RequestBody r6 = r1.a(r3)     // Catch:{ all -> 0x0013 }
            if (r6 != 0) goto L_0x004c
            goto L_0x00ae
        L_0x004c:
            xo.a r5 = r12.l()     // Catch:{ all -> 0x0013 }
            r11.L$0 = r12     // Catch:{ all -> 0x0013 }
            r11.label = r2     // Catch:{ all -> 0x0013 }
            r7 = 0
            r9 = 2
            r10 = 0
            r8 = r11
            java.lang.Object r1 = xo.a.C0731a.a(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0013 }
            if (r1 != r0) goto L_0x005f
            return r0
        L_0x005f:
            r0 = r12
            r12 = r1
        L_0x0061:
            com.tn.lib.net.bean.BaseDto r12 = (com.tn.lib.net.bean.BaseDto) r12     // Catch:{ all -> 0x0013 }
            java.lang.Object r12 = r12.getData()     // Catch:{ all -> 0x0013 }
            com.transsion.postdetail.bean.MyCommentListBean r12 = (com.transsion.postdetail.bean.MyCommentListBean) r12     // Catch:{ all -> 0x0013 }
            if (r12 == 0) goto L_0x00ae
            com.transsion.postdetail.bean.Pager r1 = r12.getPager()     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x008e
            java.lang.String r3 = r1.getNextPage()     // Catch:{ all -> 0x0013 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0013 }
            r0.f57678e = r3     // Catch:{ all -> 0x0013 }
            r1.getNextPage()     // Catch:{ all -> 0x0013 }
            java.lang.Boolean r1 = r1.getHasMore()     // Catch:{ all -> 0x0013 }
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.a(r2)     // Catch:{ all -> 0x0013 }
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ all -> 0x0013 }
            r0.f57680g = r1     // Catch:{ all -> 0x0013 }
        L_0x008e:
            java.util.List r1 = r0.f57677d     // Catch:{ all -> 0x0013 }
            java.util.List r12 = r12.getCommentList()     // Catch:{ all -> 0x0013 }
            if (r12 == 0) goto L_0x009b
        L_0x0098:
            java.util.Collection r12 = (java.util.Collection) r12     // Catch:{ all -> 0x0013 }
            goto L_0x00a0
        L_0x009b:
            java.util.List r12 = kotlin.collections.CollectionsKt.l()     // Catch:{ all -> 0x0013 }
            goto L_0x0098
        L_0x00a0:
            r1.addAll(r12)     // Catch:{ all -> 0x0013 }
            androidx.lifecycle.b0 r12 = r0.m()     // Catch:{ all -> 0x0013 }
            java.util.List r0 = r0.f57677d     // Catch:{ all -> 0x0013 }
            r12.n(r0)     // Catch:{ all -> 0x0013 }
        L_0x00ae:
            kotlin.Unit r12 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0013 }
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)     // Catch:{ all -> 0x0013 }
            goto L_0x00bf
        L_0x00b5:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)
        L_0x00bf:
            java.lang.Throwable r12 = kotlin.Result.m4exceptionOrNullimpl(r12)
            if (r12 == 0) goto L_0x00d2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "error:"
            r0.append(r1)
            r0.append(r12)
        L_0x00d2:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.comment.ui.CommentListViewModel$getCommentList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CommentListViewModel$getCommentList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
