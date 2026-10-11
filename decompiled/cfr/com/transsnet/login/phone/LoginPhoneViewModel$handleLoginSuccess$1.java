/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsnet.login.r;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import vy.f;

final class LoginPhoneViewModel$handleLoginSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ UserInfo $data;
    final /* synthetic */ b0 $liveData;
    int label;

    LoginPhoneViewModel$handleLoginSuccess$1(UserInfo userInfo, b0 b02, Continuation continuation) {
        this.$data = userInfo;
        this.$liveData = b02;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UserInfo userInfo = this.$data;
        b0 b02 = this.$liveData;
        object = new LoginPhoneViewModel$handleLoginSuccess$1(userInfo, b02, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LoginPhoneViewModel$handleLoginSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LoginPhoneViewModel$handleLoginSuccess$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$data;
            if (object == null) return Unit.a;
            object = r.g.a();
            if (object != null) {
                UserInfo userInfo = this.$data;
                this.label = n9;
                if ((object = object.l(userInfo, this)) == object2) {
                    return object2;
                }
            }
        }
        object = this.$liveData;
        object2 = this.$data;
        ((b0)object).q(object2);
        object = f.a.b();
        ((MMKV)object).clearAll();
        return Unit.a;
    }
}

