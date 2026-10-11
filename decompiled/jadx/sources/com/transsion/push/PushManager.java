package com.transsion.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.f;
import com.transsion.crypto.TCrypterSdk;
import com.transsion.gslb.GslbSdk;
import com.transsion.push.bean.PushConfig;
import com.transsion.push.bean.PushNotification;
import com.transsion.push.broadcast.PushBroadcastReceiver;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.FirebaseUtils;
import com.transsion.push.utils.NotificationAssistUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.d;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: source */
public final class PushManager {
    public static final int SHOW_STATUS_FAIL_NOTI_CLOSE = 6;
    public static final int SHOW_STATUS_FAIL_PRIORITY = 12;
    public static final int SHOW_STATUS_FAIL_REPEAT = 11;
    public static final int SHOW_STATUS_SUCCESS = 0;

    /* renamed from: c  reason: collision with root package name */
    private static AtomicBoolean f1996c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    private static boolean f1997d;

    /* renamed from: a  reason: collision with root package name */
    private PushBroadcastReceiver f1998a;

    /* renamed from: b  reason: collision with root package name */
    private TPushListener f1999b;

    /* compiled from: source */
    class a implements GslbSdk.InitListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f59665a;

        a(Context context) {
            this.f59665a = context;
        }

        public void onInitFail() {
            PushLogUtils.LOG.g("gslb sdk init fail");
        }

