package com.transsion.videofloat.manager;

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
@DebugMetadata(c = "com.transsion.videofloat.manager.VideoFloatSubtitleControl$initSubtitle$2", f = "VideoFloatSubtitleControl.kt", l = {75, 78, 82, 84}, m = "invokeSuspend")
/* compiled from: source */
final class VideoFloatSubtitleControl$initSubtitle$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ VideoFloatSubtitleControl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoFloatSubtitleControl$initSubtitle$2(VideoFloatSubtitleControl videoFloatSubtitleControl, Continuation<? super VideoFloatSubtitleControl$initSubtitle$2> continuation) {
        super(2, continuation);
        this.this$0 = videoFloatSubtitleControl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoFloatSubtitleControl$initSubtitle$2(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ad A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ff A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x0033
            if (r1 == r5) goto L_0x002f
            if (r1 == r4) goto L_0x002b
            if (r1 == r3) goto L_0x0022
            if (r1 != r2) goto L_0x001a
            kotlin.ResultKt.b(r12)
            goto L_0x0100
        L_0x001a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0022:
            java.lang.Object r1 = r11.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r12)
            goto L_0x00ae
        L_0x002b:
            kotlin.ResultKt.b(r12)
            goto L_0x0084
        L_0x002f:
            kotlin.ResultKt.b(r12)
            goto L_0x005d
        L_0x0033:
            kotlin.ResultKt.b(r12)
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r12 = r11.this$0
            px.a r12 = r12.f70006b
            com.transsion.videofloat.bean.FloatPlayType r12 = r12.i()
            com.transsion.videofloat.bean.FloatPlayType r1 = com.transsion.videofloat.bean.FloatPlayType.STREAM
            if (r12 != r1) goto L_0x0069
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r12 = r11.this$0
            com.transsion.baselib.db.video.VideoDetailPlayDao r12 = r12.l()
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r1 = r11.this$0
            px.a r1 = r1.f70006b
            java.lang.String r1 = r1.r()
            r11.label = r5
            java.lang.Object r12 = r12.c(r1, r11)
            if (r12 != r0) goto L_0x005d
            return r0
        L_0x005d:
            com.transsion.baselib.db.video.VideoDetailPlayBean r12 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r12
            if (r12 == 0) goto L_0x0067
            java.lang.String r12 = r12.getSubtitleSelectId()
        L_0x0065:
            r1 = r12
            goto L_0x0093
        L_0x0067:
            r1 = r6
            goto L_0x0093
        L_0x0069:
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r12 = r11.this$0
            px.a r12 = r12.f70006b
            java.lang.String r12 = r12.p()
            if (r12 == 0) goto L_0x0067
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r1 = r11.this$0
            lj.c r1 = r1.j()
            r11.label = r4
            java.lang.Object r12 = r1.f(r12, r11)
            if (r12 != r0) goto L_0x0084
            return r0
        L_0x0084:
            com.transsion.baselib.db.download.DownloadBean r12 = (com.transsion.baselib.db.download.DownloadBean) r12
            if (r12 == 0) goto L_0x008d
            java.lang.String r12 = r12.getSubtitleSelectId()
            goto L_0x008e
        L_0x008d:
            r12 = r6
        L_0x008e:
            if (r12 == 0) goto L_0x0067
            java.lang.String r12 = ""
            goto L_0x0065
        L_0x0093:
            com.transsion.subtitle.h$a r12 = com.transsion.subtitle.h.f2110a
            com.transsion.subtitle.h r12 = r12.b()
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r4 = r11.this$0
            px.a r4 = r4.f70006b
            java.lang.String r4 = r4.t()
            r11.L$0 = r1
            r11.label = r3
            java.lang.Object r12 = r12.a(r4, r11)
            if (r12 != r0) goto L_0x00ae
            return r0
        L_0x00ae:
            java.util.List r12 = (java.util.List) r12
            lg.a$a r3 = lg.a.f27369a
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r4 = r11.this$0
            java.lang.String r4 = r4.f70007c
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r7 = r11.this$0
            px.a r7 = r7.f70006b
            java.lang.String r7 = r7.t()
            if (r12 == 0) goto L_0x00cd
            int r8 = r12.size()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)
            goto L_0x00ce
        L_0x00cd:
            r8 = r6
        L_0x00ce:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "float subtitle----loadFromDB id:"
            r9.append(r10)
            r9.append(r7)
            java.lang.String r7 = ", size:"
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = r9.toString()
            r3.c(r4, r7, r5)
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsion.videofloat.manager.VideoFloatSubtitleControl$initSubtitle$2$1 r4 = new com.transsion.videofloat.manager.VideoFloatSubtitleControl$initSubtitle$2$1
            com.transsion.videofloat.manager.VideoFloatSubtitleControl r5 = r11.this$0
            r4.<init>(r12, r5, r1, r6)
            r11.L$0 = r6
            r11.label = r2
            java.lang.Object r12 = kotlinx.coroutines.i.g(r3, r4, r11)
            if (r12 != r0) goto L_0x0100
            return r0
        L_0x0100:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoFloatSubtitleControl$initSubtitle$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoFloatSubtitleControl$initSubtitle$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
