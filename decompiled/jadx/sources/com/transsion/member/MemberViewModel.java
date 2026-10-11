package com.transsion.member;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.bean.request.InviteUserShareInfoReq;
import com.transsion.memberapi.AllMemberRightsData;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberAdTaskInfo;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.MemberTaskInviteRewards;
import com.transsion.memberapi.MemberTaskRewardInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import com.transsion.memberapi.SkuData;
import com.transsion.memberapi.SkuItem;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.RequestBody;
import vm.a;
import zm.c;

/* compiled from: source */
public final class MemberViewModel extends androidx.lifecycle.b {

    /* renamed from: t  reason: collision with root package name */
    public static final a f55282t = new a((DefaultConstructorMarker) null);

    /* renamed from: u  reason: collision with root package name */
    public static final int f55283u = 8;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55284b = LazyKt.b(new t0());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f55285c = LazyKt.b(new u0());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f55286d = LazyKt.b(new v0());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f55287e = new b0();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f55288f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final b0 f55289g = new b0();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f55290h = new b0();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final b0 f55291i = new b0();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final b0 f55292j = new b0();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final b0 f55293k = new b0();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final b0 f55294l = new b0();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final b0 f55295m = new b0();

    /* renamed from: n  reason: collision with root package name */
    private final b0 f55296n = new b0();
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final b0 f55297o = new b0();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public Map f55298p = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f55299q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f55300r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f55301s;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55302d;

        b(MemberViewModel memberViewModel) {
            this.f55302d = memberViewModel;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("requestInviteUserMore failed " + str + ", " + str2);
            this.f55302d.f55290h.q((Object) null);
        }

