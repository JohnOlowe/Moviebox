/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag;

import com.transsion.home.hashtag.HashTagViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;

final class HashTagViewModel$onTagClicked$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ HashTagViewModel this$0;

    HashTagViewModel$onTagClicked$1(HashTagViewModel hashTagViewModel, Continuation continuation) {
        this.this$0 = hashTagViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HashTagViewModel hashTagViewModel = this.this$0;
        object = new HashTagViewModel$onTagClicked$1(hashTagViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HashTagViewModel$onTagClicked$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HashTagViewModel$onTagClicked$1)object).invokeSuspend(object2);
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
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = n9;
            long l8 = 700L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        a$a a$a = a.a;
        object = HashTagViewModel.d(this.this$0);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onTagClicked: debounce delay finished, start refresh, tabSort=");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "HashTagViewModel", string2, false, 4, null);
        object = this.this$0;
        object2 = HashTagViewModel.d((HashTagViewModel)object);
        ((HashTagViewModel)object).A((String)object2);
        return Unit.a;
    }
}

