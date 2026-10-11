package com.transsion.moviedetail.staff;

import android.graphics.Rect;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import androidx.core.util.k;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class v extends RecyclerView.r {

    /* renamed from: a  reason: collision with root package name */
    private final s f56243a;

    /* renamed from: b  reason: collision with root package name */
    private final Function2 f56244b;

    /* renamed from: c  reason: collision with root package name */
    private RecyclerView f56245c;

    /* renamed from: d  reason: collision with root package name */
    private final String f56246d = "MovieStaffScroll";

    /* renamed from: e  reason: collision with root package name */
    private int f56247e;

    /* renamed from: f  reason: collision with root package name */
    private int f56248f;

    /* renamed from: g  reason: collision with root package name */
    private int f56249g = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f56250h = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f56251i = -1;

    /* renamed from: j  reason: collision with root package name */
    private SparseArray f56252j = new SparseArray();

    public v(s sVar, Function2 function2) {
        Intrinsics.h(sVar, "adapter");
        Intrinsics.h(function2, "callback");
        this.f56243a = sVar;
        this.f56244b = function2;
    }

    private final void h(int i11, int i12) {
        if (i11 <= i12) {
            try {
                int itemCount = this.f56243a.getItemCount();
                if (this.f56249g != i11 || i12 != this.f56250h || this.f56251i != itemCount) {
                    this.f56251i = itemCount;
                    a.C0299a aVar = a.f27369a;
                    String str = this.f56246d;
                    a.C0299a.f(aVar, str, "showChange firstPosition:" + i11 + "  lastPosition:" + i12, false, 4, (Object) null);
                    if (this.f56249g >= 0) {
                        if (this.f56250h >= 0) {
                            ArrayList<Number> arrayList = new ArrayList<>();
                            IntIterator a11 = k.a(this.f56252j);
                            while (a11.hasNext()) {
                                int intValue = ((Number) a11.next()).intValue();
                                if (i11 > intValue || intValue > i12) {
                                    Function2 function2 = this.f56244b;
                                    Integer valueOf = Integer.valueOf(intValue);
                                    Object obj = this.f56252j.get(intValue);
                                    Intrinsics.g(obj, "get(...)");
                                    function2.invoke(valueOf, obj);
                                    arrayList.add(Integer.valueOf(intValue));
                                } else if (intValue >= 0) {
                                    if (intValue < this.f56243a.getItemCount() && !Intrinsics.c(((Pair) this.f56252j.get(intValue)).getFirst(), this.f56243a.getItem(intValue))) {
                                        Function2 function22 = this.f56244b;
                                        Integer valueOf2 = Integer.valueOf(intValue);
                                        Object obj2 = this.f56252j.get(intValue);
                                        Intrinsics.g(obj2, "get(...)");
                                        function22.invoke(valueOf2, obj2);
                                        this.f56252j.put(intValue, new Pair(this.f56243a.getItem(intValue), Long.valueOf(SystemClock.elapsedRealtime())));
                                    }
                                }
                            }
                            for (Number intValue2 : arrayList) {
                                this.f56252j.remove(intValue2.intValue());
                            }
                            if (i11 <= i12) {
                                int i13 = i11;
                                while (true) {
                                    Object item = this.f56243a.getItem(i13);
                                    if (this.f56252j.get(i13) == null) {
                                        this.f56252j.put(i13, new Pair(item, Long.valueOf(SystemClock.elapsedRealtime())));
                                    }
                                    if (i13 == i12) {
                                        break;
                                    }
                                    i13++;
                                }
                            }
                            this.f56249g = i11;
                            this.f56250h = i12;
                        }
                    }
                    if (i11 <= i12) {
                        int i14 = i11;
                        while (true) {
                            this.f56252j.put(i14, new Pair(this.f56243a.getItem(i14), Long.valueOf(SystemClock.elapsedRealtime())));
                            if (i14 == i12) {
                                break;
                            }
                            i14++;
                        }
                    }
                    this.f56249g = i11;
                    this.f56250h = i12;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x011f A[Catch:{ Exception -> 0x003a }, LOOP:0: B:18:0x005c->B:47:0x011f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x011b A[EDGE_INSN: B:52:0x011b->B:45:0x011b ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(com.google.android.material.appbar.AppBarLayout r19, int r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            java.lang.String r2 = "appBarLayout"
            r3 = r19
            kotlin.jvm.internal.Intrinsics.h(r3, r2)
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r1.f56246d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "appbarScroll  moveY:"
            r2.append(r5)
            r2.append(r0)
            java.lang.String r5 = r2.toString()
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            r1.f56248f = r0     // Catch:{ Exception -> 0x003a }
            int r0 = com.blankj.utilcode.util.y.c()     // Catch:{ Exception -> 0x003a }
            int r2 = com.blankj.utilcode.util.d.a()     // Catch:{ Exception -> 0x003a }
            androidx.recyclerview.widget.RecyclerView r3 = r1.f56245c     // Catch:{ Exception -> 0x003a }
            r4 = 0
            if (r3 == 0) goto L_0x003d
            int r3 = r3.getTop()     // Catch:{ Exception -> 0x003a }
            goto L_0x003e
        L_0x003a:
            r0 = move-exception
            goto L_0x014a
        L_0x003d:
            r3 = r4
        L_0x003e:
            int r0 = r0 - r2
            int r0 = r0 - r3
            androidx.recyclerview.widget.RecyclerView r2 = r1.f56245c     // Catch:{ Exception -> 0x003a }
            if (r2 == 0) goto L_0x0049
            androidx.recyclerview.widget.RecyclerView$m r2 = r2.getLayoutManager()     // Catch:{ Exception -> 0x003a }
            goto L_0x004a
        L_0x0049:
            r2 = 0
        L_0x004a:
            androidx.recyclerview.widget.GridLayoutManager r2 = (androidx.recyclerview.widget.GridLayoutManager) r2     // Catch:{ Exception -> 0x003a }
            if (r2 != 0) goto L_0x004f
            return
        L_0x004f:
            int r3 = r2.findFirstVisibleItemPosition()     // Catch:{ Exception -> 0x003a }
            int r5 = r2.findLastVisibleItemPosition()     // Catch:{ Exception -> 0x003a }
            r6 = -1
            if (r3 > r5) goto L_0x0123
            r8 = r4
            r7 = r6
        L_0x005c:
            android.view.View r9 = r2.findViewByPosition(r3)     // Catch:{ Exception -> 0x003a }
            if (r9 != 0) goto L_0x0064
            goto L_0x011d
        L_0x0064:
            lg.a$a r16 = lg.a.f27369a     // Catch:{ Exception -> 0x003a }
            java.lang.String r11 = r1.f56246d     // Catch:{ Exception -> 0x003a }
            int r10 = r1.f56247e     // Catch:{ Exception -> 0x003a }
            int r12 = r9.getTop()     // Catch:{ Exception -> 0x003a }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003a }
            r13.<init>()     // Catch:{ Exception -> 0x003a }
            java.lang.String r14 = "appbarScroll  *****  index:"
            r13.append(r14)     // Catch:{ Exception -> 0x003a }
            r13.append(r3)     // Catch:{ Exception -> 0x003a }
            java.lang.String r14 = "  totalY:"
            r13.append(r14)     // Catch:{ Exception -> 0x003a }
            r13.append(r10)     // Catch:{ Exception -> 0x003a }
            java.lang.String r10 = "    top:"
            r13.append(r10)     // Catch:{ Exception -> 0x003a }
            r13.append(r12)     // Catch:{ Exception -> 0x003a }
            java.lang.String r12 = r13.toString()     // Catch:{ Exception -> 0x003a }
            r14 = 4
            r15 = 0
            r13 = 0
            r10 = r16
            lg.a.C0299a.f(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003a }
            int r10 = r9.getTop()     // Catch:{ Exception -> 0x003a }
            if (r10 >= 0) goto L_0x009e
            return
        L_0x009e:
            int r10 = r9.getBottom()     // Catch:{ Exception -> 0x003a }
            float r10 = (float) r10     // Catch:{ Exception -> 0x003a }
            int r11 = r9.getHeight()     // Catch:{ Exception -> 0x003a }
            float r11 = (float) r11     // Catch:{ Exception -> 0x003a }
            r12 = 1060320051(0x3f333333, float:0.7)
            float r11 = r11 * r12
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 >= 0) goto L_0x00d1
            java.lang.String r11 = r1.f56246d     // Catch:{ Exception -> 0x003a }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003a }
            r9.<init>()     // Catch:{ Exception -> 0x003a }
            java.lang.String r10 = "index:"
            r9.append(r10)     // Catch:{ Exception -> 0x003a }
            r9.append(r3)     // Catch:{ Exception -> 0x003a }
            java.lang.String r10 = "  标题栏档住了，不计入"
            r9.append(r10)     // Catch:{ Exception -> 0x003a }
            java.lang.String r12 = r9.toString()     // Catch:{ Exception -> 0x003a }
            r14 = 4
            r15 = 0
            r13 = 0
            r10 = r16
            lg.a.C0299a.f(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003a }
            goto L_0x011d
        L_0x00d1:
            androidx.recyclerview.widget.GridLayoutManager$c r10 = r2.Y()     // Catch:{ Exception -> 0x003a }
            int r11 = r2.U()     // Catch:{ Exception -> 0x003a }
            int r10 = r10.e(r3, r11)     // Catch:{ Exception -> 0x003a }
            if (r10 != 0) goto L_0x011d
            if (r7 != r6) goto L_0x00e2
            r7 = r3
        L_0x00e2:
            int r9 = r9.getHeight()     // Catch:{ Exception -> 0x003a }
            int r10 = r8 + r9
            if (r10 >= r0) goto L_0x00ec
            r8 = r10
            goto L_0x011d
        L_0x00ec:
            int r0 = r0 - r8
            int r0 = r0 * 100
            int r0 = r0 / r9
            r6 = 70
            if (r0 < r6) goto L_0x0114
            int r0 = r3 + 1
            if (r0 > r5) goto L_0x0112
        L_0x00f8:
            r17 = r3
            r3 = r0
            r0 = r17
            androidx.recyclerview.widget.GridLayoutManager$c r4 = r2.Y()     // Catch:{ Exception -> 0x003a }
            int r6 = r2.U()     // Catch:{ Exception -> 0x003a }
            int r4 = r4.e(r3, r6)     // Catch:{ Exception -> 0x003a }
            if (r4 != 0) goto L_0x010d
            r3 = r0
            goto L_0x0112
        L_0x010d:
            if (r3 == r5) goto L_0x0112
            int r0 = r3 + 1
            goto L_0x00f8
        L_0x0112:
            r4 = r3
            goto L_0x011b
        L_0x0114:
            int r3 = r3 + -1
            int r0 = kotlin.ranges.RangesKt.f(r3, r4)     // Catch:{ Exception -> 0x003a }
            r4 = r0
        L_0x011b:
            r6 = r7
            goto L_0x0123
        L_0x011d:
            if (r3 == r5) goto L_0x011b
            int r3 = r3 + 1
            goto L_0x005c
        L_0x0123:
            lg.a$a r7 = lg.a.f27369a     // Catch:{ Exception -> 0x003a }
            java.lang.String r8 = r1.f56246d     // Catch:{ Exception -> 0x003a }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003a }
            r0.<init>()     // Catch:{ Exception -> 0x003a }
            java.lang.String r2 = "firstVisiblePosition:"
            r0.append(r2)     // Catch:{ Exception -> 0x003a }
            r0.append(r6)     // Catch:{ Exception -> 0x003a }
            java.lang.String r2 = "   realLastVisiblePosition:"
            r0.append(r2)     // Catch:{ Exception -> 0x003a }
            r0.append(r4)     // Catch:{ Exception -> 0x003a }
            java.lang.String r9 = r0.toString()     // Catch:{ Exception -> 0x003a }
            r11 = 4
            r12 = 0
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x003a }
            r1.h(r6, r4)     // Catch:{ Exception -> 0x003a }
            goto L_0x014d
        L_0x014a:
            r0.printStackTrace()
        L_0x014d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.staff.v.d(com.google.android.material.appbar.AppBarLayout, int):void");
    }

    public final void e(int i11, int i12) {
        while (i11 < i12) {
            try {
                Pair pair = (Pair) this.f56252j.get(i11);
                if (pair != null) {
                    this.f56244b.invoke(Integer.valueOf(i11), pair);
                    this.f56252j.remove(i11);
                }
                i11++;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
    }

    public final void f() {
        try {
            IntIterator a11 = k.a(this.f56252j);
            while (a11.hasNext()) {
                int intValue = ((Number) a11.next()).intValue();
                Function2 function2 = this.f56244b;
                Integer valueOf = Integer.valueOf(intValue);
                Object obj = this.f56252j.get(intValue);
                Intrinsics.g(obj, "get(...)");
                function2.invoke(valueOf, obj);
            }
            this.f56252j.clear();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void g() {
        try {
            int i11 = this.f56249g;
            if (i11 >= 0) {
                int i12 = this.f56250h;
                this.f56249g = -1;
                this.f56250h = -1;
                h(i11, i12);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
        RecyclerView recyclerView2 = recyclerView;
        int i13 = i12;
        Intrinsics.h(recyclerView2, "recyclerView");
        super.onScrolled(recyclerView, i11, i12);
        this.f56247e += i13;
        this.f56245c = recyclerView2;
        if (this.f56248f < 0) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            int i14 = findFirstVisibleItemPosition;
            while (true) {
                if (i14 >= findLastVisibleItemPosition) {
                    break;
                }
                View findViewByPosition = gridLayoutManager.findViewByPosition(i14);
                if (findViewByPosition != null) {
                    Rect rect = new Rect();
                    findViewByPosition.getLocalVisibleRect(rect);
                    a.C0299a aVar = a.f27369a;
                    String str = "index:";
                    a.C0299a.f(aVar, this.f56246d, "index:" + i14 + "  totalY:" + this.f56247e + "    dy:" + i13 + " top:" + recyclerView.getTop(), false, 4, (Object) null);
                    a.C0299a.f(aVar, this.f56246d, str + i14 + "  firstView top:" + findViewByPosition.getTop() + "    bottom:" + findViewByPosition.getBottom(), false, 4, (Object) null);
                    if (((float) findViewByPosition.getBottom()) < ((float) findViewByPosition.getHeight()) * 0.7f) {
                        a.C0299a.f(aVar, this.f56246d, str + i14 + "  标题栏档住了，不计入", false, 4, (Object) null);
                    } else if ((rect.height() * 100) / findViewByPosition.getHeight() >= 70) {
                        findFirstVisibleItemPosition = i14;
                        break;
                    }
                }
                i14++;
            }
            if (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                int i15 = findLastVisibleItemPosition;
                while (true) {
                    View findViewByPosition2 = gridLayoutManager.findViewByPosition(i15);
                    if (findViewByPosition2 != null) {
                        Rect rect2 = new Rect();
                        findViewByPosition2.getLocalVisibleRect(rect2);
                        if ((rect2.height() * 100) / findViewByPosition2.getHeight() >= 70) {
                            findLastVisibleItemPosition = i15;
                            break;
                        }
                    }
                    if (i15 == findFirstVisibleItemPosition) {
                        break;
                    }
                    i15--;
                }
            }
            a.C0299a.f(a.f27369a, this.f56246d, "firstVisiblePosition:" + findFirstVisibleItemPosition + "   lastVisiblePosition:" + findLastVisibleItemPosition, false, 4, (Object) null);
            h(findFirstVisibleItemPosition, findLastVisibleItemPosition);
        }
    }
}
