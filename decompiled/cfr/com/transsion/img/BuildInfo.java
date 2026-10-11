/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.img;

import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class BuildInfo {
    public static final BuildInfo a;
    private static boolean b;

    static {
        BuildInfo buildInfo;
        a = buildInfo = new BuildInfo();
    }

    private BuildInfo() {
    }

    private final native String nGetBuildTag();

    private final native void nInit(String var1);

    public final String a() {
        boolean bl = b;
        String string2 = "";
        if (!bl) {
            return string2;
        }
        try {
            String string3 = this.nGetBuildTag();
            if (string3 != null) {
                string2 = string3;
            }
        }
        catch (Throwable throwable) {
            a$a a$a = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("getBuildTag fail e:");
            charSequence.append(throwable);
            String string4 = charSequence.toString();
            int n8 = 4;
            charSequence = "BuildInfo";
            a$a.l(a$a, (String)charSequence, string4, false, n8, null);
        }
        return string2;
    }

    public final void b(String string2) {
        Object object = "apkPath";
        Intrinsics.h(string2, (String)object);
        object = lg.a.a;
        String string3 = "BuildInfo";
        Object object2 = new StringBuilder();
        String string4 = "init apkPath:";
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append(string2);
        string4 = ((StringBuilder)object2).toString();
        int n8 = 4;
        int n9 = 0;
        object2 = object;
        a$a.f((a$a)object, string3, string4, false, n8, null);
        object2 = "img_utils";
        System.loadLibrary((String)object2);
        this.nInit(string2);
        string3 = "BuildInfo";
        string4 = "init success";
        n8 = 4;
        n9 = 0;
        object2 = object;
        a$a.f((a$a)object, string3, string4, false, n8, null);
        boolean bl = true;
        try {
            b = bl;
        }
        catch (Throwable throwable) {
            object = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("init fail e:");
            ((StringBuilder)object2).append(throwable);
            string3 = ((StringBuilder)object2).toString();
            n9 = 4;
            n8 = 0;
            object2 = "BuildInfo";
            string4 = null;
            a$a.l((a$a)object, (String)object2, string3, false, n9, null);
        }
    }
}

