/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.transsion.base.infras_config.InfraInitManager;
import gj.b;
import java.util.List;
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

final class InfraInitManager$initIfNeeded$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ long $minIntervalMs;
    final /* synthetic */ List $sourceVersions;
    final /* synthetic */ String $version;
    int label;

    InfraInitManager$initIfNeeded$2(long l8, List list2, String string2, String string3, Continuation continuation) {
        this.$minIntervalMs = l8;
        this.$sourceVersions = list2;
        this.$version = string2;
        this.$baseUrl = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        long l8 = this.$minIntervalMs;
        List list2 = this.$sourceVersions;
        String string2 = this.$version;
        String string3 = this.$baseUrl;
        object = new InfraInitManager$initIfNeeded$2(l8, list2, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (InfraInitManager$initIfNeeded$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((InfraInitManager$initIfNeeded$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        String string3;
        Object object2;
        long l8;
        long l9;
        InfraInitManager$initIfNeeded$2 infraInitManager$initIfNeeded$2 = this;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                object3 = object;
                object3 = ((Result)object).unbox-impl();
                return Result.box-impl(object3);
            }
            object3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object3;
        }
        ResultKt.b(object);
        long l10 = System.currentTimeMillis();
        Object object4 = b.a;
        long l11 = ((b)object4).d();
        long l12 = 0L;
        long l13 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
        if (l13 > 0 && (l9 = (l8 = (l10 -= l11) - (l11 = this.$minIntervalMs)) == 0L ? 0 : (l8 < 0L ? -1 : 1)) < 0) {
            object2 = this.$sourceVersions;
            if ((object4 = ((b)object4).b((List)object2)) != null) {
                object2 = a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("initIfNeeded() hit cache, sourceCount=");
                n9 = this.$sourceVersions.size();
                ((StringBuilder)object3).append(n9);
                ((StringBuilder)object3).append(", version=");
                String string4 = this.$version;
                ((StringBuilder)object3).append(string4);
                String string5 = ((StringBuilder)object3).toString();
                a$a.z((a$a)object2, "InfraInitManager", string5, false, 4, null);
                return Result.box-impl(Result.constructor-impl(object4));
            }
            object2 = a.a;
            l13 = 4;
            string3 = "InfraInitManager";
            string2 = "initIfNeeded() cache miss, will request from network";
            a$a.z((a$a)object2, string3, string2, false, (int)l13, null);
        } else {
            a$a a$a = a.a;
            int n10 = 4;
            String string6 = "InfraInitManager";
            String string7 = "initIfNeeded() expired or never initialized, will request from network";
            a$a.f(a$a, string6, string7, false, n10, null);
        }
        object4 = InfraInitManager.a;
        object2 = infraInitManager$initIfNeeded$2.$sourceVersions;
        string3 = infraInitManager$initIfNeeded$2.$version;
        string2 = infraInitManager$initIfNeeded$2.$baseUrl;
        infraInitManager$initIfNeeded$2.label = n9;
        object4 = ((InfraInitManager)object4).e((List)object2, string3, string2, infraInitManager$initIfNeeded$2);
        if (object4 == object3) {
            return object3;
        }
        object3 = object4;
        return Result.box-impl(object3);
    }
}

