package com.transsion.push.feature.toolbar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.transsion.baselib.report.l;
import com.transsion.push.utils.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/transsion/push/feature/toolbar/NotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "push_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NotificationReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final a f59709a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context) {
            Intrinsics.h(context, "context");
            a.C0299a.f(lg.a.f27369a, "NotificationReceiver", "NotificationReceiver register", false, 4, (Object) null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24) {
                intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            }
            if (i11 >= 33) {
                Intent unused = context.registerReceiver(new NotificationReceiver(), intentFilter, 2);
            } else {
                context.registerReceiver(new NotificationReceiver(), intentFilter);
            }
        }

        private a() {
        }
    }

    public void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        a.C0299a aVar = lg.a.f27369a;
        String str3 = null;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        aVar.c("NotificationReceiver", "onReceiver， context:" + context + " action " + str, true);
        if (context != null) {
            l lVar = l.f1671a;
            if (intent != null) {
                str2 = intent.getAction();
            } else {
                str2 = null;
            }
            lVar.t(str2);
            k kVar = k.f59792a;
            if (intent != null) {
                str3 = intent.getAction();
            }
            kVar.p(str3);
        }
    }
}
