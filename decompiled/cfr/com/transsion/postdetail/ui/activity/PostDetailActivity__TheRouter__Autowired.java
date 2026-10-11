/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.activity.PostDetailActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class PostDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "boolean";
        String string3 = "java.lang.String";
        boolean bl = object instanceof PostDetailActivity;
        if (bl) {
            boolean bl2;
            object = (PostDetailActivity)object;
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
                block81: {
                    boolean bl3;
                    block80: {
                        block79: {
                            block78: {
                                block77: {
                                    block76: {
                                        Object object7;
                                        block75: {
                                            block74: {
                                                block73: {
                                                    block72: {
                                                        object6 = (a)iterator.next();
                                                        object7 = "boolean";
                                                        object5 = "from_comment";
                                                        string9 = "";
                                                        string8 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                                        string7 = "fromComment";
                                                        string6 = "No desc.";
                                                        string5 = null;
                                                        string4 = null;
                                                        object3 = object4;
                                                        object4 = new b((String)object7, (String)object5, 0, string9, string8, string7, false, string6);
                                                        object3 = object6.a(string2, object, (b)object4);
                                                        object3 = (Boolean)object3;
                                                        if (object3 == null) break block72;
                                                        n8 = ((Boolean)object3).booleanValue();
                                                        try {
                                                            ((PostDetailActivity)object).l = n8;
                                                        }
                                                        catch (Exception exception) {
                                                            bl3 = TheRouter.m();
                                                            if (!bl3) break block72;
                                                            exception.printStackTrace();
                                                        }
                                                    }
                                                    string5 = "boolean";
                                                    string9 = "need_back_to_room";
                                                    string7 = "";
                                                    string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                                    string6 = "needBackToRoom";
                                                    object2 = "No desc.";
                                                    string8 = null;
                                                    object4 = null;
                                                    object5 = object3;
                                                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                                    object3 = object6.a(string2, object, (b)object3);
                                                    object3 = (Boolean)object3;
                                                    if (object3 == null) break block73;
                                                    n8 = ((Boolean)object3).booleanValue();
                                                    try {
                                                        ((PostDetailActivity)object).s = n8;
                                                    }
                                                    catch (Exception exception) {
                                                        bl3 = TheRouter.m();
                                                        if (!bl3) break block73;
                                                        exception.printStackTrace();
                                                    }
                                                }
                                                string5 = "boolean";
                                                string9 = "video_load_more";
                                                string7 = "";
                                                string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                                string6 = "videoLoadMore";
                                                object2 = "No desc.";
                                                string8 = null;
                                                object4 = null;
                                                object5 = object3;
                                                object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                                object3 = object6.a(string2, object, (b)object3);
                                                object3 = (Boolean)object3;
                                                if (object3 == null) break block74;
                                                n8 = ((Boolean)object3).booleanValue();
                                                try {
                                                    ((PostDetailActivity)object).o = n8;
                                                }
                                                catch (Exception exception) {
                                                    bl3 = TheRouter.m();
                                                    if (!bl3) break block74;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            object3 = "com.transsion.moviedetailapi.bean.PostSubjectItem";
                                            object5 = "com.transsion.moviedetailapi.bean.PostSubjectItem";
                                            string5 = "item_object";
                                            string8 = "";
                                            string7 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                            string4 = "itemObject";
                                            object4 = "No desc.";
                                            string9 = null;
                                            string6 = null;
                                            object7 = object2;
                                            object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                                            object3 = object6.a((String)object3, object, (b)object2);
                                            object3 = (PostSubjectItem)object3;
                                            if (object3 == null) break block75;
                                            try {
                                                ((PostDetailActivity)object).q = object3;
                                            }
                                            catch (Exception exception) {
                                                bl3 = TheRouter.m();
                                                if (!bl3) break block75;
                                                exception.printStackTrace();
                                            }
                                        }
                                        object3 = "int";
                                        object5 = "int";
                                        string5 = "tab_id";
                                        string8 = "";
                                        string7 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                        string4 = "tabId";
                                        object4 = "No desc.";
                                        string9 = null;
                                        string6 = null;
                                        object7 = object2;
                                        object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                                        object3 = object6.a((String)object3, object, (b)object2);
                                        object3 = (Integer)object3;
                                        if (object3 == null) break block76;
                                        n8 = (Integer)object3;
                                        try {
                                            ((PostDetailActivity)object).n = n8;
                                        }
                                        catch (Exception exception) {
                                            bl3 = TheRouter.m();
                                            if (!bl3) break block76;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string5 = "java.lang.String";
                                    string9 = "comment_id";
                                    string7 = "";
                                    string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                    string6 = "commentId";
                                    object2 = "No desc.";
                                    string8 = null;
                                    object4 = null;
                                    object5 = object3;
                                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                    object3 = object6.a(string3, object, (b)object3);
                                    object3 = (String)object3;
                                    if (object3 == null) break block77;
                                    try {
                                        ((PostDetailActivity)object).r = object3;
                                    }
                                    catch (Exception exception) {
                                        bl3 = TheRouter.m();
                                        if (!bl3) break block77;
                                        exception.printStackTrace();
                                    }
                                }
                                string5 = "java.lang.String";
                                string9 = "id";
                                string7 = "";
                                string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                                string6 = "postId";
                                object2 = "No desc.";
                                string8 = null;
                                object4 = null;
                                object5 = object3;
                                object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                object3 = object6.a(string3, object, (b)object3);
                                object3 = (String)object3;
                                if (object3 == null) break block78;
                                try {
                                    ((PostDetailActivity)object).j = object3;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block78;
                                    exception.printStackTrace();
                                }
                            }
                            string5 = "java.lang.String";
                            string9 = "item_type";
                            string7 = "";
                            string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                            string6 = "itemType";
                            object2 = "No desc.";
                            string8 = null;
                            object4 = null;
                            object5 = object3;
                            object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                            object3 = object6.a(string3, object, (b)object3);
                            object3 = (String)object3;
                            if (object3 == null) break block79;
                            try {
                                ((PostDetailActivity)object).k = object3;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block79;
                                exception.printStackTrace();
                            }
                        }
                        string5 = "java.lang.String";
                        string9 = "media_type";
                        string7 = "";
                        string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                        string6 = "mediaType";
                        object2 = "No desc.";
                        string8 = null;
                        object4 = null;
                        object5 = object3;
                        object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                        object3 = object6.a(string3, object, (b)object3);
                        object3 = (String)object3;
                        if (object3 == null) break block80;
                        try {
                            ((PostDetailActivity)object).i = object3;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block80;
                            exception.printStackTrace();
                        }
                    }
                    string5 = "java.lang.String";
                    string9 = "page_from";
                    string7 = "";
                    string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                    string6 = "pageFrom";
                    object2 = "No desc.";
                    string8 = null;
                    object4 = null;
                    object5 = object3;
                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                    object3 = object6.a(string3, object, (b)object3);
                    object3 = (String)object3;
                    if (object3 == null) break block81;
                    try {
                        ((PostDetailActivity)object).p = object3;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block81;
                        exception.printStackTrace();
                    }
                }
                string5 = "java.lang.String";
                string9 = "rec_ops";
                string7 = "";
                string4 = "com.transsion.postdetail.ui.activity.PostDetailActivity";
                string6 = "ops";
                object2 = "No desc.";
                string8 = null;
                object4 = null;
                object5 = object3;
                object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                object6 = object6.a(string3, object, (b)object3);
                if ((object6 = (String)object6) == null) continue;
                try {
                    ((PostDetailActivity)object).m = object6;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m();
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

