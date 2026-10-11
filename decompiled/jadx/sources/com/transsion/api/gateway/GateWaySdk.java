package com.transsion.api.gateway;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import com.transsion.api.gateway.config.WorkMode;
import com.transsion.api.gateway.interceptor.GatewayInterceptor;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.api.gateway.utils.ThreadManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.OkHttpClient;

/* compiled from: source */
public class GateWaySdk {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1535a;

    /* renamed from: b  reason: collision with root package name */
    public static OkHttpClient f1536b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1537c;

    /* renamed from: d  reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f1538d = new CopyOnWriteArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f1539e = new CopyOnWriteArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    public static WorkMode f1540f = WorkMode.MODE_ONLINE;

    /* compiled from: source */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f1541a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f1542b;

        public a(Context context, String str) {
            this.f1541a = context;
            this.f1542b = str;
        }

        public void run() {
            SafeStringUtils.getInstance(this.f1541a).saveString(SafeStringUtils.SP_APPID, this.f1542b);
        }
    }

    public static void a(Context context) {
        if (!f1537c && isOkhttpIntegrated()) {
            f1537c = true;
            try {
                context.registerReceiver(new com.transsion.api.gateway.receiver.a(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils = GatewayUtils.L;
                objectLogUtils.e("registerReceiver fail, e:" + e11.getMessage());
            }
        }
    }

    public static List<String> getActivateSigHosts() {
        return f1538d;
    }

    public static List<String> getActivateSigPaths() {
        return f1539e;
    }

    public static String getHost() {
        int ordinal = f1540f.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return "apigateway.tmctool.com";
        }
        return "";
    }

    public static boolean getIsInited() {
        return f1535a;
    }

    public static OkHttpClient getOkHttpClient() {
        if (f1536b == null) {
            f1536b = new OkHttpClient().newBuilder().addInterceptor(new GatewayInterceptor()).build();
        }
        return f1536b;
    }

    public static String getSecret() {
        try {
            if (ContextUtils.getContext() == null) {
                return "";
            }
            ApplicationInfo applicationInfo = ContextUtils.getContext().getPackageManager().getApplicationInfo(ContextUtils.getContext().getPackageName(), 128);
            int ordinal = f1540f.ordinal();
            if (ordinal == 0) {
                return applicationInfo.metaData.getString("gateway_secret_test");
            }
            if (ordinal != 1) {
                return "";
            }
            return applicationInfo.metaData.getString("gateway_secret_online");
        } catch (Exception e11) {
            GatewayUtils.L.e(e11);
            return "";
        }
    }

    public static WorkMode getWorkMode() {
        return f1540f;
    }

    public static void init(Context context, String str, WorkMode workMode) {
        ContextUtils.init(context);
        a(context);
        f1540f = workMode;
        ThreadManager.executeInBackground(new a(context, str));
        ArrayList arrayList = new ArrayList();
        arrayList.add("/gateway/metric/add");
        arrayList.add("/gateway/sdk/v1/config");
        setActivateSignConfig((List<String>) null, arrayList);
        f1535a = true;
    }

    public static boolean isOkhttpIntegrated() {
        try {
            OkHttpClient.Companion companion = OkHttpClient.Companion;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static void setActivateSignConfig(List<String> list, List<String> list2) {
        if (list != null && list.size() > 0) {
            f1538d.addAllAbsent(list);
        }
        if (list2 != null && list2.size() > 0) {
            f1539e.addAllAbsent(list2);
        }
    }

    public static void setOkHttpClient(OkHttpClient okHttpClient) {
        if (okHttpClient != null) {
            f1536b = okHttpClient;
        }
    }

    public static void init(Context context, String str) {
        ContextUtils.init(context);
        a(context);
        f1540f = WorkMode.MODE_ONLINE;
        f1535a = true;
    }
}
