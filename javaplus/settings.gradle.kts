rootProject.name = "javaplus"

include("javaplus-runtime")

pluginManagement {
    includeBuild("../javaplus-gradle-plugin")
}
include("javaplus-sample")