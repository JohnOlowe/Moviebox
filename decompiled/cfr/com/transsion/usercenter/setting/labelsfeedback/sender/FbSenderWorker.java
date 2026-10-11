/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import bh.b;
import com.blankj.utilcode.util.o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.log.UploadLoggerManager;
import com.transsion.usercenter.setting.feedback.bean.FeedbackEntity;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$a;
import com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$b;
import com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$doWork$1;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import cw.c;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.RequestBody;
import yw.a;

public final class FbSenderWorker
extends CoroutineWorker {
    public FbSenderWorker(Context context, WorkerParameters workerParameters) {
        Intrinsics.h(context, "appContext");
        Intrinsics.h(workerParameters, "workerParams");
        super(context, workerParameters);
    }

    private final Object r(String object, String object2, FbDataModel object3, String string2, Continuation continuation) {
        int n8;
        int n9;
        int n10 = 1;
        String string3 = null;
        Object object4 = new Object[]{};
        Class<ILoginApi> clazz = ILoginApi.class;
        if ((object4 = (ILoginApi)TheRouter.d(clazz, (Object[])object4)) != null && (object4 = object4.i()) != null) {
            object4 = ((UserInfo)object4).getUserId();
        } else {
            n9 = 0;
            object4 = null;
        }
        clazz = new JsonObject();
        if (object4 == null) {
            object4 = "0";
        }
        ((JsonObject)((Object)clazz)).addProperty("uid", (String)object4);
        object4 = ((FbDataModel)object3).getContent();
        Object object5 = "content";
        ((JsonObject)((Object)clazz)).addProperty((String)object5, (String)object4);
        if (object != null) {
            object4 = new JsonArray();
            ((JsonArray)object4).add((String)object);
            object = "imageUrl";
            ((JsonObject)((Object)clazz)).add((String)object, (JsonElement)object4);
        }
        object4 = "";
        ((JsonObject)((Object)clazz)).addProperty("email", (String)object4);
        object = ((FbDataModel)object3).getContact().getWhole();
        if (object != null) {
            object4 = "whatsApp";
            ((JsonObject)((Object)clazz)).addProperty((String)object4, (String)object);
        }
        object4 = ((FbDataModel)object3).getPageName();
        ((JsonObject)((Object)clazz)).addProperty("pageName", (String)object4);
        object = ((FbDataModel)object3).getUgcVideoId();
        if (object != null) {
            object4 = "ugcVideoId";
            ((JsonObject)((Object)clazz)).addProperty((String)object4, (String)object);
        }
        if ((object = ((FbDataModel)object3).getSubjectId()) != null) {
            object4 = "subjectId";
            ((JsonObject)((Object)clazz)).addProperty((String)object4, (String)object);
        }
        if ((object = ((FbDataModel)object3).getTv()) != null) {
            object4 = StringCompanionObject.a;
            n9 = object.getSeason();
            object4 = Boxing.d(n9);
            object5 = new Object[n10];
            object5[0] = object4;
            object4 = Arrays.copyOf(object5, n10);
            object5 = "%02d";
            object4 = String.format((String)object5, (Object[])object4);
            String string4 = "format(...)";
            Intrinsics.g(object4, string4);
            n8 = object.getEpisode();
            object = Boxing.d(n8);
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            object = Arrays.copyOf(objectArray, n10);
            object = String.format((String)object5, object);
            Intrinsics.g(object, string4);
            CharSequence charSequence = new StringBuilder();
            charSequence.append("S");
            charSequence.append((String)object4);
            string3 = "  E";
            charSequence.append(string3);
            charSequence.append((String)object);
            object = charSequence.toString();
            charSequence = "season";
            ((JsonObject)((Object)clazz)).addProperty((String)charSequence, (String)object);
        }
        ((JsonObject)((Object)clazz)).addProperty("logId", (String)object2);
        object = ((FbDataModel)object3).getSelectedId();
        n8 = object != null ? object.intValue() : -1;
        object = Boxing.d(n8);
        ((JsonObject)((Object)clazz)).addProperty("label", (Number)object);
        ((JsonObject)((Object)clazz)).addProperty("tempBucket", string2);
        object = b.a;
        object2 = ((JsonElement)((Object)clazz)).toString();
        object3 = "toString(...)";
        Intrinsics.g(object2, (String)object3);
        object = object.a(object2);
        if (object != null) {
            object2 = (a)zg.c.e.a().h(a.class);
            object3 = vg.a.a.a();
            return object2.c((String)object3, (RequestBody)object, continuation);
        }
        object = new Error("can not find feedback body");
        throw object;
    }

    private final Object s(String object, Continuation continuation) {
        Object object2 = IntrinsicsKt.c(continuation);
        Object object3 = new SafeContinuation((Continuation)object2);
        object2 = c.a;
        UploadFileType uploadFileType = UploadFileType.OBJECT_NAME_IMAGE;
        FbSenderWorker$a fbSenderWorker$a = new FbSenderWorker$a((Continuation)object3);
        boolean bl = true;
        ((c)object2).f((String)object, uploadFileType, bl, fbSenderWorker$a);
        object = ((SafeContinuation)object3).a();
        object3 = IntrinsicsKt.f();
        if (object == object3) {
            DebugProbesKt.c(continuation);
        }
        return object;
    }

    private final Object t(Continuation continuation) {
        Object object = IntrinsicsKt.c(continuation);
        Object object2 = new SafeContinuation((Continuation)object);
        object = new FbSenderWorker$b((Continuation)object2);
        UploadLoggerManager uploadLoggerManager = UploadLoggerManager.a;
        uploadLoggerManager.k((cw.a)object);
        object2 = ((SafeContinuation)object2).a();
        object = IntrinsicsKt.f();
        if (object2 == object) {
            DebugProbesKt.c(continuation);
        }
        return object2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object n(Continuation var1_1) {
        block18: {
            block17: {
                block19: {
                    block20: {
                        block21: {
                            block22: {
                                var2_3 = var1_1 instanceof FbSenderWorker$doWork$1;
                                if (!var2_3) ** GOTO lbl-1000
                                var3_4 = var1_1;
                                var3_4 = (FbSenderWorker$doWork$1)var1_1;
                                var4_5 = var3_4.label;
                                var5_6 = -1 << -1;
                                var6_7 = var4_5 & var5_6;
                                if (var6_7 != 0) {
                                    var3_4.label = var4_5 -= var5_6;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var3_4 = new FbSenderWorker$doWork$1(this, (Continuation)var1_1);
                                }
                                var7_8 = var3_4;
                                var1_1 = var3_4.result;
                                var3_4 = IntrinsicsKt.f();
                                var4_5 = var7_8.label;
                                var8_9 = "failure(...)";
                                var5_6 = 4;
                                var6_7 = 3;
                                var9_10 = 2;
                                var10_11 = 1;
                                if (var4_5 == 0) break block19;
                                if (var4_5 == var10_11) break block20;
                                if (var4_5 == var9_10) break block21;
                                if (var4_5 == var6_7) break block22;
                                if (var4_5 != var5_6) {
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                try {
                                    ResultKt.b(var1_1);
                                    ** GOTO lbl-1000
                                }
                                catch (Exception var1_2) {
                                    break block17;
                                }
                            }
                            var11_12 = (Ref$ObjectRef)var7_8.L$2;
                            var12_13 = (Ref$ObjectRef)var7_8.L$1;
                            var13_14 = (FbDataModel)var7_8.L$0;
                            {
                                ResultKt.b(var1_1);
                                ** GOTO lbl-1000
                            }
                        }
                        var11_12 = (Ref$ObjectRef)var7_8.L$3;
                        var13_14 = (Ref$ObjectRef)var7_8.L$2;
                        var14_15 = (Ref$ObjectRef)var7_8.L$1;
                        var15_16 = (FbDataModel)var7_8.L$0;
                        {
                            ResultKt.b(var1_1);
                            ** GOTO lbl-1000
                        }
                    }
                    var11_12 = (Ref$ObjectRef)var7_8.L$4;
                    var14_15 = (String)var7_8.L$3;
                    var15_16 = (Ref$ObjectRef)var7_8.L$2;
                    var16_17 = (Ref$ObjectRef)var7_8.L$1;
                    var17_18 = (FbDataModel)var7_8.L$0;
                    {
                        ResultKt.b(var1_1);
                        var18_19 = var15_16;
                        var15_16 = var14_15;
                        var14_15 = var18_19;
                        ** GOTO lbl-1000
                    }
                }
                ResultKt.b(var1_1);
                var1_1 = this.e().g("key_work_data");
                var11_12 = FbDataModel.class;
                var1_1 = (FbDataModel)o.d((String)var1_1, (Class)var11_12);
                if (var1_1 != null) ** GOTO lbl-1000
                var1_1 = s$a.a();
                Intrinsics.g(var1_1, var8_9);
                return var1_1;
lbl-1000:
                // 1 sources

                {
                    var11_12 = new Ref$ObjectRef();
                    var14_15 = new Ref$ObjectRef();
                    var15_16 = var1_1.getImagePath();
                    if (var15_16 == null) ** GOTO lbl102
                    var7_8.L$0 = var1_1;
                    var7_8.L$1 = var11_12;
                    var7_8.L$2 = var14_15;
                    var7_8.L$3 = var15_16;
                    var7_8.L$4 = var11_12;
                    var7_8.label = var10_11;
                    var16_17 = this.s((String)var15_16, var7_8);
                    if (var16_17 == var3_4) {
                        return var3_4;
                    }
                    var17_18 = var1_1;
                    var1_1 = var16_17;
                    var16_17 = var11_12;
                }
lbl-1000:
                // 2 sources

                {
                    var1_1 = (Pair)var1_1;
                    var11_12.element = var1_1 = var1_1.getFirst();
                    var7_8.L$0 = var17_18;
                    var7_8.L$1 = var16_17;
                    var7_8.L$2 = var14_15;
                    var7_8.L$3 = var14_15;
                    var7_8.L$4 = null;
                    var7_8.label = var9_10;
                    var1_1 = this.s((String)var15_16, var7_8);
                    if (var1_1 == var3_4) {
                        return var3_4;
                    }
                    var11_12 = var14_15;
                    var13_14 = var14_15;
                    var14_15 = var16_17;
                    var15_16 = var17_18;
                }
lbl-1000:
                // 2 sources

                {
                    block23: {
                        var1_1 = (Pair)var1_1;
                        var11_12.element = var1_1 = var1_1.getSecond();
                        var11_12 = var13_14;
                        var1_1 = var15_16;
                        break block23;
lbl102:
                        // 1 sources

                        var18_20 = var14_15;
                        var14_15 = var11_12;
                        var11_12 = var18_20;
                    }
                    var7_8.L$0 = var1_1;
                    var7_8.L$1 = var14_15;
                    var7_8.L$2 = var11_12;
                    var7_8.L$3 = null;
                    var7_8.label = var6_7;
                    var12_13 = this.t(var7_8);
                    if (var12_13 == var3_4) {
                        return var3_4;
                    }
                    var13_14 = var1_1;
                    var1_1 = var12_13;
                    var12_13 = var14_15;
                }
lbl-1000:
                // 2 sources

                {
                    var1_1 = (String)var1_1;
                    var12_13 = var12_13.element;
                    var12_13 = (String)var12_13;
                    var14_15 = var11_12 = var11_12.element;
                    var14_15 = (String)var11_12;
                    var7_8.L$0 = null;
                    var7_8.L$1 = null;
                    var7_8.L$2 = null;
                    var7_8.label = var5_6;
                    var11_12 = this;
                    var19_21 = var12_13;
                    var12_13 = var1_1;
                    var1_1 = this.r((String)var19_21, (String)var1_1, (FbDataModel)var13_14, (String)var14_15, var7_8);
                    if (var1_1 != var3_4) ** GOTO lbl-1000
                    return var3_4;
                }
lbl-1000:
                // 2 sources

                {
                    var1_1 = (BaseDto)var1_1;
                    var1_1 = var1_1.getData();
                    var1_1 = (FeedbackEntity)var1_1;
                    if (var1_1 != null && (var20_22 = var1_1.getResult()) == var10_11) {
                        var1_1 = s$a.c();
                        var3_4 = "success(...)";
                        Intrinsics.g(var1_1, (String)var3_4);
                        return var1_1;
                    }
                    break block18;
                }
            }
            var1_2.printStackTrace();
        }
        var1_1 = s$a.a();
        Intrinsics.g(var1_1, var8_9);
        return var1_1;
    }
}

