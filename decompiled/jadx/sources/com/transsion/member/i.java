package com.transsion.member;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: source */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55496a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(Integer num) {
            int i11;
            if (num != null && num.intValue() == -1) {
                return b.f55497b;
            }
            if (num != null && num.intValue() == -2) {
                return d.f55499b;
            }
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            return new c(i11);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends i {

        /* renamed from: b  reason: collision with root package name */
        public static final b f55497b = new b();

        private b() {
            super((DefaultConstructorMarker) null);
        }
    }

    /* compiled from: source */
    public static final class c extends i {

        /* renamed from: b  reason: collision with root package name */
        private final int f55498b;

        public c(int i11) {
            super((DefaultConstructorMarker) null);
            this.f55498b = i11;
        }

        public final int a() {
            return this.f55498b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f55498b == ((c) obj).f55498b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f55498b;
        }

        public String toString() {
            int i11 = this.f55498b;
            return "Number(value=" + i11 + ")";
        }
    }

    /* compiled from: source */
    public static final class d extends i {

        /* renamed from: b  reason: collision with root package name */
        public static final d f55499b = new d();

        private d() {
            super((DefaultConstructorMarker) null);
        }
    }

    public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private i() {
    }
}
