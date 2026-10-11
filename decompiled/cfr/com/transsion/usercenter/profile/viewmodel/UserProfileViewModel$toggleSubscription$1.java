/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.bean.ToggleSubscriptionRequest;
import com.transsion.usercenter.profile.bean.ToggleSubscriptionResult;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel$toggleSubscription$1$dto$1;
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
import okhttp3.RequestBody;

final class UserProfileViewModel$toggleSubscription$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $subscribe;
    final /* synthetic */ String $targetUID;
    int label;
    final /* synthetic */ UserProfileViewModel this$0;

    UserProfileViewModel$toggleSubscription$1(String string2, boolean bl, UserProfileViewModel userProfileViewModel, Continuation continuation) {
        this.$targetUID = string2;
        this.$subscribe = bl;
        this.this$0 = userProfileViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$targetUID;
        boolean bl = this.$subscribe;
        UserProfileViewModel userProfileViewModel = this.this$0;
        object = new UserProfileViewModel$toggleSubscription$1(string2, bl, userProfileViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UserProfileViewModel$toggleSubscription$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UserProfileViewModel$toggleSubscription$1)object).invokeSuspend(object2);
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
                                object2 = this.$targetUID;
                                boolean bl = this.$subscribe;
                                object = new ToggleSubscriptionRequest((String)object2, bl);
                                object = o.j(object);
                                object2 = b.a;
                                Intrinsics.e(object);
                                object = ((b$a)object2).a(object);
                                object2 = y0.b();
                                UserProfileViewModel userProfileViewModel = this.this$0;
                                UserProfileViewModel$toggleSubscription$1$dto$1 userProfileViewModel$toggleSubscription$1$dto$1 = new UserProfileViewModel$toggleSubscription$1$dto$1(userProfileViewModel, (RequestBody)object, null);
                                this.label = n9;
                                object = i.g((CoroutineContext)object2, userProfileViewModel$toggleSubscription$1$dto$1, this);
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
                        if ((object = (ToggleSubscriptionResult)object) == null) break block8;
                        boolean bl2 = ((ToggleSubscriptionResult)object).isSubscribed();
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
        ((StringBuilder)object2).append("toggleSubscription error: ");
        ((StringBuilder)object2).append((String)object4);
        object4 = ((StringBuilder)object2).toString();
        n8 = 0;
        object2 = null;
        String string2 = "UserProfileVM";
        ((a$a)object3).i(string2, (String)object4, false);
        object4 = UserProfileViewModel.g(this.this$0);
        ((b0)object4).q(null);
        return Unit.a;
    }
}

