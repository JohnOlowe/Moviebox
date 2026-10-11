package com.transsion.room.helper;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class f implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FusedLocationProviderClient f60480a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f60481b;

    public /* synthetic */ f(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1) {
        this.f60480a = fusedLocationProviderClient;
        this.f60481b = function1;
    }

    public final void onComplete(Task task) {
        LocationPlaceHelper.o(this.f60480a, this.f60481b, task);
    }
}
