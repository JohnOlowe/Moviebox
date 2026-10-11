/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase$b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import mn.a;

final class AbsNotificationRenderer$updateMsgStatus$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ LocalPushMessage $msgBean;
    Object L$0;
    Object L$1;
    int label;

    AbsNotificationRenderer$updateMsgStatus$1(LocalPushMessage localPushMessage, Context context, Continuation continuation) {
        this.$msgBean = localPushMessage;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalPushMessage localPushMessage = this.$msgBean;
        Context context = this.$context;
        object = new AbsNotificationRenderer$updateMsgStatus$1(localPushMessage, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsNotificationRenderer$updateMsgStatus$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsNotificationRenderer$updateMsgStatus$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            LocalPushMessage localPushMessage;
            Object object2;
            int n8;
            int n9;
            Object object3;
            block10: {
                block6: {
                    block7: {
                        block8: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block6;
                            if (n10 == n8) break block7;
                            if (n10 != n9) break block8;
                            ResultKt.b(object);
                            break block9;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (a)this.L$1;
                    localPushMessage = (LocalPushMessage)this.L$0;
                    ResultKt.b(object);
                    break block10;
                }
                ResultKt.b(object);
                a$a a$a = lg.a.a;
                object = this.$msgBean.getMessageId();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("updateMsgStatus: updating status for ");
                ((StringBuilder)object2).append((String)object);
                String string2 = ((StringBuilder)object2).toString();
                int n11 = 4;
                String string3 = "M_PUSH_SDK";
                a$a.f(a$a, string3, string2, false, n11, null);
                object = PushDatabase.p;
                object2 = this.$context;
                object2 = ((PushDatabase$b)object).b((Context)object2).j0();
                localPushMessage = this.$msgBean;
                object = localPushMessage.getMessageId();
                if (object == null) {
                    object = "";
                }
                this.L$0 = localPushMessage;
                this.L$1 = object2;
                this.label = n8;
                if ((object = object2.g((String)object, this)) == object3) {
                    return object3;
                }
            }
            object = (LocalPushMessage)object;
            if (object != null) {
                int n12;
                ((LocalPushMessage)object).setMsgStatus(n8);
                long l8 = System.currentTimeMillis();
                ((LocalPushMessage)object).setShowTime(l8);
                int n13 = localPushMessage.getTriggerSource();
                if (n13 == n8) {
                    ((LocalPushMessage)object).setHasScreenOn(n8 != 0);
                }
                if ((n12 = localPushMessage.getTriggerSource()) == n9) {
                    ((LocalPushMessage)object).setForceShow(n8 != 0);
                }
                n8 = 0;
                this.L$0 = null;
                this.L$1 = null;
                this.label = n9;
                if ((object = object2.f((LocalPushMessage)object, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

