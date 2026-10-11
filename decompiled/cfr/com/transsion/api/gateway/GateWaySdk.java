/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.BaseBundle;
import com.transsion.api.gateway.GateWaySdk$a;
import com.transsion.api.gateway.config.WorkMode;
import com.transsion.api.gateway.interceptor.GatewayInterceptor;
import com.transsion.api.gateway.receiver.a;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.ThreadManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;

public class GateWaySdk {
    public static boolean a;
    public static OkHttpClient b;
    public static boolean c;
    public static CopyOnWriteArrayList d;
    public static CopyOnWriteArrayList e;
    public static WorkMode f;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList;
        d = copyOnWriteArrayList = new CopyOnWriteArrayList();
        e = copyOnWriteArrayList = new CopyOnWriteArrayList();
        f = WorkMode.MODE_ONLINE;
    }

    public static void a(Context context) {
        boolean bl = c;
        if (bl) {
            return;
        }
        bl = GateWaySdk.isOkhttpIntegrated();
        if (!bl) {
            return;
        }
        c = bl = true;
        Object object = "android.net.conn.CONNECTIVITY_CHANGE";
        Object object2 = new IntentFilter((String)object);
        object = new a();
        try {
            context.registerReceiver((BroadcastReceiver)object, (IntentFilter)object2);
        }
        catch (Exception exception) {
            object2 = GatewayUtils.L;
            object = new StringBuilder();
            String string2 = "registerReceiver fail, e:";
            ((StringBuilder)object).append(string2);
            String string3 = exception.getMessage();
            ((StringBuilder)object).append(string3);
            string3 = ((StringBuilder)object).toString();
            ((ObjectLogUtils)object2).e(string3);
        }
    }

    public static List getActivateSigHosts() {
        return d;
    }

    public static List getActivateSigPaths() {
        return e;
    }

    public static String getHost() {
        int n8;
        WorkMode workMode = f;
        int n9 = workMode.ordinal();
        String string2 = "apigateway.tmctool.com";
        if (n9 != 0 && n9 != (n8 = 1)) {
            return "";
        }
        return string2;
    }

    public static boolean getIsInited() {
        return a;
    }

    public static OkHttpClient getOkHttpClient() {
        Object object = b;
        if (object == null) {
            object = new OkHttpClient();
            object = ((OkHttpClient)object).newBuilder();
            GatewayInterceptor gatewayInterceptor = new GatewayInterceptor();
            b = object = ((OkHttpClient$Builder)object).addInterceptor(gatewayInterceptor).build();
        }
        return b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getSecret() {
        String string2 = "";
        try {
            Object object = ContextUtils.getContext();
            if (object == null) {
                return string2;
            }
            object = ContextUtils.getContext();
            object = ((Context)object).getPackageManager();
            Object object2 = ContextUtils.getContext();
            object2 = ((Context)object2).getPackageName();
            int n8 = 128;
            object = ((PackageManager)object).getApplicationInfo((String)object2, n8);
            object2 = f;
            int n9 = ((Enum)object2).ordinal();
            if (n9 == 0) {
                object = ((ApplicationInfo)object).metaData;
                object2 = "gateway_secret_test";
                return ((BaseBundle)object).getString((String)object2);
            }
            n8 = 1;
            if (n9 != n8) {
                return string2;
            }
            object = ((ApplicationInfo)object).metaData;
            object2 = "gateway_secret_online";
            return ((BaseBundle)object).getString((String)object2);
        }
        catch (Exception exception) {}
        GatewayUtils.L.e(exception);
        return string2;
    }

    public static WorkMode getWorkMode() {
        return f;
    }

    public static void init(Context context, String string2) {
        ContextUtils.init(context);
        GateWaySdk.a(context);
        f = WorkMode.MODE_ONLINE;
        a = true;
    }

    public static void init(Context arrayList, String string2, WorkMode object) {
        ContextUtils.init((Context)((Object)arrayList));
        GateWaySdk.a((Context)((Object)arrayList));
        f = object;
        object = new GateWaySdk$a((Context)((Object)arrayList), string2);
        ThreadManager.executeInBackground((Runnable)object);
        arrayList = new ArrayList<String>();
        arrayList.add("/gateway/metric/add");
        arrayList.add("/gateway/sdk/v1/config");
        GateWaySdk.setActivateSignConfig(null, arrayList);
        a = true;
    }

    public static boolean isOkhttpIntegrated() {
        try {}
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
        return true;
    }

    public static void setActivateSignConfig(List list2, List list3) {
        int n8;
        int n9;
        if (list2 != null && (n9 = list2.size()) > 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = d;
            copyOnWriteArrayList.addAllAbsent(list2);
        }
        if (list3 != null && (n8 = list3.size()) > 0) {
            list2 = e;
            ((CopyOnWriteArrayList)list2).addAllAbsent(list3);
        }
    }

    public static void setOkHttpClient(OkHttpClient okHttpClient) {
        if (okHttpClient != null) {
            b = okHttpClient;
        }
    }
}

