package com.transsnet.downloader.ugc.viewmodel;

import androidx.compose.foundation.e;
import androidx.lifecycle.t0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f71863a = "UGCForYouCacheViewModel";

    /* renamed from: b  reason: collision with root package name */
    private final Map f71864b = new LinkedHashMap();

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List f71865a;

        /* renamed from: b  reason: collision with root package name */
        private String f71866b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f71867c;

        public a() {
            this((List) null, (String) null, false, 7, (DefaultConstructorMarker) null);
        }

        public final boolean a() {
            return this.f71867c;
        }

        public final String b() {
            return this.f71866b;
        }

        public final List c() {
            return this.f71865a;
        }

        public final void d(boolean z10) {
            this.f71867c = z10;
        }

        public final void e(String str) {
            this.f71866b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f71865a, aVar.f71865a) && Intrinsics.c(this.f71866b, aVar.f71866b) && this.f71867c == aVar.f71867c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = this.f71865a.hashCode() * 31;
            String str = this.f71866b;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            return ((hashCode + i11) * 31) + e.a(this.f71867c);
        }

        public String toString() {
            List list = this.f71865a;
            String str = this.f71866b;
            boolean z10 = this.f71867c;
            return "CacheData(videos=" + list + ", nextPage=" + str + ", hasMore=" + z10 + ")";
        }

        public a(List list, String str, boolean z10) {
            Intrinsics.h(list, "videos");
            this.f71865a = list;
            this.f71866b = str;
            this.f71867c = z10;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(List list, String str, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? new ArrayList() : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? true : z10);
        }
    }

    public final String b(String str) {
        Intrinsics.h(str, "cacheKey");
        a aVar = (a) this.f71864b.get(str);
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    public final List c(String str) {
        List c11;
        List R0;
        Intrinsics.h(str, "cacheKey");
        a aVar = (a) this.f71864b.get(str);
        if (aVar == null || (c11 = aVar.c()) == null || (R0 = CollectionsKt.R0(c11)) == null) {
            return CollectionsKt.l();
        }
        return R0;
    }

    public final boolean d(String str) {
        List c11;
        Intrinsics.h(str, "cacheKey");
        a aVar = (a) this.f71864b.get(str);
        if (aVar == null || (c11 = aVar.c()) == null || !(!c11.isEmpty())) {
            return false;
        }
        return true;
    }

    public final boolean e(String str) {
        Intrinsics.h(str, "cacheKey");
        a aVar = (a) this.f71864b.get(str);
        if (aVar != null) {
            return aVar.a();
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.transsnet.downloader.ugc.viewmodel.b$a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.transsnet.downloader.ugc.viewmodel.b$a} */
    /* JADX WARNING: type inference failed for: r1v1 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.lang.String r10, java.util.List r11, java.lang.String r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = "cacheKey"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "videos"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            java.util.Map r0 = r9.f71864b
            java.lang.Object r1 = r0.get(r10)
            if (r1 != 0) goto L_0x0020
            com.transsnet.downloader.ugc.viewmodel.b$a r1 = new com.transsnet.downloader.ugc.viewmodel.b$a
            r6 = 7
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            r0.put(r10, r1)
        L_0x0020:
            com.transsnet.downloader.ugc.viewmodel.b$a r1 = (com.transsnet.downloader.ugc.viewmodel.b.a) r1
            java.util.List r0 = r1.c()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0031:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0047
            java.lang.Object r3 = r0.next()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r3
            java.lang.String r3 = r3.getUgcVideoId()
            if (r3 == 0) goto L_0x0031
            r2.add(r3)
            goto L_0x0031
        L_0x0047:
            java.util.Set r0 = kotlin.collections.CollectionsKt.W0(r2)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x0056:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L_0x0081
            java.lang.Object r3 = r11.next()
            r4 = r3
            com.transsion.ugcvideodetail.api.bean.UGCVideo r4 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r4
            java.lang.String r5 = r4.getUgcVideoId()
            if (r5 == 0) goto L_0x0056
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0070
            goto L_0x0056
        L_0x0070:
            r5 = r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.String r4 = r4.getUgcVideoId()
            boolean r4 = kotlin.collections.CollectionsKt.b0(r5, r4)
            if (r4 != 0) goto L_0x0056
            r2.add(r3)
            goto L_0x0056
        L_0x0081:
            java.util.List r11 = r1.c()
            r11.addAll(r2)
            r1.e(r12)
            r1.d(r13)
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r9.f71863a
            int r11 = r2.size()
            java.util.List r12 = r1.c()
            int r12 = r12.size()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "saveCacheAppend: cacheKey="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r10 = ", newSize="
            r0.append(r10)
            r0.append(r11)
            java.lang.String r10 = ", totalSize="
            r0.append(r10)
            r0.append(r12)
            java.lang.String r10 = ", hasMore="
            r0.append(r10)
            r0.append(r13)
            java.lang.String r5 = r0.toString()
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.viewmodel.b.f(java.lang.String, java.util.List, java.lang.String, boolean):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.transsnet.downloader.ugc.viewmodel.b$a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.transsnet.downloader.ugc.viewmodel.b$a} */
    /* JADX WARNING: type inference failed for: r1v1 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.String r10, java.util.List r11, java.lang.String r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = "cacheKey"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "videos"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            java.util.Map r0 = r9.f71864b
            java.lang.Object r1 = r0.get(r10)
            if (r1 != 0) goto L_0x0020
            com.transsnet.downloader.ugc.viewmodel.b$a r1 = new com.transsnet.downloader.ugc.viewmodel.b$a
            r6 = 7
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            r0.put(r10, r1)
        L_0x0020:
            com.transsnet.downloader.ugc.viewmodel.b$a r1 = (com.transsnet.downloader.ugc.viewmodel.b.a) r1
            java.util.List r0 = r1.c()
            r0.clear()
            java.util.List r0 = r1.c()
            r2 = r11
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            r1.e(r12)
            r1.d(r13)
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r9.f71863a
            int r11 = r11.size()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r0 = "saveCacheRefresh: cacheKey="
            r12.append(r0)
            r12.append(r10)
            java.lang.String r10 = ", size="
            r12.append(r10)
            r12.append(r11)
            java.lang.String r10 = ", hasMore="
            r12.append(r10)
            r12.append(r13)
            java.lang.String r5 = r12.toString()
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.viewmodel.b.g(java.lang.String, java.util.List, java.lang.String, boolean):void");
    }
}
