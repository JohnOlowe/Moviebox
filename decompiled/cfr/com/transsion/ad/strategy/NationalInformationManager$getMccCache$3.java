/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.ad.strategy.NationalInformationManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class NationalInformationManager$getMccCache$3
extends SuspendLambda
implements Function2 {
    int label;

    NationalInformationManager$getMccCache$3(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new NationalInformationManager$getMccCache$3(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NationalInformationManager$getMccCache$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NationalInformationManager$getMccCache$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap = IntrinsicsKt.f();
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
            object = MbAdDatabase.p;
            Application application = Utils.a();
            arrayList = "getApp(...)";
            Intrinsics.g(application, (String)((Object)arrayList));
            object = ((MbAdDatabase$n)object).b(application).y0();
            this.label = n9;
            object = object.c(this);
            if (object == linkedHashMap) {
                return linkedHashMap;
            }
        }
        object = (List)object;
        linkedHashMap = new LinkedHashMap();
        object = object.iterator();
        while (true) {
            if ((n8 = (int)(object.hasNext() ? 1 : 0)) == 0) {
                NationalInformationManager.b(linkedHashMap);
                return linkedHashMap;
            }
            Object t8 = object.next();
            Object object2 = t8;
            object2 = ((LocalMcc)t8).getIso();
            arrayList = Locale.ROOT;
            object2 = ((String)object2).toLowerCase((Locale)((Object)arrayList));
            Intrinsics.g(object2, "toLowerCase(...)");
            arrayList = linkedHashMap.get(object2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(object2, arrayList);
            }
            arrayList = arrayList;
            arrayList.add(t8);
        }
    }
}

