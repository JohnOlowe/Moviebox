package com.transsion.rewardscenter.prize;

import com.transsion.rewardscenterapi.DrawChance;
import com.transsion.rewardscenterapi.DrawResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class e {

    /* compiled from: source */
    public static final class a extends e {

        /* renamed from: a  reason: collision with root package name */
        private final DrawChance f59846a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(DrawChance drawChance) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(drawChance, "data");
            this.f59846a = drawChance;
        }

        public final DrawChance a() {
            return this.f59846a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.c(this.f59846a, ((a) obj).f59846a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f59846a.hashCode();
        }

        public String toString() {
            DrawChance drawChance = this.f59846a;
            return "DrawChanceItem(data=" + drawChance + ")";
        }
    }

    /* compiled from: source */
    public static final class b extends e {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f59847a;

        public b(boolean z10) {
            super((DefaultConstructorMarker) null);
            this.f59847a = z10;
        }

        public final boolean a() {
            return this.f59847a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f59847a == ((b) obj).f59847a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return androidx.compose.foundation.e.a(this.f59847a);
        }

        public String toString() {
            boolean z10 = this.f59847a;
            return "FooterItem(isExpanded=" + z10 + ")";
        }
    }

    /* compiled from: source */
    public static final class c extends e {

        /* renamed from: a  reason: collision with root package name */
        private final DrawResult f59848a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(DrawResult drawResult) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(drawResult, "data");
            this.f59848a = drawResult;
        }

        public final DrawResult a() {
            return this.f59848a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && Intrinsics.c(this.f59848a, ((c) obj).f59848a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f59848a.hashCode();
        }

        public String toString() {
            DrawResult drawResult = this.f59848a;
            return "Row(data=" + drawResult + ")";
        }
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private e() {
    }
}
