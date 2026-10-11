/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.os.Handler;
import android.os.Looper;
import com.transsion.spwaitkiller.ProxySWork;
import com.transsion.spwaitkiller.ProxySWork$AboveAndroid12Processor;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

final class SpWaitKiller$QueueWorksWorkFieldHooker
implements ProxySWork$AboveAndroid12Processor {
    private Looper looper;
    private boolean reflectionFailed;
    private Object sLock;
    private Field sWorkField;

    public SpWaitKiller$QueueWorksWorkFieldHooker() {
        Object object;
        Object object2;
        boolean bl;
        block19: {
            bl = true;
            object2 = "android.app.QueuedWork";
            object2 = Class.forName((String)object2);
            object = "getHandler";
            object = ((Class)object2).getDeclaredMethod((String)object, null);
            ((AccessibleObject)object).setAccessible(bl);
            object = ((Method)object).invoke(null, null);
            String string2 = "null cannot be cast to non-null type android.os.Handler";
            Intrinsics.f(object, string2);
            object = (Handler)object;
            object = ((Handler)object).getLooper();
            this.looper = object;
            object = "sWork";
            object = ((Class)object2).getDeclaredField((String)object);
            this.sWorkField = object;
            if (object == null) break block19;
            ((AccessibleObject)object).setAccessible(bl);
        }
        object = "sLock";
        object2 = ((Class)object2).getDeclaredField((String)object);
        ((AccessibleObject)object2).setAccessible(bl);
        object2 = ((Field)object2).get(null);
        try {
            this.sLock = object2;
        }
        catch (InvocationTargetException invocationTargetException) {
            this.reflectionFailed = bl;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            this.reflectionFailed = bl;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            this.reflectionFailed = bl;
        }
        catch (IllegalAccessException illegalAccessException) {
            this.reflectionFailed = bl;
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.reflectionFailed = bl;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void proxyWork() {
        var1_1 = this.reflectionFailed;
        if (var1_1) {
            return;
        }
        var2_2 = this.sLock;
        if (var2_2 == null) return;
        var3_3 = this.sWorkField;
        if (var3_3 == null) return;
        var4_5 = this.looper;
        if (var4_5 == null) return;
        synchronized (var2_2) {
            block6: {
                var5_6 = var3_3.get(null);
                var6_7 = "null cannot be cast to non-null type java.util.LinkedList<*>";
                Intrinsics.f(var5_6, (String)var6_7);
                var5_6 = (LinkedList)var5_6;
                var6_7 = new ProxySWork((LinkedList)var5_6, var4_5, this);
                var3_3.set(null, var6_7);
                ** GOTO lbl24
                {
                    catch (Throwable var3_4) {
                        break block6;
                    }
                    catch (IllegalAccessException v0) {}
                    var7_8 = true;
                    {
                        this.reflectionFailed = var7_8;
lbl24:
                        // 2 sources

                        var3_3 = Unit.a;
                    }
                }
                return;
            }
            throw var3_4;
        }
    }

    public void reProxySWork() {
        this.proxyWork();
    }
}

