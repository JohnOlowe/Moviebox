/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.sercurity;

import com.transsion.infra.gateway.core.sercurity.HttpSigner;
import java.util.Comparator;
import java.util.Map;

class HttpSigner$1
implements Comparator {
    final /* synthetic */ HttpSigner this$0;

    HttpSigner$1(HttpSigner httpSigner) {
        this.this$0 = httpSigner;
    }

    public int compare(Map.Entry object, Map.Entry object2) {
        object = (String)object.getKey();
        object2 = (String)object2.getKey();
        return ((String)object).compareTo((String)object2);
    }
}

