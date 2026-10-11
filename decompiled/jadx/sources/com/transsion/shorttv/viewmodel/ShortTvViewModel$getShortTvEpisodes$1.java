package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.Subject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodes$1", f = "ShortTvViewModel.kt", l = {249, 272, 295, 320, 328, 332, 338, 351, 367, 373, 403}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$getShortTvEpisodes$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $currentSubjectId;
    final /* synthetic */ Integer $dataSource;
    final /* synthetic */ int $ep;
    final /* synthetic */ boolean $isHistoryFirst;
    final /* synthetic */ Subject $subject;
    final /* synthetic */ String $subjectId;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$getShortTvEpisodes$1(Integer num, ShortTvViewModel shortTvViewModel, String str, String str2, Subject subject, int i11, boolean z10, Continuation<? super ShortTvViewModel$getShortTvEpisodes$1> continuation) {
        super(2, continuation);
        this.$dataSource = num;
        this.this$0 = shortTvViewModel;
        this.$subjectId = str;
        this.$currentSubjectId = str2;
        this.$subject = subject;
        this.$ep = i11;
        this.$isHistoryFirst = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvViewModel$getShortTvEpisodes$1 shortTvViewModel$getShortTvEpisodes$1 = new ShortTvViewModel$getShortTvEpisodes$1(this.$dataSource, this.this$0, this.$subjectId, this.$currentSubjectId, this.$subject, this.$ep, this.$isHistoryFirst, continuation);
        shortTvViewModel$getShortTvEpisodes$1.L$0 = obj;
        return shortTvViewModel$getShortTvEpisodes$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v103, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v75, resolved type: com.transsion.shorttv.bean.Subject} */
    /* JADX WARNING: type inference failed for: r13v6, types: [java.lang.Integer] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0379, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x037b, code lost:
        r1 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0424, code lost:
        r1 = r7.$subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0426, code lost:
        if (r1 != null) goto L_0x0332;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0428, code lost:
        r1 = r7.this$0.s0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x042e, code lost:
        if (r1 == null) goto L_0x044a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0430, code lost:
        r2 = r7.$subjectId;
        r7.L$0 = r15;
        r7.L$1 = null;
        r7.L$2 = null;
        r7.L$3 = null;
        r7.Z$0 = r0;
        r7.label = 7;
        r1 = r1.k(r2, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0443, code lost:
        if (r1 != r8) goto L_0x0446;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0445, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0446, code lost:
        r1 = (com.transsion.shorttv.bean.Subject) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x044a, code lost:
        r1 = r0;
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00fc, code lost:
        r15 = r1;
        r14 = (com.transsion.shorttv.bean.ShortTvInnerPlayBean) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0103, code lost:
        if (r14 == null) goto L_0x0129;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0105, code lost:
        lg.a.C0299a.f(lg.a.f27369a, "ShortTvViewModel", "获取到历史：" + r14, false, 4, (java.lang.Object) null);
        r7.this$0.J.q(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0129, code lost:
        r2 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0132, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r7.$currentSubjectId, r7.$subjectId) == false) goto L_0x0146;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0134, code lost:
        r1 = (java.lang.Integer) r7.this$0.j0().f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0140, code lost:
        if (r1 == null) goto L_0x0146;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0142, code lost:
        r2 = r1.intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0146, code lost:
        r6 = r2;
        r1 = r7.this$0.S(r6, r14, r7.$subject, r7.$ep, r7.$isHistoryFirst);
        r2 = lg.a.f27369a;
        lg.a.C0299a.f(r2, "ShortTvViewModel", "lastEp: " + r6 + ", historyItem: " + r14 + ", firstSelectEp:" + r1, false, 4, (java.lang.Object) null);
        r3 = new java.util.ArrayList();
        r4 = r7.$subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0191, code lost:
        if (r4 == null) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0193, code lost:
        r4 = r4.getTrailer();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0198, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0199, code lost:
        if (r4 == null) goto L_0x022c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01a1, code lost:
        if (r7.$subject.getShortTVFirstEp() == null) goto L_0x022c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01a3, code lost:
        if (r0 == false) goto L_0x022c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01a5, code lost:
        if (r1 != 0) goto L_0x021b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01b1, code lost:
        if (lr.c.f75639a.b().b() == false) goto L_0x021b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01b3, code lost:
        lg.a.C0299a.f(r2, "ShortTvViewModel", "存在预告片 " + r7.$subject.getTrailer(), false, 4, (java.lang.Object) null);
        r1 = r7.this$0;
        r2 = r7.$subjectId;
        r4 = r7.$subject;
        r7.L$0 = r15;
        r7.L$1 = r3;
        r7.Z$0 = r0;
        r7.label = 2;
        r1 = r1.I0(r2, r4, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01e9, code lost:
        if (r1 != r8) goto L_0x01ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01eb, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01ec, code lost:
        r2 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01ed, code lost:
        r3.add((js.e) r1);
        r7.this$0.L.q(kotlin.coroutines.jvm.internal.Boxing.a(true));
        r7.this$0.g1(false);
        r7.this$0.f65893g.q(r7.$subject);
        r7.this$0.f65903q.q(r3);
        r15 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x021b, code lost:
        lg.a.C0299a.f(r2, "ShortTvViewModel", "不需要加载预告片", false, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x022c, code lost:
        r7.this$0.L.q(kotlin.coroutines.jvm.internal.Boxing.a(false));
        lg.a.C0299a.f(r2, "ShortTvViewModel", "不存在预告片", false, 4, (java.lang.Object) null);
        r4 = r7.$subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x024a, code lost:
        if (r4 == null) goto L_0x0251;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x024c, code lost:
        r4 = r4.getShortTVFirstEp();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0251, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0252, code lost:
        if (r4 == null) goto L_0x02f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0254, code lost:
        if (r0 == false) goto L_0x02f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x025a, code lost:
        if (r4.getEp() != r1) goto L_0x02e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x025c, code lost:
        lg.a.C0299a.f(r2, "ShortTvViewModel", "需要预加载第一集", false, 4, (java.lang.Object) null);
        r18 = new js.e(r7.$subjectId, r4.getEp(), r4, 0, 8, (kotlin.jvm.internal.DefaultConstructorMarker) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0288, code lost:
        if (r7.$subject.getShortTVFavInfo() != null) goto L_0x02c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x028a, code lost:
        r1 = r7.$subject;
        r4 = r7.this$0.b0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0292, code lost:
        if (r4 == null) goto L_0x02c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0294, code lost:
        r5 = r7.$subjectId;
        r7.L$0 = r15;
        r7.L$1 = r3;
        r7.L$2 = r18;
        r7.L$3 = r1;
        r7.Z$0 = r0;
        r7.label = 3;
        r4 = r4.a(r5, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x02a7, code lost:
        if (r4 != r8) goto L_0x02aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x02a9, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x02aa, code lost:
        r4 = (com.transsion.shorttv.db.ShortTvFavoriteStateBean) r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x02ac, code lost:
        if (r4 == null) goto L_0x02c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x02ae, code lost:
        r5 = new com.transsion.shorttv.bean.ShortTVFavInfo(r4.getFavoriteNum(), r4.getHasFavorite(), r4.getFavoriteTime());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x02c0, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x02c1, code lost:
        r1.setShortTVFavInfo(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x02c4, code lost:
        r3.add(r2);
        r7.this$0.g1(false);
        r7.this$0.f65893g.q(r7.$subject);
        r7.this$0.f65903q.q(r3);
        r7.this$0.w0(r7.$subjectId, 2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02e8, code lost:
        lg.a.C0299a.f(r2, "ShortTvViewModel", "不需要预加载第一集", false, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02f7, code lost:
        r7.this$0.f65885a0.put(r7.$subjectId + r7.$ep, kotlin.coroutines.jvm.internal.Boxing.d(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0319, code lost:
        if (r0 == false) goto L_0x0424;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x031b, code lost:
        r1 = r7.$subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x031d, code lost:
        if (r1 == null) goto L_0x0324;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x031f, code lost:
        r1 = r1.getUnlockedEps();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0324, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0325, code lost:
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0327, code lost:
        if (r1 == null) goto L_0x0336;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x032d, code lost:
        if (r1.isEmpty() == false) goto L_0x0330;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0330, code lost:
        r1 = r7.$subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0332, code lost:
        r2 = r1;
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
        lg.a.C0299a.f(lg.a.f27369a, "ShortTvViewModel", "getShortTvInfo,subjectId:" + r7.$subjectId, false, 4, (java.lang.Object) null);
        r1 = r7.this$0.f65884a;
        r2 = r7.$subjectId;
        r7.L$0 = r15;
        r7.L$1 = null;
        r7.L$2 = null;
        r7.L$3 = null;
        r7.Z$0 = r0;
        r7.label = 4;
        r1 = os.a.C0833a.d(r1, r2, (java.lang.String) null, r26, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0374, code lost:
        if (r1 != r8) goto L_0x0377;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0376, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0377, code lost:
        r1 = (com.tn.lib.net.bean.BaseDto) r1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0381 A[SYNTHETIC, Splitter:B:106:0x0381] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x038d A[Catch:{ Exception -> 0x0388 }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0395 A[Catch:{ Exception -> 0x0388 }] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x03aa A[Catch:{ Exception -> 0x0388 }] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x03af A[Catch:{ Exception -> 0x0388 }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x03b5 A[Catch:{ Exception -> 0x0388 }] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0404  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x041f  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x044e  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x046c  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x04f7  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0525  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0573  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0594  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x059d  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x05f8  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x068b  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x06e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            r26 = this;
            r7 = r26
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r7.label
            r10 = 2
            r11 = 1
            r12 = 0
            r13 = 0
            switch(r0) {
                case 0: goto L_0x00d3;
                case 1: goto L_0x00c7;
                case 2: goto L_0x00b5;
                case 3: goto L_0x009b;
                case 4: goto L_0x008d;
                case 5: goto L_0x0077;
                case 6: goto L_0x006a;
                case 7: goto L_0x005d;
                case 8: goto L_0x004c;
                case 9: goto L_0x003d;
                case 10: goto L_0x0027;
                case 11: goto L_0x0017;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0017:
            java.lang.Object r0 = r7.L$1
            com.transsion.shorttv.bean.Subject r0 = (com.transsion.shorttv.bean.Subject) r0
            java.lang.Object r1 = r7.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.b(r27)
            r3 = r0
            r0 = r27
            goto L_0x06a8
        L_0x0027:
            int r0 = r7.I$0
            java.lang.Object r1 = r7.L$2
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r2 = r7.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r7.L$0
            com.transsion.shorttv.bean.Subject r3 = (com.transsion.shorttv.bean.Subject) r3
            kotlin.ResultKt.b(r27)
            r4 = r1
            r1 = r27
            goto L_0x05db
        L_0x003d:
            int r0 = r7.I$0
            boolean r1 = r7.Z$0
            java.lang.Object r2 = r7.L$0
            com.transsion.shorttv.bean.Subject r2 = (com.transsion.shorttv.bean.Subject) r2
            kotlin.ResultKt.b(r27)
            r3 = r27
            goto L_0x058c
        L_0x004c:
            boolean r1 = r7.Z$0
            java.lang.Object r0 = r7.L$0
            r2 = r0
            com.transsion.shorttv.bean.Subject r2 = (com.transsion.shorttv.bean.Subject) r2
            kotlin.ResultKt.b(r27)     // Catch:{ all -> 0x005a }
            r0 = r27
            goto L_0x04a0
        L_0x005a:
            r0 = move-exception
            goto L_0x04e7
        L_0x005d:
            boolean r0 = r7.Z$0
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r27)
            r1 = r27
            goto L_0x0446
        L_0x006a:
            boolean r0 = r7.Z$0
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r27)
            r1 = r27
            goto L_0x041a
        L_0x0077:
            boolean r1 = r7.Z$0
            java.lang.Object r0 = r7.L$0
            r2 = r0
            kotlinx.coroutines.n0 r2 = (kotlinx.coroutines.n0) r2
            kotlin.ResultKt.b(r27)     // Catch:{ Exception -> 0x0085 }
            r0 = r27
            goto L_0x03d5
        L_0x0085:
            r0 = move-exception
            r25 = r1
            r1 = r0
            r0 = r25
            goto L_0x03db
        L_0x008d:
            boolean r0 = r7.Z$0
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r27)     // Catch:{ Exception -> 0x037c }
            r15 = r1
            r1 = r27
            goto L_0x0377
        L_0x009b:
            boolean r0 = r7.Z$0
            java.lang.Object r1 = r7.L$3
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1
            java.lang.Object r2 = r7.L$2
            js.e r2 = (js.e) r2
            java.lang.Object r3 = r7.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r7.L$0
            kotlinx.coroutines.n0 r4 = (kotlinx.coroutines.n0) r4
            kotlin.ResultKt.b(r27)
            r15 = r4
            r4 = r27
            goto L_0x02aa
        L_0x00b5:
            boolean r0 = r7.Z$0
            java.lang.Object r1 = r7.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.n0 r2 = (kotlinx.coroutines.n0) r2
            kotlin.ResultKt.b(r27)
            r3 = r1
            r1 = r27
            goto L_0x01ed
        L_0x00c7:
            boolean r0 = r7.Z$0
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r27)
            r2 = r27
            goto L_0x00fc
        L_0x00d3:
            kotlin.ResultKt.b(r27)
            java.lang.Object r0 = r7.L$0
            r1 = r0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            java.lang.Integer r2 = r7.$dataSource
            if (r2 != 0) goto L_0x0318
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r7.this$0
            qs.h r2 = r2.A0()
            if (r2 == 0) goto L_0x0101
            java.lang.String r3 = r7.$subjectId
            r7.L$0 = r1
            r7.Z$0 = r0
            r7.label = r11
            java.lang.Object r2 = r2.c(r3, r7)
            if (r2 != r8) goto L_0x00fc
            return r8
        L_0x00fc:
            com.transsion.shorttv.bean.ShortTvInnerPlayBean r2 = (com.transsion.shorttv.bean.ShortTvInnerPlayBean) r2
            r15 = r1
            r14 = r2
            goto L_0x0103
        L_0x0101:
            r15 = r1
            r14 = r13
        L_0x0103:
            if (r14 == 0) goto L_0x0129
            lg.a$a r1 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "获取到历史："
            r2.append(r3)
            r2.append(r14)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "ShortTvViewModel"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.J
            r1.q(r14)
        L_0x0129:
            java.lang.String r1 = r7.$currentSubjectId
            java.lang.String r2 = r7.$subjectId
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            r2 = -1
            if (r1 == 0) goto L_0x0146
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.j0()
            java.lang.Object r1 = r1.f()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L_0x0146
            int r2 = r1.intValue()
        L_0x0146:
            r6 = r2
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            com.transsion.shorttv.bean.Subject r4 = r7.$subject
            int r5 = r7.$ep
            boolean r3 = r7.$isHistoryFirst
            r2 = r6
            r16 = r3
            r3 = r14
            r9 = r6
            r6 = r16
            int r1 = r1.S(r2, r3, r4, r5, r6)
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "lastEp: "
            r3.append(r4)
            r3.append(r9)
            java.lang.String r4 = ", historyItem: "
            r3.append(r4)
            r3.append(r14)
            java.lang.String r4 = ", firstSelectEp:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r20 = r3.toString()
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            r21 = 0
            r18 = r2
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.transsion.shorttv.bean.Subject r4 = r7.$subject
            if (r4 == 0) goto L_0x0198
            com.transsion.shorttv.bean.Trailer r4 = r4.getTrailer()
            goto L_0x0199
        L_0x0198:
            r4 = r13
        L_0x0199:
            if (r4 == 0) goto L_0x022c
            com.transsion.shorttv.bean.Subject r4 = r7.$subject
            com.transsion.shorttv.bean.ShortTVItem r4 = r4.getShortTVFirstEp()
            if (r4 == 0) goto L_0x022c
            if (r0 == 0) goto L_0x022c
            if (r1 != 0) goto L_0x021b
            lr.c r1 = lr.c.f75639a
            lr.b r1 = r1.b()
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x021b
            com.transsion.shorttv.bean.Subject r1 = r7.$subject
            com.transsion.shorttv.bean.Trailer r1 = r1.getTrailer()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "存在预告片 "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r20 = r4.toString()
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            r21 = 0
            r18 = r2
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            java.lang.String r2 = r7.$subjectId
            com.transsion.shorttv.bean.Subject r4 = r7.$subject
            r7.L$0 = r15
            r7.L$1 = r3
            r7.Z$0 = r0
            r7.label = r10
            java.lang.Object r1 = r1.I0(r2, r4, r7)
            if (r1 != r8) goto L_0x01ec
            return r8
        L_0x01ec:
            r2 = r15
        L_0x01ed:
            js.e r1 = (js.e) r1
            r3.add(r1)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.L
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r11)
            r1.q(r4)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            r1.g1(r12)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.f65893g
            com.transsion.shorttv.bean.Subject r4 = r7.$subject
            r1.q(r4)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.f65903q
            r1.q(r3)
            r15 = r2
            goto L_0x02f7
        L_0x021b:
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.String r20 = "不需要加载预告片"
            r21 = 0
            r18 = r2
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
            goto L_0x02f7
        L_0x022c:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r7.this$0
            androidx.lifecycle.b0 r4 = r4.L
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r12)
            r4.q(r5)
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.String r20 = "不存在预告片"
            r21 = 0
            r18 = r2
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
            com.transsion.shorttv.bean.Subject r4 = r7.$subject
            if (r4 == 0) goto L_0x0251
            com.transsion.shorttv.bean.ShortTVItem r4 = r4.getShortTVFirstEp()
            goto L_0x0252
        L_0x0251:
            r4 = r13
        L_0x0252:
            if (r4 == 0) goto L_0x02f7
            if (r0 == 0) goto L_0x02f7
            int r5 = r4.getEp()
            if (r5 != r1) goto L_0x02e8
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.String r20 = "需要预加载第一集"
            r21 = 0
            r18 = r2
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
            js.e r2 = new js.e
            java.lang.String r1 = r7.$subjectId
            int r20 = r4.getEp()
            r23 = 8
            r24 = 0
            r22 = 0
            r18 = r2
            r19 = r1
            r21 = r4
            r18.<init>(r19, r20, r21, r22, r23, r24)
            com.transsion.shorttv.bean.Subject r1 = r7.$subject
            com.transsion.shorttv.bean.ShortTVFavInfo r1 = r1.getShortTVFavInfo()
            if (r1 != 0) goto L_0x02c4
            com.transsion.shorttv.bean.Subject r1 = r7.$subject
            com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r7.this$0
            com.transsion.shorttv.db.ShortTvFavoriteDao r4 = r4.b0()
            if (r4 == 0) goto L_0x02c0
            java.lang.String r5 = r7.$subjectId
            r7.L$0 = r15
            r7.L$1 = r3
            r7.L$2 = r2
            r7.L$3 = r1
            r7.Z$0 = r0
            r6 = 3
            r7.label = r6
            java.lang.Object r4 = r4.a(r5, r7)
            if (r4 != r8) goto L_0x02aa
            return r8
        L_0x02aa:
            com.transsion.shorttv.db.ShortTvFavoriteStateBean r4 = (com.transsion.shorttv.db.ShortTvFavoriteStateBean) r4
            if (r4 == 0) goto L_0x02c0
            com.transsion.shorttv.bean.ShortTVFavInfo r5 = new com.transsion.shorttv.bean.ShortTVFavInfo
            java.lang.String r6 = r4.getFavoriteNum()
            boolean r9 = r4.getHasFavorite()
            java.lang.String r4 = r4.getFavoriteTime()
            r5.<init>(r6, r9, r4)
            goto L_0x02c1
        L_0x02c0:
            r5 = r13
        L_0x02c1:
            r1.setShortTVFavInfo(r5)
        L_0x02c4:
            r3.add(r2)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            r1.g1(r12)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.f65893g
            com.transsion.shorttv.bean.Subject r2 = r7.$subject
            r1.q(r2)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.f65903q
            r1.q(r3)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            java.lang.String r2 = r7.$subjectId
            r1.w0(r2, r10)
            goto L_0x02f7
        L_0x02e8:
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.String r20 = "不需要预加载第一集"
            r21 = 0
            r18 = r2
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
        L_0x02f7:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            java.util.HashMap r1 = r1.f65885a0
            java.lang.String r2 = r7.$subjectId
            int r3 = r7.$ep
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r12)
            r1.put(r2, r3)
            goto L_0x0319
        L_0x0318:
            r15 = r1
        L_0x0319:
            if (r0 == 0) goto L_0x0424
            com.transsion.shorttv.bean.Subject r1 = r7.$subject
            if (r1 == 0) goto L_0x0324
            java.util.List r1 = r1.getUnlockedEps()
            goto L_0x0325
        L_0x0324:
            r1 = r13
        L_0x0325:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0336
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0330
            goto L_0x0336
        L_0x0330:
            com.transsion.shorttv.bean.Subject r1 = r7.$subject
        L_0x0332:
            r2 = r1
            r1 = r0
            goto L_0x044c
        L_0x0336:
            lg.a$a r18 = lg.a.f27369a     // Catch:{ Exception -> 0x037b }
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.String r1 = r7.$subjectId     // Catch:{ Exception -> 0x037b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x037b }
            r2.<init>()     // Catch:{ Exception -> 0x037b }
            java.lang.String r3 = "getShortTvInfo,subjectId:"
            r2.append(r3)     // Catch:{ Exception -> 0x037b }
            r2.append(r1)     // Catch:{ Exception -> 0x037b }
            java.lang.String r20 = r2.toString()     // Catch:{ Exception -> 0x037b }
            r22 = 4
            r23 = 0
            r21 = 0
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x037b }
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0     // Catch:{ Exception -> 0x037b }
            os.a r1 = r1.f65884a     // Catch:{ Exception -> 0x037b }
            java.lang.String r2 = r7.$subjectId     // Catch:{ Exception -> 0x037b }
            r7.L$0 = r15     // Catch:{ Exception -> 0x037b }
            r7.L$1 = r13     // Catch:{ Exception -> 0x037b }
            r7.L$2 = r13     // Catch:{ Exception -> 0x037b }
            r7.L$3 = r13     // Catch:{ Exception -> 0x037b }
            r7.Z$0 = r0     // Catch:{ Exception -> 0x037b }
            r3 = 4
            r7.label = r3     // Catch:{ Exception -> 0x037b }
            r3 = 0
            r5 = 2
            r6 = 0
            r4 = r26
            java.lang.Object r1 = os.a.C0833a.d(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x037b }
            if (r1 != r8) goto L_0x0377
            return r8
        L_0x0377:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ Exception -> 0x037b }
            r2 = r0
            goto L_0x037f
        L_0x037b:
            r1 = r15
        L_0x037c:
            r2 = r0
            r15 = r1
            r1 = r13
        L_0x037f:
            if (r1 == 0) goto L_0x038d
            java.lang.Object r0 = r1.getData()     // Catch:{ Exception -> 0x0388 }
            com.transsion.shorttv.bean.Subject r0 = (com.transsion.shorttv.bean.Subject) r0     // Catch:{ Exception -> 0x0388 }
            goto L_0x038e
        L_0x0388:
            r0 = move-exception
            r1 = r0
            r0 = r2
            r2 = r15
            goto L_0x03db
        L_0x038d:
            r0 = r13
        L_0x038e:
            zr.b r1 = zr.b.f77580a     // Catch:{ Exception -> 0x0388 }
            r1.e(r0)     // Catch:{ Exception -> 0x0388 }
            if (r0 == 0) goto L_0x03a4
            com.transsion.shorttv.bean.Subject r1 = r7.$subject     // Catch:{ Exception -> 0x0388 }
            if (r1 == 0) goto L_0x039e
            java.lang.String r1 = r1.getOps()     // Catch:{ Exception -> 0x0388 }
            goto L_0x039f
        L_0x039e:
            r1 = r13
        L_0x039f:
            r0.setOps(r1)     // Catch:{ Exception -> 0x0388 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ Exception -> 0x0388 }
        L_0x03a4:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0     // Catch:{ Exception -> 0x0388 }
            java.lang.String r3 = r7.$subjectId     // Catch:{ Exception -> 0x0388 }
            if (r0 == 0) goto L_0x03af
            com.transsion.shorttv.bean.ShortTVFavInfo r4 = r0.getShortTVFavInfo()     // Catch:{ Exception -> 0x0388 }
            goto L_0x03b0
        L_0x03af:
            r4 = r13
        L_0x03b0:
            r1.r1(r3, r4)     // Catch:{ Exception -> 0x0388 }
            if (r0 != 0) goto L_0x0421
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0     // Catch:{ Exception -> 0x0388 }
            qs.d r0 = r0.s0()     // Catch:{ Exception -> 0x0388 }
            if (r0 == 0) goto L_0x03d9
            java.lang.String r1 = r7.$subjectId     // Catch:{ Exception -> 0x0388 }
            r7.L$0 = r15     // Catch:{ Exception -> 0x0388 }
            r7.L$1 = r13     // Catch:{ Exception -> 0x0388 }
            r7.L$2 = r13     // Catch:{ Exception -> 0x0388 }
            r7.L$3 = r13     // Catch:{ Exception -> 0x0388 }
            r7.Z$0 = r2     // Catch:{ Exception -> 0x0388 }
            r3 = 5
            r7.label = r3     // Catch:{ Exception -> 0x0388 }
            java.lang.Object r0 = r0.k(r1, r7)     // Catch:{ Exception -> 0x0388 }
            if (r0 != r8) goto L_0x03d3
            return r8
        L_0x03d3:
            r1 = r2
            r2 = r15
        L_0x03d5:
            com.transsion.shorttv.bean.Subject r0 = (com.transsion.shorttv.bean.Subject) r0     // Catch:{ Exception -> 0x0085 }
            r2 = r1
            goto L_0x0421
        L_0x03d9:
            r0 = r13
            goto L_0x0421
        L_0x03db:
            r1.printStackTrace()
            lg.a$a r18 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getShortTvInfo, error:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r20 = r3.toString()
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            r21 = 0
            lg.a.C0299a.l(r18, r19, r20, r21, r22, r23)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            qs.d r1 = r1.s0()
            if (r1 == 0) goto L_0x041f
            java.lang.String r3 = r7.$subjectId
            r7.L$0 = r2
            r7.L$1 = r13
            r7.L$2 = r13
            r7.L$3 = r13
            r7.Z$0 = r0
            r2 = 6
            r7.label = r2
            java.lang.Object r1 = r1.k(r3, r7)
            if (r1 != r8) goto L_0x041a
            return r8
        L_0x041a:
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1
            r2 = r0
            r0 = r1
            goto L_0x0421
        L_0x041f:
            r2 = r0
            goto L_0x03d9
        L_0x0421:
            r1 = r2
            r2 = r0
            goto L_0x044c
        L_0x0424:
            com.transsion.shorttv.bean.Subject r1 = r7.$subject
            if (r1 != 0) goto L_0x0332
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            qs.d r1 = r1.s0()
            if (r1 == 0) goto L_0x044a
            java.lang.String r2 = r7.$subjectId
            r7.L$0 = r15
            r7.L$1 = r13
            r7.L$2 = r13
            r7.L$3 = r13
            r7.Z$0 = r0
            r3 = 7
            r7.label = r3
            java.lang.Object r1 = r1.k(r2, r7)
            if (r1 != r8) goto L_0x0446
            return r8
        L_0x0446:
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1
            goto L_0x0332
        L_0x044a:
            r1 = r0
            r2 = r13
        L_0x044c:
            if (r2 != 0) goto L_0x046c
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            r0.g1(r12)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            androidx.lifecycle.b0 r0 = r0.f65893g
            r0.q(r13)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            androidx.lifecycle.b0 r0 = r0.f65903q
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
            r0.q(r1)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x046c:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            java.lang.String r3 = r7.$subjectId
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x005a }
            lg.a$a r18 = lg.a.f27369a     // Catch:{ all -> 0x005a }
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.String r4 = "will loadAdUnlockedEps"
            java.lang.String[] r20 = new java.lang.String[]{r4}     // Catch:{ all -> 0x005a }
            r22 = 4
            r23 = 0
            r21 = 0
            lg.a.C0299a.r(r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x005a }
            com.transsion.shorttv.db.ShortTvAdUnlockDao r0 = r0.U()     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x04e1
            r7.L$0 = r2     // Catch:{ all -> 0x005a }
            r7.L$1 = r13     // Catch:{ all -> 0x005a }
            r7.L$2 = r13     // Catch:{ all -> 0x005a }
            r7.L$3 = r13     // Catch:{ all -> 0x005a }
            r7.Z$0 = r1     // Catch:{ all -> 0x005a }
            r4 = 8
            r7.label = r4     // Catch:{ all -> 0x005a }
            java.lang.Object r0 = r0.a(r3, r7)     // Catch:{ all -> 0x005a }
            if (r0 != r8) goto L_0x04a0
            return r8
        L_0x04a0:
            com.transsion.shorttv.db.e r0 = (com.transsion.shorttv.db.e) r0     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x04e1
            java.util.Set r0 = r0.c()     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x04e1
            lg.a$a r18 = lg.a.f27369a     // Catch:{ all -> 0x005a }
            java.lang.String r19 = "ShortTvViewModel"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x005a }
            r3.<init>()     // Catch:{ all -> 0x005a }
            java.lang.String r4 = "loadAdUnlockedEps result="
            r3.append(r4)     // Catch:{ all -> 0x005a }
            r3.append(r0)     // Catch:{ all -> 0x005a }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x005a }
            java.lang.String[] r20 = new java.lang.String[]{r3}     // Catch:{ all -> 0x005a }
            r22 = 4
            r23 = 0
            r21 = 0
            lg.a.C0299a.r(r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x005a }
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ all -> 0x005a }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x005a }
            if (r3 != 0) goto L_0x04de
            java.util.Set r3 = r2.getAdUnlockedEps()     // Catch:{ all -> 0x005a }
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x005a }
            r3.addAll(r0)     // Catch:{ all -> 0x005a }
        L_0x04de:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x005a }
            goto L_0x04e2
        L_0x04e1:
            r0 = r13
        L_0x04e2:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x005a }
            goto L_0x04f1
        L_0x04e7:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x04f1:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x0515
            lg.a$a r18 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "loadAdUnlockedEps error: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r20 = r3.toString()
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            r21 = 0
            lg.a.C0299a.l(r18, r19, r20, r21, r22, r23)
        L_0x0515:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            androidx.lifecycle.b0 r0 = r0.f65893g
            java.lang.Object r0 = r0.f()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r2, r0)
            if (r0 != 0) goto L_0x0567
            lg.a$a r18 = lg.a.f27369a
            java.lang.String r0 = r7.$subjectId
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getShortTvInfo,set newSubject:"
            r3.append(r4)
            r3.append(r0)
            java.lang.String r20 = r3.toString()
            r22 = 4
            r23 = 0
            java.lang.String r19 = "ShortTvViewModel"
            r21 = 0
            lg.a.C0299a.f(r18, r19, r20, r21, r22, r23)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            androidx.lifecycle.b0 r0 = r0.f65893g
            r0.q(r2)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            androidx.lifecycle.b0 r0 = r0.D
            com.transsion.shorttv.bean.ShortTVFavInfo r3 = r2.getShortTVFavInfo()
            if (r3 == 0) goto L_0x0563
            boolean r3 = r3.getHasFavorite()
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            goto L_0x0564
        L_0x0563:
            r3 = r13
        L_0x0564:
            r0.q(r3)
        L_0x0567:
            int r0 = r2.getTotalEpisode()
            com.transsion.shorttv.viewmodel.ShortTvViewModel r3 = r7.this$0
            qs.d r3 = r3.s0()
            if (r3 == 0) goto L_0x0594
            java.lang.String r4 = r7.$subjectId
            r7.L$0 = r2
            r7.L$1 = r13
            r7.L$2 = r13
            r7.L$3 = r13
            r7.Z$0 = r1
            r7.I$0 = r0
            r5 = 9
            r7.label = r5
            java.lang.Object r3 = r3.b(r4, r7)
            if (r3 != r8) goto L_0x058c
            return r8
        L_0x058c:
            java.util.List r3 = (java.util.List) r3
            r25 = r3
            r3 = r2
            r2 = r25
            goto L_0x0596
        L_0x0594:
            r3 = r2
            r2 = r13
        L_0x0596:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r1 == 0) goto L_0x06e3
            com.transsion.shorttv.bean.Trailer r1 = r3.getTrailer()
            if (r1 == 0) goto L_0x05e6
            com.transsion.shorttv.bean.ShortTVItem r1 = r3.getShortTVFirstEp()
            if (r1 == 0) goto L_0x05e6
            lr.c r1 = lr.c.f75639a
            lr.b r1 = r1.b()
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x05e6
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.L
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r11)
            r1.q(r5)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            java.lang.String r5 = r7.$subjectId
            r7.L$0 = r3
            r7.L$1 = r2
            r7.L$2 = r4
            r7.L$3 = r13
            r7.I$0 = r0
            r6 = 10
            r7.label = r6
            java.lang.Object r1 = r1.I0(r5, r3, r7)
            if (r1 != r8) goto L_0x05db
            return r8
        L_0x05db:
            js.e r1 = (js.e) r1
            boolean r1 = r4.add(r1)
            kotlin.coroutines.jvm.internal.Boxing.a(r1)
        L_0x05e4:
            r1 = r4
            goto L_0x05f6
        L_0x05e6:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r7.this$0
            androidx.lifecycle.b0 r1 = r1.L
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r12)
            r1.q(r5)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            goto L_0x05e4
        L_0x05f6:
            if (r11 > r0) goto L_0x0685
            r4 = r11
        L_0x05f9:
            if (r2 == 0) goto L_0x061a
            r5 = r2
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0602:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0616
            java.lang.Object r6 = r5.next()
            r9 = r6
            com.transsion.shorttv.bean.ShortTVItem r9 = (com.transsion.shorttv.bean.ShortTVItem) r9
            int r9 = r9.getEp()
            if (r9 != r4) goto L_0x0602
            goto L_0x0617
        L_0x0616:
            r6 = r13
        L_0x0617:
            com.transsion.shorttv.bean.ShortTVItem r6 = (com.transsion.shorttv.bean.ShortTVItem) r6
            goto L_0x061b
        L_0x061a:
            r6 = r13
        L_0x061b:
            if (r4 != r11) goto L_0x0651
            js.e r5 = new js.e
            java.lang.String r9 = r7.$subjectId
            r23 = 12
            r24 = 0
            r21 = 0
            r22 = 0
            r18 = r5
            r19 = r9
            r20 = r4
            r18.<init>(r19, r20, r21, r22, r23, r24)
            if (r6 == 0) goto L_0x0639
            int r9 = r6.getDownloadStatus()
            goto L_0x063a
        L_0x0639:
            r9 = r12
        L_0x063a:
            r5.g(r9)
            int r9 = r5.b()
            r14 = 5
            if (r9 != r14) goto L_0x0645
            goto L_0x0649
        L_0x0645:
            com.transsion.shorttv.bean.ShortTVItem r6 = r3.getShortTVFirstEp()
        L_0x0649:
            r5.h(r6)
            r1.add(r5)
            r14 = 5
            goto L_0x0680
        L_0x0651:
            js.e r5 = new js.e
            java.lang.String r9 = r7.$subjectId
            r23 = 12
            r24 = 0
            r21 = 0
            r22 = 0
            r18 = r5
            r19 = r9
            r20 = r4
            r18.<init>(r19, r20, r21, r22, r23, r24)
            if (r6 == 0) goto L_0x066d
            int r9 = r6.getDownloadStatus()
            goto L_0x066e
        L_0x066d:
            r9 = r12
        L_0x066e:
            r5.g(r9)
            int r9 = r5.b()
            r14 = 5
            if (r9 != r14) goto L_0x0679
            goto L_0x067a
        L_0x0679:
            r6 = r13
        L_0x067a:
            r5.h(r6)
            r1.add(r5)
        L_0x0680:
            if (r4 == r0) goto L_0x0685
            int r4 = r4 + r11
            goto L_0x05f9
        L_0x0685:
            com.transsion.shorttv.bean.ShortTVFavInfo r0 = r3.getShortTVFavInfo()
            if (r0 != 0) goto L_0x06c0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            com.transsion.shorttv.db.ShortTvFavoriteDao r0 = r0.b0()
            if (r0 == 0) goto L_0x06bd
            java.lang.String r2 = r7.$subjectId
            r7.L$0 = r1
            r7.L$1 = r3
            r7.L$2 = r13
            r7.L$3 = r13
            r4 = 11
            r7.label = r4
            java.lang.Object r0 = r0.a(r2, r7)
            if (r0 != r8) goto L_0x06a8
            return r8
        L_0x06a8:
            com.transsion.shorttv.db.ShortTvFavoriteStateBean r0 = (com.transsion.shorttv.db.ShortTvFavoriteStateBean) r0
            if (r0 == 0) goto L_0x06bd
            com.transsion.shorttv.bean.ShortTVFavInfo r13 = new com.transsion.shorttv.bean.ShortTVFavInfo
            java.lang.String r2 = r0.getFavoriteNum()
            boolean r4 = r0.getHasFavorite()
            java.lang.String r0 = r0.getFavoriteTime()
            r13.<init>(r2, r4, r0)
        L_0x06bd:
            r3.setShortTVFavInfo(r13)
        L_0x06c0:
            r4 = r1
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            java.util.HashMap r0 = r0.f65885a0
            java.lang.String r1 = r7.$subjectId
            int r2 = r7.$ep
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r10)
            r0.put(r1, r2)
            goto L_0x0780
        L_0x06e3:
            java.lang.Integer r0 = r7.$dataSource
            if (r0 != 0) goto L_0x06e8
            goto L_0x06f1
        L_0x06e8:
            int r0 = r0.intValue()
            if (r0 != r11) goto L_0x06f1
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x06f1:
            lg.a$a r0 = lg.a.f27369a
            if (r2 == 0) goto L_0x06fd
            int r1 = r2.size()
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
        L_0x06fd:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "无网，显示下载数据, "
            r1.append(r3)
            r1.append(r13)
            java.lang.String r15 = r1.toString()
            r17 = 4
            r18 = 0
            java.lang.String r14 = "ShortTvViewModel"
            r16 = 0
            r13 = r0
            lg.a.C0299a.f(r13, r14, r15, r16, r17, r18)
            if (r2 == 0) goto L_0x0760
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodes$1$invokeSuspend$$inlined$sortedBy$1 r0 = new com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodes$1$invokeSuspend$$inlined$sortedBy$1
            r0.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.I0(r2, r0)
            if (r0 == 0) goto L_0x0760
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r1 = r7.$subjectId
            java.util.Iterator r0 = r0.iterator()
        L_0x0731:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x075e
            java.lang.Object r2 = r0.next()
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            int r15 = r2.getEp()
            js.e r3 = new js.e
            r18 = 12
            r19 = 0
            r16 = 0
            r17 = 0
            r13 = r3
            r14 = r1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            int r5 = r2.getDownloadStatus()
            r3.g(r5)
            r3.h(r2)
            r4.add(r3)
            goto L_0x0731
        L_0x075e:
            kotlin.Unit r0 = kotlin.Unit.f74408a
        L_0x0760:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            java.util.HashMap r0 = r0.f65885a0
            java.lang.String r1 = r7.$subjectId
            int r2 = r7.$ep
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r11)
            r0.put(r1, r2)
        L_0x0780:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            r0.g1(r12)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.this$0
            androidx.lifecycle.b0 r0 = r0.f65903q
            r0.q(r4)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodes$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$getShortTvEpisodes$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
