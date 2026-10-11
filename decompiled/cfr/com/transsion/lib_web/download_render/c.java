/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.transsion.lib_web.download_render.b;
import com.transsion.lib_web.download_render.data.FileData;
import com.transsion.lib_web.download_render.data.FileOperateStatus;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.utils.e;
import gm.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lh.a;
import lh.a$a;

public final class c {
    public static final c a;
    private static final Lazy b;
    private static final AtomicBoolean c;
    private static final PageListData d;

    static {
        Object object = new c();
        a = object;
        object = new b();
        b = LazyKt.b((Function0)object);
        c = object = new AtomicBoolean(false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        d = object = new PageListData(null, arrayList, hashMap, 1, null);
    }

    private c() {
    }

    public static /* synthetic */ MMKV a() {
        return com.transsion.lib_web.download_render.c.m();
    }

    private final MMKV j() {
        Object object = b.getValue();
        Intrinsics.g(object, "getValue(...)");
        return (MMKV)object;
    }

    private static final MMKV m() {
        return MMKV.I("web_file_download_with_render_page_list_data");
    }

    private final void n(PageData pageData) {
        String string2 = pageData.getUrl();
        if (string2 != null) {
            Map map2 = d.getLocalH5Pages();
            map2.put(string2, pageData);
        }
    }

    /*
     * Exception decompiling
     */
    private final PageData q(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 10[TRYBLOCK] [12 : 182->185)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(String string2, String string3, FileData fileData) {
        Throwable throwable2;
        Object object;
        block5: {
            Object object2;
            Object object3;
            String string4;
            StringBuilder stringBuilder;
            PageListData pageListData;
            String string5;
            Object object4;
            block4: {
                object4 = string2;
                string5 = string3;
                Object object5 = fileData;
                Intrinsics.h(string2, "url");
                Intrinsics.h(string3, "version");
                object = "fileData";
                Intrinsics.h(fileData, (String)object);
                try {
                    PageData pageData;
                    pageListData = d;
                    object = pageListData.getLocalH5Pages();
                    boolean bl = object.containsKey(string2);
                    if (bl) break block4;
                    Map map2 = pageListData.getLocalH5Pages();
                    int n8 = 508;
                    stringBuilder = null;
                    string4 = null;
                    object = pageData;
                    object3 = string2;
                    object2 = string3;
                    object5 = map2;
                    map2 = null;
                    pageData = new PageData(string2, string3, null, null, null, null, null, null, null, n8, null);
                    object5.put(string2, pageData);
                }
                catch (Throwable throwable2) {
                    break block5;
                }
            }
            if ((object = fileData.getFileUrl()) == null) return;
            object3 = pageListData.getLocalH5Pages();
            object3 = object3.get(object4);
            if ((object3 = (PageData)object3) != null) {
                ((PageData)object3).setVersionCode(string5);
                object3 = ((PageData)object3).getLocalFileMap();
                object2 = fileData;
                object3.put(object, fileData);
            } else {
                object2 = fileData;
            }
            object3 = lh.a.a;
            object4 = ((a$a)object3).a((String)object4);
            stringBuilder = new StringBuilder();
            string4 = "web_file_download_with_render_page_data_";
            stringBuilder.append(string4);
            stringBuilder.append((String)object4);
            object4 = stringBuilder.toString();
            object4 = MMKV.I((String)object4);
            object = ((a$a)object3).a((String)object);
            object3 = new Gson();
            object3 = ((Gson)object3).toJson(object2);
            ((MMKV)object4).putString((String)object, (String)object3);
            return;
        }
        object = i.a;
        CharSequence charSequence = new StringBuilder();
        String string6 = "<addLocalFile> fail: ";
        charSequence.append(string6);
        charSequence.append(throwable2);
        String string7 = charSequence.toString();
        charSequence = "DR_FileDownloadDataManager";
        ((i)object).b((String)charSequence, string7);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(String object, String object2) {
        Throwable throwable2;
        Object object3;
        block3: {
            block2: {
                Intrinsics.h(object, "url");
                object3 = "fileUrl";
                Intrinsics.h(object2, (String)object3);
                try {
                    object3 = d;
                    object3 = ((PageListData)object3).getLocalH5Pages();
                    object3 = object3.get(object);
                    object3 = (PageData)object3;
                    if (object3 == null || (object3 = ((PageData)object3).getLocalFileMap()) == null) break block2;
                    object3 = object3.remove(object2);
                    object3 = (FileData)object3;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object3 = lh.a.a;
            object = ((a$a)object3).a((String)object);
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "web_file_download_with_render_page_data_";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            object = MMKV.I((String)object);
            object2 = ((a$a)object3).a((String)object2);
            ((MMKV)object).remove((String)object2);
            return;
        }
        object2 = i.a;
        object3 = new StringBuilder();
        String string3 = "<deleteLocalFile> fail: ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(throwable2);
        String string4 = ((StringBuilder)object3).toString();
        object3 = "DR_FileDownloadDataManager";
        ((i)object2).b((String)object3, string4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(String string2) {
        Throwable throwable2;
        String string3;
        String string4;
        block4: {
            File file;
            CharSequence charSequence;
            Object object;
            Object object2;
            Object object3;
            int n8;
            block3: {
                string4 = "<deleteLocalPageData> url:";
                string3 = "DR_FileDownloadDataManager";
                if (string2 == null) return;
                n8 = string2.length();
                if (n8 == 0) {
                    return;
                }
                try {
                    object3 = d;
                    object3 = ((PageListData)object3).getLocalH5Pages();
                    object3.remove(string2);
                    object3 = lh.a.a;
                    object3 = ((a$a)object3).a(string2);
                    object2 = new StringBuilder();
                    object = "web_file_download_with_render_page_data_";
                    ((StringBuilder)object2).append((String)object);
                    ((StringBuilder)object2).append((String)object3);
                    object3 = ((StringBuilder)object2).toString();
                    object2 = MMKV.I((String)object3);
                    ((MMKV)object2).clearAll();
                    object2 = MMKV.A();
                    object = new File((String)object2, (String)object3);
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object3);
                    object3 = ".crc";
                    ((StringBuilder)charSequence).append((String)object3);
                    object3 = ((StringBuilder)charSequence).toString();
                    file = new File((String)object2, (String)object3);
                    n8 = ((File)object).exists() ? 1 : 0;
                    if (n8 == 0) break block3;
                    object3 = i.a;
                    object2 = ((File)object).getAbsolutePath();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append(string4);
                    ((StringBuilder)charSequence).append(string2);
                    String string5 = ", targetFile:";
                    ((StringBuilder)charSequence).append(string5);
                    ((StringBuilder)charSequence).append((String)object2);
                    object2 = ((StringBuilder)charSequence).toString();
                    ((i)object3).f(string3, (String)object2);
                    ((File)object).delete();
                }
                catch (Throwable throwable2) {
                    break block4;
                }
            }
            if ((n8 = (int)(file.exists() ? 1 : 0)) == 0) return;
            object3 = i.a;
            object2 = file.getAbsolutePath();
            object = new StringBuilder();
            ((StringBuilder)object).append(string4);
            ((StringBuilder)object).append(string2);
            charSequence = ", targetCRCFile:";
            ((StringBuilder)object).append((String)charSequence);
            ((StringBuilder)object).append((String)object2);
            object2 = ((StringBuilder)object).toString();
            ((i)object3).f(string3, (String)object2);
            file.delete();
            return;
        }
        i i8 = i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append(string2);
        stringBuilder.append(", fail: ");
        stringBuilder.append(throwable2);
        string2 = stringBuilder.toString();
        i8.b(string3, string2);
    }

    public final FileData e(FileData fileData) {
        boolean bl;
        Intrinsics.h(fileData, "remoteFileData");
        Object object = fileData.getFileUrl();
        String string2 = fileData.getMd5();
        Iterator iterator = ((Iterable)d.getLocalH5Pages().values()).iterator();
        while (bl = iterator.hasNext()) {
            boolean bl2;
            Iterator iterator2 = ((PageData)iterator.next()).getLocalFileMap().entrySet().iterator();
            while (bl2 = iterator2.hasNext()) {
                Object object2 = iterator2.next();
                Object object3 = (String)object2.getKey();
                object2 = (FileData)object2.getValue();
                boolean bl3 = Intrinsics.c(object, object3);
                if (!bl3) continue;
                String string3 = ((FileData)object2).getFileLocalPath$lib_web_release();
                if (string3 == null) {
                    string3 = "";
                }
                if (!(bl3 = ((File)(object3 = new File(string3))).exists()) || !(bl3 = Intrinsics.c(string2, object3 = ((FileData)object2).getMd5()))) continue;
                object = ((FileData)object2).getFileLocalPath$lib_web_release();
                fileData.setFileCopyOriginLocalPath$lib_web_release((String)object);
                object = FileOperateStatus.COPY;
                fileData.setFileOperateStatus$lib_web_release((FileOperateStatus)((Object)object));
                return fileData;
            }
        }
        return null;
    }

    public final FileData f(String string2) {
        boolean bl;
        Intrinsics.h(string2, "fileUrl");
        Iterator iterator = d.getLocalH5Pages().entrySet().iterator();
        Object var3_3 = null;
        while (bl = iterator.hasNext()) {
            PageData pageData = (PageData)iterator.next().getValue();
            Map map2 = pageData.getLocalFileMap();
            boolean bl2 = map2.containsKey(string2);
            if (!bl2) continue;
            var3_3 = pageData.getLocalFileMap().get(string2);
        }
        return var3_3;
    }

    public final PageData g(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            return (PageData)d.getLocalH5Pages().get(string2);
        }
        return null;
    }

    public final PageData h(String string2) {
        int n8;
        Object object = null;
        if (string2 != null && (n8 = string2.length()) != 0) {
            Object object2;
            block3: {
                boolean bl;
                string2 = e.a.a(string2);
                Iterator iterator = ((Iterable)d.getLocalH5Pages().entrySet()).iterator();
                while (bl = iterator.hasNext()) {
                    object2 = iterator.next();
                    Object object3 = object2;
                    object3 = (String)((Map.Entry)object2).getKey();
                    e e9 = e.a;
                    boolean bl2 = Intrinsics.c(object3 = e9.a((String)object3), string2);
                    if (!bl2) continue;
                    break block3;
                }
                bl = false;
                object2 = null;
            }
            object2 = (Map.Entry)object2;
            if (object2 != null) {
                string2 = object2.getValue();
                object = string2;
                object = (PageData)((Object)string2);
            }
        }
        return object;
    }

    public final String i(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            CharSequence charSequence = new StringBuilder();
            String string2 = "web_file_download_with_render_page_data_";
            charSequence.append(string2);
            charSequence.append((String)object);
            object = MMKV.I(charSequence.toString());
            charSequence = "pageUrl";
            boolean bl = ((MMKV)object).c((String)charSequence);
            if (bl) {
                return ((MMKV)object).getString((String)charSequence, "");
            }
        }
        return null;
    }

    public final String k() {
        return this.j().getString("pageListVersion", null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final PageListData l() {
        block8: {
            int n8;
            PageListData pageListData;
            Object object;
            boolean bl;
            Object object2;
            Object object3;
            int n9;
            Object object4;
            Object object5;
            block10: {
                Throwable throwable2;
                block9: {
                    object5 = "pageListVersion";
                    try {
                        boolean bl2;
                        object4 = d;
                        object4 = object4.getH5Pages();
                        object4 = (Collection)object4;
                        if (object4 != null && !(bl2 = object4.isEmpty())) break block8;
                    }
                    catch (Throwable throwable2) {
                        break block9;
                    }
                    object4 = this.j();
                    object4 = object4.a();
                    n9 = 0;
                    Object var5_8 = null;
                    if (object4 == null) {
                        object4 = new String[]{};
                    }
                    object3 = new ArrayList();
                    int n10 = 5;
                    object2 = null;
                    bl = false;
                    object = null;
                    pageListData = new PageListData(null, (List)object3, null, n10, null);
                    n8 = ((String[])object4).length;
                    break block10;
                }
                i i8 = i.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("<getRemotePageListData> fail: ");
                stringBuilder.append(throwable2);
                String string2 = stringBuilder.toString();
                i8.b("DR_FileDownloadDataManager", string2);
                return null;
            }
            while (n9 < n8) {
                object2 = object4[n9];
                object3 = a;
                object = super.j();
                bl = ((MMKV)object).c((String)object2);
                if (bl) {
                    bl = Intrinsics.c(object2, object5);
                    if (bl) {
                        object2 = super.j();
                        object2 = ((MMKV)object2).getString((String)object5, null);
                        pageListData.setVersion((String)object2);
                    } else {
                        object3 = super.j();
                        object = "";
                        object2 = ((MMKV)object3).getString((String)object2, (String)object);
                        object3 = PageData.class;
                        object2 = o.d((String)object2, object3);
                        object2 = (PageData)object2;
                        object3 = pageListData.getH5Pages();
                        if (object3 != null) {
                            Intrinsics.e(object2);
                            object3.add(object2);
                        }
                    }
                }
                ++n9;
            }
            object5 = d;
            object4 = pageListData.getH5Pages();
            ((PageListData)object5).setH5Pages((List)object4);
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void o(PageData object) {
        Object object2;
        boolean bl;
        int n8;
        int n9;
        Object object3;
        Object object4;
        block12: {
            block10: {
                block11: {
                    object4 = "pageData";
                    Intrinsics.h(object, (String)object4);
                    try {
                        object4 = ((PageData)object).getUrl();
                        if (object4 == null) {
                            return;
                        }
                        object3 = d;
                        object3 = ((PageListData)object3).getH5Pages();
                        n9 = -1;
                        if (object3 == null) break block10;
                        object3 = object3.iterator();
                        n8 = 0;
                        break block11;
                    }
                    catch (Throwable throwable) {}
                    object4 = i.a;
                    CharSequence charSequence = new StringBuilder();
                    String string2 = "<setRemotePageData> fail: ";
                    charSequence.append(string2);
                    charSequence.append(throwable);
                    String string3 = charSequence.toString();
                    charSequence = "DR_FileDownloadDataManager";
                    ((i)object4).b((String)charSequence, string3);
                    return;
                }
                while (bl = object3.hasNext()) {
                    object2 = object3.next();
                    object2 = (PageData)object2;
                    bl = Intrinsics.c(object2 = ((PageData)object2).getUrl(), object4);
                    if (!bl) {
                        ++n8;
                        continue;
                    }
                    break block12;
                }
            }
            n8 = n9;
        }
        if (n8 == n9) {
            object = this.j();
            object3 = lh.a.a;
            object4 = ((a$a)object3).a((String)object4);
            ((MMKV)object).remove((String)object4);
            return;
        }
        object3 = d;
        Object object5 = ((PageListData)object3).getH5Pages();
        bl = false;
        object2 = null;
        if (object5 != null) {
            object5 = object5.get(n8);
            object5 = (PageData)object5;
        } else {
            n9 = 0;
            object5 = null;
        }
        if (object5 != null) {
            object2 = ((PageData)object5).getVersionCode();
        }
        if ((n9 = (int)(Intrinsics.c(object2, object5 = ((PageData)object).getVersionCode()) ? 1 : 0)) == 0) return;
        if ((object3 = ((PageListData)object3).getH5Pages()) != null) {
            object3.add(n8, object);
        }
        object3 = this.j();
        object5 = lh.a.a;
        object4 = ((a$a)object5).a((String)object4);
        object = o.j(object);
        ((MMKV)object3).putString((String)object4, (String)object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void p(PageListData iterator) {
        boolean bl;
        Object object;
        PageListData pageListData;
        Object object2;
        int n8;
        Object object3;
        block10: {
            object3 = "pageListData";
            Intrinsics.h(iterator, (String)object3);
            try {
                object3 = this.j();
                object3 = ((MMKV)object3).a();
                n8 = 0;
                object2 = null;
                if (object3 != null) break block10;
                object3 = new String[]{};
                break block10;
            }
            catch (Throwable throwable) {}
            object3 = i.a;
            CharSequence charSequence = new StringBuilder();
            String string2 = "<setRemotePageListData> fail: ";
            charSequence.append(string2);
            charSequence.append(throwable);
            String string3 = charSequence.toString();
            charSequence = "DR_FileDownloadDataManager";
            ((i)object3).b((String)charSequence, string3);
            return;
        }
        Object object4 = new ArrayList();
        int n9 = 5;
        boolean bl2 = false;
        Object object5 = null;
        boolean bl3 = false;
        Object object6 = null;
        Object object7 = pageListData;
        pageListData = new PageListData(null, (List)object4, null, n9, null);
        int n10 = ((String[])object3).length;
        while (true) {
            object5 = "pageListVersion";
            if (n8 >= n10) break;
            object4 = object3[n8];
            object6 = a;
            object = ((c)object6).j();
            n9 = ((MMKV)object).c((String)object4) ? 1 : 0;
            if (n9 != 0 && !(bl2 = Intrinsics.c(object4, object5))) {
                object5 = ((c)object6).j();
                object6 = "";
                object5 = ((MMKV)object5).getString((String)object4, (String)object6);
                object4 = PageData.class;
                object5 = o.d((String)object5, object4);
                object5 = (PageData)object5;
                object4 = pageListData.getH5Pages();
                if (object4 != null) {
                    Intrinsics.e(object5);
                    object4.add(object5);
                }
            }
            ++n8;
        }
        object3 = ((PageListData)((Object)iterator)).getH5Pages();
        if (object3 != null) {
            object3 = (Iterable)object3;
            object3 = object3.iterator();
            block3: while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                boolean bl4;
                object2 = object3.next();
                object2 = (PageData)object2;
                object7 = pageListData.getH5Pages();
                if (object7 == null) continue;
                object7 = (Iterable)object7;
                object7 = object7.iterator();
                while (bl4 = object7.hasNext()) {
                    object4 = object7.next();
                    object4 = (PageData)object4;
                    object6 = ((PageData)object2).getUrl();
                    bl3 = Intrinsics.c(object6, object = ((PageData)object4).getUrl());
                    if (!bl3 || !(bl3 = Intrinsics.c(object6 = ((PageData)object2).getVersionCode(), object = ((PageData)object4).getVersionCode()))) continue;
                    object7 = ((PageData)object4).getFiles();
                    ((PageData)object2).setFiles((List)object7);
                    continue block3;
                }
            }
        }
        object3 = d;
        object2 = ((PageListData)((Object)iterator)).getH5Pages();
        ((PageListData)object3).setH5Pages((List)object2);
        object3 = this.j();
        ((MMKV)object3).clearAll();
        object3 = this.j();
        object2 = ((PageListData)((Object)iterator)).getVersion();
        ((MMKV)object3).putString((String)object5, (String)object2);
        iterator = ((PageListData)((Object)iterator)).getH5Pages();
        if (iterator == null) return;
        iterator = (Iterable)((Object)iterator);
        iterator = iterator.iterator();
        while (bl = iterator.hasNext()) {
            object3 = iterator.next();
            object2 = ((PageData)(object3 = (PageData)object3)).getUrl();
            if (object2 == null) continue;
            object7 = a;
            object7 = super.j();
            object5 = lh.a.a;
            object2 = ((a$a)object5).a((String)object2);
            object3 = o.j(object3);
            ((MMKV)object7).putString((String)object2, (String)object3);
        }
    }

    public final void r() {
        Iterator iterator = c;
        boolean bl = false;
        Object object = null;
        boolean bl2 = true;
        boolean bl3 = ((AtomicBoolean)((Object)iterator)).compareAndSet(false, bl2);
        if (bl3) {
            object = ((Context)Utils.a()).getFilesDir();
            Object object2 = "DownloadRender";
            iterator = new Iterator((File)object, (String)object2);
            iterator = ((File)((Object)iterator)).getAbsolutePath();
            object = com.transsion.lib_web.download_render.utils.c.a;
            Intrinsics.e(iterator);
            iterator = ((Iterable)((com.transsion.lib_web.download_render.utils.c)object).c((String)((Object)iterator))).iterator();
            while (bl = iterator.hasNext()) {
                object = (File)iterator.next();
                object2 = a;
                object = ((File)object).getName();
                String string2 = "getName(...)";
                Intrinsics.g(object, string2);
                super.q((String)object);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void s(String object, boolean bl) {
        Throwable throwable2;
        Object object2;
        block3: {
            Object object3;
            block2: {
                object2 = "url";
                Intrinsics.h(object, (String)object2);
                try {
                    object2 = d;
                    object2 = ((PageListData)object2).getLocalH5Pages();
                    object2 = object2.get(object);
                    object2 = (PageData)object2;
                    if (object2 == null) break block2;
                    object3 = bl;
                    ((PageData)object2).setDownloadStatus((Boolean)object3);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object2 = lh.a.a;
            object = ((a$a)object2).a((String)object);
            object2 = new StringBuilder();
            object3 = "web_file_download_with_render_page_data_";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            object = MMKV.I((String)object);
            object2 = "pageDownloadStatus";
            ((MMKV)object).putBoolean((String)object2, bl);
            return;
        }
        i i8 = i.a;
        object2 = new StringBuilder();
        String string2 = "<updateLocalPageDownloadStatus> fail: ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(throwable2);
        String string3 = ((StringBuilder)object2).toString();
        object2 = "DR_FileDownloadDataManager";
        i8.b((String)object2, string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void t(String object) {
        Throwable throwable2;
        Object object2;
        block3: {
            Object object3;
            Object object4;
            long l8;
            block2: {
                object2 = "url";
                Intrinsics.h(object, (String)object2);
                try {
                    l8 = System.currentTimeMillis();
                    object4 = d;
                    object4 = ((PageListData)object4).getLocalH5Pages();
                    object4 = object4.get(object);
                    object4 = (PageData)object4;
                    if (object4 == null) break block2;
                    object3 = l8;
                    ((PageData)object4).setUpgradeTime((Long)object3);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object4 = lh.a.a;
            object = ((a$a)object4).a((String)object);
            object4 = new StringBuilder();
            object3 = "web_file_download_with_render_page_data_";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append((String)object);
            object = ((StringBuilder)object4).toString();
            object = MMKV.I((String)object);
            object4 = "pageUpgradeTime";
            ((MMKV)object).putLong((String)object4, l8);
            return;
        }
        object2 = i.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "<updateLocalPageUpgradeTime> fail: ";
        charSequence.append(string2);
        charSequence.append(throwable2);
        String string3 = charSequence.toString();
        charSequence = "DR_FileDownloadDataManager";
        ((i)object2).b((String)charSequence, string3);
    }

    public final void u(String string2) {
        Object object = "url";
        Intrinsics.h(string2, (String)object);
        object = lh.a.a;
        object = ((a$a)object).a(string2);
        CharSequence charSequence = new StringBuilder();
        String string3 = "web_file_download_with_render_page_data_";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)object);
        object = ((StringBuilder)charSequence).toString();
        object = MMKV.I((String)object);
        charSequence = "pageUrl";
        try {
            ((MMKV)object).putString((String)charSequence, string2);
        }
        catch (Throwable throwable) {
            object = i.a;
            charSequence = new StringBuilder();
            string3 = "<updateLocalPageUrl> fail: ";
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append(throwable);
            String string4 = ((StringBuilder)charSequence).toString();
            charSequence = "DR_FileDownloadDataManager";
            ((i)object).b((String)charSequence, string4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void v(String object) {
        Throwable throwable2;
        Object object2;
        block3: {
            Object object3;
            Object object4;
            long l8;
            block2: {
                object2 = "url";
                Intrinsics.h(object, (String)object2);
                try {
                    l8 = System.currentTimeMillis();
                    object4 = d;
                    object4 = ((PageListData)object4).getLocalH5Pages();
                    object4 = object4.get(object);
                    object4 = (PageData)object4;
                    if (object4 == null) break block2;
                    object3 = l8;
                    ((PageData)object4).setUsedTime((Long)object3);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object4 = lh.a.a;
            object = ((a$a)object4).a((String)object);
            object4 = new StringBuilder();
            object3 = "web_file_download_with_render_page_data_";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append((String)object);
            object = ((StringBuilder)object4).toString();
            object = MMKV.I((String)object);
            object4 = "pageUsedTime";
            ((MMKV)object).putLong((String)object4, l8);
            return;
        }
        object2 = i.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "<updateLocalPageUsedTime> fail: ";
        charSequence.append(string2);
        charSequence.append(throwable2);
        String string3 = charSequence.toString();
        charSequence = "DR_FileDownloadDataManager";
        ((i)object2).b((String)charSequence, string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void w(String object, String object2) {
        Throwable throwable2;
        Object object3;
        block3: {
            block2: {
                Intrinsics.h(object, "url");
                object3 = "versionCode";
                Intrinsics.h(object2, (String)object3);
                try {
                    object3 = d;
                    object3 = ((PageListData)object3).getLocalH5Pages();
                    object3 = object3.get(object);
                    object3 = (PageData)object3;
                    if (object3 == null) break block2;
                    ((PageData)object3).setVersionCode((String)object2);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object3 = lh.a.a;
            object = ((a$a)object3).a((String)object);
            object3 = new StringBuilder();
            String string2 = "web_file_download_with_render_page_data_";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            object = MMKV.I((String)object);
            object3 = "pageVersion";
            ((MMKV)object).putString((String)object3, (String)object2);
            return;
        }
        object2 = i.a;
        object3 = new StringBuilder();
        String string3 = "<updateLocalPageVersion> fail: ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(throwable2);
        String string4 = ((StringBuilder)object3).toString();
        object3 = "DR_FileDownloadDataManager";
        ((i)object2).b((String)object3, string4);
    }
}

