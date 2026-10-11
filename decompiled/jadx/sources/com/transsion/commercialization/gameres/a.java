package com.transsion.commercialization.gameres;

import android.content.Context;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.bean.GameInfoType;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader;
import com.transsion.commercialization.gameres.ps.PSGameResLoader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0672a f52966a = C0672a.f52967a;

    /* renamed from: com.transsion.commercialization.gameres.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0672a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ C0672a f52967a = new C0672a();

        /* renamed from: com.transsion.commercialization.gameres.a$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public /* synthetic */ class C0673a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f52968a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.transsion.bean.GameInfoType[] r0 = com.transsion.bean.GameInfoType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.bean.GameInfoType r1 = com.transsion.bean.GameInfoType.AHA     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.bean.GameInfoType r1 = com.transsion.bean.GameInfoType.PS     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f52968a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.commercialization.gameres.a.C0672a.C0673a.<clinit>():void");
            }
        }

        private C0672a() {
        }

        public final a a(GameInfoType gameInfoType) {
            Intrinsics.h(gameInfoType, NativeComponentConstants.KEY_COMPONENT_TYPE);
            int i11 = C0673a.f52968a[gameInfoType.ordinal()];
            if (i11 == 1) {
                return new AHAGameResLoader();
            }
            if (i11 == 2) {
                return new PSGameResLoader();
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    void a(Context context, String str, String str2, Function1 function1);
}
