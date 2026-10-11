package com.transsion.push.config;

import android.text.TextUtils;
import android.util.Base64;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.f;
import com.transsion.crypto.TCrypterSdk;
import com.transsion.gslb.GslbSdk;
import com.transsion.json.b;
import com.transsion.push.IClientIdListener;
import com.transsion.push.ITopicListener;
import com.transsion.push.PushConstants;
import com.transsion.push.PushManager;
import com.transsion.push.bean.ConfigInfo;
import com.transsion.push.bean.SelfDestroyInfo;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.FirebaseUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.v;
import com.transsion.push.utils.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: source */
public final class PushRepository implements IDataSource {

    /* renamed from: e  reason: collision with root package name */
    private static PushRepository f2001e = null;

    /* renamed from: f  reason: collision with root package name */
    private static long f2002f = -1;

    /* renamed from: g  reason: collision with root package name */
    private static long f2003g = -1;

    /* renamed from: a  reason: collision with root package name */
    private f f2004a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public a f2005b;

    /* renamed from: c  reason: collision with root package name */
    private ConfigInfo.Config f2006c;

    /* renamed from: d  reason: collision with root package name */
    private String f2007d;

    /* compiled from: source */
    class a implements FirebaseUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IClientIdListener f59680a;

        a(IClientIdListener iClientIdListener) {
            this.f59680a = iClientIdListener;
        }

        public void onFail() {
            IClientIdListener iClientIdListener = this.f59680a;
            if (iClientIdListener != null) {
                iClientIdListener.onFail("get token fail");
            }
        }

