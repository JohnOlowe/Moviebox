/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.viewmodel.subscription.SubFollowingsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import vg.a;

final class SubFollowingsViewModel$getSubscriptionFollowingsData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $cursor;
    int label;
    final /* synthetic */ SubFollowingsViewModel this$0;

    SubFollowingsViewModel$getSubscriptionFollowingsData$1(SubFollowingsViewModel subFollowingsViewModel, String string2, Continuation continuation) {
        this.this$0 = subFollowingsViewModel;
        this.$cursor = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubFollowingsViewModel subFollowingsViewModel = this.this$0;
        String string2 = this.$cursor;
        object = new SubFollowingsViewModel$getSubscriptionFollowingsData$1(subFollowingsViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubFollowingsViewModel$getSubscriptionFollowingsData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubFollowingsViewModel$getSubscriptionFollowingsData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        Object object3;
        Object object4;
        boolean bl;
        Object object5;
        block6: {
            object5 = IntrinsicsKt.f();
            boolean bl2 = this.label;
            bl = true;
            if (bl2) {
                if (bl2 != bl) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            try {
                object = this.this$0;
                object = SubFollowingsViewModel.d((SubFollowingsViewModel)object);
                object4 = a.a;
                object4 = ((vg.a$a)object4).a();
                object3 = this.$cursor;
                object3 = String.valueOf(object3);
                object2 = this.this$0;
                int n8 = SubFollowingsViewModel.c((SubFollowingsViewModel)object2);
                this.label = bl;
                object = object.a((String)object4, (String)object3, n8, this);
                if (object != object5) break block6;
                return object5;
            }
            catch (Exception exception2) {}
        }
        object = (BaseDto)object;
        object3 = lg.a.a;
        object2 = "SubFollowingsViewModel";
        object5 = new StringBuilder();
        object4 = "Followings List data ";
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append(object);
        String string2 = ((StringBuilder)object5).toString();
        int n9 = 4;
        a$a.f((a$a)object3, (String)object2, string2, false, n9, null);
        object5 = this.this$0;
        object5 = ((SubFollowingsViewModel)object5).e();
        object = ((BaseDto)object).getData();
        ((b0)object5).n(object);
        return Unit.a;
        exception2.printStackTrace();
        object5 = lg.a.a;
        object4 = SubFollowingsViewModel.class.getSimpleName();
        Intrinsics.g(object4, "getSimpleName(...)");
        String string3 = exception2.getMessage();
        object3 = new StringBuilder();
        object2 = "exceptionHandler ";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        string3 = ((StringBuilder)object3).toString();
        ((a$a)object5).i((String)object4, string3, bl);
        return Unit.a;
    }
}

