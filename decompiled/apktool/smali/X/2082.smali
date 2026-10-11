.class final LX/2082;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final json:Lorg/json/JSONObject;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x56

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Lorg/json/JSONObject;)V
    .locals 51

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2082;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2082;->json:Lorg/json/JSONObject;

    return-void
.end method

.method public static native ccss(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native nsco(Ljava/lang/Object;Ljava/lang/Object;)V
.end method

.method public static native ooon(Ljava/lang/Object;)Lorg/json/JSONObject;
.end method

.method public static native snon()V
.end method


# virtual methods
.method public native run()V
.end method
