/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.NetworkUtils$NetworkType;
import java.util.concurrent.atomic.AtomicBoolean;

public class NetworkUtils {
    private static AtomicBoolean isNetworkAvailable;

    static {
        AtomicBoolean atomicBoolean;
        isNetworkAvailable = atomicBoolean = new AtomicBoolean();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean checkNetworkState() {
        boolean bl;
        Object object;
        boolean bl2;
        block12: {
            block11: {
                bl2 = false;
                try {
                    object = ContextUtils.getContext();
                }
                catch (Exception exception) {
                    return bl2;
                }
                object = ((Context)object).getApplicationContext();
                if (object != null) break block11;
                return false;
            }
            object = ContextUtils.getContext();
            object = ((Context)object).getApplicationContext();
            String string2 = "connectivity";
            object = ((Context)object).getSystemService(string2);
            object = (ConnectivityManager)object;
            if (object != null) break block12;
            return false;
        }
        try {
            object = ((ConnectivityManager)object).getActiveNetworkInfo();
        }
        catch (Exception exception) {
            bl = false;
            object = null;
        }
        if (object == null) return bl2;
        bl = ((NetworkInfo)object).isAvailable();
        if (!bl) return bl2;
        return true;
    }

    /*
     * Exception decompiling
     */
    public static NetworkUtils$NetworkType getNetworkType(Context var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [4 : 68->76)] java.lang.Exception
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

    public static boolean isNetworkAvailable() {
        boolean bl;
        Object object = ContextUtils.getContext();
        String string2 = "connectivity";
        if ((object = ((ConnectivityManager)((Context)object).getSystemService(string2)).getActiveNetworkInfo()) != null && (bl = ((NetworkInfo)object).isConnected())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }
}