        public void onInitSuccess(Map map) {
            PushLogUtils.LOG.g("gslb sdk init success");
            Bundle bundle = new Bundle();
            bundle.putString(PushConstants.EXTRA_PUSH_SERVICE_TYPE, PushConstants.PUSH_SERVICE_TYPE_FORCE_UPDATE);
            ServiceUtils.startJobThread(this.f59665a.getApplicationContext(), bundle);
            PushLogUtils.LOG.g("gslb success, force update info to server");
        }
    }

    /* compiled from: source */
    class b implements GslbSdk.InitListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f59667a;

        b(Context context) {
            this.f59667a = context;
        }

        public void onInitFail() {
            PushLogUtils.LOG.g("gslb sdk init fail");
        }

        public void onInitSuccess(Map map) {
            PushLogUtils.LOG.g("gslb sdk init success");
            Bundle bundle = new Bundle();
            bundle.putString(PushConstants.EXTRA_PUSH_SERVICE_TYPE, PushConstants.PUSH_SERVICE_TYPE_FORCE_UPDATE);
            ServiceUtils.startJobThread(this.f59667a.getApplicationContext(), bundle);
            PushLogUtils.LOG.g("gslb success, force update info to server");
        }
    }

    /* compiled from: source */
    private static final class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final PushManager f59669a = new PushManager((a) null);
    }

    /* synthetic */ PushManager(a aVar) {
        this();
    }

    private boolean a() {
        return true;
    }

    private void b() {
        if (a()) {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            if (this.f1998a == null) {
                this.f1998a = new PushBroadcastReceiver();
            }
            try {
                qk.a.a().registerReceiver(this.f1998a, intentFilter);
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.i("registerReceiver fail, e:" + e11.getMessage());
            }
        }
    }

    public static PushManager getInstance() {
        return c.f59669a;
    }

    public void addCustomNotification(PushNotification pushNotification) {
        if (a()) {
            d.a(pushNotification);
        }
    }

    public void getClientId(IClientIdListener iClientIdListener) {
        if (a()) {
            PushRepository.getInstance().getClientId(iClientIdListener);
        }
    }

    public boolean getDebug() {
        if (!a()) {
            return false;
        }
        return PushUtils.o();
    }

    public boolean getIsSdkInitFinished() {
        return f1997d;
    }

    public boolean getNotificationSwitch() {
        if (!a()) {
            return false;
        }
        try {
            return f.e(PushConstants.SP_FILENAME).c(PushConstants.SP_KEY_PUSH_SWITCH, true);
        } catch (Exception unused) {
            return false;
        }
    }

    public TPushListener getPushListener() {
        return this.f1999b;
    }

    public boolean getTestEnv() {
        if (!a()) {
            return false;
        }
        return PushUtils.s();
    }

    public String getToken(Context context) {
        if (!a()) {
            return null;
        }
        return (String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_FCM_TOKEN, "");
    }

    public void init(Context context, final String str, final String str2, final boolean z10) {
        if (a()) {
            try {
                qk.a.b(context.getApplicationContext());
                if (!f1996c.get()) {
                    GslbSdk.init(context, new String[]{PushConstants.BASE_RELEASE_URL_V2}, (GslbSdk.InitListener) new a(context));
                    f1996c.set(true);
                    long currentTimeMillis = System.currentTimeMillis();
                    TCrypterSdk.b(context.getApplicationContext());
                    ThreadManager.executeInBackground(new Runnable() {
                        public void run() {
                            Tracker.getInstance().init();
                            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
                            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str2);
                            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_IS_TEST_ENV, Boolean.valueOf(z10));
                            qk.a.f(PushUtils.o());
                            Tracker.getInstance().trackInit();
                            PushLogUtils.LOG.i("start update token: ");
                            FirebaseUtils.c();
                        }
                    });
                    b();
                    f1997d = true;
                    ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                    objectLogUtils.i("sdk init time: " + (System.currentTimeMillis() - currentTimeMillis));
                }
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
                objectLogUtils2.i("init fail, e:" + e11.getMessage());
                f1997d = false;
            }
        }
    }

    public void registerPushListener(TPushListener tPushListener) {
        this.f1999b = tPushListener;
    }

    @Deprecated
    public void registerReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (a()) {
            try {
                PushLogUtils.LOG.g("registerReceiver --> ");
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(PushConstants.ACTION_PUSH_RECEIVER);
                intentFilter.addAction(PushConstants.ACTION_PUSH_INIT_COMPLETE);
                context.getApplicationContext().registerReceiver(broadcastReceiver, intentFilter);
            } catch (Exception unused) {
            }
        }
    }

    public void setAppInfo(String str, String str2) {
        if (a()) {
            String e11 = PushUtils.e();
            String f11 = PushUtils.f();
            try {
                if (!e11.equalsIgnoreCase(str) || !f11.equalsIgnoreCase(str2)) {
                    if (!TextUtils.isEmpty(str)) {
                        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str2);
                    }
                    ThreadManager.executeInBackground(new Runnable() {
                        public void run() {
                            PushRepository.getInstance().syncActive();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    public void setNotificationSwitch(boolean z10) {
        if (a()) {
            try {
                f.e(PushConstants.SP_FILENAME).l(PushConstants.SP_KEY_PUSH_SWITCH, z10);
            } catch (Exception unused) {
            }
        }
    }

    public void setPushConfig(final PushConfig pushConfig) {
        if (a()) {
            ThreadManager.executeInBackground(new Runnable() {
                public void run() {
                    PushUtils.v(pushConfig);
                }
            });
        }
    }

    public void subscribeToTopic(String str, ITopicListener iTopicListener) {
        if (a()) {
            PushRepository.getInstance().subscribeToTopic(str, iTopicListener);
        }
    }

    public void trackArrive(long j11) {
        if (a()) {
            try {
                Tracker.getInstance().trackTarget(j11, 2, "", "", NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS);
            } catch (Exception unused) {
            }
        }
    }

    public void trackClick(long j11) {
        if (a()) {
            Tracker.getInstance().trackClick(j11);
        }
    }

    public void trackConversion(long j11) {
        if (a()) {
            try {
                Tracker.getInstance().trackConversion(j11);
            } catch (Exception unused) {
            }
        }
    }

    public void trackShow(long j11, int i11) {
        if (a()) {
            try {
                Tracker.getInstance().trackShow(j11, 2, String.valueOf(System.currentTimeMillis()), NotificationAssistUtils.isOpenNotification(qk.a.a()), i11);
            } catch (Exception unused) {
            }
        }
    }

    public void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (a()) {
            try {
                context.getApplicationContext().unregisterReceiver(broadcastReceiver);
            } catch (Exception unused) {
            }
        }
    }

    public void unsubscribeFromTopic(String str, ITopicListener iTopicListener) {
        if (a()) {
            PushRepository.getInstance().unsubscribeFromTopic(str, iTopicListener);
        }
    }

    public void updateToken(String str) {
        if (a()) {
            PushUtils.B(str);
        }
    }

    private PushManager() {
    }

    public void init(Context context) {
        if (a()) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                qk.a.b(context.getApplicationContext());
                if (!f1996c.get()) {
                    GslbSdk.init(context, new String[]{PushConstants.BASE_RELEASE_URL_V2}, (GslbSdk.InitListener) new b(context));
                    f1996c.set(true);
                    TCrypterSdk.b(context.getApplicationContext());
                    ThreadManager.executeInBackground(new Runnable() {
                        public void run() {
                            Tracker.getInstance().init();
                            PushUtils.n();
                            qk.a.f(PushUtils.o());
                            Tracker.getInstance().trackInit();
                            PushLogUtils.LOG.g("start update token 2: ");
                            FirebaseUtils.c();
                        }
                    });
                    b();
                    f1997d = true;
                    ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                    objectLogUtils.i("sdk init time: " + (System.currentTimeMillis() - currentTimeMillis));
                }
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
                objectLogUtils2.i("init fail, e:" + e11.getMessage());
                f1997d = false;
            }
        }
    }
}
