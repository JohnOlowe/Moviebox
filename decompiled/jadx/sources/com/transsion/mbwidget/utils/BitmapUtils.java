package com.transsion.mbwidget.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.blankj.utilcode.util.Utils;
import com.transsion.mbwidget.R$mipmap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class BitmapUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final BitmapUtils f55239a = new BitmapUtils();

    private BitmapUtils() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f A[SYNTHETIC, Splitter:B:20:0x004f] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0098 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(android.content.Context r9, java.lang.String r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$1 r0 = (com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$1 r0 = new com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$1
            r0.<init>(r8, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r2 = r0.L$0
            android.content.Context r2 = (android.content.Context) r2
            kotlin.ResultKt.b(r12)     // Catch:{ Exception -> 0x0035 }
            goto L_0x0069
        L_0x0035:
            r12 = move-exception
            r7 = r0
            r0 = r10
            r10 = r2
        L_0x0039:
            r2 = r7
            goto L_0x006f
        L_0x003b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0043:
            kotlin.ResultKt.b(r12)
            r12 = 0
            r7 = r10
            r10 = r9
            r9 = r12
            r12 = r11
            r11 = r7
        L_0x004c:
            r2 = 0
            if (r9 >= r12) goto L_0x0098
            kotlinx.coroutines.i0 r4 = kotlinx.coroutines.y0.b()     // Catch:{ Exception -> 0x006a }
            com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$2 r5 = new com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$2     // Catch:{ Exception -> 0x006a }
            r5.<init>(r10, r11, r2)     // Catch:{ Exception -> 0x006a }
            r0.L$0 = r10     // Catch:{ Exception -> 0x006a }
            r0.L$1 = r11     // Catch:{ Exception -> 0x006a }
            r0.I$0 = r12     // Catch:{ Exception -> 0x006a }
            r0.I$1 = r9     // Catch:{ Exception -> 0x006a }
            r0.label = r3     // Catch:{ Exception -> 0x006a }
            java.lang.Object r12 = kotlinx.coroutines.i.g(r4, r5, r0)     // Catch:{ Exception -> 0x006a }
            if (r12 != r1) goto L_0x0069
            return r1
        L_0x0069:
            return r12
        L_0x006a:
            r2 = move-exception
            r7 = r0
            r0 = r12
            r12 = r2
            goto L_0x0039
        L_0x006f:
            int r9 = r9 + r3
            lg.a$a r4 = lg.a.f27369a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "load Bitmap Failed-attempt-"
            r5.append(r6)
            r5.append(r9)
            java.lang.String r6 = " :"
            r5.append(r6)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "DeskWidget_"
            r4.c(r6, r5, r3)
            if (r9 != r0) goto L_0x0095
            r12.printStackTrace()
        L_0x0095:
            r12 = r0
            r0 = r2
            goto L_0x004c
        L_0x0098:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.utils.BitmapUtils.e(android.content.Context, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object f(BitmapUtils bitmapUtils, Context context, String str, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 2;
        }
        return bitmapUtils.e(context, str, i11, continuation);
    }

    public final Bitmap b(int i11) {
        Bitmap decodeResource = BitmapFactory.decodeResource(Utils.a().getResources(), i11);
        Intrinsics.g(decodeResource, "decodeResource(...)");
        return decodeResource;
    }

    public final Bitmap c() {
        return b(R$mipmap.ic_default_cover);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(android.content.Context r20, java.lang.String r21, int r22, kotlin.coroutines.Continuation r23) {
        /*
            r19 = this;
            r0 = r22
            r1 = r23
            boolean r2 = r1 instanceof com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$1
            if (r2 == 0) goto L_0x0019
            r2 = r1
            com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$1 r2 = (com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.label = r3
            r3 = r19
            goto L_0x0020
        L_0x0019:
            com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$1 r2 = new com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$1
            r3 = r19
            r2.<init>(r3, r1)
        L_0x0020:
            java.lang.Object r1 = r2.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r2.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x003a
            if (r5 != r6) goto L_0x0032
            kotlin.ResultKt.b(r1)
            goto L_0x0089
        L_0x0032:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003a:
            kotlin.ResultKt.b(r1)
            if (r21 == 0) goto L_0x009d
            int r1 = r21.length()
            if (r1 != 0) goto L_0x0046
            goto L_0x009d
        L_0x0046:
            kotlinx.coroutines.i0 r1 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r8 = kotlinx.coroutines.o0.a(r1)
            if (r0 > 0) goto L_0x0056
            int r0 = com.blankj.utilcode.util.y.e()
        L_0x0054:
            r11 = r0
            goto L_0x005f
        L_0x0056:
            int r1 = com.blankj.utilcode.util.y.e()
            int r0 = kotlin.ranges.RangesKt.i(r0, r1)
            goto L_0x0054
        L_0x005f:
            ej.g r9 = ej.g.f61214a
            r17 = 124(0x7c, float:1.74E-43)
            r18 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r10 = r21
            java.lang.String r0 = ej.g.b(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$bitmap$1 r11 = new com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$bitmap$1
            r1 = r20
            r11.<init>(r1, r0, r7)
            r12 = 3
            r13 = 0
            r9 = 0
            r10 = 0
            kotlinx.coroutines.r0 r0 = kotlinx.coroutines.k.b(r8, r9, r10, r11, r12, r13)
            r2.label = r6
            java.lang.Object r1 = r0.i(r2)
            if (r1 != r4) goto L_0x0089
            return r4
        L_0x0089:
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L_0x009d
            boolean r0 = r1.isRecycled()
            if (r0 != 0) goto L_0x009d
            android.graphics.Bitmap$Config r0 = r1.getConfig()
            if (r0 == 0) goto L_0x009d
            android.graphics.Bitmap r7 = r1.copy(r0, r6)
        L_0x009d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.utils.BitmapUtils.d(android.content.Context, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
