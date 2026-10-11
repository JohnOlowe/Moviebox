package com.transsion.gslb;

import com.transsion.gslb.GslbSdk;

/* compiled from: source */
public class ListenerBean {
    public String[] domains;
    public GslbSdk.GetDomainListener gslbDomainListener;
    public GslbSdk.GslbInitListener gslbInitListener;
    public GslbSdk.InitListener initListener;
    public boolean isNewDomainListener;
    public boolean isNewInitListener;
    public GslbSdk.ResultListener resultListener;
    public String url;

    public ListenerBean(String[] strArr, GslbSdk.InitListener initListener2) {
        this.domains = strArr;
        this.initListener = initListener2;
        this.isNewInitListener = false;
    }

    public ListenerBean(String str, GslbSdk.ResultListener resultListener2) {
        this.url = str;
        this.resultListener = resultListener2;
        this.isNewDomainListener = false;
    }

    public ListenerBean(boolean z10, String[] strArr, GslbSdk.GslbInitListener gslbInitListener2) {
        this.gslbInitListener = gslbInitListener2;
        this.domains = strArr;
        this.isNewInitListener = true;
    }

    public ListenerBean(boolean z10, String str, GslbSdk.GetDomainListener getDomainListener) {
        this.url = str;
        this.gslbDomainListener = getDomainListener;
        this.isNewDomainListener = true;
    }
}
