/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.image.blurhash;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.transsion.shorttv_pugc.base.image.blurhash.BlurHash;
import com.transsion.shorttv_pugc.base.image.blurhash.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;

final class BlurHash$execute$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$ObjectRef $blurBitmap;
    final /* synthetic */ String $blurString;
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BlurHash this$0;

    BlurHash$execute$1$1(Ref$ObjectRef ref$ObjectRef, String string2, int n8, int n9, BlurHash blurHash, Continuation continuation) {
        this.$blurBitmap = ref$ObjectRef;
        this.$blurString = string2;
        this.$width = n8;
        this.$height = n9;
        this.this$0 = blurHash;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$blurBitmap;
        String string2 = this.$blurString;
        int n8 = this.$width;
        int n9 = this.$height;
        BlurHash blurHash = this.this$0;
        BlurHash$execute$1$1 blurHash$execute$1$1 = new BlurHash$execute$1$1(ref$ObjectRef, string2, n8, n9, blurHash, continuation);
        blurHash$execute$1$1.L$0 = object;
        return blurHash$execute$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BlurHash$execute$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BlurHash$execute$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.$blurBitmap;
            Object object2 = (BitmapDrawable)((Ref$ObjectRef)object).element;
            if (object2 == null) {
                object2 = this.$blurString;
                int n9 = this.$width;
                int n10 = this.$height;
                BlurHash blurHash = this.this$0;
                Object object3 = a.a;
                float f9 = BlurHash.d(blurHash);
                Object object4 = object2;
                object3 = ((a)object3).b((String)object2, n9, n10, f9, false);
                Resources resources = BlurHash.c(blurHash).getResources();
                ((Ref$ObjectRef)object).element = object4 = new BitmapDrawable(resources, (Bitmap)object3);
                Intrinsics.e(object4);
                BlurHash.a(blurHash, (String)object2, (BitmapDrawable)object4);
                object2 = Unit.a;
            }
            return object2;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

