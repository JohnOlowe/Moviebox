package com.transsion.audio.fragment;

import ao.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.audio.fragment.SubjectListFragment$onPrepare$1", f = "SubjectListFragment.kt", l = {356}, m = "invokeSuspend")
/* compiled from: source */
final class SubjectListFragment$onPrepare$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ e $mediaSource;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubjectListFragment$onPrepare$1(e eVar, SubjectListFragment subjectListFragment, Continuation<? super SubjectListFragment$onPrepare$1> continuation) {
        super(2, continuation);
        this.$mediaSource = eVar;
        this.this$0 = subjectListFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubjectListFragment$onPrepare$1(this.$mediaSource, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0030
            if (r2 != r3) goto L_0x0028
            int r2 = r0.I$1
            int r5 = r0.I$0
            java.lang.Object r6 = r0.L$3
            com.transsion.moviedetailapi.DownloadItem r6 = (com.transsion.moviedetailapi.DownloadItem) r6
            java.lang.Object r7 = r0.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$1
            com.transsion.audio.fragment.SubjectListFragment r8 = (com.transsion.audio.fragment.SubjectListFragment) r8
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.b(r19)
            r10 = r19
            goto L_0x0091
        L_0x0028:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0030:
            kotlin.ResultKt.b(r19)
            ao.e r2 = r0.$mediaSource
            if (r2 == 0) goto L_0x003c
            java.lang.String r2 = r2.k()
            goto L_0x003d
        L_0x003c:
            r2 = 0
        L_0x003d:
            com.transsion.audio.fragment.SubjectListFragment r5 = r0.this$0
            com.transsion.audio.adapter.SubjectListAdapter r5 = r5.f52163b
            if (r5 == 0) goto L_0x0114
            java.util.List r5 = r5.getData()
            if (r5 == 0) goto L_0x0114
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            com.transsion.audio.fragment.SubjectListFragment r6 = r0.this$0
            java.util.Iterator r5 = r5.iterator()
            r7 = 0
            r9 = r2
            r8 = r6
            r2 = r7
            r7 = r5
        L_0x0058:
            boolean r5 = r7.hasNext()
            if (r5 == 0) goto L_0x0111
            java.lang.Object r5 = r7.next()
            int r6 = r2 + 1
            if (r2 >= 0) goto L_0x0069
            kotlin.collections.CollectionsKt.u()
        L_0x0069:
            com.transsion.moviedetailapi.DownloadItem r5 = (com.transsion.moviedetailapi.DownloadItem) r5
            java.lang.String r10 = r5.getUrl()
            if (r10 == 0) goto L_0x0099
            jj.a r11 = r8.v0()
            if (r11 == 0) goto L_0x0099
            r0.L$0 = r9
            r0.L$1 = r8
            r0.L$2 = r7
            r0.L$3 = r5
            r0.I$0 = r6
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r10 = r11.c(r10, r0)
            if (r10 != r1) goto L_0x008c
            return r1
        L_0x008c:
            r17 = r6
            r6 = r5
            r5 = r17
        L_0x0091:
            com.transsion.baselib.db.audio.AudioBean r10 = (com.transsion.baselib.db.audio.AudioBean) r10
            r17 = r6
            r6 = r5
            r5 = r17
            goto L_0x009a
        L_0x0099:
            r10 = 0
        L_0x009a:
            lg.a$a r11 = lg.a.f27369a
            com.transsion.audio.fragment.SubjectListFragment$a r12 = com.transsion.audio.fragment.SubjectListFragment.f52160q
            java.lang.String r12 = r12.a()
            java.lang.String r13 = r8.f52176o
            if (r10 == 0) goto L_0x00ad
            java.lang.String r14 = r10.getAudioUrl()
            goto L_0x00ae
        L_0x00ad:
            r14 = 0
        L_0x00ae:
            boolean r13 = android.text.TextUtils.equals(r13, r14)
            java.lang.String r14 = r8.f52176o
            if (r10 == 0) goto L_0x00bd
            java.lang.String r15 = r10.getAudioUrl()
            goto L_0x00be
        L_0x00bd:
            r15 = 0
        L_0x00be:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "onPrepare forEachIndexed  "
            r3.append(r4)
            r3.append(r13)
            java.lang.String r4 = "  previousUrl "
            r3.append(r4)
            r3.append(r14)
            java.lang.String r4 = " url "
            r3.append(r4)
            r3.append(r15)
            java.lang.String r13 = r3.toString()
            r15 = 4
            r16 = 0
            r14 = 0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            if (r10 == 0) goto L_0x00ed
            java.lang.String r3 = r10.getAudioUrl()
            goto L_0x00ee
        L_0x00ed:
            r3 = 0
        L_0x00ee:
            boolean r3 = android.text.TextUtils.equals(r9, r3)
            if (r3 != 0) goto L_0x010d
            r3 = 4
            if (r10 == 0) goto L_0x00fa
            r10.setStatus(r3)
        L_0x00fa:
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            r5.setStatus(r3)
            com.transsion.audio.adapter.SubjectListAdapter r3 = r8.f52163b
            if (r3 == 0) goto L_0x010a
            r3.notifyItemChanged(r2, r5)
        L_0x010a:
            r8.f52176o = r9
        L_0x010d:
            r2 = r6
            r3 = 1
            goto L_0x0058
        L_0x0111:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            goto L_0x0115
        L_0x0114:
            r4 = 0
        L_0x0115:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.audio.fragment.SubjectListFragment$onPrepare$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubjectListFragment$onPrepare$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
