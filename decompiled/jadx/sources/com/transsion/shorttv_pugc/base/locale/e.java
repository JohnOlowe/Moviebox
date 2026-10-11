package com.transsion.shorttv_pugc.base.locale;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class e implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d  reason: collision with root package name */
    public static final a f66000d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray f66001a = new SparseArray(4);

    /* renamed from: b  reason: collision with root package name */
    private int f66002b;

    /* renamed from: c  reason: collision with root package name */
    private Integer f66003c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f66004a;

        /* renamed from: b  reason: collision with root package name */
        private Locale f66005b;

        /* renamed from: c  reason: collision with root package name */
        private Locale f66006c;

        public b(Activity activity) {
            Intrinsics.h(activity, "activity");
            this.f66004a = activity;
        }

        public final Activity a() {
            return this.f66004a;
        }

        public final Locale b() {
            return this.f66006c;
        }

        public final Locale c() {
            return this.f66005b;
        }

        public final void d(Locale locale) {
            this.f66006c = locale;
        }

        public final void e(Locale locale) {
            this.f66005b = locale;
        }
    }

    private final void a(View view) {
        if (view instanceof ft.a) {
            ((ft.a) view).changeLocal();
        } else if (view instanceof ViewGroup) {
            for (View a11 : ViewGroupKt.getChildren((ViewGroup) view)) {
                a(a11);
            }
        }
    }

    private final void b(Activity activity) {
        Locale locale;
        boolean z10;
        a.C0299a.f(lg.a.f27369a, "LocaleManagerCB", "notifyActivityChangedLocale()-> activity = " + activity + " , waitChangedCount = " + this.f66002b, false, 4, (Object) null);
        if (this.f66002b > 0) {
            b bVar = (b) this.f66001a.get(System.identityHashCode(activity));
            if (bVar != null) {
                locale = bVar.c();
            } else {
                locale = null;
            }
            if (locale != null) {
                this.f66002b--;
                if (TextUtils.getLayoutDirectionFromLocale(bVar.b()) == TextUtils.getLayoutDirectionFromLocale(bVar.c())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bVar.d(bVar.c());
                bVar.e((Locale) null);
                if (!z10) {
                    d(activity);
                }
            }
        }
    }

    private final void c() {
        Integer num = this.f66003c;
        if (num != null) {
            SparseArray sparseArray = this.f66001a;
            Intrinsics.e(num);
            b bVar = (b) sparseArray.get(num.intValue());
            if (bVar != null) {
                b(bVar.a());
            }
        }
    }

    private final void d(Activity activity) {
        activity.finish();
        Intent intent = activity.getIntent();
        intent.putExtra("extra_language_activity_restart", true);
        activity.startActivity(intent);
    }

    public final void e(Locale locale) {
        int i11;
        boolean z10;
        Locale locale2 = locale;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            int size = this.f66001a.size();
            boolean z11 = false;
            if (size <= 0) {
                this.f66002b = 0;
                return;
            }
            int i12 = this.f66002b;
            int i13 = 0;
            while (i13 < size) {
                b bVar = (b) this.f66001a.valueAt(i13);
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "LocaleManagerCB", "setLocaleChanged()-> localeState = " + bVar, false, 4, (Object) null);
                if (bVar != null) {
                    Activity a11 = bVar.a();
                    boolean z12 = true;
                    if (a11.isFinishing() || a11.isDestroyed()) {
                        z10 = true;
                    } else {
                        z10 = z11;
                    }
                    boolean z13 = z10;
                    a.C0299a.f(aVar, "LocaleManagerCB", "setLocaleChanged()-> activityFinished = " + z10, false, 4, (Object) null);
                    if (!z13) {
                        Locale b11 = bVar.b();
                        Intrinsics.e(b11);
                        String language = b11.getLanguage();
                        Intrinsics.e(locale);
                        String language2 = locale.getLanguage();
                        Locale c11 = bVar.c();
                        if (TextUtils.getLayoutDirectionFromLocale(b11) != TextUtils.getLayoutDirectionFromLocale(locale)) {
                            z12 = z11;
                        }
                        Locale locale3 = c11;
                        i11 = size;
                        String str = language;
                        a.C0299a.f(aVar, "LocaleManagerCB", "setLocaleChanged()-> locale = " + locale2 + " , activityLocale = " + b11 + " , expectLocale = " + c11 + " , isSameDirection = " + z12, false, 4, (Object) null);
                        if (Intrinsics.c(str, language2)) {
                            bVar.e((Locale) null);
                            if (locale3 != null) {
                                i12--;
                                a.C0299a.f(aVar, "LocaleManagerCB", "setLocaleChanged()-> waitChangedCount--", false, 4, (Object) null);
                            }
                        } else {
                            bVar.e(locale2);
                            if (locale3 == null) {
                                i12++;
                                a.C0299a.f(aVar, "LocaleManagerCB", "setLocaleChanged()-> waitChangedCount++", false, 4, (Object) null);
                            }
                            if (z12) {
                                Configuration configuration = a11.getResources().getConfiguration();
                                Intrinsics.g(configuration, "getConfiguration(...)");
                                Resources resources = a11.getResources();
                                Intrinsics.g(resources, "getResources(...)");
                                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                                Intrinsics.g(displayMetrics, "getDisplayMetrics(...)");
                                bVar.d(locale2);
                                bVar.e((Locale) null);
                                configuration.setLocale(locale2);
                                resources.updateConfiguration(configuration, displayMetrics);
                                View findViewById = a11.getWindow().getDecorView().findViewById(16908290);
                                if (findViewById != null) {
                                    a(findViewById);
                                }
                            }
                        }
                        i13++;
                        size = i11;
                        z11 = false;
                    }
                }
                i11 = size;
                i13++;
                size = i11;
                z11 = false;
            }
            this.f66002b = i12;
            c();
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        int identityHashCode = System.identityHashCode(activity);
        b bVar = new b(activity);
        bVar.d(d.f65989f.d(activity));
        a.C0299a aVar = lg.a.f27369a;
        Locale b11 = bVar.b();
        a.C0299a.f(aVar, "LocaleManagerCB", "onActivityCreated()-> " + activity + " , curLocale = " + b11, false, 4, (Object) null);
        this.f66001a.put(identityHashCode, bVar);
    }

    public void onActivityDestroyed(Activity activity) {
        Locale locale;
        Intrinsics.h(activity, "activity");
        int identityHashCode = System.identityHashCode(activity);
        b bVar = (b) this.f66001a.get(identityHashCode);
        if (bVar != null) {
            locale = bVar.c();
        } else {
            locale = null;
        }
        if (locale != null) {
            bVar.e((Locale) null);
            this.f66002b--;
        }
        this.f66001a.remove(identityHashCode);
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "activity");
        int identityHashCode = System.identityHashCode(activity);
        Integer num = this.f66003c;
        if (num != null && num != null && identityHashCode == num.intValue()) {
            this.f66003c = null;
        }
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocaleManagerCB", "onActivityResumed()-> " + activity, false, 4, (Object) null);
        this.f66003c = Integer.valueOf(System.identityHashCode(activity));
        b(activity);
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
