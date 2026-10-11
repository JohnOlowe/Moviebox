package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import hu.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public interface h {

    /* renamed from: a  reason: collision with root package name */
    public static final a f2110a = a.f2111a;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f2111a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final Lazy f2112b = LazyKt.b(new g());

        private a() {
        }

        /* access modifiers changed from: private */
        public static final VideoSubtitleManagerImp c() {
            return new VideoSubtitleManagerImp();
        }

        public final h b() {
            return (h) f2112b.getValue();
        }
    }

    /* compiled from: source */
    public static final class b {
        public static /* synthetic */ void a(h hVar, DownloadBean downloadBean, Function1 function1, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 2) != 0) {
                    function1 = null;
                }
                hVar.e(downloadBean, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPageInNet2CheckSubtitle");
        }
    }

    Object a(String str, Continuation continuation);

    void b(com.transsion.subtitle_download.a aVar);

    void c(com.transsion.subtitle_download.a aVar);

    void d(c cVar);

    void destroy();

    void e(DownloadBean downloadBean, Function1 function1);

    void f(c cVar);

    void g(eu.a aVar);

    void h(eu.a aVar);

    void i(DownloadBean downloadBean);

    void init();

    void j(eu.a aVar);

    void reset();
}
