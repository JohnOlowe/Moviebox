package com.transsion.base.infras_config;

import com.google.gson.Gson;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.base.infras_config.api.InfraInitApi;
import com.transsion.base.infras_config.model.ConfigInitData;
import com.transsion.base.infras_config.model.ConfigInitDataItem;
import com.transsion.base.infras_config.model.ConfigInitMobileInfraReq;
import com.transsion.base.infras_config.model.ConfigInitRspCode;
import com.transsion.base.infras_config.model.InfrasSourceType;
import io.reactivex.rxjava3.core.j;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lz.d;
import lz.f;
import lz.h;

/* compiled from: source */
public final class InfraInitManager {

    /* renamed from: a  reason: collision with root package name */
    public static final InfraInitManager f52296a = new InfraInitManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f52297b = LazyKt.b(new a());

    /* compiled from: source */
    static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        public static final a f52298a = new a();

        a() {
        }

        /* renamed from: b */
        public final boolean a(Integer num, Throwable th2) {
            Intrinsics.h(num, "count");
            Intrinsics.h(th2, "<unused var>");
            if (num.intValue() <= 1) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    static final class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f52299a;

        /* compiled from: source */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f52300a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    com.transsion.base.infras_config.model.ConfigInitRspCode[] r0 = com.transsion.base.infras_config.model.ConfigInitRspCode.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.base.infras_config.model.ConfigInitRspCode r1 = com.transsion.base.infras_config.model.ConfigInitRspCode.IRC_MODIFIED     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.base.infras_config.model.ConfigInitRspCode r1 = com.transsion.base.infras_config.model.ConfigInitRspCode.IRC_NOT_MODIFIED     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.transsion.base.infras_config.model.ConfigInitRspCode r1 = com.transsion.base.infras_config.model.ConfigInitRspCode.IRC_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f52300a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.base.infras_config.InfraInitManager.b.a.<clinit>():void");
            }
        }

        b(long j11) {
            this.f52299a = j11;
        }

        /* renamed from: a */
        public final ConfigInitData apply(BaseDto baseDto) {
            int i11;
            int i12;
            Intrinsics.h(baseDto, "response");
            ConfigInitData configInitData = (ConfigInitData) baseDto.getData();
            if (configInitData != null) {
                ConfigInitRspCode code = configInitData.getCode();
                if (code == null) {
                    i11 = -1;
                } else {
                    i11 = a.f52300a[code.ordinal()];
                }
                if (i11 == -1 || i11 == 1 || i11 == 2) {
                    long currentTimeMillis = System.currentTimeMillis();
                    gj.b.f61322a.j(configInitData, currentTimeMillis);
                    long j11 = currentTimeMillis - this.f52299a;
                    a.C0299a aVar = lg.a.f27369a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("initRx() success, code=");
                    sb2.append(configInitData.getCode());
                    sb2.append(", items=");
                    List<ConfigInitDataItem> items = configInitData.getItems();
                    if (items != null) {
                        i12 = items.size();
                    } else {
                        i12 = 0;
                    }
                    sb2.append(i12);
                    sb2.append(", version=");
                    sb2.append(configInitData.getVersion());
                    sb2.append(", cost=");
                    sb2.append(j11);
                    sb2.append("ms");
                    a.C0299a.f(aVar, "InfraInitManager", sb2.toString(), false, 4, (Object) null);
                    return configInitData;
                } else if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                } else {
                    throw new IllegalStateException("init failed, code=" + configInitData.getCode());
                }
            } else {
                throw new IllegalStateException("init response data is null");
            }
        }
    }

    /* compiled from: source */
    static final class c implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f52301a;

        c(long j11) {
            this.f52301a = j11;
        }

        /* renamed from: a */
        public final void accept(Throwable th2) {
            Intrinsics.h(th2, "t");
            long currentTimeMillis = System.currentTimeMillis() - this.f52301a;
            a.C0299a aVar = lg.a.f27369a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("initRx() failed, cost=");
            sb2.append(currentTimeMillis);
            sb2.append("ms, msg=");
            String message = th2.getMessage();
            if (message == null) {
                message = th2.getClass().getSimpleName();
            }
            sb2.append(message);
            a.C0299a.k(aVar, "InfraInitManager", sb2.toString(), th2, false, 8, (Object) null);
        }
    }

    private InfraInitManager() {
    }

    /* access modifiers changed from: private */
    public static final InfraInitApi b() {
        return (InfraInitApi) zg.c.f2522e.a().h(InfraInitApi.class);
    }

    private final InfraInitApi c() {
        return (InfraInitApi) f52297b.getValue();
    }

    public static /* synthetic */ Object g(InfraInitManager infraInitManager, List list, String str, long j11, String str2, Continuation continuation, int i11, Object obj) {
        String str3;
        long j12;
        String str4;
        if ((i11 & 2) != 0) {
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i11 & 4) != 0) {
            j12 = 3600000;
        } else {
            j12 = j11;
        }
        if ((i11 & 8) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        return infraInitManager.f(list, str3, j12, str4, continuation);
    }

    public final ConfigInitDataItem d(InfrasSourceType infrasSourceType) {
        Intrinsics.h(infrasSourceType, "sourceType");
        return gj.b.f61322a.c(infrasSourceType);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(java.util.List r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.transsion.base.infras_config.InfraInitManager$init$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.base.infras_config.InfraInitManager$init$1 r0 = (com.transsion.base.infras_config.InfraInitManager$init$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.base.infras_config.InfraInitManager$init$1 r0 = new com.transsion.base.infras_config.InfraInitManager$init$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r9)
            goto L_0x0047
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            kotlin.ResultKt.b(r9)
            kotlinx.coroutines.i0 r9 = kotlinx.coroutines.y0.b()
            com.transsion.base.infras_config.InfraInitManager$init$2 r2 = new com.transsion.base.infras_config.InfraInitManager$init$2
            r4 = 0
            r2.<init>(r6, r7, r8, r4)
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.i.g(r9, r2, r0)
            if (r9 != r1) goto L_0x0047
            return r1
        L_0x0047:
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r6 = r9.m10unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.base.infras_config.InfraInitManager.e(java.util.List, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(java.util.List r14, java.lang.String r15, long r16, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            r13 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.transsion.base.infras_config.InfraInitManager$initIfNeeded$1
            if (r1 == 0) goto L_0x0016
            r1 = r0
            com.transsion.base.infras_config.InfraInitManager$initIfNeeded$1 r1 = (com.transsion.base.infras_config.InfraInitManager$initIfNeeded$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0016
            int r2 = r2 - r3
            r1.label = r2
            r2 = r13
            goto L_0x001c
        L_0x0016:
            com.transsion.base.infras_config.InfraInitManager$initIfNeeded$1 r1 = new com.transsion.base.infras_config.InfraInitManager$initIfNeeded$1
            r2 = r13
            r1.<init>(r13, r0)
        L_0x001c:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            r5 = 1
            if (r4 == 0) goto L_0x0035
            if (r4 != r5) goto L_0x002d
            kotlin.ResultKt.b(r0)
            goto L_0x0052
        L_0x002d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0035:
            kotlin.ResultKt.b(r0)
            kotlinx.coroutines.i0 r0 = kotlinx.coroutines.y0.b()
            com.transsion.base.infras_config.InfraInitManager$initIfNeeded$2 r4 = new com.transsion.base.infras_config.InfraInitManager$initIfNeeded$2
            r12 = 0
            r6 = r4
            r7 = r16
            r9 = r14
            r10 = r15
            r11 = r18
            r6.<init>(r7, r9, r10, r11, r12)
            r1.label = r5
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r4, r1)
            if (r0 != r3) goto L_0x0052
            return r3
        L_0x0052:
            kotlin.Result r0 = (kotlin.Result) r0
            java.lang.Object r0 = r0.m10unboximpl()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.base.infras_config.InfraInitManager.f(java.util.List, java.lang.String, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final j h(List list, String str, String str2) {
        Collection collection;
        Intrinsics.h(list, "sourceVersions");
        long currentTimeMillis = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, "InfraInitManager", "initRx() start, sourceCount=" + list.size() + ", version=" + str + ", baseUrl=" + str2, false, 4, (Object) null);
        gj.b bVar = gj.b.f61322a;
        Collection collection2 = list;
        if (collection2.isEmpty()) {
            collection = null;
        } else {
            collection = collection2;
        }
        bVar.l((List) collection);
        if (collection2.isEmpty()) {
            collection2 = null;
        }
        ConfigInitMobileInfraReq configInitMobileInfraReq = new ConfigInitMobileInfraReq((List) collection2, str);
        new Gson().toJson((Object) configInitMobileInfraReq);
        j j11 = c().initMobileInfra(str2, configInitMobileInfraReq).f(sg.d.f27513a.e()).y(a.f52298a).u(new b(currentTimeMillis)).j(new c(currentTimeMillis));
        Intrinsics.g(j11, "doOnError(...)");
        return j11;
    }
}
