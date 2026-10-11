package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;

/* compiled from: source */
public final class SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1 implements b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f67119a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ SubtitleDownloadViewModel f67120b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ i f67121c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ String f67122d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ DownloadBean f67123e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ String f67124f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ int f67125g;

    public SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1(b bVar, SubtitleDownloadViewModel subtitleDownloadViewModel, i iVar, String str, DownloadBean downloadBean, String str2, int i11) {
        this.f67119a = bVar;
        this.f67120b = subtitleDownloadViewModel;
        this.f67121c = iVar;
        this.f67122d = str;
        this.f67123e = downloadBean;
        this.f67124f = str2;
        this.f67125g = i11;
    }

    public Object a(c cVar, Continuation continuation) {
        b bVar = this.f67119a;
        final SubtitleDownloadViewModel subtitleDownloadViewModel = this.f67120b;
        final i iVar = this.f67121c;
        final String str = this.f67122d;
        final DownloadBean downloadBean = this.f67123e;
        final String str2 = this.f67124f;
        final int i11 = this.f67125g;
        final c cVar2 = cVar;
        Object a11 = bVar.a(new c() {
            /* JADX WARNING: Code restructure failed: missing block: B:21:0x0054, code lost:
                if (r1.isEmpty() != false) goto L_0x0056;
             */
            /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
            /* JADX WARNING: Removed duplicated region for block: B:29:0x007f A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r14
                    com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L_0x0018
                L_0x0013:
                    com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1
                    r0.<init>(r12, r14)
                L_0x0018:
                    java.lang.Object r14 = r0.result
                    java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                    int r1 = r0.label
                    r9 = 0
                    r10 = 2
                    r2 = 1
                    if (r1 == 0) goto L_0x003d
                    if (r1 == r2) goto L_0x0035
                    if (r1 != r10) goto L_0x002d
                    kotlin.ResultKt.b(r14)
                    goto L_0x0080
                L_0x002d:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L_0x0035:
                    java.lang.Object r13 = r0.L$0
                    kotlinx.coroutines.flow.c r13 = (kotlinx.coroutines.flow.c) r13
                    kotlin.ResultKt.b(r14)
                    goto L_0x0072
                L_0x003d:
                    kotlin.ResultKt.b(r14)
                    kotlinx.coroutines.flow.c r14 = r2
                    com.transsion.subtitle.bean.SubtitleSearchListBean r13 = (com.transsion.subtitle.bean.SubtitleSearchListBean) r13
                    if (r13 == 0) goto L_0x004b
                    java.util.List r1 = r13.getItems()
                    goto L_0x004c
                L_0x004b:
                    r1 = r9
                L_0x004c:
                    java.util.Collection r1 = (java.util.Collection) r1
                    if (r1 == 0) goto L_0x0056
                    boolean r1 = r1.isEmpty()
                    if (r1 == 0) goto L_0x0075
                L_0x0056:
                    com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel r1 = r3
                    com.transsion.subtitle.fragment.i r13 = r4
                    java.lang.String r3 = r5
                    com.transsion.baselib.db.download.DownloadBean r4 = r6
                    java.lang.String r5 = r7
                    int r6 = r8
                    r0.L$0 = r14
                    r0.label = r2
                    r2 = r13
                    r7 = r0
                    java.lang.Object r13 = r1.r(r2, r3, r4, r5, r6, r7)
                    if (r13 != r8) goto L_0x006f
                    return r8
                L_0x006f:
                    r11 = r14
                    r14 = r13
                    r13 = r11
                L_0x0072:
                    r11 = r14
                    r14 = r13
                    r13 = r11
                L_0x0075:
                    r0.L$0 = r9
                    r0.label = r10
                    java.lang.Object r13 = r14.emit(r13, r0)
                    if (r13 != r8) goto L_0x0080
                    return r8
                L_0x0080:
                    kotlin.Unit r13 = kotlin.Unit.f74408a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }, continuation);
        if (a11 == IntrinsicsKt.f()) {
            return a11;
        }
        return Unit.f74408a;
    }
}
