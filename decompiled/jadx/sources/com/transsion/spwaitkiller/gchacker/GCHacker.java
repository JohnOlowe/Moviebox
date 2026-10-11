package com.transsion.spwaitkiller.gchacker;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/transsion/spwaitkiller/gchacker/GCHacker;", "", "<init>", "()V", "TAG", "", "hookGCTimeout", "", "SpWaitKiller_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GCHacker {
    public static final GCHacker INSTANCE = new GCHacker();
    private static final String TAG = "GCHacker";

    private GCHacker() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x005d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void hookGCTimeout() {
        /*
            r11 = this;
            java.lang.String r0 = "java.lang.Daemons$FinalizerWatchdogDaemon"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x007e }
            java.lang.String r1 = "INSTANCE"
            java.lang.reflect.Field r1 = r0.getDeclaredField(r1)     // Catch:{ all -> 0x007e }
            r2 = 1
            r1.setAccessible(r2)     // Catch:{ all -> 0x007e }
            r3 = 0
            java.lang.Object r1 = r1.get(r3)     // Catch:{ all -> 0x007e }
            java.lang.Class r4 = r0.getSuperclass()     // Catch:{ all -> 0x002d }
            java.lang.String r5 = "thread"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch:{ all -> 0x002d }
            java.lang.String r5 = "getDeclaredField(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ all -> 0x002d }
            r4.setAccessible(r2)     // Catch:{ all -> 0x002d }
            r4.set(r1, r3)     // Catch:{ all -> 0x002d }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002d }
            goto L_0x009d
        L_0x002d:
            r4 = move-exception
            lg.a$a r5 = lg.a.f27369a     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "GCHacker"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r7.<init>()     // Catch:{ all -> 0x007e }
            java.lang.String r8 = "stopWatchDog, set null occur error:"
            r7.append(r8)     // Catch:{ all -> 0x007e }
            r7.append(r4)     // Catch:{ all -> 0x007e }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x007e }
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x007e }
            r4.printStackTrace()     // Catch:{ all -> 0x007e }
            java.lang.Class r0 = r0.getSuperclass()     // Catch:{ all -> 0x005d }
            java.lang.String r5 = "stop"
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r5, r3)     // Catch:{ all -> 0x005d }
            r0.setAccessible(r2)     // Catch:{ all -> 0x005d }
            r0.invoke(r1, r3)     // Catch:{ all -> 0x005d }
            goto L_0x009d
        L_0x005d:
            lg.a$a r5 = lg.a.f27369a     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "GCHacker"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r0.<init>()     // Catch:{ all -> 0x007e }
            java.lang.String r1 = "stopWatchDog, stop occur error:"
            r0.append(r1)     // Catch:{ all -> 0x007e }
            r0.append(r4)     // Catch:{ all -> 0x007e }
            java.lang.String r7 = r0.toString()     // Catch:{ all -> 0x007e }
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x007e }
            r4.printStackTrace()     // Catch:{ all -> 0x007e }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x007e }
            goto L_0x009d
        L_0x007e:
            r0 = move-exception
            lg.a$a r1 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "stopWatchDog, get object occur error:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "GCHacker"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            r0.printStackTrace()
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.spwaitkiller.gchacker.GCHacker.hookGCTimeout():void");
    }
}
