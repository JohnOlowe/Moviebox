/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import com.blankj.utilcode.util.o;
import com.google.gson.reflect.TypeToken;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$1;
import com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1$callBackCommon$info$1;
import com.transsion.commercialization.pslink.b;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import ky.a$a;

public final class PsLinkServiceHelper$register$1$1
extends a$a {
    PsLinkServiceHelper$register$1$1() {
    }

    public void N0(String string2, String string3) {
        boolean bl;
        long l8;
        Object object;
        Object object2;
        Iterator iterator;
        Object object3;
        block11: {
            block10: {
                Intrinsics.h(string2, "callBackName");
                object3 = "param";
                Intrinsics.h(string3, (String)object3);
                int n8 = string2.hashCode();
                iterator = "onProgress";
                object2 = null;
                switch (n8) {
                    default: {
                        break block10;
                    }
                    case 1768875308: {
                        n8 = string2.equals(iterator) ? 1 : 0;
                        if (n8 != 0) break;
                        break block10;
                    }
                    case 1098563625: {
                        object3 = "removeTask";
                        n8 = string2.equals(object3) ? 1 : 0;
                        if (n8 == 0) break block10;
                        object3 = new PsLinkServiceHelper$register$1$1$callBackCommon$info$1();
                        object3 = ((TypeToken)object3).getType();
                        object3 = ((PalmStoreDownLoadTaskInfo)o.e(string3, (Type)object3)).getPkgName();
                        break block11;
                    }
                    case 975459573: {
                        object3 = "onAction";
                        n8 = string2.equals(object3) ? 1 : 0;
                        if (n8 != 0) break;
                        break block10;
                    }
                    case -1148589626: {
                        object3 = "addTask";
                        n8 = string2.equals(object3) ? 1 : 0;
                        if (n8 == 0) break block10;
                    }
                }
                object3 = new PsLinkServiceHelper$register$1$1$callBackCommon$1();
                object3 = ((TypeToken)object3).getType();
                object = object3 = o.e(string3, (Type)object3);
                object = (PalmStoreDownLoadTaskInfo)object3;
                if (object != null) {
                    object2 = ((PalmStoreDownLoadTaskInfo)object).getPkgName();
                }
                String string4 = object2;
                object2 = object3;
                object3 = string4;
                break block11;
            }
            object3 = "";
        }
        int n9 = Intrinsics.c(string2, iterator);
        if (n9 != 0) {
            l8 = System.currentTimeMillis();
            long l9 = PsLinkServiceHelper.b();
            long l10 = (l8 -= l9) - (l9 = 1000L);
            n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n9 < 0) {
                return;
            }
        }
        iterator = PsLinkServiceHelper.a;
        l8 = System.currentTimeMillis();
        PsLinkServiceHelper.e(l8);
        iterator = PsLinkServiceHelper.c().iterator();
        while (bl = iterator.hasNext()) {
            object = (b)iterator.next();
            Object object4 = object2;
            object4 = (PalmStoreDownLoadTaskInfo)object2;
            object.a(string2, string3, (PalmStoreDownLoadTaskInfo)object4, (String)object3);
        }
    }
}

