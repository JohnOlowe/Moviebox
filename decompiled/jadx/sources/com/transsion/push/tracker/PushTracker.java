package com.transsion.push.tracker;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.cloud.tmc.integration.net.UrlKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.a;
import com.transsion.push.PushConstants;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushPointInfo;
import com.transsion.push.bean.PushRequest;
import com.transsion.push.bean.TrackerResponse;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.e;
import com.transsion.push.utils.l;
import com.transsion.push.utils.n;
import com.transsion.push.utils.v;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sk.b;
import sk.c;

/* compiled from: source */
final class PushTracker {

    /* renamed from: b  reason: collision with root package name */
    private static PushTracker f2020b;

    /* renamed from: a  reason: collision with root package name */
    private Context f2021a;

    private PushTracker() {
    }

    /* access modifiers changed from: private */
    public JSONObject e() {
        JSONObject jSONObject;
        JSONException e11;
        String str;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("app_id", PushUtils.e());
                jSONObject.put("app_ver", a.c());
                jSONObject.put("app_ver_code", a.b());
                jSONObject.put(UrlKt.KEY_MINI_GAID, DeviceInfo.e());
                jSONObject.put("pkg_name", a.a());
                jSONObject.put("sdk_ver", "2.0.2.01");
                jSONObject.put("sdk_ver_code", 17004);
                jSONObject.put("tz", e.c());
                jSONObject.put(PlaceTypes.COUNTRY, Locale.getDefault().getCountry());
                String str2 = Build.BRAND;
                if (!TextUtils.isEmpty(str2)) {
                    str2 = str2.toUpperCase().replace(" ", "");
                }
                jSONObject.put("brand", str2);
                jSONObject.put("mcc", e.d());
                jSONObject.put("mnc", e.d());
                if (e.h(this.f2021a)) {
                    str = "pad";
                } else {
                    str = "phone";
                }
                jSONObject.put("device_type", str);
                jSONObject.put("android_ver", Build.VERSION.RELEASE);
                jSONObject.put("os_ver", Build.VERSION.SDK_INT);
            } catch (JSONException e12) {
                e11 = e12;
                e11.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e13) {
            JSONException jSONException = e13;
            jSONObject = null;
            e11 = jSONException;
            e11.printStackTrace();
            return jSONObject;
        }
        return jSONObject;
    }

    /* access modifiers changed from: private */
    public JSONObject f(Tracker.KEY key, Bundle bundle) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("name", key.event);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject2.put("network_type", n.b());
                if (bundle != null) {
                    if (!bundle.isEmpty()) {
                        JSONObject jSONObject3 = new JSONObject();
                        for (String next : bundle.keySet()) {
                            jSONObject3.put(next, bundle.get(next));
                        }
                        jSONObject2.put("extra", jSONObject3);
                        return jSONObject2;
                    }
                }
                return jSONObject2;
            } catch (JSONException e11) {
                e = e11;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e12) {
            e = e12;
            e.printStackTrace();
            return jSONObject;
        }
    }

    /* access modifiers changed from: private */
    public void g(JSONObject jSONObject, List list) {
        String str;
        boolean z10;
        if (jSONObject != null && list != null && list.size() > 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(new JSONObject(((PushPointInfo) it.next()).evt));
                }
                jSONObject.put("evt", jSONArray);
                String jSONObject2 = jSONObject.toString();
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.g("request body:" + jSONObject2);
                if (PushManager.getInstance().getTestEnv()) {
                    str = PushConstants.TEST_POINT_REPORT;
                } else if (PushManager.getInstance().getDebug()) {
                    str = PushConstants.DEBUG_POINT_REPORT;
                } else {
                    str = PushConstants.RELEASE_POINT_REPORT;
                }
                ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
                objectLogUtils2.g("request url:" + str);
                b bVar = new b();
                c cVar = new c(PushConstants.RSA_PUB_KEY);
                PushRequest pushRequest = new PushRequest();
                String c11 = bVar.c(bVar.e(jSONObject2));
                String c12 = bVar.c(cVar.d(bVar.i()));
                pushRequest.data = c11;
                pushRequest.key = c12;
                byte[] c13 = l.c(str, com.transsion.json.b.b(pushRequest).getBytes());
                if (c13 == null) {
                    PushLogUtils.LOG.i("the response data is empty");
                    return;
                }
                TrackerResponse trackerResponse = (TrackerResponse) com.transsion.json.b.a(new String(c13), TrackerResponse.class);
                if (trackerResponse != null) {
                    if (trackerResponse.config != null) {
                        ObjectLogUtils objectLogUtils3 = PushLogUtils.LOG;
                        objectLogUtils3.g("post points response:" + trackerResponse);
                        if (trackerResponse.status != 200) {
                            ObjectLogUtils objectLogUtils4 = PushLogUtils.LOG;
                            objectLogUtils4.i("post points response status error, status:" + trackerResponse.status + ", " + trackerResponse.message);
                            return;
                        }
                        PushRepository instance = PushRepository.getInstance();
                        if (trackerResponse.config.reportType == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        instance.putSpValue(PushConstants.SP_KEY_IMMEDIATELY_TRACK, Boolean.valueOf(z10));
                        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_TRACKER_REPORT_INTERVAL, Long.valueOf(trackerResponse.config.reportTime));
                        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_TRACKER_REPORT_TIME, Long.valueOf(System.currentTimeMillis() + v.f()));
                        pp.a.b().a(list);
                        return;
                    }
                }
                PushLogUtils.LOG.i("parse post points BaseResponse failed");
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils5 = PushLogUtils.LOG;
                objectLogUtils5.i("post points Exception: " + e11.getMessage());
            }
        }
    }

    public static PushTracker getInstance() {
        if (f2020b == null) {
            f2020b = new PushTracker();
        }
        return f2020b;
    }

    /* access modifiers changed from: private */
    public void h(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        boolean z10;
        if (jSONObject != null && jSONObject2 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject2);
                jSONObject.put("evt", jSONArray);
                String jSONObject3 = jSONObject.toString();
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.g("request body:" + jSONObject3);
                if (PushManager.getInstance().getTestEnv()) {
                    str = PushConstants.TEST_POINT_REPORT;
                } else if (PushManager.getInstance().getDebug()) {
                    str = PushConstants.DEBUG_POINT_REPORT;
                } else {
                    str = PushConstants.RELEASE_POINT_REPORT;
                }
                ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
                objectLogUtils2.g("request url:" + str);
                b bVar = new b();
                c cVar = new c(PushConstants.RSA_PUB_KEY);
                PushRequest pushRequest = new PushRequest();
                String c11 = bVar.c(bVar.e(jSONObject3));
                String c12 = bVar.c(cVar.d(bVar.i()));
                pushRequest.data = c11;
                pushRequest.key = c12;
                byte[] c13 = l.c(str, com.transsion.json.b.b(pushRequest).getBytes());
                if (c13 == null) {
                    PushLogUtils.LOG.i("the response data is empty");
                    pp.a.b().c(jSONObject2.toString());
                    return;
                }
                TrackerResponse trackerResponse = (TrackerResponse) com.transsion.json.b.a(new String(c13), TrackerResponse.class);
                if (trackerResponse == null) {
                    PushLogUtils.LOG.i("parse post point BaseResponse failed");
                    pp.a.b().c(jSONObject2.toString());
                    return;
                }
                ObjectLogUtils objectLogUtils3 = PushLogUtils.LOG;
                objectLogUtils3.g("post point response:" + trackerResponse);
                if (trackerResponse.status != 200) {
                    ObjectLogUtils objectLogUtils4 = PushLogUtils.LOG;
                    objectLogUtils4.i("post point response status error, status:" + trackerResponse.status + ", " + trackerResponse.message);
                    pp.a.b().c(jSONObject2.toString());
                    return;
                }
                PushRepository instance = PushRepository.getInstance();
                if (trackerResponse.config.reportType == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                instance.putSpValue(PushConstants.SP_KEY_IMMEDIATELY_TRACK, Boolean.valueOf(z10));
                PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_TRACKER_REPORT_INTERVAL, Long.valueOf(trackerResponse.config.reportTime));
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils5 = PushLogUtils.LOG;
                objectLogUtils5.i("post point Exception: " + e11.getMessage());
                pp.a.b().c(jSONObject2.toString());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void i(final Tracker.KEY key, final Bundle bundle) {
        boolean booleanValue = ((Boolean) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_START_POINT_REPORT, Boolean.FALSE)).booleanValue();
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        objectLogUtils.g("push tracker isStartPointReport:" + booleanValue + ", key:" + key.event);
        if (booleanValue) {
            ThreadManager.executeInBackground(new Runnable() {
                public void run() {
                    JSONObject a11 = PushTracker.this.f(key, bundle);
                    if (!v.g()) {
                        pp.a.b().c(a11.toString());
                        return;
                    }
                    PushTracker.this.h(PushTracker.this.e(), a11);
                }
            });
        }
    }

    public void tracks() {
        boolean booleanValue = ((Boolean) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_START_POINT_REPORT, Boolean.FALSE)).booleanValue();
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        objectLogUtils.g("push trackers isStartPointReport:" + booleanValue);
        if (!booleanValue) {
            PushLogUtils.LOG.g("check tracker report");
        } else if (PushUtils.t()) {
            PushLogUtils.LOG.g("check tracker report");
            ThreadManager.executeInBackground(new Runnable() {
                public void run() {
                    List d11 = pp.a.b().d();
                    if (d11 == null || d11.size() <= 0) {
                        PushLogUtils.LOG.g("No tracker content reporting");
                        return;
                    }
                    PushTracker.this.g(PushTracker.this.e(), d11);
                }
            });
        }
    }
}
