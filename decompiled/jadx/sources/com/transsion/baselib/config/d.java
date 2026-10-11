package com.transsion.baselib.config;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class d implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f52314a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function2 f52315b;

    public /* synthetic */ d(e eVar, Function2 function2) {
        this.f52314a = eVar;
        this.f52315b = function2;
    }

    public final void onComplete(Task task) {
        e.g(this.f52314a, this.f52315b, task);
    }
}
