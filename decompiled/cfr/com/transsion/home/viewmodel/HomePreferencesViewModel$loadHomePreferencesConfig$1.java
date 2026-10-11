/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.home.bean.HomePreferencesState;
import com.transsion.home.repository.HomePreferencesRepository;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class HomePreferencesViewModel$loadHomePreferencesConfig$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomePreferencesViewModel this$0;

    HomePreferencesViewModel$loadHomePreferencesConfig$1(HomePreferencesViewModel homePreferencesViewModel, Continuation continuation) {
        this.this$0 = homePreferencesViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HomePreferencesViewModel homePreferencesViewModel = this.this$0;
        HomePreferencesViewModel$loadHomePreferencesConfig$1 homePreferencesViewModel$loadHomePreferencesConfig$1 = new HomePreferencesViewModel$loadHomePreferencesConfig$1(homePreferencesViewModel, continuation);
        homePreferencesViewModel$loadHomePreferencesConfig$1.L$0 = object;
        return homePreferencesViewModel$loadHomePreferencesConfig$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HomePreferencesViewModel$loadHomePreferencesConfig$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HomePreferencesViewModel$loadHomePreferencesConfig$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Throwable throwable2;
        Iterator iterator;
        Object object3;
        block10: {
            int n8;
            block9: {
                block11: {
                    object3 = IntrinsicsKt.f();
                    int n9 = this.label;
                    n8 = 1;
                    if (n9 != 0) {
                        if (n9 != n8) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object3 = (HomePreferencesViewModel)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block9;
                        }
                        finally {
                            break block10;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object = this.this$0;
                    try {
                        iterator = Result.Companion;
                        iterator = HomePreferencesViewModel.k((HomePreferencesViewModel)object);
                        this.L$0 = object;
                        this.label = n8;
                        iterator = ((HomePreferencesRepository)((Object)iterator)).f(null, this);
                        if (iterator != object3) break block11;
                        return object3;
                    }
                    catch (Throwable throwable2) {}
                }
                object3 = object;
                object = iterator;
            }
            object = (HomePreferencesState)object;
            HomePreferencesViewModel.l((HomePreferencesViewModel)object3, (HomePreferencesState)object);
            iterator = ((HomePreferencesViewModel)object3).w();
            ((b0)((Object)iterator)).n(object);
            iterator = HomePreferencesViewModel.j((HomePreferencesViewModel)object3);
            iterator = iterator.keySet();
            iterator = (Iterable)((Object)iterator);
            iterator = iterator.iterator();
            while (true) {
                if ((n8 = (int)(iterator.hasNext() ? 1 : 0)) == 0) {
                    HomePreferencesViewModel.m((HomePreferencesViewModel)object3, (HomePreferencesState)object);
                    object = Unit.a;
                    return Result.constructor-impl(object);
                }
                object2 = iterator.next();
                object2 = (String)object2;
                HomePreferencesViewModel.i((HomePreferencesViewModel)object3, (String)object2);
            }
        }
        object3 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object3 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        object2 = a.a;
        object = ((Throwable)object).getMessage();
        iterator = new Iterator();
        ((StringBuilder)((Object)iterator)).append("loadHomePreferencesConfig error: ");
        ((StringBuilder)((Object)iterator)).append((String)object);
        String string2 = ((StringBuilder)((Object)iterator)).toString();
        int n10 = 4;
        String string3 = "HomePreferencesViewModel";
        a$a.l((a$a)object2, string3, string2, false, n10, null);
        object = ((HomePreferencesViewModel)object3).w();
        ((b0)object).n(null);
        return Unit.a;
    }
}

