package com.transsion.home.viewmodel;

import com.transsion.home.bean.TrendingRequestEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.SubTabViewModel$getTrendingList$1", f = "SubTabViewModel.kt", l = {215, 217}, m = "invokeSuspend")
/* compiled from: source */
final class SubTabViewModel$getTrendingList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TrendingRequestEntity $requestEntity;
    final /* synthetic */ String $tabCode;
    final /* synthetic */ int $tabId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SubTabViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubTabViewModel$getTrendingList$1(TrendingRequestEntity trendingRequestEntity, SubTabViewModel subTabViewModel, String str, int i11, Continuation<? super SubTabViewModel$getTrendingList$1> continuation) {
        super(2, continuation);
        this.$requestEntity = trendingRequestEntity;
        this.this$0 = subTabViewModel;
        this.$tabCode = str;
        this.$tabId = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubTabViewModel$getTrendingList$1 subTabViewModel$getTrendingList$1 = new SubTabViewModel$getTrendingList$1(this.$requestEntity, this.this$0, this.$tabCode, this.$tabId, continuation);
        subTabViewModel$getTrendingList$1.L$0 = obj;
        return subTabViewModel$getTrendingList$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bb A[Catch:{ Exception -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0145 A[Catch:{ Exception -> 0x001c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0033
            if (r1 == r4) goto L_0x0027
            if (r1 != r3) goto L_0x001f
            java.lang.Object r0 = r10.L$1
            com.transsion.home.viewmodel.SubTabViewModel r0 = (com.transsion.home.viewmodel.SubTabViewModel) r0
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r11)     // Catch:{ Exception -> 0x001c }
            goto L_0x00ad
        L_0x001c:
            r11 = move-exception
            goto L_0x0171
        L_0x001f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0027:
            java.lang.Object r0 = r10.L$1
            com.transsion.home.viewmodel.SubTabViewModel r0 = (com.transsion.home.viewmodel.SubTabViewModel) r0
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r11)     // Catch:{ Exception -> 0x001c }
            goto L_0x0092
        L_0x0033:
            kotlin.ResultKt.b(r11)
            java.lang.Object r11 = r10.L$0
            r1 = r11
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            com.transsion.home.bean.TrendingRequestEntity r11 = r10.$requestEntity     // Catch:{ Exception -> 0x001c }
            com.transsion.home.viewmodel.SubTabViewModel r5 = r10.this$0     // Catch:{ Exception -> 0x001c }
            boolean r5 = r5.f54910g     // Catch:{ Exception -> 0x001c }
            if (r5 == 0) goto L_0x004c
            java.lang.String r5 = r10.$tabCode     // Catch:{ Exception -> 0x001c }
            if (r5 != 0) goto L_0x0052
            java.lang.String r5 = ""
            goto L_0x0052
        L_0x004c:
            int r5 = r10.$tabId     // Catch:{ Exception -> 0x001c }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x001c }
        L_0x0052:
            r11.setTabId(r5)     // Catch:{ Exception -> 0x001c }
            com.transsion.home.bean.TrendingRequestEntity r11 = r10.$requestEntity     // Catch:{ Exception -> 0x001c }
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)     // Catch:{ Exception -> 0x001c }
            r11.setDisablePlaylist(r5)     // Catch:{ Exception -> 0x001c }
            bh.b$a r11 = bh.b.f21719a     // Catch:{ Exception -> 0x001c }
            com.transsion.home.bean.TrendingRequestEntity r5 = r10.$requestEntity     // Catch:{ Exception -> 0x001c }
            java.lang.String r5 = com.blankj.utilcode.util.o.j(r5)     // Catch:{ Exception -> 0x001c }
            java.lang.String r6 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)     // Catch:{ Exception -> 0x001c }
            okhttp3.RequestBody r11 = r11.a(r5)     // Catch:{ Exception -> 0x001c }
            if (r11 == 0) goto L_0x018f
            com.transsion.home.viewmodel.SubTabViewModel r5 = r10.this$0     // Catch:{ Exception -> 0x001c }
            boolean r6 = r5.f54910g     // Catch:{ Exception -> 0x001c }
            if (r6 == 0) goto L_0x0095
            ol.e r3 = r5.f54908e     // Catch:{ Exception -> 0x001c }
            vg.a$a r6 = vg.a.f27554a     // Catch:{ Exception -> 0x001c }
            java.lang.String r6 = r6.a()     // Catch:{ Exception -> 0x001c }
            r10.L$0 = r1     // Catch:{ Exception -> 0x001c }
            r10.L$1 = r5     // Catch:{ Exception -> 0x001c }
            r10.label = r4     // Catch:{ Exception -> 0x001c }
            java.lang.Object r11 = r3.d(r6, r11, r10)     // Catch:{ Exception -> 0x001c }
            if (r11 != r0) goto L_0x0091
            return r0
        L_0x0091:
            r0 = r5
        L_0x0092:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ Exception -> 0x001c }
            goto L_0x00af
        L_0x0095:
            ol.e r4 = r5.f54908e     // Catch:{ Exception -> 0x001c }
            vg.a$a r6 = vg.a.f27554a     // Catch:{ Exception -> 0x001c }
            java.lang.String r6 = r6.a()     // Catch:{ Exception -> 0x001c }
            r10.L$0 = r1     // Catch:{ Exception -> 0x001c }
            r10.L$1 = r5     // Catch:{ Exception -> 0x001c }
            r10.label = r3     // Catch:{ Exception -> 0x001c }
            java.lang.Object r11 = r4.b(r6, r11, r10)     // Catch:{ Exception -> 0x001c }
            if (r11 != r0) goto L_0x00ac
            return r0
        L_0x00ac:
            r0 = r5
        L_0x00ad:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ Exception -> 0x001c }
        L_0x00af:
            java.lang.String r3 = r11.getCode()     // Catch:{ Exception -> 0x001c }
            java.lang.String r4 = "0"
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)     // Catch:{ Exception -> 0x001c }
            if (r3 == 0) goto L_0x0145
            lg.a$a r4 = lg.a.f27369a     // Catch:{ Exception -> 0x001c }
            java.lang.String r5 = "SubTabViewModel"
            java.lang.Object r3 = r11.getData()     // Catch:{ Exception -> 0x001c }
            com.transsion.home.bean.TrendingRespData r3 = (com.transsion.home.bean.TrendingRespData) r3     // Catch:{ Exception -> 0x001c }
            if (r3 == 0) goto L_0x00d6
            java.util.List r3 = r3.getItems()     // Catch:{ Exception -> 0x001c }
            if (r3 == 0) goto L_0x00d6
            int r3 = r3.size()     // Catch:{ Exception -> 0x001c }
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)     // Catch:{ Exception -> 0x001c }
            goto L_0x00d7
        L_0x00d6:
            r3 = r2
        L_0x00d7:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001c }
            r6.<init>()     // Catch:{ Exception -> 0x001c }
            java.lang.String r7 = "success "
            r6.append(r7)     // Catch:{ Exception -> 0x001c }
            r6.append(r3)     // Catch:{ Exception -> 0x001c }
            java.lang.String r3 = " "
            r6.append(r3)     // Catch:{ Exception -> 0x001c }
            r6.append(r1)     // Catch:{ Exception -> 0x001c }
            java.lang.String r1 = "@PostListViewModel"
            r6.append(r1)     // Catch:{ Exception -> 0x001c }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x001c }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x001c }
            boolean r1 = r0.f54910g     // Catch:{ Exception -> 0x001c }
            if (r1 == 0) goto L_0x0118
            java.lang.Object r1 = r11.getData()     // Catch:{ Exception -> 0x001c }
            com.transsion.home.bean.TrendingRespData r1 = (com.transsion.home.bean.TrendingRespData) r1     // Catch:{ Exception -> 0x001c }
            if (r1 == 0) goto L_0x010f
            java.util.List r1 = r1.getItems()     // Catch:{ Exception -> 0x001c }
            if (r1 != 0) goto L_0x0113
        L_0x010f:
            java.util.List r1 = kotlin.collections.CollectionsKt.l()     // Catch:{ Exception -> 0x001c }
        L_0x0113:
            java.util.List r1 = r0.m(r1)     // Catch:{ Exception -> 0x001c }
            goto L_0x012e
        L_0x0118:
            java.lang.Object r1 = r11.getData()     // Catch:{ Exception -> 0x001c }
            com.transsion.home.bean.TrendingRespData r1 = (com.transsion.home.bean.TrendingRespData) r1     // Catch:{ Exception -> 0x001c }
            if (r1 == 0) goto L_0x0126
            java.util.List r1 = r1.getItems()     // Catch:{ Exception -> 0x001c }
            if (r1 != 0) goto L_0x012a
        L_0x0126:
            java.util.List r1 = kotlin.collections.CollectionsKt.l()     // Catch:{ Exception -> 0x001c }
        L_0x012a:
            java.util.List r1 = r0.l(r1)     // Catch:{ Exception -> 0x001c }
        L_0x012e:
            java.lang.Object r3 = r11.getData()     // Catch:{ Exception -> 0x001c }
            com.transsion.home.bean.TrendingRespData r3 = (com.transsion.home.bean.TrendingRespData) r3     // Catch:{ Exception -> 0x001c }
            if (r3 == 0) goto L_0x0139
            r3.setTransferData(r1)     // Catch:{ Exception -> 0x001c }
        L_0x0139:
            androidx.lifecycle.b0 r0 = r0.s()     // Catch:{ Exception -> 0x001c }
            java.lang.Object r11 = r11.getData()     // Catch:{ Exception -> 0x001c }
            r0.n(r11)     // Catch:{ Exception -> 0x001c }
            goto L_0x018f
        L_0x0145:
            lg.a$a r3 = lg.a.f27369a     // Catch:{ Exception -> 0x001c }
            java.lang.String r4 = "SubTabViewModel"
            java.lang.String r0 = r11.getCode()     // Catch:{ Exception -> 0x001c }
            java.lang.String r11 = r11.getMsg()     // Catch:{ Exception -> 0x001c }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001c }
            r1.<init>()     // Catch:{ Exception -> 0x001c }
            java.lang.String r5 = "code "
            r1.append(r5)     // Catch:{ Exception -> 0x001c }
            r1.append(r0)     // Catch:{ Exception -> 0x001c }
            java.lang.String r0 = " message "
            r1.append(r0)     // Catch:{ Exception -> 0x001c }
            r1.append(r11)     // Catch:{ Exception -> 0x001c }
            java.lang.String r5 = r1.toString()     // Catch:{ Exception -> 0x001c }
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x001c }
            goto L_0x018f
        L_0x0171:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r0 = r11.getMessage()
            java.lang.String r5 = java.lang.String.valueOf(r0)
            r7 = 4
            r8 = 0
            java.lang.String r4 = "SubTabViewModel"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            r11.printStackTrace()
            com.transsion.home.viewmodel.SubTabViewModel r11 = r10.this$0
            androidx.lifecycle.b0 r11 = r11.s()
            r11.n(r2)
        L_0x018f:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.SubTabViewModel$getTrendingList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubTabViewModel$getTrendingList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
