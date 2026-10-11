/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import ak.o;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.tencent.mmkv.MMKV;
import com.transsion.search_pugc.SearchManager$a;
import com.transsion.search_pugc.SearchManager$findSearch$list$type$1;
import com.transsion.search_pugc.a;
import com.transsion.search_pugc.b;
import com.transsion.search_pugc.c;
import com.transsion.search_pugc.d;
import com.transsion.search_pugc.e;
import com.transsion.search_pugc.j;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class SearchManager {
    public static final SearchManager$a f;
    private static final Lazy g;
    private MMKV a;
    private final String b;
    private final String c;
    private int d;
    private List e;

    static {
        Object object;
        f = object = new SearchManager$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        d d9 = new d();
        g = LazyKt.a((LazyThreadSafetyMode)((Object)object), d9);
    }

    public SearchManager() {
        this.b = "kv_search_group";
        this.c = "kv_search_work";
        Object object = new ArrayList();
        this.e = object;
        this.a = object = MMKV.I("kv_search_list");
    }

    public static /* synthetic */ void a(SearchManager searchManager, a a9) {
        SearchManager.q(searchManager, a9);
    }

    public static /* synthetic */ SearchManager b() {
        return SearchManager.e();
    }

    public static /* synthetic */ void c(SearchManager searchManager) {
        SearchManager.k(searchManager);
    }

    public static /* synthetic */ void d(SearchManager searchManager) {
        SearchManager.h(searchManager);
    }

    private static final SearchManager e() {
        SearchManager searchManager = new SearchManager();
        return searchManager;
    }

    public static final /* synthetic */ Lazy f() {
        return g;
    }

    private static final void h(SearchManager object) {
        block4: {
            Object object2;
            Object object3;
            block2: {
                block3: {
                    object3 = new ArrayList();
                    object2 = ((SearchManager)object).e;
                    object3.addAll(object2);
                    a$a a$a = lg.a.a;
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("add");
                    ((StringBuilder)object2).append(object3);
                    String string2 = ((StringBuilder)object2).toString();
                    int n8 = 4;
                    String string3 = "VS_SM";
                    a$a.f(a$a, string3, string2, false, n8, null);
                    int n9 = ((SearchManager)object).d;
                    int n10 = 1;
                    if (n9 == n10) break block2;
                    n10 = 2;
                    if (n9 == n10) break block3;
                    n10 = 3;
                    if (n9 == n10) break block2;
                    break block4;
                }
                object2 = ((SearchManager)object).a;
                if (object2 != null) {
                    object = super.n();
                    object3 = com.blankj.utilcode.util.o.j(object3);
                    ((MMKV)object2).putString((String)object, (String)object3);
                }
                break block4;
            }
            if ((object2 = ((SearchManager)object).a) != null) {
                object = ((SearchManager)object).o();
                object3 = com.blankj.utilcode.util.o.j(object3);
                ((MMKV)object2).putString((String)object, (String)object3);
            }
        }
    }

    private final void i(Runnable runnable2) {
        j.b.a().d(runnable2);
    }

    private static final void k(SearchManager object) {
        block4: {
            String string2;
            Object object2;
            block2: {
                block3: {
                    object2 = ((SearchManager)object).e;
                    object2.clear();
                    int n8 = ((SearchManager)object).d;
                    int n9 = 1;
                    string2 = "";
                    if (n8 == n9) break block2;
                    n9 = 2;
                    if (n8 == n9) break block3;
                    n9 = 3;
                    if (n8 == n9) break block2;
                    break block4;
                }
                object2 = ((SearchManager)object).a;
                if (object2 != null) {
                    object = super.n();
                    ((MMKV)object2).putString((String)object, string2);
                }
                break block4;
            }
            if ((object2 = ((SearchManager)object).a) != null) {
                object = ((SearchManager)object).o();
                ((MMKV)object2).putString((String)object, string2);
            }
        }
    }

    private final String m() {
        String string2 = o.a.d();
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    private final String n() {
        String string2 = this.m();
        int n8 = string2.length();
        string2 = n8 == 0 ? this.b : "kv_kids_search_group";
        return string2;
    }

    private final String o() {
        String string2 = this.m();
        int n8 = string2.length();
        string2 = n8 == 0 ? this.c : "kv_kids_search_work";
        return string2;
    }

    private static final void q(SearchManager object, a a9) {
        object = ((SearchManager)object).l();
        a9.a((List)object);
    }

    public final void g(String object) {
        block4: {
            List list2;
            block7: {
                int n8;
                int n9;
                block5: {
                    block6: {
                        block3: {
                            Intrinsics.h(object, "keyword");
                            list2 = this.e;
                            n9 = list2.contains(object);
                            if (n9 == 0) break block3;
                            this.e.remove(object);
                            list2 = this.e;
                            list2.add(object);
                            break block4;
                        }
                        n9 = this.d;
                        int n10 = 1;
                        n8 = 30;
                        if (n9 == n10) break block5;
                        n10 = 2;
                        if (n9 == n10) break block6;
                        n10 = 3;
                        if (n9 == n10) break block5;
                        break block7;
                    }
                    list2 = this.e;
                    n9 = list2.size();
                    if (n9 >= n8) {
                        list2 = this.e;
                        list2.remove(0);
                    }
                    break block7;
                }
                if ((n9 = (list2 = this.e).size()) >= n8) {
                    list2 = this.e;
                    list2.remove(0);
                }
            }
            list2 = this.e;
            list2.add(object);
        }
        object = this.e;
        boolean bl = object.isEmpty();
        if (bl) {
            return;
        }
        object = new c(this);
        this.i((Runnable)object);
    }

    public final void j() {
        e e9 = new e(this);
        this.i(e9);
    }

    public final List l() {
        Object object;
        Object object2;
        int n8 = this.d;
        int n9 = 2;
        String string2 = null;
        Object object3 = "";
        if (n8 == n9) {
            object2 = this.a;
            if (object2 != null) {
                object = this.n();
                string2 = ((MMKV)object2).getString((String)object, (String)object3);
            }
        } else {
            object2 = this.a;
            if (object2 != null) {
                object = this.o();
                string2 = ((MMKV)object2).getString((String)object, (String)object3);
            }
        }
        object3 = lg.a.a;
        object2 = new StringBuilder();
        object = "findSearch";
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(string2);
        String string3 = ((StringBuilder)object2).toString();
        int n10 = 4;
        String string4 = "VS_SM";
        a$a.f((a$a)object3, string4, string3, false, n10, null);
        n8 = TextUtils.isEmpty(string2) ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(TextUtils.equals(string2, object2 = "{}") ? 1 : 0)) == 0) {
            object2 = new SearchManager$findSearch$list$type$1();
            object2 = ((TypeToken)object2).getType();
            object2 = com.blankj.utilcode.util.o.e(string2, (Type)object2);
            Intrinsics.e(object2);
            object2 = (List)object2;
        } else {
            object2 = new ArrayList();
        }
        object = object2;
        ((Collection)object2).isEmpty();
        this.e = object2;
        return object2;
    }

    public final void p(int n8, a a9) {
        Intrinsics.h(a9, "callback");
        this.d = n8;
        b b9 = new b(this, a9);
        this.i(b9);
    }
}

