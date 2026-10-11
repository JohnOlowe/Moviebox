/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.f;
import com.transsion.crypto.TCrypterSdk;
import com.transsion.gslb.GslbSdk;
import com.transsion.gslb.GslbSdk$InitListener;
import com.transsion.push.IClientIdListener;
import com.transsion.push.ITopicListener;
import com.transsion.push.PushManager$2;
import com.transsion.push.PushManager$4;
import com.transsion.push.PushManager$5;
import com.transsion.push.PushManager$6;
import com.transsion.push.PushManager$a;
import com.transsion.push.PushManager$b;
import com.transsion.push.PushManager$c;
import com.transsion.push.TPushListener;
import com.transsion.push.bean.PushConfig;
import com.transsion.push.bean.PushNotification;
import com.transsion.push.broadcast.PushBroadcastReceiver;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.NotificationAssistUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.d;
import java.util.concurrent.atomic.AtomicBoolean;
import qk.a;

public final class PushManager {
    public static final int SHOW_STATUS_FAIL_NOTI_CLOSE = 6;
    public static final int SHOW_STATUS_FAIL_PRIORITY = 12;
    public static final int SHOW_STATUS_FAIL_REPEAT = 11;
    public static final int SHOW_STATUS_SUCCESS;
    private static AtomicBoolean c;
    private static boolean d;
    private PushBroadcastReceiver a;
    private TPushListener b;

    static {
        AtomicBoolean atomicBoolean;
        c = atomicBoolean = new AtomicBoolean(false);
    }

    private PushManager() {
    }

    /* synthetic */ PushManager(PushManager$a a9) {
        this();
    }

    private boolean a() {
        return true;
    }

    private void b() {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        Object object = this.a;
        if (object == null) {
            this.a = object = new PushBroadcastReceiver();
        }
        object = qk.a.a();
        Object object2 = this.a;
        try {
            ((Context)object).registerReceiver((BroadcastReceiver)object2, intentFilter);
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            object2 = new StringBuilder();
            String string2 = "registerReceiver fail, e:";
            ((StringBuilder)object2).append(string2);
            String string3 = exception.getMessage();
            ((StringBuilder)object2).append(string3);
            string3 = ((StringBuilder)object2).toString();
            ((ObjectLogUtils)object).i(string3);
        }
    }

    public static PushManager getInstance() {
        return PushManager$c.a();
    }

