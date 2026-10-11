/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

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
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.ui.adapter.n;
import com.transsion.shorttv_pugc.ui.adapter.provider.e;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends BaseItemProvider {
    private final String e;
    private final SimpleDateFormat f;

    public f(String object) {
        Intrinsics.h(object, "pageName");
        this.e = object;
        Locale locale = Locale.ENGLISH;
        this.f = object = new SimpleDateFormat("yyyy-MM-dd", locale);
    }

    private static final void A(f object, OperateItem operateItem) {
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
            Cloneable cloneable = this.f;
            String string2 = ((AppointSubject)object2).getAppointmentDate();
            if (string2 == null) {
                string2 = "";
            }
            if ((cloneable = ((DateFormat)cloneable).parse(string2)) == null || (bl3 = ((Date)cloneable).after(date)) != (bl2 = true)) continue;
            arrayList.add(object2);
        }
        return arrayList;
    }

    public static /* synthetic */ void y(f f9, OperateItem operateItem) {
        com.transsion.shorttv_pugc.ui.adapter.provider.f.A(f9, operateItem);
    }

    public int l() {
        return ShortTvItemType.APPOINTMENT_LIST.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_op_appointment;
    }

    public void z(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n8 = R$id.sub_operation_appointment_title;
        Object object2 = (TextView)((BaseViewHolder)object).getView(n8);
        Object object3 = operateItem.getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        n8 = R$id.sub_operation_appointment_recycle;
        object2 = (RecyclerView)((BaseViewHolder)object).getView(n8);
        Collection collection = this.e;
        int n9 = 1;
        float f9 = 0.0f;
        object3 = new n(0, (String)((Object)collection), n9, null);
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        Object object4 = this.k();
        collection = new Collection((Context)object4, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)((Object)collection));
        int n10 = ((RecyclerView)object2).getItemDecorationCount();
        if (n10 == 0) {
            int n11 = 2;
            f9 = 8.0f;
            float f10 = 12.0f;
            object4 = collection;
            collection = new Collection(f9, 0.0f, f10, n11, null);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)((Object)collection));
        }
        if ((object2 = operateItem.getSubjects()) == null) {
            object2 = new ArrayList();
        }
        object2 = this.B((List)object2);
        collection = object2;
        collection = (Collection)object2;
        ((BaseQuickAdapter)object3).n1(collection);
        n8 = object2.isEmpty() ? 1 : 0;
        if (n8 != 0) {
            object = ((RecyclerView$b0)object).itemView;
            object2 = new e(this, operateItem);
            ((View)object).post((Runnable)object2);
        }
    }
}

