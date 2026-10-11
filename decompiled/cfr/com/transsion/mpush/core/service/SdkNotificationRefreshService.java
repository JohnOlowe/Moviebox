/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.service;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.service.SdkNotificationRefreshService$a;
import com.transsion.mpush.core.service.SdkNotificationRefreshService$b;
import com.transsion.mpush.core.service.SdkNotificationRefreshService$localReceiver$1;
import com.transsion.mpush.core.service.SdkNotificationRefreshService$runnable$1;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lg.a$a;
import r1.a;

public final class SdkNotificationRefreshService
extends Service {
    public static final SdkNotificationRefreshService$a h;
    private final List a;
    private NotificationManager b;
    private Handler c;
    private boolean d;
    private final SdkNotificationRefreshService$b e;
    private final SdkNotificationRefreshService$localReceiver$1 f;
    private final SdkNotificationRefreshService$runnable$1 g;

    static {
        SdkNotificationRefreshService$a sdkNotificationRefreshService$a;
        h = sdkNotificationRefreshService$a = new SdkNotificationRefreshService$a(null);
    }

    public SdkNotificationRefreshService() {
        Object object = new ArrayList();
        this.a = object;
        this.e = object = new SdkNotificationRefreshService$b();
        this.f = object = new SdkNotificationRefreshService$localReceiver$1(this);
        this.g = object = new SdkNotificationRefreshService$runnable$1(this);
    }

    public static final /* synthetic */ Handler a(SdkNotificationRefreshService sdkNotificationRefreshService) {
        return sdkNotificationRefreshService.c;
    }

    public static final /* synthetic */ NotificationManager b(SdkNotificationRefreshService sdkNotificationRefreshService) {
        return sdkNotificationRefreshService.b;
    }

    public static final /* synthetic */ List c(SdkNotificationRefreshService sdkNotificationRefreshService) {
        return sdkNotificationRefreshService.a;
    }

    public static final /* synthetic */ int d(SdkNotificationRefreshService sdkNotificationRefreshService, String string2) {
        return sdkNotificationRefreshService.g(string2);
    }

    public static final /* synthetic */ long e(SdkNotificationRefreshService sdkNotificationRefreshService) {
        return sdkNotificationRefreshService.h();
    }

    public static final /* synthetic */ void f(SdkNotificationRefreshService sdkNotificationRefreshService, Object object) {
        sdkNotificationRefreshService.i(object);
    }

    private final int g(String string2) {
        int n8;
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            long l8 = System.currentTimeMillis();
            n8 = Math.abs((int)l8);
        } else {
            if (string2 != null) {
                n8 = string2.hashCode();
            } else {
                n8 = 0;
                string2 = null;
            }
            n8 = Math.abs(n8);
        }
        return n8;
    }

    private final long h() {
        return RangesKt.g(ln.a.a.i().getRefreshTime(), 60000L);
    }

    private final void i(Object object) {
        int n8;
        boolean bl;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        if (object == null) {
            return;
        }
        int n10 = object instanceof PermanentPushMessage;
        Object object6 = null;
        if (n10 != 0) {
            boolean bl2;
            Object object7 = ((Iterable)this.a).iterator();
            while (bl2 = object7.hasNext()) {
                Object t8;
                Object t9 = t8 = object7.next();
                t9 = ((SoftReference)t8).get();
                boolean bl3 = t9 instanceof PermanentPushMessage;
                if (!bl3) continue;
                object6 = t8;
                break;
            }
            if ((object6 = (SoftReference<Object>)object6) != null) {
                object7 = this.a;
                object7.remove(object6);
            }
            object7 = this.a;
            object6 = new SoftReference(object);
            object7.add(object6);
            a$a.f(lg.a.a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onShowMessage -> Cached Permanent", false, 4, null);
            return;
        }
        n10 = object instanceof LocalPushMessage;
        if (n10 != 0) {
            int n11;
            object5 = object;
            object5 = (LocalPushMessage)object;
            object4 = ((LocalPushMessage)object5).getMessageId();
            if (object4 != null && (n11 = object4.length()) != 0) {
                String string2;
                boolean bl4;
                object4 = ((Iterable)this.a).iterator();
                while (bl4 = object4.hasNext()) {
                    object3 = object4.next();
                    object2 = object3;
                    object2 = ((SoftReference)object3).get();
                    n9 = object2 instanceof LocalPushMessage;
                    if (n9 != 0) {
                        object2 = (LocalPushMessage)object2;
                    } else {
                        bl = false;
                        object2 = null;
                    }
                    if (object2 != null) {
                        object2 = ((LocalPushMessage)object2).getMessageId();
                    } else {
                        bl = false;
                        object2 = null;
                    }
                    if (!(bl = Intrinsics.c(object2, string2 = ((LocalPushMessage)object5).getMessageId()))) continue;
                    object6 = object3;
                    break;
                }
                if (object6 == null) {
                    object6 = this.a;
                    object4 = new SoftReference(object);
                    object6.add(object4);
                    object3 = lg.a.a;
                    object = ((LocalPushMessage)object5).getMessageId();
                    object5 = new StringBuilder();
                    object6 = "[SdkNotificationRefreshService] onShowMessage -> Cached Local: ";
                    ((StringBuilder)object5).append((String)object6);
                    ((StringBuilder)object5).append((String)object);
                    string2 = ((StringBuilder)object5).toString();
                    int n12 = 4;
                    object2 = "SdkNoticeRefresh";
                    a$a.f(object3, (String)object2, string2, false, n12, null);
                }
            } else {
                return;
            }
        }
        if ((n8 = (object = this.a).size()) >= (n10 = 4)) {
            object = this.a;
            n10 = 0;
            object5 = null;
            n8 = (object = ((SoftReference)object.get(0)).get()) instanceof PermanentPushMessage;
            if (n8 != 0) {
                object = this.a;
                n8 = object.size();
                if (n8 > (n10 = 1)) {
                    object = this.a;
                    object.remove(n10);
                    object6 = lg.a.a;
                    n9 = 4;
                    object4 = "SdkNoticeRefresh";
                    object3 = "[SdkNotificationRefreshService] onShowMessage -> Evicted Old Local";
                    bl = false;
                    object2 = null;
                    a$a.f((a$a)object6, (String)object4, object3, false, n9, null);
                }
            } else {
                object = this.a;
                object.remove(0);
                object6 = lg.a.a;
                n9 = 4;
                object4 = "SdkNoticeRefresh";
                object3 = "[SdkNotificationRefreshService] onShowMessage -> Evicted Oldest";
                bl = false;
                object2 = null;
                a$a.f((a$a)object6, (String)object4, object3, false, n9, null);
            }
        }
    }

    private final void j() {
        boolean bl = this.d;
        if (!bl) {
            Object object = lg.a.a;
            int n8 = 4;
            String string2 = "SdkNoticeRefresh";
            String string3 = "[SdkNotificationRefreshService] startRepeat";
            a$a.f((a$a)object, string2, string3, false, n8, null);
            Object object2 = this.b;
            if (object2 == null) {
                object2 = ((Context)this).getApplicationContext();
                object = "notification";
                boolean bl2 = (object2 = ((Context)object2).getSystemService((String)object)) instanceof NotificationManager;
                if (bl2) {
                    object2 = (NotificationManager)object2;
                } else {
                    bl = false;
                    object2 = null;
                }
                this.b = object2;
            }
            if ((object2 = this.c) == null) {
                object = Looper.getMainLooper();
                this.c = object2 = new Handler((Looper)object);
            }
            if ((object2 = this.c) != null) {
                object = this.g;
                ((Handler)object2).removeCallbacks((Runnable)object);
            }
            if ((object2 = this.c) != null) {
                object = this.g;
                long l8 = this.h();
                ((Handler)object2).postDelayed((Runnable)object, l8);
            }
            this.d = bl = true;
        }
    }

    private final void k() {
        this.d = false;
        Handler handler = this.c;
        if (handler != null) {
            SdkNotificationRefreshService$runnable$1 sdkNotificationRefreshService$runnable$1 = this.g;
            handler.removeCallbacks(sdkNotificationRefreshService$runnable$1);
        }
    }

    public IBinder onBind(Intent intent) {
        return this.e;
    }

    public void onCreate() {
        super.onCreate();
        a$a.f(lg.a.a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onCreate", false, 4, null);
        this.j();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.transsion.mpush.action.NEW_MESSAGE");
        a a9 = r1.a.b(this);
        SdkNotificationRefreshService$localReceiver$1 sdkNotificationRefreshService$localReceiver$1 = this.f;
        a9.c(sdkNotificationRefreshService$localReceiver$1, intentFilter);
    }

    public void onDestroy() {
        a$a.f(lg.a.a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onDestroy", false, 4, null);
        this.k();
        a a9 = r1.a.b(this);
        SdkNotificationRefreshService$localReceiver$1 sdkNotificationRefreshService$localReceiver$1 = this.f;
        a9.e(sdkNotificationRefreshService$localReceiver$1);
        super.onDestroy();
    }

    public int onStartCommand(Intent intent, int n8, int n9) {
        return 1;
    }
}

