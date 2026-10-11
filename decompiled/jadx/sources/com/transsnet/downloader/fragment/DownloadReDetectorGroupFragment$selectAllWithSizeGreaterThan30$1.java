package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.List;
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
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1", f = "DownloadReDetectorGroupFragment.kt", l = {351, 354, 357, 360, 364}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DownloadBean> $data;
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ int $size;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ DownloadReDetectorGroupFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1(List<DownloadBean> list, DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, boolean z10, int i11, Continuation<? super DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1> continuation) {
        super(2, continuation);
        this.$data = list;
        this.this$0 = downloadReDetectorGroupFragment;
        this.$isSelected = z10;
        this.$size = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1(this.$data, this.this$0, this.$isSelected, this.$size, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0154 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01aa A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r2 == 0) goto L_0x00a7
            if (r2 == r9) goto L_0x0080
            if (r2 == r8) goto L_0x0063
            if (r2 == r7) goto L_0x0046
            if (r2 == r6) goto L_0x0026
            if (r2 != r5) goto L_0x001e
            kotlin.ResultKt.b(r23)
            goto L_0x01e8
        L_0x001e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0026:
            int r2 = r0.I$1
            int r10 = r0.I$0
            boolean r11 = r0.Z$0
            java.lang.Object r12 = r0.L$3
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r13 = r0.L$2
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r13 = (com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment) r13
            java.lang.Object r14 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r14 = (kotlin.jvm.internal.Ref.IntRef) r14
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r15 = (kotlin.jvm.internal.Ref.LongRef) r15
            kotlin.ResultKt.b(r23)
            r3 = r6
            r5 = r14
            r14 = r7
            r6 = 100
            goto L_0x01ab
        L_0x0046:
            int r2 = r0.I$1
            int r10 = r0.I$0
            boolean r11 = r0.Z$0
            java.lang.Object r12 = r0.L$3
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r13 = r0.L$2
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r13 = (com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment) r13
            java.lang.Object r14 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r14 = (kotlin.jvm.internal.Ref.IntRef) r14
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r15 = (kotlin.jvm.internal.Ref.LongRef) r15
            kotlin.ResultKt.b(r23)
            r5 = r14
            r14 = r7
            goto L_0x0191
        L_0x0063:
            int r2 = r0.I$2
            int r10 = r0.I$1
            int r11 = r0.I$0
            boolean r12 = r0.Z$0
            java.lang.Object r13 = r0.L$3
            java.util.Iterator r13 = (java.util.Iterator) r13
            java.lang.Object r14 = r0.L$2
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r14 = (com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment) r14
            java.lang.Object r15 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r15 = (kotlin.jvm.internal.Ref.IntRef) r15
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            kotlin.ResultKt.b(r23)
            goto L_0x0155
        L_0x0080:
            int r2 = r0.I$2
            int r5 = r0.I$1
            int r10 = r0.I$0
            boolean r11 = r0.Z$0
            java.lang.Object r12 = r0.L$3
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r13 = r0.L$2
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r13 = (com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment) r13
            java.lang.Object r14 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r14 = (kotlin.jvm.internal.Ref.IntRef) r14
            java.lang.Object r15 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r15 = (kotlin.jvm.internal.Ref.LongRef) r15
            kotlin.ResultKt.b(r23)
            r21 = r10
            r10 = r5
            r5 = r15
            r15 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r21
            goto L_0x013a
        L_0x00a7:
            kotlin.ResultKt.b(r23)
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            java.util.List<com.transsion.baselib.db.download.DownloadBean> r10 = r0.$data
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            boolean r11 = r0.$isSelected
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r12 = r0.this$0
            int r13 = r0.$size
            java.util.Iterator r10 = r10.iterator()
            r14 = 0
        L_0x00c3:
            boolean r15 = r10.hasNext()
            r6 = 0
            if (r15 == 0) goto L_0x01c2
            java.lang.Object r15 = r10.next()
            int r7 = r14 + 1
            if (r14 >= 0) goto L_0x00d5
            kotlin.collections.CollectionsKt.u()
        L_0x00d5:
            com.transsion.baselib.db.download.DownloadBean r15 = (com.transsion.baselib.db.download.DownloadBean) r15
            r15.setCheck(r11)
            boolean r18 = r12.k1()
            if (r18 == 0) goto L_0x010c
            boolean r18 = r15.isUnable()
            if (r18 != 0) goto L_0x010c
            long r3 = r2.element
            java.lang.Long r19 = r15.getSize()
            if (r19 == 0) goto L_0x00f3
            long r19 = r19.longValue()
            goto L_0x00f5
        L_0x00f3:
            r19 = 0
        L_0x00f5:
            long r3 = r3 + r19
            r2.element = r3
            com.transsnet.downloader.adapter.g r3 = r12.f70967l
            if (r3 == 0) goto L_0x010c
            java.util.concurrent.CopyOnWriteArrayList r3 = r3.F1()
            if (r3 == 0) goto L_0x010c
            boolean r3 = r3.add(r15)
            kotlin.coroutines.jvm.internal.Boxing.a(r3)
        L_0x010c:
            int r3 = r7 % 30
            if (r3 != 0) goto L_0x0164
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$1 r4 = new com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$1
            r4.<init>(r12, r5, r6)
            r0.L$0 = r2
            r0.L$1 = r5
            r0.L$2 = r12
            r0.L$3 = r10
            r0.Z$0 = r11
            r0.I$0 = r13
            r0.I$1 = r7
            r0.I$2 = r14
            r0.label = r9
            java.lang.Object r3 = kotlinx.coroutines.i.g(r3, r4, r0)
            if (r3 != r1) goto L_0x0132
            return r1
        L_0x0132:
            r15 = r5
            r5 = r2
            r2 = r14
            r14 = r12
            r12 = r11
            r11 = r13
            r13 = r10
            r10 = r7
        L_0x013a:
            r0.L$0 = r5
            r0.L$1 = r15
            r0.L$2 = r14
            r0.L$3 = r13
            r0.Z$0 = r12
            r0.I$0 = r11
            r0.I$1 = r10
            r0.I$2 = r2
            r0.label = r8
            r3 = 100
            java.lang.Object r6 = kotlinx.coroutines.u0.a(r3, r0)
            if (r6 != r1) goto L_0x0155
            return r1
        L_0x0155:
            int r2 = r2 + r9
            r15.element = r2
            r2 = r5
            r7 = r10
            r10 = r13
            r5 = r15
            r3 = 4
            r16 = 100
            r13 = r11
            r11 = r12
            r12 = r14
            r14 = 3
            goto L_0x01ba
        L_0x0164:
            int r3 = r13 + -1
            if (r14 != r3) goto L_0x01b6
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2 r4 = new com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2
            r4.<init>(r12, r5, r13, r6)
            r0.L$0 = r2
            r0.L$1 = r5
            r0.L$2 = r12
            r0.L$3 = r10
            r0.Z$0 = r11
            r0.I$0 = r13
            r0.I$1 = r7
            r14 = 3
            r0.label = r14
            java.lang.Object r3 = kotlinx.coroutines.i.g(r3, r4, r0)
            if (r3 != r1) goto L_0x0189
            return r1
        L_0x0189:
            r15 = r2
            r2 = r7
            r21 = r12
            r12 = r10
            r10 = r13
            r13 = r21
        L_0x0191:
            r0.L$0 = r15
            r0.L$1 = r5
            r0.L$2 = r13
            r0.L$3 = r12
            r0.Z$0 = r11
            r0.I$0 = r10
            r0.I$1 = r2
            r3 = 4
            r0.label = r3
            r6 = 100
            java.lang.Object r4 = kotlinx.coroutines.u0.a(r6, r0)
            if (r4 != r1) goto L_0x01ab
            return r1
        L_0x01ab:
            r16 = r6
            r7 = r2
            r2 = r15
            r21 = r13
            r13 = r10
            r10 = r12
            r12 = r21
            goto L_0x01ba
        L_0x01b6:
            r3 = 4
            r14 = 3
            r16 = 100
        L_0x01ba:
            r6 = r3
            r21 = r14
            r14 = r7
            r7 = r21
            goto L_0x00c3
        L_0x01c2:
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r3 = r0.this$0
            long r4 = r2.element
            r3.L = r4
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2 r4 = new com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2
            com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment r5 = r0.this$0
            boolean r7 = r0.$isSelected
            r4.<init>(r5, r7, r2, r6)
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.L$3 = r6
            r2 = 5
            r0.label = r2
            java.lang.Object r2 = kotlinx.coroutines.i.g(r3, r4, r0)
            if (r2 != r1) goto L_0x01e8
            return r1
        L_0x01e8:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
