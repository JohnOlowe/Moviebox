/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.c;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.f;
import com.transsion.json.b;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushConfig;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.NotificationAssistUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.a0;
import com.transsion.push.utils.b0;
import com.transsion.push.utils.c0;
import com.transsion.push.utils.d0;
import com.transsion.push.utils.f0;
import com.transsion.push.utils.r;
import com.transsion.push.utils.v;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import qk.a;

public final class PushUtils {
    private static final List a;
    private static AtomicBoolean b;
    private static Map c;

    static {
        Serializable serializable;
        a = serializable = new Serializable();
        serializable = new Serializable(false);
        b = serializable;
        serializable = new Serializable(16, 0.75f, false);
        c = serializable;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void A(long l8) {
        f f9;
        CharSequence charSequence;
        String string2 = "sp_push";
        Object object = f.e(string2);
        String string3 = "pushui_retrace_message_ids";
        boolean bl = ((String)(object = ((f)object).i(string3))).contains(charSequence = String.valueOf(l8));
        if (bl) {
            return;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object);
        object = " ";
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(l8);
        String string4 = ((StringBuilder)charSequence).toString();
        int n8 = string4.length();
        int n9 = 1024;
        if (n8 > n9) {
            n8 = 256;
            string4 = string4.substring(n8);
        }
        try {
            f9 = f.e(string2);
        }
        catch (Exception exception) {
            return;
        }
        f9.p(string3, string4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void B(String object) {
        String string2;
        String string3;
        Bundle bundle;
        try {
            bundle = new Bundle();
            string3 = "service_type";
            string2 = "token";
        }
        catch (Exception exception) {
            return;
        }
        bundle.putString(string3, string2);
        string3 = "TOKEN";
        bundle.putString(string3, (String)object);
        object = Tracker.getInstance();
        ((Tracker)object).trackTokenUpdateInit();
        object = qk.a.a();
        ServiceUtils.startJobThread((Context)object, bundle);
    }

    public static boolean a(PushMessage pushMessage, int n8) {
        int n9;
        Object object = pushMessage;
        int n10 = n8;
        if (pushMessage == null) {
            PushLogUtils.LOG.z("Transparent page, empty message");
            return false;
        }
        int n11 = pushMessage.type;
        int n12 = 1;
        if (n11 != n12 && n11 != (n9 = 5) && n11 != (n9 = 2) && n11 != (n9 = 6) && n11 != (n9 = 7)) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            String string2 = "Message type is not supported";
            objectLogUtils.i(string2);
            if (n8 == 0) {
                Tracker tracker = Tracker.getInstance();
                long l8 = pushMessage.messageId;
                int n13 = pushMessage.type;
                String string3 = pushMessage.timeStamp;
                String string4 = "fail";
                int n14 = 4;
                tracker.trackMessage(l8, n13, string3, string4, n14);
            } else {
                Tracker tracker = Tracker.getInstance();
                long l9 = pushMessage.messageId;
                int n15 = pushMessage.type;
                String string5 = pushMessage.timeStamp;
                object = pushMessage.rpkg;
                String string6 = "fail";
                tracker.trackTarget(l9, n15, string5, (String)object, string6);
            }
            return false;
        }
        long l10 = ((PushMessage)object).messageId;
        n11 = PushUtils.k(l10) ? 1 : 0;
        if (n11) {
            long l11;
            Object object2;
            Object object3;
            if (n10 == n12 && (n10 = (int)(TextUtils.isEmpty((CharSequence)(object3 = ((PushMessage)object).packageName)) ? 1 : 0)) == 0 && (n10 = (int)(((String)(object3 = ((PushMessage)object).packageName)).equals(object2 = ((PushMessage)object).rpkg) ? 1 : 0)) == 0) {
                object2 = Tracker.getInstance();
                l11 = ((PushMessage)object).messageId;
                int n16 = ((PushMessage)object).type;
                String string7 = ((PushMessage)object).timeStamp;
                String string8 = ((PushMessage)object).rpkg;
                String string9 = "handled";
                ((Tracker)object2).trackTarget(l11, n16, string7, string8, string9);
            }
            object3 = PushLogUtils.LOG;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("The message has been handled, msgId:");
            l11 = ((PushMessage)object).messageId;
            ((StringBuilder)object2).append(l11);
            ((StringBuilder)object2).append(", rpkg:");
            object = ((PushMessage)object).rpkg;
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            ((ObjectLogUtils)object3).g(object);
            return false;
        }
        if (n10 == n12) {
            return n12 != 0;
        }
        String string10 = ((PushMessage)object).packageName;
        n10 = f0.a(string10) ? 1 : 0;
        if (n10 == 0) {
            PushLogUtils.LOG.z("Package Name No longer appMap");
            Tracker tracker = Tracker.getInstance();
            l10 = ((PushMessage)object).messageId;
            int n17 = ((PushMessage)object).type;
            String string11 = ((PushMessage)object).timeStamp;
            tracker.trackMessage(l10, n17, string11, "fail", 1);
            return false;
        }
        return n12 != 0;
    }

    public static void b(long l8) {
        Map map2 = c;
        Long l9 = l8;
        map2.remove(l9);
    }

    public static Bitmap c(PackageManager object, String string2) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            return PushUtils.d((PackageManager)object, string2);
        }
        try {
            object = ((PackageManager)object).getApplicationIcon(string2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
        object = (BitmapDrawable)object;
        return ((BitmapDrawable)object).getBitmap();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Bitmap d(PackageManager object, String object2) {
        PackageManager.NameNotFoundException nameNotFoundException2;
        block5: {
            try {
                object = ((PackageManager)object).getApplicationIcon((String)object2);
            }
            catch (PackageManager.NameNotFoundException nameNotFoundException2) {
                break block5;
            }
            int n8 = object instanceof BitmapDrawable;
            if (n8 != 0) {
                object = (BitmapDrawable)object;
                return ((BitmapDrawable)object).getBitmap();
            }
            n8 = com.google.firebase.messaging.c.a(object);
            if (n8 == 0) return null;
            object2 = b0.a(object);
            object2 = c0.a((AdaptiveIconDrawable)object2);
            object = b0.a(object);
            object = d0.a((AdaptiveIconDrawable)object);
            int n9 = 2;
            Object object3 = new Drawable[n9];
            object3[0] = object2;
            n8 = 1;
            object3[n8] = object;
            object = new LayerDrawable((Drawable[])object3);
            n8 = ((LayerDrawable)object).getIntrinsicWidth();
            n9 = ((LayerDrawable)object).getIntrinsicHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            object2 = Bitmap.createBitmap(n8, n9, config);
            object3 = new Canvas((Bitmap)object2);
            int n10 = ((Canvas)object3).getWidth();
            int n11 = ((Canvas)object3).getHeight();
            ((Drawable)object).setBounds(0, 0, n10, n11);
            ((LayerDrawable)object).draw((Canvas)object3);
            return object2;
        }
        nameNotFoundException2.printStackTrace();
        return null;
    }

    public static String e() {
        boolean bl;
        Object object = PushRepository.getInstance();
        String string2 = "push_app_id";
        Object object2 = "";
        boolean bl2 = TextUtils.isEmpty((CharSequence)(object = (String)((PushRepository)object).getSpValue(string2, object2)));
        if (!bl2) {
            return object;
        }
        Object object3 = qk.a.a();
        object3 = ((Context)object3).getPackageManager();
        Object object4 = qk.a.a();
        object4 = ((Context)object4).getPackageName();
        int n8 = 128;
        object3 = ((PackageManager)object3).getApplicationInfo((String)object4, n8);
        object3 = ((ApplicationInfo)object3).metaData;
        object4 = "tpush_app_id";
        try {
            object = ((BaseBundle)object3).getString((String)object4);
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            nameNotFoundException.printStackTrace();
        }
        bl2 = TextUtils.isEmpty((CharSequence)object);
        if (!bl2) {
            object3 = PushRepository.getInstance();
            ((PushRepository)object3).putSpValue(string2, object);
        }
        if (!(bl = TextUtils.isEmpty((CharSequence)object))) {
            object2 = object;
        }
        return object2;
    }

    public static String f() {
        boolean bl;
        Object object = PushRepository.getInstance();
        String string2 = "push_app_key";
        Object object2 = "";
        boolean bl2 = TextUtils.isEmpty((CharSequence)(object = (String)((PushRepository)object).getSpValue(string2, object2)));
        if (!bl2) {
            return object;
        }
        Object object3 = qk.a.a();
        object3 = ((Context)object3).getPackageManager();
        Object object4 = qk.a.a();
        object4 = ((Context)object4).getPackageName();
        int n8 = 128;
        object3 = ((PackageManager)object3).getApplicationInfo((String)object4, n8);
        object3 = ((ApplicationInfo)object3).metaData;
        object4 = "tpush_app_key";
        try {
            object = ((BaseBundle)object3).getString((String)object4);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        bl2 = TextUtils.isEmpty((CharSequence)object);
        if (!bl2) {
            object3 = PushRepository.getInstance();
            ((PushRepository)object3).putSpValue(string2, object);
        }
        if (!(bl = TextUtils.isEmpty((CharSequence)object))) {
            object2 = object;
        }
        return object2;
    }

    public static Bitmap g(Context object, String object2) {
        block3: {
            object = ((Context)object).getPackageManager();
            if (object == null) break block3;
            try {
                return PushUtils.c((PackageManager)object, (String)object2);
            }
            catch (Exception exception) {
                object2 = PushLogUtils.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "getApplicationIcon e";
                stringBuilder.append(string2);
                stringBuilder.append(exception);
                String string3 = stringBuilder.toString();
                ((ObjectLogUtils)object2).g(string3);
            }
        }
        PushLogUtils.LOG.g("getApplicationIcon id error");
        return null;
    }

    public static String h(Context object, PushMessage object2) {
        String string2;
        block8: {
            string2 = ((PushMessage)object2).appName;
            boolean bl = TextUtils.isEmpty(string2);
            if (!bl) {
                return ((PushMessage)object2).appName;
            }
            string2 = "";
            object = ((Context)object).getPackageManager();
            if (object == null) break block8;
            object2 = ((PushMessage)object2).packageName;
            object2 = ((PackageManager)object).getPackageInfo((String)object2, 0);
            object2 = ((PackageInfo)object2).applicationInfo;
            object = ((PackageItemInfo)object2).loadLabel((PackageManager)object);
            try {
                string2 = object.toString();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return string2;
    }

    public static PushMessage i(Intent object) {
        Object object2 = null;
        if (object == null) {
            return null;
        }
        object = ((Intent)object).getStringExtra("message");
        Object object3 = PushMessage.class;
        object = com.transsion.json.b.a((String)object, object3);
        try {
            object2 = object = (PushMessage)object;
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            object3 = "Notification service message is empty";
            ((ObjectLogUtils)object).i(object3);
        }
        return object2;
    }

    public static boolean j(long l8) {
        Object object;
        block6: {
            String string2;
            object = "sp_push";
            try {
                object = f.e((String)object);
                string2 = "pushui_click_message_ids";
            }
            catch (Exception exception) {
                return false;
            }
            object = ((f)object).i(string2);
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (!bl) break block6;
            return false;
        }
        String string3 = String.valueOf(l8);
        return ((String)object).contains(string3);
    }

    public static boolean k(long l8) {
        Object object;
        block6: {
            String string2;
            object = "sp_push";
            try {
                object = f.e((String)object);
                string2 = "pushui_message_ids";
            }
            catch (Exception exception) {
                return false;
            }
            object = ((f)object).i(string2);
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (!bl) break block6;
            return false;
        }
        String string3 = String.valueOf(l8);
        return ((String)object).contains(string3);
    }

    public static boolean l(long l8) {
        Object object;
        block6: {
            String string2;
            object = "sp_push";
            try {
                object = f.e((String)object);
                string2 = "pushui_retrace_message_ids";
            }
            catch (Exception exception) {
                return false;
            }
            object = ((f)object).i(string2);
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (!bl) break block6;
            return false;
        }
        String string3 = String.valueOf(l8);
        return ((String)object).contains(string3);
    }

    public static PushMessage m(long l8) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            Map map2 = c;
            Long l9 = l8;
            return (PushMessage)a0.a(map2, l9, null);
        }
        return null;
    }

    /*
     * Loose catch block
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void n() {
        boolean bl;
        Object object;
        Object object2;
        Boolean bl2;
        boolean bl3;
        Object object3;
        block6: {
            void var5_12;
            Object object4;
            block7: {
                object3 = "";
                bl3 = false;
                bl2 = null;
                object2 = qk.a.a();
                object2 = ((Context)object2).getPackageManager();
                object4 = qk.a.a();
                object4 = ((Context)object4).getPackageName();
                int n8 = 128;
                object2 = ((PackageManager)object2).getApplicationInfo((String)object4, n8);
                object4 = ((ApplicationInfo)object2).metaData;
                object = "tpush_open_debug";
                bl = ((BaseBundle)object4).getBoolean((String)object);
                object = ((ApplicationInfo)object2).metaData;
                Object object5 = "tpush_app_id";
                object = ((BaseBundle)object).getString((String)object5);
                try {
                    object5 = ((ApplicationInfo)object2).metaData;
                    String string2 = "tpush_app_key";
                    object3 = ((BaseBundle)object5).getString(string2);
                    object2 = ((ApplicationInfo)object2).metaData;
                    object5 = "tpush_test_env";
                    bl3 = ((BaseBundle)object2).getBoolean((String)object5);
                    break block6;
                }
                catch (PackageManager.NameNotFoundException nameNotFoundException) {
                    object2 = object3;
                    object3 = object;
                    boolean bl4 = bl;
                    object4 = nameNotFoundException;
                    break block7;
                }
                catch (PackageManager.NameNotFoundException nameNotFoundException) {
                    block8: {
                        boolean bl5 = bl;
                        break block8;
                        catch (PackageManager.NameNotFoundException nameNotFoundException2) {
                            boolean bl6 = false;
                            object = null;
                        }
                    }
                    object4 = object2;
                    object2 = object3;
                }
            }
            ((Throwable)object4).printStackTrace();
            bl = var5_12;
            object = object3;
            object3 = object2;
        }
        PushRepository.getInstance().putSpValue("push_app_id", object);
        PushRepository.getInstance().putSpValue("push_app_key", object3);
        object3 = PushRepository.getInstance();
        object2 = bl;
        ((PushRepository)object3).putSpValue("push_is_debug", object2);
        object3 = PushRepository.getInstance();
        bl2 = bl3;
        ((PushRepository)object3).putSpValue("push_is_test_env", bl2);
    }

    public static boolean o() {
        PushRepository pushRepository = PushRepository.getInstance();
        Boolean bl = Boolean.FALSE;
        return (Boolean)pushRepository.getSpValue("push_is_debug", bl);
    }

    public static boolean p() {
        Object object = PushRepository.getInstance();
        String string2 = "";
        object = (String)((PushRepository)object).getSpValue("push_client_id", string2);
        PushRepository pushRepository = PushRepository.getInstance();
        boolean bl = pushRepository.isReported();
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (!bl2 && bl) {
            bl2 = false;
            object = null;
        } else {
            bl2 = true;
        }
        return bl2;
    }

    public static boolean q() {
        long l8;
        int n8;
        PushRepository pushRepository = PushRepository.getInstance();
        long l9 = pushRepository.getReportTime();
        long l10 = System.currentTimeMillis() - l9;
        long l11 = System.currentTimeMillis();
        long l12 = v.b();
        l9 = 0L;
        long l13 = l10 - l9;
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 <= 0 && (n8 = (l8 = (l11 -= (l9 -= l12)) - l9) == 0L ? 0 : (l8 < 0L ? -1 : 1)) >= 0) {
            n8 = 0;
            pushRepository = null;
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }

    public static boolean r() {
        PushRepository pushRepository = PushRepository.getInstance();
        long l8 = pushRepository.getLastTpmsReportTime();
        long l9 = System.currentTimeMillis() - l8;
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l11 = 1;
        } else {
            l11 = 0;
            pushRepository = null;
        }
        return (boolean)l11;
    }

    public static boolean s() {
        PushRepository pushRepository = PushRepository.getInstance();
        Boolean bl = Boolean.FALSE;
        return (Boolean)pushRepository.getSpValue("push_is_test_env", bl);
    }

    public static boolean t() {
        long l8;
        int n8;
        Object object = PushRepository.getInstance();
        long l9 = -1;
        Long l10 = l9;
        String string2 = "tracker_report_time";
        object = (Long)((PushRepository)object).getSpValue(string2, l10);
        long l11 = (Long)object;
        long l12 = System.currentTimeMillis() - l11;
        long l13 = System.currentTimeMillis();
        long l14 = v.f();
        l11 = 0L;
        long l15 = l12 - l11;
        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l16 <= 0 && (n8 = (l8 = (l13 -= (l11 -= l14)) - l11) == 0L ? 0 : (l8 < 0L ? -1 : 1)) >= 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean u(PushMessage object) {
        boolean bl;
        long l8;
        boolean bl2;
        int n8;
        int n9;
        block3: {
            int n10;
            block4: {
                n10 = ((PushMessage)object).type;
                int n11 = 7;
                n9 = 0;
                n8 = 1;
                if (n10 != n11) break block4;
                long l9 = ((PushMessage)object).retraceMsgId;
                bl2 = PushUtils.k(l9);
                l8 = ((PushMessage)object).retraceMsgId;
                bl = PushUtils.j(l8);
                if (!bl2 || bl) break block3;
                l8 = ((PushMessage)object).retraceMsgId;
                r.a(l8);
                try {
                    Tracker tracker = Tracker.getInstance();
                    long l10 = ((PushMessage)object).retraceMsgId;
                    l8 = System.currentTimeMillis();
                    String string2 = String.valueOf(l8);
                    Context context = qk.a.a();
                    boolean bl3 = NotificationAssistUtils.isOpenNotification(context);
                    int n12 = 7;
                    tracker.trackShow(l10, n12, string2, bl3, 0);
                    break block3;
                }
                catch (Exception exception) {}
            }
            if (n10 != n8) {
                return false;
            }
            long l11 = ((PushMessage)object).messageId;
            boolean bl4 = PushUtils.l(l11);
            if (!bl4) return bl4;
            Tracker tracker = Tracker.getInstance();
            long l12 = ((PushMessage)object).messageId;
            long l13 = System.currentTimeMillis();
            String string3 = String.valueOf(l13);
            object = qk.a.a();
            boolean bl5 = NotificationAssistUtils.isOpenNotification((Context)object);
            int n13 = 7;
            tracker.trackShow(l12, n13, string3, bl5, 0);
            return bl4;
        }
        l8 = ((PushMessage)object).retraceMsgId;
        PushUtils.A(l8);
        if (!bl2) return n9 != 0;
        if (bl) return n9 != 0;
        return n8 != 0;
    }

    public static void v(PushConfig object) {
        PushRepository pushRepository = PushRepository.getInstance();
        Comparable<Boolean> comparable = ((PushConfig)object).isCloseJobService();
        pushRepository.putSpValue("app_close_job_service", comparable);
        pushRepository = PushRepository.getInstance();
        int n8 = Math.max(((PushConfig)object).getCheckInterval(), 900);
        int n9 = 43200;
        comparable = Math.min(n8, n9);
        pushRepository.putSpValue("app_check_interval", comparable);
        pushRepository = PushRepository.getInstance();
        n8 = ((PushConfig)object).getMobileUploadInterval();
        int n10 = 7200;
        comparable = Math.min(Math.max(n8, n10), n9);
        pushRepository.putSpValue("app_m_upload_interval", comparable);
        pushRepository = PushRepository.getInstance();
        comparable = Math.min(Math.max(((PushConfig)object).getUploadInterval(), n10), n9);
        pushRepository.putSpValue("app_upload_interval", comparable);
        pushRepository = PushRepository.getInstance();
        String string2 = ((PushConfig)object).getGroupId();
        pushRepository.putSpValue("push_group_id", string2);
        pushRepository = PushRepository.getInstance();
        object = Math.min(((PushConfig)object).getMaxNotificationCount(), 60);
        pushRepository.putSpValue("push_max_notification_count", object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void w() {
        Object object = "";
        try {
            Object object2 = PushRepository.getInstance();
            Object object3 = "push_client_id";
            object2 = ((PushRepository)object2).getSpValue((String)object3, object);
            object2 = (String)object2;
            object3 = PushRepository.getInstance();
            String string2 = "push_token";
            object = ((PushRepository)object3).getSpValue(string2, object);
            object = (String)object;
            boolean bl = TextUtils.isEmpty((CharSequence)object2);
            if (bl) return;
            bl = TextUtils.isEmpty((CharSequence)object);
            if (bl) {
                return;
            }
            object3 = b;
            bl = ((AtomicBoolean)object3).get();
            if (bl) {
                return;
            }
            object3 = PushManager.getInstance();
            if ((object3 = ((PushManager)object3).getPushListener()) != null) {
                object3 = PushManager.getInstance();
                object3 = ((PushManager)object3).getPushListener();
                object3.onSdkInitSuccess((String)object2, (String)object);
                object = b;
                boolean bl2 = true;
                ((AtomicBoolean)object).set(bl2);
                return;
            }
            object = "PUSH_";
            object2 = "tpush listener is not registered";
            Log.e((String)object, (String)object2);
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
    public static void x(long l8) {
        String string2;
        String string3;
        String string4;
        block16: {
            CharSequence charSequence;
            Object object;
            block15: {
                string4 = "pushui_click_message_ids";
                string3 = "sp_push";
                try {
                    object = f.e(string3);
                }
                catch (Exception exception) {
                    return;
                }
                object = ((f)object).i(string4);
                charSequence = String.valueOf(l8);
                boolean bl = ((String)object).contains(charSequence);
                if (!bl) break block15;
                return;
            }
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            object = " ";
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(l8);
            string2 = ((StringBuilder)charSequence).toString();
            int n8 = string2.length();
            int n9 = 1024;
            if (n8 <= n9) break block16;
            n8 = 256;
            string2 = string2.substring(n8);
        }
        f f9 = f.e(string3);
        f9.p(string4, string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void y(long l8) {
        f f9;
        CharSequence charSequence;
        String string2 = "sp_push";
        Object object = f.e(string2);
        String string3 = "pushui_message_ids";
        boolean bl = ((String)(object = ((f)object).i(string3))).contains(charSequence = String.valueOf(l8));
        if (bl) {
            return;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object);
        object = " ";
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(l8);
        String string4 = ((StringBuilder)charSequence).toString();
        int n8 = string4.length();
        int n9 = 1024;
        if (n8 > n9) {
            n8 = 256;
            string4 = string4.substring(n8);
        }
        try {
            f9 = f.e(string2);
        }
        catch (Exception exception) {
            return;
        }
        f9.p(string3, string4);
    }

    public static void z(PushMessage pushMessage) {
        Map map2 = c;
        Long l8 = pushMessage.getMessageId();
        map2.put(l8, pushMessage);
    }
}

