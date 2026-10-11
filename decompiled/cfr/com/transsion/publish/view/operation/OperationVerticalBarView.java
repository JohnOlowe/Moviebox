/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.operation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.adapter.a;
import com.transsion.publish.view.operation.OperationBean;
import com.transsion.publish.view.operation.OperationVerticalBarView$a;
import com.transsion.publish.view.operation.OperationVerticalBarView$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import op.b;
import op.i;

public final class OperationVerticalBarView
extends FrameLayout {
    private RecyclerView a;
    private Context b;
    private a c;
    private i d;
    private List e;
    private float f;
    private float g;
    private float h;
    private float i;
    private List j;
    private List k;
    private List l;

    public OperationVerticalBarView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 0, 14, null);
    }

    public OperationVerticalBarView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OperationVerticalBarView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, n8, 0, 8, null);
    }

    public OperationVerticalBarView(Context object, AttributeSet list2, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)((Object)list2), n8, n9);
        this.e = list2 = new List();
        Object object2 = 0;
        n9 = 1;
        Integer n10 = n9;
        int n11 = 2;
        Integer n12 = n11;
        int n13 = 3;
        Integer n14 = n13;
        int n15 = 4;
        Integer n16 = n15;
        int n17 = 5;
        Object[] objectArray = new Integer[n17];
        objectArray[0] = object2;
        objectArray[n9] = n10;
        objectArray[n11] = n12;
        objectArray[n13] = n14;
        objectArray[n15] = n16;
        this.j = object2 = CollectionsKt.q(objectArray);
        object2 = R$drawable.ic_film_photos;
        n10 = R$drawable.ic_film_videos;
        n12 = R$drawable.ic_film_audio;
        n14 = R$drawable.ic_film_work;
        n16 = R$drawable.ic_film_link;
        objectArray = new Integer[n17];
        objectArray[0] = object2;
        objectArray[n9] = n10;
        objectArray[n11] = n12;
        objectArray[n13] = n14;
        objectArray[n15] = n16;
        this.k = object2 = CollectionsKt.q(objectArray);
        object2 = R$drawable.ic_base_photos_disable;
        n10 = R$drawable.ic_base_video_disable;
        n12 = R$drawable.ic_base_audio_disable;
        n14 = R$drawable.ic_film_work;
        n16 = R$drawable.ic_base_link_disable;
        Object[] objectArray2 = new Integer[n17];
        objectArray2[0] = object2;
        objectArray2[n9] = n10;
        objectArray2[n11] = n12;
        objectArray2[n13] = n14;
        objectArray2[n15] = n16;
        this.l = list2 = CollectionsKt.q(objectArray2);
        this.b = object;
        object = LayoutInflater.from((Context)object);
        int n18 = R$layout.opertaion_vertical_layout;
        ((LayoutInflater)object).inflate(n18, (ViewGroup)this);
        object = this.getRootView();
        Intrinsics.g(object, "getRootView(...)");
        this.a((View)object);
    }

    public /* synthetic */ OperationVerticalBarView(Context context, AttributeSet attributeSet, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            attributeSet = null;
        }
        if ((n11 = n10 & 4) != 0) {
            n8 = 0;
        }
        if ((n10 &= 8) != 0) {
            n9 = 0;
        }
        this(context, attributeSet, n8, n9);
    }

    private final void a(View view) {
        Object object;
        int n8 = R$id.rv;
        Object object2 = (RecyclerView)view.findViewById(n8);
        this.a = object2;
        this.d = object2 = new i();
        object2 = this.a;
        if (object2 != null) {
            Context context = view.getContext();
            int n9 = 1;
            object = new LinearLayoutManager(context, n9, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.d;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        this.b();
        object2 = this.d;
        if (object2 != null) {
            object = new OperationVerticalBarView$a(this, view);
            ((i)object2).l((b)object);
        }
    }

    public static final /* synthetic */ a access$getListener$p(OperationVerticalBarView operationVerticalBarView) {
        return operationVerticalBarView.c;
    }

    private final void b() {
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            OperationVerticalBarView$b operationVerticalBarView$b = new OperationVerticalBarView$b(this);
            recyclerView.setOnTouchListener(operationVerticalBarView$b);
        }
    }

    public final List getData() {
        Object object = this.d;
        if (object == null || (object = ((i)object).h()) == null) {
            object = new Object();
        }
        return object;
    }

    public final List getSelectItem() {
        ArrayList<OperationBean> arrayList = new ArrayList<OperationBean>();
        Object object = this.d;
        if (object != null && (object = ((i)object).h()) != null) {
            int n8;
            object = ((Iterable)object).iterator();
            while ((n8 = object.hasNext()) != 0) {
                int n9;
                Serializable serializable = (OperationBean)object.next();
                int n10 = serializable.getStatus();
                if (n10 == 0 || (n10 = serializable.getType()) == (n9 = 3)) continue;
                n8 = serializable.getType();
                serializable = Integer.valueOf(n8);
                arrayList.add((OperationBean)serializable);
            }
        }
        return arrayList;
    }

    public final float getX1() {
        return this.f;
    }

    public final float getX2() {
        return this.g;
    }

    public final float getY1() {
        return this.h;
    }

    public final float getY2() {
        return this.i;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void hide() {
        int n8 = 8;
        try {
            this.setVisibility(n8);
            this.clearAnimation();
            this.postInvalidate();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final boolean onTouchEvents(MotionEvent motionEvent) {
        int n8;
        float f9;
        float f10;
        int n9;
        if (motionEvent != null) {
            n9 = motionEvent.getAction();
        } else {
            n9 = 0;
            f10 = 0.0f;
        }
        int n10 = 0;
        float f11 = 0.0f;
        Float f12 = null;
        if (n9 == 0) {
            Float f13;
            if (motionEvent != null) {
                f9 = motionEvent.getX();
                f13 = Float.valueOf(f9);
            } else {
                n8 = 0;
                f13 = null;
                f9 = 0.0f;
            }
            Intrinsics.e(f13);
            this.f = f9 = f13.floatValue();
            if (motionEvent != null) {
                f9 = motionEvent.getY();
                f13 = Float.valueOf(f9);
            } else {
                n8 = 0;
                f13 = null;
                f9 = 0.0f;
            }
            Intrinsics.e(f13);
            this.h = f9 = f13.floatValue();
        }
        n8 = 1;
        f9 = Float.MIN_VALUE;
        if (n9 == n8) {
            float f14;
            float f15;
            float f16;
            if (motionEvent != null) {
                f10 = motionEvent.getX();
                f12 = Float.valueOf(f10);
            }
            Intrinsics.e(f12);
            this.g = f10 = f12.floatValue();
            this.i = f16 = motionEvent.getY();
            f10 = this.h;
            f11 = f10 - f16;
            n8 = 1112014848;
            f9 = 50.0f;
            n10 = f11 == f9 ? 0 : (f11 > f9 ? 1 : -1);
            if (n10 <= 0 && (f15 = (f14 = (f16 -= f10) - f9) == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1)) > 0) {
                this.hide();
            }
        }
        return false;
    }

    public final void resetItem() {
        Object object = this.d;
        if (object != null && (object = ((i)object).h()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                OperationBean operationBean = (OperationBean)object.next();
                boolean bl2 = true;
                operationBean.setStatus(bl2);
            }
        }
        if ((object = this.d) != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public final void selectItem(int n8) {
        Object object = this.d;
        if (object != null && (object = ((i)object).h()) != null) {
            int n9;
            int n10 = object.size();
            if (n8 >= n10) {
                return;
            }
            Object object2 = (OperationBean)object.get(n8);
            if (object2 != null) {
                n8 = ((OperationBean)object2).getType();
                object2 = n8;
            } else {
                n8 = 0;
                object2 = null;
            }
            n10 = 2;
            int n11 = 1;
            if (object2 != null && (n9 = ((Integer)object2).intValue()) == 0) {
                this.setItemState(0, (List)object, n11 != 0);
                this.setItemState(n11, (List)object, false);
                this.setItemState(n10, (List)object, false);
            } else if (object2 != null && (n9 = ((Integer)object2).intValue()) == n11) {
                this.setItemState(n11, (List)object, n11 != 0);
                this.setItemState(0, (List)object, false);
                this.setItemState(n10, (List)object, false);
            } else {
                int n12;
                n9 = 4;
                if (object2 != null && (n12 = ((Integer)object2).intValue()) == n10) {
                    this.setItemState(n10, (List)object, n11 != 0);
                    this.setItemState(n11, (List)object, false);
                    this.setItemState(0, (List)object, false);
                    this.setItemState(n9, (List)object, false);
                } else if (object2 != null && (n8 = ((Integer)object2).intValue()) == n9) {
                    this.setItemState(n9, (List)object, n11 != 0);
                    this.setItemState(n10, (List)object, false);
                    object2 = object;
                    object2 = ((Iterable)object).iterator();
                    while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                        OperationBean operationBean = (OperationBean)object2.next();
                        n9 = operationBean.getType();
                        if (n9 == n11 && (n9 = (int)(operationBean.getStatus() ? 1 : 0)) != 0) {
                            this.setItemState(0, (List)object, false);
                        }
                        if ((n9 = operationBean.getType()) != 0 || (n10 = (int)(operationBean.getStatus() ? 1 : 0)) == 0) continue;
                        this.setItemState(n11, (List)object, false);
                    }
                }
            }
            object2 = this.d;
            if (object2 != null) {
                ((RecyclerView$Adapter)object2).notifyDataSetChanged();
            }
        }
    }

    public final void setData(List list2, a object) {
        String string2 = "list";
        Intrinsics.h(list2, string2);
        this.e = list2;
        this.c = object;
        object = this.d;
        if (object != null) {
            ((i)object).setData(list2);
        }
    }

    public final void setItemState(int n8, List object, boolean bl) {
        boolean bl2;
        Object object2 = "list";
        Intrinsics.h(object, (String)object2);
        object = ((Iterable)object).iterator();
        while (bl2 = object.hasNext()) {
            object2 = (OperationBean)object.next();
            int n9 = ((OperationBean)object2).getType();
            if (n8 != n9) continue;
            ((OperationBean)object2).setStatus(bl);
        }
    }

    public final void setX1(float f9) {
        this.f = f9;
    }

    public final void setX2(float f9) {
        this.g = f9;
    }

    public final void setY1(float f9) {
        this.h = f9;
    }

    public final void setY2(float f9) {
        this.i = f9;
    }

    public final void show() {
        this.b();
        Object object = this.d;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        this.setVisibility(0);
        float f9 = this.getHeight();
        object = new TranslateAnimation(0.0f, 0.0f, f9, 0.0f);
        ((Animation)object).setDuration(200L);
        ((Animation)object).setFillAfter(true);
        this.startAnimation((Animation)object);
    }
}