    public void addCustomNotification(PushNotification pushNotification) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        com.transsion.push.utils.d.a(pushNotification);
    }

    public void getClientId(IClientIdListener iClientIdListener) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        PushRepository.getInstance().getClientId(iClientIdListener);
    }

    public boolean getDebug() {
        boolean bl = this.a();
        if (!bl) {
            return false;
        }
        return PushUtils.o();
    }

    public boolean getIsSdkInitFinished() {
        return d;
    }

    public boolean getNotificationSwitch() {
        boolean bl;
        String string2;
        boolean bl2 = this.a();
        if (!bl2) {
            return false;
        }
        Object object = "sp_push";
        try {
            object = f.e((String)object);
            string2 = "sp_key_push_switch";
            bl = true;
        }
        catch (Exception exception) {
            return false;
        }
        return ((f)object).c(string2, bl);
    }

    public TPushListener getPushListener() {
        return this.b;
    }

    public boolean getTestEnv() {
        boolean bl = this.a();
        if (!bl) {
            return false;
        }
        return PushUtils.s();
    }

    public String getToken(Context context) {
        boolean bl = this.a();
        if (!bl) {
            return null;
        }
        return (String)PushRepository.getInstance().getSpValue("push_token", "");
    }

    public void init(Context object) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        long l8 = System.currentTimeMillis();
        Object object2 = ((Context)object).getApplicationContext();
        qk.a.b((Context)object2);
        object2 = c;
        boolean bl2 = ((AtomicBoolean)object2).get();
        if (bl2) {
            return;
        }
        object2 = "https://api.twibida.com/tcm/v2/instance/";
        object2 = new String[]{object2};
        Object object3 = new PushManager$b(this, (Context)object);
        GslbSdk.init((Context)object, (String[])object2, (GslbSdk$InitListener)object3);
        object2 = c;
        boolean bl3 = true;
        ((AtomicBoolean)object2).set(bl3);
        object = ((Context)object).getApplicationContext();
        TCrypterSdk.b((Context)object);
        object = new PushManager$4(this);
        ThreadManager.executeInBackground((Runnable)object);
        this.b();
        d = bl3;
        object = PushLogUtils.LOG;
        object2 = new StringBuilder();
        object3 = "sdk init time: ";
        ((StringBuilder)object2).append((String)object3);
        long l9 = System.currentTimeMillis() - l8;
        ((StringBuilder)object2).append(l9);
        Object object4 = ((StringBuilder)object2).toString();
        try {
            ((ObjectLogUtils)object).i(object4);
        }
        catch (Exception exception) {
            object4 = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            object2 = "init fail, e:";
            stringBuilder.append((String)object2);
            String string2 = exception.getMessage();
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            ((ObjectLogUtils)object4).i(string2);
            string2 = null;
            d = false;
        }
    }

    public void init(Context object, String object2, String charSequence, boolean bl) {
        boolean bl2 = this.a();
        if (!bl2) {
            return;
        }
        Object object3 = ((Context)object).getApplicationContext();
        qk.a.b((Context)object3);
        object3 = c;
        bl2 = ((AtomicBoolean)object3).get();
        if (bl2) {
            return;
        }
        object3 = "https://api.twibida.com/tcm/v2/instance/";
        object3 = new String[]{object3};
        PushManager$a pushManager$a = new PushManager$a(this, (Context)object);
        GslbSdk.init((Context)object, (String[])object3, pushManager$a);
        object3 = c;
        boolean bl3 = true;
        ((AtomicBoolean)object3).set(bl3);
        long l8 = System.currentTimeMillis();
        object = ((Context)object).getApplicationContext();
        TCrypterSdk.b((Context)object);
        object = new PushManager$2(this, (String)object2, (String)charSequence, bl);
        ThreadManager.executeInBackground((Runnable)object);
        this.b();
        d = bl3;
        object = PushLogUtils.LOG;
        object2 = new StringBuilder();
        charSequence = "sdk init time: ";
        ((StringBuilder)object2).append((String)charSequence);
        long l9 = System.currentTimeMillis() - l8;
        ((StringBuilder)object2).append(l9);
        object2 = ((StringBuilder)object2).toString();
        try {
            ((ObjectLogUtils)object).i(object2);
        }
        catch (Exception exception) {
            object2 = PushLogUtils.LOG;
            charSequence = new StringBuilder();
            String string2 = "init fail, e:";
            ((StringBuilder)charSequence).append(string2);
            String string3 = exception.getMessage();
            ((StringBuilder)charSequence).append(string3);
            string3 = ((StringBuilder)charSequence).toString();
            ((ObjectLogUtils)object2).i(string3);
            string3 = null;
            d = false;
        }
    }

    public void registerPushListener(TPushListener tPushListener) {
        this.b = tPushListener;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void registerReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        String string2;
        Object object;
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        try {
            object = PushLogUtils.LOG;
            string2 = "registerReceiver --> ";
        }
        catch (Exception exception) {
            return;
        }
        ((ObjectLogUtils)object).g(string2);
        object = new IntentFilter();
        string2 = "tpush.intent.action.TPUSH_RECEIVER";
        ((IntentFilter)object).addAction(string2);
        string2 = "tpush.intent.action.INIT_COMPLETE";
        ((IntentFilter)object).addAction(string2);
        context = context.getApplicationContext();
        context.registerReceiver(broadcastReceiver, (IntentFilter)object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setAppInfo(String object, String string2) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        Object object2 = PushUtils.e();
        String string3 = PushUtils.f();
        try {
            boolean bl2;
            bl = ((String)object2).equalsIgnoreCase((String)object);
            if (bl && (bl = string3.equalsIgnoreCase(string2))) {
                return;
            }
            bl = TextUtils.isEmpty((CharSequence)object);
            if (!bl) {
                object2 = PushRepository.getInstance();
                string3 = "push_app_id";
                ((PushRepository)object2).putSpValue(string3, object);
            }
            if (!(bl2 = TextUtils.isEmpty(string2))) {
                object = PushRepository.getInstance();
                object2 = "push_app_key";
                ((PushRepository)object).putSpValue((String)object2, string2);
            }
            object = new PushManager$6(this);
            ThreadManager.executeInBackground((Runnable)object);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setNotificationSwitch(boolean bl) {
        String string2;
        boolean bl2 = this.a();
        if (!bl2) {
            return;
        }
        Object object = "sp_push";
        try {
            object = f.e((String)object);
            string2 = "sp_key_push_switch";
        }
        catch (Exception exception) {
            return;
        }
        ((f)object).l(string2, bl);
    }

    public void setPushConfig(PushConfig pushConfig) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        PushManager$5 pushManager$5 = new PushManager$5(this, pushConfig);
        ThreadManager.executeInBackground(pushManager$5);
    }

    public void subscribeToTopic(String string2, ITopicListener iTopicListener) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        PushRepository.getInstance().subscribeToTopic(string2, iTopicListener);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void trackArrive(long l8) {
        int n8;
        String string2;
        String string3;
        String string4;
        Tracker tracker;
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        try {
            tracker = Tracker.getInstance();
            string4 = "";
            string3 = "";
            string2 = "success";
            n8 = 2;
        }
        catch (Exception exception) {
            return;
        }
        tracker.trackTarget(l8, n8, string4, string3, string2);
    }

    public void trackClick(long l8) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        Tracker.getInstance().trackClick(l8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void trackConversion(long l8) {
        Tracker tracker;
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        try {
            tracker = Tracker.getInstance();
        }
        catch (Exception exception) {
            return;
        }
        tracker.trackConversion(l8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void trackShow(long l8, int n8) {
        Tracker tracker;
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        try {
            tracker = Tracker.getInstance();
        }
        catch (Exception exception) {
            return;
        }
        long l9 = System.currentTimeMillis();
        String string2 = String.valueOf(l9);
        Context context = qk.a.a();
        boolean bl2 = NotificationAssistUtils.isOpenNotification(context);
        int n9 = 2;
        l9 = l8;
        tracker.trackShow(l8, n9, string2, bl2, n8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        try {
            context = context.getApplicationContext();
        }
        catch (Exception exception) {
            return;
        }
        context.unregisterReceiver(broadcastReceiver);
    }

    public void unsubscribeFromTopic(String string2, ITopicListener iTopicListener) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        PushRepository.getInstance().unsubscribeFromTopic(string2, iTopicListener);
    }

    public void updateToken(String string2) {
        boolean bl = this.a();
        if (!bl) {
            return;
        }
        PushUtils.B(string2);
    }
}

