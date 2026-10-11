package com.transsion.shorttv.ui.adapter.provider;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.m;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.ui.adapter.q;
import com.transsion.web.api.WebConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f65388e;

    /* renamed from: f  reason: collision with root package name */
    private final SimpleDateFormat f65389f = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

    public i(String str) {
        Intrinsics.h(str, "pageName");
        this.f65388e = str;
    }

    /* access modifiers changed from: private */
    public static final void A(i iVar, OperateItem operateItem) {
        List<Object> data;
        BaseProviderMultiAdapter g11 = iVar.g();
        if (!(g11 == null || (data = g11.getData()) == null)) {
            data.remove(operateItem);
        }
        BaseProviderMultiAdapter g12 = iVar.g();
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
                SimpleDateFormat simpleDateFormat = this.f65389f;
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
        return ShortTvItemType.APPOINTMENT_LIST.ordinal();
    }

    public int m() {
        return R$layout.short_tv_op_appointment;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.sub_operation_appointment_title)).setText(operateItem.getTitle());
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_appointment_recycle);
        q qVar = new q(0, this.f65388e, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(qVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(k(), 0, false));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new m(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        List subjects = operateItem.getSubjects();
        if (subjects == null) {
            subjects = new ArrayList();
        }
        List B = B(subjects);
        qVar.n1(B);
        if (B.isEmpty()) {
            baseViewHolder.itemView.post(new h(this, operateItem));
        }
    }
}
