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
@DebugMetadata(c = "com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1", f = "ShortTvViewModel.kt", l = {146, 156, 160, 161, 164}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$requestFirstVideo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $ugcVideoId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$requestFirstVideo$1(String str, ShortTvViewModel shortTvViewModel, String str2, String str3, Continuation<? super ShortTvViewModel$requestFirstVideo$1> continuation) {
        super(2, continuation);
        this.$ugcVideoId = str;
        this.this$0 = shortTvViewModel;
        this.$collectionId = str2;
        this.$subjectId = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvViewModel$requestFirstVideo$1(this.$ugcVideoId, this.this$0, this.$collectionId, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01cc A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L_0x006d
            if (r2 == r7) goto L_0x0063
            if (r2 == r6) goto L_0x004f
            if (r2 == r5) goto L_0x003f
            if (r2 == r4) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            java.lang.Object r1 = r0.L$1
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r1 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r1
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.b(r19)
            goto L_0x01c7
        L_0x0027:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x002f:
            java.lang.Object r2 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.b(r19)
            r6 = r4
            r4 = r19
            goto L_0x017e
        L_0x003f:
            java.lang.Object r2 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            kotlin.ResultKt.b(r19)
            r6 = r5
            r5 = r19
            goto L_0x015a
        L_0x004f:
            java.lang.Object r2 = r0.L$2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r2 = (com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel) r2
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            kotlin.ResultKt.b(r19)
            r7 = r6
            r6 = r19
            goto L_0x00e8
        L_0x0063:
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.b(r19)
            r7 = r19
            goto L_0x0090
        L_0x006d:
            kotlin.ResultKt.b(r19)
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            java.lang.String r9 = r0.$ugcVideoId
            r2.element = r9
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r9 = r0.this$0
            st.f r9 = r9.O()
            if (r9 == 0) goto L_0x0093
            T r10 = r2.element
            java.lang.String r10 = (java.lang.String) r10
            r0.L$0 = r2
            r0.label = r7
            java.lang.Object r7 = r9.c(r10, r0)
            if (r7 != r1) goto L_0x0090
            return r1
        L_0x0090:
            com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean r7 = (com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean) r7
            goto L_0x0094
        L_0x0093:
            r7 = r8
        L_0x0094:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r9 = r0.this$0
            boolean r9 = r9.U()
            if (r9 == 0) goto L_0x00ad
            if (r7 == 0) goto L_0x00a3
            java.lang.String r9 = r7.getUgcVideoId()
            goto L_0x00a4
        L_0x00a3:
            r9 = r8
        L_0x00a4:
            java.lang.String r10 = r0.$ugcVideoId
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r10)
            if (r9 != 0) goto L_0x00ad
            r7 = r8
        L_0x00ad:
            if (r7 == 0) goto L_0x00be
            java.lang.String r9 = r7.getUgcVideoId()
            r2.element = r9
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r9 = r0.this$0
            androidx.lifecycle.b0 r9 = r9.f66691r
            r9.q(r7)
        L_0x00be:
            java.lang.String r9 = r0.$collectionId
            if (r9 != 0) goto L_0x00ca
            if (r7 == 0) goto L_0x00c9
            java.lang.String r9 = r7.getCollectionId()
            goto L_0x00ca
        L_0x00c9:
            r9 = r8
        L_0x00ca:
            if (r9 == 0) goto L_0x0102
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r7 = r0.this$0
            st.c r10 = r7.L()
            if (r10 == 0) goto L_0x00f8
            r0.L$0 = r2
            r0.L$1 = r9
            r0.L$2 = r7
            r0.label = r6
            java.lang.Object r6 = r10.b(r9, r0)
            if (r6 != r1) goto L_0x00e3
            return r1
        L_0x00e3:
            r17 = r7
            r7 = r2
            r2 = r17
        L_0x00e8:
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L_0x00f3
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r6 = kotlin.collections.CollectionsKt.U0(r6)
            goto L_0x00fe
        L_0x00f3:
            r17 = r7
            r7 = r2
            r2 = r17
        L_0x00f8:
            r6 = r8
            r17 = r7
            r7 = r2
            r2 = r17
        L_0x00fe:
            r2.f0(r6)
            r2 = r7
        L_0x0102:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r7 = r0.this$0
            java.util.List r7 = r7.v()
            if (r7 == 0) goto L_0x013a
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x0115:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x012f
            java.lang.Object r9 = r7.next()
            r10 = r9
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r10 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r10
            java.lang.String r10 = r10.getUgcVideoId()
            T r11 = r2.element
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r11)
            if (r10 == 0) goto L_0x0115
            goto L_0x0130
        L_0x012f:
            r9 = r8
        L_0x0130:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r9 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r9
            if (r9 != 0) goto L_0x0135
            goto L_0x013a
        L_0x0135:
            r12 = r2
            r2 = r6
            r5 = r9
            goto L_0x019f
        L_0x013a:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r7 = r0.this$0
            st.c r7 = r7.L()
            if (r7 == 0) goto L_0x015d
            T r9 = r2.element
            java.lang.String r9 = (java.lang.String) r9
            r0.L$0 = r2
            r0.L$1 = r6
            r0.L$2 = r8
            r0.label = r5
            java.lang.Object r5 = r7.e(r9, r0)
            if (r5 != r1) goto L_0x0155
            return r1
        L_0x0155:
            r17 = r6
            r6 = r2
            r2 = r17
        L_0x015a:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r5 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r5
            goto L_0x0163
        L_0x015d:
            r5 = r8
            r17 = r6
            r6 = r2
            r2 = r17
        L_0x0163:
            if (r5 != 0) goto L_0x019e
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r5 = r0.this$0
            st.c r5 = r5.L()
            if (r5 == 0) goto L_0x0184
            java.lang.String r7 = r0.$ugcVideoId
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r4 = r5.e(r7, r0)
            if (r4 != r1) goto L_0x017e
            return r1
        L_0x017e:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r4 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r4
            r5 = r4
            r4 = r2
            r2 = r6
            goto L_0x0187
        L_0x0184:
            r4 = r2
            r2 = r6
            r5 = r8
        L_0x0187:
            if (r5 != 0) goto L_0x0197
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r5 = r0.this$0
            java.util.List r5 = r5.v()
            if (r5 == 0) goto L_0x019a
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r5)
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r5 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r5
        L_0x0197:
            r12 = r2
            r2 = r4
            goto L_0x019f
        L_0x019a:
            r12 = r2
            r2 = r4
            r5 = r8
            goto L_0x019f
        L_0x019e:
            r12 = r6
        L_0x019f:
            nh.m r4 = nh.m.f34545a
            boolean r4 = r4.e()
            if (r4 == 0) goto L_0x01c8
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$2 r4 = new com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r11 = r0.this$0
            java.lang.String r13 = r0.$collectionId
            java.lang.String r14 = r0.$subjectId
            r16 = 0
            r9 = r4
            r10 = r2
            r15 = r5
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r0.L$0 = r2
            r0.L$1 = r5
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r3 = kotlinx.coroutines.l2.c(r4, r0)
            if (r3 != r1) goto L_0x01c6
            return r1
        L_0x01c6:
            r1 = r5
        L_0x01c7:
            r5 = r1
        L_0x01c8:
            T r1 = r2.element
            if (r1 != 0) goto L_0x01fb
            if (r5 == 0) goto L_0x01f2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r0.this$0
            java.util.List r1 = r1.v()
            if (r1 == 0) goto L_0x01f2
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$invokeSuspend$$inlined$sortedBy$1 r2 = new com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$invokeSuspend$$inlined$sortedBy$1
            r2.<init>()
            java.util.List r1 = kotlin.collections.CollectionsKt.I0(r1, r2)
            if (r1 == 0) goto L_0x01f2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r2 = r0.this$0
            java.util.List r2 = r2.p()
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r2.addAll(r1)
            kotlin.coroutines.jvm.internal.Boxing.a(r1)
        L_0x01f2:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r0.this$0
            androidx.lifecycle.b0 r1 = r1.f66693t
            r1.n(r5)
        L_0x01fb:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$requestFirstVideo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
