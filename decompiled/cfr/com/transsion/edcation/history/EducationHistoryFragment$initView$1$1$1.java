/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import com.transsion.edcation.history.EducationHistoryFragment;
import com.transsion.edcation.history.EducationHistoryFragment$initView$1$1$1$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class EducationHistoryFragment$initView$1$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ EducationHistoryFragment this$0;

    EducationHistoryFragment$initView$1$1$1(EducationHistoryFragment educationHistoryFragment, Continuation continuation) {
        this.this$0 = educationHistoryFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        EducationHistoryFragment educationHistoryFragment = this.this$0;
        object = new EducationHistoryFragment$initView$1$1$1(educationHistoryFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EducationHistoryFragment$initView$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EducationHistoryFragment$initView$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            a2 a22;
            int n8;
            Object object2;
            block6: {
                int n9;
                int n10;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = this.this$0;
                this.label = n9;
                n10 = 0;
                a22 = null;
                object = EducationHistoryFragment.d0((EducationHistoryFragment)object, false, this);
                if (object == object2) {
                    return object2;
                }
            }
            object = (List)object;
            a22 = y0.c();
            EducationHistoryFragment educationHistoryFragment = this.this$0;
            EducationHistoryFragment$initView$1$1$1$1 educationHistoryFragment$initView$1$1$1$1 = new EducationHistoryFragment$initView$1$1$1$1((List)object, educationHistoryFragment, null);
            this.label = n8;
            object = i.g(a22, educationHistoryFragment$initView$1$1$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

