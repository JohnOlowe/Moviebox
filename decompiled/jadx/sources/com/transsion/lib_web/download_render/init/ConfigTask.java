package com.transsion.lib_web.download_render.init;

import com.transsion.base.report.athena.sampler.EventStrategyBean;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: source */
public final class ConfigTask implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55128a = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private static final String f55129b = "(event =='files_download')";

    /* renamed from: c  reason: collision with root package name */
    private static final String f55130c = "(event =='render')";

    /* renamed from: d  reason: collision with root package name */
    private static final String f55131d = "(event =='pages_download')";

    /* renamed from: e  reason: collision with root package name */
    private static final EventStrategyBean f55132e = new EventStrategyBean("(event =='files_download')", "pre_download", 1);

    /* renamed from: f  reason: collision with root package name */
    private static final EventStrategyBean f55133f = new EventStrategyBean("(event =='render')", "pre_download", 1);

    /* renamed from: g  reason: collision with root package name */
    private static final EventStrategyBean f55134g = new EventStrategyBean("(event =='pages_download')", "pre_download", 1);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e A[Catch:{ all -> 0x001d }] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x004f A[Catch:{ all -> 0x001d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void invoke() {
        /*
            r11 = this;
            java.lang.String r0 = "DR_Config"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            sm.f$a r2 = sm.f.f2508c     // Catch:{ all -> 0x001d }
            sm.f r2 = r2.a()     // Catch:{ all -> 0x001d }
            java.lang.String r3 = "point_config"
            r4 = 1
            com.transsion.mb.config.manager.ConfigBean r2 = r2.c(r3, r4)     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x0020
            java.lang.String r2 = r2.getValue()     // Catch:{ all -> 0x001d }
            if (r2 != 0) goto L_0x0022
            goto L_0x0020
        L_0x001d:
            r2 = move-exception
            goto L_0x00d4
        L_0x0020:
            java.lang.String r2 = ""
        L_0x0022:
            gm.i r3 = gm.i.f61582a     // Catch:{ all -> 0x001d }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x001d }
            r5.<init>()     // Catch:{ all -> 0x001d }
            java.lang.String r6 = "remote point config: "
            r5.append(r6)     // Catch:{ all -> 0x001d }
            r5.append(r2)     // Catch:{ all -> 0x001d }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x001d }
            r3.a(r0, r5)     // Catch:{ all -> 0x001d }
            boolean r3 = kotlin.text.StringsKt.q0(r2)     // Catch:{ all -> 0x001d }
            if (r3 == 0) goto L_0x004f
            com.transsion.base.report.athena.sampler.EventStrategyBean r2 = f55132e     // Catch:{ all -> 0x001d }
            r1.add(r2)     // Catch:{ all -> 0x001d }
            com.transsion.base.report.athena.sampler.EventStrategyBean r2 = f55133f     // Catch:{ all -> 0x001d }
            r1.add(r2)     // Catch:{ all -> 0x001d }
            com.transsion.base.report.athena.sampler.EventStrategyBean r2 = f55134g     // Catch:{ all -> 0x001d }
            r1.add(r2)     // Catch:{ all -> 0x001d }
            goto L_0x00b4
        L_0x004f:
            com.transsion.lib_web.download_render.init.ConfigTask$invoke$type$1 r3 = new com.transsion.lib_web.download_render.init.ConfigTask$invoke$type$1     // Catch:{ all -> 0x001d }
            r3.<init>()     // Catch:{ all -> 0x001d }
            java.lang.reflect.Type r3 = r3.getType()     // Catch:{ all -> 0x001d }
            java.lang.Object r2 = com.blankj.utilcode.util.o.e(r2, r3)     // Catch:{ all -> 0x001d }
            java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x001d }
            java.util.Iterator r1 = r2.iterator()     // Catch:{ all -> 0x0099 }
            r3 = r4
            r5 = r3
        L_0x0064:
            boolean r6 = r1.hasNext()     // Catch:{ all -> 0x0099 }
            if (r6 == 0) goto L_0x009e
            java.lang.Object r6 = r1.next()     // Catch:{ all -> 0x0099 }
            com.transsion.base.report.athena.sampler.EventStrategyBean r6 = (com.transsion.base.report.athena.sampler.EventStrategyBean) r6     // Catch:{ all -> 0x0099 }
            java.lang.String r7 = r6.getEventExpr()     // Catch:{ all -> 0x0099 }
            java.lang.String r8 = f55129b     // Catch:{ all -> 0x0099 }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)     // Catch:{ all -> 0x0099 }
            r8 = 0
            if (r7 == 0) goto L_0x007e
            r4 = r8
        L_0x007e:
            java.lang.String r7 = r6.getEventExpr()     // Catch:{ all -> 0x0099 }
            java.lang.String r9 = f55130c     // Catch:{ all -> 0x0099 }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r9)     // Catch:{ all -> 0x0099 }
            if (r7 == 0) goto L_0x008b
            r3 = r8
        L_0x008b:
            java.lang.String r6 = r6.getEventExpr()     // Catch:{ all -> 0x0099 }
            java.lang.String r7 = f55131d     // Catch:{ all -> 0x0099 }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)     // Catch:{ all -> 0x0099 }
            if (r6 == 0) goto L_0x0064
            r5 = r8
            goto L_0x0064
        L_0x0099:
            r1 = move-exception
            r10 = r2
            r2 = r1
            r1 = r10
            goto L_0x00d4
        L_0x009e:
            if (r4 == 0) goto L_0x00a5
            com.transsion.base.report.athena.sampler.EventStrategyBean r1 = f55132e     // Catch:{ all -> 0x0099 }
            r2.add(r1)     // Catch:{ all -> 0x0099 }
        L_0x00a5:
            if (r3 == 0) goto L_0x00ac
            com.transsion.base.report.athena.sampler.EventStrategyBean r1 = f55133f     // Catch:{ all -> 0x0099 }
            r2.add(r1)     // Catch:{ all -> 0x0099 }
        L_0x00ac:
            if (r5 == 0) goto L_0x00b3
            com.transsion.base.report.athena.sampler.EventStrategyBean r1 = f55134g     // Catch:{ all -> 0x0099 }
            r2.add(r1)     // Catch:{ all -> 0x0099 }
        L_0x00b3:
            r1 = r2
        L_0x00b4:
            java.lang.String r2 = com.blankj.utilcode.util.o.j(r1)     // Catch:{ all -> 0x001d }
            gm.i r3 = gm.i.f61582a     // Catch:{ all -> 0x001d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001d }
            r4.<init>()     // Catch:{ all -> 0x001d }
            java.lang.String r5 = "point config: "
            r4.append(r5)     // Catch:{ all -> 0x001d }
            r4.append(r2)     // Catch:{ all -> 0x001d }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x001d }
            r3.a(r0, r4)     // Catch:{ all -> 0x001d }
            com.transsion.base.report.athena.sampler.EventConfig r3 = com.transsion.base.report.athena.sampler.EventConfig.f52304a     // Catch:{ all -> 0x001d }
            r3.j(r2)     // Catch:{ all -> 0x001d }
            goto L_0x010d
        L_0x00d4:
            r1.clear()
            com.transsion.base.report.athena.sampler.EventStrategyBean r3 = f55132e
            r1.add(r3)
            com.transsion.base.report.athena.sampler.EventStrategyBean r3 = f55133f
            r1.add(r3)
            com.transsion.base.report.athena.sampler.EventStrategyBean r3 = f55134g
            r1.add(r3)
            java.lang.String r1 = com.blankj.utilcode.util.o.j(r1)
            gm.i r3 = gm.i.f61582a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "fail: "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = ", point config: "
            r4.append(r2)
            r4.append(r1)
            java.lang.String r2 = r4.toString()
            r3.a(r0, r2)
            com.transsion.base.report.athena.sampler.EventConfig r0 = com.transsion.base.report.athena.sampler.EventConfig.f52304a
            r0.j(r1)
        L_0x010d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.init.ConfigTask.invoke():void");
    }
}
