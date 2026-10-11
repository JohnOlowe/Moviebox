package com.transsion.upgradesdk.manager;

import android.app.Application;
import bw.g;
import bw.i;
import bw.l;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.bean.UpgradeData;
import com.transsion.upgradesdk.bean.UpgradeInfo;
import com.transsion.upgradesdk.bean.UpgradeStatus;
import com.transsion.upgradesdk.bean.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import xv.a;
import yv.f;

/* compiled from: source */
public final class h extends Lambda implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68732a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(f fVar) {
        super(1);
        this.f68732a = fVar;
    }

    public final Object invoke(Object obj) {
        boolean z10;
        String str;
        UpgradeStatus upgradeStatus = (UpgradeStatus) obj;
        g.b("UpgradeSdkManager", "请求服务端接口  请求成功 - : " + upgradeStatus);
        if (upgradeStatus == null || this.f68732a.f77552b == null) {
            UpgradeInfoCallback upgradeInfoCallback = this.f68732a.f77556f;
            if (upgradeInfoCallback != null) {
                upgradeInfoCallback.onRequestFail("INTERNET_ERROR");
            }
        } else {
            boolean z11 = false;
            String str2 = null;
            if (upgradeStatus.getCode() == 0) {
                f fVar = this.f68732a;
                Integer data = upgradeStatus.getData();
                if (data != null && data.intValue() == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                fVar.f77553c = z10;
                f fVar2 = this.f68732a;
                if (fVar2.f77553c) {
                    UpgradeData upgradeData = fVar2.f77552b;
                    Intrinsics.e(upgradeData);
                    if (upgradeData.isForceUpdate()) {
                        g.b("UpgradeSdkManager", "请求服务端接口 请求成功- 标记当前强更弹窗");
                        this.f68732a.f77555e = true;
                        bw.h hVar = i.f64510b;
                        Application application = a.f77521a;
                        if (application == null) {
                            Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                            application = null;
                        }
                        i a11 = hVar.a(application);
                        Intrinsics.h("KV_UPGRADE_IS_FORCE", "key");
                        MMKV mmkv = a11.f64512a;
                        if (mmkv != null) {
                            mmkv.x("KV_UPGRADE_IS_FORCE", true);
                        }
                    }
                }
                bw.h hVar2 = i.f64510b;
                Application application2 = a.f77521a;
                if (application2 == null) {
                    Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                    application2 = null;
                }
                i a12 = hVar2.a(application2);
                boolean z12 = this.f68732a.f77553c;
                Intrinsics.h("KV_UPGRADE_LAST_POP", "key");
                MMKV mmkv2 = a12.f64512a;
                if (mmkv2 != null) {
                    mmkv2.x("KV_UPGRADE_LAST_POP", z12);
                }
                this.f68732a.f77561k = System.currentTimeMillis();
                Application application3 = a.f77521a;
                if (application3 == null) {
                    Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                    application3 = null;
                }
                i a13 = hVar2.a(application3);
                long j11 = this.f68732a.f77561k;
                Intrinsics.h("KV_UPGRADE_LAST_REQUEST_SERVER", "key");
                MMKV mmkv3 = a13.f64512a;
                if (mmkv3 != null) {
                    mmkv3.t("KV_UPGRADE_LAST_REQUEST_SERVER", j11);
                }
                f fVar3 = this.f68732a;
                if (fVar3.f77553c) {
                    UpgradeData upgradeData2 = fVar3.f77552b;
                    Intrinsics.e(upgradeData2);
                    if (wv.a.a(upgradeData2)) {
                        z11 = true;
                    }
                }
                Integer data2 = upgradeStatus.getData();
                if (data2 != null) {
                    str = data2.toString();
                } else {
                    str = null;
                }
                UpgradeData upgradeData3 = this.f68732a.f77552b;
                Intrinsics.e(upgradeData3);
                l.c(2, 2, str, "2", (c) null, Boolean.valueOf(upgradeData3.isForceUpdate()), Boolean.valueOf(z11), 16);
                g.b("UpgradeSdkManager", "请求服务端接口 请求成功- 是否有新版本： " + this.f68732a.f77553c + "  是否弹窗： " + z11);
                f fVar4 = this.f68732a;
                UpgradeInfoCallback upgradeInfoCallback2 = fVar4.f77556f;
                if (upgradeInfoCallback2 != null) {
                    boolean z13 = fVar4.f77553c;
                    boolean z14 = fVar4.f77555e;
                    UpgradeData upgradeData4 = fVar4.f77552b;
                    if (upgradeData4 != null) {
                        str2 = upgradeData4.getPkgVersionName();
                    }
                    upgradeInfoCallback2.onRequestSuccess(new UpgradeInfo(z13, z11, z14, str2));
                }
            } else {
                UpgradeInfoCallback upgradeInfoCallback3 = this.f68732a.f77556f;
                if (upgradeInfoCallback3 != null) {
                    upgradeInfoCallback3.onRequestSuccess(new UpgradeInfo(false, false, false, (String) null));
                }
            }
        }
        return Unit.f74408a;
    }
}
