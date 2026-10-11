/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import android.graphics.Rect;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import androidx.core.util.k;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.moviedetail.staff.s;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class v
extends RecyclerView$r {
    private final s a;
    private final Function2 b;
    private RecyclerView c;
    private final String d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private SparseArray j;

    public v(s sparseArray, Function2 function2) {
        int n8;
        Intrinsics.h(sparseArray, "adapter");
        Intrinsics.h(function2, "callback");
        this.a = sparseArray;
        this.b = function2;
        this.d = "MovieStaffScroll";
        this.g = n8 = -1;
        this.h = n8;
        this.i = n8;
        this.j = sparseArray = new SparseArray();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void h(int n8, int n9) {
        block14: {
            Object object;
            int n10;
            Object object2;
            int n11;
            Object object3;
            Object object4;
            Object object5;
            int n12;
            int n13;
            Object object6;
            block16: {
                Exception exception2;
                block13: {
                    block15: {
                        if (n8 > n9) {
                            return;
                        }
                        try {
                            object6 = this.a;
                            n13 = ((BaseQuickAdapter)object6).getItemCount();
                            n12 = this.g;
                            if (n12 == n8 && n9 == (n12 = this.h) && (n12 = this.i) == n13) {
                                return;
                            }
                        }
                        catch (Exception exception2) {
                            break block13;
                        }
                        this.i = n13;
                        object6 = lg.a.a;
                        object5 = this.d;
                        object4 = new StringBuilder();
                        object3 = "showChange firstPosition:";
                        ((StringBuilder)object4).append((String)object3);
                        ((StringBuilder)object4).append(n8);
                        object3 = "  lastPosition:";
                        ((StringBuilder)object4).append((String)object3);
                        ((StringBuilder)object4).append(n9);
                        object4 = ((StringBuilder)object4).toString();
                        n11 = 4;
                        object2 = null;
                        object3 = null;
                        a$a.f((a$a)object6, (String)object5, (String)object4, false, n11, null);
                        n13 = this.g;
                        if (n13 < 0 || (n13 = this.h) < 0) break block15;
                        object6 = new ArrayList();
                        object5 = this.j;
                        object5 = k.a((SparseArray)object5);
                        break block16;
                    }
                    if (n8 <= n9) {
                        n13 = n8;
                        while (true) {
                            object5 = this.a;
                            object5 = ((BaseQuickAdapter)object5).getItem(n13);
                            object4 = this.j;
                            long l8 = SystemClock.elapsedRealtime();
                            Long l9 = l8;
                            object3 = new Pair(object5, l9);
                            ((SparseArray)object4).put(n13, object3);
                            if (n13 != n9) {
                                ++n13;
                                continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    break block14;
                }
                exception2.printStackTrace();
                return;
            }
            while ((n10 = object5.hasNext()) != 0) {
                Object object7;
                object4 = object5.next();
                object4 = (Number)object4;
                n10 = ((Number)object4).intValue();
                object3 = "get(...)";
                if (n8 <= n10 && n10 <= n9) {
                    if (n10 < 0 || n10 >= (n11 = ((BaseQuickAdapter)(object = this.a)).getItemCount())) continue;
                    object = this.j;
                    object = ((SparseArray)object).get(n10);
                    object = (Pair)object;
                    object = ((Pair)object).getFirst();
                    object2 = this.a;
                    n11 = Intrinsics.c(object, object2 = ((BaseQuickAdapter)object2).getItem(n10)) ? 1 : 0;
                    if (n11 != 0) continue;
                    object = this.b;
                    object2 = n10;
                    object7 = this.j;
                    object7 = ((SparseArray)object7).get(n10);
                    Intrinsics.g(object7, (String)object3);
                    object.invoke(object2, object7);
                    object3 = this.j;
                    object2 = this.a;
                    object2 = ((BaseQuickAdapter)object2).getItem(n10);
                    long l10 = SystemClock.elapsedRealtime();
                    object7 = l10;
                    object = new Pair(object2, object7);
                    ((SparseArray)object3).put(n10, object);
                    continue;
                }
                object = this.b;
                object2 = n10;
                object7 = this.j;
                object7 = ((SparseArray)object7).get(n10);
                Intrinsics.g(object7, (String)object3);
                object.invoke(object2, object7);
                object4 = n10;
                object6.add(object4);
            }
            object6 = object6.iterator();
            while ((n12 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                object5 = object6.next();
                object5 = (Number)object5;
                n12 = ((Number)object5).intValue();
                object4 = this.j;
                ((SparseArray)object4).remove(n12);
            }
            if (n8 <= n9) {
                n13 = n8;
                while (true) {
                    object5 = this.a;
                    object5 = ((BaseQuickAdapter)object5).getItem(n13);
                    object4 = this.j;
                    if ((object4 = ((SparseArray)object4).get(n13)) == null) {
                        object4 = this.j;
                        long l11 = SystemClock.elapsedRealtime();
                        object = l11;
                        object3 = new Pair(object5, object);
                        ((SparseArray)object4).put(n13, object3);
                    }
                    if (n13 == n9) break;
                    ++n13;
                }
            }
        }
        this.g = n8;
        this.h = n9;
    }

    /*
     * Exception decompiling
     */
    public final void d(AppBarLayout var1_1, int var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [5 : 145->149)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void e(int n8, int n9) {
        while (n8 < n9) {
            Exception exception2;
            block10: {
                block9: {
                    Object object;
                    try {
                        object = this.j;
                    }
                    catch (Exception exception2) {}
                    object = ((SparseArray)object).get(n8);
                    object = (Pair)object;
                    if (object == null) break block9;
                    Function2 function2 = this.b;
                    Integer n10 = n8;
                    function2.invoke(n10, object);
                    object = this.j;
                    ((SparseArray)object).remove(n8);
                    break block10;
                }
                ++n8;
                continue;
            }
            exception2.printStackTrace();
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f() {
        try {
            Object object = this.j;
            object = k.a((SparseArray)object);
            while (true) {
                int n8;
                if ((n8 = object.hasNext()) == 0) {
                    object = this.j;
                    ((SparseArray)object).clear();
                    return;
                }
                Object object2 = object.next();
                object2 = (Number)object2;
                n8 = ((Number)object2).intValue();
                Function2 function2 = this.b;
                Integer n9 = n8;
                Object object3 = this.j;
                object2 = ((SparseArray)object3).get(n8);
                object3 = "get(...)";
                Intrinsics.g(object2, (String)object3);
                function2.invoke(n9, object2);
            }
        }
        catch (Exception exception) {}
        exception.printStackTrace();
    }

    public final void g() {
        block6: {
            int n8 = this.g;
            if (n8 < 0) break block6;
            int n9 = this.h;
            int n10 = -1;
            this.g = n10;
            this.h = n10;
            try {
                this.h(n8, n9);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Object object;
        String string2;
        Object object2;
        int n10;
        int n11;
        v v8 = this;
        Object object3 = recyclerView;
        int n12 = n9;
        Object object4 = "recyclerView";
        Intrinsics.h(recyclerView, (String)object4);
        super.onScrolled(recyclerView, n8, n9);
        this.e = n11 = this.e + n9;
        this.c = recyclerView;
        n11 = this.f;
        if (n11 >= 0) {
            return;
        }
        object4 = recyclerView.getLayoutManager();
        String string3 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager";
        Intrinsics.f(object4, string3);
        object4 = (GridLayoutManager)object4;
        int n13 = ((LinearLayoutManager)object4).findFirstVisibleItemPosition();
        int n14 = ((LinearLayoutManager)object4).findLastVisibleItemPosition();
        for (n10 = n13; n10 < n14; ++n10) {
            object2 = ((LinearLayoutManager)object4).findViewByPosition(n10);
            if (object2 == null) continue;
            Rect rect = new Rect();
            ((View)object2).getLocalVisibleRect(rect);
            a$a a$a = lg.a.a;
            String string4 = v8.d;
            int n15 = v8.e;
            int n16 = recyclerView.getTop();
            StringBuilder stringBuilder = new StringBuilder();
            String string5 = "index:";
            stringBuilder.append(string5);
            stringBuilder.append(n10);
            stringBuilder.append("  totalY:");
            stringBuilder.append(n15);
            stringBuilder.append("    dy:");
            stringBuilder.append(n12);
            stringBuilder.append(" top:");
            stringBuilder.append(n16);
            String string6 = stringBuilder.toString();
            string2 = string5;
            a$a.f(a$a, string4, string6, false, 4, null);
            string4 = v8.d;
            n15 = ((View)object2).getTop();
            n16 = ((View)object2).getBottom();
            stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append(n10);
            String string7 = "  firstView top:";
            stringBuilder.append(string7);
            stringBuilder.append(n15);
            stringBuilder.append("    bottom:");
            stringBuilder.append(n16);
            string6 = stringBuilder.toString();
            int n17 = 4;
            string5 = null;
            stringBuilder = null;
            a$a.f(a$a, string4, string6, false, n17, null);
            float f9 = ((View)object2).getBottom();
            int n18 = ((View)object2).getHeight();
            float f10 = n18;
            n16 = 0x3F333333;
            float f11 = 0.7f;
            float f12 = f9 - (f10 *= f11);
            n15 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
            if (n15 < 0) {
                string4 = v8.d;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(string2);
                ((StringBuilder)object2).append(n10);
                string2 = "  \u6807\u9898\u680f\u6863\u4f4f\u4e86\uff0c\u4e0d\u8ba1\u5165";
                ((StringBuilder)object2).append(string2);
                string6 = ((StringBuilder)object2).toString();
                n17 = 4;
                string5 = null;
                stringBuilder = null;
                a$a.f(a$a, string4, string6, false, n17, null);
                continue;
            }
            int n19 = rect.height() * 100;
            int n20 = ((View)object2).getHeight();
            if ((n19 /= n20) < (n20 = 70)) continue;
            n13 = n10;
            break;
        }
        if (n13 <= n14) {
            int n21 = n14;
            while (true) {
                View view;
                if ((view = ((LinearLayoutManager)object4).findViewByPosition(n21)) == null) {
                    n12 = 70;
                } else {
                    object = new Rect();
                    view.getLocalVisibleRect((Rect)object);
                    n10 = ((Rect)object).height() * 100;
                    n12 = view.getHeight();
                    n10 /= n12;
                    n12 = 70;
                    if (n10 >= n12) {
                        n14 = n21;
                        break;
                    }
                }
                if (n21 == n13) break;
                n21 += -1;
            }
        }
        object = lg.a.a;
        string2 = v8.d;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("firstVisiblePosition:");
        ((StringBuilder)object3).append(n13);
        ((StringBuilder)object3).append("   lastVisiblePosition:");
        ((StringBuilder)object3).append(n14);
        object2 = ((StringBuilder)object3).toString();
        a$a.f((a$a)object, string2, (String)object2, false, 4, null);
        v8.h(n13, n14);
    }
}