        /* renamed from: e */
        public void c(AllMemberRightsData allMemberRightsData) {
            super.c(allMemberRightsData);
            a aVar = a.f55325a;
            aVar.b("requestInviteUserMore onSuccess:" + allMemberRightsData);
            this.f55302d.f55290h.q(allMemberRightsData);
        }
    }

    /* compiled from: source */
    static final class c implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        public static final c f55303a = new c();

        c() {
        }

        /* renamed from: a */
        public final void accept(BaseDto baseDto) {
            Intrinsics.h(baseDto, "it");
            MemberDetail memberDetail = (MemberDetail) baseDto.getData();
            if (memberDetail != null) {
                c0.f1968a.b().putString("MEMBER_JSON", com.blankj.utilcode.util.o.j(memberDetail));
            }
        }
    }

    /* compiled from: source */
    public static final class d extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55304d;

        d(MemberViewModel memberViewModel) {
            this.f55304d = memberViewModel;
        }

        public void a(String str, String str2) {
            this.f55304d.f55287e.q((Object) null);
        }

        /* renamed from: e */
        public void c(MemberDetail memberDetail) {
            super.c(memberDetail);
            this.f55304d.f55287e.q(memberDetail);
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                iMemberApi.k(memberDetail);
            }
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            super.onSubscribe(cVar);
            this.f55304d.f55299q = cVar;
        }
    }

    /* compiled from: source */
    public static final class e implements zm.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55305a;

        e(MemberViewModel memberViewModel) {
            this.f55305a = memberViewModel;
        }

        public void a(String str, String str2) {
            this.f55305a.f55287e.q((Object) null);
        }

        public void b(MemberDetail memberDetail) {
            this.f55305a.f55287e.q(memberDetail);
        }
    }

    /* compiled from: source */
    static final class f implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        public static final f f55306a = new f();

        f() {
        }

        /* renamed from: a */
        public final io.reactivex.rxjava3.core.m apply(Throwable th2) {
            Intrinsics.h(th2, "it");
            String string = c0.f1968a.b().getString("MEMBER_GOODS_JSON", (String) null);
            if (string == null || string.length() == 0) {
                return io.reactivex.rxjava3.core.j.l(th2);
            }
            try {
                BaseDto baseDto = new BaseDto();
                baseDto.setCode("0");
                baseDto.setData((MemberPriceData) com.blankj.utilcode.util.o.d(string, MemberPriceData.class));
                return io.reactivex.rxjava3.core.j.t(baseDto);
            } catch (Exception unused) {
                return io.reactivex.rxjava3.core.j.l(th2);
            }
        }
    }

    /* compiled from: source */
    static final class g implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        public static final g f55307a = new g();

        g() {
        }

        /* renamed from: a */
        public final void accept(BaseDto baseDto) {
            Intrinsics.h(baseDto, "it");
            MemberPriceData memberPriceData = (MemberPriceData) baseDto.getData();
            if (memberPriceData != null) {
                c0.f1968a.b().putString("MEMBER_GOODS_JSON", com.blankj.utilcode.util.o.j(memberPriceData));
            }
        }
    }

    /* compiled from: source */
    public static final class h extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55308d;

        h(MemberViewModel memberViewModel) {
            this.f55308d = memberViewModel;
        }

        public void a(String str, String str2) {
            this.f55308d.f55297o.q((Object) null);
        }

        /* renamed from: e */
        public void c(MemberPriceData memberPriceData) {
            super.c(memberPriceData);
            this.f55308d.f55297o.q(memberPriceData);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            super.onSubscribe(cVar);
            this.f55308d.f55301s = cVar;
        }
    }

    /* compiled from: source */
    public static final class i implements zm.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55309a;

        i(MemberViewModel memberViewModel) {
            this.f55309a = memberViewModel;
        }

        public void a(MemberAdTaskInfo memberAdTaskInfo, boolean z10) {
            c.a.a(this, memberAdTaskInfo, z10);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00d7, code lost:
            if (r4.intValue() != r5) goto L_0x00e2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(com.transsion.memberapi.MemberTaskInfo r33, boolean r34) {
            /*
                r32 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                if (r33 == 0) goto L_0x000d
                java.util.List r1 = r33.getList()
                if (r1 != 0) goto L_0x0012
            L_0x000d:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
            L_0x0012:
                java.util.Iterator r1 = r1.iterator()
            L_0x0016:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x00e6
                java.lang.Object r2 = r1.next()
                com.transsion.memberapi.MemberTaskGroup r2 = (com.transsion.memberapi.MemberTaskGroup) r2
                java.util.List r3 = r2.getTaskItems()
                r4 = r3
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r4 = r4.isEmpty()
                if (r4 != 0) goto L_0x0016
                java.lang.Object r4 = kotlin.collections.CollectionsKt.i0(r3)
                com.transsion.memberapi.MemberTaskItem r4 = (com.transsion.memberapi.MemberTaskItem) r4
                java.util.List r5 = r4.getInviteList()
                r6 = 0
                r7 = 1
                if (r5 == 0) goto L_0x0048
                java.util.Collection r5 = (java.util.Collection) r5
                boolean r5 = r5.isEmpty()
                r5 = r5 ^ r7
                if (r5 != r7) goto L_0x0048
                r5 = r7
                goto L_0x0049
            L_0x0048:
                r5 = r6
            L_0x0049:
                java.util.List r4 = r4.getCheckInList()
                if (r4 == 0) goto L_0x0059
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r4 = r4.isEmpty()
                r4 = r4 ^ r7
                if (r4 != r7) goto L_0x0059
                r6 = r7
            L_0x0059:
                if (r5 != 0) goto L_0x005d
                if (r6 == 0) goto L_0x0016
            L_0x005d:
                com.transsion.member.constants.TaskType r4 = com.transsion.member.constants.TaskType.TITLE
                int r4 = r4.getValue()
                java.lang.String r28 = r2.getGroupUrl()
                java.lang.Object r29 = r2.getGroupInfo()
                java.lang.String r27 = r2.getGroupName()
                java.lang.String r11 = r2.getGroupName()
                com.transsion.memberapi.MemberTaskItem r2 = new com.transsion.memberapi.MemberTaskItem
                r5 = r2
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                r30 = 2097115(0x1fffdb, float:2.938684E-39)
                r31 = 0
                r6 = 0
                r7 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r23 = 0
                r24 = 0
                r25 = 0
                r26 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
                r0.add(r2)
                java.util.Iterator r2 = r3.iterator()
            L_0x00a7:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L_0x0016
                java.lang.Object r3 = r2.next()
                com.transsion.memberapi.MemberTaskItem r3 = (com.transsion.memberapi.MemberTaskItem) r3
                java.lang.Integer r4 = r3.getTaskSubType()
                com.transsion.member.constants.TaskType r5 = com.transsion.member.constants.TaskType.DOWNLOAD_APP
                int r5 = r5.getValue()
                if (r4 != 0) goto L_0x00c0
                goto L_0x00c6
            L_0x00c0:
                int r4 = r4.intValue()
                if (r4 == r5) goto L_0x00d9
            L_0x00c6:
                java.lang.Integer r4 = r3.getTaskSubType()
                com.transsion.member.constants.TaskType r5 = com.transsion.member.constants.TaskType.OPEN_APP
                int r5 = r5.getValue()
                if (r4 != 0) goto L_0x00d3
                goto L_0x00e2
            L_0x00d3:
                int r4 = r4.intValue()
                if (r4 != r5) goto L_0x00e2
            L_0x00d9:
                qi.b r4 = qi.b.f62987a
                boolean r4 = r4.n()
                if (r4 != 0) goto L_0x00e2
                goto L_0x00a7
            L_0x00e2:
                r0.add(r3)
                goto L_0x00a7
            L_0x00e6:
                r2 = r32
                com.transsion.member.MemberViewModel r1 = r2.f55309a
                androidx.lifecycle.b0 r1 = r1.f55291i
                r1.q(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberViewModel.i.b(com.transsion.memberapi.MemberTaskInfo, boolean):void");
        }
    }

    /* compiled from: source */
    static final class j implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        public static final j f55310a = new j();

        j() {
        }

        /* renamed from: a */
        public final io.reactivex.rxjava3.core.m apply(Throwable th2) {
            Intrinsics.h(th2, "it");
            String string = c0.f1968a.b().getString("SKU_LIST_JSON", (String) null);
            if (string == null || string.length() == 0) {
                return io.reactivex.rxjava3.core.j.l(th2);
            }
            try {
                BaseDto baseDto = new BaseDto();
                baseDto.setCode("0");
                baseDto.setData((SkuData) com.blankj.utilcode.util.o.e(string, com.blankj.utilcode.util.o.h(SkuData.class, new Type[0])));
                return io.reactivex.rxjava3.core.j.t(baseDto);
            } catch (Exception unused) {
                return io.reactivex.rxjava3.core.j.l(th2);
            }
        }
    }

    /* compiled from: source */
    static final class k implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        public static final k f55311a = new k();

        k() {
        }

        /* renamed from: a */
        public final void accept(BaseDto baseDto) {
            List list;
            Intrinsics.h(baseDto, "it");
            SkuData skuData = (SkuData) baseDto.getData();
            if (skuData != null) {
                List<SkuItem> skuList = skuData.getSkuList();
                List list2 = null;
                if (skuList != null) {
                    list = CollectionsKt.K0(skuList, 3);
                } else {
                    list = null;
                }
                if (list == null) {
                    list = CollectionsKt.l();
                }
                skuData.setSkuList(list);
                List<SkuItem> skuPointList = skuData.getSkuPointList();
                if (skuPointList != null) {
                    list2 = CollectionsKt.K0(skuPointList, 3);
                }
                if (list2 == null) {
                    list2 = CollectionsKt.l();
                }
                skuData.setSkuPointList(list2);
                c0.f1968a.b().putString("SKU_LIST_JSON", com.blankj.utilcode.util.o.j(skuData));
            }
        }
    }

    /* compiled from: source */
    public static final class l extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55312d;

        l(MemberViewModel memberViewModel) {
            this.f55312d = memberViewModel;
        }

        public void a(String str, String str2) {
            this.f55312d.f55288f.q((Object) null);
        }

        /* renamed from: e */
        public void c(SkuData skuData) {
            super.c(skuData);
            this.f55312d.f55288f.q(skuData);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            super.onSubscribe(cVar);
            this.f55312d.f55300r = cVar;
        }
    }

    /* compiled from: source */
    public static final class m extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55313d;

        m(MemberViewModel memberViewModel) {
            this.f55313d = memberViewModel;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("requestInviteUserMore failed " + str + ", " + str2);
            this.f55313d.f55294l.q((Object) null);
        }

        /* renamed from: e */
        public void c(MemberTaskInviteRewards memberTaskInviteRewards) {
            super.c(memberTaskInviteRewards);
            a aVar = a.f55325a;
            aVar.b("requestInviteUserMore onSuccess:" + memberTaskInviteRewards);
            this.f55313d.f55294l.q(memberTaskInviteRewards);
        }
    }

    /* compiled from: source */
    static final class n implements lz.g {

        /* renamed from: a  reason: collision with root package name */
        public static final n f55314a = new n();

        n() {
        }

        /* renamed from: b */
        public final Triple a(BaseDto baseDto, BaseDto baseDto2, BaseDto baseDto3) {
            Intrinsics.h(baseDto, "response1");
            Intrinsics.h(baseDto2, "response2");
            Intrinsics.h(baseDto3, "response3");
            return new Triple(baseDto.getData(), baseDto2.getData(), baseDto3.getData());
        }
    }

    /* compiled from: source */
    static final class o implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55315a;

        o(MemberViewModel memberViewModel) {
            this.f55315a = memberViewModel;
        }

        /* renamed from: a */
        public final void accept(Triple triple) {
            Intrinsics.h(triple, "it");
            b0 l11 = this.f55315a.f55295m;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("WhatsApp", triple.getFirst());
            linkedHashMap.put("Telegram", triple.getSecond());
            linkedHashMap.put("CopyLink", triple.getThird());
            l11.q(linkedHashMap);
        }
    }

    /* compiled from: source */
    static final class p implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55316a;

        p(MemberViewModel memberViewModel) {
            this.f55316a = memberViewModel;
        }

        /* renamed from: a */
        public final void accept(Throwable th2) {
            Intrinsics.h(th2, "it");
            this.f55316a.f55295m.q(new LinkedHashMap());
        }
    }

    /* compiled from: source */
    public static final class q extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55317d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f55318e;

        q(MemberViewModel memberViewModel, int i11) {
            this.f55317d = memberViewModel;
            this.f55318e = i11;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("taskCheckInSubmit failed " + str + ", " + str2);
            this.f55317d.f55292j.q(new Pair(Integer.valueOf(this.f55318e), null));
        }

        /* renamed from: e */
        public void c(MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes) {
            super.c(memberTaskSubmitCheckInRes);
            this.f55317d.f55292j.q(new Pair(Integer.valueOf(this.f55318e), memberTaskSubmitCheckInRes));
        }
    }

    /* compiled from: source */
    public static final class r extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberViewModel f55319d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f55320e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f55321f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f55322g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ int f55323h;

        r(MemberViewModel memberViewModel, int i11, String str, int i12, int i13) {
            this.f55319d = memberViewModel;
            this.f55320e = i11;
            this.f55321f = str;
            this.f55322g = i12;
            this.f55323h = i13;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("taskCheckInSubmit failed " + str + ", " + str2);
            this.f55319d.f55293k.q(new zm.d(-this.f55320e, this.f55321f, this.f55322g, this.f55323h, (MemberTaskRewardInfo) null));
        }

        /* renamed from: e */
        public void c(MemberTaskRewardInfo memberTaskRewardInfo) {
            super.c(memberTaskRewardInfo);
            this.f55319d.f55293k.q(new zm.d(this.f55320e, this.f55321f, this.f55322g, this.f55323h, memberTaskRewardInfo));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MemberViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final vm.a C() {
        return (vm.a) this.f55284b.getValue();
    }

    private final IMemberApi F() {
        return (IMemberApi) this.f55286d.getValue();
    }

    private final IPremiumApi G() {
        return (IPremiumApi) this.f55285c.getValue();
    }

    /* access modifiers changed from: private */
    public static final vm.a P() {
        return (vm.a) zg.c.f2522e.a().h(vm.a.class);
    }

    /* access modifiers changed from: private */
    public static final IMemberApi Q() {
        return (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi R() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object S(com.transsion.memberapi.SkuItem r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.transsion.member.MemberViewModel$redeem$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsion.member.MemberViewModel$redeem$1 r0 = (com.transsion.member.MemberViewModel$redeem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.member.MemberViewModel$redeem$1 r0 = new com.transsion.member.MemberViewModel$redeem$1
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x002a }
            goto L_0x00a6
        L_0x002a:
            r11 = move-exception
            goto L_0x00a7
        L_0x002d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0035:
            kotlin.ResultKt.b(r12)
            kotlin.Result$Companion r12 = kotlin.Result.Companion     // Catch:{ all -> 0x002a }
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ all -> 0x002a }
            r12.<init>()     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "skuId"
            java.lang.String r4 = r11.getSkuId()     // Catch:{ all -> 0x002a }
            r12.put(r2, r4)     // Catch:{ all -> 0x002a }
            java.util.Map r2 = r10.f55298p     // Catch:{ all -> 0x002a }
            java.lang.String r4 = r11.getSkuId()     // Catch:{ all -> 0x002a }
            java.lang.Object r2 = r2.get(r4)     // Catch:{ all -> 0x002a }
            java.lang.String r4 = "clientOrderId"
            if (r2 == 0) goto L_0x0064
            java.util.Map r2 = r10.f55298p     // Catch:{ all -> 0x002a }
            java.lang.String r11 = r11.getSkuId()     // Catch:{ all -> 0x002a }
            java.lang.Object r11 = r2.get(r11)     // Catch:{ all -> 0x002a }
            r12.put(r4, r11)     // Catch:{ all -> 0x002a }
            goto L_0x007c
        L_0x0064:
            java.util.UUID r2 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x002a }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x002a }
            r12.put(r4, r2)     // Catch:{ all -> 0x002a }
            java.util.Map r2 = r10.f55298p     // Catch:{ all -> 0x002a }
            java.lang.String r11 = r11.getSkuId()     // Catch:{ all -> 0x002a }
            java.lang.String r4 = r12.getString(r4)     // Catch:{ all -> 0x002a }
            r2.put(r11, r4)     // Catch:{ all -> 0x002a }
        L_0x007c:
            okhttp3.RequestBody$Companion r11 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x002a }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r12, r2)     // Catch:{ all -> 0x002a }
            okhttp3.MediaType$Companion r2 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x002a }
            java.lang.String r4 = "application/json"
            okhttp3.MediaType r2 = r2.parse(r4)     // Catch:{ all -> 0x002a }
            okhttp3.RequestBody r11 = r11.create((java.lang.String) r12, (okhttp3.MediaType) r2)     // Catch:{ all -> 0x002a }
            vm.a r12 = r10.C()     // Catch:{ all -> 0x002a }
            vg.a$a r2 = vg.a.f27554a     // Catch:{ all -> 0x002a }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x002a }
            r0.label = r3     // Catch:{ all -> 0x002a }
            java.lang.Object r12 = r12.a(r2, r11, r0)     // Catch:{ all -> 0x002a }
            if (r12 != r1) goto L_0x00a6
            return r1
        L_0x00a6:
            return r12
        L_0x00a7:
            kotlin.Result$Companion r12 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.a(r11)
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)
            java.lang.Throwable r11 = kotlin.Result.m4exceptionOrNullimpl(r11)
            if (r11 == 0) goto L_0x0104
            boolean r12 = r11 instanceof retrofit2.HttpException
            r0 = 0
            if (r12 == 0) goto L_0x00e8
            com.transsion.payment.lib.bean.HttpErrorBodyBean$a r12 = com.transsion.payment.lib.bean.HttpErrorBodyBean.Companion
            retrofit2.HttpException r11 = (retrofit2.HttpException) r11
            com.transsion.payment.lib.bean.HttpErrorBodyBean r11 = r12.a(r11)
            com.tn.lib.net.bean.BaseDto r12 = new com.tn.lib.net.bean.BaseDto
            java.lang.String r1 = ""
            if (r11 == 0) goto L_0x00d0
            java.lang.String r2 = r11.getMessage()
            if (r2 != 0) goto L_0x00d1
        L_0x00d0:
            r2 = r1
        L_0x00d1:
            if (r11 == 0) goto L_0x00d9
            java.lang.String r3 = r11.getCode()
            if (r3 != 0) goto L_0x00da
        L_0x00d9:
            r3 = r1
        L_0x00da:
            if (r11 == 0) goto L_0x00e4
            java.lang.String r11 = r11.getReason()
            if (r11 != 0) goto L_0x00e3
            goto L_0x00e4
        L_0x00e3:
            r1 = r11
        L_0x00e4:
            r12.<init>(r2, r3, r0, r1)
            return r12
        L_0x00e8:
            lg.a$a r4 = lg.a.f27369a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r1 = "it = "
            r12.append(r1)
            r12.append(r11)
            java.lang.String r6 = r12.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "MemberViewModel"
            r7 = 0
            lg.a.C0299a.l(r4, r5, r6, r7, r8, r9)
            return r0
        L_0x0104:
            kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberViewModel.S(com.transsion.memberapi.SkuItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final LiveData A() {
        return this.f55290h;
    }

    public final LiveData B() {
        return this.f55294l;
    }

    public final LiveData D() {
        return this.f55287e;
    }

    public final LiveData E() {
        return this.f55297o;
    }

    public final LiveData H() {
        return this.f55289g;
    }

    public final LiveData I() {
        return this.f55295m;
    }

    public final SkuData J() {
        return (SkuData) this.f55288f.f();
    }

    public final LiveData K() {
        return this.f55288f;
    }

    public final LiveData L() {
        return this.f55292j;
    }

    public final LiveData M() {
        return this.f55293k;
    }

    public final LiveData N() {
        return this.f55291i;
    }

    public final void O() {
        String string = c0.f1968a.b().getString("MEMBER_JSON", (String) null);
        if (!(string == null || string.length() == 0)) {
            try {
                this.f55287e.q((MemberDetail) com.blankj.utilcode.util.o.d(string, MemberDetail.class));
            } catch (Exception e11) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "MemberViewModel", "No member detail cache " + e11, false, 4, (Object) null);
            }
        }
        String string2 = c0.f1968a.b().getString("MEMBER_GOODS_JSON", (String) null);
        if (string2 != null && string2.length() != 0) {
            try {
                this.f55297o.q((MemberPriceData) com.blankj.utilcode.util.o.d(string2, MemberPriceData.class));
            } catch (Exception e12) {
                a.C0299a aVar2 = lg.a.f27369a;
                a.C0299a.f(aVar2, "MemberViewModel", "No member goods cache " + e12, false, 4, (Object) null);
            }
        }
    }

    public final void T(SkuItem skuItem) {
        Intrinsics.h(skuItem, "skuItem");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MemberViewModel$redeemProduct$1(this, skuItem, (Continuation<? super MemberViewModel$redeemProduct$1>) null), 3, (Object) null);
    }

    public final void U(int i11, int i12) {
        a.C0729a.c(C(), (String) null, i11, i12, 1, (Object) null).f(sg.d.f27513a.c()).subscribe(new m(this));
    }

    public final void V() {
        io.reactivex.rxjava3.core.j.H(a.C0729a.d(C(), (String) null, new InviteUserShareInfoReq((String) null, "WhatsApp", (String) null, 5, (DefaultConstructorMarker) null), 1, (Object) null), a.C0729a.d(C(), (String) null, new InviteUserShareInfoReq((String) null, "Telegram", (String) null, 5, (DefaultConstructorMarker) null), 1, (Object) null), a.C0729a.d(C(), (String) null, new InviteUserShareInfoReq((String) null, "CopyLink", (String) null, 5, (DefaultConstructorMarker) null), 1, (Object) null), n.f55314a).f(sg.d.f27513a.c()).B(new o(this), new p(this));
    }

    public final void W(int i11) {
        a.C0729a.m(C(), (String) null, (RequestBody) null, 3, (Object) null).f(sg.d.f27513a.c()).subscribe(new q(this, i11));
    }

    public final void X(int i11, String str, int i12, int i13) {
        Intrinsics.h(str, "rewardId");
        a.C0729a.k(C(), (String) null, str, 1, (Object) null).f(sg.d.f27513a.c()).subscribe(new r(this, i11, str, i12, i13));
    }

    public final void u() {
        a.C0729a.b(C(), (String) null, 1, (Object) null).f(sg.d.f27513a.c()).subscribe(new b(this));
    }

    public final void v() {
        io.reactivex.rxjava3.disposables.c cVar;
        io.reactivex.rxjava3.disposables.c cVar2 = this.f55299q;
        if (!(cVar2 == null || cVar2.isDisposed() || (cVar = this.f55299q) == null)) {
            cVar.dispose();
        }
        a.C0729a.e(C(), (String) null, 1, (Object) null).v(qz.a.c()).h(c.f55303a).f(sg.d.f27513a.c()).subscribe(new d(this));
    }

    public final void w() {
        IPremiumApi G = G();
        if (G != null) {
            G.g(new e(this));
        }
    }

    public final void x() {
        io.reactivex.rxjava3.disposables.c cVar;
        io.reactivex.rxjava3.disposables.c cVar2 = this.f55301s;
        if (!(cVar2 == null || cVar2.isDisposed() || (cVar = this.f55301s) == null)) {
            cVar.dispose();
        }
        a.C0729a.f(C(), (String) null, 1, (Object) null).v(qz.a.c()).x(f.f55306a).h(g.f55307a).f(sg.d.f27513a.c()).subscribe(new h(this));
    }

    public final void y() {
        IMemberApi F = F();
        if (F != null) {
            F.s(new i(this));
        }
    }

    public final void z() {
        io.reactivex.rxjava3.disposables.c cVar;
        io.reactivex.rxjava3.disposables.c cVar2 = this.f55300r;
        if (!(cVar2 == null || cVar2.isDisposed() || (cVar = this.f55300r) == null)) {
            cVar.dispose();
        }
        a.C0729a.i(C(), (String) null, 1, (Object) null).v(qz.a.c()).x(j.f55310a).h(k.f55311a).f(sg.d.f27513a.c()).subscribe(new l(this));
    }
}
