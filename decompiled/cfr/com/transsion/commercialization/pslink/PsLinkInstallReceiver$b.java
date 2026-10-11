/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.report.l;
import com.transsion.baselib.report.l$a;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.pslink.b;
import com.transsion.commercialization.pslink.c;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PsLinkInstallReceiver$b {
    private PsLinkInstallReceiver$b() {
    }

    public /* synthetic */ PsLinkInstallReceiver$b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ void a(PsLinkInstallReceiver$b psLinkInstallReceiver$b) {
        psLinkInstallReceiver$b.c();
    }

    private final void c() {
        boolean bl;
        LinkedHashMap linkedHashMap = PsLinkInstallReceiver.c();
        boolean bl2 = ((AbstractMap)linkedHashMap).isEmpty();
        if (bl2) {
            return;
        }
        Object object = PsLinkInstallReceiver.c();
        linkedHashMap = new LinkedHashMap(object);
        object = PsLinkInstallReceiver.c();
        ((LinkedHashMap)object).clear();
        linkedHashMap = linkedHashMap.entrySet().iterator();
        while (bl = linkedHashMap.hasNext()) {
            boolean bl3;
            object = (Map.Entry)linkedHashMap.next();
            String string2 = (String)object.getKey();
            object = (Pair)object.getValue();
            Object object2 = (String)((Pair)object).component1();
            object = (String)((Pair)object).component2();
            Object object3 = a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("PsLinkInstallReceiver --> replayPending() --> pkg=");
            charSequence.append(string2);
            String string3 = " action=";
            charSequence.append(string3);
            charSequence.append((String)object2);
            object2 = charSequence.toString();
            ((a)object3).a((String)object2);
            object2 = PsLinkServiceHelper.a.i().iterator();
            while (bl3 = object2.hasNext()) {
                object3 = (b)object2.next();
                charSequence = "";
                string3 = null;
                object3.a((String)object, (String)charSequence, null, string2);
            }
        }
    }

    public final void b() {
        Object object = PsLinkInstallReceiver.b();
        if (object == null) {
            object = new PsLinkInstallReceiver();
            PsLinkInstallReceiver.d((PsLinkInstallReceiver)object);
        }
        object = new IntentFilter();
        ((IntentFilter)object).addAction("android.intent.action.PACKAGE_ADDED");
        ((IntentFilter)object).addAction("android.intent.action.PACKAGE_REPLACED");
        ((IntentFilter)object).addAction("android.intent.action.PACKAGE_REMOVED");
        Object object2 = "package";
        ((IntentFilter)object).addDataScheme((String)object2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 >= n9) {
            object2 = Utils.a();
            PsLinkInstallReceiver psLinkInstallReceiver = PsLinkInstallReceiver.b();
            int n10 = 2;
            c.a((Application)object2, psLinkInstallReceiver, (IntentFilter)object, n10);
        } else {
            object2 = Utils.a();
            PsLinkInstallReceiver psLinkInstallReceiver = PsLinkInstallReceiver.b();
            ((Context)object2).registerReceiver(psLinkInstallReceiver, (IntentFilter)object);
        }
        object = l.a;
        object2 = PsLinkInstallReceiver.a();
        ((l)object).g((l$a)object2);
        a.a.a("PsLinkInstallReceiver --> registerInstallReceiver() --> success");
    }

    public final void d() {
        Object object = PsLinkInstallReceiver.b();
        if (object != null) {
            object = Utils.a();
            Object object2 = PsLinkInstallReceiver.b();
            ((Context)object).unregisterReceiver((BroadcastReceiver)object2);
            PsLinkInstallReceiver.d(null);
            PsLinkInstallReceiver.c().clear();
            object = l.a;
            object2 = PsLinkInstallReceiver.a();
            ((l)object).u((l$a)object2);
            object = a.a;
            object2 = "PsLinkInstallReceiver --> unregisterInstallReceiver() --> success";
            ((a)object).a((String)object2);
        }
    }
}

