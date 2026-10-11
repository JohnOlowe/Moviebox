/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.interest;

import android.content.Context;
import com.transsnet.login.R$array;
import com.transsnet.login.interest.LoginInterestViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import vy.d;

final class LoginInterestViewModel$postInterest$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $datas;
    int label;
    final /* synthetic */ LoginInterestViewModel this$0;

    LoginInterestViewModel$postInterest$1$1(LoginInterestViewModel loginInterestViewModel, List list2, Continuation continuation) {
        this.this$0 = loginInterestViewModel;
        this.$datas = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LoginInterestViewModel loginInterestViewModel = this.this$0;
        List list2 = this.$datas;
        object = new LoginInterestViewModel$postInterest$1$1(loginInterestViewModel, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LoginInterestViewModel$postInterest$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LoginInterestViewModel$postInterest$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            ResultKt.b(object);
            object = ((Context)this.this$0.b()).getResources();
            n8 = R$array.interestId;
            object = object.getStringArray(n8);
            Intrinsics.g(object, "getStringArray(...)");
            StringBuilder stringBuilder = new StringBuilder();
            List list2 = this.$datas;
            Object object2 = list2;
            object2 = ((Iterable)list2).iterator();
            int n10 = 0;
            String string2 = null;
            while ((n9 = object2.hasNext()) != 0) {
                Object object3 = object2.next();
                int n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                n9 = ((Number)object3).intValue();
                object3 = object[n9];
                stringBuilder.append((String)object3);
                n9 = list2.size() + -1;
                if (n10 < n9) {
                    string2 = ",";
                    stringBuilder.append(string2);
                }
                n10 = n11;
            }
            object = stringBuilder.toString();
            Intrinsics.g(object, "toString(...)");
            d.a.b().putString("login_show_interest", (String)object);
            LoginInterestViewModel.c(this.this$0).n(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

