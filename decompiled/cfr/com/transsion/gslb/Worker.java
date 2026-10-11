/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.c;
import com.transsion.gslb.DomainManager;
import com.transsion.gslb.GslbBroadcastReceiver;
import com.transsion.gslb.GslbSdk;
import com.transsion.gslb.ListenerBean;
import com.transsion.gslb.NetResponse;
import com.transsion.gslb.Utils;
import com.transsion.gslb.misc.AdvertisingIdClient;
import com.transsion.gslb.misc.AdvertisingIdClient$AdInfo;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qk.a;

public class Worker
implements Handler.Callback {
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
    public final ReentrantLock threadLock;

    public Worker() {
        ReentrantLock reentrantLock;
        this.threadLock = reentrantLock = new ReentrantLock();
        this.init();
        this.mHandler.sendEmptyMessage(100);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String getBackupId() {
        boolean bl;
        Object object;
        String string2;
        Object object2;
        block8: {
            block7: {
                object2 = "deviceID";
                string2 = "";
                object = GslbSdk.getContext();
                String string3 = "gslb";
                object = ((Context)object).getSharedPreferences(string3, 0);
                try {}
                catch (Exception exception) {
                }
                break block7;
                catch (Exception exception) {
                    object = null;
                }
                break block8;
            }
            string2 = object.getString((String)object2, string2);
        }
        if (!(bl = TextUtils.isEmpty(string2))) {
            return string2;
        }
        string2 = UUID.randomUUID().toString();
        if (object == null) return string2;
        try {
            object = object.edit();
            object2 = object.putString((String)object2, string2);
            object2.apply();
            return string2;
        }
        catch (Exception exception) {
            return string2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Worker getInstance() {
        Object object = sWorker;
        if (object != null) return sWorker;
        object = Worker.class;
        synchronized (object) {
            try {
                Worker worker = sWorker;
                if (worker != null) return sWorker;
                sWorker = worker = new Worker();
                return sWorker;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void init() {
        Throwable throwable2;
        block7: {
            Object object = this.threadLock;
            boolean bl = ((ReentrantLock)object).tryLock();
            if (!bl) return;
            try {
                object = this.handlerThread;
                if (object == null) {
                    Object object2 = "GSLB Worker";
                    this.handlerThread = object = new HandlerThread((String)object2);
                    int n8 = 10;
                    ((Thread)object).setPriority(n8);
                    object = this.handlerThread;
                    ((Thread)object).start();
                    object2 = this.handlerThread;
                    object2 = ((HandlerThread)object2).getLooper();
                    this.mHandler = object = new Handler((Looper)object2, this);
                } else {
                    object = this.mHandler;
                    int n9 = 110;
                    bl = ((Handler)object).hasMessages(n9);
                    if (bl) {
                        object = this.mHandler;
                        ((Handler)object).removeMessages(n9);
                    }
                }
                object = this.threadLock;
                ((ReentrantLock)object).unlock();
                return;
            }
            catch (Throwable throwable2) {
                break block7;
            }
            catch (Exception exception) {}
            ObjectLogUtils objectLogUtils = Utils.LOG;
            Object object3 = Log.getStackTraceString(exception);
            objectLogUtils.i(object3);
            object3 = this.threadLock;
            ((ReentrantLock)object3).unlock();
            return;
        }
        this.threadLock.unlock();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean netRequest(List object) {
        int n8;
        Object object2;
        Object object3;
        int n9;
        Object object4;
        Object object5;
        Object object6;
        Object object7 = null;
        try {
            object6 = a.a();
            object6 = AdvertisingIdClient.getAdvertisingIdInfo((Context)object6);
            object7 = ((AdvertisingIdClient$AdInfo)object6).getId();
            object6 = Utils.LOG;
            object5 = new StringBuilder();
            object4 = "deviceGaid";
            ((StringBuilder)object5).append((String)object4);
            ((StringBuilder)object5).append((String)object7);
            object5 = ((StringBuilder)object5).toString();
            ((ObjectLogUtils)object6).i(object5);
        }
        catch (Exception exception) {
            object5 = Utils.LOG;
            object6 = Log.getStackTraceString(exception);
            ((ObjectLogUtils)object5).i(object6);
        }
        if (object7 == null || (n9 = TextUtils.isEmpty((CharSequence)object7)) != 0) {
            Utils.LOG.i("Unable to get the device's gaid");
            object7 = this.getBackupId();
            object6 = Utils.LOG;
            object5 = new StringBuilder();
            object4 = "backup gaid";
            ((StringBuilder)object5).append((String)object4);
            ((StringBuilder)object5).append((String)object7);
            object5 = ((StringBuilder)object5).toString();
            ((ObjectLogUtils)object6).i(object5);
        }
        if ((n9 = ((String)object7).contains((CharSequence)(object6 = "00000000-0000-0000-0000-000000000000"))) != 0) {
            object7 = Utils.LOG;
            object6 = "gaid tracking is limited";
            ((ObjectLogUtils)object7).i(object6);
            object7 = this.getBackupId();
        }
        object6 = Utils.LOG;
        object5 = new StringBuilder();
        object4 = "device id is";
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append((String)object7);
        object5 = ((StringBuilder)object5).toString();
        ((ObjectLogUtils)object6).i(object5);
        object6 = c.a((String)object7);
        object5 = GslbSdk.getDeviceId();
        boolean bl = TextUtils.isEmpty((CharSequence)object5);
        if (!bl) {
            object6 = GslbSdk.getDeviceId();
        }
        bl = false;
        object5 = null;
        try {
            object4 = new JSONObject();
            object3 = "appId";
            object2 = GslbSdk.getContext();
            object2 = ((Context)object2).getPackageName();
            ((JSONObject)object4).put((String)object3, object2);
            object3 = "key";
            ((JSONObject)object4).put((String)object3, object6);
            object3 = this.domainManager;
            object3 = ((DomainManager)object3).getLastGaid();
            n8 = TextUtils.isEmpty((CharSequence)object3);
            String string2 = "oldKey";
            if (n8 == 0 && (n8 = ((String)object7).equals(object3)) == 0) {
                object3 = c.a((String)object3);
                ((JSONObject)object4).put(string2, object3);
            } else {
                object3 = "";
                ((JSONObject)object4).put(string2, object3);
            }
            object3 = new JSONArray();
            object = object.iterator();
            while ((n8 = object.hasNext()) != 0) {
                object2 = object.next();
                object2 = (String)object2;
                ((JSONArray)object3).put(object2);
            }
            object = GslbSdk.getMcc();
            object2 = "domains";
            ((JSONObject)object4).put((String)object2, object3);
            object3 = "mcc";
            n8 = TextUtils.isEmpty((CharSequence)object);
            if (n8 != 0) {
                object = Utils.getMcc();
            }
            object = this.notNull((String)object);
            ((JSONObject)object4).put((String)object3, object);
            object = "locale";
            object3 = Locale.getDefault();
            object3 = ((Locale)object3).getCountry();
            object3 = this.notNull((String)object3);
            ((JSONObject)object4).put((String)object, object3);
            object = "language";
            object3 = Locale.getDefault();
            object3 = ((Locale)object3).getLanguage();
            object3 = this.notNull((String)object3);
            ((JSONObject)object4).put((String)object, object3);
            object = "model";
            object3 = Build.MODEL;
            object3 = this.notNull((String)object3);
            ((JSONObject)object4).put((String)object, object3);
            object = ((JSONObject)object4).toString();
            object4 = new StringBuilder();
            object3 = GslbSdk.getContext().getPackageName();
            ((StringBuilder)object4).append((String)object3);
        }
        catch (JSONException jSONException) {
            return false;
        }
        ((StringBuilder)object4).append((String)object6);
        object6 = c.a(((StringBuilder)object4).toString());
        try {
            object4 = Utils.LOG;
            object3 = new StringBuilder();
            object2 = "param size";
            ((StringBuilder)object3).append((String)object2);
            object2 = ((String)object).getBytes();
            n8 = ((Object)object2).length;
            ((StringBuilder)object3).append(n8);
            object3 = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object4).g(object3);
        }
        catch (Exception exception) {}
        if ((object = Utils.doPost((String)object, (String)object6)) == null) {
            object = Utils.LOG;
            object7 = "net request return null";
            ((ObjectLogUtils)object).i(object7);
            return false;
        }
        n9 = ((NetResponse)object).code;
        if (n9 != 0) {
            object7 = Utils.LOG;
            object6 = new StringBuilder();
            object4 = "get data error ";
            ((StringBuilder)object6).append((String)object4);
            int n10 = ((NetResponse)object).code;
            ((StringBuilder)object6).append(n10);
            object = ((StringBuilder)object6).toString();
            ((ObjectLogUtils)object7).g(object);
            return false;
        }
        try {
            object6 = Utils.LOG;
            object5 = new StringBuilder();
            object4 = "get data success, data is ";
            ((StringBuilder)object5).append((String)object4);
            object4 = ((NetResponse)object).data;
            object4 = (String)object4;
            ((StringBuilder)object5).append((String)object4);
            object5 = ((StringBuilder)object5).toString();
            ((ObjectLogUtils)object6).g(object5);
            object6 = Utils.LOG;
            object5 = new StringBuilder();
            object4 = "data size";
            ((StringBuilder)object5).append((String)object4);
            object4 = ((NetResponse)object).data;
            object4 = (String)object4;
            object4 = ((String)object4).getBytes();
            int n11 = ((Object)object4).length;
            ((StringBuilder)object5).append(n11);
            object5 = ((StringBuilder)object5).toString();
            ((ObjectLogUtils)object6).g(object5);
        }
        catch (Exception exception) {}
        object6 = this.domainManager;
        object = (String)((NetResponse)object).data;
        return ((DomainManager)object6).updateNetData((String)object, (String)object7);
    }

    private String notNull(String string2) {
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public void addListeners(ListenerBean listenerBean) {
        this.init();
        Message message = this.mHandler.obtainMessage(101);
        message.obj = listenerBean;
        this.mHandler.sendMessage(message);
    }

    public void checkEmpty() {
        Handler handler = this.mHandler;
        int n8 = 102;
        boolean bl = handler.hasMessages(n8);
        if (!bl) {
            handler = this.mHandler;
            long l8 = 1000L;
            handler.sendEmptyMessageDelayed(n8, l8);
        }
    }

    public boolean handleMessage(Message object) {
        block28: {
            Throwable throwable2;
            block29: {
                block26: {
                    block27: {
                        int n8 = ((Message)object).what;
                        int n9 = 110;
                        if (n8 == n9) break block27;
                        int n10 = 103;
                        long l8 = 15000L;
                        switch (n8) {
                            default: {
                                break;
                            }
                            case 103: {
                                object = Utils.LOG;
                                String string2 = "-->WHAT_SYNC_DATA.";
                                ((ObjectLogUtils)object).n(string2);
                                object = GslbSdk.getContext();
                                boolean bl = Utils.isNetworkAvailable((Context)object);
                                if (bl) {
                                    object = this.domainManager.getAllDomains();
                                    n8 = object.size();
                                    if (n8 > 0) {
                                        this.netRequest((List)object);
                                    }
                                    object = this.mHandler;
                                    ((Handler)object).removeMessages(n10);
                                }
                                this.mHandler.removeMessages(n9);
                                object = this.mHandler;
                                ((Handler)object).sendEmptyMessageDelayed(n9, l8);
                                break;
                            }
                            case 102: {
                                object = Utils.LOG;
                                Object object2 = "-->WHAT_CHECK_EMPTY.";
                                ((ObjectLogUtils)object).n(object2);
                                object = GslbSdk.getContext();
                                int n11 = Utils.isNetworkAvailable((Context)object);
                                if (n11 == 0) {
                                    this.domainManager.notifyNoNetwork();
                                    this.mHandler.removeMessages(n9);
                                    object = this.mHandler;
                                    ((Handler)object).sendEmptyMessageDelayed(n9, l8);
                                    break;
                                }
                                object = this.domainManager.getBlankDomains();
                                n8 = object.size();
                                if (n8 > 0) {
                                    Utils.LOG.n("getBlankDomains size > 0");
                                    object2 = Utils.LOG;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    String string3 = "blankDomains.size()";
                                    stringBuilder.append(string3);
                                    n11 = object.size();
                                    stringBuilder.append(n11);
                                    object = stringBuilder.toString();
                                    ((ObjectLogUtils)object2).n(object);
                                    object = this.domainManager.getAllDomains();
                                    n11 = this.netRequest((List)object) ? 1 : 0;
                                    if (n11 != 0) {
                                        object = this.domainManager;
                                        ((DomainManager)object).notifyListener();
                                        this.checkEmpty();
                                        break;
                                    }
                                    object = this.domainManager;
                                    ((DomainManager)object).notifyNoNetwork();
                                    this.netRetryTimes = n11 = this.netRetryTimes + 1;
                                    n8 = 3;
                                    if (n11 >= n8) {
                                        this.domainManager.notifyListener();
                                        this.mHandler.removeMessages(n9);
                                        object = this.mHandler;
                                        ((Handler)object).sendEmptyMessageDelayed(n9, l8);
                                        break;
                                    }
                                    this.checkEmpty();
                                    break;
                                }
                                object = this.domainManager.getCountry();
                                n11 = TextUtils.isEmpty((CharSequence)object);
                                if (n11 != 0) {
                                    object = this.domainManager.getAllDomains();
                                    n11 = this.netRequest((List)object);
                                    if (n11 != 0) {
                                        object = Utils.LOG;
                                        object2 = "net request for country success";
                                        ((ObjectLogUtils)object).g(object2);
                                        this.domainManager.notifyListener();
                                        object = this.mHandler;
                                        ((Handler)object).removeMessages(n10);
                                    }
                                    this.mHandler.removeMessages(n9);
                                    object = this.mHandler;
                                    ((Handler)object).sendEmptyMessageDelayed(n9, l8);
                                    break;
                                }
                                this.mHandler.removeMessages(n9);
                                object = this.mHandler;
                                ((Handler)object).sendEmptyMessageDelayed(n9, l8);
                                break;
                            }
                            case 101: {
                                Object object3 = Utils.LOG;
                                String string4 = "-->WHAT_ADD_DOMAIN.";
                                ((ObjectLogUtils)object3).n(string4);
                                object = (ListenerBean)((Message)object).obj;
                                object3 = ((ListenerBean)object).domains;
                                if (object3 != null) {
                                    this.netRetryTimes = 0;
                                }
                                object3 = this.domainManager;
                                ((DomainManager)object3).addListener((ListenerBean)object);
                                this.checkEmpty();
                                object = this.mHandler;
                                boolean bl = ((Handler)object).hasMessages(n9);
                                if (bl) {
                                    object = this.mHandler;
                                    ((Handler)object).removeMessages(n9);
                                    break;
                                }
                                break block28;
                            }
                            case 100: {
                                a.b(GslbSdk.getContext());
                                object = Utils.LOG;
                                Object object4 = "-->WHAT_INIT.";
                                ((ObjectLogUtils)object).n(object4);
                                object = new IntentFilter();
                                object4 = "android.net.conn.CONNECTIVITY_CHANGE";
                                ((IntentFilter)object).addAction((String)object4);
                                object4 = new GslbBroadcastReceiver();
                                Object object5 = GslbSdk.getContext();
                                try {
                                    ((Context)object5).registerReceiver((BroadcastReceiver)object4, (IntentFilter)object);
                                }
                                catch (Exception exception) {
                                    object4 = Utils.LOG;
                                    object5 = new StringBuilder();
                                    String string5 = "regiseter gslb sdk error ";
                                    ((StringBuilder)object5).append(string5);
                                    object = ((Object)exception).toString();
                                    ((StringBuilder)object5).append((String)object);
                                    object = ((StringBuilder)object5).toString();
                                    ((ObjectLogUtils)object4).g(object);
                                }
                                object = Utils.LOG;
                                object4 = "GSLB SDK version is 1.0.3.2";
                                ((ObjectLogUtils)object).n(object4);
                                this.domainManager = object = DomainManager.getInstance();
                                break;
                            }
                        }
                        break block28;
                    }
                    object = Utils.LOG;
                    String string6 = "-->WHAT_QUIT.";
                    ((ObjectLogUtils)object).n(string6);
                    object = this.threadLock;
                    boolean bl = ((ReentrantLock)object).tryLock();
                    if (!bl) break block28;
                    try {
                        object = this.handlerThread;
                        if (object == null) break block26;
                    }
                    catch (Throwable throwable2) {}
                    ((HandlerThread)object).quit();
                    bl = false;
                    object = null;
                    this.handlerThread = null;
                    break block29;
                }
                object = this.threadLock;
                ((ReentrantLock)object).unlock();
                break block28;
            }
            this.threadLock.unlock();
            throw throwable2;
        }
        return false;
    }

    public void retry() {
        this.init();
        this.checkEmpty();
        DomainManager.getInstance().checkSync();
    }

    public void syncData() {
        this.init();
        Handler handler = this.mHandler;
        int n8 = 103;
        boolean bl = handler.hasMessages(n8);
        if (!bl) {
            handler = this.mHandler;
            long l8 = 100;
            handler.sendEmptyMessageDelayed(n8, l8);
        }
    }
}

