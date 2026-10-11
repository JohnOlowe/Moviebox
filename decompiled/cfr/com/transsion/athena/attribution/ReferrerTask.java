/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.attribution;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.athena.attribution.AttrLog;
import com.transsion.athena.attribution.ReferrerTask$1;
import com.transsion.athena.attribution.SpUtils;
import g5.a;
import g5.a$b;
import g5.c;
import g5.d;
import org.json.JSONObject;

public class ReferrerTask
implements Runnable {
    private final int mAppId;
    private final Context mContext;
    private a referrerClient;

    public ReferrerTask(Context context, int n8) {
        this.mContext = context;
        this.mAppId = n8;
    }

    static /* synthetic */ a access$000(ReferrerTask referrerTask) {
        return referrerTask.referrerClient;
    }

    static /* synthetic */ void access$100(ReferrerTask referrerTask, d d9) {
        referrerTask.trackGpReferrer(d9);
    }

    static /* synthetic */ void access$200(ReferrerTask referrerTask) {
        referrerTask.markAppIdGpRefTracked();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void checkGpReferrer() {
        Exception exception3;
        block7: {
            Object object;
            Object object2;
            block6: {
                boolean bl = this.isAppIdGpRefTracked();
                object2 = "appId : ";
                if (bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object2);
                    int n8 = this.mAppId;
                    stringBuilder.append(n8);
                    stringBuilder.append(" referrer has tracked !");
                    AttrLog.d(stringBuilder.toString());
                    return;
                }
                object = this.getCachedGpRef();
                boolean bl2 = TextUtils.isEmpty((CharSequence)object);
                if (!bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object2);
                    int n9 = this.mAppId;
                    stringBuilder.append(n9);
                    stringBuilder.append(" has cached GP referrer !");
                    object2 = stringBuilder.toString();
                    AttrLog.d((String)object2);
                    try {
                        this.trackGpReferrer((String)object);
                        this.markAppIdGpRefTracked();
                        return;
                    }
                    catch (Exception exception2) {
                        AttrLog.printStackTrace(exception2);
                    }
                    return;
                }
                try {
                    object = this.referrerClient;
                    if (object != null) break block6;
                    object = this.mContext;
                    object = a.c((Context)object);
                    this.referrerClient = object = ((a$b)object).a();
                }
                catch (Exception exception3) {
                    break block7;
                }
            }
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object2);
            int n10 = this.mAppId;
            ((StringBuilder)object).append(n10);
            object2 = " referrerClient startConnection";
            ((StringBuilder)object).append((String)object2);
            object = ((StringBuilder)object).toString();
            AttrLog.d((String)object);
            object = this.referrerClient;
            object2 = new ReferrerTask$1(this);
            ((a)object).d((c)object2);
            return;
        }
        AttrLog.printStackTrace(exception3);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void checkPsReferrer() {
        Exception exception3222;
        block12: {
            Object object;
            block11: {
                boolean bl = this.isAppIdPsRefTracked();
                if (bl) {
                    return;
                }
                object = this.getCachedPsRef();
                boolean bl2 = TextUtils.isEmpty((CharSequence)object);
                if (!bl2) {
                    try {
                        this.trackPsReferrer((String)object);
                        this.markAppIdPsRefTracked();
                        return;
                    }
                    catch (Exception exception2) {
                        AttrLog.printStackTrace(exception2);
                    }
                    return;
                }
                Object object2 = Uri.parse("content://com.transsion.appmarket.data/info");
                Object object3 = this.mContext.getContentResolver();
                object = this.mContext.getPackageName();
                String[] stringArray = new String[]{object};
                int n8 = 0;
                String string2 = null;
                int n9 = 0;
                String string3 = null;
                object = ((ContentResolver)object3).query((Uri)object2, null, null, stringArray, null);
                if (object == null) break block11;
                {
                    Throwable throwable2222;
                    block14: {
                        block13: {
                            catch (Exception exception3222) {
                                break block12;
                            }
                            try {
                                bl2 = object.moveToFirst();
                                if (!bl2) break block13;
                                bl2 = false;
                                object3 = null;
                                object3 = object.getString(0);
                                int n10 = 1;
                                object2 = object.getString(n10);
                                n9 = 2;
                                string3 = object.getString(n9);
                                n8 = 3;
                                string2 = object.getString(n8);
                                this.trackPsReferrer((String)object3, (String)object2, string3, string2);
                                this.markAppIdPsRefTracked();
                            }
                            catch (Throwable throwable2222) {
                                break block14;
                            }
                        }
                        object3 = new StringBuilder();
                        object2 = this.mContext;
                        object2 = ((Context)object2).getPackageName();
                        ((StringBuilder)object3).append((String)object2);
                        object2 = " Referrer not found";
                        ((StringBuilder)object3).append((String)object2);
                        object3 = ((StringBuilder)object3).toString();
                        AttrLog.d((String)object3);
                    }
                    try {
                        object.close();
                        throw throwable2222;
                    }
                    catch (Throwable throwable3) {}
                    throwable2222.addSuppressed(throwable3);
                    throw throwable2222;
                }
            }
            if (object == null) return;
            object.close();
            return;
        }
        AttrLog.printStackTrace(exception3222);
    }

    private String getCachedGpRef() {
        return SpUtils.getInstance(this.mContext).getString("key_referrer_google_play");
    }

    private String getCachedPsRef() {
        return SpUtils.getInstance(this.mContext).getString("key_referrer_palm_store");
    }

    private boolean isAppIdGpRefTracked() {
        SpUtils spUtils = SpUtils.getInstance(this.mContext);
        CharSequence charSequence = new StringBuilder();
        charSequence.append("key_appid_gp_track_flag_");
        int n8 = this.mAppId;
        charSequence.append(n8);
        charSequence = charSequence.toString();
        return TextUtils.isEmpty(spUtils.getString((String)charSequence)) ^ true;
    }

    private boolean isAppIdPsRefTracked() {
        SpUtils spUtils = SpUtils.getInstance(this.mContext);
        CharSequence charSequence = new StringBuilder();
        charSequence.append("key_appid_ps_track_flag_");
        int n8 = this.mAppId;
        charSequence.append(n8);
        charSequence = charSequence.toString();
        return TextUtils.isEmpty(spUtils.getString((String)charSequence)) ^ true;
    }

    private boolean isGpReferrerValid(d d9) {
        boolean bl = false;
        if (d9 != null) {
            long l8;
            long l9;
            String string2 = d9.d();
            long l10 = d9.f();
            long l11 = d9.b();
            int n8 = TextUtils.isEmpty(string2);
            if (n8 == 0 && (n8 = (l9 = l10 - (l8 = 0L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0 && (n8 = (int)(l11 == l10 ? 0 : (l11 < l10 ? -1 : 1))) >= 0) {
                bl = true;
            }
        }
        return bl;
    }

    private void markAppIdGpRefTracked() {
        SpUtils spUtils = SpUtils.getInstance(this.mContext);
        CharSequence charSequence = new StringBuilder();
        charSequence.append("key_appid_gp_track_flag_");
        int n8 = this.mAppId;
        charSequence.append(n8);
        charSequence = charSequence.toString();
        String string2 = String.valueOf(System.currentTimeMillis());
        spUtils.saveString((String)charSequence, string2);
    }

    private void markAppIdPsRefTracked() {
        SpUtils spUtils = SpUtils.getInstance(this.mContext);
        CharSequence charSequence = new StringBuilder();
        charSequence.append("key_appid_ps_track_flag_");
        int n8 = this.mAppId;
        charSequence.append(n8);
        charSequence = charSequence.toString();
        String string2 = String.valueOf(System.currentTimeMillis());
        spUtils.saveString((String)charSequence, string2);
    }

    private void trackGpReferrer(d object) {
        if (object == null) {
            return;
        }
        Object object2 = ((d)object).d();
        String string2 = ((d)object).e();
        long l8 = ((d)object).f();
        long l9 = ((d)object).g();
        long l10 = ((d)object).b();
        long l11 = ((d)object).c();
        boolean bl = ((d)object).a();
        Bundle bundle = new Bundle();
        String string3 = "insref";
        bundle.putString(string3, (String)object2);
        String string4 = "insver";
        bundle.putString(string4, string2);
        String string5 = "refcltmp";
        bundle.putLong(string5, l8);
        String string6 = "refclsvr";
        bundle.putLong(string6, l9);
        Object object3 = "insbgtmp";
        bundle.putLong((String)object3, l10);
        object = object3;
        object3 = "insbgsvr";
        bundle.putLong((String)object3, l11);
        String string7 = object3;
        object3 = "gpinsprm";
        bundle.putBoolean((String)object3, bl);
        String string8 = object3;
        String string9 = "gp_referrer";
        long l12 = l11;
        int n8 = this.mAppId;
        object3 = new yi.a(string9, n8);
        n8 = 0;
        object3 = ((yi.a)object3).c(bundle, null);
        ((yi.a)object3).b();
        object3 = new JSONObject();
        ((JSONObject)object3).put(string3, object2);
        ((JSONObject)object3).put(string4, string2);
        l11 = l8;
        ((JSONObject)object3).put(string5, l8);
        ((JSONObject)object3).put(string6, l9);
        object2 = object;
        ((JSONObject)object3).put((String)object, l10);
        object2 = string7;
        ((JSONObject)object3).put(string7, l12);
        string2 = string8;
        ((JSONObject)object3).put(string8, bl);
        object2 = this.mContext;
        object2 = SpUtils.getInstance((Context)object2);
        string2 = "key_referrer_google_play";
        string6 = ((JSONObject)object3).toString();
        try {
            ((SpUtils)object2).saveString(string2, string6);
        }
        catch (Exception exception) {
            AttrLog.printStackTrace(exception);
        }
    }

    private void trackGpReferrer(String object) {
        Object object2 = new JSONObject((String)object);
        object = new Bundle();
        String string2 = "insref";
        String string3 = ((JSONObject)object2).optString(string2);
        ((BaseBundle)object).putString(string2, string3);
        string2 = "insver";
        string3 = ((JSONObject)object2).optString(string2);
        ((BaseBundle)object).putString(string2, string3);
        string2 = "refcltmp";
        long l8 = ((JSONObject)object2).optLong(string2);
        ((BaseBundle)object).putLong(string2, l8);
        string2 = "refclsvr";
        l8 = ((JSONObject)object2).optLong(string2);
        ((BaseBundle)object).putLong(string2, l8);
        string2 = "insbgtmp";
        l8 = ((JSONObject)object2).optLong(string2);
        ((BaseBundle)object).putLong(string2, l8);
        string2 = "insbgsvr";
        l8 = ((JSONObject)object2).optLong(string2);
        ((BaseBundle)object).putLong(string2, l8);
        string2 = "gpinsprm";
        boolean bl = ((JSONObject)object2).optBoolean(string2);
        ((BaseBundle)object).putBoolean(string2, bl);
        int n8 = this.mAppId;
        object2 = new yi.a("gp_referrer", n8);
        ((yi.a)object2).c((Bundle)object, null).b();
    }

    private void trackPsReferrer(String object) {
        Object object2 = new JSONObject((String)object);
        object = new Bundle();
        String string2 = "insref";
        String string3 = ((JSONObject)object2).optString(string2);
        ((BaseBundle)object).putString(string2, string3);
        string2 = "strclts";
        string3 = ((JSONObject)object2).optString(string2);
        ((BaseBundle)object).putString(string2, string3);
        string2 = "strdwts";
        string3 = ((JSONObject)object2).optString(string2);
        ((BaseBundle)object).putString(string2, string3);
        string2 = "insfnsts";
        object2 = ((JSONObject)object2).optString(string2);
        ((BaseBundle)object).putString(string2, (String)object2);
        int n8 = this.mAppId;
        object2 = new yi.a("ps_referrer", n8);
        ((yi.a)object2).c((Bundle)object, null).b();
    }

    private void trackPsReferrer(String object, String string2, String string3, String string4) {
        Object object2 = new Bundle();
        String string5 = "insref";
        ((BaseBundle)object2).putString(string5, (String)object);
        String string6 = "strclts";
        ((BaseBundle)object2).putString(string6, string2);
        String string7 = "strdwts";
        ((BaseBundle)object2).putString(string7, string3);
        String string8 = "insfnsts";
        ((BaseBundle)object2).putString(string8, string4);
        int n8 = this.mAppId;
        yi.a a9 = new yi.a("ps_referrer", n8);
        object2 = a9.c((Bundle)object2, null);
        ((yi.a)object2).b();
        object2 = new JSONObject();
        ((JSONObject)object2).put(string5, object);
        ((JSONObject)object2).put(string6, string2);
        ((JSONObject)object2).put(string7, string3);
        ((JSONObject)object2).put(string8, string4);
        object = this.mContext;
        object = SpUtils.getInstance((Context)object);
        string2 = "key_referrer_palm_store";
        string3 = ((JSONObject)object2).toString();
        try {
            ((SpUtils)object).saveString(string2, string3);
        }
        catch (Exception exception) {
            AttrLog.printStackTrace(exception);
        }
    }

    public void run() {
        String string2 = "====================\\ ReferrerTask start \\================";
        AttrLog.d(string2);
        try {
            this.checkGpReferrer();
            this.checkPsReferrer();
        }
        catch (Exception exception) {
            AttrLog.printStackTrace(exception);
        }
        AttrLog.d("====================\\ ReferrerTask end \\================");
    }
}

