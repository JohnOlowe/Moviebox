package com.transsion.usercenter.profile;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.bean.ProfileNewMessage;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import sg.d;
import zg.c;

/* compiled from: source */
public final class f extends t0 {

    /* renamed from: d  reason: collision with root package name */
    public static final a f69241d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static boolean f69242e;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f69243a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final b0 f69244b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69245c = LazyKt.b(new e());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ f f69246d;

        b(f fVar) {
            this.f69246d = fVar;
        }

        public void a(String str, String str2) {
            f.f69242e = false;
            this.f69246d.g().n((Object) null);
            this.f69246d.h().q(0);
        }

        /* renamed from: e */
        public void c(ProfileNewMessage profileNewMessage) {
            int i11 = 0;
            f.f69242e = false;
            this.f69246d.g().n(profileNewMessage);
            if (profileNewMessage != null) {
                i11 = profileNewMessage.getSystemCnt() + profileNewMessage.getInteractiveCnt();
            }
            this.f69246d.h().q(Integer.valueOf(i11));
        }
    }

    private final b f() {
        return (b) this.f69245c.getValue();
    }

    /* access modifiers changed from: private */
    public static final b i() {
        return (b) c.f2522e.a().h(b.class);
    }

    public final void d() {
        if (!f69242e) {
            f69242e = true;
            b.a.a(f(), (String) null, 1, (Object) null).f(d.f27513a.c()).subscribe(new b(this));
        }
    }

    public final void e() {
        this.f69243a.q(0);
    }

    public final b0 g() {
        return this.f69244b;
    }

    public final b0 h() {
        return this.f69243a;
    }
}
