package com.transsion.usercenter.tvlink;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

/* compiled from: source */
public final class d extends t0 {

    /* renamed from: c  reason: collision with root package name */
    public static final a f69607c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final b0 f69608a;

    /* renamed from: b  reason: collision with root package name */
    private final LiveData f69609b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f69610a;

        /* renamed from: b  reason: collision with root package name */
        private final String f69611b;

        public b(String str, String str2) {
            Intrinsics.h(str, "tvDownloadUrl");
            Intrinsics.h(str2, "webLinkUrl");
            this.f69610a = str;
            this.f69611b = str2;
        }

        public final b a(String str, String str2) {
            Intrinsics.h(str, "tvDownloadUrl");
            Intrinsics.h(str2, "webLinkUrl");
            return new b(str, str2);
        }

        public final String b() {
            return this.f69610a;
        }

        public final String c() {
            return this.f69611b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f69610a, bVar.f69610a) && Intrinsics.c(this.f69611b, bVar.f69611b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f69610a.hashCode() * 31) + this.f69611b.hashCode();
        }

        public String toString() {
            String str = this.f69610a;
            String str2 = this.f69611b;
            return "TvLinkUrls(tvDownloadUrl=" + str + ", webLinkUrl=" + str2 + ")";
        }
    }

    public d() {
        b0 b0Var = new b0();
        this.f69608a = b0Var;
        this.f69609b = b0Var;
    }

    public final LiveData b() {
        return this.f69609b;
    }

    public final void c() {
        String str;
        b0 b0Var = this.f69608a;
        f.a aVar = f.f2508c;
        ConfigBean c11 = aVar.a().c("sa_me_tv_download_url", true);
        String str2 = null;
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        ConfigBean c12 = aVar.a().c("sa_me_web_link_url", true);
        if (c12 != null) {
            str2 = c12.getValue();
        }
        if (str2 != null) {
            str3 = str2;
        }
        b0Var.q(new b(str, str3));
    }
}
