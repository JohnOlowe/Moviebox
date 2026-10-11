package com.transsion.edcation;

import com.transsion.edcation.bean.CourseListResp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.CourseManager$refreshCourseList$2$onSuccess$1", f = "CourseManager.kt", l = {87}, m = "invokeSuspend")
/* compiled from: source */
final class CourseManager$refreshCourseList$2$onSuccess$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ CourseListResp $data;
    final /* synthetic */ String $updateId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CourseManager$refreshCourseList$2$onSuccess$1(CourseListResp courseListResp, String str, Continuation<? super CourseManager$refreshCourseList$2$onSuccess$1> continuation) {
        super(2, continuation);
        this.$data = courseListResp;
        this.$updateId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CourseManager$refreshCourseList$2$onSuccess$1(this.$data, this.$updateId, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.transsion.edcation.bean.CourseBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.edcation.bean.CourseBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.transsion.edcation.bean.CourseBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.transsion.edcation.bean.CourseBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r3) goto L_0x0010
            kotlin.ResultKt.b(r5)
            goto L_0x0034
        L_0x0010:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0018:
            kotlin.ResultKt.b(r5)
            com.transsion.edcation.CourseManager r5 = com.transsion.edcation.CourseManager.f53240a
            kotlinx.coroutines.flow.x0 r5 = r5.j()
            com.transsion.edcation.bean.CourseListResp r1 = r4.$data
            if (r1 == 0) goto L_0x002a
            com.transsion.moviedetailapi.bean.Pager r1 = r1.getPager()
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            r4.label = r3
            java.lang.Object r5 = r5.emit(r1, r4)
            if (r5 != r0) goto L_0x0034
            return r0
        L_0x0034:
            com.transsion.edcation.bean.CourseListResp r5 = r4.$data
            if (r5 == 0) goto L_0x0067
            java.util.List r5 = r5.getItems()
            if (r5 == 0) goto L_0x0067
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.String r0 = r4.$updateId
            java.util.Iterator r5 = r5.iterator()
        L_0x0046:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x005e
            java.lang.Object r1 = r5.next()
            r3 = r1
            com.transsion.edcation.bean.CourseBean r3 = (com.transsion.edcation.bean.CourseBean) r3
            java.lang.String r3 = r3.getSubjectId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r0)
            if (r3 == 0) goto L_0x0046
            r2 = r1
        L_0x005e:
            com.transsion.edcation.bean.CourseBean r2 = (com.transsion.edcation.bean.CourseBean) r2
            if (r2 == 0) goto L_0x0067
            com.transsion.edcation.CourseManager r5 = com.transsion.edcation.CourseManager.f53240a
            r5.q(r2)
        L_0x0067:
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.edcation.CourseManager$refreshCourseList$2$onSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CourseManager$refreshCourseList$2$onSuccess$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
