/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.DomainManager;
import com.transsion.gslb.GslbSdk$GetDomainListener;
import com.transsion.gslb.GslbSdk$GslbInitListener;
import com.transsion.gslb.GslbSdk$InitListener;
import com.transsion.gslb.GslbSdk$ResultListener;
import com.transsion.gslb.ListenerBean;
import com.transsion.gslb.Utils;
import com.transsion.gslb.Worker;

public class GslbSdk {
    public static Context context;
    public static String deviceId;
    public static boolean isDebug;
    public static String mcc;
    public static volatile Worker worker;

    public static Context getContext() {
        return context;
    }

    public static String getCountry() {
        return DomainManager.getInstance().getCountry();
    }

    public static String getDeviceId() {
        return deviceId;
    }

    public static String getDomain(String string2, boolean bl) {
        CharSequence charSequence;
        boolean bl2;
        Object object = worker;
        if (object == null) {
            Utils.LOG.i("GslbSdk is not initialized");
            return string2;
        }
        boolean bl3 = TextUtils.isEmpty(string2);
        if (bl3) {
            Utils.LOG.i("url is empty");
            return string2;
        }
        object = Utils.getDomain(string2);
        Object object2 = DomainManager.getInstance().getDomain((String)object);
        if (object2 != null && !(bl2 = ((String)object2).equals(charSequence = "blank"))) {
            return string2.replace((CharSequence)object, (CharSequence)object2);
        }
        if (object2 == null) {
            object2 = Utils.LOG;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(" is not in init list ");
            object = ((StringBuilder)charSequence).toString();
            ((ObjectLogUtils)object2).z(object);
        }
        if (bl) {
            return string2;
        }
        return null;
    }

