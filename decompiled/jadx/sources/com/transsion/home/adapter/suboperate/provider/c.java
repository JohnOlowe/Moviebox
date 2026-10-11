package com.transsion.home.adapter.suboperate.provider;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.e;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ig.f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Function1 f53687e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53688f;

    /* renamed from: g  reason: collision with root package name */
    private final SimpleDateFormat f53689g = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

    public c(Function1 function1, int i11) {
        Intrinsics.h(function1, "onAppointmentCLick");
        this.f53687e = function1;
        this.f53688f = i11;
    }

    /* access modifiers changed from: private */
    public static final void A(c cVar, OperateItem operateItem) {
        List<Object> data;
        BaseProviderMultiAdapter g11 = cVar.g();
        if (!(g11 == null || (data = g11.getData()) == null)) {
            data.remove(operateItem);
        }
        BaseProviderMultiAdapter g12 = cVar.g();
        if (g12 != null) {
            g12.notifyDataSetChanged();
        }
    }

    private final List B(List list) {
        Date date = new Date();
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppointSubject appointSubject = (AppointSubject) it.next();
                SimpleDateFormat simpleDateFormat = this.f53689g;
                String appointmentDate = appointSubject.getAppointmentDate();
                if (appointmentDate == null) {
                    appointmentDate = "";
                }
                Date parse = simpleDateFormat.parse(appointmentDate);
                if (parse != null && parse.after(date)) {
                    arrayList.add(appointSubject);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return arrayList;
    }

    public int l() {
        return PostItemType.APPOINTMENT_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_appointment;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.sub_operation_appointment_title)).setText(operateItem.getTitle());
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_appointment_recycle);
        e eVar = new e(0, this.f53687e, this.f53688f, operateItem, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(eVar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        List subjects = operateItem.getSubjects();
        if (subjects == null) {
            subjects = new ArrayList();
        }
        List B = B(subjects);
        eVar.n1(B);
        if (B.isEmpty()) {
            baseViewHolder.itemView.post(new b(this, operateItem));
        }
    }
}
