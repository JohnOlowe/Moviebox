/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.util.c;
import com.transsion.moviedetail.view.a;
import com.transsion.moviedetail.view.u;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import ig.d;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import uh.b;
import uh.b$a;

public final class DetailSeasonTabView
extends RecyclerView {
    private u a;
    private Function2 b;
    private int c;

    public DetailSeasonTabView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DetailSeasonTabView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DetailSeasonTabView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.c = -1;
        this.b();
    }

    public static /* synthetic */ void a(DetailSeasonTabView detailSeasonTabView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DetailSeasonTabView.c(detailSeasonTabView, baseQuickAdapter, view, n8);
    }

    private final void b() {
        Object object = new u();
        Object object2 = new a(this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        this.a = object;
        object2 = this.getContext();
        object = new LinearLayoutManager((Context)object2, 0, false);
        this.setLayoutManager((RecyclerView$m)object);
        int n8 = dk.a.b(12);
        object = new d(n8);
        this.addItemDecoration((RecyclerView$l)object);
        object = this.a;
        this.setAdapter((RecyclerView$Adapter)object);
    }

    private static final void c(DetailSeasonTabView object, BaseQuickAdapter baseQuickAdapter, View object2, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        String string2 = "view";
        Intrinsics.h(object2, string2);
        object2 = com.transsion.baseui.util.c.a;
        int n9 = 999001;
        long l8 = 500L;
        boolean n10 = ((c)object2).a(n9, l8);
        if (n10) {
            return;
        }
        int n11 = ((DetailSeasonTabView)object).c;
        if (n8 == n11) {
            return;
        }
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n12 = R$string.no_network_tips;
            ((b$a)object).d(n12);
            return;
        }
        super.d(baseQuickAdapter, n8, true);
        ((RecyclerView)object).smoothScrollToPosition(n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d(BaseQuickAdapter object, int n8, boolean bl) {
        boolean bl2;
        Object object2;
        int n9;
        Object object3;
        block11: {
            Throwable throwable2;
            block10: {
                Boolean bl3;
                object3 = null;
                try {
                    n9 = this.c;
                    object2 = ((BaseQuickAdapter)object).getItem(n9);
                }
                catch (Throwable throwable2) {
                    break block10;
                }
                bl2 = object2 instanceof ResourcesSeason;
                if (bl2) {
                    object2 = (ResourcesSeason)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    bl2 = false;
                    bl3 = null;
                    ((ResourcesSeason)object2).setSelected(false);
                }
                n9 = this.c;
                bl3 = Boolean.FALSE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n9, bl3);
                break block11;
            }
            throwable2.printStackTrace();
        }
        object2 = ((BaseQuickAdapter)object).getItem(n8);
        bl2 = object2 instanceof ResourcesSeason;
        if (bl2) {
            object3 = object2;
            object3 = (ResourcesSeason)object2;
        }
        if (object3 != null) {
            n9 = 1;
            ((ResourcesSeason)object3).setSelected(n9 != 0);
        }
        object2 = Boolean.TRUE;
        ((RecyclerView$Adapter)object).notifyItemChanged(n8, object2);
        if (object3 != null) {
            this.c = n8;
            if (bl && (object = this.b) != null) {
                Integer n10 = n8;
                object.invoke(n10, object3);
            }
        }
    }

    public final void selectSeason(int n8) {
        Object object = this.a;
        if (object == null) {
            return;
        }
        int n9 = -1;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n10;
            object = object.iterator();
            int n11 = 0;
            while ((n10 = object.hasNext()) != 0) {
                ResourcesSeason resourcesSeason = (ResourcesSeason)object.next();
                n10 = resourcesSeason.getSe();
                if (n10 == n8) {
                    n9 = n11;
                    break;
                }
                ++n11;
            }
        }
        if (n9 < 0) {
            return;
        }
        u u8 = this.a;
        if (u8 != null) {
            this.d(u8, n9, false);
        }
    }

    public final void setContentData(List object, Integer object2) {
        Intrinsics.h(object, "list");
        this.c = 0;
        Object object3 = object;
        object3 = ((Iterable)object).iterator();
        boolean bl = object3.hasNext();
        if (bl) {
            object3 = (ResourcesSeason)object3.next();
            bl = true;
            ((ResourcesSeason)object3).setSelected(bl);
            object3 = Unit.a;
        } else {
            object3 = null;
        }
        if (object3 != null) {
            object3 = this.a;
            if (object3 != null) {
                ((u)object3).E1((Integer)object2);
            }
            if ((object2 = this.a) != null) {
                object = (Collection)object;
                ((BaseQuickAdapter)object2).n1((Collection)object);
            }
            return;
        }
        object = new NoSuchElementException("No element of the collection was transformed to a non-null value.");
        throw object;
    }

    public final void setItemClickListener(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.b = function2;
    }
}

