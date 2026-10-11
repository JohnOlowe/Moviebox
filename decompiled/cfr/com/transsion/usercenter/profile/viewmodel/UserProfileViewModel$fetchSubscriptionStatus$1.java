/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.bean.SubscriptionStatus;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel$fetchSubscriptionStatus$1$dto$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class UserProfileViewModel$fetchSubscriptionStatus$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $targetUID;
    int label;
    final /* synthetic */ UserProfileViewModel this$0;

    UserProfileViewModel$fetchSubscriptionStatus$1(UserProfileViewModel userProfileViewModel, String string2, Continuation continuation) {
        this.this$0 = userProfileViewModel;
        this.$targetUID = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UserProfileViewModel userProfileViewModel = this.this$0;
        String string2 = this.$targetUID;
        object = new UserProfileViewModel$fetchSubscriptionStatus$1(userProfileViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UserProfileViewModel$fetchSubscriptionStatus$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UserProfileViewModel$fetchSubscriptionStatus$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        int n8;
        Object object3;
        block10: {
            block7: {
                block9: {
                    block8: {
                        block6: {
                            object3 = IntrinsicsKt.f();
                            n8 = this.label;
                            int n9 = 1;
                            if (n8 != 0) {
                                if (n8 != n9) {
                                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object;
                                }
                                ResultKt.b(object);
                                break block6;
                            }
                            ResultKt.b(object);
                            try {
                                object = y0.b();
                                UserProfileViewModel userProfileViewModel = this.this$0;
                                String string2 = this.$targetUID;
                                object2 = new UserProfileViewModel$fetchSubscriptionStatus$1$dto$1(userProfileViewModel, string2, null);
                                this.label = n9;
                                object = i.g((CoroutineContext)object, (Function2)object2, this);
                                if (object != object3) break block6;
                                return object3;
                            }
                            catch (Exception exception2) {}
                        }
                        object = (BaseDto)object;
                        object3 = ((BaseDto)object).getCode();
                        object2 = "0";
                        boolean bl = Intrinsics.c(object3, object2);
                        if (!bl || (object3 = ((BaseDto)object).getData()) == null) break block7;
                        object3 = this.this$0;
                        object3 = UserProfileViewModel.g((UserProfileViewModel)object3);
                        object = ((BaseDto)object).getData();
                        if ((object = (SubscriptionStatus)object) == null) break block8;
                        boolean bl2 = ((SubscriptionStatus)object).isSubscribed();
                        object = Boxing.a(bl2);
                        break block9;
                        break block10;
                    }
                    boolean bl = false;
                    object = null;
                }
                ((b0)object3).q(object);
                return Unit.a;
            }
            object = this.this$0;
            object = UserProfileViewModel.g((UserProfileViewModel)object);
            ((b0)object).q(null);
            return Unit.a;
        }
        object3 = a.a;
        Object object4 = exception2.getMessage();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("fetchSubscriptionStatus error: ");
        ((StringBuilder)object2).append((String)object4);
        object4 = ((StringBuilder)object2).toString();
        n8 = 0;
        object2 = null;
        String string3 = "UserProfileVM";
        ((a$a)object3).i(string3, (String)object4, false);
        object4 = UserProfileViewModel.g(this.this$0);
        ((b0)object4).q(null);
        return Unit.a;
    }
}

