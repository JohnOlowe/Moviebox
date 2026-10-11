package com.transsion.shorttv_pugc.ui.fragment.download;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.n0;
import ot.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1", f = "ShortTVDownloadReFragment.kt", l = {946, 949, 952, 955, 960}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ Ref.ObjectRef<Map<Integer, c>> $selectMap;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean z10, Ref.ObjectRef<Map<Integer, c>> objectRef, Continuation<? super ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTVDownloadReFragment;
        this.$isSelected = z10;
        this.$selectMap = objectRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(this.this$0, this.$isSelected, this.$selectMap, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0143 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x018c A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 100
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            if (r2 == 0) goto L_0x006b
            if (r2 == r12) goto L_0x005c
            if (r2 == r11) goto L_0x004d
            if (r2 == r10) goto L_0x0038
            if (r2 == r9) goto L_0x0028
            if (r2 != r8) goto L_0x0020
            kotlin.ResultKt.b(r19)
            goto L_0x01da
        L_0x0020:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0028:
            int r2 = r0.I$1
            int r13 = r0.I$0
            long r14 = r0.J$0
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r5 = (kotlin.jvm.internal.Ref.IntRef) r5
            kotlin.ResultKt.b(r19)
            r7 = r9
            goto L_0x018d
        L_0x0038:
            int r2 = r0.I$1
            int r5 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r19)
            r16 = r13
            r13 = r5
            r5 = r15
            r14 = r16
            goto L_0x017b
        L_0x004d:
            int r2 = r0.I$1
            int r5 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r19)
            goto L_0x0144
        L_0x005c:
            int r2 = r0.I$1
            int r5 = r0.I$0
            long r13 = r0.J$0
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            kotlin.ResultKt.b(r19)
            goto L_0x0133
        L_0x006b:
            kotlin.ResultKt.b(r19)
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r5 = r0.this$0
            int r5 = r5.f66422r
            r13 = 0
            r14 = 0
        L_0x007c:
            r6 = 0
            if (r13 >= r5) goto L_0x0199
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r7 = r0.this$0
            com.transsion.shorttv_pugc.ui.adapter.ShortTvDownloadEpListAdapter r7 = r7.f66421q
            if (r7 == 0) goto L_0x0092
            java.util.List r7 = r7.getData()
            if (r7 == 0) goto L_0x0092
            int r7 = r7.size()
            goto L_0x0093
        L_0x0092:
            r7 = 0
        L_0x0093:
            if (r13 >= r7) goto L_0x010a
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r7 = r0.this$0
            com.transsion.shorttv_pugc.ui.adapter.ShortTvDownloadEpListAdapter r7 = r7.f66421q
            if (r7 == 0) goto L_0x00aa
            java.util.List r7 = r7.getData()
            if (r7 == 0) goto L_0x00aa
            java.lang.Object r7 = r7.get(r13)
            ot.c r7 = (ot.c) r7
            goto L_0x00ab
        L_0x00aa:
            r7 = r6
        L_0x00ab:
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r8 = r0.this$0
            java.util.Map r8 = r8.f66424t
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            boolean r8 = r8.containsKey(r9)
            if (r8 == 0) goto L_0x010a
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r8 = r0.this$0
            java.util.Map r8 = r8.f66424t
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            java.lang.Object r8 = r8.get(r9)
            com.transsion.shorttv_pugc.bean.DownloadItem r8 = (com.transsion.shorttv_pugc.bean.DownloadItem) r8
            if (r8 == 0) goto L_0x00d4
            boolean r9 = r8.isUnable()
            if (r9 != r12) goto L_0x00d4
            goto L_0x010a
        L_0x00d4:
            if (r7 == 0) goto L_0x010a
            boolean r9 = r0.$isSelected
            r7.f(r9)
            boolean r9 = r0.$isSelected
            if (r9 == 0) goto L_0x00fd
            if (r8 == 0) goto L_0x00ec
            java.lang.Long r8 = r8.getSize()
            if (r8 == 0) goto L_0x00ec
            long r8 = r8.longValue()
            goto L_0x00ee
        L_0x00ec:
            r8 = 0
        L_0x00ee:
            long r14 = r14 + r8
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            kotlin.jvm.internal.Ref$ObjectRef<java.util.Map<java.lang.Integer, ot.c>> r9 = r0.$selectMap
            T r9 = r9.element
            java.util.Map r9 = (java.util.Map) r9
            r9.put(r8, r7)
            goto L_0x010a
        L_0x00fd:
            kotlin.jvm.internal.Ref$ObjectRef<java.util.Map<java.lang.Integer, ot.c>> r7 = r0.$selectMap
            T r7 = r7.element
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            r7.remove(r8)
        L_0x010a:
            int r7 = r13 + 1
            int r7 = r7 % 30
            if (r7 != 0) goto L_0x0151
            kotlinx.coroutines.a2 r7 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$1 r8 = new com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$1
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r9 = r0.this$0
            r8.<init>(r9, r2, r6)
            r0.L$0 = r2
            r0.J$0 = r14
            r0.I$0 = r13
            r0.I$1 = r5
            r0.label = r12
            java.lang.Object r6 = kotlinx.coroutines.i.g(r7, r8, r0)
            if (r6 != r1) goto L_0x012c
            return r1
        L_0x012c:
            r16 = r14
            r15 = r2
            r2 = r5
            r5 = r13
            r13 = r16
        L_0x0133:
            r0.L$0 = r15
            r0.J$0 = r13
            r0.I$0 = r5
            r0.I$1 = r2
            r0.label = r11
            java.lang.Object r6 = kotlinx.coroutines.u0.a(r3, r0)
            if (r6 != r1) goto L_0x0144
            return r1
        L_0x0144:
            int r6 = r5 + 1
            r15.element = r6
            r7 = 4
            r16 = r5
            r5 = r2
            r2 = r15
            r14 = r13
            r13 = r16
            goto L_0x0194
        L_0x0151:
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r7 = r0.this$0
            int r7 = r7.f66422r
            int r7 = r7 - r12
            if (r13 != r7) goto L_0x0193
            kotlinx.coroutines.a2 r7 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2 r8 = new com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r9 = r0.this$0
            r8.<init>(r9, r2, r6)
            r0.L$0 = r2
            r0.J$0 = r14
            r0.I$0 = r13
            r0.I$1 = r5
            r0.label = r10
            java.lang.Object r6 = kotlinx.coroutines.i.g(r7, r8, r0)
            if (r6 != r1) goto L_0x0176
            return r1
        L_0x0176:
            r16 = r5
            r5 = r2
            r2 = r16
        L_0x017b:
            r0.L$0 = r5
            r0.J$0 = r14
            r0.I$0 = r13
            r0.I$1 = r2
            r7 = 4
            r0.label = r7
            java.lang.Object r6 = kotlinx.coroutines.u0.a(r3, r0)
            if (r6 != r1) goto L_0x018d
            return r1
        L_0x018d:
            r16 = r5
            r5 = r2
            r2 = r16
            goto L_0x0194
        L_0x0193:
            r7 = 4
        L_0x0194:
            int r13 = r13 + r12
            r9 = r7
            r8 = 5
            goto L_0x007c
        L_0x0199:
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r2 = r0.this$0
            com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel r2 = r2.h0()
            if (r2 == 0) goto L_0x01ae
            androidx.lifecycle.b0 r2 = r2.l()
            if (r2 == 0) goto L_0x01ae
            kotlin.jvm.internal.Ref$ObjectRef<java.util.Map<java.lang.Integer, ot.c>> r3 = r0.$selectMap
            T r3 = r3.element
            r2.n(r3)
        L_0x01ae:
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r2 = r0.this$0
            com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel r2 = r2.h0()
            if (r2 == 0) goto L_0x01c3
            androidx.lifecycle.b0 r2 = r2.m()
            if (r2 == 0) goto L_0x01c3
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r14)
            r2.n(r3)
        L_0x01c3:
            kotlinx.coroutines.a2 r2 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3 r3 = new com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r4 = r0.this$0
            r3.<init>(r4, r6)
            r0.L$0 = r6
            r4 = 5
            r0.label = r4
            java.lang.Object r2 = kotlinx.coroutines.i.g(r2, r3, r0)
            if (r2 != r1) goto L_0x01da
            return r1
        L_0x01da:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
