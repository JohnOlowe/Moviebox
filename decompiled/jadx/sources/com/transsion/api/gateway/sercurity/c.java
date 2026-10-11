package com.transsion.api.gateway.sercurity;

import com.cloud.tmc.kernel.utils.UrlUtils;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: source */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final a f1578a;

    public c(a aVar) {
        this.f1578a = aVar;
    }

    public final String a(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(UrlUtils.AND_MARK)) {
            int indexOf = str2.indexOf(UrlUtils.EQUAL_MARK);
            try {
                hashMap.put(URLDecoder.decode(str2.substring(0, indexOf), "UTF-8"), URLDecoder.decode(str2.substring(indexOf + 1), "UTF-8"));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        try {
            ArrayList arrayList = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList, new b(this));
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!"".equals(entry.getKey())) {
                    sb2.append((String) entry.getKey());
                    sb2.append(UrlUtils.EQUAL_MARK);
                    sb2.append((String) entry.getValue());
                    sb2.append(UrlUtils.AND_MARK);
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
