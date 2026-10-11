/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.f;
import com.transsion.crypto.TCrypterSdk;
import com.transsion.gslb.GslbSdk;
import com.transsion.json.b;
import com.transsion.push.IClientIdListener;
import com.transsion.push.ITopicListener;
import com.transsion.push.PushManager;
import com.transsion.push.bean.ConfigInfo;
import com.transsion.push.bean.ConfigInfo$Apps;
import com.transsion.push.bean.ConfigInfo$Config;
import com.transsion.push.bean.ConfigInfo$Whitelist;
import com.transsion.push.bean.SelfDestroyInfo;
import com.transsion.push.config.IDataSource;
import com.transsion.push.config.PushRepository$1;
import com.transsion.push.config.PushRepository$2;
import com.transsion.push.config.PushRepository$4;
import com.transsion.push.config.PushRepository$a;
import com.transsion.push.config.a;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.FirebaseUtils;
import com.transsion.push.utils.FirebaseUtils$b;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.v;
import com.transsion.push.utils.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public final class PushRepository
implements IDataSource {
    private static PushRepository e;
    private static long f = 255L;
    private static long g = 255L;
    private f a;
    private a b;
    private ConfigInfo$Config c;
    private String d;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private PushRepository() {
        Object object = "sp_push";
        try {
            this.a = object = com.transsion.core.utils.f.e((String)object);
        }
        catch (Exception exception) {}
        this.b = object = new a();
    }

    static /* synthetic */ a a(PushRepository pushRepository) {
        return pushRepository.b;
    }

    static /* synthetic */ void b(PushRepository pushRepository, IClientIdListener iClientIdListener) {
        pushRepository.d(iClientIdListener);
    }

    private void c() {
        Integer n8 = 0;
        String string2 = "retry_count";
        Integer n9 = (Integer)this.getSpValue(string2, n8);
        int n10 = n9;
        int n11 = v.c();
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Reporting Failure, Retry Reporting,retryCount\uff1a");
        charSequence.append(n10);
        String string3 = ", max retryCount\uff1a";
        charSequence.append(string3);
        charSequence.append(n11);
        charSequence = charSequence.toString();
        objectLogUtils.g(charSequence);
        if (n10 >= n11) {
            PushLogUtils.LOG.g("More than the maximum number of retries");
            long l8 = System.currentTimeMillis();
            long l9 = v.b();
            this.saveReportTime(l8 += l9);
            this.putSpValue(string2, n8);
            return;
        }
        n8 = n10 + 1;
        this.putSpValue(string2, n8);
        long l10 = System.currentTimeMillis();
        long l11 = v.d();
        this.saveReportTime(l10 += l11);
    }

    private void d(IClientIdListener iClientIdListener) {
        Object object = this.b;
        if (object == null) {
            object = "mRemoteDataSource is null";
            if (iClientIdListener != null) {
                iClientIdListener.onFail((String)object);
            }
            PushLogUtils.LOG.z(object);
            return;
        }
        object = new PushRepository$4(this, iClientIdListener);
        ThreadManager.executeInBackground((Runnable)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static PushRepository getInstance() {
        Class<PushRepository> clazz = PushRepository.class;
        synchronized (clazz) {
            try {
                PushRepository pushRepository = e;
                if (pushRepository != null) return e;
                e = pushRepository = new PushRepository();
                return e;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void getClientId(IClientIdListener iClientIdListener) {
        PushLogUtils.LOG.g("get client id");
        String string2 = "";
        Object object = (String)this.getSpValue("push_client_id", string2);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl && iClientIdListener != null) {
            iClientIdListener.onSuccess((String)object);
            return;
        }
        object = (CharSequence)this.getSpValue("push_token", string2);
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (bl2) {
            object = new PushRepository$a(this, iClientIdListener);
            FirebaseUtils.d((FirebaseUtils$b)object);
        } else {
            this.d(iClientIdListener);
        }
    }

    public ConfigInfo$Config getConfig() {
        Object object = this.c;
        if (object != null) {
            return object;
        }
        object = this.a;
        if (object == null) {
            return null;
        }
        Object object2 = "push_config";
        boolean bl = TextUtils.isEmpty((CharSequence)(object = ((f)object).j((String)object2, null)));
        if (bl) {
            return null;
        }
        StringBuilder stringBuilder = null;
        try {
            object = Base64.decode((String)object, 0);
        }
        catch (Exception exception) {
            object2 = PushLogUtils.LOG;
            stringBuilder = new StringBuilder();
            stringBuilder.append("get config fail, e:");
            String string2 = exception.getMessage();
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            ((ObjectLogUtils)object2).i(string2);
            return null;
        }
        object2 = new String((byte[])object);
        object = ConfigInfo$Config.class;
        object = com.transsion.json.b.a((String)object2, object);
        return (ConfigInfo$Config)object;
    }

    public long getLastTpmsReportTime() {
        long l8 = System.currentTimeMillis() - 1L;
        long l9 = g;
        long l10 = 0L;
        long l11 = l9 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            return l9;
        }
        Object object = this.a;
        if (object == null) {
            return l8;
        }
        String string2 = "report_tpms_active_time";
        g = ((f)object).h(string2, l10);
        object = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        String string3 = "sLocalTpmsReportTime";
        charSequence.append(string3);
        long l13 = g;
        charSequence.append(l13);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object).g(charSequence);
        long l14 = g;
        long l15 = l14 == l10 ? 0 : (l14 < l10 ? -1 : 1);
        if (l15 <= 0) {
            object = this.a;
            ((f)object).o(string2, l8);
            g = l8;
        }
        return g;
    }

    public long getReportTime() {
        long l8;
        long l9 = System.currentTimeMillis() - 1L;
        long l10 = f;
        long l11 = 0L;
        long l12 = l10 - l11;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0) {
            return l10;
        }
        f f9 = this.a;
        if (f9 == null) {
            return l9;
        }
        String string2 = "report_active_time";
        f = l8 = f9.h(string2, l11);
        long l14 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
        if (l14 <= 0) {
            f9 = this.a;
            f9.o(string2, l9);
            f = l9;
        }
        return f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object getSpValue(String object, Object object2) {
        ClassCastException classCastException2;
        Object object3;
        Object object4;
        block14: {
            block13: {
                object4 = this.a;
                if (object4 == null) {
                    return object2;
                }
                int n8 = object2 instanceof String;
                if (n8 != 0) {
                    object3 = object2;
                    object3 = (String)object2;
                    return ((f)object4).j((String)object, (String)object3);
                }
                n8 = object2 instanceof Boolean;
                if (n8 != 0) {
                    object3 = object2;
                    object3 = (Boolean)object2;
                    n8 = ((Boolean)object3).booleanValue();
                    boolean bl = ((f)object4).c((String)object, n8 != 0);
                    return bl;
                }
                n8 = object2 instanceof Integer;
                if (n8 != 0) {
                    object3 = object2;
                    object3 = (Integer)object2;
                    n8 = (Integer)object3;
                    int n9 = ((f)object4).f((String)object, n8);
                    return n9;
                }
                n8 = object2 instanceof Long;
                if (n8 != 0) {
                    object3 = object2;
                    object3 = (Long)object2;
                    long l8 = (Long)object3;
                    long l9 = ((f)object4).h((String)object, l8);
                    return l9;
                }
                n8 = object2 instanceof Float;
                if (n8 != 0) {
                    object3 = object2;
                    object3 = (Float)object2;
                    float f9 = ((Float)object3).floatValue();
                    float f10 = ((f)object4).d((String)object, f9);
                    return Float.valueOf(f10);
                }
                n8 = object2 instanceof Set;
                if (n8 == 0) break block13;
                try {
                    HashSet hashSet = new HashSet();
                    return ((f)object4).k((String)object, hashSet);
                }
                catch (ClassCastException classCastException2) {}
                break block14;
            }
            object = PushLogUtils.LOG;
            object4 = new StringBuilder();
            Object object5 = "Type of ";
            ((StringBuilder)object4).append((String)object5);
            object5 = object2.getClass();
            object5 = ((Class)object5).getSimpleName();
            ((StringBuilder)object4).append((String)object5);
            object5 = " is not supported.";
            ((StringBuilder)object4).append((String)object5);
            object4 = ((StringBuilder)object4).toString();
            ((ObjectLogUtils)object).i(object4);
            return object2;
        }
        object4 = PushLogUtils.LOG;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("Type of default value is not match with value stored.");
        String string2 = System.lineSeparator();
        ((StringBuilder)object3).append(string2);
        String string3 = classCastException2.getMessage();
        ((StringBuilder)object3).append(string3);
        string3 = ((StringBuilder)object3).toString();
        ((ObjectLogUtils)object4).i(string3);
        return object2;
    }

    public ConfigInfo$Whitelist getWhiteList() {
        Object object;
        Object object2;
        block12: {
            CharSequence charSequence;
            Object object3 = this.d;
            boolean bl = TextUtils.isEmpty((CharSequence)object3);
            object2 = ConfigInfo$Whitelist.class;
            if (!bl) {
                object3 = this.d;
                object3 = com.transsion.json.b.a((String)object3, object2);
                try {
                    return (ConfigInfo$Whitelist)object3;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            bl = false;
            object3 = null;
            try {
                object = qk.a.a();
                charSequence = "push_white_list";
            }
            catch (Exception exception) {
                object = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("get white list fail, e:");
                String string2 = exception.getMessage();
                ((StringBuilder)charSequence).append(string2);
                string2 = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object).i(string2);
                return null;
            }
            object = TCrypterSdk.a((Context)object, (String)charSequence);
            boolean bl2 = TextUtils.isEmpty((CharSequence)object);
            if (!bl2) break block12;
            return null;
        }
        this.d = object;
        object2 = com.transsion.json.b.a((String)object, object2);
        return (ConfigInfo$Whitelist)object2;
    }

    public boolean isReported() {
        f f9 = this.a;
        if (f9 == null) {
            return false;
        }
        String string2 = "report_active_success";
        try {
            return f9.b(string2);
        }
        catch (Exception exception) {
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void putSpValue(String string2, Object object) {
        Object object2 = this.a;
        if (object2 == null) {
            return;
        }
        boolean bl = object instanceof String;
        if (bl) {
            object = (String)object;
            ((f)object2).p(string2, (String)object);
            return;
        }
        bl = object instanceof Boolean;
        if (bl) {
            object = (Boolean)object;
            boolean bl2 = (Boolean)object;
            ((f)object2).l(string2, bl2);
            return;
        }
        bl = object instanceof Integer;
        if (bl) {
            object = (Integer)object;
            int n8 = (Integer)object;
            ((f)object2).n(string2, n8);
            return;
        }
        bl = object instanceof Long;
        if (bl) {
            object = (Long)object;
            long l8 = (Long)object;
            ((f)object2).o(string2, l8);
            return;
        }
        bl = object instanceof Float;
        if (bl) {
            object = (Float)object;
            float f9 = ((Float)object).floatValue();
            ((f)object2).m(string2, f9);
            return;
        }
        bl = object instanceof Set;
        if (!bl) return;
        try {
            object = (Set)object;
            ((f)object2).q(string2, (Set)object);
            return;
        }
        catch (Exception exception) {}
        object = PushLogUtils.LOG;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("put sp, Type of default value is not match with value stored.");
        String string3 = System.lineSeparator();
        ((StringBuilder)object2).append(string3);
        String string4 = exception.getMessage();
        ((StringBuilder)object2).append(string4);
        string4 = ((StringBuilder)object2).toString();
        ((ObjectLogUtils)object).i(string4);
    }

    public void removeSpValue(String string2) {
        block3: {
            f f9 = this.a;
            if (f9 == null) break block3;
            try {
                f9.r(string2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void saveConfig(ConfigInfo$Config object) {
        Object object2;
        if (object != null && (object2 = this.a) != null) {
            this.c = object;
            CharSequence charSequence = "push_config";
            object = com.transsion.json.b.b(object);
            object = ((String)object).getBytes();
            object = Base64.encode((byte[])object, 0);
            String string2 = new String((byte[])object);
            try {
                ((f)object2).p((String)charSequence, string2);
            }
            catch (Exception exception) {
                object2 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                string2 = "save config fail, e:";
                ((StringBuilder)charSequence).append(string2);
                String string3 = exception.getMessage();
                ((StringBuilder)charSequence).append(string3);
                string3 = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object2).i(string3);
            }
        }
    }

    public void saveReportTime(long l8) {
        Object object = this.a;
        if (object == null) {
            return;
        }
        object = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Update reporting time\uff0creportTime:");
        charSequence.append(l8);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object).g(charSequence);
        f = l8;
        this.a.o("report_active_time", l8);
    }

    public void saveTpmsReportTime(long l8) {
        Object object = this.a;
        if (object == null) {
            return;
        }
        object = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Update reporting time\uff0creportTime:");
        charSequence.append(l8);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object).g(charSequence);
        g = l8;
        this.a.o("report_tpms_active_time", l8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void saveWhiteList(ConfigInfo$Whitelist object) {
        Exception exception2;
        block6: {
            String string2;
            if (object == null) return;
            Object object2 = ((ConfigInfo$Whitelist)object).apps;
            if (object2 == null) return;
            int n8 = object2.size();
            if (n8 == 0) {
                return;
            }
            try {
                object2 = this.d;
                n8 = TextUtils.isEmpty((CharSequence)object2) ? 1 : 0;
                string2 = "push_white_list";
                if (n8 != 0) {
                    this.d = object = com.transsion.json.b.b(object);
                    object = qk.a.a();
                    object2 = this.d;
                    TCrypterSdk.c((Context)object, string2, (String)object2);
                    return;
                }
            }
            catch (Exception exception2) {
                break block6;
            }
            object2 = this.d;
            Object object3 = ConfigInfo$Whitelist.class;
            object2 = com.transsion.json.b.a((String)object2, object3);
            object2 = (ConfigInfo$Whitelist)object2;
            object2 = ((ConfigInfo$Whitelist)object2).apps;
            object3 = ((ConfigInfo$Whitelist)object).apps;
            object3 = object3.iterator();
            while (true) {
                boolean bl;
                if (!(bl = object3.hasNext())) {
                    int n9;
                    object3 = new ConfigInfo$Whitelist();
                    ((ConfigInfo$Whitelist)object3).version = n9 = ((ConfigInfo$Whitelist)object).version;
                    object = new ArrayList(object2);
                    ((ConfigInfo$Whitelist)object3).apps = object;
                    this.d = object = com.transsion.json.b.b(object3);
                    object = qk.a.a();
                    object2 = this.d;
                    TCrypterSdk.c((Context)object, string2, (String)object2);
                    return;
                }
                Object object4 = object3.next();
                boolean bl2 = object2.contains(object4 = (ConfigInfo$Apps)object4);
                if (bl2) continue;
                object2.add(object4);
            }
        }
        exception2.printStackTrace();
    }

    public void subscribeToTopic(String string2, ITopicListener object) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            if (object != null) {
                string2 = "subscribe topic is empty";
                object.onFail(string2);
                object = PushLogUtils.LOG;
                ((ObjectLogUtils)object).i(string2);
            }
            return;
        }
        Object object2 = PushRepository.getInstance();
        String string3 = "push_client_id";
        String string4 = "";
        bl = TextUtils.isEmpty((CharSequence)(object2 = (CharSequence)((PushRepository)object2).getSpValue(string3, string4)));
        if (bl) {
            if (object != null) {
                string2 = "subscribe clientId is empty";
                object.onFail(string2);
                object = PushLogUtils.LOG;
                ((ObjectLogUtils)object).i(string2);
            }
            return;
        }
        object2 = new PushRepository$1(this, string2, (ITopicListener)object);
        ThreadManager.executeInBackground((Runnable)object2);
    }

    public void syncActive() {
        int n8;
        Object object = "";
        Object object2 = (CharSequence)this.getSpValue("push_token", object);
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (bl) {
            PushLogUtils.LOG.z("Token is empty");
            return;
        }
        object2 = this.b;
        if (object2 == null) {
            PushLogUtils.LOG.z("mRemoteDataSource is null");
            return;
        }
        object2 = PushManager.getInstance();
        bl = ((PushManager)object2).getDebug();
        if (!bl && !(bl = ((PushManager)(object2 = PushManager.getInstance())).getTestEnv()) && (n8 = GslbSdk.isInitSuccess((String)(object2 = "https://api.twibida.com/tcm/v2/instance/"))) == 0) {
            n8 = 1;
            GslbSdk.getDomain((String)object2, n8 != 0);
        }
        object2 = this.b.f();
        String string2 = "push_client_id";
        if (object2 == null) {
            object2 = PushLogUtils.LOG;
            String string3 = "syncActive onFail";
            ((ObjectLogUtils)object2).g(string3);
            object2 = (CharSequence)this.getSpValue(string2, object);
            bl = TextUtils.isEmpty((CharSequence)object2);
            if (!bl) {
                this.c();
            }
            return;
        }
        object = 0;
        this.putSpValue("retry_count", object);
        object = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("get config response data: ");
        String string4 = ((ConfigInfo)object2).toString();
        charSequence.append(string4);
        charSequence = charSequence.toString();
        object.g(charSequence);
        object = ((ConfigInfo)object2).nextWithApp;
        this.putSpValue("push_is_next_with_app", object);
        object = ((ConfigInfo)object2).nextWithDetail;
        charSequence = "push_is_report_detail";
        this.putSpValue((String)charSequence, object);
        object = ((ConfigInfo)object2).clientId;
        this.putSpValue(string2, object);
        object = ((ConfigInfo)object2).startPointReport;
        string2 = "push_start_point_report";
        this.putSpValue(string2, object);
        object = ((ConfigInfo)object2).destroyAppIds;
        n8 = ((ConfigInfo)object2).syncInfoInterval;
        z.f(object, n8);
        PushUtils.w();
        int n9 = ((ConfigInfo)object2).configRefresh;
        if (n9 != 0 && (object = ((ConfigInfo)object2).config) != null && (n8 = object.version) > 0) {
            this.saveConfig((ConfigInfo$Config)object);
            n9 = ((ConfigInfo)object2).config.destroy;
            object = n9;
            string2 = "push_self_destroying";
            this.putSpValue(string2, object);
        }
        if ((n9 = ((ConfigInfo)object2).whitelistRefresh) != 0 && (object2 = ((ConfigInfo)object2).whitelist) != null && (n9 = ((ConfigInfo$Whitelist)object2).version) > 0) {
            this.saveWhiteList((ConfigInfo$Whitelist)object2);
        }
        long l8 = System.currentTimeMillis();
        long l9 = v.b();
        this.saveReportTime(l8 += l9);
        object2 = Boolean.TRUE;
        this.putSpValue("report_active_success", object2);
    }

    public void syncSelfDestroying() {
        Object object = this.b;
        if (object == null) {
            PushLogUtils.LOG.z("mRemoteDataSource is null");
            return;
        }
        object = PushManager.getInstance();
        boolean bl = ((PushManager)object).getDebug();
        if (!(bl || (bl = ((PushManager)(object = PushManager.getInstance())).getTestEnv()) || (bl = GslbSdk.isInitSuccess((String)(object = "https://api.twibida.com/tcm/v2/instance/"))))) {
            PushLogUtils.LOG.z("gslb not inited");
            return;
        }
        Tracker.getInstance().trackReport();
        object = this.b.e();
        String string2 = "push_self_destroying_time";
        if (object == null) {
            PushLogUtils.LOG.i("sync self-destroying fail");
            long l8 = System.currentTimeMillis();
            long l9 = v.e();
            object = l8 + l9;
            this.putSpValue(string2, object);
            return;
        }
        Object object2 = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("get self-destroying response data: ");
        String string3 = ((SelfDestroyInfo)object).toString();
        charSequence.append(string3);
        charSequence = charSequence.toString();
        ((ObjectLogUtils)object2).g(charSequence);
        object2 = ((SelfDestroyInfo)object).destroy;
        this.putSpValue("push_self_destroying", object2);
        object = ((SelfDestroyInfo)object).interval;
        this.putSpValue("push_self_destroying_interval", object);
        long l10 = System.currentTimeMillis();
        long l11 = v.e();
        object = l10 + l11;
        this.putSpValue(string2, object);
    }

    public void unsubscribeFromTopic(String string2, ITopicListener object) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            if (object != null) {
                string2 = "unsubscribe topic is empty";
                object.onFail(string2);
                object = PushLogUtils.LOG;
                ((ObjectLogUtils)object).i(string2);
            }
            return;
        }
        Object object2 = PushRepository.getInstance();
        String string3 = "push_client_id";
        String string4 = "";
        bl = TextUtils.isEmpty((CharSequence)(object2 = (CharSequence)((PushRepository)object2).getSpValue(string3, string4)));
        if (bl) {
            if (object != null) {
                string2 = "unsubscribe clientId is empty";
                object.onFail(string2);
                object = PushLogUtils.LOG;
                ((ObjectLogUtils)object).i(string2);
            }
            return;
        }
        object2 = new PushRepository$2(this, string2, (ITopicListener)object);
        ThreadManager.executeInBackground((Runnable)object2);
    }

    public void updateNewToken(String object) {
        this.putSpValue("push_token", object);
        object = Boolean.TRUE;
        this.putSpValue("push_is_report_detail", object);
        object = Boolean.FALSE;
        this.putSpValue("report_active_success", object);
    }
}

