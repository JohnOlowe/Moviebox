/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

final class HeaderExtensionFragment$addListeners$10$1$1
extends SuspendLambda
implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HeaderExtensionFragment this$0;

    HeaderExtensionFragment$addListeners$10$1$1(HeaderExtensionFragment headerExtensionFragment, Continuation continuation) {
        this.this$0 = headerExtensionFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HeaderExtensionFragment headerExtensionFragment = this.this$0;
        HeaderExtensionFragment$addListeners$10$1$1 headerExtensionFragment$addListeners$10$1$1 = new HeaderExtensionFragment$addListeners$10$1$1(headerExtensionFragment, continuation);
        headerExtensionFragment$addListeners$10$1$1.L$0 = object;
        return headerExtensionFragment$addListeners$10$1$1;
    }

    public final Object invoke(CourseBean serializable, Continuation object) {
        serializable = (HeaderExtensionFragment$addListeners$10$1$1)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((HeaderExtensionFragment$addListeners$10$1$1)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            ResultKt.b(object);
            object = (CourseBean)this.L$0;
            Object object2 = ((CourseBean)object).getSubjectId();
            Object object3 = HeaderExtensionFragment.v0(this.this$0);
            if (object3 != null) {
                object3 = ((Subject)object3).getSubjectId();
            } else {
                n9 = 0;
                object3 = null;
            }
            n8 = Intrinsics.c(object2, object3) ? 1 : 0;
            if (n8 != 0) {
                object2 = HeaderExtensionFragment.v0(this.this$0);
                if (object2 != null) {
                    n9 = ((CourseBean)object).getSeenStatus();
                    object3 = Boxing.d(n9);
                    ((Subject)object2).setSeenStatus((Integer)object3);
                }
                object2 = this.this$0;
                int n10 = ((CourseBean)object).getSeenStatus();
                object = Boxing.d(n10);
                HeaderExtensionFragment.w0((HeaderExtensionFragment)object2, (Integer)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

