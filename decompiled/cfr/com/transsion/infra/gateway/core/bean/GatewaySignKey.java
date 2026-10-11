/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.bean;

import com.transsion.infra.gateway.core.sercurity.SignAlgorithm;

public class GatewaySignKey {
    public SignAlgorithm algorithm;
    public String key;
    public int keyVersion;

    public GatewaySignKey(String string2, int n8, SignAlgorithm signAlgorithm) {
        this.key = string2;
        this.keyVersion = n8;
        this.algorithm = signAlgorithm;
    }

    public SignAlgorithm getAlgorithm() {
        return this.algorithm;
    }

    public String getKey() {
        return this.key;
    }

    public int getKeyVersion() {
        return this.keyVersion;
    }

    public void setAlgorithm(SignAlgorithm signAlgorithm) {
        this.algorithm = signAlgorithm;
    }

    public void setKey(String string2) {
        this.key = string2;
    }

    public void setKeyVersion(int n8) {
        this.keyVersion = n8;
    }
}

