/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.room.helper.LocationPlaceHelper;

public final class k
implements OnCompleteListener {
    public final /* synthetic */ FusedLocationProviderClient a;

    public /* synthetic */ k(FusedLocationProviderClient fusedLocationProviderClient) {
        this.a = fusedLocationProviderClient;
    }

    public final void onComplete(Task task2) {
        LocationPlaceHelper.b(this.a, task2);
    }
}

