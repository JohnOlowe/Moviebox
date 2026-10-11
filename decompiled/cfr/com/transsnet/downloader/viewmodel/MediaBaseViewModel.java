/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.viewmodel.MediaBaseViewModel$loadLocalVideoCover$1;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.viewmodel.j0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public abstract class MediaBaseViewModel
extends t0 {
    private final String a;
    private final b0 b;
    private final CopyOnWriteArrayList c;

    public MediaBaseViewModel() {
        this.a = "LocalFile";
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.b = copyOnWriteArrayList;
        this.c = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ b0 b(MediaBaseViewModel mediaBaseViewModel) {
        return mediaBaseViewModel.b;
    }

    protected final DownloadBean c(j0 j02) {
        Object object;
        Object object2 = j02;
        Intrinsics.h(j02, "video");
        a0 a02 = a0.a;
        String string2 = a02.j(j02);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            object = this.c;
            ((CopyOnWriteArrayList)object).add(j02);
        }
        object = j02.e();
        Object object3 = "";
        Object object4 = object == null ? object3 : object;
        String string3 = j02.e();
        String string4 = j02.d();
        object = j02.e();
        if (object == null) {
            object = object3;
        }
        long l8 = a02.f((String)object);
        String string5 = j02.e();
        Long l9 = j02.a();
        object = j02.e();
        if (object != null) {
            object3 = object;
        }
        long l10 = a02.e((String)object3);
        int n8 = j02.f();
        int n9 = j02.b();
        int n10 = SubjectType.OUTSIDE_FILE.getValue();
        object = object2;
        Long l11 = l8;
        Long l12 = l10;
        object3 = object4;
        object4 = string3;
        string3 = string4;
        string4 = string5;
        object2 = new DownloadBean((String)object3, (String)object4, string3, string2, l11, null, null, string5, l9, l12, 0L, 0, 0, 2, 0L, 0L, 1, 0, 0, 0, 0, 0, 0, n8, n9, 0, 0, null, null, null, null, 0L, 2, 0, null, null, 0L, null, null, 0L, 0, 0L, null, 0, null, null, false, false, n10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 108789760, -65538, (char)-1, null);
        return object2;
    }

    public final CopyOnWriteArrayList d() {
        return this.c;
    }

    public final b0 e() {
        return this.b;
    }

    protected final String f() {
        return this.a;
    }

    protected final void g() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        boolean bl = copyOnWriteArrayList.isEmpty();
        if (bl) {
            return;
        }
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        MediaBaseViewModel$loadLocalVideoCover$1 mediaBaseViewModel$loadLocalVideoCover$1 = new MediaBaseViewModel$loadLocalVideoCover$1(this, null);
        i.d(n02, i02, null, mediaBaseViewModel$loadLocalVideoCover$1, 2, null);
    }
}

