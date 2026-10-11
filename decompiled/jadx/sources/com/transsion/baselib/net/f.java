package com.transsion.baselib.net;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.cloud.tmc.kernel.utils.ProcessUtils;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import lg.a;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f52564a = new f();

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicBoolean f52565b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicBoolean f52566c = new AtomicBoolean(true);

    private f() {
    }

    /* access modifiers changed from: private */
    public static final boolean d(Ref.ObjectRef objectRef, Message message) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
        a.C0299a.r(a.f27369a, "hook", new String[]{"msg= " + message.what}, false, 4, (Object) null);
        AtomicBoolean atomicBoolean = f52565b;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            int i11 = message.what;
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 35 || i11 != 164) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (i12 < 28 || i11 != 159) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (i12 >= 28 || i11 != 100) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z11 || z12 || z10) {
                f52566c.set(true);
            } else {
                f52566c.set(false);
            }
        }
        Handler.Callback callback = (Handler.Callback) objectRef.element;
        if (callback != null) {
            return callback.handleMessage(message);
        }
        return false;
    }

    public final AtomicBoolean b() {
        return f52566c;
    }

    public final void c() {
        try {
            Class<?> cls = Class.forName(ProcessUtils.ACTIVITY_THREAD);
            Field declaredField = cls.getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get((Object) null);
            Field declaredField2 = cls.getDeclaredField("mH");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Field declaredField3 = obj2.getClass().getSuperclass().getDeclaredField("mCallback");
            declaredField3.setAccessible(true);
            T t11 = declaredField3.get(obj2);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (t11 != null) {
                objectRef.element = (Handler.Callback) t11;
            }
            declaredField3.set(obj2, new e(objectRef));
        } catch (Exception e11) {
            String message = e11.getMessage();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("exception= ");
            sb2.append(message);
        }
    }
}
