/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.a;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushPointInfo;
import com.transsion.push.bean.PushRequest;
import com.transsion.push.bean.TrackerConfig;
import com.transsion.push.bean.TrackerResponse;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.PushTracker$1;
import com.transsion.push.tracker.PushTracker$2;
import com.transsion.push.tracker.Tracker$KEY;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.e;
import com.transsion.push.utils.l;
import com.transsion.push.utils.n;
import com.transsion.push.utils.v;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sk.b;
import sk.c;

final class PushTracker {
    private static PushTracker b;
    private Context a;

    private PushTracker() {
    }

    static /* synthetic */ JSONObject a(PushTracker pushTracker, Tracker$KEY tracker$KEY, Bundle bundle) {
        return pushTracker.f(tracker$KEY, bundle);
    }

    static /* synthetic */ JSONObject b(PushTracker pushTracker) {
        return pushTracker.e();
    }

    static /* synthetic */ void c(PushTracker pushTracker, JSONObject jSONObject, JSONObject jSONObject2) {
        pushTracker.h(jSONObject, jSONObject2);
    }

    static /* synthetic */ void d(PushTracker pushTracker, JSONObject jSONObject, List list2) {
        pushTracker.g(jSONObject, list2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JSONObject e() {
        JSONObject jSONObject;
        Object object;
        block5: {
            int n8;
            Object object2;
            object = null;
            try {
                jSONObject = new JSONObject();
                object = "app_id";
            }
            catch (JSONException jSONException) {
                jSONObject = null;
                object = jSONException;
                break block5;
            }
            try {
                object2 = PushUtils.e();
                jSONObject.put((String)object, object2);
                object = "app_ver";
                object2 = com.transsion.core.utils.a.c();
                jSONObject.put((String)object, object2);
                object = "app_ver_code";
                n8 = com.transsion.core.utils.a.b();
                jSONObject.put((String)object, n8);
                object = "gaid";
                object2 = DeviceInfo.e();
                jSONObject.put((String)object, object2);
                object = "pkg_name";
                object2 = com.transsion.core.utils.a.a();
                jSONObject.put((String)object, object2);
                object = "sdk_ver";
                object2 = "2.0.2.01";
                jSONObject.put((String)object, object2);
                object = "sdk_ver_code";
                n8 = 17004;
                jSONObject.put((String)object, n8);
                object = "tz";
                object2 = e.c();
                jSONObject.put((String)object, object2);
                object = "country";
                object2 = Locale.getDefault();
                object2 = ((Locale)object2).getCountry();
                jSONObject.put((String)object, object2);
                object = "brand";
                object2 = Build.BRAND;
                boolean bl = TextUtils.isEmpty((CharSequence)object2);
                if (!bl) {
                    object2 = ((String)object2).toUpperCase();
                    String string2 = " ";
                    String string3 = "";
                    object2 = ((String)object2).replace(string2, string3);
                }
                jSONObject.put((String)object, object2);
                object = "mcc";
                n8 = e.d();
                jSONObject.put((String)object, n8);
                object = "mnc";
                n8 = e.d();
                jSONObject.put((String)object, n8);
                object = "device_type";
                object2 = this.a;
                n8 = e.h((Context)object2) ? 1 : 0;
                object2 = n8 != 0 ? "pad" : "phone";
            }
            catch (JSONException jSONException) {
                break block5;
            }
            jSONObject.put((String)object, object2);
            object = "android_ver";
            object2 = Build.VERSION.RELEASE;
            jSONObject.put((String)object, object2);
            object = "os_ver";
            n8 = Build.VERSION.SDK_INT;
            jSONObject.put((String)object, n8);
            return jSONObject;
        }
        ((Throwable)object).printStackTrace();
        return jSONObject;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JSONObject f(Tracker$KEY object, Bundle object2) {
        void var1_4;
        Object object3;
        block7: {
            Object object4;
            object3 = null;
            try {
                object4 = new JSONObject();
                object3 = "name";
            }
            catch (JSONException jSONException) {
                // empty catch block
                break block7;
            }
            try {
                object = ((Tracker$KEY)((Object)object)).event;
                ((JSONObject)object4).put((String)object3, object);
                object = "ts";
                long l8 = System.currentTimeMillis();
                ((JSONObject)object4).put((String)object, l8);
                object = "network_type";
                object3 = n.b();
                ((JSONObject)object4).put((String)object, object3);
                if (object2 == null) return object4;
                boolean bl = ((BaseBundle)object2).isEmpty();
                if (bl) {
                    return object4;
                }
                object = new JSONObject();
                object3 = ((BaseBundle)object2).keySet();
                object3 = object3.iterator();
                while (true) {
                    boolean bl2;
                    if (!(bl2 = object3.hasNext())) {
                        object2 = "extra";
                        ((JSONObject)object4).put((String)object2, object);
                        return object4;
                    }
                    Object object5 = object3.next();
                    object5 = (String)object5;
                    Object object6 = ((BaseBundle)object2).get((String)object5);
                    ((JSONObject)object).put((String)object5, object6);
                }
            }
            catch (JSONException jSONException) {
                object3 = object4;
            }
        }
        var1_4.printStackTrace();
        return object3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(JSONObject object, List object2) {
        Exception exception2;
        block9: {
            Object object3;
            Object object4;
            int n8;
            Object object5;
            Object object6;
            if (object == null) return;
            if (object2 == null) return;
            int n9 = object2.size();
            if (n9 <= 0) {
                return;
            }
            try {
                object6 = new JSONArray();
                object5 = object2.iterator();
                while (n8 = object5.hasNext()) {
                    object4 = object5.next();
                    object4 = (PushPointInfo)object4;
                    object4 = ((PushPointInfo)object4).evt;
                    object3 = new JSONObject((String)object4);
                    ((JSONArray)object6).put(object3);
                }
            }
            catch (Exception exception2) {
                break block9;
            }
            object5 = "evt";
            ((JSONObject)object).put((String)object5, object6);
            object = ((JSONObject)object).toString();
            object6 = PushLogUtils.LOG;
            object5 = new StringBuilder();
            object4 = "request body:";
            ((StringBuilder)object5).append((String)object4);
            ((StringBuilder)object5).append((String)object);
            object5 = ((StringBuilder)object5).toString();
            ((ObjectLogUtils)object6).g(object5);
            object6 = PushManager.getInstance();
            n9 = ((PushManager)object6).getTestEnv() ? 1 : 0;
            object6 = n9 != 0 ? "https://test-tracking.twibida.com/v1/sdk/point/report" : ((n9 = (int)(((PushManager)(object6 = PushManager.getInstance())).getDebug() ? 1 : 0)) != 0 ? "https://mi-pre.shalltry.com/tcm/v1/sdk/point/report" : "https://tracking.twibida.com/v1/sdk/point/report");
            object5 = PushLogUtils.LOG;
            object4 = new Object();
            object3 = "request url:";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append((String)object6);
            object4 = ((StringBuilder)object4).toString();
            ((ObjectLogUtils)object5).g(object4);
            object5 = new b();
            object3 = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKEaYIhDF/GSQZagVqAOo7UU/GqDjQBU5muTCS6qPMfAdtKOzbhRpNCJA/ZmgBxPhc8RVLPO9yiJn5g+hy+tz3cCAwEAAQ==";
            object4 = new Object((String)object3);
            object3 = new PushRequest();
            object = ((b)object5).e((String)object);
            object = ((rk.a)object5).c((byte[])object);
            byte[] byArray = ((b)object5).i();
            object4 = ((c)object4).d(byArray);
            object5 = ((rk.a)object5).c((byte[])object4);
            ((PushRequest)object3).data = object;
            ((PushRequest)object3).key = object5;
            object = com.transsion.json.b.b(object3);
            object = ((String)object).getBytes();
            object = l.c((String)object6, (byte[])object);
            if (object == null) {
                object = PushLogUtils.LOG;
                object2 = "the response data is empty";
                ((ObjectLogUtils)object).i(object2);
                return;
            }
            object6 = new String((byte[])object);
            object = TrackerResponse.class;
            object = com.transsion.json.b.a((String)object6, object);
            if ((object = (TrackerResponse)object) != null && (object6 = ((TrackerResponse)object).config) != null) {
                object6 = PushLogUtils.LOG;
                object5 = new StringBuilder();
                object4 = "post points response:";
                ((StringBuilder)object5).append((String)object4);
                ((StringBuilder)object5).append(object);
                object5 = ((StringBuilder)object5).toString();
                ((ObjectLogUtils)object6).g(object5);
                n9 = ((TrackerResponse)object).status;
                int n10 = 200;
                if (n9 != n10) {
                    object2 = PushLogUtils.LOG;
                    object6 = new StringBuilder();
                    object5 = "post points response status error, status:";
                    ((StringBuilder)object6).append((String)object5);
                    n10 = ((TrackerResponse)object).status;
                    ((StringBuilder)object6).append(n10);
                    object5 = ", ";
                    ((StringBuilder)object6).append((String)object5);
                    object = ((TrackerResponse)object).message;
                    ((StringBuilder)object6).append((String)object);
                    object = ((StringBuilder)object6).toString();
                    ((ObjectLogUtils)object2).i(object);
                    return;
                }
                object6 = PushRepository.getInstance();
                object5 = "is_immediately_tracker";
                object4 = ((TrackerResponse)object).config;
                n8 = ((TrackerConfig)object4).reportType;
                if (!n8) {
                    n8 = 1;
                } else {
                    n8 = 0;
                    object4 = null;
                }
                object4 = n8 != 0;
                ((PushRepository)object6).putSpValue((String)object5, object4);
                object6 = PushRepository.getInstance();
                object5 = "tracker_report_interval";
                object = ((TrackerResponse)object).config;
                long l8 = ((TrackerConfig)object).reportTime;
                object = l8;
                ((PushRepository)object6).putSpValue((String)object5, object);
                object = PushRepository.getInstance();
                object6 = "tracker_report_time";
                long l9 = System.currentTimeMillis();
                long l10 = v.f();
                object5 = l9 += l10;
                ((PushRepository)object).putSpValue((String)object6, object5);
                object = pp.a.b();
                ((pp.a)object).a((List)object2);
                return;
            }
            object = PushLogUtils.LOG;
            object2 = "parse post points BaseResponse failed";
            ((ObjectLogUtils)object).i(object2);
            return;
        }
        object2 = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "post points Exception: ";
        stringBuilder.append(string2);
        String string3 = exception2.getMessage();
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        ((ObjectLogUtils)object2).i(string3);
    }

    public static PushTracker getInstance() {
        PushTracker pushTracker = b;
        if (pushTracker == null) {
            b = pushTracker = new PushTracker();
        }
        return b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(JSONObject object, JSONObject object2) {
        Exception exception2;
        block8: {
            int n8;
            Object object3;
            Object object4;
            Object object5;
            if (object == null) return;
            if (object2 == null) {
                return;
            }
            try {
                object5 = new JSONArray();
                ((JSONArray)object5).put(object2);
                object4 = "evt";
                ((JSONObject)object).put((String)object4, object5);
                object = ((JSONObject)object).toString();
                object5 = PushLogUtils.LOG;
                object4 = new StringBuilder();
                object3 = "request body:";
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append((String)object);
                object4 = ((StringBuilder)object4).toString();
                ((ObjectLogUtils)object5).g(object4);
                object5 = PushManager.getInstance();
                n8 = ((PushManager)object5).getTestEnv();
                object5 = n8 != 0 ? "https://test-tracking.twibida.com/v1/sdk/point/report" : ((n8 = ((PushManager)(object5 = PushManager.getInstance())).getDebug()) != 0 ? "https://mi-pre.shalltry.com/tcm/v1/sdk/point/report" : "https://tracking.twibida.com/v1/sdk/point/report");
            }
            catch (Exception exception2) {
                break block8;
            }
            object4 = PushLogUtils.LOG;
            object3 = new StringBuilder();
            Object object6 = "request url:";
            ((StringBuilder)object3).append((String)object6);
            ((StringBuilder)object3).append((String)object5);
            object3 = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object4).g(object3);
            object4 = new b();
            object6 = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKEaYIhDF/GSQZagVqAOo7UU/GqDjQBU5muTCS6qPMfAdtKOzbhRpNCJA/ZmgBxPhc8RVLPO9yiJn5g+hy+tz3cCAwEAAQ==";
            object3 = new c((String)object6);
            object6 = new PushRequest();
            object = ((b)object4).e((String)object);
            object = ((rk.a)object4).c((byte[])object);
            byte[] byArray = ((b)object4).i();
            object3 = ((c)object3).d(byArray);
            object4 = ((rk.a)object4).c((byte[])object3);
            ((PushRequest)object6).data = object;
            ((PushRequest)object6).key = object4;
            object = com.transsion.json.b.b(object6);
            object = ((String)object).getBytes();
            object = l.c((String)object5, (byte[])object);
            if (object == null) {
                object = PushLogUtils.LOG;
                object5 = "the response data is empty";
                ((ObjectLogUtils)object).i(object5);
                object = pp.a.b();
                object5 = ((JSONObject)object2).toString();
                ((pp.a)object).c((String)object5);
                return;
            }
            object5 = new String((byte[])object);
            object = TrackerResponse.class;
            object = com.transsion.json.b.a((String)object5, (Class)object);
            if ((object = (TrackerResponse)object) == null) {
                object = PushLogUtils.LOG;
                object5 = "parse post point BaseResponse failed";
                ((ObjectLogUtils)object).i(object5);
                object = pp.a.b();
                object5 = ((JSONObject)object2).toString();
                ((pp.a)object).c((String)object5);
                return;
            }
            object5 = PushLogUtils.LOG;
            object4 = new StringBuilder();
            object3 = "post point response:";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(object);
            object4 = ((StringBuilder)object4).toString();
            ((ObjectLogUtils)object5).g(object4);
            n8 = ((TrackerResponse)object).status;
            int n9 = 200;
            if (n8 != n9) {
                object5 = PushLogUtils.LOG;
                object4 = new StringBuilder();
                object3 = "post point response status error, status:";
                ((StringBuilder)object4).append((String)object3);
                int n10 = ((TrackerResponse)object).status;
                ((StringBuilder)object4).append(n10);
                object3 = ", ";
                ((StringBuilder)object4).append((String)object3);
                object = ((TrackerResponse)object).message;
                ((StringBuilder)object4).append((String)object);
                object = ((StringBuilder)object4).toString();
                ((ObjectLogUtils)object5).i(object);
                object = pp.a.b();
                object5 = ((JSONObject)object2).toString();
                ((pp.a)object).c((String)object5);
                return;
            }
            object5 = PushRepository.getInstance();
            object4 = "is_immediately_tracker";
            object3 = ((TrackerResponse)object).config;
            int n11 = ((TrackerConfig)object3).reportType;
            if (!n11) {
                n11 = 1;
            } else {
                n11 = 0;
                object3 = null;
            }
            object3 = n11 != 0;
            ((PushRepository)object5).putSpValue((String)object4, object3);
            object5 = PushRepository.getInstance();
            object4 = "tracker_report_interval";
            object = ((TrackerResponse)object).config;
            long l8 = ((TrackerConfig)object).reportTime;
            object = l8;
            ((PushRepository)object5).putSpValue((String)object4, object);
            return;
        }
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "post point Exception: ";
        stringBuilder.append(string2);
        Object object7 = exception2.getMessage();
        stringBuilder.append((String)object7);
        object7 = stringBuilder.toString();
        objectLogUtils.i(object7);
        object7 = pp.a.b();
        object2 = ((JSONObject)object2).toString();
        ((pp.a)object7).c((String)object2);
    }

    void i(Tracker$KEY tracker$KEY, Bundle bundle) {
        Object object = PushRepository.getInstance();
        Object object2 = Boolean.FALSE;
        object = (Boolean)((PushRepository)object).getSpValue("push_start_point_report", object2);
        boolean bl = (Boolean)object;
        object2 = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("push tracker isStartPointReport:");
        charSequence.append(bl);
        charSequence.append(", key:");
        String string2 = tracker$KEY.event;
        charSequence.append(string2);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object2).g(charSequence);
        if (!bl) {
            return;
        }
        object = new PushTracker$1(this, tracker$KEY, bundle);
        ThreadManager.executeInBackground((Runnable)object);
    }

    public void tracks() {
        Object object = PushRepository.getInstance();
        Object object2 = Boolean.FALSE;
        object = (Boolean)((PushRepository)object).getSpValue("push_start_point_report", object2);
        boolean bl = (Boolean)object;
        object2 = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        String string2 = "push trackers isStartPointReport:";
        charSequence.append(string2);
        charSequence.append(bl);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object2).g(charSequence);
        object2 = "check tracker report";
        if (!bl) {
            PushLogUtils.LOG.g(object2);
            return;
        }
        bl = PushUtils.t();
        if (!bl) {
            return;
        }
        PushLogUtils.LOG.g(object2);
        object = new PushTracker$2(this);
        ThreadManager.executeInBackground((Runnable)object);
    }
}

