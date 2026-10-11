package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.m;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.adapter.q;
import com.transsion.web.api.WebConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.m0;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0012J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsion/shorttv/ui/widget/ShortTvOpAppointmentView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "pageName", "Lcom/transsion/shorttv/bean/OperateItem;", "item", "", "tabId", "", "isTablet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;I)V", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;)V", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/transsion/shorttv/bean/AppointSubject;", "list", "h", "(Ljava/util/List;)Ljava/util/List;", "", "updateData", "(Lcom/transsion/shorttv/bean/OperateItem;)V", "a", "Ljava/lang/String;", "b", "Lcom/transsion/shorttv/bean/OperateItem;", "c", "I", "d", "Z", "Lms/m0;", "e", "Lms/m0;", "viewBinding", "Lcom/transsion/shorttv/ui/adapter/q;", "f", "Lcom/transsion/shorttv/ui/adapter/q;", "mAdapter", "Ljava/text/SimpleDateFormat;", "g", "Ljava/text/SimpleDateFormat;", "dateFormat", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvOpAppointmentView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f65682a;

    /* renamed from: b  reason: collision with root package name */
    private final OperateItem f65683b;

    /* renamed from: c  reason: collision with root package name */
    private final int f65684c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f65685d;

    /* renamed from: e  reason: collision with root package name */
    private final m0 f65686e;

    /* renamed from: f  reason: collision with root package name */
    private q f65687f;

    /* renamed from: g  reason: collision with root package name */
    private final SimpleDateFormat f65688g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvOpAppointmentView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
        this.f65682a = str;
        this.f65683b = operateItem;
        this.f65684c = i11;
        this.f65685d = z10;
        this.f65688g = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        View.inflate(context, R$layout.short_tv_op_appointment, this);
        m0 a11 = m0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f65686e = a11;
        a11.f75872c.setText(operateItem.getTitle());
        q qVar = new q(0, str, 1, (DefaultConstructorMarker) null);
        this.f65687f = qVar;
        RecyclerView recyclerView = a11.f75871b;
        recyclerView.setAdapter(qVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new m(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        List subjects = operateItem.getSubjects();
        qVar.n1(h(subjects == null ? new ArrayList() : subjects));
        q qVar2 = this.f65687f;
        if (qVar2 != null) {
            qVar2.Z1(operateItem);
        }
    }

    private final List h(List list) {
        Date date = new Date();
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppointSubject appointSubject = (AppointSubject) it.next();
                SimpleDateFormat simpleDateFormat = this.f65688g;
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

    public final void updateData(OperateItem operateItem) {
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        q qVar = this.f65687f;
        if (qVar != null) {
            qVar.Z1(operateItem);
        }
        this.f65686e.f75872c.setText(operateItem.getTitle());
        List subjects = operateItem.getSubjects();
        if (subjects == null) {
            subjects = new ArrayList();
        }
        List h11 = h(subjects);
        q qVar2 = this.f65687f;
        if (qVar2 != null) {
            qVar2.n1(h11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvOpAppointmentView(String str, OperateItem operateItem, int i11, boolean z10, Context context) {
        this(str, operateItem, i11, z10, context, (AttributeSet) null);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvOpAppointmentView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet) {
        this(str, operateItem, i11, z10, context, attributeSet, 0);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }
}
