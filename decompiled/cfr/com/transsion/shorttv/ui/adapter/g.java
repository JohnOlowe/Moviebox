/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.shorttv.ui.adapter.f;
import com.transsion.shorttv.ui.adapter.g$a;
import com.transsion.shorttv.ui.adapter.j;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import java.util.Collection;
import java.util.List;
import js.e;
import js.k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class g
extends BaseProviderMultiAdapter
implements i {
    public static final g$a G;
    public static final int H = 1;
    public static final int I = 2;

    static {
        g$a g$a;
        G = g$a = new g$a(null);
    }

    public g(List object, ShortTvDetailListFragment shortTvDetailListFragment, boolean bl, String string2, String string3, boolean bl2) {
        Intrinsics.h(object, "dataList");
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        object = CollectionsKt.U0((Collection)object);
        super((List)object);
        object = new j(shortTvDetailListFragment, bl, string2, string3, bl2);
        this.F1((BaseItemProvider)object);
        object = new f();
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ g(List list2, ShortTvDetailListFragment shortTvDetailListFragment, boolean bl, String string2, String string3, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x20) != 0) {
            bl2 = false;
        }
        this(list2, shortTvDetailListFragment, bl, string2, string3, bl2);
    }

    public static /* synthetic */ e R1(g g9, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        return g9.Q1(n8, bl);
    }

    public static /* synthetic */ int T1(g g9, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        return g9.S1(n8, bl);
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = CollectionsKt.l0((List)object, n8);
        int n9 = object instanceof e;
        n9 = n9 != 0 ? 1 : 2;
        return n9;
    }

    public final e Q1(int n8, boolean bl) {
        List list2;
        block5: {
            Object object;
            list2 = this.getData();
            int n9 = list2.size();
            if (n9 >= n8) {
                if (!bl && n8 != 0) {
                    object = this.getData();
                    n9 = n8 + -1;
                    object = (k)CollectionsKt.l0((List)object, n9);
                } else {
                    object = (k)CollectionsKt.l0(this.getData(), n8);
                }
                n9 = object instanceof e;
                if (n9 != 0 && (n9 = ((e)(object = (e)object)).c()) == n8) {
                    return object;
                }
            }
            object = ((Iterable)this.getData()).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                int n10;
                list2 = object.next();
                Object object2 = list2;
                object2 = (k)((Object)list2);
                boolean bl2 = object2 instanceof e;
                if (!bl2 || (n10 = ((e)(object2 = (e)object2)).c()) != n8) continue;
                break block5;
            }
            n9 = 0;
            list2 = null;
        }
        return (e)((Object)list2);
    }

    public final int S1(int n8, boolean n9) {
        int n10;
        block7: {
            int n11;
            Object object;
            List list2 = this.getData();
            n10 = list2.size();
            if (n10 >= n8) {
                if (n9 == 0 && n8 != 0) {
                    object = this.getData();
                    n10 = n8 + -1;
                    n11 = (object = (k)CollectionsKt.l0((List)object, n10)) instanceof e;
                    if (n11 != 0 && (n9 = ((e)(object = (e)object)).c()) == n8) {
                        return n10;
                    }
                } else {
                    object = (k)CollectionsKt.l0(this.getData(), n8);
                    n10 = object instanceof e;
                    if (n10 != 0 && (n9 = ((e)(object = (e)object)).c()) == n8) {
                        return n8;
                    }
                }
            }
            object = this.getData().iterator();
            n10 = 0;
            list2 = null;
            while ((n11 = object.hasNext()) != 0) {
                k k8 = (k)object.next();
                boolean bl = k8 instanceof e;
                if (!bl || (n11 = ((e)(k8 = (e)k8)).c()) != n8) {
                    ++n10;
                    continue;
                }
                break block7;
            }
            n10 = -1;
        }
        return n10;
    }

    public r6.f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        r6.f f9 = new r6.f(baseQuickAdapter);
        return f9;
    }
}

