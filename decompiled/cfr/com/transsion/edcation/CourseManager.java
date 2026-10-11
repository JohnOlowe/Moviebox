/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import androidx.fragment.app.FragmentManager;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.edcation.CourseManager$a;
import com.transsion.edcation.CourseManager$notifyCourse$1;
import com.transsion.edcation.CourseManager$refreshCourseList$2;
import com.transsion.edcation.CourseManager$subscribeCourse$1;
import com.transsion.edcation.CourseManager$subscribeCourseById$1;
import com.transsion.edcation.CourseManager$updateCourse$1;
import com.transsion.edcation.CourseManager$updateCourseList$1;
import com.transsion.edcation.a;
import com.transsion.edcation.b;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.c;
import com.transsion.edcation.c$a;
import com.transsion.edcation.dialog.InterestSelectDialog;
import com.transsion.moviedetailapi.bean.Subject;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lz.h;
import sg.d;

public final class CourseManager
implements n0 {
    public static final CourseManager a;
    private static final Lazy b;
    private static final Lazy c;
    private static boolean d;
    private static final x0 e;
    private static final kotlinx.coroutines.flow.y0 f;
    private static final kotlinx.coroutines.flow.y0 g;
    private static final x0 h;
    private static t1 i;
    private static final CoroutineContext j;

    static {
        Object object = new CourseManager();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
        object = new b();
        c = LazyKt.b((Function0)object);
        int n8 = 1;
        d = n8;
        int n9 = 7;
        e = d1.b(0, 0, null, n9, null);
        f = j1.a(null);
        ArrayList arrayList = new ArrayList();
        g = j1.a(arrayList);
        h = d1.b(0, 0, null, n9, null);
        i0 i02 = y0.b();
        object = l2.b(null, n8, null);
        j = i02.plus((CoroutineContext)object);
    }

    private CourseManager() {
    }

    public static /* synthetic */ boolean a() {
        return CourseManager.o();
    }

    public static /* synthetic */ c b() {
        return CourseManager.p();
    }

    public static final /* synthetic */ c c(CourseManager courseManager) {
        return courseManager.l();
    }

    public static final /* synthetic */ void e(CourseManager courseManager, CourseBean courseBean) {
        courseManager.q(courseBean);
    }

    public static final /* synthetic */ Object f(CourseManager courseManager, CourseBean courseBean, Continuation continuation) {
        return courseManager.x(courseBean, continuation);
    }

    public static final /* synthetic */ void g(CourseManager courseManager, List list2, String string2) {
        courseManager.y(list2, string2);
    }

    private final c l() {
        return (c)b.getValue();
    }

    private final boolean n() {
        return (Boolean)c.getValue();
    }

    private static final boolean o() {
        return com.transsion.baselib.report.launch.b.a.b().getBoolean("edu_interest_dialog", true);
    }

    private static final c p() {
        return (c)zg.c.e.a().h(c.class);
    }

    private final void q(CourseBean courseBean) {
        t1 t12 = i;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        CourseManager$notifyCourse$1 courseManager$notifyCourse$1 = new CourseManager$notifyCourse$1(courseBean, null);
        i = kotlinx.coroutines.i.d(this, null, null, courseManager$notifyCourse$1, 3, null);
    }

    public static /* synthetic */ void s(CourseManager courseManager, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "1";
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        courseManager.r(string2, string3);
    }

    public static /* synthetic */ void v(CourseManager courseManager, Subject subject, Boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = null;
        }
        courseManager.u(subject, bl);
    }

    /*
     * Unable to fully structure code
     */
    private final Object x(CourseBean var1_1, Continuation var2_2) {
        block13: {
            block14: {
                block10: {
                    block11: {
                        block12: {
                            var3_3 = var2_2 instanceof CourseManager$updateCourse$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (CourseManager$updateCourse$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new CourseManager$updateCourse$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block10;
                            if (var6_6 == var9_9) break block11;
                            if (var6_6 != var7_7) break block12;
                            ResultKt.b(var2_2);
                            break block13;
                        }
                        var1_1 = new Object("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = (List)var4_4.L$0;
                    ResultKt.b(var2_2);
                    break block14;
                }
                ResultKt.b(var2_2);
                var2_2 = (List)CourseManager.g.getValue();
                if (var2_2 != null) {
                    block9: {
                        var10_10 = var2_2;
                        var10_10 = ((Iterable)var2_2).iterator();
                        while (var11_11 = var10_10.hasNext()) {
                            var12_13 = (CourseBean)var10_10.next();
                            var13_14 = var12_13;
                            var13_14 = ((CourseBean)var12_13).getSubjectId();
                            var15_16 = Intrinsics.c(var13_14, var14_15 = var1_1.getSubjectId());
                            if (!var15_16) continue;
                            break block9;
                        }
                        var11_11 = false;
                        var12_13 = null;
                    }
                    var12_13 = var12_13;
                } else {
                    var11_12 = false;
                    var12_13 = null;
                }
                if (var12_13 != null) {
                    var6_6 = (int)var2_2.remove(var12_13);
                    Boxing.a((boolean)var6_6);
                }
                if ((var6_6 = var1_1.getSeenStatus()) == var9_9 && var2_2 != null) {
                    var6_6 = 0;
                    var10_10 = null;
                    var2_2.add(0, (Object)var1_1);
                }
                var1_1 = CourseManager.g;
                var4_4.L$0 = var2_2;
                var4_4.label = var9_9;
                if ((var1_1 = var1_1.emit(var2_2, var4_4)) == var8_8) {
                    return var8_8;
                }
                var1_1 = var2_2;
            }
            var2_2 = CourseManager.f;
            var1_1 = var1_1 != null ? (CourseBean)CollectionsKt.k0((List)var1_1) : null;
            var4_4.L$0 = null;
            var4_4.label = var7_7;
            var1_1 = var2_2.emit(var1_1, var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }

    private final void y(List list2, String string2) {
        CourseManager$updateCourseList$1 courseManager$updateCourseList$1 = new CourseManager$updateCourseList$1(string2, list2, null);
        kotlinx.coroutines.i.d(this, null, null, courseManager$updateCourseList$1, 3, null);
    }

    public CoroutineContext getCoroutineContext() {
        return j;
    }

    public final void h(FragmentManager fragmentManager) {
        Object object = "fragmentManager";
        Intrinsics.h(fragmentManager, (String)object);
        boolean bl = this.n();
        if (bl && (bl = d)) {
            object = new InterestSelectDialog();
            String string2 = "InterestSelectDialog";
            ((BaseDialogFragment)object).show(fragmentManager, string2);
        }
    }

    public final kotlinx.coroutines.flow.y0 i() {
        return g;
    }

    public final x0 j() {
        return h;
    }

    public final x0 k() {
        return e;
    }

    public final kotlinx.coroutines.flow.y0 m() {
        return f;
    }

    public final void r(String string2, String string3) {
        Intrinsics.h(string2, "page");
        j j8 = c$a.b(this.l(), null, string2, 0, 5, null);
        Object object = qz.a.c();
        j8 = j8.v((Scheduler)object);
        object = CourseManager$a.a;
        j8 = j8.x((h)object);
        object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new CourseManager$refreshCourseList$2(string2, string3);
        j8.subscribe((o)object);
    }

    public final void t(boolean bl) {
        d = bl;
    }

    public final void u(Subject subject, Boolean bl) {
        if (subject == null) {
            return;
        }
        CourseManager$subscribeCourse$1 courseManager$subscribeCourse$1 = new CourseManager$subscribeCourse$1(subject, bl, null);
        kotlinx.coroutines.i.d(this, null, null, courseManager$subscribeCourse$1, 3, null);
    }

    public final void w(String string2, Integer n8) {
        if (string2 == null) {
            return;
        }
        CourseManager$subscribeCourseById$1 courseManager$subscribeCourseById$1 = new CourseManager$subscribeCourseById$1(n8, string2, null);
        kotlinx.coroutines.i.d(this, null, null, courseManager$subscribeCourseById$1, 3, null);
    }
}

