package com.transsion.push.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.google.firebase.messaging.c;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.f;
import com.transsion.json.b;
import com.transsion.push.PushConstants;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushConfig;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import qk.a;

/* compiled from: source */
public final class PushUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final List f59773a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private static AtomicBoolean f59774b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private static Map f59775c = new LinkedHashMap<Long, PushMessage>(16, 0.75f, false) {
        /* access modifiers changed from: protected */
        public boolean removeEldestEntry(Map.Entry<Long, PushMessage> entry) {
            if (size() > 100) {
                return true;
            }
            return false;
        }
    };

    public static void A(long j11) {
        String i11 = f.e(PushConstants.SP_FILENAME).i(PushConstants.SP_KEY_PUSHUI_RETRACE_MESSAGE_IDS);
        if (!i11.contains(String.valueOf(j11))) {
            String str = i11 + " " + j11;
            if (str.length() > 1024) {
                str = str.substring(256);
            }
            try {
                f.e(PushConstants.SP_FILENAME).p(PushConstants.SP_KEY_PUSHUI_RETRACE_MESSAGE_IDS, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void B(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(PushConstants.EXTRA_PUSH_SERVICE_TYPE, "token");
            bundle.putString(PushConstants.EXTRA_TOKEN, str);
            Tracker.getInstance().trackTokenUpdateInit();
            ServiceUtils.startJobThread(a.a(), bundle);
        } catch (Exception unused) {
        }
    }

    public static boolean a(PushMessage pushMessage, int i11) {
        PushMessage pushMessage2 = pushMessage;
        int i12 = i11;
        if (pushMessage2 == null) {
            PushLogUtils.LOG.z("Transparent page, empty message");
            return false;
        }
        int i13 = pushMessage2.type;
        if (i13 != 1 && i13 != 5 && i13 != 2 && i13 != 6 && i13 != 7) {
            PushLogUtils.LOG.i("Message type is not supported");
            if (i12 == 0) {
                Tracker.getInstance().trackMessage(pushMessage2.messageId, pushMessage2.type, pushMessage2.timeStamp, "fail", 4);
            } else {
                Tracker.getInstance().trackTarget(pushMessage2.messageId, pushMessage2.type, pushMessage2.timeStamp, pushMessage2.rpkg, "fail");
            }
            return false;
        } else if (k(pushMessage2.messageId)) {
            if (i12 == 1 && !TextUtils.isEmpty(pushMessage2.packageName) && !pushMessage2.packageName.equals(pushMessage2.rpkg)) {
                Tracker.getInstance().trackTarget(pushMessage2.messageId, pushMessage2.type, pushMessage2.timeStamp, pushMessage2.rpkg, "handled");
            }
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("The message has been handled, msgId:" + pushMessage2.messageId + ", rpkg:" + pushMessage2.rpkg);
            return false;
        } else if (i12 == 1 || f0.a(pushMessage2.packageName)) {
            return true;
        } else {
            PushLogUtils.LOG.z("Package Name No longer appMap");
            Tracker.getInstance().trackMessage(pushMessage2.messageId, pushMessage2.type, pushMessage2.timeStamp, "fail", 1);
            return false;
        }
    }

    public static void b(long j11) {
        f59775c.remove(Long.valueOf(j11));
    }

    public static Bitmap c(PackageManager packageManager, String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return d(packageManager, str);
        }
        try {
            return ((BitmapDrawable) packageManager.getApplicationIcon(str)).getBitmap();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Bitmap d(PackageManager packageManager, String str) {
        try {
            Drawable applicationIcon = packageManager.getApplicationIcon(str);
            if (applicationIcon instanceof BitmapDrawable) {
                return ((BitmapDrawable) applicationIcon).getBitmap();
            }
            if (!c.a(applicationIcon)) {
                return null;
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{b0.a(applicationIcon).getBackground(), b0.a(applicationIcon).getForeground()});
            Bitmap createBitmap = Bitmap.createBitmap(layerDrawable.getIntrinsicWidth(), layerDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            layerDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            layerDrawable.draw(canvas);
            return createBitmap;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static String e() {
        String str = (String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_APP_ID, "");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            str = a.a().getPackageManager().getApplicationInfo(a.a().getPackageName(), 128).metaData.getString(PushConstants.TPUSH_APP_ID);
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
        }
        if (!TextUtils.isEmpty(str)) {
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static String f() {
        String str = (String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_APP_KEY, "");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            str = a.a().getPackageManager().getApplicationInfo(a.a().getPackageName(), 128).metaData.getString(PushConstants.TPUSH_APP_KEY);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (!TextUtils.isEmpty(str)) {
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str);
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static Bitmap g(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return c(packageManager, str);
            }
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("getApplicationIcon e" + e11);
        }
        PushLogUtils.LOG.g("getApplicationIcon id error");
        return null;
    }

    public static String h(Context context, PushMessage pushMessage) {
        if (!TextUtils.isEmpty(pushMessage.appName)) {
            return pushMessage.appName;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(pushMessage.packageName, 0).applicationInfo.loadLabel(packageManager).toString();
            }
            return "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static PushMessage i(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            return (PushMessage) b.a(intent.getStringExtra("message"), PushMessage.class);
        } catch (Exception unused) {
            PushLogUtils.LOG.i("Notification service message is empty");
            return null;
        }
    }

    public static boolean j(long j11) {
        try {
            String i11 = f.e(PushConstants.SP_FILENAME).i(PushConstants.SP_KEY_PUSHUI_CLICK_MESSAGE_IDS);
            if (TextUtils.isEmpty(i11)) {
                return false;
            }
            return i11.contains(String.valueOf(j11));
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean k(long j11) {
        try {
            String i11 = f.e(PushConstants.SP_FILENAME).i(PushConstants.SP_KEY_PUSHUI_MESSAGE_IDS);
            if (TextUtils.isEmpty(i11)) {
                return false;
            }
            return i11.contains(String.valueOf(j11));
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean l(long j11) {
        try {
            String i11 = f.e(PushConstants.SP_FILENAME).i(PushConstants.SP_KEY_PUSHUI_RETRACE_MESSAGE_IDS);
            if (TextUtils.isEmpty(i11)) {
                return false;
            }
            return i11.contains(String.valueOf(j11));
        } catch (Exception unused) {
            return false;
        }
    }

    public static PushMessage m(long j11) {
        if (Build.VERSION.SDK_INT >= 24) {
            return (PushMessage) f59775c.getOrDefault(Long.valueOf(j11), (Object) null);
        }
        return null;
    }

    public static void n() {
        String str;
        boolean z10;
        String str2;
        boolean z11;
        PackageManager.NameNotFoundException nameNotFoundException;
        String str3;
        String str4 = "";
        boolean z12 = false;
        try {
            ApplicationInfo applicationInfo = a.a().getPackageManager().getApplicationInfo(a.a().getPackageName(), 128);
            z10 = applicationInfo.metaData.getBoolean(PushConstants.TPUSH_OPEN_DEBUG);
            try {
                str = applicationInfo.metaData.getString(PushConstants.TPUSH_APP_ID);
            } catch (PackageManager.NameNotFoundException e11) {
                e = e11;
                z11 = z10;
                nameNotFoundException = e;
                str3 = str4;
                nameNotFoundException.printStackTrace();
                z10 = z11;
                str = str4;
                str2 = str3;
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str2);
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_ISDEBUG, Boolean.valueOf(z10));
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_IS_TEST_ENV, Boolean.valueOf(z12));
            }
            try {
                str2 = applicationInfo.metaData.getString(PushConstants.TPUSH_APP_KEY);
                z12 = applicationInfo.metaData.getBoolean(PushConstants.TPUSH_TEST_ENV);
            } catch (PackageManager.NameNotFoundException e12) {
                PackageManager.NameNotFoundException nameNotFoundException2 = e12;
                str3 = str4;
                str4 = str;
                z11 = z10;
                nameNotFoundException = nameNotFoundException2;
                nameNotFoundException.printStackTrace();
                z10 = z11;
                str = str4;
                str2 = str3;
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str2);
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_ISDEBUG, Boolean.valueOf(z10));
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_IS_TEST_ENV, Boolean.valueOf(z12));
            }
        } catch (PackageManager.NameNotFoundException e13) {
            e = e13;
            z11 = false;
            nameNotFoundException = e;
            str3 = str4;
            nameNotFoundException.printStackTrace();
            z10 = z11;
            str = str4;
            str2 = str3;
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str2);
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_ISDEBUG, Boolean.valueOf(z10));
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_IS_TEST_ENV, Boolean.valueOf(z12));
        }
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_ID, str);
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_KEY, str2);
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_ISDEBUG, Boolean.valueOf(z10));
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_IS_TEST_ENV, Boolean.valueOf(z12));
    }

    public static boolean o() {
        return ((Boolean) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_ISDEBUG, Boolean.FALSE)).booleanValue();
    }

    public static boolean p() {
        boolean isReported = PushRepository.getInstance().isReported();
        if (TextUtils.isEmpty((String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_CLIENT_ID, "")) || !isReported) {
            return true;
        }
        return false;
    }

    public static boolean q() {
        long reportTime = PushRepository.getInstance().getReportTime();
        long currentTimeMillis = System.currentTimeMillis() - reportTime;
        long currentTimeMillis2 = System.currentTimeMillis() - (reportTime - v.b());
        if (currentTimeMillis > 0 || currentTimeMillis2 < 0) {
            return true;
        }
        return false;
    }

    public static boolean r() {
        if (System.currentTimeMillis() - PushRepository.getInstance().getLastTpmsReportTime() > 0) {
            return true;
        }
        return false;
    }

    public static boolean s() {
        return ((Boolean) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_IS_TEST_ENV, Boolean.FALSE)).booleanValue();
    }

    public static boolean t() {
        long longValue = ((Long) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_TRACKER_REPORT_TIME, -1L)).longValue();
        long currentTimeMillis = System.currentTimeMillis() - longValue;
        long currentTimeMillis2 = System.currentTimeMillis() - (longValue - v.f());
        if (currentTimeMillis > 0 || currentTimeMillis2 < 0) {
            return true;
        }
        return false;
    }

    public static boolean u(PushMessage pushMessage) {
        int i11 = pushMessage.type;
        if (i11 == 7) {
            boolean k11 = k(pushMessage.retraceMsgId);
            boolean j11 = j(pushMessage.retraceMsgId);
            if (k11 && !j11) {
                r.a(pushMessage.retraceMsgId);
                try {
                    Tracker.getInstance().trackShow(pushMessage.retraceMsgId, 7, String.valueOf(System.currentTimeMillis()), NotificationAssistUtils.isOpenNotification(a.a()), 0);
                } catch (Exception unused) {
                }
            }
            A(pushMessage.retraceMsgId);
            if (!k11 || j11) {
                return false;
            }
            return true;
        } else if (i11 != 1) {
            return false;
        } else {
            boolean l11 = l(pushMessage.messageId);
            if (l11) {
                Tracker.getInstance().trackShow(pushMessage.messageId, 7, String.valueOf(System.currentTimeMillis()), NotificationAssistUtils.isOpenNotification(a.a()), 0);
            }
            return l11;
        }
    }

    public static void v(PushConfig pushConfig) {
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_CLOSE_JOB_SERVICE, Boolean.valueOf(pushConfig.isCloseJobService()));
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_CHECK_INTERVAL, Integer.valueOf(Math.min(Math.max(pushConfig.getCheckInterval(), DescriptorProtos$Edition.EDITION_LEGACY_VALUE), 43200)));
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_MOBILE_UPLOAD_INTERVAL, Integer.valueOf(Math.min(Math.max(pushConfig.getMobileUploadInterval(), 7200), 43200)));
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_APP_UPLOAD_INTERVAL, Integer.valueOf(Math.min(Math.max(pushConfig.getUploadInterval(), 7200), 43200)));
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_GROUP_ID, pushConfig.getGroupId());
        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_MAX_NOTIFICATION_COUNT, Integer.valueOf(Math.min(pushConfig.getMaxNotificationCount(), 60)));
    }

    public static void w() {
        try {
            String str = (String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_CLIENT_ID, "");
            String str2 = (String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_FCM_TOKEN, "");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                if (!f59774b.get()) {
                    if (PushManager.getInstance().getPushListener() != null) {
                        PushManager.getInstance().getPushListener().onSdkInitSuccess(str, str2);
                        f59774b.set(true);
                        return;
                    }
                    Log.e(PushLogUtils.TAG, "tpush listener is not registered");
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void x(long j11) {
        try {
            String i11 = f.e(PushConstants.SP_FILENAME).i(PushConstants.SP_KEY_PUSHUI_CLICK_MESSAGE_IDS);
            if (!i11.contains(String.valueOf(j11))) {
                String str = i11 + " " + j11;
                if (str.length() > 1024) {
                    str = str.substring(256);
                }
                f.e(PushConstants.SP_FILENAME).p(PushConstants.SP_KEY_PUSHUI_CLICK_MESSAGE_IDS, str);
            }
        } catch (Exception unused) {
        }
    }

    public static void y(long j11) {
        String i11 = f.e(PushConstants.SP_FILENAME).i(PushConstants.SP_KEY_PUSHUI_MESSAGE_IDS);
        if (!i11.contains(String.valueOf(j11))) {
            String str = i11 + " " + j11;
            if (str.length() > 1024) {
                str = str.substring(256);
            }
            try {
                f.e(PushConstants.SP_FILENAME).p(PushConstants.SP_KEY_PUSHUI_MESSAGE_IDS, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void z(PushMessage pushMessage) {
        f59775c.put(Long.valueOf(pushMessage.getMessageId()), pushMessage);
    }
}
