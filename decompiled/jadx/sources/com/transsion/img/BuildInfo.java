package com.transsion.img;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004H ¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/transsion/img/BuildInfo;", "", "<init>", "()V", "", "apkPath", "", "nInit", "(Ljava/lang/String;)V", "nGetBuildTag", "()Ljava/lang/String;", "b", "a", "", "Z", "ready", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BuildInfo {

    /* renamed from: a  reason: collision with root package name */
    public static final BuildInfo f55038a = new BuildInfo();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f55039b;

    private BuildInfo() {
    }

    private final native String nGetBuildTag();

    private final native void nInit(String str);

    public final String a() {
        if (!f55039b) {
            return "";
        }
        try {
            String nGetBuildTag = nGetBuildTag();
            if (nGetBuildTag == null) {
                return "";
            }
            return nGetBuildTag;
        } catch (Throwable th2) {
            a.C0299a aVar = a.f27369a;
            a.C0299a.l(aVar, "BuildInfo", "getBuildTag fail e:" + th2, false, 4, (Object) null);
            return "";
        }
    }

    public final void b(String str) {
        Intrinsics.h(str, "apkPath");
        try {
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "BuildInfo", "init apkPath:" + str, false, 4, (Object) null);
            System.loadLibrary("img_utils");
            nInit(str);
            a.C0299a.f(aVar, "BuildInfo", "init success", false, 4, (Object) null);
            f55039b = true;
        } catch (Throwable th2) {
            a.C0299a aVar2 = a.f27369a;
            a.C0299a.l(aVar2, "BuildInfo", "init fail e:" + th2, false, 4, (Object) null);
        }
    }
}
