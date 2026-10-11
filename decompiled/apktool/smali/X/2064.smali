.class final LX/2064;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0xa

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 51

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2064;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2064;->url:Ljava/lang/String;

    return-void
.end method

.method public static native coco()V
.end method

.method public static native nnnc(Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public static native ocos(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native ocss(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native oonc(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native soco(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native ssno(Ljava/lang/Object;Ljava/lang/Object;)Z
.end method


# virtual methods
.method public native run()V
.end method
