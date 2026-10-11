/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway;

import android.content.Context;
import android.text.TextUtils;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.bean.GatewayResponse;
import com.transsion.api.gateway.bean.TimeBean;
import com.transsion.api.gateway.dns.a;
import com.transsion.api.gateway.sercurity.c;
import com.transsion.api.gateway.sercurity.d;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.EncoderUtil;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.json.b;
import java.net.URI;
import java.net.URISyntaxException;

public class GatewaySignManager {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String doSign(String string2, String string3, String string4, String string5, String string6) {
        long l8;
        String string7;
        Object object;
        Object object2;
        Object object3;
        long l9;
        long l10;
        block19: {
            CharSequence charSequence;
            Object object4;
            Object object5;
            long l11;
            String string8;
            block18: {
                l10 = System.currentTimeMillis();
                long l12 = SafeStringUtils.getInstance(ContextUtils.getContext()).getLong("time_offset");
                l9 = System.currentTimeMillis() + l12;
                object3 = GateWaySdk.getSecret();
                object2 = new com.transsion.api.gateway.sercurity.a((String)object3);
                object = new c((com.transsion.api.gateway.sercurity.a)object2);
                object2 = new StringBuilder();
                int n8 = TextUtils.isEmpty(string6);
                string7 = "";
                if (n8 == 0) {
                    block17: {
                        block16: {
                            CharSequence charSequence2;
                            long l13;
                            object3 = GatewayUtils.L;
                            string8 = "request body is not null";
                            ((ObjectLogUtils)object3).d(string8);
                            try {
                                n8 = string6.length();
                            }
                            catch (Exception exception) {
                                l11 = 0L;
                                break block16;
                            }
                            l11 = n8;
                            try {
                                l13 = System.currentTimeMillis();
                                n8 = string6.length();
                                int n9 = 102400;
                                if (n8 > n9) {
                                    n8 = 0;
                                    object3 = null;
                                    charSequence2 = string6;
                                    object3 = string6.substring(0, n9);
                                    object3 = EncoderUtil.md5((String)object3);
                                } else {
                                    charSequence2 = string6;
                                    object3 = EncoderUtil.md5(string6);
                                }
                                object5 = object3;
                            }
                            catch (Exception exception) {
                                break block16;
                            }
                            try {
                                object3 = GatewayUtils.L;
                                charSequence2 = new StringBuilder();
                                object4 = "md5 duration";
                                ((StringBuilder)charSequence2).append((String)object4);
                                l8 = System.currentTimeMillis() - l13;
                            }
                            catch (Exception exception) {
                                break block17;
                            }
                            {
                                ((StringBuilder)charSequence2).append(l8);
                                object4 = ((StringBuilder)charSequence2).toString();
                                ((ObjectLogUtils)object3).d(object4);
                                break block18;
                            }
                        }
                        object5 = string7;
                    }
                    object4 = GatewayUtils.L;
                    charSequence = new StringBuilder();
                    String string9 = "generateContent exception";
                    ((StringBuilder)charSequence).append(string9);
                    object3 = object3.toString();
                    ((StringBuilder)charSequence).append((String)object3);
                    object3 = ((StringBuilder)charSequence).toString();
                    ((ObjectLogUtils)object4).e(object3);
                } else {
                    object3 = GatewayUtils.L;
                    object4 = "request body is null";
                    ((ObjectLogUtils)object3).d(object4);
                    object5 = string7;
                    l11 = 0L;
                }
            }
            object3 = string2.toUpperCase();
            ((StringBuilder)object2).append((String)object3);
            object3 = "\n";
            ((StringBuilder)object2).append((String)object3);
            object4 = string3 == null ? string7 : string3;
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append((String)object3);
            object4 = string4 == null ? string7 : string4;
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append((String)object3);
            l8 = 0L;
            long l14 = l11 == l8 ? 0 : (l11 < l8 ? -1 : 1);
            object4 = l14 == false ? string7 : Long.valueOf(l11);
            ((StringBuilder)object2).append(object4);
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(l9);
            ((StringBuilder)object2).append((String)object3);
            l14 = (long)TextUtils.isEmpty((CharSequence)object5);
            if (l14 != false) {
                object5 = string7;
            }
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append((String)object3);
            object3 = new StringBuilder();
            try {
                charSequence = string5;
                object4 = new URI(string5);
                string7 = ((URI)object4).getPath();
                ((StringBuilder)object3).append(string7);
            }
            catch (URISyntaxException uRISyntaxException) {
                uRISyntaxException.printStackTrace();
                break block19;
            }
            string7 = ((URI)object4).getQuery();
            boolean bl = TextUtils.isEmpty(string7);
            if (!bl) {
                string7 = ((URI)object4).getQuery();
                l14 = (long)TextUtils.isEmpty(string7 = ((c)object).a(string7));
                if (l14 == false) {
                    object4 = GatewayUtils.L;
                    charSequence = new StringBuilder();
                    string8 = "formatedUrl";
                    ((StringBuilder)charSequence).append(string8);
                    ((StringBuilder)charSequence).append(string7);
                    charSequence = ((StringBuilder)charSequence).toString();
                    ((ObjectLogUtils)object4).d(charSequence);
                    object4 = "?";
                    ((StringBuilder)object3).append((String)object4);
                    ((StringBuilder)object3).append(string7);
                }
            }
            string7 = ((StringBuilder)object3).toString();
        }
        ((StringBuilder)object2).append(string7);
        object3 = GatewayUtils.L;
        string7 = ((StringBuilder)object2).toString();
        ((ObjectLogUtils)object3).d(string7);
        object3 = ((StringBuilder)object2).toString();
        object2 = ((c)object).a;
        object = d.c;
        object3 = ((com.transsion.api.gateway.sercurity.a)object2).a((d)((Object)object), (String)object3);
        object2 = GatewayUtils.L;
        object = new StringBuilder();
        ((StringBuilder)object).append("x-tr-signature: ");
        ((StringBuilder)object).append(l9);
        string7 = "|2|";
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append((String)object3);
        object = ((StringBuilder)object).toString();
        ((ObjectLogUtils)object2).d(object);
        object2 = GatewayUtils.L;
        object = new StringBuilder();
        ((StringBuilder)object).append("doSign latency: ");
        l8 = System.currentTimeMillis() - l10;
        ((StringBuilder)object).append(l8);
        CharSequence charSequence = ((StringBuilder)object).toString();
        ((ObjectLogUtils)object2).d(charSequence);
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(l9);
        ((StringBuilder)charSequence).append(string7);
        ((StringBuilder)charSequence).append((String)object3);
        return ((StringBuilder)charSequence).toString();
    }