        public void onSuccess() {
            PushRepository.this.d(this.f59680a);
        }
    }

    private PushRepository() {
        try {
            this.f2004a = f.e(PushConstants.SP_FILENAME);
        } catch (Exception unused) {
        }
        this.f2005b = new a();
    }

    private void c() {
        int intValue = ((Integer) getSpValue(PushConstants.SP_KEY_RETRY_COUNT, 0)).intValue();
        int c11 = v.c();
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        objectLogUtils.g("Reporting Failure, Retry Reporting,retryCount：" + intValue + ", max retryCount：" + c11);
        if (intValue >= c11) {
            PushLogUtils.LOG.g("More than the maximum number of retries");
            saveReportTime(System.currentTimeMillis() + v.b());
            putSpValue(PushConstants.SP_KEY_RETRY_COUNT, 0);
            return;
        }
        putSpValue(PushConstants.SP_KEY_RETRY_COUNT, Integer.valueOf(intValue + 1));
        saveReportTime(System.currentTimeMillis() + v.d());
    }

    /* access modifiers changed from: private */
    public void d(final IClientIdListener iClientIdListener) {
        if (this.f2005b == null) {
            if (iClientIdListener != null) {
                iClientIdListener.onFail("mRemoteDataSource is null");
            }
            PushLogUtils.LOG.z("mRemoteDataSource is null");
            return;
        }
        ThreadManager.executeInBackground(new Runnable() {
            public void run() {
                ConfigInfo.Whitelist whitelist;
                ConfigInfo.Config config;
                ConfigInfo f11 = PushRepository.this.f2005b.f();
                if (f11 == null) {
                    IClientIdListener iClientIdListener = iClientIdListener;
                    if (iClientIdListener != null) {
                        iClientIdListener.onFail("get client id fail");
                    }
                    PushLogUtils.LOG.g("get client id fail");
                    return;
                }
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.g("get config response data: " + f11.toString());
                PushRepository.this.putSpValue(PushConstants.SP_KEY_IS_NEXT_WITH_APP, Boolean.valueOf(f11.nextWithApp));
                PushRepository.this.putSpValue(PushConstants.SP_KEY_IS_REPORT_DETAIL, Boolean.valueOf(f11.nextWithDetail));
                PushRepository.this.putSpValue(PushConstants.SP_KEY_CLIENT_ID, f11.clientId);
                z.f(f11.destroyAppIds, f11.syncInfoInterval);
                if (f11.configRefresh && (config = f11.config) != null && config.version > 0) {
                    PushRepository.this.saveConfig(config);
                    PushRepository.this.putSpValue(PushConstants.SP_KEY_SELF_DESTROYING, Integer.valueOf(f11.config.destroy));
                }
                if (f11.whitelistRefresh && (whitelist = f11.whitelist) != null && whitelist.version > 0) {
                    PushRepository.this.saveWhiteList(whitelist);
                }
                IClientIdListener iClientIdListener2 = iClientIdListener;
                if (iClientIdListener2 != null) {
                    iClientIdListener2.onSuccess(f11.clientId);
                }
            }
        });
    }

    public static synchronized PushRepository getInstance() {
        PushRepository pushRepository;
        synchronized (PushRepository.class) {
            try {
                if (f2001e == null) {
                    f2001e = new PushRepository();
                }
                pushRepository = f2001e;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        return pushRepository;
    }

    public void getClientId(IClientIdListener iClientIdListener) {
        PushLogUtils.LOG.g("get client id");
        String str = (String) getSpValue(PushConstants.SP_KEY_CLIENT_ID, "");
        if (!TextUtils.isEmpty(str) && iClientIdListener != null) {
            iClientIdListener.onSuccess(str);
        } else if (TextUtils.isEmpty((CharSequence) getSpValue(PushConstants.SP_KEY_FCM_TOKEN, ""))) {
            FirebaseUtils.d(new a(iClientIdListener));
        } else {
            d(iClientIdListener);
        }
    }

    public ConfigInfo.Config getConfig() {
        ConfigInfo.Config config = this.f2006c;
        if (config != null) {
            return config;
        }
        f fVar = this.f2004a;
        if (fVar == null) {
            return null;
        }
        String j11 = fVar.j(PushConstants.SP_KEY_CONFIG, (String) null);
        if (TextUtils.isEmpty(j11)) {
            return null;
        }
        try {
            return (ConfigInfo.Config) b.a(new String(Base64.decode(j11, 0)), ConfigInfo.Config.class);
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("get config fail, e:" + e11.getMessage());
            return null;
        }
    }

    public long getLastTpmsReportTime() {
        long currentTimeMillis = System.currentTimeMillis() - 1;
        long j11 = f2003g;
        if (j11 > 0) {
            return j11;
        }
        f fVar = this.f2004a;
        if (fVar == null) {
            return currentTimeMillis;
        }
        f2003g = fVar.h(PushConstants.SP_KEY_REPORT_TPMS_TIME, 0);
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        objectLogUtils.g("sLocalTpmsReportTime" + f2003g);
        if (f2003g <= 0) {
            this.f2004a.o(PushConstants.SP_KEY_REPORT_TPMS_TIME, currentTimeMillis);
            f2003g = currentTimeMillis;
        }
        return f2003g;
    }

    public long getReportTime() {
        long currentTimeMillis = System.currentTimeMillis() - 1;
        long j11 = f2002f;
        if (j11 > 0) {
            return j11;
        }
        f fVar = this.f2004a;
        if (fVar == null) {
            return currentTimeMillis;
        }
        long h11 = fVar.h(PushConstants.SP_KEY_REPORT_ACTIVE_TIME, 0);
        f2002f = h11;
        if (h11 <= 0) {
            this.f2004a.o(PushConstants.SP_KEY_REPORT_ACTIVE_TIME, currentTimeMillis);
            f2002f = currentTimeMillis;
        }
        return f2002f;
    }

    public <T> T getSpValue(String str, T t11) {
        f fVar = this.f2004a;
        if (fVar == null) {
            return t11;
        }
        try {
            if (t11 instanceof String) {
                return fVar.j(str, (String) t11);
            }
            if (t11 instanceof Boolean) {
                return Boolean.valueOf(fVar.c(str, ((Boolean) t11).booleanValue()));
            }
            if (t11 instanceof Integer) {
                return Integer.valueOf(fVar.f(str, ((Integer) t11).intValue()));
            }
            if (t11 instanceof Long) {
                return Long.valueOf(fVar.h(str, ((Long) t11).longValue()));
            }
            if (t11 instanceof Float) {
                return Float.valueOf(fVar.d(str, ((Float) t11).floatValue()));
            }
            if (t11 instanceof Set) {
                return fVar.k(str, new HashSet());
            }
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("Type of " + t11.getClass().getSimpleName() + " is not supported.");
            return t11;
        } catch (ClassCastException e11) {
            ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
            objectLogUtils2.i("Type of default value is not match with value stored." + System.lineSeparator() + e11.getMessage());
            return t11;
        }
    }

    public ConfigInfo.Whitelist getWhiteList() {
        Class<ConfigInfo.Whitelist> cls = ConfigInfo.Whitelist.class;
        if (!TextUtils.isEmpty(this.f2007d)) {
            try {
                return (ConfigInfo.Whitelist) b.a(this.f2007d, cls);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        try {
            String a11 = TCrypterSdk.a(qk.a.a(), PushConstants.SP_KEY_WHITE_LIST);
            if (TextUtils.isEmpty(a11)) {
                return null;
            }
            this.f2007d = a11;
            return (ConfigInfo.Whitelist) b.a(a11, cls);
        } catch (Exception e12) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("get white list fail, e:" + e12.getMessage());
            return null;
        }
    }

    public boolean isReported() {
        f fVar = this.f2004a;
        if (fVar == null) {
            return false;
        }
        try {
            return fVar.b(PushConstants.SP_KEY_REPORT_ACTIVE_SUCCESS);
        } catch (Exception unused) {
            return false;
        }
    }

    public void putSpValue(String str, Object obj) {
        f fVar = this.f2004a;
        if (fVar != null) {
            try {
                if (obj instanceof String) {
                    fVar.p(str, (String) obj);
                } else if (obj instanceof Boolean) {
                    fVar.l(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    fVar.n(str, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    fVar.o(str, ((Long) obj).longValue());
                } else if (obj instanceof Float) {
                    fVar.m(str, ((Float) obj).floatValue());
                } else if (obj instanceof Set) {
                    fVar.q(str, (Set) obj);
                }
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.i("put sp, Type of default value is not match with value stored." + System.lineSeparator() + e11.getMessage());
            }
        }
    }

    public void removeSpValue(String str) {
        try {
            f fVar = this.f2004a;
            if (fVar != null) {
                fVar.r(str);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void saveConfig(ConfigInfo.Config config) {
        f fVar;
        if (config != null && (fVar = this.f2004a) != null) {
            try {
                this.f2006c = config;
                fVar.p(PushConstants.SP_KEY_CONFIG, new String(Base64.encode(b.b(config).getBytes(), 0)));
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.i("save config fail, e:" + e11.getMessage());
            }
        }
    }

    public void saveReportTime(long j11) {
        if (this.f2004a != null) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("Update reporting time，reportTime:" + j11);
            f2002f = j11;
            this.f2004a.o(PushConstants.SP_KEY_REPORT_ACTIVE_TIME, j11);
        }
    }

    public void saveTpmsReportTime(long j11) {
        if (this.f2004a != null) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("Update reporting time，reportTime:" + j11);
            f2003g = j11;
            this.f2004a.o(PushConstants.SP_KEY_REPORT_TPMS_TIME, j11);
        }
    }

    public void saveWhiteList(ConfigInfo.Whitelist whitelist) {
        List<ConfigInfo.Apps> list;
        if (whitelist != null && (list = whitelist.apps) != null && list.size() != 0) {
            try {
                if (TextUtils.isEmpty(this.f2007d)) {
                    this.f2007d = b.b(whitelist);
                    TCrypterSdk.c(qk.a.a(), PushConstants.SP_KEY_WHITE_LIST, this.f2007d);
                    return;
                }
                List<ConfigInfo.Apps> list2 = ((ConfigInfo.Whitelist) b.a(this.f2007d, ConfigInfo.Whitelist.class)).apps;
                for (ConfigInfo.Apps next : whitelist.apps) {
                    if (!list2.contains(next)) {
                        list2.add(next);
                    }
                }
                ConfigInfo.Whitelist whitelist2 = new ConfigInfo.Whitelist();
                whitelist2.version = whitelist.version;
                whitelist2.apps = new ArrayList(list2);
                this.f2007d = b.b(whitelist2);
                TCrypterSdk.c(qk.a.a(), PushConstants.SP_KEY_WHITE_LIST, this.f2007d);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void subscribeToTopic(final String str, final ITopicListener iTopicListener) {
        if (TextUtils.isEmpty(str)) {
            if (iTopicListener != null) {
                iTopicListener.onFail("subscribe topic is empty");
                PushLogUtils.LOG.i("subscribe topic is empty");
            }
        } else if (!TextUtils.isEmpty((CharSequence) getInstance().getSpValue(PushConstants.SP_KEY_CLIENT_ID, ""))) {
            ThreadManager.executeInBackground(new Runnable() {

                /* renamed from: com.transsion.push.config.PushRepository$1$a */
                /* compiled from: source */
                class a implements ITopicListener {

                    /* renamed from: a  reason: collision with root package name */
                    final /* synthetic */ HashSet f59677a;

                    a(HashSet hashSet) {
                        this.f59677a = hashSet;
                    }

                    public void onFail(String str) {
                        ITopicListener iTopicListener = iTopicListener;
                        if (iTopicListener != null) {
                            iTopicListener.onFail(str);
                        }
                    }

                    public void onSuccess() {
                        if (str.contains(",")) {
                            for (String add : str.split(",")) {
                                this.f59677a.add(add);
                            }
                        } else {
                            this.f59677a.add(str);
                        }
                        PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_SUBSCRIBE_TOPICS, this.f59677a);
                        ITopicListener iTopicListener = iTopicListener;
                        if (iTopicListener != null) {
                            iTopicListener.onSuccess();
                        }
                    }
                }

                public void run() {
                    HashSet hashSet = (HashSet) PushRepository.this.getSpValue(PushConstants.SP_KEY_SUBSCRIBE_TOPICS, new HashSet());
                    if (hashSet.contains(str)) {
                        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                        objectLogUtils.g("subscribe topic, " + str + " has been subscribed");
                        ITopicListener iTopicListener = iTopicListener;
                        if (iTopicListener != null) {
                            iTopicListener.onSuccess();
                            return;
                        }
                        return;
                    }
                    PushRepository.this.f2005b.g(str, PushConstants.TOPIC_SUBSCRIBE, new a(hashSet));
                }
            });
        } else if (iTopicListener != null) {
            iTopicListener.onFail("subscribe clientId is empty");
            PushLogUtils.LOG.i("subscribe clientId is empty");
        }
    }

    public void syncActive() {
        ConfigInfo.Whitelist whitelist;
        ConfigInfo.Config config;
        if (TextUtils.isEmpty((CharSequence) getSpValue(PushConstants.SP_KEY_FCM_TOKEN, ""))) {
            PushLogUtils.LOG.z("Token is empty");
        } else if (this.f2005b == null) {
            PushLogUtils.LOG.z("mRemoteDataSource is null");
        } else {
            if (!PushManager.getInstance().getDebug() && !PushManager.getInstance().getTestEnv() && !GslbSdk.isInitSuccess(PushConstants.BASE_RELEASE_URL_V2)) {
                GslbSdk.getDomain(PushConstants.BASE_RELEASE_URL_V2, true);
            }
            ConfigInfo f11 = this.f2005b.f();
            if (f11 == null) {
                PushLogUtils.LOG.g("syncActive onFail");
                if (!TextUtils.isEmpty((CharSequence) getSpValue(PushConstants.SP_KEY_CLIENT_ID, ""))) {
                    c();
                    return;
                }
                return;
            }
            putSpValue(PushConstants.SP_KEY_RETRY_COUNT, 0);
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("get config response data: " + f11.toString());
            putSpValue(PushConstants.SP_KEY_IS_NEXT_WITH_APP, Boolean.valueOf(f11.nextWithApp));
            putSpValue(PushConstants.SP_KEY_IS_REPORT_DETAIL, Boolean.valueOf(f11.nextWithDetail));
            putSpValue(PushConstants.SP_KEY_CLIENT_ID, f11.clientId);
            putSpValue(PushConstants.SP_KEY_START_POINT_REPORT, Boolean.valueOf(f11.startPointReport));
            z.f(f11.destroyAppIds, f11.syncInfoInterval);
            PushUtils.w();
            if (f11.configRefresh && (config = f11.config) != null && config.version > 0) {
                saveConfig(config);
                putSpValue(PushConstants.SP_KEY_SELF_DESTROYING, Integer.valueOf(f11.config.destroy));
            }
            if (f11.whitelistRefresh && (whitelist = f11.whitelist) != null && whitelist.version > 0) {
                saveWhiteList(whitelist);
            }
            saveReportTime(System.currentTimeMillis() + v.b());
            putSpValue(PushConstants.SP_KEY_REPORT_ACTIVE_SUCCESS, Boolean.TRUE);
        }
    }

    public void syncSelfDestroying() {
        if (this.f2005b == null) {
            PushLogUtils.LOG.z("mRemoteDataSource is null");
        } else if (PushManager.getInstance().getDebug() || PushManager.getInstance().getTestEnv() || GslbSdk.isInitSuccess(PushConstants.BASE_RELEASE_URL_V2)) {
            Tracker.getInstance().trackReport();
            SelfDestroyInfo e11 = this.f2005b.e();
            if (e11 == null) {
                PushLogUtils.LOG.i("sync self-destroying fail");
                putSpValue(PushConstants.SP_KEY_SELF_DESTROYING_TIME, Long.valueOf(System.currentTimeMillis() + v.e()));
                return;
            }
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("get self-destroying response data: " + e11.toString());
            putSpValue(PushConstants.SP_KEY_SELF_DESTROYING, Integer.valueOf(e11.destroy));
            putSpValue(PushConstants.SP_KEY_SELF_DESTROYING_INTERVAL, Integer.valueOf(e11.interval));
            putSpValue(PushConstants.SP_KEY_SELF_DESTROYING_TIME, Long.valueOf(System.currentTimeMillis() + v.e()));
        } else {
            PushLogUtils.LOG.z("gslb not inited");
        }
    }

    public void unsubscribeFromTopic(final String str, final ITopicListener iTopicListener) {
        if (TextUtils.isEmpty(str)) {
            if (iTopicListener != null) {
                iTopicListener.onFail("unsubscribe topic is empty");
                PushLogUtils.LOG.i("unsubscribe topic is empty");
            }
        } else if (!TextUtils.isEmpty((CharSequence) getInstance().getSpValue(PushConstants.SP_KEY_CLIENT_ID, ""))) {
            ThreadManager.executeInBackground(new Runnable() {

                /* renamed from: com.transsion.push.config.PushRepository$2$a */
                /* compiled from: source */
                class a implements ITopicListener {
                    a() {
                    }

                    public void onFail(String str) {
                        ITopicListener iTopicListener = iTopicListener;
                        if (iTopicListener != null) {
                            iTopicListener.onFail(str);
                        }
                    }

                    public void onSuccess() {
                        HashSet hashSet = (HashSet) PushRepository.this.getSpValue(PushConstants.SP_KEY_SUBSCRIBE_TOPICS, new HashSet());
                        if (str.equals(PushConstants.SP_KEY_APP_TOPIC_UNSUBSCRIBE_ALL)) {
                            hashSet.clear();
                        } else if (str.contains(",")) {
                            for (String remove : str.split(",")) {
                                hashSet.remove(remove);
                            }
                        } else {
                            hashSet.remove(str);
                        }
                        PushRepository.this.putSpValue(PushConstants.SP_KEY_SUBSCRIBE_TOPICS, hashSet);
                        ITopicListener iTopicListener = iTopicListener;
                        if (iTopicListener != null) {
                            iTopicListener.onSuccess();
                        }
                    }
                }

                public void run() {
                    PushRepository.this.f2005b.g(str, PushConstants.TOPIC_UNSUBSCRIBE, new a());
                }
            });
        } else if (iTopicListener != null) {
            iTopicListener.onFail("unsubscribe clientId is empty");
            PushLogUtils.LOG.i("unsubscribe clientId is empty");
        }
    }

    public void updateNewToken(String str) {
        putSpValue(PushConstants.SP_KEY_FCM_TOKEN, str);
        putSpValue(PushConstants.SP_KEY_IS_REPORT_DETAIL, Boolean.TRUE);
        putSpValue(PushConstants.SP_KEY_REPORT_ACTIVE_SUCCESS, Boolean.FALSE);
    }
}
