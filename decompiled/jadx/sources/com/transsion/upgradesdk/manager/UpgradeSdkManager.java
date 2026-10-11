package com.transsion.upgradesdk.manager;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bw.g;
import bw.h;
import bw.i;
import bw.l;
import bw.n;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.upgradesdk.bean.c;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import vv.b;
import xv.a;
import yv.d;
import yv.e;
import yv.f;

/* compiled from: source */
public class UpgradeSdkManager {
    private static UpgradeSdkManager INSTANCE;

    /* compiled from: source */
    public static class DialogParams {
        private WeakReference<Activity> activityRef;
        public UpgradeDialogCallback callback;
        public Integer cancelButtonTextColor;
        public Integer confirmButtonTextColor;
        public int dialogStyle = 0;
        public boolean isManualClick;

        public DialogParams(Activity activity, boolean z10, UpgradeDialogCallback upgradeDialogCallback) {
            this.activityRef = new WeakReference<>(activity);
            this.isManualClick = z10;
            this.callback = upgradeDialogCallback;
        }

        public Activity getActivity() {
            WeakReference<Activity> weakReference = this.activityRef;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
    }

    private UpgradeSdkManager() {
    }

    public static synchronized UpgradeSdkManager getInstance() {
        UpgradeSdkManager upgradeSdkManager;
        synchronized (UpgradeSdkManager.class) {
            try {
                if (INSTANCE == null) {
                    INSTANCE = new UpgradeSdkManager();
                }
                upgradeSdkManager = INSTANCE;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        return upgradeSdkManager;
    }

    public void checkUpgradeTask(UpgradeInfoCallback upgradeInfoCallback) {
        f a11 = f.f77549o.a();
        try {
            a11.f77556f = upgradeInfoCallback;
            if (!a11.f77558h) {
                if (upgradeInfoCallback != null) {
                    upgradeInfoCallback.onRequestFail("Not Install Palm Store");
                }
                l.a(2, 7, (String) null, (String) null, 28);
                return;
            }
            l.c(2, 1, (String) null, "3", (c) null, (Boolean) null, (Boolean) null, Sdk$SDKError.Reason.GZIP_ENCODE_ERROR_VALUE);
            List f11 = a11.f();
            if (f11 == null) {
                a11.b(1);
            } else {
                a11.f77562l = true;
                a11.c(f11);
            }
            ((zv.f) zv.f.f77606f.getValue()).a();
        } catch (Exception e11) {
            e11.printStackTrace();
            if (upgradeInfoCallback != null) {
                upgradeInfoCallback.onRequestFail("check error");
            }
        } catch (Error e12) {
            e12.printStackTrace();
            if (upgradeInfoCallback != null) {
                upgradeInfoCallback.onRequestFail("check error");
            }
        }
    }

    public void dismissUpgradeDialog() {
        f.f77549o.a().d();
    }

    public UpgradeDialogCallback getUpgradeSdkCallback(boolean z10) {
        return new e(f.f77549o.a(), z10);
    }

    public void init(Application application, String str, boolean z10) {
        boolean z11;
        d dVar = f.f77549o;
        f a11 = dVar.a();
        boolean z12 = false;
        try {
            AthenaAnalytics.Q(application, "updatesdk", 1044, false, false);
            Application application2 = null;
            if (application != null) {
                if (!TextUtils.isEmpty(str)) {
                    Intrinsics.h(application, "<set-?>");
                    a.f77521a = application;
                    a11.f77554d = z10;
                    b f11 = n.f(application);
                    Intrinsics.h(f11, "<set-?>");
                    a11.f77551a = f11;
                    if (TextUtils.isEmpty(a11.e().f77398a)) {
                        l.a(1, 2, "2", (String) null, 24);
                        return;
                    } else if (!n.d()) {
                        a11.f77558h = false;
                        l.a(1, 2, "3", (String) null, 24);
                        return;
                    } else {
                        h hVar = i.f64510b;
                        Application application3 = a.f77521a;
                        if (application3 == null) {
                            Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                            application3 = null;
                        }
                        i a12 = hVar.a(application3);
                        Intrinsics.h("KV_UPGRADE_LAST_POP", "key");
                        MMKV mmkv = a12.f64512a;
                        if (mmkv != null) {
                            z11 = mmkv.d("KV_UPGRADE_LAST_POP", false);
                        } else {
                            z11 = false;
                        }
                        a11.f77553c = z11;
                        yv.c.f77542d.a().b(application);
                        Application application4 = a.f77521a;
                        if (application4 != null) {
                            application2 = application4;
                        } else {
                            Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                        }
                        i a13 = hVar.a(application2);
                        Intrinsics.h("KV_UPGRADE_IS_FORCE", "key");
                        MMKV mmkv2 = a13.f64512a;
                        if (mmkv2 != null) {
                            z12 = mmkv2.d("KV_UPGRADE_IS_FORCE", false);
                        }
                        a11.f77555e = z12;
                        b e11 = a11.e();
                        Intrinsics.e(str);
                        e11.getClass();
                        Intrinsics.h(str, "<set-?>");
                        e11.f77404g = str;
                        Intrinsics.h("UpgradeSdkManager", "tag");
                        Intrinsics.h("init Finish: " + a11.e(), NotificationCompat.CATEGORY_MESSAGE);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!g.f64508a) {
                            if (currentTimeMillis - g.f64509b >= 5000) {
                                g.f64509b = currentTimeMillis;
                                if (Log.isLoggable("upgradeSdkLog", 3)) {
                                    g.f64508a = true;
                                }
                                boolean z13 = g.f64508a;
                            }
                        }
                        boolean z14 = dVar.a().f77554d;
                        a11.a();
                        return;
                    }
                }
            }
            l.a(1, 2, "1", (String) null, 24);
        } catch (Error | Exception unused) {
        }
    }

    public void showUpgradeDialog(DialogParams dialogParams) {
        String str;
        Bundle arguments;
        aw.i iVar;
        Bundle arguments2;
        com.transsion.upgradesdk.page.f fVar;
        DialogParams dialogParams2 = dialogParams;
        Activity activity = dialogParams.getActivity();
        if (activity != null && !activity.isDestroyed()) {
            f a11 = f.f77549o.a();
            boolean z10 = dialogParams2.isManualClick;
            UpgradeDialogCallback upgradeDialogCallback = dialogParams2.callback;
            int i11 = dialogParams2.dialogStyle;
            Integer num = dialogParams2.cancelButtonTextColor;
            Integer num2 = dialogParams2.confirmButtonTextColor;
            g.b("UpgradeSdkManager", "调用开始显示升级弹窗");
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = "UpgradeSdkManager";
                if (currentTimeMillis - a11.f77564n < 500) {
                    g.b(str2, "升级弹窗阻塞 - 快速点击");
                    return;
                }
                String str3 = str2;
                a11.f77564n = currentTimeMillis;
                if (z10) {
                    str = "1";
                } else {
                    str = "2";
                }
                c cVar = c.DEFAULT;
                l.c(4, 1, (String) null, str, cVar, (Boolean) null, (Boolean) null, 100);
                if (activity.isDestroyed()) {
                    g.b(str3, "升级弹窗阻塞 - 非当前页面显示");
                    l.b(4, 3, "1", str, cVar);
                } else if (!a11.f77558h) {
                    l.b(4, 3, "3", str, cVar);
                } else {
                    a11.f77557g = upgradeDialogCallback;
                    new WeakReference(activity);
                    if (a11.f77552b != null) {
                        if (!a11.f77555e) {
                            if (!a11.f77553c) {
                                l.b(4, 3, "2", str, cVar);
                                g.b(str3, "无新版本，不显示升级弹窗");
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("isManualClick", z10);
                        bundle.putInt("dialogStyle", i11);
                        if (num != null) {
                            bundle.putInt("cancelButtonTextColor", num.intValue());
                        }
                        if (num2 != null) {
                            bundle.putInt("confirmButtonTextColor", num2.intValue());
                        }
                        if (activity instanceof FragmentActivity) {
                            com.transsion.upgradesdk.page.f fVar2 = a11.f77559i;
                            if (fVar2 == null || (arguments2 = fVar2.getArguments()) == null || arguments2.getInt("dialogStyle") != i11 || ((fVar = a11.f77559i) != null && fVar.isVisible())) {
                                com.transsion.upgradesdk.page.f fVar3 = a11.f77559i;
                                if (fVar3 != null) {
                                    fVar3.dismissAllowingStateLoss();
                                }
                                a11.f77559i = null;
                                a11.f77559i = new com.transsion.upgradesdk.page.f();
                                g.b(str3, "创建新的升级弹窗实例，样式: " + i11);
                            }
                            com.transsion.upgradesdk.page.f fVar4 = a11.f77559i;
                            if (fVar4 == null) {
                                return;
                            }
                            if (!fVar4.isVisible()) {
                                g.b(str3, "升级弹窗  -  开始展示升级弹窗");
                                fVar4.setArguments(bundle);
                                FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                                fVar4.Z(supportFragmentManager);
                                l.c(4, 2, (String) null, str, cVar, (Boolean) null, (Boolean) null, 100);
                                return;
                            }
                            g.b(str3, "升级弹窗  -  已展示");
                            l.b(4, 3, "4", str, cVar);
                            return;
                        }
                        aw.i iVar2 = a11.f77560j;
                        if (iVar2 == null || (arguments = iVar2.getArguments()) == null || arguments.getInt("dialogStyle") != i11 || ((iVar = a11.f77560j) != null && iVar.isVisible())) {
                            aw.i iVar3 = a11.f77560j;
                            if (iVar3 != null) {
                                iVar3.dismissAllowingStateLoss();
                            }
                            a11.f77560j = null;
                            a11.f77560j = new aw.i();
                            g.b(str3, "创建新的升级弹窗V4实例，样式: " + i11);
                        }
                        aw.i iVar4 = a11.f77560j;
                        if (iVar4 == null) {
                            return;
                        }
                        if (!iVar4.isVisible()) {
                            g.b(str3, "升级弹窗  -  开始展示升级弹窗");
                            iVar4.setArguments(bundle);
                            iVar4.show(activity.getFragmentManager(), iVar4.getTag());
                            l.c(4, 2, (String) null, str, cVar, (Boolean) null, (Boolean) null, 100);
                            return;
                        }
                        g.b(str3, "升级弹窗  -  已展示");
                        l.b(4, 3, "4", str, cVar);
                    }
                }
            } catch (Exception e11) {
                l.b(4, 3, "5", e11.toString(), c.DEFAULT);
            } catch (Error unused) {
            }
        }
    }
}
