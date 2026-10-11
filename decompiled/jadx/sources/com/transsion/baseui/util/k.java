package com.transsion.baseui.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class k {

    /* compiled from: source */
    public static final class a extends k {

        /* renamed from: a  reason: collision with root package name */
        private final int f52715a;

        public a(int i11) {
            super((DefaultConstructorMarker) null);
            this.f52715a = i11;
        }

        public final int a() {
            return this.f52715a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f52715a == ((a) obj).f52715a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f52715a;
        }

        public String toString() {
            int i11 = this.f52715a;
            return "Icon(iconRes=" + i11 + ")";
        }
    }

    /* compiled from: source */
    public static final class b extends k {

        /* renamed from: a  reason: collision with root package name */
        private final String f52716a;

        /* renamed from: b  reason: collision with root package name */
        private final Integer f52717b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(String str, Integer num) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(str, "content");
            this.f52716a = str;
            this.f52717b = num;
        }

        public final String a() {
            return this.f52716a;
        }

        public final Integer b() {
            return this.f52717b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f52716a, bVar.f52716a) && Intrinsics.c(this.f52717b, bVar.f52717b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = this.f52716a.hashCode() * 31;
            Integer num = this.f52717b;
            if (num == null) {
                i11 = 0;
            } else {
                i11 = num.hashCode();
            }
            return hashCode + i11;
        }

        public String toString() {
            String str = this.f52716a;
            Integer num = this.f52717b;
            return "Text(content=" + str + ", textColorRes=" + num + ")";
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private k() {
    }
}
