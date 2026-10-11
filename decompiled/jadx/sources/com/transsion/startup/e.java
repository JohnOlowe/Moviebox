package com.transsion.startup;

import com.google.firebase.remoteconfig.a;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class e implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StartupManager f66713a;

    public /* synthetic */ e(StartupManager startupManager) {
        this.f66713a = startupManager;
    }

    public final Object invoke(Object obj, Object obj2) {
        return StartupManager.M(this.f66713a, ((Boolean) obj).booleanValue(), (a) obj2);
    }
}
