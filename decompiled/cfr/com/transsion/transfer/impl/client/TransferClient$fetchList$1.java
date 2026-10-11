/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$fetchList$1$onCompleted$1$data$1;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.entity.TransferResponse;
import com.transsion.transfer.impl.server.service.b;
import com.transsion.transfer.impl.server.service.b$a;
import java.io.File;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mv.a;

public final class TransferClient$fetchList$1
extends AsyncHttpClient$j {
    final /* synthetic */ Function2 a;
    final /* synthetic */ TransferClient b;
    final /* synthetic */ String c;

    TransferClient$fetchList$1(Function2 function2, TransferClient transferClient, String string2) {
        this.a = function2;
        this.b = transferClient;
        this.c = string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Exception object, k object2, String object3) {
        block8: {
            block7: {
                boolean bl;
                Object object4;
                Object object5;
                Object object6;
                block5: {
                    Throwable throwable2;
                    block6: {
                        block4: {
                            TransferClient.t.j();
                            object2 = new StringBuilder();
                            ((StringBuilder)object2).append("fetchList onCompleted: result:");
                            ((StringBuilder)object2).append((String)object3);
                            object6 = " and e:";
                            ((StringBuilder)object2).append((String)object6);
                            ((StringBuilder)object2).append(object);
                            object2 = null;
                            if (object != null) {
                                object3 = this.a;
                                object3.invoke(null, object);
                                return;
                            }
                            object = this.b;
                            object6 = this.a;
                            object5 = this.c;
                            try {
                                object4 = Result.Companion;
                                object = TransferClient.A((TransferClient)object);
                                object4 = new TransferClient$fetchList$1$onCompleted$1$data$1();
                                object4 = ((TypeToken)object4).getType();
                                object = ((Gson)object).fromJson((String)object3, (Type)object4);
                                object = (TransferResponse)object;
                                int n8 = ((TransferResponse)object).getCode();
                                if (n8 != 0) break block4;
                                object3 = ((TransferResponse)object).getData();
                                object3 = (Iterable)object3;
                                object3 = object3.iterator();
                                break block5;
                            }
                            catch (Throwable throwable2) {
                                break block6;
                            }
                        }
                        object6.invoke(null, null);
                        break block7;
                    }
                    object2 = Result.Companion;
                    object = Result.constructor-impl(ResultKt.a(throwable2));
                    break block8;
                }
                while (bl = object3.hasNext()) {
                    object4 = object3.next();
                    object4 = (FileData)object4;
                    Object object7 = com.transsion.transfer.impl.server.service.b.c;
                    ((b$a)object7).a();
                    object7 = ((FileData)object4).getFileRemotePath();
                    CharSequence charSequence = new StringBuilder();
                    String string2 = "fetchList#onCompleted: ";
                    charSequence.append(string2);
                    charSequence.append((String)object7);
                    object7 = ((FileData)object4).getFileReceiveCachePath();
                    int n9 = object7.length();
                    if (n9 != 0 && (n9 = (int)(((File)(object7 = new File((String)(charSequence = ((FileData)object4).getFileReceiveCachePath())))).isDirectory() ? 1 : 0)) == 0) continue;
                    charSequence = ((FileData)object4).getFileName();
                    object7 = new File((String)object5, (String)charSequence);
                    object7 = ((File)object7).getAbsolutePath();
                    charSequence = "getAbsolutePath(...)";
                    Intrinsics.g(object7, (String)charSequence);
                    ((FileData)object4).setFileReceiveCachePath((String)object7);
                }
                object3 = mv.a.a;
                object5 = ((TransferResponse)object).getData();
                object5 = (List)object5;
                ((a)object3).a((List)object5);
                object = ((TransferResponse)object).getData();
                object6.invoke(object, null);
            }
            object = Unit.a;
            object = Result.constructor-impl(object);
        }
        Result.box-impl(object);
    }
}

