/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.a;
import com.transsion.core.utils.f;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.config.PushRepository;
import com.transsion.push.service.PushServiceHelper$2;
import com.transsion.push.service.PushServiceHelper$a;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.BitmapDownloadUtils;
import com.transsion.push.utils.BitmapDownloadUtils$a;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.e;
import com.transsion.push.utils.u;
import com.transsion.push.utils.v;
import com.transsion.push.utils.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class PushServiceHelper {
    private static final Object a;

    static {
        Object object;
        a = object = new Object();
    }

    static /* synthetic */ void a(PushMessage pushMessage, HashMap hashMap) {
        PushServiceHelper.k(pushMessage, hashMap);
    }

    private static List b(String string2, NotificationManager statusBarNotificationArray) {
        statusBarNotificationArray = statusBarNotificationArray.getActiveNotifications();
        ArrayList<StatusBarNotification> arrayList = new ArrayList<StatusBarNotification>();
        for (StatusBarNotification statusBarNotification : statusBarNotificationArray) {
            boolean bl;
            String string3;
            boolean bl2;
            Object object;
            Object object2 = statusBarNotification.getNotification();
            if (object2 == null || (object = ((Notification)object2).extras) == null || !(bl2 = ((BaseBundle)object).getBoolean(string3 = "extra_from_tpush_noti"))) continue;
            object = ((Notification)object2).getGroup();
            if (object == null && (bl2 = TextUtils.isEmpty(string2))) {
                arrayList.add(statusBarNotification);
                continue;
            }
            object = ((Notification)object2).getGroup();
            if (object == null || !(bl = ((String)(object2 = ((Notification)object2).getGroup())).equals(string2))) continue;
            arrayList.add(statusBarNotification);
        }
        return arrayList;
    }

    public static void c(PushMessage object, NotificationManager notificationManager) {
        if (object != null && notificationManager != null) {
            int n8;
            int n9;
            int n10 = 0;
            Object object2 = ((PushMessage)object).groupMaxCount;
            try {
                n9 = Integer.parseInt((String)object2);
            }
            catch (Exception exception) {
                n9 = 0;
                object2 = null;
            }
            if (n9 > 0 && (object = PushServiceHelper.b(((PushMessage)object).groupId, notificationManager)) != null && (n8 = object.size()) >= n9) {
                n8 = object.size() - n9;
                PushServiceHelper.l((List)object);
                while (n10 <= n8) {
                    n9 = object.size() + -1 - n10;
                    object2 = object.get(n9);
                    object2 = (StatusBarNotification)object2;
                    n9 = ((StatusBarNotification)object2).getId();
                    try {
                        notificationManager.cancel(n9);
                    }
                    catch (Exception exception) {
                        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                        StringBuilder stringBuilder = new StringBuilder();
                        String string2 = "handle max limit message fail, e:";
                        stringBuilder.append(string2);
                        object2 = exception.getMessage();
                        stringBuilder.append((String)object2);
                        object2 = stringBuilder.toString();
                        objectLogUtils.i(object2);
                    }
                    ++n10;
                }
            }
        }
    }

    public static boolean d() {
        int n8;
        String string2;
        Object object = qk.a.a();
        int n9 = 0;
        if (object == null) {
            return false;
        }
        object = qk.a.a().getContentResolver();
        int n10 = Settings.Global.getInt((ContentResolver)object, string2 = "auto_time", 0);
        if (n10 == (n8 = 1)) {
            n9 = n8;
        }
        return n9 != 0;
    }

    private static void e() {
        Object object;
        block6: {
            object = PushRepository.getInstance();
            boolean bl = ((PushRepository)object).isReported();
            if (!bl) break block6;
            return;
        }
        object = PushRepository.getInstance();
        ((PushRepository)object).syncActive();
        object = PushLogUtils.LOG;
        Object object2 = " active reporting";
        try {
            ((ObjectLogUtils)object).g(object2);
        }
        catch (Exception exception) {
            object2 = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "handle sync active exception,e:";
            stringBuilder.append(string2);
            String string3 = exception.getMessage();
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
            ((ObjectLogUtils)object2).i(string3);
        }
    }

    public static void f(Intent object) {
        if (object == null) {
            return;
        }
        String string2 = ((Intent)object).getStringExtra("service_type");
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        String string3 = "PushJobIntentService ---> onHandleWork, type:";
        charSequence.append(string3);
        charSequence.append(string2);
        charSequence = charSequence.toString();
        objectLogUtils.g(charSequence);
        if (string2 == null) {
            return;
        }
        int n8 = -1;
        int n9 = string2.hashCode();
        switch (n9) {
            default: {
                break;
            }
            case 954925063: {
                charSequence = "message";
                boolean bl = string2.equals(charSequence);
                if (!bl) break;
                n8 = 4;
                break;
            }
            case 711171229: {
                charSequence = "force_update";
                boolean bl = string2.equals(charSequence);
                if (!bl) break;
                n8 = 3;
                break;
            }
            case 110541305: {
                charSequence = "token";
                boolean bl = string2.equals(charSequence);
                if (!bl) break;
                n8 = 2;
                break;
            }
            case 3237136: {
                charSequence = "init";
                boolean bl = string2.equals(charSequence);
                if (!bl) break;
                n8 = 1;
                break;
            }
            case -1952558746: {
                charSequence = "sync_config";
                boolean bl = string2.equals(charSequence);
                if (!bl) break;
                n8 = 0;
                objectLogUtils = null;
            }
        }
        switch (n8) {
            default: {
                object = PushLogUtils.LOG;
                string2 = "service type error";
                ((ObjectLogUtils)object).z(string2);
                break;
            }
            case 4: {
                PushServiceHelper.i((Intent)object);
                break;
            }
            case 3: {
                PushServiceHelper.e();
                break;
            }
            case 2: {
                PushServiceHelper.j((Intent)object);
                break;
            }
            case 0: {
                PushServiceHelper.h((Intent)object);
            }
            case 1: 
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void g() {
        Exception exception2;
        Object object;
        block4: {
            boolean bl;
            Object object2;
            block3: {
                Tracker.getInstance().trackActiveSyncProcess();
                object2 = PushLogUtils.LOG;
                object = "onHandleSyncActive";
                ((ObjectLogUtils)object2).g(object);
                bl = PushUtils.p();
                if (bl) {
                    PushLogUtils.LOG.g("onHandleSyncActive force update");
                    PushServiceHelper.e();
                    return;
                }
                try {
                    bl = PushUtils.r();
                    if (!bl) break block3;
                    object2 = PushLogUtils.LOG;
                    object = "tpms sync";
                    ((ObjectLogUtils)object2).g(object);
                    object2 = qk.a.a();
                    bl = u.b((Context)object2);
                    if (!bl) break block3;
                    object2 = qk.a.a();
                    u.c((Context)object2);
                    object2 = PushRepository.getInstance();
                    long l8 = System.currentTimeMillis();
                    long l9 = 86400000L;
                    ((PushRepository)object2).saveTpmsReportTime(l8 += l9);
                }
                catch (Exception exception2) {
                    break block4;
                }
            }
            if (!(bl = PushUtils.q())) return;
            object2 = qk.a.a();
            bl = u.b((Context)object2);
            if (bl) return;
            object2 = PushRepository.getInstance();
            ((PushRepository)object2).syncActive();
            return;
        }
        object = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "handle sync active exception,e:";
        stringBuilder.append(string2);
        String string3 = exception2.getMessage();
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        ((ObjectLogUtils)object).i(string3);
    }

    private static void h(Intent intent) {
        if (intent == null) {
            return;
        }
        PushServiceHelper.g();
    }

    private static void i(Intent object) {
        block53: {
            long l8;
            int n8;
            Object object2;
            block50: {
                int n9;
                CharSequence charSequence;
                Object object3;
                String string2;
                int n10;
                long l9;
                long l10;
                Object object4;
                block51: {
                    block52: {
                        object2 = PushLogUtils.LOG;
                        object4 = "onHandleTargetMessage--->";
                        ((ObjectLogUtils)object2).g(object4);
                        l10 = 0L;
                        if (object == null) {
                            Tracker.getInstance().trackHandleMsgErrorInfoeye(l10, "intent_null");
                            PushLogUtils.LOG.g("onHandleTargetMessage---> intent is null");
                            return;
                        }
                        if ((object = PushUtils.i((Intent)object)) == null) {
                            Tracker.getInstance().trackHandleMsgErrorInfoeye(l10, "msg_null");
                            PushLogUtils.LOG.g("onHandleTargetMessage---> message is null");
                            return;
                        }
                        n8 = v.h() ? 1 : 0;
                        if (n8 != 0) {
                            object2 = Tracker.getInstance();
                            long l11 = ((PushMessage)object).messageId;
                            ((Tracker)object2).trackHandleMsgErrorInfoeye(l11, "self_destroy");
                            PushLogUtils.LOG.z("push self-destroying");
                            return;
                        }
                        n8 = 1;
                        int n11 = PushUtils.a((PushMessage)object, n8);
                        if (n11 == 0) {
                            object2 = Tracker.getInstance();
                            long l12 = ((PushMessage)object).messageId;
                            ((Tracker)object2).trackHandleMsgErrorInfoeye(l12, "check_fail");
                            PushLogUtils.LOG.g("onHandleTargetMessage---> checkMessage return ");
                            return;
                        }
                        n11 = PushUtils.u((PushMessage)object);
                        if (n11 != 0) {
                            object2 = Tracker.getInstance();
                            long l13 = ((PushMessage)object).messageId;
                            ((Tracker)object2).trackHandleMsgErrorInfoeye(l13, "msg_retreat");
                            object2 = PushLogUtils.LOG;
                            object4 = new StringBuilder();
                            ((StringBuilder)object4).append("onHandleTargetMessage---> retraceMessage return, retrace msgId:");
                            long l14 = ((PushMessage)object).retraceMsgId;
                            ((StringBuilder)object4).append(l14);
                            object = ((StringBuilder)object4).toString();
                            ((ObjectLogUtils)object2).g(object);
                            return;
                        }
                        PushUtils.z((PushMessage)object);
                        object4 = Tracker.getInstance();
                        l9 = ((PushMessage)object).messageId;
                        n10 = ((PushMessage)object).type;
                        String string3 = ((PushMessage)object).timeStamp;
                        string2 = ((PushMessage)object).rpkg;
                        String string4 = "success";
                        ((Tracker)object4).trackTarget(l9, n10, string3, string2, string4, (PushMessage)object);
                        l8 = ((PushMessage)object).messageId;
                        PushUtils.y(l8);
                        object4 = PushLogUtils.LOG;
                        object3 = new StringBuilder();
                        charSequence = "onHandleTargetMessage---> type:";
                        ((StringBuilder)object3).append((String)charSequence);
                        n9 = ((PushMessage)object).type;
                        ((StringBuilder)object3).append(n9);
                        object3 = ((StringBuilder)object3).toString();
                        ((ObjectLogUtils)object4).g(object3);
                        n11 = ((PushMessage)object).type;
                        if (n11 == n8) break block51;
                        n8 = 2;
                        if (n11 == n8) break block52;
                        n8 = 5;
                        if (n11 == n8 || n11 == (n8 = 6)) break block51;
                        int n12 = 7;
                        if (n11 != n12) {
                            object = PushLogUtils.LOG;
                            object2 = "Display message, message type is not supported";
                            ((ObjectLogUtils)object).z(object2);
                        }
                        break block53;
                    }
                    PushServiceHelper.m((PushMessage)object);
                    break block53;
                }
                if ((n8 = ((PushMessage)object).sdkShow) == 0) {
                    object2 = PushLogUtils.LOG;
                    object4 = "sdkShow no show";
                    ((ObjectLogUtils)object2).g(object4);
                    object2 = PushManager.getInstance().getPushListener();
                    if (object2 != null) {
                        object2 = PushManager.getInstance().getPushListener();
                        l8 = ((PushMessage)object).messageId;
                        n9 = ((PushMessage)object).priority;
                        object2.onPushReceive(l8, (PushMessage)object, n9);
                    }
                    object2 = Tracker.getInstance();
                    l8 = ((PushMessage)object).messageId;
                    ((Tracker)object2).trackHandleMsgErrorInfoeye(l8, "sdk_show_fail");
                    return;
                }
                l10 = System.currentTimeMillis();
                try {
                    object3 = PushLogUtils.LOG;
                }
                catch (Exception exception) {}
                charSequence = new StringBuilder();
                String string5 = "message ignoreExpire? ";
                ((StringBuilder)charSequence).append(string5);
                n10 = ((PushMessage)object).ignoreExpire;
                ((StringBuilder)charSequence).append(n10);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object3).g(charSequence);
                object3 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                string5 = "isTimeAutomatic: ";
                ((StringBuilder)charSequence).append(string5);
                n10 = PushServiceHelper.d() ? 1 : 0;
                ((StringBuilder)charSequence).append(n10 != 0);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object3).g(charSequence);
                object3 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                string5 = "message schedule time: ";
                ((StringBuilder)charSequence).append(string5);
                string5 = ((PushMessage)object).getTimeStamp();
                ((StringBuilder)charSequence).append(string5);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object3).g(charSequence);
                object3 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                string5 = "message delay: ";
                ((StringBuilder)charSequence).append(string5);
                string5 = ((PushMessage)object).getTimeStamp();
                long l15 = Long.parseLong(string5);
                l15 = l10 - l15;
                ((StringBuilder)charSequence).append(l15);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object3).g(charSequence);
                object3 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                string5 = "message ttl: ";
                ((StringBuilder)charSequence).append(string5);
                n10 = ((PushMessage)object).getMsgTtl();
                l15 = n10;
                long l16 = 1000L;
                l15 *= l16;
                ((StringBuilder)charSequence).append(l15);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object3).g(charSequence);
                int n13 = ((PushMessage)object).ignoreExpire;
                if (n13 != 0) break block50;
                object3 = PushLogUtils.LOG;
                charSequence = "message expiration check";
                ((ObjectLogUtils)object3).g(charSequence);
                n13 = PushServiceHelper.d() ? 1 : 0;
                if (n13 == 0) break block50;
                object3 = ((PushMessage)object).getTimeStamp();
                l9 = Long.parseLong((String)object3);
                l10 -= l9;
                n13 = ((PushMessage)object).getMsgTtl();
                l9 = (long)n13 * l16;
                n8 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
                if (n8 <= 0) break block50;
                object2 = PushLogUtils.LOG;
                object4 = "message expired, no show";
                ((ObjectLogUtils)object2).g(object4);
                object3 = Tracker.getInstance();
                long l17 = ((PushMessage)object).messageId;
                int n14 = ((PushMessage)object).type;
                string2 = ((PushMessage)object).timeStamp;
                boolean bl = true;
                int n15 = 999;
                ((Tracker)object3).trackShow(l17, n14, string2, bl, n15);
                return;
            }
            if ((n8 = (int)(((PushManager)(object2 = PushManager.getInstance())).getNotificationSwitch() ? 1 : 0)) == 0) {
                object2 = Tracker.getInstance();
                l8 = ((PushMessage)object).messageId;
                ((Tracker)object2).trackHandleMsgErrorInfoeye(l8, "noti_off");
                PushLogUtils.LOG.g("notification switch is off, do not show noti");
                return;
            }
            n8 = BitmapDownloadUtils.a((PushMessage)object) ? 1 : 0;
            if (n8 != 0) {
                object2 = new PushServiceHelper$a();
                BitmapDownloadUtils.b((PushMessage)object, (BitmapDownloadUtils$a)object2);
            } else {
                n8 = 0;
                object2 = null;
                PushServiceHelper.k((PushMessage)object, null);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void j(Intent object) {
        Object object2 = Tracker.getInstance();
        Object object3 = "start";
        ((Tracker)object2).trackTokenUpdateProcess((String)object3);
        if (object == null) {
            return;
        }
        object2 = "TOKEN";
        boolean bl = TextUtils.isEmpty((CharSequence)(object = ((Intent)object).getStringExtra((String)object2)));
        if (bl) {
            PushLogUtils.LOG.z("Initialize token to empty");
            return;
        }
        try {
            object2 = qk.a.a();
            if (object2 == null) {
                return;
            }
            object2 = a;
        }
        catch (Exception exception) {
            return;
        }
        object3 = new StringBuilder();
        String string2 = "Initialize push_token\uff0c packageName:";
        ((StringBuilder)object3).append(string2);
        string2 = e.f();
        ((StringBuilder)object3).append(string2);
        string2 = ", token\uff1a";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object);
        object3 = PushRepository.getInstance();
        string2 = "push_token";
        String string3 = "";
        object3 = ((PushRepository)object3).getSpValue(string2, string3);
        object3 = (String)object3;
        boolean bl2 = ((String)object).equals(object3);
        if (bl2) {
            object3 = PushRepository.getInstance();
            string2 = "push_client_id";
            string3 = "";
            object3 = ((PushRepository)object3).getSpValue(string2, string3);
            bl2 = TextUtils.isEmpty((CharSequence)(object3 = (CharSequence)object3));
            if (!bl2) {
                object = Tracker.getInstance();
                object3 = "same";
                ((Tracker)object).trackTokenUpdateProcess((String)object3);
                object = PushLogUtils.LOG;
                object3 = "token does not need to report without modification";
                ((ObjectLogUtils)object).g(object3);
                PushUtils.w();
                object = "sp_push";
                object = f.e((String)object);
                object3 = "update_token_time";
                long l8 = System.currentTimeMillis();
                ((f)object).o((String)object3, l8);
                // MONITOREXIT : object2
                return;
            }
        }
        object3 = Tracker.getInstance();
        string2 = "update";
        ((Tracker)object3).trackTokenUpdateProcess(string2);
        object3 = PushLogUtils.LOG;
        string2 = "token updated, do network request";
        ((ObjectLogUtils)object3).g(string2);
        object3 = "sp_push";
        try {
            object3 = f.e((String)object3);
            string2 = "update_token_time";
            long l9 = System.currentTimeMillis();
            ((f)object3).o(string2, l9);
        }
        catch (Exception exception) {}
        object3 = PushRepository.getInstance();
        ((PushRepository)object3).updateNewToken((String)object);
        PushServiceHelper.e();
        try {
            object = qk.a.a();
            u.b((Context)object);
            // MONITOREXIT : object2
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void k(PushMessage pushMessage, HashMap object) {
        Object object2 = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        String string2 = "display messages\uff0cmessage\uff1a";
        charSequence.append(string2);
        charSequence.append(pushMessage);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object2).g(charSequence);
        if (pushMessage == null) {
            return;
        }
        try {
            z.g(pushMessage, (HashMap)object);
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            object2 = new StringBuilder();
            charSequence = "Notification show exception:";
            ((StringBuilder)object2).append((String)charSequence);
            String string3 = exception.getMessage();
            ((StringBuilder)object2).append(string3);
            string3 = ((StringBuilder)object2).toString();
            ((ObjectLogUtils)object).i(string3);
        }
    }

    private static void l(List list2) {
        PushServiceHelper$2 pushServiceHelper$2 = new PushServiceHelper$2();
        Collections.sort(list2, pushServiceHelper$2);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void m(PushMessage object) {
        Class<PushServiceHelper> clazz = PushServiceHelper.class;
        synchronized (clazz) {
            Throwable throwable2;
            block9: {
                Exception exception222;
                block10: {
                    block8: {
                        Object object2;
                        block7: {
                            block6: {
                                String string2;
                                object2 = ((PushMessage)object).packageName;
                                boolean bl = TextUtils.isEmpty((CharSequence)object2);
                                if (bl) {
                                    object2 = com.transsion.core.utils.a.a();
                                    ((PushMessage)object).packageName = object2;
                                }
                                if (bl = ((String)(object2 = ((PushMessage)object).packageName)).equals(string2 = com.transsion.core.utils.a.a())) break block6;
                                return;
                            }
                            try {
                                object2 = PushManager.getInstance();
                                object2 = ((PushManager)object2).getPushListener();
                                if (object2 == null) break block7;
                                object2 = PushManager.getInstance();
                                object2 = ((PushManager)object2).getPushListener();
                                long l8 = ((PushMessage)object).messageId;
                                String string3 = ((PushMessage)object).transData;
                                int n8 = ((PushMessage)object).priority;
                                object2.onMessageReceive(l8, string3, n8);
                                break block8;
                            }
                            catch (Throwable throwable2) {
                                break block9;
                            }
                            catch (Exception exception222) {
                                break block10;
                            }
                        }
                        object = "PUSH_";
                        object2 = "tpush listener is not registered";
                        Log.e((String)object, (String)object2);
                    }
                    return;
                }
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                String string4 = "transmitMessage---> e:";
                stringBuilder.append(string4);
                String string5 = exception222.getMessage();
                stringBuilder.append(string5);
                string5 = stringBuilder.toString();
                objectLogUtils.i(string5);
                return;
            }
            throw throwable2;
        }
    }
}

