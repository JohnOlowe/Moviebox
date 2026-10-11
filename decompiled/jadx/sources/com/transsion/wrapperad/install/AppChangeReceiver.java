package com.transsion.wrapperad.install;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.transsion.wrapperad.install.open.ChangeType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/transsion/wrapperad/install/AppChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "", "c", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "packageName", "Lcom/transsion/wrapperad/install/open/ChangeType;", "changeType", "", "b", "(Landroid/content/Context;Ljava/lang/String;Lcom/transsion/wrapperad/install/open/ChangeType;)V", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AppChangeReceiver extends BroadcastReceiver {
    private final void b(Context context, String str, ChangeType changeType) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AppChangeReceiver$doWork$1(context, str, changeType, this, (Continuation<? super AppChangeReceiver$doWork$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String c() {
        String simpleName = AppChangeReceiver.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public void onReceive(Context context, Intent intent) {
        Uri data;
        String schemeSpecificPart;
        ChangeType changeType;
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        String action = intent.getAction();
        if (action != null && (data = intent.getData()) != null && (schemeSpecificPart = data.getSchemeSpecificPart()) != null) {
            if (Intrinsics.c(schemeSpecificPart, context.getPackageName())) {
                a aVar = a.f70280a;
                aVar.a("AppChangeReceiver --> " + schemeSpecificPart + " -- " + action + " 事件被忽略");
                return;
            }
            a aVar2 = a.f70280a;
            aVar2.a("AppChangeReceiver --> " + schemeSpecificPart + " -- " + action + " 事件被捕获");
            int hashCode = action.hashCode();
            if (hashCode != -810471698) {
                if (hashCode != 525384130) {
                    if (hashCode == 1544582882 && action.equals("android.intent.action.PACKAGE_ADDED") && !intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                        changeType = ChangeType.INSTALLED;
                    } else {
                        return;
                    }
                } else if (action.equals("android.intent.action.PACKAGE_REMOVED") && !intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                    changeType = ChangeType.UNINSTALLED;
                } else {
                    return;
                }
            } else if (action.equals("android.intent.action.PACKAGE_REPLACED")) {
                changeType = ChangeType.UPDATED;
            } else {
                return;
            }
            b(context, schemeSpecificPart, changeType);
        }
    }
}
