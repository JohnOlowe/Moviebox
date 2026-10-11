/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import java.io.Serializable;

public class IdChangeInfo
implements Serializable {
    public String id_type;
    public String new_id;
    public String pre_id;

    public IdChangeInfo(String string2, String string3, String string4) {
        this.id_type = string2;
        this.pre_id = string3;
        this.new_id = string4;
    }
}

