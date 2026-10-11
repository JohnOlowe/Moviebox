/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.image.blurhash;

import com.transsion.shorttv_pugc.base.image.blurhash.BlurHash;
import com.transsion.shorttv_pugc.base.image.blurhash.BlurHash$execute$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class BlurHash$execute$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $blurString;
    final /* synthetic */ int $height;
    final /* synthetic */ Function1 $response;
    final /* synthetic */ int $width;
    Object L$0;
    int label;
    final /* synthetic */ BlurHash this$0;

    BlurHash$execute$1(BlurHash blurHash, String string2, Function1 function1, int n8, int n9, Continuation continuation) {
        this.this$0 = blurHash;
        this.$blurString = string2;
        this.$response = function1;
        this.$width = n8;
        this.$height = n9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BlurHash blurHash = this.this$0;
        String string2 = this.$blurString;
        Function1 function1 = this.$response;
        int n8 = this.$width;
        int n9 = this.$height;
        object = new BlurHash$execute$1(blurHash, string2, function1, n8, n9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BlurHash$execute$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BlurHash$execute$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object2 = (Ref$ObjectRef)this.L$0;
            ResultKt.b(object);
        } else {
            BlurHash$execute$1$1 blurHash$execute$1$1;
            ResultKt.b(object);
            object = new Ref$ObjectRef();
            Object object3 = this.this$0;
            Object object4 = this.$blurString;
            ((Ref$ObjectRef)object).element = object3 = BlurHash.b((BlurHash)object3, (String)object4);
            object3 = y0.b();
            String string2 = this.$blurString;
            int n10 = this.$width;
            int n11 = this.$height;
            BlurHash blurHash = this.this$0;
            object4 = blurHash$execute$1$1;
            blurHash$execute$1$1 = new BlurHash$execute$1$1((Ref$ObjectRef)object, string2, n10, n11, blurHash, null);
            this.L$0 = object;
            this.label = n9;
            object3 = i.g((CoroutineContext)object3, blurHash$execute$1$1, this);
            if (object3 == object2) {
                return object2;
            }
            object2 = object;
        }
        object = this.$response;
        object2 = ((Ref$ObjectRef)object2).element;
        Intrinsics.e(object2);
        object.invoke(object2);
        return Unit.a;
    }
}

