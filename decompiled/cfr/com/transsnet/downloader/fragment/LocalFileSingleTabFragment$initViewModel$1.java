/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.LocalFileSingleTabFragment;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment$initViewModel$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalFileSingleTabFragment$initViewModel$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LocalFileSingleTabFragment this$0;

    LocalFileSingleTabFragment$initViewModel$1(LocalFileSingleTabFragment localFileSingleTabFragment, Continuation continuation) {
        this.this$0 = localFileSingleTabFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalFileSingleTabFragment localFileSingleTabFragment = this.this$0;
        object = new LocalFileSingleTabFragment$initViewModel$1(localFileSingleTabFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalFileSingleTabFragment$initViewModel$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalFileSingleTabFragment$initViewModel$1)object).invokeSuspend(object2);
    }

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
            object = this.this$0.G0().P();
            LocalFileSingleTabFragment localFileSingleTabFragment = this.this$0;
            LocalFileSingleTabFragment$initViewModel$1$1 localFileSingleTabFragment$initViewModel$1$1 = new LocalFileSingleTabFragment$initViewModel$1$1(localFileSingleTabFragment);
            this.label = n9;
            object = object.a(localFileSingleTabFragment$initViewModel$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}

