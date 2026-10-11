/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.transsion.baselib.report.l;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver$a;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver$b;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.pslink.b;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkInstallReceiver
extends BroadcastReceiver {
    public static final PsLinkInstallReceiver$b a;
    private static PsLinkInstallReceiver b;
    private static final LinkedHashMap c;
    private static final PsLinkInstallReceiver$a d;

    static {
        Object object = new PsLinkInstallReceiver$b(null);
        a = object;
        object = new LinkedHashMap();
        c = object;
        d = object = new PsLinkInstallReceiver$a();
    }

    public static final /* synthetic */ PsLinkInstallReceiver$a a() {
        return d;
    }

    public static final /* synthetic */ PsLinkInstallReceiver b() {
        return b;
    }

    public static final /* synthetic */ LinkedHashMap c() {
        return c;
    }

    public static final /* synthetic */ void d(PsLinkInstallReceiver psLinkInstallReceiver) {
        b = psLinkInstallReceiver;
    }

    private final String e(Intent object, String string2) {
        object = (object = ((Intent)object).getData()) != null ? ((Uri)object).getSchemeSpecificPart() : null;
        a a9 = com.transsion.commercialization.pslink.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PsLinkInstallReceiver --> onReceive() --> packageName = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" -- action = ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        a9.a(string2);
        return object;
    }

    public void onReceive(Context object, Intent object2) {
        block7: {
            boolean bl;
            String string2;
            Object object3;
            Object object4;
            block6: {
                boolean bl2;
                boolean bl3;
                Intrinsics.h(object2, "intent");
                object = ((Intent)object2).getAction();
                if (object == null) {
                    return;
                }
                if ((object2 = this.e((Intent)object2, (String)object)) == null) {
                    return;
                }
                object4 = l.a;
                boolean n8 = ((l)object4).q();
                object3 = "installApp";
                Object object5 = "removedApp";
                String string3 = "android.intent.action.PACKAGE_REMOVED";
                if (n8) {
                    boolean bl4 = Intrinsics.c(string3, object);
                    if (bl4) {
                        object3 = object5;
                    }
                    object4 = c;
                    object5 = new Pair(object, object3);
                    object4.put(object2, object5);
                    object3 = com.transsion.commercialization.pslink.a.a;
                    int n9 = ((AbstractMap)object4).size();
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append("PsLinkInstallReceiver --> cacheEvent() --> pkg=");
                    ((StringBuilder)object5).append((String)object2);
                    ((StringBuilder)object5).append(" action=");
                    ((StringBuilder)object5).append((String)object);
                    ((StringBuilder)object5).append(" (pending count=");
                    ((StringBuilder)object5).append(n9);
                    ((StringBuilder)object5).append(")");
                    object = ((StringBuilder)object5).toString();
                    ((a)object3).a((String)object);
                    return;
                }
                object4 = "android.intent.action.PACKAGE_REPLACED";
                boolean bl5 = Intrinsics.c(object4, object);
                string2 = "";
                if (bl5 || (bl3 = Intrinsics.c(object4 = "android.intent.action.PACKAGE_ADDED", object))) break block6;
                boolean bl6 = Intrinsics.c(string3, object);
                if (!bl6) break block7;
                object = PsLinkServiceHelper.a.i().iterator();
                while (bl2 = object.hasNext()) {
                    object4 = (b)object.next();
                    object4.a((String)object5, string2, null, (String)object2);
                }
                break block7;
            }
            object = PsLinkServiceHelper.a.i().iterator();
            while (bl = object.hasNext()) {
                object4 = (b)object.next();
                object4.a((String)object3, string2, null, (String)object2);
            }
        }
    }
}

