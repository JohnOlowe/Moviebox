package com.transsion.mpush.api;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/transsion/mpush/api/IPushFeature;", "", "init", "", "context", "Landroid/content/Context;", "onTrigger", "source", "", "onMessageReceive", "msgId", "", "message", "refreshMessage", "", "destroy", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public interface IPushFeature {
    void destroy();

    void init(Context context);

    void onMessageReceive(String str, Object obj);

    void onTrigger(int i11);

    boolean refreshMessage(Object obj);

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class DefaultImpls {
        public static void onMessageReceive(IPushFeature iPushFeature, String str, Object obj) {
            Intrinsics.h(str, "msgId");
        }

        public static boolean refreshMessage(IPushFeature iPushFeature, Object obj) {
            Intrinsics.h(obj, "message");
            return false;
        }

        public static void destroy(IPushFeature iPushFeature) {
        }
    }
}
