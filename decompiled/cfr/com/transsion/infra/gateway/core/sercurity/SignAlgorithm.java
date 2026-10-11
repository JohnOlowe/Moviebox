/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.sercurity;

public final class SignAlgorithm
extends Enum {
    private static final /* synthetic */ SignAlgorithm[] $VALUES;
    public static final /* enum */ SignAlgorithm HmacMD5;
    public static final /* enum */ SignAlgorithm HmacSHA1;
    public static final /* enum */ SignAlgorithm HmacSHA256;

    static {
        SignAlgorithm signAlgorithm;
        SignAlgorithm signAlgorithm2;
        SignAlgorithm signAlgorithm3;
        HmacSHA1 = signAlgorithm3 = new SignAlgorithm("HmacSHA1", 0);
        int n8 = 1;
        HmacSHA256 = signAlgorithm2 = new SignAlgorithm("HmacSHA256", n8);
        int n9 = 2;
        HmacMD5 = signAlgorithm = new SignAlgorithm("HmacMD5", n9);
        SignAlgorithm[] signAlgorithmArray = new SignAlgorithm[3];
        signAlgorithmArray[0] = signAlgorithm3;
        signAlgorithmArray[n8] = signAlgorithm2;
        signAlgorithmArray[n9] = signAlgorithm;
        $VALUES = signAlgorithmArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SignAlgorithm() {
        void var2_-1;
        void var1_-1;
    }

    public static SignAlgorithm valueOf(String string2) {
        return Enum.valueOf(SignAlgorithm.class, string2);
    }

    public static SignAlgorithm[] values() {
        return (SignAlgorithm[])$VALUES.clone();
    }
}

