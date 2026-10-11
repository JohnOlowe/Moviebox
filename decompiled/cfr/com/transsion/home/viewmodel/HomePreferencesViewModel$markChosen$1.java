/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.repository.HomePreferencesRepository;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HomePreferencesViewModel$markChosen$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ HomePreferencesConfig $config;
    int label;
    final /* synthetic */ HomePreferencesViewModel this$0;

    HomePreferencesViewModel$markChosen$1(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, Continuation continuation) {
        this.this$0 = homePreferencesViewModel;
        this.$config = homePreferencesConfig;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HomePreferencesViewModel homePreferencesViewModel = this.this$0;
        HomePreferencesConfig homePreferencesConfig = this.$config;
        object = new HomePreferencesViewModel$markChosen$1(homePreferencesViewModel, homePreferencesConfig, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HomePreferencesViewModel$markChosen$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HomePreferencesViewModel$markChosen$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = HomePreferencesViewModel.k(this.this$0);
            HomePreferencesConfig homePreferencesConfig = this.$config;
            this.label = n9;
            object = ((HomePreferencesRepository)object).g(homePreferencesConfig, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

