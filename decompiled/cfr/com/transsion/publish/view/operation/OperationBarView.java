/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.operation;

import ak.g;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.h;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.view.operation.OperationBarView$a;
import com.transsion.publish.view.operation.OperationBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import op.a;
import op.c;
import op.e;

public final class OperationBarView
extends FrameLayout {
    private RecyclerView a;
    private Context b;
    private com.transsion.publish.adapter.a c;
    private e d;
    private int e;
    private FrameLayout f;
    private boolean g;
    private int h;
    private AppCompatTextView i;
    private final int j;
    private List k;
    private List l;
    private List m;

    public OperationBarView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 0, 14, null);
    }

    public OperationBarView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OperationBarView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, n8, 0, 8, null);
    }

    public OperationBarView(Context object, AttributeSet object2, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8, n9);
        this.h = -1;
        this.j = 1000;
        object2 = new ArrayList();
        this.k = object2;
        object2 = new ArrayList();
        this.l = object2;
        object2 = new ArrayList();
        this.m = object2;
        this.b = object;
        object = LayoutInflater.from((Context)object);
        int n10 = R$layout.view_operation_layout;
        object = ((LayoutInflater)object).inflate(n10, (ViewGroup)this);
        n10 = R$id.rv;
        this.a = object2 = (RecyclerView)((View)object).findViewById(n10);
        n10 = R$id.ff_put;
        this.f = object2 = (FrameLayout)((View)object).findViewById(n10);
        n10 = R$id.tvInputNum;
        this.i = object = (AppCompatTextView)((View)object).findViewById(n10);
    }

    public /* synthetic */ OperationBarView(Context context, AttributeSet attributeSet, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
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

    public static /* synthetic */ void a(OperationBarView operationBarView, View view) {
        OperationBarView.b(operationBarView, view);
    }

    public static final /* synthetic */ com.transsion.publish.adapter.a access$getListener$p(OperationBarView operationBarView) {
        return operationBarView.c;
    }

    private static final void b(OperationBarView object, View object2) {
        object2 = ((OperationBarView)object).c;
        if (object2 != null) {
            object = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object, string2);
            object2.put((Context)object);
        }
    }

    public final List getData() {
        Object object = this.d;
        if (object == null || (object = ((e)object).h()) == null) {
            object = new Object();
        }
        return object;
    }

    public final RecyclerView getRv() {
        return this.a;
    }

    public final List getSelectItem() {
        ArrayList<OperationBean> arrayList = new ArrayList<OperationBean>();
        Object object = this.d;
        if (object != null && (object = ((e)object).h()) != null) {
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

    public final void init(int n8, GroupBean object, Subject object2) {
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        Serializable serializable;
        this.e = n8;
        this.k.clear();
        this.l.clear();
        this.m.clear();
        Object object3 = this.k;
        Integer n122 = 0;
        object3.add(n122);
        object3 = this.k;
        int n132 = 1;
        Object object4 = n132;
        object3.add(object4);
        object3 = this.l;
        object4 = R$drawable.icon_post_select_image;
        object3.add(object4);
        object3 = this.l;
        object4 = R$drawable.icon_post_video;
        object3.add(object4);
        object3 = this.m;
        object4 = R$drawable.icon_post_select_image_unable;
        object3.add(object4);
        object3 = this.m;
        object4 = R$drawable.icon_post_video_unable;
        object3.add(object4);
        object3 = ak.g.a;
        boolean n14 = ((g)object3).b();
        int n15 = 3;
        Integer n16 = n15;
        if (!n14) {
            this.k.add(n16);
            object4 = this.l;
            serializable = R$drawable.icon_post_select_subject;
            object4.add(serializable);
            object4 = this.m;
            n13 = R$drawable.icon_post_select_subject;
            serializable = n13;
            object4.add(serializable);
        }
        object4 = this.k;
        n13 = 6;
        Number number = n13;
        object4.add(number);
        object4 = this.k;
        number = 8;
        object4.add(number);
        object4 = this.l;
        number = R$drawable.icon_post_group;
        object4.add(number);
        object4 = this.l;
        number = R$drawable.icon_post_location;
        object4.add(number);
        object4 = this.m;
        number = R$drawable.icon_post_group;
        object4.add(number);
        object4 = this.m;
        int n17 = R$drawable.icon_post_location;
        number = n17;
        object4.add(number);
        if (object != null && (n12 = (object = this.k).indexOf(object4 = Integer.valueOf(n13))) >= 0 && n12 < (n11 = (object4 = this.l).size()) && n12 < (n10 = (object4 = this.m).size())) {
            this.k.remove(n12);
            this.l.remove(n12);
            object4 = this.m;
            object4.remove(n12);
        }
        if (object2 != null && (n12 = ((g)object3).b()) == 0 && (n12 = (object = this.k).indexOf(n16)) >= 0 && n12 < (n9 = (object2 = this.l).size()) && n12 < (n9 = (object2 = this.m).size())) {
            this.k.remove(n12);
            this.l.remove(n12);
            object2 = this.m;
            object2.remove(n12);
        }
        object = new ArrayList();
        object2 = this.k;
        if (object2 != null) {
            int n18;
            object2 = ((Iterable)object2).iterator();
            int n19 = 0;
            object3 = null;
            while ((n18 = object2.hasNext()) != 0) {
                List list2;
                object4 = object2.next();
                int n20 = n19 + 1;
                if (n19 < 0) {
                    CollectionsKt.u();
                }
                object4 = (Number)object4;
                n18 = ((Number)object4).intValue();
                n13 = 2;
                if (n8 != n132) {
                    if (n8 == n13) {
                        number = (Number)this.l.get(n19);
                        n17 = number.intValue();
                        list2 = this.m;
                        object3 = (Number)list2.get(n19);
                        n19 = ((Number)object3).intValue();
                        serializable = new OperationBean(n18, n17, n19);
                        object.add(serializable);
                    }
                } else if (n18 != n13 && n18 != n15) {
                    number = (Number)this.l.get(n19);
                    n17 = number.intValue();
                    list2 = this.m;
                    object3 = (Number)list2.get(n19);
                    n19 = ((Number)object3).intValue();
                    serializable = new OperationBean(n18, n17, n19);
                    object.add(serializable);
                }
                n19 = n20;
            }
        }
        Object object5 = new e();
        this.d = object5;
        ((e)object5).addData((List)object);
        object5 = this.a;
        if (object5 != null) {
            object2 = this.getContext();
            object = new LinearLayoutManager((Context)object2, 0, false);
            ((RecyclerView)object5).setLayoutManager((RecyclerView$m)object);
        }
        if ((object5 = this.a) != null) {
            object = this.d;
            ((RecyclerView)object5).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object5 = this.d) != null) {
            object = new OperationBarView$a(this);
            ((e)object5).l((a)object);
        }
        if ((object5 = this.f) != null) {
            object = new c(this);
            ((View)object5).setOnClickListener((View.OnClickListener)object);
        }
    }

    public final void resetItem() {
        this.resetItem(false);
    }

    public final void resetItem(boolean n8) {
        int n9;
        Object object = this.d;
        if (object != null && (object = ((e)object).h()) != null) {
            object = ((Iterable)object).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                OperationBean operationBean = (OperationBean)object.next();
                boolean bl = true;
                operationBean.setStatus(bl);
            }
        }
        int n10 = this.g;
        n9 = 4;
        if (n10 != 0 && n8 == 0) {
            this.selectItem(n9);
        } else {
            n10 = 0;
            object = null;
            this.g = false;
            if (n8 != 0 && (n8 = this.h) != (n10 = -1) && n8 != n9) {
                this.selectItem(n8);
            } else {
                e e9 = this.d;
                if (e9 != null) {
                    e9.notifyDataSetChanged();
                }
            }
        }
    }

    public final void selectItem(int n8) {
        Object object = this.d;
        if (object != null && (object = ((e)object).h()) != null) {
            int n9 = object.size();
            if (n8 >= n9) {
                return;
            }
            Object object2 = (OperationBean)object.get(n8);
            n8 = object2 != null ? ((OperationBean)object2).getType() : -1;
            this.h = n8;
            n9 = 2;
            int n10 = 1;
            if (n8 != 0) {
                if (n8 != n10) {
                    int n11 = 4;
                    if (n8 != n9) {
                        if (n8 == n11) {
                            this.g = n10;
                            this.setItemState(n11, (List)object, n10 != 0);
                            this.setItemState(n9, (List)object, false);
                        }
                    } else {
                        this.setItemState(n9, (List)object, n10 != 0);
                        this.setItemState(n10, (List)object, false);
                        this.setItemState(0, (List)object, false);
                        this.setItemState(n11, (List)object, false);
                    }
                } else {
                    this.setItemState(n10, (List)object, n10 != 0);
                    this.setItemState(0, (List)object, false);
                    this.setItemState(n9, (List)object, false);
                }
            } else {
                this.setItemState(0, (List)object, n10 != 0);
                this.setItemState(n10, (List)object, false);
                this.setItemState(n9, (List)object, false);
            }
            object2 = this.d;
            if (object2 != null) {
                ((RecyclerView$Adapter)object2).notifyDataSetChanged();
            }
        }
    }

    public final void selectItems(int n8) {
        Object object = this.d;
        if (object != null && (object = ((e)object).h()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                OperationBean operationBean = (OperationBean)object.next();
                int n9 = operationBean.getType();
                int n10 = 2;
                int n11 = 0;
                int n12 = 1;
                if (n9 != 0) {
                    if (n9 != n12) {
                        int n13 = 4;
                        if (n9 != n10) {
                            if (n9 != n13) continue;
                            n9 = operationBean.getType();
                            if (n8 == n9) {
                                n9 = operationBean.getType();
                                if (n9 != n10) {
                                    n11 = n12;
                                }
                                operationBean.setStatus(n11 != 0);
                                continue;
                            }
                            if (n8 != n10) {
                                n11 = n12;
                            }
                            operationBean.setStatus(n11 != 0);
                            continue;
                        }
                        n9 = operationBean.getType();
                        if (n8 == n9) {
                            n9 = operationBean.getType();
                            if (n9 != 0 && (n9 = operationBean.getType()) != n12 && (n9 = operationBean.getType()) != n13) {
                                n11 = n12;
                            }
                            operationBean.setStatus(n11 != 0);
                            continue;
                        }
                        operationBean.setStatus(false);
                        continue;
                    }
                    n9 = operationBean.getType();
                    if (n8 == n9) {
                        n9 = operationBean.getType();
                        if (n9 != 0 && (n9 = operationBean.getType()) != n10) {
                            n11 = n12;
                        }
                        operationBean.setStatus(n11 != 0);
                        continue;
                    }
                    operationBean.setStatus(false);
                    continue;
                }
                n9 = operationBean.getType();
                if (n8 == n9) {
                    n9 = operationBean.getType();
                    if (n9 != n12 && (n9 = operationBean.getType()) != n10) {
                        n11 = n12;
                    }
                    operationBean.setStatus(n11 != 0);
                    continue;
                }
                operationBean.setStatus(false);
            }
            e e9 = this.d;
            if (e9 != null) {
                e9.notifyDataSetChanged();
            }
        }
    }

    public final void setClickListener(com.transsion.publish.adapter.a a9) {
        Intrinsics.h(a9, "listener");
        this.c = a9;
    }

    public final void setInputLimitColor(int n8) {
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            n8 = com.blankj.utilcode.util.h.a(n8);
            appCompatTextView.setTextColor(n8);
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

    public final void setPhotoStatus() {
        Object object = this.d;
        if (object != null && (object = ((e)object).h()) != null) {
            this.setItemState(0, (List)object, false);
            object = this.d;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        }
    }

    public final void setRv(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void setVideoStatus() {
        Object object = this.d;
        if (object != null && (object = ((e)object).h()) != null) {
            int n8 = 1;
            this.setItemState(n8, (List)object, false);
            object = this.d;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        }
    }

    public final void updateInputNum(int n8) {
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            int n9 = this.j;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n8);
            stringBuilder.append("/");
            stringBuilder.append(n9);
            String string2 = stringBuilder.toString();
            appCompatTextView.setText(string2);
        }
    }
}

