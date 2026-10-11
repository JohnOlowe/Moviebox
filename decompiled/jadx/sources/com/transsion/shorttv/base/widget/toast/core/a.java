package com.transsion.shorttv.base.widget.toast.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b  reason: collision with root package name */
    public static final C0746a f65177b = new C0746a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Activity f65178a;

    /* renamed from: com.transsion.shorttv.base.widget.toast.core.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0746a {
        public /* synthetic */ C0746a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(Application application) {
            Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
            a aVar = new a();
            application.registerActivityLifecycleCallbacks(aVar);
            return aVar;
        }

        private C0746a() {
        }
    }

    public final Activity a() {
        return this.f65178a;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "activity");
        if (this.f65178a == activity) {
            this.f65178a = null;
        }
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.f65178a = activity;
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "activity");
    }
}
