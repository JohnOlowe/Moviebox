package com.transsion.baselib.helper;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference f52533a;

    /* renamed from: b  reason: collision with root package name */
    private final Function1 f52534b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(Handler handler, WeakReference weakReference, Function1 function1) {
        super(handler);
        Intrinsics.h(weakReference, "contextWeak");
        Intrinsics.h(function1, "callback");
        this.f52533a = weakReference;
        this.f52534b = function1;
    }

    public final boolean a(Context context) {
        Intrinsics.h(context, "context");
        try {
            if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation") == 1) {
                return true;
            }
            return false;
        } catch (Settings.SettingNotFoundException e11) {
            e11.printStackTrace();
            String message = e11.getMessage();
            Log.e("ScreenRotationObserver", "Setting not found: " + message);
            return false;
        }
    }

    public void onChange(boolean z10) {
        boolean z11;
        super.onChange(z10);
        Context context = (Context) this.f52533a.get();
        if (context != null) {
            z11 = a(context);
        } else {
            z11 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Auto-rotate is now isAutoRotateEnabled：");
        sb2.append(z11);
        this.f52534b.invoke(Boolean.valueOf(z11));
    }
}
