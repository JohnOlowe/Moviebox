/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.transsion.baselib.net.e;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lg.a;
import lg.a$a;

public final class f {
    public static final f a;
    private static final AtomicBoolean b;
    private static final AtomicBoolean c;

    static {
        Object object = new f();
        a = object;
        b = object = new AtomicBoolean(false);
        c = object = new AtomicBoolean(true);
    }

    private f() {
    }

    public static /* synthetic */ boolean a(Ref$ObjectRef ref$ObjectRef, Message message) {
        return f.d(ref$ObjectRef, message);
    }

    private static final boolean d(Ref$ObjectRef object, Message message) {
        Intrinsics.h(message, "msg");
        a$a a$a = lg.a.a;
        int n8 = message.what;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("msg= ");
        stringBuilder.append(n8);
        Object object2 = stringBuilder.toString();
        String[] stringArray = new String[]{object2};
        int n9 = 4;
        int n10 = 0;
        int n11 = 0;
        a$a.r(a$a, "hook", stringArray, false, n9, null);
        object2 = b;
        boolean bl = ((AtomicBoolean)object2).get();
        boolean bl2 = false;
        stringBuilder = null;
        if (!bl) {
            bl = true;
            ((AtomicBoolean)object2).set(bl);
            n8 = message.what;
            int n12 = Build.VERSION.SDK_INT;
            n11 = 35;
            n11 = n12 >= n11 && n8 == (n11 = 164) ? (int)(bl ? 1 : 0) : 0;
            n9 = 28;
            n10 = n12 >= n9 && n8 == (n10 = 159) ? (int)(bl ? 1 : 0) : 0;
            if (n12 < n9 && n8 == (n12 = 100)) {
                n8 = bl ? 1 : 0;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (n10 == 0 && n8 == 0 && n11 == 0) {
                object2 = c;
                ((AtomicBoolean)object2).set(false);
            } else {
                object2 = c;
                ((AtomicBoolean)object2).set(bl);
            }
        }
        if ((object = (Handler.Callback)((Ref$ObjectRef)object).element) != null) {
            bl2 = object.handleMessage(message);
        }
        return bl2;
    }

    public final AtomicBoolean b() {
        return c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        Exception exception2;
        block3: {
            Object object;
            Object object2;
            AnnotatedElement annotatedElement;
            Object object3;
            block2: {
                object3 = "android.app.ActivityThread";
                try {
                    object3 = Class.forName((String)object3);
                    annotatedElement = "sCurrentActivityThread";
                    annotatedElement = ((Class)object3).getDeclaredField((String)((Object)annotatedElement));
                    boolean bl = true;
                    ((AccessibleObject)annotatedElement).setAccessible(bl);
                    object2 = null;
                    annotatedElement = ((Field)annotatedElement).get(null);
                    object2 = "mH";
                    object3 = ((Class)object3).getDeclaredField((String)object2);
                    ((AccessibleObject)object3).setAccessible(bl);
                    object3 = ((Field)object3).get(annotatedElement);
                    annotatedElement = object3.getClass();
                    annotatedElement = ((Class)annotatedElement).getSuperclass();
                    object2 = "mCallback";
                    annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object2);
                    ((AccessibleObject)annotatedElement).setAccessible(bl);
                    object = ((Field)annotatedElement).get(object3);
                    object2 = new Ref$ObjectRef();
                    if (object == null) break block2;
                    ((Ref$ObjectRef)object2).element = object = (Handler.Callback)object;
                }
                catch (Exception exception2) {
                    break block3;
                }
            }
            object = new e((Ref$ObjectRef)object2);
            ((Field)annotatedElement).set(object3, object);
            return;
        }
        String string2 = exception2.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "exception= ";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
    }
}