    public static void getDomain(String object, GslbSdk$GetDomainListener gslbSdk$GetDomainListener) {
        Object object2 = worker;
        if (object2 == null) {
            object = Utils.LOG;
            object2 = "GslbSdk is not initialized";
            ((ObjectLogUtils)object).i(object2);
            if (gslbSdk$GetDomainListener != null) {
                gslbSdk$GetDomainListener.onGslbFail((String)object2);
            }
            return;
        }
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            object = Utils.LOG;
            object2 = "url is empty";
            ((ObjectLogUtils)object).i(object2);
            if (gslbSdk$GetDomainListener != null) {
                object = "input url is empty";
                gslbSdk$GetDomainListener.onGslbFail((String)object);
            }
            return;
        }
        object2 = Utils.getDomain((String)object);
        Object object3 = DomainManager.getInstance().getDomain((String)object2);
        if (object3 == null) {
            object = Utils.LOG;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" this domain is not in init list ");
            object2 = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object).z(object2);
            if (gslbSdk$GetDomainListener != null) {
                object = "this domain is not in init list";
                gslbSdk$GetDomainListener.onGslbFail((String)object);
            }
        } else {
            String string2 = "blank";
            boolean bl2 = ((String)object3).equals(string2);
            if (bl2) {
                object2 = worker;
                bl2 = true;
                object3 = new ListenerBean(bl2, (String)object, gslbSdk$GetDomainListener);
                ((Worker)object2).addListeners((ListenerBean)object3);
            } else if (gslbSdk$GetDomainListener != null) {
                object = ((String)object).replace((CharSequence)object2, (CharSequence)object3);
                gslbSdk$GetDomainListener.onGslbSuccess((String)object);
            }
        }
    }

    public static void getDomain(String object, GslbSdk$ResultListener gslbSdk$ResultListener) {
        Object object2 = worker;
        if (object2 == null) {
            object = Utils.LOG;
            object2 = "GslbSdk is not initialized";
            ((ObjectLogUtils)object).i(object2);
            if (gslbSdk$ResultListener != null) {
                gslbSdk$ResultListener.onGslbFail();
            }
            return;
        }
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            object = Utils.LOG;
            object2 = "url is empty";
            ((ObjectLogUtils)object).i(object2);
            if (gslbSdk$ResultListener != null) {
                gslbSdk$ResultListener.onGslbFail();
            }
            return;
        }
        object2 = Utils.getDomain((String)object);
        Object object3 = DomainManager.getInstance().getDomain((String)object2);
        if (object3 == null) {
            object = Utils.LOG;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" this domain is not in init list ");
            object2 = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object).z(object2);
            if (gslbSdk$ResultListener != null) {
                gslbSdk$ResultListener.onGslbFail();
            }
        } else {
            String string2 = "blank";
            boolean bl2 = ((String)object3).equals(string2);
            if (bl2) {
                object2 = worker;
                object3 = new ListenerBean((String)object, gslbSdk$ResultListener);
                ((Worker)object2).addListeners((ListenerBean)object3);
            } else if (gslbSdk$ResultListener != null) {
                object = ((String)object).replace((CharSequence)object2, (CharSequence)object3);
                gslbSdk$ResultListener.onGslbSuccess((String)object);
            }
        }
    }

    public static String getMcc() {
        return mcc;
    }

    public static Worker getWorker() {
        return worker;
    }

    public static void init(Context context, String string2, String string3, String[] stringArray, GslbSdk$GslbInitListener gslbSdk$GslbInitListener) {
        mcc = string2;
        deviceId = string3;
        GslbSdk.init(context, stringArray, gslbSdk$GslbInitListener);
    }

    public static void init(Context context, String string2, String string3, String[] stringArray, GslbSdk$InitListener gslbSdk$InitListener) {
        mcc = string2;
        deviceId = string3;
        GslbSdk.init(context, stringArray, gslbSdk$InitListener);
    }

    public static void init(Context object, String[] stringArray, GslbSdk$GslbInitListener gslbSdk$GslbInitListener) {
        int n8;
        context = ((Context)object).getApplicationContext();
        object = worker;
        if (object == null) {
            worker = object = Worker.getInstance();
        }
        if (stringArray != null && (n8 = stringArray.length) > 0) {
            object = worker;
            boolean bl = true;
            ListenerBean listenerBean = new ListenerBean(bl, stringArray, gslbSdk$GslbInitListener);
            ((Worker)object).addListeners(listenerBean);
        } else {
            object = "GslbSdk";
            stringArray = "Init with invalid domains";
            Log.e((String)object, (String)stringArray);
        }
    }

    public static void init(Context object, String[] stringArray, GslbSdk$InitListener gslbSdk$InitListener) {
        int n8;
        context = ((Context)object).getApplicationContext();
        object = worker;
        if (object == null) {
            worker = object = Worker.getInstance();
        }
        if (stringArray != null && (n8 = stringArray.length) > 0) {
            object = worker;
            ListenerBean listenerBean = new ListenerBean(stringArray, gslbSdk$InitListener);
            ((Worker)object).addListeners(listenerBean);
        } else {
            object = "GslbSdk";
            stringArray = "Init with invalid domains";
            Log.e((String)object, (String)stringArray);
        }
    }

    public static boolean isInitSuccess(String string2) {
        Worker worker = GslbSdk.worker;
        if (worker == null) {
            Utils.LOG.i("GslbSdk is not initialized");
            return false;
        }
        if (string2 != null) {
            return TextUtils.isEmpty(GslbSdk.getDomain(string2, false)) ^ true;
        }
        return false;
    }

    public static boolean isTestMode() {
        return isDebug;
    }

    public static void reset() {
        Object object = context;
        if (object != null) {
            object = DomainManager.getInstance();
            ((DomainManager)object).reset();
        }
    }

    public static boolean reset(String string2) {
        Context context = GslbSdk.context;
        if (context != null) {
            return DomainManager.getInstance().reset(string2);
        }
        return false;
    }

    public static void setDebug(boolean bl) {
        Utils.LOG.m().r(bl);
        isDebug = bl;
    }
}

