package com.transsion.home.hashtag;

import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import okhttp3.RequestBody;
import ol.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.hashtag.HashTagViewModel$loadHashTagList$1", f = "HashTagViewModel.kt", l = {312}, m = "invokeSuspend")
/* compiled from: source */
final class HashTagViewModel$loadHashTagList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<UGCVideoHashTag> $currentSelectedTags;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $page;
    final /* synthetic */ String $tabSort;
    int label;
    final /* synthetic */ HashTagViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HashTagViewModel$loadHashTagList$1(HashTagViewModel hashTagViewModel, String str, int i11, Set<UGCVideoHashTag> set, boolean z10, Continuation<? super HashTagViewModel$loadHashTagList$1> continuation) {
        super(2, continuation);
        this.this$0 = hashTagViewModel;
        this.$tabSort = str;
        this.$page = i11;
        this.$currentSelectedTags = set;
        this.$isRefresh = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HashTagViewModel$loadHashTagList$1(this.this$0, this.$tabSort, this.$page, this.$currentSelectedTags, this.$isRefresh, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            RequestBody c11 = this.this$0.l(this.$tabSort, this.$page, this.$currentSelectedTags);
            if (c11 != null) {
                a e11 = this.this$0.f54616c;
                String a11 = vg.a.f27554a.a();
                this.label = 1;
                obj = e11.a(a11, c11, this);
                if (obj == f11) {
                    return f11;
                }
            } else {
                this.this$0.n(this.$tabSort, this.$currentSelectedTags, this.$isRefresh, "Request body create failed", TmcConstants.COLD_OPEN_TYPE);
                return Unit.f74408a;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e12) {
                e12.printStackTrace();
                a.C0299a aVar = lg.a.f27369a;
                String message = e12.getMessage();
                String str = this.$tabSort;
                int i12 = this.$page;
                aVar.i("HashTagViewModel", "loadHashTagList exception: " + message + ", tabSort=" + str + ", page=" + i12, true);
                HashTagViewModel hashTagViewModel = this.this$0;
                String str2 = this.$tabSort;
                Set<UGCVideoHashTag> set = this.$currentSelectedTags;
                boolean z10 = this.$isRefresh;
                String message2 = e12.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                hashTagViewModel.n(str2, set, z10, message2, TmcConstants.COLD_OPEN_TYPE);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.o(this.$tabSort, this.$page, this.$currentSelectedTags, this.$isRefresh, (BaseDto) obj);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HashTagViewModel$loadHashTagList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
