package com.transsion.athena.attribution;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import g5.a;
import g5.c;
import g5.d;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class ReferrerTask implements Runnable {
    private final int mAppId;
    private final Context mContext;
    /* access modifiers changed from: private */
    public a referrerClient;

    public ReferrerTask(Context context, int i11) {
        this.mContext = context;
        this.mAppId = i11;
    }

    private void checkGpReferrer() {
        if (isAppIdGpRefTracked()) {
            AttrLog.d("appId : " + this.mAppId + " referrer has tracked !");
            return;
        }
        String cachedGpRef = getCachedGpRef();
        if (!TextUtils.isEmpty(cachedGpRef)) {
            AttrLog.d("appId : " + this.mAppId + " has cached GP referrer !");
            try {
                trackGpReferrer(cachedGpRef);
                markAppIdGpRefTracked();
            } catch (Exception e11) {
                AttrLog.printStackTrace(e11);
            }
        } else {
            try {
                if (this.referrerClient == null) {
                    this.referrerClient = a.c(this.mContext).a();
                }
                AttrLog.d("appId : " + this.mAppId + " referrerClient startConnection");
                this.referrerClient.d(new c() {
                    public void onInstallReferrerServiceDisconnected() {
                        if (ReferrerTask.this.referrerClient != null) {
                            ReferrerTask.this.referrerClient.a();
                        }
                    }

                    public void onInstallReferrerSetupFinished(int i11) {
                        if (i11 == 0) {
                            AttrLog.d("InstallReferrerResponse.OK");
                            ReferrerTask.this.trackGpReferrer(ReferrerTask.this.referrerClient.b());
                            ReferrerTask.this.markAppIdGpRefTracked();
                        } else if (i11 == 1) {
                            AttrLog.d("InstallReferrerResponse.SERVICE_UNAVAILABLE");
                        } else if (i11 == 2) {
                            try {
                                AttrLog.d("InstallReferrerResponse.FEATURE_NOT_SUPPORTED");
                            } catch (Exception e11) {
                                AttrLog.printStackTrace(e11);
                                if (ReferrerTask.this.referrerClient == null) {
                                    return;
                                }
                            } catch (Throwable th2) {
                                if (ReferrerTask.this.referrerClient != null) {
                                    ReferrerTask.this.referrerClient.a();
                                }
                                throw th2;
                            }
                        }
                        if (ReferrerTask.this.referrerClient == null) {
                            return;
                        }
                        ReferrerTask.this.referrerClient.a();
                    }
                });
            } catch (Exception e12) {
                AttrLog.printStackTrace(e12);
            }
        }
    }

    private void checkPsReferrer() {
        Cursor query;
        if (!isAppIdPsRefTracked()) {
            String cachedPsRef = getCachedPsRef();
            if (!TextUtils.isEmpty(cachedPsRef)) {
                try {
                    trackPsReferrer(cachedPsRef);
                    markAppIdPsRefTracked();
                    return;
                } catch (Exception e11) {
                    AttrLog.printStackTrace(e11);
                    return;
                }
            } else {
                try {
                    query = this.mContext.getContentResolver().query(Uri.parse(AttrConstant.PS_REFERRER_PROVIDER_URI), (String[]) null, (String) null, new String[]{this.mContext.getPackageName()}, (String) null);
                    if (query != null) {
                        if (query.moveToFirst()) {
                            trackPsReferrer(query.getString(0), query.getString(1), query.getString(2), query.getString(3));
                            markAppIdPsRefTracked();
                        } else {
                            AttrLog.d(this.mContext.getPackageName() + " Referrer not found");
                        }
                    }
                    if (query != null) {
                        query.close();
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    AttrLog.printStackTrace(e12);
                    return;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        } else {
            return;
        }
        throw th;
    }

    private String getCachedGpRef() {
        return SpUtils.getInstance(this.mContext).getString(AttrConstant.KEY_GP_REF);
    }

    private String getCachedPsRef() {
        return SpUtils.getInstance(this.mContext).getString(AttrConstant.KEY_PS_REF);
    }

    private boolean isAppIdGpRefTracked() {
        SpUtils instance = SpUtils.getInstance(this.mContext);
        return !TextUtils.isEmpty(instance.getString("key_appid_gp_track_flag_" + this.mAppId));
    }

    private boolean isAppIdPsRefTracked() {
        SpUtils instance = SpUtils.getInstance(this.mContext);
        return !TextUtils.isEmpty(instance.getString("key_appid_ps_track_flag_" + this.mAppId));
    }

    private boolean isGpReferrerValid(d dVar) {
        if (dVar == null) {
            return false;
        }
        String d11 = dVar.d();
        long f11 = dVar.f();
        long b11 = dVar.b();
        if (TextUtils.isEmpty(d11) || f11 <= 0 || b11 < f11) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void markAppIdGpRefTracked() {
        SpUtils instance = SpUtils.getInstance(this.mContext);
        instance.saveString("key_appid_gp_track_flag_" + this.mAppId, String.valueOf(System.currentTimeMillis()));
    }

    private void markAppIdPsRefTracked() {
        SpUtils instance = SpUtils.getInstance(this.mContext);
        instance.saveString("key_appid_ps_track_flag_" + this.mAppId, String.valueOf(System.currentTimeMillis()));
    }

    private void trackGpReferrer(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        Bundle bundle = new Bundle();
        bundle.putString(AttrConstant.KEY_INSTALL_REFERRER, jSONObject.optString(AttrConstant.KEY_INSTALL_REFERRER));
        bundle.putString(AttrConstant.KEY_INSTALL_VERSION, jSONObject.optString(AttrConstant.KEY_INSTALL_VERSION));
        bundle.putLong(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP, jSONObject.optLong(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP));
        bundle.putLong(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP_SERVER, jSONObject.optLong(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP_SERVER));
        bundle.putLong(AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP, jSONObject.optLong(AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP));
        bundle.putLong(AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP_SERVER, jSONObject.optLong(AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP_SERVER));
        bundle.putBoolean(AttrConstant.KEY_GOOGLE_PLAY_INSTANT, jSONObject.optBoolean(AttrConstant.KEY_GOOGLE_PLAY_INSTANT));
        new yi.a(AttrConstant.GP_REFERRER_EVENT, this.mAppId).c(bundle, (Bundle) null).b();
    }

    private void trackPsReferrer(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        Bundle bundle = new Bundle();
        bundle.putString(AttrConstant.KEY_INSTALL_REFERRER, jSONObject.optString(AttrConstant.KEY_INSTALL_REFERRER));
        bundle.putString(AttrConstant.KEY_START_CLICK_TIME, jSONObject.optString(AttrConstant.KEY_START_CLICK_TIME));
        bundle.putString(AttrConstant.KEY_START_DOWNLOAD_TIME, jSONObject.optString(AttrConstant.KEY_START_DOWNLOAD_TIME));
        bundle.putString(AttrConstant.KEY_INSTALLED_FINISH_TIME, jSONObject.optString(AttrConstant.KEY_INSTALLED_FINISH_TIME));
        new yi.a(AttrConstant.PS_REFERRER_EVENT, this.mAppId).c(bundle, (Bundle) null).b();
    }

    public void run() {
        AttrLog.d("====================\\ ReferrerTask start \\================");
        try {
            checkGpReferrer();
            checkPsReferrer();
        } catch (Exception e11) {
            AttrLog.printStackTrace(e11);
        }
        AttrLog.d("====================\\ ReferrerTask end \\================");
    }

    private void trackPsReferrer(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(AttrConstant.KEY_INSTALL_REFERRER, str);
        bundle.putString(AttrConstant.KEY_START_CLICK_TIME, str2);
        bundle.putString(AttrConstant.KEY_START_DOWNLOAD_TIME, str3);
        bundle.putString(AttrConstant.KEY_INSTALLED_FINISH_TIME, str4);
        new yi.a(AttrConstant.PS_REFERRER_EVENT, this.mAppId).c(bundle, (Bundle) null).b();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AttrConstant.KEY_INSTALL_REFERRER, str);
            jSONObject.put(AttrConstant.KEY_START_CLICK_TIME, str2);
            jSONObject.put(AttrConstant.KEY_START_DOWNLOAD_TIME, str3);
            jSONObject.put(AttrConstant.KEY_INSTALLED_FINISH_TIME, str4);
            SpUtils.getInstance(this.mContext).saveString(AttrConstant.KEY_PS_REF, jSONObject.toString());
        } catch (Exception e11) {
            AttrLog.printStackTrace(e11);
        }
    }

    /* access modifiers changed from: private */
    public void trackGpReferrer(d dVar) {
        if (dVar != null) {
            String d11 = dVar.d();
            String e11 = dVar.e();
            long f11 = dVar.f();
            long g11 = dVar.g();
            long b11 = dVar.b();
            long c11 = dVar.c();
            boolean a11 = dVar.a();
            Bundle bundle = new Bundle();
            bundle.putString(AttrConstant.KEY_INSTALL_REFERRER, d11);
            bundle.putString(AttrConstant.KEY_INSTALL_VERSION, e11);
            bundle.putLong(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP, f11);
            long j11 = f11;
            bundle.putLong(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP_SERVER, g11);
            bundle.putLong(AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP, b11);
            String str = AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP;
            bundle.putLong(AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP_SERVER, c11);
            String str2 = AttrConstant.KEY_INSTALL_BEGIN_TIMESTAMP_SERVER;
            bundle.putBoolean(AttrConstant.KEY_GOOGLE_PLAY_INSTANT, a11);
            String str3 = AttrConstant.KEY_GOOGLE_PLAY_INSTANT;
            boolean z10 = a11;
            long j12 = c11;
            new yi.a(AttrConstant.GP_REFERRER_EVENT, this.mAppId).c(bundle, (Bundle) null).b();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AttrConstant.KEY_INSTALL_REFERRER, d11);
                jSONObject.put(AttrConstant.KEY_INSTALL_VERSION, e11);
                jSONObject.put(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP, j11);
                jSONObject.put(AttrConstant.KEY_REFERRER_CLICK_TIMESTAMP_SERVER, g11);
                jSONObject.put(str, b11);
                jSONObject.put(str2, j12);
                jSONObject.put(str3, z10);
                SpUtils.getInstance(this.mContext).saveString(AttrConstant.KEY_GP_REF, jSONObject.toString());
            } catch (Exception e12) {
                AttrLog.printStackTrace(e12);
            }
        }
    }
}
