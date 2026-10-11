package com.transsion.moviedetail.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.moviedetail.viewmodel.MovieDetailViewModel$fetchLocalRec$1", f = "MovieDetailViewModel.kt", l = {227}, m = "invokeSuspend")
/* compiled from: source */
final class MovieDetailViewModel$fetchLocalRec$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isTablet;
    final /* synthetic */ int $page;
    final /* synthetic */ String $requestKey;
    final /* synthetic */ Integer $subjectType;
    final /* synthetic */ boolean $useName;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MovieDetailViewModel$fetchLocalRec$1(boolean z10, String str, Integer num, int i11, boolean z11, MovieDetailViewModel movieDetailViewModel, Continuation<? super MovieDetailViewModel$fetchLocalRec$1> continuation) {
        super(2, continuation);
        this.$useName = z10;
        this.$requestKey = str;
        this.$subjectType = num;
        this.$page = i11;
        this.$isTablet = z11;
        this.this$0 = movieDetailViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MovieDetailViewModel$fetchLocalRec$1(this.$useName, this.$requestKey, this.$subjectType, this.$page, this.$isTablet, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006a, code lost:
        if (r12.intValue() != r1) goto L_0x006c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008f A[Catch:{ Exception -> 0x0121 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0091 A[Catch:{ Exception -> 0x0121 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009c A[Catch:{ Exception -> 0x0121 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009f A[Catch:{ Exception -> 0x0121 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c9 A[Catch:{ Exception -> 0x0121 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            java.lang.String r2 = "0"
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x001b
            if (r1 != r3) goto L_0x0013
            kotlin.ResultKt.b(r12)     // Catch:{ Exception -> 0x0121 }
            goto L_0x00de
        L_0x0013:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x001b:
            kotlin.ResultKt.b(r12)
            lg.a$a r5 = lg.a.f27369a     // Catch:{ Exception -> 0x0121 }
            java.lang.String r6 = "MovieDetailViewModel"
            boolean r12 = r11.$useName     // Catch:{ Exception -> 0x0121 }
            java.lang.String r1 = r11.$requestKey     // Catch:{ Exception -> 0x0121 }
            java.lang.Integer r7 = r11.$subjectType     // Catch:{ Exception -> 0x0121 }
            int r8 = r11.$page     // Catch:{ Exception -> 0x0121 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0121 }
            r9.<init>()     // Catch:{ Exception -> 0x0121 }
            java.lang.String r10 = "fetchLocalRec,useName:"
            r9.append(r10)     // Catch:{ Exception -> 0x0121 }
            r9.append(r12)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r12 = ", requestKey:"
            r9.append(r12)     // Catch:{ Exception -> 0x0121 }
            r9.append(r1)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r12 = ",subjectType"
            r9.append(r12)     // Catch:{ Exception -> 0x0121 }
            r9.append(r7)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r12 = ", page:"
            r9.append(r12)     // Catch:{ Exception -> 0x0121 }
            r9.append(r8)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r7 = r9.toString()     // Catch:{ Exception -> 0x0121 }
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0121 }
            java.lang.Integer r12 = r11.$subjectType     // Catch:{ Exception -> 0x0121 }
            com.transsion.moviedetailapi.SubjectType r1 = com.transsion.moviedetailapi.SubjectType.MUSIC     // Catch:{ Exception -> 0x0121 }
            int r1 = r1.getValue()     // Catch:{ Exception -> 0x0121 }
            r5 = 8
            if (r12 != 0) goto L_0x0066
            goto L_0x006c
        L_0x0066:
            int r12 = r12.intValue()     // Catch:{ Exception -> 0x0121 }
            if (r12 == r1) goto L_0x0084
        L_0x006c:
            java.lang.Integer r12 = r11.$subjectType     // Catch:{ Exception -> 0x0121 }
            com.transsion.moviedetailapi.SubjectType r1 = com.transsion.moviedetailapi.SubjectType.EDUCATION     // Catch:{ Exception -> 0x0121 }
            int r1 = r1.getValue()     // Catch:{ Exception -> 0x0121 }
            if (r12 != 0) goto L_0x0077
            goto L_0x007e
        L_0x0077:
            int r12 = r12.intValue()     // Catch:{ Exception -> 0x0121 }
            if (r12 != r1) goto L_0x007e
            goto L_0x0084
        L_0x007e:
            boolean r12 = r11.$isTablet     // Catch:{ Exception -> 0x0121 }
            if (r12 == 0) goto L_0x0083
            goto L_0x0084
        L_0x0083:
            r5 = 6
        L_0x0084:
            com.google.gson.JsonObject r12 = new com.google.gson.JsonObject     // Catch:{ Exception -> 0x0121 }
            r12.<init>()     // Catch:{ Exception -> 0x0121 }
            java.lang.String r1 = "subjectId"
            boolean r6 = r11.$useName     // Catch:{ Exception -> 0x0121 }
            if (r6 == 0) goto L_0x0091
            r6 = r2
            goto L_0x0093
        L_0x0091:
            java.lang.String r6 = r11.$requestKey     // Catch:{ Exception -> 0x0121 }
        L_0x0093:
            r12.addProperty((java.lang.String) r1, (java.lang.String) r6)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r1 = "name"
            boolean r6 = r11.$useName     // Catch:{ Exception -> 0x0121 }
            if (r6 == 0) goto L_0x009f
            java.lang.String r6 = r11.$requestKey     // Catch:{ Exception -> 0x0121 }
            goto L_0x00a1
        L_0x009f:
            java.lang.String r6 = ""
        L_0x00a1:
            r12.addProperty((java.lang.String) r1, (java.lang.String) r6)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r1 = "page"
            int r6 = r11.$page     // Catch:{ Exception -> 0x0121 }
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)     // Catch:{ Exception -> 0x0121 }
            r12.addProperty((java.lang.String) r1, (java.lang.Number) r6)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r1 = "perPage"
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)     // Catch:{ Exception -> 0x0121 }
            r12.addProperty((java.lang.String) r1, (java.lang.Number) r5)     // Catch:{ Exception -> 0x0121 }
            bh.b$a r1 = bh.b.f21719a     // Catch:{ Exception -> 0x0121 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x0121 }
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r12, r5)     // Catch:{ Exception -> 0x0121 }
            okhttp3.RequestBody r12 = r1.a(r12)     // Catch:{ Exception -> 0x0121 }
            if (r12 == 0) goto L_0x00fb
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r1 = r11.this$0     // Catch:{ Exception -> 0x0121 }
            fn.a r1 = r1.N()     // Catch:{ Exception -> 0x0121 }
            vg.a$a r5 = vg.a.f27554a     // Catch:{ Exception -> 0x0121 }
            java.lang.String r5 = r5.a()     // Catch:{ Exception -> 0x0121 }
            r11.label = r3     // Catch:{ Exception -> 0x0121 }
            java.lang.Object r12 = r1.h(r5, r12, r11)     // Catch:{ Exception -> 0x0121 }
            if (r12 != r0) goto L_0x00de
            return r0
        L_0x00de:
            com.tn.lib.net.bean.BaseDto r12 = (com.tn.lib.net.bean.BaseDto) r12     // Catch:{ Exception -> 0x0121 }
            if (r12 == 0) goto L_0x00fb
            java.lang.String r0 = r12.getCode()     // Catch:{ Exception -> 0x0121 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 == 0) goto L_0x00f3
            java.lang.Object r12 = r12.getData()     // Catch:{ Exception -> 0x0121 }
            com.transsion.postdetail.bean.ForYouBean r12 = (com.transsion.postdetail.bean.ForYouBean) r12     // Catch:{ Exception -> 0x0121 }
            goto L_0x00f4
        L_0x00f3:
            r12 = r4
        L_0x00f4:
            if (r12 == 0) goto L_0x00fb
            java.util.List r12 = r12.getItems()     // Catch:{ Exception -> 0x0121 }
            goto L_0x00fc
        L_0x00fb:
            r12 = r4
        L_0x00fc:
            lg.a$a r5 = lg.a.f27369a     // Catch:{ Exception -> 0x0121 }
            java.lang.String r6 = "MovieDetailViewModel"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0121 }
            r0.<init>()     // Catch:{ Exception -> 0x0121 }
            java.lang.String r1 = "fetchLocalRec,items: "
            r0.append(r1)     // Catch:{ Exception -> 0x0121 }
            r0.append(r12)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r7 = r0.toString()     // Catch:{ Exception -> 0x0121 }
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0121 }
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r0 = r11.this$0     // Catch:{ Exception -> 0x0121 }
            androidx.lifecycle.b0 r0 = r0.f56345j     // Catch:{ Exception -> 0x0121 }
            r0.n(r12)     // Catch:{ Exception -> 0x0121 }
            goto L_0x012a
        L_0x0121:
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r12 = r11.this$0
            androidx.lifecycle.b0 r12 = r12.f56345j
            r12.n(r4)
        L_0x012a:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.viewmodel.MovieDetailViewModel$fetchLocalRec$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MovieDetailViewModel$fetchLocalRec$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
