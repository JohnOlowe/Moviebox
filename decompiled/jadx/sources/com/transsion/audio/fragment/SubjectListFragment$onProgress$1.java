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
@DebugMetadata(c = "com.transsion.audio.fragment.SubjectListFragment$onProgress$1", f = "SubjectListFragment.kt", l = {378}, m = "invokeSuspend")
/* compiled from: source */
final class SubjectListFragment$onProgress$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ e $mediaSource;
    final /* synthetic */ long $progress;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubjectListFragment$onProgress$1(e eVar, SubjectListFragment subjectListFragment, long j11, Continuation<? super SubjectListFragment$onProgress$1> continuation) {
        super(2, continuation);
        this.$mediaSource = eVar;
        this.this$0 = subjectListFragment;
        this.$progress = j11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubjectListFragment$onProgress$1(this.$mediaSource, this.this$0, this.$progress, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x014d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0033
            if (r2 != r4) goto L_0x002b
            int r2 = r0.I$1
            int r6 = r0.I$0
            long r7 = r0.J$0
            java.lang.Object r9 = r0.L$3
            com.transsion.moviedetailapi.DownloadItem r9 = (com.transsion.moviedetailapi.DownloadItem) r9
            java.lang.Object r10 = r0.L$2
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r11 = r0.L$1
            com.transsion.audio.fragment.SubjectListFragment r11 = (com.transsion.audio.fragment.SubjectListFragment) r11
            java.lang.Object r12 = r0.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.b(r23)
            r13 = r23
            goto L_0x0098
        L_0x002b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0033:
            kotlin.ResultKt.b(r23)
            ao.e r2 = r0.$mediaSource
            if (r2 == 0) goto L_0x003f
            java.lang.String r2 = r2.k()
            goto L_0x0040
        L_0x003f:
            r2 = r5
        L_0x0040:
            com.transsion.audio.fragment.SubjectListFragment r6 = r0.this$0
            com.transsion.audio.adapter.SubjectListAdapter r6 = r6.f52163b
            if (r6 == 0) goto L_0x014f
            java.util.List r6 = r6.getData()
            if (r6 == 0) goto L_0x014f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            com.transsion.audio.fragment.SubjectListFragment r7 = r0.this$0
            long r8 = r0.$progress
            java.util.Iterator r6 = r6.iterator()
            r12 = r2
            r10 = r6
            r11 = r7
            r7 = r8
            r2 = 0
        L_0x005d:
            boolean r6 = r10.hasNext()
            if (r6 == 0) goto L_0x014d
            java.lang.Object r6 = r10.next()
            int r9 = r2 + 1
            if (r2 >= 0) goto L_0x006e
            kotlin.collections.CollectionsKt.u()
        L_0x006e:
            com.transsion.moviedetailapi.DownloadItem r6 = (com.transsion.moviedetailapi.DownloadItem) r6
            java.lang.String r13 = r6.getUrl()
            if (r13 == 0) goto L_0x00a0
            jj.a r14 = r11.v0()
            if (r14 == 0) goto L_0x00a0
            r0.L$0 = r12
            r0.L$1 = r11
            r0.L$2 = r10
            r0.L$3 = r6
            r0.J$0 = r7
            r0.I$0 = r9
            r0.I$1 = r2
            r0.label = r4
            java.lang.Object r13 = r14.c(r13, r0)
            if (r13 != r1) goto L_0x0093
            return r1
        L_0x0093:
            r21 = r9
            r9 = r6
            r6 = r21
        L_0x0098:
            com.transsion.baselib.db.audio.AudioBean r13 = (com.transsion.baselib.db.audio.AudioBean) r13
            r21 = r9
            r9 = r6
            r6 = r21
            goto L_0x00a1
        L_0x00a0:
            r13 = r5
        L_0x00a1:
            java.lang.String r14 = r11.f52176o
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 == 0) goto L_0x00ae
            r11.f52176o = r12
        L_0x00ae:
            java.lang.String r14 = r11.f52176o
            boolean r14 = android.text.TextUtils.equals(r14, r12)
            if (r14 != 0) goto L_0x00cc
            java.lang.String r14 = r11.f52176o
            if (r13 == 0) goto L_0x00c3
            java.lang.String r15 = r13.getAudioUrl()
            goto L_0x00c4
        L_0x00c3:
            r15 = r5
        L_0x00c4:
            boolean r14 = android.text.TextUtils.equals(r14, r15)
            if (r14 == 0) goto L_0x00cc
            r14 = r4
            goto L_0x00cd
        L_0x00cc:
            r14 = 0
        L_0x00cd:
            lg.a$a r15 = lg.a.f27369a
            com.transsion.audio.fragment.SubjectListFragment$a r16 = com.transsion.audio.fragment.SubjectListFragment.f52160q
            java.lang.String r16 = r16.a()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "STATUS_PAUSED  index "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r4 = " needPause "
            r3.append(r4)
            r3.append(r14)
            java.lang.String r17 = r3.toString()
            r19 = 4
            r20 = 0
            r18 = 0
            lg.a.C0299a.f(r15, r16, r17, r18, r19, r20)
            if (r14 == 0) goto L_0x0112
            r3 = 4
            if (r13 == 0) goto L_0x00ff
            r13.setStatus(r3)
        L_0x00ff:
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            r6.setStatus(r3)
            com.transsion.audio.adapter.SubjectListAdapter r3 = r11.f52163b
            if (r3 == 0) goto L_0x010f
            r3.notifyItemChanged(r2, r6)
        L_0x010f:
            r11.f52176o = r12
        L_0x0112:
            if (r13 == 0) goto L_0x0119
            java.lang.String r3 = r13.getAudioUrl()
            goto L_0x011a
        L_0x0119:
            r3 = r5
        L_0x011a:
            boolean r3 = android.text.TextUtils.equals(r12, r3)
            if (r3 == 0) goto L_0x0149
            java.util.concurrent.atomic.AtomicBoolean r3 = r11.f52177p
            boolean r3 = r3.get()
            if (r3 != 0) goto L_0x0149
            if (r13 == 0) goto L_0x0133
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r7)
            r13.setReadProcess(r3)
        L_0x0133:
            r3 = 3
            if (r13 == 0) goto L_0x0139
            r13.setStatus(r3)
        L_0x0139:
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            r6.setStatus(r3)
            com.transsion.audio.adapter.SubjectListAdapter r3 = r11.f52163b
            if (r3 == 0) goto L_0x0149
            r3.notifyItemChanged(r2, r6)
        L_0x0149:
            r2 = r9
            r4 = 1
            goto L_0x005d
        L_0x014d:
            kotlin.Unit r5 = kotlin.Unit.f74408a
        L_0x014f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.audio.fragment.SubjectListFragment$onProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubjectListFragment$onProgress$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
