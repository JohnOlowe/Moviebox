package com.transsion.publish.view.operation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.i;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001a\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\rJ\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\"¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\rJ\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J+\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010(\u001a\u00020\u001d¢\u0006\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010.R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010?\u001a\u0002088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010C\u001a\u0002088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R\"\u0010G\u001a\u0002088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010:\u001a\u0004\bE\u0010<\"\u0004\bF\u0010>R\"\u0010K\u001a\u0002088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bH\u0010:\u001a\u0004\bI\u0010<\"\u0004\bJ\u0010>R\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u00107R\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u00107R\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u00107¨\u0006R"}, d2 = {"Lcom/transsion/publish/view/operation/OperationVerticalBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "b", "()V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;)V", "", "Lcom/transsion/publish/view/operation/OperationBean;", "list", "Lcom/transsion/publish/adapter/a;", "listener", "setData", "(Ljava/util/List;Lcom/transsion/publish/adapter/a;)V", "show", "hide", "Landroid/view/MotionEvent;", "event", "", "onTouchEvents", "(Landroid/view/MotionEvent;)Z", "getData", "()Ljava/util/List;", "", "getSelectItem", "resetItem", "item", "selectItem", "(I)V", "state", "setItemState", "(ILjava/util/List;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/content/Context;", "mContext", "c", "Lcom/transsion/publish/adapter/a;", "Lop/i;", "d", "Lop/i;", "adapter", "e", "Ljava/util/List;", "", "f", "F", "getX1", "()F", "setX1", "(F)V", "x1", "g", "getX2", "setX2", "x2", "h", "getY1", "setY1", "y1", "i", "getY2", "setY2", "y2", "j", "items", "k", "enables", "l", "disables", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class OperationVerticalBarView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView f59641a;

    /* renamed from: b  reason: collision with root package name */
    private Context f59642b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public com.transsion.publish.adapter.a f59643c;

    /* renamed from: d  reason: collision with root package name */
    private i f59644d;

    /* renamed from: e  reason: collision with root package name */
    private List f59645e;

    /* renamed from: f  reason: collision with root package name */
    private float f59646f;

    /* renamed from: g  reason: collision with root package name */
    private float f59647g;

    /* renamed from: h  reason: collision with root package name */
    private float f59648h;

    /* renamed from: i  reason: collision with root package name */
    private float f59649i;

    /* renamed from: j  reason: collision with root package name */
    private List f59650j;

    /* renamed from: k  reason: collision with root package name */
    private List f59651k;

    /* renamed from: l  reason: collision with root package name */
    private List f59652l;

    /* compiled from: source */
    public static final class a implements op.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OperationVerticalBarView f59653a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f59654b;

        a(OperationVerticalBarView operationVerticalBarView, View view) {
            this.f59653a = operationVerticalBarView;
            this.f59654b = view;
        }

        public void a(OperationBean operationBean, int i11) {
            com.transsion.publish.adapter.a access$getListener$p;
            Intrinsics.h(operationBean, WebConstants.FIELD_ITEM);
            if (operationBean.getStatus() || i11 == 3) {
                int type = operationBean.getType();
                if (type == 0) {
                    com.transsion.publish.adapter.a access$getListener$p2 = this.f59653a.f59643c;
                    if (access$getListener$p2 != null) {
                        Context context = this.f59654b.getContext();
                        Intrinsics.g(context, "getContext(...)");
                        access$getListener$p2.startPhoto(context);
                    }
                } else if (type == 1) {
                    com.transsion.publish.adapter.a access$getListener$p3 = this.f59653a.f59643c;
                    if (access$getListener$p3 != null) {
                        Context context2 = this.f59654b.getContext();
                        Intrinsics.g(context2, "getContext(...)");
                        access$getListener$p3.startVideo(context2);
                    }
                } else if (type == 2) {
                    com.transsion.publish.adapter.a access$getListener$p4 = this.f59653a.f59643c;
                    if (access$getListener$p4 != null) {
                        Context context3 = this.f59654b.getContext();
                        Intrinsics.g(context3, "getContext(...)");
                        access$getListener$p4.startAudio(context3);
                    }
                } else if (type == 3) {
                    com.transsion.publish.adapter.a access$getListener$p5 = this.f59653a.f59643c;
                    if (access$getListener$p5 != null) {
                        Context context4 = this.f59654b.getContext();
                        Intrinsics.g(context4, "getContext(...)");
                        access$getListener$p5.startWork(context4);
                    }
                } else if (type == 4 && (access$getListener$p = this.f59653a.f59643c) != null) {
                    Context context5 = this.f59654b.getContext();
                    Intrinsics.g(context5, "getContext(...)");
                    access$getListener$p.startLink(context5);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OperationVerticalBarView f59655a;

        b(OperationVerticalBarView operationVerticalBarView) {
            this.f59655a = operationVerticalBarView;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f59655a.onTouchEvents(motionEvent);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationVerticalBarView(Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void a(View view) {
        this.f59641a = (RecyclerView) view.findViewById(R$id.f59198rv);
        this.f59644d = new i();
        RecyclerView recyclerView = this.f59641a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
            recyclerView.setAdapter(this.f59644d);
        }
        b();
        i iVar = this.f59644d;
        if (iVar != null) {
            iVar.l(new a(this, view));
        }
    }

    private final void b() {
        RecyclerView recyclerView = this.f59641a;
        if (recyclerView != null) {
            recyclerView.setOnTouchListener(new b(this));
        }
    }

    public final List<OperationBean> getData() {
        List<OperationBean> h11;
        i iVar = this.f59644d;
        if (iVar == null || (h11 = iVar.h()) == null) {
            return new ArrayList();
        }
        return h11;
    }

    public final List<Integer> getSelectItem() {
        List<OperationBean> h11;
        ArrayList arrayList = new ArrayList();
        i iVar = this.f59644d;
        if (!(iVar == null || (h11 = iVar.h()) == null)) {
            for (OperationBean operationBean : h11) {
                if (operationBean.getStatus() && operationBean.getType() != 3) {
                    arrayList.add(Integer.valueOf(operationBean.getType()));
                }
            }
        }
        return arrayList;
    }

    public final float getX1() {
        return this.f59646f;
    }

    public final float getX2() {
        return this.f59647g;
    }

    public final float getY1() {
        return this.f59648h;
    }

    public final float getY2() {
        return this.f59649i;
    }

    public final void hide() {
        try {
            setVisibility(8);
            clearAnimation();
            postInvalidate();
        } catch (Exception unused) {
        }
    }

    public final boolean onTouchEvents(MotionEvent motionEvent) {
        int i11;
        Float f11;
        Float f12;
        if (motionEvent != null) {
            i11 = motionEvent.getAction();
        } else {
            i11 = 0;
        }
        Float f13 = null;
        if (i11 == 0) {
            if (motionEvent != null) {
                f11 = Float.valueOf(motionEvent.getX());
            } else {
                f11 = null;
            }
            Intrinsics.e(f11);
            this.f59646f = f11.floatValue();
            if (motionEvent != null) {
                f12 = Float.valueOf(motionEvent.getY());
            } else {
                f12 = null;
            }
            Intrinsics.e(f12);
            this.f59648h = f12.floatValue();
        }
        if (i11 == 1) {
            if (motionEvent != null) {
                f13 = Float.valueOf(motionEvent.getX());
            }
            Intrinsics.e(f13);
            this.f59647g = f13.floatValue();
            float y10 = motionEvent.getY();
            this.f59649i = y10;
            float f14 = this.f59648h;
            if (f14 - y10 <= 50.0f && y10 - f14 > 50.0f) {
                hide();
            }
        }
        return false;
    }

    public final void resetItem() {
        List<OperationBean> h11;
        i iVar = this.f59644d;
        if (!(iVar == null || (h11 = iVar.h()) == null)) {
            for (OperationBean status : h11) {
                status.setStatus(true);
            }
        }
        i iVar2 = this.f59644d;
        if (iVar2 != null) {
            iVar2.notifyDataSetChanged();
        }
    }

    public final void selectItem(int i11) {
        List<OperationBean> h11;
        Integer num;
        i iVar = this.f59644d;
        if (iVar != null && (h11 = iVar.h()) != null && i11 < h11.size()) {
            OperationBean operationBean = (OperationBean) h11.get(i11);
            if (operationBean != null) {
                num = Integer.valueOf(operationBean.getType());
            } else {
                num = null;
            }
            if (num != null && num.intValue() == 0) {
                setItemState(0, h11, true);
                setItemState(1, h11, false);
                setItemState(2, h11, false);
            } else if (num != null && num.intValue() == 1) {
                setItemState(1, h11, true);
                setItemState(0, h11, false);
                setItemState(2, h11, false);
            } else if (num != null && num.intValue() == 2) {
                setItemState(2, h11, true);
                setItemState(1, h11, false);
                setItemState(0, h11, false);
                setItemState(4, h11, false);
            } else if (num != null && num.intValue() == 4) {
                setItemState(4, h11, true);
                setItemState(2, h11, false);
                for (OperationBean operationBean2 : h11) {
                    if (operationBean2.getType() == 1 && operationBean2.getStatus()) {
                        setItemState(0, h11, false);
                    }
                    if (operationBean2.getType() == 0 && operationBean2.getStatus()) {
                        setItemState(1, h11, false);
                    }
                }
            }
            i iVar2 = this.f59644d;
            if (iVar2 != null) {
                iVar2.notifyDataSetChanged();
            }
        }
    }

    public final void setData(List<OperationBean> list, com.transsion.publish.adapter.a aVar) {
        Intrinsics.h(list, "list");
        this.f59645e = list;
        this.f59643c = aVar;
        i iVar = this.f59644d;
        if (iVar != null) {
            iVar.setData(list);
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

    public final void setX1(float f11) {
        this.f59646f = f11;
    }

    public final void setX2(float f11) {
        this.f59647g = f11;
    }

    public final void setY1(float f11) {
        this.f59648h = f11;
    }

    public final void setY2(float f11) {
        this.f59649i = f11;
    }

    public final void show() {
        b();
        i iVar = this.f59644d;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
        setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) getHeight(), 0.0f);
        translateAnimation.setDuration(200);
        translateAnimation.setFillAfter(true);
        startAnimation(translateAnimation);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationVerticalBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationVerticalBarView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OperationVerticalBarView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OperationVerticalBarView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.h(context, "context");
        this.f59645e = new ArrayList();
        this.f59650j = CollectionsKt.q(0, 1, 2, 3, 4);
        this.f59651k = CollectionsKt.q(Integer.valueOf(R$drawable.ic_film_photos), Integer.valueOf(R$drawable.ic_film_videos), Integer.valueOf(R$drawable.ic_film_audio), Integer.valueOf(R$drawable.ic_film_work), Integer.valueOf(R$drawable.ic_film_link));
        this.f59652l = CollectionsKt.q(Integer.valueOf(R$drawable.ic_base_photos_disable), Integer.valueOf(R$drawable.ic_base_video_disable), Integer.valueOf(R$drawable.ic_base_audio_disable), Integer.valueOf(R$drawable.ic_film_work), Integer.valueOf(R$drawable.ic_base_link_disable));
        this.f59642b = context;
        LayoutInflater.from(context).inflate(R$layout.opertaion_vertical_layout, this);
        View rootView = getRootView();
        Intrinsics.g(rootView, "getRootView(...)");
        a(rootView);
    }
}
