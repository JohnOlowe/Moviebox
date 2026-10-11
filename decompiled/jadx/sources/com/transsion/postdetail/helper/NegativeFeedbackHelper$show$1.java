package com.transsion.postdetail.helper;

import android.content.Context;
import bg.c;
import com.google.gson.Gson;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.util.m;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import com.transsion.postdetail.bean.NegativeFeedbackConfigBean;
import com.transsion.postdetail.bean.ReportConfig;
import com.transsion.postdetail.ui.dialog.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import xo.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.helper.NegativeFeedbackHelper$show$1", f = "NegativeFeedbackHelper.kt", l = {89}, m = "invokeSuspend")
/* compiled from: source */
final class NegativeFeedbackHelper$show$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $authorId;
    final /* synthetic */ Context $context;
    final /* synthetic */ n0 $lifecycleScope;
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $postId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NegativeFeedbackHelper$show$1(Context context, String str, String str2, String str3, n0 n0Var, Function0<Unit> function0, Continuation<? super NegativeFeedbackHelper$show$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$pageName = str;
        this.$postId = str2;
        this.$authorId = str3;
        this.$lifecycleScope = n0Var;
        this.$onSuccess = function0;
    }

    /* access modifiers changed from: private */
    public static final Unit d(BaseDto baseDto, String str, String str2, String str3, n0 n0Var, Function0 function0, NegativeFeedbackAction negativeFeedbackAction) {
        ReportConfig reportConfig;
        if (Intrinsics.c(negativeFeedbackAction.getActionType(), "NEGATIVE_ACTION_TYPE_REPORT")) {
            NegativeFeedbackConfigBean negativeFeedbackConfigBean = (NegativeFeedbackConfigBean) baseDto.getData();
            if (negativeFeedbackConfigBean != null) {
                reportConfig = negativeFeedbackConfigBean.getReportConfig();
            } else {
                reportConfig = null;
            }
            if (reportConfig != null) {
                Navigator.x(TheRouter.c("/postdetail/feedback_input").K("extra_report_config_json", str).K("extra_post_id", str2).K("extra_author_id", str3).K("extra_action_type", negativeFeedbackAction.getActionType()).K("extra_submit_toast_text", negativeFeedbackAction.getSubmitToastText()), (Context) null, (c) null, 3, (Object) null);
                return Unit.f74408a;
            }
        }
        NegativeFeedbackHelper.f57738a.l(str2, str3, negativeFeedbackAction.getActionType(), negativeFeedbackAction.getSubmitToastText(), n0Var, function0);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NegativeFeedbackHelper$show$1 negativeFeedbackHelper$show$1 = new NegativeFeedbackHelper$show$1(this.$context, this.$pageName, this.$postId, this.$authorId, this.$lifecycleScope, this.$onSuccess, continuation);
        negativeFeedbackHelper$show$1.L$0 = obj;
        return negativeFeedbackHelper$show$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        List<NegativeFeedbackAction> list;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        ReportConfig reportConfig = null;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            Result.Companion companion = Result.Companion;
            b b11 = NegativeFeedbackHelper.f57738a.g();
            this.label = 1;
            obj = b.a.a(b11, (String) null, this, 1, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl((BaseDto) obj);
        Throwable r02 = Result.m4exceptionOrNullimpl(obj2);
        if (r02 == null) {
            BaseDto baseDto = (BaseDto) obj2;
            NegativeFeedbackConfigBean negativeFeedbackConfigBean = (NegativeFeedbackConfigBean) baseDto.getData();
            if (negativeFeedbackConfigBean != null) {
                list = negativeFeedbackConfigBean.getActions();
            } else {
                list = null;
            }
            if (list == null) {
                list = CollectionsKt.l();
            }
            if (list.isEmpty()) {
                return Unit.f74408a;
            }
            Gson gson = new Gson();
            NegativeFeedbackConfigBean negativeFeedbackConfigBean2 = (NegativeFeedbackConfigBean) baseDto.getData();
            if (negativeFeedbackConfigBean2 != null) {
                reportConfig = negativeFeedbackConfigBean2.getReportConfig();
            }
            String json = gson.toJson((Object) reportConfig);
            h hVar = new h(this.$context, list, this.$pageName);
            hVar.j(new f(baseDto, json, this.$postId, this.$authorId, this.$lifecycleScope, this.$onSuccess));
            hVar.show();
            return Unit.f74408a;
        }
        a.f27369a.i(NegativeFeedbackHelper.f57739b, "getNegativeFeedbackConfig error: " + r02.getMessage(), true);
        m.e(R$string.post_feedback_fail);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((NegativeFeedbackHelper$show$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
