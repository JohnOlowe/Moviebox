package com.transsion.infra.gateway.core.sercurity;

import android.util.Base64;
import com.transsion.infra.gateway.core.utils.c;
import java.nio.charset.Charset;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: source */
public class a extends c {

    /* renamed from: a  reason: collision with root package name */
    private final String f55043a;

    public a(String str) {
        this.f55043a = str;
    }

    public String a(SignAlgorithm signAlgorithm, String str) {
        try {
            Mac instance = Mac.getInstance(signAlgorithm.name());
            instance.init(new SecretKeySpec(Base64.decode(this.f55043a, 2), signAlgorithm.name()));
            return Base64.encodeToString(instance.doFinal(str.getBytes(Charset.forName("UTF-8"))), 2);
        } catch (Exception e11) {
            e11.printStackTrace();
            c.f55056a.i(e11);
            return "";
        }
    }
}
