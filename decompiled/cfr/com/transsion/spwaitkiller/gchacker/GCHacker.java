/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller.gchacker;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class GCHacker {
    public static final GCHacker INSTANCE;
    private static final String TAG = "GCHacker";

    static {
        GCHacker gCHacker;
        INSTANCE = gCHacker = new GCHacker();
    }

    private GCHacker() {
    }

    public final void hookGCTimeout() {
        Object object = "java.lang.Daemons$FinalizerWatchdogDaemon";
        object = Class.forName((String)object);
        Object object2 = "INSTANCE";
        object2 = ((Class)object).getDeclaredField((String)object2);
        boolean bl = true;
        ((AccessibleObject)object2).setAccessible(bl);
        String string2 = null;
        object2 = ((Field)object2).get(null);
        AnnotatedElement annotatedElement = ((Class)object).getSuperclass();
        Object object3 = "thread";
        annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object3);
        object3 = "getDeclaredField(...)";
        Intrinsics.g(annotatedElement, (String)object3);
        ((AccessibleObject)annotatedElement).setAccessible(bl);
        try {
            ((Field)annotatedElement).set(object2, null);
            object = Unit.a;
        }
        catch (Throwable throwable) {
            object3 = a.a;
            String string3 = TAG;
            CharSequence charSequence = new StringBuilder();
            String string4 = "stopWatchDog, set null occur error:";
            charSequence.append(string4);
            charSequence.append(throwable);
            charSequence = charSequence.toString();
            int n8 = 4;
            string4 = null;
            a$a.f((a$a)object3, string3, (String)charSequence, false, n8, null);
            throwable.printStackTrace();
            object = ((Class)object).getSuperclass();
            object3 = "stop";
            object = ((Class)object).getDeclaredMethod((String)object3, null);
            ((AccessibleObject)object).setAccessible(bl);
            try {
                ((Method)object).invoke(object2, null);
            }
            catch (Throwable throwable2) {
                object3 = a.a;
                string3 = TAG;
                object = new StringBuilder();
                object2 = "stopWatchDog, stop occur error:";
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(throwable);
                charSequence = ((StringBuilder)object).toString();
                n8 = 4;
                string4 = null;
                try {
                    a$a.f((a$a)object3, string3, (String)charSequence, false, n8, null);
                    throwable.printStackTrace();
                    object = Unit.a;
                }
                catch (Throwable throwable3) {
                    object2 = a.a;
                    CharSequence charSequence2 = new StringBuilder();
                    charSequence2.append("stopWatchDog, get object occur error:");
                    charSequence2.append(throwable3);
                    string2 = charSequence2.toString();
                    int n9 = 4;
                    string3 = null;
                    charSequence2 = TAG;
                    Object var5_8 = null;
                    a$a.f((a$a)object2, (String)charSequence2, string2, false, n9, null);
                    throwable3.printStackTrace();
                }
            }
        }
    }
}

