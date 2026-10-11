package com.transsion.mpush.core.fcm;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class l implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f56398a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f56399b;

    public /* synthetic */ l(String str, Function1 function1) {
        this.f56398a = str;
        this.f56399b = function1;
    }

    public final void onComplete(Task task) {
        m.t(this.f56398a, this.f56399b, task);
    }
}
