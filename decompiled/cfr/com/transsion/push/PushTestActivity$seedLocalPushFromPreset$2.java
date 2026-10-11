/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.mpush.core.db.PushDatabase;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import mn.a;

final class PushTestActivity$seedLocalPushFromPreset$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $seeded;
    Object L$0;
    Object L$1;
    int label;

    PushTestActivity$seedLocalPushFromPreset$2(List list2, Continuation continuation) {
        this.$seeded = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$seeded;
        object = new PushTestActivity$seedLocalPushFromPreset$2(list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$seedLocalPushFromPreset$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$seedLocalPushFromPreset$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Unit unit;
        block9: {
            block7: {
                Object object2;
                a a9;
                int n8;
                Object object3;
                block8: {
                    int n9;
                    block4: {
                        block5: {
                            block6: {
                                object3 = IntrinsicsKt.f();
                                int n10 = this.label;
                                n8 = 2;
                                n9 = 1;
                                unit = null;
                                if (n10 == 0) break block4;
                                if (n10 == n9) break block5;
                                if (n10 != n8) break block6;
                                ResultKt.b(object);
                                break block7;
                            }
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        a9 = (a)this.L$1;
                        object2 = (List)this.L$0;
                        ResultKt.b(object);
                        break block8;
                    }
                    ResultKt.b(object);
                    object = ln.a.a.d();
                    if (object == null || (a9 = ((PushDatabase)object).j0()) == null) break block9;
                    this.L$0 = object = this.$seeded;
                    this.L$1 = a9;
                    this.label = n9;
                    object2 = a9.a(this);
                    if (object2 == object3) {
                        return object3;
                    }
                    object2 = object;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = n8;
                object = a9.b((List)object2, this);
                if (object == object3) {
                    return object3;
                }
            }
            unit = Unit.a;
        }
        return unit;
    }
}

