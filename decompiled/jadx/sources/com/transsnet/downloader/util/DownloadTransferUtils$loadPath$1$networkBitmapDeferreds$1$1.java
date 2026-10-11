package com.transsnet.downloader.util;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/n0;", "Lkotlin/Pair;", "", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.util.DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1", f = "DownloadTransferUtils.kt", l = {142}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Pair<? extends String, ? extends File>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/n0;", "Lkotlin/Pair;", "", "Ljava/io/File;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsnet.downloader.util.DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1", f = "DownloadTransferUtils.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsnet.downloader.util.DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Pair<? extends String, ? extends File>>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(context, str2, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                a.C0299a aVar = a.f27369a;
                String str = str2;
                a.C0299a.r(aVar, TransferBottomToolsView.TAG, new String[]{"封面加载--完成, url:" + str}, false, 4, (Object) null);
                return TuplesKt.a(str2, (File) Glide.with(context).asFile().load(str2).submit().get());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Pair<String, ? extends File>> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1(String str, Context context, Continuation<? super DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1(this.$url, this.$context, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            String str = this.$url;
            a.C0299a.f(aVar, TransferBottomToolsView.TAG, "封面加载, url:" + str, false, 4, (Object) null);
            final Context context = this.$context;
            final String str2 = this.$url;
            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            obj = TimeoutKt.c(300, r12, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (TimeoutCancellationException e11) {
                e11.printStackTrace();
                a.C0299a aVar2 = a.f27369a;
                String str3 = this.$url;
                a.C0299a.l(aVar2, TransferBottomToolsView.TAG, "封面加载超时 " + e11 + "， " + str3, false, 4, (Object) null);
                return TuplesKt.a(this.$url, (Object) null);
            } catch (Exception e12) {
                e12.printStackTrace();
                a.C0299a aVar3 = a.f27369a;
                String str4 = this.$url;
                a.C0299a.l(aVar3, TransferBottomToolsView.TAG, "封面加载失败 " + e12 + "， " + str4, false, 4, (Object) null);
                return TuplesKt.a(this.$url, (Object) null);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (Pair) obj;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Pair<String, ? extends File>> continuation) {
        return ((DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
