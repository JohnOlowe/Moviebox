/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.baselib.db.video.UGCCollectionVideoGroup;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$DefaultImpls;
import com.transsion.baselib.db.video.r;
import com.transsion.baselib.db.video.s;
import com.transsion.baselib.db.video.t;
import com.transsion.baselib.db.video.u$a;
import ij.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.e;

public final class u
implements UGCCollectionVideoGroupDao {
    private final RoomDatabase a;
    private final g b;
    private final b c;

    public u(RoomDatabase object) {
        b b9;
        this.c = b9 = new b();
        this.a = object;
        this.b = object = new u$a(this);
    }

    public static /* synthetic */ Unit f(u u8, UGCCollectionVideoGroup uGCCollectionVideoGroup, z3.b b9) {
        return u8.m(uGCCollectionVideoGroup, b9);
    }

    public static /* synthetic */ UGCCollectionVideoGroup g(u u8, String string2, z3.b b9) {
        return u8.l(string2, b9);
    }

    public static /* synthetic */ List h(u u8, z3.b b9) {
        return u8.k(b9);
    }

    static /* bridge */ /* synthetic */ b i(u u8) {
        return u8.c;
    }

    public static List j() {
        return Collections.emptyList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ List k(z3.b autoCloseable) {
        Throwable throwable2;
        block6: {
            ArrayList<Object> arrayList;
            autoCloseable = autoCloseable.D0("SELECT * FROM ugc_collection_video_group");
            String string2 = "collectionId";
            try {
                boolean bl;
                int n8 = k.d((e)autoCloseable, string2);
                String string3 = "ugcVideoIds";
                int n9 = k.d((e)autoCloseable, string3);
                arrayList = new ArrayList<Object>();
                while (bl = autoCloseable.A0()) {
                    String string4;
                    bl = autoCloseable.isNull(n8);
                    Object object = null;
                    if (bl) {
                        bl = false;
                        string4 = null;
                    } else {
                        string4 = autoCloseable.n0(n8);
                    }
                    boolean bl2 = autoCloseable.isNull(n9);
                    if (!bl2) {
                        object = autoCloseable.n0(n9);
                    }
                    Object object2 = this.c;
                    object = ((b)object2).b((String)object);
                    object2 = new UGCCollectionVideoGroup(string4, (ArrayList)object);
                    arrayList.add(object2);
                }
            }
            catch (Throwable throwable2) {
                break block6;
            }
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ UGCCollectionVideoGroup l(String string2, z3.b autoCloseable) {
        Throwable throwable2;
        block8: {
            int n8;
            Object object;
            block7: {
                object = "SELECT * FROM ugc_collection_video_group WHERE collectionId = ? LIMIT 1";
                autoCloseable = autoCloseable.D0((String)object);
                n8 = 1;
                if (string2 == null) {
                    try {
                        autoCloseable.g(n8);
                        break block7;
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                autoCloseable.j(n8, string2);
            }
            string2 = "collectionId";
            int n9 = k.d((e)autoCloseable, string2);
            object = "ugcVideoIds";
            n8 = k.d((e)autoCloseable, (String)object);
            boolean bl = autoCloseable.A0();
            Object object2 = null;
            if (bl) {
                bl = autoCloseable.isNull(n9);
                if (bl) {
                    n9 = 0;
                    string2 = null;
                } else {
                    string2 = autoCloseable.n0(n9);
                }
                bl = autoCloseable.isNull(n8);
                if (!bl) {
                    object2 = autoCloseable.n0(n8);
                }
                object = this.c;
                object = ((b)object).b((String)object2);
                object2 = new UGCCollectionVideoGroup(string2, (ArrayList)object);
            }
            autoCloseable.close();
            return object2;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit m(UGCCollectionVideoGroup uGCCollectionVideoGroup, z3.b b9) {
        this.b.d(b9, uGCCollectionVideoGroup);
        return Unit.a;
    }

    public Object a(String string2, List list2, Continuation continuation) {
        return UGCCollectionVideoGroupDao$DefaultImpls.a(this, string2, list2, continuation);
    }

    public Object b(UGCCollectionVideoGroup uGCCollectionVideoGroup, Continuation continuation) {
        uGCCollectionVideoGroup.getClass();
        RoomDatabase roomDatabase = this.a;
        t t8 = new t(this, uGCCollectionVideoGroup);
        return androidx.room.util.b.f(roomDatabase, false, true, t8, continuation);
    }

    public Object c(String string2, Continuation continuation) {
        return UGCCollectionVideoGroupDao$DefaultImpls.b(this, string2, continuation);
    }

    public Object d(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        s s8 = new s(this, string2);
        return androidx.room.util.b.f(roomDatabase, true, false, s8, continuation);
    }

    public Object e(Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        r r8 = new r(this);
        return androidx.room.util.b.f(roomDatabase, true, false, r8, continuation);
    }
}

