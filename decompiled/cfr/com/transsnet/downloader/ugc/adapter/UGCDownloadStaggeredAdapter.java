/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$a;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$c;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.adapter.c$e;
import com.transsnet.downloader.ugc.adapter.c$f;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouStaggeredProvider;
import com.transsnet.downloader.ugc.adapter.provider.a;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class UGCDownloadStaggeredAdapter
extends BaseProviderMultiAdapter
implements i {
    private final Function0 G;

    public UGCDownloadStaggeredAdapter() {
        this((Function0)null, 1, (DefaultConstructorMarker)null);
    }

    public UGCDownloadStaggeredAdapter(Function0 object) {
        super(null, 1, null);
        this.G = object;
        BaseItemProvider baseItemProvider = new com.transsnet.downloader.ugc.adapter.provider.c();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super((Function0)object);
        this.F1(baseItemProvider);
        object = new UGCForYouStaggeredProvider();
        this.F1((BaseItemProvider)object);
        object = new a();
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ UGCDownloadStaggeredAdapter(Function0 function0, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        this(function0);
    }

    /*
     * WARNING - void declaration
     */
    protected int N1(List object, int n8) {
        block11: {
            void var4_13;
            block6: {
                block10: {
                    block9: {
                        block8: {
                            block7: {
                                block5: {
                                    String string2 = "data";
                                    Intrinsics.h(object, string2);
                                    object = (c)object.get(n8);
                                    n8 = object instanceof c$c;
                                    if (n8 == 0) break block5;
                                    boolean n9 = ((DownloadBean)(object = ((c$c)object).b())).isMore();
                                    if (n9) {
                                        object = UGCDownloadStaggeredAdapter$ItemType.MORE_WAITING;
                                        int n10 = ((Enum)object).ordinal();
                                    } else {
                                        object = UGCDownloadStaggeredAdapter$ItemType.DOWNLOADING;
                                        int n11 = ((Enum)object).ordinal();
                                    }
                                    break block6;
                                }
                                n8 = object instanceof c.b;
                                if (n8 == 0) break block7;
                                object = UGCDownloadStaggeredAdapter$ItemType.DOWNLOADED;
                                int n12 = ((Enum)object).ordinal();
                                break block6;
                            }
                            n8 = object instanceof c.f;
                            if (n8 == 0) break block8;
                            object = UGCDownloadStaggeredAdapter$ItemType.FOR_YOU_TITLE;
                            int n13 = ((Enum)object).ordinal();
                            break block6;
                        }
                        n8 = object instanceof c.d;
                        if (n8 == 0) break block9;
                        object = UGCDownloadStaggeredAdapter$ItemType.EMPTY;
                        int n14 = ((Enum)object).ordinal();
                        break block6;
                    }
                    n8 = object instanceof c.e;
                    if (n8 == 0) break block10;
                    object = UGCDownloadStaggeredAdapter$ItemType.FOR_YOU;
                    int n15 = ((Enum)object).ordinal();
                    break block6;
                }
                boolean bl = object instanceof c.a;
                if (!bl) break block11;
                object = UGCDownloadStaggeredAdapter$ItemType.ALL_EP_BTN;
                int n16 = ((Enum)object).ordinal();
            }
            return (int)var4_13;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }
}

