/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import com.transsion.edcation.history.EducationHistoryFragment;
import com.transsion.edcation.history.EducationHistoryFragment$onResume$1$1;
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
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

final class EducationHistoryFragment$onResume$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ EducationHistoryFragment this$0;

    EducationHistoryFragment$onResume$1(EducationHistoryFragment educationHistoryFragment, Continuation continuation) {
        this.this$0 = educationHistoryFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        EducationHistoryFragment educationHistoryFragment = this.this$0;
        object = new EducationHistoryFragment$onResume$1(educationHistoryFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EducationHistoryFragment$onResume$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EducationHistoryFragment$onResume$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            int n8;
            Object object2;
            block8: {
                int n9;
                int n10;
                block9: {
                    block3: {
                        block4: {
                            block5: {
                                block6: {
                                    object2 = IntrinsicsKt.f();
                                    int n11 = this.label;
                                    n8 = 3;
                                    n10 = 2;
                                    n9 = 1;
                                    if (n11 == 0) break block3;
                                    if (n11 == n9) break block4;
                                    if (n11 == n10) break block5;
                                    if (n11 != n8) break block6;
                                    ResultKt.b(object);
                                    break block7;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block8;
                        }
                        ResultKt.b(object);
                        break block9;
                    }
                    ResultKt.b(object);
                    this.label = n9;
                    long l8 = 1000L;
                    object = u0.a(l8, this);
                    if (object == object2) {
                        return object2;
                    }
                }
                object = this.this$0;
                this.label = n10;
                object = EducationHistoryFragment.d0((EducationHistoryFragment)object, n9 != 0, this);
                if (object == object2) {
                    return object2;
                }
            }
            object = (List)object;
            a2 a22 = y0.c();
            EducationHistoryFragment educationHistoryFragment = this.this$0;
            EducationHistoryFragment$onResume$1$1 educationHistoryFragment$onResume$1$1 = new EducationHistoryFragment$onResume$1$1(educationHistoryFragment, (List)object, null);
            this.label = n8;
            object = i.g(a22, educationHistoryFragment$onResume$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