    public static boolean needRetryForTimeIssue(int n8, String object) {
        block23: {
            int n9 = 500;
            if (n8 != n9 && (n8 = (int)(TextUtils.isEmpty((CharSequence)object) ? 1 : 0)) != 0) {
                return false;
            }
            Object object2 = GatewayUtils.L;
            CharSequence charSequence = new StringBuilder();
            String string2 = "response";
            charSequence.append(string2);
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            ((ObjectLogUtils)object2).d(charSequence);
            object2 = GatewayResponse.class;
            object2 = b.a((String)object, (Class)object2);
            object2 = (GatewayResponse)object2;
            object = "GW.4410";
            charSequence = ((GatewayResponse)object2).errorCode;
            boolean n10 = ((String)object).equals(charSequence);
            if (!n10) break block23;
            object = GatewayUtils.L;
            charSequence = "verify sign failed, retrying update time";
            ((ObjectLogUtils)object).d(charSequence);
            object2 = ((GatewayResponse)object2).errorMsg;
            object2 = a.a((String)object2);
            object = TimeBean.class;
            object2 = b.a((String)object2, object);
            object2 = (TimeBean)object2;
            long l8 = ((TimeBean)object2).time;
            long l9 = 0L;
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (l10 <= 0) break block23;
            object = ContextUtils.getContext();
            object = SafeStringUtils.getInstance((Context)object);
            charSequence = "time_offset";
            l8 = ((TimeBean)object2).time;
            l9 = System.currentTimeMillis();
            l8 -= l9;
            try {
                ((SafeStringUtils)object).saveLong((String)charSequence, l8);
                return true;
            }
            catch (Exception exception) {
                object = GatewayUtils.L;
                ((ObjectLogUtils)object).e(exception);
            }
        }
        return false;
    }
}

