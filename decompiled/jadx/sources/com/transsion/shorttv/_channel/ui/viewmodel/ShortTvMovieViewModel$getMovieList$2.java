package com.transsion.shorttv._channel.ui.viewmodel;

import androidx.lifecycle.b0;
import bh.b;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.gson.JsonObject;
import com.transsion.shorttv._channel.model.ShortTvMovieBean;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import com.transsion.shorttv._channel.model.ShortTvRefreshBaseDto;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import nr.a;
import okhttp3.RequestBody;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel$getMovieList$2", f = "ShortTvMovieViewModel.kt", l = {76}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvMovieViewModel$getMovieList$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $channelId;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ JsonObject $jsonObject;
    final /* synthetic */ Map<String, String> $selectItems;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ ShortTvMovieViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvMovieViewModel$getMovieList$2(JsonObject jsonObject, ShortTvMovieViewModel shortTvMovieViewModel, boolean z10, String str, Map<String, String> map, Continuation<? super ShortTvMovieViewModel$getMovieList$2> continuation) {
        super(2, continuation);
        this.$jsonObject = jsonObject;
        this.this$0 = shortTvMovieViewModel;
        this.$isRefresh = z10;
        this.$channelId = str;
        this.$selectItems = map;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvMovieViewModel$getMovieList$2(this.$jsonObject, this.this$0, this.$isRefresh, this.$channelId, this.$selectItems, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        ShortTvMovieViewModel shortTvMovieViewModel;
        String str;
        Map<String, String> map;
        boolean z10;
        List<ShortTvMovieItem> items;
        String str2;
        String str3;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            b.a aVar = b.f21719a;
            String jsonElement = this.$jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            RequestBody a11 = aVar.a(jsonElement);
            if (a11 != null) {
                shortTvMovieViewModel = this.this$0;
                boolean z11 = this.$isRefresh;
                str = this.$channelId;
                Map<String, String> map2 = this.$selectItems;
                a f12 = shortTvMovieViewModel.f64848e;
                String a12 = vg.a.f27554a.a();
                this.L$0 = shortTvMovieViewModel;
                this.L$1 = str;
                this.L$2 = map2;
                this.Z$0 = z11;
                this.label = 1;
                obj = f12.a(a12, a11, this);
                if (obj == f11) {
                    return f11;
                }
                z10 = z11;
                map = map2;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            z10 = this.Z$0;
            map = (Map) this.L$2;
            str = (String) this.L$1;
            shortTvMovieViewModel = (ShortTvMovieViewModel) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                b0 m11 = this.this$0.m();
                String message = e11.getMessage();
                if (message == null) {
                    str2 = "";
                } else {
                    str2 = message;
                }
                String message2 = e11.getMessage();
                if (message2 == null) {
                    str3 = "";
                } else {
                    str3 = message2;
                }
                m11.n(new ShortTvRefreshBaseDto(str2, TmcConstants.COLD_OPEN_TYPE, null, str3, this.$isRefresh));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ShortTvRefreshBaseDto shortTvRefreshBaseDto = (ShortTvRefreshBaseDto) obj;
        shortTvRefreshBaseDto.setRefresh(z10);
        ShortTvMovieBean shortTvMovieBean = (ShortTvMovieBean) shortTvRefreshBaseDto.getData();
        if (!(shortTvMovieBean == null || (items = shortTvMovieBean.getItems()) == null || items.size() <= 1)) {
            ShortTvMovieItem shortTvMovieItem = items.get(items.size() - 1);
            shortTvMovieItem.setChannelId(str);
            shortTvMovieItem.setSelectItems(map);
        }
        shortTvMovieViewModel.m().n(shortTvRefreshBaseDto);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvMovieViewModel$getMovieList$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
