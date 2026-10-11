package com.transsion.upgradesdk.manager;

import android.app.Application;
import bw.h;
import bw.i;
import bw.l;
import com.google.gson.Gson;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.bean.c;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import xv.a;
import yv.f;

/* compiled from: source */
public final class g extends Lambda implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68730a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f68731b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(f fVar, int i11) {
        super(1);
        this.f68730a = fVar;
        this.f68731b = i11;
    }

    public final Object invoke(Object obj) {
        List list = (List) obj;
        bw.g.b("UpgradeSdkManager", "requestCdnConfig 请求CDN配置完成:  " + list);
        if (list == null) {
            f fVar = this.f68730a;
            if (fVar.f77563m != null) {
                bw.g.b("UpgradeSdkManager", "requestCdnConfig 加载过期缓存");
                f fVar2 = this.f68730a;
                fVar2.c(fVar2.f77563m);
            } else {
                UpgradeInfoCallback upgradeInfoCallback = fVar.f77556f;
                if (upgradeInfoCallback != null) {
                    upgradeInfoCallback.onRequestFail("CDN_ERROR");
                }
            }
        } else {
            l.c(2, 2, (String) null, "1", (c) null, (Boolean) null, (Boolean) null, Sdk$SDKError.Reason.GZIP_ENCODE_ERROR_VALUE);
            h hVar = i.f64510b;
            Application application = a.f77521a;
            Application application2 = null;
            if (application == null) {
                Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                application = null;
            }
            i a11 = hVar.a(application);
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.h("KV_UPGRADE_CDN_DATA_LAST_REQUEST_TIME", "key");
            MMKV mmkv = a11.f64512a;
            if (mmkv != null) {
                mmkv.t("KV_UPGRADE_CDN_DATA_LAST_REQUEST_TIME", currentTimeMillis);
            }
            f fVar3 = this.f68730a;
            fVar3.f77562l = true;
            if (this.f68731b == 1) {
                fVar3.c(list);
            } else {
                Application application3 = a.f77521a;
                if (application3 != null) {
                    application2 = application3;
                } else {
                    Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                }
                i a12 = hVar.a(application2);
                Gson gson = bw.f.f64507a;
                Intrinsics.h(list, "obj");
                String json = bw.f.f64507a.toJson((Object) list);
                Intrinsics.g(json, "toJson(...)");
                a12.b("KV_UPGRADE_LOCAL_CDN_DATA", json);
            }
        }
        return Unit.f74408a;
    }
}
