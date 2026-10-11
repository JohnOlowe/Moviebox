/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.api;

import com.transsion.base.infras_config.api.InfraInitApi;
import com.transsion.base.infras_config.model.ConfigInitMobileInfraReq;
import io.reactivex.rxjava3.core.j;

public final class InfraInitApi$DefaultImpls {
    public static /* synthetic */ j initMobileInfra$default(InfraInitApi object, String string2, ConfigInitMobileInfraReq configInitMobileInfraReq, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = "https://i-api.aoneroom.com";
            }
            return object.initMobileInfra(string2, configInitMobileInfraReq);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initMobileInfra");
        throw object;
    }
}

