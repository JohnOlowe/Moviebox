package com.transsion.lib_web.download_render.init;

import com.transsion.lib_web.download_render.c;
import gm.i;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final C0683a f55135a = new C0683a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private static long f55136b = 104857600;

    /* renamed from: c  reason: collision with root package name */
    private static long f55137c = 2592000000L;

    /* renamed from: d  reason: collision with root package name */
    private static long f55138d = 2592000000L;

    /* renamed from: com.transsion.lib_web.download_render.init.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0683a {
        public /* synthetic */ C0683a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0683a() {
        }
    }

    private final void a(Map map) {
        String str;
        String str2;
        String str3;
        String path;
        long currentTimeMillis = System.currentTimeMillis();
        long j11 = 0;
        String str4 = null;
        Object obj = null;
        for (Map.Entry entry : map.entrySet()) {
            j11 += ((FileInfo) entry.getValue()).getSize();
            if (currentTimeMillis > ((FileInfo) entry.getValue()).getUsedTime()) {
                currentTimeMillis = ((FileInfo) entry.getValue()).getUsedTime();
                obj = entry.getValue();
            }
        }
        if (j11 > f55136b) {
            i iVar = i.f61582a;
            FileInfo fileInfo = (FileInfo) obj;
            if (fileInfo != null) {
                str = fileInfo.getUrl();
            } else {
                str = null;
            }
            iVar.a("DR_", "<cacheSizeCheck> deleteFile url: " + str);
            String str5 = "";
            if (fileInfo == null || (str2 = fileInfo.getUrl()) == null) {
                str2 = str5;
            }
            if (!(fileInfo == null || (path = fileInfo.getPath()) == null)) {
                str5 = path;
            }
            b(str2, new File(str5));
            c cVar = c.f55124a;
            if (fileInfo != null) {
                str3 = fileInfo.getUrl();
            } else {
                str3 = null;
            }
            cVar.d(str3);
            if (fileInfo != null) {
                str4 = fileInfo.getUrl();
            }
            TypeIntrinsics.d(map).remove(str4);
            a(map);
        }
    }

    private final void b(String str, File file) {
        if (file.exists()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        Intrinsics.e(file2);
                        b(str, file2);
                        file2.delete();
                    } else {
                        String absolutePath = file2.getAbsolutePath();
                        file2.delete();
                        Intrinsics.e(absolutePath);
                        int o02 = StringsKt.o0(absolutePath, "https:", 0, false, 6, (Object) null);
                        if (o02 != -1) {
                            String substring = absolutePath.substring(o02, absolutePath.length());
                            Intrinsics.g(substring, "substring(...)");
                            c.f55124a.c(str, StringsKt.Q(substring, "https:/", "https://", false, 4, (Object) null));
                        }
                    }
                }
            }
            file.delete();
        }
    }

    private final long c(File file) {
        long j11;
        long j12 = 0;
        if (!file.exists()) {
            return 0;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    Intrinsics.e(file2);
                    j11 = c(file2);
                } else {
                    j11 = file2.length();
                }
                j12 += j11;
            }
        }
        return j12;
    }

    private final void d(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (System.currentTimeMillis() - ((FileInfo) entry.getValue()).getUsedTime() > f55137c && System.currentTimeMillis() - ((FileInfo) entry.getValue()).getUpgradeTime() > f55138d) {
                i iVar = i.f61582a;
                String url = ((FileInfo) entry.getValue()).getUrl();
                iVar.a("DR_", "<validTimeCheck> deleteFile url: " + url);
                b(((FileInfo) entry.getValue()).getUrl(), new File(((FileInfo) entry.getValue()).getPath()));
                c.f55124a.d(((FileInfo) entry.getValue()).getUrl());
                it.remove();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0026, code lost:
        if (r9 == null) goto L_0x0028;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0086 */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00b1 A[Catch:{ all -> 0x00dd }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0141 A[Catch:{ all -> 0x00dd }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void invoke() {
        /*
            r25 = this;
            r1 = r25
            java.lang.String r0 = "getAbsolutePath(...)"
            java.lang.String r2 = "DownloadRender"
            r3 = 0
            r4 = 0
            sm.f$a r6 = sm.f.f2508c     // Catch:{ all -> 0x0086 }
            sm.f r6 = r6.a()     // Catch:{ all -> 0x0086 }
            java.lang.String r7 = "dr_config"
            r8 = 2
            r9 = 0
            com.transsion.mb.config.manager.ConfigBean r6 = sm.f.d(r6, r7, r3, r8, r9)     // Catch:{ all -> 0x0086 }
            if (r6 == 0) goto L_0x0028
            java.lang.String r6 = r6.getValue()     // Catch:{ all -> 0x0086 }
            if (r6 == 0) goto L_0x0028
            boolean r7 = kotlin.text.StringsKt.q0(r6)     // Catch:{ all -> 0x0086 }
            if (r7 != 0) goto L_0x0026
            r9 = r6
        L_0x0026:
            if (r9 != 0) goto L_0x002a
        L_0x0028:
            java.lang.String r9 = "{}"
        L_0x002a:
            java.lang.Class<com.transsion.lib_web.download_render.data.config.ConfigData> r6 = com.transsion.lib_web.download_render.data.config.ConfigData.class
            java.lang.Object r6 = com.blankj.utilcode.util.o.d(r9, r6)     // Catch:{ all -> 0x0086 }
            com.transsion.lib_web.download_render.data.config.ConfigData r6 = (com.transsion.lib_web.download_render.data.config.ConfigData) r6     // Catch:{ all -> 0x0086 }
            long r7 = r6.getMaxCacheSize()     // Catch:{ all -> 0x0086 }
            long r7 = kotlin.ranges.RangesKt.g(r7, r4)     // Catch:{ all -> 0x0086 }
            f55136b = r7     // Catch:{ all -> 0x0086 }
            long r7 = r6.getMaxUsedTime()     // Catch:{ all -> 0x0086 }
            long r7 = kotlin.ranges.RangesKt.g(r7, r4)     // Catch:{ all -> 0x0086 }
            f55137c = r7     // Catch:{ all -> 0x0086 }
            long r6 = r6.getMaxUpgradeTime()     // Catch:{ all -> 0x0086 }
            long r6 = kotlin.ranges.RangesKt.g(r6, r4)     // Catch:{ all -> 0x0086 }
            f55138d = r6     // Catch:{ all -> 0x0086 }
            gm.i r6 = gm.i.f61582a     // Catch:{ all -> 0x0086 }
            java.lang.String r7 = "DR_Config"
            long r10 = f55136b     // Catch:{ all -> 0x0086 }
            long r12 = f55137c     // Catch:{ all -> 0x0086 }
            long r14 = f55138d     // Catch:{ all -> 0x0086 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r8.<init>()     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = "config:"
            r8.append(r3)     // Catch:{ all -> 0x0086 }
            r8.append(r9)     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = ", maxCacheSize:"
            r8.append(r3)     // Catch:{ all -> 0x0086 }
            r8.append(r10)     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = ", maxUsedTime:"
            r8.append(r3)     // Catch:{ all -> 0x0086 }
            r8.append(r12)     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = ", maxUpgradeTime:"
            r8.append(r3)     // Catch:{ all -> 0x0086 }
            r8.append(r14)     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x0086 }
            r6.a(r7, r3)     // Catch:{ all -> 0x0086 }
        L_0x0086:
            com.transsion.lib_web.download_render.utils.c r3 = com.transsion.lib_web.download_render.utils.c.f55144a     // Catch:{ all -> 0x00dd }
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x00dd }
            android.app.Application r7 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x00dd }
            java.io.File r7 = r7.getFilesDir()     // Catch:{ all -> 0x00dd }
            r6.<init>(r7, r2)     // Catch:{ all -> 0x00dd }
            java.lang.String r6 = r6.getAbsolutePath()     // Catch:{ all -> 0x00dd }
            kotlin.jvm.internal.Intrinsics.g(r6, r0)     // Catch:{ all -> 0x00dd }
            java.util.List r3 = r3.c(r6)     // Catch:{ all -> 0x00dd }
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap     // Catch:{ all -> 0x00dd }
            r6.<init>()     // Catch:{ all -> 0x00dd }
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ all -> 0x00dd }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x00dd }
        L_0x00ab:
            boolean r7 = r3.hasNext()     // Catch:{ all -> 0x00dd }
            if (r7 == 0) goto L_0x011c
            java.lang.Object r7 = r3.next()     // Catch:{ all -> 0x00dd }
            java.io.File r7 = (java.io.File) r7     // Catch:{ all -> 0x00dd }
            java.io.File r8 = new java.io.File     // Catch:{ all -> 0x00dd }
            android.app.Application r9 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x00dd }
            java.io.File r9 = r9.getFilesDir()     // Catch:{ all -> 0x00dd }
            r8.<init>(r9, r2)     // Catch:{ all -> 0x00dd }
            long r18 = r1.c(r8)     // Catch:{ all -> 0x00dd }
            com.transsion.lib_web.download_render.c r8 = com.transsion.lib_web.download_render.c.f55124a     // Catch:{ all -> 0x00dd }
            java.lang.String r9 = r7.getName()     // Catch:{ all -> 0x00dd }
            java.lang.String r9 = r8.i(r9)     // Catch:{ all -> 0x00dd }
            if (r9 != 0) goto L_0x00e0
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00dd }
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ all -> 0x00dd }
            goto L_0x00e0
        L_0x00dd:
            r0 = move-exception
            goto L_0x0186
        L_0x00e0:
            com.transsion.lib_web.download_render.data.PageData r8 = r8.g(r9)     // Catch:{ all -> 0x00dd }
            com.transsion.lib_web.download_render.init.FileInfo r10 = new com.transsion.lib_web.download_render.init.FileInfo     // Catch:{ all -> 0x00dd }
            if (r8 == 0) goto L_0x00f5
            java.lang.Long r11 = r8.getUsedTime()     // Catch:{ all -> 0x00dd }
            if (r11 == 0) goto L_0x00f5
            long r11 = r11.longValue()     // Catch:{ all -> 0x00dd }
            r20 = r11
            goto L_0x00f7
        L_0x00f5:
            r20 = r4
        L_0x00f7:
            if (r8 == 0) goto L_0x0106
            java.lang.Long r8 = r8.getUpgradeTime()     // Catch:{ all -> 0x00dd }
            if (r8 == 0) goto L_0x0106
            long r11 = r8.longValue()     // Catch:{ all -> 0x00dd }
            r22 = r11
            goto L_0x0108
        L_0x0106:
            r22 = r4
        L_0x0108:
            java.lang.String r7 = r7.getAbsolutePath()     // Catch:{ all -> 0x00dd }
            kotlin.jvm.internal.Intrinsics.g(r7, r0)     // Catch:{ all -> 0x00dd }
            r16 = r10
            r17 = r9
            r24 = r7
            r16.<init>(r17, r18, r20, r22, r24)     // Catch:{ all -> 0x00dd }
            r6.put(r9, r10)     // Catch:{ all -> 0x00dd }
            goto L_0x00ab
        L_0x011c:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch:{ all -> 0x00dd }
            r0.<init>()     // Catch:{ all -> 0x00dd }
            com.transsion.lib_web.download_render.c r2 = com.transsion.lib_web.download_render.c.f55124a     // Catch:{ all -> 0x00dd }
            com.transsion.lib_web.download_render.data.PageListData r2 = r2.l()     // Catch:{ all -> 0x00dd }
            if (r2 == 0) goto L_0x012f
            java.util.List r2 = r2.getH5Pages()     // Catch:{ all -> 0x00dd }
            if (r2 != 0) goto L_0x0133
        L_0x012f:
            java.util.List r2 = kotlin.collections.CollectionsKt.l()     // Catch:{ all -> 0x00dd }
        L_0x0133:
            java.util.Set r3 = r6.entrySet()     // Catch:{ all -> 0x00dd }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x00dd }
        L_0x013b:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x00dd }
            if (r4 == 0) goto L_0x017f
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x00dd }
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch:{ all -> 0x00dd }
            r5 = r2
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch:{ all -> 0x00dd }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x00dd }
            r6 = 0
        L_0x014f:
            boolean r7 = r5.hasNext()     // Catch:{ all -> 0x00dd }
            if (r7 == 0) goto L_0x0171
            java.lang.Object r7 = r5.next()     // Catch:{ all -> 0x00dd }
            com.transsion.lib_web.download_render.data.PageData r7 = (com.transsion.lib_web.download_render.data.PageData) r7     // Catch:{ all -> 0x00dd }
            java.lang.String r7 = r7.getUrl()     // Catch:{ all -> 0x00dd }
            java.lang.Object r8 = r4.getValue()     // Catch:{ all -> 0x00dd }
            com.transsion.lib_web.download_render.init.FileInfo r8 = (com.transsion.lib_web.download_render.init.FileInfo) r8     // Catch:{ all -> 0x00dd }
            java.lang.String r8 = r8.getUrl()     // Catch:{ all -> 0x00dd }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)     // Catch:{ all -> 0x00dd }
            if (r7 == 0) goto L_0x014f
            r6 = 1
            goto L_0x014f
        L_0x0171:
            if (r6 != 0) goto L_0x013b
            java.lang.Object r5 = r4.getKey()     // Catch:{ all -> 0x00dd }
            java.lang.Object r4 = r4.getValue()     // Catch:{ all -> 0x00dd }
            r0.put(r5, r4)     // Catch:{ all -> 0x00dd }
            goto L_0x013b
        L_0x017f:
            r1.a(r0)     // Catch:{ all -> 0x00dd }
            r1.d(r0)     // Catch:{ all -> 0x00dd }
            goto L_0x019e
        L_0x0186:
            gm.i r2 = gm.i.f61582a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "<DiskSpaceCheckTask> fail:"
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "DR_"
            r2.b(r3, r0)
        L_0x019e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.init.a.invoke():void");
    }
}
