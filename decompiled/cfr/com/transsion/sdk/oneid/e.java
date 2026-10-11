/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.sdk.oneid.OneID;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.c;
import com.transsion.sdk.oneid.data.AppIdInfo;
import com.transsion.sdk.oneid.data.GroupFpInfo;
import com.transsion.sdk.oneid.data.GroupHashInfo;
import com.transsion.sdk.oneid.data.IdChangeInfo;
import com.transsion.sdk.oneid.data.OdIdInfo;
import com.transsion.sdk.oneid.e$a;
import com.transsion.sdk.oneid.e$b;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

public class e
implements Handler.Callback {
    private static volatile e n;
    private Handler a;
    private HandlerThread b;
    private GroupFpInfo c;
    private GroupHashInfo d;
    private long e;
    private long f;
    private c g;
    private final List h;
    private final ReentrantLock i;
    private final Context j;
    private OdIdInfo k;
    private ConcurrentHashMap l;
    private final AtomicBoolean m;

    private e(Context object) {
        Serializable serializable;
        long l8;
        int n8 = 0;
        this.b = null;
        this.e = l8 = 0L;
        this.f = l8;
        this.i = serializable = new ReentrantLock();
        super(false);
        this.m = serializable;
        this.j = object;
        object = new CopyOnWriteArrayList();
        this.h = object;
        this.j();
        object = this.a;
        if (object != null) {
            n8 = 200;
            ((Handler)object).sendEmptyMessage(n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a(Context context) {
        Object object = n;
        if (object != null) return n;
        object = e.class;
        synchronized (object) {
            try {
                e e9 = n;
                if (e9 != null) return n;
                n = e9 = new e(context);
                return n;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    private void c(int n8, AppIdInfo appIdInfo) {
        Object object = this.j;
        int n9 = com.transsion.sdk.oneid.b.q((Context)object);
        if (n9 != 0) {
            object = "onOdidRequestRetry";
            com.transsion.sdk.oneid.b.i(object);
            appIdInfo.retryTimes = n9 = appIdInfo.retryTimes + 1;
            long l8 = appIdInfo.retryRequestDelay;
            long l9 = 0L;
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (l10 == false) {
                appIdInfo.retryRequestDelay = l8 = 3000L;
            } else {
                l8 = l8 * (long)2 + 1000L;
                l9 = 600000L;
                appIdInfo.retryRequestDelay = l8 = Math.min(l8, l9);
            }
            object = this.a;
            int n10 = 303;
            object = Message.obtain((Handler)object, n10);
            ((Message)object).obj = appIdInfo;
            ((Message)object).arg1 = n8;
            Handler handler = this.a;
            long l11 = appIdInfo.retryRequestDelay;
            handler.sendMessageDelayed((Message)object, l11);
        }
    }

    private void d(Message message) {
        Object object = this.j;
        boolean bl = com.transsion.sdk.oneid.b.q((Context)object);
        if (bl) {
            long l8 = this.e;
            long l9 = 0L;
            long l10 = l8 - l9;
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 == false) {
                this.e = l8 = 3000L;
            } else {
                l8 = l8 * (long)2 + 1000L;
                l9 = 600000L;
                this.e = l8 = Math.min(l8, l9);
            }
            object = this.a;
            long l12 = this.e;
            ((Handler)object).sendMessageDelayed(message, l12);
        }
    }

    private void f(String string2) {
        block9: {
            long l8;
            Object object = "onFpPostComplete";
            com.transsion.sdk.oneid.b.i(object);
            this.f = l8 = System.currentTimeMillis();
            object = this.j;
            object = n00.b.b((Context)object);
            String string3 = "last_post_time";
            long l9 = this.f;
            long l10 = 1000L;
            l9 /= l10;
            Long l11 = l9;
            int n8 = l11.intValue();
            ((n00.b)object).c(string3, n8);
            boolean bl = TextUtils.isEmpty(string2);
            if (bl) break block9;
            string3 = "fp_hash";
            try {
                ((n00.b)object).d(string3, string2);
            }
            catch (Exception exception) {
                string2 = Log.getStackTraceString(exception);
                com.transsion.sdk.oneid.b.m(string2);
            }
        }
    }

    private void g(String object, int n8, AppIdInfo appIdInfo) {
        Object object2 = "";
        Object object3 = new StringBuilder();
        Object object4 = "onOdidRequestComplete appId : ";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(n8);
        object3 = ((StringBuilder)object3).toString();
        com.transsion.sdk.oneid.b.i(object3);
        object3 = new JSONObject((String)object);
        object = "code";
        object4 = null;
        ((JSONObject)object3).optInt((String)object, 0);
        object = "msg";
        object = ((JSONObject)object3).optString((String)object, (String)object2);
        String string2 = "time";
        long l8 = 0L;
        long l9 = ((JSONObject)object3).optLong(string2, l8);
        string2 = "odid";
        object2 = ((JSONObject)object3).optString(string2, (String)object2);
        appIdInfo.odid = object2;
        appIdInfo.retryTimes = 0;
        appIdInfo.retryRequestDelay = l8;
        long l10 = System.currentTimeMillis();
        appIdInfo.lastRequestTime = l10;
        l10 = 1000L;
        l9 *= l10;
        appIdInfo.waitTime = l9;
        appIdInfo.msg = object;
        object = this.j;
        object = n00.b.b((Context)object);
        object2 = new Gson();
        object3 = this.l;
        object4 = new e$b(this);
        object4 = ((TypeToken)object4).getType();
        object2 = ((Gson)object2).toJson(object3, (Type)object4);
        object3 = new StringBuilder();
        object4 = "appIdInfoListJson : ";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append((String)object2);
        object3 = ((StringBuilder)object3).toString();
        com.transsion.sdk.oneid.b.i(object3);
        object3 = "appid_info_list";
        ((n00.b)object).g((String)object3, (String)object2);
        object = this.a;
        int n9 = 303;
        object = Message.obtain((Handler)object, n9);
        ((Message)object).obj = appIdInfo;
        ((Message)object).arg1 = n8;
        Handler handler = this.a;
        try {
            handler.sendMessageDelayed((Message)object, l9);
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            com.transsion.sdk.oneid.b.m(object);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    private void j() {
        block9: {
            Throwable throwable2;
            block7: {
                Object object;
                block6: {
                    Exception exception2;
                    block8: {
                        Object object2;
                        block10: {
                            object = this.i;
                            boolean bl = ((ReentrantLock)object).tryLock();
                            if (!bl) break block9;
                            object = this.a;
                            if (object != null && (object2 = this.b) != null) {
                                int n8 = 201;
                                bl = ((Handler)object).hasMessages(n8);
                                if (bl) {
                                    object = this.a;
                                    ((Handler)object).removeMessages(n8);
                                }
                                break block6;
                            }
                            break block10;
                            catch (Throwable throwable2) {
                                break block7;
                            }
                            catch (Exception exception2) {
                                break block8;
                            }
                        }
                        object2 = "OneID Worker";
                        int n9 = 10;
                        this.b = object = new HandlerThread((String)object2, n9);
                        ((Thread)object).start();
                        object2 = this.b;
                        object2 = ((HandlerThread)object2).getLooper();
                        this.a = object = new Handler((Looper)object2, this);
                        break block6;
                    }
                    object = Log.getStackTraceString(exception2);
                    com.transsion.sdk.oneid.b.m(object);
                }
                object = this.i;
                ((ReentrantLock)object).unlock();
                break block9;
            }
            this.i.unlock();
            throw throwable2;
        }
    }

    private void k() {
        boolean bl;
        Object object = this.l;
        if (object == null || (bl = ((ConcurrentHashMap)object).isEmpty())) {
            object = n00.b.b(this.j);
            Object object2 = "appid_info_list";
            boolean bl2 = TextUtils.isEmpty((CharSequence)(object = ((n00.b)object).h((String)object2)));
            if (!bl2) {
                object2 = new StringBuilder();
                Object object3 = "AppId Records : ";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append((String)object);
                object2 = ((StringBuilder)object2).toString();
                com.transsion.sdk.oneid.b.i(object2);
                object2 = new Gson();
                object3 = new e$a(this);
                object3 = ((TypeToken)object3).getType();
                object = ((Gson)object2).fromJson((String)object, (Type)object3);
                object = (ConcurrentHashMap)object;
                try {
                    this.l = object;
                }
                catch (Exception exception) {
                    object = Log.getStackTraceString(exception);
                    com.transsion.sdk.oneid.b.m(object);
                }
            }
            if ((object = this.l) == null) {
                object = new ConcurrentHashMap();
                this.l = object;
            }
        }
    }

    public void b(int n8) {
        boolean bl;
        Object object = new StringBuilder();
        String string2 = "Check appId record : ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(n8);
        com.transsion.sdk.oneid.b.i(((StringBuilder)object).toString());
        object = this.b;
        if (object != null && (bl = ((Thread)object).isAlive())) {
            Object object2;
            object = this.a;
            int n9 = 304;
            object = Message.obtain((Handler)object, n9);
            ((Message)object).obj = object2 = Integer.valueOf(n8);
            object2 = this.m;
            n8 = ((AtomicBoolean)object2).get() ? 1 : 0;
            if (n8 != 0) {
                object2 = this.a;
                ((Handler)object2).sendMessage((Message)object);
            } else {
                object2 = this.a;
                n9 = OneID.d;
                long l8 = n9;
                long l9 = 1000L;
                ((Handler)object2).sendMessageDelayed((Message)object, l8 *= l9);
            }
        }
    }

    public void e(IdChangeInfo idChangeInfo) {
        Object object = new StringBuilder();
        ((StringBuilder)object).append("onFpIdChanged type = ");
        Object object2 = idChangeInfo.id_type;
        ((StringBuilder)object).append((String)object2);
        com.transsion.sdk.oneid.b.i(((StringBuilder)object).toString());
        object = this.h;
        if (object != null) {
            block3: {
                boolean bl;
                object = object.iterator();
                while (bl = object.hasNext()) {
                    object2 = (IdChangeInfo)object.next();
                    String string2 = ((IdChangeInfo)object2).id_type;
                    String string3 = idChangeInfo.id_type;
                    boolean bl2 = string2.equals(string3);
                    if (!bl2) continue;
                    break block3;
                }
                bl = false;
                object2 = null;
            }
            if (object2 != null) {
                object = this.h;
                object.remove(object2);
            }
            object = this.h;
            object.add(idChangeInfo);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String h() {
        GroupFpInfo groupFpInfo;
        String string2 = "";
        try {
            groupFpInfo = this.c;
            if (groupFpInfo == null) return string2;
        }
        catch (Exception exception) {
            return string2;
        }
        return groupFpInfo.vaid;
    }

    /*
     * Exception decompiling
     */
    public boolean handleMessage(Message var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 15[TRYBLOCK] [19 : 282->286)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public String i(int n8) {
        ConcurrentHashMap concurrentHashMap = this.l;
        Object object = "";
        if (concurrentHashMap != null) {
            Object object2 = n8;
            if ((object2 = (AppIdInfo)concurrentHashMap.get(object2)) != null && (object2 = ((AppIdInfo)object2).odid) != null) {
                object = object2;
            }
        }
        return object;
    }

    public void l() {
        block10: {
            boolean bl;
            Object object;
            block8: {
                block9: {
                    long l8;
                    long l9;
                    long l10;
                    long l11;
                    long l12;
                    object = this.j;
                    boolean n8 = com.transsion.sdk.oneid.b.q((Context)object);
                    if (!n8) {
                        return;
                    }
                    object = "retry";
                    com.transsion.sdk.oneid.b.i(object);
                    long l13 = System.currentTimeMillis();
                    bl = OneID.c;
                    if (!bl || (l12 = (l11 = l13 - (l10 = this.f)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) >= 0 && (l9 = (l8 = (l13 -= l10) - (l10 = 86400000L)) == 0L ? 0 : (l8 < 0L ? -1 : 1)) < 0) break block8;
                    object = this.i;
                    boolean bl2 = ((ReentrantLock)object).tryLock();
                    if (bl2) {
                        Throwable throwable22;
                        block7: {
                            block6: {
                                try {
                                    object = this.b;
                                    if (object != null) break block6;
                                }
                                catch (Throwable throwable22) {
                                    break block7;
                                }
                                this.j();
                            }
                            object = this.i;
                            ((ReentrantLock)object).unlock();
                            break block9;
                        }
                        this.i.unlock();
                        throw throwable22;
                    }
                }
                if ((object = this.a) != null) {
                    ((Handler)object).removeCallbacksAndMessages(null);
                    object = this.a;
                    int n8 = 200;
                    ((Handler)object).sendEmptyMessage(n8);
                }
                break block10;
            }
            object = bl ? "Post time not yet reached" : "OneID disable";
            com.transsion.sdk.oneid.b.i(object);
        }
    }
}

