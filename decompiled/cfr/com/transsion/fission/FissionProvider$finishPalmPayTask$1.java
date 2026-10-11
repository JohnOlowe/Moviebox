/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.app.Activity;
import com.blankj.utilcode.util.a;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.bean.HomePopupEntity;
import com.transsion.bean.HomePopupInfo;
import com.transsion.commercializationapi.ICommonDialogApi;
import com.transsion.fission.FissionProvider;
import com.transsion.fission.activity.bean.PalmPayTaskInfo;
import com.transsion.fission.activity.bean.PalmPayTaskResult;
import com.transsion.fission.n;
import com.transsion.fission.o;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONObject;

final class FissionProvider$finishPalmPayTask$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $subjectType;
    int label;
    final /* synthetic */ FissionProvider this$0;

    FissionProvider$finishPalmPayTask$1(int n8, FissionProvider fissionProvider, Continuation continuation) {
        this.$subjectType = n8;
        this.this$0 = fissionProvider;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(boolean bl) {
        return FissionProvider$finishPalmPayTask$1.h(bl);
    }

    public static /* synthetic */ void d(HomePopupEntity homePopupEntity) {
        FissionProvider$finishPalmPayTask$1.g(homePopupEntity);
    }

    private static final void g(HomePopupEntity homePopupEntity) {
        Object object = new Object[]{};
        Class<ICommonDialogApi> clazz = ICommonDialogApi.class;
        if ((object = (ICommonDialogApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = new o();
            object.b(homePopupEntity, (Function1)((Object)clazz));
        }
    }

    private static final Unit h(boolean bl) {
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$subjectType;
        FissionProvider fissionProvider = this.this$0;
        object = new FissionProvider$finishPalmPayTask$1(n8, fissionProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FissionProvider$finishPalmPayTask$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FissionProvider$finishPalmPayTask$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        boolean bl;
        Object object5;
        block22: {
            Throwable throwable2;
            block21: {
                int n8;
                String string2;
                Object object6;
                Object object7;
                block20: {
                    boolean bl2;
                    block19: {
                        block18: {
                            object5 = IntrinsicsKt.f();
                            bl2 = this.label;
                            bl = true;
                            if (bl2) {
                                if (bl2 != bl) {
                                    object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object5;
                                }
                                ResultKt.b(object);
                                object4 = object;
                                break block18;
                            }
                            ResultKt.b(object);
                            bl2 = this.$subjectType;
                            object3 = this.this$0;
                            try {
                                object7 = Result.Companion;
                                object7 = new JSONObject();
                                object6 = "subjectType";
                                ((JSONObject)object7).put((String)object6, bl2 ? 1 : 0);
                                object4 = RequestBody.Companion;
                                object7 = ((JSONObject)object7).toString();
                                object6 = "toString(...)";
                                Intrinsics.g(object7, (String)object6);
                                object6 = MediaType.Companion;
                                string2 = "application/json";
                                object6 = ((MediaType$Companion)object6).parse(string2);
                                object4 = ((RequestBody$Companion)object4).create((String)object7, (MediaType)object6);
                                object3 = FissionProvider.k((FissionProvider)object3);
                                if (object3 == null) break block19;
                                object7 = vg.a.a;
                                object7 = ((vg.a$a)object7).a();
                                this.label = bl;
                                if ((object4 = object3.a((String)object7, (RequestBody)object4, this)) != object5) break block18;
                                return object5;
                            }
                            catch (Throwable throwable2) {
                                break block21;
                            }
                        }
                        object4 = (BaseDto)object4;
                        break block20;
                    }
                    bl2 = false;
                    object4 = null;
                }
                if (object4 != null) {
                    object5 = ((BaseDto)object4).getCode();
                } else {
                    n8 = 0;
                    object5 = null;
                }
                object3 = "0";
                n8 = Intrinsics.c(object5, object3);
                if (n8 != 0 && (object5 = ((BaseDto)object4).getData()) != null) {
                    int n9;
                    object5 = ((BaseDto)object4).getData();
                    if ((object5 = (PalmPayTaskResult)object5) != null) {
                        object5 = ((PalmPayTaskResult)object5).getTaskInfo();
                    } else {
                        n8 = 0;
                        object5 = null;
                    }
                    object3 = "kv_task_is_finished";
                    if (object5 != null && (n9 = ((PalmPayTaskInfo)object5).getProgress()) >= (n8 = ((PalmPayTaskInfo)object5).getTotalProgress())) {
                        object5 = c.a;
                        object5 = ((c)object5).b();
                        ((MMKV)object5).putBoolean((String)object3, bl);
                    } else {
                        object5 = c.a;
                        object5 = ((c)object5).b();
                        ((MMKV)object5).putBoolean((String)object3, false);
                    }
                    object5 = ((BaseDto)object4).getData();
                    object5 = (PalmPayTaskResult)object5;
                    if (object5 != null) {
                        object7 = object5 = ((PalmPayTaskResult)object5).getPopup();
                    } else {
                        n9 = 0;
                        object7 = null;
                    }
                    if (object7 != null) {
                        String string3 = "";
                        String string4 = "";
                        String string5 = "";
                        String string6 = "";
                        long l8 = 0L;
                        object6 = object5;
                        object5 = new HomePopupInfo(l8, string3, 0, string4, 0, string5, string6);
                        string2 = null;
                        long l9 = 0L;
                        object3 = object4;
                        object4 = new HomePopupEntity((HomePopupInfo)object7, (HomePopupInfo)object5, 0, l9);
                        object5 = a.b();
                        if (object5 != null) {
                            object2 = new n((HomePopupEntity)object4);
                            ((Activity)object5).runOnUiThread((Runnable)object2);
                        }
                    }
                }
                object5 = Unit.a;
                object5 = Result.constructor-impl(object5);
                break block22;
            }
            object4 = Result.Companion;
            object5 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object5 = Result.exceptionOrNull-impl(object5);
        if (object5 == null) {
            return Unit.a;
        }
        object4 = lg.a.a;
        object2 = new StringBuilder();
        object3 = "finishPalmPayTask() ---> getOrElse() --> it = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(object5);
        object5 = ((StringBuilder)object2).toString();
        bl = 2 != 0;
        a$a.m((a$a)object4, (String)object5, false, bl ? 1 : 0, null);
        return Unit.a;
    }
}

