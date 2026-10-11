package com.transsion.athena.hatnea;

import androidx.core.util.j;
import com.transsion.athena.config.data.model.anehat;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private static volatile athena f52071a;

    /* renamed from: b  reason: collision with root package name */
    private final Deque<anateh> f52072b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    private ThreadPoolExecutor f52073c;

    /* compiled from: source */
    private static class aethna implements ThreadFactory {
        private aethna() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Athena Dispatcher");
            thread.setDaemon(false);
            return thread;
        }
    }

    private athena() {
    }

    public static athena a() {
        if (f52071a == null) {
            synchronized (athena.class) {
                try {
                    if (f52071a == null) {
                        f52071a = new athena();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f52071a;
    }

    private synchronized boolean c() {
        return anehat.a(this.f52072b, (j) new c()) > 0;
    }

    public synchronized void b(anateh anateh) {
        this.f52072b.remove(anateh);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean c(anateh anateh) {
        return anateh instanceof atenha;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        r1 = (com.transsion.athena.hatnea.enatha) r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b() {
        /*
            r3 = this;
            java.util.Deque<com.transsion.athena.hatnea.anateh> r0 = r3.f52072b
            java.util.Iterator r0 = r0.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0028
            java.lang.Object r1 = r0.next()
            com.transsion.athena.hatnea.anateh r1 = (com.transsion.athena.hatnea.anateh) r1
            boolean r2 = r1 instanceof com.transsion.athena.hatnea.enatha
            if (r2 == 0) goto L_0x0006
            com.transsion.athena.hatnea.enatha r1 = (com.transsion.athena.hatnea.enatha) r1
            java.lang.Thread r2 = r1.f52063b
            if (r2 == 0) goto L_0x0006
            boolean r2 = r2.isInterrupted()
            if (r2 != 0) goto L_0x0006
            java.lang.Thread r1 = r1.f52063b
            r1.interrupt()
            goto L_0x0006
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.athena.b():void");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
        	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
        	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
        	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
        	at java.base/java.util.Objects.checkIndex(Unknown Source)
        	at java.base/java.util.ArrayList.get(Unknown Source)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public synchronized void a(com.transsion.athena.hatnea.anateh r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = r10.b()     // Catch:{ all -> 0x0040 }
            int r0 = r9.a((java.lang.String) r0)     // Catch:{ all -> 0x0040 }
            if (r0 > 0) goto L_0x0044
            boolean r0 = r9.c()     // Catch:{ all -> 0x0040 }
            if (r0 == 0) goto L_0x0012
            goto L_0x0044
        L_0x0012:
            java.util.Deque<com.transsion.athena.hatnea.anateh> r0 = r9.f52072b     // Catch:{ all -> 0x0040 }
            r0.add(r10)     // Catch:{ all -> 0x0040 }
            monitor-enter(r9)     // Catch:{ all -> 0x0040 }
            java.util.concurrent.ThreadPoolExecutor r0 = r9.f52073c     // Catch:{ all -> 0x0036 }
            if (r0 != 0) goto L_0x0038
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor     // Catch:{ all -> 0x0036 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0036 }
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue     // Catch:{ all -> 0x0036 }
            r7.<init>()     // Catch:{ all -> 0x0036 }
            com.transsion.athena.hatnea.athena$aethna r8 = new com.transsion.athena.hatnea.athena$aethna     // Catch:{ all -> 0x0036 }
            r1 = 0
            r8.<init>()     // Catch:{ all -> 0x0036 }
            r3 = 2
            r4 = 0
            r2 = 2
            r1 = r0
            r1.<init>(r2, r3, r4, r6, r7, r8)     // Catch:{ all -> 0x0036 }
            r9.f52073c = r0     // Catch:{ all -> 0x0036 }
            goto L_0x0038
        L_0x0036:
            r10 = move-exception
            goto L_0x0042
        L_0x0038:
            java.util.concurrent.ThreadPoolExecutor r0 = r9.f52073c     // Catch:{ all -> 0x0036 }
            monitor-exit(r9)     // Catch:{ all -> 0x0040 }
            r0.execute(r10)     // Catch:{ all -> 0x0040 }
            monitor-exit(r9)
            return
        L_0x0040:
            r10 = move-exception
            goto L_0x0046
        L_0x0042:
            monitor-exit(r9)     // Catch:{ all -> 0x0040 }
            throw r10     // Catch:{ all -> 0x0040 }
        L_0x0044:
            monitor-exit(r9)
            return
        L_0x0046:
            monitor-exit(r9)     // Catch:{ all -> 0x0040 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.athena.a(com.transsion.athena.hatnea.anateh):void");
    }

    public synchronized int a(String str) {
        return anehat.a(this.f52072b, (j) new b(str));
    }
}
