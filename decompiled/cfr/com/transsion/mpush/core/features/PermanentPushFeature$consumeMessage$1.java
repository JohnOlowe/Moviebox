/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase$b;
import com.transsion.mpush.core.features.PermanentPushFeature;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class PermanentPushFeature$consumeMessage$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    PermanentPushFeature$consumeMessage$1(PermanentPushFeature permanentPushFeature, String string2, Continuation continuation) {
        this.this$0 = permanentPushFeature;
        this.$id = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PermanentPushFeature permanentPushFeature = this.this$0;
        String string2 = this.$id;
        object = new PermanentPushFeature$consumeMessage$1(permanentPushFeature, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PermanentPushFeature$consumeMessage$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PermanentPushFeature$consumeMessage$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            Object object2;
            Object object3;
            Object object4;
            int n8;
            int n9;
            Object object5;
            block11: {
                boolean bl;
                block7: {
                    Object object6;
                    boolean bl2;
                    block8: {
                        block9: {
                            object5 = IntrinsicsKt.f();
                            n9 = this.label;
                            n8 = 1;
                            if (n9 == 0) break block8;
                            if (n9 != n8) break block9;
                            ResultKt.b(object);
                            break block10;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    object = PermanentPushFeature.e(this.this$0);
                    object4 = this.$id;
                    object = object.iterator();
                    do {
                        bl = object.hasNext();
                        object2 = null;
                        if (!bl) break block7;
                        object6 = object3 = object.next();
                    } while (!(bl2 = Intrinsics.c(object6 = ((PermanentPushMessage)object3).getSubjectId(), object4)));
                    break block11;
                }
                bl = false;
                object3 = null;
            }
            object3 = (PermanentPushMessage)object3;
            if (object3 != null) {
                PermanentPushFeature.e(this.this$0).remove(object3);
                object = PushDatabase.p;
                object4 = PermanentPushFeature.c(this.this$0);
                if (object4 == null) {
                    object4 = "context";
                    Intrinsics.z((String)object4);
                } else {
                    object2 = object4;
                }
                ((PushDatabase$b)object).b((Context)object2).k0().a((PermanentPushMessage)object3);
                object = PermanentPushFeature.e(this.this$0);
                int n10 = ((CopyOnWriteArrayList)object).size();
                object4 = this.this$0;
                n9 = PermanentPushFeature.d((PermanentPushFeature)object4);
                if (n10 < n9) {
                    object = this.this$0;
                    this.label = n8;
                    if ((object = PermanentPushFeature.b((PermanentPushFeature)object, this)) == object5) {
                        return object5;
                    }
                } else {
                    object = this.this$0;
                    PermanentPushFeature.h((PermanentPushFeature)object);
                }
            }
        }
        return Unit.a;
    }
}

