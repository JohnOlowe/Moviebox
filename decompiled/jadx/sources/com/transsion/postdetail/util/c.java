package com.transsion.postdetail.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.cloud.tmc.integration.bridge.NativeRequestBridge;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f59049a = new c();

    private c() {
    }

    public final void a(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, NativeRequestBridge.KEY_FILE_PATH);
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(new File(str)));
        context.sendBroadcast(intent);
    }
}
