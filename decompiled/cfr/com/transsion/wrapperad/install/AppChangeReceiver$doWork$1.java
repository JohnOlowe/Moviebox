/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install;

import android.content.Context;
import android.os.Build;
import com.transsion.ad.ps.installed.AppInstallManager;
import com.transsion.wrapperad.install.AppChangeReceiver;
import com.transsion.wrapperad.install.a;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import com.transsion.wrapperad.install.open.ChangeType;
import hj.i;
import hy.b;
import hy.c;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AppChangeReceiver$doWork$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ChangeType $changeType;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $packageName;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AppChangeReceiver this$0;

    AppChangeReceiver$doWork$1(Context context, String string2, ChangeType changeType, AppChangeReceiver appChangeReceiver, Continuation continuation) {
        this.$context = context;
        this.$packageName = string2;
        this.$changeType = changeType;
        this.this$0 = appChangeReceiver;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$packageName;
        ChangeType changeType = this.$changeType;
        AppChangeReceiver appChangeReceiver = this.this$0;
        AppChangeReceiver$doWork$1 appChangeReceiver$doWork$1 = new AppChangeReceiver$doWork$1(context, string2, changeType, appChangeReceiver, continuation);
        appChangeReceiver$doWork$1.L$0 = object;
        return appChangeReceiver$doWork$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppChangeReceiver$doWork$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppChangeReceiver$doWork$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block13: {
            block11: {
                int n8;
                Context context;
                block12: {
                    Object object3;
                    Object object4;
                    Object object5;
                    Object object6;
                    Object object7;
                    object2 = IntrinsicsKt.f();
                    int n9 = this.label;
                    int n10 = 1;
                    if (n9 != 0) {
                        if (n9 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object2 = (AppChangeInfo)this.L$4;
                        object7 = (AppChangeReceiver)this.L$3;
                        object6 = (ChangeType)((Object)this.L$2);
                        object5 = (String)this.L$1;
                        context = (Context)this.L$0;
                        ResultKt.b(object);
                    } else {
                        ResultKt.b(object);
                        object = (n0)this.L$0;
                        context = this.$context;
                        object5 = this.$packageName;
                        object = this.$changeType;
                        object7 = this.this$0;
                        object4 = Result.Companion;
                        object4 = gy.c.a;
                        object4 = ((gy.c)object4).a(context, (String)object5, (ChangeType)((Object)object));
                        object3 = AppInstallManager.a;
                        String string2 = ((AppChangeInfo)object4).getPackageName();
                        this.L$0 = context;
                        this.L$1 = object5;
                        this.L$2 = object;
                        this.L$3 = object7;
                        this.L$4 = object4;
                        this.label = n10;
                        object6 = ((AppInstallManager)object3).d(context, string2, this);
                        if (object6 == object2) {
                            return object2;
                        }
                        object2 = object4;
                        Object object8 = object6;
                        object6 = object;
                        object = object8;
                    }
                    try {
                        object = (Boolean)object;
                        n8 = ((Boolean)object).booleanValue();
                        if (n8 == 0) {
                            object = a.a;
                            object2 = AppChangeReceiver.a((AppChangeReceiver)object7);
                            object7 = new StringBuilder();
                            ((StringBuilder)object7).append((String)object2);
                            object2 = " --> doWork() --> \u62e6\u622a\u5b89\u88c5\u5e94\u7528,\u4ed6\u4e0d\u662fMB\u89e6\u53d1\u4e0b\u8f7d\u7684 --> pkg = ";
                            ((StringBuilder)object7).append((String)object2);
                            ((StringBuilder)object7).append((String)object5);
                            object2 = ((StringBuilder)object7).toString();
                            ((a)object).a((String)object2);
                            return Unit.a;
                        }
                        object = new HashMap();
                        object4 = "package_name";
                        object.put(object4, object5);
                        object5 = i.a;
                        object4 = "AppChangeReceiver";
                        object3 = "broadcast";
                        ((i)object5).s((String)object4, (String)object3, (Map)object);
                        object = a.a;
                        object7 = AppChangeReceiver.a((AppChangeReceiver)object7);
                        object5 = new StringBuilder();
                        ((StringBuilder)object5).append((String)object7);
                        object7 = " --> doWork() --> pkg = ";
                        ((StringBuilder)object5).append((String)object7);
                        ((StringBuilder)object5).append(object6);
                        object7 = " -- type = ";
                        ((StringBuilder)object5).append((String)object7);
                        ((StringBuilder)object5).append(object6);
                        object7 = " -- info = ";
                        ((StringBuilder)object5).append((String)object7);
                        ((StringBuilder)object5).append(object2);
                        object7 = ((StringBuilder)object5).toString();
                        ((a)object).a((String)object7);
                        object = ChangeType.INSTALLED;
                        if (object6 != object) break block11;
                    }
                    catch (Throwable throwable2) {}
                    n8 = Build.VERSION.SDK_INT;
                    n9 = 29;
                    if (n8 >= n9) break block12;
                    object = c.a;
                    ((c)object).a(context, (AppChangeInfo)object2);
                    break block11;
                    break block13;
                }
                object = b.a;
                n8 = ((b)object).a(context) ? 1 : 0;
                if (n8 != 0) {
                    object = c.a;
                    ((c)object).a(context, (AppChangeInfo)object2);
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object9 = ResultKt.a(throwable2);
        Result.constructor-impl(object9);
        return Unit.a;
    }
}

