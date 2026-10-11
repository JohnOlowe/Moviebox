/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.e;
import com.transsion.home.adapter.suboperate.provider.b;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseItemProvider {
    private final Function1 e;
    private final int f;
    private final SimpleDateFormat g;

    public c(Function1 object, int n8) {
        Intrinsics.h(object, "onAppointmentCLick");
        this.e = object;
        this.f = n8;
        Locale locale = Locale.ENGLISH;
        this.g = object = new SimpleDateFormat("yyyy-MM-dd", locale);
    }

    private static final void A(c object, OperateItem operateItem) {
        Object object2 = ((BaseItemProvider)object).g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            object2.remove(operateItem);
        }
        if ((object = ((BaseItemProvider)object).g()) != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List B(List object) {
        boolean bl;
        ArrayList<Object> arrayList;
        Date date;
        block4: {
            date = new Date();
            arrayList = new ArrayList<Object>();
            try {
                object = object.iterator();
                break block4;
            }
            catch (Exception exception) {}
            exception.printStackTrace();
            return arrayList;
        }
        while (bl = object.hasNext()) {
            boolean bl2;
            boolean bl3;
            Object object2 = object.next();
            object2 = (AppointSubject)object2;
            Cloneable cloneable = this.g;
            String string2 = ((AppointSubject)object2).getAppointmentDate();
            if (string2 == null) {
                string2 = "";
            }
            if ((cloneable = ((DateFormat)cloneable).parse(string2)) == null || (bl3 = ((Date)cloneable).after(date)) != (bl2 = true)) continue;
            arrayList.add(object2);
        }
        return arrayList;
    }

    public static /* synthetic */ void y(c c9, OperateItem operateItem) {
        c.A(c9, operateItem);
    }

    public int l() {
        return PostItemType.APPOINTMENT_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_appointment;
    }

    public void z(BaseViewHolder object, OperateItem operateItem) {
        e e9;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n8 = R$id.sub_operation_appointment_title;
        Object object2 = (TextView)((BaseViewHolder)object).getView(n8);
        Collection collection = operateItem.getTitle();
        ((TextView)object2).setText((CharSequence)((Object)collection));
        n8 = R$id.sub_operation_appointment_recycle;
        object2 = (RecyclerView)((BaseViewHolder)object).getView(n8);
        Function1 function1 = this.e;
        int n9 = this.f;
        int n10 = 1;
        collection = e9;
        e9 = new e(0, function1, n9, operateItem, n10, null);
        ((RecyclerView)object2).setAdapter(e9);
        Object object3 = this.k();
        float f9 = 0.0f;
        function1 = null;
        collection = new Collection((Context)object3, 0, false);
        boolean bl = true;
        ((RecyclerView$m)((Object)collection)).setItemPrefetchEnabled(bl);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)((Object)collection));
        int n11 = ((RecyclerView)object2).getItemDecorationCount();
        if (n11 == 0) {
            n10 = 2;
            f9 = 8.0f;
            n9 = 0;
            float f10 = 12.0f;
            object3 = collection;
            collection = new Collection(f9, 0.0f, f10, n10, null);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)((Object)collection));
        }
        if ((object2 = operateItem.getSubjects()) == null) {
            object2 = new ArrayList();
        }
        object2 = this.B((List)object2);
        collection = object2;
        collection = (Collection)object2;
        e9.n1(collection);
        n8 = object2.isEmpty() ? 1 : 0;
        if (n8 != 0) {
            object = ((RecyclerView$b0)object).itemView;
            object2 = new b(this, operateItem);
            ((View)object).post((Runnable)object2);
        }
    }
}

