/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.core.utils.a;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.AthenaTracker;
import com.transsion.push.tracker.FirebaseTracker;
import com.transsion.push.tracker.PushTracker;
import com.transsion.push.tracker.Tracker$KEY;
import com.transsion.push.utils.PushUtils;
import java.util.HashMap;

public final class Tracker {
    private static Tracker c;
    private static HashMap d;
    private static HashMap e;
    private String a;
    private String b;

    static {
        HashMap hashMap;
        d = hashMap = new HashMap();
        e = hashMap = new HashMap();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Tracker() {
        Object object;
        try {
            object = com.transsion.core.utils.a.a();
            this.a = object;
            this.b = object = com.transsion.core.utils.a.c();
        }
        catch (Exception exception) {}
        object = d;
        Integer n8 = 0;
        ((HashMap)object).put("all", n8);
        object = d;
        n8 = 1;
        String string2 = "success";
        ((HashMap)object).put(string2, n8);
        object = d;
        n8 = 2;
        ((HashMap)object).put("fail", n8);
        object = e;
        n8 = 3;
        ((HashMap)object).put(string2, n8);
        object = e;
        n8 = 4;
        ((HashMap)object).put("handled", n8);
    }

    private void a(Bundle bundle, PushMessage object) {
        if (object != null) {
            int n8 = this.c((PushMessage)object);
            bundle.putInt("head_up", n8);
            String string2 = ((PushMessage)object).materialId;
            bundle.putString("material_id", string2);
            String string3 = ((PushMessage)object).seq;
            bundle.putString("seq", string3);
            string3 = ((PushMessage)object).sourceType;
            bundle.putString("sourceType", string3);
            string3 = ((PushMessage)object).scheduleDate;
            bundle.putString("scheduleDate", string3);
            string2 = "tag";
            object = ((PushMessage)object).tag;
            bundle.putString(string2, (String)object);
        }
    }

    private Bundle b() {
        Bundle bundle = new Bundle();
        String string2 = this.a;
        bundle.putString("pkg", string2);
        string2 = this.b;
        bundle.putString("ver", string2);
        bundle.putString("sdk", "2.0.2.01");
        string2 = PushUtils.e();
        bundle.putString("appid", string2);
        return bundle;
    }

    private boolean c(PushMessage object) {
        boolean bl;
        boolean bl2 = false;
        if (object == null) {
            return false;
        }
        String string2 = ((PushMessage)object).floatNotice;
        boolean bl3 = TextUtils.isEmpty(string2);
        if (!bl3 && (bl = ((String)(object = ((PushMessage)object).floatNotice)).equals(string2 = "1"))) {
            bl2 = true;
        }
        return bl2;
    }

    public static Tracker getInstance() {
        Tracker tracker = c;
        if (tracker == null) {
            c = tracker = new Tracker();
        }
        return c;
    }

    public void init() {
        AthenaTracker.getInstance().b();
    }

    public void trackActiveSyncInit() {
    }

    public void trackActiveSyncProcess() {
    }

    public void trackBroadcastGcmInfoeye() {
    }

    public void trackBroadcastInfoeye() {
    }

    public void trackClick(long l8) {
        PushMessage pushMessage = PushUtils.m(l8);
        this.trackClick(l8, pushMessage);
        PushUtils.b(l8);
    }

    public void trackClick(long l8, PushMessage pushMessage) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        this.a(bundle, pushMessage);
        Object object = new StringBuilder();
        ((StringBuilder)object).append("trackClick, message is :  ");
        ((StringBuilder)object).append(pushMessage);
        object = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_CLICK;
        ((AthenaTracker)object).e(tracker$KEY, bundle);
    }

