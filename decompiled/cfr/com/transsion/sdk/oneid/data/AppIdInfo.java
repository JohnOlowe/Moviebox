/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;

public class AppIdInfo
extends OneBaseInfo
implements Serializable {
    public long lastRequestTime;
    public String msg;
    public String odid;
    public long retryRequestDelay;
    public int retryTimes;
    public long waitTime;
}

