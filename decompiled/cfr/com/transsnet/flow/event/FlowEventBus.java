/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import androidx.lifecycle.u0;
import com.transsnet.flow.event.EventUtilsKt;
import com.transsnet.flow.event.FlowEventBus$a;
import com.transsnet.flow.event.FlowEventBus$observeEvent$1;
import com.transsnet.flow.event.FlowEventBus$observeWithoutLifecycle$1;
import com.transsnet.flow.event.FlowEventBus$postEvent$1$1;
import com.transsnet.flow.event.b;
import java.util.HashMap;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d1;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.t1;

public final class FlowEventBus
extends t0 {
    private final HashMap eventFlows;
    private final HashMap stickyEventFlows;

    public FlowEventBus() {
        HashMap hashMap;
        this.eventFlows = hashMap = new HashMap();
        this.stickyEventFlows = hashMap = new HashMap();
    }

    public static final /* synthetic */ x0 access$getEventFlow(FlowEventBus flowEventBus, String string2, boolean bl) {
        return flowEventBus.getEventFlow(string2, bl);
    }

    public static final /* synthetic */ void access$invokeReceived(FlowEventBus flowEventBus, Object object, Function1 function1) {
        flowEventBus.invokeReceived(object, function1);
    }

    private final x0 getEventFlow(String string2, boolean bl) {
        x0 x02 = bl ? (x0)this.stickyEventFlows.get(string2) : (x0)this.eventFlows.get(string2);
        if (x02 == null) {
            int n8 = -1 >>> 1;
            int n9 = 4;
            x02 = d1.b(bl ? 1 : 0, n8, null, n9, null);
            if (bl) {
                HashMap hashMap = this.stickyEventFlows;
                hashMap.put(string2, x02);
            } else {
                HashMap hashMap = this.eventFlows;
                hashMap.put(string2, x02);
            }
        }
        return x02;
    }

    private final void invokeReceived(Object object, Function1 function1) {
        block6: {
            ClassCastException classCastException2;
            Object object2;
            block8: {
                object2 = "null cannot be cast to non-null type T of com.transsnet.flow.event.FlowEventBus.invokeReceived";
                Intrinsics.f(object, (String)object2);
                try {
                    function1.invoke(object);
                    break block6;
                }
                catch (Exception exception) {
                }
                catch (ClassCastException classCastException2) {
                    break block8;
                }
                String string2 = exception.getMessage();
                if (string2 != null && (object2 = b.a.b()) != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    String string3 = "error on message received: ";
                    stringBuilder.append(string3);
                    stringBuilder.append(object);
                    object = stringBuilder.toString();
                    object2.log((String)object, string2);
                }
                break block6;
            }
            String string4 = classCastException2.getMessage();
            if (string4 != null && (object2 = b.a.b()) != null) {
                StringBuilder stringBuilder = new StringBuilder();
                String string5 = "class cast error on message received: ";
                stringBuilder.append(string5);
                stringBuilder.append(object);
                object = stringBuilder.toString();
                object2.log((String)object, string4);
            }
        }
    }

    public final void clearStickEvent(String object) {
        Intrinsics.h(object, "eventName");
        HashMap hashMap = this.stickyEventFlows;
        object = (x0)hashMap.get(object);
        if (object != null) {
            object.f();
        }
    }

    public final int getEventObserverCount(String object) {
        int n8;
        Intrinsics.h(object, "eventName");
        Object object2 = (x0)this.stickyEventFlows.get(object);
        int n9 = 0;
        if (object2 != null && (object2 = object2.c()) != null) {
            object2 = (Number)object2.getValue();
            n8 = ((Number)object2).intValue();
        } else {
            n8 = 0;
            object2 = null;
        }
        HashMap hashMap = this.eventFlows;
        object = (x0)hashMap.get(object);
        if (object != null && (object = object.c()) != null) {
            object = (Number)object.getValue();
            n9 = ((Number)object).intValue();
        }
        return n8 + n9;
    }

    public final t1 observeEvent(u u8, String string2, Lifecycle$State lifecycle$State, i0 i02, boolean bl, Function1 function1) {
        Intrinsics.h(u8, "lifecycleOwner");
        Intrinsics.h(string2, "eventName");
        Intrinsics.h((Object)lifecycle$State, "minState");
        Intrinsics.h(i02, "dispatcher");
        Intrinsics.h(function1, "onReceived");
        FlowEventBus$observeEvent$1 flowEventBus$observeEvent$1 = new FlowEventBus$observeEvent$1(this, string2, bl, i02, function1, null);
        return EventUtilsKt.launchWhenStateAtLeast(u8, lifecycle$State, flowEventBus$observeEvent$1);
    }

    /*
     * Unable to fully structure code
     */
    public final Object observeWithoutLifecycle(String var1_1, boolean var2_2, Function1 var3_3, Continuation var4_4) {
        var5_5 = var4_4 instanceof FlowEventBus$observeWithoutLifecycle$1;
        if (!var5_5) ** GOTO lbl-1000
        var6_6 = var4_4;
        var6_6 = (FlowEventBus$observeWithoutLifecycle$1)var4_4;
        var7_7 = var6_6.label;
        var8_8 = -1 << -1;
        var9_9 = var7_7 & var8_8;
        if (var9_9 != 0) {
            var6_6.label = var7_7 -= var8_8;
        } else lbl-1000:
        // 2 sources

        {
            var6_6 = new FlowEventBus$observeWithoutLifecycle$1(this, (Continuation)var4_4);
        }
        var4_4 = var6_6.result;
        var10_10 = IntrinsicsKt.f();
        var8_8 = var6_6.label;
        var9_9 = 1;
        if (var8_8 != 0) {
            if (var8_8 != var9_9) {
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var4_4);
        } else {
            ResultKt.b(var4_4);
            var1_1 = this.getEventFlow((String)var1_1, var2_2);
            var11_11 = new FlowEventBus$a(this, var3_3);
            var6_6.label = var9_9;
            var1_1 = var1_1.a(var11_11, var6_6);
            if (var1_1 == var10_10) {
                return var10_10;
            }
        }
        var1_1 = new KotlinNothingValueException();
        throw var1_1;
    }

    public final void postEvent(String iterator, Object object, long l8) {
        Object object2;
        Object[] objectArray;
        int n8 = 1;
        Intrinsics.h(iterator, "eventName");
        Intrinsics.h(object, "value");
        Object object3 = b.a.b();
        if (object3 != null) {
            objectArray = new StringBuilder();
            object2 = "post Event:";
            objectArray.append((String)object2);
            objectArray.append((String)((Object)iterator));
            objectArray = objectArray.toString();
            object3.log((String)objectArray);
        }
        object3 = this.getEventFlow((String)((Object)iterator), false);
        iterator = this.getEventFlow((String)((Object)iterator), n8 != 0);
        int n9 = 2;
        objectArray = new x0[n9];
        objectArray[0] = object3;
        objectArray[n8] = iterator;
        iterator = ((Iterable)CollectionsKt.p(objectArray)).iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            Object object4 = iterator.next();
            object2 = object4;
            object2 = (x0)object4;
            object4 = u0.a(this);
            FlowEventBus$postEvent$1$1 flowEventBus$postEvent$1$1 = new FlowEventBus$postEvent$1$1(l8, (x0)object2, object, null);
            int n10 = 3;
            i.d(object4, null, null, flowEventBus$postEvent$1$1, n10, null);
        }
    }

    public final void removeStickEvent(String string2) {
        Intrinsics.h(string2, "eventName");
        this.stickyEventFlows.remove(string2);
    }
}

