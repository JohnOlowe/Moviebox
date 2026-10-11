/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.activity;

import android.content.Context;
import com.transsion.mpush.core.activity.SdkPushClickActivity;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase$b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class SdkPushClickActivity$handleIntent$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $msgId;
    int label;
    final /* synthetic */ SdkPushClickActivity this$0;

    SdkPushClickActivity$handleIntent$3(String string2, SdkPushClickActivity sdkPushClickActivity, Continuation continuation) {
        this.$msgId = string2;
        this.this$0 = sdkPushClickActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$msgId;
        SdkPushClickActivity sdkPushClickActivity = this.this$0;
        object = new SdkPushClickActivity$handleIntent$3(string2, sdkPushClickActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SdkPushClickActivity$handleIntent$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SdkPushClickActivity$handleIntent$3)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            try {
                ResultKt.b(object);
                return Unit.a;
            }
            catch (Exception exception2) {}
        } else {
            ResultKt.b(object);
            {
                Object object3 = a.a;
                String string2 = "M_PUSH_SDK";
                object = this.$msgId;
                Object object4 = new StringBuilder();
                String[] stringArray = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u66f4\u65b0\u6d88\u606f\u72b6\u6001\u4e3a\u5df2\u70b9\u51fb\uff0c\u6d88\u606fID\uff1a";
                ((StringBuilder)object4).append((String)stringArray);
                ((StringBuilder)object4).append((String)object);
                object = ((StringBuilder)object4).toString();
                stringArray = new String[]{object};
                int n10 = 4;
                a$a.r((a$a)object3, string2, stringArray, false, n10, null);
                object = PushDatabase.p;
                object4 = this.this$0;
                object4 = ((Context)object4).getApplicationContext();
                object3 = "getApplicationContext(...)";
                Intrinsics.g(object4, (String)object3);
                object = ((PushDatabase$b)object).b((Context)object4);
                object = ((PushDatabase)object).j0();
                object4 = this.$msgId;
                this.label = n9;
                n9 = 2;
                object = object.c((String)object4, n9, this);
                if (object != object2) return Unit.a;
                return object2;
            }
        }
        object2 = a.a;
        String string3 = this.$msgId;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u3010\u70b9\u51fb\u5904\u7406\u3011\u66f4\u65b0\u72b6\u6001\u5f02\u5e38\uff0c\u6d88\u606fID\uff1a");
        charSequence.append(string3);
        charSequence.append("\uff0c\u5f02\u5e38\uff1a");
        charSequence.append(exception2);
        charSequence = charSequence.toString();
        int n11 = 4;
        Object var8_12 = null;
        string3 = "M_PUSH_SDK";
        Object var5_7 = null;
        a$a.l((a$a)object2, string3, (String)charSequence, false, n11, null);
        exception2.printStackTrace();
        return Unit.a;
    }
}

