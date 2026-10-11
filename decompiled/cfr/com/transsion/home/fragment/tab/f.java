/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class f
implements Function1 {
    public final /* synthetic */ BaseHomeSubFragment a;
    public final /* synthetic */ Ref$BooleanRef b;
    public final /* synthetic */ Ref$ObjectRef c;
    public final /* synthetic */ Ref$IntRef d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ f(BaseHomeSubFragment baseHomeSubFragment, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, Ref$IntRef ref$IntRef, Function0 function0) {
        this.a = baseHomeSubFragment;
        this.b = ref$BooleanRef;
        this.c = ref$ObjectRef;
        this.d = ref$IntRef;
        this.e = function0;
    }

    public final Object invoke(Object object) {
        BaseHomeSubFragment baseHomeSubFragment = this.a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        Ref$ObjectRef ref$ObjectRef = this.c;
        Ref$IntRef ref$IntRef = this.d;
        Function0 function0 = this.e;
        Object object2 = object;
        object2 = (Pair)object;
        return HomePreferencesUiHelperKt.e(baseHomeSubFragment, ref$BooleanRef, ref$ObjectRef, ref$IntRef, function0, (Pair)object2);
    }
}

