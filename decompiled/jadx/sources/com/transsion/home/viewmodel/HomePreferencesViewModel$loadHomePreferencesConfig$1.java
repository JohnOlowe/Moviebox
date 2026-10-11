package com.transsion.home.viewmodel;

import com.transsion.home.bean.HomePreferencesState;
import com.transsion.home.repository.HomePreferencesRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.HomePreferencesViewModel$loadHomePreferencesConfig$1", f = "HomePreferencesViewModel.kt", l = {126}, m = "invokeSuspend")
/* compiled from: source */
final class HomePreferencesViewModel$loadHomePreferencesConfig$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomePreferencesViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HomePreferencesViewModel$loadHomePreferencesConfig$1(HomePreferencesViewModel homePreferencesViewModel, Continuation<? super HomePreferencesViewModel$loadHomePreferencesConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = homePreferencesViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomePreferencesViewModel$loadHomePreferencesConfig$1 homePreferencesViewModel$loadHomePreferencesConfig$1 = new HomePreferencesViewModel$loadHomePreferencesConfig$1(this.this$0, continuation);
        homePreferencesViewModel$loadHomePreferencesConfig$1.L$0 = obj;
        return homePreferencesViewModel$loadHomePreferencesConfig$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        HomePreferencesViewModel homePreferencesViewModel;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            HomePreferencesViewModel homePreferencesViewModel2 = this.this$0;
            Result.Companion companion = Result.Companion;
            HomePreferencesRepository k11 = homePreferencesViewModel2.y();
            this.L$0 = homePreferencesViewModel2;
            this.label = 1;
            Object f12 = k11.f((String) null, this);
            if (f12 == f11) {
                return f11;
            }
            homePreferencesViewModel = homePreferencesViewModel2;
            obj = f12;
        } else if (i11 == 1) {
            homePreferencesViewModel = (HomePreferencesViewModel) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HomePreferencesState homePreferencesState = (HomePreferencesState) obj;
        homePreferencesViewModel.f54883h = homePreferencesState;
        homePreferencesViewModel.w().n(homePreferencesState);
        for (String i12 : homePreferencesViewModel.f54884i.keySet()) {
            homePreferencesViewModel.p(i12);
        }
        homePreferencesViewModel.N(homePreferencesState);
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        HomePreferencesViewModel homePreferencesViewModel3 = this.this$0;
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            a.C0299a aVar = a.f27369a;
            String message = r102.getMessage();
            a.C0299a.l(aVar, "HomePreferencesViewModel", "loadHomePreferencesConfig error: " + message, false, 4, (Object) null);
            homePreferencesViewModel3.w().n((Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HomePreferencesViewModel$loadHomePreferencesConfig$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
