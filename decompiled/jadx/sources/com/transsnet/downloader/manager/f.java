package com.transsnet.downloader.manager;

import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.c0;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final a f2247a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Lazy f2248b = LazyKt.b(new e());

    /* renamed from: c  reason: collision with root package name */
    private static final String f2249c = "key_next_dl_type";
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final String f2250d = "key_last_download_time";

    /* renamed from: e  reason: collision with root package name */
    private static final String f2251e = "key_today_downloaded_times";
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final int f2252f = 1;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final int f2253g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final int f2254h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static final int f2255i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f2256j = 2;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return (f) f.f2248b.getValue();
        }

        public final String b() {
            return f.f2250d;
        }

        public final int c() {
            return f.f2252f;
        }

        public final int d() {
            return f.f2253g;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final f i() {
        return new f();
    }

    public final int f() {
        return f2254h;
    }

    public final void g() {
        b bVar = b.f1681a;
        if (!c0.f(bVar.b().getLong(f2250d, 0))) {
            bVar.b().putInt(f2251e, 1);
            return;
        }
        MMKV b11 = bVar.b();
        String str = f2251e;
        bVar.b().putInt(str, b11.getInt(str, 0) + 1);
    }

    public final void h() {
        f();
    }

    public final void j(FragmentActivity fragmentActivity, Subject subject, Function0 function0) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(subject, "subject");
        if (f() == f2254h && function0 != null) {
            function0.invoke();
        }
    }
}
