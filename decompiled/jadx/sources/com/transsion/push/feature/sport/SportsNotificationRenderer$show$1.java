package com.transsion.push.feature.sport;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.push.feature.sport.SportsNotificationRenderer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.push.feature.sport.SportsNotificationRenderer$show$1", f = "SportsNotificationRenderer.kt", l = {61}, m = "invokeSuspend")
/* compiled from: source */
final class SportsNotificationRenderer$show$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ServerMatchListItemData $matchData;
    final /* synthetic */ LocalPushMessage $message;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportsNotificationRenderer this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SportsNotificationRenderer$show$1(ServerMatchListItemData serverMatchListItemData, SportsNotificationRenderer sportsNotificationRenderer, Context context, LocalPushMessage localPushMessage, Continuation<? super SportsNotificationRenderer$show$1> continuation) {
        super(2, continuation);
        this.$matchData = serverMatchListItemData;
        this.this$0 = sportsNotificationRenderer;
        this.$context = context;
        this.$message = localPushMessage;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportsNotificationRenderer$show$1 sportsNotificationRenderer$show$1 = new SportsNotificationRenderer$show$1(this.$matchData, this.this$0, this.$context, this.$message, continuation);
        sportsNotificationRenderer$show$1.L$0 = obj;
        return sportsNotificationRenderer$show$1;
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            TeamInfoMatch team1 = this.$matchData.getTeam1();
            if (team1 != null) {
                str = team1.getAvatar();
            } else {
                str = null;
            }
            TeamInfoMatch team2 = this.$matchData.getTeam2();
            if (team2 != null) {
                str2 = team2.getAvatar();
            } else {
                str2 = null;
            }
            Iterable<String> o11 = CollectionsKt.o(str, str2);
            SportsNotificationRenderer sportsNotificationRenderer = this.this$0;
            Context context = this.$context;
            ArrayList arrayList = new ArrayList(CollectionsKt.v(o11, 10));
            for (String sportsNotificationRenderer$show$1$deferredList$1$1 : o11) {
                arrayList.add(k.b(n0Var, (CoroutineContext) null, (CoroutineStart) null, new SportsNotificationRenderer$show$1$deferredList$1$1(sportsNotificationRenderer$show$1$deferredList$1$1, sportsNotificationRenderer, context, (Continuation<? super SportsNotificationRenderer$show$1$deferredList$1$1>) null), 3, (Object) null));
            }
            this.label = 1;
            obj = f.a(arrayList, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        this.this$0.z(this.$context, this.$message, (Bitmap) null, new SportsNotificationRenderer.b(this.$matchData, (Bitmap) list.get(0), (Bitmap) list.get(1)));
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SportsNotificationRenderer$show$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
