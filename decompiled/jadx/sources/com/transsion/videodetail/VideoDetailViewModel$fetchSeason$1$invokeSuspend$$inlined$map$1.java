package com.transsion.videodetail;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;

/* compiled from: source */
public final class VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1 implements b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f69759a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ VideoDetailViewModel f69760b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ String f69761c;

    public VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1(b bVar, VideoDetailViewModel videoDetailViewModel, String str) {
        this.f69759a = bVar;
        this.f69760b = videoDetailViewModel;
        this.f69761c = str;
    }

    public Object a(final c cVar, Continuation continuation) {
        b bVar = this.f69759a;
        final VideoDetailViewModel videoDetailViewModel = this.f69760b;
        final String str = this.f69761c;
        Object a11 = bVar.a(new c() {
            /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x0069 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r12
                    com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L_0x0018
                L_0x0013:
                    com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1
                    r0.<init>(r10, r12)
                L_0x0018:
                    java.lang.Object r12 = r0.result
                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                    int r1 = r0.label
                    r8 = 2
                    r2 = 1
                    if (r1 == 0) goto L_0x003c
                    if (r1 == r2) goto L_0x0034
                    if (r1 != r8) goto L_0x002c
                    kotlin.ResultKt.b(r12)
                    goto L_0x006a
                L_0x002c:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L_0x0034:
                    java.lang.Object r11 = r0.L$0
                    kotlinx.coroutines.flow.c r11 = (kotlinx.coroutines.flow.c) r11
                    kotlin.ResultKt.b(r12)
                    goto L_0x005e
                L_0x003c:
                    kotlin.ResultKt.b(r12)
                    kotlinx.coroutines.flow.c r12 = r5
                    java.lang.String r11 = (java.lang.String) r11
                    com.transsion.videodetail.VideoDetailViewModel r11 = r2
                    com.transsion.videodetail.b r1 = r11.A()
                    java.lang.String r11 = r3
                    r0.L$0 = r12
                    r0.label = r2
                    r3 = 0
                    r5 = 2
                    r6 = 0
                    r2 = r11
                    r4 = r0
                    java.lang.Object r11 = com.transsion.videodetail.b.a.b(r1, r2, r3, r4, r5, r6)
                    if (r11 != r7) goto L_0x005b
                    return r7
                L_0x005b:
                    r9 = r12
                    r12 = r11
                    r11 = r9
                L_0x005e:
                    r1 = 0
                    r0.L$0 = r1
                    r0.label = r8
                    java.lang.Object r11 = r11.emit(r12, r0)
                    if (r11 != r7) goto L_0x006a
                    return r7
                L_0x006a:
                    kotlin.Unit r11 = kotlin.Unit.f74408a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }, continuation);
        if (a11 == IntrinsicsKt.f()) {
            return a11;
        }
        return Unit.f74408a;
    }
}
