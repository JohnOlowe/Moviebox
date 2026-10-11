/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.qrcode;

import com.google.zxing.BarcodeFormat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import xe.b;

final class QrCodeUtil$syncEncodeQRCode$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $height;
    final /* synthetic */ String $text;
    final /* synthetic */ int $width;
    int label;

    QrCodeUtil$syncEncodeQRCode$2(String string2, int n8, int n9, Continuation continuation) {
        this.$text = string2;
        this.$width = n8;
        this.$height = n9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$text;
        int n8 = this.$width;
        int n9 = this.$height;
        object = new QrCodeUtil$syncEncodeQRCode$2(string2, n8, n9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (QrCodeUtil$syncEncodeQRCode$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((QrCodeUtil$syncEncodeQRCode$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = this.$text;
            n8 = this.$width;
            int n9 = this.$height;
            Object object3 = Result.Companion;
            object3 = new b();
            BarcodeFormat barcodeFormat = BarcodeFormat.QR_CODE;
            object = ((b)object3).b((String)object, barcodeFormat, n8, n9);
            object = ((b)object3).a((id.b)object);
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            object2 = Result.exceptionOrNull-impl(object);
            if (object2 != null) {
                object = null;
            }
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

