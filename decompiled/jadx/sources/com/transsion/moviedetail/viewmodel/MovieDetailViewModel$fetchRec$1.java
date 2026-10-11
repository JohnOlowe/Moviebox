package com.transsion.moviedetail.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.moviedetail.viewmodel.MovieDetailViewModel$fetchRec$1", f = "MovieDetailViewModel.kt", l = {193}, m = "invokeSuspend")
/* compiled from: source */
final class MovieDetailViewModel$fetchRec$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isTablet;
    final /* synthetic */ int $page;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ Integer $subjectType;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MovieDetailViewModel$fetchRec$1(String str, Integer num, int i11, boolean z10, MovieDetailViewModel movieDetailViewModel, Continuation<? super MovieDetailViewModel$fetchRec$1> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.$subjectType = num;
        this.$page = i11;
        this.$isTablet = z10;
        this.this$0 = movieDetailViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MovieDetailViewModel$fetchRec$1(this.$subjectId, this.$subjectType, this.$page, this.$isTablet, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0063, code lost:
        if (r1.intValue() != r4) goto L_0x0065;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a9 A[Catch:{ Exception -> 0x00e8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.ResultKt.b(r11)     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00be
        L_0x0011:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0019:
            kotlin.ResultKt.b(r11)
            lg.a$a r4 = lg.a.f27369a     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r5 = "MovieDetailViewModel"
            java.lang.String r11 = r10.$subjectId     // Catch:{ Exception -> 0x00e8 }
            java.lang.Integer r1 = r10.$subjectType     // Catch:{ Exception -> 0x00e8 }
            int r6 = r10.$page     // Catch:{ Exception -> 0x00e8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00e8 }
            r7.<init>()     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r8 = "fetchRec,subjectId:"
            r7.append(r8)     // Catch:{ Exception -> 0x00e8 }
            r7.append(r11)     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r11 = ", subjectType:"
            r7.append(r11)     // Catch:{ Exception -> 0x00e8 }
            r7.append(r1)     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r11 = ",page: "
            r7.append(r11)     // Catch:{ Exception -> 0x00e8 }
            r7.append(r6)     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r6 = r7.toString()     // Catch:{ Exception -> 0x00e8 }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x00e8 }
            com.google.gson.JsonObject r11 = new com.google.gson.JsonObject     // Catch:{ Exception -> 0x00e8 }
            r11.<init>()     // Catch:{ Exception -> 0x00e8 }
            java.lang.Integer r1 = r10.$subjectType     // Catch:{ Exception -> 0x00e8 }
            com.transsion.moviedetailapi.SubjectType r4 = com.transsion.moviedetailapi.SubjectType.MUSIC     // Catch:{ Exception -> 0x00e8 }
            int r4 = r4.getValue()     // Catch:{ Exception -> 0x00e8 }
            r5 = 8
            if (r1 != 0) goto L_0x005f
            goto L_0x0065
        L_0x005f:
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x00e8 }
            if (r1 == r4) goto L_0x007d
        L_0x0065:
            java.lang.Integer r1 = r10.$subjectType     // Catch:{ Exception -> 0x00e8 }
            com.transsion.moviedetailapi.SubjectType r4 = com.transsion.moviedetailapi.SubjectType.EDUCATION     // Catch:{ Exception -> 0x00e8 }
            int r4 = r4.getValue()     // Catch:{ Exception -> 0x00e8 }
            if (r1 != 0) goto L_0x0070
            goto L_0x0077
        L_0x0070:
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x00e8 }
            if (r1 != r4) goto L_0x0077
            goto L_0x007d
        L_0x0077:
            boolean r1 = r10.$isTablet     // Catch:{ Exception -> 0x00e8 }
            if (r1 == 0) goto L_0x007c
            goto L_0x007d
        L_0x007c:
            r5 = 6
        L_0x007d:
            java.lang.String r1 = "subjectId"
            java.lang.String r4 = r10.$subjectId     // Catch:{ Exception -> 0x00e8 }
            r11.addProperty((java.lang.String) r1, (java.lang.String) r4)     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r1 = "perPage"
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r5)     // Catch:{ Exception -> 0x00e8 }
            r11.addProperty((java.lang.String) r1, (java.lang.Number) r4)     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r1 = "page"
            int r4 = r10.$page     // Catch:{ Exception -> 0x00e8 }
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r4)     // Catch:{ Exception -> 0x00e8 }
            r11.addProperty((java.lang.String) r1, (java.lang.Number) r4)     // Catch:{ Exception -> 0x00e8 }
            bh.b$a r1 = bh.b.f21719a     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r11, r4)     // Catch:{ Exception -> 0x00e8 }
            okhttp3.RequestBody r11 = r1.a(r11)     // Catch:{ Exception -> 0x00e8 }
            if (r11 == 0) goto L_0x00dd
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r1 = r10.this$0     // Catch:{ Exception -> 0x00e8 }
            fn.a r1 = r1.N()     // Catch:{ Exception -> 0x00e8 }
            vg.a$a r4 = vg.a.f27554a     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r4 = r4.a()     // Catch:{ Exception -> 0x00e8 }
            r10.label = r2     // Catch:{ Exception -> 0x00e8 }
            java.lang.Object r11 = r1.d(r4, r11, r10)     // Catch:{ Exception -> 0x00e8 }
            if (r11 != r0) goto L_0x00be
            return r0
        L_0x00be:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ Exception -> 0x00e8 }
            if (r11 == 0) goto L_0x00dd
            java.lang.String r0 = r11.getCode()     // Catch:{ Exception -> 0x00e8 }
            java.lang.String r1 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)     // Catch:{ Exception -> 0x00e8 }
            if (r0 == 0) goto L_0x00d5
            java.lang.Object r11 = r11.getData()     // Catch:{ Exception -> 0x00e8 }
            com.transsion.postdetail.bean.ForYouBean r11 = (com.transsion.postdetail.bean.ForYouBean) r11     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00d6
        L_0x00d5:
            r11 = r3
        L_0x00d6:
            if (r11 == 0) goto L_0x00dd
            java.util.List r11 = r11.getItems()     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00de
        L_0x00dd:
            r11 = r3
        L_0x00de:
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r0 = r10.this$0     // Catch:{ Exception -> 0x00e8 }
            androidx.lifecycle.b0 r0 = r0.f56345j     // Catch:{ Exception -> 0x00e8 }
            r0.n(r11)     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00f1
        L_0x00e8:
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r11 = r10.this$0
            androidx.lifecycle.b0 r11 = r11.f56345j
            r11.n(r3)
        L_0x00f1:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.viewmodel.MovieDetailViewModel$fetchRec$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MovieDetailViewModel$fetchRec$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
