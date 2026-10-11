package com.transsion.gslb;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import java.util.Map;

/* compiled from: source */
public class GslbSdk {
    public static Context context;
    public static String deviceId;
    public static boolean isDebug;
    public static String mcc;
    public static volatile Worker worker;

    /* compiled from: source */
    public interface GetDomainListener {
        void onGslbFail(String str);

        void onGslbSuccess(String str);
    }

    /* compiled from: source */
    public interface GslbInitListener {
        void onInitFail(String str);

        void onInitSuccess(Map<String, String> map);
    }

    /* compiled from: source */
    public interface InitListener {
        void onInitFail();

        void onInitSuccess(Map<String, String> map);
    }

    /* compiled from: source */
    public interface ResultListener {
        void onGslbFail();

        void onGslbSuccess(String str);
    }

    public static Context getContext() {
        return context;
    }

    public static String getCountry() {
        return DomainManager.getInstance().getCountry();
    }

    public static String getDeviceId() {
        return deviceId;
    }

    public static String getDomain(String str, boolean z10) {
        if (worker == null) {
            Utils.LOG.i("GslbSdk is not initialized");
            return str;
        } else if (TextUtils.isEmpty(str)) {
            Utils.LOG.i("url is empty");
            return str;
        } else {
            String domain = Utils.getDomain(str);
            String domain2 = DomainManager.getInstance().getDomain(domain);
            if (domain2 != null && !domain2.equals(DomainManager.BLANK_DOMAIN)) {
                return str.replace(domain, domain2);
            }
            if (domain2 == null) {
                ObjectLogUtils objectLogUtils = Utils.LOG;
                objectLogUtils.z(domain + " is not in init list ");
            }
            if (z10) {
                return str;
            }
            return null;
        }
    }

    public static String getMcc() {
        return mcc;
    }

    public static Worker getWorker() {
        return worker;
    }

    public static void init(Context context2, String[] strArr, GslbInitListener gslbInitListener) {
        context = context2.getApplicationContext();
        if (worker == null) {
            worker = Worker.getInstance();
        }
        if (strArr == null || strArr.length <= 0) {
            Log.e("GslbSdk", "Init with invalid domains");
        } else {
            worker.addListeners(new ListenerBean(true, strArr, gslbInitListener));
        }
    }

    public static boolean isInitSuccess(String str) {
        if (worker == null) {
            Utils.LOG.i("GslbSdk is not initialized");
            return false;
        } else if (str != null) {
            return !TextUtils.isEmpty(getDomain(str, false));
        } else {
            return false;
        }
    }

    public static boolean isTestMode() {
        return isDebug;
    }

    public static void reset() {
        if (context != null) {
            DomainManager.getInstance().reset();
        }
    }

    public static void setDebug(boolean z10) {
        Utils.LOG.m().r(z10);
        isDebug = z10;
    }

    public static boolean reset(String str) {
        if (context != null) {
            return DomainManager.getInstance().reset(str);
        }
        return false;
    }

    public static void init(Context context2, String[] strArr, InitListener initListener) {
        context = context2.getApplicationContext();
        if (worker == null) {
            worker = Worker.getInstance();
        }
        if (strArr == null || strArr.length <= 0) {
            Log.e("GslbSdk", "Init with invalid domains");
        } else {
            worker.addListeners(new ListenerBean(strArr, initListener));
        }
    }

    public static void getDomain(String str, GetDomainListener getDomainListener) {
        if (worker == null) {
            Utils.LOG.i("GslbSdk is not initialized");
            if (getDomainListener != null) {
                getDomainListener.onGslbFail("GslbSdk is not initialized");
            }
        } else if (TextUtils.isEmpty(str)) {
            Utils.LOG.i("url is empty");
            if (getDomainListener != null) {
                getDomainListener.onGslbFail("input url is empty");
            }
        } else {
            String domain = Utils.getDomain(str);
            String domain2 = DomainManager.getInstance().getDomain(domain);
            if (domain2 == null) {
                ObjectLogUtils objectLogUtils = Utils.LOG;
                objectLogUtils.z(domain + " this domain is not in init list ");
                if (getDomainListener != null) {
                    getDomainListener.onGslbFail("this domain is not in init list");
                }
            } else if (domain2.equals(DomainManager.BLANK_DOMAIN)) {
                worker.addListeners(new ListenerBean(true, str, getDomainListener));
            } else if (getDomainListener != null) {
                getDomainListener.onGslbSuccess(str.replace(domain, domain2));
            }
        }
    }

    public static void init(Context context2, String str, String str2, String[] strArr, GslbInitListener gslbInitListener) {
        mcc = str;
        deviceId = str2;
        init(context2, strArr, gslbInitListener);
    }

    public static void init(Context context2, String str, String str2, String[] strArr, InitListener initListener) {
        mcc = str;
        deviceId = str2;
        init(context2, strArr, initListener);
    }

    public static void getDomain(String str, ResultListener resultListener) {
        if (worker == null) {
            Utils.LOG.i("GslbSdk is not initialized");
            if (resultListener != null) {
                resultListener.onGslbFail();
            }
        } else if (TextUtils.isEmpty(str)) {
            Utils.LOG.i("url is empty");
            if (resultListener != null) {
                resultListener.onGslbFail();
            }
        } else {
            String domain = Utils.getDomain(str);
            String domain2 = DomainManager.getInstance().getDomain(domain);
            if (domain2 == null) {
                ObjectLogUtils objectLogUtils = Utils.LOG;
                objectLogUtils.z(domain + " this domain is not in init list ");
                if (resultListener != null) {
                    resultListener.onGslbFail();
                }
            } else if (domain2.equals(DomainManager.BLANK_DOMAIN)) {
                worker.addListeners(new ListenerBean(str, resultListener));
            } else if (resultListener != null) {
                resultListener.onGslbSuccess(str.replace(domain, domain2));
            }
        }
    }
}
