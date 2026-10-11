package com.transsion.push.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.PushConstants;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.BitmapDownloadUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.u;
import com.transsion.push.utils.v;
import com.transsion.push.utils.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* compiled from: source */
public final class PushServiceHelper {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f59770a = new Object();

    /* compiled from: source */
    class a implements BitmapDownloadUtils.a {
        a() {
        }

        public void a(PushMessage pushMessage, HashMap hashMap) {
            PushServiceHelper.k(pushMessage, hashMap);
        }
    }

    private static List b(String str, NotificationManager notificationManager) {
        Bundle bundle;
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            Notification notification = statusBarNotification.getNotification();
            if (!(notification == null || (bundle = notification.extras) == null || !bundle.getBoolean(PushConstants.EXTRA_PUSH_FROM_TPUSH_NOTI))) {
                if (notification.getGroup() == null && TextUtils.isEmpty(str)) {
                    arrayList.add(statusBarNotification);
                } else if (notification.getGroup() != null && notification.getGroup().equals(str)) {
                    arrayList.add(statusBarNotification);
                }
            }
        }
        return arrayList;
    }

    public static void c(PushMessage pushMessage, NotificationManager notificationManager) {
        int i11;
        List b11;
        if (pushMessage != null && notificationManager != null) {
            try {
                i11 = Integer.parseInt(pushMessage.groupMaxCount);
            } catch (Exception unused) {
                i11 = 0;
            }
            if (i11 > 0 && (b11 = b(pushMessage.groupId, notificationManager)) != null && b11.size() >= i11) {
                int size = b11.size() - i11;
                l(b11);
                for (int i12 = 0; i12 <= size; i12++) {
                    try {
                        notificationManager.cancel(((StatusBarNotification) b11.get((b11.size() - 1) - i12)).getId());
                    } catch (Exception e11) {
                        PushLogUtils.LOG.i("handle max limit message fail, e:" + e11.getMessage());
                    }
                }
            }
        }
    }

    public static boolean d() {
        if (qk.a.a() != null && Settings.Global.getInt(qk.a.a().getContentResolver(), "auto_time", 0) == 1) {
            return true;
        }
        return false;
    }

    private static void e() {
        try {
            if (!PushRepository.getInstance().isReported()) {
                PushRepository.getInstance().syncActive();
                PushLogUtils.LOG.g(" active reporting");
            }
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("handle sync active exception,e:" + e11.getMessage());
        }
    }

    public static void f(Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra(PushConstants.EXTRA_PUSH_SERVICE_TYPE);
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("PushJobIntentService ---> onHandleWork, type:" + stringExtra);
            if (stringExtra != null) {
                char c11 = 65535;
                switch (stringExtra.hashCode()) {
                    case -1952558746:
                        if (stringExtra.equals(PushConstants.PUSH_SERVICE_TYPE_SYNC_CONFIG)) {
                            c11 = 0;
                            break;
                        }
                        break;
                    case 3237136:
                        if (stringExtra.equals("init")) {
                            c11 = 1;
                            break;
                        }
                        break;
                    case 110541305:
                        if (stringExtra.equals("token")) {
                            c11 = 2;
                            break;
                        }
                        break;
                    case 711171229:
                        if (stringExtra.equals(PushConstants.PUSH_SERVICE_TYPE_FORCE_UPDATE)) {
                            c11 = 3;
                            break;
                        }
                        break;
                    case 954925063:
                        if (stringExtra.equals("message")) {
                            c11 = 4;
                            break;
                        }
                        break;
                }
                switch (c11) {
                    case 0:
                        h(intent);
                        return;
                    case 1:
                        return;
                    case 2:
                        j(intent);
                        return;
                    case 3:
                        e();
                        return;
                    case 4:
                        i(intent);
                        return;
                    default:
                        PushLogUtils.LOG.z("service type error");
                        return;
                }
            }
        }
    }

    private static void g() {
        Tracker.getInstance().trackActiveSyncProcess();
        PushLogUtils.LOG.g("onHandleSyncActive");
        if (PushUtils.p()) {
            PushLogUtils.LOG.g("onHandleSyncActive force update");
            e();
            return;
        }
        try {
            if (PushUtils.r()) {
                PushLogUtils.LOG.g("tpms sync");
                if (u.b(qk.a.a())) {
                    u.c(qk.a.a());
                    PushRepository.getInstance().saveTpmsReportTime(System.currentTimeMillis() + 86400000);
                }
            }
            if (PushUtils.q() && !u.b(qk.a.a())) {
                PushRepository.getInstance().syncActive();
            }
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("handle sync active exception,e:" + e11.getMessage());
        }
    }

    private static void h(Intent intent) {
        if (intent != null) {
            g();
        }
    }

    private static void i(Intent intent) {
        PushLogUtils.LOG.g("onHandleTargetMessage--->");
        if (intent == null) {
            Tracker.getInstance().trackHandleMsgErrorInfoeye(0, "intent_null");
            PushLogUtils.LOG.g("onHandleTargetMessage---> intent is null");
            return;
        }
        PushMessage i11 = PushUtils.i(intent);
        if (i11 == null) {
            Tracker.getInstance().trackHandleMsgErrorInfoeye(0, "msg_null");
            PushLogUtils.LOG.g("onHandleTargetMessage---> message is null");
        } else if (v.h()) {
            Tracker.getInstance().trackHandleMsgErrorInfoeye(i11.messageId, "self_destroy");
            PushLogUtils.LOG.z("push self-destroying");
        } else if (!PushUtils.a(i11, 1)) {
            Tracker.getInstance().trackHandleMsgErrorInfoeye(i11.messageId, "check_fail");
            PushLogUtils.LOG.g("onHandleTargetMessage---> checkMessage return ");
        } else if (PushUtils.u(i11)) {
            Tracker.getInstance().trackHandleMsgErrorInfoeye(i11.messageId, "msg_retreat");
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("onHandleTargetMessage---> retraceMessage return, retrace msgId:" + i11.retraceMsgId);
        } else {
            PushUtils.z(i11);
            Tracker.getInstance().trackTarget(i11.messageId, i11.type, i11.timeStamp, i11.rpkg, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, i11);
            PushUtils.y(i11.messageId);
            ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
            objectLogUtils2.g("onHandleTargetMessage---> type:" + i11.type);
            int i12 = i11.type;
            if (i12 != 1) {
                if (i12 == 2) {
                    m(i11);
                    return;
                } else if (!(i12 == 5 || i12 == 6)) {
                    if (i12 != 7) {
                        PushLogUtils.LOG.z("Display message, message type is not supported");
                        return;
                    }
                    return;
                }
            }
            if (i11.sdkShow == 0) {
                PushLogUtils.LOG.g("sdkShow no show");
                if (PushManager.getInstance().getPushListener() != null) {
                    PushManager.getInstance().getPushListener().onPushReceive(i11.messageId, i11, i11.priority);
                }
                Tracker.getInstance().trackHandleMsgErrorInfoeye(i11.messageId, "sdk_show_fail");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            try {
                ObjectLogUtils objectLogUtils3 = PushLogUtils.LOG;
                objectLogUtils3.g("message ignoreExpire? " + i11.ignoreExpire);
                ObjectLogUtils objectLogUtils4 = PushLogUtils.LOG;
                objectLogUtils4.g("isTimeAutomatic: " + d());
                ObjectLogUtils objectLogUtils5 = PushLogUtils.LOG;
                objectLogUtils5.g("message schedule time: " + i11.getTimeStamp());
                ObjectLogUtils objectLogUtils6 = PushLogUtils.LOG;
                objectLogUtils6.g("message delay: " + (currentTimeMillis - Long.parseLong(i11.getTimeStamp())));
                ObjectLogUtils objectLogUtils7 = PushLogUtils.LOG;
                objectLogUtils7.g("message ttl: " + (((long) i11.getMsgTtl()) * 1000));
                if (i11.ignoreExpire == 0) {
                    PushLogUtils.LOG.g("message expiration check");
                    if (d() && currentTimeMillis - Long.parseLong(i11.getTimeStamp()) > ((long) i11.getMsgTtl()) * 1000) {
                        PushLogUtils.LOG.g("message expired, no show");
                        Tracker.getInstance().trackShow(i11.messageId, i11.type, i11.timeStamp, true, DescriptorProtos$Edition.EDITION_PROTO3_VALUE);
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            if (!PushManager.getInstance().getNotificationSwitch()) {
                Tracker.getInstance().trackHandleMsgErrorInfoeye(i11.messageId, "noti_off");
                PushLogUtils.LOG.g("notification switch is off, do not show noti");
            } else if (BitmapDownloadUtils.a(i11)) {
                BitmapDownloadUtils.b(i11, new a());
            } else {
                k(i11, (HashMap) null);
            }
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x00b0 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00c1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void j(android.content.Intent r5) {
        /*
            com.transsion.push.tracker.Tracker r0 = com.transsion.push.tracker.Tracker.getInstance()
            java.lang.String r1 = "start"
            r0.trackTokenUpdateProcess(r1)
            if (r5 != 0) goto L_0x000c
            return
        L_0x000c:
            java.lang.String r0 = "TOKEN"
            java.lang.String r5 = r5.getStringExtra(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L_0x0020
            com.transsion.core.log.ObjectLogUtils r5 = com.transsion.push.utils.PushLogUtils.LOG
            java.lang.String r0 = "Initialize token to empty"
            r5.z(r0)
            return
        L_0x0020:
            android.content.Context r0 = qk.a.a()     // Catch:{ Exception -> 0x00c5 }
            if (r0 != 0) goto L_0x0027
            return
        L_0x0027:
            java.lang.Object r0 = f59770a
            monitor-enter(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x008f }
            r1.<init>()     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "Initialize push_token， packageName:"
            r1.append(r2)     // Catch:{ all -> 0x008f }
            java.lang.String r2 = com.transsion.push.utils.e.f()     // Catch:{ all -> 0x008f }
            r1.append(r2)     // Catch:{ all -> 0x008f }
            java.lang.String r2 = ", token："
            r1.append(r2)     // Catch:{ all -> 0x008f }
            r1.append(r5)     // Catch:{ all -> 0x008f }
            com.transsion.push.config.PushRepository r1 = com.transsion.push.config.PushRepository.getInstance()     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "push_token"
            java.lang.String r3 = ""
            java.lang.Object r1 = r1.getSpValue(r2, r3)     // Catch:{ all -> 0x008f }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x008f }
            boolean r1 = r5.equals(r1)     // Catch:{ all -> 0x008f }
            if (r1 == 0) goto L_0x0091
            com.transsion.push.config.PushRepository r1 = com.transsion.push.config.PushRepository.getInstance()     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "push_client_id"
            java.lang.String r3 = ""
            java.lang.Object r1 = r1.getSpValue(r2, r3)     // Catch:{ all -> 0x008f }
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch:{ all -> 0x008f }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x008f }
            if (r1 != 0) goto L_0x0091
            com.transsion.push.tracker.Tracker r5 = com.transsion.push.tracker.Tracker.getInstance()     // Catch:{ all -> 0x008f }
            java.lang.String r1 = "same"
            r5.trackTokenUpdateProcess(r1)     // Catch:{ all -> 0x008f }
            com.transsion.core.log.ObjectLogUtils r5 = com.transsion.push.utils.PushLogUtils.LOG     // Catch:{ all -> 0x008f }
            java.lang.String r1 = "token does not need to report without modification"
            r5.g(r1)     // Catch:{ all -> 0x008f }
            com.transsion.push.utils.PushUtils.w()     // Catch:{ all -> 0x008f }
            java.lang.String r5 = "sp_push"
            com.transsion.core.utils.f r5 = com.transsion.core.utils.f.e(r5)     // Catch:{ all -> 0x008f }
            java.lang.String r1 = "update_token_time"
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x008f }
            r5.o(r1, r2)     // Catch:{ all -> 0x008f }
            monitor-exit(r0)     // Catch:{ all -> 0x008f }
            return
        L_0x008f:
            r5 = move-exception
            goto L_0x00c3
        L_0x0091:
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "update"
            r1.trackTokenUpdateProcess(r2)     // Catch:{ all -> 0x008f }
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.push.utils.PushLogUtils.LOG     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "token updated, do network request"
            r1.g(r2)     // Catch:{ all -> 0x008f }
            java.lang.String r1 = "sp_push"
            com.transsion.core.utils.f r1 = com.transsion.core.utils.f.e(r1)     // Catch:{ Exception -> 0x00b0 }
            java.lang.String r2 = "update_token_time"
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00b0 }
            r1.o(r2, r3)     // Catch:{ Exception -> 0x00b0 }
        L_0x00b0:
            com.transsion.push.config.PushRepository r1 = com.transsion.push.config.PushRepository.getInstance()     // Catch:{ all -> 0x008f }
            r1.updateNewToken(r5)     // Catch:{ all -> 0x008f }
            e()     // Catch:{ all -> 0x008f }
            android.content.Context r5 = qk.a.a()     // Catch:{ Exception -> 0x00c1 }
            com.transsion.push.utils.u.b(r5)     // Catch:{ Exception -> 0x00c1 }
        L_0x00c1:
            monitor-exit(r0)     // Catch:{ all -> 0x008f }
            return
        L_0x00c3:
            monitor-exit(r0)     // Catch:{ all -> 0x008f }
            throw r5
        L_0x00c5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.service.PushServiceHelper.j(android.content.Intent):void");
    }

    /* access modifiers changed from: private */
    public static void k(PushMessage pushMessage, HashMap hashMap) {
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        objectLogUtils.g("display messages，message：" + pushMessage);
        if (pushMessage != null) {
            try {
                z.g(pushMessage, hashMap);
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
                objectLogUtils2.i("Notification show exception:" + e11.getMessage());
            }
        }
    }

    private static void l(List list) {
        Collections.sort(list, new Comparator<StatusBarNotification>() {
            public int compare(StatusBarNotification statusBarNotification, StatusBarNotification statusBarNotification2) {
                return (int) (statusBarNotification2.getPostTime() - statusBarNotification.getPostTime());
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0048, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized void m(com.transsion.push.bean.PushMessage r5) {
        /*
            java.lang.Class<com.transsion.push.service.PushServiceHelper> r0 = com.transsion.push.service.PushServiceHelper.class
            monitor-enter(r0)
            java.lang.String r1 = r5.packageName     // Catch:{ Exception -> 0x0014 }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0014 }
            if (r1 == 0) goto L_0x0016
            java.lang.String r1 = com.transsion.core.utils.a.a()     // Catch:{ Exception -> 0x0014 }
            r5.packageName = r1     // Catch:{ Exception -> 0x0014 }
            goto L_0x0016
        L_0x0012:
            r5 = move-exception
            goto L_0x0065
        L_0x0014:
            r5 = move-exception
            goto L_0x0049
        L_0x0016:
            java.lang.String r1 = r5.packageName     // Catch:{ Exception -> 0x0014 }
            java.lang.String r2 = com.transsion.core.utils.a.a()     // Catch:{ Exception -> 0x0014 }
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x0014 }
            if (r1 != 0) goto L_0x0024
            monitor-exit(r0)
            return
        L_0x0024:
            com.transsion.push.PushManager r1 = com.transsion.push.PushManager.getInstance()     // Catch:{ all -> 0x0012 }
            com.transsion.push.TPushListener r1 = r1.getPushListener()     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0040
            com.transsion.push.PushManager r1 = com.transsion.push.PushManager.getInstance()     // Catch:{ all -> 0x0012 }
            com.transsion.push.TPushListener r1 = r1.getPushListener()     // Catch:{ all -> 0x0012 }
            long r2 = r5.messageId     // Catch:{ all -> 0x0012 }
            java.lang.String r4 = r5.transData     // Catch:{ all -> 0x0012 }
            int r5 = r5.priority     // Catch:{ all -> 0x0012 }
            r1.onMessageReceive(r2, r4, r5)     // Catch:{ all -> 0x0012 }
            goto L_0x0047
        L_0x0040:
            java.lang.String r5 = "PUSH_"
            java.lang.String r1 = "tpush listener is not registered"
            android.util.Log.e(r5, r1)     // Catch:{ all -> 0x0012 }
        L_0x0047:
            monitor-exit(r0)
            return
        L_0x0049:
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.push.utils.PushLogUtils.LOG     // Catch:{ all -> 0x0012 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0012 }
            r2.<init>()     // Catch:{ all -> 0x0012 }
            java.lang.String r3 = "transmitMessage---> e:"
            r2.append(r3)     // Catch:{ all -> 0x0012 }
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x0012 }
            r2.append(r5)     // Catch:{ all -> 0x0012 }
            java.lang.String r5 = r2.toString()     // Catch:{ all -> 0x0012 }
            r1.i(r5)     // Catch:{ all -> 0x0012 }
            monitor-exit(r0)
            return
        L_0x0065:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.service.PushServiceHelper.m(com.transsion.push.bean.PushMessage):void");
    }
}
