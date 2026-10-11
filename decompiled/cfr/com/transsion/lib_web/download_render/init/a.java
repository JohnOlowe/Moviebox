/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.init;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.transsion.lib_web.download_render.c;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.data.config.ConfigData;
import com.transsion.lib_web.download_render.init.FileInfo;
import com.transsion.lib_web.download_render.init.a$a;
import com.transsion.mb.config.manager.ConfigBean;
import gm.i;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import sm.f;
import sm.f$a;

public final class a
implements com.transsion.lib_web.download_render.init.c {
    public static final a$a a;
    private static long b;
    private static long c;
    private static long d;

    static {
        long l8;
        a$a a$a;
        a = a$a = new a$a(null);
        b = 0x6400000L;
        c = l8 = 2592000000L;
        d = l8;
    }

    private final void a(Map map2) {
        Object object;
        boolean bl;
        long l8 = System.currentTimeMillis();
        Object object2 = map2.entrySet().iterator();
        long l9 = 0L;
        String string2 = null;
        FileInfo fileInfo = null;
        while (bl = object2.hasNext()) {
            Map.Entry entry = object2.next();
            long l10 = ((FileInfo)entry.getValue()).getSize();
            l9 += l10;
            FileInfo fileInfo2 = (FileInfo)entry.getValue();
            l10 = fileInfo2.getUsedTime();
            long l11 = l8 - l10;
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 <= 0) continue;
            object = (FileInfo)entry.getValue();
            l8 = ((FileInfo)object).getUsedTime();
            fileInfo = entry.getValue();
        }
        l8 = b;
        long l13 = l9 - l8;
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 > 0) {
            object = i.a;
            Object object3 = (fileInfo = (FileInfo)fileInfo) != null ? fileInfo.getUrl() : null;
            object2 = new StringBuilder();
            String string3 = "<cacheSizeCheck> deleteFile url: ";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append((String)object3);
            object3 = ((StringBuilder)object2).toString();
            object2 = "DR_";
            ((i)object).a((String)object2, (String)object3);
            object = "";
            if (fileInfo == null || (object3 = fileInfo.getUrl()) == null) {
                object3 = object;
            }
            if (fileInfo != null && (string3 = fileInfo.getPath()) != null) {
                object = string3;
            }
            object2 = new File((String)object);
            this.b((String)object3, (File)object2);
            object = com.transsion.lib_web.download_render.c.a;
            object3 = fileInfo != null ? fileInfo.getUrl() : null;
            ((c)object).d((String)object3);
            if (fileInfo != null) {
                string2 = fileInfo.getUrl();
            }
            object = TypeIntrinsics.d(map2);
            object.remove(string2);
            this.a(map2);
        }
    }

    private final void b(String string2, File file) {
        boolean bl = file.exists();
        if (!bl) {
            return;
        }
        File[] fileArray = file.listFiles();
        if (fileArray != null) {
            for (File file2 : fileArray) {
                boolean bl2 = file2.isDirectory();
                if (bl2) {
                    Intrinsics.e(file2);
                    this.b(string2, file2);
                    file2.delete();
                    continue;
                }
                Object object = file2.getAbsolutePath();
                file2.delete();
                Intrinsics.e(object);
                int n8 = 6;
                int n9 = 0;
                String string3 = "https:";
                String string4 = null;
                String string5 = null;
                int n10 = StringsKt.o0((CharSequence)object, string3, 0, false, n8, null);
                int n11 = -1;
                if (n10 == n11) continue;
                n11 = ((String)object).length();
                string3 = ((String)object).substring(n10, n11);
                Intrinsics.g(string3, "substring(...)");
                n9 = 4;
                string4 = "https:/";
                string5 = "https://";
                n8 = 0;
                String string6 = StringsKt.Q(string3, string4, string5, false, n9, null);
                object = com.transsion.lib_web.download_render.c.a;
                ((c)object).c(string2, string6);
            }
        }
        file.delete();
    }

    private final long c(File fileArray) {
        int n8 = fileArray.exists();
        long l8 = 0L;
        if (n8 == 0) {
            return l8;
        }
        if ((fileArray = fileArray.listFiles()) != null) {
            for (File file : fileArray) {
                long l9;
                boolean bl = file.isDirectory();
                if (bl) {
                    Intrinsics.e(file);
                    l9 = this.c(file);
                } else {
                    l9 = file.length();
                }
                l8 += l9;
            }
        }
        return l8;
    }

    private final void d(Map object) {
        boolean bl;
        object = object.entrySet().iterator();
        while (bl = object.hasNext()) {
            Object object2 = (Map.Entry)object.next();
            long l8 = System.currentTimeMillis();
            Object object3 = (FileInfo)object2.getValue();
            long l9 = ((FileInfo)object3).getUsedTime();
            long l10 = (l8 -= l9) - (l9 = c);
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 <= 0) continue;
            l8 = System.currentTimeMillis();
            object3 = (FileInfo)object2.getValue();
            l9 = ((FileInfo)object3).getUpgradeTime();
            long l12 = (l8 -= l9) - (l9 = d);
            l11 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l11 <= 0) continue;
            Object object4 = i.a;
            Object object5 = ((FileInfo)object2.getValue()).getUrl();
            object3 = new StringBuilder();
            String string2 = "<validTimeCheck> deleteFile url: ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append((String)object5);
            object5 = ((StringBuilder)object3).toString();
            ((i)object4).a("DR_", (String)object5);
            object4 = ((FileInfo)object2.getValue()).getUrl();
            object3 = ((FileInfo)object2.getValue()).getPath();
            object5 = new File((String)object3);
            this.b((String)object4, (File)object5);
            object4 = com.transsion.lib_web.download_render.c.a;
            object2 = ((FileInfo)object2.getValue()).getUrl();
            ((c)object4).d((String)object2);
            object.remove();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void invoke() {
        Object object;
        boolean bl;
        Object object2;
        Object object3;
        Object object4;
        long l8;
        Object object5;
        Iterator iterator;
        LinkedHashMap linkedHashMap;
        a a9;
        block14: {
            a9 = this;
            linkedHashMap = "getAbsolutePath(...)";
            iterator = "DownloadRender";
            object5 = null;
            l8 = 0L;
            try {
                block16: {
                    block15: {
                        object4 = f.c;
                        object4 = ((f$a)object4).a();
                        object3 = "dr_config";
                        int n8 = 2;
                        object2 = null;
                        object4 = f.d((f)object4, (String)object3, false, n8, null);
                        if (object4 == null || (object4 = ((ConfigBean)object4).getValue()) == null) break block15;
                        bl = StringsKt.q0(object4);
                        if (!bl) {
                            object2 = object4;
                        }
                        if (object2 != null) break block16;
                    }
                    object2 = "{}";
                }
                object4 = ConfigData.class;
                object4 = o.d((String)object2, object4);
                object4 = (ConfigData)object4;
                long l9 = ((ConfigData)object4).getMaxCacheSize();
                b = l9 = RangesKt.g(l9, l8);
                l9 = ((ConfigData)object4).getMaxUsedTime();
                c = l9 = RangesKt.g(l9, l8);
                long l10 = ((ConfigData)object4).getMaxUpgradeTime();
                d = l10 = RangesKt.g(l10, l8);
                object4 = i.a;
                object3 = "DR_Config";
                long l11 = b;
                long l12 = c;
                long l13 = d;
                object = new StringBuilder();
                object5 = "config:";
                ((StringBuilder)object).append((String)object5);
                ((StringBuilder)object).append((String)object2);
                object5 = ", maxCacheSize:";
                ((StringBuilder)object).append((String)object5);
                ((StringBuilder)object).append(l11);
                object5 = ", maxUsedTime:";
                ((StringBuilder)object).append((String)object5);
                ((StringBuilder)object).append(l12);
                object5 = ", maxUpgradeTime:";
                ((StringBuilder)object).append((String)object5);
                ((StringBuilder)object).append(l13);
                object5 = ((StringBuilder)object).toString();
                ((i)object4).a((String)object3, (String)object5);
            }
            catch (Throwable throwable) {}
            try {
                object5 = com.transsion.lib_web.download_render.utils.c.a;
                object3 = Utils.a();
                object3 = ((Context)object3).getFilesDir();
                object4 = new File((File)object3, (String)((Object)iterator));
                object4 = ((File)object4).getAbsolutePath();
                Intrinsics.g(object4, (String)((Object)linkedHashMap));
                object5 = ((com.transsion.lib_web.download_render.utils.c)object5).c((String)object4);
                object4 = new LinkedHashMap();
                object5 = (Iterable)object5;
                object5 = object5.iterator();
                break block14;
            }
            catch (Throwable throwable) {}
            iterator = i.a;
            object5 = new StringBuilder();
            String string2 = "<DiskSpaceCheckTask> fail:";
            ((StringBuilder)object5).append(string2);
            ((StringBuilder)object5).append(throwable);
            String string3 = ((StringBuilder)object5).toString();
            object5 = "DR_";
            ((i)((Object)iterator)).b((String)object5, string3);
            return;
        }
        while (bl = object5.hasNext()) {
            long l14;
            Long l15;
            object3 = object5.next();
            object3 = (File)object3;
            object2 = Utils.a();
            object2 = ((Context)object2).getFilesDir();
            object = new File((File)object2, (String)((Object)iterator));
            long l16 = a9.c((File)object);
            object = com.transsion.lib_web.download_render.c.a;
            object2 = ((File)object3).getName();
            if ((object2 = ((c)object).i((String)object2)) == null) {
                long l17 = System.currentTimeMillis();
                object2 = String.valueOf(l17);
            }
            long l18 = (object = ((c)object).g((String)object2)) != null && (l15 = ((PageData)object).getUsedTime()) != null ? (l14 = l15.longValue()) : l8;
            long l19 = object != null && (object = ((PageData)object).getUpgradeTime()) != null ? (l14 = ((Long)object).longValue()) : l8;
            object3 = ((File)object3).getAbsolutePath();
            Intrinsics.g(object3, linkedHashMap);
            FileInfo fileInfo = new FileInfo((String)object2, l16, l18, l19, (String)object3);
            object4.put(object2, fileInfo);
        }
        linkedHashMap = new LinkedHashMap();
        iterator = com.transsion.lib_web.download_render.c.a;
        if ((iterator = ((c)((Object)iterator)).l()) == null || (iterator = ((PageListData)((Object)iterator)).getH5Pages()) == null) {
            iterator = CollectionsKt.l();
        }
        object5 = object4.entrySet();
        object5 = object5.iterator();
        while (true) {
            boolean bl2;
            if (!(bl2 = object5.hasNext())) {
                a9.a(linkedHashMap);
                a9.d(linkedHashMap);
                return;
            }
            Object object6 = object5.next();
            object6 = (Map.Entry)object6;
            Iterator<Object> iterator2 = iterator;
            iterator2 = (Iterable)((Object)iterator);
            iterator2 = iterator2.iterator();
            boolean bl3 = false;
            object4 = null;
            while (bl = iterator2.hasNext()) {
                object3 = iterator2.next();
                object3 = (PageData)object3;
                object3 = ((PageData)object3).getUrl();
                object = object6.getValue();
                object = (FileInfo)object;
                bl = Intrinsics.c(object3, object = ((FileInfo)object).getUrl());
                if (!bl) continue;
                bl3 = true;
            }
            if (bl3) continue;
            iterator2 = object6.getKey();
            object6 = object6.getValue();
            linkedHashMap.put(iterator2, object6);
        }
    }
}

