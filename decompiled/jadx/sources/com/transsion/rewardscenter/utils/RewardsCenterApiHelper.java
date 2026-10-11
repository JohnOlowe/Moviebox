package com.transsion.rewardscenter.utils;

import com.cloud.tmc.integration.net.UrlKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.PhoneInfo;
import ih.b;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;
import up.a;
import zg.c;

/* compiled from: source */
public final class RewardsCenterApiHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final RewardsCenterApiHelper f60147a = new RewardsCenterApiHelper();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f60148b = LazyKt.b(new g());

    /* renamed from: c  reason: collision with root package name */
    public static final int f60149c = 8;

    private RewardsCenterApiHelper() {
    }

    /* access modifiers changed from: private */
    public static final a h() {
        return (a) c.f2522e.a().h(a.class);
    }

    private final RequestBody i(Function1 function1) {
        RequestBody.Companion companion = RequestBody.Companion;
        JSONObject jSONObject = new JSONObject();
        function1.invoke(jSONObject);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.g(jSONObject2, "toString(...)");
        return companion.create(jSONObject2, MediaType.Companion.parse("application/json"));
    }

    /* access modifiers changed from: private */
    public static final Unit k(JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put(UrlKt.KEY_MINI_GAID, b.f2362a.i());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m(String str, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put("drawResultId", str);
        return Unit.f74408a;
    }

    public static /* synthetic */ Object o(RewardsCenterApiHelper rewardsCenterApiHelper, Function2 function2, Function1 function1, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function2 = null;
        }
        return rewardsCenterApiHelper.n(function2, function1, continuation);
    }

    private final a p() {
        return (a) f60148b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit r(String str, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put("activityId", str);
        jSONObject.put("num", 1);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t(String str, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put("skuId", str);
        jSONObject.put("clientOrderId", UUID.randomUUID().toString());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v(String str, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        if (str == null) {
            str = "";
        }
        jSONObject.put("taskId", str);
        jSONObject.put(UrlKt.KEY_MINI_GAID, b.f2362a.i());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x(ClaimReceiverRequest claimReceiverRequest, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        String drawResultId = claimReceiverRequest.getDrawResultId();
        String str = "";
        if (drawResultId == null) {
            drawResultId = str;
        }
        jSONObject.put("drawResultId", drawResultId);
        String receiverName = claimReceiverRequest.getReceiverName();
        if (receiverName == null) {
            receiverName = str;
        }
        jSONObject.put("receiverName", receiverName);
        JSONArray jSONArray = new JSONArray();
        List<PhoneInfo> phone = claimReceiverRequest.getPhone();
        if (phone != null) {
            for (PhoneInfo phoneInfo : phone) {
                JSONObject jSONObject2 = new JSONObject();
                String countryNo = phoneInfo.getCountryNo();
                if (countryNo == null) {
                    countryNo = str;
                }
                jSONObject2.put("countryNo", countryNo);
                String number = phoneInfo.getNumber();
                if (number == null) {
                    number = str;
                }
                jSONObject2.put("number", number);
                String countryCode = phoneInfo.getCountryCode();
                if (countryCode == null) {
                    countryCode = str;
                }
                jSONObject2.put("countryCode", countryCode);
                jSONArray.put(jSONObject2);
            }
        }
        Unit unit = Unit.f74408a;
        jSONObject.put("phone", jSONArray);
        String address = claimReceiverRequest.getAddress();
        if (address != null) {
            str = address;
        }
        jSONObject.put(PlaceTypes.ADDRESS, str);
        String email = claimReceiverRequest.getEmail();
        if (email != null && !StringsKt.q0(email)) {
            jSONObject.put("email", claimReceiverRequest.getEmail());
        }
        String postCode = claimReceiverRequest.getPostCode();
        if (postCode != null && !StringsKt.q0(postCode)) {
            jSONObject.put("postCode", claimReceiverRequest.getPostCode());
        }
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(kotlin.jvm.functions.Function2 r8, kotlin.jvm.functions.Function1 r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$checkDadaSetDefault$1
            if (r0 == 0) goto L_0x0014
            r0 = r10
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$checkDadaSetDefault$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$checkDadaSetDefault$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$checkDadaSetDefault$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$checkDadaSetDefault$1
            r0.<init>(r7, r10)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r10 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003e
            if (r1 != r2) goto L_0x0036
            java.lang.Object r8 = r4.L$1
            r9 = r8
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r8 = r4.L$0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0060
        L_0x0034:
            r10 = move-exception
            goto L_0x0067
        L_0x0036:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003e:
            kotlin.ResultKt.b(r10)
            com.transsion.rewardscenter.utils.i r10 = new com.transsion.rewardscenter.utils.i
            r10.<init>()
            okhttp3.RequestBody r3 = r7.i(r10)
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch:{ all -> 0x0034 }
            up.a r1 = r7.p()     // Catch:{ all -> 0x0034 }
            r4.L$0 = r8     // Catch:{ all -> 0x0034 }
            r4.L$1 = r9     // Catch:{ all -> 0x0034 }
            r4.label = r2     // Catch:{ all -> 0x0034 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r10 = up.a.C0728a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0034 }
            if (r10 != r0) goto L_0x0060
            return r0
        L_0x0060:
            com.tn.lib.net.bean.BaseDto r10 = (com.tn.lib.net.bean.BaseDto) r10     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0071
        L_0x0067:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)
        L_0x0071:
            boolean r0 = kotlin.Result.m8isSuccessimpl(r10)
            if (r0 == 0) goto L_0x0095
            r0 = r10
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            boolean r1 = com.transsion.rewardscenter.utils.n.a(r0)
            if (r1 == 0) goto L_0x0088
            java.lang.Object r0 = r0.getData()
            r9.invoke(r0)
            goto L_0x0095
        L_0x0088:
            if (r8 == 0) goto L_0x0095
            java.lang.String r9 = r0.getCode()
            java.lang.String r0 = r0.getMsg()
            r8.invoke(r9, r0)
        L_0x0095:
            java.lang.Throwable r9 = kotlin.Result.m4exceptionOrNullimpl(r10)
            if (r9 == 0) goto L_0x00a5
            if (r8 == 0) goto L_0x00a5
            r10 = 0
            java.lang.String r9 = r9.getMessage()
            r8.invoke(r10, r9)
        L_0x00a5:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.j(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object l(java.lang.String r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$claimReward$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$claimReward$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$claimReward$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$claimReward$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$claimReward$1
            r0.<init>(r7, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r2) goto L_0x0037
            java.lang.Object r8 = r4.L$1
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r8 = r4.L$0
            r9 = r8
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0061
        L_0x0035:
            r8 = move-exception
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003f:
            kotlin.ResultKt.b(r11)
            com.transsion.rewardscenter.utils.k r11 = new com.transsion.rewardscenter.utils.k
            r11.<init>(r8)
            okhttp3.RequestBody r3 = r7.i(r11)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0035 }
            up.a r1 = r7.p()     // Catch:{ all -> 0x0035 }
            r4.L$0 = r9     // Catch:{ all -> 0x0035 }
            r4.L$1 = r10     // Catch:{ all -> 0x0035 }
            r4.label = r2     // Catch:{ all -> 0x0035 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = up.a.C0728a.b(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0035 }
            if (r11 != r0) goto L_0x0061
            return r0
        L_0x0061:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0035 }
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0072
        L_0x0068:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0072:
            boolean r11 = kotlin.Result.m8isSuccessimpl(r8)
            if (r11 == 0) goto L_0x0096
            r11 = r8
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11
            boolean r0 = com.transsion.rewardscenter.utils.n.a(r11)
            if (r0 == 0) goto L_0x0089
            java.lang.Object r11 = r11.getData()
            r10.invoke(r11)
            goto L_0x0096
        L_0x0089:
            if (r9 == 0) goto L_0x0096
            java.lang.String r10 = r11.getCode()
            java.lang.String r11 = r11.getMsg()
            r9.invoke(r10, r11)
        L_0x0096:
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00a6
            if (r9 == 0) goto L_0x00a6
            r10 = 0
            java.lang.String r8 = r8.getMessage()
            r9.invoke(r10, r8)
        L_0x00a6:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.l(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$fetchAdTaskInfo$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$fetchAdTaskInfo$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$fetchAdTaskInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$fetchAdTaskInfo$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$fetchAdTaskInfo$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r4) goto L_0x0035
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0033 }
            goto L_0x0053
        L_0x0033:
            r8 = move-exception
            goto L_0x005a
        L_0x0035:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003d:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0033 }
            up.a r8 = r5.p()     // Catch:{ all -> 0x0033 }
            r0.L$0 = r6     // Catch:{ all -> 0x0033 }
            r0.L$1 = r7     // Catch:{ all -> 0x0033 }
            r0.label = r4     // Catch:{ all -> 0x0033 }
            java.lang.Object r8 = up.a.C0728a.c(r8, r3, r0, r4, r3)     // Catch:{ all -> 0x0033 }
            if (r8 != r1) goto L_0x0053
            return r1
        L_0x0053:
            com.tn.lib.net.bean.BaseDto r8 = (com.tn.lib.net.bean.BaseDto) r8     // Catch:{ all -> 0x0033 }
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)     // Catch:{ all -> 0x0033 }
            goto L_0x0064
        L_0x005a:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0064:
            boolean r0 = kotlin.Result.m8isSuccessimpl(r8)
            if (r0 == 0) goto L_0x0088
            r0 = r8
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            boolean r1 = com.transsion.rewardscenter.utils.n.a(r0)
            if (r1 == 0) goto L_0x007b
            java.lang.Object r0 = r0.getData()
            r7.invoke(r0)
            goto L_0x0088
        L_0x007b:
            if (r6 == 0) goto L_0x0088
            java.lang.String r7 = r0.getCode()
            java.lang.String r0 = r0.getMsg()
            r6.invoke(r7, r0)
        L_0x0088:
            java.lang.Throwable r7 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r7 == 0) goto L_0x0097
            if (r6 == 0) goto L_0x0097
            java.lang.String r7 = r7.getMessage()
            r6.invoke(r3, r7)
        L_0x0097:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.n(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(java.lang.String r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemLottery$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemLottery$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemLottery$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemLottery$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemLottery$1
            r0.<init>(r7, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r2) goto L_0x0037
            java.lang.Object r8 = r4.L$1
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r8 = r4.L$0
            r9 = r8
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0061
        L_0x0035:
            r8 = move-exception
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003f:
            kotlin.ResultKt.b(r11)
            com.transsion.rewardscenter.utils.m r11 = new com.transsion.rewardscenter.utils.m
            r11.<init>(r8)
            okhttp3.RequestBody r3 = r7.i(r11)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0035 }
            up.a r1 = r7.p()     // Catch:{ all -> 0x0035 }
            r4.L$0 = r9     // Catch:{ all -> 0x0035 }
            r4.L$1 = r10     // Catch:{ all -> 0x0035 }
            r4.label = r2     // Catch:{ all -> 0x0035 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = up.a.C0728a.g(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0035 }
            if (r11 != r0) goto L_0x0061
            return r0
        L_0x0061:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0035 }
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0072
        L_0x0068:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0072:
            boolean r11 = kotlin.Result.m8isSuccessimpl(r8)
            if (r11 == 0) goto L_0x0096
            r11 = r8
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11
            boolean r0 = com.transsion.rewardscenter.utils.n.a(r11)
            if (r0 == 0) goto L_0x0089
            java.lang.Object r11 = r11.getData()
            r10.invoke(r11)
            goto L_0x0096
        L_0x0089:
            if (r9 == 0) goto L_0x0096
            java.lang.String r10 = r11.getCode()
            java.lang.String r11 = r11.getMsg()
            r9.invoke(r10, r11)
        L_0x0096:
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00a6
            if (r9 == 0) goto L_0x00a6
            r10 = 0
            java.lang.String r8 = r8.getMessage()
            r9.invoke(r10, r8)
        L_0x00a6:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.q(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object s(java.lang.String r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemProduct$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemProduct$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemProduct$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemProduct$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemProduct$1
            r0.<init>(r7, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r2) goto L_0x0037
            java.lang.Object r8 = r4.L$1
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r8 = r4.L$0
            r9 = r8
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0061
        L_0x0035:
            r8 = move-exception
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003f:
            kotlin.ResultKt.b(r11)
            com.transsion.rewardscenter.utils.h r11 = new com.transsion.rewardscenter.utils.h
            r11.<init>(r8)
            okhttp3.RequestBody r3 = r7.i(r11)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0035 }
            up.a r1 = r7.p()     // Catch:{ all -> 0x0035 }
            r4.L$0 = r9     // Catch:{ all -> 0x0035 }
            r4.L$1 = r10     // Catch:{ all -> 0x0035 }
            r4.label = r2     // Catch:{ all -> 0x0035 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = up.a.C0728a.h(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0035 }
            if (r11 != r0) goto L_0x0061
            return r0
        L_0x0061:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0035 }
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0072
        L_0x0068:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0072:
            boolean r11 = kotlin.Result.m8isSuccessimpl(r8)
            if (r11 == 0) goto L_0x0096
            r11 = r8
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11
            boolean r0 = com.transsion.rewardscenter.utils.n.a(r11)
            if (r0 == 0) goto L_0x0089
            java.lang.Object r11 = r11.getData()
            r10.invoke(r11)
            goto L_0x0096
        L_0x0089:
            if (r9 == 0) goto L_0x0096
            java.lang.String r10 = r11.getCode()
            java.lang.String r11 = r11.getMsg()
            r9.invoke(r10, r11)
        L_0x0096:
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00a6
            if (r9 == 0) goto L_0x00a6
            r10 = 0
            java.lang.String r8 = r8.getMessage()
            r9.invoke(r10, r8)
        L_0x00a6:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.s(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(java.lang.String r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$startClaim$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$startClaim$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$startClaim$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$startClaim$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$startClaim$1
            r0.<init>(r7, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r2) goto L_0x0037
            java.lang.Object r8 = r4.L$1
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r8 = r4.L$0
            r9 = r8
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0061
        L_0x0035:
            r8 = move-exception
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003f:
            kotlin.ResultKt.b(r11)
            com.transsion.rewardscenter.utils.j r11 = new com.transsion.rewardscenter.utils.j
            r11.<init>(r8)
            okhttp3.RequestBody r3 = r7.i(r11)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0035 }
            up.a r1 = r7.p()     // Catch:{ all -> 0x0035 }
            r4.L$0 = r9     // Catch:{ all -> 0x0035 }
            r4.L$1 = r10     // Catch:{ all -> 0x0035 }
            r4.label = r2     // Catch:{ all -> 0x0035 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = up.a.C0728a.f(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0035 }
            if (r11 != r0) goto L_0x0061
            return r0
        L_0x0061:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0035 }
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0072
        L_0x0068:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0072:
            boolean r11 = kotlin.Result.m8isSuccessimpl(r8)
            if (r11 == 0) goto L_0x0094
            r11 = r8
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11
            boolean r0 = com.transsion.rewardscenter.utils.n.a(r11)
            if (r0 == 0) goto L_0x0089
            java.lang.Object r11 = r11.getData()
            r10.invoke(r11)
            goto L_0x0094
        L_0x0089:
            java.lang.String r10 = r11.getCode()
            java.lang.String r11 = r11.getMsg()
            r9.invoke(r10, r11)
        L_0x0094:
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00a2
            r10 = 0
            java.lang.String r8 = r8.getMessage()
            r9.invoke(r10, r8)
        L_0x00a2:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.u(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object w(com.transsion.rewardscenterapi.ClaimReceiverRequest r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.rewardscenter.utils.RewardsCenterApiHelper$submitClaimReceiverInfo$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$submitClaimReceiverInfo$1 r0 = (com.transsion.rewardscenter.utils.RewardsCenterApiHelper$submitClaimReceiverInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.rewardscenter.utils.RewardsCenterApiHelper$submitClaimReceiverInfo$1 r0 = new com.transsion.rewardscenter.utils.RewardsCenterApiHelper$submitClaimReceiverInfo$1
            r0.<init>(r7, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r2) goto L_0x0037
            java.lang.Object r8 = r4.L$1
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r8 = r4.L$0
            r9 = r8
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0061
        L_0x0035:
            r8 = move-exception
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003f:
            kotlin.ResultKt.b(r11)
            com.transsion.rewardscenter.utils.l r11 = new com.transsion.rewardscenter.utils.l
            r11.<init>(r8)
            okhttp3.RequestBody r3 = r7.i(r11)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0035 }
            up.a r1 = r7.p()     // Catch:{ all -> 0x0035 }
            r4.L$0 = r9     // Catch:{ all -> 0x0035 }
            r4.L$1 = r10     // Catch:{ all -> 0x0035 }
            r4.label = r2     // Catch:{ all -> 0x0035 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = up.a.C0728a.i(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0035 }
            if (r11 != r0) goto L_0x0061
            return r0
        L_0x0061:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0035 }
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x0072
        L_0x0068:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0072:
            boolean r11 = kotlin.Result.m8isSuccessimpl(r8)
            if (r11 == 0) goto L_0x0096
            r11 = r8
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11
            boolean r0 = com.transsion.rewardscenter.utils.n.a(r11)
            if (r0 == 0) goto L_0x0089
            java.lang.Object r11 = r11.getData()
            r10.invoke(r11)
            goto L_0x0096
        L_0x0089:
            if (r9 == 0) goto L_0x0096
            java.lang.String r10 = r11.getCode()
            java.lang.String r11 = r11.getMsg()
            r9.invoke(r10, r11)
        L_0x0096:
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00a6
            if (r9 == 0) goto L_0x00a6
            r10 = 0
            java.lang.String r8 = r8.getMessage()
            r9.invoke(r10, r8)
        L_0x00a6:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.utils.RewardsCenterApiHelper.w(com.transsion.rewardscenterapi.ClaimReceiverRequest, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
