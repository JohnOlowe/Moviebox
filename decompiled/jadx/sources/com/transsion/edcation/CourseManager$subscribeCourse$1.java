package com.transsion.edcation;

import android.util.Log;
import com.transsion.edcation.bean.CourseBody;
import com.transsion.edcation.c;
import com.transsion.moviedetailapi.bean.Subject;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lz.h;
import sg.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.CourseManager$subscribeCourse$1", f = "CourseManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class CourseManager$subscribeCourse$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Subject $course;
    final /* synthetic */ Boolean $subscribeStatus;
    int label;

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final a f53253a = new a();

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
        final /* synthetic */ Subject f53254d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f53255e;

        b(Subject subject, int i11) {
            this.f53254d = subject;
            this.f53255e = i11;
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
            this.f53254d.setSeenStatus(Integer.valueOf(this.f53255e));
            CourseManager.f53240a.q(uk.a.a(this.f53254d));
            if (this.f53255e == 1) {
                com.tn.lib.widget.toast.core.h.f33286a.k(R$string.course_add_success);
            } else {
                com.tn.lib.widget.toast.core.h.f33286a.k(R$string.course_remove_success);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CourseManager$subscribeCourse$1(Subject subject, Boolean bool, Continuation<? super CourseManager$subscribeCourse$1> continuation) {
        super(2, continuation);
        this.$course = subject;
        this.$subscribeStatus = bool;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CourseManager$subscribeCourse$1(this.$course, this.$subscribeStatus, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            Subject subject = this.$course;
            Boolean bool = this.$subscribeStatus;
            Unit unit = null;
            try {
                Result.Companion companion = Result.Companion;
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    return Unit.f74408a;
                }
                boolean z10 = false;
                if (bool != null) {
                    z10 = bool.booleanValue();
                } else {
                    Integer seenStatus = subject.getSeenStatus();
                    if (seenStatus != null) {
                        if (seenStatus.intValue() == 0) {
                            z10 = true;
                        }
                    }
                }
                c.a.d(CourseManager.f53240a.l(), (String) null, new CourseBody(subjectId, z10 ? 1 : 0), 1, (Object) null).v(qz.a.c()).x(a.f53253a).f(d.f27513a.c()).subscribe(new b(subject, z10));
                obj2 = Result.m1constructorimpl(Unit.f74408a);
                if (!Result.m7isFailureimpl(obj2)) {
                    unit = obj2;
                }
                Unit unit2 = unit;
                if (unit2 != null) {
                    Log.e("subscribeCourse", "error: " + unit2);
                }
                return Unit.f74408a;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CourseManager$subscribeCourse$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
