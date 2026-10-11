/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.room.helper.LocationPlaceHelper;
import kotlin.jvm.functions.Function1;

public final class f
implements OnCompleteListener {
    public final /* synthetic */ FusedLocationProviderClient a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ f(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1) {
        this.a = fusedLocationProviderClient;
        this.b = function1;
    }

    public final void onComplete(Task task2) {
        FusedLocationProviderClient fusedLocationProviderClient = this.a;
        Function1 function1 = this.b;
        LocationPlaceHelper.c(fusedLocationProviderClient, function1, task2);
    }
}

