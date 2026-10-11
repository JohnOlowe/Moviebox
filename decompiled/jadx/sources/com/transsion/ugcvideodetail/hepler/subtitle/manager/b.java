package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import hu.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f68537a = a.f68538a;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f68538a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final String f68539b = "UGCVideoSubtitleManager";

        /* renamed from: c  reason: collision with root package name */
        private static final Lazy f68540c = LazyKt.b(new a());

        private a() {
        }

        /* access modifiers changed from: private */
        public static final UGCVideoSubtitleManagerImp d() {
            return new UGCVideoSubtitleManagerImp();
        }

        public final b b() {
            return (b) f68540c.getValue();
        }

        public final String c() {
            return f68539b;
        }
    }

    /* renamed from: com.transsion.ugcvideodetail.hepler.subtitle.manager.b$b  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0766b {
        public static /* synthetic */ void a(b bVar, DownloadBean downloadBean, Function1 function1, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 2) != 0) {
                    function1 = null;
                }
                bVar.e(downloadBean, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPageInNet2CheckSubtitle");
        }
    }

    Object a(String str, Continuation continuation);

    void b(com.transsion.subtitle_download.a aVar);

    void c(com.transsion.subtitle_download.a aVar);

    void d(c cVar);

    void e(DownloadBean downloadBean, Function1 function1);

    void f(c cVar);

    void h(eu.a aVar);
}
