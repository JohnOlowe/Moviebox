package com.transsion.subtitle_download.task;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1", f = "GetInStationSubtitleListTask.kt", l = {67, 72, 73, 78, 84, 100}, m = "invokeSuspend")
/* compiled from: source */
final class GetInStationSubtitleListTask$download$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $ep;
    final /* synthetic */ int $episode;
    final /* synthetic */ String $ops;
    final /* synthetic */ int $resStreamType;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    final /* synthetic */ int $se;
    final /* synthetic */ String $shortTvMiniId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $subjectName;
    final /* synthetic */ String $videoResourceId;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f67151a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.subtitle_download.bean.SubtitleAppType[] r0 = com.transsion.subtitle_download.bean.SubtitleAppType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.subtitle_download.bean.SubtitleAppType r1 = com.transsion.subtitle_download.bean.SubtitleAppType.NOVEL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.subtitle_download.bean.SubtitleAppType r1 = com.transsion.subtitle_download.bean.SubtitleAppType.MB     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f67151a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GetInStationSubtitleListTask$download$1(int i11, String str, String str2, String str3, int i12, String str4, int i13, Function1<? super Boolean, Unit> function1, String str5, int i14, String str6, Continuation<? super GetInStationSubtitleListTask$download$1> continuation) {
        super(2, continuation);
        this.$resStreamType = i11;
        this.$subjectId = str;
        this.$videoResourceId = str2;
        this.$shortTvMiniId = str3;
        this.$episode = i12;
        this.$resourceId = str4;
        this.$ep = i13;
        this.$resultCallback = function1;
        this.$subjectName = str5;
        this.$se = i14;
        this.$ops = str6;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GetInStationSubtitleListTask$download$1 getInStationSubtitleListTask$download$1 = new GetInStationSubtitleListTask$download$1(this.$resStreamType, this.$subjectId, this.$videoResourceId, this.$shortTvMiniId, this.$episode, this.$resourceId, this.$ep, this.$resultCallback, this.$subjectName, this.$se, this.$ops, continuation);
        getInStationSubtitleListTask$download$1.L$0 = obj;
        return getInStationSubtitleListTask$download$1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02e3, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02e4, code lost:
        r22 = r11;
        r25 = r17;
        r24 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0312, code lost:
        r7 = com.transsion.subtitle_download.utils.b.f67179a;
        r8 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a.l();
        r7.b(r8 + r22 + r1 + r23 + r2 + r24 + r3 + " resStreamType:" + r4 + r25 + r5 + " - --> 请求接口发生异常 --> Throwable.it = " + r0);
        r0 = kotlinx.coroutines.y0.c();
        r1 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1$2$1(r6, (kotlin.coroutines.Continuation<? super com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1$2$1>) null);
        r14.L$0 = null;
        r14.L$1 = null;
        r14.L$2 = null;
        r14.L$3 = null;
        r14.L$4 = null;
        r14.L$5 = null;
        r14.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0376, code lost:
        if (kotlinx.coroutines.i.g(r0, r1, r14) == r15) goto L_0x0378;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0378, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x015e, code lost:
        r9 = r0;
        r0 = r7;
        r7 = r2;
        r2 = (com.tn.lib.net.bean.BaseDto) r1;
        r26 = r12;
        r12 = r3;
        r3 = r5;
        r5 = r8;
        r8 = r26;
        r27 = r6;
        r6 = r4;
        r4 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01cd, code lost:
        r2 = (com.tn.lib.net.bean.BaseDto) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01cf, code lost:
        r9 = r0;
        r0 = r7;
        r12 = r13;
        r7 = r3;
        r3 = r5;
        r5 = r8;
        r8 = r1;
        r26 = r6;
        r6 = r4;
        r4 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0211, code lost:
        r2 = (com.tn.lib.net.bean.BaseDto) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x024a, code lost:
        r2 = (com.tn.lib.net.bean.BaseDto) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x024d, code lost:
        r1 = com.transsion.subtitle_download.utils.b.f67179a;
        r10 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a;
        r11 = r10.l();
        r13 = new java.lang.StringBuilder();
        r13.append(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x025d, code lost:
        r11 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        r13.append(r11);
        r13.append(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0265, code lost:
        r20 = r11;
        r11 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        r13.append(r11);
        r13.append(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x026f, code lost:
        r21 = r11;
        r11 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
        r13.append(r11);
        r13.append(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0279, code lost:
        r18 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:?, code lost:
        r13.append(",resStreamType:");
        r13.append(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0283, code lost:
        r11 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        r13.append(r11);
        r13.append(r0);
        r13.append(" --> subtitles = ");
        r13.append(r2);
        r1.a(r13.toString());
        r14.L$0 = null;
        r14.L$1 = null;
        r14.L$2 = null;
        r14.L$3 = null;
        r14.L$4 = null;
        r14.L$5 = null;
        r14.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02aa, code lost:
        r22 = r20;
        r23 = r21;
        r24 = r18;
        r25 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02c1, code lost:
        if (r10.g(r2, r3, r4, r5, r6, r7, r8, r9, (java.lang.String) null, (java.lang.String) null, r12, r28) != r15) goto L_0x02c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02c3, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02c4, code lost:
        r0 = kotlin.Result.m1constructorimpl(kotlin.Unit.f74408a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02cb, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02cd, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x02ce, code lost:
        r25 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x02d2, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02d3, code lost:
        r24 = r11;
        r25 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02d9, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02da, code lost:
        r23 = r11;
        r25 = r17;
        r24 = r18;
        r22 = r20;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0312  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            r28 = this;
            r14 = r28
            java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r14.label
            java.lang.String r13 = ", shortTvMiniId:"
            java.lang.String r12 = " -- ep = "
            java.lang.String r11 = " -- resourceId = "
            java.lang.String r10 = " --> download() --> 请求接口获取字幕列表并进行处理 --> subjectId = "
            switch(r0) {
                case 0: goto L_0x00f3;
                case 1: goto L_0x00c4;
                case 2: goto L_0x0095;
                case 3: goto L_0x0066;
                case 4: goto L_0x0038;
                case 5: goto L_0x0020;
                case 6: goto L_0x001b;
                default: goto L_0x0013;
            }
        L_0x0013:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x001b:
            kotlin.ResultKt.b(r29)
            goto L_0x0379
        L_0x0020:
            kotlin.ResultKt.b(r29)     // Catch:{ all -> 0x002d }
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r13
            goto L_0x02c4
        L_0x002d:
            r0 = move-exception
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r13
            goto L_0x02f5
        L_0x0038:
            int r0 = r14.I$2
            int r1 = r14.I$1
            int r2 = r14.I$0
            java.lang.Object r3 = r14.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r14.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.L$3
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r14.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r14.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r14.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r29)     // Catch:{ all -> 0x002d }
            r20 = r10
            r21 = r11
            r18 = r12
            r17 = r13
            r12 = r1
            r1 = r29
            goto L_0x015e
        L_0x0066:
            int r0 = r14.I$2
            int r1 = r14.I$1
            int r2 = r14.I$0
            java.lang.Object r3 = r14.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r14.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.L$3
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r14.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r14.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r14.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r29)     // Catch:{ all -> 0x002d }
            r20 = r10
            r21 = r11
            r18 = r12
            r17 = r13
            r13 = r3
            r3 = r2
            r2 = r29
            goto L_0x01cd
        L_0x0095:
            int r0 = r14.I$2
            int r1 = r14.I$1
            int r2 = r14.I$0
            java.lang.Object r3 = r14.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r14.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.L$3
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r14.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r14.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r14.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r29)     // Catch:{ all -> 0x002d }
            r20 = r10
            r21 = r11
            r18 = r12
            r17 = r13
            r13 = r3
            r3 = r2
            r2 = r29
            goto L_0x0211
        L_0x00c4:
            int r0 = r14.I$2
            int r1 = r14.I$1
            int r2 = r14.I$0
            java.lang.Object r3 = r14.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r14.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.L$3
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r14.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r14.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r14.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r29)     // Catch:{ all -> 0x002d }
            r20 = r10
            r21 = r11
            r18 = r12
            r17 = r13
            r13 = r3
            r3 = r2
            r2 = r29
            goto L_0x024a
        L_0x00f3:
            kotlin.ResultKt.b(r29)
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
            int r0 = r14.$resStreamType
            java.lang.String r8 = r14.$subjectId
            java.lang.String r4 = r14.$videoResourceId
            java.lang.String r7 = r14.$shortTvMiniId
            int r5 = r14.$episode
            java.lang.String r6 = r14.$resourceId
            int r3 = r14.$ep
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r2 = r14.$resultCallback
            java.lang.String r1 = r14.$subjectName
            int r9 = r14.$se
            r17 = r13
            java.lang.String r13 = r14.$ops
            kotlin.Result$Companion r18 = kotlin.Result.Companion     // Catch:{ all -> 0x02ec }
            r18 = r12
            r12 = 2
            if (r0 == r12) goto L_0x0214
            r12 = 3
            if (r0 == r12) goto L_0x0183
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r12 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x017d }
            ku.a r12 = r12.k()     // Catch:{ all -> 0x017d }
            vg.a$a r19 = vg.a.f27554a     // Catch:{ all -> 0x017d }
            java.lang.String r19 = r19.a()     // Catch:{ all -> 0x017d }
            r14.L$0 = r8     // Catch:{ all -> 0x017d }
            r14.L$1 = r7     // Catch:{ all -> 0x017d }
            r14.L$2 = r6     // Catch:{ all -> 0x017d }
            r14.L$3 = r2     // Catch:{ all -> 0x017d }
            r14.L$4 = r1     // Catch:{ all -> 0x017d }
            r14.L$5 = r13     // Catch:{ all -> 0x017d }
            r14.I$0 = r0     // Catch:{ all -> 0x017d }
            r14.I$1 = r3     // Catch:{ all -> 0x017d }
            r14.I$2 = r9     // Catch:{ all -> 0x017d }
            r20 = r1
            r1 = 4
            r14.label = r1     // Catch:{ all -> 0x017d }
            r21 = r11
            r11 = r20
            r1 = r12
            r12 = r2
            r2 = r19
            r29 = r12
            r12 = r3
            r3 = r8
            r20 = r10
            r10 = r6
            r6 = r28
            java.lang.Object r1 = r1.d(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0172 }
            if (r1 != r15) goto L_0x0157
            return r15
        L_0x0157:
            r5 = r29
            r2 = r0
            r0 = r9
            r6 = r10
            r4 = r11
            r3 = r13
        L_0x015e:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0172 }
            r9 = r0
            r0 = r7
            r7 = r2
            r2 = r1
            r26 = r12
            r12 = r3
            r3 = r5
            r5 = r8
            r8 = r26
            r27 = r6
            r6 = r4
            r4 = r27
            goto L_0x024d
        L_0x0172:
            r0 = move-exception
        L_0x0173:
            r25 = r17
        L_0x0175:
            r24 = r18
        L_0x0177:
            r22 = r20
        L_0x0179:
            r23 = r21
            goto L_0x02f5
        L_0x017d:
            r0 = move-exception
            r20 = r10
            r21 = r11
            goto L_0x0173
        L_0x0183:
            r20 = r10
            r21 = r11
            r11 = r1
            r1 = r2
            r10 = r6
            r2 = r12
            r12 = r3
            com.transsion.subtitle_download.SubtitleDownloadManager r3 = com.transsion.subtitle_download.SubtitleDownloadManager.f2118a     // Catch:{ all -> 0x0172 }
            com.transsion.subtitle_download.bean.SubtitleAppType r3 = r3.h()     // Catch:{ all -> 0x0172 }
            int[] r4 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1.a.f67151a     // Catch:{ all -> 0x0172 }
            int r3 = r3.ordinal()     // Catch:{ all -> 0x0172 }
            r3 = r4[r3]     // Catch:{ all -> 0x0172 }
            r4 = 1
            if (r3 == r4) goto L_0x01e3
            r4 = 2
            if (r3 != r4) goto L_0x01dd
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r3 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x0172 }
            ku.a r3 = r3.k()     // Catch:{ all -> 0x0172 }
            vg.a$a r4 = vg.a.f27554a     // Catch:{ all -> 0x0172 }
            java.lang.String r4 = r4.a()     // Catch:{ all -> 0x0172 }
            r14.L$0 = r8     // Catch:{ all -> 0x0172 }
            r14.L$1 = r7     // Catch:{ all -> 0x0172 }
            r14.L$2 = r10     // Catch:{ all -> 0x0172 }
            r14.L$3 = r1     // Catch:{ all -> 0x0172 }
            r14.L$4 = r11     // Catch:{ all -> 0x0172 }
            r14.L$5 = r13     // Catch:{ all -> 0x0172 }
            r14.I$0 = r0     // Catch:{ all -> 0x0172 }
            r14.I$1 = r12     // Catch:{ all -> 0x0172 }
            r14.I$2 = r9     // Catch:{ all -> 0x0172 }
            r14.label = r2     // Catch:{ all -> 0x0172 }
            java.lang.Object r2 = r3.e(r4, r7, r14)     // Catch:{ all -> 0x0172 }
            if (r2 != r15) goto L_0x01c7
            return r15
        L_0x01c7:
            r3 = r0
            r5 = r1
            r0 = r9
            r6 = r10
            r4 = r11
            r1 = r12
        L_0x01cd:
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2     // Catch:{ all -> 0x0172 }
        L_0x01cf:
            r9 = r0
            r0 = r7
            r12 = r13
            r7 = r3
            r3 = r5
            r5 = r8
            r8 = r1
            r26 = r6
            r6 = r4
            r4 = r26
            goto L_0x024d
        L_0x01dd:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch:{ all -> 0x0172 }
            r0.<init>()     // Catch:{ all -> 0x0172 }
            throw r0     // Catch:{ all -> 0x0172 }
        L_0x01e3:
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r2 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x0172 }
            ku.a r2 = r2.k()     // Catch:{ all -> 0x0172 }
            vg.a$a r3 = vg.a.f27554a     // Catch:{ all -> 0x0172 }
            java.lang.String r3 = r3.a()     // Catch:{ all -> 0x0172 }
            r14.L$0 = r8     // Catch:{ all -> 0x0172 }
            r14.L$1 = r7     // Catch:{ all -> 0x0172 }
            r14.L$2 = r10     // Catch:{ all -> 0x0172 }
            r14.L$3 = r1     // Catch:{ all -> 0x0172 }
            r14.L$4 = r11     // Catch:{ all -> 0x0172 }
            r14.L$5 = r13     // Catch:{ all -> 0x0172 }
            r14.I$0 = r0     // Catch:{ all -> 0x0172 }
            r14.I$1 = r12     // Catch:{ all -> 0x0172 }
            r14.I$2 = r9     // Catch:{ all -> 0x0172 }
            r4 = 2
            r14.label = r4     // Catch:{ all -> 0x0172 }
            java.lang.Object r2 = r2.c(r3, r7, r14)     // Catch:{ all -> 0x0172 }
            if (r2 != r15) goto L_0x020b
            return r15
        L_0x020b:
            r3 = r0
            r5 = r1
            r0 = r9
            r6 = r10
            r4 = r11
            r1 = r12
        L_0x0211:
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2     // Catch:{ all -> 0x0172 }
            goto L_0x01cf
        L_0x0214:
            r12 = r3
            r20 = r10
            r21 = r11
            r11 = r1
            r1 = r2
            r10 = r6
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r2 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x0172 }
            ku.a r2 = r2.k()     // Catch:{ all -> 0x0172 }
            vg.a$a r3 = vg.a.f27554a     // Catch:{ all -> 0x0172 }
            java.lang.String r3 = r3.a()     // Catch:{ all -> 0x0172 }
            r14.L$0 = r8     // Catch:{ all -> 0x0172 }
            r14.L$1 = r7     // Catch:{ all -> 0x0172 }
            r14.L$2 = r10     // Catch:{ all -> 0x0172 }
            r14.L$3 = r1     // Catch:{ all -> 0x0172 }
            r14.L$4 = r11     // Catch:{ all -> 0x0172 }
            r14.L$5 = r13     // Catch:{ all -> 0x0172 }
            r14.I$0 = r0     // Catch:{ all -> 0x0172 }
            r14.I$1 = r12     // Catch:{ all -> 0x0172 }
            r14.I$2 = r9     // Catch:{ all -> 0x0172 }
            r5 = 1
            r14.label = r5     // Catch:{ all -> 0x0172 }
            java.lang.Object r2 = r2.b(r3, r8, r4, r14)     // Catch:{ all -> 0x0172 }
            if (r2 != r15) goto L_0x0244
            return r15
        L_0x0244:
            r3 = r0
            r5 = r1
            r0 = r9
            r6 = r10
            r4 = r11
            r1 = r12
        L_0x024a:
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2     // Catch:{ all -> 0x0172 }
            goto L_0x01cf
        L_0x024d:
            com.transsion.subtitle_download.utils.b r1 = com.transsion.subtitle_download.utils.b.f67179a     // Catch:{ all -> 0x0172 }
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r10 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x0172 }
            java.lang.String r11 = r10.l()     // Catch:{ all -> 0x0172 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x0172 }
            r13.<init>()     // Catch:{ all -> 0x0172 }
            r13.append(r11)     // Catch:{ all -> 0x0172 }
            r11 = r20
            r13.append(r11)     // Catch:{ all -> 0x02e3 }
            r13.append(r5)     // Catch:{ all -> 0x02e3 }
            r20 = r11
            r11 = r21
            r13.append(r11)     // Catch:{ all -> 0x02d9 }
            r13.append(r4)     // Catch:{ all -> 0x02d9 }
            r21 = r11
            r11 = r18
            r13.append(r11)     // Catch:{ all -> 0x02d2 }
            r13.append(r8)     // Catch:{ all -> 0x02d2 }
            r18 = r11
            java.lang.String r11 = ",resStreamType:"
            r13.append(r11)     // Catch:{ all -> 0x0172 }
            r13.append(r7)     // Catch:{ all -> 0x0172 }
            r11 = r17
            r13.append(r11)     // Catch:{ all -> 0x02cd }
            r13.append(r0)     // Catch:{ all -> 0x02cd }
            java.lang.String r0 = " --> subtitles = "
            r13.append(r0)     // Catch:{ all -> 0x02cd }
            r13.append(r2)     // Catch:{ all -> 0x02cd }
            java.lang.String r0 = r13.toString()     // Catch:{ all -> 0x02cd }
            r1.a(r0)     // Catch:{ all -> 0x02cd }
            r13 = 0
            r14.L$0 = r13     // Catch:{ all -> 0x02cd }
            r14.L$1 = r13     // Catch:{ all -> 0x02cd }
            r14.L$2 = r13     // Catch:{ all -> 0x02cd }
            r14.L$3 = r13     // Catch:{ all -> 0x02cd }
            r14.L$4 = r13     // Catch:{ all -> 0x02cd }
            r14.L$5 = r13     // Catch:{ all -> 0x02cd }
            r0 = 5
            r14.label = r0     // Catch:{ all -> 0x02cd }
            r0 = 0
            r16 = 0
            r1 = r10
            r22 = r20
            r10 = r0
            r17 = r11
            r23 = r21
            r11 = r16
            r24 = r18
            r25 = r17
            r13 = r28
            java.lang.Object r0 = r1.g(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x02cb }
            if (r0 != r15) goto L_0x02c4
            return r15
        L_0x02c4:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x02cb }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x02cb }
            goto L_0x02ff
        L_0x02cb:
            r0 = move-exception
            goto L_0x02f5
        L_0x02cd:
            r0 = move-exception
            r25 = r11
            goto L_0x0175
        L_0x02d2:
            r0 = move-exception
            r24 = r11
            r25 = r17
            goto L_0x0177
        L_0x02d9:
            r0 = move-exception
            r23 = r11
            r25 = r17
            r24 = r18
            r22 = r20
            goto L_0x02f5
        L_0x02e3:
            r0 = move-exception
            r22 = r11
            r25 = r17
            r24 = r18
            goto L_0x0179
        L_0x02ec:
            r0 = move-exception
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r17
        L_0x02f5:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x02ff:
            java.lang.String r1 = r14.$subjectId
            java.lang.String r2 = r14.$resourceId
            int r3 = r14.$ep
            int r4 = r14.$resStreamType
            java.lang.String r5 = r14.$shortTvMiniId
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r6 = r14.$resultCallback
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x0312
            goto L_0x0379
        L_0x0312:
            com.transsion.subtitle_download.utils.b r7 = com.transsion.subtitle_download.utils.b.f67179a
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r8 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a
            java.lang.String r8 = r8.l()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r8)
            r8 = r22
            r9.append(r8)
            r9.append(r1)
            r1 = r23
            r9.append(r1)
            r9.append(r2)
            r1 = r24
            r9.append(r1)
            r9.append(r3)
            java.lang.String r1 = " resStreamType:"
            r9.append(r1)
            r9.append(r4)
            r1 = r25
            r9.append(r1)
            r9.append(r5)
            java.lang.String r1 = " - --> 请求接口发生异常 --> Throwable.it = "
            r9.append(r1)
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r7.b(r0)
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1$2$1 r1 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1$2$1
            r2 = 0
            r1.<init>(r6, r2)
            r14.L$0 = r2
            r14.L$1 = r2
            r14.L$2 = r2
            r14.L$3 = r2
            r14.L$4 = r2
            r14.L$5 = r2
            r2 = 6
            r14.label = r2
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r1, r14)
            if (r0 != r15) goto L_0x0379
            return r15
        L_0x0379:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((GetInStationSubtitleListTask$download$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
