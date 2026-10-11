/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

public class PostDetailVideoActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        String string3 = "boolean";
        boolean bl = object instanceof PostDetailVideoActivity;
        if (bl) {
            boolean bl2;
            object = (PostDetailVideoActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                Object object2;
                int n8;
                Object object3;
                Object object4;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                Object object5;
                Object object6;
                Object object7;
                block97: {
                    boolean bl3;
                    block96: {
                        block95: {
                            block94: {
                                block93: {
                                    block92: {
                                        block91: {
                                            block90: {
                                                block89: {
                                                    block88: {
                                                        block87: {
                                                            block86: {
                                                                object7 = (a)iterator.next();
                                                                object6 = "boolean";
                                                                object5 = "from_comment";
                                                                string9 = "";
                                                                string8 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                                                string7 = "fromComment";
                                                                string6 = "No desc.";
                                                                string5 = null;
                                                                string4 = null;
                                                                object3 = object4;
                                                                object4 = new b((String)object6, (String)object5, 0, string9, string8, string7, false, string6);
                                                                object3 = object7.a(string3, object, (b)object4);
                                                                object3 = (Boolean)object3;
                                                                if (object3 == null) break block86;
                                                                n8 = ((Boolean)object3).booleanValue();
                                                                try {
                                                                    ((PostDetailVideoActivity)object).l = n8;
                                                                }
                                                                catch (Exception exception) {
                                                                    bl3 = TheRouter.m();
                                                                    if (!bl3) break block86;
                                                                    exception.printStackTrace();
                                                                }
                                                            }
                                                            string5 = "boolean";
                                                            string9 = "is_build_in";
                                                            string7 = "";
                                                            string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                                            string6 = "isBuiltIn";
                                                            object2 = "No desc.";
                                                            string8 = null;
                                                            object4 = null;
                                                            object5 = object3;
                                                            object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                                            object3 = object7.a(string3, object, (b)object3);
                                                            object3 = (Boolean)object3;
                                                            if (object3 == null) break block87;
                                                            n8 = ((Boolean)object3).booleanValue();
                                                            try {
                                                                ((PostDetailVideoActivity)object).u = n8;
                                                            }
                                                            catch (Exception exception) {
                                                                bl3 = TheRouter.m();
                                                                if (!bl3) break block87;
                                                                exception.printStackTrace();
                                                            }
                                                        }
                                                        string5 = "boolean";
                                                        string9 = "is_from_downloaded";
                                                        string7 = "";
                                                        string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                                        string6 = "isFromDownloaded";
                                                        object2 = "No desc.";
                                                        string8 = null;
                                                        object4 = null;
                                                        object5 = object3;
                                                        object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                                        object3 = object7.a(string3, object, (b)object3);
                                                        object3 = (Boolean)object3;
                                                        if (object3 == null) break block88;
                                                        n8 = ((Boolean)object3).booleanValue();
                                                        try {
                                                            ((PostDetailVideoActivity)object).s = n8;
                                                        }
                                                        catch (Exception exception) {
                                                            bl3 = TheRouter.m();
                                                            if (!bl3) break block88;
                                                            exception.printStackTrace();
                                                        }
                                                    }
                                                    string5 = "boolean";
                                                    string9 = "prioritize_downloaded";
                                                    string7 = "";
                                                    string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                                    string6 = "prioritizeDownloaded";
                                                    object2 = "No desc.";
                                                    string8 = null;
                                                    object4 = null;
                                                    object5 = object3;
                                                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                                    object3 = object7.a(string3, object, (b)object3);
                                                    object3 = (Boolean)object3;
                                                    if (object3 == null) break block89;
                                                    n8 = ((Boolean)object3).booleanValue();
                                                    try {
                                                        ((PostDetailVideoActivity)object).r = n8;
                                                    }
                                                    catch (Exception exception) {
                                                        bl3 = TheRouter.m();
                                                        if (!bl3) break block89;
                                                        exception.printStackTrace();
                                                    }
                                                }
                                                string5 = "boolean";
                                                string9 = "video_load_more";
                                                string7 = "";
                                                string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                                string6 = "videoLoadMore";
                                                object2 = "No desc.";
                                                string8 = null;
                                                object4 = null;
                                                object5 = object3;
                                                object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                                object3 = object7.a(string3, object, (b)object3);
                                                object3 = (Boolean)object3;
                                                if (object3 == null) break block90;
                                                n8 = ((Boolean)object3).booleanValue();
                                                try {
                                                    ((PostDetailVideoActivity)object).o = n8;
                                                }
                                                catch (Exception exception) {
                                                    bl3 = TheRouter.m();
                                                    if (!bl3) break block90;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            object3 = "com.transsion.moviedetailapi.bean.PostSubjectItem";
                                            object5 = "com.transsion.moviedetailapi.bean.PostSubjectItem";
                                            string5 = "item_object";
                                            string8 = "";
                                            string7 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                            string4 = "itemObject";
                                            object4 = "No desc.";
                                            string9 = null;
                                            string6 = null;
                                            object6 = object2;
                                            object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                                            object3 = object7.a((String)object3, object, (b)object2);
                                            object3 = (PostSubjectItem)object3;
                                            if (object3 == null) break block91;
                                            try {
                                                ((PostDetailVideoActivity)object).t = object3;
                                            }
                                            catch (Exception exception) {
                                                bl3 = TheRouter.m();
                                                if (!bl3) break block91;
                                                exception.printStackTrace();
                                            }
                                        }
                                        object3 = "int";
                                        object5 = "int";
                                        string5 = "tab_id";
                                        string8 = "";
                                        string7 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                        string4 = "tabId";
                                        object4 = "No desc.";
                                        string9 = null;
                                        string6 = null;
                                        object6 = object2;
                                        object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                                        object3 = object7.a((String)object3, object, (b)object2);
                                        object3 = (Integer)object3;
                                        if (object3 == null) break block92;
                                        n8 = (Integer)object3;
                                        try {
                                            ((PostDetailVideoActivity)object).n = n8;
                                        }
                                        catch (Exception exception) {
                                            bl3 = TheRouter.m();
                                            if (!bl3) break block92;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string5 = "java.lang.String";
                                    string9 = "id";
                                    string7 = "";
                                    string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                    string6 = "postId";
                                    object2 = "No desc.";
                                    string8 = null;
                                    object4 = null;
                                    object5 = object3;
                                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                    object3 = object7.a(string2, object, (b)object3);
                                    object3 = (String)object3;
                                    if (object3 == null) break block93;
                                    try {
                                        ((PostDetailVideoActivity)object).j = object3;
                                    }
                                    catch (Exception exception) {
                                        bl3 = TheRouter.m();
                                        if (!bl3) break block93;
                                        exception.printStackTrace();
                                    }
                                }
                                string5 = "java.lang.String";
                                string9 = "item_type";
                                string7 = "";
                                string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                                string6 = "itemType";
                                object2 = "No desc.";
                                string8 = null;
                                object4 = null;
                                object5 = object3;
                                object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                object3 = object7.a(string2, object, (b)object3);
                                object3 = (String)object3;
                                if (object3 == null) break block94;
                                try {
                                    ((PostDetailVideoActivity)object).k = object3;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block94;
                                    exception.printStackTrace();
                                }
                            }
                            string5 = "java.lang.String";
                            string9 = "media_type";
                            string7 = "";
                            string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                            string6 = "mediaType";
                            object2 = "No desc.";
                            string8 = null;
                            object4 = null;
                            object5 = object3;
                            object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                            object3 = object7.a(string2, object, (b)object3);
                            object3 = (String)object3;
                            if (object3 == null) break block95;
                            try {
                                ((PostDetailVideoActivity)object).i = object3;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block95;
                                exception.printStackTrace();
                            }
                        }
                        string5 = "java.lang.String";
                        string9 = "page_from";
                        string7 = "";
                        string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                        string6 = "pageFrom";
                        object2 = "No desc.";
                        string8 = null;
                        object4 = null;
                        object5 = object3;
                        object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                        object3 = object7.a(string2, object, (b)object3);
                        object3 = (String)object3;
                        if (object3 == null) break block96;
                        try {
                            ((PostDetailVideoActivity)object).p = object3;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block96;
                            exception.printStackTrace();
                        }
                    }
                    string5 = "java.lang.String";
                    string9 = "rec_ops";
                    string7 = "";
                    string4 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                    string6 = "ops";
                    object2 = "No desc.";
                    string8 = null;
                    object4 = null;
                    object5 = object3;
                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                    object3 = object7.a(string2, object, (b)object3);
                    object3 = (String)object3;
                    if (object3 == null) break block97;
                    try {
                        ((PostDetailVideoActivity)object).m = object3;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block97;
                        exception.printStackTrace();
                    }
                }
                object3 = "java.util.ArrayList<com.transsion.moviedetailapi.bean.PostSubjectItem>";
                object5 = "java.util.ArrayList<com.transsion.moviedetailapi.bean.PostSubjectItem>";
                string5 = "downloaded_shorts_list";
                string8 = "";
                string7 = "com.transsion.postdetail.ui.activity.PostDetailVideoActivity";
                string4 = "downloadedShortsList";
                object4 = "No desc.";
                string9 = null;
                string6 = null;
                object6 = object2;
                object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                object7 = object7.a((String)object3, object, (b)object2);
                if ((object7 = (ArrayList)object7) == null) continue;
                try {
                    ((PostDetailVideoActivity)object).q = object7;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m() ? 1 : 0;
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

