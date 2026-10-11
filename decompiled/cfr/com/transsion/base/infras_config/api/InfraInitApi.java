/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.api;

import com.transsion.base.infras_config.api.InfraInitApi$Companion;
import com.transsion.base.infras_config.model.ConfigInitMobileInfraReq;
import io.reactivex.rxjava3.core.j;

public interface InfraInitApi {
    public static final InfraInitApi$Companion Companion = InfraInitApi$Companion.$$INSTANCE;
    public static final String INIT_PATH = "/infras-mobile-bff/v1/init";
    public static final String RELEASE_HOST = "https://i-api.aoneroom.com";
    public static final String TEST_HOST = "https://i-api-test.aoneroom.com";

    public j initMobileInfra(String var1, ConfigInitMobileInfraReq var2);
}

