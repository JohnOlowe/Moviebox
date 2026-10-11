/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.FileManagerFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FileManagerFragment$initData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ FileManagerFragment this$0;

    FileManagerFragment$initData$1(FileManagerFragment fileManagerFragment, Continuation continuation) {
        this.this$0 = fileManagerFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FileManagerFragment fileManagerFragment = this.this$0;
        object = new FileManagerFragment$initData$1(fileManagerFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileManagerFragment$initData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileManagerFragment$initData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = FileManagerFragment.J0(this.this$0);
            this.label = n9;
            object = object.C(this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

