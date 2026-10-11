package com.transsion.mpush.core.fcm;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: source */
public final /* synthetic */ class k implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f56397a;

    public /* synthetic */ k(String str) {
        this.f56397a = str;
    }

    public final void onComplete(Task task) {
        m.y(this.f56397a, task);
    }
}
