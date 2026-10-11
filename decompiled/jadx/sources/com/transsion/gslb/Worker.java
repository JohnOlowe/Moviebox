package com.transsion.gslb;

import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.transsion.core.log.ObjectLogUtils;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import qk.a;

/* compiled from: source */
public class Worker implements Handler.Callback {
    public static final int MAX_RETRY_TIMES = 3;
    public static final int WHAT_ADD_DOMAIN = 101;
    public static final int WHAT_CHECK_EMPTY = 102;
    public static final int WHAT_INIT = 100;
    public static final int WHAT_QUIT = 110;
    public static final int WHAT_SYNC_DATA = 103;
    public static Worker sWorker;
    public DomainManager domainManager;
    public HandlerThread handlerThread = null;
    public Handler mHandler;
    public int netRetryTimes = 0;
    public final ReentrantLock threadLock = new ReentrantLock();

    public Worker() {
        init();
        this.mHandler.sendEmptyMessage(100);
    }

    private String getBackupId() {
        SharedPreferences sharedPreferences;
        String str = "";
        try {
            sharedPreferences = GslbSdk.getContext().getSharedPreferences("gslb", 0);
            try {
                str = sharedPreferences.getString("deviceID", str);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            sharedPreferences = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String uuid = UUID.randomUUID().toString();
        if (sharedPreferences != null) {
            try {
                sharedPreferences.edit().putString("deviceID", uuid).apply();
            } catch (Exception unused3) {
            }
        }
        return uuid;
    }

    public static Worker getInstance() {
        if (sWorker == null) {
            synchronized (Worker.class) {
                try {
                    if (sWorker == null) {
                        sWorker = new Worker();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sWorker;
    }

    private void init() {
        if (this.threadLock.tryLock()) {
            try {
                if (this.handlerThread == null) {
                    HandlerThread handlerThread2 = new HandlerThread("GSLB Worker");
                    this.handlerThread = handlerThread2;
                    handlerThread2.setPriority(10);
                    this.handlerThread.start();
                    this.mHandler = new Handler(this.handlerThread.getLooper(), this);
                } else if (this.mHandler.hasMessages(110)) {
                    this.mHandler.removeMessages(110);
                }
                this.threadLock.unlock();
            } catch (Exception e11) {
                Utils.LOG.i(Log.getStackTraceString(e11));
                this.threadLock.unlock();
            } catch (Throwable th2) {
                this.threadLock.unlock();
                throw th2;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00db A[Catch:{ JSONException -> 0x01d6 }, LOOP:0: B:30:0x00d5->B:32:0x00db, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f6 A[Catch:{ JSONException -> 0x01d6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0176  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean netRequest(java.util.List<java.lang.String> r8) {
        /*
            r7 = this;
            r0 = 0
            android.content.Context r1 = qk.a.a()     // Catch:{ Exception -> 0x0024 }
            com.transsion.gslb.misc.AdvertisingIdClient$AdInfo r1 = com.transsion.gslb.misc.AdvertisingIdClient.getAdvertisingIdInfo(r1)     // Catch:{ Exception -> 0x0024 }
            java.lang.String r0 = r1.getId()     // Catch:{ Exception -> 0x0024 }
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.gslb.Utils.LOG     // Catch:{ Exception -> 0x0024 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0024 }
            r2.<init>()     // Catch:{ Exception -> 0x0024 }
            java.lang.String r3 = "deviceGaid"
            r2.append(r3)     // Catch:{ Exception -> 0x0024 }
            r2.append(r0)     // Catch:{ Exception -> 0x0024 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0024 }
            r1.i(r2)     // Catch:{ Exception -> 0x0024 }
            goto L_0x002e
        L_0x0024:
            r1 = move-exception
            com.transsion.core.log.ObjectLogUtils r2 = com.transsion.gslb.Utils.LOG
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            r2.i(r1)
        L_0x002e:
            if (r0 == 0) goto L_0x0036
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x0057
        L_0x0036:
            com.transsion.core.log.ObjectLogUtils r0 = com.transsion.gslb.Utils.LOG
            java.lang.String r1 = "Unable to get the device's gaid"
            r0.i(r1)
            java.lang.String r0 = r7.getBackupId()
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.gslb.Utils.LOG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "backup gaid"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.i(r2)
        L_0x0057:
            java.lang.String r1 = "00000000-0000-0000-0000-000000000000"
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L_0x006a
            com.transsion.core.log.ObjectLogUtils r0 = com.transsion.gslb.Utils.LOG
            java.lang.String r1 = "gaid tracking is limited"
            r0.i(r1)
            java.lang.String r0 = r7.getBackupId()
        L_0x006a:
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.gslb.Utils.LOG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "device id is"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.i(r2)
            java.lang.String r1 = com.transsion.core.utils.c.a(r0)
            java.lang.String r2 = com.transsion.gslb.GslbSdk.getDeviceId()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0092
            java.lang.String r1 = com.transsion.gslb.GslbSdk.getDeviceId()
        L_0x0092:
            r2 = 0
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01d6 }
            r3.<init>()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = "appId"
            android.content.Context r5 = com.transsion.gslb.GslbSdk.getContext()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r5 = r5.getPackageName()     // Catch:{ JSONException -> 0x01d6 }
            r3.put(r4, r5)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = "key"
            r3.put(r4, r1)     // Catch:{ JSONException -> 0x01d6 }
            com.transsion.gslb.DomainManager r4 = r7.domainManager     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = r4.getLastGaid()     // Catch:{ JSONException -> 0x01d6 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r6 = "oldKey"
            if (r5 != 0) goto L_0x00c7
            boolean r5 = r0.equals(r4)     // Catch:{ JSONException -> 0x01d6 }
            if (r5 == 0) goto L_0x00bf
            goto L_0x00c7
        L_0x00bf:
            java.lang.String r4 = com.transsion.core.utils.c.a(r4)     // Catch:{ JSONException -> 0x01d6 }
            r3.put(r6, r4)     // Catch:{ JSONException -> 0x01d6 }
            goto L_0x00cc
        L_0x00c7:
            java.lang.String r4 = ""
            r3.put(r6, r4)     // Catch:{ JSONException -> 0x01d6 }
        L_0x00cc:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ JSONException -> 0x01d6 }
            r4.<init>()     // Catch:{ JSONException -> 0x01d6 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ JSONException -> 0x01d6 }
        L_0x00d5:
            boolean r5 = r8.hasNext()     // Catch:{ JSONException -> 0x01d6 }
            if (r5 == 0) goto L_0x00e5
            java.lang.Object r5 = r8.next()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ JSONException -> 0x01d6 }
            r4.put(r5)     // Catch:{ JSONException -> 0x01d6 }
            goto L_0x00d5
        L_0x00e5:
            java.lang.String r8 = com.transsion.gslb.GslbSdk.getMcc()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r5 = "domains"
            r3.put(r5, r4)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = "mcc"
            boolean r5 = android.text.TextUtils.isEmpty(r8)     // Catch:{ JSONException -> 0x01d6 }
            if (r5 == 0) goto L_0x00fa
            java.lang.String r8 = com.transsion.gslb.Utils.getMcc()     // Catch:{ JSONException -> 0x01d6 }
        L_0x00fa:
            java.lang.String r8 = r7.notNull(r8)     // Catch:{ JSONException -> 0x01d6 }
            r3.put(r4, r8)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r8 = "locale"
            java.util.Locale r4 = java.util.Locale.getDefault()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = r4.getCountry()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = r7.notNull(r4)     // Catch:{ JSONException -> 0x01d6 }
            r3.put(r8, r4)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r8 = "language"
            java.util.Locale r4 = java.util.Locale.getDefault()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = r4.getLanguage()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = r7.notNull(r4)     // Catch:{ JSONException -> 0x01d6 }
            r3.put(r8, r4)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r8 = "model"
            java.lang.String r4 = android.os.Build.MODEL     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r4 = r7.notNull(r4)     // Catch:{ JSONException -> 0x01d6 }
            r3.put(r8, r4)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r8 = r3.toString()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            android.content.Context r4 = com.transsion.gslb.GslbSdk.getContext()
            java.lang.String r4 = r4.getPackageName()
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r1 = com.transsion.core.utils.c.a(r1)
            com.transsion.core.log.ObjectLogUtils r3 = com.transsion.gslb.Utils.LOG     // Catch:{ Exception -> 0x0168 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0168 }
            r4.<init>()     // Catch:{ Exception -> 0x0168 }
            java.lang.String r5 = "param size"
            r4.append(r5)     // Catch:{ Exception -> 0x0168 }
            byte[] r5 = r8.getBytes()     // Catch:{ Exception -> 0x0168 }
            int r5 = r5.length     // Catch:{ Exception -> 0x0168 }
            r4.append(r5)     // Catch:{ Exception -> 0x0168 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0168 }
            r3.g(r4)     // Catch:{ Exception -> 0x0168 }
        L_0x0168:
            com.transsion.gslb.NetResponse r8 = com.transsion.gslb.Utils.doPost(r8, r1)
            if (r8 != 0) goto L_0x0176
            com.transsion.core.log.ObjectLogUtils r8 = com.transsion.gslb.Utils.LOG
            java.lang.String r0 = "net request return null"
            r8.i(r0)
            goto L_0x01d6
        L_0x0176:
            int r1 = r8.code
            if (r1 != 0) goto L_0x01be
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.gslb.Utils.LOG     // Catch:{ Exception -> 0x01b3 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b3 }
            r2.<init>()     // Catch:{ Exception -> 0x01b3 }
            java.lang.String r3 = "get data success, data is "
            r2.append(r3)     // Catch:{ Exception -> 0x01b3 }
            T r3 = r8.data     // Catch:{ Exception -> 0x01b3 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x01b3 }
            r2.append(r3)     // Catch:{ Exception -> 0x01b3 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x01b3 }
            r1.g(r2)     // Catch:{ Exception -> 0x01b3 }
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.gslb.Utils.LOG     // Catch:{ Exception -> 0x01b3 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b3 }
            r2.<init>()     // Catch:{ Exception -> 0x01b3 }
            java.lang.String r3 = "data size"
            r2.append(r3)     // Catch:{ Exception -> 0x01b3 }
            T r3 = r8.data     // Catch:{ Exception -> 0x01b3 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x01b3 }
            byte[] r3 = r3.getBytes()     // Catch:{ Exception -> 0x01b3 }
            int r3 = r3.length     // Catch:{ Exception -> 0x01b3 }
            r2.append(r3)     // Catch:{ Exception -> 0x01b3 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x01b3 }
            r1.g(r2)     // Catch:{ Exception -> 0x01b3 }
        L_0x01b3:
            com.transsion.gslb.DomainManager r1 = r7.domainManager
            T r8 = r8.data
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r1.updateNetData(r8, r0)
            return r8
        L_0x01be:
            com.transsion.core.log.ObjectLogUtils r0 = com.transsion.gslb.Utils.LOG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "get data error "
            r1.append(r3)
            int r8 = r8.code
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.g(r8)
        L_0x01d6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.gslb.Worker.netRequest(java.util.List):boolean");
    }

    private String notNull(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public void addListeners(ListenerBean listenerBean) {
        init();
        Message obtainMessage = this.mHandler.obtainMessage(101);
        obtainMessage.obj = listenerBean;
        this.mHandler.sendMessage(obtainMessage);
    }

    public void checkEmpty() {
        if (!this.mHandler.hasMessages(102)) {
            this.mHandler.sendEmptyMessageDelayed(102, 1000);
        }
    }

    public boolean handleMessage(@NonNull Message message) {
        int i11 = message.what;
        if (i11 != 110) {
            switch (i11) {
                case 100:
                    a.b(GslbSdk.getContext());
                    Utils.LOG.n("-->WHAT_INIT.");
                    try {
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                        GslbSdk.getContext().registerReceiver(new GslbBroadcastReceiver(), intentFilter);
                    } catch (Exception e11) {
                        ObjectLogUtils objectLogUtils = Utils.LOG;
                        objectLogUtils.g("regiseter gslb sdk error " + e11.toString());
                    }
                    Utils.LOG.n("GSLB SDK version is 1.0.3.2");
                    this.domainManager = DomainManager.getInstance();
                    break;
                case 101:
                    Utils.LOG.n("-->WHAT_ADD_DOMAIN.");
                    ListenerBean listenerBean = (ListenerBean) message.obj;
                    if (listenerBean.domains != null) {
                        this.netRetryTimes = 0;
                    }
                    this.domainManager.addListener(listenerBean);
                    checkEmpty();
                    if (this.mHandler.hasMessages(110)) {
                        this.mHandler.removeMessages(110);
                        break;
                    }
                    break;
                case 102:
                    Utils.LOG.n("-->WHAT_CHECK_EMPTY.");
                    if (Utils.isNetworkAvailable(GslbSdk.getContext())) {
                        List<String> blankDomains = this.domainManager.getBlankDomains();
                        if (blankDomains.size() <= 0) {
                            if (!TextUtils.isEmpty(this.domainManager.getCountry())) {
                                this.mHandler.removeMessages(110);
                                this.mHandler.sendEmptyMessageDelayed(110, MBInterstitialActivity.WEB_LOAD_TIME);
                                break;
                            } else {
                                if (netRequest(this.domainManager.getAllDomains())) {
                                    Utils.LOG.g("net request for country success");
                                    this.domainManager.notifyListener();
                                    this.mHandler.removeMessages(103);
                                }
                                this.mHandler.removeMessages(110);
                                this.mHandler.sendEmptyMessageDelayed(110, MBInterstitialActivity.WEB_LOAD_TIME);
                                break;
                            }
                        } else {
                            Utils.LOG.n("getBlankDomains size > 0");
                            ObjectLogUtils objectLogUtils2 = Utils.LOG;
                            objectLogUtils2.n("blankDomains.size()" + blankDomains.size());
                            if (!netRequest(this.domainManager.getAllDomains())) {
                                this.domainManager.notifyNoNetwork();
                                int i12 = this.netRetryTimes + 1;
                                this.netRetryTimes = i12;
                                if (i12 < 3) {
                                    checkEmpty();
                                    break;
                                } else {
                                    this.domainManager.notifyListener();
                                    this.mHandler.removeMessages(110);
                                    this.mHandler.sendEmptyMessageDelayed(110, MBInterstitialActivity.WEB_LOAD_TIME);
                                    break;
                                }
                            } else {
                                this.domainManager.notifyListener();
                                checkEmpty();
                                break;
                            }
                        }
                    } else {
                        this.domainManager.notifyNoNetwork();
                        this.mHandler.removeMessages(110);
                        this.mHandler.sendEmptyMessageDelayed(110, MBInterstitialActivity.WEB_LOAD_TIME);
                        break;
                    }
                case 103:
                    Utils.LOG.n("-->WHAT_SYNC_DATA.");
                    if (Utils.isNetworkAvailable(GslbSdk.getContext())) {
                        List<String> allDomains = this.domainManager.getAllDomains();
                        if (allDomains.size() > 0) {
                            netRequest(allDomains);
                        }
                        this.mHandler.removeMessages(103);
                    }
                    this.mHandler.removeMessages(110);
                    this.mHandler.sendEmptyMessageDelayed(110, MBInterstitialActivity.WEB_LOAD_TIME);
                    break;
            }
        } else {
            Utils.LOG.n("-->WHAT_QUIT.");
            if (this.threadLock.tryLock()) {
                try {
                    HandlerThread handlerThread2 = this.handlerThread;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        this.handlerThread = null;
                    }
                } finally {
                    this.threadLock.unlock();
                }
            }
        }
        return false;
    }

    public void retry() {
        init();
        checkEmpty();
        DomainManager.getInstance().checkSync();
    }

    public void syncData() {
        init();
        if (!this.mHandler.hasMessages(103)) {
            this.mHandler.sendEmptyMessageDelayed(103, 100);
        }
    }
}
