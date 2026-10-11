/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.transsion.postdetail.util.VideoSaver$saveVideoToGallery$1;
import java.io.InputStream;
import java.net.URL;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

public final class VideoSaver {
    public static final VideoSaver a;

    static {
        VideoSaver videoSaver;
        a = videoSaver = new VideoSaver();
    }

    private VideoSaver() {
    }

    /*
     * Exception decompiling
     */
    private final Object a(Context var1_1, InputStream var2_3, String var3_5, Continuation var4_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
    private final Object b(Context var1_1, InputStream var2_3, String var3_5, Continuation var4_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object c(Context var1_1, String var2_3, String var3_4, Continuation var4_5) {
        block10: {
            block11: {
                var5_6 = var4_5 instanceof VideoSaver$saveVideoToGallery$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (VideoSaver$saveVideoToGallery$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new VideoSaver$saveVideoToGallery$1(this, (Continuation)var4_5);
                }
                var4_5 = var6_7.result;
                var10_11 = IntrinsicsKt.f();
                var8_9 = var6_7.label;
                var9_10 = 2;
                var11_12 = 1;
                if (var8_9 == 0) break block11;
                if (var8_9 == var11_12) ** GOTO lbl-1000
                if (var8_9 != var9_10) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var4_5);
                    return (Uri)var4_5;
                }
                catch (Exception var1_2) {
                    break block10;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var4_5);
                    return (Uri)var4_5;
                }
            }
            ResultKt.b(var4_5);
            {
                var4_5 = new URL((String)var2_3);
                var2_3 = FirebasePerfUrlConnection.openStream((URL)var4_5);
                var4_5 = "openStream(...)";
                Intrinsics.g(var2_3, (String)var4_5);
                var12_13 = Build.VERSION.SDK_INT;
                var8_9 = 29;
                if (var12_13 >= var8_9) {
                    var6_7.label = var11_12;
                    var4_5 = this.b((Context)var1_1, (InputStream)var2_3, var3_4, var6_7);
                    if (var4_5 != var10_11) return (Uri)var4_5;
                    return var10_11;
                }
            }
            {
                var6_7.label = var9_10;
                var4_5 = this.a((Context)var1_1, (InputStream)var2_3, var3_4, var6_7);
                if (var4_5 != var10_11) return (Uri)var4_5;
                return var10_11;
            }
        }
        var1_2.printStackTrace();
        return null;
    }
}

