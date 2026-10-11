package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$show$1", f = "AbsPermanentNotificationRenderer.kt", l = {78}, m = "invokeSuspend")
/* compiled from: source */
final class AbsPermanentNotificationRenderer$show$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PermanentConfig $config;
    final /* synthetic */ Context $context;
    final /* synthetic */ List<PermanentPushMessage> $messages;
    int label;
    final /* synthetic */ AbsPermanentNotificationRenderer this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbsPermanentNotificationRenderer$show$1(List<PermanentPushMessage> list, AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, PermanentConfig permanentConfig, Continuation<? super AbsPermanentNotificationRenderer$show$1> continuation) {
        super(2, continuation);
        this.$messages = list;
        this.this$0 = absPermanentNotificationRenderer;
        this.$context = context;
        this.$config = permanentConfig;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsPermanentNotificationRenderer$show$1(this.$messages, this.this$0, this.$context, this.$config, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            int size = this.$messages.size();
            a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【常驻渲染】开始加载 " + size + " 张图片"}, false, 4, (Object) null);
            AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.this$0;
            Context context = this.$context;
            List<PermanentPushMessage> list2 = this.$messages;
            this.label = 1;
            obj = absPermanentNotificationRenderer.G(context, list2, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable Z0 = CollectionsKt.Z0(this.$messages, (List) obj);
        ArrayList arrayList = new ArrayList();
        for (Object next : Z0) {
            if (((Pair) next).getSecond() != null) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next2 : Z0) {
            if (((Pair) next2).getSecond() == null) {
                arrayList2.add(next2);
            }
        }
        a.C0299a aVar2 = a.f27369a;
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        a.C0299a.r(aVar2, "M_PUSH_SDK", new String[]{"【常驻渲染】图片加载完成，成功：" + size2 + "，失败：" + size3}, false, 4, (Object) null);
        if (arrayList.size() >= 10) {
            list = CollectionsKt.K0(arrayList, 10);
        } else {
            this.this$0.f56441d = 0;
            list = CollectionsKt.K0(CollectionsKt.B0(arrayList, arrayList2), 5);
        }
        Iterable<Pair> iterable = list;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (Pair second : iterable) {
            arrayList3.add((Bitmap) second.getSecond());
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (Pair first : iterable) {
            arrayList4.add((PermanentPushMessage) first.getFirst());
        }
        if (!arrayList4.isEmpty()) {
            a.C0299a aVar3 = a.f27369a;
            int size4 = arrayList4.size();
            a.C0299a.r(aVar3, "M_PUSH_SDK", new String[]{"【常驻渲染】准备渲染 " + size4 + " 条消息"}, false, 4, (Object) null);
            this.this$0.E(this.$context, arrayList4, arrayList3, this.$config);
        } else {
            a.C0299a.f(a.f27369a, "M_PUSH_SDK", "【常驻渲染】没有有效消息可展示", false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AbsPermanentNotificationRenderer$show$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
