package com.transsion.shorttv.ui.fragment.download;

import java.util.Map;
import js.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1", f = "ShortTVDownloadReFragment.kt", l = {1024, 1027, 1030, 1033, 1038}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ Ref.ObjectRef<Map<Integer, d>> $selectMap;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean z10, Ref.ObjectRef<Map<Integer, d>> objectRef, Continuation<? super ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTVDownloadReFragment;
        this.$isSelected = z10;
        this.$selectMap = objectRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(this.this$0, this.$isSelected, this.$selectMap, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0121 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0165 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 100
            r7 = 5
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            if (r2 == 0) goto L_0x0065
            if (r2 == r11) goto L_0x0056
            if (r2 == r10) goto L_0x0047
            if (r2 == r9) goto L_0x0038
            if (r2 == r8) goto L_0x0028
            if (r2 != r7) goto L_0x0020
            kotlin.ResultKt.b(r20)
            goto L_0x01ad
        L_0x0020:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0028:
            int r2 = r0.I$1
            int r12 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r20)
            r6 = r8
            goto L_0x0127
        L_0x0038:
            int r2 = r0.I$1
            int r12 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r20)
            goto L_0x0154
        L_0x0047:
            int r2 = r0.I$1
            int r12 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r20)
            goto L_0x0122
        L_0x0056:
            int r2 = r0.I$1
            int r12 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r20)
            goto L_0x0111
        L_0x0065:
            kotlin.ResultKt.b(r20)
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r12 = r0.this$0
            com.transsion.shorttv.ui.adapter.ShortTvDownloadEpListAdapter r12 = r12.f65540r
            r13 = 0
            if (r12 == 0) goto L_0x0081
            java.util.List r12 = r12.getData()
            if (r12 == 0) goto L_0x0081
            int r12 = r12.size()
            goto L_0x0082
        L_0x0081:
            r12 = r13
        L_0x0082:
            r14 = 0
        L_0x0084:
            r5 = 0
            if (r13 >= r12) goto L_0x016c
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r6 = r0.this$0
            com.transsion.shorttv.ui.adapter.ShortTvDownloadEpListAdapter r6 = r6.f65540r
            if (r6 == 0) goto L_0x009c
            java.util.List r6 = r6.getData()
            if (r6 == 0) goto L_0x009c
            java.lang.Object r6 = kotlin.collections.CollectionsKt.l0(r6, r13)
            js.d r6 = (js.d) r6
            goto L_0x009d
        L_0x009c:
            r6 = r5
        L_0x009d:
            if (r6 == 0) goto L_0x00e9
            boolean r16 = r6.c()
            if (r16 != 0) goto L_0x00e9
            boolean r7 = r0.$isSelected
            r6.g(r7)
            boolean r7 = r0.$isSelected
            if (r7 == 0) goto L_0x00dc
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r7 = r0.this$0
            java.util.Map r7 = r7.f65542t
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            java.lang.Object r7 = r7.get(r8)
            com.transsion.shorttv.bean.DownloadItem r7 = (com.transsion.shorttv.bean.DownloadItem) r7
            if (r7 == 0) goto L_0x00cb
            java.lang.Long r7 = r7.getSize()
            if (r7 == 0) goto L_0x00cb
            long r7 = r7.longValue()
            goto L_0x00cd
        L_0x00cb:
            r7 = 0
        L_0x00cd:
            long r14 = r14 + r7
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            kotlin.jvm.internal.Ref$ObjectRef<java.util.Map<java.lang.Integer, js.d>> r8 = r0.$selectMap
            T r8 = r8.element
            java.util.Map r8 = (java.util.Map) r8
            r8.put(r7, r6)
            goto L_0x00e9
        L_0x00dc:
            kotlin.jvm.internal.Ref$ObjectRef<java.util.Map<java.lang.Integer, js.d>> r6 = r0.$selectMap
            T r6 = r6.element
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            r6.remove(r7)
        L_0x00e9:
            int r6 = r13 + 1
            int r6 = r6 % 30
            if (r6 != 0) goto L_0x012e
            kotlinx.coroutines.a2 r6 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$1 r7 = new com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$1
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r8 = r0.this$0
            r7.<init>(r8, r2, r5)
            r0.L$0 = r2
            r0.J$0 = r14
            r0.I$0 = r12
            r0.I$1 = r13
            r0.label = r11
            java.lang.Object r5 = kotlinx.coroutines.i.g(r6, r7, r0)
            if (r5 != r1) goto L_0x010b
            return r1
        L_0x010b:
            r17 = r14
            r15 = r2
            r2 = r13
            r13 = r17
        L_0x0111:
            r0.L$0 = r15
            r0.J$0 = r13
            r0.I$0 = r12
            r0.I$1 = r2
            r0.label = r10
            java.lang.Object r5 = kotlinx.coroutines.u0.a(r3, r0)
            if (r5 != r1) goto L_0x0122
            return r1
        L_0x0122:
            int r5 = r2 + 1
            r15.element = r5
            r6 = 4
        L_0x0127:
            r17 = r13
            r13 = r2
            r2 = r15
            r14 = r17
            goto L_0x0167
        L_0x012e:
            int r6 = r12 + -1
            if (r13 != r6) goto L_0x0166
            kotlinx.coroutines.a2 r6 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2 r7 = new com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r8 = r0.this$0
            r7.<init>(r8, r2, r12, r5)
            r0.L$0 = r2
            r0.J$0 = r14
            r0.I$0 = r12
            r0.I$1 = r13
            r0.label = r9
            java.lang.Object r5 = kotlinx.coroutines.i.g(r6, r7, r0)
            if (r5 != r1) goto L_0x014e
            return r1
        L_0x014e:
            r17 = r14
            r15 = r2
            r2 = r13
            r13 = r17
        L_0x0154:
            r0.L$0 = r15
            r0.J$0 = r13
            r0.I$0 = r12
            r0.I$1 = r2
            r6 = 4
            r0.label = r6
            java.lang.Object r5 = kotlinx.coroutines.u0.a(r3, r0)
            if (r5 != r1) goto L_0x0127
            return r1
        L_0x0166:
            r6 = 4
        L_0x0167:
            int r13 = r13 + r11
            r8 = r6
            r7 = 5
            goto L_0x0084
        L_0x016c:
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r2 = r0.this$0
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r2 = r2.h0()
            if (r2 == 0) goto L_0x0181
            androidx.lifecycle.b0 r2 = r2.q()
            if (r2 == 0) goto L_0x0181
            kotlin.jvm.internal.Ref$ObjectRef<java.util.Map<java.lang.Integer, js.d>> r3 = r0.$selectMap
            T r3 = r3.element
            r2.n(r3)
        L_0x0181:
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r2 = r0.this$0
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r2 = r2.h0()
            if (r2 == 0) goto L_0x0196
            androidx.lifecycle.b0 r2 = r2.r()
            if (r2 == 0) goto L_0x0196
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r14)
            r2.n(r3)
        L_0x0196:
            kotlinx.coroutines.a2 r2 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3 r3 = new com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r0.this$0
            r3.<init>(r4, r5)
            r0.L$0 = r5
            r4 = 5
            r0.label = r4
            java.lang.Object r2 = kotlinx.coroutines.i.g(r2, r3, r0)
            if (r2 != r1) goto L_0x01ad
            return r1
        L_0x01ad:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
