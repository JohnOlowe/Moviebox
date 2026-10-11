package com.transsion.player.longvideo.helper;

import com.cloud.config.utils.XLogUtil;
import com.transsion.baselib.report.launch.b;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.member.k;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class w {

    /* renamed from: b  reason: collision with root package name */
    public static final a f56920b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f56921a = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final boolean b(c cVar, String str) {
        int i11;
        int i12;
        Integer v11 = StringsKt.v(str);
        if (v11 != null) {
            i11 = v11.intValue();
        } else {
            i11 = 0;
        }
        Integer v12 = StringsKt.v(cVar.e());
        if (v12 != null) {
            i12 = v12.intValue();
        } else {
            i12 = 0;
        }
        if (i12 <= 0 || i11 <= 0 || i12 <= i11) {
            return false;
        }
        return true;
    }

    private final Object c(go.a aVar, Continuation continuation) {
        Object obj;
        c cVar;
        Object obj2;
        int i11;
        int i12;
        List j11 = aVar.j();
        String str = null;
        if (j11.isEmpty()) {
            return null;
        }
        String str2 = this.f56921a;
        if (str2.length() == 0) {
            str2 = b.f1681a.b().getString("key_stream_resolution", "");
            if (str2 == null) {
                str2 = "";
            }
            this.f56921a = str2;
        }
        a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "getMp4DefaultPlayBean, savedResolution： " + this.f56921a, false, 4, (Object) null);
        Iterable<c> iterable = j11;
        c cVar2 = null;
        for (c cVar3 : iterable) {
            if (!cVar3.j()) {
                cVar2 = cVar3;
            }
        }
        if (cVar2 != null) {
            return cVar2;
        }
        if (str2.length() == 0) {
            Iterator it = iterable.iterator();
            if (!it.hasNext()) {
                obj = null;
            } else {
                obj = it.next();
                if (it.hasNext()) {
                    Integer v11 = StringsKt.v(((c) obj).e());
                    if (v11 != null) {
                        i11 = v11.intValue();
                    } else {
                        i11 = 0;
                    }
                    do {
                        Object next = it.next();
                        Integer v12 = StringsKt.v(((c) next).e());
                        if (v12 != null) {
                            i12 = v12.intValue();
                        } else {
                            i12 = 0;
                        }
                        if (i11 < i12) {
                            obj = next;
                            i11 = i12;
                        }
                    } while (it.hasNext());
                }
            }
        } else {
            for (c cVar4 : iterable) {
                if (Intrinsics.c(cVar4.e(), str2)) {
                    cVar2 = cVar4;
                }
            }
            if (cVar2 == null) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    if (b((c) obj2, str2)) {
                        break;
                    }
                }
                obj = (c) obj2;
            } else {
                obj = cVar2;
            }
        }
        if (obj == null) {
            obj = CollectionsKt.u0(j11);
        }
        if (this.f56921a.length() == 0 && (cVar = (c) obj) != null) {
            f(cVar.e());
        }
        a.C0299a aVar2 = lg.a.f27369a;
        c cVar5 = (c) obj;
        if (cVar5 != null) {
            str = cVar5.e();
        }
        a.C0299a.f(aVar2, LongVodPlayerView.TAG, "getMp4DefaultPlayBean, bean.resolutions： " + str, false, 4, (Object) null);
        return obj;
    }

    public final Object a(go.a aVar, Continuation continuation) {
        if (aVar.j().isEmpty()) {
            return null;
        }
        c cVar = (c) CollectionsKt.i0(aVar.j());
        k kVar = k.f57114a;
        boolean w11 = aVar.w();
        kVar.a("LongVodResolutionHelper --> getDefaultPlayStream() --> 是MP4格式 = " + w11);
        if (aVar.w()) {
            return c(aVar, continuation);
        }
        return cVar;
    }

    public final c d(go.a aVar, go.b bVar) {
        Intrinsics.h(aVar, "bean");
        Intrinsics.h(bVar, XLogUtil.TAG);
        for (c cVar : aVar.j()) {
            if (StringsKt.c0(bVar.d(), cVar.e(), false, 2, (Object) null)) {
                return cVar;
            }
        }
        return null;
    }

    public final List e(c cVar, List list) {
        Intrinsics.h(cVar, "playStream");
        Intrinsics.h(list, "mp4Streams");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar2 = (c) it.next();
            boolean c11 = Intrinsics.c(cVar2.e(), cVar.e());
            String e11 = cVar2.e();
            arrayList.add(new go.b(c11, e11 + "P", (LongVodPlayerConfigType) null, 4, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    public final void f(String str) {
        Intrinsics.h(str, "resolution");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, LongVodPlayerView.TAG, "save, resolution： " + str, false, 4, (Object) null);
        this.f56921a = str;
        b.f1681a.b().putString("key_stream_resolution", str);
    }
}
