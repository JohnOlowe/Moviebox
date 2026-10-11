/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.GroupFpInfo;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import com.transsion.sdk.oneid.data.UniqueIdInfo;
import java.io.Serializable;

public class GroupHashInfo
extends OneBaseInfo
implements Serializable {
    public String device_hash;
    public String dids_hash;
    public String env_hash;
    public String fp_hash;
    public String pkg_hash;
    public String rom_hash;
    public String user_hash;
    public String vaid;

    public GroupHashInfo(GroupFpInfo object) {
        String string2;
        this.vaid = string2 = "";
        this.dids_hash = string2;
        this.user_hash = string2;
        this.pkg_hash = string2;
        this.env_hash = string2;
        this.device_hash = string2;
        this.fp_hash = string2;
        this.rom_hash = string2;
        this.vaid = string2 = ((GroupFpInfo)object).vaid;
        this.dids_hash = string2 = b.g(((GroupFpInfo)object).dids.toString());
        this.user_hash = string2 = b.g(((GroupFpInfo)object).user.toString());
        this.pkg_hash = string2 = b.g(((GroupFpInfo)object).pkg.toString());
        this.env_hash = string2 = b.g(((GroupFpInfo)object).env.toString());
        this.device_hash = string2 = b.g(((GroupFpInfo)object).device.toString());
        this.fp_hash = string2 = b.g(((GroupFpInfo)object).fp.toString());
        this.rom_hash = object = b.g(((GroupFpInfo)object).rom.toString());
    }

    public void updateDidsHash(UniqueIdInfo object) {
        this.dids_hash = object = b.g(((OneBaseInfo)object).toString());
    }
}

