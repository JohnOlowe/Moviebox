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
@DebugMetadata(c = "com.transsion.subtitle_download.task.GetInStationSubtitleListTask$downloadUGCVideo$1", f = "GetInStationSubtitleListTask.kt", l = {131, 141, 157}, m = "invokeSuspend")
/* compiled from: source */
final class GetInStationSubtitleListTask$downloadUGCVideo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $idType;
    final /* synthetic */ String $ops;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $ugcVideoId;
    final /* synthetic */ String $videoResourceId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GetInStationSubtitleListTask$downloadUGCVideo$1(String str, String str2, String str3, String str4, String str5, String str6, Function1<? super Boolean, Unit> function1, String str7, Continuation<? super GetInStationSubtitleListTask$downloadUGCVideo$1> continuation) {
        super(2, continuation);
        this.$ugcVideoId = str;
        this.$videoResourceId = str2;
        this.$idType = str3;
        this.$subjectId = str4;
        this.$resourceId = str5;
        this.$collectionId = str6;
        this.$resultCallback = function1;
        this.$ops = str7;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GetInStationSubtitleListTask$downloadUGCVideo$1 getInStationSubtitleListTask$downloadUGCVideo$1 = new GetInStationSubtitleListTask$downloadUGCVideo$1(this.$ugcVideoId, this.$videoResourceId, this.$idType, this.$subjectId, this.$resourceId, this.$collectionId, this.$resultCallback, this.$ops, continuation);
        getInStationSubtitleListTask$downloadUGCVideo$1.L$0 = obj;
        return getInStationSubtitleListTask$downloadUGCVideo$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x01b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            r29 = this;
            r14 = r29
            java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r14.label
            java.lang.String r13 = " -- idType = "
            java.lang.String r12 = " -- collectionId = "
            java.lang.String r11 = " -- ugcVideoId = "
            java.lang.String r10 = " -- videoResourceId = "
            java.lang.String r9 = " -- resourceId = "
            java.lang.String r8 = " --> downloadUGCVideo() --> 请求接口获取字幕列表并进行处理 --> subjectId = "
            r7 = 3
            r6 = 2
            r1 = 1
            if (r0 == 0) goto L_0x007e
            if (r0 == r1) goto L_0x004c
            if (r0 == r6) goto L_0x002c
            if (r0 != r7) goto L_0x0024
            kotlin.ResultKt.b(r30)
            goto L_0x0222
        L_0x0024:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x002c:
            kotlin.ResultKt.b(r30)     // Catch:{ all -> 0x003d }
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r1 = r15
            r15 = r8
            goto L_0x0174
        L_0x003d:
            r0 = move-exception
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r1 = r15
            r15 = r8
            goto L_0x0192
        L_0x004c:
            java.lang.Object r0 = r14.L$7
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r14.L$6
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r2 = r14.L$5
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r14.L$4
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r14.L$3
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r14.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r14.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.b(r30)     // Catch:{ all -> 0x003d }
            r18 = r0
            r0 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r30
            r28 = r7
            r7 = r2
            r2 = r28
            goto L_0x00e4
        L_0x007e:
            kotlin.ResultKt.b(r30)
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
            java.lang.String r0 = r14.$ugcVideoId
            java.lang.String r7 = r14.$videoResourceId
            java.lang.String r6 = r14.$idType
            java.lang.String r5 = r14.$subjectId
            java.lang.String r4 = r14.$resourceId
            java.lang.String r3 = r14.$collectionId
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r2 = r14.$resultCallback
            java.lang.String r1 = r14.$ops
            kotlin.Result$Companion r19 = kotlin.Result.Companion     // Catch:{ all -> 0x003d }
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r19 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x003d }
            ku.a r19 = r19.k()     // Catch:{ all -> 0x003d }
            vg.a$a r20 = vg.a.f27554a     // Catch:{ all -> 0x003d }
            java.lang.String r20 = r20.a()     // Catch:{ all -> 0x003d }
            r14.L$0 = r0     // Catch:{ all -> 0x003d }
            r14.L$1 = r7     // Catch:{ all -> 0x003d }
            r14.L$2 = r6     // Catch:{ all -> 0x003d }
            r14.L$3 = r5     // Catch:{ all -> 0x003d }
            r14.L$4 = r4     // Catch:{ all -> 0x003d }
            r14.L$5 = r3     // Catch:{ all -> 0x003d }
            r14.L$6 = r2     // Catch:{ all -> 0x003d }
            r14.L$7 = r1     // Catch:{ all -> 0x003d }
            r30 = r1
            r1 = 1
            r14.label = r1     // Catch:{ all -> 0x003d }
            r18 = r30
            r1 = r19
            r19 = r2
            r2 = r0
            r21 = r3
            r3 = r7
            r22 = r4
            r4 = r6
            r16 = r5
            r30 = r7
            r7 = 0
            r5 = r20
            r17 = r6
            r6 = r29
            java.lang.Object r1 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x003d }
            if (r1 != r15) goto L_0x00d7
            return r15
        L_0x00d7:
            r6 = r30
            r2 = r0
            r5 = r16
            r0 = r17
            r3 = r19
            r7 = r21
            r4 = r22
        L_0x00e4:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x003d }
            r17 = r15
            com.transsion.subtitle_download.utils.b r15 = com.transsion.subtitle_download.utils.b.f67179a     // Catch:{ all -> 0x0181 }
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r19 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a     // Catch:{ all -> 0x0181 }
            r30 = r3
            java.lang.String r3 = r19.l()     // Catch:{ all -> 0x0181 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x018e }
            r14.<init>()     // Catch:{ all -> 0x018e }
            r14.append(r3)     // Catch:{ all -> 0x018e }
            r14.append(r8)     // Catch:{ all -> 0x018e }
            r14.append(r5)     // Catch:{ all -> 0x018e }
            r14.append(r9)     // Catch:{ all -> 0x018e }
            r14.append(r4)     // Catch:{ all -> 0x018e }
            r14.append(r10)     // Catch:{ all -> 0x018e }
            r14.append(r6)     // Catch:{ all -> 0x018e }
            r14.append(r11)     // Catch:{ all -> 0x018e }
            r14.append(r2)     // Catch:{ all -> 0x018e }
            r14.append(r12)     // Catch:{ all -> 0x018e }
            r14.append(r7)     // Catch:{ all -> 0x018e }
            r14.append(r13)     // Catch:{ all -> 0x018e }
            r14.append(r0)     // Catch:{ all -> 0x018e }
            java.lang.String r0 = " --> subtitles = "
            r14.append(r0)     // Catch:{ all -> 0x018e }
            r14.append(r1)     // Catch:{ all -> 0x018e }
            java.lang.String r0 = r14.toString()     // Catch:{ all -> 0x018e }
            r15.a(r0)     // Catch:{ all -> 0x018e }
            r15 = 0
            r14 = r29
            r14.L$0 = r15     // Catch:{ all -> 0x0181 }
            r14.L$1 = r15     // Catch:{ all -> 0x0181 }
            r14.L$2 = r15     // Catch:{ all -> 0x0181 }
            r14.L$3 = r15     // Catch:{ all -> 0x0181 }
            r14.L$4 = r15     // Catch:{ all -> 0x0181 }
            r14.L$5 = r15     // Catch:{ all -> 0x0181 }
            r14.L$6 = r15     // Catch:{ all -> 0x0181 }
            r14.L$7 = r15     // Catch:{ all -> 0x0181 }
            r0 = 2
            r14.label = r0     // Catch:{ all -> 0x0181 }
            r6 = 0
            r0 = 4
            r16 = 0
            r20 = 0
            r3 = r1
            r1 = r19
            r19 = r2
            r2 = r3
            r3 = r30
            r21 = r7
            r7 = r0
            r15 = r8
            r8 = r16
            r23 = r9
            r9 = r20
            r24 = r10
            r10 = r19
            r25 = r11
            r11 = r21
            r26 = r12
            r12 = r18
            r27 = r13
            r13 = r29
            java.lang.Object r0 = r1.g(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x017d }
            r1 = r17
            if (r0 != r1) goto L_0x0174
            return r1
        L_0x0174:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x017b }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x017b }
            goto L_0x019c
        L_0x017b:
            r0 = move-exception
            goto L_0x0192
        L_0x017d:
            r0 = move-exception
        L_0x017e:
            r1 = r17
            goto L_0x0192
        L_0x0181:
            r0 = move-exception
        L_0x0182:
            r15 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            goto L_0x017e
        L_0x018e:
            r0 = move-exception
            r14 = r29
            goto L_0x0182
        L_0x0192:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x019c:
            java.lang.String r2 = r14.$subjectId
            java.lang.String r3 = r14.$resourceId
            java.lang.String r4 = r14.$videoResourceId
            java.lang.String r5 = r14.$ugcVideoId
            java.lang.String r6 = r14.$collectionId
            java.lang.String r7 = r14.$idType
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r8 = r14.$resultCallback
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x01b1
            goto L_0x0222
        L_0x01b1:
            com.transsion.subtitle_download.utils.b r9 = com.transsion.subtitle_download.utils.b.f67179a
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask r10 = com.transsion.subtitle_download.task.GetInStationSubtitleListTask.f67149a
            java.lang.String r10 = r10.l()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            r11.append(r15)
            r11.append(r2)
            r2 = r23
            r11.append(r2)
            r11.append(r3)
            r2 = r24
            r11.append(r2)
            r11.append(r4)
            r2 = r25
            r11.append(r2)
            r11.append(r5)
            r2 = r26
            r11.append(r2)
            r11.append(r6)
            r2 = r27
            r11.append(r2)
            r11.append(r7)
            java.lang.String r2 = " - --> 请求接口发生异常 --> Throwable.it = "
            r11.append(r2)
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            r9.b(r0)
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            com.transsion.subtitle_download.task.GetInStationSubtitleListTask$downloadUGCVideo$1$2$1 r2 = new com.transsion.subtitle_download.task.GetInStationSubtitleListTask$downloadUGCVideo$1$2$1
            r3 = 0
            r2.<init>(r8, r3)
            r14.L$0 = r3
            r14.L$1 = r3
            r14.L$2 = r3
            r14.L$3 = r3
            r14.L$4 = r3
            r14.L$5 = r3
            r14.L$6 = r3
            r14.L$7 = r3
            r3 = 3
            r14.label = r3
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r2, r14)
            if (r0 != r1) goto L_0x0222
            return r1
        L_0x0222:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.GetInStationSubtitleListTask$downloadUGCVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((GetInStationSubtitleListTask$downloadUGCVideo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
