package com.transsnet.flow.event;

import androidx.annotation.Keep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import androidx.lifecycle.u0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d1;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0011\u001a\u00020\u000f\"\b\b\u0000\u0010\f*\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JS\u0010\u001a\u001a\u00020\u0019\"\b\b\u0000\u0010\f*\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ>\u0010\u001c\u001a\u00020\u000f\"\b\b\u0000\u0010\f*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH@¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b$\u0010#J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'R<\u0010*\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0(j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R<\u0010,\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0(j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`)8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010+¨\u0006-"}, d2 = {"Lcom/transsnet/flow/event/FlowEventBus;", "Landroidx/lifecycle/t0;", "<init>", "()V", "", "eventName", "", "isSticky", "Lkotlinx/coroutines/flow/x0;", "", "getEventFlow", "(Ljava/lang/String;Z)Lkotlinx/coroutines/flow/x0;", "T", "value", "Lkotlin/Function1;", "", "onReceived", "invokeReceived", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Landroidx/lifecycle/u;", "lifecycleOwner", "Landroidx/lifecycle/Lifecycle$State;", "minState", "Lkotlinx/coroutines/i0;", "dispatcher", "Lkotlinx/coroutines/t1;", "observeEvent", "(Landroidx/lifecycle/u;Ljava/lang/String;Landroidx/lifecycle/Lifecycle$State;Lkotlinx/coroutines/i0;ZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/t1;", "observeWithoutLifecycle", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "postEvent", "(Ljava/lang/String;Ljava/lang/Object;J)V", "removeStickEvent", "(Ljava/lang/String;)V", "clearStickEvent", "", "getEventObserverCount", "(Ljava/lang/String;)I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "eventFlows", "Ljava/util/HashMap;", "stickyEventFlows", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@Keep
/* compiled from: source */
public final class FlowEventBus extends t0 {
    private final HashMap<String, x0> eventFlows = new HashMap<>();
    private final HashMap<String, x0> stickyEventFlows = new HashMap<>();

    /* compiled from: source */
    static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FlowEventBus f72196a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function1 f72197b;

        a(FlowEventBus flowEventBus, Function1 function1) {
            this.f72196a = flowEventBus;
            this.f72197b = function1;
        }

        public final Object emit(Object obj, Continuation continuation) {
            this.f72196a.invokeReceived(obj, this.f72197b);
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public final x0 getEventFlow(String str, boolean z10) {
        x0 x0Var;
        if (z10) {
            x0Var = this.stickyEventFlows.get(str);
        } else {
            x0Var = this.eventFlows.get(str);
        }
        if (x0Var == null) {
            x0Var = d1.b(z10 ? 1 : 0, Integer.MAX_VALUE, (BufferOverflow) null, 4, (Object) null);
            if (z10) {
                this.stickyEventFlows.put(str, x0Var);
            } else {
                this.eventFlows.put(str, x0Var);
            }
        }
        return x0Var;
    }

    /* access modifiers changed from: private */
    public final <T> void invokeReceived(Object obj, Function1<? super T, Unit> function1) {
        c b11;
        c b12;
        try {
            Intrinsics.f(obj, "null cannot be cast to non-null type T of com.transsnet.flow.event.FlowEventBus.invokeReceived");
            function1.invoke(obj);
        } catch (ClassCastException e11) {
            String message = e11.getMessage();
            if (message != null && (b11 = b.f72202a.b()) != null) {
                b11.log("class cast error on message received: " + obj, message);
            }
        } catch (Exception e12) {
            String message2 = e12.getMessage();
            if (message2 != null && (b12 = b.f72202a.b()) != null) {
                b12.log("error on message received: " + obj, message2);
            }
        }
    }

    public final void clearStickEvent(String str) {
        Intrinsics.h(str, EventConstants.KEY_EVENT_NAME);
        x0 x0Var = this.stickyEventFlows.get(str);
        if (x0Var != null) {
            x0Var.f();
        }
    }

    public final int getEventObserverCount(String str) {
        int i11;
        i1 c11;
        i1 c12;
        Intrinsics.h(str, EventConstants.KEY_EVENT_NAME);
        x0 x0Var = this.stickyEventFlows.get(str);
        int i12 = 0;
        if (x0Var == null || (c12 = x0Var.c()) == null) {
            i11 = 0;
        } else {
            i11 = ((Number) c12.getValue()).intValue();
        }
        x0 x0Var2 = this.eventFlows.get(str);
        if (!(x0Var2 == null || (c11 = x0Var2.c()) == null)) {
            i12 = ((Number) c11.getValue()).intValue();
        }
        return i11 + i12;
    }

    public final <T> t1 observeEvent(u uVar, String str, Lifecycle.State state, i0 i0Var, boolean z10, Function1<? super T, Unit> function1) {
        Intrinsics.h(uVar, "lifecycleOwner");
        Intrinsics.h(str, EventConstants.KEY_EVENT_NAME);
        Intrinsics.h(state, "minState");
        Intrinsics.h(i0Var, "dispatcher");
        Intrinsics.h(function1, "onReceived");
        return EventUtilsKt.launchWhenStateAtLeast(uVar, state, new FlowEventBus$observeEvent$1(this, str, z10, i0Var, function1, (Continuation<? super FlowEventBus$observeEvent$1>) null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> java.lang.Object observeWithoutLifecycle(java.lang.String r5, boolean r6, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsnet.flow.event.FlowEventBus$observeWithoutLifecycle$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.flow.event.FlowEventBus$observeWithoutLifecycle$1 r0 = (com.transsnet.flow.event.FlowEventBus$observeWithoutLifecycle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.flow.event.FlowEventBus$observeWithoutLifecycle$1 r0 = new com.transsnet.flow.event.FlowEventBus$observeWithoutLifecycle$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 == r3) goto L_0x002d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002d:
            kotlin.ResultKt.b(r8)
            goto L_0x0046
        L_0x0031:
            kotlin.ResultKt.b(r8)
            kotlinx.coroutines.flow.x0 r5 = r4.getEventFlow(r5, r6)
            com.transsnet.flow.event.FlowEventBus$a r6 = new com.transsnet.flow.event.FlowEventBus$a
            r6.<init>(r4, r7)
            r0.label = r3
            java.lang.Object r5 = r5.a(r6, r0)
            if (r5 != r1) goto L_0x0046
            return r1
        L_0x0046:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.flow.event.FlowEventBus.observeWithoutLifecycle(java.lang.String, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void postEvent(String str, Object obj, long j11) {
        Intrinsics.h(str, EventConstants.KEY_EVENT_NAME);
        Intrinsics.h(obj, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        c b11 = b.f72202a.b();
        if (b11 != null) {
            b11.log("post Event:" + str);
        }
        for (x0 flowEventBus$postEvent$1$1 : CollectionsKt.p(getEventFlow(str, false), getEventFlow(str, true))) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new FlowEventBus$postEvent$1$1(j11, flowEventBus$postEvent$1$1, obj, (Continuation<? super FlowEventBus$postEvent$1$1>) null), 3, (Object) null);
        }
    }

    public final void removeStickEvent(String str) {
        Intrinsics.h(str, EventConstants.KEY_EVENT_NAME);
        this.stickyEventFlows.remove(str);
    }
}
