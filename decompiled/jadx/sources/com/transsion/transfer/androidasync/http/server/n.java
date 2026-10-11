package com.transsion.transfer.androidasync.http.server;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cloud.tmc.integration.utils.share.config.ShareConstant;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.f0;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: source */
public class n implements r {

    /* renamed from: c  reason: collision with root package name */
    static Hashtable f67611c;

    /* renamed from: d  reason: collision with root package name */
    static Hashtable f67612d = new Hashtable();

    /* renamed from: a  reason: collision with root package name */
    final ArrayList f67613a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private b f67614b = new b();

    /* compiled from: source */
    abstract class a extends c {

        /* renamed from: o  reason: collision with root package name */
        Matcher f67615o;

        a() {
        }
    }

    /* compiled from: source */
    class b implements q, r {
        b() {
        }

        public d a(String str, String str2) {
            return n.this.a(str, str2);
        }

        public void b(b bVar, d dVar) {
            d a11 = a(bVar.B(), bVar.getPath());
            if (a11 == null) {
                dVar.c(TTAdConstant.DEEPLINK_FALLBACK_CODE);
                dVar.d();
                return;
            }
            a11.f67624d.b(bVar, dVar);
        }
    }

    /* compiled from: source */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        String f67618a;

        /* renamed from: b  reason: collision with root package name */
        Pattern f67619b;

        /* renamed from: c  reason: collision with root package name */
        q f67620c;

        private c() {
        }
    }

    /* compiled from: source */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f67621a;

        /* renamed from: b  reason: collision with root package name */
        public final String f67622b;

        /* renamed from: c  reason: collision with root package name */
        public final Matcher f67623c;

        /* renamed from: d  reason: collision with root package name */
        public final q f67624d;

        private d(String str, String str2, Matcher matcher, q qVar, a aVar) {
            this.f67621a = str;
            this.f67622b = str2;
            this.f67623c = matcher;
            this.f67624d = qVar;
        }
    }

    static {
        Hashtable hashtable = new Hashtable();
        f67611c = hashtable;
        hashtable.put("js", "application/javascript");
        f67611c.put("json", "application/json");
        f67611c.put("png", "image/png");
        f67611c.put("jpg", "image/jpeg");
        f67611c.put("jpeg", "image/jpeg");
        f67611c.put("html", "text/html");
        f67611c.put("css", "text/css");
        f67611c.put("mp4", MimeTypes.VIDEO_MP4);
        f67611c.put("mov", "video/quicktime");
        f67611c.put("wmv", "video/x-ms-wmv");
        f67611c.put("txt", ShareConstant.SHARE_TYPE_TEXT);
    }

    public static b0 e(String str, b bVar, d dVar) {
        String c11 = bVar.getHeaders().c("Connection");
        boolean z10 = false;
        if (c11 != null) {
            String[] split = c11.split(",");
            int length = split.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                } else if ("Upgrade".equalsIgnoreCase(split[i11].trim())) {
                    z10 = true;
                    break;
                } else {
                    i11++;
                }
            }
        }
        if (!"websocket".equalsIgnoreCase(bVar.getHeaders().c("Upgrade")) || !z10 || !TextUtils.equals(str, bVar.getHeaders().c("Sec-WebSocket-Protocol"))) {
            return null;
        }
        return new f0(bVar, dVar);
    }

    public static String g(String str) {
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return null;
        }
        String str2 = (String) f67611c.get(str.substring(lastIndexOf + 1));
        if (str2 != null) {
            return str2;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h(String str, AsyncHttpServer.a aVar, b bVar, d dVar) {
        b0 e11 = e(str, bVar, dVar);
        if (e11 == null) {
            dVar.c(TTAdConstant.DEEPLINK_FALLBACK_CODE);
            dVar.d();
            return;
        }
        aVar.a(e11, bVar);
    }

    public d a(String str, String str2) {
        synchronized (this.f67613a) {
            try {
                Iterator it = this.f67613a.iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (TextUtils.equals(str, cVar.f67618a) || cVar.f67618a == null) {
                        Matcher matcher = cVar.f67619b.matcher(str2);
                        if (matcher.matches()) {
                            q qVar = cVar.f67620c;
                            if (qVar instanceof r) {
                                d a11 = ((r) cVar.f67620c).a(str, matcher.group(1));
                                return a11;
                            }
                            d dVar = new d(str, str2, matcher, qVar, (a) null);
                            return dVar;
                        }
                    }
                }
                return null;
            } finally {
            }
        }
    }

    public void c(String str, String str2, q qVar) {
        d(str, str2, qVar, (a) null);
    }

    public void d(String str, String str2, q qVar, a aVar) {
        c cVar = new c();
        cVar.f67619b = Pattern.compile("^" + str2);
        cVar.f67620c = qVar;
        cVar.f67618a = str;
        synchronized (this.f67613a) {
            this.f67613a.add(cVar);
        }
    }

    public void f(String str, q qVar) {
        c("GET", str, qVar);
    }

    public void i(String str, q qVar) {
        c("POST", str, qVar);
    }

    public void j(String str, String str2, AsyncHttpServer.a aVar) {
        f(str, new l(str2, aVar));
    }
}
