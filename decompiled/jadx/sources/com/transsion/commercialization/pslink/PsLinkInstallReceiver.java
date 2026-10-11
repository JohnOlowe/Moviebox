package com.transsion.commercialization.pslink;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.report.l;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/transsion/commercialization/pslink/PsLinkInstallReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "action", "e", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "b", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PsLinkInstallReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final b f53012a = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static PsLinkInstallReceiver f53013b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final LinkedHashMap f53014c = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final a f53015d = new a();

    /* compiled from: source */
    public static final class a implements l.a {
        a() {
        }

        public void onBackgroundStatusChange(boolean z10) {
            if (!z10) {
                PsLinkInstallReceiver.f53012a.c();
            }
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void c() {
            if (!PsLinkInstallReceiver.f53014c.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(PsLinkInstallReceiver.f53014c);
                PsLinkInstallReceiver.f53014c.clear();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    Pair pair = (Pair) entry.getValue();
                    String str2 = (String) pair.component2();
                    a aVar = a.f53021a;
                    aVar.a("PsLinkInstallReceiver --> replayPending() --> pkg=" + str + " action=" + ((String) pair.component1()));
                    for (b a11 : PsLinkServiceHelper.f53016a.i()) {
                        a11.a(str2, "", (PalmStoreDownLoadTaskInfo) null, str);
                    }
                }
            }
        }

        public final void b() {
            if (PsLinkInstallReceiver.f53013b == null) {
                PsLinkInstallReceiver.f53013b = new PsLinkInstallReceiver();
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            if (Build.VERSION.SDK_INT >= 33) {
                Intent unused = Utils.a().registerReceiver(PsLinkInstallReceiver.f53013b, intentFilter, 2);
            } else {
                Utils.a().registerReceiver(PsLinkInstallReceiver.f53013b, intentFilter);
            }
            l.f1671a.g(PsLinkInstallReceiver.f53015d);
            a.f53021a.a("PsLinkInstallReceiver --> registerInstallReceiver() --> success");
        }

        public final void d() {
            if (PsLinkInstallReceiver.f53013b != null) {
                Utils.a().unregisterReceiver(PsLinkInstallReceiver.f53013b);
                PsLinkInstallReceiver.f53013b = null;
                PsLinkInstallReceiver.f53014c.clear();
                l.f1671a.u(PsLinkInstallReceiver.f53015d);
                a.f53021a.a("PsLinkInstallReceiver --> unregisterInstallReceiver() --> success");
            }
        }

        private b() {
        }
    }

    private final String e(Intent intent, String str) {
        String str2;
        Uri data = intent.getData();
        if (data != null) {
            str2 = data.getSchemeSpecificPart();
        } else {
            str2 = null;
        }
        a aVar = a.f53021a;
        aVar.a("PsLinkInstallReceiver --> onReceive() --> packageName = " + str2 + " -- action = " + str);
        return str2;
    }

    public void onReceive(Context context, Intent intent) {
        String e11;
        Intrinsics.h(intent, "intent");
        String action = intent.getAction();
        if (action != null && (e11 = e(intent, action)) != null) {
            String str = "installApp";
            if (l.f1671a.q()) {
                if (Intrinsics.c("android.intent.action.PACKAGE_REMOVED", action)) {
                    str = "removedApp";
                }
                LinkedHashMap linkedHashMap = f53014c;
                linkedHashMap.put(e11, new Pair(action, str));
                a aVar = a.f53021a;
                int size = linkedHashMap.size();
                aVar.a("PsLinkInstallReceiver --> cacheEvent() --> pkg=" + e11 + " action=" + action + " (pending count=" + size + ")");
            } else if (Intrinsics.c("android.intent.action.PACKAGE_REPLACED", action) || Intrinsics.c("android.intent.action.PACKAGE_ADDED", action)) {
                for (b a11 : PsLinkServiceHelper.f53016a.i()) {
                    a11.a(str, "", (PalmStoreDownLoadTaskInfo) null, e11);
                }
            } else if (Intrinsics.c("android.intent.action.PACKAGE_REMOVED", action)) {
                for (b a12 : PsLinkServiceHelper.f53016a.i()) {
                    a12.a("removedApp", "", (PalmStoreDownLoadTaskInfo) null, e11);
                }
            }
        }
    }
}
