package com.transsion.athena.ehanat;

import android.annotation.TargetApi;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

@TargetApi(17)
/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    public static aethna f52006a = new aethna();

    /* compiled from: source */
    static class aethna implements HostnameVerifier {

        /* renamed from: a  reason: collision with root package name */
        private HostnameVerifier f52007a = HttpsURLConnection.getDefaultHostnameVerifier();

        public boolean verify(String str, SSLSession sSLSession) {
            return this.f52007a.verify(str, sSLSession);
        }
    }

    public static SSLContext a() {
        SSLContext sSLContext = null;
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            try {
                instance.init((KeyManager[]) null, new TrustManager[]{new C0663athena()}, new SecureRandom());
                return instance;
            } catch (Exception unused) {
                sSLContext = instance;
            }
        } catch (Exception unused2) {
            return sSLContext;
        }
    }

    /* renamed from: com.transsion.athena.ehanat.athena$athena  reason: collision with other inner class name */
    /* compiled from: source */
    class C0663athena implements X509TrustManager {
        C0663athena() {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }
    }
}
