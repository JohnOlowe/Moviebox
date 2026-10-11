package com.transsion.gslb;

import android.text.TextUtils;
import android.util.Log;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.GslbSdk;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class DomainManager {
    public static final String BLANK_DOMAIN = "blank";
    public static volatile DomainManager INSTANCE;
    public final String SEPARATOR = UrlUtils.AND_MARK;
    public final long SYNC_TRY_TIMES = 4;
    public String countryCode = "";
    public Map<String, String> domainMap = new ConcurrentHashMap();
    public String filePath;
    public long firstSyncTryTime = 0;
    public String lastGaid = "";
    public long lastSyncTime;
    public List<ListenerBean> listenerBeans = new ArrayList();
    public String sp_name = "gslb_";
    public long syncInterval = 86400000;
    public long syncTimes = 0;

    public DomainManager() {
        this.sp_name += Utils.getCurProcessName(GslbSdk.getContext());
        this.filePath = GslbSdk.getContext().getFilesDir().getPath() + File.separator + this.sp_name;
        read();
        if (this.domainMap.size() == 0) {
            this.domainMap.put("dsu.shalltry.com", BLANK_DOMAIN);
            this.domainMap.put("dsc.shalltry.com", BLANK_DOMAIN);
            this.domainMap.put("api.twibida.com", BLANK_DOMAIN);
        }
        checkSync();
    }

    public static DomainManager getInstance() {
        if (INSTANCE == null) {
            synchronized (DomainManager.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new DomainManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return INSTANCE;
    }

    private boolean isDomain(String str) {
        if (TextUtils.isEmpty(str) || str.equals(BLANK_DOMAIN)) {
            return false;
        }
        return true;
    }

    private void read() {
        String[] split = Utils.bufferRead(new File(this.filePath)).split(UrlUtils.AND_MARK);
        if (split.length >= 4) {
            try {
                this.domainMap = Utils.stringToMap(split[0]);
                this.lastGaid = split[1];
                this.syncInterval = Long.parseLong(split[2]);
                this.lastSyncTime = Long.parseLong(split[3]);
                this.countryCode = split[4];
            } catch (Throwable unused) {
            }
        }
    }

    private void write() {
        Utils.bufferSave(this.filePath, Utils.mapToString(this.domainMap) + UrlUtils.AND_MARK + this.lastGaid + UrlUtils.AND_MARK + this.syncInterval + UrlUtils.AND_MARK + this.lastSyncTime + UrlUtils.AND_MARK + this.countryCode);
    }

    public void addListener(ListenerBean listenerBean) {
        GslbSdk.ResultListener resultListener;
        GslbSdk.GetDomainListener getDomainListener;
        GslbSdk.ResultListener resultListener2;
        GslbSdk.GetDomainListener getDomainListener2;
        GslbSdk.InitListener initListener;
        GslbSdk.GslbInitListener gslbInitListener;
        GslbSdk.InitListener initListener2;
        GslbSdk.GslbInitListener gslbInitListener2;
        if (listenerBean.domains != null) {
            boolean z10 = true;
            int i11 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                String[] strArr = listenerBean.domains;
                if (i11 >= strArr.length) {
                    break;
                }
                strArr[i11] = Utils.getDomain(strArr[i11]);
                if (!TextUtils.isEmpty(listenerBean.domains[i11])) {
                    String str = this.domainMap.get(listenerBean.domains[i11]);
                    if (str == null) {
                        this.domainMap.put(listenerBean.domains[i11], BLANK_DOMAIN);
                        z11 = true;
                    } else if (!isDomain(str)) {
                        z12 = true;
                    }
                    z10 = false;
                }
                i11++;
            }
            if (z10) {
                boolean z13 = listenerBean.isNewInitListener;
                if (z13 && (gslbInitListener2 = listenerBean.gslbInitListener) != null) {
                    gslbInitListener2.onInitFail("all domains are empty");
                } else if (!z13 && (initListener2 = listenerBean.initListener) != null) {
                    initListener2.onInitFail();
                }
            } else if (z11) {
                write();
            } else if (!z12 && !TextUtils.isEmpty(getCountry())) {
                boolean z14 = listenerBean.isNewInitListener;
                if (z14 && (gslbInitListener = listenerBean.gslbInitListener) != null) {
                    gslbInitListener.onInitSuccess(new HashMap(this.domainMap));
                    return;
                } else if (!z14 && (initListener = listenerBean.initListener) != null) {
                    initListener.onInitSuccess(new HashMap(this.domainMap));
                    return;
                } else {
                    return;
                }
            }
            this.listenerBeans.add(listenerBean);
            return;
        }
        String str2 = listenerBean.url;
        if (str2 != null && listenerBean.resultListener != null) {
            String domain = Utils.getDomain(str2);
            String str3 = this.domainMap.get(domain);
            if (isDomain(str3)) {
                boolean z15 = listenerBean.isNewDomainListener;
                if (z15 && (getDomainListener2 = listenerBean.gslbDomainListener) != null) {
                    getDomainListener2.onGslbSuccess(listenerBean.url.replace(domain, str3));
                } else if (!z15 && (resultListener2 = listenerBean.resultListener) != null) {
                    resultListener2.onGslbSuccess(listenerBean.url.replace(domain, str3));
                }
            } else {
                this.listenerBeans.add(listenerBean);
            }
        } else if (str2 != null && listenerBean.gslbDomainListener != null) {
            String domain2 = Utils.getDomain(str2);
            String str4 = this.domainMap.get(domain2);
            if (isDomain(str4)) {
                boolean z16 = listenerBean.isNewDomainListener;
                if (z16 && (getDomainListener = listenerBean.gslbDomainListener) != null) {
                    getDomainListener.onGslbSuccess(listenerBean.url.replace(domain2, str4));
                } else if (!z16 && (resultListener = listenerBean.resultListener) != null) {
                    resultListener.onGslbSuccess(listenerBean.url.replace(domain2, str4));
                }
            } else {
                this.listenerBeans.add(listenerBean);
            }
        }
    }

    public void checkAllListener() {
        for (ListenerBean next : this.listenerBeans) {
            if (next.domains != null) {
                boolean z10 = false;
                int i11 = 0;
                while (true) {
                    String[] strArr = next.domains;
                    if (i11 < strArr.length) {
                        if (this.domainMap.containsKey(strArr[i11]) && !isDomain(this.domainMap.get(next.domains[i11]))) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    } else {
                        break;
                    }
                }
                GslbSdk.InitListener initListener = next.initListener;
                if (initListener != null) {
                    if (z10) {
                        initListener.onInitFail();
                    } else {
                        initListener.onInitSuccess(new HashMap(this.domainMap));
                    }
                }
            } else {
                String str = next.url;
                if (!(str == null || next.resultListener == null)) {
                    String domain = Utils.getDomain(str);
                    String str2 = this.domainMap.get(domain);
                    if (isDomain(str2)) {
                        next.resultListener.onGslbSuccess(next.url.replace(domain, str2));
                    } else {
                        next.resultListener.onGslbFail();
                    }
                }
            }
        }
        this.listenerBeans.clear();
    }

    public void checkSync() {
        Worker worker;
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(this.firstSyncTryTime - currentTimeMillis) > 86400000) {
            this.syncTimes = 0;
        }
        long j11 = this.lastSyncTime;
        if (j11 > 0 && Math.abs(currentTimeMillis - j11) > this.syncInterval) {
            long j12 = this.syncTimes;
            if (j12 == 0) {
                this.firstSyncTryTime = currentTimeMillis;
            }
            if (j12 < 4 && (worker = GslbSdk.getWorker()) != null) {
                worker.syncData();
            }
            this.syncTimes++;
        }
    }

    public List<String> getAllDomains() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> key : this.domainMap.entrySet()) {
            arrayList.add(key.getKey());
        }
        return arrayList;
    }

    public List<String> getBlankDomains() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.domainMap.entrySet()) {
            if (!isDomain((String) next.getValue())) {
                arrayList.add(next.getKey());
            }
        }
        return arrayList;
    }

    public String getCountry() {
        return this.countryCode;
    }

    public String getDomain(String str) {
        String str2 = this.domainMap.get(str);
        checkSync();
        return str2;
    }

    public String getLastGaid() {
        return this.lastGaid;
    }

    public void mergeResult(Map<String, String> map, boolean z10) {
        for (Map.Entry next : map.entrySet()) {
            if (!isDomain(this.domainMap.get(next.getKey())) || z10) {
                this.domainMap.put(next.getKey(), next.getValue());
            }
        }
    }

    public void notifyListener() {
        GslbSdk.GetDomainListener getDomainListener;
        GslbSdk.ResultListener resultListener;
        GslbSdk.GslbInitListener gslbInitListener;
        GslbSdk.InitListener initListener;
        try {
            for (ListenerBean next : this.listenerBeans) {
                boolean z10 = next.isNewInitListener;
                int i11 = 0;
                if (!z10 && next.initListener != null) {
                    String[] strArr = next.domains;
                    int length = strArr.length;
                    boolean z11 = false;
                    while (i11 < length) {
                        String str = strArr[i11];
                        if (!TextUtils.isEmpty(str) && !isDomain(this.domainMap.get(str))) {
                            z11 = true;
                        }
                        i11++;
                    }
                    if (z11) {
                        next.initListener.onInitFail();
                    } else if (!TextUtils.isEmpty(getCountry())) {
                        next.initListener.onInitSuccess(new HashMap(this.domainMap));
                    }
                } else if (!z10 || next.gslbInitListener == null) {
                    String str2 = next.url;
                    if (str2 != null && !next.isNewDomainListener && next.resultListener != null) {
                        String domain = Utils.getDomain(str2);
                        String str3 = this.domainMap.get(domain);
                        if (isDomain(str3)) {
                            next.resultListener.onGslbSuccess(next.url.replace(domain, str3));
                        } else {
                            next.resultListener.onGslbFail();
                        }
                    } else if (!(str2 == null || !next.isNewDomainListener || next.gslbDomainListener == null)) {
                        String domain2 = Utils.getDomain(str2);
                        String str4 = this.domainMap.get(domain2);
                        if (isDomain(str4)) {
                            next.gslbDomainListener.onGslbSuccess(next.url.replace(domain2, str4));
                        } else {
                            next.gslbDomainListener.onGslbFail("the mapping result is empty for " + domain2);
                        }
                    }
                } else {
                    String[] strArr2 = next.domains;
                    int length2 = strArr2.length;
                    String str5 = "";
                    boolean z12 = false;
                    while (i11 < length2) {
                        String str6 = strArr2[i11];
                        if (!TextUtils.isEmpty(str6) && !isDomain(this.domainMap.get(str6))) {
                            z12 = true;
                            str5 = str6;
                        }
                        i11++;
                    }
                    if (z12) {
                        next.gslbInitListener.onInitFail("domain map not found for " + str5);
                    } else if (!TextUtils.isEmpty(getCountry())) {
                        next.gslbInitListener.onInitSuccess(new HashMap(this.domainMap));
                    }
                }
            }
            this.listenerBeans.clear();
        } catch (Exception e11) {
            e11.printStackTrace();
            for (ListenerBean next2 : this.listenerBeans) {
                boolean z13 = next2.isNewInitListener;
                if (!z13 && (initListener = next2.initListener) != null) {
                    initListener.onInitFail();
                } else if (!z13 || (gslbInitListener = next2.gslbInitListener) == null) {
                    String str7 = next2.url;
                    if (str7 != null && !next2.isNewDomainListener && (resultListener = next2.resultListener) != null) {
                        resultListener.onGslbFail();
                    } else if (!(str7 == null || !next2.isNewDomainListener || (getDomainListener = next2.gslbDomainListener) == null)) {
                        getDomainListener.onGslbFail("get domain exception " + e11.toString());
                    }
                } else {
                    gslbInitListener.onInitFail("get domain exception " + e11.toString());
                }
            }
            this.listenerBeans.clear();
        }
    }

    public void notifyNoNetwork() {
        GslbSdk.GetDomainListener getDomainListener;
        GslbSdk.ResultListener resultListener;
        GslbSdk.GslbInitListener gslbInitListener;
        GslbSdk.InitListener initListener;
        GslbSdk.GetDomainListener getDomainListener2;
        GslbSdk.ResultListener resultListener2;
        try {
            ArrayList arrayList = new ArrayList();
            for (ListenerBean next : this.listenerBeans) {
                boolean z10 = next.isNewInitListener;
                if (!z10 && next.initListener != null) {
                    arrayList.add(next);
                } else if (!z10 || next.gslbInitListener == null) {
                    String str = next.url;
                    if (str != null && !next.isNewDomainListener && (resultListener2 = next.resultListener) != null) {
                        resultListener2.onGslbFail();
                    } else if (!(str == null || !next.isNewDomainListener || (getDomainListener2 = next.gslbDomainListener) == null)) {
                        getDomainListener2.onGslbFail("no network");
                    }
                } else {
                    arrayList.add(next);
                }
            }
            this.listenerBeans.clear();
            this.listenerBeans.addAll(arrayList);
        } catch (Exception e11) {
            e11.printStackTrace();
            for (ListenerBean next2 : this.listenerBeans) {
                boolean z11 = next2.isNewInitListener;
                if (!z11 && (initListener = next2.initListener) != null) {
                    initListener.onInitFail();
                } else if (!z11 || (gslbInitListener = next2.gslbInitListener) == null) {
                    String str2 = next2.url;
                    if (str2 != null && !next2.isNewDomainListener && (resultListener = next2.resultListener) != null) {
                        resultListener.onGslbFail();
                    } else if (!(str2 == null || !next2.isNewDomainListener || (getDomainListener = next2.gslbDomainListener) == null)) {
                        getDomainListener.onGslbFail("get domain exception " + e11.toString());
                    }
                } else {
                    gslbInitListener.onInitFail("get domain exception " + e11.toString());
                }
            }
            this.listenerBeans.clear();
        }
    }

    public void reset() {
        this.domainMap.clear();
        this.domainMap.put("dsu.shalltry.com", BLANK_DOMAIN);
        this.domainMap.put("dsc.shalltry.com", BLANK_DOMAIN);
        this.domainMap.put("api.twibida.com", BLANK_DOMAIN);
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setLastGaid(String str) {
        this.lastGaid = str;
    }

    public void setSyncInterval(long j11) {
        this.syncInterval = j11;
        if (j11 < 86400000) {
            this.syncInterval = 86400000;
        }
        this.lastSyncTime = System.currentTimeMillis();
    }

    public boolean updateNetData(String str, String str2) {
        boolean z10;
        String str3;
        setLastGaid(str2);
        JSONObject jSONObject = new JSONObject(str);
        int i11 = jSONObject.getInt("code");
        String string = jSONObject.getString("message");
        if (i11 != 200) {
            Utils.LOG.i("error message is " + string);
            return false;
        }
        HashMap hashMap = new HashMap(4);
        long j11 = 86400000;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            JSONObject jSONObject3 = jSONObject2.getJSONObject("domainPairs");
            z10 = jSONObject2.getBoolean("overrideFlag");
            try {
                j11 = (long) jSONObject2.getInt("expireTime");
                Iterator<String> keys = jSONObject3.keys();
                while (keys.hasNext()) {
                    String valueOf = String.valueOf(keys.next());
                    hashMap.put(valueOf, jSONObject3.getString(valueOf));
                }
                str3 = jSONObject2.getString(PlaceTypes.COUNTRY);
            } catch (Exception e11) {
                e = e11;
                try {
                    Utils.LOG.i(Log.getStackTraceString(e));
                    str3 = "";
                    mergeResult(hashMap, z10);
                    setSyncInterval(j11);
                    setCountryCode(str3);
                    write();
                    return true;
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    return false;
                }
            }
        } catch (Exception e13) {
            e = e13;
            z10 = false;
            Utils.LOG.i(Log.getStackTraceString(e));
            str3 = "";
            mergeResult(hashMap, z10);
            setSyncInterval(j11);
            setCountryCode(str3);
            write();
            return true;
        }
        mergeResult(hashMap, z10);
        setSyncInterval(j11);
        setCountryCode(str3);
        write();
        return true;
    }

    public boolean reset(String str) {
        try {
            this.domainMap.remove(str);
            return true;
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = Utils.LOG;
            objectLogUtils.i("reset exception" + e11.toString());
            return false;
        }
    }
}
