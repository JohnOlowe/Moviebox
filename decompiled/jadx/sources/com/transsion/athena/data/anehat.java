package com.transsion.athena.data;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.Objects;

/* compiled from: source */
public class anehat {

    /* renamed from: a  reason: collision with root package name */
    public long f51988a;

    /* renamed from: b  reason: collision with root package name */
    public String f51989b;

    /* renamed from: c  reason: collision with root package name */
    public List<athena> f51990c;

    /* renamed from: d  reason: collision with root package name */
    public long f51991d;

    /* renamed from: e  reason: collision with root package name */
    public long f51992e;

    /* renamed from: f  reason: collision with root package name */
    public int f51993f;

    /* renamed from: g  reason: collision with root package name */
    public int f51994g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f51995h;

    /* compiled from: source */
    public static class athena {

        /* renamed from: a  reason: collision with root package name */
        public String f51996a;

        /* renamed from: b  reason: collision with root package name */
        public long f51997b;

        /* renamed from: c  reason: collision with root package name */
        public String f51998c;

        /* renamed from: d  reason: collision with root package name */
        public int f51999d;

        public athena(String str, long j11, int i11, String str2) {
            this.f51996a = str;
            this.f51997b = j11;
            this.f51999d = i11;
            this.f51998c = str2;
        }

        public String toString() {
            return "TidEvent{event='" + this.f51996a + '\'' + ", ts=" + this.f51997b + '}';
        }
    }

    public anehat(long j11, String str, List<athena> list, long j12, long j13, int i11, int i12, boolean z10) {
        this.f51988a = j11;
        this.f51990c = list;
        this.f51989b = str;
        this.f51991d = j12;
        this.f51992e = j13;
        this.f51993f = i11;
        this.f51994g = i12;
        this.f51995h = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof anehat)) {
            return false;
        }
        if (this.f51988a == ((anehat) obj).f51988a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.f51988a), this.f51990c, Long.valueOf(this.f51991d), Long.valueOf(this.f51992e), Integer.valueOf(this.f51993f), Integer.valueOf(this.f51994g), Boolean.valueOf(this.f51995h)});
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (athena athena2 : this.f51990c) {
            sb2.append(athena2.toString());
        }
        return "TidEventSet{tid=" + this.f51988a + ", event='" + this.f51989b + '\'' + ", eventList=" + sb2 + ", eventCount=" + this.f51993f + '}';
    }
}
