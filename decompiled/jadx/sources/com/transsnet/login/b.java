package com.transsnet.login;

import com.blankj.utilcode.util.ThreadUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f72231a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void c(int i11) {
            uh.b.f35468a.d(i11);
        }

        public final void b(int i11) {
            ThreadUtils.g().postDelayed(new a(i11), 500);
        }

        private a() {
        }
    }
}
