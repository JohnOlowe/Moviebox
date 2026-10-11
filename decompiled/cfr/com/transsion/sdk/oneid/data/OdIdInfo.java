/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import com.transsion.sdk.oneid.data.GroupFpInfo;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import com.transsion.sdk.oneid.data.UniqueIdInfo;
import java.io.Serializable;

public class OdIdInfo
extends OneBaseInfo
implements Serializable {
    public int appid;
    public String oaid;
    public String opid;
    public String tsid;
    public String vaid;

    public OdIdInfo(GroupFpInfo object) {
        String string2;
        this.vaid = string2 = ((GroupFpInfo)object).vaid;
        object = ((GroupFpInfo)object).dids;
        this.tsid = string2 = ((UniqueIdInfo)object).tsid;
        this.oaid = string2 = ((UniqueIdInfo)object).oaid;
        this.opid = object = ((UniqueIdInfo)object).opid;
    }
}

