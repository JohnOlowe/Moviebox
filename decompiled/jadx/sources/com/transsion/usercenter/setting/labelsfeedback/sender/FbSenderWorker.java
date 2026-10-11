package com.transsion.usercenter.setting.labelsfeedback.sender;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bh.b;
import com.cloud.config.utils.CommonUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import com.transsion.upload.log.UploadLoggerManager;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.RequestBody;
import zg.c;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\t\u001a\u00020\bH@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bH@¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\bH@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H@¢\u0006\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/transsion/usercenter/setting/labelsfeedback/sender/FbSenderWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "imagePath", "Lkotlin/Pair;", "s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageUrl", "logId", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "model", "tempBucket", "Lcom/tn/lib/net/bean/BaseDto;", "Lcom/transsion/usercenter/setting/feedback/bean/FeedbackEntity;", "r", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/s$a;", "n", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FbSenderWorker extends CoroutineWorker {

    /* compiled from: source */
    public static final class a implements cw.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f69572a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Continuation f69573b;

        a(Continuation continuation) {
            this.f69573b = continuation;
        }

        public void a(String str, long j11, long j12) {
            Intrinsics.h(str, "localFilePath");
        }

        public void b(String str, String str2, String str3) {
            Intrinsics.h(str, "localFilePath");
            Intrinsics.h(str2, "url");
            Intrinsics.h(str3, "bucket");
            if (!this.f69572a) {
                Continuation continuation = this.f69573b;
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m1constructorimpl(new Pair(str2, str3)));
                this.f69572a = true;
            }
        }

        public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
            if (!this.f69572a) {
                Continuation continuation = this.f69573b;
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m1constructorimpl(ResultKt.a(new Error("unable to upload log"))));
                this.f69572a = true;
            }
        }
    }

    /* compiled from: source */
    public static final class b implements cw.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f69574a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Continuation f69575b;

        b(Continuation continuation) {
            this.f69575b = continuation;
        }

        public void a(String str, long j11, long j12) {
            Intrinsics.h(str, "uploadKey");
        }

        public void b(String str, String str2, String str3) {
            Intrinsics.h(str, "uploadKey");
            Intrinsics.h(str2, "url");
            Intrinsics.h(str3, "bucket");
            if (!this.f69574a) {
                this.f69575b.resumeWith(Result.m1constructorimpl(str));
                this.f69574a = true;
            }
        }

        public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
            if (!this.f69574a) {
                Continuation continuation = this.f69575b;
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m1constructorimpl(ResultKt.a(new Error("unable to upload log"))));
                this.f69574a = true;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FbSenderWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.h(context, "appContext");
        Intrinsics.h(workerParameters, "workerParams");
    }

    private final Object r(String str, String str2, FbDataModel fbDataModel, String str3, Continuation continuation) {
        String str4;
        int i11;
        UserInfo i12;
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi == null || (i12 = iLoginApi.i()) == null) {
            str4 = null;
        } else {
            str4 = i12.getUserId();
        }
        JsonObject jsonObject = new JsonObject();
        if (str4 == null) {
            str4 = "0";
        }
        jsonObject.addProperty(CommonUtils.PARAM_UID, str4);
        jsonObject.addProperty("content", fbDataModel.getContent());
        if (str != null) {
            JsonArray jsonArray = new JsonArray();
            jsonArray.add(str);
            jsonObject.add("imageUrl", jsonArray);
        }
        jsonObject.addProperty("email", "");
        String whole = fbDataModel.getContact().getWhole();
        if (whole != null) {
            jsonObject.addProperty("whatsApp", whole);
        }
        jsonObject.addProperty("pageName", fbDataModel.getPageName());
        String ugcVideoId = fbDataModel.getUgcVideoId();
        if (ugcVideoId != null) {
            jsonObject.addProperty("ugcVideoId", ugcVideoId);
        }
        String subjectId = fbDataModel.getSubjectId();
        if (subjectId != null) {
            jsonObject.addProperty("subjectId", subjectId);
        }
        FbTvData tv2 = fbDataModel.getTv();
        if (tv2 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Boxing.d(tv2.getSeason())}, 1));
            Intrinsics.g(format, "format(...)");
            String format2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Boxing.d(tv2.getEpisode())}, 1));
            Intrinsics.g(format2, "format(...)");
            jsonObject.addProperty("season", "S" + format + "  E" + format2);
        }
        jsonObject.addProperty("logId", str2);
        Integer selectedId = fbDataModel.getSelectedId();
        if (selectedId != null) {
            i11 = selectedId.intValue();
        } else {
            i11 = -1;
        }
        jsonObject.addProperty("label", (Number) Boxing.d(i11));
        jsonObject.addProperty("tempBucket", str3);
        b.a aVar = bh.b.f21719a;
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        RequestBody a11 = aVar.a(jsonElement);
        if (a11 != null) {
            return ((yw.a) c.f2522e.a().h(yw.a.class)).c(vg.a.f27554a.a(), a11, continuation);
        }
        throw new Error("can not find feedback body");
    }

    private final Object s(String str, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.c(continuation));
        cw.c.f72861a.f(str, UploadFileType.OBJECT_NAME_IMAGE, true, new a(safeContinuation));
        Object a11 = safeContinuation.a();
        if (a11 == IntrinsicsKt.f()) {
            DebugProbesKt.c(continuation);
        }
        return a11;
    }

    private final Object t(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.c(continuation));
        UploadLoggerManager.f68772a.k(new b(safeContinuation));
        Object a11 = safeContinuation.a();
        if (a11 == IntrinsicsKt.f()) {
            DebugProbesKt.c(continuation);
        }
        return a11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e3 A[Catch:{ Exception -> 0x0038 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e4 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0106 A[Catch:{ Exception -> 0x0038 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0107 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0127 A[Catch:{ Exception -> 0x0038 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object n(kotlin.coroutines.Continuation r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$doWork$1
            if (r0 == 0) goto L_0x0014
            r0 = r15
            com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$doWork$1 r0 = (com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$doWork$1 r0 = new com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker$doWork$1
            r0.<init>(r14, r15)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r15 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r6.label
            java.lang.String r7 = "failure(...)"
            r2 = 4
            r3 = 3
            r4 = 2
            r8 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0084
            if (r1 == r8) goto L_0x0069
            if (r1 == r4) goto L_0x0054
            if (r1 == r3) goto L_0x0043
            if (r1 != r2) goto L_0x003b
            kotlin.ResultKt.b(r15)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0128
        L_0x0038:
            r15 = move-exception
            goto L_0x0142
        L_0x003b:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0043:
            java.lang.Object r1 = r6.L$2
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
            java.lang.Object r4 = r6.L$0
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r4 = (com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel) r4
            kotlin.ResultKt.b(r15)     // Catch:{ Exception -> 0x0038 }
            goto L_0x010a
        L_0x0054:
            java.lang.Object r1 = r6.L$3
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r4 = r6.L$2
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            java.lang.Object r9 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r10 = r6.L$0
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r10 = (com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel) r10
            kotlin.ResultKt.b(r15)     // Catch:{ Exception -> 0x0038 }
            goto L_0x00e8
        L_0x0069:
            java.lang.Object r1 = r6.L$4
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r9 = r6.L$3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r6.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref.ObjectRef) r10
            java.lang.Object r11 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref.ObjectRef) r11
            java.lang.Object r12 = r6.L$0
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r12 = (com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel) r12
            kotlin.ResultKt.b(r15)     // Catch:{ Exception -> 0x0038 }
            r13 = r10
            r10 = r9
            r9 = r13
            goto L_0x00c9
        L_0x0084:
            kotlin.ResultKt.b(r15)
            androidx.work.f r15 = r14.e()
            java.lang.String r1 = "key_work_data"
            java.lang.String r15 = r15.g(r1)
            java.lang.Class<com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel> r1 = com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel.class
            java.lang.Object r15 = com.blankj.utilcode.util.o.d(r15, r1)
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r15 = (com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel) r15
            if (r15 != 0) goto L_0x00a3
            androidx.work.s$a r15 = androidx.work.s.a.a()
            kotlin.jvm.internal.Intrinsics.g(r15, r7)
            return r15
        L_0x00a3:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ Exception -> 0x0038 }
            r1.<init>()     // Catch:{ Exception -> 0x0038 }
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ Exception -> 0x0038 }
            r9.<init>()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r10 = r15.getImagePath()     // Catch:{ Exception -> 0x0038 }
            if (r10 == 0) goto L_0x00f3
            r6.L$0 = r15     // Catch:{ Exception -> 0x0038 }
            r6.L$1 = r1     // Catch:{ Exception -> 0x0038 }
            r6.L$2 = r9     // Catch:{ Exception -> 0x0038 }
            r6.L$3 = r10     // Catch:{ Exception -> 0x0038 }
            r6.L$4 = r1     // Catch:{ Exception -> 0x0038 }
            r6.label = r8     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r11 = r14.s(r10, r6)     // Catch:{ Exception -> 0x0038 }
            if (r11 != r0) goto L_0x00c6
            return r0
        L_0x00c6:
            r12 = r15
            r15 = r11
            r11 = r1
        L_0x00c9:
            kotlin.Pair r15 = (kotlin.Pair) r15     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r15 = r15.getFirst()     // Catch:{ Exception -> 0x0038 }
            r1.element = r15     // Catch:{ Exception -> 0x0038 }
            r6.L$0 = r12     // Catch:{ Exception -> 0x0038 }
            r6.L$1 = r11     // Catch:{ Exception -> 0x0038 }
            r6.L$2 = r9     // Catch:{ Exception -> 0x0038 }
            r6.L$3 = r9     // Catch:{ Exception -> 0x0038 }
            r6.L$4 = r5     // Catch:{ Exception -> 0x0038 }
            r6.label = r4     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r15 = r14.s(r10, r6)     // Catch:{ Exception -> 0x0038 }
            if (r15 != r0) goto L_0x00e4
            return r0
        L_0x00e4:
            r1 = r9
            r4 = r1
            r9 = r11
            r10 = r12
        L_0x00e8:
            kotlin.Pair r15 = (kotlin.Pair) r15     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r15 = r15.getSecond()     // Catch:{ Exception -> 0x0038 }
            r1.element = r15     // Catch:{ Exception -> 0x0038 }
            r1 = r4
            r15 = r10
            goto L_0x00f6
        L_0x00f3:
            r13 = r9
            r9 = r1
            r1 = r13
        L_0x00f6:
            r6.L$0 = r15     // Catch:{ Exception -> 0x0038 }
            r6.L$1 = r9     // Catch:{ Exception -> 0x0038 }
            r6.L$2 = r1     // Catch:{ Exception -> 0x0038 }
            r6.L$3 = r5     // Catch:{ Exception -> 0x0038 }
            r6.label = r3     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r3 = r14.t(r6)     // Catch:{ Exception -> 0x0038 }
            if (r3 != r0) goto L_0x0107
            return r0
        L_0x0107:
            r4 = r15
            r15 = r3
            r3 = r9
        L_0x010a:
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ Exception -> 0x0038 }
            T r3 = r3.element     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            T r1 = r1.element     // Catch:{ Exception -> 0x0038 }
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x0038 }
            r6.L$0 = r5     // Catch:{ Exception -> 0x0038 }
            r6.L$1 = r5     // Catch:{ Exception -> 0x0038 }
            r6.L$2 = r5     // Catch:{ Exception -> 0x0038 }
            r6.label = r2     // Catch:{ Exception -> 0x0038 }
            r1 = r14
            r2 = r3
            r3 = r15
            r5 = r9
            java.lang.Object r15 = r1.r(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x0038 }
            if (r15 != r0) goto L_0x0128
            return r0
        L_0x0128:
            com.tn.lib.net.bean.BaseDto r15 = (com.tn.lib.net.bean.BaseDto) r15     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r15 = r15.getData()     // Catch:{ Exception -> 0x0038 }
            com.transsion.usercenter.setting.feedback.bean.FeedbackEntity r15 = (com.transsion.usercenter.setting.feedback.bean.FeedbackEntity) r15     // Catch:{ Exception -> 0x0038 }
            if (r15 == 0) goto L_0x0145
            boolean r15 = r15.getResult()     // Catch:{ Exception -> 0x0038 }
            if (r15 != r8) goto L_0x0145
            androidx.work.s$a r15 = androidx.work.s.a.c()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r0 = "success(...)"
            kotlin.jvm.internal.Intrinsics.g(r15, r0)     // Catch:{ Exception -> 0x0038 }
            return r15
        L_0x0142:
            r15.printStackTrace()
        L_0x0145:
            androidx.work.s$a r15 = androidx.work.s.a.a()
            kotlin.jvm.internal.Intrinsics.g(r15, r7)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker.n(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
