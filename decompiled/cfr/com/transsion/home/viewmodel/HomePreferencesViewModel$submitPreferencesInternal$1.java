/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesRefreshType;
import com.transsion.home.repository.HomePreferencesRepository;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.List;
import kotlin.Result;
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

final class HomePreferencesViewModel$submitPreferencesInternal$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ HomePreferencesConfig $config;
    final /* synthetic */ boolean $force;
    final /* synthetic */ String $labelId;
    final /* synthetic */ List $normalized;
    final /* synthetic */ String $scene;
    private /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ HomePreferencesViewModel this$0;

    HomePreferencesViewModel$submitPreferencesInternal$1(HomePreferencesViewModel homePreferencesViewModel, String string2, List list2, boolean bl, HomePreferencesConfig homePreferencesConfig, String string3, Continuation continuation) {
        this.this$0 = homePreferencesViewModel;
        this.$labelId = string2;
        this.$normalized = list2;
        this.$force = bl;
        this.$config = homePreferencesConfig;
        this.$scene = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HomePreferencesViewModel homePreferencesViewModel = this.this$0;
        String string2 = this.$labelId;
        List list2 = this.$normalized;
        boolean bl = this.$force;
        HomePreferencesConfig homePreferencesConfig = this.$config;
        String string3 = this.$scene;
        HomePreferencesViewModel$submitPreferencesInternal$1 homePreferencesViewModel$submitPreferencesInternal$1 = new HomePreferencesViewModel$submitPreferencesInternal$1(homePreferencesViewModel, string2, list2, bl, homePreferencesConfig, string3, continuation);
        homePreferencesViewModel$submitPreferencesInternal$1.L$0 = object;
        return homePreferencesViewModel$submitPreferencesInternal$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HomePreferencesViewModel$submitPreferencesInternal$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HomePreferencesViewModel$submitPreferencesInternal$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        boolean bl;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        block20: {
            Throwable throwable2;
            block21: {
                block17: {
                    int n8;
                    int n9;
                    block18: {
                        HomePreferencesConfig homePreferencesConfig;
                        block19: {
                            object6 = IntrinsicsKt.f();
                            n9 = this.label;
                            n8 = 2;
                            int n10 = 1;
                            if (n9 != 0) {
                                if (n9 != n10) {
                                    if (n9 != n8) {
                                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw object;
                                    }
                                    object6 = (HomePreferencesConfig)this.L$1;
                                    object5 = (HomePreferencesViewModel)this.L$0;
                                    ResultKt.b(object);
                                    break block17;
                                }
                                n9 = this.Z$0 ? 1 : 0;
                                object4 = (HomePreferencesConfig)this.L$1;
                                object3 = (HomePreferencesViewModel)this.L$0;
                                ResultKt.b(object);
                                object = object3;
                                break block18;
                            }
                            ResultKt.b(object);
                            object = (n0)this.L$0;
                            object = this.this$0;
                            object5 = this.$labelId;
                            object3 = this.$normalized;
                            bl = this.$force;
                            homePreferencesConfig = this.$config;
                            try {
                                object2 = Result.Companion;
                                object2 = HomePreferencesViewModel.k((HomePreferencesViewModel)object);
                                this.L$0 = object;
                                this.L$1 = homePreferencesConfig;
                                this.Z$0 = bl;
                                this.label = n10;
                                object5 = ((HomePreferencesRepository)object2).m((String)object5, (List)object3, this);
                                if (object5 != object6) break block19;
                                return object6;
                            }
                            catch (Throwable throwable2) {}
                        }
                        n9 = bl ? 1 : 0;
                        object4 = homePreferencesConfig;
                    }
                    if (n9 != 0) break block21;
                    object5 = HomePreferencesViewModel.k((HomePreferencesViewModel)object);
                    this.L$0 = object;
                    this.L$1 = object4;
                    this.label = n8;
                    object5 = ((HomePreferencesRepository)object5).g((HomePreferencesConfig)object4, this);
                    if (object5 == object6) {
                        return object6;
                    }
                    object5 = object;
                    object6 = object4;
                }
                object4 = object6;
                object = object5;
            }
            boolean bl2 = ((HomePreferencesConfig)object4).isPopStyle();
            if (bl2) {
                object6 = ((HomePreferencesConfig)object4).getRefreshType();
                object5 = HomePreferencesRefreshType.NO_REFRESH;
                bl2 = Intrinsics.c(object6, object5 = ((HomePreferencesRefreshType)((Object)object5)).getValue());
                if (!bl2) {
                    object = ((HomePreferencesViewModel)object).x();
                    ((b0)object).n(object4);
                }
            }
            object = Unit.a;
            object = Result.constructor-impl(object);
            break block20;
            object6 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object6 = this.$labelId;
        object5 = this.$scene;
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            a$a a$a = a.a;
            object = ((Throwable)object).getMessage();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("submitPreferences error, labelId=");
            ((StringBuilder)object4).append((String)object6);
            ((StringBuilder)object4).append(", scene=");
            ((StringBuilder)object4).append((String)object5);
            object6 = ", msg=";
            ((StringBuilder)object4).append((String)object6);
            ((StringBuilder)object4).append((String)object);
            object3 = ((StringBuilder)object4).toString();
            int n11 = 4;
            object2 = null;
            object4 = "HomePreferencesViewModel";
            bl = false;
            a$a.l(a$a, (String)object4, (String)object3, false, n11, null);
        }
        return Unit.a;
    }
}

