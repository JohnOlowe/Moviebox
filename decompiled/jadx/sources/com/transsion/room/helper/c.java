package com.transsion.room.helper;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f60475a;

    public /* synthetic */ c(Function1 function1) {
        this.f60475a = function1;
    }

    public final void onSuccess(Object obj) {
        e.i(this.f60475a, obj);
    }
}
