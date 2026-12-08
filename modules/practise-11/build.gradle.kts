plugins { base }

tasks.register("test") {
    dependsOn(":modules:practise-11:gateway:test", ":modules:practise-11:telegram-service:test")
}
tasks.register("bootJar") {
    dependsOn(":modules:practise-11:gateway:bootJar", ":modules:practise-11:telegram-service:bootJar")
}
tasks.named("check") { dependsOn("test") }
tasks.named("assemble") { dependsOn("bootJar") }
