/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

import android.text.TextUtils;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.GslbSdk;
import com.transsion.gslb.GslbSdk$GetDomainListener;
import com.transsion.gslb.GslbSdk$InitListener;
import com.transsion.gslb.GslbSdk$ResultListener;
import com.transsion.gslb.ListenerBean;
import com.transsion.gslb.Utils;
import com.transsion.gslb.Worker;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class DomainManager {
    public static final String BLANK_DOMAIN = "blank";
    public static volatile DomainManager INSTANCE;
    public final String SEPARATOR;
    public final long SYNC_TRY_TIMES;
    public String countryCode;
    public Map domainMap;
    public String filePath;
    public long firstSyncTryTime;
    public String lastGaid;
    public long lastSyncTime;
    public List listenerBeans;
    public String sp_name = "gslb_";
    public long syncInterval;
    public long syncTimes;

    public DomainManager() {
        long l8;
        Object object = "";
        this.lastGaid = object;
        this.countryCode = object;
        this.firstSyncTryTime = l8 = 0L;
        this.syncTimes = l8;
        this.SYNC_TRY_TIMES = 4;
        this.SEPARATOR = "&";
        object = new ConcurrentHashMap();
        this.domainMap = object;
        this.listenerBeans = object;
        this.syncInterval = l8 = 86400000L;
        super();
        String string2 = this.sp_name;
        ((StringBuilder)object).append(string2);
        string2 = Utils.getCurProcessName(GslbSdk.getContext());
        ((StringBuilder)object).append(string2);
        this.sp_name = object = ((StringBuilder)object).toString();
        object = new StringBuilder();
        string2 = GslbSdk.getContext().getFilesDir().getPath();
        ((StringBuilder)object).append(string2);
        string2 = File.separator;
        ((StringBuilder)object).append(string2);
        string2 = this.sp_name;
        ((StringBuilder)object).append(string2);
        this.filePath = object = ((StringBuilder)object).toString();
        this.read();
        object = this.domainMap;
        int n8 = object.size();
        if (n8 == 0) {
            object = this.domainMap;
            String string3 = BLANK_DOMAIN;
            object.put("dsu.shalltry.com", string3);
            this.domainMap.put("dsc.shalltry.com", string3);
            object = this.domainMap;
            string2 = "api.twibida.com";
            object.put(string2, string3);
        }
        this.checkSync();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static DomainManager getInstance() {
        Object object = INSTANCE;
        if (object != null) return INSTANCE;
        object = DomainManager.class;
        synchronized (object) {
            try {
                DomainManager domainManager = INSTANCE;
                if (domainManager != null) return INSTANCE;
                INSTANCE = domainManager = new DomainManager();
                return INSTANCE;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    private boolean isDomain(String string2) {
        String string3;
        boolean bl;
        boolean bl2 = TextUtils.isEmpty(string2);
        if (!bl2 && !(bl = string2.equals(string3 = BLANK_DOMAIN))) {
            bl = true;
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void read() {
        int n8;
        Object object = this.filePath;
        File file = new File((String)object);
        String string2 = Utils.bufferRead(file);
        String[] stringArray = string2.split((String)(object = "&"));
        int n9 = stringArray.length;
        if (n9 < (n8 = 4)) {
            return;
        }
        n9 = 0;
        object = null;
        try {
            object = stringArray[0];
        }
        catch (Throwable throwable) {
            return;
        }
        object = Utils.stringToMap((String)object);
        this.domainMap = object;
        n9 = 1;
        object = stringArray[n9];
        this.lastGaid = object;
        n9 = 2;
        object = stringArray[n9];
        long l8 = Long.parseLong((String)object);
        this.syncInterval = l8;
        n9 = 3;
        object = stringArray[n9];
        l8 = Long.parseLong((String)object);
        this.lastSyncTime = l8;
        String string3 = stringArray[n8];
        this.countryCode = string3;
    }

    private void write() {
        CharSequence charSequence = new StringBuilder();
        String string2 = Utils.mapToString(this.domainMap);
        charSequence.append(string2);
        string2 = "&";
        charSequence.append(string2);
        String string3 = this.lastGaid;
        charSequence.append(string3);
        charSequence.append(string2);
        long l8 = this.syncInterval;
        charSequence.append(l8);
        charSequence.append(string2);
        l8 = this.lastSyncTime;
        charSequence.append(l8);
        charSequence.append(string2);
        string2 = this.countryCode;
        charSequence.append(string2);
        charSequence = charSequence.toString();
        Utils.bufferSave(this.filePath, (String)charSequence);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void addListener(ListenerBean object) {
        Object object2;
        block19: {
            boolean bl;
            boolean bl2;
            Object object3;
            boolean bl3;
            block18: {
                String[] stringArray;
                int n8;
                String string2;
                boolean bl4;
                object2 = ((ListenerBean)object).domains;
                if (object2 != null) {
                    bl3 = true;
                    object3 = null;
                    bl4 = bl3;
                    Object var7_10 = null;
                    bl2 = false;
                    string2 = null;
                    bl = false;
                } else {
                    GslbSdk$GetDomainListener gslbSdk$GetDomainListener;
                    Object object4;
                    object2 = ((ListenerBean)object).url;
                    if (object2 != null && (object4 = ((ListenerBean)object).resultListener) != null) {
                        GslbSdk$GetDomainListener gslbSdk$GetDomainListener2;
                        object4 = (String)this.domainMap.get(object2 = Utils.getDomain((String)object2));
                        boolean bl5 = this.isDomain((String)object4);
                        if (!bl5) {
                            object2 = this.listenerBeans;
                            object2.add(object);
                            return;
                        }
                        bl5 = ((ListenerBean)object).isNewDomainListener;
                        if (bl5 && (gslbSdk$GetDomainListener2 = ((ListenerBean)object).gslbDomainListener) != null) {
                            object = ((ListenerBean)object).url.replace((CharSequence)object2, (CharSequence)object4);
                            gslbSdk$GetDomainListener2.onGslbSuccess((String)object);
                            return;
                        }
                        if (bl5) return;
                        GslbSdk$ResultListener gslbSdk$ResultListener = ((ListenerBean)object).resultListener;
                        if (gslbSdk$ResultListener == null) return;
                        object = ((ListenerBean)object).url.replace((CharSequence)object2, (CharSequence)object4);
                        gslbSdk$ResultListener.onGslbSuccess((String)object);
                        return;
                    }
                    if (object2 == null) return;
                    object4 = ((ListenerBean)object).gslbDomainListener;
                    if (object4 == null) return;
                    object4 = (String)this.domainMap.get(object2 = Utils.getDomain((String)object2));
                    boolean bl6 = this.isDomain((String)object4);
                    if (!bl6) {
                        object2 = this.listenerBeans;
                        object2.add(object);
                        return;
                    }
                    bl6 = ((ListenerBean)object).isNewDomainListener;
                    if (bl6 && (gslbSdk$GetDomainListener = ((ListenerBean)object).gslbDomainListener) != null) {
                        object = ((ListenerBean)object).url.replace((CharSequence)object2, (CharSequence)object4);
                        gslbSdk$GetDomainListener.onGslbSuccess((String)object);
                        return;
                    }
                    if (bl6) return;
                    GslbSdk$ResultListener gslbSdk$ResultListener = ((ListenerBean)object).resultListener;
                    if (gslbSdk$ResultListener == null) return;
                    object = ((ListenerBean)object).url.replace((CharSequence)object2, (CharSequence)object4);
                    gslbSdk$ResultListener.onGslbSuccess((String)object);
                    return;
                }
                for (int i8 = 0; i8 < (n8 = (stringArray = ((ListenerBean)object).domains).length); ++i8) {
                    String string3;
                    stringArray[i8] = string3 = Utils.getDomain(stringArray[i8]);
                    String string4 = ((ListenerBean)object).domains[i8];
                    boolean bl7 = TextUtils.isEmpty(string4);
                    if (bl7) continue;
                    Object object5 = this.domainMap;
                    String string5 = ((ListenerBean)object).domains[i8];
                    if ((object5 = (String)object5.get(string5)) == null) {
                        object5 = this.domainMap;
                        string2 = ((ListenerBean)object).domains[i8];
                        String string6 = BLANK_DOMAIN;
                        object5.put(string2, string6);
                        bl2 = bl3;
                    } else {
                        bl4 = this.isDomain((String)object5);
                        if (!bl4) {
                            bl = bl3;
                        }
                    }
                    bl4 = false;
                    object5 = null;
                }
                if (!bl4) break block18;
                bl3 = ((ListenerBean)object).isNewInitListener;
                if (bl3 && (object3 = ((ListenerBean)object).gslbInitListener) != null) {
                    object2 = "all domains are empty";
                    object3.onInitFail((String)object2);
                    break block19;
                } else if (!bl3 && (object2 = ((ListenerBean)object).initListener) != null) {
                    object2.onInitFail();
                }
                break block19;
            }
            if (bl2) {
                this.write();
            } else if (!bl && !(bl3 = TextUtils.isEmpty((CharSequence)(object2 = this.getCountry())))) {
                bl3 = ((ListenerBean)object).isNewInitListener;
                if (bl3 && (object3 = ((ListenerBean)object).gslbInitListener) != null) {
                    object2 = this.domainMap;
                    object = new Object(object2);
                    object3.onInitSuccess((Map)object);
                    return;
                }
                if (bl3) return;
                object = ((ListenerBean)object).initListener;
                if (object == null) return;
                object3 = this.domainMap;
                object2 = new HashMap(object3);
                object.onInitSuccess((Map)object2);
                return;
            }
        }
        object2 = this.listenerBeans;
        object2.add(object);
    }

    public void checkAllListener() {
        boolean bl;
        Iterator iterator = this.listenerBeans.iterator();
        while (bl = iterator.hasNext()) {
            boolean bl2;
            Object object;
            Object object2;
            Object object3 = (ListenerBean)iterator.next();
            Object object4 = ((ListenerBean)object3).domains;
            if (object4 != null) {
                int n8;
                boolean bl3 = false;
                object4 = null;
                object2 = null;
                for (int i8 = 0; i8 < (n8 = ((String[])(object = ((ListenerBean)object3).domains)).length); ++i8) {
                    Object object5 = this.domainMap;
                    bl2 = object5.containsKey(object = object[i8]);
                    if (!bl2) continue;
                    object = this.domainMap;
                    object5 = ((ListenerBean)object3).domains[i8];
                    bl2 = this.isDomain((String)(object = (String)object.get(object5)));
                    if (bl2) continue;
                    bl3 = true;
                    break;
                }
                if ((object3 = ((ListenerBean)object3).initListener) == null) continue;
                if (bl3) {
                    object3.onInitFail();
                    continue;
                }
                object2 = this.domainMap;
                object4 = new HashMap(object2);
                object3.onInitSuccess((Map)object4);
                continue;
            }
            object4 = ((ListenerBean)object3).url;
            if (object4 == null || (object2 = ((ListenerBean)object3).resultListener) == null) continue;
            object2 = (String)this.domainMap.get(object4 = Utils.getDomain((String)object4));
            bl2 = this.isDomain((String)object2);
            if (bl2) {
                object = ((ListenerBean)object3).resultListener;
                object3 = ((ListenerBean)object3).url.replace((CharSequence)object4, (CharSequence)object2);
                object.onGslbSuccess((String)object3);
                continue;
            }
            object3 = ((ListenerBean)object3).resultListener;
            object3.onGslbFail();
        }
        this.listenerBeans.clear();
    }

    public void checkSync() {
        long l8;
        long l9;
        long l10;
        long l11;
        long l12 = System.currentTimeMillis();
        long l13 = Math.abs(this.firstSyncTryTime - l12);
        long l14 = 86400000L;
        long l15 = l13 == l14 ? 0 : (l13 < l14 ? -1 : 1);
        long l16 = 0L;
        if (l15 > 0) {
            this.syncTimes = l16;
        }
        if ((l15 = (l11 = (l10 = this.lastSyncTime) - l16) == 0L ? 0 : (l11 < 0L ? -1 : 1)) > 0 && (l15 = (l9 = (l10 = Math.abs(l12 - l10)) - (l8 = this.syncInterval)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0) {
            Worker worker;
            long l17;
            long l18;
            l10 = this.syncTimes;
            long l19 = l10 - l16;
            l15 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
            if (l15 == false) {
                this.firstSyncTryTime = l12;
            }
            if ((l18 = (l17 = l10 - (l12 = (long)4)) == 0L ? 0 : (l17 < 0L ? -1 : 1)) < 0 && (worker = GslbSdk.getWorker()) != null) {
                worker.syncData();
            }
            l12 = this.syncTimes;
            l13 = 1L;
            this.syncTimes = l12 += l13;
        }
    }

    public List getAllDomains() {
        boolean bl;
        ArrayList arrayList = new ArrayList();
        Iterator iterator = this.domainMap.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Object k8 = iterator.next().getKey();
            arrayList.add(k8);
        }
        return arrayList;
    }

    public List getBlankDomains() {
        boolean bl;
        ArrayList arrayList = new ArrayList();
        Iterator iterator = this.domainMap.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            String string2 = (String)entry.getValue();
            boolean bl2 = this.isDomain(string2);
            if (bl2) continue;
            entry = entry.getKey();
            arrayList.add(entry);
        }
        return arrayList;
    }

    public String getCountry() {
        return this.countryCode;
    }

    public String getDomain(String string2) {
        string2 = (String)this.domainMap.get(string2);
        this.checkSync();
        return string2;
    }

    public String getLastGaid() {
        return this.lastGaid;
    }

    public void mergeResult(Map object, boolean bl) {
        boolean bl2;
        object = object.entrySet().iterator();
        while (bl2 = object.hasNext()) {
            Map.Entry entry = (Map.Entry)object.next();
            Object object2 = this.domainMap;
            Object k8 = entry.getKey();
            boolean bl3 = this.isDomain((String)(object2 = (String)object2.get(k8)));
            if (bl3 && !bl) continue;
            object2 = this.domainMap;
            k8 = entry.getKey();
            entry = entry.getValue();
            object2.put(k8, entry);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void notifyListener() {
        Exception exception2;
        block21: {
            Object object;
            try {
                object = this.listenerBeans;
                object = object.iterator();
            }
            catch (Exception exception2) {}
            break block21;
            while (true) {
                Object object2;
                Object object3;
                int n8;
                Object object4;
                boolean bl;
                int n9;
                Object object5;
                GslbSdk$InitListener gslbSdk$InitListener;
                boolean bl2;
                if (!(bl2 = object.hasNext())) {
                    object = this.listenerBeans;
                    object.clear();
                    return;
                }
                Object object6 = object.next();
                object6 = (ListenerBean)object6;
                boolean bl3 = ((ListenerBean)object6).isNewInitListener;
                boolean bl4 = true;
                Object object7 = null;
                if (!bl3 && (gslbSdk$InitListener = ((ListenerBean)object6).initListener) != null) {
                    object5 = ((ListenerBean)object6).domains;
                    n9 = ((String[])object5).length;
                    bl = false;
                } else {
                    if (bl3 && (object5 = ((ListenerBean)object6).gslbInitListener) != null) {
                        object5 = ((ListenerBean)object6).domains;
                        n9 = ((String[])object5).length;
                        object4 = "";
                        bl = false;
                        for (n8 = 0; n8 < n9; ++n8) {
                            object3 = object5[n8];
                            boolean bl5 = TextUtils.isEmpty((CharSequence)object3);
                            if (bl5) continue;
                            Object object8 = this.domainMap;
                            object8 = object8.get(object3);
                            bl5 = this.isDomain((String)(object8 = (String)object8));
                            if (bl5) continue;
                            bl = bl4;
                            object4 = object3;
                        }
                        if (bl) {
                            object6 = ((ListenerBean)object6).gslbInitListener;
                            object5 = new StringBuilder();
                            object2 = "domain map not found for ";
                            ((StringBuilder)object5).append((String)object2);
                            ((StringBuilder)object5).append((String)object4);
                            object5 = ((StringBuilder)object5).toString();
                            object6.onInitFail((String)object5);
                            continue;
                        }
                        object5 = this.getCountry();
                        bl3 = TextUtils.isEmpty((CharSequence)object5);
                        if (bl3) continue;
                        object6 = ((ListenerBean)object6).gslbInitListener;
                        object2 = this.domainMap;
                        object5 = new HashMap(object2);
                        object6.onInitSuccess((Map)object5);
                        continue;
                    }
                    object5 = ((ListenerBean)object6).url;
                    if (object5 != null && !(bl4 = ((ListenerBean)object6).isNewDomainListener) && (object2 = ((ListenerBean)object6).resultListener) != null) {
                        object5 = Utils.getDomain((String)object5);
                        object2 = this.domainMap;
                        object2 = object2.get(object5);
                        n8 = this.isDomain((String)(object2 = (String)object2)) ? 1 : 0;
                        if (n8 != 0) {
                            object7 = ((ListenerBean)object6).resultListener;
                            object6 = ((ListenerBean)object6).url;
                            object6 = ((String)object6).replace((CharSequence)object5, (CharSequence)object2);
                            object7.onGslbSuccess((String)object6);
                            continue;
                        }
                        object6 = ((ListenerBean)object6).resultListener;
                        object6.onGslbFail();
                        continue;
                    }
                    if (object5 == null || !(bl4 = ((ListenerBean)object6).isNewDomainListener) || (object2 = ((ListenerBean)object6).gslbDomainListener) == null) continue;
                    object5 = Utils.getDomain((String)object5);
                    object2 = this.domainMap;
                    object2 = object2.get(object5);
                    n8 = this.isDomain((String)(object2 = (String)object2)) ? 1 : 0;
                    if (n8 != 0) {
                        object7 = ((ListenerBean)object6).gslbDomainListener;
                        object6 = ((ListenerBean)object6).url;
                        object6 = ((String)object6).replace((CharSequence)object5, (CharSequence)object2);
                        object7.onGslbSuccess((String)object6);
                        continue;
                    }
                    object6 = ((ListenerBean)object6).gslbDomainListener;
                    object2 = new StringBuilder();
                    object7 = "the mapping result is empty for ";
                    ((StringBuilder)object2).append((String)object7);
                    ((StringBuilder)object2).append((String)object5);
                    object5 = ((StringBuilder)object2).toString();
                    object6.onGslbFail((String)object5);
                    continue;
                }
                while (n8 < n9) {
                    object4 = object5[n8];
                    boolean bl6 = TextUtils.isEmpty((CharSequence)object4);
                    if (!bl6) {
                        object3 = this.domainMap;
                        object4 = object3.get(object4);
                        boolean bl7 = this.isDomain((String)object4);
                        if (!bl7) {
                            bl = bl4;
                        }
                    }
                    ++n8;
                }
                if (bl) {
                    object6 = ((ListenerBean)object6).initListener;
                    object6.onInitFail();
                    continue;
                }
                object5 = this.getCountry();
                bl3 = TextUtils.isEmpty((CharSequence)object5);
                if (bl3) continue;
                object6 = ((ListenerBean)object6).initListener;
                object2 = this.domainMap;
                object5 = new HashMap(object2);
                object6.onInitSuccess((Map)object5);
            }
        }
        exception2.printStackTrace();
        Iterator iterator = this.listenerBeans.iterator();
        while (true) {
            GslbSdk$ResultListener gslbSdk$ResultListener;
            boolean bl;
            Object object;
            Object object9;
            boolean bl8;
            if (!(bl8 = iterator.hasNext())) {
                List list2 = this.listenerBeans;
                list2.clear();
                return;
            }
            Object object10 = (ListenerBean)iterator.next();
            boolean bl9 = ((ListenerBean)object10).isNewInitListener;
            if (!bl9 && (object9 = ((ListenerBean)object10).initListener) != null) {
                object9.onInitFail();
                continue;
            }
            object9 = "get domain exception ";
            if (bl9 && (object = ((ListenerBean)object10).gslbInitListener) != null) {
                object10 = new StringBuilder();
                ((StringBuilder)object10).append((String)object9);
                object9 = ((Object)exception2).toString();
                ((StringBuilder)object10).append((String)object9);
                object10 = ((StringBuilder)object10).toString();
                object.onInitFail((String)object10);
                continue;
            }
            object = ((ListenerBean)object10).url;
            if (object != null && !(bl = ((ListenerBean)object10).isNewDomainListener) && (gslbSdk$ResultListener = ((ListenerBean)object10).resultListener) != null) {
                gslbSdk$ResultListener.onGslbFail();
                continue;
            }
            if (object == null || !(bl9 = ((ListenerBean)object10).isNewDomainListener) || (object10 = ((ListenerBean)object10).gslbDomainListener) == null) continue;
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object9);
            object9 = ((Object)exception2).toString();
            ((StringBuilder)object).append((String)object9);
            object = ((StringBuilder)object).toString();
            object10.onGslbFail((String)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void notifyNoNetwork() {
        Exception exception2;
        block12: {
            Object object;
            ArrayList arrayList;
            try {
                arrayList = new ArrayList();
                object = this.listenerBeans;
                object = object.iterator();
            }
            catch (Exception exception2) {}
            break block12;
            while (true) {
                boolean bl;
                Object object2;
                Object object3;
                boolean bl2;
                if (!(bl2 = object.hasNext())) {
                    object = this.listenerBeans;
                    object.clear();
                    object = this.listenerBeans;
                    object.addAll(arrayList);
                    return;
                }
                Object object4 = object.next();
                object4 = (ListenerBean)object4;
                boolean bl3 = ((ListenerBean)object4).isNewInitListener;
                if (!bl3 && (object3 = ((ListenerBean)object4).initListener) != null) {
                    arrayList.add(object4);
                    continue;
                }
                if (bl3 && (object2 = ((ListenerBean)object4).gslbInitListener) != null) {
                    arrayList.add(object4);
                    continue;
                }
                object2 = ((ListenerBean)object4).url;
                if (object2 != null && !(bl = ((ListenerBean)object4).isNewDomainListener) && (object3 = ((ListenerBean)object4).resultListener) != null) {
                    object3.onGslbFail();
                    continue;
                }
                if (object2 == null || !(bl3 = ((ListenerBean)object4).isNewDomainListener) || (object4 = ((ListenerBean)object4).gslbDomainListener) == null) continue;
                object2 = "no network";
                object4.onGslbFail((String)object2);
            }
        }
        exception2.printStackTrace();
        Iterator iterator = this.listenerBeans.iterator();
        while (true) {
            GslbSdk$ResultListener gslbSdk$ResultListener;
            boolean bl;
            Object object;
            Object object5;
            boolean bl4;
            if (!(bl4 = iterator.hasNext())) {
                List list2 = this.listenerBeans;
                list2.clear();
                return;
            }
            Object object6 = (ListenerBean)iterator.next();
            boolean bl5 = ((ListenerBean)object6).isNewInitListener;
            if (!bl5 && (object5 = ((ListenerBean)object6).initListener) != null) {
                object5.onInitFail();
                continue;
            }
            object5 = "get domain exception ";
            if (bl5 && (object = ((ListenerBean)object6).gslbInitListener) != null) {
                object6 = new StringBuilder();
                ((StringBuilder)object6).append((String)object5);
                object5 = ((Object)exception2).toString();
                ((StringBuilder)object6).append((String)object5);
                object6 = ((StringBuilder)object6).toString();
                object.onInitFail((String)object6);
                continue;
            }
            object = ((ListenerBean)object6).url;
            if (object != null && !(bl = ((ListenerBean)object6).isNewDomainListener) && (gslbSdk$ResultListener = ((ListenerBean)object6).resultListener) != null) {
                gslbSdk$ResultListener.onGslbFail();
                continue;
            }
            if (object == null || !(bl5 = ((ListenerBean)object6).isNewDomainListener) || (object6 = ((ListenerBean)object6).gslbDomainListener) == null) continue;
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object5);
            object5 = ((Object)exception2).toString();
            ((StringBuilder)object).append((String)object5);
            object = ((StringBuilder)object).toString();
            object6.onGslbFail((String)object);
        }
    }

    public void reset() {
        this.domainMap.clear();
        Map map2 = this.domainMap;
        String string2 = BLANK_DOMAIN;
        map2.put("dsu.shalltry.com", string2);
        this.domainMap.put("dsc.shalltry.com", string2);
        this.domainMap.put("api.twibida.com", string2);
    }

    public boolean reset(String string2) {
        Object object;
        try {
            object = this.domainMap;
        }
        catch (Exception exception) {
            object = Utils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("reset exception");
            String string3 = ((Object)exception).toString();
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
            ((ObjectLogUtils)object).i(string3);
            return false;
        }
        object.remove(string2);
        return true;
    }

    public void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public void setLastGaid(String string2) {
        this.lastGaid = string2;
    }

    public void setSyncInterval(long l8) {
        this.syncInterval = l8;
        long l9 = 86400000L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            this.syncInterval = l9;
        }
        this.lastSyncTime = l8 = System.currentTimeMillis();
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean updateNetData(String hashMap, String string2) {
        JSONException jSONException222;
        block11: {
            boolean bl;
            long l8;
            Object object;
            block10: {
                Object object2;
                block9: {
                    this.setLastGaid(string2);
                    string2 = null;
                    object = new JSONObject((String)((Object)hashMap));
                    hashMap = "code";
                    int n8 = ((JSONObject)object).getInt((String)((Object)hashMap));
                    String string3 = "message";
                    string3 = ((JSONObject)object).getString(string3);
                    int n9 = 200;
                    if (n8 != n9) {
                        hashMap = Utils.LOG;
                        object = new StringBuilder();
                        String string4 = "error message is ";
                        ((StringBuilder)object).append(string4);
                        ((StringBuilder)object).append(string3);
                        object = ((StringBuilder)object).toString();
                        ((ObjectLogUtils)((Object)hashMap)).i(object);
                        return false;
                    }
                    int n10 = 4;
                    hashMap = new HashMap(n10);
                    l8 = 86400000L;
                    object2 = "data";
                    object = ((JSONObject)object).getJSONObject((String)object2);
                    object2 = "domainPairs";
                    object2 = ((JSONObject)object).getJSONObject((String)object2);
                    String string5 = "overrideFlag";
                    bl = ((JSONObject)object).getBoolean(string5);
                    Object object3 = "expireTime";
                    try {
                        boolean bl2;
                        n10 = ((JSONObject)object).getInt((String)object3);
                        l8 = n10;
                        object3 = ((JSONObject)object2).keys();
                        while (bl2 = object3.hasNext()) {
                            Object object4 = object3.next();
                            object4 = String.valueOf(object4);
                            String string6 = ((JSONObject)object2).getString((String)object4);
                            hashMap.put(object4, string6);
                        }
                    }
                    catch (Exception exception) {
                        break block9;
                    }
                    object2 = "country";
                    object = ((JSONObject)object).getString((String)object2);
                    break block10;
                    catch (Exception exception) {
                        bl = false;
                        Object var12_15 = null;
                    }
                }
                try {
                    object2 = Utils.LOG;
                    object = Log.getStackTraceString((Throwable)object);
                    ((ObjectLogUtils)object2).i(object);
                    object = "";
                }
                catch (JSONException jSONException222) {}
                break block11;
            }
            this.mergeResult(hashMap, bl);
            this.setSyncInterval(l8);
            this.setCountryCode((String)object);
            this.write();
            return true;
        }
        jSONException222.printStackTrace();
        return false;
    }
}

