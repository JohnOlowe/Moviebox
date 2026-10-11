/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import tw.c;
import tw.c$a;

final class UserProfileVideoViewModel$requestPage$1$dto$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSelf;
    final /* synthetic */ String $pageToken;
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ UserProfileVideoViewModel this$0;

    UserProfileVideoViewModel$requestPage$1$dto$1(boolean bl, UserProfileVideoViewModel userProfileVideoViewModel, String string2, String string3, Continuation continuation) {
        this.$isSelf = bl;
        this.this$0 = userProfileVideoViewModel;
        this.$pageToken = string2;
        this.$uid = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isSelf;
        UserProfileVideoViewModel userProfileVideoViewModel = this.this$0;
        String string2 = this.$pageToken;
        String string3 = this.$uid;
        object = new UserProfileVideoViewModel$requestPage$1$dto$1(bl, userProfileVideoViewModel, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UserProfileVideoViewModel$requestPage$1$dto$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UserProfileVideoViewModel$requestPage$1$dto$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        block4: {
            int n8;
            int n9;
            Object object2;
            block5: {
                block3: {
                    int n10;
                    block2: {
                        object2 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 2;
                        n10 = 1;
                        if (n11 == 0) break block2;
                        if (n11 == n10) break block3;
                        if (n11 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        break block4;
                    }
                    ResultKt.b(object);
                    n8 = this.$isSelf;
                    if (n8 != 0) {
                        c c9 = UserProfileVideoViewModel.e(this.this$0);
                        String string2 = this.$pageToken;
                        n8 = UserProfileVideoViewModel.g(this.this$0);
                        Integer n12 = Boxing.d(n8);
                        this.label = n10;
                        int n13 = 4;
                        object = c$a.a(c9, string2, n12, null, this, n13, null);
                        if (object != object2) return (BaseDto)object;
                        return object2;
                    }
                    break block5;
                }
                ResultKt.b(object);
                return (BaseDto)object;
            }
            c c10 = UserProfileVideoViewModel.e(this.this$0);
            String string3 = this.$uid;
            String string4 = this.$pageToken;
            n8 = UserProfileVideoViewModel.g(this.this$0);
            Integer n14 = Boxing.d(n8);
            this.label = n9;
            int n15 = 8;
            object = c$a.b(c10, string3, string4, n14, null, this, n15, null);
            if (object != object2) return (BaseDto)object;
            return object2;
        }
        ResultKt.b(object);
        return (BaseDto)object;
    }
}

