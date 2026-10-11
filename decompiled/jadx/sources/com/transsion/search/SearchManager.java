package com.transsion.search;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class SearchManager {

    /* renamed from: f  reason: collision with root package name */
    public static final a f33514f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final Lazy f33515g = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new d());

    /* renamed from: a  reason: collision with root package name */
    private MMKV f33516a = MMKV.I("kv_search_list");

    /* renamed from: b  reason: collision with root package name */
    private final String f33517b = "kv_search_group";

    /* renamed from: c  reason: collision with root package name */
    private final String f33518c = "kv_search_work";

    /* renamed from: d  reason: collision with root package name */
    private int f33519d;

    /* renamed from: e  reason: collision with root package name */
    private List f33520e = new ArrayList();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchManager a() {
            return (SearchManager) SearchManager.f33515g.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final SearchManager e() {
        return new SearchManager();
    }

    /* access modifiers changed from: private */
    public static final void h(SearchManager searchManager) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(searchManager.f33520e);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VS_SM", "add" + arrayList, false, 4, (Object) null);
        int i11 = searchManager.f33519d;
        if (i11 != 1) {
            if (i11 == 2) {
                MMKV mmkv = searchManager.f33516a;
                if (mmkv != null) {
                    mmkv.putString(searchManager.f33517b, o.j(arrayList));
                    return;
                }
                return;
            } else if (i11 != 3) {
                return;
            }
        }
        MMKV mmkv2 = searchManager.f33516a;
        if (mmkv2 != null) {
            mmkv2.putString(searchManager.f33518c, o.j(arrayList));
        }
    }

    private final void i(Runnable runnable) {
        h.f33525b.a().d(runnable);
    }

    /* access modifiers changed from: private */
    public static final void k(SearchManager searchManager) {
        searchManager.f33520e.clear();
        int i11 = searchManager.f33519d;
        if (i11 != 1) {
            if (i11 == 2) {
                MMKV mmkv = searchManager.f33516a;
                if (mmkv != null) {
                    mmkv.putString(searchManager.f33517b, "");
                    return;
                }
                return;
            } else if (i11 != 3) {
                return;
            }
        }
        MMKV mmkv2 = searchManager.f33516a;
        if (mmkv2 != null) {
            mmkv2.putString(searchManager.f33518c, "");
        }
    }

    /* access modifiers changed from: private */
    public static final void n(SearchManager searchManager, a aVar) {
        aVar.a(searchManager.l());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        if (r0 != 3) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "keyword"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            java.util.List r0 = r4.f33520e
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L_0x0018
            java.util.List r0 = r4.f33520e
            r0.remove(r5)
            java.util.List r0 = r4.f33520e
            r0.add(r5)
            goto L_0x0047
        L_0x0018:
            int r0 = r4.f33519d
            r1 = 1
            r2 = 0
            r3 = 30
            if (r0 == r1) goto L_0x0035
            r1 = 2
            if (r0 == r1) goto L_0x0027
            r1 = 3
            if (r0 == r1) goto L_0x0035
            goto L_0x0042
        L_0x0027:
            java.util.List r0 = r4.f33520e
            int r0 = r0.size()
            if (r0 < r3) goto L_0x0042
            java.util.List r0 = r4.f33520e
            r0.remove(r2)
            goto L_0x0042
        L_0x0035:
            java.util.List r0 = r4.f33520e
            int r0 = r0.size()
            if (r0 < r3) goto L_0x0042
            java.util.List r0 = r4.f33520e
            r0.remove(r2)
        L_0x0042:
            java.util.List r0 = r4.f33520e
            r0.add(r5)
        L_0x0047:
            java.util.List r5 = r4.f33520e
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0050
            return
        L_0x0050:
            com.transsion.search.b r5 = new com.transsion.search.b
            r5.<init>(r4)
            r4.i(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.SearchManager.g(java.lang.String):void");
    }

    public final void j() {
        i(new e(this));
    }

    public final List l() {
        List list;
        String str = null;
        if (this.f33519d == 2) {
            MMKV mmkv = this.f33516a;
            if (mmkv != null) {
                str = mmkv.getString(this.f33517b, "");
            }
        } else {
            MMKV mmkv2 = this.f33516a;
            if (mmkv2 != null) {
                str = mmkv2.getString(this.f33518c, "");
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VS_SM", "findSearch" + str, false, 4, (Object) null);
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "{}")) {
            list = new ArrayList();
        } else {
            Object e11 = o.e(str, new SearchManager$findSearch$list$type$1().getType());
            Intrinsics.e(e11);
            list = (List) e11;
        }
        list.isEmpty();
        this.f33520e = list;
        return list;
    }

    public final void m(int i11, a aVar) {
        Intrinsics.h(aVar, "callback");
        this.f33519d = i11;
        i(new c(this, aVar));
    }
}
