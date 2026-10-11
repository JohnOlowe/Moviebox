package com.transsion.publish.view.operation;

import ak.g;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.h;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.GroupBean;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.c;
import op.e;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001d\u0010!J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010\u001eJ\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010\u001eJ+\u0010)\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010(\u001a\u00020\u001f¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b+\u0010$J\u0015\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010$J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u0010$R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010BR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\bN\u0010BR\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010Q¨\u0006W"}, d2 = {"Lcom/transsion/publish/view/operation/OperationBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/transsion/publish/adapter/a;", "listener", "", "setClickListener", "(Lcom/transsion/publish/adapter/a;)V", "publish", "Lcom/transsion/publish/api/GroupBean;", "groupBean", "Lcom/transsion/moviedetailapi/bean/Subject;", "mSubject", "init", "(ILcom/transsion/publish/api/GroupBean;Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "Lcom/transsion/publish/view/operation/OperationBean;", "getData", "()Ljava/util/List;", "", "getSelectItem", "resetItem", "()V", "", "link", "(Z)V", "item", "selectItem", "(I)V", "setPhotoStatus", "setVideoStatus", "list", "state", "setItemState", "(ILjava/util/List;Z)V", "selectItems", "inputNum", "updateInputNum", "textColor", "setInputLimitColor", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rv", "b", "Landroid/content/Context;", "mContext", "c", "Lcom/transsion/publish/adapter/a;", "Lop/e;", "d", "Lop/e;", "adapter", "e", "I", "f", "Landroid/widget/FrameLayout;", "ffPut", "g", "Z", "isLink", "h", "Landroidx/appcompat/widget/AppCompatTextView;", "i", "Landroidx/appcompat/widget/AppCompatTextView;", "tvInputNum", "j", "DESC_MAX", "k", "Ljava/util/List;", "items", "l", "enables", "m", "disables", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class OperationBarView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView f59627a;

    /* renamed from: b  reason: collision with root package name */
    private Context f59628b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public com.transsion.publish.adapter.a f59629c;

    /* renamed from: d  reason: collision with root package name */
    private e f59630d;

    /* renamed from: e  reason: collision with root package name */
    private int f59631e;

    /* renamed from: f  reason: collision with root package name */
    private FrameLayout f59632f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f59633g;

    /* renamed from: h  reason: collision with root package name */
    private int f59634h;

    /* renamed from: i  reason: collision with root package name */
    private AppCompatTextView f59635i;

    /* renamed from: j  reason: collision with root package name */
    private final int f59636j;

    /* renamed from: k  reason: collision with root package name */
    private List f59637k;

    /* renamed from: l  reason: collision with root package name */
    private List f59638l;

    /* renamed from: m  reason: collision with root package name */
    private List f59639m;

    /* compiled from: source */
    public static final class a implements op.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OperationBarView f59640a;

        a(OperationBarView operationBarView) {
            this.f59640a = operationBarView;
        }

        public void a(OperationBean operationBean, int i11) {
            com.transsion.publish.adapter.a access$getListener$p;
            Intrinsics.h(operationBean, WebConstants.FIELD_ITEM);
            if (!operationBean.getStatus() && i11 != 0) {
                return;
            }
            if (operationBean.getStatus() || this.f59640a.getSelectItem().get(0).intValue() != 1) {
                RecyclerView rv2 = this.f59640a.getRv();
                if (rv2 != null) {
                    KeyboardUtils.e(rv2);
                }
                int type = operationBean.getType();
                if (type == 0) {
                    com.transsion.publish.adapter.a access$getListener$p2 = this.f59640a.f59629c;
                    if (access$getListener$p2 != null) {
                        Context context = this.f59640a.getContext();
                        Intrinsics.g(context, "getContext(...)");
                        access$getListener$p2.startPhoto(context);
                    }
                } else if (type == 1) {
                    com.transsion.publish.adapter.a access$getListener$p3 = this.f59640a.f59629c;
                    if (access$getListener$p3 != null) {
                        Context context2 = this.f59640a.getContext();
                        Intrinsics.g(context2, "getContext(...)");
                        access$getListener$p3.startVideo(context2);
                    }
                } else if (type == 2) {
                    com.transsion.publish.adapter.a access$getListener$p4 = this.f59640a.f59629c;
                    if (access$getListener$p4 != null) {
                        Context context3 = this.f59640a.getContext();
                        Intrinsics.g(context3, "getContext(...)");
                        access$getListener$p4.startAudio(context3);
                    }
                } else if (type == 3) {
                    com.transsion.publish.adapter.a access$getListener$p5 = this.f59640a.f59629c;
                    if (access$getListener$p5 != null) {
                        Context context4 = this.f59640a.getContext();
                        Intrinsics.g(context4, "getContext(...)");
                        access$getListener$p5.startWork(context4);
                    }
                } else if (type == 4) {
                    com.transsion.publish.adapter.a access$getListener$p6 = this.f59640a.f59629c;
                    if (access$getListener$p6 != null) {
                        Context context5 = this.f59640a.getContext();
                        Intrinsics.g(context5, "getContext(...)");
                        access$getListener$p6.startLink(context5);
                    }
                } else if (type == 6) {
                    com.transsion.publish.adapter.a access$getListener$p7 = this.f59640a.f59629c;
                    if (access$getListener$p7 != null) {
                        Context context6 = this.f59640a.getContext();
                        Intrinsics.g(context6, "getContext(...)");
                        access$getListener$p7.startGroup(context6);
                    }
                } else if (type == 8 && (access$getListener$p = this.f59640a.f59629c) != null) {
                    Context context7 = this.f59640a.getContext();
                    Intrinsics.g(context7, "getContext(...)");
                    access$getListener$p.startLocation(context7);
                }
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationBarView(Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void b(OperationBarView operationBarView, View view) {
        com.transsion.publish.adapter.a aVar = operationBarView.f59629c;
        if (aVar != null) {
            Context context = operationBarView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.put(context);
        }
    }

    public final List<OperationBean> getData() {
        List<OperationBean> h11;
        e eVar = this.f59630d;
        if (eVar == null || (h11 = eVar.h()) == null) {
            return new ArrayList();
        }
        return h11;
    }

    public final RecyclerView getRv() {
        return this.f59627a;
    }

    public final List<Integer> getSelectItem() {
        List<OperationBean> h11;
        ArrayList arrayList = new ArrayList();
        e eVar = this.f59630d;
        if (!(eVar == null || (h11 = eVar.h()) == null)) {
            for (OperationBean operationBean : h11) {
                if (operationBean.getStatus() && operationBean.getType() != 3) {
                    arrayList.add(Integer.valueOf(operationBean.getType()));
                }
            }
        }
        return arrayList;
    }

    public final void init(int i11, GroupBean groupBean, Subject subject) {
        int indexOf;
        int indexOf2;
        this.f59631e = i11;
        this.f59637k.clear();
        this.f59638l.clear();
        this.f59639m.clear();
        this.f59637k.add(0);
        this.f59637k.add(1);
        this.f59638l.add(Integer.valueOf(R$drawable.icon_post_select_image));
        this.f59638l.add(Integer.valueOf(R$drawable.icon_post_video));
        this.f59639m.add(Integer.valueOf(R$drawable.icon_post_select_image_unable));
        this.f59639m.add(Integer.valueOf(R$drawable.icon_post_video_unable));
        g gVar = g.f50097a;
        if (!gVar.b()) {
            this.f59637k.add(3);
            this.f59638l.add(Integer.valueOf(R$drawable.icon_post_select_subject));
            this.f59639m.add(Integer.valueOf(R$drawable.icon_post_select_subject));
        }
        this.f59637k.add(6);
        this.f59637k.add(8);
        this.f59638l.add(Integer.valueOf(R$drawable.icon_post_group));
        this.f59638l.add(Integer.valueOf(R$drawable.icon_post_location));
        this.f59639m.add(Integer.valueOf(R$drawable.icon_post_group));
        this.f59639m.add(Integer.valueOf(R$drawable.icon_post_location));
        if (groupBean != null && (indexOf2 = this.f59637k.indexOf(6)) >= 0 && indexOf2 < this.f59638l.size() && indexOf2 < this.f59639m.size()) {
            this.f59637k.remove(indexOf2);
            this.f59638l.remove(indexOf2);
            this.f59639m.remove(indexOf2);
        }
        if (subject != null && !gVar.b() && (indexOf = this.f59637k.indexOf(3)) >= 0 && indexOf < this.f59638l.size() && indexOf < this.f59639m.size()) {
            this.f59637k.remove(indexOf);
            this.f59638l.remove(indexOf);
            this.f59639m.remove(indexOf);
        }
        ArrayList arrayList = new ArrayList();
        List list = this.f59637k;
        if (list != null) {
            int i12 = 0;
            for (Object next : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                int intValue = ((Number) next).intValue();
                if (i11 != 1) {
                    if (i11 == 2) {
                        arrayList.add(new OperationBean(intValue, ((Number) this.f59638l.get(i12)).intValue(), ((Number) this.f59639m.get(i12)).intValue()));
                    }
                } else if (!(intValue == 2 || intValue == 3)) {
                    arrayList.add(new OperationBean(intValue, ((Number) this.f59638l.get(i12)).intValue(), ((Number) this.f59639m.get(i12)).intValue()));
                }
                i12 = i13;
            }
        }
        e eVar = new e();
        this.f59630d = eVar;
        eVar.addData(arrayList);
        RecyclerView recyclerView = this.f59627a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.f59627a;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f59630d);
        }
        e eVar2 = this.f59630d;
        if (eVar2 != null) {
            eVar2.l(new a(this));
        }
        FrameLayout frameLayout = this.f59632f;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new c(this));
        }
    }

    public final void resetItem() {
        resetItem(false);
    }

    public final void selectItem(int i11) {
        List h11;
        int i12;
        e eVar = this.f59630d;
        if (eVar != null && (h11 = eVar.h()) != null && i11 < h11.size()) {
            OperationBean operationBean = (OperationBean) h11.get(i11);
            if (operationBean != null) {
                i12 = operationBean.getType();
            } else {
                i12 = -1;
            }
            this.f59634h = i12;
            if (i12 == 0) {
                setItemState(0, h11, true);
                setItemState(1, h11, false);
                setItemState(2, h11, false);
            } else if (i12 == 1) {
                setItemState(1, h11, true);
                setItemState(0, h11, false);
                setItemState(2, h11, false);
            } else if (i12 == 2) {
                setItemState(2, h11, true);
                setItemState(1, h11, false);
                setItemState(0, h11, false);
                setItemState(4, h11, false);
            } else if (i12 == 4) {
                this.f59633g = true;
                setItemState(4, h11, true);
                setItemState(2, h11, false);
            }
            e eVar2 = this.f59630d;
            if (eVar2 != null) {
                eVar2.notifyDataSetChanged();
            }
        }
    }

    public final void selectItems(int i11) {
        List<OperationBean> h11;
        e eVar = this.f59630d;
        if (eVar != null && (h11 = eVar.h()) != null) {
            for (OperationBean operationBean : h11) {
                int type = operationBean.getType();
                boolean z10 = false;
                if (type != 0) {
                    if (type != 1) {
                        if (type != 2) {
                            if (type == 4) {
                                if (i11 == operationBean.getType()) {
                                    if (operationBean.getType() != 2) {
                                        z10 = true;
                                    }
                                    operationBean.setStatus(z10);
                                } else {
                                    if (i11 != 2) {
                                        z10 = true;
                                    }
                                    operationBean.setStatus(z10);
                                }
                            }
                        } else if (i11 == operationBean.getType()) {
                            if (!(operationBean.getType() == 0 || operationBean.getType() == 1 || operationBean.getType() == 4)) {
                                z10 = true;
                            }
                            operationBean.setStatus(z10);
                        } else {
                            operationBean.setStatus(false);
                        }
                    } else if (i11 == operationBean.getType()) {
                        if (!(operationBean.getType() == 0 || operationBean.getType() == 2)) {
                            z10 = true;
                        }
                        operationBean.setStatus(z10);
                    } else {
                        operationBean.setStatus(false);
                    }
                } else if (i11 == operationBean.getType()) {
                    if (!(operationBean.getType() == 1 || operationBean.getType() == 2)) {
                        z10 = true;
                    }
                    operationBean.setStatus(z10);
                } else {
                    operationBean.setStatus(false);
                }
            }
            e eVar2 = this.f59630d;
            if (eVar2 != null) {
                eVar2.notifyDataSetChanged();
            }
        }
    }

    public final void setClickListener(com.transsion.publish.adapter.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f59629c = aVar;
    }

    public final void setInputLimitColor(int i11) {
        AppCompatTextView appCompatTextView = this.f59635i;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(h.a(i11));
        }
    }

    public final void setItemState(int i11, List<OperationBean> list, boolean z10) {
        Intrinsics.h(list, "list");
        for (OperationBean operationBean : list) {
            if (i11 == operationBean.getType()) {
                operationBean.setStatus(z10);
            }
        }
    }

    public final void setPhotoStatus() {
        List h11;
        e eVar = this.f59630d;
        if (eVar != null && (h11 = eVar.h()) != null) {
            setItemState(0, h11, false);
            e eVar2 = this.f59630d;
            if (eVar2 != null) {
                eVar2.notifyDataSetChanged();
            }
        }
    }

    public final void setRv(RecyclerView recyclerView) {
        this.f59627a = recyclerView;
    }

    public final void setVideoStatus() {
        List h11;
        e eVar = this.f59630d;
        if (eVar != null && (h11 = eVar.h()) != null) {
            setItemState(1, h11, false);
            e eVar2 = this.f59630d;
            if (eVar2 != null) {
                eVar2.notifyDataSetChanged();
            }
        }
    }

    public final void updateInputNum(int i11) {
        AppCompatTextView appCompatTextView = this.f59635i;
        if (appCompatTextView != null) {
            int i12 = this.f59636j;
            appCompatTextView.setText(i11 + "/" + i12);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final void resetItem(boolean z10) {
        int i11;
        List<OperationBean> h11;
        e eVar = this.f59630d;
        if (!(eVar == null || (h11 = eVar.h()) == null)) {
            for (OperationBean status : h11) {
                status.setStatus(true);
            }
        }
        if (!this.f59633g || z10) {
            this.f59633g = false;
            if (!z10 || (i11 = this.f59634h) == -1 || i11 == 4) {
                e eVar2 = this.f59630d;
                if (eVar2 != null) {
                    eVar2.notifyDataSetChanged();
                    return;
                }
                return;
            }
            selectItem(i11);
            return;
        }
        selectItem(4);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationBarView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OperationBarView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationBarView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.h(context, "context");
        this.f59634h = -1;
        this.f59636j = 1000;
        this.f59637k = new ArrayList();
        this.f59638l = new ArrayList();
        this.f59639m = new ArrayList();
        this.f59628b = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.view_operation_layout, this);
        this.f59627a = (RecyclerView) inflate.findViewById(R$id.f59198rv);
        this.f59632f = (FrameLayout) inflate.findViewById(R$id.ff_put);
        this.f59635i = (AppCompatTextView) inflate.findViewById(R$id.tvInputNum);
    }
}
