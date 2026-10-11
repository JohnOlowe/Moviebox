package com.transsion.room.helper;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: source */
public final /* synthetic */ class k implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FusedLocationProviderClient f60485a;

    public /* synthetic */ k(FusedLocationProviderClient fusedLocationProviderClient) {
        this.f60485a = fusedLocationProviderClient;
    }

    public final void onComplete(Task task) {
        LocationPlaceHelper.B(this.f60485a, task);
    }
}
