package com.transsion.push.utils;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.http.impl.BitmapCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: source */
public final class m {

    /* compiled from: source */
    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HashMap f59795a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AtomicInteger f59796b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f59797c;

        a(HashMap hashMap, AtomicInteger atomicInteger, d dVar) {
            this.f59795a = hashMap;
            this.f59796b = atomicInteger;
            this.f59797c = dVar;
        }

        public void a(String str, Bitmap bitmap) {
            this.f59795a.put(str, bitmap);
            if (this.f59796b.decrementAndGet() == 0) {
                this.f59797c.a(this.f59795a);
            }
        }
    }

    /* compiled from: source */
    class b extends BitmapCallback {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f59798e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f59799f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f59800g;

        b(String str, c cVar, int i11) {
            this.f59798e = str;
            this.f59799f = cVar;
            this.f59800g = i11;
        }

        public void y(int i11, Bitmap bitmap, Throwable th2) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("image download fail, url:" + this.f59798e);
            c cVar = this.f59799f;
            if (cVar != null) {
                cVar.a(this.f59798e, (Bitmap) null);
            }
        }

        public void z(int i11, Bitmap bitmap) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("image download complete, url:" + this.f59798e);
            c cVar = this.f59799f;
            if (cVar == null) {
                return;
            }
            if (this.f59800g == 3) {
                try {
                    this.f59799f.a(this.f59798e, a.a(qk.a.a(), bitmap));
                } catch (Exception unused) {
                    this.f59799f.a(this.f59798e, (Bitmap) null);
                }
            } else {
                cVar.a(this.f59798e, bitmap);
            }
        }
    }

    /* compiled from: source */
    interface c {
        void a(String str, Bitmap bitmap);
    }

    /* compiled from: source */
    interface d {
        void a(HashMap hashMap);
    }

    private static void a(int i11, String str, c cVar) {
        try {
            ((yl.a) ((yl.a) ((yl.a) ((yl.a) wl.a.a(qk.a.a()).f(true).b(qk.a.c())).a(10000)).c(10000)).d(str)).e().a(new b(str, cVar, i11));
        } catch (Exception unused) {
            if (cVar != null) {
                cVar.a(str, (Bitmap) null);
            }
        }
    }

    public static void b(int i11, List list, d dVar) {
        HashMap hashMap = new HashMap();
        AtomicInteger atomicInteger = new AtomicInteger(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                a(i11, str, new a(hashMap, atomicInteger, dVar));
            }
        }
    }
}
