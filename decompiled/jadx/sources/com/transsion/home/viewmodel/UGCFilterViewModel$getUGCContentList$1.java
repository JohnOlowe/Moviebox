package com.transsion.home.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import ol.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.UGCFilterViewModel$getUGCContentList$1", f = "UGCFilterViewModel.kt", l = {102}, m = "invokeSuspend")
/* compiled from: source */
final class UGCFilterViewModel$getUGCContentList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $categoryLve2;
    final /* synthetic */ Integer $categoryLve3;
    final /* synthetic */ Integer $categoryLve4;
    final /* synthetic */ String $finallyCateGory;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $selectGrade;
    final /* synthetic */ String $sort;
    int label;
    final /* synthetic */ UGCFilterViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCFilterViewModel$getUGCContentList$1(String str, int i11, String str2, Integer num, Integer num2, Integer num3, boolean z10, UGCFilterViewModel uGCFilterViewModel, int i12, String str3, Continuation<? super UGCFilterViewModel$getUGCContentList$1> continuation) {
        super(2, continuation);
        this.$finallyCateGory = str;
        this.$page = i11;
        this.$sort = str2;
        this.$categoryLve2 = num;
        this.$categoryLve3 = num2;
        this.$categoryLve4 = num3;
        this.$isRefresh = z10;
        this.this$0 = uGCFilterViewModel;
        this.$perPage = i12;
        this.$selectGrade = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCFilterViewModel$getUGCContentList$1(this.$finallyCateGory, this.$page, this.$sort, this.$categoryLve2, this.$categoryLve3, this.$categoryLve4, this.$isRefresh, this.this$0, this.$perPage, this.$selectGrade, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        Object obj2;
        String str3;
        String str4;
        String str5;
        int i11;
        List<UGCContent> items;
        List list;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            String str6 = this.$finallyCateGory;
            int i13 = this.$page;
            String str7 = this.$sort;
            Integer num = this.$categoryLve2;
            Integer num2 = this.$categoryLve3;
            Integer num3 = this.$categoryLve4;
            boolean z10 = this.$isRefresh;
            aVar.c("UGCFilterViewModel", "getUGCContentList: category=" + str6 + ", page=" + i13 + ", sort=" + str7 + ", lv2=" + num + ", lv3=" + num2 + ", lv4=" + num3 + ", isRefresh=" + z10, false);
            c f12 = this.this$0.f54939e;
            String a11 = vg.a.f27554a.a();
            String str8 = this.$finallyCateGory;
            int i14 = this.$page;
            int i15 = this.$perPage;
            String str9 = this.$sort;
            Integer num4 = this.$categoryLve2;
            Integer num5 = this.$categoryLve3;
            Integer num6 = this.$categoryLve4;
            String str10 = this.$selectGrade;
            this.label = 1;
            str = "UGCFilterViewModel";
            String str11 = str10;
            str2 = ", sort=";
            try {
                obj2 = f12.d(a11, str8, i14, i15, str9, num4, num5, num6, str11, this);
                if (obj2 == f11) {
                    return f11;
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                this.this$0.o().n((Object) null);
                a.C0299a aVar2 = a.f27369a;
                String message = e.getMessage();
                int i16 = this.$page;
                String str12 = this.$sort;
                aVar2.i(str, "getUGCContentList error: " + message + ", page=" + i16 + str2 + str12, true);
                return Unit.f74408a;
            }
        } else if (i12 == 1) {
            try {
                ResultKt.b(obj);
                obj2 = obj;
                str = "UGCFilterViewModel";
                str2 = ", sort=";
            } catch (Exception e12) {
                e = e12;
                str = "UGCFilterViewModel";
                str2 = ", sort=";
                e.printStackTrace();
                this.this$0.o().n((Object) null);
                a.C0299a aVar22 = a.f27369a;
                String message2 = e.getMessage();
                int i162 = this.$page;
                String str122 = this.$sort;
                aVar22.i(str, "getUGCContentList error: " + message2 + ", page=" + i162 + str2 + str122, true);
                return Unit.f74408a;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj2;
        UGCContentList uGCContentList = (UGCContentList) baseDto.getData();
        if (uGCContentList != null) {
            List<UGCContent> items2 = uGCContentList.getItems();
            if (items2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object next : items2) {
                    UGCContent uGCContent = (UGCContent) next;
                    if (Intrinsics.c(uGCContent.getTopicType(), "UGC_VIDEO") && uGCContent.getVideo() != null) {
                        arrayList.add(next);
                    }
                }
                list = CollectionsKt.U0(arrayList);
            } else {
                list = null;
            }
            uGCContentList.setItems(list);
        }
        String msg = baseDto.getMsg();
        if (msg == null) {
            str3 = "";
        } else {
            str3 = msg;
        }
        String code = baseDto.getCode();
        if (code == null) {
            str4 = "";
        } else {
            str4 = code;
        }
        String reason = baseDto.getReason();
        if (reason == null) {
            str5 = "";
        } else {
            str5 = reason;
        }
        this.this$0.o().n(new RefreshBaseDto(str3, str4, uGCContentList, str5, this.$isRefresh));
        a.C0299a aVar3 = a.f27369a;
        int i17 = this.$page;
        String str13 = this.$sort;
        UGCContentList uGCContentList2 = (UGCContentList) baseDto.getData();
        if (uGCContentList2 == null || (items = uGCContentList2.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        aVar3.c(str, "getUGCContentList success: page=" + i17 + str2 + str13 + ", size=" + i11, false);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCFilterViewModel$getUGCContentList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
