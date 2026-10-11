/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.shorttv_pugc.base.activity.BaseCommonActivity$a;
import com.transsion.shorttv_pugc.base.activity.e;
import g4.a;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import nh.n;
import nh.n$a;

public abstract class BaseCommonActivity
extends AppCompatActivity
implements n {
    public static final BaseCommonActivity$a b;
    public a a;

    static {
        BaseCommonActivity$a baseCommonActivity$a;
        b = baseCommonActivity$a = new BaseCommonActivity$a(null);
    }

    public void finish() {
        String string2;
        Intent intent = this.getIntent();
        boolean bl = intent.getBooleanExtra(string2 = "show_enter_home", false);
        if (bl) {
            this.finishAffinity();
        }
        super.finish();
    }

    public final a getMViewBinding() {
        a a9 = this.a;
        if (a9 != null) {
            return a9;
        }
        Intrinsics.z("mViewBinding");
        return null;
    }

    public String getPageName() {
        return "";
    }

    public abstract a getViewBinding();

    /*
     * Exception decompiling
     */
    public final void intercept(Context var1_1, Bundle var2_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [5 : 88->92)] java.lang.Throwable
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

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
    }

    protected void onCreate(Bundle object) {
        this.intercept(this, (Bundle)object);
        super.onCreate((Bundle)object);
        boolean bl = this.isMonitorNetworkState();
        if (bl) {
            object = m.a;
            ((m)object).l(this);
        }
        object = this.getViewBinding();
        this.setMViewBinding((a)object);
        this.setView();
    }

    protected void onDestroy() {
        super.onDestroy();
        boolean bl = this.isMonitorNetworkState();
        if (bl) {
            m m8 = m.a;
            m8.m(this);
        }
        e.b(null, this, 1, null);
    }

    public void onDisconnected() {
    }

    protected void onPause() {
        super.onPause();
        e.d(null, this, 1, null);
    }

    protected void onResume() {
        super.onResume();
        e.f(null, this, 1, null);
    }

    public final void setMViewBinding(a a9) {
        Intrinsics.h(a9, "<set-?>");
        this.a = a9;
    }

    protected abstract void setView();
}

