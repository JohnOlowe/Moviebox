package com.transsion.shorttv.base.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class DeviceKeyMonitor {

    /* renamed from: e  reason: collision with root package name */
    public static final a f65035e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Context f65036a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b f65037b;

    /* renamed from: c  reason: collision with root package name */
    private final String f65038c = "DeviceKeyMonitor";

    /* renamed from: d  reason: collision with root package name */
    private BroadcastReceiver f65039d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void onHomeClick();

        void onRecentClick();
    }

    public DeviceKeyMonitor(Context context, b bVar) {
        Intent intent;
        Intrinsics.h(context, "context");
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f65036a = context;
        this.f65037b = bVar;
        AnonymousClass1 r52 = new BroadcastReceiver(this) {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ DeviceKeyMonitor f65040a;

            {
                this.f65040a = r1;
            }

            public void onReceive(Context context, Intent intent) {
                Intrinsics.h(context, "context");
                Intrinsics.h(intent, "intent");
                if (Intrinsics.c(intent.getAction(), "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                    String stringExtra = intent.getStringExtra("reason");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    int hashCode = stringExtra.hashCode();
                    if (hashCode != -1408204183) {
                        if (hashCode != 350448461) {
                            if (hashCode == 1092716832 && stringExtra.equals("homekey")) {
                                this.f65040a.f65037b.onHomeClick();
                                return;
                            }
                            return;
                        } else if (!stringExtra.equals("recentapps")) {
                            return;
                        }
                    } else if (!stringExtra.equals("assist")) {
                        return;
                    }
                    this.f65040a.f65037b.onRecentClick();
                }
            }
        };
        this.f65039d = r52;
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 33) {
                intent = context.registerReceiver(r52, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), 2);
            } else {
                intent = context.registerReceiver(r52, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
            Result.m1constructorimpl(intent);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final void b() {
        try {
            Result.Companion companion = Result.Companion;
            BroadcastReceiver broadcastReceiver = this.f65039d;
            if (broadcastReceiver != null) {
                this.f65036a.unregisterReceiver(broadcastReceiver);
                this.f65039d = null;
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }
}
