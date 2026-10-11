/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

import com.transsion.gslb.GslbSdk$GetDomainListener;
import com.transsion.gslb.GslbSdk$GslbInitListener;
import com.transsion.gslb.GslbSdk$InitListener;
import com.transsion.gslb.GslbSdk$ResultListener;

public class ListenerBean {
    public String[] domains;
    public GslbSdk$GetDomainListener gslbDomainListener;
    public GslbSdk$GslbInitListener gslbInitListener;
    public GslbSdk$InitListener initListener;
    public boolean isNewDomainListener;
    public boolean isNewInitListener;
    public GslbSdk$ResultListener resultListener;
    public String url;

    public ListenerBean(String string2, GslbSdk$ResultListener gslbSdk$ResultListener) {
        this.url = string2;
        this.resultListener = gslbSdk$ResultListener;
        this.isNewDomainListener = false;
    }

    public ListenerBean(boolean bl, String string2, GslbSdk$GetDomainListener gslbSdk$GetDomainListener) {
        this.url = string2;
        this.gslbDomainListener = gslbSdk$GetDomainListener;
        this.isNewDomainListener = true;
    }

    public ListenerBean(boolean bl, String[] stringArray, GslbSdk$GslbInitListener gslbSdk$GslbInitListener) {
        this.gslbInitListener = gslbSdk$GslbInitListener;
        this.domains = stringArray;
        this.isNewInitListener = true;
    }

    public ListenerBean(String[] stringArray, GslbSdk$InitListener gslbSdk$InitListener) {
        this.domains = stringArray;
        this.initListener = gslbSdk$InitListener;
        this.isNewInitListener = false;
    }
}

