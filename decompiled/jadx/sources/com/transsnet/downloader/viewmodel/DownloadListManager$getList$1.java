package com.transsnet.downloader.viewmodel;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.DownloadListManager$getList$1", f = "DownloadListManager.kt", l = {82, 85, 88, 91, 92, 97, 155}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadListManager$getList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hide;
    final /* synthetic */ boolean $isCompletedRefresh;
    final /* synthetic */ BiddingNativeManager $wrapNativeManager;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadListManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadListManager$getList$1(boolean z10, DownloadListManager downloadListManager, boolean z11, BiddingNativeManager biddingNativeManager, Continuation<? super DownloadListManager$getList$1> continuation) {
        super(2, continuation);
        this.$isCompletedRefresh = z10;
        this.this$0 = downloadListManager;
        this.$hide = z11;
        this.$wrapNativeManager = biddingNativeManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadListManager$getList$1(this.$isCompletedRefresh, this.this$0, this.$hide, this.$wrapNativeManager, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006b, code lost:
        r0.this$0.a0(r0.$hide);
        r2 = r0.this$0;
        r0.label = 2;
        r2 = r2.x(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x007a, code lost:
        if (r2 != r1) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007c, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007d, code lost:
        r2 = (java.util.List) r2;
        r0.this$0.G().n(r2);
        r8 = kotlinx.coroutines.y0.b();
        r10 = r0.this$0;
        r9 = new com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.AnonymousClass1((kotlin.coroutines.Continuation<? super com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.AnonymousClass1>) null);
        r0.L$0 = r2;
        r0.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x009b, code lost:
        if (kotlinx.coroutines.i.g(r8, r9, r0) != r1) goto L_0x009e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x009d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x009e, code lost:
        r8 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m.a();
        r0.L$0 = r2;
        r0.label = 4;
        r8 = com.transsnet.downloader.manager.DownloadEsHelper.B(r8, false, r0, 1, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ad, code lost:
        if (r8 != r1) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00af, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b0, code lost:
        r8 = (java.util.List) r8;
        r9 = kotlinx.coroutines.y0.b();
        r11 = r0.this$0;
        r10 = new com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.AnonymousClass2((kotlin.coroutines.Continuation<? super com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.AnonymousClass2>) null);
        r0.L$0 = r2;
        r0.L$1 = r8;
        r0.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00c8, code lost:
        if (kotlinx.coroutines.i.g(r9, r10, r0) != r1) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ca, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00cb, code lost:
        r110 = r8;
        r8 = r2;
        r2 = r110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00d0, code lost:
        r9 = r0.this$0;
        r0.L$0 = r8;
        r0.L$1 = r2;
        r0.label = 6;
        r9 = r9.v(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00dd, code lost:
        if (r9 != r1) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00df, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e0, code lost:
        r9 = (java.util.List) r9;
        r10 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e9, code lost:
        if (r10.isEmpty() != false) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00eb, code lost:
        r0.this$0.T(r8, r0.$wrapNativeManager);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00fa, code lost:
        if (r9.isEmpty() != false) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00fc, code lost:
        r0.this$0.T(r9, r0.$wrapNativeManager);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0103, code lost:
        r11 = new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0112, code lost:
        if (r10.isEmpty() != false) goto L_0x0311;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0114, code lost:
        r3 = com.blankj.utilcode.util.Utils.a().getResources().getString(com.transsnet.downloader.R$string.str_downloading_title);
        kotlin.jvm.internal.Intrinsics.g(r3, "getString(...)");
        r16 = new com.transsion.baselib.db.download.DownloadBean("title1", "titleRes1", r3, "", kotlin.coroutines.jvm.internal.Boxing.e(0), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Long) null, (java.lang.Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, (java.lang.String) null, (java.lang.String) null, 0, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, (java.lang.String) null, 0, (java.lang.String) null, (java.lang.String) null, false, false, 0, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Long) null, (java.lang.Long) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, false, (java.lang.String) null, (java.lang.String) null, -32, -1, okhttp3.internal.http2.Settings.DEFAULT_INITIAL_WINDOW_SIZE, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        r16.setStatus(11);
        r16.setMore(true);
        r10 = new kotlin.jvm.internal.Ref.BooleanRef();
        r16 = r8.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x01ea, code lost:
        if (r16.hasNext() == false) goto L_0x020d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x01ec, code lost:
        r17 = (com.transsion.baselib.db.download.DownloadBean) r16.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x01f6, code lost:
        if (r17.getAdProvide() == null) goto L_0x01fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x01f8, code lost:
        r10.element = true;
        r18 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0200, code lost:
        if (r17.getWrapNativeManager() == null) goto L_0x0206;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0202, code lost:
        r10.element = true;
        r17 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0208, code lost:
        if (r10.element == false) goto L_0x020b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x020f, code lost:
        if (r10.element == false) goto L_0x0217;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0211, code lost:
        r6 = r8.size() - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0217, code lost:
        r6 = r8.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x021b, code lost:
        r16.setCount(r6);
        r11.add(r16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0225, code lost:
        if (r8.size() <= 3) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0229, code lost:
        if (r0.$hide == false) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x022b, code lost:
        r8 = r8.subList(0, 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x022f, code lost:
        r11.addAll(r8);
        r3 = com.blankj.utilcode.util.Utils.a().getResources();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x023e, code lost:
        if (r0.$hide == false) goto L_0x0243;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0240, code lost:
        r5 = com.tn.lib.widget.R$string.player_more;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0243, code lost:
        r5 = com.tn.lib.widget.R$string.player_hide;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0245, code lost:
        r3 = r3.getString(r5);
        kotlin.jvm.internal.Intrinsics.g(r3, "getString(...)");
        r18 = new com.transsion.baselib.db.download.DownloadBean("title1", "titleRes3", r3, "", kotlin.coroutines.jvm.internal.Boxing.e(0), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Long) null, (java.lang.Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, (java.lang.String) null, (java.lang.String) null, 0, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, (java.lang.String) null, 0, (java.lang.String) null, (java.lang.String) null, false, false, 0, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Long) null, (java.lang.Long) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, false, (java.lang.String) null, (java.lang.String) null, -32, -1, okhttp3.internal.http2.Settings.DEFAULT_INITIAL_WINDOW_SIZE, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        r18.setStatus(12);
        r18.setMore(r0.$hide);
        r11.add(r18);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x030c, code lost:
        r11.addAll(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0311, code lost:
        r3 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0318, code lost:
        if (r3.isEmpty() != false) goto L_0x03f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x031a, code lost:
        r5 = com.blankj.utilcode.util.Utils.a().getResources().getString(com.transsnet.downloader.R$string.str_downloaded_title);
        kotlin.jvm.internal.Intrinsics.g(r5, "getString(...)");
        r18 = new com.transsion.baselib.db.download.DownloadBean("title2", "titleRes2", r5, "", kotlin.coroutines.jvm.internal.Boxing.e(0), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Long) null, (java.lang.Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, (java.lang.String) null, (java.lang.String) null, 0, (java.lang.String) null, (java.lang.String) null, 0, 0, 0, (java.lang.String) null, 0, (java.lang.String) null, (java.lang.String) null, false, false, 0, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Long) null, (java.lang.Long) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.Integer) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, false, (java.lang.String) null, (java.lang.String) null, -32, -1, okhttp3.internal.http2.Settings.DEFAULT_INITIAL_WINDOW_SIZE, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        r18.setStatus(11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x03e0, code lost:
        if (r2 == null) goto L_0x03e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x03e2, code lost:
        r2 = r2.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x03e7, code lost:
        r2 = r9.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x03eb, code lost:
        r18.setCount(r2);
        r11.add(r18);
        r11.addAll(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x03f4, code lost:
        r2 = lg.a.f27369a;
        r3 = r11.size();
        lg.a.C0299a.g(r2, "get getListByStatus success" + r3, false, 2, (java.lang.Object) null);
        r0.this$0.s(r11);
        r2 = kotlinx.coroutines.y0.c();
        r4 = r0.this$0;
        r3 = new com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.AnonymousClass5((kotlin.coroutines.Continuation<? super com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.AnonymousClass5>) null);
        r0.L$0 = r11;
        r0.L$1 = null;
        r0.label = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x042b, code lost:
        if (kotlinx.coroutines.i.g(r2, r3, r0) != r1) goto L_0x042e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x042d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x042e, code lost:
        r1 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x042f, code lost:
        r0.this$0.B().n(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x043a, code lost:
        return kotlin.Unit.f74408a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r112) {
        /*
            r111 = this;
            r0 = r111
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 3
            r6 = 0
            r7 = 1
            switch(r2) {
                case 0: goto L_0x0059;
                case 1: goto L_0x0055;
                case 2: goto L_0x004f;
                case 3: goto L_0x0047;
                case 4: goto L_0x003d;
                case 5: goto L_0x0030;
                case 6: goto L_0x0021;
                case 7: goto L_0x0018;
                default: goto L_0x0010;
            }
        L_0x0010:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0018:
            java.lang.Object r1 = r0.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.b(r112)
            goto L_0x042f
        L_0x0021:
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.b(r112)
            r9 = r112
            goto L_0x00e0
        L_0x0030:
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.b(r112)
            goto L_0x00d0
        L_0x003d:
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r112)
            r8 = r112
            goto L_0x00b0
        L_0x0047:
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r112)
            goto L_0x009e
        L_0x004f:
            kotlin.ResultKt.b(r112)
            r2 = r112
            goto L_0x007d
        L_0x0055:
            kotlin.ResultKt.b(r112)
            goto L_0x006b
        L_0x0059:
            kotlin.ResultKt.b(r112)
            boolean r2 = r0.$isCompletedRefresh
            if (r2 == 0) goto L_0x006b
            r0.label = r7
            r8 = 800(0x320, double:3.953E-321)
            java.lang.Object r2 = kotlinx.coroutines.u0.a(r8, r0)
            if (r2 != r1) goto L_0x006b
            return r1
        L_0x006b:
            com.transsnet.downloader.viewmodel.DownloadListManager r2 = r0.this$0
            boolean r8 = r0.$hide
            r2.a0(r8)
            com.transsnet.downloader.viewmodel.DownloadListManager r2 = r0.this$0
            r0.label = r3
            java.lang.Object r2 = r2.x(r0)
            if (r2 != r1) goto L_0x007d
            return r1
        L_0x007d:
            java.util.List r2 = (java.util.List) r2
            com.transsnet.downloader.viewmodel.DownloadListManager r8 = r0.this$0
            androidx.lifecycle.b0 r8 = r8.G()
            r8.n(r2)
            kotlinx.coroutines.i0 r8 = kotlinx.coroutines.y0.b()
            com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$1 r9 = new com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$1
            com.transsnet.downloader.viewmodel.DownloadListManager r10 = r0.this$0
            r9.<init>(r10, r2, r6)
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r8 = kotlinx.coroutines.i.g(r8, r9, r0)
            if (r8 != r1) goto L_0x009e
            return r1
        L_0x009e:
            com.transsnet.downloader.manager.DownloadEsHelper$a r8 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r8 = r8.a()
            r0.L$0 = r2
            r9 = 4
            r0.label = r9
            java.lang.Object r8 = com.transsnet.downloader.manager.DownloadEsHelper.B(r8, r4, r0, r7, r6)
            if (r8 != r1) goto L_0x00b0
            return r1
        L_0x00b0:
            java.util.List r8 = (java.util.List) r8
            kotlinx.coroutines.i0 r9 = kotlinx.coroutines.y0.b()
            com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$2 r10 = new com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$2
            com.transsnet.downloader.viewmodel.DownloadListManager r11 = r0.this$0
            r10.<init>(r11, r8, r6)
            r0.L$0 = r2
            r0.L$1 = r8
            r11 = 5
            r0.label = r11
            java.lang.Object r9 = kotlinx.coroutines.i.g(r9, r10, r0)
            if (r9 != r1) goto L_0x00cb
            return r1
        L_0x00cb:
            r110 = r8
            r8 = r2
            r2 = r110
        L_0x00d0:
            com.transsnet.downloader.viewmodel.DownloadListManager r9 = r0.this$0
            r0.L$0 = r8
            r0.L$1 = r2
            r10 = 6
            r0.label = r10
            java.lang.Object r9 = r9.v(r2, r0)
            if (r9 != r1) goto L_0x00e0
            return r1
        L_0x00e0:
            java.util.List r9 = (java.util.List) r9
            r10 = r8
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r11 = r10.isEmpty()
            if (r11 != 0) goto L_0x00f3
            com.transsnet.downloader.viewmodel.DownloadListManager r11 = r0.this$0
            com.transsion.ad.bidding.nativead.BiddingNativeManager r12 = r0.$wrapNativeManager
            r11.T(r8, r12)
            goto L_0x0103
        L_0x00f3:
            r11 = r9
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L_0x0103
            com.transsnet.downloader.viewmodel.DownloadListManager r11 = r0.this$0
            com.transsion.ad.bidding.nativead.BiddingNativeManager r12 = r0.$wrapNativeManager
            r11.T(r9, r12)
        L_0x0103:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            boolean r10 = r10.isEmpty()
            r12 = 11
            r13 = 0
            java.lang.String r15 = "getString(...)"
            if (r10 != 0) goto L_0x0311
            android.app.Application r10 = com.blankj.utilcode.util.Utils.a()
            android.content.res.Resources r10 = r10.getResources()
            int r3 = com.transsnet.downloader.R$string.str_downloading_title
            java.lang.String r3 = r10.getString(r3)
            r19 = r3
            kotlin.jvm.internal.Intrinsics.g(r3, r15)
            com.transsion.baselib.db.download.DownloadBean r3 = new com.transsion.baselib.db.download.DownloadBean
            r16 = r3
            java.lang.Long r21 = kotlin.coroutines.jvm.internal.Boxing.e(r13)
            r106 = 65535(0xffff, float:9.1834E-41)
            r107 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r63 = 0
            r64 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = -32
            r105 = -1
            java.lang.String r17 = "title1"
            java.lang.String r18 = "titleRes1"
            java.lang.String r20 = ""
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r53, r54, r55, r56, r57, r59, r60, r61, r63, r64, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107)
            r3.setStatus(r12)
            r3.setMore(r7)
            kotlin.jvm.internal.Ref$BooleanRef r10 = new kotlin.jvm.internal.Ref$BooleanRef
            r10.<init>()
            java.util.Iterator r16 = r8.iterator()
        L_0x01e6:
            boolean r17 = r16.hasNext()
            if (r17 == 0) goto L_0x020d
            java.lang.Object r17 = r16.next()
            com.transsion.baselib.db.download.DownloadBean r17 = (com.transsion.baselib.db.download.DownloadBean) r17
            com.hisavana.common.interfacz.TAdListener r18 = r17.getAdProvide()
            if (r18 == 0) goto L_0x01fc
            r10.element = r7
            kotlin.Unit r18 = kotlin.Unit.f74408a
        L_0x01fc:
            com.hisavana.common.interfacz.TAdditionalListener r17 = r17.getWrapNativeManager()
            if (r17 == 0) goto L_0x0206
            r10.element = r7
            kotlin.Unit r17 = kotlin.Unit.f74408a
        L_0x0206:
            boolean r6 = r10.element
            if (r6 == 0) goto L_0x020b
            goto L_0x020d
        L_0x020b:
            r6 = 0
            goto L_0x01e6
        L_0x020d:
            boolean r6 = r10.element
            if (r6 == 0) goto L_0x0217
            int r6 = r8.size()
            int r6 = r6 - r7
            goto L_0x021b
        L_0x0217:
            int r6 = r8.size()
        L_0x021b:
            r3.setCount(r6)
            r11.add(r3)
            int r3 = r8.size()
            if (r3 <= r5) goto L_0x030c
            boolean r3 = r0.$hide
            if (r3 == 0) goto L_0x022f
            java.util.List r8 = r8.subList(r4, r5)
        L_0x022f:
            java.util.Collection r8 = (java.util.Collection) r8
            r11.addAll(r8)
            android.app.Application r3 = com.blankj.utilcode.util.Utils.a()
            android.content.res.Resources r3 = r3.getResources()
            boolean r5 = r0.$hide
            if (r5 == 0) goto L_0x0243
            int r5 = com.tn.lib.widget.R$string.player_more
            goto L_0x0245
        L_0x0243:
            int r5 = com.tn.lib.widget.R$string.player_hide
        L_0x0245:
            java.lang.String r3 = r3.getString(r5)
            r21 = r3
            kotlin.jvm.internal.Intrinsics.g(r3, r15)
            com.transsion.baselib.db.download.DownloadBean r3 = new com.transsion.baselib.db.download.DownloadBean
            r18 = r3
            java.lang.Long r23 = kotlin.coroutines.jvm.internal.Boxing.e(r13)
            r108 = 65535(0xffff, float:9.1834E-41)
            r109 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r65 = 0
            r66 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = -32
            r107 = -1
            java.lang.String r19 = "title1"
            java.lang.String r20 = "titleRes3"
            java.lang.String r22 = ""
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r36, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58, r59, r61, r62, r63, r65, r66, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109)
            r5 = 12
            r3.setStatus(r5)
            boolean r5 = r0.$hide
            r3.setMore(r5)
            r11.add(r3)
            goto L_0x0311
        L_0x030c:
            java.util.Collection r8 = (java.util.Collection) r8
            r11.addAll(r8)
        L_0x0311:
            r3 = r9
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x03f4
            android.app.Application r5 = com.blankj.utilcode.util.Utils.a()
            android.content.res.Resources r5 = r5.getResources()
            int r6 = com.transsnet.downloader.R$string.str_downloaded_title
            java.lang.String r5 = r5.getString(r6)
            r21 = r5
            kotlin.jvm.internal.Intrinsics.g(r5, r15)
            com.transsion.baselib.db.download.DownloadBean r5 = new com.transsion.baselib.db.download.DownloadBean
            r18 = r5
            java.lang.Long r23 = kotlin.coroutines.jvm.internal.Boxing.e(r13)
            r108 = 65535(0xffff, float:9.1834E-41)
            r109 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r65 = 0
            r66 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = -32
            r107 = -1
            java.lang.String r19 = "title2"
            java.lang.String r20 = "titleRes2"
            java.lang.String r22 = ""
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r36, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58, r59, r61, r62, r63, r65, r66, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109)
            r5.setStatus(r12)
            if (r2 == 0) goto L_0x03e7
            int r2 = r2.size()
            goto L_0x03eb
        L_0x03e7:
            int r2 = r9.size()
        L_0x03eb:
            r5.setCount(r2)
            r11.add(r5)
            r11.addAll(r3)
        L_0x03f4:
            lg.a$a r2 = lg.a.f27369a
            int r3 = r11.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "get getListByStatus success"
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r5 = 2
            r6 = 0
            lg.a.C0299a.g(r2, r3, r4, r5, r6)
            com.transsnet.downloader.viewmodel.DownloadListManager r2 = r0.this$0
            r2.s(r11)
            kotlinx.coroutines.a2 r2 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$5 r3 = new com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$5
            com.transsnet.downloader.viewmodel.DownloadListManager r4 = r0.this$0
            r3.<init>(r4, r11, r6)
            r0.L$0 = r11
            r0.L$1 = r6
            r4 = 7
            r0.label = r4
            java.lang.Object r2 = kotlinx.coroutines.i.g(r2, r3, r0)
            if (r2 != r1) goto L_0x042e
            return r1
        L_0x042e:
            r1 = r11
        L_0x042f:
            com.transsnet.downloader.viewmodel.DownloadListManager r2 = r0.this$0
            androidx.lifecycle.b0 r2 = r2.B()
            r2.n(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.DownloadListManager$getList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadListManager$getList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
