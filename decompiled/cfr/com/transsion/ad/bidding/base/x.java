/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.ps.installed.AppInstallManager;
import kotlin.jvm.internal.Intrinsics;

public abstract class x
extends TAdditionalListener {
    public void onAdActivate(AdditionalInfo object) {
        Intrinsics.h(object, "additionalInfo");
        super.onAdActivate((AdditionalInfo)object);
        AppInstallManager appInstallManager = AppInstallManager.a;
        Object object2 = ((AdditionalInfo)object).getPackageName();
        if (object2 == null) {
            object2 = "ew\u6ca1\u6709\u4f20\u9012\u8fc7\u6765\u5305\u540d";
        }
        object2 = appInstallManager.a((String)object2);
        Double d9 = ((AdditionalInfo)object).getEcpm();
        ((AppInstalledBean)object2).setECPM(d9);
        ((AppInstalledBean)object2).setSource("EW");
        object = ((AdditionalInfo)object).getImageUrl();
        ((AppInstalledBean)object2).setHorizontalImageUrl((String)object);
        object = Utils.a();
        Intrinsics.g(object, "getApp(...)");
        appInstallManager.e((Context)object, (AppInstalledBean)object2);
    }
}

