/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data.anateh;

import android.content.Context;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.Track;
import com.transsion.athena.data.anateh.aethna$athena;
import com.transsion.athena.data.anateh.anehat;
import com.transsion.athena.data.anateh.anehat$athena;
import com.transsion.athena.data.anateh.enatha;
import com.transsion.athena.hatnea.taaneh;
import com.transsion.athena.taaneh.athena;
import com.transsion.ga.anateh;
import com.transsion.ga.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class aethna {
    private static volatile aethna a;
    private Context b;
    private anehat c;
    private String d;

    private aethna(Context object) {
        this.b = object;
        anehat anehat2 = anehat.a((Context)object);
        this.c = anehat2;
        object = ((Context)object).getFilesDir();
        object = ((File)object).getPath();
        try {
            this.d = object;
        }
        catch (Exception exception) {
            com.transsion.athena.taaneh.aethna.a(exception);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static aethna a(Context context) {
        Object object = a;
        if (object != null) return a;
        object = aethna.class;
        synchronized (object) {
            try {
                aethna aethna2 = a;
                if (aethna2 != null) return a;
                a = aethna2 = new aethna(context);
                return a;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public int a(int n8, enatha enatha2) {
        anehat anehat2;
        try {
            anehat2 = this.c;
        }
        catch (anateh anateh2) {
            i.a().c(anateh2);
            return -1;
        }
        anehat$athena anehat$athena = anehat$athena.a;
        return anehat2.a(anehat$athena, n8, enatha2);
    }

    public int a(Track track) {
        anehat anehat2;
        int n8;
        int n9;
        int n10 = track.getTrackFlag();
        if (n10 != (n9 = 1) && (n10 = track.getTrackFlag()) != (n8 = 2)) {
            n9 = 0;
        }
        try {
            anehat2 = this.c;
        }
        catch (anateh anateh2) {
            n10 = anateh.a;
            i.a().c(anateh2);
            return 0;
        }
        anehat$athena anehat$athena = anehat$athena.a;
        return anehat2.a(anehat$athena, track, n9);
    }

    public int a(ArrayList arrayList, enatha enatha2) {
        anehat anehat2;
        try {
            anehat2 = this.c;
        }
        catch (anateh anateh2) {
            i.a().c(anateh2);
            return 0;
        }
        anehat$athena anehat$athena = anehat$athena.a;
        return anehat2.b(anehat$athena, arrayList, enatha2);
    }

    /*
     * Exception decompiling
     */
    public com.transsion.athena.data.anehat a(long var1_1, long var3_2, String var5_3, int var6_4, int var7_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6 : 42->45)] java.lang.Throwable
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
    public void a() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                try {
                    Object object = this.c;
                    ((anehat)object).a();
                    try {
                        object = this.b;
                        CharSequence charSequence = new StringBuilder();
                        String string2 = this.d;
                        ((StringBuilder)charSequence).append(string2);
                        string2 = File.separator;
                        ((StringBuilder)charSequence).append(string2);
                        String string3 = ehanat.k;
                        ((StringBuilder)charSequence).append(string3);
                        charSequence = ((StringBuilder)charSequence).toString();
                        athena.a((Context)object, (String)charSequence);
                        object = this.b;
                        charSequence = new StringBuilder();
                        string3 = this.d;
                        ((StringBuilder)charSequence).append(string3);
                        ((StringBuilder)charSequence).append(string2);
                        string2 = ehanat.l;
                        ((StringBuilder)charSequence).append(string2);
                        charSequence = ((StringBuilder)charSequence).toString();
                        athena.a((Context)object, (String)charSequence);
                    }
                    catch (Exception exception) {
                        String string4 = Log.getStackTraceString(exception);
                        com.transsion.athena.taaneh.aethna.b(string4);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(long var1_1, aethna$athena var3_2) {
        synchronized (this) {
            block9: {
                try {
                    var4_3 = new Iterator<E>();
                    var5_4 = this.d;
                    var4_3.append((String)var5_4);
                    var5_4 = File.separator;
                    var4_3.append((String)var5_4);
                    var5_4 = ehanat.k;
                    var4_3.append((String)var5_4);
                    var4_3 = var4_3.toString();
                    var5_4 = new File((String)var4_3);
                    var6_5 = var5_4.exists();
                    if (!var6_5) break block9;
                    var4_3 = athena.a((String)var4_3, var1_1);
                    var4_3 = var4_3.iterator();
                }
                catch (Throwable var11_12) {}
                throw var11_12;
                while (var6_5 = var4_3.hasNext()) {
                    block10: {
                        var5_4 = var4_3.next();
                        var7_6 = (var5_4 = (File)var5_4).getName();
                        var9_8 = var7_6.contains((CharSequence)(var8_7 = "upload"));
                        if (var9_8) break block10;
                        var7_6 = var5_4.getName();
                        var8_7 = "f_";
                        var9_8 = var7_6.startsWith((String)var8_7);
                        var8_7 = null;
                        if (!var9_8 && !(var9_8 = (var7_6 = var5_4.getName()).startsWith((String)(var10_9 = "r_")))) ** GOTO lbl-1000
                        var10_9 = new StringBuilder();
                        var12_10 = var5_4.getPath();
                        var10_9.append(var12_10);
                        var12_10 = "upload";
                        var10_9.append(var12_10);
                        var13_11 = System.currentTimeMillis();
                        var10_9.append(var13_11);
                        var10_9 = var10_9.toString();
                        var7_6 = new File((String)var10_9);
                        var6_5 = var5_4.renameTo((File)var7_6);
                        if (!var6_5) lbl-1000:
                        // 2 sources

                        {
                            var6_5 = false;
                            var5_4 = null;
                        } else {
                            var5_4 = var7_6;
                        }
                    }
                    if (var5_4 == null) continue;
                    var8_7 = com.transsion.athena.aethna.athena.c();
                    var8_7 = var8_7.a(var1_1);
                    var7_6 = new taaneh(var1_1, (File)var5_4, (com.transsion.athena.config.data.model.aethna)var8_7);
                    var3_2.a((com.transsion.athena.hatnea.anateh)var7_6);
                }
            }
            var11_13 /* !! */  = new StringBuilder();
            var15_16 = this.d;
            var11_13 /* !! */ .append((String)var15_16);
            var15_16 = File.separator;
            var11_13 /* !! */ .append((String)var15_16);
            var15_16 = ehanat.l;
            var11_13 /* !! */ .append((String)var15_16);
            var11_13 /* !! */  = var11_13 /* !! */ .toString();
            var15_16 = new File((String)var11_13 /* !! */ );
            var16_17 = var15_16.exists();
            if (var16_17) {
                try {
                    var15_16 = this.b;
                    athena.a((Context)var15_16, (String)var11_13 /* !! */ );
                }
                catch (Exception var11_14) {
                    var11_15 = Log.getStackTraceString(var11_14);
                    com.transsion.athena.taaneh.aethna.b(var11_15);
                }
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.transsion.athena.config.data.model.athena athena2, boolean bl) {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                try {
                    try {
                        anehat anehat2 = this.c;
                        anehat$athena anehat$athena = anehat$athena.d;
                        anehat2.a(anehat$athena, athena2, bl);
                    }
                    catch (anateh anateh2) {
                        bl = anateh.a;
                        i i8 = i.a();
                        i8.c(anateh2);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                return;
            }
            throw throwable2;
        }
    }

    public void a(AppIdData appIdData) {
        Object object = this.c;
        anehat$athena anehat$athena = anehat$athena.d;
        try {
            ((anehat)object).a(anehat$athena, appIdData);
        }
        catch (anateh anateh2) {
            object = i.a();
            ((i)object).c(anateh2);
        }
    }

    public void a(enatha enatha2) {
        Object object = this.c;
        try {
            ((anehat)object).a(enatha2);
        }
        catch (anateh anateh2) {
            object = i.a();
            ((i)object).c(anateh2);
        }
    }

    /*
     * Exception decompiling
     */
    public void a(String var1_1, long var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6 : 30->33)] java.lang.Throwable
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
     * Exception decompiling
     */
    public void a(List var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6 : 25->28)] java.lang.Throwable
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
    public void a(List list2, int n8) {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                try {
                    try {
                        anehat anehat2 = this.c;
                        anehat$athena anehat$athena = anehat$athena.d;
                        anehat2.a(anehat$athena, list2, n8);
                    }
                    catch (anateh anateh2) {
                        n8 = anateh.a;
                        i i8 = i.a();
                        i8.c(anateh2);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Exception decompiling
     */
    public void a(List var1_1, long var2_4, String var4_5, enatha var5_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6 : 34->37)] java.lang.Throwable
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
     * Exception decompiling
     */
    public void a(List var1_1, String var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6 : 28->31)] java.lang.Throwable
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
    public void a(List list2, boolean bl, enatha enatha2) {
        synchronized (this) {
            Object object;
            Object object2;
            if (bl) {
                boolean bl2;
                block11: {
                    try {
                        object2 = new StringBuilder();
                        object = this.d;
                        ((StringBuilder)object2).append((String)object);
                        object = File.separator;
                        ((StringBuilder)object2).append((String)object);
                        object = ehanat.k;
                        ((StringBuilder)object2).append((String)object);
                        object2 = ((StringBuilder)object2).toString();
                        object = new File((String)object2);
                        bl2 = ((File)object).exists();
                        if (!bl2) break block11;
                        object2 = athena.a((String)object2);
                        object2 = object2.iterator();
                    }
                    catch (Throwable throwable) {}
                    throw throwable;
                    while (bl2 = object2.hasNext()) {
                        String string2;
                        Object object3;
                        object = object2.next();
                        String string3 = ((File)(object = (File)object)).getName();
                        int n8 = string3.startsWith((String)(object3 = "f_"));
                        if (n8 == 0 && (n8 = (int)(string3.startsWith((String)(object3 = "r_")) ? 1 : 0)) == 0) {
                            object3 = this.b;
                            bl2 = athena.b((Context)object3, (File)object);
                            object3 = new StringBuilder();
                            string2 = "cleanupEvents deleteFile ";
                            ((StringBuilder)object3).append(string2);
                            ((StringBuilder)object3).append(string3);
                            string3 = " ";
                            ((StringBuilder)object3).append(string3);
                            ((StringBuilder)object3).append(bl2);
                            object = ((StringBuilder)object3).toString();
                            com.transsion.athena.taaneh.aethna.a((String)object);
                            continue;
                        }
                        n8 = 45;
                        n8 = string3.indexOf(n8);
                        int n9 = 2;
                        object3 = string3.substring(n9, n8);
                        long l8 = Long.parseLong((String)object3);
                        n8 = list2.contains(object3 = Long.valueOf(l8)) ? 1 : 0;
                        if (n8 == 0) continue;
                        object3 = this.b;
                        bl2 = athena.b((Context)object3, (File)object);
                        object3 = new StringBuilder();
                        string2 = "cleanupEvents deleteFile ";
                        ((StringBuilder)object3).append(string2);
                        ((StringBuilder)object3).append(string3);
                        string3 = " ";
                        ((StringBuilder)object3).append(string3);
                        ((StringBuilder)object3).append(bl2);
                        object = ((StringBuilder)object3).toString();
                        com.transsion.athena.taaneh.aethna.a((String)object);
                    }
                }
                object2 = new StringBuilder();
                object = this.d;
                ((StringBuilder)object2).append((String)object);
                object = File.separator;
                ((StringBuilder)object2).append((String)object);
                object = ehanat.l;
                ((StringBuilder)object2).append((String)object);
                object2 = ((StringBuilder)object2).toString();
                object = new File((String)object2);
                bl2 = ((File)object).exists();
                if (bl2) {
                    try {
                        object = this.b;
                        athena.a((Context)object, (String)object2);
                    }
                    catch (Exception exception) {
                        object2 = Log.getStackTraceString(exception);
                        com.transsion.athena.taaneh.aethna.b((String)object2);
                    }
                }
            }
            try {
                object2 = this.c;
                object = anehat$athena.a;
                ((anehat)object2).a((anehat$athena)((Object)object), list2, enatha2);
            }
            catch (anateh anateh2) {
                bl = anateh.a;
                object2 = i.a();
                ((i)object2).c(anateh2);
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public boolean a(int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6 : 29->32)] java.lang.Throwable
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

    public void b() {
        this.c.a(true);
    }

    public List c() {
        anehat anehat2;
        try {
            anehat2 = this.c;
        }
        catch (anateh anateh2) {
            i.a().c(anateh2);
            return null;
        }
        anehat$athena anehat$athena = anehat$athena.d;
        return anehat2.a(anehat$athena);
    }
}

