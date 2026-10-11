/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import gm.i;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FileDownloadTaskManager$executeTask$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $pages;
    int label;

    FileDownloadTaskManager$executeTask$2$1(List list2, Continuation continuation) {
        this.$pages = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$pages;
        object = new FileDownloadTaskManager$executeTask$2$1(list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileDownloadTaskManager$executeTask$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileDownloadTaskManager$executeTask$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            String string2;
            Object object2;
            Object object3 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    break block10;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
            try {
                object = i.a;
                object2 = "DR_FileDownloadTaskManager";
                string2 = "<executeTask> start";
            }
            catch (Throwable throwable) {}
            ((i)object).a((String)object2, string2);
            object = FileDownloadTaskManager.a;
            object2 = this.$pages;
            this.label = n9;
            object = FileDownloadTaskManager.f((FileDownloadTaskManager)object, (List)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

