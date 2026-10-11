package com.transsion.edcation;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.moviedetailapi.bean.Cover;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lz.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.CourseManager$subscribeCourseById$1", f = "CourseManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class CourseManager$subscribeCourseById$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $status;
    final /* synthetic */ String $subjectId;
    int label;

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final a f53256a = new a();

        a() {
        }

        /* renamed from: a */
        public final m apply(Throwable th2) {
            Intrinsics.h(th2, "it");
            return j.l(th2);
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f53257d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f53258e;

        b(int i11, String str) {
            this.f53257d = i11;
            this.f53258e = str;
        }

        public void a(String str, String str2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("error: ");
            sb2.append(str);
            sb2.append(", msg:");
            sb2.append(str2);
            com.tn.lib.widget.toast.core.h.f33286a.k(R$string.course_default_failed);
        }

        /* renamed from: e */
        public void c(String str) {
            super.c(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("data:");
            sb2.append(str);
            int i11 = this.f53257d;
            if (i11 == 0) {
                CourseManager courseManager = CourseManager.f53240a;
                CourseBean courseBean = r2;
                CourseBean courseBean2 = new CourseBean(this.f53258e, (Integer) null, i11, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, 0, (String) null, 2042, (DefaultConstructorMarker) null);
                courseManager.q(courseBean);
                com.tn.lib.widget.toast.core.h.f33286a.k(R$string.course_remove_success);
                return;
            }
            CourseManager.s(CourseManager.f53240a, (String) null, this.f53258e, 1, (Object) null);
            com.tn.lib.widget.toast.core.h.f33286a.k(R$string.course_add_success);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CourseManager$subscribeCourseById$1(Integer num, String str, Continuation<? super CourseManager$subscribeCourseById$1> continuation) {
        super(2, continuation);
        this.$status = num;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CourseManager$subscribeCourseById$1(this.$status, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r5.label
            if (r0 != 0) goto L_0x0084
            kotlin.ResultKt.b(r6)
            java.lang.Integer r6 = r5.$status
            java.lang.String r0 = r5.$subjectId
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0054 }
            r2 = 1
            if (r6 != 0) goto L_0x0015
            goto L_0x001d
        L_0x0015:
            int r6 = r6.intValue()     // Catch:{ all -> 0x0054 }
            if (r6 != 0) goto L_0x001d
            r6 = r2
            goto L_0x001e
        L_0x001d:
            r6 = 0
        L_0x001e:
            com.transsion.edcation.CourseManager r3 = com.transsion.edcation.CourseManager.f53240a     // Catch:{ all -> 0x0054 }
            com.transsion.edcation.c r3 = r3.l()     // Catch:{ all -> 0x0054 }
            com.transsion.edcation.bean.CourseBody r4 = new com.transsion.edcation.bean.CourseBody     // Catch:{ all -> 0x0054 }
            r4.<init>(r0, r6)     // Catch:{ all -> 0x0054 }
            io.reactivex.rxjava3.core.j r2 = com.transsion.edcation.c.a.d(r3, r1, r4, r2, r1)     // Catch:{ all -> 0x0054 }
            io.reactivex.rxjava3.core.Scheduler r3 = qz.a.c()     // Catch:{ all -> 0x0054 }
            io.reactivex.rxjava3.core.j r2 = r2.v(r3)     // Catch:{ all -> 0x0054 }
            com.transsion.edcation.CourseManager$subscribeCourseById$1$a r3 = com.transsion.edcation.CourseManager$subscribeCourseById$1.a.f53256a     // Catch:{ all -> 0x0054 }
            io.reactivex.rxjava3.core.j r2 = r2.x(r3)     // Catch:{ all -> 0x0054 }
            sg.d r3 = sg.d.f27513a     // Catch:{ all -> 0x0054 }
            io.reactivex.rxjava3.core.n r3 = r3.c()     // Catch:{ all -> 0x0054 }
            io.reactivex.rxjava3.core.j r2 = r2.f(r3)     // Catch:{ all -> 0x0054 }
            com.transsion.edcation.CourseManager$subscribeCourseById$1$b r3 = new com.transsion.edcation.CourseManager$subscribeCourseById$1$b     // Catch:{ all -> 0x0054 }
            r3.<init>(r6, r0)     // Catch:{ all -> 0x0054 }
            r2.subscribe(r3)     // Catch:{ all -> 0x0054 }
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0054 }
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)     // Catch:{ all -> 0x0054 }
            goto L_0x005f
        L_0x0054:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)
        L_0x005f:
            boolean r0 = kotlin.Result.m7isFailureimpl(r6)
            if (r0 == 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r1 = r6
        L_0x0067:
            kotlin.Unit r1 = (kotlin.Unit) r1
            if (r1 == 0) goto L_0x0081
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "error: "
            r6.append(r0)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = "subscribeCourse"
            android.util.Log.e(r0, r6)
        L_0x0081:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        L_0x0084:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.edcation.CourseManager$subscribeCourseById$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CourseManager$subscribeCourseById$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
