package com.transsion.mpush.core.service;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.api.PermanentPushMessage;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004*\u000237\u0018\u0000 \u000b2\u00020\u0001:\u0002 $B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J)\u0010\u0018\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u00108¨\u0006:"}, d2 = {"Lcom/transsion/mpush/core/service/SdkNotificationRefreshService;", "Landroid/app/Service;", "<init>", "()V", "", "message", "", "i", "(Ljava/lang/Object;)V", "j", "", "h", "()J", "k", "", "msgId", "", "g", "(Ljava/lang/String;)I", "onCreate", "Landroid/content/Intent;", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "", "Ljava/lang/ref/SoftReference;", "a", "Ljava/util/List;", "msgList", "Landroid/app/NotificationManager;", "b", "Landroid/app/NotificationManager;", "manager", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "handler", "", "d", "Z", "isRepeating", "Lcom/transsion/mpush/core/service/SdkNotificationRefreshService$b;", "e", "Lcom/transsion/mpush/core/service/SdkNotificationRefreshService$b;", "binder", "com/transsion/mpush/core/service/SdkNotificationRefreshService$localReceiver$1", "f", "Lcom/transsion/mpush/core/service/SdkNotificationRefreshService$localReceiver$1;", "localReceiver", "com/transsion/mpush/core/service/SdkNotificationRefreshService$runnable$1", "Lcom/transsion/mpush/core/service/SdkNotificationRefreshService$runnable$1;", "runnable", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SdkNotificationRefreshService extends Service {

    /* renamed from: h  reason: collision with root package name */
    public static final a f56474h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final List f56475a = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public NotificationManager f56476b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Handler f56477c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f56478d;

    /* renamed from: e  reason: collision with root package name */
    private final b f56479e = new b();

    /* renamed from: f  reason: collision with root package name */
    private final SdkNotificationRefreshService$localReceiver$1 f56480f = new SdkNotificationRefreshService$localReceiver$1(this);

    /* renamed from: g  reason: collision with root package name */
    private final SdkNotificationRefreshService$runnable$1 f56481g = new SdkNotificationRefreshService$runnable$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends Binder {
    }

    /* access modifiers changed from: private */
    public final int g(String str) {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return Math.abs((int) System.currentTimeMillis());
        }
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        return Math.abs(i11);
    }

    /* access modifiers changed from: private */
    public final long h() {
        return RangesKt.g(ln.a.f62636a.i().getRefreshTime(), 60000);
    }

    /* access modifiers changed from: private */
    public final void i(Object obj) {
        LocalPushMessage localPushMessage;
        String str;
        if (obj != null) {
            SoftReference softReference = null;
            if (obj instanceof PermanentPushMessage) {
                Iterator it = this.f56475a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((SoftReference) next).get() instanceof PermanentPushMessage) {
                        softReference = next;
                        break;
                    }
                }
                SoftReference softReference2 = softReference;
                if (softReference2 != null) {
                    this.f56475a.remove(softReference2);
                }
                this.f56475a.add(new SoftReference(obj));
                a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onShowMessage -> Cached Permanent", false, 4, (Object) null);
                return;
            }
            if (obj instanceof LocalPushMessage) {
                LocalPushMessage localPushMessage2 = (LocalPushMessage) obj;
                String messageId = localPushMessage2.getMessageId();
                if (messageId != null && messageId.length() != 0) {
                    Iterator it2 = this.f56475a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        Object obj2 = ((SoftReference) next2).get();
                        if (obj2 instanceof LocalPushMessage) {
                            localPushMessage = (LocalPushMessage) obj2;
                        } else {
                            localPushMessage = null;
                        }
                        if (localPushMessage != null) {
                            str = localPushMessage.getMessageId();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.c(str, localPushMessage2.getMessageId())) {
                            softReference = next2;
                            break;
                        }
                    }
                    if (softReference == null) {
                        this.f56475a.add(new SoftReference(obj));
                        a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onShowMessage -> Cached Local: " + localPushMessage2.getMessageId(), false, 4, (Object) null);
                    }
                } else {
                    return;
                }
            }
            if (this.f56475a.size() < 4) {
                return;
            }
            if (!(((SoftReference) this.f56475a.get(0)).get() instanceof PermanentPushMessage)) {
                this.f56475a.remove(0);
                a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onShowMessage -> Evicted Oldest", false, 4, (Object) null);
            } else if (this.f56475a.size() > 1) {
                this.f56475a.remove(1);
                a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onShowMessage -> Evicted Old Local", false, 4, (Object) null);
            }
        }
    }

    private final void j() {
        NotificationManager notificationManager;
        if (!this.f56478d) {
            a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] startRepeat", false, 4, (Object) null);
            if (this.f56476b == null) {
                Object systemService = getApplicationContext().getSystemService("notification");
                if (systemService instanceof NotificationManager) {
                    notificationManager = (NotificationManager) systemService;
                } else {
                    notificationManager = null;
                }
                this.f56476b = notificationManager;
            }
            if (this.f56477c == null) {
                this.f56477c = new Handler(Looper.getMainLooper());
            }
            Handler handler = this.f56477c;
            if (handler != null) {
                handler.removeCallbacks(this.f56481g);
            }
            Handler handler2 = this.f56477c;
            if (handler2 != null) {
                handler2.postDelayed(this.f56481g, h());
            }
            this.f56478d = true;
        }
    }

    private final void k() {
        this.f56478d = false;
        Handler handler = this.f56477c;
        if (handler != null) {
            handler.removeCallbacks(this.f56481g);
        }
    }

    public IBinder onBind(Intent intent) {
        return this.f56479e;
    }

    public void onCreate() {
        super.onCreate();
        a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onCreate", false, 4, (Object) null);
        j();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.transsion.mpush.action.NEW_MESSAGE");
        r1.a.b(this).c(this.f56480f, intentFilter);
    }

    public void onDestroy() {
        a.C0299a.f(lg.a.f27369a, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onDestroy", false, 4, (Object) null);
        k();
        r1.a.b(this).e(this.f56480f);
        super.onDestroy();
    }

    public int onStartCommand(Intent intent, int i11, int i12) {
        return 1;
    }
}
