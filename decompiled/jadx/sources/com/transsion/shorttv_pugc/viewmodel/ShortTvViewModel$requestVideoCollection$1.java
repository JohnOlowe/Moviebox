package com.transsion.shorttv_pugc.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestVideoCollection$1", f = "ShortTvViewModel.kt", l = {255, 256, 259}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$requestVideoCollection$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $startPosition;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$requestVideoCollection$1(String str, int i11, int i12, ShortTvViewModel shortTvViewModel, Continuation<? super ShortTvViewModel$requestVideoCollection$1> continuation) {
        super(2, continuation);
        this.$collectionId = str;
        this.$startPosition = i11;
        this.$endPosition = i12;
        this.this$0 = shortTvViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvViewModel$requestVideoCollection$1 shortTvViewModel$requestVideoCollection$1 = new ShortTvViewModel$requestVideoCollection$1(this.$collectionId, this.$startPosition, this.$endPosition, this.this$0, continuation);
        shortTvViewModel$requestVideoCollection$1.L$0 = obj;
        return shortTvViewModel$requestVideoCollection$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v2, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v4, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v9, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: java.util.List} */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0333, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0235, code lost:
        if (r0 == null) goto L_0x0237;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        r0 = th;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:6:0x0034, B:45:0x0188] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0210 A[Catch:{ all -> 0x0333, all -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0261 A[Catch:{ all -> 0x0333, all -> 0x0039 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x027c A[Catch:{ all -> 0x0333, all -> 0x0039 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            r24 = this;
            r11 = r24
            r0 = 1
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r13 = 0
            r14 = 10
            r15 = 3
            r10 = 2
            r16 = 0
            if (r1 == 0) goto L_0x0087
            if (r1 == r0) goto L_0x0065
            if (r1 == r10) goto L_0x0044
            if (r1 != r15) goto L_0x003c
            java.lang.Object r1 = r11.L$6
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1
            java.lang.Object r2 = r11.L$5
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList r2 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideoList) r2
            java.lang.Object r3 = r11.L$4
            kotlinx.coroutines.n0 r3 = (kotlinx.coroutines.n0) r3
            java.lang.Object r3 = r11.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r11.L$2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r4 = (com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel) r4
            java.lang.Object r5 = r11.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r11.L$0
            kotlin.jvm.internal.Ref$IntRef r6 = (kotlin.jvm.internal.Ref.IntRef) r6
            kotlin.ResultKt.b(r25)     // Catch:{ all -> 0x0039 }
            goto L_0x0262
        L_0x0039:
            r0 = move-exception
            goto L_0x0348
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0044:
            java.lang.Object r1 = r11.L$5
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList r1 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideoList) r1
            java.lang.Object r2 = r11.L$4
            kotlinx.coroutines.n0 r2 = (kotlinx.coroutines.n0) r2
            java.lang.Object r3 = r11.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r11.L$2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r4 = (com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel) r4
            java.lang.Object r5 = r11.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r11.L$0
            kotlin.jvm.internal.Ref$IntRef r6 = (kotlin.jvm.internal.Ref.IntRef) r6
            kotlin.ResultKt.b(r25)     // Catch:{ all -> 0x0039 }
            r0 = r25
            r8 = r2
            r2 = r1
            goto L_0x0207
        L_0x0065:
            java.lang.Object r1 = r11.L$4
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            java.lang.Object r2 = r11.L$3
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r11.L$2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r3 = (com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel) r3
            java.lang.Object r4 = r11.L$1
            r5 = r4
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r11.L$0
            kotlin.jvm.internal.Ref$IntRef r4 = (kotlin.jvm.internal.Ref.IntRef) r4
            kotlin.ResultKt.b(r25)     // Catch:{ all -> 0x0039 }
            r8 = r1
            r7 = r2
            r9 = r3
            r6 = r5
            r0 = r10
            r1 = r25
            r10 = r4
            goto L_0x0199
        L_0x0087:
            kotlin.ResultKt.b(r25)
            java.lang.Object r1 = r11.L$0
            r9 = r1
            kotlinx.coroutines.n0 r9 = (kotlinx.coroutines.n0) r9
            java.lang.String r1 = r11.$collectionId
            if (r1 == 0) goto L_0x03b8
            int r1 = r1.length()
            if (r1 != 0) goto L_0x009b
            goto L_0x03b8
        L_0x009b:
            kotlin.jvm.internal.Ref$IntRef r8 = new kotlin.jvm.internal.Ref$IntRef
            r8.<init>()
            int r1 = r11.$startPosition
            int r1 = java.lang.Math.max(r0, r1)
            r8.element = r1
            int r4 = r11.$endPosition
            if (r1 != 0) goto L_0x00b1
            if (r4 != 0) goto L_0x00b1
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00b1:
            if (r1 <= r4) goto L_0x00b6
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00b6:
            lg.a$a r17 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "requestVideoCollection, startPosition: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = ", endPosition: "
            r2.append(r1)
            r2.append(r4)
            java.lang.String r19 = r2.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "ShortTvViewModel"
            r20 = 0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r11.this$0
            java.util.List r1 = r1.z()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = kotlin.collections.CollectionsKt.v(r1, r14)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L_0x00f1:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0109
            java.lang.Object r3 = r1.next()
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r3 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r3
            int r3 = r3.getEp()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            r2.add(r3)
            goto L_0x00f1
        L_0x0109:
            java.util.Set r1 = kotlin.collections.CollectionsKt.W0(r2)
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            int r3 = r8.element
            r2.<init>(r3, r4)
            java.util.Set r2 = kotlin.collections.CollectionsKt.W0(r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            r2 = r1 ^ 1
            lg.a$a r17 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "isDifferent: "
            r3.append(r5)
            r3.append(r2)
            java.lang.String r19 = r3.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "ShortTvViewModel"
            r20 = 0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            if (r1 == 0) goto L_0x0141
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0141:
            nh.m r1 = nh.m.f34545a
            boolean r1 = r1.e()
            if (r1 == 0) goto L_0x03a0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r6 = r11.this$0
            java.lang.String r5 = r11.$collectionId
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0344 }
            rt.a r1 = r6.f66674a     // Catch:{ all -> 0x0344 }
            int r3 = r8.element     // Catch:{ all -> 0x0344 }
            r11.L$0 = r8     // Catch:{ all -> 0x0344 }
            r11.L$1 = r7     // Catch:{ all -> 0x0344 }
            r11.L$2 = r6     // Catch:{ all -> 0x0344 }
            r11.L$3 = r5     // Catch:{ all -> 0x0344 }
            r11.L$4 = r9     // Catch:{ all -> 0x0344 }
            r11.label = r0     // Catch:{ all -> 0x0344 }
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 56
            r21 = 0
            r2 = r5
            r22 = r5
            r5 = r17
            r17 = r6
            r6 = r18
            r18 = r7
            r7 = r19
            r19 = r8
            r8 = r24
            r23 = r9
            r9 = r20
            r0 = r10
            r10 = r21
            java.lang.Object r1 = rt.a.C0840a.e(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0333 }
            if (r1 != r12) goto L_0x018f
            return r12
        L_0x018f:
            r9 = r17
            r6 = r18
            r10 = r19
            r7 = r22
            r8 = r23
        L_0x0199:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0337 }
            java.lang.Object r1 = r1.getData()     // Catch:{ all -> 0x0337 }
            r5 = r1
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList r5 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideoList) r5     // Catch:{ all -> 0x0337 }
            if (r5 == 0) goto L_0x033b
            rt.a r1 = r9.f66674a     // Catch:{ all -> 0x0337 }
            java.util.List r2 = r5.getItems()     // Catch:{ all -> 0x0337 }
            if (r2 == 0) goto L_0x01de
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x01d1 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x01d1 }
            int r4 = kotlin.collections.CollectionsKt.v(r2, r14)     // Catch:{ all -> 0x01d1 }
            r3.<init>(r4)     // Catch:{ all -> 0x01d1 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x01d1 }
        L_0x01bd:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x01d1 }
            if (r4 == 0) goto L_0x01d5
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x01d1 }
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r4 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r4     // Catch:{ all -> 0x01d1 }
            java.lang.String r4 = r4.getUgcVideoId()     // Catch:{ all -> 0x01d1 }
            r3.add(r4)     // Catch:{ all -> 0x01d1 }
            goto L_0x01bd
        L_0x01d1:
            r0 = move-exception
            r5 = r6
            goto L_0x0348
        L_0x01d5:
            java.lang.String[] r2 = new java.lang.String[r13]     // Catch:{ all -> 0x01d1 }
            java.lang.Object[] r2 = r3.toArray(r2)     // Catch:{ all -> 0x01d1 }
            java.lang.String[] r2 = (java.lang.String[]) r2     // Catch:{ all -> 0x01d1 }
            goto L_0x01e0
        L_0x01de:
            r2 = r16
        L_0x01e0:
            r11.L$0 = r10     // Catch:{ all -> 0x0337 }
            r11.L$1 = r6     // Catch:{ all -> 0x0337 }
            r11.L$2 = r9     // Catch:{ all -> 0x0337 }
            r11.L$3 = r7     // Catch:{ all -> 0x0337 }
            r11.L$4 = r8     // Catch:{ all -> 0x0337 }
            r11.L$5 = r5     // Catch:{ all -> 0x0337 }
            r11.label = r0     // Catch:{ all -> 0x0337 }
            r3 = 0
            r0 = 2
            r14 = 0
            r4 = r24
            r17 = r5
            r5 = r0
            r18 = r6
            r6 = r14
            java.lang.Object r0 = rt.a.C0840a.d(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0333 }
            if (r0 != r12) goto L_0x0200
            return r12
        L_0x0200:
            r3 = r7
            r4 = r9
            r6 = r10
            r2 = r17
            r5 = r18
        L_0x0207:
            r1 = r0
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0039 }
            java.util.List r0 = r2.getItems()     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x0237
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x0039 }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x0039 }
            r7.<init>()     // Catch:{ all -> 0x0039 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0039 }
        L_0x021b:
            boolean r9 = r0.hasNext()     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x0231
            java.lang.Object r9 = r0.next()     // Catch:{ all -> 0x0039 }
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r9 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r9     // Catch:{ all -> 0x0039 }
            java.lang.String r9 = r9.getUgcVideoId()     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x021b
            r7.add(r9)     // Catch:{ all -> 0x0039 }
            goto L_0x021b
        L_0x0231:
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r7)     // Catch:{ all -> 0x0039 }
            if (r0 != 0) goto L_0x023c
        L_0x0237:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0039 }
            r0.<init>()     // Catch:{ all -> 0x0039 }
        L_0x023c:
            r7 = r0
            java.util.Collection r7 = (java.util.Collection) r7     // Catch:{ all -> 0x0039 }
            boolean r7 = r7.isEmpty()     // Catch:{ all -> 0x0039 }
            if (r7 != 0) goto L_0x0262
            st.f r7 = r4.O()     // Catch:{ all -> 0x0039 }
            if (r7 == 0) goto L_0x0262
            r11.L$0 = r6     // Catch:{ all -> 0x0039 }
            r11.L$1 = r5     // Catch:{ all -> 0x0039 }
            r11.L$2 = r4     // Catch:{ all -> 0x0039 }
            r11.L$3 = r3     // Catch:{ all -> 0x0039 }
            r11.L$4 = r8     // Catch:{ all -> 0x0039 }
            r11.L$5 = r2     // Catch:{ all -> 0x0039 }
            r11.L$6 = r1     // Catch:{ all -> 0x0039 }
            r11.label = r15     // Catch:{ all -> 0x0039 }
            java.lang.Object r0 = r7.a(r3, r0, r11)     // Catch:{ all -> 0x0039 }
            if (r0 != r12) goto L_0x0262
            return r12
        L_0x0262:
            java.lang.Object r0 = r1.getData()     // Catch:{ all -> 0x0039 }
            com.transsion.shorttv_pugc.ShorttvModel$PlayMultiDto r0 = (com.transsion.shorttv_pugc.ShorttvModel.PlayMultiDto) r0     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x033f
            java.util.List r0 = r0.getItems()     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x033f
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x0039 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0039 }
        L_0x0276:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0330
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0039 }
            r7 = 1
            int r8 = r13 + 1
            if (r13 >= 0) goto L_0x0288
            kotlin.collections.CollectionsKt.u()     // Catch:{ all -> 0x0039 }
        L_0x0288:
            com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem r1 = (com.transsion.shorttv_pugc.ShorttvModel.PlayStreamItem) r1     // Catch:{ all -> 0x0039 }
            java.util.List r7 = r2.getItems()     // Catch:{ all -> 0x0039 }
            if (r7 == 0) goto L_0x032c
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch:{ all -> 0x0039 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x0039 }
        L_0x0296:
            boolean r9 = r7.hasNext()     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x02b2
            java.lang.Object r9 = r7.next()     // Catch:{ all -> 0x0039 }
            r10 = r9
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r10 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r10     // Catch:{ all -> 0x0039 }
            java.lang.String r10 = r10.getUgcVideoId()     // Catch:{ all -> 0x0039 }
            java.lang.String r12 = r1.getUgcVideoId()     // Catch:{ all -> 0x0039 }
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r12)     // Catch:{ all -> 0x0039 }
            if (r10 == 0) goto L_0x0296
            goto L_0x02b4
        L_0x02b2:
            r9 = r16
        L_0x02b4:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r9 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r9     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x032c
            com.transsion.shorttv_pugc.ShorttvModel$FirstImage r7 = r1.getFirstImage()     // Catch:{ all -> 0x0039 }
            r9.overrideCoverByFirstImage(r7)     // Catch:{ all -> 0x0039 }
            int r7 = r9.getEp()     // Catch:{ all -> 0x0039 }
            r10 = -1
            if (r7 != r10) goto L_0x02ea
            java.lang.String r7 = r4.q()     // Catch:{ all -> 0x0039 }
            java.util.List r10 = r4.p()     // Catch:{ all -> 0x0039 }
            int r10 = r10.size()     // Catch:{ all -> 0x0039 }
            int r12 = r6.element     // Catch:{ all -> 0x0039 }
            r13 = 1
            int r14 = r12 + 1
            r6.element = r14     // Catch:{ all -> 0x0039 }
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection r14 = new com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection     // Catch:{ all -> 0x0039 }
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r10)     // Catch:{ all -> 0x0039 }
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.d(r12)     // Catch:{ all -> 0x0039 }
            r14.<init>(r3, r10, r12, r7)     // Catch:{ all -> 0x0039 }
            r9.setBelongToCollection(r14)     // Catch:{ all -> 0x0039 }
            goto L_0x02eb
        L_0x02ea:
            r13 = 1
        L_0x02eb:
            java.util.List r7 = r4.v()     // Catch:{ all -> 0x0039 }
            if (r7 == 0) goto L_0x0321
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch:{ all -> 0x0039 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x0039 }
        L_0x02f7:
            boolean r10 = r7.hasNext()     // Catch:{ all -> 0x0039 }
            if (r10 == 0) goto L_0x0313
            java.lang.Object r10 = r7.next()     // Catch:{ all -> 0x0039 }
            r12 = r10
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r12 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r12     // Catch:{ all -> 0x0039 }
            java.lang.String r12 = r12.getUgcVideoId()     // Catch:{ all -> 0x0039 }
            java.lang.String r14 = r9.getUgcVideoId()     // Catch:{ all -> 0x0039 }
            boolean r12 = kotlin.jvm.internal.Intrinsics.c(r12, r14)     // Catch:{ all -> 0x0039 }
            if (r12 == 0) goto L_0x02f7
            goto L_0x0315
        L_0x0313:
            r10 = r16
        L_0x0315:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r10 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r10     // Catch:{ all -> 0x0039 }
            if (r10 == 0) goto L_0x0321
            java.lang.String r1 = r10.getPlayUrl()     // Catch:{ all -> 0x0039 }
            r9.setPlayUrl(r1)     // Catch:{ all -> 0x0039 }
            goto L_0x0328
        L_0x0321:
            java.util.List r1 = r1.getResources()     // Catch:{ all -> 0x0039 }
            r9.setStreams(r1)     // Catch:{ all -> 0x0039 }
        L_0x0328:
            r5.add(r9)     // Catch:{ all -> 0x0039 }
            goto L_0x032d
        L_0x032c:
            r13 = 1
        L_0x032d:
            r13 = r8
            goto L_0x0276
        L_0x0330:
            kotlin.Unit r16 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0039 }
            goto L_0x033f
        L_0x0333:
            r0 = move-exception
        L_0x0334:
            r5 = r18
            goto L_0x0348
        L_0x0337:
            r0 = move-exception
            r18 = r6
            goto L_0x0334
        L_0x033b:
            r18 = r6
            r5 = r18
        L_0x033f:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r16)     // Catch:{ all -> 0x0039 }
            goto L_0x0352
        L_0x0344:
            r0 = move-exception
            r18 = r7
            goto L_0x0334
        L_0x0348:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0352:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r11.this$0
            boolean r2 = kotlin.Result.m8isSuccessimpl(r0)
            if (r2 == 0) goto L_0x0399
            r2 = r0
            kotlin.Unit r2 = (kotlin.Unit) r2
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L_0x0377
            androidx.lifecycle.b0 r0 = r1.f66695v
            ot.b$a r2 = ot.b.a.f76110a
            java.util.List r1 = r1.v()
            kotlin.Pair r1 = kotlin.TuplesKt.a(r2, r1)
            r0.n(r1)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0377:
            java.util.List r2 = r1.v()
            com.transsion.shorttv_pugc.utils.ShortTvExtKt.u(r5, r2)
            java.util.List r2 = r1.z()
            com.transsion.shorttv_pugc.utils.ShortTvExtKt.h(r2, r5)
            java.util.List r2 = r1.p()
            com.transsion.shorttv_pugc.utils.ShortTvExtKt.e(r2, r5)
            androidx.lifecycle.b0 r1 = r1.f66695v
            ot.b$b r2 = ot.b.C0834b.f76111a
            kotlin.Pair r2 = kotlin.TuplesKt.a(r2, r5)
            r1.n(r2)
        L_0x0399:
            kotlin.Result.m4exceptionOrNullimpl(r0)
            kotlin.Result.m0boximpl(r0)
            goto L_0x03b5
        L_0x03a0:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r0 = r11.this$0
            androidx.lifecycle.b0 r0 = r0.f66695v
            ot.b$a r1 = ot.b.a.f76110a
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r2 = r11.this$0
            java.util.List r2 = r2.v()
            kotlin.Pair r1 = kotlin.TuplesKt.a(r1, r2)
            r0.n(r1)
        L_0x03b5:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x03b8:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestVideoCollection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$requestVideoCollection$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
