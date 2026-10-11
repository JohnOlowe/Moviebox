/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.adapter.e$a;
import com.transsion.shorttv_pugc.ui.adapter.g;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.i;
import r6.l;

public final class e
extends BaseProviderMultiAdapter
implements i,
l {
    public static final e$a G;
    public static final int H = 1;
    public static final int I = 2;

    static {
        e$a e$a;
        G = e$a = new e$a(null);
    }

    public e(List object, ShortTvDetailListFragment shortTvDetailListFragment, boolean bl, String string2, String string3, boolean bl2) {
        Intrinsics.h(object, "dataList");
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        object = CollectionsKt.U0((Collection)object);
        super((List)object);
        object = new g(shortTvDetailListFragment, bl, string2, string3, bl2);
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ e(List list2, ShortTvDetailListFragment shortTvDetailListFragment, boolean bl, String string2, String string3, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x20) != 0) {
            bl2 = false;
        }
        this(list2, shortTvDetailListFragment, bl, string2, string3, bl2);
    }

    public static /* synthetic */ ShorttvModel$UGCVideo R1(e e9, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        return e9.Q1(n8, bl);
    }

    public static /* synthetic */ int T1(e e9, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        return e9.S1(n8, bl);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }

    public final ShorttvModel$UGCVideo Q1(int n8, boolean bl) {
        List list2;
        block5: {
            Object object;
            list2 = this.getData();
            int n9 = list2.size();
            if (n9 >= n8) {
                if (!bl && n8 != 0) {
                    object = this.getData();
                    n9 = n8 + -1;
                    object = (ShorttvModel$UGCVideo)CollectionsKt.l0((List)object, n9);
                } else {
                    object = (ShorttvModel$UGCVideo)CollectionsKt.l0(this.getData(), n8);
                }
                if (object != null && (n9 = ((ShorttvModel$UGCVideo)object).getEp()) == n8) {
                    return object;
                }
            }
            object = ((Iterable)this.getData()).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                list2 = object.next();
                Object object2 = list2;
                object2 = (ShorttvModel$UGCVideo)((Object)list2);
                int n10 = ((ShorttvModel$UGCVideo)object2).getEp();
                if (n10 != n8) continue;
                break block5;
            }
            n9 = 0;
            list2 = null;
        }
        return (ShorttvModel$UGCVideo)((Object)list2);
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
                    if ((object = (ShorttvModel$UGCVideo)CollectionsKt.l0((List)object, n10)) != null && (n9 = ((ShorttvModel$UGCVideo)object).getEp()) == n8) {
                        return n10;
                    }
                } else {
                    object = (ShorttvModel$UGCVideo)CollectionsKt.l0(this.getData(), n8);
                    if (object != null && (n9 = ((ShorttvModel$UGCVideo)object).getEp()) == n8) {
                        return n8;
                    }
                }
            }
            object = this.getData().iterator();
            n10 = 0;
            list2 = null;
            while ((n11 = object.hasNext()) != 0) {
                ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object.next();
                n11 = shorttvModel$UGCVideo.getEp();
                if (n11 != n8) {
                    ++n10;
                    continue;
                }
                break block7;
            }
            n10 = -1;
        }
        return n10;
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        f f9 = new f(baseQuickAdapter);
        return f9;
    }

    public r6.g f(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        r6.g g9 = new r6.g(baseQuickAdapter);
        return g9;
    }
}

