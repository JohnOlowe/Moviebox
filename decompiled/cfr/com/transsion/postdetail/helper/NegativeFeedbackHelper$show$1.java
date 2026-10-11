/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import android.app.Dialog;
import android.content.Context;
import com.google.gson.Gson;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.util.m;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import com.transsion.postdetail.bean.NegativeFeedbackConfigBean;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.helper.f;
import com.transsion.postdetail.ui.dialog.h;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import xo.b;
import xo.b$a;

final class NegativeFeedbackHelper$show$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $authorId;
    final /* synthetic */ Context $context;
    final /* synthetic */ n0 $lifecycleScope;
    final /* synthetic */ Function0 $onSuccess;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $postId;
    private /* synthetic */ Object L$0;
    int label;

    NegativeFeedbackHelper$show$1(Context context, String string2, String string3, String string4, n0 n02, Function0 function0, Continuation continuation) {
        this.$context = context;
        this.$pageName = string2;
        this.$postId = string3;
        this.$authorId = string4;
        this.$lifecycleScope = n02;
        this.$onSuccess = function0;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(BaseDto baseDto, String string2, String string3, String string4, n0 n02, Function0 function0, NegativeFeedbackAction negativeFeedbackAction) {
        return NegativeFeedbackHelper$show$1.d(baseDto, string2, string3, string4, n02, function0, negativeFeedbackAction);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit d(BaseDto object, String string2, String string3, String string4, n0 object2, Function0 function0, NegativeFeedbackAction negativeFeedbackAction) {
        Object object3;
        String string5 = negativeFeedbackAction.getActionType();
        boolean bl = Intrinsics.c(string5, object3 = "NEGATIVE_ACTION_TYPE_REPORT");
        if (bl) {
            object = (NegativeFeedbackConfigBean)((BaseDto)object).getData();
            bl = false;
            string5 = null;
            if ((object = object != null ? ((NegativeFeedbackConfigBean)object).getReportConfig() : null) != null) {
                object = TheRouter.c("/postdetail/feedback_input");
                object2 = "extra_report_config_json";
                object = ((Navigator)object).K((String)object2, string2).K("extra_post_id", string3).K("extra_author_id", string4);
                string3 = negativeFeedbackAction.getActionType();
                object = ((Navigator)object).K("extra_action_type", string3);
                string2 = "extra_submit_toast_text";
                string3 = negativeFeedbackAction.getSubmitToastText();
                object = ((Navigator)object).K(string2, string3);
                int n8 = 3;
                Navigator.x((Navigator)object, null, null, n8, null);
                return Unit.a;
            }
        }
        object3 = NegativeFeedbackHelper.a;
        String string6 = negativeFeedbackAction.getActionType();
        String string7 = negativeFeedbackAction.getSubmitToastText();
        NegativeFeedbackHelper.d((NegativeFeedbackHelper)object3, string3, string4, string6, string7, (n0)object2, function0);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$pageName;
        String string3 = this.$postId;
        String string4 = this.$authorId;
        n0 n02 = this.$lifecycleScope;
        Function0 function0 = this.$onSuccess;
        NegativeFeedbackHelper$show$1 negativeFeedbackHelper$show$1 = new NegativeFeedbackHelper$show$1(context, string2, string3, string4, n02, function0, continuation);
        negativeFeedbackHelper$show$1.L$0 = object;
        return negativeFeedbackHelper$show$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NegativeFeedbackHelper$show$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NegativeFeedbackHelper$show$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object list2) {
        boolean bl;
        Throwable throwable2;
        boolean bl2;
        Object object;
        Object object2;
        block12: {
            block11: {
                object2 = IntrinsicsKt.f();
                boolean bl3 = this.label;
                object = null;
                bl2 = true;
                if (bl3) {
                    if (bl3 != bl2) {
                        list2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw list2;
                    }
                    try {
                        ResultKt.b(list2);
                        break block11;
                    }
                    finally {
                        break block12;
                    }
                }
                ResultKt.b(list2);
                list2 = (n0)this.L$0;
                try {
                    list2 = Result.Companion;
                    list2 = NegativeFeedbackHelper.a;
                    list2 = NegativeFeedbackHelper.b((NegativeFeedbackHelper)((Object)list2));
                    this.label = bl2;
                    list2 = b$a.a((b)((Object)list2), null, this, bl2 ? 1 : 0, null);
                    if (list2 != object2) break block11;
                    return object2;
                }
                catch (Throwable throwable2) {}
            }
            list2 = (BaseDto)((Object)list2);
            return Result.constructor-impl(list2);
        }
        object2 = Result.Companion;
        list2 = Result.constructor-impl(ResultKt.a(throwable2));
        object2 = Result.exceptionOrNull-impl(list2);
        if (object2 != null) {
            list2 = a.a;
            String string2 = NegativeFeedbackHelper.c();
            object2 = ((Throwable)object2).getMessage();
            object = new StringBuilder();
            ((StringBuilder)object).append("getNegativeFeedbackConfig error: ");
            ((StringBuilder)object).append((String)object2);
            object2 = ((StringBuilder)object).toString();
            ((a$a)((Object)list2)).i(string2, (String)object2, bl2);
            m.e(R$string.post_feedback_fail);
            return Unit.a;
        }
        Object object3 = list2;
        object3 = (BaseDto)((Object)list2);
        if ((list2 = (list2 = (NegativeFeedbackConfigBean)((BaseDto)object3).getData()) != null ? ((NegativeFeedbackConfigBean)((Object)list2)).getActions() : null) == null) {
            list2 = CollectionsKt.l();
        }
        if (bl = list2.isEmpty()) {
            return Unit.a;
        }
        object2 = new Gson();
        Object object4 = (NegativeFeedbackConfigBean)((BaseDto)object3).getData();
        if (object4 != null) {
            object = ((NegativeFeedbackConfigBean)object4).getReportConfig();
        }
        String string3 = ((Gson)object2).toJson(object);
        object4 = this.$context;
        object = this.$pageName;
        object2 = new h((Context)object4, list2, (String)object);
        String string4 = this.$postId;
        String string5 = this.$authorId;
        n0 n02 = this.$lifecycleScope;
        Function0 function0 = this.$onSuccess;
        list2 = new f((BaseDto)object3, string3, string4, string5, n02, function0);
        ((h)object2).j((Function1)((Object)list2));
        ((Dialog)object2).show();
        return Unit.a;
    }
}

