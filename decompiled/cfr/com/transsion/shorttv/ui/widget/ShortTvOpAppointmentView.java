/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.m;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.adapter.q;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import ms.m0;

public final class ShortTvOpAppointmentView
extends ConstraintLayout {
    private final String a;
    private final OperateItem b;
    private final int c;
    private final boolean d;
    private final m0 e;
    private q f;
    private final SimpleDateFormat g;

    public ShortTvOpAppointmentView(String string2, OperateItem operateItem, int n8, boolean bl, Context context) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, null);
    }

    public ShortTvOpAppointmentView(String string2, OperateItem operateItem, int n8, boolean bl, Context context, AttributeSet attributeSet) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, attributeSet, 0);
    }

    public ShortTvOpAppointmentView(String object, OperateItem operateItem, int n8, boolean bl, Context context, AttributeSet object2, int n9) {
        Intrinsics.h(object, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object2, n9);
        this.a = object;
        this.b = operateItem;
        this.c = n8;
        this.d = bl;
        object2 = Locale.ENGLISH;
        Object object3 = new SimpleDateFormat("yyyy-MM-dd", (Locale)object2);
        this.g = object3;
        n8 = R$layout.short_tv_op_appointment;
        View.inflate(context, n8, this);
        object3 = m0.a(this);
        Intrinsics.g(object3, "bind(...)");
        this.e = object3;
        Object object4 = ((m0)object3).c;
        object2 = operateItem.getTitle();
        ((TextView)object4).setText((CharSequence)object2);
        int n10 = 1;
        n9 = 0;
        this.f = object4 = new q(0, (String)object, n10, null);
        object = ((m0)object3).b;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
        object3 = new LinearLayoutManager(context, 0, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        n8 = ((RecyclerView)object).getItemDecorationCount();
        if (n8 == 0) {
            int n11 = 2;
            float f9 = 8.0f;
            float f10 = 12.0f;
            object3 = new m(f9, 0.0f, f10, n11, null);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        }
        if ((object = operateItem.getSubjects()) == null) {
            object = new ArrayList();
        }
        object = this.h((List)object);
        ((BaseQuickAdapter)object4).n1((Collection)object);
        object = this.f;
        if (object != null) {
            ((q)object).Z1(operateItem);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List h(List object) {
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

    public final void updateData(OperateItem collection) {
        Intrinsics.h(collection, "item");
        Object object = this.f;
        if (object != null) {
            ((q)object).Z1((OperateItem)((Object)collection));
        }
        object = this.e.c;
        String string2 = ((OperateItem)((Object)collection)).getTitle();
        ((TextView)object).setText(string2);
        collection = ((OperateItem)((Object)collection)).getSubjects();
        if (collection == null) {
            collection = new Collection();
        }
        collection = this.h((List)collection);
        object = this.f;
        if (object != null) {
            collection = collection;
            ((BaseQuickAdapter)object).n1(collection);
        }
    }
}

