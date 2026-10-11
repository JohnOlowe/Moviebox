package com.transsion.shorttv.subtitle.manager;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f65297a = a.f65298a;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f65298a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final Lazy f65299b = LazyKt.b(new a());

        private a() {
        }

        /* access modifiers changed from: private */
        public static final ShortTvVideoSubtitleManagerImp c() {
            return new ShortTvVideoSubtitleManagerImp();
        }

        public final b b() {
            return (b) f65299b.getValue();
        }
    }

    /* renamed from: com.transsion.shorttv.subtitle.manager.b$b  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0749b {
        public static /* synthetic */ void a(b bVar, ts.a aVar, Function1 function1, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 2) != 0) {
                    function1 = null;
                }
                bVar.g(aVar, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPageInNet2CheckSubtitle");
        }
    }

    Object a(String str, Continuation continuation);

    void b(com.transsion.subtitle_download.a aVar);

    void c(com.transsion.subtitle_download.a aVar);

    void d(ts.b bVar);

    void e(vs.a aVar);

    void f(vs.a aVar);

    void g(ts.a aVar, Function1 function1);

    void init();
}
