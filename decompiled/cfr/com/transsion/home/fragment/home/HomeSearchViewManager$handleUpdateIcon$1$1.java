/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.app.Activity;
import com.transsion.home.fragment.home.HomeSearchViewManager;
import com.transsion.version.update.UpdateManager;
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

final class HomeSearchViewManager$handleUpdateIcon$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ HomeSearchViewManager this$0;

    HomeSearchViewManager$handleUpdateIcon$1$1(HomeSearchViewManager homeSearchViewManager, Continuation continuation) {
        this.this$0 = homeSearchViewManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HomeSearchViewManager homeSearchViewManager = this.this$0;
        object = new HomeSearchViewManager$handleUpdateIcon$1$1(homeSearchViewManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HomeSearchViewManager$handleUpdateIcon$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HomeSearchViewManager$handleUpdateIcon$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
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
            UpdateManager updateManager = UpdateManager.f.a();
            object = HomeSearchViewManager.j(this.this$0);
            if (object == null) {
                Intrinsics.z("context");
                bl = false;
                object = null;
            }
            Object object3 = object;
            object3 = (Activity)object;
            this.label = n9;
            String string2 = "app_center";
            String string3 = "wefeed-mobile-bff";
            String string4 = "";
            boolean bl2 = true;
            object = updateManager.i((Activity)object3, string2, string3, string4, bl2, this);
            if (object == object2) {
                return object2;
            }
        }
        bl = (Boolean)object;
        object2 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("checkUpdate ");
        stringBuilder.append(bl);
        String string5 = stringBuilder.toString();
        a$a.f((a$a)object2, "update", string5, false, 4, null);
        return Unit.a;
    }
}