    public void trackConfig(int n8, int n9) {
        Bundle bundle = this.b();
        bundle.putInt("cfgv", n8);
        bundle.putInt("cfgt", n9);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_CFG;
        athenaTracker.e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackConversion(long l8) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_CONVERSION;
        athenaTracker.e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackHandleMsgErrorInfoeye(long l8, String string2) {
    }

    public void trackImg(String object, int n8) {
        Bundle bundle = this.b();
        bundle.putString("url", (String)object);
        bundle.putInt("result", n8);
        object = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_IMG_DOWNLOAD;
        ((AthenaTracker)object).e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackInit() {
        Object object = PushRepository.getInstance();
        String string2 = "init";
        Object object2 = Boolean.FALSE;
        boolean bl = (Boolean)(object = (Boolean)((PushRepository)object).getSpValue(string2, object2));
        if (!bl) {
            object = this.b();
            object2 = AthenaTracker.getInstance();
            Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_INIT;
            ((AthenaTracker)object2).e(tracker$KEY, (Bundle)object);
            FirebaseTracker.getInstance().a(tracker$KEY, (Bundle)object);
            object = PushRepository.getInstance();
            object2 = Boolean.TRUE;
            ((PushRepository)object).putSpValue(string2, object2);
        }
    }

    public void trackInstall() {
        Object object = PushRepository.getInstance();
        String string2 = "is_track_install";
        Object object2 = Boolean.FALSE;
        boolean bl = (Boolean)(object = (Boolean)((PushRepository)object).getSpValue(string2, object2));
        if (!bl) {
            object = PushRepository.getInstance();
            object2 = Boolean.TRUE;
            ((PushRepository)object).putSpValue(string2, object2);
            object = PushTracker.getInstance();
            object2 = Tracker$KEY.ATHENA_TID_FOR_APP_INSTALL;
            string2 = null;
            ((PushTracker)object).i((Tracker$KEY)((Object)object2), null);
        }
    }

    public void trackMessage(long l8, int n8, String string2, String string3, int n9) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        long l9 = n8;
        bundle.putLong("type", l9);
        l9 = n9;
        bundle.putLong("do", l9);
        bundle.putString("pts", string2);
        bundle.putString("result", string3);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_MSG;
        athenaTracker.e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackReport() {
        Object object = this.b();
        Object object2 = this.a;
        ((BaseBundle)object).putString("pkg", (String)object2);
        object2 = this.b;
        ((BaseBundle)object).putString("ver", (String)object2);
        ((BaseBundle)object).putString("sdk", "2.0.2.01");
        Object object3 = AthenaTracker.getInstance();
        object2 = Tracker$KEY.ATHENA_TID_FOR_APP_REPORT;
        ((AthenaTracker)object3).e((Tracker$KEY)((Object)object2), (Bundle)object);
        object3 = FirebaseTracker.getInstance();
        ((FirebaseTracker)object3).a((Tracker$KEY)((Object)object2), (Bundle)object);
        object = PushTracker.getInstance();
        object3 = null;
        try {
            ((PushTracker)object).i((Tracker$KEY)((Object)object2), null);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void trackShow(long l8, int n8, String string2, boolean bl, int n9) {
        PushMessage pushMessage = PushUtils.m(l8);
        this.trackShow(l8, n8, string2, bl, n9, pushMessage);
    }

    public void trackShow(long l8, int n8, String string2, boolean bl, int n9, PushMessage pushMessage) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        bundle.putInt("type", n8);
        bundle.putBoolean("able", bl);
        bundle.putString("pts", string2);
        bundle.putInt("status", n9);
        bundle.putInt("show_status", n9);
        this.a(bundle, pushMessage);
        Object object = new StringBuilder();
        ((StringBuilder)object).append("trackShow, message is :  ");
        ((StringBuilder)object).append(pushMessage);
        object = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_SHOW;
        ((AthenaTracker)object).e(tracker$KEY, bundle);
    }

    public void trackTarget(long l8, int n8, String string2, String string3, String string4) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        long l9 = n8;
        bundle.putLong("type", l9);
        bundle.putString("pts", string2);
        bundle.putString("rpkg", string3);
        bundle.putString("result", string4);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_TARGET;
        athenaTracker.e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackTarget(long l8, int n8, String string2, String string3, String string4, PushMessage pushMessage) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        long l9 = n8;
        bundle.putLong("type", l9);
        bundle.putString("pts", string2);
        bundle.putString("rpkg", string3);
        bundle.putString("result", string4);
        this.a(bundle, pushMessage);
        Object object = new StringBuilder();
        ((StringBuilder)object).append("trackTarget, message is :  ");
        ((StringBuilder)object).append(pushMessage);
        object = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_TARGET;
        ((AthenaTracker)object).e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackToken(String object) {
        Bundle bundle;
        int n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 != 0) {
            object = "";
        } else {
            int n9;
            n8 = ((String)object).length();
            if (n8 > (n9 = 8)) {
                n8 = 0;
                bundle = null;
                object = ((String)object).substring(0, n9);
            }
        }
        bundle = this.b();
        bundle.putString("token", (String)object);
        object = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_TOKEN;
        ((AthenaTracker)object).e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackTokenUpdateInit() {
    }

    public void trackTokenUpdateProcess(String string2) {
    }

    public void trackTrace(int n8, String object) {
        Bundle bundle = this.b();
        bundle.putInt("type", n8);
        int n9 = Build.VERSION.SDK_INT;
        bundle.putInt("osV", n9);
        bundle.putString("data", (String)object);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        object = Tracker$KEY.ATHENA_TID_FOR_APP_TRACE;
        athenaTracker.e((Tracker$KEY)((Object)object), bundle);
        FirebaseTracker.getInstance().a((Tracker$KEY)((Object)object), bundle);
    }

    public void trackTrigger(int n8) {
        Bundle bundle = this.b();
        bundle.putInt("reason", n8);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_TRIG;
        athenaTracker.e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void trackUninstall(long l8, String string2) {
        Bundle bundle = this.b();
        bundle.putLong("id", l8);
        bundle.putString("tpkg", string2);
        AthenaTracker athenaTracker = AthenaTracker.getInstance();
        Tracker$KEY tracker$KEY = Tracker$KEY.ATHENA_TID_FOR_APP_UNINSTALL;
        athenaTracker.e(tracker$KEY, bundle);
        FirebaseTracker.getInstance().a(tracker$KEY, bundle);
    }

    public void tracks() {
        PushTracker.getInstance().tracks();
    }
}

